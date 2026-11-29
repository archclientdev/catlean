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
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

final class ReflectionUtil48 {
    @NotNull
    private final Item X;
    private final int E;
    private final int s;
    private final int b;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public ReflectionUtil48(@NotNull Item item, int price, int lowestPrice, long a10, int id2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)ReflectionUtil48.a("h", (int)11208, (long)(0x2A53578A17EBC1FFL ^ a10))));
        this.X = item;
        this.E = price;
        this.s = lowestPrice;
        this.b = id2;
    }

    @NotNull
    public final Item K() {
        return this.X;
    }

    public final int U() {
        return this.E;
    }

    public final int t() {
        return this.s;
    }

    public final int m() {
        return this.b;
    }

    @NotNull
    public final Item s() {
        return this.X;
    }

    public final int l() {
        return this.E;
    }

    public final int d() {
        return this.s;
    }

    public final int o() {
        return this.b;
    }

    @NotNull
    public final ReflectionUtil48 u(@NotNull Item item, int price, int lowestPrice, long a10, int id2) {
        long l10 = (a10 = a ^ a10) ^ 0x6B0FB3229DDFL;
        Intrinsics.checkNotNullParameter(item, (String)((Object)ReflectionUtil48.a("h", (int)12547, (long)(0xD119D3FE84840F5L ^ a10))));
        return new ReflectionUtil48(item, price, lowestPrice, l10, id2);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ReflectionUtil48 a(ReflectionUtil48 var0, Item var1Fixall, int var2_2, int var3_3, int var4_4, int var5_5, Object var6_6, long var7_7) {
        block22: {
            block21: {
                block19: {
                    block20: {
                        block17: {
                            block18: {
                                block15: {
                                    block16: {
                                        var9_8 = (var7_7 = ReflectionUtil48.a ^ var7_7) ^ 23326344550060L;
                                        var11_9 = ReflectionInterop.a("A", (long)-1193462182210536874L, (long)var7_7);
                                        try {
                                            EnumHolder135 = var5_5 & 1;
                                            if (var11_9 != null) break block15;
                                            if (EnumHolder135 == 0) break block16;
                                        }
                                        catch (NumberFormatException Proxy) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.X;
                                    }
                                    EnumHolder135 = var5_5 & WatermarkWidget;
                                }
                                try {
                                    ShaderManager = var11_9;
                                    if (var7_7 > 0L) {
                                        if (ShaderManager != null) break block17;
                                        if (EnumHolder135 == 0) break block18;
                                    }
                                    ** GOTO lbl34
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = var0.E;
                            }
                            EnumHolder135 = var5_5 & 4;
                        }
                        try {
                            ShaderManager = var11_9;
lbl34:
                            // WatermarkWidget sources

                            if (var7_7 > 0L) {
                                if (ShaderManager != null) break block19;
                                if (EnumHolder135 == 0) break block20;
                            }
                            ** GOTO lbl50
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var3_3 = var0.s;
                    }
                    EnumHolder135 = var5_5 & ReflectionUtil48.b("t", (int)30894, (long)(3116102976230241932L ^ var7_7));
                }
                try {
                    try {
                        ShaderManager = var11_9;
lbl50:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block21;
                        if (EnumHolder135 == 0) break block22;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = var0.b;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
            }
            var4_4 = EnumHolder135;
        }
        try {
            ReflectionUtil157 = var0.u(var1Fixall, var2_2, var3_3, var9_8, var4_4);
            if (var7_7 >= 0L && ReflectionInterop.a("A", (long)-1219208238392481154L, (long)var7_7) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-1154364994273701843L, (long)var7_7);
            }
        }
        catch (NumberFormatException RenderUtil08) {
            throw new NumberFormatException();
        }
        return ReflectionUtil157;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x130D1CB85DEAL;
        int n10 = this.b;
        int n11 = this.s;
        int n12 = this.E;
        Item item = this.X;
        long cfr_ignored_0 = 0x5D161D78EFCDABBL ^ l10;
        long cfr_ignoredFixall = 0x6B4EF8BCE51C1F90L ^ l10;
        long cfr_ignored_2 = 0x56741987ACFE429CL ^ l10;
        long cfr_ignored_3 = 0x5E41F2CEDB3413D8L ^ l10;
        return "AucItem(item=" + item + ", price=" + n12 + ", lowestPrice=" + n11 + ", id=" + n10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x13ABD1D750E3L;
        int n11 = this.X.hashCode();
        long cfr_ignored_0 = 0x440A410CAE7DABCL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.E);
        long cfr_ignoredFixall = 0x60388E025B4BBB3EL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.s);
        CallSite callSite = ReflectionInterop.a("A", (long)6291706502786171497L, (long)l10);
        long cfr_ignored_2 = 0x60388E025B4BBB3EL ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.b);
        try {
            n10 = n11;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)6327744545607488619L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block35: {
            int n11;
            block33: {
                ReflectionUtil48 f32;
                CallSite callSite;
                block34: {
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    Object object;
                                    block27: {
                                        block28: {
                                            block25: {
                                                block26: {
                                                    long l10 = a ^ 0x1B93E8C642F1L;
                                                    callSite = ReflectionInterop.a("A", (long)4990737715046961275L, (long)l10);
                                                    try {
                                                        try {
                                                            object = this;
                                                            if (callSite != null) break block25;
                                                            if (object != other) break block26;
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
                                                    if (callSite != null) break block27;
                                                    if (object instanceof ReflectionUtil48) break block28;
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
                                    f32 = (ReflectionUtil48)object;
                                    try {
                                        try {
                                            n10 = Intrinsics.areEqual(this.X, f32.X);
                                            if (callSite != null) break block29;
                                            if (n10 != 0) break block30;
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
                                n10 = this.E;
                            }
                            try {
                                try {
                                    n11 = f32.E;
                                    if (callSite != null) break block31;
                                    if (n10 == n11) break block32;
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
                        n10 = this.s;
                        n11 = f32.s;
                    }
                    try {
                        try {
                            if (callSite != null) break block33;
                            if (n10 == n11) break block34;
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
                    n10 = this.b;
                    if (callSite != null) break block35;
                    n11 = f32.b;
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
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil48.a = KeyCombiner.a(4655106173839431148L, 4137051805625269161L, MethodHandles.lookup().lookupClass()).a(238674723233797L);
                        ReflectionUtil48.e = new HashMap<K, V>(13);
                        var11 = ReflectionUtil48.a ^ 43088129038119L;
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
                        var17_5 = "\u00ab\u008b\u0016\u00aa\u00d5\r{\u00cc\u00f7\u00d7\u0094@\u00e3m\u00f2G \u00c6{j\u0007so8!\u0098\u00f7\u0088\u000bT\u0005U\u00fb\u00ed)%\u00a7\u00a3u\u00cf\u00b3\u00af\u0019\u00a7_\u0080\u00b2\u0001\u00c8 \u00db\u008f\u00df@\u00d3\u00ce\u0002\u00d6\u00e3\u0095-\u00ef\u0017\u00eb\u0084I\u009c\u00fc\\\u0007\u00bb \u0085\u00ad\u00e6\u00fa\u00fe\u0097\u0002\u00fd\"4\u0018YK\u00b69\u00f8\u00ca\u00ac\u001b$\u00d5)\u00a2^n\u00c3&Qpf\u00c9\u00d7\u00e1\u0082\u00b7";
                        var19_6 = "\u00ab\u008b\u0016\u00aa\u00d5\r{\u00cc\u00f7\u00d7\u0094@\u00e3m\u00f2G \u00c6{j\u0007so8!\u0098\u00f7\u0088\u000bT\u0005U\u00fb\u00ed)%\u00a7\u00a3u\u00cf\u00b3\u00af\u0019\u00a7_\u0080\u00b2\u0001\u00c8 \u00db\u008f\u00df@\u00d3\u00ce\u0002\u00d6\u00e3\u0095-\u00ef\u0017\u00eb\u0084I\u009c\u00fc\\\u0007\u00bb \u0085\u00ad\u00e6\u00fa\u00fe\u0097\u0002\u00fd\"4\u0018YK\u00b69\u00f8\u00ca\u00ac\u001b$\u00d5)\u00a2^n\u00c3&Qpf\u00c9\u00d7\u00e1\u0082\u00b7".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil48.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00df\u00b8A\u00e4&\u00d5kY\u00a2\u001a\u00cf\u0001\n\u00aa\u0001\u00c0\u0010\u009d\u00d6\u00b0\u00d8P\u00a3\u00fco`Y\u0092J9\b\u00015";
                            var19_6 = "\u00df\u00b8A\u00e4&\u00d5kY\u00a2\u001a\u00cf\u0001\n\u00aa\u0001\u00c0\u0010\u009d\u00d6\u00b0\u00d8P\u00a3\u00fco`Y\u0092J9\b\u00015".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil48.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                ReflectionUtil48.c = var20_3;
                ReflectionUtil48.d = new String[6];
                ReflectionUtil48.h = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "D-\u00b4\u00dcs5\u0003\u00b8\u00e5p\u0018i\u00d0a?\r+X\u00f11\t\u0089@\u00cb";
                var5_15 = "D-\u00b4\u00dcs5\u0003\u00b8\u00e5p\u0018i\u00d0a?\r+X\u00f11\t\u0089@\u00cb".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ReflectionUtil48.f = var6_12;
        ReflectionUtil48.g = new Integer[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xF83;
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
                throw new RuntimeException("su/catlean/ReflectionUtil48", exception);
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
            ReflectionUtil48.d[n11] = ReflectionUtil48.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil48.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil48" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x20E3;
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
                throw new RuntimeException("su/catlean/ReflectionUtil48", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil48.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil48.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil48" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil48.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil48.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

