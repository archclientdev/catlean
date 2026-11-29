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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.WayPointSerializer;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil33;
import su.catlean.ReflectionInterop;

@Serializable
public final class WayPoint {
    @NotNull
    public static final JsonUtil33 K;
    @NotNull
    private String X;
    private int b;
    private int h;
    private int f;
    @NotNull
    private String x;
    private int L;
    private boolean Q;
    private static String[] k;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;

    public WayPoint(@NotNull String id2, int x10, int y10, int z10, @NotNull String server, int dimension, boolean visible, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)WayPoint.a("b", (int)27724, (long)(0xCFCB44ED69D7854L ^ a10))));
        Intrinsics.checkNotNullParameter(server, (String)((Object)WayPoint.a("b", (int)29661, (long)(0x4D6C463503D867C6L ^ a10))));
        this.X = id2;
        this.b = x10;
        this.h = y10;
        this.f = z10;
        this.x = server;
        this.L = dimension;
        this.Q = visible;
    }

    public WayPoint(String string, int n10, int n11, int n12, String object, int n13, char c10, int n14, boolean bl2, int n15, char c11, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)c10 << 48 | (long)n14 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x5BB859DD8BE3L;
        if ((n15 & WayPoint.b("p", (int)7256, (long)(0x7DF3CBB0CA20A82CL ^ l10))) != 0) {
            object = WayPoint.a("b", (int)30922, (long)(0x6E22E33E709B4953L ^ l10));
        }
        if ((n15 & WayPoint.b("p", (int)13635, (long)(0x58103A6A6801013AL ^ l10))) != 0) {
            n13 = 0;
        }
        if ((n15 & WayPoint.b("p", (int)10850, (long)(0x7A36D30D9A041E14L ^ l10))) != 0) {
            bl2 = true;
        }
        this(string, n10, n11, n12, (String)object, n13, bl2, l11);
    }

    @NotNull
    public final String s() {
        return this.X;
    }

    public final void A(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)WayPoint.a("b", (int)25013, (long)(0x3E5835C91B889D3EL ^ a10))));
        this.X = string;
    }

    public final int Z() {
        return this.b;
    }

    public final void U(int n10) {
        this.b = n10;
    }

    public final int N() {
        return this.h;
    }

    public final void L(int n10) {
        this.h = n10;
    }

    public final int m() {
        return this.f;
    }

    public final void S(int n10) {
        this.f = n10;
    }

    @NotNull
    public final String w() {
        return this.x;
    }

    public final void q(@NotNull String string, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)WayPoint.a("b", (int)6805, (long)(0x60F0B37007AA49CAL ^ a10))));
        this.x = string;
    }

    public final int V() {
        return this.L;
    }

    public final void c(int n10) {
        this.L = n10;
    }

    public final boolean C() {
        return this.Q;
    }

    public final void D(boolean bl2) {
        this.Q = bl2;
    }

    @NotNull
    public final String M() {
        return this.X;
    }

    public final int g() {
        return this.b;
    }

    public final int P() {
        return this.h;
    }

    public final int x() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.x;
    }

    public final int R() {
        return this.L;
    }

    public final boolean t() {
        return this.Q;
    }

    @NotNull
    public final WayPoint Z(@NotNull String id2, int x10, int y10, int z10, @NotNull String server, int dimension, long a10, boolean visible) {
        long l10 = (a10 = a ^ a10) ^ 0x7F3B1928955AL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)WayPoint.a("b", (int)22252, (long)(0x860494E81FDF9C4L ^ a10))));
        Intrinsics.checkNotNullParameter(server, (String)((Object)WayPoint.a("b", (int)20357, (long)(0x6AEC1FE1111A60A0L ^ a10))));
        return new WayPoint(id2, x10, y10, z10, server, dimension, visible, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static WayPoint z(WayPoint var0, String var1Fixall, int var2_2, long var3_3, int var5_4, int var6_5, String var7_6, int var8_7, boolean var9_8, int var10_9, Object var11_10) {
        block34: {
            block33: {
                block31: {
                    block32: {
                        block29: {
                            block30: {
                                block27: {
                                    block28: {
                                        block25: {
                                            block26: {
                                                block23: {
                                                    block24: {
                                                        block21: {
                                                            block22: {
                                                                var12_11 = (var3_3 = WayPoint.a ^ var3_3) ^ 25327346612424L;
                                                                var14_12 = ReflectionInterop.a("A", (long)876924106672856165L, (long)var3_3);
                                                                try {
                                                                    EnumHolder135 = var10_9 & 1;
                                                                    if (var14_12 != null) break block21;
                                                                    if (EnumHolder135 == 0) break block22;
                                                                }
                                                                catch (NumberFormatException Proxy) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var1Fixall = var0.X;
                                                            }
                                                            EnumHolder135 = var10_9 & WatermarkWidget;
                                                        }
                                                        try {
                                                            ShaderManager = var14_12;
                                                            if (var3_3 >= 0L) {
                                                                if (ShaderManager != null) break block23;
                                                                if (EnumHolder135 == 0) break block24;
                                                            }
                                                            ** GOTO lbl34
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var2_2 = var0.b;
                                                    }
                                                    EnumHolder135 = var10_9 & 4;
                                                }
                                                try {
                                                    ShaderManager = var14_12;
lbl34:
                                                    // WatermarkWidget sources

                                                    if (var3_3 > 0L) {
                                                        if (ShaderManager != null) break block25;
                                                        if (EnumHolder135 == 0) break block26;
                                                    }
                                                    ** GOTO lbl49
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                var5_4 = var0.h;
                                            }
                                            EnumHolder135 = var10_9 & WayPoint.b("p", (int)5777, (long)(7744023821199272701L ^ var3_3));
                                        }
                                        try {
                                            ShaderManager = var14_12;
lbl49:
                                            // WatermarkWidget sources

                                            if (var3_3 >= 0L) {
                                                if (ShaderManager != null) break block27;
                                                if (EnumHolder135 == 0) break block28;
                                            }
                                            ** GOTO lbl64
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        var6_5 = var0.f;
                                    }
                                    EnumHolder135 = var10_9 & WayPoint.b("p", (int)31880, (long)(6986605584696606952L ^ var3_3));
                                }
                                try {
                                    ShaderManager = var14_12;
lbl64:
                                    // WatermarkWidget sources

                                    if (var3_3 >= 0L) {
                                        if (ShaderManager != null) break block29;
                                        if (EnumHolder135 == 0) break block30;
                                    }
                                    ** GOTO lbl79
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var7_6 = var0.x;
                            }
                            EnumHolder135 = var10_9 & WayPoint.b("p", (int)30809, (long)(2542419036399731775L ^ var3_3));
                        }
                        try {
                            ShaderManager = var14_12;
lbl79:
                            // WatermarkWidget sources

                            if (var3_3 >= 0L) {
                                if (ShaderManager != null) break block31;
                                if (EnumHolder135 == 0) break block32;
                            }
                            ** GOTO lbl95
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        var8_7 = var0.L;
                    }
                    EnumHolder135 = var10_9 & WayPoint.b("p", (int)29336, (long)(2887225707317006067L ^ var3_3));
                }
                try {
                    try {
                        ShaderManager = var14_12;
lbl95:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block33;
                        if (EnumHolder135 == 0) break block34;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.Q;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            var9_8 = EnumHolder135;
        }
        return var0.Z(var1Fixall, var2_2, var5_4, var6_5, var7_6, var8_7, var12_11, var9_8);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x781554914B69L;
        boolean bl2 = this.Q;
        int n10 = this.L;
        String string = this.x;
        int n11 = this.f;
        int n12 = this.h;
        int n13 = this.b;
        String string2 = this.X;
        long cfr_ignored_0 = 0x1B1B468404FE66ECL ^ l10;
        long cfr_ignoredFixall = 0x4C5A6E7F32B417B2L ^ l10;
        long cfr_ignored_2 = 0x50C99223B9F6D86BL ^ l10;
        long cfr_ignored_3 = 0x72826F8E1BBCD40FL ^ l10;
        long cfr_ignored_4 = 0x5CF33CBCA1DC7B46L ^ l10;
        long cfr_ignored_5 = 0x7458FDDDDB55E2BDL ^ l10;
        long cfr_ignored_6 = 0x7A7917117EEDBF05L ^ l10;
        return "WayPoint(id=" + string2 + ", x=" + n13 + ", y=" + n12 + ", z=" + n11 + ", server=" + string + ", dimension=" + n10 + ", visible=" + bl2 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x4BE73B7DF7DBL;
        int n11 = this.X.hashCode();
        long cfr_ignored_0 = 0x4C86ABBC08787661L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.b);
        long cfr_ignoredFixall = 0x3684A1BDF497F6EFL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.h);
        long cfr_ignored_2 = 0x3684A1BDF497F6EFL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.f);
        long cfr_ignored_3 = 0x3684A1BDF497F6EFL ^ l10;
        n11 = n11 * 31 + this.x.hashCode();
        CallSite callSite = ReflectionInterop.a("A", (long)6405597826966685867L, (long)l10);
        long cfr_ignored_4 = 0x3684A1BDF497F6EFL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.L);
        long cfr_ignored_5 = 0x3684A1BDF497F6EFL ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.Q);
        try {
            n10 = n11;
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[5], (long)6362868408056277145L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block53: {
            int n11;
            block51: {
                WayPoint _k2;
                CallSite callSite;
                block52: {
                    block49: {
                        block50: {
                            block48: {
                                int n12;
                                block46: {
                                    block47: {
                                        block44: {
                                            block45: {
                                                block42: {
                                                    block43: {
                                                        Object object;
                                                        block40: {
                                                            block41: {
                                                                block38: {
                                                                    block39: {
                                                                        long l10 = a ^ 0x1E5E23240DB3L;
                                                                        callSite = ReflectionInterop.a("A", (long)-6733702846522002749L, (long)l10);
                                                                        try {
                                                                            try {
                                                                                object = this;
                                                                                if (callSite != null) break block38;
                                                                                if (object != other) break block39;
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
                                                                        if (callSite != null) break block40;
                                                                        if (object instanceof WayPoint) break block41;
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
                                                        _k2 = (WayPoint)object;
                                                        try {
                                                            try {
                                                                n10 = Intrinsics.areEqual(this.X, _k2.X);
                                                                if (callSite != null) break block42;
                                                                if (n10 != 0) break block43;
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
                                                    n10 = this.b;
                                                }
                                                try {
                                                    try {
                                                        n12 = _k2.b;
                                                        if (callSite != null) break block44;
                                                        if (n10 == n12) break block45;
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
                                            n10 = this.h;
                                            n12 = _k2.h;
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block46;
                                                if (n10 == n12) break block47;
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
                                    try {
                                        n10 = this.f;
                                        if (callSite != null) break block48;
                                        n12 = _k2.f;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (n10 != n12) {
                                        return false;
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n10 = Intrinsics.areEqual(this.x, _k2.x) ? 1 : 0;
                            }
                            try {
                                try {
                                    if (callSite != null) break block49;
                                    if (n10 != 0) break block50;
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
                        n10 = this.L;
                    }
                    try {
                        try {
                            n11 = _k2.L;
                            if (callSite != null) break block51;
                            if (n10 == n11) break block52;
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
                try {
                    n10 = this.Q ? 1 : 0;
                    if (callSite != null) break block53;
                    n11 = _k2.Q ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != n11) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @JvmStatic
    public static final void Y(WayPoint self, long a, CompositeEncoder output, SerialDescriptor serialDesc) {
        block46: {
            block47: {
                block44: {
                    block45: {
                        block42: {
                            block43: {
                                block40: {
                                    block41: {
                                        block38: {
                                            block39: {
                                                block36: {
                                                    block37: {
                                                        a = WayPoint.a ^ a;
                                                        EnumHolder135 = ReflectionInterop.a("A", (long)-3840367754885620998L, (long)a);
                                                        output.encodeStringElement(serialDesc, 0, self.X);
                                                        output.encodeIntElement(serialDesc, 1, self.b);
                                                        var5_4 = EnumHolder135;
                                                        try {
                                                            try {
                                                                output.encodeIntElement(serialDesc, WatermarkWidget, self.h);
                                                                output.encodeIntElement(serialDesc, 3, self.f);
                                                                Proxy = output.shouldEncodeElementDefault(serialDesc, 4);
                                                                if (var5_4 != null) break block36;
                                                                if (Proxy == 0) break block37;
                                                            }
                                                            catch (NumberFormatException ShaderManager) {
                                                                throw new NumberFormatException();
                                                            }
                                                            Proxy = 1;
                                                            break block38;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    Proxy = Intrinsics.areEqual(self.x, WayPoint.a("b", (int)17540, (long)(6775773976932842391L ^ a)));
                                                }
                                                try {
                                                    if (var5_4 != null) break block38;
                                                    if (Proxy != 0) break block39;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                Proxy = 1;
                                                break block38;
                                            }
                                            Proxy = 0;
                                        }
                                        try {
                                            if (a >= 0L) {
                                                if (Proxy != 0) {
                                                    output.encodeStringElement(serialDesc, 4, self.x);
                                                }
                                            }
                                            ** GOTO lbl53
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            try {
                                                Proxy = output.shouldEncodeElementDefault(serialDesc, 5);
lbl53:
                                                // WatermarkWidget sources

                                                EnumHolder137 = var5_4;
                                                if (a > 0L) {
                                                    if (EnumHolder137 != null) break block40;
                                                    if (Proxy == 0) break block41;
                                                }
                                                ** GOTO lbl74
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            Proxy = 1;
                                            break block42;
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Proxy = self.L;
                                }
                                try {
                                    EnumHolder137 = var5_4;
lbl74:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 != null) break block42;
                                    if (Proxy == 0) break block43;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                Proxy = 1;
                                break block42;
                            }
                            Proxy = 0;
                        }
                        try {
                            if (a > 0L) {
                                if (Proxy != 0) {
                                    output.encodeIntElement(serialDesc, 5, self.L);
                                }
                            }
                            ** GOTO lbl99
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                        try {
                            try {
                                Proxy = (int)output.shouldEncodeElementDefault(serialDesc, (int)WayPoint.b("p", (int)30831, (long)(855391845053907615L ^ a)));
lbl99:
                                // WatermarkWidget sources

                                v11 = var5_4;
                                if (a >= 0L) {
                                    if (v11 != null) break block44;
                                    if (Proxy == 0) break block45;
                                }
                                ** GOTO lbl121
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                            Proxy = 1;
                            break block46;
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                    }
                    Proxy = (int)self.Q;
                }
                try {
                    try {
                        v11 = var5_4;
lbl121:
                        // WatermarkWidget sources

                        if (v11 != null) break block46;
                        if (Proxy == 1) break block47;
                    }
                    catch (NumberFormatException v14) {
                        throw new NumberFormatException();
                    }
                    Proxy = 1;
                    break block46;
                }
                catch (NumberFormatException v15) {
                    throw new NumberFormatException();
                }
            }
            Proxy = 0;
        }
        try {
            if (Proxy != 0) {
                output.encodeBooleanElement(serialDesc, (int)WayPoint.b("p", (int)29520, (long)(4215321107882920354L ^ a)), self.Q);
            }
        }
        catch (NumberFormatException v16) {
            throw new NumberFormatException();
        }
        try {
            if (a > 0L && var5_4 != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-3836795638042261125L, (long)a);
            }
        }
        catch (NumberFormatException v17) {
            throw new NumberFormatException();
        }
    }

    public WayPoint(int seen0, String id2, int x10, int y10, long a10, int z10, String server, int dimension, boolean visible, SerializationConstructorMarker serializationConstructorMarker) {
        block20: {
            CallSite callSite;
            block18: {
                block17: {
                    a10 = a ^ a10;
                    callSite = ReflectionInterop.a("A", (long)-5979872040036336307L, (long)a10);
                    if (WayPoint.b("p", (int)27692, (long)(0x3AECBEF82BDBB160L ^ a10)) != (WayPoint.b("p", (int)29978, (long)(0x4F27ABCC9F81A855L ^ a10)) & seen0)) {
                        PluginExceptionsKt.throwMissingFieldException(seen0, (int)WayPoint.b("p", (int)29978, (long)(0x4F27ABCC9F81A855L ^ a10)), WayPointSerializer.t.getDescriptor());
                    }
                    WayPoint _k2 = this;
                    String string = id2;
                    if (a10 >= 0L) {
                        _k2.X = string;
                        this.b = x10;
                        this.h = y10;
                        _k2 = this;
                        if (callSite == null) {
                            try {
                                block16: {
                                    try {
                                        _k2.f = z10;
                                        if (a10 >= 0L) {
                                            if ((seen0 & WayPoint.b("p", (int)7256, (long)(0x7DF385510F98C113L ^ a10))) != 0) break block16;
                                            this.x = WayPoint.a("b", (int)30922, (long)(0x6E22ADDFB523206CL ^ a10));
                                        }
                                        if (a10 < 0L || callSite == null) break block17;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                _k2 = this;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        string = server;
                    }
                    _k2.x = string;
                }
                try {
                    block19: {
                        try {
                            if (a10 <= 0L) break block18;
                            if ((seen0 & WayPoint.b("p", (int)13635, (long)(0x5810748BADB96805L ^ a10))) != 0) break block19;
                            this.L = 0;
                            if (a10 < 0L || callSite == null) break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    this.L = dimension;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                block21: {
                    try {
                        if (a10 <= 0L) break block20;
                        if ((seen0 & WayPoint.b("p", (int)10850, (long)(0x7A369DEC5FBC772BL ^ a10))) != 0) break block21;
                        this.Q = true;
                        if (callSite == null) break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                this.Q = visible;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WayPoint.a = KeyCombiner.a(6792633032386557663L, 2720397844223109479L, MethodHandles.lookup().lookupClass()).a(93070148635437L);
                        var20 = WayPoint.a ^ 101529877113483L;
                        WayPoint.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-4243124590164806199L, (long)var20);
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
                        var18_3 = new String[15];
                        var16_4 = 0;
                        var15_5 = "M\u00aaO\u00a7f\u00c55\u00b9y\u00ff\u00d1\u00cf\u00ed_\u0018*\u00e5T\u00d9X\u009a\u00f5\u000f5\u0010D\u00be[\u000e\u00e7\u00e8\u0082\u00ab\u00cb\u009aN\u00e9O\u001b\u00a5B\u0010d\u00e0;\u00aedd\u00ac8\u00f5\u00a6\u00ae\u0090Fg^\u0015\u0010*\u009b\u00bf\u0083^f$\u00d8\u008a\\\f\u0094\u00b1\u009b\u00cf\u00c0\u0010\u00da:s\u00e6|\u00c7\u009f\u00fa\u00beb\u00fagO\u0093\u0003n\u0010\u008d\u00feR\u00e0\u00f1\u00ccz\u001d-\u009a)\u00a2\u00b5`Tk &:\u00c8\u00bb:\u00a7Qif\u00b5\u00eb\u000f\u00d6\u00ef\u00d8\u00e9\u00c0\u00d2\u0011\u00f6\u00ba\u00a6\n\u0082<)\u00c9\u00cd\u000e\u007fK\r\u0018\u00cab\u0091\u00ac\u009bW\u00c2\u00c2\u00e8\u00a5\u00dcM/\u00a1\u000b\u008e\u00f5\u008a\u0097\u00d2Q\u00b6p.\u0010m.2Q-\u00e3q\u0084\u00fc\u0013\rx~\u0014\u00e2\u00f7\u0010Y\u00f1]_\u00b8\u00f1h$\u0007DCy\u009aH\u00b1q\u0010\u00a3\u00fe\u00baU0\u009c\u009b\u00bb\u00e8\u00b8\u00d4E+\u0092\u00d8\u0016\u0010\u00ee\u00bcPe3.\u00e6C\u00ed`&\u008fy\u0085\u00d4G \u0001\u00e9\u008e/XD\u008cL\u009dh\u00a6I\u00e0}\\\u00c9v\u00ac\u0089\u00bb\u0002\u00a9\u0099g0t\u009c\u0000\u0098\u00d7\u00d9\u00f0";
                        var17_6 = "M\u00aaO\u00a7f\u00c55\u00b9y\u00ff\u00d1\u00cf\u00ed_\u0018*\u00e5T\u00d9X\u009a\u00f5\u000f5\u0010D\u00be[\u000e\u00e7\u00e8\u0082\u00ab\u00cb\u009aN\u00e9O\u001b\u00a5B\u0010d\u00e0;\u00aedd\u00ac8\u00f5\u00a6\u00ae\u0090Fg^\u0015\u0010*\u009b\u00bf\u0083^f$\u00d8\u008a\\\f\u0094\u00b1\u009b\u00cf\u00c0\u0010\u00da:s\u00e6|\u00c7\u009f\u00fa\u00beb\u00fagO\u0093\u0003n\u0010\u008d\u00feR\u00e0\u00f1\u00ccz\u001d-\u009a)\u00a2\u00b5`Tk &:\u00c8\u00bb:\u00a7Qif\u00b5\u00eb\u000f\u00d6\u00ef\u00d8\u00e9\u00c0\u00d2\u0011\u00f6\u00ba\u00a6\n\u0082<)\u00c9\u00cd\u000e\u007fK\r\u0018\u00cab\u0091\u00ac\u009bW\u00c2\u00c2\u00e8\u00a5\u00dcM/\u00a1\u000b\u008e\u00f5\u008a\u0097\u00d2Q\u00b6p.\u0010m.2Q-\u00e3q\u0084\u00fc\u0013\rx~\u0014\u00e2\u00f7\u0010Y\u00f1]_\u00b8\u00f1h$\u0007DCy\u009aH\u00b1q\u0010\u00a3\u00fe\u00baU0\u009c\u009b\u00bb\u00e8\u00b8\u00d4E+\u0092\u00d8\u0016\u0010\u00ee\u00bcPe3.\u00e6C\u00ed`&\u008fy\u0085\u00d4G \u0001\u00e9\u008e/XD\u008cL\u009dh\u00a6I\u00e0}\\\u00c9v\u00ac\u0089\u00bb\u0002\u00a9\u0099g0t\u009c\u0000\u0098\u00d7\u00d9\u00f0".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = WayPoint.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "^U\u00dd\u00c0khK\u0091\u00a2\u00e5\u00dc\u00cc}\u00f8/\u00c8\u00ef}\r\u00b5\u00e8H@\u001ai\u00cb\u0089\u0080h\u009a>\u0001 C\"p\u00d3\u00a8\u00f17\u00a0j\u00c5\u00aeG\u00eb\u0019\u00c6\u00c4\u00ec\u00c1\u001e\u0086\u0089\u00c1\u00c6\u00d9\u0092R\u00d3\u00be(\u00e8\u001a\u00eb";
                            var17_6 = "^U\u00dd\u00c0khK\u0091\u00a2\u00e5\u00dc\u00cc}\u00f8/\u00c8\u00ef}\r\u00b5\u00e8H@\u001ai\u00cb\u0089\u0080h\u009a>\u0001 C\"p\u00d3\u00a8\u00f17\u00a0j\u00c5\u00aeG\u00eb\u0019\u00c6\u00c4\u00ec\u00c1\u001e\u0086\u0089\u00c1\u00c6\u00d9\u0092R\u00d3\u00be(\u00e8\u001a\u00eb".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = WayPoint.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                WayPoint.c = var18_3;
                WayPoint.d = new String[15];
                WayPoint.j = new HashMap<K, V>(13);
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
                var6_12 = new long[13];
                var3_13 = 0;
                var4_14 = "\u00b6W\u00cb\u008d\u0097\u00b9\u00d9\u00d4?\u00d5\u00fb\u00da\u00b9\u0088\u00acY\u0010 \u00dc2P\u008c\u00bf\u00ec\u0007\u0091\u00ef\u0093\u009ab\t\u001bn\u0099p\u00fd7\u00a6\u00ec/\u000e\u00d7\u009d\u0082\u008f\u00ae,\u0010\u00d5\u00e9\u00d0\u00f7\u00c0\u00ced}\u00b9\u001d\u0007\u00d4\u00a2\u0098\u00d2|$RL\u0018Z\u00b2f\u00b7\u00a8\u0093\u007f\u00a4\u0083\u0098\u0012\u00c6)5S\u00ef\u00f5\u009f\u00de\\";
                var5_15 = "\u00b6W\u00cb\u008d\u0097\u00b9\u00d9\u00d4?\u00d5\u00fb\u00da\u00b9\u0088\u00acY\u0010 \u00dc2P\u008c\u00bf\u00ec\u0007\u0091\u00ef\u0093\u009ab\t\u001bn\u0099p\u00fd7\u00a6\u00ec/\u000e\u00d7\u009d\u0082\u008f\u00ae,\u0010\u00d5\u00e9\u00d0\u00f7\u00c0\u00ced}\u00b9\u001d\u0007\u00d4\u00a2\u0098\u00d2|$RL\u0018Z\u00b2f\u00b7\u00a8\u0093\u007f\u00a4\u0083\u0098\u0012\u00c6)5S\u00ef\u00f5\u009f\u00de\\".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u007f.qe[\u00ec\u001a\u0085\u00b9H1\u00f9\u0087\u00dc\rz";
                    var5_15 = "\u007f.qe[\u00ec\u001a\u0085\u00b9H1\u00f9\u0087\u00dc\rz".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        WayPoint.g = var6_12;
        WayPoint.i = new Integer[13];
        WayPoint.K = new JsonUtil33(null);
    }

    public static void D(String[] stringArray) {
        k = stringArray;
    }

    public static String[] W() {
        return k;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x74F1;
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
                throw new RuntimeException("su/catlean/WayPoint", exception);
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
            WayPoint.d[n11] = WayPoint.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WayPoint.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WayPoint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7114;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WayPoint", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WayPoint.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WayPoint.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WayPoint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WayPoint.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WayPoint.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

