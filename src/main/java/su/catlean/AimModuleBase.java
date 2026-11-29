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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.EnumHolder13;
import su.catlean.EntityUtil08;
import su.catlean.EnumHolder41;
import su.catlean.ReflectionUtil51;
import su.catlean.EnumHolder50;
import su.catlean.ReflectionUtil69;
import su.catlean.EnumHolder64;
import su.catlean.KeyCombiner;
import su.catlean.InteractUtil;
import su.catlean.Aura;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.EnumHolder136;
import su.catlean.LambdaFn29;
import su.catlean.D5B7U;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AimModuleBase
extends EntityUtil08 {
    @NotNull
    public static final AimModuleBase s;
    static final KProperty[] ReflectionUtil103;
    @NotNull
    private static final LambdaFn36 q;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final LambdaFn41 p;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn33 pG;
    @NotNull
    private static final LambdaFn33 pI;
    @NotNull
    private static final LambdaFn33 pF;
    @NotNull
    private static final LambdaFn41 pO;
    @NotNull
    private static final LambdaFn33 m;
    @NotNull
    private static final LambdaFn33 EnumHolder104;
    @NotNull
    private static final LambdaFn33 pT;
    @NotNull
    private static final LambdaFn33 pS;
    @NotNull
    private static final LambdaFn41 J;
    @NotNull
    private static final LambdaFn41 N;
    @NotNull
    private static final LambdaFn41 EnumHolder98;
    @NotNull
    private static final LambdaFn33 EnumHolder102;
    @NotNull
    private static final LambdaFn33 t;
    @NotNull
    private static final LambdaFn33 I;
    @NotNull
    private static final LambdaFn33 CategoryRegistry;
    @NotNull
    private static final LambdaFn33 GuiSelector;
    @NotNull
    private static final LambdaFn33 EnumHolder99;
    @NotNull
    private static final LambdaFn33 l;
    @NotNull
    private static final LambdaFn33 EnumHolder100;
    @NotNull
    private static final LambdaFn33 RenderUtil05;
    @NotNull
    private static final LambdaFn33 f;
    @NotNull
    private static final LambdaFn33 E;
    @NotNull
    private static final LambdaFn33 pB;
    @NotNull
    private static final LambdaFn33 b;
    @NotNull
    private static final LambdaFn41 DPHU6b;
    @NotNull
    private static final LambdaFn41 y;
    @NotNull
    private static final LambdaFn33 D;
    @NotNull
    private static final LambdaFn33 S;
    @NotNull
    private static final BooleanSetting pZ;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn33 pE;
    @NotNull
    private static final LambdaFn29 pC;
    @NotNull
    private static final LambdaFn33 Z;
    @NotNull
    private static final LambdaFn29 EnumHolder101;
    @NotNull
    private static final LambdaFn29 c;
    @NotNull
    private static final BooleanSetting pR;
    @NotNull
    private static final LambdaFn29 T;
    @NotNull
    private static final LambdaFn29 ReflectionUtil106;
    @NotNull
    private static final LambdaFn29 ReflectionUtil104;
    @NotNull
    private static final LambdaFn29 R;
    @NotNull
    private static final LambdaFn33 pW;
    @NotNull
    private static final LambdaFn33 U;
    @NotNull
    private static final BooleanSetting ClientIdentity;
    @NotNull
    private static final BooleanSetting j;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final LambdaFn29 ReflectionUtil105;
    @NotNull
    private static final LambdaFn29 F;
    @NotNull
    private static final LambdaFn41 i;
    @NotNull
    private static final LambdaFn29 H;
    @NotNull
    private static final LambdaFn33 EnumHolder103;
    @NotNull
    private static final LambdaFn33 G;
    @NotNull
    private static final LambdaFn33 pQ;
    @NotNull
    private static final LambdaFn33 M;
    @NotNull
    private static final LambdaFn41 InteractionManager;
    @NotNull
    private static final LambdaFn33 X;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final LambdaFn33 V;
    @NotNull
    private static Vec3d K;
    @NotNull
    private static Vec3d ItemUtil08;
    @NotNull
    private static Vec3d pM;
    @NotNull
    private static ReflectionUtil51 B;
    @NotNull
    private static ReflectionUtil51 P;
    @NotNull
    private static ReflectionUtil51 EnumHolder97;
    @NotNull
    private static ReflectionUtil51 o;
    @NotNull
    private static ReflectionUtil51 r;
    private static float O;
    private static float ReflectionUtil101;
    private static int GuiUtil21;
    private static int C;
    private static float Y;
    private static float A;
    private static int W;
    private static int a;
    private static int z;
    private static int EntityUtil24;
    private static int pP;
    private static float e;
    private static float DamageData;
    private static int pV;
    private static int d;
    private static int u;
    @NotNull
    private static final List SocketHelper;
    private static int Q;
    private static final long ReflectionUtil17;
    private static final String[] UniformBuffer;
    private static final String[] EnumHolder53;
    private static final Map ODEWc;
    private static final long[] jb;
    private static final Integer[] ElytraFreeze;
    private static final Map WorldUtil04;
    private static final long[] ReflectionUtil95;
    private static final Long[] obfMemberC;
    private static final Map Reach;

    private AimModuleBase(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x19C2F69F7D11L;
        super(l11);
    }

    public final boolean k(long l10) {
        boolean bl2;
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x15ACE39C9EFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            bl2 = Aura.B.hI((char)n10, (short)n11, n12) == EnumHolder41.ADVANCED;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    @NotNull
    public final SettingGroup zU(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x1B72EADD8383L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)q.k((short)n10, this, ReflectionUtil103[0], (short)n11, n12);
    }

    @NotNull
    public final EnumHolder13 v(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x728B7465F0BBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder13)((Object)g.k((short)n10, this, ReflectionUtil103[1], (short)n11, n12));
    }

    @NotNull
    public final D5B7U zZ(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x10F41F58948EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (D5B7U)((Object)p.k((short)n10, this, ReflectionUtil103[WatermarkWidget], (short)n11, n12));
    }

    public final float zy(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x1D3F00132EC9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, ReflectionUtil103[3], (short)n11, n12)).floatValue();
    }

    public final float zO(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x5E256458440FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)pG.k((short)n10, this, ReflectionUtil103[4], (short)n11, n12)).floatValue();
    }

    public final float A(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ ReflectionUtil17;
        long l12 = l11 ^ 0x28BC018AD9D1L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)pI.k((short)n10, this, ReflectionUtil103[5], (short)n11, n12)).floatValue();
    }

    public final float zP(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ ReflectionUtil17;
        long l12 = l11 ^ 0xA8CD093DBD3L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)pF.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)31854, (long)(0x415FA4FAA968E400L ^ l11))], (short)n11, n12)).floatValue();
    }

    @NotNull
    public final EnumHolder136 zj(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x7D14FD66CCCBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder136)((Object)pO.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)2826, (long)(0x583F095DB701847DL ^ l10))], (short)n11, n12));
    }

    public final float M(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x22C28C4E2662L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)m.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)4322, (long)(0x349E5FBC0CBE7553L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float l(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x4D962F8891A4L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder104.k((short)n12, this, ReflectionUtil103[AimModuleBase.c("y", (int)25933, (long)(0x6E1060075FADB749L ^ l10))], (short)n13, n14)).floatValue();
    }

    public final float zB(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x249EBDE25818L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)pT.k((short)n11, this, ReflectionUtil103[AimModuleBase.c("y", (int)25109, (long)(0x578C29CB2FF9AAL ^ l10))], (short)n12, n13)).floatValue();
    }

    public final float zh(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x62D2F50A3DC0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)pS.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)28851, (long)(0x17C2062C67E48EF3L ^ l10))], (short)n11, n12)).floatValue();
    }

    @NotNull
    public final EnumHolder136 J(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x6B656823A4DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder136)((Object)J.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)6406, (long)(0x56FAF89D13C8E0BEL ^ l10))], (short)n11, n12));
    }

    @NotNull
    public final D5B7U zN(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x2E7E7658A4AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (D5B7U)((Object)N.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)6931, (long)(0x5B4763D9546D52B8L ^ l10))], (short)n11, n12));
    }

    @NotNull
    public final D5B7U O(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x71FDA50309AFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (D5B7U)((Object)EnumHolder98.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)24097, (long)(0x36AA45D96221422L ^ l10))], (short)n11, n12));
    }

    public final float G(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x15E47701346AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder102.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)22619, (long)(0x622F2E693EAAAFE7L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float z1(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0xBBC7D9EC7F9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)t.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)24637, (long)(0x5E4EC741F864643AL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float zw(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x6346C9024796L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)I.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)30225, (long)(0x5A35CC619A887260L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float zL(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x445B426D2E40L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)CategoryRegistry.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)57, (long)(0x590EF0C402A9ED89L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float b(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x4A9837A5056AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)GuiSelector.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)7460, (long)(0xF338F19C0ABDBCAL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float fM(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x4C757FA3E76L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder99.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)18392, (long)(0x17BB456A267C3A0BL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float fO(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x31BD3B582F8CL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)l.k((short)n12, this, ReflectionUtil103[AimModuleBase.c("y", (int)32105, (long)(0x4C3C4893A5E81131L ^ l10))], (short)n13, n14)).floatValue();
    }

    public final float fH(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x550885D0BF9EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder100.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)22145, (long)(0xFDBD0A7A698AA89L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float zg(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x3D2D076D7BE5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)RenderUtil05.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)5939, (long)(0x66AD34722C44AF75L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float W(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x124ECDCF2769L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)f.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)26925, (long)(0x67B8FCE6A1200DBEL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float u(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x5029F239905BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)E.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)30367, (long)(0x4A720E38B3522565L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float fR(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x4E1510BD7CAAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)pB.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)25285, (long)(0x799D2297C5DE5D9CL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float f5(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x5C71222FB9E9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)b.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)28725, (long)(0x1BC565558D4B0A6EL ^ l10))], (short)n11, n12)).floatValue();
    }

    @NotNull
    public final Easing h(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x6F98C8C4E840L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Easing)((Object)DPHU6b.k((short)n12, this, ReflectionUtil103[AimModuleBase.c("y", (int)29067, (long)(0x382B4679470E5A2BL ^ l10))], (short)n13, n14));
    }

    @NotNull
    public final Easing zp(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x1EA8F8D2EC2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Easing)((Object)y.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)18800, (long)(0x7B7110C52CD2A467L ^ l10))], (short)n11, n12));
    }

    public final float S(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x14F1A0ACECF8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)D.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)14802, (long)(0x6E0645FCC06496ECL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float H(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x44011C45452DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)S.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)4436, (long)(0x4A3BC520EAF17B1L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final boolean z5(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x159486D0A639L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)pZ.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)32434, (long)(0x28D4A6AC02CF9B70L ^ l10))], (short)n11, n12);
    }

    public final boolean Q(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x26F76DD6EA4BL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x7F2E410D47F772FAL ^ l10;
        return (Boolean)v.k((short)n11, this, ReflectionUtil103[33], (short)n12, n13);
    }

    public final float zm(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x217FE6533F0BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)pE.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)18228, (long)(0x6EA4B9957F1C3BD9L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final int s(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x38DE719ABFC8L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)pC.k((short)n12, this, ReflectionUtil103[AimModuleBase.c("y", (int)1191, (long)(0xE7C1E40292FF8A4L ^ l10))], (short)n13, n14)).intValue();
    }

    public final float fT(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x3A5B93F18560L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Z.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)4907, (long)(0x2A1041DA7FA155A4L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final int p(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x7EF5FBEEB1A3L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder101.k((short)n11, this, ReflectionUtil103[AimModuleBase.c("y", (int)23115, (long)(0x3AC8AFCDEA19281FL ^ l10))], (short)n12, n13)).intValue();
    }

    public final int zF(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0xF74027F1C28L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)12656, (long)(0xA3F9B84B1426EB6L ^ l10))], (short)n11, n12)).intValue();
    }

    public final boolean zT(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x5C48C202FC39L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4B314AC60F250476L ^ l10;
        return (Boolean)pR.k((short)n10, this, ReflectionUtil103[39], (short)n11, n12);
    }

    public final int zC(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x3DA49E6C2543L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)T.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)1106, (long)(0x3C7DC4EE399562A8L ^ l10))], (short)n11, n12)).intValue();
    }

    public final int z(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x509FBA9C4E5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x6DB420EF79756080L ^ l10;
        return ((Number)ReflectionUtil106.k((short)n10, this, ReflectionUtil103[41], (short)n11, n12)).intValue();
    }

    public final int x(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x22EFBB8F8FA9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)ReflectionUtil104.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)16483, (long)(0x2283AEF4ADB10C0EL ^ l10))], (short)n11, n12)).intValue();
    }

    public final int P(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x3903F76A106EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)R.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)30940, (long)(0x273374D998A1AB08L ^ l10))], (short)n11, n12)).intValue();
    }

    public final float i(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x788EBD2D52D6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)pW.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)12236, (long)(0x16283C691A90BECAL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float fs(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ ReflectionUtil17;
        long l12 = l11 ^ 0x349016609DA3L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)U.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)9680, (long)(0x278DE73089A57BF0L ^ l11))], (short)n11, n12)).floatValue();
    }

    public final boolean zK(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x7242661A090BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)ClientIdentity.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)2220, (long)(0x1620579EF2764278L ^ l10))], (short)n11, n12);
    }

    public final boolean zv(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x3FD1FFA0B786L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0xE9AF58436F67DD0L ^ l10;
        return (Boolean)j.k((short)n10, this, ReflectionUtil103[47], (short)n11, n12);
    }

    public final int zk(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x347571C7B1A5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)3699, (long)(0x6CD021852F817C41L ^ l10))], (short)n11, n12)).intValue();
    }

    public final boolean zY(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x4A750642BC6FL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3D1E7681A7AA3F7BL ^ l10;
        return (Boolean)L.k((short)n11, this, ReflectionUtil103[49], (short)n12, n13);
    }

    public final int c(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x5C742620B8D3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)ReflectionUtil105.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)6142, (long)(0x1C950BFC1696CC8L ^ l10))], (short)n11, n12)).intValue();
    }

    public final int fU(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x4FA702E1753BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)F.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)1641, (long)(0x2A105BB44E7BB0F4L ^ l10))], (short)n11, n12)).intValue();
    }

    @NotNull
    public final EnumHolder64 z9(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x2812D0F9DE14L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder64)((Object)i.k((short)n12, this, ReflectionUtil103[AimModuleBase.c("y", (int)15281, (long)(0x39C8ABC0A94AA61AL ^ l10))], (short)n13, n14));
    }

    public final int zz(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x2B03EDB232B4L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)H.k((short)n12, this, ReflectionUtil103[AimModuleBase.c("y", (int)23751, (long)(0x40FF5451A013ADAEL ^ l10))], (short)n13, n14)).intValue();
    }

    public final float zR(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x15D42192FC17L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder103.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)19779, (long)(0x564AFFE0E39F2BCL ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float zS(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x73852804F1B7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)G.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)10132, (long)(0x15154F2B20C995D1L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float a(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x78FD9F6049A0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)pQ.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)27030, (long)(0x4D7A66CE19B863A7L ^ l10))], (short)n11, n12)).floatValue();
    }

    public final float z_(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x209F1C63008CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)32151, (long)(0x6ED77B3628CB3EA5L ^ l10))], (short)n11, n12)).floatValue();
    }

    @NotNull
    public final EnumHolder50 m(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x6425D37BBBBFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x5D617EC3FF1D6DFCL ^ l10;
        return (EnumHolder50)((Object)InteractionManager.k((short)n10, this, ReflectionUtil103[58], (short)n11, n12));
    }

    public final float y(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ ReflectionUtil17;
        long l12 = l11 ^ 0x4C917E63F1E4L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)X.k((short)n11, this, ReflectionUtil103[AimModuleBase.c("y", (int)16030, (long)(0x5D38B83E6B878CCDL ^ l11))], (short)n12, n13)).floatValue();
    }

    public final float U(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ ReflectionUtil17;
        long l11 = l10 ^ 0x6125A8A5DB4BL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n11, this, ReflectionUtil103[AimModuleBase.c("y", (int)9189, (long)(0x39FB350158BE3B35L ^ l10))], (short)n12, n13)).floatValue();
    }

    public final float fV(long l10) {
        long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x7D4AC2644796L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)V.k((short)n10, this, ReflectionUtil103[AimModuleBase.c("y", (int)21254, (long)(0x62E8A8AA0B02D747L ^ l10))], (short)n11, n12)).floatValue();
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a, boolean attackTick) {
        block138: {
            block139: {
                block136: {
                    block135: {
                        block137: {
                            block134: {
                                block132: {
                                    block133: {
                                        block130: {
                                            block129: {
                                                block131: {
                                                    block128: {
                                                        block126: {
                                                            block127: {
                                                                block124: {
                                                                    block125: {
                                                                        block122: {
                                                                            block123: {
                                                                                block118: {
                                                                                    block119: {
                                                                                        block120: {
                                                                                            block121: {
                                                                                                block140: {
                                                                                                    block115: {
                                                                                                        block117: {
                                                                                                            block116: {
                                                                                                                block114: {
                                                                                                                    block112: {
                                                                                                                        block113: {
                                                                                                                            block110: {
                                                                                                                                block108: {
                                                                                                                                    block109: {
                                                                                                                                        block103: {
                                                                                                                                            block104: {
                                                                                                                                                block107: {
                                                                                                                                                    block105: {
                                                                                                                                                        block106: {
                                                                                                                                                            EnumHolder135 = a;
                                                                                                                                                            Proxy = EnumHolder135 ^ 71024463706156L;
                                                                                                                                                            var6_5 = (int)(Proxy >>> 48);
                                                                                                                                                            var7_6 = (int)(Proxy << 16 >>> 32);
                                                                                                                                                            var8_7 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                            var9_8 = EnumHolder135 ^ 6810289801789L;
                                                                                                                                                            var11_9 = EnumHolder135 ^ 123661784593701L;
                                                                                                                                                            var13_10 = EnumHolder135 ^ 1909912239625L;
                                                                                                                                                            var15_11 = EnumHolder135 ^ 45987329486815L;
                                                                                                                                                            var17_12 = EnumHolder135 ^ 73837239012889L;
                                                                                                                                                            ShaderManager = EnumHolder135 ^ 61238151596755L;
                                                                                                                                                            var19_13 = (int)(ShaderManager >>> 48);
                                                                                                                                                            var20_14 = (int)(ShaderManager << 16 >>> 32);
                                                                                                                                                            var21_15 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                            var22_16 = EnumHolder135 ^ 31348623197734L;
                                                                                                                                                            var24_17 = EnumHolder135 ^ 48799067571958L;
                                                                                                                                                            var26_18 = EnumHolder135 ^ 135466738001879L;
                                                                                                                                                            var28_19 = EnumHolder135 ^ 8171836496353L;
                                                                                                                                                            var30_20 = EnumHolder135 ^ 48075474318744L;
                                                                                                                                                            var32_21 = EnumHolder135 ^ 77944750742361L;
                                                                                                                                                            var34_22 = EnumHolder135 ^ 83765654798468L;
                                                                                                                                                            Internal36 = EnumHolder135 ^ 104767013950148L;
                                                                                                                                                            var36_23 = (int)(Internal36 >>> 48);
                                                                                                                                                            var37_24 = (int)(Internal36 << 16 >>> 32);
                                                                                                                                                            var38_25 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                                            var39_26 = EnumHolder135 ^ 66973437554644L;
                                                                                                                                                            var41_27 = EnumHolder135 ^ 26906859266301L;
                                                                                                                                                            var43_28 = EnumHolder135 ^ 107913502897590L;
                                                                                                                                                            var45_29 = EnumHolder135 ^ 34026012297475L;
                                                                                                                                                            var47_30 = EnumHolder135 ^ 107874314154086L;
                                                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 126427435415659L;
                                                                                                                                                            var49_31 = ReflectionUtil156 >>> 32;
                                                                                                                                                            var51_32 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                                                                                                                            var52_33 = EnumHolder135 ^ 4633262214383L;
                                                                                                                                                            var54_34 = EnumHolder135 ^ 121241058597332L;
                                                                                                                                                            var56_35 = EnumHolder135 ^ 85660841523256L;
                                                                                                                                                            var58_36 = EnumHolder135 ^ 53984827823527L;
                                                                                                                                                            var60_37 = EnumHolder135 ^ 3574879629930L;
                                                                                                                                                            var62_38 = EnumHolder135 ^ 99267489886768L;
                                                                                                                                                            var64_39 = EnumHolder135 ^ 34165228598916L;
                                                                                                                                                            EnumHolder136 = EnumHolder135 ^ 12082923951148L;
                                                                                                                                                            var66_40 = (int)(EnumHolder136 >>> 48);
                                                                                                                                                            var67_41 = EnumHolder136 << 16 >>> 16;
                                                                                                                                                            var69_42 = EnumHolder135 ^ 76251536290443L;
                                                                                                                                                            var71_43 = EnumHolder135 ^ 67487019729257L;
                                                                                                                                                            var73_44 = EnumHolder135 ^ 13940059424745L;
                                                                                                                                                            EnumHolder137 = EnumHolder135 ^ 86308741977272L;
                                                                                                                                                            var75_45 = (int)(EnumHolder137 >>> 48);
                                                                                                                                                            var76_46 = (int)(EnumHolder137 << 16 >>> 32);
                                                                                                                                                            var77_47 = (int)(EnumHolder137 << 48 >>> 48);
                                                                                                                                                            var78_48 = EnumHolder135 ^ 77587768606767L;
                                                                                                                                                            var80_49 = EnumHolder135 ^ 65303562849642L;
                                                                                                                                                            ReflectionUtil157 = EnumHolder135 ^ 115906238508437L;
                                                                                                                                                            var82_50 = (int)(ReflectionUtil157 >>> 48);
                                                                                                                                                            var83_51 = (int)(ReflectionUtil157 << 16 >>> 32);
                                                                                                                                                            var84_52 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                                                                            var85_53 = EnumHolder135 ^ 4165286718668L;
                                                                                                                                                            RenderUtil08 = EnumHolder135 ^ 7366432650823L;
                                                                                                                                                            var87_54 = (int)(RenderUtil08 >>> 32);
                                                                                                                                                            var88_55 = (int)(RenderUtil08 << 32 >>> 48);
                                                                                                                                                            var89_56 = (int)(RenderUtil08 << 48 >>> 48);
                                                                                                                                                            var90_57 = EnumHolder135 ^ 133084308847063L;
                                                                                                                                                            var92_58 = EnumHolder135 ^ 95428472334638L;
                                                                                                                                                            var94_59 = EnumHolder135 ^ 69852803786573L;
                                                                                                                                                            var96_60 = EnumHolder135 ^ 31541640916973L;
                                                                                                                                                            ItemUtil10 = EnumHolder135 ^ 27050741441476L;
                                                                                                                                                            var98_61 = (int)(ItemUtil10 >>> 48);
                                                                                                                                                            var99_62 = (int)(ItemUtil10 << 16 >>> 32);
                                                                                                                                                            var100_63 = (int)(ItemUtil10 << 48 >>> 48);
                                                                                                                                                            var101_64 = EnumHolder135 ^ 101978177369167L;
                                                                                                                                                            var103_65 = EnumHolder135 ^ 7827704169563L;
                                                                                                                                                            var105_66 = EnumHolder135 ^ 48531482898150L;
                                                                                                                                                            v10 = EnumHolder135 ^ 29634970325399L;
                                                                                                                                                            var107_67 = (int)(v10 >>> 48);
                                                                                                                                                            var108_68 = (int)(v10 << 16 >>> 32);
                                                                                                                                                            var109_69 = (int)(v10 << 48 >>> 48);
                                                                                                                                                            v11 = EnumHolder135 ^ 24736880564123L;
                                                                                                                                                            var110_70 = (int)(v11 >>> 32);
                                                                                                                                                            var111_71 = (int)(v11 << 32 >>> 48);
                                                                                                                                                            var112_72 = (int)(v11 << 48 >>> 48);
                                                                                                                                                            v12 = EnumHolder135 ^ 127524013856811L;
                                                                                                                                                            var113_73 = (int)(v12 >>> 32);
                                                                                                                                                            var114_74 = (int)(v12 << 32 >>> 48);
                                                                                                                                                            var115_75 = (int)(v12 << 48 >>> 48);
                                                                                                                                                            var116_76 = EnumHolder135 ^ 46853541307767L;
                                                                                                                                                            v13 = EnumHolder135 ^ 90115272057295L;
                                                                                                                                                            var118_77 = (int)(v13 >>> 32);
                                                                                                                                                            var119_78 = (int)(v13 << 32 >>> 48);
                                                                                                                                                            var120_79 = (int)(v13 << 48 >>> 48);
                                                                                                                                                            var121_80 = EnumHolder135 ^ 134605554715810L;
                                                                                                                                                            Intrinsics.checkNotNullParameter(target, (String)AimModuleBase.b("e", (int)11757, (long)(6929831384553378921L ^ a)));
                                                                                                                                                            v14 = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                                                                                                                                                            Intrinsics.checkNotNullParameter(currentRotation, (String)AimModuleBase.b("e", (int)17391, (long)(1032650620784753241L ^ a)));
                                                                                                                                                            var126_81 = v14;
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            v15 = this;
                                                                                                                                                                            if (var126_81 != null) break block103;
                                                                                                                                                                            if (!v15.E(var69_42)) break block104;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NoWhenBranchMatchedException v16) {
                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                        }
                                                                                                                                                                        v17 = this;
                                                                                                                                                                        if (var126_81 != null) break block105;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NoWhenBranchMatchedException v18) {
                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                    }
                                                                                                                                                                    if (v17.z9(var110_70, var111_71, (char)var112_72) != EnumHolder64.BEFORE_RANDOM) break block106;
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v19) {
                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                }
                                                                                                                                                                v20 = currentRotation;
                                                                                                                                                                break block107;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v21) {
                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v17 = this;
                                                                                                                                                    }
                                                                                                                                                    v20 = v17.R((char)var19_13, var20_14, (char)var21_15, currentRotation.M(), currentRotation.C());
                                                                                                                                                }
                                                                                                                                                return v20;
                                                                                                                                            }
                                                                                                                                            v15 = this;
                                                                                                                                        }
                                                                                                                                        var127_82 = v15.V(var26_18, target);
                                                                                                                                        try {
                                                                                                                                            this.u(target, var24_17);
                                                                                                                                            target.setBoundingBox(target.getBoundingBox().expand((double)this.zg(var60_37)));
                                                                                                                                            v22 = InteractUtil.j;
                                                                                                                                            v23 = target;
                                                                                                                                            v24 = currentRotation;
                                                                                                                                            v25 = Aura.B.ho(var73_44) + WatermarkWidget.0f;
                                                                                                                                            v26 = Aura.B.m(var103_65);
                                                                                                                                            if (var126_81 != null) break block108;
                                                                                                                                            if (v26) break block109;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v27) {
                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                        }
                                                                                                                                        v26 = true;
                                                                                                                                        break block108;
                                                                                                                                    }
                                                                                                                                    v26 = false;
                                                                                                                                }
                                                                                                                                var123_83 = v26;
                                                                                                                                var124_84 = v25;
                                                                                                                                var125_85 = v24;
                                                                                                                                var128_86 = v22.G(v23, var90_57, var125_85, var124_84, var123_83);
                                                                                                                                try {
                                                                                                                                    block111: {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                target.setBoundingBox(target.getBoundingBox().expand(-((double)this.zg(var60_37))));
                                                                                                                                                if (var126_81 != null) break block110;
                                                                                                                                                if (!var128_86) break block111;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v28) {
                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                            }
                                                                                                                                            AimModuleBase.O -= this.fR(var11_9);
                                                                                                                                            AimModuleBase.p9 -= this.f5(var47_30);
                                                                                                                                            if (a <= 0L) break block112;
                                                                                                                                            if (var126_81 == null) break block113;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v29) {
                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    AimModuleBase.O += this.W(var105_66);
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v30) {
                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            AimModuleBase.p9 += this.u(var54_34);
                                                                                                                        }
                                                                                                                        AimModuleBase.O = this.e(AimModuleBase.O, RangesKt.rangeTo(this.S(var116_76), 1.0f), var41_27);
                                                                                                                        AimModuleBase.p9 = this.e(AimModuleBase.p9, RangesKt.rangeTo(this.H(var121_80), 1.0f), var41_27);
                                                                                                                    }
                                                                                                                    var129_87 = Math.toDegrees(Math.atan2(var127_82.z - Mc.f(var92_58).getZ(), var127_82.x - Mc.f(var92_58).getX())) - (double)90.0f;
                                                                                                                    var131_88 = -Math.toDegrees(Math.atan2(var127_82.y - (EntityUtil03.R((long)var71_43, (Entity)((Entity)Mc.f((long)var92_58))).y + (double)Mc.f(var92_58).getEyeHeight(Mc.f(var92_58).getPose())), Math.hypot(var127_82.x - Mc.f(var92_58).getX(), var127_82.z - Mc.f(var92_58).getZ())));
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v31 = this.Q((short)var98_61, var99_62, (char)var100_63);
                                                                                                                                if (var126_81 != null) break block114;
                                                                                                                                if (v31 != 0) {
                                                                                                                                }
                                                                                                                                ** GOTO lbl246
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v32) {
                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                            }
                                                                                                                            v31 = AimModuleBase.pr;
                                                                                                                            v33 = var126_81;
                                                                                                                            if (a > 0L) {
                                                                                                                                if (v33 != null) break block114;
                                                                                                                            }
                                                                                                                            ** GOTO lbl255
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v34) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        if (v31 > 0) {
                                                                                                                        }
                                                                                                                        ** GOTO lbl246
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v35) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    v36 = var129_87 + (double)(AimModuleBase.A + this.fT(var52_33) * AimModuleBase.Y);
                                                                                                                    if (a < 0L) break block140;
                                                                                                                    var129_87 = v36;
                                                                                                                    var133_89 = AimModuleBase.pr;
                                                                                                                    try {
                                                                                                                        AimModuleBase.pr = var133_89 + -1;
                                                                                                                        if (var126_81 == null) break block115;
lbl246:
                                                                                                                        // 3 sources

                                                                                                                        v31 = (int)this.zv(var13_10);
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v37) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    v33 = var126_81;
lbl255:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (a >= 0L) {
                                                                                                                        if (v33 != null) break block116;
                                                                                                                        if (v31 == 0) break block115;
                                                                                                                    }
                                                                                                                    ** GOTO lbl268
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v38) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                                v31 = AimModuleBase.pP;
                                                                                                            }
                                                                                                            try {
                                                                                                                v33 = var126_81;
lbl268:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (v33 != null) break block117;
                                                                                                                if (v31 <= 0) break block115;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v39) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                            var129_87 += (double)((AimModuleBase.e += 360.0f / (float)AimModuleBase.p3) * AimModuleBase.pk);
                                                                                                            v31 = AimModuleBase.pP;
                                                                                                        }
                                                                                                        var133_89 = v31;
                                                                                                        AimModuleBase.pP = var133_89 + -1;
                                                                                                    }
                                                                                                    v36 = MathHelper.wrapDegrees((double)(var129_87 - (double)currentRotation.M()));
                                                                                                }
                                                                                                var133_90 = v36;
                                                                                                var135_91 = var131_88 - (double)currentRotation.C();
                                                                                                var137_92 = (double)this.R((char)var75_45, var76_46, RangesKt.rangeTo(this.M(var96_60), this.l(var113_73, (char)var114_74, var115_75)), false, var77_47) * ((Number)this.h(var118_77, (char)var119_78, var120_79).B().invoke(Double.valueOf(AimModuleBase.O))).doubleValue();
                                                                                                var139_93 = (double)this.R((char)var75_45, var76_46, RangesKt.rangeTo(this.zB((char)var107_67, var108_68, (short)var109_69), this.zh(var101_64)), false, var77_47) * ((Number)this.zp(var94_59).B().invoke(Double.valueOf(AimModuleBase.p9))).doubleValue();
                                                                                                var141_94 = (float)this.a((short)var82_50, var83_51, Math.abs(var133_90), RangesKt.rangeTo(0.0, var137_92), (char)var84_52);
                                                                                                var142_95 = (float)this.a((short)var82_50, var83_51, Math.abs(var135_91), RangesKt.rangeTo(0.0, var139_93), (char)var84_52);
                                                                                                try {
                                                                                                    v40 = currentRotation.M();
                                                                                                    v41 = var133_90 > 0.0 ? var141_94 : -var141_94;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v42) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                var143_96 = v40 + v41;
                                                                                                try {
                                                                                                    v43 = currentRotation.C();
                                                                                                    v44 = var135_91 > 0.0 ? var142_95 : -var142_95;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v45) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                var144_97 = v43 + v44;
                                                                                                var145_98 = this.R((char)var19_13, var20_14, (char)var21_15, var143_96, var144_97);
                                                                                                var143_96 = var145_98.M();
                                                                                                var144_97 = var145_98.C();
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v46 = this.Q((short)var98_61, var99_62, (char)var100_63);
                                                                                                                    if (var126_81 != null) break block118;
                                                                                                                    if (v46 == 0) break block119;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v47) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                                cfr_temp_0 = var141_94 - this.zm(var64_39);
                                                                                                                v46 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                                                if (var126_81 != null) break block118;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v48) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                            if (v46 <= 0) break block119;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v49) {
                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                        }
                                                                                                        v46 = AimModuleBase.pr;
                                                                                                        if (var126_81 != null) break block118;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v50) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                    if (v46 > 0) break block119;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v51) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                var146_99 = AimModuleBase.C;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                AimModuleBase.C = var146_99 + 1;
                                                                                                                AimModuleBase.A = 0.0f;
                                                                                                                v46 = AimModuleBase.C;
                                                                                                                v52 = var126_81;
                                                                                                                if (a >= 0L) {
                                                                                                                    if (v52 != null) break block118;
                                                                                                                    if (v46 < this.s(var87_54, (char)var88_55, var89_56)) break block119;
                                                                                                                }
                                                                                                                ** GOTO lbl400
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v53) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                            AimModuleBase.C = 0;
                                                                                                            AimModuleBase.pr = ReflectionUtil69.l(new IntRange(this.p((short)var6_5, var7_6, (short)var8_7), this.zF(var58_36)), false, WatermarkWidget, null, var39_26);
                                                                                                            v54 = var143_96 - currentRotation.M();
                                                                                                            if (var126_81 != null) break block120;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v55) {
                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                        }
                                                                                                        if (!(v54 > 0.0f)) break block121;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v56) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                    v54 = 1.0f;
                                                                                                    break block120;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v57) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                            }
                                                                                            v54 = -1.0f;
                                                                                        }
                                                                                        AimModuleBase.Y = v54;
                                                                                    }
                                                                                    v46 = this.zT(var43_28);
                                                                                }
                                                                                try {
                                                                                    v52 = var126_81;
lbl400:
                                                                                    // WatermarkWidget sources

                                                                                    if (v52 != null) break block122;
                                                                                    if (v46 == 0) break block123;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v58) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                var146_99 = AimModuleBase.a;
                                                                                try {
                                                                                    try {
                                                                                        AimModuleBase.a = var146_99 + 1;
                                                                                        v46 = var146_99;
                                                                                        v59 = var126_81;
                                                                                        if (a >= 0L) {
                                                                                            if (v59 != null) break block122;
                                                                                            if (v46 <= AimModuleBase.z) break block123;
                                                                                        }
                                                                                        ** GOTO lbl437
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v60) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    AimModuleBase.z = ReflectionUtil69.l(new IntRange(this.zC(var85_53), this.z(var80_49)), false, WatermarkWidget, null, var39_26);
                                                                                    AimModuleBase.a = 0;
                                                                                    AimModuleBase.W = ReflectionUtil69.l(new IntRange(this.x(var22_16), this.P(var28_19)), false, WatermarkWidget, null, var39_26);
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v61) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                            }
                                                                            v46 = this.zT(var43_28);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    v59 = var126_81;
lbl437:
                                                                                    // WatermarkWidget sources

                                                                                    if (v59 != null) break block124;
                                                                                    if (v46 == 0) break block125;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v62) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                v46 = AimModuleBase.W;
                                                                                if (a <= 0L || var126_81 != null) break block124;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v63) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            if (v46 <= 0) break block125;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v64) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        var146_99 = AimModuleBase.W;
                                                                        AimModuleBase.W = var146_99 + -1;
                                                                        var143_96 += (var144_97 -= this.R((char)var75_45, var76_46, RangesKt.rangeTo(this.i(var32_21), this.fs((char)var66_40, var67_41)), true, var77_47)) * 0.1f;
                                                                    }
                                                                    try {
                                                                        v65 = this;
                                                                        if (var126_81 != null) break block126;
                                                                        v46 = (int)v65.zK(var34_22);
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v66) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                }
                                                                try {
                                                                    if (a > 0L) {
                                                                        if (v46 == 0) break block127;
                                                                        v46 = AimModuleBase.pV;
                                                                    }
                                                                    if (v46 < 0) break block127;
                                                                }
                                                                catch (NoWhenBranchMatchedException v67) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                var146_100 = (Pair)((List)AimModuleBase.p_.get(AimModuleBase.d)).get(4 - AimModuleBase.pV);
                                                                var143_96 += (float)((Number)var146_100.getFirst()).doubleValue();
                                                                var144_97 += (float)((Number)var146_100.getSecond()).doubleValue();
                                                                var147_103 = AimModuleBase.pV;
                                                                AimModuleBase.pV = var147_103 + -1;
                                                            }
                                                            v65 = this;
                                                        }
                                                        if (v65.m(var62_38) == EnumHolder50.OFF) break block138;
                                                        var146_101 = currentRotation.M() - var143_96;
                                                        var147_104 = currentRotation.C() - var144_97;
                                                        var148_105 = this.y(var49_31, var51_32);
                                                        var149_106 = Math.abs(var146_101);
                                                        try {
                                                            try {
                                                                cfr_tempFixall = 0.0f - var149_106;
                                                                v68 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                v69 = var126_81;
                                                                if (a >= 0L) {
                                                                    if (v69 != null) break block128;
                                                                    if (v68 > 0) break block129;
                                                                }
                                                                ** GOTO lbl518
                                                            }
                                                            catch (NoWhenBranchMatchedException v70) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            v68 = var149_106 == var148_105 ? 0 : (var149_106 < var148_105 ? -1 : 1);
                                                        }
                                                        catch (NoWhenBranchMatchedException v71) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v69 = var126_81;
lbl518:
                                                            // WatermarkWidget sources

                                                            if (v69 != null) break block130;
                                                            if (v68 > 0) break block131;
                                                        }
                                                        catch (NoWhenBranchMatchedException v72) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        v68 = 1;
                                                        break block130;
                                                    }
                                                    catch (NoWhenBranchMatchedException v73) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                v68 = 0;
                                                break block130;
                                            }
                                            v68 = 0;
                                        }
                                        try {
                                            try {
                                                if (a > 0L) {
                                                    if (v68 == 0) break block132;
                                                    if (this.m(var62_38) != EnumHolder50.REMOVE) break block133;
                                                }
                                                ** GOTO lbl564
                                            }
                                            catch (NoWhenBranchMatchedException v74) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v75 = currentRotation.M();
                                        }
                                        catch (NoWhenBranchMatchedException v76) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    v75 = currentRotation.M() + ReflectionUtil69.h(var9_8, RangesKt.rangeTo(this.U((short)var36_23, var37_24, (char)var38_25), this.fV(var17_12)), false, WatermarkWidget, null);
                                    var143_96 = v75;
                                }
                                var148_105 = this.y(var49_31, var51_32);
                                var149_106 = Math.abs(var147_104);
                                try {
                                    try {
                                        cfr_temp_2 = 0.0f - var149_106;
                                        v68 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
lbl564:
                                        // WatermarkWidget sources

                                        v77 = var126_81;
                                        if (a > 0L) {
                                            if (v77 != null) break block134;
                                            if (v68 > 0) break block135;
                                        }
                                        ** GOTO lbl584
                                    }
                                    catch (NoWhenBranchMatchedException v78) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    v68 = var149_106 == var148_105 ? 0 : (var149_106 < var148_105 ? -1 : 1);
                                }
                                catch (NoWhenBranchMatchedException v79) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                try {
                                    v77 = var126_81;
lbl584:
                                    // WatermarkWidget sources

                                    if (v77 != null) break block136;
                                    if (v68 > 0) break block137;
                                }
                                catch (NoWhenBranchMatchedException v80) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                v68 = 1;
                                break block136;
                            }
                            catch (NoWhenBranchMatchedException v81) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        v68 = 0;
                        break block136;
                    }
                    v68 = 0;
                }
                try {
                    try {
                        if (a >= 0L) {
                            if (v68 == 0) break block138;
                            if (this.m(var62_38) != EnumHolder50.REMOVE) break block139;
                        }
                        ** GOTO lbl626
                    }
                    catch (NoWhenBranchMatchedException v82) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v83 = currentRotation.C();
                }
                catch (NoWhenBranchMatchedException v84) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            v83 = currentRotation.C() + ReflectionUtil69.h(var9_8, RangesKt.rangeTo(this.U((short)var36_23, var37_24, (char)var38_25), this.fV(var17_12)), false, WatermarkWidget, null);
            var144_97 = v83;
        }
        try {
            v68 = Mc.f(var92_58).getBoundingBox().intersects(target.getBoundingBox());
lbl626:
            // WatermarkWidget sources

            v85 = v68 != 0 ? new Rotation(var143_96, this.e(var144_97, RangesKt.rangeTo(this.a(var78_48), this.z_(var45_29)), var41_27), var15_11, false, null, (int)AimModuleBase.c("y", (int)3378, (long)(2300228872234719102L ^ a)), null) : new Rotation(var143_96, this.e(var144_97, RangesKt.rangeTo(this.zR(var30_20), this.zS(var56_35)), var41_27), var15_11, false, null, (int)AimModuleBase.c("y", (int)3378, (long)(2300228872234719102L ^ a)), null);
        }
        catch (NoWhenBranchMatchedException v86) {
            throw new NoWhenBranchMatchedException();
        }
        var146_102 = v85;
        return var146_102;
    }

    private final boolean E(long l10) {
        int n10;
        block6: {
            block7: {
                long l11 = (l10 = ReflectionUtil17 ^ l10) ^ 0x1ACECC78571DL;
                int n11 = (int)(l11 >>> 48);
                int n12 = (int)(l11 << 16 >>> 48);
                int n13 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)5215500062922333076L, (long)l10);
                try {
                    n10 = this.zY((short)n11, (char)n12, n13);
                    if (callSite != null) break block6;
                    if (n10 == 0) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                int n14 = u;
                try {
                    try {
                        n10 = u = n14 + -1;
                        if (callSite != null) break block6;
                        if (n10 <= 0) break block7;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return true;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    /*
     * Exception decompiling
     */
    private final Rotation R(char var1Fixall, int var2_2, char var3_3, float var4_4, float var5_5) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[CASE]], but top level block is WatermarkWidget[TRYBLOCK]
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

    private final float R(char c10, int n10, ClosedRange closedRange, boolean bl2, int n11) {
        EnumHolder136 v52;
        long l10;
        block13: {
            block14: {
                CallSite callSite;
                long l11;
                long l12;
                block10: {
                    EnumHolder136 v53;
                    block11: {
                        block12: {
                            long l13;
                            long l14 = l13 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ ReflectionUtil17;
                            l10 = l14 ^ 0x7D88C7A3A433L;
                            l12 = l14 ^ 0x63C1DE8DCEF3L;
                            l11 = l14 ^ 0x2689D70FC18AL;
                            long l15 = l14 ^ 0x5D2B7CEB370CL;
                            callSite = ReflectionInterop.a("A", (long)-5885599387785052761L, (long)l13);
                            try {
                                try {
                                    try {
                                        if (!bl2) break block10;
                                        v53 = this.J(l15);
                                        if (callSite != null) break block11;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (v53 != EnumHolder136.FLAT) break block12;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                return ReflectionUtil69.h(l12, closedRange, false, WatermarkWidget, null);
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        v53 = closedRange.getStart();
                    }
                    return ((Number)((Object)v53)).floatValue() + (((Number)closedRange.getEndInclusive()).floatValue() - ((Number)closedRange.getStart()).floatValue()) * this.e(((float)ReflectionUtil69.S() + 3.0f) / 6.0f, RangesKt.rangeTo(0.0f, 1.0f), l10);
                }
                try {
                    try {
                        v52 = this.zj(l11);
                        if (callSite != null) break block13;
                        if (v52 != EnumHolder136.FLAT) break block14;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return ReflectionUtil69.h(l12, closedRange, false, WatermarkWidget, null);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            v52 = closedRange.getStart();
        }
        return ((Number)((Object)v52)).floatValue() + (((Number)closedRange.getEndInclusive()).floatValue() - ((Number)closedRange.getStart()).floatValue()) * this.e(((float)ReflectionUtil69.S() + 3.0f) / 6.0f, RangesKt.rangeTo(0.0f, 1.0f), l10);
    }

    /*
     * Exception decompiling
     */
    @Override
    @NotNull
    public Vec3d V(long a, @NotNull Entity target) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 4[SWITCH]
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

    public final double a(short a10, int a11, double $this$safeCoerce, @NotNull ClosedFloatingPointRange range, char a12) {
        double d10;
        block15: {
            double d11;
            double d12;
            block13: {
                CallSite callSite;
                block14: {
                    double d13;
                    block11: {
                        block12: {
                            long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ ReflectionUtil17;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-2918612248566643574L, (long)l10);
                            Intrinsics.checkNotNullParameter(range, (String)((Object)AimModuleBase.b("e", (int)713, (long)(0x10A7337DDD6746D8L ^ l10))));
                            d13 = ((Number)range.getStart()).doubleValue();
                            callSite = callSite2;
                            d12 = ((Number)range.getEndInclusive()).doubleValue();
                            try {
                                d11 = d13 == d12 ? 0 : (d13 > d12 ? 1 : -1);
                                if (callSite != null) break block11;
                                if (d11 <= 0) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            double d14 = d12;
                            d12 = d13;
                            d13 = d14;
                        }
                        d11 = $this$safeCoerce == d13 ? 0 : ($this$safeCoerce < d13 ? -1 : 1);
                    }
                    try {
                        try {
                            if (a11 < 0 || callSite != null) break block13;
                            if (d11 >= 0) break block14;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return d13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    d10 = $this$safeCoerce;
                    if (callSite != null) break block15;
                    double d15 = d10 - d12;
                    d11 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (d11 > 0) {
                    return d12;
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            d10 = $this$safeCoerce;
        }
        return d10;
    }

    public final float e(float $this$safeCoerce, @NotNull ClosedFloatingPointRange range, long a10) {
        float f10;
        block15: {
            float f11;
            float f12;
            block13: {
                CallSite callSite;
                block14: {
                    float f13;
                    block11: {
                        block12: {
                            a10 = ReflectionUtil17 ^ a10;
                            Intrinsics.checkNotNullParameter(range, (String)((Object)AimModuleBase.b("e", (int)713, (long)(0x10A7426FE682CBB0L ^ a10))));
                            f13 = ((Number)range.getStart()).floatValue();
                            f12 = ((Number)range.getEndInclusive()).floatValue();
                            callSite = ReflectionInterop.a("A", (long)6491781141672053218L, (long)a10);
                            try {
                                f11 = f13 == f12 ? 0 : (f13 > f12 ? 1 : -1);
                                if (callSite != null) break block11;
                                if (f11 <= 0) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            float f14 = f12;
                            f12 = f13;
                            f13 = f14;
                        }
                        f11 = $this$safeCoerce == f13 ? 0 : ($this$safeCoerce < f13 ? -1 : 1);
                    }
                    try {
                        try {
                            if (a10 < 0L || callSite != null) break block13;
                            if (f11 >= 0) break block14;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return f13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    f10 = $this$safeCoerce;
                    if (callSite != null) break block15;
                    float f15 = f10 - f12;
                    f11 = f15 == 0.0f ? 0 : (f15 > 0.0f ? 1 : -1);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (f11 > 0) {
                    return f12;
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            f10 = $this$safeCoerce;
        }
        return f10;
    }

    public final int u(int $this$safeCoerce, @NotNull IntRange range, short a10, long a11) {
        int n10;
        block15: {
            int n11;
            int n12;
            block13: {
                CallSite callSite;
                block14: {
                    int n13;
                    block11: {
                        block12: {
                            long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ ReflectionUtil17;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-1946045200812280053L, (long)l10);
                            Intrinsics.checkNotNullParameter(range, (String)((Object)AimModuleBase.b("e", (int)9378, (long)(0x781CC370679C53F8L ^ l10))));
                            callSite = callSite2;
                            n13 = range.getStart();
                            n12 = range.getEndInclusive();
                            try {
                                n10 = n13;
                                n11 = n12;
                                if (callSite != null) break block11;
                                if (n10 <= n11) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            int n14 = n12;
                            n12 = n13;
                            n13 = n14;
                        }
                        n10 = $this$safeCoerce;
                        n11 = n13;
                    }
                    try {
                        try {
                            if (a10 < 0 || callSite != null) break block13;
                            if (n10 >= n11) break block14;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return n13;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    n10 = $this$safeCoerce;
                    if (callSite != null) break block15;
                    n11 = n12;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (n10 > n11) {
                    return n12;
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            n10 = $this$safeCoerce;
        }
        return n10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void z2(long var1Fixall) {
        block31: {
            block32: {
                block30: {
                    block28: {
                        block29: {
                            block24: {
                                block25: {
                                    block27: {
                                        block26: {
                                            EnumHolder135 = var1Fixall = AimModuleBase.bb ^ var1Fixall;
                                            Proxy = EnumHolder135 ^ 39598184391727L;
                                            var3_2 = (int)(Proxy >>> 48);
                                            var4_3 = (int)(Proxy << 16 >>> 32);
                                            var5_4 = (int)(Proxy << 48 >>> 48);
                                            var6_5 = EnumHolder135 ^ 113970081330746L;
                                            var8_6 = EnumHolder135 ^ 20062968215634L;
                                            var10_7 = EnumHolder135 ^ 20972511776499L;
                                            var12_8 = EnumHolder135 ^ 137722960207760L;
                                            var14_9 = EnumHolder135 ^ 53677320855837L;
                                            var16_10 = EnumHolder135 ^ 65374632765246L;
                                            var18_11 = EnumHolder135 ^ 14862230220992L;
                                            ShaderManager = EnumHolder135 ^ 76369891846900L;
                                            var20_12 = (int)(ShaderManager >>> 48);
                                            var21_13 = (int)(ShaderManager << 16 >>> 48);
                                            var22_14 = (int)(ShaderManager << 32 >>> 32);
                                            var23_15 = EnumHolder135 ^ 89219932131988L;
                                            var25_16 = EnumHolder135 ^ 91759294312008L;
                                            var27_17 = EnumHolder135 ^ 71087159616416L;
                                            Internal36 = EnumHolder135 ^ 96789506814593L;
                                            var29_18 = (int)(Internal36 >>> 48);
                                            var30_19 = (int)(Internal36 << 16 >>> 32);
                                            var31_20 = (int)(Internal36 << 48 >>> 48);
                                            var32_21 = ReflectionInterop.a("A", (long)8469144543130642045L, (long)var1Fixall);
                                            try {
                                                try {
                                                    ReflectionUtil156 = this.zv(var14_9);
                                                    if (var32_21 != null) break block24;
                                                    if (ReflectionUtil156 == 0) break block25;
                                                }
                                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                ReflectionUtil156 = ReflectionUtil69.l(new IntRange(0, (int)AimModuleBase.c("y", (int)13494, (long)(2280549593436713471L ^ var1Fixall))), false, WatermarkWidget, null, var18_11);
                                                EnumHolder137 = var32_21;
                                                if (var1Fixall > 0L) {
                                                    if (EnumHolder137 != null) break block24;
                                                }
                                                ** GOTO lbl79
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            try {
                                                try {
                                                    RenderUtil08 /* !! */  = AimModuleBase.c("y", (int)17623, (long)(7661644361861824928L ^ var1Fixall)) - this.zk(var16_10);
                                                    if (var1Fixall > 0L) {
                                                        if (ReflectionUtil156 < RenderUtil08 /* !! */ ) break block25;
                                                        AimModuleBase.pP = AimModuleBase.p3 = ReflectionUtil69.l(new IntRange((int)AimModuleBase.c("y", (int)25392, (long)(2995073863586227748L ^ var1Fixall)), (int)AimModuleBase.c("y", (int)6584, (long)(700292300824960135L ^ var1Fixall))), false, WatermarkWidget, null, var18_11);
                                                        ItemUtil10 = Mc.f((long)var6_5).age;
                                                        RenderUtil08 /* !! */  = (reference)WatermarkWidget;
                                                    }
                                                    if (ItemUtil10 % RenderUtil08 /* !! */  != false) break block26;
                                                }
                                                catch (NoWhenBranchMatchedException v10) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v11 = -1.0f;
                                                break block27;
                                            }
                                            catch (NoWhenBranchMatchedException v12) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        v11 = 1.0f;
                                    }
                                    AimModuleBase.pk = v11;
                                }
                                ReflectionUtil156 = this.zK(var12_8);
                            }
                            try {
                                try {
                                    EnumHolder137 = var32_21;
lbl79:
                                    // WatermarkWidget sources

                                    if (var1Fixall >= 0L) {
                                        if (EnumHolder137 != null) break block28;
                                        if (ReflectionUtil156 == 0) break block29;
                                    }
                                    ** GOTO lbl101
                                }
                                catch (NoWhenBranchMatchedException v13) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                AimModuleBase.pV = (int)AimModuleBase.c("y", (int)13802, (long)(736523406792126592L ^ var1Fixall));
                                AimModuleBase.d = ReflectionUtil69.l(new IntRange(0, 4), false, WatermarkWidget, null, var18_11);
                            }
                            catch (NoWhenBranchMatchedException v14) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        ReflectionUtil156 = this.zY((short)var20_12, (char)var21_13, var22_14);
                    }
                    try {
                        try {
                            EnumHolder137 = var32_21;
lbl101:
                            // WatermarkWidget sources

                            if (var1Fixall > 0L) {
                                if (EnumHolder137 != null) break block30;
                                if (ReflectionUtil156 == 0) break block31;
                            }
                            ** GOTO lbl120
                        }
                        catch (NoWhenBranchMatchedException v15) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ReflectionUtil156 = ReflectionUtil69.l(new IntRange(0, (int)AimModuleBase.c("y", (int)17623, (long)(7661644361861824928L ^ var1Fixall))), false, WatermarkWidget, null, var18_11);
                    }
                    catch (NoWhenBranchMatchedException v16) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        EnumHolder137 = var32_21;
lbl120:
                        // WatermarkWidget sources

                        if (EnumHolder137 != null) break block32;
                        if (ReflectionUtil156 < AimModuleBase.c("y", (int)17623, (long)(7661644361861824928L ^ var1Fixall)) - this.zz((char)var3_2, var4_3, var5_4)) break block31;
                    }
                    catch (NoWhenBranchMatchedException v17) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ReflectionUtil156 = ReflectionUtil69.l(new IntRange(this.c(var25_16), this.fU(var27_17)), false, WatermarkWidget, null, var18_11);
                }
                catch (NoWhenBranchMatchedException v18) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            AimModuleBase.u = ReflectionUtil156;
        }
        var33_22 = 0.3 - (double)this.zO(var23_15) / WatermarkWidget.0;
        var35_23 = 1.81 - (double)this.zy(var8_6) / WatermarkWidget.0;
        var37_24 = RangesKt.rangeTo(-var33_22, var33_22);
        var38_25 = RangesKt.rangeTo(0.0, var35_23);
        AimModuleBase.pM = new Vec3d(this.a((short)var29_18, var30_19, ReflectionUtil69.g(var37_24, false, WatermarkWidget, null, var10_7), RangesKt.rangeTo(-0.3, 0.3), (char)var31_20), this.a((short)var29_18, var30_19, ReflectionUtil69.g(var38_25, false, WatermarkWidget, null, var10_7), RangesKt.rangeTo(0.0, 1.81), (char)var31_20), this.a((short)var29_18, var30_19, ReflectionUtil69.g(var37_24, false, WatermarkWidget, null, var10_7), RangesKt.rangeTo(-0.3, 0.3), (char)var31_20));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void u(@NotNull Entity target, long a) {
        block85: {
            block83: {
                block82: {
                    block84: {
                        block81: {
                            block79: {
                                block78: {
                                    block80: {
                                        block77: {
                                            block75: {
                                                block74: {
                                                    block76: {
                                                        block73: {
                                                            block71: {
                                                                block72: {
                                                                    block69: {
                                                                        block70: {
                                                                            block67: {
                                                                                block68: {
                                                                                    block65: {
                                                                                        block66: {
                                                                                            block63: {
                                                                                                block64: {
                                                                                                    block61: {
                                                                                                        block62: {
                                                                                                            block59: {
                                                                                                                block60: {
                                                                                                                    EnumHolder135 = a = AimModuleBase.bb ^ a;
                                                                                                                    var4_3 = EnumHolder135 ^ 113966769494784L;
                                                                                                                    var6_4 = EnumHolder135 ^ 112368258333471L;
                                                                                                                    Proxy = EnumHolder135 ^ 121514401250069L;
                                                                                                                    var8_5 = (int)(Proxy >>> 48);
                                                                                                                    var9_6 = (int)(Proxy << 16 >>> 32);
                                                                                                                    var10_7 = (int)(Proxy << 48 >>> 48);
                                                                                                                    Intrinsics.checkNotNullParameter(target, (String)AimModuleBase.b("e", (int)5959, (long)(4302689131464079566L ^ a)));
                                                                                                                    var12_8 = 0.003;
                                                                                                                    var14_9 = 0.03;
                                                                                                                    var16_10 = 0.001;
                                                                                                                    var18_11 = 0.03;
                                                                                                                    var20_12 = this.zO(var4_3);
                                                                                                                    var22_13 = target.getBoundingBox().getLengthX();
                                                                                                                    var24_14 = target.getBoundingBox().getLengthY();
                                                                                                                    var26_15 = target.getBoundingBox().getLengthZ();
                                                                                                                    var11_16 = ReflectionInterop.a("A", (long)4331412348266754025L, (long)a);
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            ShaderManager = AimModuleBase.po;
                                                                                                                            if (var11_16 != null) break block59;
                                                                                                                            if (!Intrinsics.areEqual(ShaderManager, Vec3d.ZERO)) break block60;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException Internal36) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        AimModuleBase.po = new Vec3d(ReflectionUtil69.H(-var20_12, var20_12, false, var6_4, 4, null), ReflectionUtil69.H(-var20_12, var20_12, false, var6_4, 4, null), ReflectionUtil69.H(-var20_12, var20_12, false, var6_4, 4, null));
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                }
                                                                                                                ShaderManager = AimModuleBase.po;
                                                                                                            }
                                                                                                            var28_17 = ShaderManager.x;
                                                                                                            var30_18 = AimModuleBase.po.y;
                                                                                                            var32_19 = AimModuleBase.po.z;
                                                                                                            try {
                                                                                                                cfr_temp_0 = AimModuleBase.K.x - (var22_13 - var20_12) / (double)WatermarkWidget.0f;
                                                                                                                EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                                EnumHolder137 = var11_16;
                                                                                                                if (a > 0L) {
                                                                                                                    if (EnumHolder137 != null) break block61;
                                                                                                                    if (EnumHolder136 < 0) break block62;
                                                                                                                }
                                                                                                                ** GOTO lbl61
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                            var28_17 = -ReflectionUtil69.H(var12_8, var14_9, false, var6_4, 4, null);
                                                                                                        }
                                                                                                        EnumHolder136 = (cfr_tempFixall = AimModuleBase.K.x - -(var22_13 - var20_12) / (double)WatermarkWidget.0f) == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                    }
                                                                                                    try {
                                                                                                        EnumHolder137 = var11_16;
lbl61:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (a > 0L) {
                                                                                                            if (EnumHolder137 != null) break block63;
                                                                                                            if (EnumHolder136 > 0) break block64;
                                                                                                        }
                                                                                                        ** GOTO lbl76
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                    var28_17 = ReflectionUtil69.H(var12_8, var14_9, false, var6_4, 4, null);
                                                                                                }
                                                                                                EnumHolder136 = (cfr_temp_2 = AimModuleBase.K.y - var24_14) == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                                            }
                                                                                            try {
                                                                                                EnumHolder137 = var11_16;
lbl76:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > 0L) {
                                                                                                    if (EnumHolder137 != null) break block65;
                                                                                                    if (EnumHolder136 < 0) break block66;
                                                                                                }
                                                                                                ** GOTO lbl91
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            var30_18 = -ReflectionUtil69.H(var16_10, var18_11, false, var6_4, 4, null);
                                                                                        }
                                                                                        EnumHolder136 = (cfr_temp_3 = AimModuleBase.K.y - var20_12) == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                    }
                                                                                    try {
                                                                                        EnumHolder137 = var11_16;
lbl91:
                                                                                        // WatermarkWidget sources

                                                                                        if (a > 0L) {
                                                                                            if (EnumHolder137 != null) break block67;
                                                                                            if (EnumHolder136 > 0) break block68;
                                                                                        }
                                                                                        ** GOTO lbl106
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v10) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    var30_18 = ReflectionUtil69.H(var16_10, var18_11, false, var6_4, 4, null);
                                                                                }
                                                                                EnumHolder136 = (cfr_temp_4 = AimModuleBase.K.z - (var26_15 - var20_12) / (double)WatermarkWidget.0f) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                                            }
                                                                            try {
                                                                                EnumHolder137 = var11_16;
lbl106:
                                                                                // WatermarkWidget sources

                                                                                if (a >= 0L) {
                                                                                    if (EnumHolder137 != null) break block69;
                                                                                    if (EnumHolder136 < 0) break block70;
                                                                                }
                                                                                ** GOTO lbl121
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v11) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            var32_19 = -ReflectionUtil69.H(var12_8, var14_9, false, var6_4, 4, null);
                                                                        }
                                                                        EnumHolder136 = (cfr_temp_5 = AimModuleBase.K.z - -(var26_15 - var20_12) / (double)WatermarkWidget.0f) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                                    }
                                                                    try {
                                                                        EnumHolder137 = var11_16;
lbl121:
                                                                        // WatermarkWidget sources

                                                                        if (a > 0L) {
                                                                            if (EnumHolder137 != null) break block71;
                                                                            if (EnumHolder136 > 0) break block72;
                                                                        }
                                                                        ** GOTO lbl137
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v12) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    var32_19 = ReflectionUtil69.H(var12_8, var14_9, false, var6_4, 4, null);
                                                                }
                                                                EnumHolder136 = (cfr_temp_6 = -0.03 - var28_17) == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                            }
                                                            try {
                                                                try {
                                                                    EnumHolder137 = var11_16;
lbl137:
                                                                    // WatermarkWidget sources

                                                                    if (a >= 0L) {
                                                                        if (EnumHolder137 != null) break block73;
                                                                        if (EnumHolder136 > 0) break block74;
                                                                    }
                                                                    ** GOTO lbl157
                                                                }
                                                                catch (NoWhenBranchMatchedException v13) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                cfr_temp_7 = var28_17 - 0.03;
                                                                EnumHolder136 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                                            }
                                                            catch (NoWhenBranchMatchedException v14) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                EnumHolder137 = var11_16;
lbl157:
                                                                // WatermarkWidget sources

                                                                if (EnumHolder137 != null) break block75;
                                                                if (EnumHolder136 > 0) break block76;
                                                            }
                                                            catch (NoWhenBranchMatchedException v15) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            EnumHolder136 = (double)true;
                                                            break block75;
                                                        }
                                                        catch (NoWhenBranchMatchedException v16) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    EnumHolder136 = (double)false;
                                                    break block75;
                                                }
                                                EnumHolder136 = (double)false;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        block86: {
                                                            if (a <= 0L) break block86;
                                                            if (EnumHolder136 != false) ** GOTO lbl284
                                                            cfr_temp_8 = -0.03 - var30_18;
                                                            EnumHolder136 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1);
                                                        }
                                                        v17 = var11_16;
                                                        if (a > 0L) {
                                                            if (v17 != null) break block77;
                                                        }
                                                        ** GOTO lbl210
                                                    }
                                                    catch (NoWhenBranchMatchedException v18) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (EnumHolder136 > 0) break block78;
                                                }
                                                catch (NoWhenBranchMatchedException v19) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                cfr_temp_9 = var30_18 - 0.03;
                                                EnumHolder136 = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 < 0.0 ? -1 : 1);
                                            }
                                            catch (NoWhenBranchMatchedException v20) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        try {
                                            try {
                                                v17 = var11_16;
lbl210:
                                                // WatermarkWidget sources

                                                if (v17 != null) break block79;
                                                if (EnumHolder136 > 0) break block80;
                                            }
                                            catch (NoWhenBranchMatchedException v21) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            EnumHolder136 = (double)true;
                                            break block79;
                                        }
                                        catch (NoWhenBranchMatchedException v22) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    EnumHolder136 = (double)false;
                                    break block79;
                                }
                                EnumHolder136 = (double)false;
                            }
                            try {
                                try {
                                    try {
                                        block87: {
                                            if (a < 0L) break block87;
                                            if (EnumHolder136 != false) ** GOTO lbl284
                                            cfr_temp_10 = -0.03 - var32_19;
                                            EnumHolder136 = cfr_temp_10 == 0.0 ? 0 : (cfr_temp_10 < 0.0 ? -1 : 1);
                                        }
                                        v23 = var11_16;
                                        if (a >= 0L) {
                                            if (v23 != null) break block81;
                                        }
                                        ** GOTO lbl263
                                    }
                                    catch (NoWhenBranchMatchedException v24) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (EnumHolder136 > 0) break block82;
                                }
                                catch (NoWhenBranchMatchedException v25) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                cfr_temp_11 = var32_19 - 0.03;
                                EnumHolder136 = cfr_temp_11 == 0.0 ? 0 : (cfr_temp_11 < 0.0 ? -1 : 1);
                            }
                            catch (NoWhenBranchMatchedException v26) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            try {
                                v23 = var11_16;
lbl263:
                                // WatermarkWidget sources

                                if (v23 != null) break block83;
                                if (EnumHolder136 > 0) break block84;
                            }
                            catch (NoWhenBranchMatchedException v27) {
                                throw new NoWhenBranchMatchedException();
                            }
                            EnumHolder136 = (double)true;
                            break block83;
                        }
                        catch (NoWhenBranchMatchedException v28) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    EnumHolder136 = (double)false;
                    break block83;
                }
                EnumHolder136 = (double)false;
            }
            try {
                if (EnumHolder136 == false) break block85;
lbl284:
                // 3 sources

                AimModuleBase.po = new Vec3d(ReflectionUtil69.H(-var20_12, var20_12, false, var6_4, 4, null), ReflectionUtil69.H(-var20_12, var20_12, false, var6_4, 4, null), ReflectionUtil69.H(-var20_12, var20_12, false, var6_4, 4, null));
            }
            catch (NoWhenBranchMatchedException v29) {
                throw new NoWhenBranchMatchedException();
            }
        }
        try {
            AimModuleBase.po = new Vec3d(var28_17, var30_18, var32_19);
            v30 = AimModuleBase.K.add(AimModuleBase.po);
            Intrinsics.checkNotNullExpressionValue(v30, (String)AimModuleBase.b("e", (int)4714, (long)(7459806658140388643L ^ a)));
            AimModuleBase.K = v30;
            AimModuleBase.K = new Vec3d(this.a((short)var8_5, var9_6, AimModuleBase.K.x, RangesKt.rangeTo(-var22_13, var22_13), (char)var10_7), this.a((short)var8_5, var9_6, AimModuleBase.K.y, RangesKt.rangeTo(0.0, var24_14), (char)var10_7), this.a((short)var8_5, var9_6, AimModuleBase.K.z, RangesKt.rangeTo(-var26_15, var26_15), (char)var10_7));
            AimModuleBase.K.add(ReflectionUtil69.H(-0.03, 0.03, false, var6_4, 4, null), 0.0, ReflectionUtil69.H(-0.03, 0.03, false, var6_4, 4, null));
            if (a >= 0L && ReflectionInterop.a("A", (long)4356063797988833561L, (long)a) == null) {
                ReflectionInterop.a("A", "l9z6N", (long)4363121211966805747L, (long)a);
            }
        }
        catch (NoWhenBranchMatchedException v31) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private static final boolean C() {
        long l10 = ReflectionUtil17 ^ 0x1DA13104E444L;
        long l11 = l10 ^ 0x20DAFD60E6CAL;
        return s.k(l11);
    }

    private static final boolean g() {
        long l10 = ReflectionUtil17 ^ 0x32B7792C2CA5L;
        long l11 = l10 ^ 0xFCCB5482E2BL;
        return s.k(l11);
    }

    private static final boolean D() {
        long l10 = ReflectionUtil17 ^ 0x1FE476F2DABDL;
        long l11 = l10 ^ 0x229FBA96D833L;
        return s.k(l11);
    }

    private static final boolean L() {
        long l10 = ReflectionUtil17 ^ 0x19A9034364B9L;
        long l11 = l10 ^ 0x24D2CF276637L;
        return s.k(l11);
    }

    private static final boolean zI() {
        long l10 = ReflectionUtil17 ^ 0x2D27192E4F08L;
        long l11 = l10 ^ 0x105CD54A4D86L;
        return s.k(l11);
    }

    private static final boolean zf() {
        long l10 = ReflectionUtil17 ^ 0x2F2C9F7FAD46L;
        long l11 = l10 ^ 0x1257531BAFC8L;
        return s.k(l11);
    }

    private static final boolean zi() {
        long l10 = ReflectionUtil17 ^ 0x278D9DDCB030L;
        long l11 = l10 ^ 0x1AF651B8B2BEL;
        return s.k(l11);
    }

    private static final boolean z7() {
        long l10 = ReflectionUtil17 ^ 0x6AA7E17BFA75L;
        long l11 = l10 ^ 0x57DC2D1FF8FBL;
        return s.k(l11);
    }

    private static final boolean z0() {
        long l10 = ReflectionUtil17 ^ 0x7BAEFCDD9C9FL;
        long l11 = l10 ^ 0x46D530B99E11L;
        return s.k(l11);
    }

    private static final boolean fB() {
        long l10 = ReflectionUtil17 ^ 0x9303BBD04DCL;
        long l11 = l10 ^ 0x344BF7D90652L;
        return s.k(l11);
    }

    private static final boolean F() {
        long l10 = ReflectionUtil17 ^ 0x13EF64E0D70AL;
        long l11 = l10 ^ 0x2E94A884D584L;
        return s.k(l11);
    }

    private static final boolean fX() {
        long l10 = ReflectionUtil17 ^ 0x4D187997357DL;
        long l11 = l10 ^ 0x7063B5F337F3L;
        return s.k(l11);
    }

    private static final boolean zE() {
        long l10 = ReflectionUtil17 ^ 0x2EBF7F0E51D1L;
        long l11 = l10 ^ 0x13C4B36A535FL;
        return s.k(l11);
    }

    private static final boolean z8() {
        long l10 = ReflectionUtil17 ^ 0x7E649666A49BL;
        long l11 = l10 ^ 0x431F5A02A615L;
        return s.k(l11);
    }

    private static final boolean f_() {
        long l10 = ReflectionUtil17 ^ 0x507C3CF9E3DBL;
        long l11 = l10 ^ 0x6D07F09DE155L;
        return s.k(l11);
    }

    private static final boolean z3() {
        long l10 = ReflectionUtil17 ^ 0x482477E3D474L;
        long l11 = l10 ^ 0x755FBB87D6FAL;
        return s.k(l11);
    }

    private static final boolean X() {
        long l10 = ReflectionUtil17 ^ 0x3471A2A3FD68L;
        long l11 = l10 ^ 0x90A6EC7FFE6L;
        return s.k(l11);
    }

    private static final boolean t() {
        long l10 = ReflectionUtil17 ^ 0x300DB65A201DL;
        long l11 = l10 ^ 0xD767A3E2293L;
        return s.k(l11);
    }

    private static final boolean e() {
        long l10 = ReflectionUtil17 ^ 0x778796C0E8E9L;
        long l11 = l10 ^ 0x4AFC5AA4EA67L;
        return s.k(l11);
    }

    private static final boolean fw() {
        long l10 = ReflectionUtil17 ^ 0x77F71E62AA5EL;
        long l11 = l10 ^ 0x4A8CD206A8D0L;
        return s.k(l11);
    }

    private static final boolean zr() {
        long l10 = ReflectionUtil17 ^ 0x21E9155D6C4EL;
        long l11 = l10 ^ 0x1C92D9396EC0L;
        return s.k(l11);
    }

    private static final boolean zs() {
        long l10 = ReflectionUtil17 ^ 0x36E05DC8C36DL;
        long l11 = l10 ^ 0xB9B91ACC1E3L;
        return s.k(l11);
    }

    private static final boolean o() {
        long l10 = ReflectionUtil17 ^ 0x241799C83A17L;
        long l11 = l10 ^ 0x196C55AC3899L;
        return s.k(l11);
    }

    private static final boolean B() {
        long l10 = ReflectionUtil17 ^ 0x2BA176CC9BB0L;
        long l11 = l10 ^ 0x16DABAA8993EL;
        return s.k(l11);
    }

    private static final boolean ze() {
        long l10 = ReflectionUtil17 ^ 0x181F4347739DL;
        long l11 = l10 ^ 0x25648F237113L;
        return s.k(l11);
    }

    private static final boolean R() {
        long l10 = ReflectionUtil17 ^ 0x886B6D0D2BAL;
        long l11 = l10 ^ 0x35FD7AB4D034L;
        return s.k(l11);
    }

    private static final boolean zq() {
        long l10 = ReflectionUtil17 ^ 0x6998B921FBC1L;
        long l11 = l10 ^ 0x54E37545F94FL;
        return s.k(l11);
    }

    private static final boolean zn() {
        long l10 = ReflectionUtil17 ^ 0x55A430144906L;
        long l11 = l10 ^ 0x68DFFC704B88L;
        return s.k(l11);
    }

    private static final boolean j() {
        long l10 = ReflectionUtil17 ^ 0x279D61C0696L;
        long l11 = l10 ^ 0x3F021A780418L;
        return s.k(l11);
    }

    private static final boolean zJ() {
        long l10 = ReflectionUtil17 ^ 0x5FD827200AEBL;
        long l11 = l10 ^ 0x62A3EB440865L;
        return s.k(l11);
    }

    private static final boolean f() {
        long l10 = ReflectionUtil17 ^ 0x7071EFD573E9L;
        long l11 = l10 ^ 0x4D0A23B17167L;
        return s.k(l11);
    }

    private static final boolean q() {
        long l10 = ReflectionUtil17 ^ 0x37EB41284FC1L;
        long l11 = l10 ^ 0xA908D4C4D4FL;
        return s.k(l11);
    }

    private static final boolean zt() {
        long l10 = ReflectionUtil17 ^ 0x35AAFBF24882L;
        long l11 = l10 ^ 0x8D137964A0CL;
        return s.k(l11);
    }

    private static final boolean N() {
        long l10 = ReflectionUtil17 ^ 0x153FAEA923A7L;
        long l11 = l10 ^ 0x284462CD2129L;
        return s.k(l11);
    }

    private static final boolean Y() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x3CE5755FF747L;
                    long l12 = l11 ^ 0x19EB93BF5C9L;
                    long l13 = l11 ^ 0x28E235BFEFD1L;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 32);
                    int n12 = (int)(l13 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)-6446494938324486788L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l12);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.Q((short)n10, n11, (char)n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean f6() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x5C3B93FC3508L;
                    long l12 = l11 ^ 0x61405F983786L;
                    long l13 = l11 ^ 0x483CD31C2D9EL;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 32);
                    int n12 = (int)(l13 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)7261513288359573299L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l12);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.Q((short)n10, n11, (char)n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean V() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x1ECFE2F78E12L;
                    long l12 = l11 ^ 0x23B42E938C9CL;
                    long l13 = l11 ^ 0xAC8A2179684L;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 32);
                    int n12 = (int)(l13 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)-2315886873358578647L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l12);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.Q((short)n10, n11, (char)n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zD() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x4EC0F8538F20L;
                    long l12 = l11 ^ 0x73BB34378DAEL;
                    long l13 = l11 ^ 0x5AC7B8B397B6L;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 32);
                    int n12 = (int)(l13 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)-2382965882598142693L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l12);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.Q((short)n10, n11, (char)n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zX() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x1FFAEE0E539AL;
                    long l12 = l11 ^ 0x2281226A5114L;
                    long l13 = l11 ^ 0xBFDAEEE4B0CL;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 32);
                    int n12 = (int)(l13 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)167847174447632801L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l12);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.Q((short)n10, n11, (char)n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zb() {
        long l10 = ReflectionUtil17 ^ 0x17D8B62EBC0FL;
        long l11 = l10 ^ 0x2AA37A4ABE81L;
        return s.k(l11);
    }

    private static final boolean za() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x4B5E7A61E91FL;
                    long l12 = l11 ^ 0x25E69555E7FBL;
                    long l13 = l11 ^ 0x7625B605EB91L;
                    callSite = ReflectionInterop.a("A", (long)-5129313306943771868L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zT(l12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zl() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x5BC183B73542L;
                    long l12 = l11 ^ 0x35796C833BA6L;
                    long l13 = l11 ^ 0x66BA4FD337CCL;
                    callSite = ReflectionInterop.a("A", (long)7245188057265633145L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zT(l12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zV() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x47AB8AB6EE5EL;
                    long l12 = l11 ^ 0x29136582E0BAL;
                    long l13 = l11 ^ 0x7AD046D2ECD0L;
                    callSite = ReflectionInterop.a("A", (long)-4643202089865335707L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zT(l12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zW() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x2F117A1B6432L;
                    long l12 = l11 ^ 0x41A9952F6AD6L;
                    long l13 = l11 ^ 0x126AB67F66BCL;
                    callSite = ReflectionInterop.a("A", (long)3890090788852606473L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zT(l12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zM() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x2EF671ACF11L;
                    long l12 = l11 ^ 0x6C57882EC1F5L;
                    long l13 = l11 ^ 0x3F94AB7ECD9FL;
                    callSite = ReflectionInterop.a("A", (long)-6998790598608712406L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zT(l12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Z() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x36761A1D1A5DL;
                    long l12 = l11 ^ 0x58CEF52914B9L;
                    long l13 = l11 ^ 0xB0DD67918D3L;
                    callSite = ReflectionInterop.a("A", (long)5445830039668152422L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zT(l12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zd() {
        long l10 = ReflectionUtil17 ^ 0x3FDC7AE6C144L;
        long l11 = l10 ^ 0x2A7B682C3CAL;
        return s.k(l11);
    }

    private static final boolean f9() {
        long l10 = ReflectionUtil17 ^ 0x7AADBF889C58L;
        long l11 = l10 ^ 0x47D673EC9ED6L;
        return s.k(l11);
    }

    private static final boolean z6() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x50CF424297BFL;
                    long l12 = l11 ^ 0x6DB48E269531L;
                    long l13 = l11 ^ 0x5DEE90D4D2E4L;
                    callSite = ReflectionInterop.a("A", (long)-4147499525074987644L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l12);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zv(l13);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zQ() {
        long l10 = ReflectionUtil17 ^ 0x2C7490C9D6C0L;
        long l11 = l10 ^ 0x110F5CADD44EL;
        return s.k(l11);
    }

    private static final boolean zG() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x33BC40500CCEL;
                    long l12 = l11 ^ 0x4B396B24427CL;
                    int n10 = (int)(l12 >>> 48);
                    int n11 = (int)(l12 << 16 >>> 48);
                    int n12 = (int)(l12 << 32 >>> 32);
                    long l13 = l11 ^ 0xEC78C340E40L;
                    callSite = ReflectionInterop.a("A", (long)6701492975943241461L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zY((short)n10, (char)n11, n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zA() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x76A6A0CB897CL;
                    long l12 = l11 ^ 0xE238BBFC7CEL;
                    int n10 = (int)(l12 >>> 48);
                    int n11 = (int)(l12 << 16 >>> 48);
                    int n12 = (int)(l12 << 32 >>> 32);
                    long l13 = l11 ^ 0x4BDD6CAF8BF2L;
                    callSite = ReflectionInterop.a("A", (long)-2832138260446917817L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zY((short)n10, (char)n11, n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zu() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x4CF05185DD4CL;
                    long l12 = l11 ^ 0x34757AF193FEL;
                    int n10 = (int)(l12 >>> 48);
                    int n11 = (int)(l12 << 16 >>> 48);
                    int n12 = (int)(l12 << 32 >>> 32);
                    long l13 = l11 ^ 0x718B9DE1DFC2L;
                    callSite = ReflectionInterop.a("A", (long)-8322085763738329225L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zY((short)n10, (char)n11, n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fe() {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10;
                    long l11 = l10 = ReflectionUtil17 ^ 0x1C3BFBB8DB26L;
                    long l12 = l11 ^ 0x64BED0CC9594L;
                    int n10 = (int)(l12 >>> 48);
                    int n11 = (int)(l12 << 16 >>> 48);
                    int n12 = (int)(l12 << 32 >>> 32);
                    long l13 = l11 ^ 0x214037DCD9A8L;
                    callSite = ReflectionInterop.a("A", (long)-8437401694362953443L, (long)l10);
                    try {
                        try {
                            bl2 = s.k(l13);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = s.zY((short)n10, (char)n11, n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fd() {
        long l10 = ReflectionUtil17 ^ 0x2C331B373DACL;
        long l11 = l10 ^ 0x1148D7533F22L;
        return s.k(l11);
    }

    private static final boolean T() {
        long l10 = ReflectionUtil17 ^ 0x66AAF21E7F4FL;
        long l11 = l10 ^ 0x5BD13E7A7DC1L;
        return s.k(l11);
    }

    private static final boolean K() {
        long l10 = ReflectionUtil17 ^ 0x7E8A0D4733D3L;
        long l11 = l10 ^ 0x43F1C123315DL;
        return s.k(l11);
    }

    private static final boolean zc() {
        long l10 = ReflectionUtil17 ^ 0x10FA272110AAL;
        long l11 = l10 ^ 0x2D81EB451224L;
        return s.k(l11);
    }

    private static final boolean z4() {
        long l10 = ReflectionUtil17 ^ 0x547A4A897224L;
        long l11 = l10 ^ 0x690186ED70AAL;
        return s.k(l11);
    }

    private static final boolean zx() {
        boolean bl2;
        block8: {
            block7: {
                AimModuleBase c32;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = ReflectionUtil17 ^ 0x717A2949507BL;
                    l10 = l12 ^ 0x27AFD7041919L;
                    long l13 = l12 ^ 0x4C01E52D52F5L;
                    CallSite callSite = ReflectionInterop.a("A", (long)123073410711818816L, (long)l11);
                    try {
                        try {
                            c32 = s;
                            if (callSite != null) break block6;
                            if (!c32.k(l13)) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c32 = s;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (c32.m(l10) == EnumHolder50.OFF) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean I() {
        boolean bl2;
        block8: {
            block7: {
                AimModuleBase c32;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = ReflectionUtil17 ^ 0x17FF38B4EE1AL;
                    l10 = l12 ^ 0x412AC6F9A778L;
                    long l13 = l12 ^ 0x2A84F4D0EC94L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-4623974055165580255L, (long)l11);
                    try {
                        try {
                            c32 = s;
                            if (callSite != null) break block6;
                            if (!c32.k(l13)) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c32 = s;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (c32.m(l10) != EnumHolder50.REPLACE) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean zo() {
        boolean bl2;
        block8: {
            block7: {
                AimModuleBase c32;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = ReflectionUtil17 ^ 0x28E132938D3DL;
                    l10 = l12 ^ 0x7E34CCDEC45FL;
                    long l13 = l12 ^ 0x159AFEF78FB3L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-2525561688592429306L, (long)l11);
                    try {
                        try {
                            c32 = s;
                            if (callSite != null) break block6;
                            if (!c32.k(l13)) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c32 = s;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (c32.m(l10) != EnumHolder50.REPLACE) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                AimModuleBase.bb = KeyCombiner.a(-1888159218424785854L, 2629640809011452441L, MethodHandles.lookup().lookupClass()).a(94022205129481L);
                                EnumHolder135 = var31 = AimModuleBase.bb ^ 99218509872389L;
                                var33Fixall = EnumHolder135 ^ 138723291992857L;
                                var35_2 = EnumHolder135 ^ 11008286003750L;
                                var37_3 = EnumHolder135 ^ 46012025752923L;
                                var39_4 = EnumHolder135 ^ 120691979848509L;
                                Proxy = EnumHolder135 ^ 140082433484752L;
                                var41_5 = (int)(Proxy >>> 48);
                                var42_6 = (int)(Proxy << 16 >>> 32);
                                var43_7 = (int)(Proxy << 48 >>> 48);
                                var44_8 = EnumHolder135 ^ 94059045344581L;
                                var46_9 = EnumHolder135 ^ 75319311087370L;
                                var48_10 = EnumHolder135 ^ 127267864988763L;
                                var50_11 = EnumHolder135 ^ 108942281374051L;
                                var52_12 = EnumHolder135 ^ 93912401439387L;
                                var54_13 = EnumHolder135 ^ 5141619456669L;
                                AimModuleBase.hb = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (int)41, (long)7818779034680877341L, (long)var31);
                                var22_14 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                ShaderManager = SecretKeyFactory.getInstance("DES");
                                Internal36 = new byte[8];
                                ReflectionUtil156 = Internal36;
                                Internal36[0] = (byte)(var31 >>> 56);
                                for (var23_15 = 1; var23_15 < 8; ++var23_15) {
                                    ReflectionUtil156 = ReflectionUtil156;
                                    ReflectionUtil156[var23_15] = (byte)(var31 << var23_15 * 8 >>> 56);
                                }
                                var22_14.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                                var29_16 = new String[197];
                                var27_17 = 0;
                                var26_18 = "[[\u0014\u00fb\u00f7u\u0007{\u00e3\u00da^\u00a2\u0097\u00c2\u001d\u00e65\u00f4\u00e7\u0093g\u00e7\u00d5f XVffxt\u00d6\u000bv9\MainhandTotem\u00eb\u00f1\u007f\u00b3q\u00e6mj9\u0093\u00c8\u00a0\u00cdo\u001f\u0099\u00d8\u00c3\u00c3\u00fa(\u00f7|u'4\u0081$\u00ec\u0019KYm\u007fp2\u00a0\u00f7\u00fb\u00f3jlG\u00ffb\u00cb\u009f\u0019M\u00d0\u001eZR\u00ce6\u00ec\u0092\b\u0088\u00b7i\u0010\"X\u00d7KR\u00c5\u00f8\u00c7\u00eal\u00dc\u00a7\u00ab\u0003\u00c8\u00a6 0O\u0081\u00f86e%\u00e3\u00c8 D\u0099j1\u00ddG^\u00d6\u00a5}\ru\u0019\u00bd\u007f\u0011\t\u00938\u00ce\u000f\u00ee\u0010E\u00cd%iv1\u0017\u00b32\u00fc2\u00e6\u0097$(*\u0018\u00f2U\u00ac\u00f9\u00144B\u0005\u00f4a%8\u00f9\u001c2\u00fd\u00fc\u008f\u00e57\u00baJ\u0094\u00ea\u0010\u008a\b\u001c\u00d3\u00f55\u00f5>\u00dcM\u00af\u009f\u00e7\u00f2\tM\u0010I\u00b8\u009eR\u00bd\u00d1\u001a\u00fada\u00b81\u00b2\n\u0090\u00ed \u00e2\u00fb\u00a8\f\u00dc\u0010\u00bfe\u00b1 h\u00d0U\u00d8\u00acY{U#D\u0088\u00ca;oD\u00d4\u0099\u0084M~\u0098\u0085(\u00c6g+\u00d3Q>\u00de\u00a4\u00c9\u00c0jkd\u00b5\u000f\u001ac\u00e5\u009abk\u00afW\u00e1-\u00cb\u0094*\u009d\u00cc6@\u00b0\u00cc(\u00fd\u00cfN\u00f1\u00f3 \u009f\u009b\u00f4\u00a8\t\u00ce\u00e7FRS\u00ec]=\u0017\u00ca\u00d3\u0081\u00ab\u0081W\u00a3\u00c5\u0016\u00a0\u00f1\u00eae\u00a7\u00a88u\u009a \u0092Z8W\u00bf\u00e4\f\u00fbI\u0019\u008d#e`\u00d2\u00f0\u001a\u009b\u00ab\u00a6\u00a8\u0004\u0091\u007f\u00bc\u0096\u0086X\u00d8\u0090\u00b8\u009c A\u0086\u00d3\u00be\u00a7\u009eI@\u0019q\u00eb*\u0001\u0082[]\u00a9\u00deK\u00c8\u00d1\u00b9\u00d3<\u008dF\u00f59\u00c5\u00a3\u0087\u00e8(L\u000e\u00e9{\u0012\u00b8\u009d\u00f5\u00dc\u0004*\u00e0\u00e1\u00b7uf\u00a2\u00a3\u00a8u+\u0088[\u0019cR\u00a4l\u00f5?o\u00bba\u00f1/Z\u00b3]\u00f5\u00d40_\u00ca.\u00b3,Vc\u00c7\u00e8\u00f1\u0085\u007fv\u00fd\u00ff`\u00f4/\u001b:\u00ed\u00d8\u0004l\u00ae\u0001s\u00ef\u00b1i\u00c3\u00f7JI%&@u:\u0081.y\u00d0\u00b0\u00ea\u0017\u00ca\u00f28TH\u00a3ay\u00dd\u00c9/.(%lH\u00bc\u00e2\u00f6FH4\u00dc\u0096e?\u00a3\u00b2\u0099D\u008d\u00fc\u00ae\u00eeQc\u00cbZ\u00f1\u00e6\u00ad\u0018\u00a0.\u00d8\u00c5/WatermarkWidget\u00c5Z\u007funm\u001eQT\u0090< [\\\u00e3\u00ee\u00fa\u00e3Q\u00e6f\u0094B!\u00c2\u00f4\u00e0\u00b7\u00ca\u00faf\u0084\u00e9FJ\u00e0\u00a7\u00edC\u000f\u007f\u00beda(\u0094\u0019\u00dd\u00d1\u00c7`\u00f2$\u00cf\u00ea\u001c\u0018\u0016\u009b\u00df\u001b\u0081\u0017\u00f3J\u00c0\u00c4\u001f\u00efK&I\u00df\u00b0\u00e8A\t\u00bbOR\u00de\u00129\u00a3\u00f1(\u00f0\u00c2u\u00d5\u0096\u00bbQP\u00f4\u00a0P\u001f\u00c7_\u0095`X\u00b4H5C\u0095U]^\u00b7\"\u0080\u00bb\"z\u00afg\u00a1\u00f4\u00f9w`} \u0010lu\u00ea\u0005\u00caj!\u0086/\u00eb\u001b%\f\u00e5\u00a84(\u00d3\u00f7\u00cePi\u00eb]X;\u001a,\u009b\u00e2S\u009d`\u00d5\u00c2L\u00aa\u0003(v\u00eah\u0012\r\u0017%f\u00f2\u0092\u00e6K`j\u00ba$\u00c8\u008a \u00f4\u0090t)\u00f0!\u00da\u00b4\u0002\u00056]\u00bc\u00ac\u00e5.N\u008a\u00fd\u0093\u00ab;\u00ee\u00a0\u00cb\tH\u008e\u00e1\u0081.\u007f hj\u00d6\u00e5\u009a1\\H\u00a5y\u00ea\u00e3\u00da\u0082\u00be8v\u00cd\u00bf\u0007\u0081UW\u00e0\u0002~\u00d2\u00ad\u00b1B\u00a3\u00bb\u0018\u00e8\u0096\u00dax?p\u00ea\u00e1q\\E\u00c2:\u00875\u0011\u00e2\u00d6\u0084\u00a1\u00fb\u00c2IG ]xzb!\u00b1\u00b1\u00f5\u00c0\u00bb\u00dd\u00eb\u008c\u0019\u0089C\u000b,\u0015m#\u00dd\u0001(\u00f05\obfMemberA\u00c7\u00b6[o `/\u00b0y\u00f9Qt\u00db\u0014a\u00fe\u00da*N\u00aa4\u00adSw\u0089z\ItemScroller\t\b\u00f1\u00a6\u00a4g\u0015\u00f9? \u008d\u00dc\u0011\u00d7\u0012\u00dd\u00e2:i\u00d2\u00bbh\u00a1\u00ca\u00c2\u0004F\u009a\u00c8\u00e0*\u00da\r\u0000^\u00cfwz\u007f\u00fa\u009c\u00a0(\u00fc\u00dbj\u00fa\u001c\u00ef\u0090\t`+\u001a\u00b5\u00a0\u00af5q\u00a9\u00997\u00aag\u00b7rm5\u00dc\u0080\u001es\\\u00bf7\u00126O\u00d6x+\u0016+(\u0097\u00bd;@\u000e\u00f3\u00c3\u00dd\u0088\u0088\u00eb2\u001f\u00f1pw\u001f\u0011\u00a8\u00f6\u0088\u00d9\u00d9\u00a8\u00f8\u009d\u0016\u00e9\u0086\u0081N\u00eb[;|\u0005\u00fc\u00dbj\u008f \u00bb\u00c6\u00cb%\u00d8\u0083\u00b8\u00b7\u00e6\u00e8kc\u009a\u008d\u00d0\u000b\u00cf\u00ef\u0000\u0080{N1\u0003!\u0002b\u0099\u00e0\u00d4s\u001b \r\u00cf\u00a4\u00ae\u00a5\u00d2\u00e7\u0018xZ\u00d88\u00b3\u00df\u0015\u00c5\u00aa5n\u00b5xJ\u0084\u00f3l\u00a4\u000fX5\u00c0\u00ccD g\u0091\u0096\u0095\u00de\u00c4\u00a6\u00ab\u007fXs\u00f21\u009f\u0016\t\u0089\u0012\u00ac\u00dfwlF\u001c\u00af\u0012+#\u000e}\u0082\u00b1(\u0085\u00e7\u00dbYq}\u00f0\u00e7\u00f9\u00d4\u00a2\u0097\u0081)v\u0084\u0091,\u00e0c\u00a2\u00b9s\u001b\u0088\u009d\u0014\u0018u\u001b\u00d9\u008d\u00cdP\u00d0`\u00d3\u0091\u00c0\u00f8(\u009f<r\u00a7MeK\u00fc\u0091E8X\u00cc\u0013\u00f09\u0082\u00f1:I \u008f\u00c2\u001d\"\u000f\u0017\u00ee\u008cv;\u00c0\u00c9r\u00ae\u000f\u00d7\u008aa\u00d0(\u00db\u00c9\u00d4Sc\u00cc\t\u00d1dz\u00a3\u00e5d\u00b8\u0080\u0018o\u00c4t;\u00aam\t\nP9\u00c5\u009cq\u00a8u\u0000\u00b6X\u00d9\u008c\t\u001a\u00cb\u0015\u0010\u00b8\u0011\u008f^\u00d1\u009b\u00cdh\\\u00bb9\u00eb?e\nB(\u0013\u00c8&\u00df\u00df\u00a4\u00ce\u0093\u00a1\u0010\u0099\u0096q(\u000b\u008e\u00d3\t\u00e3o\u0007\u00af6\u00f3AF\r\u00f9\u00f7\u00c2\u009a!\u00e3\u00bdq~\u00ad\u00f2\u00b2,\u0018fT.\u00c2\u0002\u00a4\u00ab\u00f4\u009c\u00d2\u00e1\u00bd8\u00c3\u0099\f\u00f7\u00b5\u00e5d\u0000t?]\u0010\u00b9!v\u000e\u00ac\u00f0[\u00ab+5\u0014N\u00d7\u00cf\u00b6$ \u0091\n u\u00ea\u008c`\u0089\u000b\u00c7mZ\u0092,\u0081zy\u0099h2\u00e8\u00da\u00fd\u00c9\u0011Qc\u0004%v\u00d7\u00a2(\u001c\u0004p\u00da\u00d70w\u00c7*W\u009f\u00f6\u00f0\u00dav\u0088w\u00cbnm\u0085\u00fe6P\u00a1\u0087\u0085G\u00e8\u00b1\u0017#-\u00e2\u0019\u00d4\u0092\u00c8\u00f3\u00cb(i\u0000\u0097\u00c8\u00ee\u00baE\u00b6\u00fd\u0088Y\u0006`:r\u0098\u0084~\u0004\u00c3gzt\u00b7\u00c9*\u009dA\u0002_\u00e7.\u00be\u00feS\u00caT\u00b8\bF(u\u00a5\n\u00b3\u008c\u00d4C[#cd\u008d\u00c6[\u00e1\u008b\u00d2q\u0082\u0017H_a\u001f\u00c7a\u0081\u0013.\u00ee\u00c6b\u00e0\u0080\u00cd\u00fa\u008d\u0001\u0083\u0007(\u0088\u00ec\u001e^zg\u00d6i\u00ed\u0097\u00cc\u00c6\u00f7\n07\u00f3K\u009cv\u00a2\u00dd\u00b8\u009c\u00baf\u00b2\u0007\u0099m\u008a\f\u00a5\u0017\UI*\u00f7f[(W6n\u00d0.\u00b1\u00153\u00a5\u00d9\u009bM\u0004`\u0015\u008ch:u9\u0006\u0006\u00dd\u001e\u0081\u00f8\u00d3@\u0090\u001f0\u00a7\u00c5q~=N\u009a_\u00ce \u00fe\u00eb\u0083M}1\u00855\u009bO\"\u00a9<\u009d\u00c2\u00ef\u0016\u00c4\u00cbr\u00adrgs`@'\u009a\u00e2\u001a\bn\u0018\u00d3\u00c0\u000eJ\u00ca\u001c\u00f9\u0089\u00a5\u00c7M\u0088\u00d7\"+\u00b2\u009f\u00ac\u0010\u00da\u0013\n\u00df\u000e\u0018\u00a97GA\u00ecX\u00bdr\f\u00a9^\u009b\u00d1\u0094\u009bE\u0092\u009c&-v:\u0081\u0097 k\u00b2\u0014pk\u007f\u00c3\u009e\u00c5\u00a7\u0004.SZet\u00b2\u00a1g\u0090\u00fcIxOu\u0083\u0090\u0007{j\u00e6p(\u00a5\u009e\u00eb\u00fb\u0002\u0087\\D^\u00de\u00f7\u0019\u001e\u0091tn\u0002\u00df\u00f5\u008b\u00d0\u0082w)i$\u00ddDO\u00c9'\u00c5\u008e.\u00e9v&\u00fa\u009e\u009b@\u00edM\u001a\u00f2\u00ea\u0093\u00f3\u00c2\u00a3x!:\u0081\u00cd\u009d1\u0010s\u008cv#`\u007fA\u0018\u00f9M\u00d9\u00a9\u00a8\u00a6\u00e6\u00aa\u00da=\u00f2\u001d-\u00d1\u00bc\u001b\u00fa\u00db\u00c4\u00c4\u00d0\u00a5\u00b3qL\u00d0\u00bc\u00c7`\u0086\u00baD\u009fg\u00ea\u0095b\u00e7\u00c6 +.\u00eb\u0014^\u00d0\u00c2o\u00dbp\u0088}\u0004\u0004\u00cc(\u00ac\u0095\u009d\u0082\u0098Ve\u00bc\u009b\u009eBh1=P6(mf&V\u00cc\u00ab\u009a\u000b\u00e6\u009c1/\u00e2\u008fu\u0097.J$^\u00f6\u008b\u00bf!\u0007\u0007\"s;\u00d5\u00ce\u0005\u00f7\u0090\u00aa\u008ee\u0087$w 4\u00ae\u00fd\u00cf\u00fck\u0088 \u001d\u00fba\u00d7\u00f5\u0088\u00d9l{/\u009a\u009d*\u00bf\u0018\u00e2\u0085\u0084[\u00e3\u00f2\u0007\u0091\u00920\u00cb\u00e0R\u00a5\u00ad\u00d9p\u00fa\u00d8\u00f5\u00ac\u008a\u008d3\u00ea\u00a8\u00a3\u00ff\b\b&wQt\u00a9\u00e6:\u00cf/\u00fc\u00b3\u0082\u00c4\u0010\u0004\u0001\u00e3f\u00ed\u0016\u00b3C\u0086\u00bfD\u00a3\u00be\r >9-\u009d\u00f5\u00f8\u009d\u00eb$z\u00b8\u009c\u0087;7\u0004\u0081\u00a0\u00e7i\u0019?\u00bb\u00beas3\u00a1\u0089\u000b\u0091\u0004\u00187\u00bb.U\u00cd/\u008d\u00c4\u00cb\u0007P]3}B\u0003\u00f9U!\u00f6F\u0015\u00d1\u00dc\u0018\\ \ToolSaver\u00c6\u001cT\u0086\u00aa\u00a1\u0099\u00c5w\u00b8\u000f?\u0085\u00169\u00db/y\u00e2* \u0016\u00ec\u0098C#3\u00a2w\u0013\u00ea-b\u00af\u00ec\u00d5\u0084N\u00dc\u00e0B3\u000b\u00e7\u00df$\u0083\u00fb\u00bc}?I\u0010(`\u0096\u00b7\u00b4\u0082S\u00d7.\f\u0093/\u00d9\u00ce:E?\u00c8\u00ac\u00ff1\r!\u0015wr,+\u0087\u00d2\u00e6\u00eeZ\u00e5\u00d6\u00ec\u00fa1!\u00d7\u0007(e\u00e7k\u009a\u00af\u0013\u007f\u0095\u0017\u00e8x.\u0089L\\\u00f9\u00eb\u0083\u00ae\u00869*\u0080\u00cd\u00df\u0014b\u00cf\u00fa\u00d4\u0096L*\u00fe\u009b\u00ee\u0088r\u0002\u00b2(\u00c3\u00d0\u00ef\u009cC\u008b\r\u00d6\u0013H\u00fby%\u0088\u00a9zP\r~m(\u0016\u0003\u00b7\u00ba\"\u00b0\u00975(\u0007\u0001\u00bf2\u00be\u00b9\u009a\u0002\u00dc\u00ba \u00b0\u00b7\u0003y \u00d6\u00d5\u00e9@0[X#d\u00f2\u00feZ\u0010A\u0093\u00e6(\f:\u000eY\u00c3\u00103\u00cf\u00a4B :\u00a3\u00c5\u0007\u00c3\u0099d\u00f1S\u0017\u00ed\u00ac\u00b8\u0081\u0094\u00f6\u00ce}\u00c8\t\u00e7j\u00f0\u00964\u0005\u00c2\u00df\u008e\u001a@f \u00bd\u00a9\u00d9\u00a2\u009a\u00b7\b)\u008fc\u009ek\u0016\u0003\u00be6\u00c39\u0015\u00fb\u00aa\u00ec\u00bd\u00dd\u00adq\u0006\u00b7}\u00a1\u0080\u00e80\u0099\u008dInb\u00ea[\u009e_t\u0014\u00e1\u00ae\u00c7\u00efo\u001ceY\u00ae\u0014*?$\u00a5\u00d2\u007f\u0095q\u00dfzd\u00f0\u00e7i\u00f1\u00ad\u00ef\u007fZ\u0003\u00dd\u0091\u0018h\u00b4^\u0010 WX`\u00aeys4Z\u00b0\u00ee\u00f1\u00b3\u0091\u0003\u00ca\u0082\u00ae \u00da\u00ee\u0007\u00db9\u00b4\u00f1\u00cc\u001bi\u00f2{D\u00db m\u0019\u001a\u009bE@b~\u00155.\u00c9l\u001e\u00aes\u00a2k\u0094n\u009f\f\u00e3\"\u00ae*}ZasbL(\u00e9G%\u00d818,(\u0084Z6~\b\u00b8\u009b\u00db\u0017^\u00ac\u0083\u00e6\u00b7\u00b0si9;Sf&\u001f\u000f\u0087\u00e7?\u00a1kU\u001bu \u0094\u0084\u008a\u00bf\u00cc\u00cb\u00eb\u00e1\u00d3\u0018\u00faJu\u00b5,\u0002\u0083\r\u001fq\n\u00a0W\u00f6\u00dc?\t\u008cgQ\u00f1\u00bb8{Ru\u001e\u008f'\u00e6f\u00b0\u00b2\u00c6\u0011\u001a\u00a1\u00fdt\u00aa\u00a6+M\u00ec\u00aeYv\u00cf\u0018\u00e5\u00a54)\u00d7sR7\riZ\u00ba\u00f7W\u00f0\u00a1\u00f8\u00cd\u00b8\u008c#\u00ff\u00ea60\u0003[\u0097\u00fc. <\u00a20Z\u008d\u009b^\u0085\u00f5\u0003\u0086\u00ac#\u00e5\u009fT>\u0084#A 0b\u000b)\u00ea\u00df\u00fa\u0019\u0000\u00b3\u00ca(\u000b\u00a7\u00ef\u001edyR\u0002\u00ff\u000e\u00d6{[`\t\u00aeI\u00a0%\u00d81\u00c9\f\u00af\u00a15\u0002\n\u0004\u00b6m^\u00be\u00d1\u0095\u009d\u0001\u000b\u00f8H C\u00d0P\u00e3\u008e\u00ac\u0000m\u00b2TK\u00f9\u00f1\u0087\u00cf\u00b1\u0083V\u00ef$\u0002\u008c\u000f\u001b\u00ae\u0014x\u00eb\u0005\u009c\u00c6~(j\"\u00adZ\u00b7\u0014\u008b\u00d0\u0097\u00aa:\u001a*B\u009azP\u00c4\u00f0\u00bcj\u0010?O\u008f^S3\u00eaF}\u00a7\u0092==\u008c3\u00cfI5\u0018\r\u00ef\f\u00d9u\u007f\u00ea\u0087,\u0092c\u00b6\u00db\u00e6\u0095\u00ea\"J\u00db\u009c\u00f9\u00059\u00a8 NvM\u00f9\u001fr\u001b\u0016T\t\u00a6\u0089\u00c3\u00f0\u00fc\u0005\u0004\u00a01\u0088\u00bd\u009c:\u00c6$\u0019%\u009cq\u00a4R\u008d \u00f04\u00b4\u00ef\u0004g\u00cf\u0094\u0006\u000f6,\u0011dNq\n\u00f9\u0016\u00fb\u0017\u00ee\u0002!\u0007\u00a8\u00fb\u00b4~\u00b36\u00b3\u0018\u00f5\u0016\u0081\u00b9\b\u0002\u0014\u001b\u00df\u0082\u0010DU>\u0098\u00daG(\u0080,\u00e7\u00c0\u00cc\u00fb\u0018\u00a7\u00e4\u009b\u00b0\u00cee\u007f!\u00fa\u00e5\u00977\u009ea8}\u00a6\u0085|\u00c0\u0019\u00d9f\u00dd(\u00ddUN\u0091\u0093\u00cbO\u00f7\u00fc\u008b\f\u0010\u00b1y\u00aa\u0085\u00c2\u0090\u00af_\u008e(b%g\u00be)?*y\u00baO]e\u00cd\u00d7\u0091\u0002\u000eF(vQ:\u00c7\r\u008c\u00b4\u0082]\u00e8\u00f3\u00bbt\u009c\u00b8&g9\u0098\u00b5\u00bf\u00f3\u008d.\u009c\u00b4\u0098\u001b\u0019\u00ea\u009a\u0092xg\u0007t\u00b8\u00cd\u00b9\u00ee \u00d0[\u00c0\u0001\u0013\u0013Fa\u00f7\u00d3\u00ba~\u008bo,m\u00b0\u009a\u00e5\u00f0\u00d3\u00f8U\u0081\u00f4[^\u001a\u00b8\u0098\u0018\u009b(\u0007w\u009d\u009e\u00ba\u00c0F\u0017m\u00aa\u0003\f\u008b\u0011\u0013\u00cb\u0085\u00f2\u0017\u00f6G\u001f\u0010\u0097\u00e7\u00e8z\u00ff\u00dd\u0088\u00e6\u0092\u0004\u00ab\u00ee\u0093\u0090{\\\u00f8(Qj\u0090\u00919\u00809\u008fz{\u001e\u0083\u00d5\u00f1\u00d5\u0015A@\u00f4`\u00bc\u009c\u00c47\u00f2\u00bb\u00cf$\u00b1 4i0\u00da\u00e3o\u0097+\t\t\u0018\u00d1Jq^83\u00c7\u008c-\u00ec\u00ab\f5e\u00f7\u00d5\u001c\u00f2\u001a\u00d8\u00da\u00ce\u008b^(\u00e9\u0010<\u00cd\u00bc\u00e8G\u00ff\u0007\u0017\u00ae\u00aa\u009e\u00ac\u00d9\u0003\u0081\u0085\u00bd\u00bf\u00ad\u00c4g\u0015J\u00de\u00e5\u00137\u00c7[&\u00e0\u0086\u00cd\u0087\u00d3\u00bc\u00a2| \u00a0\u00ea\u0091\u0080\u00bc\u0089\u00d6\u00063\u00a8\u00c5F3)\u00c9K\u0080\u0016\u000bD\u00d1\u0016\nT\u00b6YUC\u00cdH\u00e8/\u00181m\u00ef\u00cfl.\u00ca\u008bJ\u0099\u00a5\u00f3\u00cd9\u00f3{\u00b5+\u00d8\u0098\u0093\u008a\u00f3\u001e(\u00b7\u00db\u00cb\u00ddAe\u00e7\u0016\u00a1\u009d\u0011\u00e0\u008e\u00a4W\u00d6\u0080\u00e5\u00c2\u0080]pF_$Z\u00cd\u0004/e$\u00d2d\u000e\u0098\u00c6\u00c0\u0094\u0090C(\u00d6\u00bc\u009d\u00b1\u00c8\u008d\u00d83\u001d\u008e\u00ce\b\u009fr7k!x\u0099n\u00a0\u00911M\u0007\u009c\u0094\u009d\u001a*H0/\u00fa\u0000$\u00bd\u009eM-(<\u0090\u0012\u0015\u00fe?\u00b4\u00bc\u00e8Y\u00ad\u00b4\u0016\u0010m\u001a\u00bf\u0089p2\u0014\u001d\u00a7\u0004\u00e3\u00c0^\u00ff\u00b5f\u00c6\u00d8a\u00a8\u00b4\u008e\u00ea\u00a4\u0093\u008c\u0010:\u00dc\u00f8\u00bd\u009a^\u00d4\"\u009d0\u00d5\u00d6$\u007f\u001c\u00b0 9\u0011\u00ca\u0095z]\u00a8\u00ed\u00dd\u00ed\u00eb\u008f\u0093\u00b9\u0017\u00ee\u00db\u00cf&\f\u0019\u0089uv\u00cbAh\u0090\u00f7\u00abY\u00e9 \u00adkTN\u0086\u0089ie\u00d6.\u00c3\u00ffav_\u00b2\u0007eY;\u00e6\u008c\u00a0s6\u00f1\u00ac\u00c3\u0019\u00dd\u001c\u00f0\u0018\u00bf\u00d7\u00ac\u0006\u0088\u0004qXP\u0004g(k\u009e\u00fd\u0000\u00a5i5\u008e\u00f9\u0000\u00a4_ \u00e9FyK\u00fb\u00ab\u0092\u009a\u00d3\u00d1f\u00c1\u00d0\u0083\u00ad\u0011\u00c5Y\u007f\u00a9IVO,AE\u0015K\u0011tm\u00ba(\u00f2\u00ed\u0013l\u00eb\u001e%\u000bA\u00b69\u008e\u00bd\u00b9\u0090\u00f9\u0087o\"R\u00fc\u000b=\u00bd\u008d(%\u00b3w.\u008bO\u0087\u001e\u0097\n\u00c0\u00d2\tF0\u00a2\u00c0\u00c2\u00e2\u0092\u00d0\u00b4\u00c6\u00cbm\u00c4'\u008b\u00f0\u0011\u00dd\u00feZ\u00a0\u00ac\u00bf\u0097\u0083]\u00045\u00a0h;\u00f7\u00f9\u00d4-[\u009b\u00dd\u00a4u\u00a7\u0089\u0089\u001d\u000f\u0000\u00ff\u00d9\u00ba\u00cb \u00aa\u00a9\u008d\u00feuC#\u00c4\u00f5\u0090w[\u00f6\u007fU\u00a3\u0015\u0086\u00aaExxU\u00ec\f\u00f8M\u00af=\u0000\u001c\u0080\u0018*y\u0089\u00fd@\u00dfw\u00cf\u00cf\u00c5`\u0095df!Ja\u0099N)\u00b3\u00fc\u00a8V\u0018P$\u00b5\u00b6T\u00af\u00d6\u00b6qc\u008b\u008b\u00e9\u007f1\u00aa\u00a6~,-\u00ae\u00db\u00d7r\u0018\u009c\u00a7\u0087\u00eb\u008f\u009bd8\u00f1U\u00da\u0003\u00969K\u00f0\u00c5\u00a0C\u0094\u00054\u0019\u00a9 \u00ab{\u0090^\u00f2O-\u00bc\u001c\u00e0\u00ac\u0086C\u009b\u00ee\u00d0\u00ac\u00884rq\u00b0\u0081\u008dz\u00134\u008fhx\u00ecf\u00181\u0093\u00b3\u008e\u00beE\u0086\u00ac\u0080\u00f5\u0090I6\u0011\u00ac\u009d=\u00a6\u00dfg\u00bb\u0015\u00c8<(\u001a\u00a1)%\u00a6\u00fba\u00f0\u00fe\u00e4\u0003_7Q\u0080\u00d3\u00f0f`\u0001e\u00f9T\u0011\u0000\u00c2N\u00e0\u009ah\u00d4\u009afE\u00a6\u008b\b\u001b?9 \u008b\u00e8^\u00f7\u0019K\u000b\u00f0\u00d8aP\u00c3l\u008d\u00ef\u00f7LW\u00df\u00c5\u00c6F\u00b4\u00f6\u00c8\u00e1\u0014\u00d2\u00f1\u00e1\u008dW -=\n\u00e8\u00f6\u0085\u000f\u0015$\u00e4\u00b3\u000bQ6\u00d8\u00f0\u008c\u00aek\u00b8\u0002\u00fe\u00b1\u008e\u00ab\u00de+Mo\u00dc\u00d1\u00a4(H\u00bd\u00a4}}\u00a4\u00ffT\u00b0q\u00f6\u0006\u001eu\u00dd\rF\u00ea\u0005\u00e6\u008aoFk\u00f8\u00de\u0013Eb\u00a8\u009dYe\u00d0\u00f2\u00d0t\u00d7\u009c\u00ab\u00181\u00e4~P&\u00cd\u00d9d\u00cd\u00b6\u000b\u00bc\u00e7\u0013$\u0080\u0099\u00dez\u00d6\u00a4?o\u0097 \u00c0=\u00b5\u001b\u00ce)\u00d6k\u00cf\u0092\u00b3\u00ec\u00ffr$\u0085\u0014FI\u00a9\u00ea\\Q\u00dc\u00df\u00e4\u00b1\u00ee\u00f2\u00f7\u0006\b(\u00fd\u0005F\u001dC\u00e9\u00ea'\u009e\u0011\u00b3\u00e2\u00048FD\u00bd\u0083\u0092m,\u00f7\u00e2\u0092\u0096\u00af\u008a\u00b6\u00e7$\u00ac\u00fe^\u00bb}\r\u00f3]\u00f8](\u00e3\u009ci\u008b\u00d4\"\u00f0\u0089\u00af\u00ee<\u008cz\u00a1\u00e9\u00ae\u00ee\u0012R\rv\u0085m\u00ff\u00c5\u009b\u0007\u00b5\u00f3_\u00f4F\u00d6\u000es\u00e8$&?=0\u00e9\u00e6P\u00b4\u00e9\u00db!\u00e9\u00bd0\u0095\u00d8\u00d7\u00b7\"\u0096\u00ef\u0080\u00bd\u0099Y\u00ba<\u00e4M\u0095k\u00bf\u000b\u00c7\u00013\u008e\u0019\u0086\u00b2\u00a4\u0088\u00b8\u00a10\u00d08,a\u00ec=\u008a h\u0082c\u00ab\u00d8\u00c4`\u00a4\u00ec\u008cmWE\u00f9 \u00e3>\u00e5\u0080q\u001f^\u001a\u0005\u0014\u0085$\u00ed\u00fdNJ@ u\u00aa\u00b9\u001d\u009b\u00fe\u00e9\u00d5\u00d9\u00d0\u00f0V\u00beX\u00fd:L\u00120\u0011\u0089\u0097\u00c2\u00d7Zv\u00da\u00df\u00a4\u007f\u00c0?\u0010\u0004\u00ecW\u00f9\u0088\u009f\u0001\u00d6\u00a1\u00a8\u00bbn'D|\u0094(\u00b5'E\u0097b\u0013\u00d1\b\u00ba\u00af\u00f5\u00b9\b\u00dfpp'K\u00d6\u00ffC\u001f\u00b7\u00e2[\u008c\u0018GU\u00aa\u0011\u0080\u008c_\u00f7\u009e\u00c6\r\u00f4\u0089 \u0014{\u0015\u00ec\u00f28\u0090\u0007g;y\t\u0093q\u00ca\u00ce\u0004\u0010\u001b\u000b\u0089\u00c9\f\u0019S\u0092x\u00d7\u0090\u0019\u00f7\u0091(\u00b0_\u0081\u00cf\u00d48\u009f\u0092\u00a9Y\u00d0\u00844\u00c4\u009f\u001a\u009e\u00ebyh\u00b2j\u00b5\u00fc%\u00e4(\u00a0\u0098\u00f7\u0014\u0099\u000b\u0081\u008e~T\u00f2v\u00e8 \u00a1\u00c4\u00ef\u00d77^\f\u00ef\u0080PDH\u00f4\u008dCb\u0017Q\u00cf\u00e3\u0012\u00ff\u00dc\u0012\u00b91\u0010\u008d\u00aa\u00d9\u00ab\u00b7(Y\u00c7udA\u0081]w0\u00af<\u0005>E\u00a7E\u007fk)\u0005\u00ba\u0086\u00c7\u00e5\u009a\u00ae\u00d0\u00bb<\u00f7;\u0019\u00a8%\u00a2<\u001a\u000f\u0017\u00bb\u0018\u0099\u0082\u0016.x\u00db\u00dc\u0018\u00ee\u00c5\u007f\u00e3tk\u00f2\u00e7\u00f1\u00e2\u00c9{\u00e4P\u00fc\u00ea(\u0001\u00e1!\u00f3m\u0002\u00d2\u00c3\u0091~\u00de\u00f0\u0082\u00fc2!\u001e\u00b2g\u00b6\u0085\u00959\u009e\u00cb\u001cl2\u009as\u00e4\u009c<m\u00b7F\u00cf\u00cc\u009er SGNn{\fq?\u00cb\u00dc\u001f\f\u007f\fg\u0001u\u00902\u00e9G\t\u00f4;\u00ee\u0004\r\u00ecH\u00d2\u00d9\u00f8 \u00acA8\u00c3\u0095\u00fe\u00f6iz\u0018(K\u00a4\u00ae\u009eGr\u00b74u\u00cb\u00fd\u009d\u00cfK\u00bd1\u00f2\u00f9:^\u0006(\u001f\u00b3$\u0003,q\u00c8%\u0007\u00b16\u00d7;k\u009c\u0097\u00b7\u0019\u00db\u00e0@\u00a1\u00d4\b\u00e5\u001a\u00ac\u00b3)\u0010zF\u00b8\u00c06^\u00ea\u00e5\u00c9\u00ac(\b*v~-1\u00bd\u00ee|\u00e1:5\u00f0\u0096d\u00ef\u0015\u00c1\u00dd&\u0015\u00c3p\u0091\u00eb\u00aa\u00d0h\u0000\u00a5\u00a5\u00df\u00c1\u001f\u00bbf\u008d\u000bCq ,\u008b\u00b3\u00e5E>m*\u00c6:\u009cq\u00b2\u0081\u00be\u00d18\u00c3\u0016\u0014k\u00f1!\u00b1\u0087i+ v\u00d3$&(;\u00f4~T\u00c7 4\u000e\u00ca(\u00a1|\u0094\u0092\u0018\u0099v\u00dd\u00aa\u00bde}\u00ffi\u009dc\u0089]\u00b1#0_\u0010(\u00dc\u00ff D\u00e8{ \u00b0\u000f\u00d2\u00bf\u00b2-\u00c7|\u00ef\u0085\u00f1\u00b5N\u009a>\u0089qo\u00bf\u00a0\u00ed\u00a6\u00d8\u00df\u0093\u0088ya\u00eef\u00f1\u00b8(\u00e7Y\u0097\u001f?\u00c0W\u00e4\u0012\u00df\"\f\u00aeU\u0001laO\u00b1\u0012\u00f6\u00f8\u00d3\u00a4\u0000\u00c1\u0001|\u00fa\u00d1\u00e6J\u0000W\u00d6\u00c1\u00b3\u00f2\u00c9\u00eb\u0018w\u00d8\u0011\u00cdL\u00b6~\r}\u0082cb\u0085\r^J\u00e9\u0098\u00b8 \u00c0\u000e\u00fdW \u00f0\u00feT2\u001e\u00f4\u00aa\u00d6\u00a8n\u0099&h4V\u00fc\u0019z,H\u00feN\u001a\u00d3\u0081~\u008a--\u00aa\u00c9g \u0096\u00fb\u00af\u0092Y\u0094&\u00d6\u00e6\u0013fU\u00cf\r(\u00bb\u00e4\u0098\u00b7\u0082|\u00a6S\u00f0L\u00ac\u00fc\u00cd{\u00a4F\u00bd\u0018Sg\u00c1\u0080\u00b2\u00c3\u00d2\u00c4\u0004\u00b0\u00efr\u00d2v\u00cc\u0005\u00d5ek\u00f4M\u0096\u00e3\u00b3\u0018\u0010_0\u009f\u0003\u0092\u00a7+\u00f4Z\u0098z\u0093\u00b0\u0011uB\u00af}\u00cc\u00e8Up\u00dc(\u00a5t\u009dH\u00b1h\u00dcTzv}6\u009fz}:\u00b4\u0086j\u008f\u00a6\u007f\u0088\u0081\u0003ET\u007f\u00bd\u000f\u0081\u00a5X\u00acl\u00c0uT6+ \u00e1xM07\u00c9X\u00978,\u0087bS\u00ac\u009c\u009d\u00b3 ~\u0005\u00fd3\u00fa5\u000b-R\u00a1%\u0015\u00f2\u0081\u0010\u00adF\u00ac\u00d1\u00d3\u00fe\u0094\u00ecI\u00cb\t/\u00ab2\u00ae\u00de \u00ea\u0089\u00e4\u00dea\u00b0\u00a0\u00dfR\u0089\u00f9\u0081\u00bd\u0085I\u00e7\u00aeP\u009b\u0087`\u0082f\u00a9:\u00dd\u00d0\r^Y%C\u0010(F\u00f24G#W\u00c4\u00b3\u00e1E\u007f\u0095\u0084\u008b\u0092(\n\u0090\u00cd\u000eP\u0082\u0090\ry(A2 5\u00c7@\u0018&\u0016\u00b1\r#\u00bb\u00b8\u00feu\u00e6&\u0099;q\"~a\u0013s\u009eo|\u00f4\u0018\u00b6\u009d\u0002\u0010\u00eea\u00ec\u0013'A\u0002\u008b\u0086y\u00fe\u00a9\u009fb \\c\u00c1\u00dab\u0018`WatermarkWidget\u00f7\u0005X\u0019w\u00a2\u009d_\u00acW\rz\u0004\u00df\u00eb\u001d\\\u00e20\u00b4\u0015\u00fc g\u00cd'\u00de\u00ae\nK\u0099\u0093\u00bb\u0006)'\u0091\u00c7@[t(G\u001ai\u00beRj\u00c7\u0002~\u001d\u00fbAK\u0018}$\u00f6\n\u00eb\u00b2\u00d9\u00b6\u00e8\u008b\u000b\u00ce\u00e7j\u00f9v\u00e7\u00d0Fx\u00a9\u0080\u00e7\u00eb(\u00fa\u00c6\u00ca\u0084\r\u00e1\u00ac\u00a5\u00c2\u001eL\u00cb\u000e\u00de\u0014\u0097;z\u00e6\u00bf\u001eT;\u00d1j\u00ca\u0007\u00ea+\u0088$`\u00f5\u00960\u0097\u00c4W\u0090~ \u00c1\u009c\u000e\u0090\u00b6'Q\u00c2BY\u00caD,\u00e8z\rp\u00ba\u00dar\u0001\u00d5+(#s\u00d0\u00be=;T3\u0018-\u0096\u00bd\u00b3B\u00c8$\u0000\u00f0\u00b1\u00cfB\u00b7\u0014\u0099\u00bf\u0019=\u0086\u00e4%\u001d\u009bc \u00c8E\u0012\u00e1n<.\u0098\u00a0`C(v\f4\b0\u00ec\u0093$[H\u00dc\f\u00a9\u000bI\u00a3\u00974\u00a2$\u0010\u00d9\u00b4\u00a5\u00b8\u00aa\u00d4\u0092\u009e\u00f0\u00f6\u0096\u008f\u00dc\u0001\u0013\u00da\u0018\u00d8\u0002\u00e6\u0010>\u00ea\u00c1\u00d0\u0013-\u00cd\u000e\u0084\u00bd\u0000*\u0092\u00bdG_{]$\u00ef C\u00ed\u00a8m\u00abR2a\u00d76\u008b5\u00d1eo\u0084\u00b8x2\u00f5\u00af?\u00f3\u001f-|}\u00c3E\u000b\u00da\u0019@\u000b\u0000\u00f6\u0081\u00e6k\u009f\u00ab%\u0088\u00d4\u00ca\u00d7\u0013\u0083m\u00dfF\u0012\u000f^i{\u0007\u00af(dl{\u00e9d\bA\"\u008c\u001a\u00ee\u000e\u00ad\u0093\u00d81\u00daH_\u00b2\u00a1\u00ce\u0084%\u00fc\u001a\u00b1\u00c8rA\u00c3Kd\u00e3\u001e\u00b5\u00e1<(\u00f0h\u00bdE{\u0016\u008f!\u00d8[\u00d5\u00f2U\u0082q\u00beoY\u00c8Z+\u00df\u00fd\u00ae\u0012\u00e8U\u00c3\u0012\u008c\u001a\u00c0w\u0089\u001b\u00daW\u0095\u00a0\u00f9\u00186Y\u00a8z\u00ce\u00e8\u00c7\u0013O\u0098\u009c\u00dc\u009d\u0088\u001c\u0010\u009d\u00ecd5\u0003\u0081\u00ff\u00dd t\ElytraReplace\u009d5\u00da\u00b3\u00b6\u00e4\u00d39U\u0081\u00ff_\u00c2\u00d4\u00d5b\u0087\u008fa)~,\u00b7]\u00d2M\u00a4\u0019\u0015(Ky\u00b1\u0081[|ZT\nD$\u00df\u00e2\u00fa<\u0087x\u00c8\u00ebB\u00114z\b<\u0082\u00a7\u0093\u00a7\u00e1\u001d{\u00d9mp\u00e36V\u0014\\(>\u008c\u00be\u00c4\u00e5\u0098y_bTo\u00f0\u008a\"\u00a1(\u00c9\u00de<IW\u009cM\u00db\u0010d5\u0007\u00d8\u00b8\u00f3\u001c\u00ba\u00d9\u00145\u00b2\u00e4T\u00e3@5\u00c1\u00a7m\u00a9\u0096L>\u0099/B\u00d9\u00a2T\\\u00eaJ\u00f9g\u00f9\u009d<\u0011\u00f4w\u00c6m\u0095\u00f6q\u0096\u00e7\u0089\u00a6p\u0083\u0010\u008c\u00ad\u00afb?\u00b7\u00cb\u00b4\u00a6\u00ac\u00a4\u0006\u00cc\u00b6\u00c1\u00b5\u00dcuu\u00cf%\u00b5\u00b3\u00c9\u0019kk(J\u0010`\u00a8\u00b5\u008f\u008f&0\u0098|\u00b2\u00e3\u00be>P\u00c9\u00d7\u00ea\f\u00e39b{N\u00bbtG5\u001c\u00b0\u008c\u00ca\u00d8\u00a4\u00ef\u00e3\u0013\u00d6\u0017(U\u00c0\u00c2\u00d2W\u00f8\u0016%y\u00ac\u0015\"\u00f4\u00a4\u0087\u0016~$\u00e3\u0082PB\u0002eW\u00d5e:\u0096i\u00c0K\u00d7\u000f\u00de)\u00e7\u0018\u00df\\\u0018\u00a0l#S\u00d9\u00e6l\u00f7\u000e\u00e2f\r\u00eaiu!-$\u0093\u00d5^X)\u00d0(\u0013n\u00f3\u00e8r\u009b\u00c7\u00faF\u00bb\u00a4#f3&\u00e0)\u00e3\u00f2-\u0015\u00e7\u00a3xw\u00c4$\u00a5\u0002\u00e97\u00a5\u00c5\u000b\u00eb\"GUJ\" \u00cdV\u0081\u00039\u00ef\u0097(\u001c\u00c2\u009d\u0080\u00c9,\u00e4\u0099i\u009b\u00b7\u001d[\u0018r.F\u009d\u0083\u00daS\b\u001bq \u00e5\u00cc\u00ca\u00ed\u0086D\u0080\u00d3\u00c1\u00bd@:\u00f4\u00be\u00b0\u00e8\u00c4\u008d\u00b8\u0082\u00dfw\u000f\u00f1@1Ej\u00ec\u001a\u00e4[\u0018l\u00ea\u00bb&K\u00a8\u0081\u00cc2LK-<\u00af\u00d1$\u00f6\u00f8}d\u00f06g\u009d \u0003a\u00f5g%\u009e\u0080bk\u00f4\u00a4\u0012S\u00a9\u0094j\u00ab\u00a0A8\u00ae\u00bb\u009brX>n\u0017o\u00e2.\u0014\u0018j\u009e\u00d3\u0082\r#-;\u00bc%\u009e:\u0083T\u00ee@\u00f6\u00e6\u00f1\u0001w\u0016\u00fcI A\u00c9\u00f7G\u0081\u00e2_\t\u00f3\"\u000b\u00bc\u009f\u00ca\u00bf\u00f02\u00bdA\u00de\u00870^\u0095&\u00bafC\u00fa\u0016Qa0\u00e6\u0095\u00b3\u0081\u00ce\u008c\u00da\u00cc'\u00a2:\u001f1$9\u00ed\u00d7p\u00fb\u00f7\u00c9>\u0091\u00d5\u00c7\\\u008f\u00fd\"\u0018\u00b4S^\u00e9!\u00ac\u00ff\u0087>L\u00bd\u008c\u0010r/\u00ec\u00dd\u00b3\u0018E\u00cb\u00f4\u009e\u00a7\u009a\u001b\u00a1pP\u0019y>\u00a9\u00de\u00d7}l\fa\u0097G|m\u0018D\u001b\u0092c\u001f\u009f\u00cd)+\u008d\u001cX\u00b0=\u00b8\u001a\\\u00d4\u00cd\u00bc\u00c1W\n\u00a6 \u00b3\u00de3\u00b0E+\u00d2\u0010\u00ee\u00a7\u00978\u00b6\u00ef\u00f4\u000b! \u008c\u0081\u0012v\u00833\r\u0082\n\u00e3\u00d8:\u00cbb Rx\"\u009e`]O9\u00ef\u00c1\u00ees\u008aqHm\u00ef\u00a8f\u00db\u00be8d8\u0003\u0014\fp\u00b5N*\u0006(Z\u00c4\u00c2\u00f1\u0086\u0005\u00b7V\u0004\u00c2\u0007\u00ff\t\u00ef@60\u00b9Y\u00a1\u00d5\u00b46p\u00c4\u00b5\u00b1u\u0006\u00a3\u00f5\u0098\u0097\u00baMK\u00e4D\u00ed\u000f \u00c7\u00802\u00ab\u00e9\u00cb\u00e8{\u00e1\u00d9\u001b\fT\u0081\u00ca\u00dfN\u00a2\u00e8\u0005(w\u0086)\u009c\u0010\u00ad\u00df6R\u00edF\u00b8\u00f5\u00e5\u001e\u00a7\u00c3\u00b71~\u00b7\u0016\u00db}\u00d8\u00ec\u00e57\u00c4(\u0015\obfMemberA\u00d8\u00b0\u00fc\u00b8El\u0005\u00ab\u00a7\u0082\\\u00a6\u0014\u0013\u009e\u00af`\u00eb\u00e0\u0012\u001b`\u00ef\u0096]\u00d4q\u00a7\u00bb\u00ad$\u0080Q\u00e3\u00c1\u00e4\u00be\u0019)\u00d0\u00c9\u00de\u00f9c\u00d1ELb(\u00b7\u00b1#\u00d8\u00d5\u00acn8\u00c7r\u00e6\u0015[o\u00f6\u00e6\u0093LMg\n\u00a5B]=\u0099,G\u00bb\u007f\u00d0oj\u00bdd\u0012\u00e2\u00ab\u00d4\u00aa\u008c\u00aa\u0088\u0094\u00af\u00ab/\u0006\u00b1\u00b2z\u009f\u00d0\u00cd\u00d0\u00c6\u008520\\\u0095T\u00fe\u00d2\u001er)H\u0085)\nJ\u00d14\u00da\u0014\u00ba\u00d4/\u00a6\u0017Hw\u009c\u0013\u00d1\u00daM\u0019&\u00fb\u00833q\u00b1h\u00d4\u00f9\u00f6_\u0083G\u00f2!\u001er\u000b\u0015\u0081z\u0095Qw2 g\u0013\u00e0\u0093\u00e4Zo\u009c\u00d8tH\u000e\u00e7\u00eafE\u00b7;g,'>8\u00a8\u00fd\u00d3N\u0081\u0092\u0004Q\u00148\f\u00ff\"\u00e9Q\u0083N\u00e1\u00ae\u00dej\u00e7\u00bb6\u00d5\u00cde_\b\u0090\\\u008a\u00ec\u001b\u00d2\u0099^\u0010\u0002\u00ea\u0014`H\u00ea\u00aaO\u00f9\u00be\u00c7\u0006\u00d3\u001d\u008a\u00b6\u00cd1\u00aa7)<+R\u0082/\u00aa\u00c7 \u0002\u0007\u0088T\u00c0\u00a4\u00f8\u0093\u00d2\u00d7\u00e3\u007fc\u0087\u00ad\u0098\u00deC\u00ad\u0088G\u0084\u0004\u009d\u0094\u00c5\u009f\u00831\u00c39b\u0018\u0091\u0095\u00ac\u00ef\bA\u009f\u0088\u00b0\u00c5i\u00e4\u00a4y.\u00bf_\u00ed\u00192Z\u00f2\u00b9\u0099@\u0080o\u00fcN\u00a8\u0098\u00c5\u001a\u0094\u00b4BbE\u000b\u00d2\u00ef\u008a\u000b\u001b\u00b3\u00c9\u00d7\u00a67@R\u00b1x\u00b8<\u00ad\u00d1pM\u00f5\u00a9\u00b64\u00f3\u00b1b\u00a7\u001a\u00b7\u00d8`\u0006z2\u00e8\u00baj\u00ac\u0011\u0081\u00b5\u0086\u00fe\u00cen\u00ec\u00d0~\u00a9(\u00f1<[!B\b\u0000\u00d9o\u00d8\u0099\t\u00aa\u00b3\u00fd\u00b4\u00c0c\u00f7#\u00ad2\u0003\u00c5\u00a4\u0092\u00a2P\u00b8\u00c5`\u00e8\u008ef\u00ca \u00b2H\u001f\u0085\u0018\u000f\u0093\u00e1\u00d005\u001f\u00ea\u00eeMC\u00e9\u00d4\u00ad/{_\u00928mn\u0091\u00bd\u00b0\u0018!\u00e5\u00c9um\u007f[O\u00de\u007f]\u0002\u00a18s\n\u00c8\u00f7\u00cc\u0087\u00f8\u00dc;i k\u00d7T\nr\u00b9\u00f5\u0001\u0095\u00bc\u00c9}R\n\u00b8\u00bb\u00dc\u00ff;W\u00e8j\u00ae.\u00ab\u00e1\u00c9O3\u00aad[ rh\u00c6\u00ac\u00a0W\\\u00e1m\u00feW\u0019\u00ee\u00a397\u00b6_M\u008cCW\u00ea\u0092\u00a3\u00b1[\u001f\u001a\u00d4\u00e2\u009e \u007f=`\u0081C\u00e6\u00f0\u00a3\u00e2\u0019\u0019\u00f0\u00d7\u00107*\u00de\u00bf\u00d3[\u0003\\iK]#\u00ac>@\u007f`9\u0010\u0012\u00a2\u000f]X\u00cf\u0099\u008f\u00fdBQ\u00dc5\u00f2\u00d5% \u001evX\u00f1\u00a2\u00f7\u0098\u00e5R\u0091\u00bc\u00cb\u00a9\u00bc\u00ed-\u00d6&\u00c6\u000e\u00e9)\u0083N`\u00e37\u0002\u0005\u00e7\u001c\u00d9(\u00b3\u00de6\u00a5|\u007fR\u0006W\u00e6\u00c3\u00b1__\u00eb.\u0096ZW\u00e3\u00c8w\u00c0F\u008fx\u00f2\u00d6\u008f&H\u00ac\u0005l6b\u00b2+F\u00e6\u0018\u00ac1\u00b4\u0098\f&\u0095<\u00d7\u001b\u00d1]\u00de\u001d\u00f0&\u008f\u009c>/JOM\u0002";
                                var28_19 = "[[\u0014\u00fb\u00f7u\u0007{\u00e3\u00da^\u00a2\u0097\u00c2\u001d\u00e65\u00f4\u00e7\u0093g\u00e7\u00d5f XVffxt\u00d6\u000bv9\MainhandTotem\u00eb\u00f1\u007f\u00b3q\u00e6mj9\u0093\u00c8\u00a0\u00cdo\u001f\u0099\u00d8\u00c3\u00c3\u00fa(\u00f7|u'4\u0081$\u00ec\u0019KYm\u007fp2\u00a0\u00f7\u00fb\u00f3jlG\u00ffb\u00cb\u009f\u0019M\u00d0\u001eZR\u00ce6\u00ec\u0092\b\u0088\u00b7i\u0010\"X\u00d7KR\u00c5\u00f8\u00c7\u00eal\u00dc\u00a7\u00ab\u0003\u00c8\u00a6 0O\u0081\u00f86e%\u00e3\u00c8 D\u0099j1\u00ddG^\u00d6\u00a5}\ru\u0019\u00bd\u007f\u0011\t\u00938\u00ce\u000f\u00ee\u0010E\u00cd%iv1\u0017\u00b32\u00fc2\u00e6\u0097$(*\u0018\u00f2U\u00ac\u00f9\u00144B\u0005\u00f4a%8\u00f9\u001c2\u00fd\u00fc\u008f\u00e57\u00baJ\u0094\u00ea\u0010\u008a\b\u001c\u00d3\u00f55\u00f5>\u00dcM\u00af\u009f\u00e7\u00f2\tM\u0010I\u00b8\u009eR\u00bd\u00d1\u001a\u00fada\u00b81\u00b2\n\u0090\u00ed \u00e2\u00fb\u00a8\f\u00dc\u0010\u00bfe\u00b1 h\u00d0U\u00d8\u00acY{U#D\u0088\u00ca;oD\u00d4\u0099\u0084M~\u0098\u0085(\u00c6g+\u00d3Q>\u00de\u00a4\u00c9\u00c0jkd\u00b5\u000f\u001ac\u00e5\u009abk\u00afW\u00e1-\u00cb\u0094*\u009d\u00cc6@\u00b0\u00cc(\u00fd\u00cfN\u00f1\u00f3 \u009f\u009b\u00f4\u00a8\t\u00ce\u00e7FRS\u00ec]=\u0017\u00ca\u00d3\u0081\u00ab\u0081W\u00a3\u00c5\u0016\u00a0\u00f1\u00eae\u00a7\u00a88u\u009a \u0092Z8W\u00bf\u00e4\f\u00fbI\u0019\u008d#e`\u00d2\u00f0\u001a\u009b\u00ab\u00a6\u00a8\u0004\u0091\u007f\u00bc\u0096\u0086X\u00d8\u0090\u00b8\u009c A\u0086\u00d3\u00be\u00a7\u009eI@\u0019q\u00eb*\u0001\u0082[]\u00a9\u00deK\u00c8\u00d1\u00b9\u00d3<\u008dF\u00f59\u00c5\u00a3\u0087\u00e8(L\u000e\u00e9{\u0012\u00b8\u009d\u00f5\u00dc\u0004*\u00e0\u00e1\u00b7uf\u00a2\u00a3\u00a8u+\u0088[\u0019cR\u00a4l\u00f5?o\u00bba\u00f1/Z\u00b3]\u00f5\u00d40_\u00ca.\u00b3,Vc\u00c7\u00e8\u00f1\u0085\u007fv\u00fd\u00ff`\u00f4/\u001b:\u00ed\u00d8\u0004l\u00ae\u0001s\u00ef\u00b1i\u00c3\u00f7JI%&@u:\u0081.y\u00d0\u00b0\u00ea\u0017\u00ca\u00f28TH\u00a3ay\u00dd\u00c9/.(%lH\u00bc\u00e2\u00f6FH4\u00dc\u0096e?\u00a3\u00b2\u0099D\u008d\u00fc\u00ae\u00eeQc\u00cbZ\u00f1\u00e6\u00ad\u0018\u00a0.\u00d8\u00c5/WatermarkWidget\u00c5Z\u007funm\u001eQT\u0090< [\\\u00e3\u00ee\u00fa\u00e3Q\u00e6f\u0094B!\u00c2\u00f4\u00e0\u00b7\u00ca\u00faf\u0084\u00e9FJ\u00e0\u00a7\u00edC\u000f\u007f\u00beda(\u0094\u0019\u00dd\u00d1\u00c7`\u00f2$\u00cf\u00ea\u001c\u0018\u0016\u009b\u00df\u001b\u0081\u0017\u00f3J\u00c0\u00c4\u001f\u00efK&I\u00df\u00b0\u00e8A\t\u00bbOR\u00de\u00129\u00a3\u00f1(\u00f0\u00c2u\u00d5\u0096\u00bbQP\u00f4\u00a0P\u001f\u00c7_\u0095`X\u00b4H5C\u0095U]^\u00b7\"\u0080\u00bb\"z\u00afg\u00a1\u00f4\u00f9w`} \u0010lu\u00ea\u0005\u00caj!\u0086/\u00eb\u001b%\f\u00e5\u00a84(\u00d3\u00f7\u00cePi\u00eb]X;\u001a,\u009b\u00e2S\u009d`\u00d5\u00c2L\u00aa\u0003(v\u00eah\u0012\r\u0017%f\u00f2\u0092\u00e6K`j\u00ba$\u00c8\u008a \u00f4\u0090t)\u00f0!\u00da\u00b4\u0002\u00056]\u00bc\u00ac\u00e5.N\u008a\u00fd\u0093\u00ab;\u00ee\u00a0\u00cb\tH\u008e\u00e1\u0081.\u007f hj\u00d6\u00e5\u009a1\\H\u00a5y\u00ea\u00e3\u00da\u0082\u00be8v\u00cd\u00bf\u0007\u0081UW\u00e0\u0002~\u00d2\u00ad\u00b1B\u00a3\u00bb\u0018\u00e8\u0096\u00dax?p\u00ea\u00e1q\\E\u00c2:\u00875\u0011\u00e2\u00d6\u0084\u00a1\u00fb\u00c2IG ]xzb!\u00b1\u00b1\u00f5\u00c0\u00bb\u00dd\u00eb\u008c\u0019\u0089C\u000b,\u0015m#\u00dd\u0001(\u00f05\obfMemberA\u00c7\u00b6[o `/\u00b0y\u00f9Qt\u00db\u0014a\u00fe\u00da*N\u00aa4\u00adSw\u0089z\ItemScroller\t\b\u00f1\u00a6\u00a4g\u0015\u00f9? \u008d\u00dc\u0011\u00d7\u0012\u00dd\u00e2:i\u00d2\u00bbh\u00a1\u00ca\u00c2\u0004F\u009a\u00c8\u00e0*\u00da\r\u0000^\u00cfwz\u007f\u00fa\u009c\u00a0(\u00fc\u00dbj\u00fa\u001c\u00ef\u0090\t`+\u001a\u00b5\u00a0\u00af5q\u00a9\u00997\u00aag\u00b7rm5\u00dc\u0080\u001es\\\u00bf7\u00126O\u00d6x+\u0016+(\u0097\u00bd;@\u000e\u00f3\u00c3\u00dd\u0088\u0088\u00eb2\u001f\u00f1pw\u001f\u0011\u00a8\u00f6\u0088\u00d9\u00d9\u00a8\u00f8\u009d\u0016\u00e9\u0086\u0081N\u00eb[;|\u0005\u00fc\u00dbj\u008f \u00bb\u00c6\u00cb%\u00d8\u0083\u00b8\u00b7\u00e6\u00e8kc\u009a\u008d\u00d0\u000b\u00cf\u00ef\u0000\u0080{N1\u0003!\u0002b\u0099\u00e0\u00d4s\u001b \r\u00cf\u00a4\u00ae\u00a5\u00d2\u00e7\u0018xZ\u00d88\u00b3\u00df\u0015\u00c5\u00aa5n\u00b5xJ\u0084\u00f3l\u00a4\u000fX5\u00c0\u00ccD g\u0091\u0096\u0095\u00de\u00c4\u00a6\u00ab\u007fXs\u00f21\u009f\u0016\t\u0089\u0012\u00ac\u00dfwlF\u001c\u00af\u0012+#\u000e}\u0082\u00b1(\u0085\u00e7\u00dbYq}\u00f0\u00e7\u00f9\u00d4\u00a2\u0097\u0081)v\u0084\u0091,\u00e0c\u00a2\u00b9s\u001b\u0088\u009d\u0014\u0018u\u001b\u00d9\u008d\u00cdP\u00d0`\u00d3\u0091\u00c0\u00f8(\u009f<r\u00a7MeK\u00fc\u0091E8X\u00cc\u0013\u00f09\u0082\u00f1:I \u008f\u00c2\u001d\"\u000f\u0017\u00ee\u008cv;\u00c0\u00c9r\u00ae\u000f\u00d7\u008aa\u00d0(\u00db\u00c9\u00d4Sc\u00cc\t\u00d1dz\u00a3\u00e5d\u00b8\u0080\u0018o\u00c4t;\u00aam\t\nP9\u00c5\u009cq\u00a8u\u0000\u00b6X\u00d9\u008c\t\u001a\u00cb\u0015\u0010\u00b8\u0011\u008f^\u00d1\u009b\u00cdh\\\u00bb9\u00eb?e\nB(\u0013\u00c8&\u00df\u00df\u00a4\u00ce\u0093\u00a1\u0010\u0099\u0096q(\u000b\u008e\u00d3\t\u00e3o\u0007\u00af6\u00f3AF\r\u00f9\u00f7\u00c2\u009a!\u00e3\u00bdq~\u00ad\u00f2\u00b2,\u0018fT.\u00c2\u0002\u00a4\u00ab\u00f4\u009c\u00d2\u00e1\u00bd8\u00c3\u0099\f\u00f7\u00b5\u00e5d\u0000t?]\u0010\u00b9!v\u000e\u00ac\u00f0[\u00ab+5\u0014N\u00d7\u00cf\u00b6$ \u0091\n u\u00ea\u008c`\u0089\u000b\u00c7mZ\u0092,\u0081zy\u0099h2\u00e8\u00da\u00fd\u00c9\u0011Qc\u0004%v\u00d7\u00a2(\u001c\u0004p\u00da\u00d70w\u00c7*W\u009f\u00f6\u00f0\u00dav\u0088w\u00cbnm\u0085\u00fe6P\u00a1\u0087\u0085G\u00e8\u00b1\u0017#-\u00e2\u0019\u00d4\u0092\u00c8\u00f3\u00cb(i\u0000\u0097\u00c8\u00ee\u00baE\u00b6\u00fd\u0088Y\u0006`:r\u0098\u0084~\u0004\u00c3gzt\u00b7\u00c9*\u009dA\u0002_\u00e7.\u00be\u00feS\u00caT\u00b8\bF(u\u00a5\n\u00b3\u008c\u00d4C[#cd\u008d\u00c6[\u00e1\u008b\u00d2q\u0082\u0017H_a\u001f\u00c7a\u0081\u0013.\u00ee\u00c6b\u00e0\u0080\u00cd\u00fa\u008d\u0001\u0083\u0007(\u0088\u00ec\u001e^zg\u00d6i\u00ed\u0097\u00cc\u00c6\u00f7\n07\u00f3K\u009cv\u00a2\u00dd\u00b8\u009c\u00baf\u00b2\u0007\u0099m\u008a\f\u00a5\u0017\UI*\u00f7f[(W6n\u00d0.\u00b1\u00153\u00a5\u00d9\u009bM\u0004`\u0015\u008ch:u9\u0006\u0006\u00dd\u001e\u0081\u00f8\u00d3@\u0090\u001f0\u00a7\u00c5q~=N\u009a_\u00ce \u00fe\u00eb\u0083M}1\u00855\u009bO\"\u00a9<\u009d\u00c2\u00ef\u0016\u00c4\u00cbr\u00adrgs`@'\u009a\u00e2\u001a\bn\u0018\u00d3\u00c0\u000eJ\u00ca\u001c\u00f9\u0089\u00a5\u00c7M\u0088\u00d7\"+\u00b2\u009f\u00ac\u0010\u00da\u0013\n\u00df\u000e\u0018\u00a97GA\u00ecX\u00bdr\f\u00a9^\u009b\u00d1\u0094\u009bE\u0092\u009c&-v:\u0081\u0097 k\u00b2\u0014pk\u007f\u00c3\u009e\u00c5\u00a7\u0004.SZet\u00b2\u00a1g\u0090\u00fcIxOu\u0083\u0090\u0007{j\u00e6p(\u00a5\u009e\u00eb\u00fb\u0002\u0087\\D^\u00de\u00f7\u0019\u001e\u0091tn\u0002\u00df\u00f5\u008b\u00d0\u0082w)i$\u00ddDO\u00c9'\u00c5\u008e.\u00e9v&\u00fa\u009e\u009b@\u00edM\u001a\u00f2\u00ea\u0093\u00f3\u00c2\u00a3x!:\u0081\u00cd\u009d1\u0010s\u008cv#`\u007fA\u0018\u00f9M\u00d9\u00a9\u00a8\u00a6\u00e6\u00aa\u00da=\u00f2\u001d-\u00d1\u00bc\u001b\u00fa\u00db\u00c4\u00c4\u00d0\u00a5\u00b3qL\u00d0\u00bc\u00c7`\u0086\u00baD\u009fg\u00ea\u0095b\u00e7\u00c6 +.\u00eb\u0014^\u00d0\u00c2o\u00dbp\u0088}\u0004\u0004\u00cc(\u00ac\u0095\u009d\u0082\u0098Ve\u00bc\u009b\u009eBh1=P6(mf&V\u00cc\u00ab\u009a\u000b\u00e6\u009c1/\u00e2\u008fu\u0097.J$^\u00f6\u008b\u00bf!\u0007\u0007\"s;\u00d5\u00ce\u0005\u00f7\u0090\u00aa\u008ee\u0087$w 4\u00ae\u00fd\u00cf\u00fck\u0088 \u001d\u00fba\u00d7\u00f5\u0088\u00d9l{/\u009a\u009d*\u00bf\u0018\u00e2\u0085\u0084[\u00e3\u00f2\u0007\u0091\u00920\u00cb\u00e0R\u00a5\u00ad\u00d9p\u00fa\u00d8\u00f5\u00ac\u008a\u008d3\u00ea\u00a8\u00a3\u00ff\b\b&wQt\u00a9\u00e6:\u00cf/\u00fc\u00b3\u0082\u00c4\u0010\u0004\u0001\u00e3f\u00ed\u0016\u00b3C\u0086\u00bfD\u00a3\u00be\r >9-\u009d\u00f5\u00f8\u009d\u00eb$z\u00b8\u009c\u0087;7\u0004\u0081\u00a0\u00e7i\u0019?\u00bb\u00beas3\u00a1\u0089\u000b\u0091\u0004\u00187\u00bb.U\u00cd/\u008d\u00c4\u00cb\u0007P]3}B\u0003\u00f9U!\u00f6F\u0015\u00d1\u00dc\u0018\\ \ToolSaver\u00c6\u001cT\u0086\u00aa\u00a1\u0099\u00c5w\u00b8\u000f?\u0085\u00169\u00db/y\u00e2* \u0016\u00ec\u0098C#3\u00a2w\u0013\u00ea-b\u00af\u00ec\u00d5\u0084N\u00dc\u00e0B3\u000b\u00e7\u00df$\u0083\u00fb\u00bc}?I\u0010(`\u0096\u00b7\u00b4\u0082S\u00d7.\f\u0093/\u00d9\u00ce:E?\u00c8\u00ac\u00ff1\r!\u0015wr,+\u0087\u00d2\u00e6\u00eeZ\u00e5\u00d6\u00ec\u00fa1!\u00d7\u0007(e\u00e7k\u009a\u00af\u0013\u007f\u0095\u0017\u00e8x.\u0089L\\\u00f9\u00eb\u0083\u00ae\u00869*\u0080\u00cd\u00df\u0014b\u00cf\u00fa\u00d4\u0096L*\u00fe\u009b\u00ee\u0088r\u0002\u00b2(\u00c3\u00d0\u00ef\u009cC\u008b\r\u00d6\u0013H\u00fby%\u0088\u00a9zP\r~m(\u0016\u0003\u00b7\u00ba\"\u00b0\u00975(\u0007\u0001\u00bf2\u00be\u00b9\u009a\u0002\u00dc\u00ba \u00b0\u00b7\u0003y \u00d6\u00d5\u00e9@0[X#d\u00f2\u00feZ\u0010A\u0093\u00e6(\f:\u000eY\u00c3\u00103\u00cf\u00a4B :\u00a3\u00c5\u0007\u00c3\u0099d\u00f1S\u0017\u00ed\u00ac\u00b8\u0081\u0094\u00f6\u00ce}\u00c8\t\u00e7j\u00f0\u00964\u0005\u00c2\u00df\u008e\u001a@f \u00bd\u00a9\u00d9\u00a2\u009a\u00b7\b)\u008fc\u009ek\u0016\u0003\u00be6\u00c39\u0015\u00fb\u00aa\u00ec\u00bd\u00dd\u00adq\u0006\u00b7}\u00a1\u0080\u00e80\u0099\u008dInb\u00ea[\u009e_t\u0014\u00e1\u00ae\u00c7\u00efo\u001ceY\u00ae\u0014*?$\u00a5\u00d2\u007f\u0095q\u00dfzd\u00f0\u00e7i\u00f1\u00ad\u00ef\u007fZ\u0003\u00dd\u0091\u0018h\u00b4^\u0010 WX`\u00aeys4Z\u00b0\u00ee\u00f1\u00b3\u0091\u0003\u00ca\u0082\u00ae \u00da\u00ee\u0007\u00db9\u00b4\u00f1\u00cc\u001bi\u00f2{D\u00db m\u0019\u001a\u009bE@b~\u00155.\u00c9l\u001e\u00aes\u00a2k\u0094n\u009f\f\u00e3\"\u00ae*}ZasbL(\u00e9G%\u00d818,(\u0084Z6~\b\u00b8\u009b\u00db\u0017^\u00ac\u0083\u00e6\u00b7\u00b0si9;Sf&\u001f\u000f\u0087\u00e7?\u00a1kU\u001bu \u0094\u0084\u008a\u00bf\u00cc\u00cb\u00eb\u00e1\u00d3\u0018\u00faJu\u00b5,\u0002\u0083\r\u001fq\n\u00a0W\u00f6\u00dc?\t\u008cgQ\u00f1\u00bb8{Ru\u001e\u008f'\u00e6f\u00b0\u00b2\u00c6\u0011\u001a\u00a1\u00fdt\u00aa\u00a6+M\u00ec\u00aeYv\u00cf\u0018\u00e5\u00a54)\u00d7sR7\riZ\u00ba\u00f7W\u00f0\u00a1\u00f8\u00cd\u00b8\u008c#\u00ff\u00ea60\u0003[\u0097\u00fc. <\u00a20Z\u008d\u009b^\u0085\u00f5\u0003\u0086\u00ac#\u00e5\u009fT>\u0084#A 0b\u000b)\u00ea\u00df\u00fa\u0019\u0000\u00b3\u00ca(\u000b\u00a7\u00ef\u001edyR\u0002\u00ff\u000e\u00d6{[`\t\u00aeI\u00a0%\u00d81\u00c9\f\u00af\u00a15\u0002\n\u0004\u00b6m^\u00be\u00d1\u0095\u009d\u0001\u000b\u00f8H C\u00d0P\u00e3\u008e\u00ac\u0000m\u00b2TK\u00f9\u00f1\u0087\u00cf\u00b1\u0083V\u00ef$\u0002\u008c\u000f\u001b\u00ae\u0014x\u00eb\u0005\u009c\u00c6~(j\"\u00adZ\u00b7\u0014\u008b\u00d0\u0097\u00aa:\u001a*B\u009azP\u00c4\u00f0\u00bcj\u0010?O\u008f^S3\u00eaF}\u00a7\u0092==\u008c3\u00cfI5\u0018\r\u00ef\f\u00d9u\u007f\u00ea\u0087,\u0092c\u00b6\u00db\u00e6\u0095\u00ea\"J\u00db\u009c\u00f9\u00059\u00a8 NvM\u00f9\u001fr\u001b\u0016T\t\u00a6\u0089\u00c3\u00f0\u00fc\u0005\u0004\u00a01\u0088\u00bd\u009c:\u00c6$\u0019%\u009cq\u00a4R\u008d \u00f04\u00b4\u00ef\u0004g\u00cf\u0094\u0006\u000f6,\u0011dNq\n\u00f9\u0016\u00fb\u0017\u00ee\u0002!\u0007\u00a8\u00fb\u00b4~\u00b36\u00b3\u0018\u00f5\u0016\u0081\u00b9\b\u0002\u0014\u001b\u00df\u0082\u0010DU>\u0098\u00daG(\u0080,\u00e7\u00c0\u00cc\u00fb\u0018\u00a7\u00e4\u009b\u00b0\u00cee\u007f!\u00fa\u00e5\u00977\u009ea8}\u00a6\u0085|\u00c0\u0019\u00d9f\u00dd(\u00ddUN\u0091\u0093\u00cbO\u00f7\u00fc\u008b\f\u0010\u00b1y\u00aa\u0085\u00c2\u0090\u00af_\u008e(b%g\u00be)?*y\u00baO]e\u00cd\u00d7\u0091\u0002\u000eF(vQ:\u00c7\r\u008c\u00b4\u0082]\u00e8\u00f3\u00bbt\u009c\u00b8&g9\u0098\u00b5\u00bf\u00f3\u008d.\u009c\u00b4\u0098\u001b\u0019\u00ea\u009a\u0092xg\u0007t\u00b8\u00cd\u00b9\u00ee \u00d0[\u00c0\u0001\u0013\u0013Fa\u00f7\u00d3\u00ba~\u008bo,m\u00b0\u009a\u00e5\u00f0\u00d3\u00f8U\u0081\u00f4[^\u001a\u00b8\u0098\u0018\u009b(\u0007w\u009d\u009e\u00ba\u00c0F\u0017m\u00aa\u0003\f\u008b\u0011\u0013\u00cb\u0085\u00f2\u0017\u00f6G\u001f\u0010\u0097\u00e7\u00e8z\u00ff\u00dd\u0088\u00e6\u0092\u0004\u00ab\u00ee\u0093\u0090{\\\u00f8(Qj\u0090\u00919\u00809\u008fz{\u001e\u0083\u00d5\u00f1\u00d5\u0015A@\u00f4`\u00bc\u009c\u00c47\u00f2\u00bb\u00cf$\u00b1 4i0\u00da\u00e3o\u0097+\t\t\u0018\u00d1Jq^83\u00c7\u008c-\u00ec\u00ab\f5e\u00f7\u00d5\u001c\u00f2\u001a\u00d8\u00da\u00ce\u008b^(\u00e9\u0010<\u00cd\u00bc\u00e8G\u00ff\u0007\u0017\u00ae\u00aa\u009e\u00ac\u00d9\u0003\u0081\u0085\u00bd\u00bf\u00ad\u00c4g\u0015J\u00de\u00e5\u00137\u00c7[&\u00e0\u0086\u00cd\u0087\u00d3\u00bc\u00a2| \u00a0\u00ea\u0091\u0080\u00bc\u0089\u00d6\u00063\u00a8\u00c5F3)\u00c9K\u0080\u0016\u000bD\u00d1\u0016\nT\u00b6YUC\u00cdH\u00e8/\u00181m\u00ef\u00cfl.\u00ca\u008bJ\u0099\u00a5\u00f3\u00cd9\u00f3{\u00b5+\u00d8\u0098\u0093\u008a\u00f3\u001e(\u00b7\u00db\u00cb\u00ddAe\u00e7\u0016\u00a1\u009d\u0011\u00e0\u008e\u00a4W\u00d6\u0080\u00e5\u00c2\u0080]pF_$Z\u00cd\u0004/e$\u00d2d\u000e\u0098\u00c6\u00c0\u0094\u0090C(\u00d6\u00bc\u009d\u00b1\u00c8\u008d\u00d83\u001d\u008e\u00ce\b\u009fr7k!x\u0099n\u00a0\u00911M\u0007\u009c\u0094\u009d\u001a*H0/\u00fa\u0000$\u00bd\u009eM-(<\u0090\u0012\u0015\u00fe?\u00b4\u00bc\u00e8Y\u00ad\u00b4\u0016\u0010m\u001a\u00bf\u0089p2\u0014\u001d\u00a7\u0004\u00e3\u00c0^\u00ff\u00b5f\u00c6\u00d8a\u00a8\u00b4\u008e\u00ea\u00a4\u0093\u008c\u0010:\u00dc\u00f8\u00bd\u009a^\u00d4\"\u009d0\u00d5\u00d6$\u007f\u001c\u00b0 9\u0011\u00ca\u0095z]\u00a8\u00ed\u00dd\u00ed\u00eb\u008f\u0093\u00b9\u0017\u00ee\u00db\u00cf&\f\u0019\u0089uv\u00cbAh\u0090\u00f7\u00abY\u00e9 \u00adkTN\u0086\u0089ie\u00d6.\u00c3\u00ffav_\u00b2\u0007eY;\u00e6\u008c\u00a0s6\u00f1\u00ac\u00c3\u0019\u00dd\u001c\u00f0\u0018\u00bf\u00d7\u00ac\u0006\u0088\u0004qXP\u0004g(k\u009e\u00fd\u0000\u00a5i5\u008e\u00f9\u0000\u00a4_ \u00e9FyK\u00fb\u00ab\u0092\u009a\u00d3\u00d1f\u00c1\u00d0\u0083\u00ad\u0011\u00c5Y\u007f\u00a9IVO,AE\u0015K\u0011tm\u00ba(\u00f2\u00ed\u0013l\u00eb\u001e%\u000bA\u00b69\u008e\u00bd\u00b9\u0090\u00f9\u0087o\"R\u00fc\u000b=\u00bd\u008d(%\u00b3w.\u008bO\u0087\u001e\u0097\n\u00c0\u00d2\tF0\u00a2\u00c0\u00c2\u00e2\u0092\u00d0\u00b4\u00c6\u00cbm\u00c4'\u008b\u00f0\u0011\u00dd\u00feZ\u00a0\u00ac\u00bf\u0097\u0083]\u00045\u00a0h;\u00f7\u00f9\u00d4-[\u009b\u00dd\u00a4u\u00a7\u0089\u0089\u001d\u000f\u0000\u00ff\u00d9\u00ba\u00cb \u00aa\u00a9\u008d\u00feuC#\u00c4\u00f5\u0090w[\u00f6\u007fU\u00a3\u0015\u0086\u00aaExxU\u00ec\f\u00f8M\u00af=\u0000\u001c\u0080\u0018*y\u0089\u00fd@\u00dfw\u00cf\u00cf\u00c5`\u0095df!Ja\u0099N)\u00b3\u00fc\u00a8V\u0018P$\u00b5\u00b6T\u00af\u00d6\u00b6qc\u008b\u008b\u00e9\u007f1\u00aa\u00a6~,-\u00ae\u00db\u00d7r\u0018\u009c\u00a7\u0087\u00eb\u008f\u009bd8\u00f1U\u00da\u0003\u00969K\u00f0\u00c5\u00a0C\u0094\u00054\u0019\u00a9 \u00ab{\u0090^\u00f2O-\u00bc\u001c\u00e0\u00ac\u0086C\u009b\u00ee\u00d0\u00ac\u00884rq\u00b0\u0081\u008dz\u00134\u008fhx\u00ecf\u00181\u0093\u00b3\u008e\u00beE\u0086\u00ac\u0080\u00f5\u0090I6\u0011\u00ac\u009d=\u00a6\u00dfg\u00bb\u0015\u00c8<(\u001a\u00a1)%\u00a6\u00fba\u00f0\u00fe\u00e4\u0003_7Q\u0080\u00d3\u00f0f`\u0001e\u00f9T\u0011\u0000\u00c2N\u00e0\u009ah\u00d4\u009afE\u00a6\u008b\b\u001b?9 \u008b\u00e8^\u00f7\u0019K\u000b\u00f0\u00d8aP\u00c3l\u008d\u00ef\u00f7LW\u00df\u00c5\u00c6F\u00b4\u00f6\u00c8\u00e1\u0014\u00d2\u00f1\u00e1\u008dW -=\n\u00e8\u00f6\u0085\u000f\u0015$\u00e4\u00b3\u000bQ6\u00d8\u00f0\u008c\u00aek\u00b8\u0002\u00fe\u00b1\u008e\u00ab\u00de+Mo\u00dc\u00d1\u00a4(H\u00bd\u00a4}}\u00a4\u00ffT\u00b0q\u00f6\u0006\u001eu\u00dd\rF\u00ea\u0005\u00e6\u008aoFk\u00f8\u00de\u0013Eb\u00a8\u009dYe\u00d0\u00f2\u00d0t\u00d7\u009c\u00ab\u00181\u00e4~P&\u00cd\u00d9d\u00cd\u00b6\u000b\u00bc\u00e7\u0013$\u0080\u0099\u00dez\u00d6\u00a4?o\u0097 \u00c0=\u00b5\u001b\u00ce)\u00d6k\u00cf\u0092\u00b3\u00ec\u00ffr$\u0085\u0014FI\u00a9\u00ea\\Q\u00dc\u00df\u00e4\u00b1\u00ee\u00f2\u00f7\u0006\b(\u00fd\u0005F\u001dC\u00e9\u00ea'\u009e\u0011\u00b3\u00e2\u00048FD\u00bd\u0083\u0092m,\u00f7\u00e2\u0092\u0096\u00af\u008a\u00b6\u00e7$\u00ac\u00fe^\u00bb}\r\u00f3]\u00f8](\u00e3\u009ci\u008b\u00d4\"\u00f0\u0089\u00af\u00ee<\u008cz\u00a1\u00e9\u00ae\u00ee\u0012R\rv\u0085m\u00ff\u00c5\u009b\u0007\u00b5\u00f3_\u00f4F\u00d6\u000es\u00e8$&?=0\u00e9\u00e6P\u00b4\u00e9\u00db!\u00e9\u00bd0\u0095\u00d8\u00d7\u00b7\"\u0096\u00ef\u0080\u00bd\u0099Y\u00ba<\u00e4M\u0095k\u00bf\u000b\u00c7\u00013\u008e\u0019\u0086\u00b2\u00a4\u0088\u00b8\u00a10\u00d08,a\u00ec=\u008a h\u0082c\u00ab\u00d8\u00c4`\u00a4\u00ec\u008cmWE\u00f9 \u00e3>\u00e5\u0080q\u001f^\u001a\u0005\u0014\u0085$\u00ed\u00fdNJ@ u\u00aa\u00b9\u001d\u009b\u00fe\u00e9\u00d5\u00d9\u00d0\u00f0V\u00beX\u00fd:L\u00120\u0011\u0089\u0097\u00c2\u00d7Zv\u00da\u00df\u00a4\u007f\u00c0?\u0010\u0004\u00ecW\u00f9\u0088\u009f\u0001\u00d6\u00a1\u00a8\u00bbn'D|\u0094(\u00b5'E\u0097b\u0013\u00d1\b\u00ba\u00af\u00f5\u00b9\b\u00dfpp'K\u00d6\u00ffC\u001f\u00b7\u00e2[\u008c\u0018GU\u00aa\u0011\u0080\u008c_\u00f7\u009e\u00c6\r\u00f4\u0089 \u0014{\u0015\u00ec\u00f28\u0090\u0007g;y\t\u0093q\u00ca\u00ce\u0004\u0010\u001b\u000b\u0089\u00c9\f\u0019S\u0092x\u00d7\u0090\u0019\u00f7\u0091(\u00b0_\u0081\u00cf\u00d48\u009f\u0092\u00a9Y\u00d0\u00844\u00c4\u009f\u001a\u009e\u00ebyh\u00b2j\u00b5\u00fc%\u00e4(\u00a0\u0098\u00f7\u0014\u0099\u000b\u0081\u008e~T\u00f2v\u00e8 \u00a1\u00c4\u00ef\u00d77^\f\u00ef\u0080PDH\u00f4\u008dCb\u0017Q\u00cf\u00e3\u0012\u00ff\u00dc\u0012\u00b91\u0010\u008d\u00aa\u00d9\u00ab\u00b7(Y\u00c7udA\u0081]w0\u00af<\u0005>E\u00a7E\u007fk)\u0005\u00ba\u0086\u00c7\u00e5\u009a\u00ae\u00d0\u00bb<\u00f7;\u0019\u00a8%\u00a2<\u001a\u000f\u0017\u00bb\u0018\u0099\u0082\u0016.x\u00db\u00dc\u0018\u00ee\u00c5\u007f\u00e3tk\u00f2\u00e7\u00f1\u00e2\u00c9{\u00e4P\u00fc\u00ea(\u0001\u00e1!\u00f3m\u0002\u00d2\u00c3\u0091~\u00de\u00f0\u0082\u00fc2!\u001e\u00b2g\u00b6\u0085\u00959\u009e\u00cb\u001cl2\u009as\u00e4\u009c<m\u00b7F\u00cf\u00cc\u009er SGNn{\fq?\u00cb\u00dc\u001f\f\u007f\fg\u0001u\u00902\u00e9G\t\u00f4;\u00ee\u0004\r\u00ecH\u00d2\u00d9\u00f8 \u00acA8\u00c3\u0095\u00fe\u00f6iz\u0018(K\u00a4\u00ae\u009eGr\u00b74u\u00cb\u00fd\u009d\u00cfK\u00bd1\u00f2\u00f9:^\u0006(\u001f\u00b3$\u0003,q\u00c8%\u0007\u00b16\u00d7;k\u009c\u0097\u00b7\u0019\u00db\u00e0@\u00a1\u00d4\b\u00e5\u001a\u00ac\u00b3)\u0010zF\u00b8\u00c06^\u00ea\u00e5\u00c9\u00ac(\b*v~-1\u00bd\u00ee|\u00e1:5\u00f0\u0096d\u00ef\u0015\u00c1\u00dd&\u0015\u00c3p\u0091\u00eb\u00aa\u00d0h\u0000\u00a5\u00a5\u00df\u00c1\u001f\u00bbf\u008d\u000bCq ,\u008b\u00b3\u00e5E>m*\u00c6:\u009cq\u00b2\u0081\u00be\u00d18\u00c3\u0016\u0014k\u00f1!\u00b1\u0087i+ v\u00d3$&(;\u00f4~T\u00c7 4\u000e\u00ca(\u00a1|\u0094\u0092\u0018\u0099v\u00dd\u00aa\u00bde}\u00ffi\u009dc\u0089]\u00b1#0_\u0010(\u00dc\u00ff D\u00e8{ \u00b0\u000f\u00d2\u00bf\u00b2-\u00c7|\u00ef\u0085\u00f1\u00b5N\u009a>\u0089qo\u00bf\u00a0\u00ed\u00a6\u00d8\u00df\u0093\u0088ya\u00eef\u00f1\u00b8(\u00e7Y\u0097\u001f?\u00c0W\u00e4\u0012\u00df\"\f\u00aeU\u0001laO\u00b1\u0012\u00f6\u00f8\u00d3\u00a4\u0000\u00c1\u0001|\u00fa\u00d1\u00e6J\u0000W\u00d6\u00c1\u00b3\u00f2\u00c9\u00eb\u0018w\u00d8\u0011\u00cdL\u00b6~\r}\u0082cb\u0085\r^J\u00e9\u0098\u00b8 \u00c0\u000e\u00fdW \u00f0\u00feT2\u001e\u00f4\u00aa\u00d6\u00a8n\u0099&h4V\u00fc\u0019z,H\u00feN\u001a\u00d3\u0081~\u008a--\u00aa\u00c9g \u0096\u00fb\u00af\u0092Y\u0094&\u00d6\u00e6\u0013fU\u00cf\r(\u00bb\u00e4\u0098\u00b7\u0082|\u00a6S\u00f0L\u00ac\u00fc\u00cd{\u00a4F\u00bd\u0018Sg\u00c1\u0080\u00b2\u00c3\u00d2\u00c4\u0004\u00b0\u00efr\u00d2v\u00cc\u0005\u00d5ek\u00f4M\u0096\u00e3\u00b3\u0018\u0010_0\u009f\u0003\u0092\u00a7+\u00f4Z\u0098z\u0093\u00b0\u0011uB\u00af}\u00cc\u00e8Up\u00dc(\u00a5t\u009dH\u00b1h\u00dcTzv}6\u009fz}:\u00b4\u0086j\u008f\u00a6\u007f\u0088\u0081\u0003ET\u007f\u00bd\u000f\u0081\u00a5X\u00acl\u00c0uT6+ \u00e1xM07\u00c9X\u00978,\u0087bS\u00ac\u009c\u009d\u00b3 ~\u0005\u00fd3\u00fa5\u000b-R\u00a1%\u0015\u00f2\u0081\u0010\u00adF\u00ac\u00d1\u00d3\u00fe\u0094\u00ecI\u00cb\t/\u00ab2\u00ae\u00de \u00ea\u0089\u00e4\u00dea\u00b0\u00a0\u00dfR\u0089\u00f9\u0081\u00bd\u0085I\u00e7\u00aeP\u009b\u0087`\u0082f\u00a9:\u00dd\u00d0\r^Y%C\u0010(F\u00f24G#W\u00c4\u00b3\u00e1E\u007f\u0095\u0084\u008b\u0092(\n\u0090\u00cd\u000eP\u0082\u0090\ry(A2 5\u00c7@\u0018&\u0016\u00b1\r#\u00bb\u00b8\u00feu\u00e6&\u0099;q\"~a\u0013s\u009eo|\u00f4\u0018\u00b6\u009d\u0002\u0010\u00eea\u00ec\u0013'A\u0002\u008b\u0086y\u00fe\u00a9\u009fb \\c\u00c1\u00dab\u0018`WatermarkWidget\u00f7\u0005X\u0019w\u00a2\u009d_\u00acW\rz\u0004\u00df\u00eb\u001d\\\u00e20\u00b4\u0015\u00fc g\u00cd'\u00de\u00ae\nK\u0099\u0093\u00bb\u0006)'\u0091\u00c7@[t(G\u001ai\u00beRj\u00c7\u0002~\u001d\u00fbAK\u0018}$\u00f6\n\u00eb\u00b2\u00d9\u00b6\u00e8\u008b\u000b\u00ce\u00e7j\u00f9v\u00e7\u00d0Fx\u00a9\u0080\u00e7\u00eb(\u00fa\u00c6\u00ca\u0084\r\u00e1\u00ac\u00a5\u00c2\u001eL\u00cb\u000e\u00de\u0014\u0097;z\u00e6\u00bf\u001eT;\u00d1j\u00ca\u0007\u00ea+\u0088$`\u00f5\u00960\u0097\u00c4W\u0090~ \u00c1\u009c\u000e\u0090\u00b6'Q\u00c2BY\u00caD,\u00e8z\rp\u00ba\u00dar\u0001\u00d5+(#s\u00d0\u00be=;T3\u0018-\u0096\u00bd\u00b3B\u00c8$\u0000\u00f0\u00b1\u00cfB\u00b7\u0014\u0099\u00bf\u0019=\u0086\u00e4%\u001d\u009bc \u00c8E\u0012\u00e1n<.\u0098\u00a0`C(v\f4\b0\u00ec\u0093$[H\u00dc\f\u00a9\u000bI\u00a3\u00974\u00a2$\u0010\u00d9\u00b4\u00a5\u00b8\u00aa\u00d4\u0092\u009e\u00f0\u00f6\u0096\u008f\u00dc\u0001\u0013\u00da\u0018\u00d8\u0002\u00e6\u0010>\u00ea\u00c1\u00d0\u0013-\u00cd\u000e\u0084\u00bd\u0000*\u0092\u00bdG_{]$\u00ef C\u00ed\u00a8m\u00abR2a\u00d76\u008b5\u00d1eo\u0084\u00b8x2\u00f5\u00af?\u00f3\u001f-|}\u00c3E\u000b\u00da\u0019@\u000b\u0000\u00f6\u0081\u00e6k\u009f\u00ab%\u0088\u00d4\u00ca\u00d7\u0013\u0083m\u00dfF\u0012\u000f^i{\u0007\u00af(dl{\u00e9d\bA\"\u008c\u001a\u00ee\u000e\u00ad\u0093\u00d81\u00daH_\u00b2\u00a1\u00ce\u0084%\u00fc\u001a\u00b1\u00c8rA\u00c3Kd\u00e3\u001e\u00b5\u00e1<(\u00f0h\u00bdE{\u0016\u008f!\u00d8[\u00d5\u00f2U\u0082q\u00beoY\u00c8Z+\u00df\u00fd\u00ae\u0012\u00e8U\u00c3\u0012\u008c\u001a\u00c0w\u0089\u001b\u00daW\u0095\u00a0\u00f9\u00186Y\u00a8z\u00ce\u00e8\u00c7\u0013O\u0098\u009c\u00dc\u009d\u0088\u001c\u0010\u009d\u00ecd5\u0003\u0081\u00ff\u00dd t\ElytraReplace\u009d5\u00da\u00b3\u00b6\u00e4\u00d39U\u0081\u00ff_\u00c2\u00d4\u00d5b\u0087\u008fa)~,\u00b7]\u00d2M\u00a4\u0019\u0015(Ky\u00b1\u0081[|ZT\nD$\u00df\u00e2\u00fa<\u0087x\u00c8\u00ebB\u00114z\b<\u0082\u00a7\u0093\u00a7\u00e1\u001d{\u00d9mp\u00e36V\u0014\\(>\u008c\u00be\u00c4\u00e5\u0098y_bTo\u00f0\u008a\"\u00a1(\u00c9\u00de<IW\u009cM\u00db\u0010d5\u0007\u00d8\u00b8\u00f3\u001c\u00ba\u00d9\u00145\u00b2\u00e4T\u00e3@5\u00c1\u00a7m\u00a9\u0096L>\u0099/B\u00d9\u00a2T\\\u00eaJ\u00f9g\u00f9\u009d<\u0011\u00f4w\u00c6m\u0095\u00f6q\u0096\u00e7\u0089\u00a6p\u0083\u0010\u008c\u00ad\u00afb?\u00b7\u00cb\u00b4\u00a6\u00ac\u00a4\u0006\u00cc\u00b6\u00c1\u00b5\u00dcuu\u00cf%\u00b5\u00b3\u00c9\u0019kk(J\u0010`\u00a8\u00b5\u008f\u008f&0\u0098|\u00b2\u00e3\u00be>P\u00c9\u00d7\u00ea\f\u00e39b{N\u00bbtG5\u001c\u00b0\u008c\u00ca\u00d8\u00a4\u00ef\u00e3\u0013\u00d6\u0017(U\u00c0\u00c2\u00d2W\u00f8\u0016%y\u00ac\u0015\"\u00f4\u00a4\u0087\u0016~$\u00e3\u0082PB\u0002eW\u00d5e:\u0096i\u00c0K\u00d7\u000f\u00de)\u00e7\u0018\u00df\\\u0018\u00a0l#S\u00d9\u00e6l\u00f7\u000e\u00e2f\r\u00eaiu!-$\u0093\u00d5^X)\u00d0(\u0013n\u00f3\u00e8r\u009b\u00c7\u00faF\u00bb\u00a4#f3&\u00e0)\u00e3\u00f2-\u0015\u00e7\u00a3xw\u00c4$\u00a5\u0002\u00e97\u00a5\u00c5\u000b\u00eb\"GUJ\" \u00cdV\u0081\u00039\u00ef\u0097(\u001c\u00c2\u009d\u0080\u00c9,\u00e4\u0099i\u009b\u00b7\u001d[\u0018r.F\u009d\u0083\u00daS\b\u001bq \u00e5\u00cc\u00ca\u00ed\u0086D\u0080\u00d3\u00c1\u00bd@:\u00f4\u00be\u00b0\u00e8\u00c4\u008d\u00b8\u0082\u00dfw\u000f\u00f1@1Ej\u00ec\u001a\u00e4[\u0018l\u00ea\u00bb&K\u00a8\u0081\u00cc2LK-<\u00af\u00d1$\u00f6\u00f8}d\u00f06g\u009d \u0003a\u00f5g%\u009e\u0080bk\u00f4\u00a4\u0012S\u00a9\u0094j\u00ab\u00a0A8\u00ae\u00bb\u009brX>n\u0017o\u00e2.\u0014\u0018j\u009e\u00d3\u0082\r#-;\u00bc%\u009e:\u0083T\u00ee@\u00f6\u00e6\u00f1\u0001w\u0016\u00fcI A\u00c9\u00f7G\u0081\u00e2_\t\u00f3\"\u000b\u00bc\u009f\u00ca\u00bf\u00f02\u00bdA\u00de\u00870^\u0095&\u00bafC\u00fa\u0016Qa0\u00e6\u0095\u00b3\u0081\u00ce\u008c\u00da\u00cc'\u00a2:\u001f1$9\u00ed\u00d7p\u00fb\u00f7\u00c9>\u0091\u00d5\u00c7\\\u008f\u00fd\"\u0018\u00b4S^\u00e9!\u00ac\u00ff\u0087>L\u00bd\u008c\u0010r/\u00ec\u00dd\u00b3\u0018E\u00cb\u00f4\u009e\u00a7\u009a\u001b\u00a1pP\u0019y>\u00a9\u00de\u00d7}l\fa\u0097G|m\u0018D\u001b\u0092c\u001f\u009f\u00cd)+\u008d\u001cX\u00b0=\u00b8\u001a\\\u00d4\u00cd\u00bc\u00c1W\n\u00a6 \u00b3\u00de3\u00b0E+\u00d2\u0010\u00ee\u00a7\u00978\u00b6\u00ef\u00f4\u000b! \u008c\u0081\u0012v\u00833\r\u0082\n\u00e3\u00d8:\u00cbb Rx\"\u009e`]O9\u00ef\u00c1\u00ees\u008aqHm\u00ef\u00a8f\u00db\u00be8d8\u0003\u0014\fp\u00b5N*\u0006(Z\u00c4\u00c2\u00f1\u0086\u0005\u00b7V\u0004\u00c2\u0007\u00ff\t\u00ef@60\u00b9Y\u00a1\u00d5\u00b46p\u00c4\u00b5\u00b1u\u0006\u00a3\u00f5\u0098\u0097\u00baMK\u00e4D\u00ed\u000f \u00c7\u00802\u00ab\u00e9\u00cb\u00e8{\u00e1\u00d9\u001b\fT\u0081\u00ca\u00dfN\u00a2\u00e8\u0005(w\u0086)\u009c\u0010\u00ad\u00df6R\u00edF\u00b8\u00f5\u00e5\u001e\u00a7\u00c3\u00b71~\u00b7\u0016\u00db}\u00d8\u00ec\u00e57\u00c4(\u0015\obfMemberA\u00d8\u00b0\u00fc\u00b8El\u0005\u00ab\u00a7\u0082\\\u00a6\u0014\u0013\u009e\u00af`\u00eb\u00e0\u0012\u001b`\u00ef\u0096]\u00d4q\u00a7\u00bb\u00ad$\u0080Q\u00e3\u00c1\u00e4\u00be\u0019)\u00d0\u00c9\u00de\u00f9c\u00d1ELb(\u00b7\u00b1#\u00d8\u00d5\u00acn8\u00c7r\u00e6\u0015[o\u00f6\u00e6\u0093LMg\n\u00a5B]=\u0099,G\u00bb\u007f\u00d0oj\u00bdd\u0012\u00e2\u00ab\u00d4\u00aa\u008c\u00aa\u0088\u0094\u00af\u00ab/\u0006\u00b1\u00b2z\u009f\u00d0\u00cd\u00d0\u00c6\u008520\\\u0095T\u00fe\u00d2\u001er)H\u0085)\nJ\u00d14\u00da\u0014\u00ba\u00d4/\u00a6\u0017Hw\u009c\u0013\u00d1\u00daM\u0019&\u00fb\u00833q\u00b1h\u00d4\u00f9\u00f6_\u0083G\u00f2!\u001er\u000b\u0015\u0081z\u0095Qw2 g\u0013\u00e0\u0093\u00e4Zo\u009c\u00d8tH\u000e\u00e7\u00eafE\u00b7;g,'>8\u00a8\u00fd\u00d3N\u0081\u0092\u0004Q\u00148\f\u00ff\"\u00e9Q\u0083N\u00e1\u00ae\u00dej\u00e7\u00bb6\u00d5\u00cde_\b\u0090\\\u008a\u00ec\u001b\u00d2\u0099^\u0010\u0002\u00ea\u0014`H\u00ea\u00aaO\u00f9\u00be\u00c7\u0006\u00d3\u001d\u008a\u00b6\u00cd1\u00aa7)<+R\u0082/\u00aa\u00c7 \u0002\u0007\u0088T\u00c0\u00a4\u00f8\u0093\u00d2\u00d7\u00e3\u007fc\u0087\u00ad\u0098\u00deC\u00ad\u0088G\u0084\u0004\u009d\u0094\u00c5\u009f\u00831\u00c39b\u0018\u0091\u0095\u00ac\u00ef\bA\u009f\u0088\u00b0\u00c5i\u00e4\u00a4y.\u00bf_\u00ed\u00192Z\u00f2\u00b9\u0099@\u0080o\u00fcN\u00a8\u0098\u00c5\u001a\u0094\u00b4BbE\u000b\u00d2\u00ef\u008a\u000b\u001b\u00b3\u00c9\u00d7\u00a67@R\u00b1x\u00b8<\u00ad\u00d1pM\u00f5\u00a9\u00b64\u00f3\u00b1b\u00a7\u001a\u00b7\u00d8`\u0006z2\u00e8\u00baj\u00ac\u0011\u0081\u00b5\u0086\u00fe\u00cen\u00ec\u00d0~\u00a9(\u00f1<[!B\b\u0000\u00d9o\u00d8\u0099\t\u00aa\u00b3\u00fd\u00b4\u00c0c\u00f7#\u00ad2\u0003\u00c5\u00a4\u0092\u00a2P\u00b8\u00c5`\u00e8\u008ef\u00ca \u00b2H\u001f\u0085\u0018\u000f\u0093\u00e1\u00d005\u001f\u00ea\u00eeMC\u00e9\u00d4\u00ad/{_\u00928mn\u0091\u00bd\u00b0\u0018!\u00e5\u00c9um\u007f[O\u00de\u007f]\u0002\u00a18s\n\u00c8\u00f7\u00cc\u0087\u00f8\u00dc;i k\u00d7T\nr\u00b9\u00f5\u0001\u0095\u00bc\u00c9}R\n\u00b8\u00bb\u00dc\u00ff;W\u00e8j\u00ae.\u00ab\u00e1\u00c9O3\u00aad[ rh\u00c6\u00ac\u00a0W\\\u00e1m\u00feW\u0019\u00ee\u00a397\u00b6_M\u008cCW\u00ea\u0092\u00a3\u00b1[\u001f\u001a\u00d4\u00e2\u009e \u007f=`\u0081C\u00e6\u00f0\u00a3\u00e2\u0019\u0019\u00f0\u00d7\u00107*\u00de\u00bf\u00d3[\u0003\\iK]#\u00ac>@\u007f`9\u0010\u0012\u00a2\u000f]X\u00cf\u0099\u008f\u00fdBQ\u00dc5\u00f2\u00d5% \u001evX\u00f1\u00a2\u00f7\u0098\u00e5R\u0091\u00bc\u00cb\u00a9\u00bc\u00ed-\u00d6&\u00c6\u000e\u00e9)\u0083N`\u00e37\u0002\u0005\u00e7\u001c\u00d9(\u00b3\u00de6\u00a5|\u007fR\u0006W\u00e6\u00c3\u00b1__\u00eb.\u0096ZW\u00e3\u00c8w\u00c0F\u008fx\u00f2\u00d6\u008f&H\u00ac\u0005l6b\u00b2+F\u00e6\u0018\u00ac1\u00b4\u0098\f&\u0095<\u00d7\u001b\u00d1]\u00de\u001d\u00f0&\u008f\u009c>/JOM\u0002".length();
                                var25_20 = 24;
                                var24_21 = -1;
lbl37:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder136 = ++var24_21;
                                    EnumHolder137 = var26_18.substring(EnumHolder136, EnumHolder136 + var25_20);
                                    ReflectionUtil157 = -1;
                                    break block21;
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var29_16[var27_17++] = AimModuleBase.b(var30_22).intern();
                                    if ((var24_21 += var25_20) < var28_19) {
                                        var25_20 = var26_18.charAt(var24_21);
                                        ** continue;
                                    }
                                    var26_18 = "J\u00aa\u00cc~\u00a9I\u008b\f\u0013\u00ae\u00aa\u00ce\u00da\u00a6\u00f9\u0007ZIW\u0012\u00e9\u0088\u00b4*b>\u00f4+$\u0019\u00afe\u00fa\u0019u\u00cc\u00ca\u0081&DxYx\u00acw%\u00a9\u0016\u00e85\u00b6\u00c3\u00e4\u0086\u00fb\u00fa \u00be6}s\u00d1\u00bb\u00e8\u0007M\u00ae\u00a3\u0002s%\u00b2\u0096\u009b\u007fz\u00c9\u00eaE\u00a9\u00c4\u0092\u00de\u00c7b\"\u00c6\u00db\u00c9";
                                    var28_19 = "J\u00aa\u00cc~\u00a9I\u008b\f\u0013\u00ae\u00aa\u00ce\u00da\u00a6\u00f9\u0007ZIW\u0012\u00e9\u0088\u00b4*b>\u00f4+$\u0019\u00afe\u00fa\u0019u\u00cc\u00ca\u0081&DxYx\u00acw%\u00a9\u0016\u00e85\u00b6\u00c3\u00e4\u0086\u00fb\u00fa \u00be6}s\u00d1\u00bb\u00e8\u0007M\u00ae\u00a3\u0002s%\u00b2\u0096\u009b\u007fz\u00c9\u00eaE\u00a9\u00c4\u0092\u00de\u00c7b\"\u00c6\u00db\u00c9".length();
                                    var25_20 = 56;
                                    var24_21 = -1;
lbl51:
                                    // WatermarkWidget sources

                                    while (true) {
                                        RenderUtil08 = ++var24_21;
                                        EnumHolder137 = var26_18.substring(RenderUtil08, RenderUtil08 + var25_20);
                                        ReflectionUtil157 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl56:
                                // 1 sources

                                while (true) {
                                    var29_16[var27_17++] = AimModuleBase.b(var30_22).intern();
                                    if ((var24_21 += var25_20) < var28_19) {
                                        var25_20 = var26_18.charAt(var24_21);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_22 = var22_14.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                            switch (ReflectionUtil157) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl68:
                                // 1 sources

                                ** continue;
                            }
                        }
                        AimModuleBase.fb = var29_16;
                        AimModuleBase.gb = new String[197];
                        AimModuleBase.lb = new HashMap<K, V>(13);
                        var11_23 = Cipher.getInstance("DES/CBC/NoPadding");
                        ItemUtil10 = SecretKeyFactory.getInstance("DES");
                        v10 = new byte[8];
                        v11 = v10;
                        v10[0] = (byte)(var31 >>> 56);
                        for (var12_24 = 1; var12_24 < 8; ++var12_24) {
                            v11 = v11;
                            v11[var12_24] = (byte)(var31 << var12_24 * 8 >>> 56);
                        }
                        var11_23.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                        var17_25 = new long[120];
                        var14_26 = 0;
                        var15_27 = "qF\u007f\u00d1\u00b8\u00ed\u00e4\u00fcB^\u00a8\u00f9\u00d3c7)\u00bc\u008fg=ug\u000b7\u0003B\u0006\u0003z\u001d\u00f1\u00fc\u00e7\u00e2\u00c0\t\u00db\u00f0\r\u0018R8r\u00e8PD\u00e9\u0093{\u00f94Q\u0093\u00e1\u00fd<h/\u00e3\u0019\u00ffg\u00d1\u008a\u00ef\u0007E\u0006\u00df\u0005\u0091\u00f4\u0006H\u0003\u009d\u0090s)N/\u0088\u00bf\u0018\u0085\u00e1Ru\u00a5\u00a1\u0089ky\u00b3\u001a\u00da\u00c40\u0005\u0092\u009e%]\u0083\f\u0082\u00e1\f\u007f\u00a2\u00f7\u00be<\u001a\n\u009c+[\u001c\u00b5j\u00e4\u0080.\u0090\r\u00824^\u00cfB\u009c?\u00fd\u0097\u00ef\u0088\u0007\u00b6\u00c0z\u0006\u00a3\u00ccD\u00a5;m\"0-\u00f4\f*K\u0093R\u008e\u00ed\u0092\u008dd*\u0095{\u00f7\u00cdz\u0097\u00d1\u00bf\u00d4\u00db\u00a8\u00bf\u00af1Y\u00cb\u00ab\u00b2\u00a8\u00d0\u00878#\u001eo\u0082\u0084\u0001a.\u0091\u00ce\u001b6\u008e\u00d0>\u00ea\u00c9\u00cc5\u00cc\u00d1H\n\u00f5\u00d0\u0085\u00f9\u00ef2\u00ae\u00cf\u0093 8\u008e\u00a8\u000b\u00f6x.VL\u00f7\u00ca\u00ca\u00ee\u00ea\u00e1\u00c2\u00ae\u0094t\u00c5K\u00a6\u00a1\u0086\u009d\u009f\u00dd\u00d0\u00d2i=\u00d5\u00e2\u00a4oj\u00f2\u0098\u0017\u00fb\u00dbZ\u00c7\r@e%\u0010&\u00ecM6,\u00eau\u00fe\u00a9?\u00b0\u008e\t\u00c6{IR\u00e3\u00e0\u00fcI\u0089\u00806t\u00d1\u0098\u00f6y\u0019u\u00852\u0011\u00ac\u001dS.\u00e0\u00ef\u0015\u00dfPh\u00c45G\u00cb8\u00f5\u00b3\u008f\u00b6\u0088\u0018\u008e\u00aam\\\u00f0N\u00b3\u0093J\u00ed&\u00a5\u0087H#\u00c7\u001bV\u008a\u00b9\u0013\u00c5qc\u00f3z\u00f2\u00e7\u008c\u00b6\u0087\u0093\u00f1\u00a1Y\u00d9\u001c\u00f6=\u001d\u009e\u00be\u00cd\u00fcQ\u00b3'\u0093\u00bf\u0018+U\u00bd/\u00e0\u00d2,\u00d59lvkSO0\u00bbSP\u00e2Z\u007f\u00fe\u00eb99\u00e0B\u00fa'>\u00bf\u0082Glr\u00c2\u00ae\u0083\u0083\u001b[.\u00ec\u00df\u00d3D\u0091\tY\u00a1\u001c\u00ef\u0090k\u009a\u00ee\u0012_\u0098\rOh\u00a7\u00ae\u001d\u00a6\u00fd \u0011/5v\u00b8\u009aLE\u00c9\u00adevo7h\u00da\u00e54\u00d2#\u00a2\u0013+\u00e4?\u001c\u0088UO\u00b4\u00a8\u00d2D\u009c\u0096\u00f4\"r\u00da\u0007E\u00ed\u001e\u00a8GA\u00f3\u008d\u0006\u00fb\u009d\u00eda\u00d0\u001c\t(\u00f1\u00e2\u00a3%-V\u00e5\u0012\u0095a\u0097\u00f4\u0015\u008b\\KO\u00e5\u00e3\u00c1+e\u00cb\u00b7\u00c0\u00df\u00ba\u0097\u00b2\u00d7g\u0097\u001d\u00a4fh\u00b6H\u00dd\u0001K6\u0087\u00a1\u000e\u00d7\u00d83\u0095\b\u00ba\u0094\u0011n\u00dc\u00db\u00d2T}&\u00c4eu\u0016\u00c8\u00c2wm\u00b0\u009a\u00d7\u0012\u00c1R\u00ee\u00cbK\u00b2\u0001\u0017@\u00e3\u00b2=!\u00de\u008b<i\u0080H\u00c2\u00a1\u00d9\u00cc\u009cu0\u00b6U6\u0016YEf3\u00d6\u00c1\u0002\u0007u+L\u00cc;\u00ec\u00ee\u00a1\u00e8Ch\u00f9\u009d\u008f\u00ce\u00a2w\u009a \u00ddkE\u00c2\u0095\u00fb\r\u00d9^\u00b2\u0092\u00d5\u00aap'*hl\u0000\u0018\u00e3\u00f4S\u00ad\f\u0015_\u0017\u00ef\u00f3\u00abVr\u00detp\u00d6S\u00f7+\u00df?\u0095\u00c0\u00c5\u00ee\u00fa\u00ea\u0083\u000b\u0018\u00afe\u0019u\u00aae\u008a&\u0000\u0085\u00b2_L3\u00da\u00da\u00a5\b\u00cd_2\u00c2<\u00d6l\u00b5\u00b2\u0018x\u0099\u00ceFx\u009a\u00cds\u0093|\u00bb%X\u00f9\u00fb\u000e\u00d9\u00e4\u009cg\u00a9>\u00c8h\u00dbM(\u00ae\u00a7.\u00d8\u008e\u00dbN\u0001\\\u0019\u00ba\u00b9*HW\u001d\u00bd\u0096\u0080rA\u00b4\u008c\u0016%\u0084M*\u0088k\u000f\u00a7K\u00cdi\u00c4\u00e91HD)\u0094\u001cV\u0091\u007f\u00dc)\u00ab}\u0093\u00c6'\u00ed\b\u0095\u0083\u00bf\rv\u00f5\u0007\u00bd\u00c4m\u009c7/\u009d(K\n\u00d2\u0085z\u00cf\u00df\u0017$\u00f2\u00b72\u00a5z\u00c6Z\u00a9\u00fb\u00dd\u0017J!\u00c7\u0084>\u00e8\u00fc\u00bc\u0091U\u00ab\u0090<khXP\u00a6dPrc\u001bh\u00e0\u008bM\u00d8\u00ff/\u008b\u001c__\u00d3\u00d9\u00c9\u00a2\u00f80\u00d1\u00a9H\u00ad\u00ad\u001b\u008aO\u00a3\u00e5\u00b3x0\u0007\u00f4B\u0001\u0018$\u0087\n#\u008f*(\u00d2\u00e9\u00b2\u00c9y\u00ca[T\u00c5\u00e8\u00bdCjE36\u00bb\u00f8M\u0080k\u00bf\u00cc\u00c8\u00de\u00c3\u00ab\u0081\u0084W-z\u00d6+\u00bcW\u00e9o\u00f1\u00a4\u00d8g\b\u00e7\u0016\u0082\u00e6z_B\u00f2\u009e\u00f8\u00f1\n\u0093[?";
                        var16_28 = "qF\u007f\u00d1\u00b8\u00ed\u00e4\u00fcB^\u00a8\u00f9\u00d3c7)\u00bc\u008fg=ug\u000b7\u0003B\u0006\u0003z\u001d\u00f1\u00fc\u00e7\u00e2\u00c0\t\u00db\u00f0\r\u0018R8r\u00e8PD\u00e9\u0093{\u00f94Q\u0093\u00e1\u00fd<h/\u00e3\u0019\u00ffg\u00d1\u008a\u00ef\u0007E\u0006\u00df\u0005\u0091\u00f4\u0006H\u0003\u009d\u0090s)N/\u0088\u00bf\u0018\u0085\u00e1Ru\u00a5\u00a1\u0089ky\u00b3\u001a\u00da\u00c40\u0005\u0092\u009e%]\u0083\f\u0082\u00e1\f\u007f\u00a2\u00f7\u00be<\u001a\n\u009c+[\u001c\u00b5j\u00e4\u0080.\u0090\r\u00824^\u00cfB\u009c?\u00fd\u0097\u00ef\u0088\u0007\u00b6\u00c0z\u0006\u00a3\u00ccD\u00a5;m\"0-\u00f4\f*K\u0093R\u008e\u00ed\u0092\u008dd*\u0095{\u00f7\u00cdz\u0097\u00d1\u00bf\u00d4\u00db\u00a8\u00bf\u00af1Y\u00cb\u00ab\u00b2\u00a8\u00d0\u00878#\u001eo\u0082\u0084\u0001a.\u0091\u00ce\u001b6\u008e\u00d0>\u00ea\u00c9\u00cc5\u00cc\u00d1H\n\u00f5\u00d0\u0085\u00f9\u00ef2\u00ae\u00cf\u0093 8\u008e\u00a8\u000b\u00f6x.VL\u00f7\u00ca\u00ca\u00ee\u00ea\u00e1\u00c2\u00ae\u0094t\u00c5K\u00a6\u00a1\u0086\u009d\u009f\u00dd\u00d0\u00d2i=\u00d5\u00e2\u00a4oj\u00f2\u0098\u0017\u00fb\u00dbZ\u00c7\r@e%\u0010&\u00ecM6,\u00eau\u00fe\u00a9?\u00b0\u008e\t\u00c6{IR\u00e3\u00e0\u00fcI\u0089\u00806t\u00d1\u0098\u00f6y\u0019u\u00852\u0011\u00ac\u001dS.\u00e0\u00ef\u0015\u00dfPh\u00c45G\u00cb8\u00f5\u00b3\u008f\u00b6\u0088\u0018\u008e\u00aam\\\u00f0N\u00b3\u0093J\u00ed&\u00a5\u0087H#\u00c7\u001bV\u008a\u00b9\u0013\u00c5qc\u00f3z\u00f2\u00e7\u008c\u00b6\u0087\u0093\u00f1\u00a1Y\u00d9\u001c\u00f6=\u001d\u009e\u00be\u00cd\u00fcQ\u00b3'\u0093\u00bf\u0018+U\u00bd/\u00e0\u00d2,\u00d59lvkSO0\u00bbSP\u00e2Z\u007f\u00fe\u00eb99\u00e0B\u00fa'>\u00bf\u0082Glr\u00c2\u00ae\u0083\u0083\u001b[.\u00ec\u00df\u00d3D\u0091\tY\u00a1\u001c\u00ef\u0090k\u009a\u00ee\u0012_\u0098\rOh\u00a7\u00ae\u001d\u00a6\u00fd \u0011/5v\u00b8\u009aLE\u00c9\u00adevo7h\u00da\u00e54\u00d2#\u00a2\u0013+\u00e4?\u001c\u0088UO\u00b4\u00a8\u00d2D\u009c\u0096\u00f4\"r\u00da\u0007E\u00ed\u001e\u00a8GA\u00f3\u008d\u0006\u00fb\u009d\u00eda\u00d0\u001c\t(\u00f1\u00e2\u00a3%-V\u00e5\u0012\u0095a\u0097\u00f4\u0015\u008b\\KO\u00e5\u00e3\u00c1+e\u00cb\u00b7\u00c0\u00df\u00ba\u0097\u00b2\u00d7g\u0097\u001d\u00a4fh\u00b6H\u00dd\u0001K6\u0087\u00a1\u000e\u00d7\u00d83\u0095\b\u00ba\u0094\u0011n\u00dc\u00db\u00d2T}&\u00c4eu\u0016\u00c8\u00c2wm\u00b0\u009a\u00d7\u0012\u00c1R\u00ee\u00cbK\u00b2\u0001\u0017@\u00e3\u00b2=!\u00de\u008b<i\u0080H\u00c2\u00a1\u00d9\u00cc\u009cu0\u00b6U6\u0016YEf3\u00d6\u00c1\u0002\u0007u+L\u00cc;\u00ec\u00ee\u00a1\u00e8Ch\u00f9\u009d\u008f\u00ce\u00a2w\u009a \u00ddkE\u00c2\u0095\u00fb\r\u00d9^\u00b2\u0092\u00d5\u00aap'*hl\u0000\u0018\u00e3\u00f4S\u00ad\f\u0015_\u0017\u00ef\u00f3\u00abVr\u00detp\u00d6S\u00f7+\u00df?\u0095\u00c0\u00c5\u00ee\u00fa\u00ea\u0083\u000b\u0018\u00afe\u0019u\u00aae\u008a&\u0000\u0085\u00b2_L3\u00da\u00da\u00a5\b\u00cd_2\u00c2<\u00d6l\u00b5\u00b2\u0018x\u0099\u00ceFx\u009a\u00cds\u0093|\u00bb%X\u00f9\u00fb\u000e\u00d9\u00e4\u009cg\u00a9>\u00c8h\u00dbM(\u00ae\u00a7.\u00d8\u008e\u00dbN\u0001\\\u0019\u00ba\u00b9*HW\u001d\u00bd\u0096\u0080rA\u00b4\u008c\u0016%\u0084M*\u0088k\u000f\u00a7K\u00cdi\u00c4\u00e91HD)\u0094\u001cV\u0091\u007f\u00dc)\u00ab}\u0093\u00c6'\u00ed\b\u0095\u0083\u00bf\rv\u00f5\u0007\u00bd\u00c4m\u009c7/\u009d(K\n\u00d2\u0085z\u00cf\u00df\u0017$\u00f2\u00b72\u00a5z\u00c6Z\u00a9\u00fb\u00dd\u0017J!\u00c7\u0084>\u00e8\u00fc\u00bc\u0091U\u00ab\u0090<khXP\u00a6dPrc\u001bh\u00e0\u008bM\u00d8\u00ff/\u008b\u001c__\u00d3\u00d9\u00c9\u00a2\u00f80\u00d1\u00a9H\u00ad\u00ad\u001b\u008aO\u00a3\u00e5\u00b3x0\u0007\u00f4B\u0001\u0018$\u0087\n#\u008f*(\u00d2\u00e9\u00b2\u00c9y\u00ca[T\u00c5\u00e8\u00bdCjE36\u00bb\u00f8M\u0080k\u00bf\u00cc\u00c8\u00de\u00c3\u00ab\u0081\u0084W-z\u00d6+\u00bcW\u00e9o\u00f1\u00a4\u00d8g\b\u00e7\u0016\u0082\u00e6z_B\u00f2\u009e\u00f8\u00f1\n\u0093[?".length();
                        var13_29 = 0;
                        while (true) {
                            var18_30 = var15_27.substring(var13_29, var13_29 += 8).getBytes("ISO-8859-1");
                            v12 = var17_25;
                            v13 = var14_26++;
                            v14 = ((long)var18_30[0] & 255L) << 56 | ((long)var18_30[1] & 255L) << 48 | ((long)var18_30[WatermarkWidget] & 255L) << 40 | ((long)var18_30[3] & 255L) << 32 | ((long)var18_30[4] & 255L) << 24 | ((long)var18_30[5] & 255L) << 16 | ((long)var18_30[6] & 255L) << 8 | (long)var18_30[7] & 255L;
                            v15 = -1;
                            break block23;
                            break;
                        }
lbl95:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_29 < var16_28) ** continue;
                            var15_27 = "\u0086k\u00b2\u0098U\u0095\u00ec\u00a9\u0013\u0090f\u00d9\u0097\u00fb\rz";
                            var16_28 = "\u0086k\u00b2\u0098U\u0095\u00ec\u00a9\u0013\u0090f\u00d9\u0097\u00fb\rz".length();
                            var13_29 = 0;
                            while (true) {
                                var18_30 = var15_27.substring(var13_29, var13_29 += 8).getBytes("ISO-8859-1");
                                v12 = var17_25;
                                v13 = var14_26++;
                                v14 = ((long)var18_30[0] & 255L) << 56 | ((long)var18_30[1] & 255L) << 48 | ((long)var18_30[WatermarkWidget] & 255L) << 40 | ((long)var18_30[3] & 255L) << 32 | ((long)var18_30[4] & 255L) << 24 | ((long)var18_30[5] & 255L) << 16 | ((long)var18_30[6] & 255L) << 8 | (long)var18_30[7] & 255L;
                                v15 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl108:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_29 < var16_28) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_31 = v14;
                    var21_32 = var11_23.doFinal(new byte[]{(byte)(var19_31 >>> 56), (byte)(var19_31 >>> 48), (byte)(var19_31 >>> 40), (byte)(var19_31 >>> 32), (byte)(var19_31 >>> 24), (byte)(var19_31 >>> 16), (byte)(var19_31 >>> 8), (byte)var19_31});
                    v16 = ((long)var21_32[0] & 255L) << 56 | ((long)var21_32[1] & 255L) << 48 | ((long)var21_32[WatermarkWidget] & 255L) << 40 | ((long)var21_32[3] & 255L) << 32 | ((long)var21_32[4] & 255L) << 24 | ((long)var21_32[5] & 255L) << 16 | ((long)var21_32[6] & 255L) << 8 | (long)var21_32[7] & 255L;
                    switch (v15) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl121:
                        // 1 sources

                        ** continue;
                    }
                }
                AimModuleBase.jb = var17_25;
                AimModuleBase.ElytraFreeze = new Integer[120];
                AimModuleBase.Reach = new HashMap<K, V>(13);
                var0_33 = Cipher.getInstance("DES/CBC/NoPadding");
                v17 = SecretKeyFactory.getInstance("DES");
                v18 = new byte[8];
                v19 = v18;
                v18[0] = (byte)(var31 >>> 56);
                for (var1_34 = 1; var1_34 < 8; ++var1_34) {
                    v19 = v19;
                    v19[var1_34] = (byte)(var31 << var1_34 * 8 >>> 56);
                }
                var0_33.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
                var6_35 = new long[WatermarkWidget];
                var3_36 = 0;
                var4_37 = "\u0013,CQ\n\u0082x\u0087\u008d\u00e5S]\u001e\u00cd\u008a\u0016";
                var5_38 = "\u0013,CQ\n\u0082x\u0087\u008d\u00e5S]\u001e\u00cd\u008a\u0016".length();
                var2_39 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl143:
                // 1 sources

                while (true) {
                    var6_35[v20] = ((long)var10_42[0] & 255L) << 56 | ((long)var10_42[1] & 255L) << 48 | ((long)var10_42[WatermarkWidget] & 255L) << 40 | ((long)var10_42[3] & 255L) << 32 | ((long)var10_42[4] & 255L) << 24 | ((long)var10_42[5] & 255L) << 16 | ((long)var10_42[6] & 255L) << 8 | (long)var10_42[7] & 255L;
                    if (var2_39 < var5_38) ** continue;
                    break block26;
                    break;
                }
            }
            var7_40 = var4_37.substring(var2_39, var2_39 += 8).getBytes("ISO-8859-1");
            v20 = var3_36++;
            var8_41 = ((long)var7_40[0] & 255L) << 56 | ((long)var7_40[1] & 255L) << 48 | ((long)var7_40[WatermarkWidget] & 255L) << 40 | ((long)var7_40[3] & 255L) << 32 | ((long)var7_40[4] & 255L) << 24 | ((long)var7_40[5] & 255L) << 16 | ((long)var7_40[6] & 255L) << 8 | (long)var7_40[7] & 255L;
            var10_42 = var0_33.doFinal(new byte[]{(byte)(var8_41 >>> 56), (byte)(var8_41 >>> 48), (byte)(var8_41 >>> 40), (byte)(var8_41 >>> 32), (byte)(var8_41 >>> 24), (byte)(var8_41 >>> 16), (byte)(var8_41 >>> 8), (byte)var8_41});
            ** while (true)
        }
        AimModuleBase.mb = var6_35;
        AimModuleBase.obfMemberA = new Long[WatermarkWidget];
        5505640644664017079L ^ var31;
        var61_43 = new KProperty[62];
        6138170104535597850L ^ var31;
        3637405004383300913L ^ var31;
        var61_43[0] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "advancedOptions", "getAdvancedOptions()Lsu/catlean/SettingGroup;", 0));
        2760455875008702525L ^ var31;
        2475881565969310371L ^ var31;
        var61_43[1] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "point", "getPoint()Lsu/catlean/EnumHolder13;", 0));
        2617483668356703116L ^ var31;
        3565132890823994733L ^ var31;
        var61_43[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pointJitter", "getPointJitter()Lsu/catlean/D5B7U;", 0));
        8859056450189896385L ^ var31;
        8886387100780177722L ^ var31;
        var61_43[3] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pointVRange", "getPointVRange()F", 0));
        6877772595107183724L ^ var31;
        8209402540335818188L ^ var31;
        var61_43[4] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pointHRange", "getPointHRange()F", 0));
        3815607298099843469L ^ var31;
        6677021836502858349L ^ var31;
        var61_43[5] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pointHFreq", "getPointHFreq()F", 0));
        3081394145969230624L ^ var31;
        2273856127648036051L ^ var31;
        2998320936953187759L ^ var31;
        var61_43[6] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pointVFreq", "getPointVFreq()F", 0));
        6358861720611116824L ^ var31;
        4436801169876609629L ^ var31;
        8837686454199377857L ^ var31;
        var61_43[7] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "speedDistribution", "getSpeedDistribution()Lsu/catlean/EnumHolder136;", 0));
        6954356752537388936L ^ var31;
        1179925470407025468L ^ var31;
        6765489371977447408L ^ var31;
        var61_43[8] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "minYawSpeed", "getMinYawSpeed()F", 0));
        7930960798104992067L ^ var31;
        4880902169610691041L ^ var31;
        3326854216205395328L ^ var31;
        var61_43[9] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "maxYawSpeed", "getMaxYawSpeed()F", 0));
        3010267500574694134L ^ var31;
        5499365304295377344L ^ var31;
        5005897485885015471L ^ var31;
        var61_43[10] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "minPitchSpeed", "getMinPitchSpeed()F", 0));
        3725979886501397359L ^ var31;
        547464894022154422L ^ var31;
        3656263476626425222L ^ var31;
        var61_43[11] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "maxPitchSpeed", "getMaxPitchSpeed()F", 0));
        2300313946392449321L ^ var31;
        8873308097935690523L ^ var31;
        2046122260184279493L ^ var31;
        var61_43[12] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "jitterDistribution", "getJitterDistribution()Lsu/catlean/EnumHolder136;", 0));
        2290185894667038171L ^ var31;
        6020579655664832325L ^ var31;
        3862139048352307262L ^ var31;
        var61_43[13] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawJitter", "getYawJitter()Lsu/catlean/D5B7U;", 0));
        3225075866034181958L ^ var31;
        5504254087096648797L ^ var31;
        267615958438191241L ^ var31;
        var61_43[14] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchJitter", "getPitchJitter()Lsu/catlean/D5B7U;", 0));
        4660785392358479902L ^ var31;
        6912579193583195386L ^ var31;
        238759541312068197L ^ var31;
        var61_43[15] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawAmplMin", "getYawAmplMin()F", 0));
        8644548995759496461L ^ var31;
        6206328890332979063L ^ var31;
        4543549920134075253L ^ var31;
        var61_43[16] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchAmplMin", "getPitchAmplMin()F", 0));
        7671857866344320359L ^ var31;
        8266410657963489808L ^ var31;
        9173573637592418508L ^ var31;
        var61_43[17] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawAmplMax", "getYawAmplMax()F", 0));
        1179825500284936226L ^ var31;
        8557928687126074656L ^ var31;
        6602395956798526206L ^ var31;
        var61_43[18] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchAmplMax", "getPitchAmplMax()F", 0));
        3386368044451435343L ^ var31;
        410125678033696432L ^ var31;
        1966630200271332123L ^ var31;
        var61_43[19] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawFreqMin", "getYawFreqMin()F", 0));
        2474435972657465007L ^ var31;
        6298022790713423007L ^ var31;
        960434457138093130L ^ var31;
        var61_43[20] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchFreqMin", "getPitchFreqMin()F", 0));
        8485315899443278061L ^ var31;
        1531063124338660166L ^ var31;
        1157527898513698590L ^ var31;
        var61_43[21] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawFreqMax", "getYawFreqMax()F", 0));
        4233393499789305917L ^ var31;
        7310130654770859386L ^ var31;
        8298101389344358007L ^ var31;
        var61_43[22] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchFreqMax", "getPitchFreqMax()F", 0));
        5970350853197084246L ^ var31;
        7817627938140406103L ^ var31;
        2985495574518873218L ^ var31;
        var61_43[23] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "smoothHbScale", "getSmoothHbScale()F", 0));
        7849243063201307248L ^ var31;
        5890908714466198L ^ var31;
        3490086764351017193L ^ var31;
        var61_43[24] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawAcceleration", "getYawAcceleration()F", 0));
        1680022689575087455L ^ var31;
        5879512609937137993L ^ var31;
        8431758711972904141L ^ var31;
        var61_43[25] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchAcceleration", "getPitchAcceleration()F", 0));
        1932603529893512099L ^ var31;
        5697200180935596179L ^ var31;
        4008031330541935636L ^ var31;
        var61_43[26] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawDeceleration", "getYawDeceleration()F", 0));
        2910426952853078689L ^ var31;
        9152543529612882654L ^ var31;
        3084451883971133835L ^ var31;
        var61_43[27] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchDeceleration", "getPitchDeceleration()F", 0));
        3158842447186678420L ^ var31;
        3194831041929696466L ^ var31;
        7138154204177271755L ^ var31;
        var61_43[28] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawSmoother", "getYawSmoother()Lsu/catlean/Easing;", 0));
        5546925574360342303L ^ var31;
        7208258678433522030L ^ var31;
        4965324472026314013L ^ var31;
        var61_43[29] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchSmoother", "getPitchSmoother()Lsu/catlean/Easing;", 0));
        1076869220601258924L ^ var31;
        6053009978929275627L ^ var31;
        6695355478292189326L ^ var31;
        var61_43[30] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yawAccelerationMin", "getYawAccelerationMin()F", 0));
        38996681193554254L ^ var31;
        7428994987198687239L ^ var31;
        5995914649921752462L ^ var31;
        var61_43[31] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchAccelerationMin", "getPitchAccelerationMin()F", 0));
        8896011485029993958L ^ var31;
        4299267962231171681L ^ var31;
        3606075564664084684L ^ var31;
        var61_43[32] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "clientLook", "getClientLook()Z", 0));
        5345094222548705364L ^ var31;
        4649524071114031210L ^ var31;
        2959207062291200436L ^ var31;
        var61_43[33] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "overShoot", "getOverShoot()Z", 0));
        5324830423451901918L ^ var31;
        3651133940633134292L ^ var31;
        7272417687012312782L ^ var31;
        var61_43[34] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "overshootTrigger", "getOvershootTrigger()F", 0));
        6475790478591253126L ^ var31;
        1560753218741024074L ^ var31;
        2265406418737063741L ^ var31;
        var61_43[35] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "overshootStreak", "getOvershootStreak()I", 0));
        651268266624963442L ^ var31;
        6055484367890309077L ^ var31;
        4463116531263308511L ^ var31;
        var61_43[36] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "overshootValue", "getOvershootValue()F", 0));
        5199966451543012238L ^ var31;
        5154886833859346917L ^ var31;
        7589969825685899810L ^ var31;
        var61_43[37] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "overshootMinTicks", "getOvershootMinTicks()I", 0));
        3835026854866474743L ^ var31;
        3685589570697509132L ^ var31;
        1330455275285419405L ^ var31;
        var61_43[38] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "overshootMaxTicks", "getOvershootMaxTicks()I", 0));
        647538722953872307L ^ var31;
        6278298370436162399L ^ var31;
        3553079763763129449L ^ var31;
        var61_43[39] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "headUp", "getHeadUp()Z", 0));
        7201792141200123882L ^ var31;
        8357015928673647260L ^ var31;
        4343066713039468655L ^ var31;
        var61_43[40] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "huIntervalMin", "getHuIntervalMin()I", 0));
        8703800333150749551L ^ var31;
        8836429633270979103L ^ var31;
        4910628513018959542L ^ var31;
        var61_43[41] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "huIntervalMax", "getHuIntervalMax()I", 0));
        3483542899154278668L ^ var31;
        3109590955548028079L ^ var31;
        8811033272695291453L ^ var31;
        var61_43[42] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "huTicksMin", "getHuTicksMin()I", 0));
        2987092667562483341L ^ var31;
        5549959918195290705L ^ var31;
        3819213595047733451L ^ var31;
        var61_43[43] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "huTicksMax", "getHuTicksMax()I", 0));
        5338618123008185951L ^ var31;
        5114444990908159759L ^ var31;
        1631542739751644522L ^ var31;
        var61_43[44] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "huSpeedMin", "getHuSpeedMin()F", 0));
        6664857700231107401L ^ var31;
        2852633247586946966L ^ var31;
        6466188893048832639L ^ var31;
        var61_43[45] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "huSpeedMax", "getHuSpeedMax()F", 0));
        5574196825756138668L ^ var31;
        595785939861508676L ^ var31;
        7189587417241445591L ^ var31;
        var61_43[46] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "clickJitter", "getClickJitter()Z", 0));
        1548740951363276018L ^ var31;
        504970594842261683L ^ var31;
        8228092470197476500L ^ var31;
        var61_43[47] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yaw360", "getYaw360()Z", 0));
        7526609130210921625L ^ var31;
        469395901133259817L ^ var31;
        263595043805417026L ^ var31;
        var61_43[48] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "yaw360Chance", "getYaw360Chance()I", 0));
        6375166058604137842L ^ var31;
        3074663931665741584L ^ var31;
        3349972594050373092L ^ var31;
        var61_43[49] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "holdAfterHit", "getHoldAfterHit()Z", 0));
        924284791636147985L ^ var31;
        4578249209884471252L ^ var31;
        7024878072515082427L ^ var31;
        var61_43[50] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "holdMin", "getHoldMin()I", 0));
        5851178690474738663L ^ var31;
        1276540290552881486L ^ var31;
        1759577105465653887L ^ var31;
        var61_43[51] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "holdMax", "getHoldMax()I", 0));
        3362667466768093167L ^ var31;
        2921595506976314891L ^ var31;
        5396511541797137613L ^ var31;
        var61_43[52] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "holdTiming", "getHoldTiming()Lsu/catlean/EnumHolder64;", 0));
        7529482835806543518L ^ var31;
        8518031779886412241L ^ var31;
        1348388297771986860L ^ var31;
        var61_43[53] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "holdChance", "getHoldChance()I", 0));
        2853907682829431696L ^ var31;
        5841979115208900243L ^ var31;
        6298398627444257583L ^ var31;
        var61_43[54] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchMin", "getPitchMin()F", 0));
        7484643269309202789L ^ var31;
        2691824074365580964L ^ var31;
        615925845998309543L ^ var31;
        var61_43[55] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchMax", "getPitchMax()F", 0));
        4919248267145668371L ^ var31;
        8471826285860311218L ^ var31;
        6335482488621004862L ^ var31;
        var61_43[56] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchITMin", "getPitchITMin()F", 0));
        7366249546260293416L ^ var31;
        2913634329725875488L ^ var31;
        8931235295572836695L ^ var31;
        var61_43[57] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "pitchITMax", "getPitchITMax()F", 0));
        8169431041618556700L ^ var31;
        5279006706574938603L ^ var31;
        3391645020453279632L ^ var31;
        var61_43[58] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "filterLowDeltas", "getFilterLowDeltas()Lsu/catlean/client/features/modules/pvp/attack/aura/rotations/AdvancedRotation$FilterLowDeltas;", 0));
        7543127488935646644L ^ var31;
        5339249181994201308L ^ var31;
        4058937008440559857L ^ var31;
        var61_43[59] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "lowDeltaThreshold", "getLowDeltaThreshold()F", 0));
        2588920798631336051L ^ var31;
        4543572391736226606L ^ var31;
        4647209958995137330L ^ var31;
        var61_43[60] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "replaceMin", "getReplaceMin()F", 0));
        3498877325357868847L ^ var31;
        521719336124979637L ^ var31;
        1756561362842408955L ^ var31;
        var61_43[61] = Reflection.property1(new PropertyReference1Impl(AimModuleBase.class, "replaceMax", "getReplaceMax()F", 0));
        AimModuleBase.pl = var61_43;
        AimModuleBase.s = new AimModuleBase(var46_9);
        2088710790954911957L ^ var31;
        AimModuleBase.q = SettingFactory.S(Aura.B, "advanced", null, var35_2, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 4, null);
        4085461035738143392L ^ var31;
        AimModuleBase.g = SettingFactory.b(Aura.B, "point", EnumHolder13.CENTER, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, g(), ()Ljava/lang/Boolean;)());
        7828500896488822397L ^ var31;
        AimModuleBase.p = SettingFactory.b(Aura.B, "point-jitter", D5B7U.NONE, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, D(), ()Ljava/lang/Boolean;)());
        8453941396871462167L ^ var31;
        AimModuleBase.k = SettingFactory.t(Aura.B, "point-v-range", 0.1f, RangesKt.rangeTo(0.01f, 1.8f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Ljava/lang/Boolean;)(), var33Fixall);
        1799777134923544613L ^ var31;
        AimModuleBase.pG = SettingFactory.t(Aura.B, "point-h-range", 0.1f, RangesKt.rangeTo(0.01f, 0.3f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zI(), ()Ljava/lang/Boolean;)(), var33Fixall);
        6408703870068891353L ^ var31;
        AimModuleBase.pI = SettingFactory.t(Aura.B, "point-h-freq", 20.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zf(), ()Ljava/lang/Boolean;)(), var33Fixall);
        6502248583329702465L ^ var31;
        AimModuleBase.pF = SettingFactory.t(Aura.B, "point-v-freq", 10.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zi(), ()Ljava/lang/Boolean;)(), var33Fixall);
        2263848254157099409L ^ var31;
        AimModuleBase.pO = SettingFactory.b(Aura.B, "speed-distribution", EnumHolder136.FLAT, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, z7(), ()Ljava/lang/Boolean;)());
        3048292063452880889L ^ var31;
        AimModuleBase.m = SettingFactory.t(Aura.B, "min-yaw-speed", 30.0f, RangesKt.rangeTo(0.1f, 180.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, z0(), ()Ljava/lang/Boolean;)(), var33Fixall);
        1363277601589082623L ^ var31;
        AimModuleBase.py = SettingFactory.t(Aura.B, "max-yaw-speed", 60.0f, RangesKt.rangeTo(0.1f, 180.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fB(), ()Ljava/lang/Boolean;)(), var33Fixall);
        8619355532935764203L ^ var31;
        AimModuleBase.pT = SettingFactory.t(Aura.B, "min-pitch-speed", 10.0f, RangesKt.rangeTo(0.1f, 180.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, F(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7122880688074687641L ^ var31;
        AimModuleBase.pS = SettingFactory.t(Aura.B, "max-pitch-speed", 20.0f, RangesKt.rangeTo(0.1f, 180.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fX(), ()Ljava/lang/Boolean;)(), var33Fixall);
        1821526922281862441L ^ var31;
        AimModuleBase.J = SettingFactory.b(Aura.B, "jitter-distribution", EnumHolder136.NORMAL, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zE(), ()Ljava/lang/Boolean;)());
        281313209983795366L ^ var31;
        AimModuleBase.N = SettingFactory.b(Aura.B, "yaw-jitter", D5B7U.NONE, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, z8(), ()Ljava/lang/Boolean;)());
        8447972025552549685L ^ var31;
        AimModuleBase.p8 = SettingFactory.b(Aura.B, "pitch-jitter", D5B7U.NONE, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f_(), ()Ljava/lang/Boolean;)());
        6722112596665487560L ^ var31;
        AimModuleBase.pt = SettingFactory.t(Aura.B, "yaw-ampl-min", 5.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, z3(), ()Ljava/lang/Boolean;)(), var33Fixall);
        6049361059275617818L ^ var31;
        AimModuleBase.t = SettingFactory.t(Aura.B, "pitch-ampl-min", 3.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, X(), ()Ljava/lang/Boolean;)(), var33Fixall);
        2215517083422834950L ^ var31;
        AimModuleBase.I = SettingFactory.t(Aura.B, "yaw-ampl-max", 10.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), var33Fixall);
        1845785428298351966L ^ var31;
        AimModuleBase.pa = SettingFactory.t(Aura.B, "pitch-ampl-max", 5.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, e(), ()Ljava/lang/Boolean;)(), var33Fixall);
        5864018657142578500L ^ var31;
        AimModuleBase.pc = SettingFactory.t(Aura.B, "yaw-freq-min", 20.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fw(), ()Ljava/lang/Boolean;)(), var33Fixall);
        482110176236607490L ^ var31;
        AimModuleBase.pd = SettingFactory.t(Aura.B, "pitch-freq-min", 10.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zr(), ()Ljava/lang/Boolean;)(), var33Fixall);
        77536978518847216L ^ var31;
        AimModuleBase.l = SettingFactory.t(Aura.B, "yaw-freq-max", 40.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zs(), ()Ljava/lang/Boolean;)(), var33Fixall);
        8167036043343652212L ^ var31;
        AimModuleBase.pe = SettingFactory.t(Aura.B, "pitch-freq-max", 20.0f, RangesKt.rangeTo(1.0f, 30.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, o(), ()Ljava/lang/Boolean;)(), var33Fixall);
        4863867411874224420L ^ var31;
        AimModuleBase.p7 = SettingFactory.t(Aura.B, "smooth-box-expand", 0.0f, RangesKt.rangeTo(0.1f, 5.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, B(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7561098039020331964L ^ var31;
        AimModuleBase.f = SettingFactory.t(Aura.B, "yaw-accel", 1.0f, RangesKt.rangeTo(0.1f, 1.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ze(), ()Ljava/lang/Boolean;)(), var33Fixall);
        1616968491813334081L ^ var31;
        AimModuleBase.E = SettingFactory.t(Aura.B, "pitch-accel", 1.0f, RangesKt.rangeTo(0.1f, 1.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), var33Fixall);
        1699754490425986178L ^ var31;
        AimModuleBase.pB = SettingFactory.t(Aura.B, "yaw-decel", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zq(), ()Ljava/lang/Boolean;)(), var33Fixall);
        328882646356051469L ^ var31;
        AimModuleBase.b = SettingFactory.t(Aura.B, "pitch-decel", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zn(), ()Ljava/lang/Boolean;)(), var33Fixall);
        8439143429882624668L ^ var31;
        AimModuleBase.ph = SettingFactory.b(Aura.B, "yaw-smoother", Easing.LINEAR, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)());
        7601672251124285384L ^ var31;
        AimModuleBase.y = SettingFactory.b(Aura.B, "pitch-smoother", Easing.LINEAR, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zJ(), ()Ljava/lang/Boolean;)());
        8044190844658013636L ^ var31;
        AimModuleBase.D = SettingFactory.t(Aura.B, "min-factor-yaw", 0.5f, RangesKt.rangeTo(0.0f, 1.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7002104674979348914L ^ var31;
        AimModuleBase.S = SettingFactory.t(Aura.B, "min-factor-pitch", 0.5f, RangesKt.rangeTo(0.0f, 1.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, q(), ()Ljava/lang/Boolean;)(), var33Fixall);
        2295984974148011993L ^ var31;
        AimModuleBase.pZ = SettingFactory.z(Aura.B, var44_8, "client-look", false, AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zt(), ()Ljava/lang/Boolean;)());
        6658762425231643273L ^ var31;
        AimModuleBase.v = SettingFactory.z(Aura.B, var44_8, "over-shoot", false, AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, N(), ()Ljava/lang/Boolean;)());
        8171136661571385890L ^ var31;
        AimModuleBase.pE = SettingFactory.t(Aura.B, "MoreKnockback-trigger", 45.0f, RangesKt.rangeTo(20.0f, 180.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), var33Fixall);
        6912228477936780221L ^ var31;
        24747762292637212L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f6(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(1, 10);
        var59_47 = 3;
        var60_48 = "MoreKnockback-streak";
        AimModuleBase.pC = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        4017140651262214224L ^ var31;
        AimModuleBase.Z = SettingFactory.t(Aura.B, "MoreKnockback-value", 25.0f, RangesKt.rangeTo(20.0f, 180.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), var33Fixall);
        6826211692845623858L ^ var31;
        24747762292637212L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zD(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(0, 10);
        var59_47 = WatermarkWidget;
        var60_48 = "MoreKnockback-min-ticks";
        AimModuleBase.pp = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        9002583863624579637L ^ var31;
        24747762292637212L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zX(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(0, 10);
        var59_47 = WatermarkWidget;
        var60_48 = "MoreKnockback-max-ticks";
        AimModuleBase.c = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        8626083588524277171L ^ var31;
        AimModuleBase.pR = SettingFactory.z(Aura.B, var44_8, "head-up", false, AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zb(), ()Ljava/lang/Boolean;)());
        5427705508045146177L ^ var31;
        4342256256035949062L ^ var31;
        6276145171223301437L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, za(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(5, 400);
        var59_47 = 165;
        var60_48 = "hu-interval-min";
        AimModuleBase.T = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        4850090356035015828L ^ var31;
        8849627003615395754L ^ var31;
        1474333274809927957L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zl(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(5, 400);
        var59_47 = 180;
        var60_48 = "hu-interval-max";
        AimModuleBase.pu = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        2038801845919545883L ^ var31;
        2474435972657465007L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zV(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(1, 20);
        var59_47 = 3;
        var60_48 = "hu-ticks-min";
        AimModuleBase.pm = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        5555641717002833410L ^ var31;
        3081394145969230624L ^ var31;
        2474435972657465007L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zW(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(1, 20);
        var59_47 = 6;
        var60_48 = "hu-ticks-max";
        AimModuleBase.R = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        3511586771797365377L ^ var31;
        AimModuleBase.pW = SettingFactory.t(Aura.B, "hu-speed-min", 5.0f, RangesKt.rangeTo(1.0f, 90.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zM(), ()Ljava/lang/Boolean;)(), var33Fixall);
        3449056726299815368L ^ var31;
        AimModuleBase.U = SettingFactory.t(Aura.B, "hu-speed-max", 36.0f, RangesKt.rangeTo(1.0f, 90.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Z(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7057738401464619568L ^ var31;
        AimModuleBase.pb = SettingFactory.z(Aura.B, var44_8, "click-jitter", false, AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zd(), ()Ljava/lang/Boolean;)());
        8073583673105813233L ^ var31;
        AimModuleBase.j = SettingFactory.z(Aura.B, var44_8, "do-360", false, AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f9(), ()Ljava/lang/Boolean;)());
        1987433164073390735L ^ var31;
        2474435972657465007L ^ var31;
        7661686440041715939L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, z6(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(1, 100);
        var59_47 = 20;
        var60_48 = "do-360-chance";
        AimModuleBase.n = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        6293638666945904255L ^ var31;
        AimModuleBase.L = SettingFactory.z(Aura.B, var44_8, "hold-after-hit", false, AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zQ(), ()Ljava/lang/Boolean;)());
        3851329079542378520L ^ var31;
        4660785392358479902L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zG(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(0, 15);
        var59_47 = 5;
        var60_48 = "hold-min";
        AimModuleBase.ps = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        8999616303149768963L ^ var31;
        6358861720611116824L ^ var31;
        4660785392358479902L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zA(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(0, 15);
        var59_47 = 7;
        var60_48 = "hold-max";
        AimModuleBase.F = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        8551079503453250251L ^ var31;
        AimModuleBase.i = SettingFactory.b(Aura.B, "hold-timing", EnumHolder64.AFTER_RANDOM, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zu(), ()Ljava/lang/Boolean;)());
        1335672412282457898L ^ var31;
        7661686440041715939L ^ var31;
        7661686440041715939L ^ var31;
        var56_44 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fe(), ()Ljava/lang/Boolean;)();
        var57_45 = AimModuleBase.s.zU(var48_10);
        var58_46 = new IntRange(1, 100);
        var59_47 = 100;
        var60_48 = "hold-chance";
        AimModuleBase.H = SettingFactory.P(Aura.B, (short)var41_5, var60_48, var59_47, var42_6, var58_46, var57_45, var56_44, (short)var43_7);
        6501020872493155991L ^ var31;
        AimModuleBase.px = SettingFactory.t(Aura.B, "pitch-min", -90.0f, RangesKt.rangeTo(-90.0f, 90.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fd(), ()Ljava/lang/Boolean;)(), var33Fixall);
        5142251544991439359L ^ var31;
        AimModuleBase.G = SettingFactory.t(Aura.B, "pitch-max", 90.0f, RangesKt.rangeTo(-90.0f, 90.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, T(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7534013076448238929L ^ var31;
        AimModuleBase.pQ = SettingFactory.t(Aura.B, "pitch-in-target-min", -90.0f, RangesKt.rangeTo(-90.0f, 90.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7485438514716760159L ^ var31;
        AimModuleBase.M = SettingFactory.t(Aura.B, "pitch-in-target-max", 90.0f, RangesKt.rangeTo(-90.0f, 90.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zc(), ()Ljava/lang/Boolean;)(), var33Fixall);
        5621880826555775388L ^ var31;
        AimModuleBase.pn = SettingFactory.b(Aura.B, "filter-low-deltas", EnumHolder50.OFF, AimModuleBase.s.zU(var48_10), var37_3, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, z4(), ()Ljava/lang/Boolean;)());
        2488786500013210671L ^ var31;
        AimModuleBase.X = SettingFactory.t(Aura.B, "low-delta-threshold", 1.0f, RangesKt.rangeTo(0.0f, 20.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zx(), ()Ljava/lang/Boolean;)(), var33Fixall);
        7678104584266387756L ^ var31;
        AimModuleBase.x = SettingFactory.t(Aura.B, "replace-min", 3.0f, RangesKt.rangeTo(0.0f, 45.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), var33Fixall);
        8006231237168549308L ^ var31;
        AimModuleBase.V = SettingFactory.t(Aura.B, "replace-max", 5.0f, RangesKt.rangeTo(0.0f, 45.0f), AimModuleBase.s.zU(var48_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, zo(), ()Ljava/lang/Boolean;)(), var33Fixall);
        v21 = Vec3d.ZERO;
        254977249068729801L ^ var31;
        Intrinsics.checkNotNullExpressionValue(v21, "ZERO");
        AimModuleBase.K = v21;
        v22 = Vec3d.ZERO;
        254977249068729801L ^ var31;
        Intrinsics.checkNotNullExpressionValue(v22, "ZERO");
        AimModuleBase.po = v22;
        v23 = Vec3d.ZERO;
        254977249068729801L ^ var31;
        Intrinsics.checkNotNullExpressionValue(v23, "ZERO");
        AimModuleBase.pM = v23;
        AimModuleBase.B = new ReflectionUtil51(var50_11, 0.0f, 0.0f, 3, null);
        AimModuleBase.P = new ReflectionUtil51(var50_11, 0.0f, 0.0f, 3, null);
        AimModuleBase.p4 = new ReflectionUtil51(var50_11, 0.0f, 0.0f, 3, null);
        AimModuleBase.o = new ReflectionUtil51(var50_11, 0.0f, 0.0f, 3, null);
        AimModuleBase.r = new ReflectionUtil51(var50_11, 0.0f, 0.0f, 3, null);
        AimModuleBase.O = 1.0f;
        AimModuleBase.p9 = 1.0f;
        AimModuleBase.z = ReflectionUtil69.R(var54_13, AimModuleBase.s.zC(var52_12), AimModuleBase.s.z(var39_4), false, 4, null);
        var61_43 = new List[5];
        var62_49 = new Pair[]{TuplesKt.AutoArmor(0.15000153, 0.14999962), TuplesKt.AutoArmor(-0.15000153, -0.14999962), TuplesKt.AutoArmor(-0.6000061, 0.0), TuplesKt.AutoArmor(-0.6000061, 0.0), TuplesKt.AutoArmor(0.45000458, 0.0)};
        var61_43[0] = CollectionsKt.listOf(var62_49);
        var62_49 = new Pair[]{TuplesKt.AutoArmor(-0.15000153, 0.0), TuplesKt.AutoArmor(-0.30000305, 0.0), TuplesKt.AutoArmor(0.30000305, 0.14999962), TuplesKt.AutoArmor(0.15000153, -0.14999962), TuplesKt.AutoArmor(0.0, 0.0)};
        var61_43[1] = CollectionsKt.listOf(var62_49);
        var62_49 = new Pair[]{TuplesKt.AutoArmor(0.15000153, -0.14999962), TuplesKt.AutoArmor(-0.6000061, 0.0), TuplesKt.AutoArmor(0.15000153, 0.14999962), TuplesKt.AutoArmor(-0.15000153, 0.0), TuplesKt.AutoArmor(0.30000305, 0.0)};
        var61_43[WatermarkWidget] = CollectionsKt.listOf(var62_49);
        var62_49 = new Pair[]{TuplesKt.AutoArmor(-0.6000061, 0.29999924), TuplesKt.AutoArmor(0.6000061, 0.29999924), TuplesKt.AutoArmor(-0.30000305, -0.44999886), TuplesKt.AutoArmor(0.15000153, 0.0), TuplesKt.AutoArmor(0.0, 0.0)};
        var61_43[3] = CollectionsKt.listOf(var62_49);
        var62_49 = new Pair[]{TuplesKt.AutoArmor(-0.30000305, 0.0), TuplesKt.AutoArmor(-0.29999542, 0.6000004), TuplesKt.AutoArmor(0.30000305, 0.0), TuplesKt.AutoArmor(-0.7500076, -0.44999886), TuplesKt.AutoArmor(0.30000305, 0.0)};
        var61_43[4] = CollectionsKt.listOf(var62_49);
        AimModuleBase.p_ = CollectionsKt.listOf(var61_43);
    }

    public static void t(int n10) {
        Q = n10;
    }

    public static int n() {
        return Q;
    }

    public static int zH() {
        int n10 = AimModuleBase.n();
        try {
            if (n10 == 0) {
                return 81;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw AimModuleBase.a(noWhenBranchMatchedException);
        }
        return 0;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x12A3;
        if (EnumHolder53[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])ODEWc.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ODEWc.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AimModuleBase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = UniformBuffer[n11].getBytes("ISO-8859-1");
            AimModuleBase.gb[n11] = AimModuleBase.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return EnumHolder53[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AimModuleBase.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AimModuleBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x312A;
        if (ElytraFreeze[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = jb[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])WorldUtil04.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    WorldUtil04.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AimModuleBase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AimModuleBase.ElytraFreeze[n11] = n12;
        }
        return ElytraFreeze[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AimModuleBase.c(n10, l10);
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
            throw new RuntimeException("su/catlean/AimModuleBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x30EF;
        if (obfMemberA[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = ReflectionUtil95[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])Reach.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    Reach.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AimModuleBase", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            AimModuleBase.obfMemberA[n11] = l13;
        }
        return obfMemberA[n11];
    }

    private static long d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = AimModuleBase.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AimModuleBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AimModuleBase.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AimModuleBase.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(AimModuleBase.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

