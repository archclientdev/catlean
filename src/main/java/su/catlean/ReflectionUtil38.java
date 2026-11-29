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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.Icon;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil38 {
    @NotNull
    private final Icon A;
    @NotNull
    private final Matrix3x2f E;
    private final float J;
    private final float t;
    private final float s;
    private final float C;
    private final float i;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil38(@NotNull Icon image, @NotNull Matrix3x2f m10, float x10, float y10, float w2, float h10, float a10, long a11) {
        a11 = a ^ a11;
        Intrinsics.checkNotNullParameter(image, (String)((Object)ReflectionUtil38.a("e", (int)7518, (long)(0x5389015921DD5B65L ^ a11))));
        Intrinsics.checkNotNullParameter(m10, "m");
        this.A = image;
        this.E = m10;
        this.J = x10;
        this.t = y10;
        this.s = w2;
        this.C = h10;
        this.i = a10;
    }

    @NotNull
    public final Icon V() {
        return this.A;
    }

    @NotNull
    public final Matrix3x2f a() {
        return this.E;
    }

    public final float N() {
        return this.J;
    }

    public final float d() {
        return this.t;
    }

    public final float H() {
        return this.s;
    }

    public final float c() {
        return this.C;
    }

    public final float s() {
        return this.i;
    }

    @NotNull
    public final Icon Y() {
        return this.A;
    }

    @NotNull
    public final Matrix3x2f O() {
        return this.E;
    }

    public final float W() {
        return this.J;
    }

    public final float L() {
        return this.t;
    }

    public final float K() {
        return this.s;
    }

    public final float C() {
        return this.C;
    }

    public final float f() {
        return this.i;
    }

    @NotNull
    public final ReflectionUtil38 R(@NotNull Icon image, @NotNull Matrix3x2f m10, float x10, float y10, long a10, float w2, float h10, float a11) {
        long l10 = (a10 = a ^ a10) ^ 0x7613046CF208L;
        Intrinsics.checkNotNullParameter(image, (String)((Object)ReflectionUtil38.a("e", (int)19080, (long)(0x40A413B74EAAEEADL ^ a10))));
        Intrinsics.checkNotNullParameter(m10, "m");
        return new ReflectionUtil38(image, m10, x10, y10, w2, h10, a11, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ReflectionUtil38 m(ReflectionUtil38 var0, Icon var1Fixall, Matrix3x2f var2_2, float var3_3, float var4_4, float var5_5, float var6_6, float var7_7, int var8_8, long var9_9, Object var11_10) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                block21: {
                                    block22: {
                                        block19: {
                                            block20: {
                                                block17: {
                                                    block18: {
                                                        var12_11 = (var9_9 = ReflectionUtil38.a ^ var9_9) ^ 94902716343326L;
                                                        var14_12 = ReflectionInterop.a("A", (long)-4006485381652502269L, (long)var9_9);
                                                        try {
                                                            EnumHolder135 = var8_8 & 1;
                                                            if (var14_12 == false) break block17;
                                                            if (EnumHolder135 == 0) break block18;
                                                        }
                                                        catch (NumberFormatException Proxy) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var1Fixall = var0.A;
                                                    }
                                                    EnumHolder135 = var8_8 & WatermarkWidget;
                                                }
                                                try {
                                                    ShaderManager = var14_12;
                                                    if (var9_9 > 0L) {
                                                        if (ShaderManager == false) break block19;
                                                        if (EnumHolder135 == 0) break block20;
                                                    }
                                                    ** GOTO lbl34
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new NumberFormatException();
                                                }
                                                var2_2 = var0.E;
                                            }
                                            EnumHolder135 = var8_8 & 4;
                                        }
                                        try {
                                            ShaderManager = var14_12;
lbl34:
                                            // WatermarkWidget sources

                                            if (var9_9 > 0L) {
                                                if (ShaderManager == false) break block21;
                                                if (EnumHolder135 == 0) break block22;
                                            }
                                            ** GOTO lbl49
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        var3_3 = var0.J;
                                    }
                                    EnumHolder135 = var8_8 & ReflectionUtil38.b("t", (int)28504, (long)(1819381265796198774L ^ var9_9));
                                }
                                try {
                                    ShaderManager = var14_12;
lbl49:
                                    // WatermarkWidget sources

                                    if (var9_9 > 0L) {
                                        if (ShaderManager == false) break block23;
                                        if (EnumHolder135 == 0) break block24;
                                    }
                                    ** GOTO lbl64
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                var4_4 = var0.t;
                            }
                            EnumHolder135 = var8_8 & ReflectionUtil38.b("t", (int)32007, (long)(4317473046580781871L ^ var9_9));
                        }
                        try {
                            ShaderManager = var14_12;
lbl64:
                            // WatermarkWidget sources

                            if (var9_9 >= 0L) {
                                if (ShaderManager == false) break block25;
                                if (EnumHolder135 == 0) break block26;
                            }
                            ** GOTO lbl79
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                        var5_5 = var0.s;
                    }
                    EnumHolder135 = var8_8 & ReflectionUtil38.b("t", (int)25807, (long)(3983428238224063203L ^ var9_9));
                }
                try {
                    ShaderManager = var14_12;
lbl79:
                    // WatermarkWidget sources

                    if (ShaderManager == false) break block27;
                    if (EnumHolder135 == 0) break block28;
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
                var6_6 = var0.C;
            }
            EnumHolder135 = var8_8 & ReflectionUtil38.b("t", (int)23422, (long)(8353272775041008979L ^ var9_9));
        }
        if (EnumHolder135 != 0) {
            var7_7 = var0.i;
        }
        return var0.R(var1Fixall, var2_2, var3_3, var4_4, var12_11, var5_5, var6_6, var7_7);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4230C51D8B3AL;
        float f10 = this.i;
        float f11 = this.C;
        float f12 = this.s;
        float f13 = this.t;
        float f14 = this.J;
        Matrix3x2f matrix3x2f = this.E;
        Icon fs2 = this.A;
        long cfr_ignored_0 = 0x6F283B3A3CDB536CL ^ l10;
        long cfr_ignoredFixall = 0x42E13C7A849E0985L ^ l10;
        long cfr_ignored_2 = 0x4F629A4C8BC5BD50L ^ l10;
        long cfr_ignored_3 = 0x358C6E0196A9E561L ^ l10;
        long cfr_ignored_4 = 0x502F210272DEACCCL ^ l10;
        long cfr_ignored_5 = 0xDDB7B61C75311A4L ^ l10;
        long cfr_ignored_6 = 0x1F969E5684240F99L ^ l10;
        return "IconRenderState(image=" + fs2 + ", m=" + matrix3x2f + ", x=" + f14 + ", y=" + f13 + ", w=" + f12 + ", h=" + f11 + ", a=" + f10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x192B7352B16L;
        int n11 = this.A.hashCode();
        long cfr_ignored_0 = 0x53E30AB75E0E8C2AL ^ l10;
        n11 = n11 * 31 + this.E.hashCode();
        long cfr_ignoredFixall = 0x58CB4549DCC84068L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.J);
        int n12 = 0;
        long cfr_ignored_2 = 0x58CB4549DCC84068L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.t);
        long cfr_ignored_3 = 0x58CB4549DCC84068L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.s);
        long cfr_ignored_4 = 0x58CB4549DCC84068L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.C);
        long cfr_ignored_5 = 0x58CB4549DCC84068L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.i);
        try {
            n10 = n11;
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (int)(++n12), (long)-5033429472425028861L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block52: {
            block53: {
                int n11;
                block50: {
                    ReflectionUtil38 dm2;
                    block51: {
                        block48: {
                            block49: {
                                block46: {
                                    block47: {
                                        block44: {
                                            block45: {
                                                block42: {
                                                    block43: {
                                                        block40: {
                                                            block41: {
                                                                Object object;
                                                                block38: {
                                                                    block39: {
                                                                        block36: {
                                                                            block37: {
                                                                                long l10 = a ^ 0x1D5312CD204L;
                                                                                n11 = 0;
                                                                                try {
                                                                                    try {
                                                                                        object = this;
                                                                                        if (n11 != 0) break block36;
                                                                                        if (object != other) break block37;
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
                                                                                if (n11 != 0) break block38;
                                                                                if (object instanceof ReflectionUtil38) break block39;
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
                                                                dm2 = (ReflectionUtil38)object;
                                                                try {
                                                                    try {
                                                                        n10 = Intrinsics.areEqual(this.A, dm2.A);
                                                                        if (n11 != 0) break block40;
                                                                        if (n10 != 0) break block41;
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
                                                            n10 = Intrinsics.areEqual(this.E, dm2.E);
                                                        }
                                                        try {
                                                            try {
                                                                if (n11 != 0) break block42;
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
                                                    n10 = Float.compare(this.J, dm2.J);
                                                }
                                                try {
                                                    try {
                                                        if (n11 != 0) break block44;
                                                        if (n10 == 0) break block45;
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
                                            n10 = Float.compare(this.t, dm2.t);
                                        }
                                        try {
                                            try {
                                                if (n11 != 0) break block46;
                                                if (n10 == 0) break block47;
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
                                    n10 = Float.compare(this.s, dm2.s);
                                }
                                try {
                                    try {
                                        if (n11 != 0) break block48;
                                        if (n10 == 0) break block49;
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
                            n10 = Float.compare(this.C, dm2.C);
                        }
                        try {
                            try {
                                if (n11 != 0) break block50;
                                if (n10 == 0) break block51;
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
                    n10 = Float.compare(this.i, dm2.i);
                }
                try {
                    try {
                        if (n11 != 0) break block52;
                        if (n10 == 0) break block53;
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
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil38.a = KeyCombiner.a(5707914208586092757L, 183635294860887398L, MethodHandles.lookup().lookupClass()).a(216421794668962L);
                        ReflectionUtil38.d = new HashMap<K, V>(13);
                        var11 = ReflectionUtil38.a ^ 20583486114043L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[9];
                        var18_4 = 0;
                        var17_5 = "@\u00f4/XX\u0019\u001fZg\u00f3\u00e9\u00bd\u000e\u000fF\u00a5\u0010\u00c0\u00a9\u009b\u00ee\u009bOW1\u00f9\u0095$.\u00a3\u00ac\u00bfr\u0010\u00f4pX|b\u0003s\u0019ct\u00bd\"\u00af\u00ebz\u00d50\\k\u0017\u00f7\u00ba5\u0087\u00a5\u00b6\u00abK1\u00ce.#\u0002\u00a7\u0014\u00f9>\u00e4\u00b7v\u009f<F\u0093\u0095\u00f5\u00be|^F\u00c5\u0096|\u00e2$8\u00c3tg\u0085\u00d8:n\u0080\u0017\u0010F\u00f3\u00b9\u00fe[\u00cf3~\u00df\u0002w9\u0001\u00bf\u00b1\u00cf\u0010\u00a8C\u00d3\u0099I\u00d7\u009eU\u00ce\u00d6]l\u00ad?\u0091\u008e\u0010\u00be}\u001b\u00a7'T\u00bd{<}\u00b5\u00ee\u00d1\u00944\u0012";
                        var19_6 = "@\u00f4/XX\u0019\u001fZg\u00f3\u00e9\u00bd\u000e\u000fF\u00a5\u0010\u00c0\u00a9\u009b\u00ee\u009bOW1\u00f9\u0095$.\u00a3\u00ac\u00bfr\u0010\u00f4pX|b\u0003s\u0019ct\u00bd\"\u00af\u00ebz\u00d50\\k\u0017\u00f7\u00ba5\u0087\u00a5\u00b6\u00abK1\u00ce.#\u0002\u00a7\u0014\u00f9>\u00e4\u00b7v\u009f<F\u0093\u0095\u00f5\u00be|^F\u00c5\u0096|\u00e2$8\u00c3tg\u0085\u00d8:n\u0080\u0017\u0010F\u00f3\u00b9\u00fe[\u00cf3~\u00df\u0002w9\u0001\u00bf\u00b1\u00cf\u0010\u00a8C\u00d3\u0099I\u00d7\u009eU\u00ce\u00d6]l\u00ad?\u0091\u008e\u0010\u00be}\u001b\u00a7'T\u00bd{<}\u00b5\u00ee\u00d1\u00944\u0012".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil38.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "?\u00926\u007f\u00faw=\u00ca\u0013Wj\u00f2\u000f\u00c9\u00ac\u0097\u0010\u0013\u000eJ\u00e9\u00bf\u0080\u00d9\u00de\u00cd\"AiDataCollector\u00a5df\f";
                            var19_6 = "?\u00926\u007f\u00faw=\u00ca\u0013Wj\u00f2\u000f\u00c9\u00ac\u0097\u0010\u0013\u000eJ\u00e9\u00bf\u0080\u00d9\u00de\u00cd\"AiDataCollector\u00a5df\f".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil38.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ReflectionUtil38.b = var20_3;
                ReflectionUtil38.c = new String[9];
                ReflectionUtil38.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "8\u00c0\"\u0087j\u00d0\u00d2\u00b8w\u00f1\u001fZ\u00ad=7*)\u0005\u00b8\u000e\u00d8\u0001?}\u00a7\u00d6\u00e8\u00dd\f\u0002\u008e\u0018";
                var5_15 = "8\u00c0\"\u0087j\u00d0\u00d2\u00b8w\u00f1\u001fZ\u00ad=7*)\u0005\u00b8\u000e\u00d8\u0001?}\u00a7\u00d6\u00e8\u00dd\f\u0002\u008e\u0018".length();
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
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00ce&:|(\u00a4w\u00b47A55\u00bb\u00a2\u00ce\u0017";
                    var5_15 = "\u00ce&:|(\u00a4w\u00b47A55\u00bb\u00a2\u00ce\u0017".length();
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
lbl91:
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil38.e = var6_12;
        ReflectionUtil38.f = new Integer[6];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x592D;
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
                throw new RuntimeException("su/catlean/ReflectionUtil38", exception);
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
            ReflectionUtil38.c[n11] = ReflectionUtil38.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil38.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil38" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5728;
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
                throw new RuntimeException("su/catlean/ReflectionUtil38", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil38.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil38.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil38" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil38.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil38.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

