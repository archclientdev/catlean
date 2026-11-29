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
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil39 {
    private float g;
    private float z;
    private float I;
    private final float i;
    private float p;
    private float t;
    private boolean d;
    private final float R;
    private final int A;
    private int V;
    private static int L;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map j;

    public ReflectionUtil39(float yaw, float prevYaw, float pitch, float radius, float alpha, float prevAlpha, boolean fadeIn, float spinSpeed, int lifeTime, int age) {
        this.g = yaw;
        this.z = prevYaw;
        this.I = pitch;
        this.i = radius;
        this.p = alpha;
        this.t = prevAlpha;
        this.d = fadeIn;
        this.R = spinSpeed;
        this.A = lifeTime;
        this.V = age;
    }

    public ReflectionUtil39(float f10, float f11, float f12, float f13, float f14, float f15, long l10, boolean bl2, float f16, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        l10 = a ^ l10;
        if ((n12 & WatermarkWidget) != 0) {
            f11 = f10;
        }
        if ((n12 & ReflectionUtil39.b("c", (int)19447, (long)(0x3A4B42C54C9DBA7DL ^ l10))) != 0) {
            f14 = 0.0f;
        }
        if ((n12 & ReflectionUtil39.b("c", (int)8365, (long)(0x5099CDFB55E0D123L ^ l10))) != 0) {
            f15 = 0.0f;
        }
        if ((n12 & ReflectionUtil39.b("c", (int)6471, (long)(0x337889F5E30968C2L ^ l10))) != 0) {
            bl2 = true;
        }
        if ((n12 & ReflectionUtil39.b("c", (int)12243, (long)(0x3F44D0F6C6CDDE5AL ^ l10))) != 0) {
            f16 = 1.5f + ThreadLocalRandom.current().nextFloat() * 1.0f;
        }
        if ((n12 & ReflectionUtil39.b("c", (int)2435, (long)(0x579CB1C427917807L ^ l10))) != 0) {
            n10 = ThreadLocalRandom.current().nextInt((int)ReflectionUtil39.b("c", (int)10820, (long)(0x399E0B1926695BC5L ^ l10)), (int)ReflectionUtil39.b("c", (int)15668, (long)(0x5205DB5DEA3CCB2L ^ l10)));
        }
        if ((n12 & ReflectionUtil39.b("c", (int)2515, (long)(0x2ABA8B3A096A785CL ^ l10))) != 0) {
            n11 = 0;
        }
        this(f10, f11, f12, f13, f14, f15, bl2, f16, n10, n11);
    }

    public final float G() {
        return this.g;
    }

    public final void x(float f10) {
        this.g = f10;
    }

    public final float B() {
        return this.z;
    }

    public final void I(float f10) {
        this.z = f10;
    }

    public final float y() {
        return this.I;
    }

    public final void Q(float f10) {
        this.I = f10;
    }

    public final float X() {
        return this.i;
    }

    public final float M() {
        return this.p;
    }

    public final void c(float f10) {
        this.p = f10;
    }

    public final float S() {
        return this.t;
    }

    public final void s(float f10) {
        this.t = f10;
    }

    public final boolean D() {
        return this.d;
    }

    public final void V(boolean bl2) {
        this.d = bl2;
    }

    public final float j() {
        return this.R;
    }

    public final int s() {
        return this.A;
    }

    public final int p() {
        return this.V;
    }

    public final void C(int n10) {
        this.V = n10;
    }

    public final float N() {
        return this.g;
    }

    public final float R() {
        return this.z;
    }

    public final float Z() {
        return this.I;
    }

    public final float E() {
        return this.i;
    }

    public final float O() {
        return this.p;
    }

    public final float v() {
        return this.t;
    }

    public final boolean m() {
        return this.d;
    }

    public final float F() {
        return this.R;
    }

    public final int b() {
        return this.A;
    }

    public final int i() {
        return this.V;
    }

    @NotNull
    public final ReflectionUtil39 f(float yaw, float prevYaw, float pitch, float radius, float alpha, float prevAlpha, boolean fadeIn, float spinSpeed, int lifeTime, int age) {
        return new ReflectionUtil39(yaw, prevYaw, pitch, radius, alpha, prevAlpha, fadeIn, spinSpeed, lifeTime, age);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static ReflectionUtil39 R(ReflectionUtil39 var0, float var1Fixall, float var2_2, float var3_3, float var4_4, float var5_5, long var6_6, float var8_7, boolean var9_8, float var10_9, int var11_10, int var12_11, int var13_12, Object var14_13) {
        block52: {
            block51: {
                block49: {
                    block50: {
                        block47: {
                            block48: {
                                block45: {
                                    block46: {
                                        block43: {
                                            block44: {
                                                block41: {
                                                    block42: {
                                                        block39: {
                                                            block40: {
                                                                block37: {
                                                                    block38: {
                                                                        block35: {
                                                                            block36: {
                                                                                block33: {
                                                                                    block34: {
                                                                                        var6_6 = ReflectionUtil39.a ^ var6_6;
                                                                                        var15_14 = ReflectionInterop.a("A", (long)-3971601438645671348L, (long)var6_6);
                                                                                        try {
                                                                                            EnumHolder135 = var13_12 & 1;
                                                                                            if (var15_14 != false) break block33;
                                                                                            if (EnumHolder135 == 0) break block34;
                                                                                        }
                                                                                        catch (NumberFormatException Proxy) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var1Fixall = var0.g;
                                                                                    }
                                                                                    EnumHolder135 = var13_12 & WatermarkWidget;
                                                                                }
                                                                                try {
                                                                                    ShaderManager = var15_14;
                                                                                    if (var6_6 > 0L) {
                                                                                        if (ShaderManager != false) break block35;
                                                                                        if (EnumHolder135 == 0) break block36;
                                                                                    }
                                                                                    ** GOTO lbl33
                                                                                }
                                                                                catch (NumberFormatException Internal36) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                var2_2 = var0.z;
                                                                            }
                                                                            EnumHolder135 = var13_12 & 4;
                                                                        }
                                                                        try {
                                                                            ShaderManager = var15_14;
lbl33:
                                                                            // WatermarkWidget sources

                                                                            if (var6_6 >= 0L) {
                                                                                if (ShaderManager != false) break block37;
                                                                                if (EnumHolder135 == 0) break block38;
                                                                            }
                                                                            ** GOTO lbl48
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var3_3 = var0.I;
                                                                    }
                                                                    EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)32496, (long)(5257861165982266176L ^ var6_6));
                                                                }
                                                                try {
                                                                    ShaderManager = var15_14;
lbl48:
                                                                    // WatermarkWidget sources

                                                                    if (var6_6 >= 0L) {
                                                                        if (ShaderManager != false) break block39;
                                                                        if (EnumHolder135 == 0) break block40;
                                                                    }
                                                                    ** GOTO lbl63
                                                                }
                                                                catch (NumberFormatException EnumHolder136) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var4_4 = var0.i;
                                                            }
                                                            EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)30514, (long)(5844641166678964892L ^ var6_6));
                                                        }
                                                        try {
                                                            ShaderManager = var15_14;
lbl63:
                                                            // WatermarkWidget sources

                                                            if (var6_6 >= 0L) {
                                                                if (ShaderManager != false) break block41;
                                                                if (EnumHolder135 == 0) break block42;
                                                            }
                                                            ** GOTO lbl78
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var5_5 = var0.p;
                                                    }
                                                    EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)20298, (long)(3194108018359370482L ^ var6_6));
                                                }
                                                try {
                                                    ShaderManager = var15_14;
lbl78:
                                                    // WatermarkWidget sources

                                                    if (var6_6 > 0L) {
                                                        if (ShaderManager != false) break block43;
                                                        if (EnumHolder135 == 0) break block44;
                                                    }
                                                    ** GOTO lbl93
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw new NumberFormatException();
                                                }
                                                var8_7 = var0.t;
                                            }
                                            EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)29026, (long)(1244141190494174425L ^ var6_6));
                                        }
                                        try {
                                            ShaderManager = var15_14;
lbl93:
                                            // WatermarkWidget sources

                                            if (var6_6 > 0L) {
                                                if (ShaderManager != false) break block45;
                                                if (EnumHolder135 == 0) break block46;
                                            }
                                            ** GOTO lbl108
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        var9_8 = var0.d;
                                    }
                                    EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)20132, (long)(1974283933526852377L ^ var6_6));
                                }
                                try {
                                    ShaderManager = var15_14;
lbl108:
                                    // WatermarkWidget sources

                                    if (var6_6 > 0L) {
                                        if (ShaderManager != false) break block47;
                                        if (EnumHolder135 == 0) break block48;
                                    }
                                    ** GOTO lbl123
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                var10_9 = var0.R;
                            }
                            EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)15984, (long)(6199591594678285250L ^ var6_6));
                        }
                        try {
                            ShaderManager = var15_14;
lbl123:
                            // WatermarkWidget sources

                            if (var6_6 > 0L) {
                                if (ShaderManager != false) break block49;
                                if (EnumHolder135 == 0) break block50;
                            }
                            ** GOTO lbl139
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                        var11_10 = var0.A;
                    }
                    EnumHolder135 = var13_12 & ReflectionUtil39.b("c", (int)17523, (long)(536531223368403392L ^ var6_6));
                }
                try {
                    try {
                        ShaderManager = var15_14;
lbl139:
                        // WatermarkWidget sources

                        if (ShaderManager != false) break block51;
                        if (EnumHolder135 == 0) break block52;
                    }
                    catch (NumberFormatException v11) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = var0.V;
                }
                catch (NumberFormatException v12) {
                    throw new NumberFormatException();
                }
            }
            var12_11 = EnumHolder135;
        }
        try {
            v13 = var0.f(var1Fixall, var2_2, var3_3, var4_4, var5_5, var8_7, var9_8, var10_9, var11_10, var12_11);
            if (var6_6 > 0L && ReflectionInterop.a("A", (long)-4030224020195390085L, (long)var6_6) == null) {
                ReflectionInterop.a("A", (int)(++var15_14), (long)-4026230286959857415L, (long)var6_6);
            }
        }
        catch (NumberFormatException v14) {
            throw new NumberFormatException();
        }
        return v13;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x955D617B5C1L;
        int n10 = this.V;
        int n11 = this.A;
        float f10 = this.R;
        boolean bl2 = this.d;
        float f11 = this.t;
        float f12 = this.p;
        float f13 = this.i;
        float f14 = this.I;
        float f15 = this.z;
        float f16 = this.g;
        long cfr_ignored_0 = 0x17AADE297328D694L ^ l10;
        long cfr_ignoredFixall = 0x271D47423E720339L ^ l10;
        long cfr_ignored_2 = 0x203BF8CC25E985DEL ^ l10;
        long cfr_ignored_3 = 0x4E22001BF83A81B7L ^ l10;
        long cfr_ignored_4 = 0x6126A7A92D9EBFA9L ^ l10;
        long cfr_ignored_5 = 0x5904256CF9381B0AL ^ l10;
        long cfr_ignored_6 = 0x38EF3C8D226710D6L ^ l10;
        long cfr_ignored_7 = 0x6C4F443C1113A720L ^ l10;
        long cfr_ignored_8 = 0x5DADE2C483AE423EL ^ l10;
        long cfr_ignored_9 = 0x6CB5B48A383567E8L ^ l10;
        return "Particle3D(yaw=" + f16 + ", prevYaw=" + f15 + ", pitch=" + f14 + ", radius=" + f13 + ", alpha=" + f12 + ", prevAlpha=" + f11 + ", fadeIn=" + bl2 + ", spinSpeed=" + f10 + ", lifeTime=" + n11 + ", age=" + n10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x23085BF68507L;
        int n11 = Float.hashCode(this.g);
        long cfr_ignored_0 = 0x43B5C0FFA77B0FD6L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.z);
        long cfr_ignoredFixall = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.I);
        long cfr_ignored_2 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.i);
        long cfr_ignored_3 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.p);
        long cfr_ignored_4 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.t);
        long cfr_ignored_5 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.d);
        long cfr_ignored_6 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.R);
        int n12 = 114;
        long cfr_ignored_7 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.A);
        long cfr_ignored_8 = 0x3CA9F39659EF5509L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.V);
        try {
            n10 = n11;
            if (n12 == 0) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-2409479741887013580L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block71: {
            int n11;
            block69: {
                ReflectionUtil39 dp2;
                int n12;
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
                                                            block57: {
                                                                block58: {
                                                                    block55: {
                                                                        block56: {
                                                                            block53: {
                                                                                block54: {
                                                                                    Object object;
                                                                                    block51: {
                                                                                        block52: {
                                                                                            block49: {
                                                                                                block50: {
                                                                                                    long l10 = a ^ 0x78465BC7BE87L;
                                                                                                    n12 = 0;
                                                                                                    try {
                                                                                                        try {
                                                                                                            object = this;
                                                                                                            if (n12 != 0) break block49;
                                                                                                            if (object != other) break block50;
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
                                                                                                    if (n12 != 0) break block51;
                                                                                                    if (object instanceof ReflectionUtil39) break block52;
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
                                                                                    dp2 = (ReflectionUtil39)object;
                                                                                    try {
                                                                                        try {
                                                                                            n10 = Float.compare(this.g, dp2.g);
                                                                                            if (n12 != 0) break block53;
                                                                                            if (!n10) break block54;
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
                                                                                n10 = Float.compare(this.z, dp2.z);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (n12 != 0) break block55;
                                                                                    if (!n10) break block56;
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
                                                                        n10 = Float.compare(this.I, dp2.I);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (n12 != 0) break block57;
                                                                            if (!n10) break block58;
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
                                                                n10 = Float.compare(this.i, dp2.i);
                                                            }
                                                            try {
                                                                try {
                                                                    if (n12 != 0) break block59;
                                                                    if (!n10) break block60;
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
                                                        n10 = Float.compare(this.p, dp2.p);
                                                    }
                                                    try {
                                                        try {
                                                            if (n12 != 0) break block61;
                                                            if (!n10) break block62;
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
                                                n10 = Float.compare(this.t, dp2.t);
                                            }
                                            try {
                                                try {
                                                    if (n12 != 0) break block63;
                                                    if (!n10) break block64;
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
                                        n10 = this.d ? 1 : 0;
                                    }
                                    try {
                                        try {
                                            if (n12 != 0) break block65;
                                            if (n10 == dp2.d) break block66;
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
                                n10 = Float.compare(this.R, dp2.R);
                            }
                            try {
                                try {
                                    if (n12 != 0) break block67;
                                    if (!n10) break block68;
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
                        n10 = this.A;
                    }
                    try {
                        try {
                            n11 = dp2.A;
                            if (n12 != 0) break block69;
                            if (n10 == n11) break block70;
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
                    n10 = this.V;
                    if (n12 != 0) break block71;
                    n11 = dp2.V;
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
        return n10;
    }

    public static void t(int n10) {
        L = n10;
    }

    public static int n() {
        return L;
    }

    public static int K() {
        int n10 = ReflectionUtil39.n();
        try {
            if (n10 == 0) {
                return 114;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil39.a(numberFormatException);
        }
        return 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil39.a = KeyCombiner.a(7407509555095551507L, 2349680222401216285L, MethodHandles.lookup().lookupClass()).a(219263045388248L);
                        var20 = ReflectionUtil39.a ^ 48128459640297L;
                        ReflectionUtil39.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)-2984614160477999502L, (long)var20);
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
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "F\u00d5\u0006\u00df\u009d\u00ed\u00ec\u00dd.*\u0014\u00bd\u008a v\u00e4\u0003\u00b3\u00d5j\u0011\u00eb\u00d5\u00e1\u0018\u00db\u00a4* :\u00b8\u00cb\u00c1\u0084\u00a4\u0086R\u00d4\u0080(\u009b\u00fcc8Tw&D\u00ab \u0019 -K\u0085zt|-g\u00f8$N5F\u009e\u00a84\u00dd2\u00f5A]6\u00db\u00b1@\u0088\u00fe\u00e3k\u0014\u0018;\u00af\u00ceX\u001bU\u00c7\u00b1\u00e6\u00e6+.F|c\u00c0T\u00a1sR\u00d3\u00f2\u008cO\u0010\u00d9{\u00c2\u0018N\u00d5\t-\u009f[MoreKnockback\u000f9N\u00b3 \u00aa\u00a3l\u00ef\u0081j>xE\u00efwiL\u00c6\u0084L=\u00f8\u009262\u0004t\u0080\u008f;C\u0092\u00a8\u00b9\u00bc\u0091 \u00d7\u00f5`\u009a\u0093|\u00f5\u001c\u00f9{(BsA\u00fc\u0093$\u00a7\u00a7\u0095\u0095\r\u00e2\u0003\u0092w\u00b1\u0083\u00de\u00f8\u00bc\u00f1 \u00bd\u001a\u00ed'\u00beh\u00c9\u00dd\u00fa\u001c\u008f\u00ab\u00dd\u000f\u0097\u0017\u00a0\u00af+\u00d4\u0017f\u00cdd\u0086\u0096so\u00c7\u00d6\u00e7\u00e4";
                        var17_6 = "F\u00d5\u0006\u00df\u009d\u00ed\u00ec\u00dd.*\u0014\u00bd\u008a v\u00e4\u0003\u00b3\u00d5j\u0011\u00eb\u00d5\u00e1\u0018\u00db\u00a4* :\u00b8\u00cb\u00c1\u0084\u00a4\u0086R\u00d4\u0080(\u009b\u00fcc8Tw&D\u00ab \u0019 -K\u0085zt|-g\u00f8$N5F\u009e\u00a84\u00dd2\u00f5A]6\u00db\u00b1@\u0088\u00fe\u00e3k\u0014\u0018;\u00af\u00ceX\u001bU\u00c7\u00b1\u00e6\u00e6+.F|c\u00c0T\u00a1sR\u00d3\u00f2\u008cO\u0010\u00d9{\u00c2\u0018N\u00d5\t-\u009f[MoreKnockback\u000f9N\u00b3 \u00aa\u00a3l\u00ef\u0081j>xE\u00efwiL\u00c6\u0084L=\u00f8\u009262\u0004t\u0080\u008f;C\u0092\u00a8\u00b9\u00bc\u0091 \u00d7\u00f5`\u009a\u0093|\u00f5\u001c\u00f9{(BsA\u00fc\u0093$\u00a7\u00a7\u0095\u0095\r\u00e2\u0003\u0092w\u00b1\u0083\u00de\u00f8\u00bc\u00f1 \u00bd\u001a\u00ed'\u00beh\u00c9\u00dd\u00fa\u001c\u008f\u00ab\u00dd\u000f\u0097\u0017\u00a0\u00af+\u00d4\u0017f\u00cdd\u0086\u0096so\u00c7\u00d6\u00e7\u00e4".length();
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
                            var18_3[var16_4++] = ReflectionUtil39.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00df.\u0097\u00bc\u00e8\u00f5O\u00a3H\u00c3/P.\u00e6n#j\u008fC\u00c7~C?M\u00fa\u00f9\u00f9\u00ca\u00cf\u00dd\u00ae- \u009bo\u0087}z\u00f0\u0001\u0099\u00f7\u00b2\u0099\u00f4Y\u0080\b\u00c7\u00baw\u001cK\".22\u0012\"\u00c2p\u00a1\u00c5\u00eb\u008f";
                            var17_6 = "\u00df.\u0097\u00bc\u00e8\u00f5O\u00a3H\u00c3/P.\u00e6n#j\u008fC\u00c7~C?M\u00fa\u00f9\u00f9\u00ca\u00cf\u00dd\u00ae- \u009bo\u0087}z\u00f0\u0001\u0099\u00f7\u00b2\u0099\u00f4Y\u0080\b\u00c7\u00baw\u001cK\".22\u0012\"\u00c2p\u00a1\u00c5\u00eb\u008f".length();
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
                            var18_3[var16_4++] = ReflectionUtil39.a(var19_9).intern();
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
                ReflectionUtil39.b = var18_3;
                ReflectionUtil39.c = new String[10];
                ReflectionUtil39.j = new HashMap<K, V>(13);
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
                var6_12 = new long[17];
                var3_13 = 0;
                var4_14 = "x\u0081\u0083\u0004\u00f2F\u00b2`\u007f\u00ccn\u0096\u00bc\u00ea~\u008e\u001e\u00eab\u00cdN\u00a7O\u0096rk\u00da\u00fc\u008bHi\u00be\u0084]F\u00aaIH\u009aCD\u00d4\u000f\u00d3\u00c8\u000f\u00fb \u00ae\\WatermarkWidget\u00adL_\u0094\u00b29\u009c[\u0095L\u00eb\u0007\u00e5\u00caPz\"l\u0019\u00d7:\u009d\u00f0\u00e3'\u00ef\u00b6\u00fc\u0017P\u00c9h\u00fe\u0014\u00de\u0000\u0003\u0013\u008frR\u00b5P\u00e9\u001az\u00eb'S\u0096f\u0007\u00a2W\u0086\u00ff\u0012\u001e\u000b\b\u0012\u0098\u00ce|&\u00e66C|";
                var5_15 = "x\u0081\u0083\u0004\u00f2F\u00b2`\u007f\u00ccn\u0096\u00bc\u00ea~\u008e\u001e\u00eab\u00cdN\u00a7O\u0096rk\u00da\u00fc\u008bHi\u00be\u0084]F\u00aaIH\u009aCD\u00d4\u000f\u00d3\u00c8\u000f\u00fb \u00ae\\WatermarkWidget\u00adL_\u0094\u00b29\u009c[\u0095L\u00eb\u0007\u00e5\u00caPz\"l\u0019\u00d7:\u009d\u00f0\u00e3'\u00ef\u00b6\u00fc\u0017P\u00c9h\u00fe\u0014\u00de\u0000\u0003\u0013\u008frR\u00b5P\u00e9\u001az\u00eb'S\u0096f\u0007\u00a2W\u0086\u00ff\u0012\u001e\u000b\b\u0012\u0098\u00ce|&\u00e66C|".length();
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
                    var4_14 = "\u00a0\u0005~\u008d\u00e5$\u00de)\u00f0\u00ef\u0011\u0006\u00c3\u00f7\u00bcq";
                    var5_15 = "\u00a0\u0005~\u008d\u00e5$\u00de)\u00f0\u00ef\u0011\u0006\u00c3\u00f7\u00bcq".length();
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
        ReflectionUtil39.f = var6_12;
        ReflectionUtil39.h = new Integer[17];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x794B;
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
                throw new RuntimeException("su/catlean/ReflectionUtil39", exception);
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
            ReflectionUtil39.c[n11] = ReflectionUtil39.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil39.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil39" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x478;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/ReflectionUtil39", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil39.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil39.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil39" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil39.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil39.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

