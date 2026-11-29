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
import su.catlean.ReflectionInterop;

public final class UniformBuffer
implements DynamicUniformStorage.Uploadable {
    private final float V;
    private final float o;
    private final float O;
    private final float A;
    private final float F;
    @NotNull
    private final Color p;
    @NotNull
    private final Color Y;
    private final float s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public UniformBuffer(long a10, float uSizeX, float uSizeY, float uRadius, float uAlpha, float uBorderWidth, @NotNull Color uColor, @NotNull Color uBorderColor, float uMix) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(uColor, (String)((Object)UniformBuffer.a("a", (int)16686, (long)(0x702752B92E792B3BL ^ a10))));
        Intrinsics.checkNotNullParameter(uBorderColor, (String)((Object)UniformBuffer.a("a", (int)790, (long)(0x2297CB18AB276905L ^ a10))));
        this.V = uSizeX;
        this.o = uSizeY;
        this.O = uRadius;
        this.A = uAlpha;
        this.F = uBorderWidth;
        this.p = uColor;
        this.Y = uBorderColor;
        this.s = uMix;
    }

    public final float N() {
        return this.V;
    }

    public final float D() {
        return this.o;
    }

    public final float R() {
        return this.O;
    }

    public final float G() {
        return this.A;
    }

    public final float b() {
        return this.F;
    }

    @NotNull
    public final Color y() {
        return this.p;
    }

    @NotNull
    public final Color r() {
        return this.Y;
    }

    public final float o() {
        return this.s;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = a ^ 0x2CA3AEF3685AL;
        long l12 = l11 ^ 0x5C233AE50BCL;
        long l13 = l11 ^ 0x76F038F62C3CL;
        long l14 = l11 ^ 0x7C4F3FD6DA17L;
        long l15 = l11 ^ 0x76FF68BB40AEL;
        long cfr_ignored_0 = 0x2DEBA08185B3C457L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.V, this.o).putFloat(this.O).putFloat(this.A).putVec4(RenderUtil.E.H(this.p, l14), RenderUtil.E.L(l15, this.p), RenderUtil.E.M(l12, this.p), RenderUtil.E.D(l13, this.p)).putFloat(this.F).putVec4(RenderUtil.E.H(this.Y, l14), RenderUtil.E.L(l15, this.Y), RenderUtil.E.M(l12, this.Y), RenderUtil.E.D(l13, this.Y)).putFloat(this.s);
    }

    public final float A() {
        return this.V;
    }

    public final float F() {
        return this.o;
    }

    public final float X() {
        return this.O;
    }

    public final float q() {
        return this.A;
    }

    public final float T() {
        return this.F;
    }

    @NotNull
    public final Color d() {
        return this.p;
    }

    @NotNull
    public final Color O() {
        return this.Y;
    }

    public final float m() {
        return this.s;
    }

    @NotNull
    public final UniformBuffer P(float uSizeX, float uSizeY, float uRadius, float uAlpha, float uBorderWidth, @NotNull Color uColor, @NotNull Color uBorderColor, long a10, float uMix) {
        long l10 = (a10 = a ^ a10) ^ 0x5B80FC1E1C1CL;
        Intrinsics.checkNotNullParameter(uColor, (String)((Object)UniformBuffer.a("a", (int)24441, (long)(0x583013E6362D6B2AL ^ a10))));
        Intrinsics.checkNotNullParameter(uBorderColor, (String)((Object)UniformBuffer.a("a", (int)20185, (long)(0x3EA6DE1C94E7FA8EL ^ a10))));
        return new UniformBuffer(l10, uSizeX, uSizeY, uRadius, uAlpha, uBorderWidth, uColor, uBorderColor, uMix);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static UniformBuffer X(UniformBuffer var0, float var1Fixall, float var2_2, float var3_3, long var4_4, float var6_5, float var7_6, Color var8_7, Color var9_8, float var10_9, int var11_10, Object var12_11) {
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
                                                                var13_12 = (var4_4 = UniformBuffer.a ^ var4_4) ^ 123131128312779L;
                                                                var15_13 = ReflectionInterop.a("A", (long)-5183196909896542677L, (long)var4_4);
                                                                try {
                                                                    EnumHolder135 = var11_10 & 1;
                                                                    if (var15_13 == null) break block20;
                                                                    if (EnumHolder135 == 0) break block21;
                                                                }
                                                                catch (NumberFormatException Proxy) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var1Fixall = var0.V;
                                                            }
                                                            EnumHolder135 = var11_10 & WatermarkWidget;
                                                        }
                                                        try {
                                                            ShaderManager = var15_13;
                                                            if (var4_4 >= 0L) {
                                                                if (ShaderManager == null) break block22;
                                                                if (EnumHolder135 == 0) break block23;
                                                            }
                                                            ** GOTO lbl34
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var2_2 = var0.o;
                                                    }
                                                    EnumHolder135 = var11_10 & 4;
                                                }
                                                try {
                                                    ShaderManager = var15_13;
lbl34:
                                                    // WatermarkWidget sources

                                                    if (var4_4 >= 0L) {
                                                        if (ShaderManager == null) break block24;
                                                        if (EnumHolder135 == 0) break block25;
                                                    }
                                                    ** GOTO lbl49
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                var3_3 = var0.O;
                                            }
                                            EnumHolder135 = var11_10 & UniformBuffer.b("e", (int)18735, (long)(4447561090188064005L ^ var4_4));
                                        }
                                        try {
                                            ShaderManager = var15_13;
lbl49:
                                            // WatermarkWidget sources

                                            if (var4_4 > 0L) {
                                                if (ShaderManager == null) break block26;
                                                if (EnumHolder135 == 0) break block27;
                                            }
                                            ** GOTO lbl64
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        var6_5 = var0.A;
                                    }
                                    EnumHolder135 = var11_10 & UniformBuffer.b("e", (int)6345, (long)(2801014771988620518L ^ var4_4));
                                }
                                try {
                                    ShaderManager = var15_13;
lbl64:
                                    // WatermarkWidget sources

                                    if (var4_4 > 0L) {
                                        if (ShaderManager == null) break block28;
                                        if (EnumHolder135 == 0) break block29;
                                    }
                                    ** GOTO lbl79
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var7_6 = var0.F;
                            }
                            EnumHolder135 = var11_10 & UniformBuffer.b("e", (int)2920, (long)(4381834700456326980L ^ var4_4));
                        }
                        try {
                            ShaderManager = var15_13;
lbl79:
                            // WatermarkWidget sources

                            if (var4_4 >= 0L) {
                                if (ShaderManager == null) break block30;
                                if (EnumHolder135 == 0) break block31;
                            }
                            ** GOTO lbl94
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        var8_7 = var0.p;
                    }
                    EnumHolder135 = var11_10 & UniformBuffer.b("e", (int)7103, (long)(8440503354726705044L ^ var4_4));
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
                var9_8 = var0.Y;
            }
            EnumHolder135 = var11_10 & UniformBuffer.b("e", (int)21588, (long)(6986907310867949693L ^ var4_4));
        }
        if (EnumHolder135 != 0) {
            var10_9 = var0.s;
        }
        return var0.P(var1Fixall, var2_2, var3_3, var6_5, var7_6, var8_7, var9_8, var13_12, var10_9);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2D7D6858A7A7L;
        float f10 = this.s;
        Color color = this.Y;
        Color color2 = this.p;
        float f11 = this.F;
        float f12 = this.A;
        float f13 = this.O;
        float f14 = this.o;
        float f15 = this.V;
        long cfr_ignored_0 = 0x392D85549EF40962L ^ l10;
        long cfr_ignoredFixall = 0x1878DECFB563D00DL ^ l10;
        long cfr_ignored_2 = 0x32A75893DD29279L ^ l10;
        long cfr_ignored_3 = 0x7ADC8DC311D3FCA3L ^ l10;
        long cfr_ignored_4 = 0x3046AD0B568FBE65L ^ l10;
        long cfr_ignored_5 = 0x204AB71034736072L ^ l10;
        long cfr_ignored_6 = 0x5BDE78444C5FFC19L ^ l10;
        long cfr_ignored_7 = 0x6EFF1FEE0347DEF8L ^ l10;
        return "UniformData(uSizeX=" + f15 + ", uSizeY=" + f14 + ", uRadius=" + f13 + ", uAlpha=" + f12 + ", uBorderWidth=" + f11 + ", uColor=" + color2 + ", uBorderColor=" + color + ", uMix=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x137EA4A7BB5FL;
        int n10 = Float.hashCode(this.V);
        long cfr_ignored_0 = 0x2C0E329A5D91B560L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.o);
        long cfr_ignoredFixall = 0xF83F7AA4B7A72EL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.O);
        long cfr_ignored_2 = 0xF83F7AA4B7A72EL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.A);
        long cfr_ignored_3 = 0xF83F7AA4B7A72EL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.F);
        long cfr_ignored_4 = 0xF83F7AA4B7A72EL ^ l10;
        n10 = n10 * 31 + this.p.hashCode();
        long cfr_ignored_5 = 0xF83F7AA4B7A72EL ^ l10;
        n10 = n10 * 31 + this.Y.hashCode();
        long cfr_ignored_6 = 0xF83F7AA4B7A72EL ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.s);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block58: {
            block59: {
                CallSite callSite;
                block56: {
                    UniformBuffer fb2;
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
                                                                                        long l10 = a ^ 0x77AA97480299L;
                                                                                        callSite = ReflectionInterop.a("A", (long)4709844557542403942L, (long)l10);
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
                                                                                        if (object instanceof UniformBuffer) break block43;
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
                                                                        fb2 = (UniformBuffer)object;
                                                                        try {
                                                                            try {
                                                                                n10 = Float.compare(this.V, fb2.V);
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
                                                                    n10 = Float.compare(this.o, fb2.o);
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
                                                            n10 = Float.compare(this.O, fb2.O);
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite == null) break block48;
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
                                                    n10 = Float.compare(this.A, fb2.A);
                                                }
                                                try {
                                                    try {
                                                        if (callSite == null) break block50;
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
                                            n10 = Float.compare(this.F, fb2.F);
                                        }
                                        try {
                                            try {
                                                if (callSite == null) break block52;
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
                                    n10 = Intrinsics.areEqual(this.p, fb2.p) ? 1 : 0;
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
                            n10 = Intrinsics.areEqual(this.Y, fb2.Y) ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite == null) break block56;
                                if (n10 != 0) break block57;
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
                    n10 = Float.compare(this.s, fb2.s);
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
                        UniformBuffer.a = KeyCombiner.a(7604919343067571646L, 5343284666143962516L, MethodHandles.lookup().lookupClass()).a(217630895620095L);
                        UniformBuffer.d = new HashMap<K, V>(13);
                        var11 = UniformBuffer.a ^ 89510633023826L;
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
                        var17_5 = "\u00c6\u00cek\u00f1jajl\u00d2\u00f6\u00df\u00ac\u0080\u0010q\u00cf}\u0010\u00aa'\u00d6%Z\u00da\r\u00ea\u0006\u0001\u00f2\u00dae\u00ca\u0010\u00ba~\u00ac\u00a8\u00e7C\u00d95\u0018%\u0081\u001cI\u00f7\rC\u0018\u00f9\u0085\u00f9\u00fd\u00c4\u007fn:\u00da\u00ddu\u0015\u00c6L\u001df<U\u00a6K74\u0011\u0090\u0010dJ\u00a1\u001bU\u00abX\u00e9\u000b\u00ac\u00ceR\u00acd\u009ao\u0010\u00d8\u00d1\u00c2\u00f1z \u0010\u00cbiV\u0095\u009ds\u0084$f \u00f0R).\u00c7\u00ad\u00a5\u00a9\u001b0S~\u00c3\u0087\u001fV\u00ed5,\u00e9\u00b7\u001e\u0019\u0018\u00a4\u00bfI[j\u0091-\u00d2 \u00eb\u00f9\u00d6|\u009a>Y,z\u001b8\u00a1\u001c=m&\u0016[\u000fZ,\u009a\r\u0011Ja\u00e7\u00d3z?\u00d9\u00a5 \u00ad\u0013\u00a6|\u008b\"7\u001a\u00d4\u009a;\u00ab\"\u00da^\u009eA\u00c7H`!\u0081n\u0089\u007f\u0082\u00e4f\u00bbe\u008fd \u009e\u00c0\u000e\u000f2z\u0093\u00f8N\u00da\u0083\u00b0\u00b5\u00aa\u0081P\u00b8D\u00fbz\u00a4\u00ed\u00a3?8\u00b0:~1\u00ed\u0018\u0000\u0018c\u00cc^]+%\u00d4q\u00970k\u0005\u00db2\u0097E-[(\u00c7\u00d9\u00ec\\:\u0010\u009f\u0082\u00f6\u00db\u00dbm|\u001dqMM\u0006\u00a5\u00dd\u0006\u00a7";
                        var19_6 = "\u00c6\u00cek\u00f1jajl\u00d2\u00f6\u00df\u00ac\u0080\u0010q\u00cf}\u0010\u00aa'\u00d6%Z\u00da\r\u00ea\u0006\u0001\u00f2\u00dae\u00ca\u0010\u00ba~\u00ac\u00a8\u00e7C\u00d95\u0018%\u0081\u001cI\u00f7\rC\u0018\u00f9\u0085\u00f9\u00fd\u00c4\u007fn:\u00da\u00ddu\u0015\u00c6L\u001df<U\u00a6K74\u0011\u0090\u0010dJ\u00a1\u001bU\u00abX\u00e9\u000b\u00ac\u00ceR\u00acd\u009ao\u0010\u00d8\u00d1\u00c2\u00f1z \u0010\u00cbiV\u0095\u009ds\u0084$f \u00f0R).\u00c7\u00ad\u00a5\u00a9\u001b0S~\u00c3\u0087\u001fV\u00ed5,\u00e9\u00b7\u001e\u0019\u0018\u00a4\u00bfI[j\u0091-\u00d2 \u00eb\u00f9\u00d6|\u009a>Y,z\u001b8\u00a1\u001c=m&\u0016[\u000fZ,\u009a\r\u0011Ja\u00e7\u00d3z?\u00d9\u00a5 \u00ad\u0013\u00a6|\u008b\"7\u001a\u00d4\u009a;\u00ab\"\u00da^\u009eA\u00c7H`!\u0081n\u0089\u007f\u0082\u00e4f\u00bbe\u008fd \u009e\u00c0\u000e\u000f2z\u0093\u00f8N\u00da\u0083\u00b0\u00b5\u00aa\u0081P\u00b8D\u00fbz\u00a4\u00ed\u00a3?8\u00b0:~1\u00ed\u0018\u0000\u0018c\u00cc^]+%\u00d4q\u00970k\u0005\u00db2\u0097E-[(\u00c7\u00d9\u00ec\\:\u0010\u009f\u0082\u00f6\u00db\u00dbm|\u001dqMM\u0006\u00a5\u00dd\u0006\u00a7".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = UniformBuffer.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00cfc0]\u008a\u009a\u00a4\u00cc\u008c\u0080\u00a3\u00fe\u0019\u0002\u00f0\u00a2\u0014\u00fb\u009d>KM_\u008b(\u00dck\u00a8\u00d9\u00cd8\u00fb\u008e\u00f4\u0012\u001b\u00a83\u009e\u00c5y\u000e\u0081},\u00b5\u00ebG\u00f7#\u00d4U\u00b2\u00d2T\u00d5\u00da\u00ba\u0019\u00ba\u0098\u00e99Ws";
                            var19_6 = "\u00cfc0]\u008a\u009a\u00a4\u00cc\u008c\u0080\u00a3\u00fe\u0019\u0002\u00f0\u00a2\u0014\u00fb\u009d>KM_\u008b(\u00dck\u00a8\u00d9\u00cd8\u00fb\u008e\u00f4\u0012\u001b\u00a83\u009e\u00c5y\u000e\u0081},\u00b5\u00ebG\u00f7#\u00d4U\u00b2\u00d2T\u00d5\u00da\u00ba\u0019\u00ba\u0098\u00e99Ws".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = UniformBuffer.a(var21_9).intern();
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
                UniformBuffer.b = var20_3;
                UniformBuffer.c = new String[13];
                UniformBuffer.g = new HashMap<K, V>(13);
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
                var4_14 = "0]\u007f\u00d5)MU0\"8\u00d7>\u00e6\u0094\u0015\u00f7\u00c6\u00e2\u00a9)R\n\u00b0e\u008fIL\u00f2\u00a1\u00f2\u00e7+\u00e5\u00be\u00fd\u00d9??D\u00f9";
                var5_15 = "0]\u007f\u00d5)MU0\"8\u00d7>\u00e6\u0094\u0015\u00f7\u00c6\u00e2\u00a9)R\n\u00b0e\u008fIL\u00f2\u00a1\u00f2\u00e7+\u00e5\u00be\u00fd\u00d9??D\u00f9".length();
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
                    var4_14 = "\u0092*\u00d9\u00c6\u0080w\u009c\u00f0*\u0006*\u0005\u0093\u009fKS";
                    var5_15 = "\u0092*\u00d9\u00c6\u0080w\u009c\u00f0*\u0006*\u0005\u0093\u009fKS".length();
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
        UniformBuffer.e = var6_12;
        UniformBuffer.f = new Integer[7];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C4D;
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
                throw new RuntimeException("su/catlean/UniformBuffer", exception);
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
            UniformBuffer.c[n11] = UniformBuffer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = UniformBuffer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/UniformBuffer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x45A2;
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
                throw new RuntimeException("su/catlean/UniformBuffer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            UniformBuffer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = UniformBuffer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/UniformBuffer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UniformBuffer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(UniformBuffer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

