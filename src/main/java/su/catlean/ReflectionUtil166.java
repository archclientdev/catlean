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

public final class ReflectionUtil166 {
    @NotNull
    private final Matrix3x2f W;
    private final float K;
    private final float U;
    private final float v;
    private final float P;
    private final float J;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil166(@NotNull Matrix3x2f m10, float x10, float y10, float w2, float h10, float a10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        this.W = m10;
        this.K = x10;
        this.U = y10;
        this.v = w2;
        this.P = h10;
        this.J = a10;
    }

    @NotNull
    public final Matrix3x2f K() {
        return this.W;
    }

    public final float v() {
        return this.K;
    }

    public final float B() {
        return this.U;
    }

    public final float r() {
        return this.v;
    }

    public final float J() {
        return this.P;
    }

    public final float W() {
        return this.J;
    }

    @NotNull
    public final Matrix3x2f c() {
        return this.W;
    }

    public final float F() {
        return this.K;
    }

    public final float n() {
        return this.U;
    }

    public final float X() {
        return this.v;
    }

    public final float T() {
        return this.P;
    }

    public final float a() {
        return this.J;
    }

    @NotNull
    public final ReflectionUtil166 i(@NotNull Matrix3x2f m10, float x10, float y10, float w2, float h10, float a10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        return new ReflectionUtil166(m10, x10, y10, w2, h10, a10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ReflectionUtil166 j(ReflectionUtil166 var0, Matrix3x2f var1Fixall, float var2_2, float var3_3, float var4_4, float var5_5, long var6_6, float var8_7, int var9_8, Object var10_9) {
        block22: {
            block23: {
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        block14: {
                                            block15: {
                                                var6_6 = ReflectionUtil166.a ^ var6_6;
                                                var11_10 = ReflectionInterop.a("A", (long)-7897280099148411273L, (long)var6_6);
                                                try {
                                                    EnumHolder135 = var9_8 & 1;
                                                    if (var11_10 != false) break block14;
                                                    if (EnumHolder135 == 0) break block15;
                                                }
                                                catch (NumberFormatException Proxy) {
                                                    throw new NumberFormatException();
                                                }
                                                var1Fixall = var0.W;
                                            }
                                            EnumHolder135 = var9_8 & WatermarkWidget;
                                        }
                                        try {
                                            ShaderManager = var11_10;
                                            if (var6_6 > 0L) {
                                                if (ShaderManager != false) break block16;
                                                if (EnumHolder135 == 0) break block17;
                                            }
                                            ** GOTO lbl33
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        var2_2 = var0.K;
                                    }
                                    EnumHolder135 = var9_8 & 4;
                                }
                                try {
                                    ShaderManager = var11_10;
lbl33:
                                    // WatermarkWidget sources

                                    if (var6_6 >= 0L) {
                                        if (ShaderManager != false) break block18;
                                        if (EnumHolder135 == 0) break block19;
                                    }
                                    ** GOTO lbl48
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var3_3 = var0.U;
                            }
                            EnumHolder135 = var9_8 & ReflectionUtil166.b("p", (int)24182, (long)(3351242119065104996L ^ var6_6));
                        }
                        try {
                            ShaderManager = var11_10;
lbl48:
                            // WatermarkWidget sources

                            if (var6_6 > 0L) {
                                if (ShaderManager != false) break block20;
                                if (EnumHolder135 == 0) break block21;
                            }
                            ** GOTO lbl63
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var4_4 = var0.v;
                    }
                    EnumHolder135 = var9_8 & ReflectionUtil166.b("p", (int)30563, (long)(3164142596496874358L ^ var6_6));
                }
                try {
                    ShaderManager = var11_10;
lbl63:
                    // WatermarkWidget sources

                    if (ShaderManager != false) break block22;
                    if (EnumHolder135 == 0) break block23;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var5_5 = var0.P;
            }
            EnumHolder135 = var9_8 & ReflectionUtil166.b("p", (int)28050, (long)(708278237540860294L ^ var6_6));
        }
        if (EnumHolder135 != 0) {
            var8_7 = var0.J;
        }
        return var0.i(var1Fixall, var2_2, var3_3, var4_4, var5_5, var8_7);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5B65E527574DL;
        float f10 = this.J;
        float f11 = this.P;
        float f12 = this.v;
        float f13 = this.U;
        float f14 = this.K;
        Matrix3x2f matrix3x2f = this.W;
        long cfr_ignored_0 = 0x64E951FDBE0F6896L ^ l10;
        long cfr_ignoredFixall = 0x2BD72F9488AE3E23L ^ l10;
        long cfr_ignored_2 = 0x292BC7B6F8885C3DL ^ l10;
        long cfr_ignored_3 = 0x2A1856D097B7FC64L ^ l10;
        long cfr_ignored_4 = 0x3322E335F4250216L ^ l10;
        long cfr_ignored_5 = 0x732A06366CE78DB2L ^ l10;
        return "DividerRenderState(m=" + matrix3x2f + ", x=" + f14 + ", y=" + f13 + ", w=" + f12 + ", h=" + f11 + ", a=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x367A6933A5BAL;
        int n10 = this.W.hashCode();
        long cfr_ignored_0 = 0x4D21D90728DA559BL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.K);
        long cfr_ignoredFixall = 0x3B1904B54F467572L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.U);
        long cfr_ignored_2 = 0x3B1904B54F467572L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.v);
        long cfr_ignored_3 = 0x3B1904B54F467572L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.P);
        long cfr_ignored_4 = 0x3B1904B54F467572L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.J);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block46: {
            block47: {
                int n11;
                block44: {
                    ReflectionUtil166 x52;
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
                                                                        long l10 = a ^ 0x4A718DE7FC3AL;
                                                                        n11 = 11;
                                                                        try {
                                                                            try {
                                                                                object = this;
                                                                                if (n11 == 0) break block32;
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
                                                                        if (n11 == 0) break block34;
                                                                        if (object instanceof ReflectionUtil166) break block35;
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
                                                        x52 = (ReflectionUtil166)object;
                                                        try {
                                                            try {
                                                                n10 = Intrinsics.areEqual(this.W, x52.W);
                                                                if (n11 == 0) break block36;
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
                                                    n10 = Float.compare(this.K, x52.K);
                                                }
                                                try {
                                                    try {
                                                        if (n11 == 0) break block38;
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
                                            n10 = Float.compare(this.U, x52.U);
                                        }
                                        try {
                                            try {
                                                if (n11 == 0) break block40;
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
                                    n10 = Float.compare(this.v, x52.v);
                                }
                                try {
                                    try {
                                        if (n11 == 0) break block42;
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
                            n10 = Float.compare(this.P, x52.P);
                        }
                        try {
                            try {
                                if (n11 == 0) break block44;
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
                    n10 = Float.compare(this.J, x52.J);
                }
                try {
                    try {
                        if (n11 == 0) break block46;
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
                        ReflectionUtil166.a = KeyCombiner.a(878485217131427224L, 5854744776725758334L, MethodHandles.lookup().lookupClass()).a(280237742555633L);
                        ReflectionUtil166.d = new HashMap<K, V>(13);
                        var11 = ReflectionUtil166.a ^ 129434975953993L;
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
                        var17_5 = "<\u0017\u00c5\u0001O|\t\u0080\u00c8n\u0012\u0088M\u00fd#\u00a6(zHc\u0084\u0015&\u0085\u00d2\u00be4\u00d7\n\u007f\u00d5\u00885\u0011\u00ca\u00e5=\u0085\u00e6\u0006|\u00c1F'\u00b4\u00beZJ\u00f3Ji\u00bd\u00c2\u0096E\u0011 \u0010\u00b8\"\u00adZ\u00f0\rtuf\u00f2\u0090A ]\u00d2\u00c0\u00101k\u0089\u00ac\u008d\u0004\u00caL\u00e5\u00d8\u00e1M9a\u0088\u0095";
                        var19_6 = "<\u0017\u00c5\u0001O|\t\u0080\u00c8n\u0012\u0088M\u00fd#\u00a6(zHc\u0084\u0015&\u0085\u00d2\u00be4\u00d7\n\u007f\u00d5\u00885\u0011\u00ca\u00e5=\u0085\u00e6\u0006|\u00c1F'\u00b4\u00beZJ\u00f3Ji\u00bd\u00c2\u0096E\u0011 \u0010\u00b8\"\u00adZ\u00f0\rtuf\u00f2\u0090A ]\u00d2\u00c0\u00101k\u0089\u00ac\u008d\u0004\u00caL\u00e5\u00d8\u00e1M9a\u0088\u0095".length();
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
                            var20_3[var18_4++] = ReflectionUtil166.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d7\u00ad@\u00f3s\u00db\u00d5\u00fa\u00dc/V\u0014q\u00db\u009e\u00a0\u0010CO\u00c2\u0004=@OBFSTR\u00fdz\u00ba\u00c6\u00e7\u00f8\u00c9\u00b8";
                            var19_6 = "\u00d7\u00ad@\u00f3s\u00db\u00d5\u00fa\u00dc/V\u0014q\u00db\u009e\u00a0\u0010CO\u00c2\u0004=@OBFSTR\u00fdz\u00ba\u00c6\u00e7\u00f8\u00c9\u00b8".length();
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
                            var20_3[var18_4++] = ReflectionUtil166.a(var21_9).intern();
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
                ReflectionUtil166.b = var20_3;
                ReflectionUtil166.c = new String[6];
                ReflectionUtil166.g = new HashMap<K, V>(13);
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
                var4_14 = "\u009d\u001d\u0013\u00c0[\u0094\u0004Tw\u00c8m\u00df|\u00cc\u00d1\u009eR\u00a8\u009c\u00bfL\u00fc\u00c8\u00f5";
                var5_15 = "\u009d\u001d\u0013\u00c0[\u0094\u0004Tw\u00c8m\u00df|\u00cc\u00d1\u009eR\u00a8\u009c\u00bfL\u00fc\u00c8\u00f5".length();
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
                    var4_14 = "\u0007\u008e\u000b\u00b3\u00c6\u001bq!1\u00a5l\u0004\u00d3\u0095\u00de]";
                    var5_15 = "\u0007\u008e\u000b\u00b3\u00c6\u001bq!1\u00a5l\u0004\u00d3\u0095\u00de]".length();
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
        ReflectionUtil166.e = var6_12;
        ReflectionUtil166.f = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1AA;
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
                throw new RuntimeException("su/catlean/ReflectionUtil166", exception);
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
            ReflectionUtil166.c[n11] = ReflectionUtil166.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil166.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil166" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3FEE;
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
                throw new RuntimeException("su/catlean/ReflectionUtil166", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil166.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil166.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil166" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil166.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil166.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

