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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.BindModule;
import su.catlean.KeyCombiner;
import su.catlean.AutoCrystal;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;

public final class Attempt {
    private long m;
    private int H;
    @NotNull
    private Vec3d d;
    private boolean O;
    private double l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public Attempt(long time, int attempts, @NotNull Vec3d pos, long a10, boolean place) {
        long l10 = (a10 = a ^ a10) ^ 0x2210AF8F7532L;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)Attempt.a("i", (int)7987, (long)(0x7FDD86C0927D086AL ^ a10))));
        this.m = time;
        this.H = attempts;
        this.d = pos;
        this.O = place;
        this.l = Mc.f(l10).squaredDistanceTo(this.d);
    }

    public final long w() {
        return this.m;
    }

    public final void R(long l10) {
        this.m = l10;
    }

    @NotNull
    public final Vec3d b() {
        return this.d;
    }

    public final void O(long a10, @NotNull Vec3d vec3d) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)Attempt.a("i", (int)13109, (long)(0x2B5A4DBEA3D38513L ^ a10))));
        this.d = vec3d;
    }

    public final boolean x() {
        return this.O;
    }

    public final void d(boolean bl2) {
        this.O = bl2;
    }

    public final double f() {
        return this.l;
    }

    public final void h(double d10) {
        this.l = d10;
    }

    public final boolean N(short s10, char c10, int n10) {
        double d10;
        block8: {
            block10: {
                block9: {
                    float f10;
                    double d11;
                    long l10;
                    long l11 = l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
                    long l12 = l11 ^ 0x63E29BF3C752L;
                    long l13 = l11 ^ 0x69C2B489792AL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-4257033630586209183L, (long)l10);
                    try {
                        d11 = Math.abs(this.l - Mc.f(l12).squaredDistanceTo(this.d));
                        f10 = this.r(l13) ? 1.0f : 10.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            try {
                                double d12 = d11 - (double)f10;
                                d10 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                                if (callSite != null) break block8;
                                if (d10 >= 0) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            long l14 = Mc.Z() - this.m - i;
                            d10 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                            if (callSite != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (d10 <= 0) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d10 = 1.0;
                break block8;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    public final void d(long l10) {
        block9: {
            CallSite callSite;
            Formatting formatting;
            BindModule _z2;
            long l11;
            block12: {
                int n10;
                block10: {
                    block11: {
                        boolean bl2;
                        block8: {
                            long l12 = l10 = a ^ l10;
                            long l13 = l12 ^ 0x6327C5A29E3EL;
                            long l14 = l12 ^ 0x612FC524514FL;
                            l11 = l12 ^ 0x3A59E7FCAED0L;
                            int n11 = this.H;
                            this.H = n11 + 1;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)2594056423687035765L, (long)l10);
                            try {
                                try {
                                    bl2 = AutoCrystal.V.AN(l14);
                                    if (callSite2 != null) break block8;
                                    if (!bl2) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = this.r(l13);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (!bl2) break block9;
                                _z2 = BindModule.B;
                                formatting = Formatting.RED;
                                n10 = this.O;
                                if (l10 <= 0L) break block10;
                                if (n10 == 0) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            callSite = Attempt.a("i", (int)3866, (long)(0x3168968F63A54D35L ^ l10));
                            break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = 29860;
                }
                callSite = Attempt.a("i", (int)n10, (long)(0x2E342AEE4E443683L ^ l10));
            }
            _z2.O(formatting + (String)((Object)Attempt.a("i", (int)10703, (long)(0x3398D33296236BE3L ^ l10))) + (String)((Object)callSite) + (String)((Object)Attempt.a("i", (int)12964, (long)(0x7DC20EFCB022708AL ^ l10))), l11);
        }
    }

    public final boolean r(long l10) {
        int n10;
        block4: {
            block5: {
                long l11 = (l10 = a ^ l10) ^ 0xF03F6936DF1L;
                CallSite callSite = ReflectionInterop.a("A", (long)688135103412941062L, (long)l10);
                try {
                    try {
                        n10 = this.H;
                        if (callSite != null) break block4;
                        if (n10 < Math.max(5, (int)Math.ceil((float)EntityUtil28.h(EntityUtil28.o, null, 1, l11, null) / 25.0f))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    public final long H() {
        return this.m;
    }

    private final int m() {
        return this.H;
    }

    @NotNull
    public final Vec3d k() {
        return this.d;
    }

    public final boolean X() {
        return this.O;
    }

    @NotNull
    public final Attempt i(long time, int attempts, @NotNull Vec3d pos, boolean place, int a10, int a11, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x4A4B233DBBF5L;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)Attempt.a("i", (int)20181, (long)(0x7D6900410505630L ^ l10))));
        return new Attempt(time, attempts, pos, l11, place);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ Attempt Q(Attempt var0, long var1Fixall, int var3_2, Vec3d var4_3, boolean var5_4, int var6_5, long var7_6, Object var9_7) {
        block19: {
            block18: {
                block16: {
                    block17: {
                        block14: {
                            block15: {
                                block12: {
                                    block13: {
                                        EnumHolder135 = (var7_6 = Attempt.a ^ var7_6) ^ 66442941386391L;
                                        var10_8 = (int)(EnumHolder135 >>> 32);
                                        var11_9 = (int)(EnumHolder135 << 32 >>> 48);
                                        var12_10 = (int)(EnumHolder135 << 48 >>> 48);
                                        var13_11 = ReflectionInterop.a("A", (long)-8941389483716232349L, (long)var7_6);
                                        try {
                                            Proxy = var6_5 & 1;
                                            if (var13_11 != null) break block12;
                                            if (Proxy == 0) break block13;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.m;
                                    }
                                    Proxy = var6_5 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var13_11;
                                    if (var7_6 > 0L) {
                                        if (Internal36 != null) break block14;
                                        if (Proxy == 0) break block15;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var3_2 = var0.H;
                            }
                            Proxy = var6_5 & 4;
                        }
                        try {
                            Internal36 = var13_11;
lbl38:
                            // WatermarkWidget sources

                            if (var7_6 > 0L) {
                                if (Internal36 != null) break block16;
                                if (Proxy == 0) break block17;
                            }
                            ** GOTO lbl54
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var4_3 = var0.d;
                    }
                    Proxy = var6_5 & Attempt.b("q", (int)8306, (long)(4812810516447444105L ^ var7_6));
                }
                try {
                    try {
                        Internal36 = var13_11;
lbl54:
                        // WatermarkWidget sources

                        if (Internal36 != null) break block18;
                        if (Proxy == 0) break block19;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    Proxy = (int)var0.O;
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
            }
            var5_4 = Proxy;
        }
        return var0.i(var1Fixall, var3_2, var4_3, var5_4, var10_8, var11_9, (char)var12_10);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4B54537A0EB8L;
        boolean bl2 = this.O;
        Vec3d vec3d = this.d;
        int n10 = this.H;
        long l11 = this.m;
        long cfr_ignored_0 = 0x790F7717E0F2D7AAL ^ l10;
        long cfr_ignoredFixall = 0x17D5CA25F383156AL ^ l10;
        long cfr_ignored_2 = 0x43B29B4BF03F06B2L ^ l10;
        long cfr_ignored_3 = 0x576514C815583C0FL ^ l10;
        return "Attempt(time=" + l11 + ", attempts=" + n10 + ", pos=" + vec3d + ", place=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x4C925E2B9AABL;
        int n10 = Long.hashCode(this.m);
        long cfr_ignored_0 = 0x79710481DDC16CE0L ^ l10;
        n10 = n10 * 31 + Integer.hashCode(this.H);
        long cfr_ignoredFixall = 0x5E7715FAA0FF1756L ^ l10;
        n10 = n10 * 31 + this.d.hashCode();
        long cfr_ignored_2 = 0x5E7715FAA0FF1756L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.O);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        long l10;
        block34: {
            block35: {
                Attempt ck2;
                CallSite callSite;
                block32: {
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l11 = a ^ 0x13CE867886BEL;
                                                        callSite = ReflectionInterop.a("A", (long)3693188146887101386L, (long)l11);
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (callSite != null) break block24;
                                                                if (object != other) break block25;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            return true;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    object = other;
                                                }
                                                try {
                                                    try {
                                                        if (callSite != null) break block26;
                                                        if (object instanceof Attempt) break block27;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    return false;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            object = other;
                                        }
                                        ck2 = (Attempt)object;
                                        try {
                                            try {
                                                long l12 = this.m - ck2.m;
                                                l10 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                                                if (callSite != null) break block28;
                                                if (l10 == false) break block29;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return false;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    l10 = this.H;
                                }
                                try {
                                    try {
                                        if (callSite != null) break block30;
                                        if (l10 == ck2.H) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            l10 = (long)Intrinsics.areEqual(this.d, ck2.d);
                        }
                        try {
                            try {
                                if (callSite != null) break block32;
                                if (l10 != false) break block33;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    l10 = (long)this.O;
                }
                try {
                    try {
                        if (callSite != null) break block34;
                        if (l10 == ck2.O) break block35;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            l10 = 1;
        }
        return (boolean)l10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            Attempt.a = KeyCombiner.a(8049851982262400327L, 5933345897234397510L, MethodHandles.lookup().lookupClass()).a(161306420508015L);
                            Attempt.e = new HashMap<K, V>(13);
                            var16 = Attempt.a ^ 42806941390587L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[11];
                            var23_4 = 0;
                            var22_5 = "\u001a\u00b4\u00a9d\u0085hE\u00e6g\u00d5\u00bd\u009aj\u00e9\u00c2\u00838\u00e0\u00a1\u00f0\u0096\u00aeZ{g\u0001\u0018\u00da\u000f\u00bb\u001c\u00fb\u00ae\u00f3R\u00ed\u001d\u00cb|\u00ecr\u000bv\u00e8gDy\u00f4\u008e\u0003\u00b6\u0007i^\u0086\u00f1\u00ce\u009d\u0005\u00e6\u00cbP\u00b1\u00ee>z\u0086\u00d2\u00e1\u000f\b\u00a7\u00f4\u0010H\u00cd\u00f8\u00be?W\u001e\u00df9\u008e6\u00be\u009b\nCw(WatermarkWidget\u00a1\u00d2\u00d8w\u00f7\u00111\u00a1\u0089\u0080\u00f1u\u0082\u00fd]S\u00c1\u0002\u008c\f\u0014]+\u00da|A\u00f6\u00ffC\u0099p\u00f2\u00a9!0d\u00bd<\u0082\u0010\u0097R\u00b0\u00e6\u00e5`<\u00e1e\u0090\u0014\u00d8x\u00ac\u00ca?\u0010\u00a4\u00ad\r\u0092X\u00a7\u0015s\u0098\u0096\u0016&\u0017\u00a8\u008e* \u0081\u0088\u008a~\u00bd\u009f\u00b2\u008a/8\u00af\u0091s\u00a6_\u00b9E\u001fv+ExtraTab\u0000\u0019\t\u00b6\u00bc\u00ee?\u00f9G\u00ec\u0010\u00f2,\u00d9\u0098\r\u001a\u00e2D1\u0099\f\u001b\u00c3PYY\u0018\u00e6/V\u00adY\u00b9\u00f8\u00bbv\u009b\u009e`3\u00b8 \u00dc\u0011\u00f2\u008f\u000e>\u00e5\u00a6$";
                            var24_6 = "\u001a\u00b4\u00a9d\u0085hE\u00e6g\u00d5\u00bd\u009aj\u00e9\u00c2\u00838\u00e0\u00a1\u00f0\u0096\u00aeZ{g\u0001\u0018\u00da\u000f\u00bb\u001c\u00fb\u00ae\u00f3R\u00ed\u001d\u00cb|\u00ecr\u000bv\u00e8gDy\u00f4\u008e\u0003\u00b6\u0007i^\u0086\u00f1\u00ce\u009d\u0005\u00e6\u00cbP\u00b1\u00ee>z\u0086\u00d2\u00e1\u000f\b\u00a7\u00f4\u0010H\u00cd\u00f8\u00be?W\u001e\u00df9\u008e6\u00be\u009b\nCw(WatermarkWidget\u00a1\u00d2\u00d8w\u00f7\u00111\u00a1\u0089\u0080\u00f1u\u0082\u00fd]S\u00c1\u0002\u008c\f\u0014]+\u00da|A\u00f6\u00ffC\u0099p\u00f2\u00a9!0d\u00bd<\u0082\u0010\u0097R\u00b0\u00e6\u00e5`<\u00e1e\u0090\u0014\u00d8x\u00ac\u00ca?\u0010\u00a4\u00ad\r\u0092X\u00a7\u0015s\u0098\u0096\u0016&\u0017\u00a8\u008e* \u0081\u0088\u008a~\u00bd\u009f\u00b2\u008a/8\u00af\u0091s\u00a6_\u00b9E\u001fv+ExtraTab\u0000\u0019\t\u00b6\u00bc\u00ee?\u00f9G\u00ec\u0010\u00f2,\u00d9\u0098\r\u001a\u00e2D1\u0099\f\u001b\u00c3PYY\u0018\u00e6/V\u00adY\u00b9\u00f8\u00bbv\u009b\u009e`3\u00b8 \u00dc\u0011\u00f2\u008f\u000e>\u00e5\u00a6$".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = Attempt.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = ",N\u00bfq\u00b4\u00b1'U:=\u001bA9\u0016\u008e\u0097Sq\u00a5RXF\u00a6\u00be(\u0007\u00f9\u00c6\u00bf.WatermarkWidget\u00e4\u0010T\u00fc\u0082e\u00a4G\u00f2\u00e5\u00ady\u0012\u00d2\u00dd\u00e6e>";
                                var24_6 = ",N\u00bfq\u00b4\u00b1'U:=\u001bA9\u0016\u008e\u0097Sq\u00a5RXF\u00a6\u00be(\u0007\u00f9\u00c6\u00bf.WatermarkWidget\u00e4\u0010T\u00fc\u0082e\u00a4G\u00f2\u00e5\u00ady\u0012\u00d2\u00dd\u00e6e>".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = Attempt.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    Attempt.b = var25_3;
                    Attempt.c = new String[11];
                    Attempt.h = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[3];
                    var8_13 = 0;
                    var9_14 = "\u0093\u00ebvP\u00b9\f\u0099\u00d9\u00bb_bq\u001aRo\u0089+\u0012\u000e\u00c4\u00e2\u009et\u0099";
                    var10_15 = "\u0093\u00ebvP\u00b9\f\u0099\u00d9\u00bb_bq\u001aRo\u0089+\u0012\u000e\u00c4\u00e2\u009et\u0099".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl73:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            Attempt.f = var11_12;
            Attempt.g = new Integer[3];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl99:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = 6877198376778231137L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        Attempt.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6061;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/Attempt", exception);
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
            Attempt.c[n11] = Attempt.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Attempt.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Attempt" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1EA0;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Attempt", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Attempt.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Attempt.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Attempt" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Attempt.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Attempt.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

