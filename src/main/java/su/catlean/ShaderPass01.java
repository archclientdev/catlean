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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class ShaderPass01
implements DynamicUniformStorage.Uploadable {
    private final float G;
    private final float o;
    @NotNull
    private final Color U;
    @NotNull
    private final Color I;
    @NotNull
    private final Color g;
    @NotNull
    private final Color f;
    private final float t;
    private final float D;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] h;
    private static final Map i;

    public ShaderPass01(float halfTexelSizeX, float halfTexelSizeY, @NotNull Color color1, @NotNull Color color2, @NotNull Color color3, byte a10, long a11, @NotNull Color color4, float lineWidth, float time) {
        long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
        Intrinsics.checkNotNullParameter(color1, (String)((Object)ShaderPass01.a("g", (int)2914, (long)(0x24F29143CCDA52A5L ^ l10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)ShaderPass01.a("g", (int)13826, (long)(0x1F4C324D27BD6FC3L ^ l10))));
        Intrinsics.checkNotNullParameter(color3, (String)((Object)ShaderPass01.a("g", (int)16995, (long)(0x2D6F0418AA7E9BACL ^ l10))));
        Intrinsics.checkNotNullParameter(color4, (String)((Object)ShaderPass01.a("g", (int)14555, (long)(0x4A2D9AE53CB4E11BL ^ l10))));
        this.G = halfTexelSizeX;
        this.o = halfTexelSizeY;
        this.U = color1;
        this.I = color2;
        this.g = color3;
        this.f = color4;
        this.t = lineWidth;
        this.D = time;
    }

    public final float N() {
        return this.G;
    }

    public final float n() {
        return this.o;
    }

    @NotNull
    public final Color V() {
        return this.U;
    }

    @NotNull
    public final Color C() {
        return this.I;
    }

    @NotNull
    public final Color L() {
        return this.g;
    }

    @NotNull
    public final Color O() {
        return this.f;
    }

    public final float Y() {
        return this.t;
    }

    public final float I() {
        return this.D;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = a ^ 0x75490EA88CF7L;
        long l12 = l11 ^ 0x2A8E45DB06F2L;
        long l13 = l11 ^ 0x59BC4E837A72L;
        long l14 = l11 ^ 0x530349A38C59L;
        long l15 = l11 ^ 0x59B31ECE16E0L;
        CallSite callSite = ReflectionInterop.a("A", (long)9066255049026507755L, (long)l10);
        long cfr_ignored_0 = 0x1BFAAEFFC2DABCD1L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.G, this.o).putVec4(RenderUtil.E.H(this.U, l14), RenderUtil.E.L(l15, this.U), RenderUtil.E.M(l12, this.U), RenderUtil.E.D(l13, this.U)).putVec4(RenderUtil.E.H(this.I, l14), RenderUtil.E.L(l15, this.I), RenderUtil.E.M(l12, this.I), RenderUtil.E.D(l13, this.I)).putVec4(RenderUtil.E.H(this.g, l14), RenderUtil.E.L(l15, this.g), RenderUtil.E.M(l12, this.g), RenderUtil.E.D(l13, this.g)).putVec4(RenderUtil.E.H(this.f, l14), RenderUtil.E.L(l15, this.f), RenderUtil.E.M(l12, this.f), RenderUtil.E.D(l13, this.f)).putFloat(this.t).putFloat(this.D);
        CallSite callSite2 = callSite;
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[1], (long)9043013717898560993L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public final float M() {
        return this.G;
    }

    public final float X() {
        return this.o;
    }

    @NotNull
    public final Color v() {
        return this.U;
    }

    @NotNull
    public final Color T() {
        return this.I;
    }

    @NotNull
    public final Color J() {
        return this.g;
    }

    @NotNull
    public final Color H() {
        return this.f;
    }

    public final float E() {
        return this.t;
    }

    public final float d() {
        return this.D;
    }

    @NotNull
    public final ShaderPass01 s(float halfTexelSizeX, float halfTexelSizeY, long a10, @NotNull Color color1, @NotNull Color color2, @NotNull Color color3, @NotNull Color color4, float lineWidth, float time) {
        long l10 = (a10 = a ^ a10) ^ 0x6C52AE1501BEL;
        int n10 = (int)(l10 >>> 56);
        long l11 = l10 << 8 >>> 8;
        Intrinsics.checkNotNullParameter(color1, (String)((Object)ShaderPass01.a("g", (int)13960, (long)(0x458ACB6EA70D1E44L ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)ShaderPass01.a("g", (int)8260, (long)(0x1C39D29696258883L ^ a10))));
        Intrinsics.checkNotNullParameter(color3, (String)((Object)ShaderPass01.a("g", (int)9559, (long)(0x752E3F30205F8D97L ^ a10))));
        Intrinsics.checkNotNullParameter(color4, (String)((Object)ShaderPass01.a("g", (int)11505, (long)(0x195AF0962AAE0438L ^ a10))));
        return new ShaderPass01(halfTexelSizeX, halfTexelSizeY, color1, color2, color3, (byte)n10, l11, color4, lineWidth, time);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ShaderPass01 t(ShaderPass01 var0, float var1Fixall, long var2_2, float var4_3, Color var5_4, Color var6_5, Color var7_6, Color var8_7, float var9_8, float var10_9, int var11_10, Object var12_11) {
        block32: {
            block33: {
                block30: {
                    block31: {
                        block28: {
                            block29: {
                                block26: {
                                    block27: {
                                        block24: {
                                            block25: {
                                                block22: {
                                                    block23: {
                                                        block20: {
                                                            block21: {
                                                                var13_12 = (var2_2 = ShaderPass01.a ^ var2_2) ^ 27575342869509L;
                                                                var15_13 = ReflectionInterop.a("A", (long)8122460318633696898L, (long)var2_2);
                                                                try {
                                                                    EnumHolder135 = var11_10 & 1;
                                                                    if (var15_13 == null) break block20;
                                                                    if (EnumHolder135 == 0) break block21;
                                                                }
                                                                catch (NumberFormatException Proxy) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var1Fixall = var0.G;
                                                            }
                                                            EnumHolder135 = var11_10 & WatermarkWidget;
                                                        }
                                                        try {
                                                            ShaderManager = var15_13;
                                                            if (var2_2 > 0L) {
                                                                if (ShaderManager == null) break block22;
                                                                if (EnumHolder135 == 0) break block23;
                                                            }
                                                            ** GOTO lbl34
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var4_3 = var0.o;
                                                    }
                                                    EnumHolder135 = var11_10 & 4;
                                                }
                                                try {
                                                    ShaderManager = var15_13;
lbl34:
                                                    // WatermarkWidget sources

                                                    if (var2_2 > 0L) {
                                                        if (ShaderManager == null) break block24;
                                                        if (EnumHolder135 == 0) break block25;
                                                    }
                                                    ** GOTO lbl49
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                var5_4 = var0.U;
                                            }
                                            EnumHolder135 = var11_10 & ShaderPass01.b("r", (int)25365, (long)(5869870200154316317L ^ var2_2));
                                        }
                                        try {
                                            ShaderManager = var15_13;
lbl49:
                                            // WatermarkWidget sources

                                            if (var2_2 > 0L) {
                                                if (ShaderManager == null) break block26;
                                                if (EnumHolder135 == 0) break block27;
                                            }
                                            ** GOTO lbl64
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        var6_5 = var0.I;
                                    }
                                    EnumHolder135 = var11_10 & ShaderPass01.b("r", (int)24326, (long)(2021213620919624207L ^ var2_2));
                                }
                                try {
                                    ShaderManager = var15_13;
lbl64:
                                    // WatermarkWidget sources

                                    if (var2_2 > 0L) {
                                        if (ShaderManager == null) break block28;
                                        if (EnumHolder135 == 0) break block29;
                                    }
                                    ** GOTO lbl79
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var7_6 = var0.g;
                            }
                            EnumHolder135 = var11_10 & ShaderPass01.b("r", (int)25289, (long)(2477937496684060614L ^ var2_2));
                        }
                        try {
                            ShaderManager = var15_13;
lbl79:
                            // WatermarkWidget sources

                            if (var2_2 > 0L) {
                                if (ShaderManager == null) break block30;
                                if (EnumHolder135 == 0) break block31;
                            }
                            ** GOTO lbl94
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        var8_7 = var0.f;
                    }
                    EnumHolder135 = var11_10 & ShaderPass01.b("r", (int)425, (long)(8809966106406960292L ^ var2_2));
                }
                try {
                    ShaderManager = var15_13;
lbl94:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block32;
                    if (EnumHolder135 == 0) break block33;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
                var9_8 = var0.t;
            }
            EnumHolder135 = var11_10 & ShaderPass01.b("r", (int)10969, (long)(46026772030691287L ^ var2_2));
        }
        if (EnumHolder135 != 0) {
            var10_9 = var0.D;
        }
        return var0.s(var1Fixall, var4_3, var13_12, var5_4, var6_5, var7_6, var8_7, var9_8, var10_9);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x742FE854340L;
        float f10 = this.D;
        float f11 = this.t;
        Color color = this.f;
        Color color2 = this.g;
        Color color3 = this.I;
        Color color4 = this.U;
        float f12 = this.o;
        float f13 = this.G;
        long cfr_ignored_0 = 0x27BCC9E0B3F761E6L ^ l10;
        long cfr_ignoredFixall = 0x7D5D1FECC25D13A7L ^ l10;
        long cfr_ignored_2 = 0x7FCC2C05A0ED5194L ^ l10;
        long cfr_ignored_3 = 0x47DCF30611538ABEL ^ l10;
        long cfr_ignored_4 = 0x1EA6D881253E89E3L ^ l10;
        long cfr_ignored_5 = 0x1412FA3F6E8588A9L ^ l10;
        long cfr_ignored_6 = 0x50321A7A27E8414FL ^ l10;
        long cfr_ignored_7 = 0x4E883D8594B60232L ^ l10;
        return "UniformData(halfTexelSizeX=" + f13 + ", halfTexelSizeY=" + f12 + ", color1=" + color4 + ", color2=" + color3 + ", color3=" + color2 + ", color4=" + color + ", lineWidth=" + f11 + ", time=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x69CDD1D4582AL;
        int n10 = Float.hashCode(this.G);
        long cfr_ignored_0 = 0x64D75F49083F78ACL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.o);
        long cfr_ignoredFixall = 0x6EE85304CAA63A09L ^ l10;
        n10 = n10 * 31 + this.U.hashCode();
        long cfr_ignored_2 = 0x6EE85304CAA63A09L ^ l10;
        n10 = n10 * 31 + this.I.hashCode();
        long cfr_ignored_3 = 0x6EE85304CAA63A09L ^ l10;
        n10 = n10 * 31 + this.g.hashCode();
        long cfr_ignored_4 = 0x6EE85304CAA63A09L ^ l10;
        n10 = n10 * 31 + this.f.hashCode();
        long cfr_ignored_5 = 0x6EE85304CAA63A09L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.t);
        long cfr_ignored_6 = 0x6EE85304CAA63A09L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.D);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block58: {
            block59: {
                CallSite callSite;
                block56: {
                    ShaderPass01 ii2;
                    block57: {
                        block54: {
                            block55: {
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
                                                                        Object object;
                                                                        block42: {
                                                                            block43: {
                                                                                block40: {
                                                                                    block41: {
                                                                                        long l10 = a ^ 0x74E101FBE5BEL;
                                                                                        callSite = ReflectionInterop.a("A", (long)1484163979306760866L, (long)l10);
                                                                                        try {
                                                                                            try {
                                                                                                object = this;
                                                                                                if (callSite == null) break block40;
                                                                                                if (object != other) break block41;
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
                                                                                        if (callSite == null) break block42;
                                                                                        if (object instanceof ShaderPass01) break block43;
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
                                                                        ii2 = (ShaderPass01)object;
                                                                        try {
                                                                            try {
                                                                                n10 = Float.compare(this.G, ii2.G);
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
                                                                    n10 = Float.compare(this.o, ii2.o);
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
                                                            n10 = Intrinsics.areEqual(this.U, ii2.U) ? 1 : 0;
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite == null) break block48;
                                                                if (n10 != 0) break block49;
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
                                                    n10 = Intrinsics.areEqual(this.I, ii2.I) ? 1 : 0;
                                                }
                                                try {
                                                    try {
                                                        if (callSite == null) break block50;
                                                        if (n10 != 0) break block51;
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
                                            n10 = Intrinsics.areEqual(this.g, ii2.g) ? 1 : 0;
                                        }
                                        try {
                                            try {
                                                if (callSite == null) break block52;
                                                if (n10 != 0) break block53;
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
                                    n10 = Intrinsics.areEqual(this.f, ii2.f) ? 1 : 0;
                                }
                                try {
                                    try {
                                        if (callSite == null) break block54;
                                        if (n10 != 0) break block55;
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
                            n10 = Float.compare(this.t, ii2.t);
                        }
                        try {
                            try {
                                if (callSite == null) break block56;
                                if (n10 == 0) break block57;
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
                    n10 = Float.compare(this.D, ii2.D);
                }
                try {
                    try {
                        if (callSite == null) break block58;
                        if (n10 == 0) break block59;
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
                        ShaderPass01.a = KeyCombiner.a(2811998237626010699L, 8902730469082439114L, MethodHandles.lookup().lookupClass()).a(225644269170551L);
                        ShaderPass01.d = new HashMap<K, V>(13);
                        var11 = ShaderPass01.a ^ 18818660008395L;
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
                        var20_3 = new String[17];
                        var18_4 = 0;
                        var17_5 = "\u00ad\u008c\u0019\\Y\u0080\u0003\u0093c\u00fe\u00d6t:\u0014\u00bd\u0085k\u00fax\u00e6O\b\u00a8{h\u000b\u00ea\u0098\u00cb;r\u00d0\u00df\u00f0-\u00e6g^:\u008a8\u0089\u00d3\u007f\u00bbnf\u0014L\u00a4o\u00f2R\u00d6\u0097\u009ac\u0010\u0080\u0006\u000b\u0098|\u00b6\u00c3s\u00ad\u0084\u00f7\u0006e,\u00d7\u00f5\u00fbLg?\u00c3X^\u00e0\u00e6;Y\u00ff\u00c5\u00f0/\u00cdDB\u00c6/\u0085\u00c5I\u0010\u00ad\u0015O\u00cf}\u0018\u00b8\u00d4\u0000\u00e8@\u00e8b\u00c9\u008f9\u0010\u00f2\u00ca\nP.\u00a5\u0098\u00fa\u00e6>\u00e6\u00c2\u0086c\u008ba b\u00c6t=\u0097\u0097\u00ea\u001c\u00c21\u00ebd\u001e*s\u00eb\u00c1$\u0007h\u00f3t\u00e5T\\\f:\u009f\u00cf\u00f2\u008d\u0004\u0010f\u00c5#7\u00c8\u0013q\u00ca\u00b8\u00c5\u00ed\u00f7U\u00cf^\u00f8\u0010\u00dd\u00bd\u0010z\u001dQ\u0087\u00b4\u00d5\u0087\u00f8^U\u00f8\u001d\t\u0010\u00d5\u00ee\u001e\u00db\u00b3\u00fc\u0001\u00a4\u001f\u0084y:\u00c9Z\u00a0\u00d7\u0010\u00b8\u009a\u00e3&\u0012TUp\u00a2`B\u00ee\u0093U6\u0087\u0018\u0089\u0002\u008c\u0082\u00d8\u0093\u0093wqM\u00d3\u008f$\u00e7\u00d7\u00c2\u001a\u00bc\u0084\u00db<==(\u0010\u001f\u0089\u00a8\u00c1[\u0083\u0085#B6\u0017\u000b\u00f0kN\u0097 \u0016:Y~\u00bf\u0082\u00be\u00c1\f+\u00fb\u00cd!-\u008a\u0007=\u0081\u008ar)\u00ab\u00eb\u0094\u0098\u00a98N\u00ab\u009b\u0007V\u0010\u0000\u009d \u0083\u0084\u00a0\u0000 c\u00bf\u00b3U\u00c1\u00c5uL\u0010\u0093\u00cf\u00ea\u00a8\fb\u00a0B\u00d2\u00e1\u00bf1\u0088\u00fcV\u0014\u0018m\u0085\u0001s\u00bf\u001b!Cv\u00fa\u00besl\u000f\u0080\u00c6\u008f\u00df~\u008f\u008e\u00bd\u000e1";
                        var19_6 = "\u00ad\u008c\u0019\\Y\u0080\u0003\u0093c\u00fe\u00d6t:\u0014\u00bd\u0085k\u00fax\u00e6O\b\u00a8{h\u000b\u00ea\u0098\u00cb;r\u00d0\u00df\u00f0-\u00e6g^:\u008a8\u0089\u00d3\u007f\u00bbnf\u0014L\u00a4o\u00f2R\u00d6\u0097\u009ac\u0010\u0080\u0006\u000b\u0098|\u00b6\u00c3s\u00ad\u0084\u00f7\u0006e,\u00d7\u00f5\u00fbLg?\u00c3X^\u00e0\u00e6;Y\u00ff\u00c5\u00f0/\u00cdDB\u00c6/\u0085\u00c5I\u0010\u00ad\u0015O\u00cf}\u0018\u00b8\u00d4\u0000\u00e8@\u00e8b\u00c9\u008f9\u0010\u00f2\u00ca\nP.\u00a5\u0098\u00fa\u00e6>\u00e6\u00c2\u0086c\u008ba b\u00c6t=\u0097\u0097\u00ea\u001c\u00c21\u00ebd\u001e*s\u00eb\u00c1$\u0007h\u00f3t\u00e5T\\\f:\u009f\u00cf\u00f2\u008d\u0004\u0010f\u00c5#7\u00c8\u0013q\u00ca\u00b8\u00c5\u00ed\u00f7U\u00cf^\u00f8\u0010\u00dd\u00bd\u0010z\u001dQ\u0087\u00b4\u00d5\u0087\u00f8^U\u00f8\u001d\t\u0010\u00d5\u00ee\u001e\u00db\u00b3\u00fc\u0001\u00a4\u001f\u0084y:\u00c9Z\u00a0\u00d7\u0010\u00b8\u009a\u00e3&\u0012TUp\u00a2`B\u00ee\u0093U6\u0087\u0018\u0089\u0002\u008c\u0082\u00d8\u0093\u0093wqM\u00d3\u008f$\u00e7\u00d7\u00c2\u001a\u00bc\u0084\u00db<==(\u0010\u001f\u0089\u00a8\u00c1[\u0083\u0085#B6\u0017\u000b\u00f0kN\u0097 \u0016:Y~\u00bf\u0082\u00be\u00c1\f+\u00fb\u00cd!-\u008a\u0007=\u0081\u008ar)\u00ab\u00eb\u0094\u0098\u00a98N\u00ab\u009b\u0007V\u0010\u0000\u009d \u0083\u0084\u00a0\u0000 c\u00bf\u00b3U\u00c1\u00c5uL\u0010\u0093\u00cf\u00ea\u00a8\fb\u00a0B\u00d2\u00e1\u00bf1\u0088\u00fcV\u0014\u0018m\u0085\u0001s\u00bf\u001b!Cv\u00fa\u00besl\u000f\u0080\u00c6\u008f\u00df~\u008f\u008e\u00bd\u000e1".length();
                        var16_7 = 40;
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
                            var20_3[var18_4++] = ShaderPass01.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u008a\u00e3p\u00fe\u00ebe\u00f9\u00fa\"AntiPhase\u00e0\u00cc\u0093\u00ef\u000f zx\u00bf\u0006P\u00a2</V\u0099E\u00af.\u0015\u00efj_\u0004+\u00da\u00dfViI\u00c4\u0012u\u00f66g\u0004n";
                            var19_6 = "\u008a\u00e3p\u00fe\u00ebe\u00f9\u00fa\"AntiPhase\u00e0\u00cc\u0093\u00ef\u000f zx\u00bf\u0006P\u00a2</V\u0099E\u00af.\u0015\u00efj_\u0004+\u00da\u00dfViI\u00c4\u0012u\u00f66g\u0004n".length();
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
                            var20_3[var18_4++] = ShaderPass01.a(var21_9).intern();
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
                ShaderPass01.b = var20_3;
                ShaderPass01.c = new String[17];
                ShaderPass01.i = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "\u008d\u00c2\u00b8\u00e0p\u009a.\u00a1\u0013,-\u00b8\u00c8}\f0\u008c\u00faL\u00ca\u0010\u00b1\n) \u0015\u0081\u00f4?\u0086\u0013\u00c6\u00e9\u0010\u00ff\u00db\u0002\u0092{\u008d";
                var5_15 = "\u008d\u00c2\u00b8\u00e0p\u009a.\u00a1\u0013,-\u00b8\u00c8}\f0\u008c\u00faL\u00ca\u0010\u00b1\n) \u0015\u0081\u00f4?\u0086\u0013\u00c6\u00e9\u0010\u00ff\u00db\u0002\u0092{\u008d".length();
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
                    var4_14 = "\u00c1%\u00ea\u00c2\u0098\u00f1l\u00df\u00ddVX\u00dd\u00076g\u00be";
                    var5_15 = "\u00c1%\u00ea\u00c2\u0098\u00f1l\u00df\u00ddVX\u00dd\u00076g\u00be".length();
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
        ShaderPass01.e = var6_12;
        ShaderPass01.h = new Integer[7];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x554;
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
                throw new RuntimeException("su/catlean/ShaderPass01", exception);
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
            ShaderPass01.c[n11] = ShaderPass01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderPass01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4C2E;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/ShaderPass01", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShaderPass01.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ShaderPass01.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderPass01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShaderPass01.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

