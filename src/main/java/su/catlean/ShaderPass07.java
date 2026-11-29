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

public final class ShaderPass07
implements DynamicUniformStorage.Uploadable {
    private final float C;
    private final float v;
    private final float X;
    private final float T;
    @NotNull
    private final Color p;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ShaderPass07(float uSizeX, float uSizeY, float radius, float uBorderWidth, long a10, @NotNull Color uBorderColor) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(uBorderColor, (String)((Object)ShaderPass07.a("x", (int)4575, (long)(0x463A34656BD5078FL ^ a10))));
        this.C = uSizeX;
        this.v = uSizeY;
        this.X = radius;
        this.T = uBorderWidth;
        this.p = uBorderColor;
    }

    public final float U() {
        return this.C;
    }

    public final float m() {
        return this.v;
    }

    public final float H() {
        return this.X;
    }

    public final float C() {
        return this.T;
    }

    @NotNull
    public final Color K() {
        return this.p;
    }

    public void write(@NotNull ByteBuffer buffer) {
        long l10;
        long l11 = l10 = a ^ 0x7B983DD499CFL;
        long l12 = l11 ^ 0x215D07F82E02L;
        long l13 = l11 ^ 0x526F0CA05282L;
        long l14 = l11 ^ 0x58D00B80A4A9L;
        long l15 = l11 ^ 0x52605CED3E10L;
        long cfr_ignored_0 = 0x4934BE355B4CD6F7L ^ l10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Std140Builder.intoBuffer((ByteBuffer)buffer).putVec2(this.C, this.v).putFloat(this.X).putFloat(this.T).putVec4(RenderUtil.E.H(this.p, l14), RenderUtil.E.L(l15, this.p), RenderUtil.E.M(l12, this.p), RenderUtil.E.D(l13, this.p));
    }

    public final float j() {
        return this.C;
    }

    public final float e() {
        return this.v;
    }

    public final float a() {
        return this.X;
    }

    public final float b() {
        return this.T;
    }

    @NotNull
    public final Color E() {
        return this.p;
    }

    @NotNull
    public final ShaderPass07 C(char a10, int a11, float uSizeX, float uSizeY, float radius, float uBorderWidth, short a12, @NotNull Color uBorderColor) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x65C5CF38025EL;
        Intrinsics.checkNotNullParameter(uBorderColor, (String)((Object)ShaderPass07.a("x", (int)17486, (long)(0x422A3DC40F899D36L ^ l10))));
        return new ShaderPass07(uSizeX, uSizeY, radius, uBorderWidth, l11, uBorderColor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ShaderPass07 S(ShaderPass07 var0, float var1Fixall, long var2_2, float var4_3, float var5_4, float var6_5, Color var7_6, int var8_7, Object var9_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        EnumHolder135 = (var2_2 = ShaderPass07.a ^ var2_2) ^ 48630133813554L;
                                        var10_9 = (int)(EnumHolder135 >>> 48);
                                        var11_10 = (int)(EnumHolder135 << 16 >>> 32);
                                        var12_11 = (int)(EnumHolder135 << 48 >>> 48);
                                        var13_12 = ReflectionInterop.a("A", (long)6876341964321272151L, (long)var2_2);
                                        try {
                                            Proxy = var8_7 & 1;
                                            if (var13_12 == null) break block11;
                                            if (Proxy == 0) break block12;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.C;
                                    }
                                    Proxy = var8_7 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var13_12;
                                    if (var2_2 > 0L) {
                                        if (Internal36 == null) break block13;
                                        if (Proxy == 0) break block14;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var4_3 = var0.v;
                            }
                            Proxy = var8_7 & 4;
                        }
                        try {
                            Internal36 = var13_12;
lbl38:
                            // WatermarkWidget sources

                            if (var2_2 >= 0L) {
                                if (Internal36 == null) break block15;
                                if (Proxy == 0) break block16;
                            }
                            ** GOTO lbl53
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var5_4 = var0.X;
                    }
                    Proxy = var8_7 & ShaderPass07.b("x", (int)676, (long)(1231651762816021651L ^ var2_2));
                }
                try {
                    Internal36 = var13_12;
lbl53:
                    // WatermarkWidget sources

                    if (Internal36 == null) break block17;
                    if (Proxy == 0) break block18;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var6_5 = var0.T;
            }
            Proxy = var8_7 & ShaderPass07.b("x", (int)29073, (long)(4287706326908438439L ^ var2_2));
        }
        if (Proxy != 0) {
            var7_6 = var0.p;
        }
        return var0.C((char)var10_9, var11_10, var1Fixall, var4_3, var5_4, var6_5, (short)var12_11, var7_6);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x75B6E6DD116BL;
        Color color = this.p;
        float f10 = this.T;
        float f11 = this.X;
        float f12 = this.v;
        float f13 = this.C;
        long cfr_ignored_0 = 0x61FBE2092F34ED39L ^ l10;
        long cfr_ignoredFixall = 0x613F482E7DECDE8CL ^ l10;
        long cfr_ignored_2 = 0x2AE18E9321A3ABA4L ^ l10;
        long cfr_ignored_3 = 0x2C64C871CBE1FBC4L ^ l10;
        long cfr_ignored_4 = 0x5B3E4AE7E691E126L ^ l10;
        return "UniformData(uSizeX=" + f13 + ", uSizeY=" + f12 + ", radius=" + f11 + ", uBorderWidth=" + f10 + ", uBorderColor=" + color + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x3422028FFE6BL;
        int n10 = Float.hashCode(this.C);
        long cfr_ignored_0 = 0x27B0EC7B2877BD47L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.v);
        long cfr_ignoredFixall = 0x571C755C1CF03C90L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.X);
        long cfr_ignored_2 = 0x571C755C1CF03C90L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.T);
        long cfr_ignored_3 = 0x571C755C1CF03C90L ^ l10;
        n10 = n10 * 31 + this.p.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                CallSite callSite;
                block38: {
                    ShaderPass07 _l2;
                    block39: {
                        block36: {
                            block37: {
                                block34: {
                                    block35: {
                                        block32: {
                                            block33: {
                                                Object object;
                                                block30: {
                                                    block31: {
                                                        block28: {
                                                            block29: {
                                                                long l10 = a ^ 0x3B9961930F02L;
                                                                callSite = ReflectionInterop.a("A", (long)-4328938646813692458L, (long)l10);
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (callSite == null) break block28;
                                                                        if (object != other) break block29;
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
                                                                if (callSite == null) break block30;
                                                                if (object instanceof ShaderPass07) break block31;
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
                                                _l2 = (ShaderPass07)object;
                                                try {
                                                    try {
                                                        bl2 = Float.compare(this.C, _l2.C);
                                                        if (callSite == null) break block32;
                                                        if (!bl2) break block33;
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
                                            bl2 = Float.compare(this.v, _l2.v);
                                        }
                                        try {
                                            try {
                                                if (callSite == null) break block34;
                                                if (!bl2) break block35;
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
                                    bl2 = Float.compare(this.X, _l2.X);
                                }
                                try {
                                    try {
                                        if (callSite == null) break block36;
                                        if (!bl2) break block37;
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
                            bl2 = Float.compare(this.T, _l2.T);
                        }
                        try {
                            try {
                                if (callSite == null) break block38;
                                if (!bl2) break block39;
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
                    bl2 = Intrinsics.areEqual(this.p, _l2.p);
                }
                try {
                    try {
                        if (callSite == null) break block40;
                        if (bl2) break block41;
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
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ShaderPass07.a = KeyCombiner.a(2090896931754011959L, 409664111876201639L, MethodHandles.lookup().lookupClass()).a(154172559738462L);
                        ShaderPass07.d = new HashMap<K, V>(13);
                        var11 = ShaderPass07.a ^ 24936168457025L;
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
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "\u00f5\fUxu\u00c6\u00cd\u00153\u001d\u00cd\u0095>\u0092)MqKj,\u00d4\u00d1\u0005:\u00b6\u00c0Yd\u0085Lo\u00f9X\u0012\u0000\u00b4\u00ae\u0088V\u00e2 \u00cb\u0013\u00c6\u0001\u00de\u00bd\u00e79ZG\u008c\u00e7\u00bfo+\u00f0\u00b2\u0012\u00c5\u0000\u0080a\u00be\u0016\u008a\u00c6@]k\u00ac\u00f8\u0096\u0018'\u008d\"\u00d5\u00be\u0092\u00b4\u009eN\u0089*mp\u00f1\u009d\u00bd\u00cd\u0097\u00e6\u00fb\u00f4\u00e1J\u00eb \r\u008bM\u00b4L\u00e7\u00e3\u00fc\u008c\u00fey\u0001\u00d1Kj\u00d9\u000b\u00bf1\u00e4|8\u0095\u0090\u00f9s\u0018\u00f6b\u00e9\u00a7A \u008f\u00d4F\u00c6\u008c\u008e\u00d0K?\\\u0015\u00f7\u00f8\u008d\u0017NO\u00d9\u00e8\u00fc\u00e1{[\u0006'\u00d1\u00d3\u00ae\u0090w\u009b\" q;\u00e2\u00bf\u00fe\u00a8P3ac=@\u0013\u00b1\u008c9\u00abb*g\u0002\u00e6\u00cb\u00b8\u009f\u0088\u00e5\u00fa\u00da\u00d9\u00e0\u00e5";
                        var19_6 = "\u00f5\fUxu\u00c6\u00cd\u00153\u001d\u00cd\u0095>\u0092)MqKj,\u00d4\u00d1\u0005:\u00b6\u00c0Yd\u0085Lo\u00f9X\u0012\u0000\u00b4\u00ae\u0088V\u00e2 \u00cb\u0013\u00c6\u0001\u00de\u00bd\u00e79ZG\u008c\u00e7\u00bfo+\u00f0\u00b2\u0012\u00c5\u0000\u0080a\u00be\u0016\u008a\u00c6@]k\u00ac\u00f8\u0096\u0018'\u008d\"\u00d5\u00be\u0092\u00b4\u009eN\u0089*mp\u00f1\u009d\u00bd\u00cd\u0097\u00e6\u00fb\u00f4\u00e1J\u00eb \r\u008bM\u00b4L\u00e7\u00e3\u00fc\u008c\u00fey\u0001\u00d1Kj\u00d9\u000b\u00bf1\u00e4|8\u0095\u0090\u00f9s\u0018\u00f6b\u00e9\u00a7A \u008f\u00d4F\u00c6\u008c\u008e\u00d0K?\\\u0015\u00f7\u00f8\u008d\u0017NO\u00d9\u00e8\u00fc\u00e1{[\u0006'\u00d1\u00d3\u00ae\u0090w\u009b\" q;\u00e2\u00bf\u00fe\u00a8P3ac=@\u0013\u00b1\u008c9\u00abb*g\u0002\u00e6\u00cb\u00b8\u009f\u0088\u00e5\u00fa\u00da\u00d9\u00e0\u00e5".length();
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
                            var20_3[var18_4++] = ShaderPass07.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u007fF\u00c4\u0004L\u00a0\u0089.\u00af\u00d8\u00f5\u00cf\u00e8'\u0005\u00ea\u0018|\u00a8\u00de\u00cc\u00ac-)\u0010j)\u00ec\u009di\u00efqf\u00db\u0085\u00da:\u0097\u00e0\u00e2\\";
                            var19_6 = "\u007fF\u00c4\u0004L\u00a0\u0089.\u00af\u00d8\u00f5\u00cf\u00e8'\u0005\u00ea\u0018|\u00a8\u00de\u00cc\u00ac-)\u0010j)\u00ec\u009di\u00efqf\u00db\u0085\u00da:\u0097\u00e0\u00e2\\".length();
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
                            var20_3[var18_4++] = ShaderPass07.a(var21_9).intern();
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
                ShaderPass07.b = var20_3;
                ShaderPass07.c = new String[8];
                ShaderPass07.g = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u008b\u0006\u0092)\u0089\u00e0\u00c4[\u00c2\u0000QY\u0084\u00f2\u0017\u00c1";
                var5_15 = "\u008b\u0006\u0092)\u0089\u00e0\u00c4[\u00c2\u0000QY\u0084\u00f2\u0017\u00c1".length();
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
                    var4_14 = "\u00dc^\u0016\u00d0hI\u0002,\u0086(\u00af\u009bv\u008e\u00f1(";
                    var5_15 = "\u00dc^\u0016\u00d0hI\u0002,\u0086(\u00af\u009bv\u008e\u00f1(".length();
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
        ShaderPass07.e = var6_12;
        ShaderPass07.f = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3BC8;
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
                throw new RuntimeException("su/catlean/ShaderPass07", exception);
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
            ShaderPass07.c[n11] = ShaderPass07.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ShaderPass07.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x28C3;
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
                throw new RuntimeException("su/catlean/ShaderPass07", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ShaderPass07.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ShaderPass07.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ShaderPass07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShaderPass07.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShaderPass07.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

