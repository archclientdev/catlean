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

public final class ShaderPass02
implements DynamicUniformStorage.Uploadable {
    private final float a;
    private final float S;
    private final float k;
    private final float B;
    private final float n;
    @NotNull
    private final Color V;
    @NotNull
    private final Color O;
    private final float w;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public ShaderPass02(float uRadius1, float uRadius2, float uRadius3, float uRadius4, long a10, float uBorderWidth, @NotNull Color uColor, @NotNull Color uBorderColor, float uMix) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(uColor, (String)((Object)ShaderPass02.a("w", (int)4918, (long)(0x1625AFB9556F414L ^ a10))));
        Intrinsics.checkNotNullParameter(uBorderColor, (String)((Object)ShaderPass02.a("w", (int)5696, (long)(0x72BCFE61F4DB7164L ^ a10))));
        this.a = uRadius1;
        this.S = uRadius2;
        this.k = uRadius3;
        this.B = uRadius4;
        this.n = uBorderWidth;
        this.V = uColor;
        this.O = uBorderColor;
        this.w = uMix;
    }

    public final float H() {
        return this.a;
    }

    public final float Y() {
        return this.S;
    }

    public final float o() {
        return this.k;
    }

    public final float r() {
        return this.B;
    }

    public final float E() {
        return this.n;
    }

    @NotNull
    public final Color M() {
        return this.V;
    }

    @NotNull
    public final Color K() {
        return this.O;
    }

    public final float a() {
        return this.w;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = b ^ 0x2CD592E7A259L;
        long l12 = l11 ^ 0x36D9BD13340L;
        long l13 = l11 ^ 0x705F90894FC0L;
        long l14 = l11 ^ 0x7AE097A9B9EBL;
        long l15 = l11 ^ 0x7050C0C42352L;
        long cfr_ignored_0 = 0x58F06AD14CFCB934L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec4(this.S, this.a, this.B, this.k).putFloat(this.n).putVec4(RenderUtil.E.H(this.V, l14), RenderUtil.E.L(l15, this.V), RenderUtil.E.M(l12, this.V), RenderUtil.E.D(l13, this.V)).putVec4(RenderUtil.E.H(this.O, l14), RenderUtil.E.L(l15, this.O), RenderUtil.E.M(l12, this.O), RenderUtil.E.D(l13, this.O)).putFloat(this.w);
    }

    public final float t() {
        return this.a;
    }

    public final float l() {
        return this.S;
    }

    public final float w() {
        return this.k;
    }

    public final float P() {
        return this.B;
    }

    public final float v() {
        return this.n;
    }

    @NotNull
    public final Color n() {
        return this.V;
    }

    @NotNull
    public final Color G() {
        return this.O;
    }

    public final float V() {
        return this.w;
    }

    @NotNull
    public final ShaderPass02 k(long a10, float uRadius1, float uRadius2, float uRadius3, float uRadius4, float uBorderWidth, @NotNull Color uColor, @NotNull Color uBorderColor, float uMix) {
        long l10 = (a10 = b ^ a10) ^ 0x5AFD4F5BC9E4L;
        Intrinsics.checkNotNullParameter(uColor, (String)((Object)ShaderPass02.a("w", (int)8019, (long)(0x6975A1D2980C5A3BL ^ a10))));
        Intrinsics.checkNotNullParameter(uBorderColor, (String)((Object)ShaderPass02.a("w", (int)5391, (long)(0x4B16BDD5CF9F5063L ^ a10))));
        return new ShaderPass02(uRadius1, uRadius2, uRadius3, uRadius4, l10, uBorderWidth, uColor, uBorderColor, uMix);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ShaderPass02 c(long var0, ShaderPass02 var2Fixall, float var3_2, float var4_3, float var5_4, float var6_5, float var7_6, Color var8_7, Color var9_8, float var10_9, int var11_10, Object var12_11) {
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
                                                                var13_12 = (var0 = ShaderPass02.b ^ var0) ^ 76851795312646L;
                                                                var15_13 = ReflectionInterop.a("A", (long)1760560383959070292L, (long)var0);
                                                                try {
                                                                    EnumHolder135 = var11_10 & 1;
                                                                    if (var15_13 == null) break block20;
                                                                    if (EnumHolder135 == 0) break block21;
                                                                }
                                                                catch (NumberFormatException Proxy) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var3_2 = var2Fixall.a;
                                                            }
                                                            EnumHolder135 = var11_10 & WatermarkWidget;
                                                        }
                                                        try {
                                                            ShaderManager = var15_13;
                                                            if (var0 >= 0L) {
                                                                if (ShaderManager == null) break block22;
                                                                if (EnumHolder135 == 0) break block23;
                                                            }
                                                            ** GOTO lbl34
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var4_3 = var2Fixall.S;
                                                    }
                                                    EnumHolder135 = var11_10 & 4;
                                                }
                                                try {
                                                    ShaderManager = var15_13;
lbl34:
                                                    // WatermarkWidget sources

                                                    if (var0 >= 0L) {
                                                        if (ShaderManager == null) break block24;
                                                        if (EnumHolder135 == 0) break block25;
                                                    }
                                                    ** GOTO lbl49
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                var5_4 = var2Fixall.k;
                                            }
                                            EnumHolder135 = var11_10 & ShaderPass02.b("q", (int)18785, (long)(8861771682571078915L ^ var0));
                                        }
                                        try {
                                            ShaderManager = var15_13;
lbl49:
                                            // WatermarkWidget sources

                                            if (var0 > 0L) {
                                                if (ShaderManager == null) break block26;
                                                if (EnumHolder135 == 0) break block27;
                                            }
                                            ** GOTO lbl64
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        var6_5 = var2Fixall.B;
                                    }
                                    EnumHolder135 = var11_10 & ShaderPass02.b("q", (int)16290, (long)(6074824554085235649L ^ var0));
                                }
                                try {
                                    ShaderManager = var15_13;
lbl64:
                                    // WatermarkWidget sources

                                    if (var0 > 0L) {
                                        if (ShaderManager == null) break block28;
                                        if (EnumHolder135 == 0) break block29;
                                    }
                                    ** GOTO lbl79
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var7_6 = var2Fixall.n;
                            }
                            EnumHolder135 = var11_10 & ShaderPass02.b("q", (int)3129, (long)(8800832478271113305L ^ var0));
                        }
                        try {
                            ShaderManager = var15_13;
lbl79:
                            // WatermarkWidget sources

                            if (var0 >= 0L) {
                                if (ShaderManager == null) break block30;
                                if (EnumHolder135 == 0) break block31;
                            }
                            ** GOTO lbl94
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        var8_7 = var2Fixall.V;
                    }
                    EnumHolder135 = var11_10 & ShaderPass02.b("q", (int)14078, (long)(7034264738492854943L ^ var0));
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
                var9_8 = var2Fixall.O;
            }
            EnumHolder135 = var11_10 & ShaderPass02.b("q", (int)17188, (long)(2777941241111430976L ^ var0));
        }
        if (EnumHolder135 != 0) {
            var10_9 = var2Fixall.w;
        }
        return var2Fixall.k(var13_12, var3_2, var4_3, var5_4, var6_5, var7_6, var8_7, var9_8, var10_9);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x1B363AEA0569L;
        float f10 = this.w;
        Color color = this.O;
        Color color2 = this.V;
        float f11 = this.n;
        float f12 = this.B;
        float f13 = this.k;
        float f14 = this.S;
        float f15 = this.a;
        long cfr_ignored_0 = 0x47618996D1DC8D1FL ^ l10;
        long cfr_ignoredFixall = 0x19EDA88A1AD24333L ^ l10;
        long cfr_ignored_2 = 0x3EE5F6818FF38AD2L ^ l10;
        long cfr_ignored_3 = 0x2CEBC3E15756FFECL ^ l10;
        long cfr_ignored_4 = 0x52B256F700052070L ^ l10;
        long cfr_ignored_5 = 0x24A55F60A5A4E032L ^ l10;
        long cfr_ignored_6 = 0x4F951990F733564CL ^ l10;
        long cfr_ignored_7 = 0x36D5FD9F591ED2C3L ^ l10;
        return "UniformData(uRadius1=" + f15 + ", uRadius2=" + f14 + ", uRadius3=" + f13 + ", uRadius4=" + f12 + ", uBorderWidth=" + f11 + ", uColor=" + color2 + ", uBorderColor=" + color + ", uMix=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x1326F8C92753L;
        int n10 = Float.hashCode(this.a);
        long cfr_ignored_0 = 0x3949CBC5E9C87111L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.S);
        long cfr_ignoredFixall = 0x24349A6F5DEB42A2L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.k);
        long cfr_ignored_2 = 0x24349A6F5DEB42A2L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.B);
        long cfr_ignored_3 = 0x24349A6F5DEB42A2L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.n);
        long cfr_ignored_4 = 0x24349A6F5DEB42A2L ^ l10;
        n10 = n10 * 31 + this.V.hashCode();
        long cfr_ignored_5 = 0x24349A6F5DEB42A2L ^ l10;
        n10 = n10 * 31 + this.O.hashCode();
        long cfr_ignored_6 = 0x24349A6F5DEB42A2L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.w);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block58: {
            block59: {
                CallSite callSite;
                block56: {
                    ShaderPass02 zb2;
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
                                                                                        long l10 = b ^ 0x571AB2E56BFBL;
                                                                                        callSite = ReflectionInterop.a("A", (long)-9096817413556932613L, (long)l10);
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
                                                                                        if (object instanceof ShaderPass02) break block43;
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
                                                                        zb2 = (ShaderPass02)object;
                                                                        try {
                                                                            try {
                                                                                n10 = Float.compare(this.a, zb2.a);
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
                                                                    n10 = Float.compare(this.S, zb2.S);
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
                                                            n10 = Float.compare(this.k, zb2.k);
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
                                                    n10 = Float.compare(this.B, zb2.B);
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
                                            n10 = Float.compare(this.n, zb2.n);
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
                                    n10 = Intrinsics.areEqual(this.V, zb2.V) ? 1 : 0;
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
                            n10 = Intrinsics.areEqual(this.O, zb2.O) ? 1 : 0;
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
                    n10 = Float.compare(this.w, zb2.w);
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
                        ShaderPass02.b = KeyCombiner.a(8539136169730475426L, 6220740500895028232L, MethodHandles.lookup().lookupClass()).a(178811076249695L);
                        ShaderPass02.e = new HashMap<K, V>(13);
                        var11 = ShaderPass02.b ^ 130628528003555L;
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
                        var17_5 = "\u00b5q\u00ae\u00f4\u00a2/z\u008b\u00de\u008f\u00e9F\u0013\u0089\u0092=Y\u00c1\u00d4\u00db\u00d9L&\u00b5,\u0007q\u00bf\u00a1\u0004\u00ae\u00fb K\u00fe\r\u00dbj&\u009d\u009a\u00ab]B)\u00dfw\u0016NA6?\u0088\u00dft\u00a1\u000f\u00ee\u00de\u0088zfuF*\u0018\u000e\u009b.@\u00db\u0000T\f\u00bb\u0004\u00dev\u00cb)\u00ad\u00bd~\u0085\u008d\u00d4k\u00e2\u0081\u001a\u0010\u00f8(\u00f6\u008f[yA\u001b\u0018\u00d9\u0015v\u0093\u00e2C\u00f7 \u00b5\u00a2\u00ae\u000f\u008c/_8\u00b0\u00a7\u001a\u00eb\u0091]\u00f49\u00ea\u008cs\u001boa\u00b69l\u00a9p\u00dc\u0083eQ\u0097 n\u001b\u008f\u00cb\u00fdKAOn\u00b4\u00f3\u0016\u00a0\u008a-\u00db\u0015\u00c5\u00d5&\u0093\u0003\u009fO9\u0090\u00b7\u00c0\u0018!\u0088o\u0010\u00d0<\u00cd\u008a\u00c4\u00e2\u00b0cf4\u00f1`\u00f6\u00e6\u00c7i(\u00be\u001aAn\u00c7\u00a4\u00b5S#\u0001\u00ec\u0086\u0094\u008f;R\u00df\u009b\u00d6\u00d6\u00e4\u00e4Q\u00d3\u00c8\u00b0\u00192\u00ad\u009bykRc\u0094\u0097\u00eaedZ\u0010K\u00ce\u008d&\u0094qe6r\u00f3\u00ec\u009fzg\u00bdJ\u0018y\u00d8\u00ef\u00a7.\u0000\u009f\u00db\u009c\u0092wcD\r\t\u00f9\u0097\u008di\u00bc\u0011@\u00f0\u00ab ?\u00d8\u00ee\u00d6\u0099\u008c\u000ez\u0099\u00cdj1\u00a6\u00bb\u0085\u00c95\u00ca\u00eb\u0015\u00c10\u00bc\u0083\u00e1`o\u00ca2\u00e1\u00afP";
                        var19_6 = "\u00b5q\u00ae\u00f4\u00a2/z\u008b\u00de\u008f\u00e9F\u0013\u0089\u0092=Y\u00c1\u00d4\u00db\u00d9L&\u00b5,\u0007q\u00bf\u00a1\u0004\u00ae\u00fb K\u00fe\r\u00dbj&\u009d\u009a\u00ab]B)\u00dfw\u0016NA6?\u0088\u00dft\u00a1\u000f\u00ee\u00de\u0088zfuF*\u0018\u000e\u009b.@\u00db\u0000T\f\u00bb\u0004\u00dev\u00cb)\u00ad\u00bd~\u0085\u008d\u00d4k\u00e2\u0081\u001a\u0010\u00f8(\u00f6\u008f[yA\u001b\u0018\u00d9\u0015v\u0093\u00e2C\u00f7 \u00b5\u00a2\u00ae\u000f\u008c/_8\u00b0\u00a7\u001a\u00eb\u0091]\u00f49\u00ea\u008cs\u001boa\u00b69l\u00a9p\u00dc\u0083eQ\u0097 n\u001b\u008f\u00cb\u00fdKAOn\u00b4\u00f3\u0016\u00a0\u008a-\u00db\u0015\u00c5\u00d5&\u0093\u0003\u009fO9\u0090\u00b7\u00c0\u0018!\u0088o\u0010\u00d0<\u00cd\u008a\u00c4\u00e2\u00b0cf4\u00f1`\u00f6\u00e6\u00c7i(\u00be\u001aAn\u00c7\u00a4\u00b5S#\u0001\u00ec\u0086\u0094\u008f;R\u00df\u009b\u00d6\u00d6\u00e4\u00e4Q\u00d3\u00c8\u00b0\u00192\u00ad\u009bykRc\u0094\u0097\u00eaedZ\u0010K\u00ce\u008d&\u0094qe6r\u00f3\u00ec\u009fzg\u00bdJ\u0018y\u00d8\u00ef\u00a7.\u0000\u009f\u00db\u009c\u0092wcD\r\t\u00f9\u0097\u008di\u00bc\u0011@\u00f0\u00ab ?\u00d8\u00ee\u00d6\u0099\u008c\u000ez\u0099\u00cdj1\u00a6\u00bb\u0085\u00c95\u00ca\u00eb\u0015\u00c10\u00bc\u0083\u00e1`o\u00ca2\u00e1\u00afP".length();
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
                            var20_3[var18_4++] = ShaderPass02.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "DamageParticles\u00e4E\u0088\u000f'F_\u00c6\u00d4\u001ai\u008f\u009c\u00ce \u00d5\u00b4\u0018\u00b2#\u00a5N\u0086\u0002#\u009a\u0097\u00e7\u0002:\u00ea\u00b1\u0003\u00f8B\u00ee\u0096_V\u00ab\u0013\u00f9\u00c7\u00be\u00f7v\u00d7";
                            var19_6 = "DamageParticles\u00e4E\u0088\u000f'F_\u00c6\u00d4\u001ai\u008f\u009c\u00ce \u00d5\u00b4\u0018\u00b2#\u00a5N\u0086\u0002#\u009a\u0097\u00e7\u0002:\u00ea\u00b1\u0003\u00f8B\u00ee\u0096_V\u00ab\u0013\u00f9\u00c7\u00be\u00f7v\u00d7".length();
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
                            var20_3[var18_4++] = ShaderPass02.a(var21_9).intern();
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
                ShaderPass02.c = var20_3;
                ShaderPass02.d = new String[13];
                ShaderPass02.h = new HashMap<K, V>(13);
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
                var4_14 = "-1\u0099>\u00a2\u00c5\u00e4\u00b8c\u0016\u00aa\u0019\u00cf\u00bdo\u00ebs\u001d\f\u0014=\u00f4\u00e1J\u0011\u00ff\u0090Ff\u00e6\u00c9A\u00a3j+\u00d1\\ \u00e3I";
                var5_15 = "-1\u0099>\u00a2\u00c5\u00e4\u00b8c\u0016\u00aa\u0019\u00cf\u00bdo\u00ebs\u001d\f\u0014=\u00f4\u00e1J\u0011\u00ff\u0090Ff\u00e6\u00c9A\u00a3j+\u00d1\\ \u00e3I".length();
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
                    var4_14 = "\u00b3\u00c9\u00d5;\u00b9\u008d\u001f\u00aa\u0006\u00e3\u00f1rh0\u00e8\u00ad";
                    var5_15 = "\u00b3\u00c9\u00d5;\u00b9\u008d\u001f\u00aa\u0006\u00e3\u00f1rh0\u00e8\u00ad".length();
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
        ShaderPass02.f = var6_12;
        ShaderPass02.g = new Integer[7];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7732;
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
                throw new RuntimeException("su/catlean/ShaderPass02", exception);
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
            ShaderPass02.d[n11] = ShaderPass02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderPass02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D96;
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
                throw new RuntimeException("su/catlean/ShaderPass02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShaderPass02.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ShaderPass02.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderPass02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShaderPass02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

