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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.Category;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class Selector {
    private final float a;
    private final float P;
    @NotNull
    private final Category B;
    @NotNull
    private final ClickGuiState x;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public Selector(int a10, char a11, float x10, float w2, @NotNull Category subCategory, @NotNull ClickGuiState animation, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        Intrinsics.checkNotNullParameter(subCategory, (String)((Object)Selector.a("w", (int)7002, (long)(0x6E37A0F66D89441FL ^ l10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)Selector.a("w", (int)22929, (long)(0x30F018DE86FE86D6L ^ l10))));
        this.a = x10;
        this.P = w2;
        this.B = subCategory;
        this.x = animation;
    }

    public /* synthetic */ gq(float f10, float f11, Category p52, long l10, ClickGuiState aa2, int n10, DefaultConstructorMarker defaultConstructorMarker, byte by2) {
        long l11;
        long l12 = l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l13 = l12 ^ 0xAB9BEE36373L;
        int n11 = (int)(l13 >>> 48);
        int n12 = (int)(l13 << 16 >>> 48);
        int n13 = (int)(l13 << 32 >>> 32);
        long l14 = l12 ^ 0x267BCEAFCCE0L;
        int n14 = (int)(l14 >>> 32);
        int n15 = (int)(l14 << 32 >>> 48);
        int n16 = (int)(l14 << 48 >>> 48);
        if ((n10 & Selector.b("g", (int)8019, (long)(0x65475148BC12FC35L ^ l11))) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_EXPO, i, (short)n11, (short)n12, n13);
        }
        this(n14, (char)n15, f10, f11, p52, aa2, (char)n16);
    }

    public final float g() {
        return this.a;
    }

    public final float p() {
        return this.P;
    }

    @NotNull
    public final Category v() {
        return this.B;
    }

    @NotNull
    public final ClickGuiState r() {
        return this.x;
    }

    public final float C() {
        return this.a;
    }

    public final float T() {
        return this.P;
    }

    @NotNull
    public final Category m() {
        return this.B;
    }

    @NotNull
    public final ClickGuiState K() {
        return this.x;
    }

    @NotNull
    public final Selector s(float x10, long a10, float w2, @NotNull Category subCategory, @NotNull ClickGuiState animation) {
        long l10 = (a10 = b ^ a10) ^ 0x5DDD60D67D90L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(subCategory, (String)((Object)Selector.a("w", (int)26421, (long)(0x7C78C00345400463L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)Selector.a("w", (int)2726, (long)(0x1B42E7136F41E9F2L ^ a10))));
        return new Selector(n10, (char)n11, x10, w2, subCategory, animation, (char)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ Selector u(long var0, Selector var2Fixall, float var3_2, float var4_3, Category var5_4, ClickGuiState var6_5, int var7_6, Object var8_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var9_8 = (var0 = Selector.b ^ var0) ^ 59298025956461L;
                                var11_9 = ReflectionInterop.a("A", (long)6517430571959882869L, (long)var0);
                                try {
                                    EnumHolder135 = var7_6 & 1;
                                    if (var11_9 == false) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var3_2 = var2Fixall.a;
                            }
                            EnumHolder135 = var7_6 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var0 >= 0L) {
                                if (ShaderManager == false) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var4_3 = var2Fixall.P;
                    }
                    EnumHolder135 = var7_6 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager == false) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var5_4 = var2Fixall.B;
            }
            EnumHolder135 = var7_6 & Selector.b("g", (int)17203, (long)(4928556769072985295L ^ var0));
        }
        if (EnumHolder135 != 0) {
            var6_5 = var2Fixall.x;
        }
        return var2Fixall.s(var3_2, var9_8, var4_3, var5_4, var6_5);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x2F4A742449E2L;
        ClickGuiState aa2 = this.x;
        Category p52 = this.B;
        float f10 = this.P;
        float f11 = this.a;
        long cfr_ignored_0 = 0x38F2437872FF2D7CL ^ l10;
        long cfr_ignoredFixall = 0x621FF534C23DEAE2L ^ l10;
        long cfr_ignored_2 = 0x5A47B805C567A08AL ^ l10;
        long cfr_ignored_3 = 0x4F47B32E086742C5L ^ l10;
        return "Selector(x=" + f11 + ", w=" + f10 + ", subCategory=" + p52 + ", animation=" + aa2 + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x2B2370ACE5A9L;
        int n10 = Float.hashCode(this.a);
        long cfr_ignored_0 = 0x739A5C674EE7B666L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.P);
        long cfr_ignoredFixall = 0x4F86291CB52952B4L ^ l10;
        n10 = n10 * 31 + this.B.hashCode();
        long cfr_ignored_2 = 0x4F86291CB52952B4L ^ l10;
        n10 = n10 * 31 + this.x.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block34: {
            block35: {
                boolean bl3;
                block32: {
                    Selector gq2;
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = b ^ 0x4A3987746599L;
                                                        bl3 = true;
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (!bl3) break block24;
                                                                if (object != other) break block25;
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
                                                        if (!bl3) break block26;
                                                        if (object instanceof Selector) break block27;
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
                                        gq2 = (Selector)object;
                                        try {
                                            try {
                                                bl2 = Float.compare(this.a, gq2.a);
                                                if (!bl3) break block28;
                                                if (!bl2) break block29;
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
                                    bl2 = Float.compare(this.P, gq2.P);
                                }
                                try {
                                    try {
                                        if (!bl3) break block30;
                                        if (!bl2) break block31;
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
                            bl2 = Intrinsics.areEqual(this.B, gq2.B);
                        }
                        try {
                            try {
                                if (!bl3) break block32;
                                if (bl2) break block33;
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
                    bl2 = Intrinsics.areEqual(this.x, gq2.x);
                }
                try {
                    try {
                        if (!bl3) break block34;
                        if (bl2) break block35;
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
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            Selector.b = KeyCombiner.a(5107086179589888874L, 5589785971688268122L, MethodHandles.lookup().lookupClass()).a(237212693767056L);
                            Selector.e = new HashMap<K, V>(13);
                            var16 = Selector.b ^ 106310411524961L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[8];
                            var23_4 = 0;
                            var22_5 = "VDrN6\u00f2W\u009e\u00a6\u008b\u0088P\u0014\u00a7\u00a45@\u00d9\u00f0\u00e8\u00cc\u0096\u00946p\u0094r\u00f2YY\u001d\u00f6 \u00a6f\u00ca\u00ca3\u00880\u00ab\u00f4\u00c3\u00d2\u00c5V\u00c1w\u00d3:\u00bc\u00d2\u00cc\u00a6#OBFSTR\u00fb\u001es\u0011Y\u00e6\u000f\u00be\u0018\u009f\u001c\r?5+\u00ff\u0010\u0099^\r\u0019\u008e\u00b4;7\u00eb\u0087\OBFSTR\u00fat\u00a1\u0011\u0018q\u0082\u0099\u00d4-\u00ef\u0083\u00ca\u0018\u00f8J\u00af\u0015\u009a\u0004A\u00b56C\u00a4\u00f9\u00f2\u009e\u00d8\u0018\u00882\u0094\u009e\u00ceH\u00fc%b%\u00df\u00f4\u00b0Z\u007f\u0000X\u00fbY\u001a\u0086\u00a0\u0015m\u0018\u0007yN\u00ef\b\u00a0\u00d3TG\u0096Le\u00c8p\u000b\u00b6\u00ed\u00c7\u00adI\u00ad\u0012\u00bf#";
                            var24_6 = "VDrN6\u00f2W\u009e\u00a6\u008b\u0088P\u0014\u00a7\u00a45@\u00d9\u00f0\u00e8\u00cc\u0096\u00946p\u0094r\u00f2YY\u001d\u00f6 \u00a6f\u00ca\u00ca3\u00880\u00ab\u00f4\u00c3\u00d2\u00c5V\u00c1w\u00d3:\u00bc\u00d2\u00cc\u00a6#OBFSTR\u00fb\u001es\u0011Y\u00e6\u000f\u00be\u0018\u009f\u001c\r?5+\u00ff\u0010\u0099^\r\u0019\u008e\u00b4;7\u00eb\u0087\OBFSTR\u00fat\u00a1\u0011\u0018q\u0082\u0099\u00d4-\u00ef\u0083\u00ca\u0018\u00f8J\u00af\u0015\u009a\u0004A\u00b56C\u00a4\u00f9\u00f2\u009e\u00d8\u0018\u00882\u0094\u009e\u00ceH\u00fc%b%\u00df\u00f4\u00b0Z\u007f\u0000X\u00fbY\u001a\u0086\u00a0\u0015m\u0018\u0007yN\u00ef\b\u00a0\u00d3TG\u0096Le\u00c8p\u000b\u00b6\u00ed\u00c7\u00adI\u00ad\u0012\u00bf#".length();
                            var21_7 = 32;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = Selector.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00f7h\u00bb\u00df\u0006=K\u00fd\u0098-\u0002z\u00f7\u00ce\u00f5\u008b\"d3\u00c6\u009e|\u00f2}\u00e1a\u00aco\u00bdL.\u00fd\u0010\r\u00c2\u0013/\u0096\u00199\u00f9\u0005dK\u0092\u00ca\u00b3/a";
                                var24_6 = "\u00f7h\u00bb\u00df\u0006=K\u00fd\u0098-\u0002z\u00f7\u00ce\u00f5\u008b\"d3\u00c6\u009e|\u00f2}\u00e1a\u00aco\u00bdL.\u00fd\u0010\r\u00c2\u0013/\u0096\u00199\u00f9\u0005dK\u0092\u00ca\u00b3/a".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = Selector.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    Selector.c = var25_3;
                    Selector.d = new String[8];
                    Selector.h = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[4];
                    var8_13 = 0;
                    var9_14 = "\u00d2A[\u0016\u00b8\u00da\u00f2\u00c9\u00a2N\u00146\u00d9\u00f4\u00cc(";
                    var10_15 = "\u00d2A[\u0016\u00b8\u00da\u00f2\u00c9\u00a2N\u00146\u00d9\u00f4\u00cc(".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl78:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "> [\u00ce\u00b5=\u00b2\u00d7\u00b3H\u00e99\u00e6\u0099\u0012\u009f";
                        var10_15 = "> [\u00ce\u00b5=\u00b2\u00d7\u00b3H\u00e99\u00e6\u0099\u0012\u009f".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl91:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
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
            Selector.f = var11_12;
            Selector.g = new Integer[4];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl118:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 1979319672560812261L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        Selector.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1DF1;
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
                throw new RuntimeException("su/catlean/Selector", exception);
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
            Selector.d[n11] = Selector.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Selector.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Selector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2CB2;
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
                throw new RuntimeException("su/catlean/Selector", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Selector.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Selector.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Selector" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Selector.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Selector.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

