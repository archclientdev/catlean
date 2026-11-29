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

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class UniformData
implements DynamicUniformStorage.Uploadable {
    private final float O;
    @NotNull
    private final Color A;
    @NotNull
    private final Color z;
    private final int p;
    private final int a;
    private final float h;
    private final float j;
    private final int S;
    private final float Y;
    @NotNull
    private final Vec2f D;
    private final float Q;
    private final float P;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    public UniformData(float time, long a10, @NotNull Color color, @NotNull Color color2, int colorMode, int glowQuality, float glowRadius, float glowAlphaMult, int glowThinOutline, float fillAlphaMult, @NotNull Vec2f uHalfTexelSize, float uSaturation, float uBrightness) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)UniformData.a("t", (int)21398, (long)(0x345238D25CB0879L ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)UniformData.a("t", (int)25188, (long)(0x2CFB75D5B65B3988L ^ a10))));
        Intrinsics.checkNotNullParameter(uHalfTexelSize, (String)((Object)UniformData.a("t", (int)21736, (long)(0xBF48FB7C020F06L ^ a10))));
        this.O = time;
        this.A = color;
        this.z = color2;
        this.p = colorMode;
        this.a = glowQuality;
        this.h = glowRadius;
        this.j = glowAlphaMult;
        this.S = glowThinOutline;
        this.Y = fillAlphaMult;
        this.D = uHalfTexelSize;
        this.Q = uSaturation;
        this.P = uBrightness;
    }

    public final float Y() {
        return this.O;
    }

    @NotNull
    public final Color w() {
        return this.A;
    }

    @NotNull
    public final Color t() {
        return this.z;
    }

    public final int m() {
        return this.p;
    }

    public final int s() {
        return this.a;
    }

    public final float N() {
        return this.h;
    }

    public final float p() {
        return this.j;
    }

    public final int k() {
        return this.S;
    }

    public final float c() {
        return this.Y;
    }

    @NotNull
    public final Vec2f f() {
        return this.D;
    }

    public final float v() {
        return this.Q;
    }

    public final float P() {
        return this.P;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = b ^ 0x564773F2A93AL;
        long l12 = l11 ^ 0x773BF92CD6EBL;
        long l13 = l11 ^ 0x409F274AA6BL;
        long l14 = l11 ^ 0xEB6F5545C40L;
        long l15 = l11 ^ 0x406A239C6F9L;
        long cfr_ignored_0 = 0x45A9760D12E980CBL ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putFloat(this.O).putVec4(RenderUtil.E.H(this.A, l14), RenderUtil.E.L(l15, this.A), RenderUtil.E.M(l12, this.A), RenderUtil.E.D(l13, this.A)).putVec4(RenderUtil.E.H(this.z, l14), RenderUtil.E.L(l15, this.z), RenderUtil.E.M(l12, this.z), RenderUtil.E.D(l13, this.z)).putInt(this.p).putInt(this.a).putFloat(this.h).putFloat(this.j).putInt(this.S).putFloat(this.Y).putVec2(this.D.x, this.D.y).putFloat(this.Q).putFloat(this.P);
    }

    public final float X() {
        return this.O;
    }

    @NotNull
    public final Color R() {
        return this.A;
    }

    @NotNull
    public final Color q() {
        return this.z;
    }

    public final int z() {
        return this.p;
    }

    public final int o() {
        return this.a;
    }

    public final float e() {
        return this.h;
    }

    public final float y() {
        return this.j;
    }

    public final int h() {
        return this.S;
    }

    public final float r() {
        return this.Y;
    }

    @NotNull
    public final Vec2f O() {
        return this.D;
    }

    public final float E() {
        return this.Q;
    }

    public final float T() {
        return this.P;
    }

    @NotNull
    public final UniformData J(float time, int a10, @NotNull Color color, short a11, @NotNull Color color2, int colorMode, int glowQuality, float glowRadius, float glowAlphaMult, int glowThinOutline, float fillAlphaMult, @NotNull Vec2f uHalfTexelSize, float uSaturation, float uBrightness, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x317CF3747CC8L;
        Intrinsics.checkNotNullParameter(color, (String)((Object)UniformData.a("t", (int)28178, (long)(0x6CA5AC57169CCC59L ^ l10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)UniformData.a("t", (int)28891, (long)(0x1600F42D01FFD29DL ^ l10))));
        Intrinsics.checkNotNullParameter(uHalfTexelSize, (String)((Object)UniformData.a("t", (int)27844, (long)(0x44F2B7DA0394E83L ^ l10))));
        return new UniformData(time, l11, color, color2, colorMode, glowQuality, glowRadius, glowAlphaMult, glowThinOutline, fillAlphaMult, uHalfTexelSize, uSaturation, uBrightness);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static UniformData y(UniformData var0, float var1Fixall, Color var2_2, Color var3_3, int var4_4, int var5_5, float var6_6, float var7_7, int var8_8, float var9_9, Vec2f var10_10, long var11_11, float var13_12, int var14_13, float var15_14, int var16_15, Object var17_16) {
        block52: {
            block53: {
                block50: {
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
                                                                block38: {
                                                                    block39: {
                                                                        block36: {
                                                                            block37: {
                                                                                block34: {
                                                                                    block35: {
                                                                                        block32: {
                                                                                            block33: {
                                                                                                var18_17 = (var11_11 << 32 | (long)var14_13 << 32 >>> 32) ^ UniformData.b;
                                                                                                EnumHolder135 = var18_17 ^ 38038039818119L;
                                                                                                var20_18 = (int)(EnumHolder135 >>> 32);
                                                                                                var21_19 = (int)(EnumHolder135 << 32 >>> 48);
                                                                                                var22_20 = (int)(EnumHolder135 << 48 >>> 48);
                                                                                                var23_21 = ReflectionInterop.a("A", (long)9033594357947241319L, (long)var18_17);
                                                                                                try {
                                                                                                    Proxy = var16_15 & 1;
                                                                                                    if (var23_21 == null) break block32;
                                                                                                    if (Proxy == 0) break block33;
                                                                                                }
                                                                                                catch (NumberFormatException ShaderManager) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                var1Fixall = var0.O;
                                                                                            }
                                                                                            Proxy = var16_15 & WatermarkWidget;
                                                                                        }
                                                                                        try {
                                                                                            Internal36 = var23_21;
                                                                                            if (var11_11 > 0L) {
                                                                                                if (Internal36 == null) break block34;
                                                                                                if (Proxy == 0) break block35;
                                                                                            }
                                                                                            ** GOTO lbl39
                                                                                        }
                                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var2_2 = var0.A;
                                                                                    }
                                                                                    Proxy = var16_15 & 4;
                                                                                }
                                                                                try {
                                                                                    Internal36 = var23_21;
lbl39:
                                                                                    // WatermarkWidget sources

                                                                                    if (var11_11 > 0L) {
                                                                                        if (Internal36 == null) break block36;
                                                                                        if (Proxy == 0) break block37;
                                                                                    }
                                                                                    ** GOTO lbl54
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                var3_3 = var0.z;
                                                                            }
                                                                            Proxy = var16_15 & UniformData.b("a", (int)21248, (long)(8559634260269880220L ^ var18_17));
                                                                        }
                                                                        try {
                                                                            Internal36 = var23_21;
lbl54:
                                                                            // WatermarkWidget sources

                                                                            if (var14_13 <= 0) {
                                                                                if (Internal36 == null) break block38;
                                                                                if (Proxy == 0) break block39;
                                                                            }
                                                                            ** GOTO lbl69
                                                                        }
                                                                        catch (NumberFormatException EnumHolder137) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var4_4 = var0.p;
                                                                    }
                                                                    Proxy = var16_15 & UniformData.b("a", (int)18438, (long)(4270821971317213339L ^ var18_17));
                                                                }
                                                                try {
                                                                    Internal36 = var23_21;
lbl69:
                                                                    // WatermarkWidget sources

                                                                    if (var14_13 < 0) {
                                                                        if (Internal36 == null) break block40;
                                                                        if (Proxy == 0) break block41;
                                                                    }
                                                                    ** GOTO lbl84
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var5_5 = var0.a;
                                                            }
                                                            Proxy = var16_15 & UniformData.b("a", (int)5618, (long)(8944706270296511840L ^ var18_17));
                                                        }
                                                        try {
                                                            Internal36 = var23_21;
lbl84:
                                                            // WatermarkWidget sources

                                                            if (var11_11 > 0L) {
                                                                if (Internal36 == null) break block42;
                                                                if (Proxy == 0) break block43;
                                                            }
                                                            ** GOTO lbl99
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var6_6 = var0.h;
                                                    }
                                                    Proxy = var16_15 & UniformData.b("a", (int)23310, (long)(7670040792156035984L ^ var18_17));
                                                }
                                                try {
                                                    Internal36 = var23_21;
lbl99:
                                                    // WatermarkWidget sources

                                                    if (var11_11 >= 0L) {
                                                        if (Internal36 == null) break block44;
                                                        if (Proxy == 0) break block45;
                                                    }
                                                    ** GOTO lbl114
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                                var7_7 = var0.j;
                                            }
                                            Proxy = var16_15 & UniformData.b("a", (int)954, (long)(1051026445972964142L ^ var18_17));
                                        }
                                        try {
                                            Internal36 = var23_21;
lbl114:
                                            // WatermarkWidget sources

                                            if (var11_11 > 0L) {
                                                if (Internal36 == null) break block46;
                                                if (Proxy == 0) break block47;
                                            }
                                            ** GOTO lbl129
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        var8_8 = var0.S;
                                    }
                                    Proxy = var16_15 & UniformData.b("a", (int)11762, (long)(8168133660722736485L ^ var18_17));
                                }
                                try {
                                    Internal36 = var23_21;
lbl129:
                                    // WatermarkWidget sources

                                    if (var11_11 >= 0L) {
                                        if (Internal36 == null) break block48;
                                        if (Proxy == 0) break block49;
                                    }
                                    ** GOTO lbl144
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                                var9_9 = var0.Y;
                            }
                            Proxy = var16_15 & UniformData.b("a", (int)3528, (long)(832517681408642395L ^ var18_17));
                        }
                        try {
                            Internal36 = var23_21;
lbl144:
                            // WatermarkWidget sources

                            if (var11_11 >= 0L) {
                                if (Internal36 == null) break block50;
                                if (Proxy == 0) break block51;
                            }
                            ** GOTO lbl159
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                        var10_10 = var0.D;
                    }
                    Proxy = var16_15 & UniformData.b("a", (int)30855, (long)(7757522753491662871L ^ var18_17));
                }
                try {
                    Internal36 = var23_21;
lbl159:
                    // WatermarkWidget sources

                    if (Internal36 == null) break block52;
                    if (Proxy == 0) break block53;
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
                var13_12 = var0.Q;
            }
            Proxy = var16_15 & UniformData.b("a", (int)27814, (long)(6270776947735620656L ^ var18_17));
        }
        if (Proxy != 0) {
            var15_14 = var0.P;
        }
        return var0.J(var1Fixall, var20_18, var2_2, (short)var21_19, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9, var10_10, var13_12, var15_14, var22_20);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x7EF589F119C6L;
        float f10 = this.P;
        float f11 = this.Q;
        Vec2f vec2f = this.D;
        float f12 = this.Y;
        int n10 = this.S;
        float f13 = this.j;
        float f14 = this.h;
        int n11 = this.a;
        int n12 = this.p;
        Color color = this.z;
        Color color2 = this.A;
        float f15 = this.O;
        long cfr_ignored_0 = 0x2107BF16E3D89FF0L ^ l10;
        long cfr_ignoredFixall = 0x29782E56F753AA3FL ^ l10;
        long cfr_ignored_2 = 0x7887DC2963CAB920L ^ l10;
        long cfr_ignored_3 = 0x747B071ABA426EF9L ^ l10;
        long cfr_ignored_4 = 0x2A5AE707C834406BL ^ l10;
        long cfr_ignored_5 = 0x7763FB54B39BEF0BL ^ l10;
        long cfr_ignored_6 = 0x5A047A36156C686L ^ l10;
        long cfr_ignored_7 = 0x16FA08EF9FBA78FEL ^ l10;
        long cfr_ignored_8 = 0x236E8D4A9392645AL ^ l10;
        long cfr_ignored_9 = 0x69A31297F5A51BC4L ^ l10;
        long cfr_ignored_10 = 0x74E45AA1D456C0C9L ^ l10;
        long cfr_ignored_11 = 0x194DFB0BD8ABA8C1L ^ l10;
        return "UniformData(time=" + f15 + ", color=" + color2 + ", color2=" + color + ", colorMode=" + n12 + ", glowQuality=" + n11 + ", glowRadius=" + f14 + ", glowAlphaMult=" + f13 + ", glowThinOutline=" + n10 + ", fillAlphaMult=" + f12 + ", uHalfTexelSize=" + vec2f + ", uSaturation=" + f11 + ", uBrightness=" + f10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = b ^ 0x538485F23034L;
        int n11 = Float.hashCode(this.O);
        long cfr_ignored_0 = 0x612520841B9ACEE8L ^ l10;
        n11 = n11 * 31 + this.A.hashCode();
        long cfr_ignoredFixall = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + this.z.hashCode();
        long cfr_ignored_2 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.p);
        long cfr_ignored_3 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.a);
        long cfr_ignored_4 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.h);
        long cfr_ignored_5 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.j);
        long cfr_ignored_6 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.S);
        long cfr_ignored_7 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.Y);
        long cfr_ignored_8 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + this.D.hashCode();
        long cfr_ignored_9 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.Q);
        CallSite callSite = ReflectionInterop.a("A", (long)3802892518474275580L, (long)l10);
        long cfr_ignored_10 = 0x5F34CB00E82127BDL ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.P);
        try {
            n10 = n11;
            if (callSite == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)3778707642585446347L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block82: {
            block83: {
                CallSite callSite;
                block80: {
                    UniformData mPhaseWidget;
                    block81: {
                        block78: {
                            block79: {
                                block76: {
                                    block77: {
                                        block74: {
                                            block75: {
                                                block72: {
                                                    block73: {
                                                        block70: {
                                                            block71: {
                                                                block69: {
                                                                    int n11;
                                                                    block67: {
                                                                        block68: {
                                                                            block65: {
                                                                                block66: {
                                                                                    block63: {
                                                                                        block64: {
                                                                                            block61: {
                                                                                                block62: {
                                                                                                    Object object;
                                                                                                    block59: {
                                                                                                        block60: {
                                                                                                            block57: {
                                                                                                                block58: {
                                                                                                                    long l10 = b ^ 0x208E27583A08L;
                                                                                                                    callSite = ReflectionInterop.a("A", (long)4538191991637037248L, (long)l10);
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            object = this;
                                                                                                                            if (callSite == null) break block57;
                                                                                                                            if (object != other) break block58;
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
                                                                                                                    if (callSite == null) break block59;
                                                                                                                    if (object instanceof UniformData) break block60;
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
                                                                                                    mPhaseWidget = (UniformData)object;
                                                                                                    try {
                                                                                                        try {
                                                                                                            n10 = Float.compare(this.O, mPhaseWidget.O);
                                                                                                            if (callSite == null) break block61;
                                                                                                            if (n10 == 0) break block62;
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
                                                                                                n10 = Intrinsics.areEqual(this.A, mPhaseWidget.A) ? 1 : 0;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (callSite == null) break block63;
                                                                                                    if (n10 != 0) break block64;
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
                                                                                        n10 = Intrinsics.areEqual(this.z, mPhaseWidget.z) ? 1 : 0;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (callSite == null) break block65;
                                                                                            if (n10 != 0) break block66;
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
                                                                                n10 = this.p;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    n11 = mPhaseWidget.p;
                                                                                    if (callSite == null) break block67;
                                                                                    if (n10 == n11) break block68;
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
                                                                            n10 = this.a;
                                                                            if (callSite == null) break block69;
                                                                            n11 = mPhaseWidget.a;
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
                                                                    n10 = Float.compare(this.h, mPhaseWidget.h);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (callSite == null) break block70;
                                                                        if (n10 == 0) break block71;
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
                                                            n10 = Float.compare(this.j, mPhaseWidget.j);
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite == null) break block72;
                                                                if (n10 == 0) break block73;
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
                                                    n10 = this.S;
                                                }
                                                try {
                                                    try {
                                                        if (callSite == null) break block74;
                                                        if (n10 == mPhaseWidget.S) break block75;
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
                                            n10 = Float.compare(this.Y, mPhaseWidget.Y);
                                        }
                                        try {
                                            try {
                                                if (callSite == null) break block76;
                                                if (n10 == 0) break block77;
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
                                    n10 = Intrinsics.areEqual(this.D, mPhaseWidget.D) ? 1 : 0;
                                }
                                try {
                                    try {
                                        if (callSite == null) break block78;
                                        if (n10 != 0) break block79;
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
                            n10 = Float.compare(this.Q, mPhaseWidget.Q);
                        }
                        try {
                            try {
                                if (callSite == null) break block80;
                                if (n10 == 0) break block81;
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
                    n10 = Float.compare(this.P, mPhaseWidget.P);
                }
                try {
                    try {
                        if (callSite == null) break block82;
                        if (n10 == 0) break block83;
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
                        UniformData.b = KeyCombiner.a(5928574019715964904L, 7165379611826142805L, MethodHandles.lookup().lookupClass()).a(229005446144146L);
                        UniformData.e = new HashMap<K, V>(13);
                        var11 = UniformData.b ^ 96979071943840L;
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
                        var20_3 = new String[19];
                        var18_4 = 0;
                        var17_5 = "\u00cf3\u00a79\u00ddze\u0007\u00ad\u000e\r\u00acX\u00b9y\u0099\u0018\u00e0\u00cf\u00ee\u009fl(\b\u000e,\u00fd\u0087\u00ec\u00b2\u0007D%\u00f2\u00f8\u0005-\u00be\u00aas\u00b1(y\u00e1G\u0082\u00b9\u0088\u008f\"\u001b\u00b7\u009e\u00eeV\u0097{G\OBFSTR\u00f0\u0014\u0082\u008b\u00d1\u00c9 G~\u00e4\u00ab&]\u00b6@.R\u00de\u00eaI\u00c3\u00cf\u0010&\u00ae@\u00deuK\"\u00ce\u00b1\u001e\u0015\u00ed\u00ackq\u00ff\u0010\u0002\u00ef\u0080\u00d0Do\u00b8\u00ee7\u000b\u00b3~(\u00eb\u00bbZ(\u00db\"\u0099)lD\u00a8@\b\u001eI=\u00a7f#\u00e6\u0090+\u00f8><H\u00db\u00ab\u008e\u00fe&I\u0001*\u00f6_\u0007`W \u0083\\\u0082\u00a2 \u00b8M\u001a\u00d1q?\u0089tM]V\u00c7\u00e0\u00ca\\d\u00cf\u00e9A\u0097\u00f1|e\u0097\u008e]\u000e\f\u0095\u00e9\u0092\u00da(\u00b2$\u007f\u00cf\u00cco\u00ff\u0096\u00f5a\u00b5\n\u00dc\u0007k\u00c6\u0010\u00b7\u000f\u0007]\u00c9\u00d1*\u00be\u00db\u00de\u00cfu\u001a\u00b1\u001f\u0084\u00fa\u0006\u009fam\u00c7\u0091 #\u001c\u00a89\u008b\u00f0\u0081b\u00f9\u0002\u00e9\u0087\u00b6\u008d\u0014\u008f\u00c3\u0010P6\u00b1\u00f5;\u00a4L\u0003)v\u00dfg\u00ac2\u0010-hre\u0096z\u00ca`;B_\"\u00cb\u00f4\u00af\u0087 \u0000P\u0090\u00fb\u00e2y\u00d8Y\u0016\u0081\u00e2\u00fe\u00f2\u00e3vK{WG\u001cPZ\u0007\u00f1\u00af\u008b?\u00dc\u008a\u00b2\\\u00d6(5\u00ce8B\u001e'\u00eb\u00dc\u00f2\u00a1c\u00e7\u00f3\u00dfz*\u00ce\u00ca&\u0003\u00feEE\u0018\u00a7\u0082\u00b3\u00d5 F\u0080\t\u00a8\u00a6\u0011(\u00few\t\u0099 \u00da\u009b*\u00db\u001cM\u00f9\u001bg\u00ccb\u009b\u00ae\u008f\u00cf\u00b0\u0018\u008c6\u001d\u00e2/\u0087}\u0084W\u00c9V\u0013\u00bd\"~(\u0001\u00a4,\u00ba&\u00e9\u00ab\u00bb\u0018i\u00bb\u00da\u0092\u00ba\u00d4\u00b8\u00b8?\u00d7=-\u00ecQ\u001a}\u0094\u00a8\u00d9^x\u00f1\u0097\u0081\u00e4\u001bu\u00a2G\u009c\u0089 \u00014\u00f5O9\u00e2-\u00ecw\u00af\u0090\u00a7h\u0014\u0083\u00cb\u0011\u0012\u001d+\u001f\u00fc\u00ce\u00ebg\u00ed#\u0096\u001d\u00beZ\u00d8\u0010\r\u00f3.\u00b2\u00af\u00048\u00e6\u00b6x\u00cb\u001b\u001a\u0004\u00f3\u000f\u0018\u00fa\u0010}\u00ee\u009aFC\u007f\u00f1\u00b7\u000f}\u001f\u00f4\u001d\u00f0\u00fb`y\u00c0\u0012\u0093\u008f|";
                        var19_6 = "\u00cf3\u00a79\u00ddze\u0007\u00ad\u000e\r\u00acX\u00b9y\u0099\u0018\u00e0\u00cf\u00ee\u009fl(\b\u000e,\u00fd\u0087\u00ec\u00b2\u0007D%\u00f2\u00f8\u0005-\u00be\u00aas\u00b1(y\u00e1G\u0082\u00b9\u0088\u008f\"\u001b\u00b7\u009e\u00eeV\u0097{G\OBFSTR\u00f0\u0014\u0082\u008b\u00d1\u00c9 G~\u00e4\u00ab&]\u00b6@.R\u00de\u00eaI\u00c3\u00cf\u0010&\u00ae@\u00deuK\"\u00ce\u00b1\u001e\u0015\u00ed\u00ackq\u00ff\u0010\u0002\u00ef\u0080\u00d0Do\u00b8\u00ee7\u000b\u00b3~(\u00eb\u00bbZ(\u00db\"\u0099)lD\u00a8@\b\u001eI=\u00a7f#\u00e6\u0090+\u00f8><H\u00db\u00ab\u008e\u00fe&I\u0001*\u00f6_\u0007`W \u0083\\\u0082\u00a2 \u00b8M\u001a\u00d1q?\u0089tM]V\u00c7\u00e0\u00ca\\d\u00cf\u00e9A\u0097\u00f1|e\u0097\u008e]\u000e\f\u0095\u00e9\u0092\u00da(\u00b2$\u007f\u00cf\u00cco\u00ff\u0096\u00f5a\u00b5\n\u00dc\u0007k\u00c6\u0010\u00b7\u000f\u0007]\u00c9\u00d1*\u00be\u00db\u00de\u00cfu\u001a\u00b1\u001f\u0084\u00fa\u0006\u009fam\u00c7\u0091 #\u001c\u00a89\u008b\u00f0\u0081b\u00f9\u0002\u00e9\u0087\u00b6\u008d\u0014\u008f\u00c3\u0010P6\u00b1\u00f5;\u00a4L\u0003)v\u00dfg\u00ac2\u0010-hre\u0096z\u00ca`;B_\"\u00cb\u00f4\u00af\u0087 \u0000P\u0090\u00fb\u00e2y\u00d8Y\u0016\u0081\u00e2\u00fe\u00f2\u00e3vK{WG\u001cPZ\u0007\u00f1\u00af\u008b?\u00dc\u008a\u00b2\\\u00d6(5\u00ce8B\u001e'\u00eb\u00dc\u00f2\u00a1c\u00e7\u00f3\u00dfz*\u00ce\u00ca&\u0003\u00feEE\u0018\u00a7\u0082\u00b3\u00d5 F\u0080\t\u00a8\u00a6\u0011(\u00few\t\u0099 \u00da\u009b*\u00db\u001cM\u00f9\u001bg\u00ccb\u009b\u00ae\u008f\u00cf\u00b0\u0018\u008c6\u001d\u00e2/\u0087}\u0084W\u00c9V\u0013\u00bd\"~(\u0001\u00a4,\u00ba&\u00e9\u00ab\u00bb\u0018i\u00bb\u00da\u0092\u00ba\u00d4\u00b8\u00b8?\u00d7=-\u00ecQ\u001a}\u0094\u00a8\u00d9^x\u00f1\u0097\u0081\u00e4\u001bu\u00a2G\u009c\u0089 \u00014\u00f5O9\u00e2-\u00ecw\u00af\u0090\u00a7h\u0014\u0083\u00cb\u0011\u0012\u001d+\u001f\u00fc\u00ce\u00ebg\u00ed#\u0096\u001d\u00beZ\u00d8\u0010\r\u00f3.\u00b2\u00af\u00048\u00e6\u00b6x\u00cb\u001b\u001a\u0004\u00f3\u000f\u0018\u00fa\u0010}\u00ee\u009aFC\u007f\u00f1\u00b7\u000f}\u001f\u00f4\u001d\u00f0\u00fb`y\u00c0\u0012\u0093\u008f|".length();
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
                            var20_3[var18_4++] = UniformData.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "$b\u0016,\t\u00ab\u0017r\u00ad\u00a9\u001b\u0004\u00dd&\u0098.0\u00d8p8\u00aa\u0001\u0088C\u0010>\u001c_\u00a9\u00b5\u0001\u00c4 \u00c3k5\u00bfX\u0012\u00aa\u0083Xj\u00a5\b\u00ee\u001a\u00a8@\f\u00db\u00d2\u008b\u00bf\u00c9\u009e\u00f9]\u0011(\u00f0\u00bcaQH";
                            var19_6 = "$b\u0016,\t\u00ab\u0017r\u00ad\u00a9\u001b\u0004\u00dd&\u0098.0\u00d8p8\u00aa\u0001\u0088C\u0010>\u001c_\u00a9\u00b5\u0001\u00c4 \u00c3k5\u00bfX\u0012\u00aa\u0083Xj\u00a5\b\u00ee\u001a\u00a8@\f\u00db\u00d2\u008b\u00bf\u00c9\u009e\u00f9]\u0011(\u00f0\u00bcaQH".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = UniformData.a(var21_9).intern();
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
                UniformData.c = var20_3;
                UniformData.d = new String[19];
                UniformData.i = new HashMap<K, V>(13);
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
                var6_12 = new long[11];
                var3_13 = 0;
                var4_14 = "\u0002\n\u00b9\u0082\u00f0\u0001Du\u00a7\u009b\u00fb\u0005\u0015)\u008d\u00f9\t\u0016\u008f\u0092RG.\u0003\u00c5\u00fa\u00b4\u00e9\u00a8\u00beO\u00ea\u0093\u00a0\u00fd\u0093\u00c13\n\u00dd\u00b1\u00aaK9{\u0085$M\u00e3\u008eR\u00f5=L\u00d2\u0082\u00c3e\u00bf\u00b1\"\u0000\u008b\u00d9k\u008b<N+\u00b7\u0098o";
                var5_15 = "\u0002\n\u00b9\u0082\u00f0\u0001Du\u00a7\u009b\u00fb\u0005\u0015)\u008d\u00f9\t\u0016\u008f\u0092RG.\u0003\u00c5\u00fa\u00b4\u00e9\u00a8\u00beO\u00ea\u0093\u00a0\u00fd\u0093\u00c13\n\u00dd\u00b1\u00aaK9{\u0085$M\u00e3\u008eR\u00f5=L\u00d2\u0082\u00c3e\u00bf\u00b1\"\u0000\u008b\u00d9k\u008b<N+\u00b7\u0098o".length();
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
                    var4_14 = "\u00d3^\u0012wz\u00cb\u0089!<\u00f9\u0019\u0018\u00fb\u00bc\u00bd-";
                    var5_15 = "\u00d3^\u0012wz\u00cb\u0089!<\u00f9\u0019\u0018\u00fb\u00bc\u00bd-".length();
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
        UniformData.f = var6_12;
        UniformData.g = new Integer[11];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3467;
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
                throw new RuntimeException("su/catlean/UniformData", exception);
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
            UniformData.d[n11] = UniformData.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = UniformData.a(n10, l10);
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
            throw new RuntimeException("su/catlean/UniformData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7C53;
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
                throw new RuntimeException("su/catlean/UniformData", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            UniformData.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = UniformData.b(n10, l10);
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
            throw new RuntimeException("su/catlean/UniformData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UniformData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(UniformData.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

