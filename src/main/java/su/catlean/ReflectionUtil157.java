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
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil157 {
    @NotNull
    private final Matrix3x2f h;
    private final float d;
    private final float o;
    private final float O;
    private final float M;
    private final float l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    public ReflectionUtil157(@NotNull Matrix3x2f m10, float x10, float y10, float w2, float h10, float a10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        this.h = m10;
        this.d = x10;
        this.o = y10;
        this.O = w2;
        this.M = h10;
        this.l = a10;
    }

    @NotNull
    public final Matrix3x2f v() {
        return this.h;
    }

    public final float u() {
        return this.d;
    }

    public final float z() {
        return this.o;
    }

    public final float J() {
        return this.O;
    }

    public final float c() {
        return this.M;
    }

    public final float j() {
        return this.l;
    }

    @NotNull
    public final Matrix3x2f I() {
        return this.h;
    }

    public final float a() {
        return this.d;
    }

    public final float i() {
        return this.o;
    }

    public final float q() {
        return this.O;
    }

    public final float F() {
        return this.M;
    }

    public final float N() {
        return this.l;
    }

    @NotNull
    public final ReflectionUtil157 h(@NotNull Matrix3x2f m10, float x10, float y10, float w2, float h10, float a10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        return new ReflectionUtil157(m10, x10, y10, w2, h10, a10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ ReflectionUtil157 o(ReflectionUtil157 var0, Matrix3x2f var1Fixall, float var2_2, float var3_3, float var4_4, long var5_5, float var7_6, float var8_7, int var9_8, Object var10_9) {
        block28: {
            block26: {
                block27: {
                    block24: {
                        block25: {
                            block22: {
                                block23: {
                                    block20: {
                                        block21: {
                                            block18: {
                                                block19: {
                                                    var5_5 = ReflectionUtil157.a ^ var5_5;
                                                    var11_10 = ReflectionInterop.a("A", (long)-2797756139497927737L, (long)var5_5);
                                                    try {
                                                        EnumHolder135 = var9_8 & 1;
                                                        if (var11_10 != null) break block18;
                                                        if (EnumHolder135 == 0) break block19;
                                                    }
                                                    catch (NumberFormatException Proxy) {
                                                        throw new NumberFormatException();
                                                    }
                                                    var1Fixall = var0.h;
                                                }
                                                EnumHolder135 = var9_8 & WatermarkWidget;
                                            }
                                            try {
                                                ShaderManager = var11_10;
                                                if (var5_5 >= 0L) {
                                                    if (ShaderManager != null) break block20;
                                                    if (EnumHolder135 == 0) break block21;
                                                }
                                                ** GOTO lbl33
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                            var2_2 = var0.d;
                                        }
                                        EnumHolder135 = var9_8 & 4;
                                    }
                                    try {
                                        ShaderManager = var11_10;
lbl33:
                                        // WatermarkWidget sources

                                        if (var5_5 > 0L) {
                                            if (ShaderManager != null) break block22;
                                            if (EnumHolder135 == 0) break block23;
                                        }
                                        ** GOTO lbl48
                                    }
                                    catch (NumberFormatException ReflectionUtil156) {
                                        throw new NumberFormatException();
                                    }
                                    var3_3 = var0.o;
                                }
                                EnumHolder135 = var9_8 & ReflectionUtil157.b("l", (int)18346, (long)(1234640247477086670L ^ var5_5));
                            }
                            try {
                                ShaderManager = var11_10;
lbl48:
                                // WatermarkWidget sources

                                if (var5_5 > 0L) {
                                    if (ShaderManager != null) break block24;
                                    if (EnumHolder135 == 0) break block25;
                                }
                                ** GOTO lbl63
                            }
                            catch (NumberFormatException EnumHolder136) {
                                throw new NumberFormatException();
                            }
                            var4_4 = var0.O;
                        }
                        EnumHolder135 = var9_8 & ReflectionUtil157.b("l", (int)28509, (long)(716632220486271290L ^ var5_5));
                    }
                    try {
                        ShaderManager = var11_10;
lbl63:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block26;
                        if (EnumHolder135 == 0) break block27;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    var7_6 = var0.M;
                }
                EnumHolder135 = var9_8 & ReflectionUtil157.b("l", (int)12630, (long)(1965477867058356016L ^ var5_5));
            }
            if (EnumHolder135 != 0) {
                var8_7 = var0.l;
            }
            try {
                ReflectionUtil157 = var0.h(var1Fixall, var2_2, var3_3, var4_4, var7_6, var8_7);
                RenderUtil08 = ReflectionInterop.a("A", (long)-2756298144470803243L, (long)var5_5);
                if (var5_5 > 0L) {
                    if (RenderUtil08 != null) break block28;
                    RenderUtil08 = new int[3];
                }
                ReflectionInterop.a("A", (Object)RenderUtil08, (long)-2801538145346510496L, (long)var5_5);
            }
            catch (NumberFormatException ItemUtil10) {
                throw new NumberFormatException();
            }
        }
        return ReflectionUtil157;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x75A5EFDA37CFL;
        float f10 = this.l;
        float f11 = this.M;
        float f12 = this.O;
        float f13 = this.o;
        float f14 = this.d;
        Matrix3x2f matrix3x2f = this.h;
        long cfr_ignored_0 = 0x21BE15DA337D6D0EL ^ l10;
        long cfr_ignoredFixall = 0x2A9010985CDA4797L ^ l10;
        long cfr_ignored_2 = 0x274764418B7ACF86L ^ l10;
        long cfr_ignored_3 = 0x4E6FF88B9E94C10BL ^ l10;
        long cfr_ignored_4 = 0x76EA39F9AC56BF0AL ^ l10;
        long cfr_ignored_5 = 0x3BED2D2A0ACC54FBL ^ l10;
        return "PlateRenderState(m=" + matrix3x2f + ", x=" + f14 + ", y=" + f13 + ", w=" + f12 + ", h=" + f11 + ", a=" + f10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x7FF199FD73F6L;
        int n11 = this.h.hashCode();
        long cfr_ignored_0 = 0x21CD3887C4A4298DL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.d);
        long cfr_ignoredFixall = 0x473776AD78E4B6FAL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.o);
        CallSite callSite = ReflectionInterop.a("A", (long)2781822467444847728L, (long)l10);
        long cfr_ignored_2 = 0x473776AD78E4B6FAL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.O);
        long cfr_ignored_3 = 0x473776AD78E4B6FAL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.M);
        long cfr_ignored_4 = 0x473776AD78E4B6FAL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.l);
        try {
            n10 = n11;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)2806729212942476616L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block46: {
            block47: {
                CallSite callSite;
                block44: {
                    ReflectionUtil157 v72;
                    block45: {
                        block42: {
                            block43: {
                                block40: {
                                    block41: {
                                        block38: {
                                            block39: {
                                                block36: {
                                                    block37: {
                                                        Object object;
                                                        block34: {
                                                            block35: {
                                                                block32: {
                                                                    block33: {
                                                                        long l10 = a ^ 0x12B512C19EB7L;
                                                                        callSite = ReflectionInterop.a("A", (long)-3757574875456415439L, (long)l10);
                                                                        try {
                                                                            try {
                                                                                object = this;
                                                                                if (callSite != null) break block32;
                                                                                if (object != other) break block33;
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
                                                                        if (callSite != null) break block34;
                                                                        if (object instanceof ReflectionUtil157) break block35;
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
                                                        v72 = (ReflectionUtil157)object;
                                                        try {
                                                            try {
                                                                n10 = Intrinsics.areEqual(this.h, v72.h);
                                                                if (callSite != null) break block36;
                                                                if (n10 != 0) break block37;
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
                                                    n10 = Float.compare(this.d, v72.d);
                                                }
                                                try {
                                                    try {
                                                        if (callSite != null) break block38;
                                                        if (n10 == 0) break block39;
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
                                            n10 = Float.compare(this.o, v72.o);
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block40;
                                                if (n10 == 0) break block41;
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
                                    n10 = Float.compare(this.O, v72.O);
                                }
                                try {
                                    try {
                                        if (callSite != null) break block42;
                                        if (n10 == 0) break block43;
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
                            n10 = Float.compare(this.M, v72.M);
                        }
                        try {
                            try {
                                if (callSite != null) break block44;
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
                    n10 = Float.compare(this.l, v72.l);
                }
                try {
                    try {
                        if (callSite != null) break block46;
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
                        ReflectionUtil157.a = KeyCombiner.a(6403790249378450880L, 3977210182538835034L, MethodHandles.lookup().lookupClass()).a(271644532495144L);
                        ReflectionUtil157.e = new HashMap<K, V>(13);
                        var11 = ReflectionUtil157.a ^ 101330646579555L;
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
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "k@4_K\u00a3\u0013\u00b4&\u00f4\u001b\u0081\u00aaV\u00b9\u0099(\u00a0\u00ebU\u00ae\u0014\u00ad\u00bf\u00c0\u00c0\u00f1y\u00ee\u009d\u0099%a\u008apo\u009a\u00a8P\u00eal}\u0017_\u0019\u00bc\u0006/\u00db\u0019o\u009a\u00b3S\u0083~p\u0010\u00b3\u009aA\u0093q2x\u00975h\u00bf\u0095\u00b6\u00b7\u00ccU\u0010\u00d9\u00c0\u00fc\u00a2\u001e\u00dfv\u0014\u00c6\u00ae\u0088Zb0\u0017\u00a9";
                        var19_6 = "k@4_K\u00a3\u0013\u00b4&\u00f4\u001b\u0081\u00aaV\u00b9\u0099(\u00a0\u00ebU\u00ae\u0014\u00ad\u00bf\u00c0\u00c0\u00f1y\u00ee\u009d\u0099%a\u008apo\u009a\u00a8P\u00eal}\u0017_\u0019\u00bc\u0006/\u00db\u0019o\u009a\u00b3S\u0083~p\u0010\u00b3\u009aA\u0093q2x\u00975h\u00bf\u0095\u00b6\u00b7\u00ccU\u0010\u00d9\u00c0\u00fc\u00a2\u001e\u00dfv\u0014\u00c6\u00ae\u0088Zb0\u0017\u00a9".length();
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
                            var20_3[var18_4++] = ReflectionUtil157.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "+\u00d5\u00eb\u00f2\u00f9y\u0094P\u0006\u00cb\u0092\u001bA\u00c2\u00bd\u00bd\u0010\u00c2\u0007qm\u00c2\u009f\u00d1\u00f2`\u0096\u007f\u0004\u00f3\u0015\u00b4\u0080";
                            var19_6 = "+\u00d5\u00eb\u00f2\u00f9y\u0094P\u0006\u00cb\u0092\u001bA\u00c2\u00bd\u00bd\u0010\u00c2\u0007qm\u00c2\u009f\u00d1\u00f2`\u0096\u007f\u0004\u00f3\u0015\u00b4\u0080".length();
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
                            var20_3[var18_4++] = ReflectionUtil157.a(var21_9).intern();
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
                ReflectionUtil157.b = var20_3;
                ReflectionUtil157.c = new String[6];
                ReflectionUtil157.i = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00f7U\u00f1K\u00b7\u00f5\n\u00c5\u00e0\u00e0\u00f8S\u00f3\u0096\u00a1\u0012\u0086T\u00f7\u00aa,M\u0007\u0017";
                var5_15 = "\u00f7U\u00f1K\u00b7\u00f5\n\u00c5\u00e0\u00e0\u00f8S\u00f3\u0096\u00a1\u0012\u0086T\u00f7\u00aa,M\u0007\u0017".length();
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
                    var4_14 = "!\u00f4\u001a\u00baHF\u00b6\u0016\u00b2)Ug9\u0091\u00a0G";
                    var5_15 = "!\u00f4\u001a\u00baHF\u00b6\u0016\u00b2)Ug9\u0091\u00a0G".length();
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
        ReflectionUtil157.f = var6_12;
        ReflectionUtil157.g = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C89;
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
                throw new RuntimeException("su/catlean/ReflectionUtil157", exception);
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
            ReflectionUtil157.c[n11] = ReflectionUtil157.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil157.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil157" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x360D;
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
                throw new RuntimeException("su/catlean/ReflectionUtil157", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil157.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil157.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil157" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil157.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil157.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

