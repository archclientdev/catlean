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

public final class ShaderPass03
implements DynamicUniformStorage.Uploadable {
    @NotNull
    private final Vec2f E;
    @NotNull
    private final Vec2f x;
    @NotNull
    private final Color I;
    private final float a;
    private final float W;
    private final float A;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public ShaderPass03(@NotNull Vec2f uViewOffset, long a10, @NotNull Vec2f uHalfTexelSize, @NotNull Color uColor, float uBorder, float alphaX, float alphaY) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(uViewOffset, (String)((Object)ShaderPass03.a("f", (int)5557, (long)(0x49D7DF00EB42D7CFL ^ a10))));
        Intrinsics.checkNotNullParameter(uHalfTexelSize, (String)((Object)ShaderPass03.a("f", (int)14755, (long)(0x37D8E3779B2BFBDFL ^ a10))));
        Intrinsics.checkNotNullParameter(uColor, (String)((Object)ShaderPass03.a("f", (int)10209, (long)(0x3A3280B4B7C96595L ^ a10))));
        this.E = uViewOffset;
        this.x = uHalfTexelSize;
        this.I = uColor;
        this.a = uBorder;
        this.W = alphaX;
        this.A = alphaY;
    }

    @NotNull
    public final Vec2f j() {
        return this.E;
    }

    @NotNull
    public final Vec2f S() {
        return this.x;
    }

    @NotNull
    public final Color z() {
        return this.I;
    }

    public final float m() {
        return this.a;
    }

    public final float g() {
        return this.W;
    }

    public final float r() {
        return this.A;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = b ^ 0x5CD59EEFDD94L;
        long l12 = l11 ^ 0x7C121B26CBE4L;
        long l13 = l11 ^ 0xF20107EB764L;
        long l14 = l11 ^ 0x59F175E414FL;
        long l15 = l11 ^ 0xF2F4033DBF6L;
        long cfr_ignored_0 = 0x7747C7457DF4AE3L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.E.x, this.E.y).putVec4(RenderUtil.E.H(this.I, l14), RenderUtil.E.L(l15, this.I), RenderUtil.E.M(l12, this.I), RenderUtil.E.D(l13, this.I)).putFloat(this.a).putVec2(this.x.x, this.x.y).putFloat(this.W).putFloat(this.A);
    }

    @NotNull
    public final Vec2f b() {
        return this.E;
    }

    @NotNull
    public final Vec2f D() {
        return this.x;
    }

    @NotNull
    public final Color B() {
        return this.I;
    }

    public final float p() {
        return this.a;
    }

    public final float c() {
        return this.W;
    }

    public final float O() {
        return this.A;
    }

    @NotNull
    public final ShaderPass03 W(@NotNull Vec2f uViewOffset, @NotNull Vec2f uHalfTexelSize, @NotNull Color uColor, short a10, float uBorder, int a11, float alphaX, short a12, float alphaY) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1C69970B0382L;
        Intrinsics.checkNotNullParameter(uViewOffset, (String)((Object)ShaderPass03.a("f", (int)20576, (long)(0x19D2DE6634D57D5CL ^ l10))));
        Intrinsics.checkNotNullParameter(uHalfTexelSize, (String)((Object)ShaderPass03.a("f", (int)13549, (long)(0x766A854ADE7499D8L ^ l10))));
        Intrinsics.checkNotNullParameter(uColor, (String)((Object)ShaderPass03.a("f", (int)6163, (long)(0x3058B4C1005A3520L ^ l10))));
        return new ShaderPass03(uViewOffset, l11, uHalfTexelSize, uColor, uBorder, alphaX, alphaY);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ShaderPass03 W(ShaderPass03 var0, Vec2f var1Fixall, Vec2f var2_2, Color var3_3, float var4_4, long var5_5, float var7_6, float var8_7, int var9_8, Object var10_9) {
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
                                                EnumHolder135 = (var5_5 = ShaderPass03.b ^ var5_5) ^ 33557065360382L;
                                                var11_10 = (int)(EnumHolder135 >>> 48);
                                                var12_11 = (int)(EnumHolder135 << 16 >>> 32);
                                                var13_12 = (int)(EnumHolder135 << 48 >>> 48);
                                                var14_13 = ReflectionInterop.a("A", (long)2596587947877091890L, (long)var5_5);
                                                try {
                                                    Proxy = var9_8 & 1;
                                                    if (var14_13 == null) break block14;
                                                    if (Proxy == 0) break block15;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                var1Fixall = var0.E;
                                            }
                                            Proxy = var9_8 & WatermarkWidget;
                                        }
                                        try {
                                            Internal36 = var14_13;
                                            if (var5_5 > 0L) {
                                                if (Internal36 == null) break block16;
                                                if (Proxy == 0) break block17;
                                            }
                                            ** GOTO lbl38
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        var2_2 = var0.x;
                                    }
                                    Proxy = var9_8 & 4;
                                }
                                try {
                                    Internal36 = var14_13;
lbl38:
                                    // WatermarkWidget sources

                                    if (var5_5 > 0L) {
                                        if (Internal36 == null) break block18;
                                        if (Proxy == 0) break block19;
                                    }
                                    ** GOTO lbl53
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                var3_3 = var0.I;
                            }
                            Proxy = var9_8 & ShaderPass03.b("w", (int)12647, (long)(5827095280121342269L ^ var5_5));
                        }
                        try {
                            Internal36 = var14_13;
lbl53:
                            // WatermarkWidget sources

                            if (var5_5 >= 0L) {
                                if (Internal36 == null) break block20;
                                if (Proxy == 0) break block21;
                            }
                            ** GOTO lbl68
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                        var4_4 = var0.a;
                    }
                    Proxy = var9_8 & ShaderPass03.b("w", (int)17816, (long)(1955356722563096001L ^ var5_5));
                }
                try {
                    Internal36 = var14_13;
lbl68:
                    // WatermarkWidget sources

                    if (Internal36 == null) break block22;
                    if (Proxy == 0) break block23;
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
                var7_6 = var0.W;
            }
            Proxy = var9_8 & ShaderPass03.b("w", (int)16632, (long)(1646099593170294944L ^ var5_5));
        }
        if (Proxy != 0) {
            var8_7 = var0.A;
        }
        return var0.W(var1Fixall, var2_2, var3_3, (short)var11_10, var4_4, var12_11, var7_6, (short)var13_12, var8_7);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x28226AFB184L;
        float f10 = this.A;
        float f11 = this.W;
        float f12 = this.a;
        Color color = this.I;
        Vec2f vec2f = this.x;
        Vec2f vec2f2 = this.E;
        long cfr_ignored_0 = 0x392DD3C337D4524FL ^ l10;
        long cfr_ignoredFixall = 0x5558196701599CF5L ^ l10;
        long cfr_ignored_2 = 0x5D056EBD4A9DE3D7L ^ l10;
        long cfr_ignored_3 = 0x4F32D8BAA7D622B4L ^ l10;
        long cfr_ignored_4 = 0x61BDC542B9C1F418L ^ l10;
        long cfr_ignored_5 = 0x3B908F6CC93CDF89L ^ l10;
        return "UniformData(uViewOffset=" + vec2f2 + ", uHalfTexelSize=" + vec2f + ", uColor=" + color + ", uBorder=" + f12 + ", alphaX=" + f11 + ", alphaY=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x4228C7609646L;
        int n10 = this.E.hashCode();
        long cfr_ignored_0 = 0x27C2054D8FDCCC03L ^ l10;
        n10 = n10 * 31 + this.x.hashCode();
        long cfr_ignoredFixall = 0x4D976936B53D3329L ^ l10;
        n10 = n10 * 31 + this.I.hashCode();
        long cfr_ignored_2 = 0x4D976936B53D3329L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.a);
        long cfr_ignored_3 = 0x4D976936B53D3329L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.W);
        long cfr_ignored_4 = 0x4D976936B53D3329L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.A);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block46: {
            block47: {
                CallSite callSite;
                block44: {
                    ShaderPass03 q82;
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
                                                                        long l10 = b ^ 0x114ABA4B68DL;
                                                                        callSite = ReflectionInterop.a("A", (long)-2603426157891701276L, (long)l10);
                                                                        try {
                                                                            try {
                                                                                object = this;
                                                                                if (callSite == null) break block32;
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
                                                                        if (callSite == null) break block34;
                                                                        if (object instanceof ShaderPass03) break block35;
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
                                                        q82 = (ShaderPass03)object;
                                                        try {
                                                            try {
                                                                n10 = Intrinsics.areEqual(this.E, q82.E);
                                                                if (callSite == null) break block36;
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
                                                    n10 = Intrinsics.areEqual(this.x, q82.x);
                                                }
                                                try {
                                                    try {
                                                        if (callSite == null) break block38;
                                                        if (n10 != 0) break block39;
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
                                            n10 = Intrinsics.areEqual(this.I, q82.I);
                                        }
                                        try {
                                            try {
                                                if (callSite == null) break block40;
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
                                    n10 = Float.compare(this.a, q82.a);
                                }
                                try {
                                    try {
                                        if (callSite == null) break block42;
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
                            n10 = Float.compare(this.W, q82.W);
                        }
                        try {
                            try {
                                if (callSite == null) break block44;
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
                    n10 = Float.compare(this.A, q82.A);
                }
                try {
                    try {
                        if (callSite == null) break block46;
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
                        ShaderPass03.b = KeyCombiner.a(8726670178109413995L, 4328617317175295430L, MethodHandles.lookup().lookupClass()).a(274668313063459L);
                        ShaderPass03.e = new HashMap<K, V>(13);
                        var11 = ShaderPass03.b ^ 57547434960654L;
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
                        var20_3 = new String[13];
                        var18_4 = 0;
                        var17_5 = "#\u00e7\u0090oU\u009a\u00a8\u00f5\u00b5\u00fa\u00b9^\u00b8 ^\u0092\u00c8\u00a4\u00b9\u00c9\u0019\u00cc\u0015\u0084 H\u000f\u00db\u00178\u00e3\u00cb\u00eaJ:1,\u00ab\u00b2\u0086\u00ed\u00ac\u0007\u0097\u00ee m\u00cb\u00f9\u000b!\u00fc{\u0085\u0002\u00d2w8\"\u00c0\u00a4\u00ea\u0094\u00dc\u00e3\u00f9\u0017\u00b4Q\u00faC\u008f>\u00c2\u00c8\"uRKe\u00db\u0013\u007fX\u009a\u0088\\\u0095\u00c01\u00aaz\u008aA\u00c4Z\u0012\u00cf\u00aaJ\u00bf{{2O\u0016\u00eb;\u00f21\u008a\u00e2`U Ybl5\u00c4\u00bd{C\u00b7|\u00d6\u00aa\u0001%\u001dW\u00dd\u0090)\u0083\u009d\u0017\u0099$\u00d9\u0006\u0093\u00d6A/\u00fd\u00e8 )\u00e5\u00d6\u00c6m\u00ed\u00c9\u00a2\u00a5\u00d5\u00921sg\u0095\u00bc\\\u009e\u00dc\u00c6\u00de\u00bfD\u00de\u00e0\u00ee\u008d<9\u00e4x\u008c\u0010\u00b7\u00dc\u0000\u00ec\u00e1\u0086H\u00ca\n\u00db\u0018\u00eb\u00a2\u001a\u00b5\u008f J|h\u00ed\u00c1\u00fee\u000e\u00fe`#\u0017w\u008c\u009a\\\u00c3\u0014\u009e$v\u00e8\u00c5q\u0088:\u00e7\n\u00d1\u008c\u001a\u00a7\u0018\u00f5\u00fdg\u00a3\u0082k^\u00b4\u0095\u00a6\u00a5\u00f9\u0007\u00de\u0096\u00b0\u00a2\u00c8\u00c5\u00e8\u0087z\u0085\u00d2 I\u0019\u00c0p\u00f0T\u00fcd\u00be\u00ab)\u00d0\u00a0\u00e9\u0002\u0005Z\u00074\u009f\u00a76M2\u0089\u00a1 \u00c0\u00d7\f\u0007&\u0010\u00c5\u00f1-3\u0013\u00ca\u001e\u00b8b\u000f9\u00f5\u00a2\u00cf\u00a9\u0084 \u0013\u0092\u008c\u00ee\u00ce\u0093\u00ba*\u0013/\u0089\u00d3q3\u00e4\u00f56\u00d5\u000f-\u001b\u007fJs\u0098\u00bd\u00c8\u00b1\u00ed\u009c\"=";
                        var19_6 = "#\u00e7\u0090oU\u009a\u00a8\u00f5\u00b5\u00fa\u00b9^\u00b8 ^\u0092\u00c8\u00a4\u00b9\u00c9\u0019\u00cc\u0015\u0084 H\u000f\u00db\u00178\u00e3\u00cb\u00eaJ:1,\u00ab\u00b2\u0086\u00ed\u00ac\u0007\u0097\u00ee m\u00cb\u00f9\u000b!\u00fc{\u0085\u0002\u00d2w8\"\u00c0\u00a4\u00ea\u0094\u00dc\u00e3\u00f9\u0017\u00b4Q\u00faC\u008f>\u00c2\u00c8\"uRKe\u00db\u0013\u007fX\u009a\u0088\\\u0095\u00c01\u00aaz\u008aA\u00c4Z\u0012\u00cf\u00aaJ\u00bf{{2O\u0016\u00eb;\u00f21\u008a\u00e2`U Ybl5\u00c4\u00bd{C\u00b7|\u00d6\u00aa\u0001%\u001dW\u00dd\u0090)\u0083\u009d\u0017\u0099$\u00d9\u0006\u0093\u00d6A/\u00fd\u00e8 )\u00e5\u00d6\u00c6m\u00ed\u00c9\u00a2\u00a5\u00d5\u00921sg\u0095\u00bc\\\u009e\u00dc\u00c6\u00de\u00bfD\u00de\u00e0\u00ee\u008d<9\u00e4x\u008c\u0010\u00b7\u00dc\u0000\u00ec\u00e1\u0086H\u00ca\n\u00db\u0018\u00eb\u00a2\u001a\u00b5\u008f J|h\u00ed\u00c1\u00fee\u000e\u00fe`#\u0017w\u008c\u009a\\\u00c3\u0014\u009e$v\u00e8\u00c5q\u0088:\u00e7\n\u00d1\u008c\u001a\u00a7\u0018\u00f5\u00fdg\u00a3\u0082k^\u00b4\u0095\u00a6\u00a5\u00f9\u0007\u00de\u0096\u00b0\u00a2\u00c8\u00c5\u00e8\u0087z\u0085\u00d2 I\u0019\u00c0p\u00f0T\u00fcd\u00be\u00ab)\u00d0\u00a0\u00e9\u0002\u0005Z\u00074\u009f\u00a76M2\u0089\u00a1 \u00c0\u00d7\f\u0007&\u0010\u00c5\u00f1-3\u0013\u00ca\u001e\u00b8b\u000f9\u00f5\u00a2\u00cf\u00a9\u0084 \u0013\u0092\u008c\u00ee\u00ce\u0093\u00ba*\u0013/\u0089\u00d3q3\u00e4\u00f56\u00d5\u000f-\u001b\u007fJs\u0098\u00bd\u00c8\u00b1\u00ed\u009c\"=".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = ShaderPass03.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00013?i\"\u0081m\u00e6B\u008doVcz\u00d7\u0000.\u0019n\u0082TGP\u007fPtS\u0003\u00a1\u00fc ;\u00f8\u0080q\u0015\u00a8wO5\u0010\u00ccybr\u009c\u0098}0\u0098\u0091*-\u00a5NZ.";
                            var19_6 = "\u00013?i\"\u0081m\u00e6B\u008doVcz\u00d7\u0000.\u0019n\u0082TGP\u007fPtS\u0003\u00a1\u00fc ;\u00f8\u0080q\u0015\u00a8wO5\u0010\u00ccybr\u009c\u0098}0\u0098\u0091*-\u00a5NZ.".length();
                            var16_7 = 40;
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
                            var20_3[var18_4++] = ShaderPass03.a(var21_9).intern();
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
                ShaderPass03.c = var20_3;
                ShaderPass03.d = new String[13];
                ShaderPass03.h = new HashMap<K, V>(13);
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
                var4_14 = "Z_i\u0080D\u009c\u0004\u008a\u001d\u0090\u0098/*\u00ccW\u00d3u\u00cez2\u0015\u00e0X\u00fc";
                var5_15 = "Z_i\u0080D\u009c\u0004\u008a\u001d\u0090\u0098/*\u00ccW\u00d3u\u00cez2\u0015\u00e0X\u00fc".length();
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
                    var4_14 = "\tLB\u0015&7`\u00ef\u00cc\u000bT8\u0000O<e";
                    var5_15 = "\tLB\u0015&7`\u00ef\u00cc\u000bT8\u0000O<e".length();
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
        ShaderPass03.f = var6_12;
        ShaderPass03.g = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x793;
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
                throw new RuntimeException("su/catlean/ShaderPass03", exception);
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
            ShaderPass03.d[n11] = ShaderPass03.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderPass03.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7DCB;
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
                throw new RuntimeException("su/catlean/ShaderPass03", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShaderPass03.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ShaderPass03.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderPass03.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShaderPass03.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

