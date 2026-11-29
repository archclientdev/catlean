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
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil56 {
    @NotNull
    private final Vec3d b;
    private int I;
    private int p;
    private static int V;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public ReflectionUtil56(@NotNull Vec3d pos, int color, long a10, int age) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)ReflectionUtil56.a("d", (int)9755, (long)(0x8295918B51EF92AL ^ a10))));
        this.b = pos;
        this.I = color;
        this.p = age;
    }

    public ReflectionUtil56(Vec3d vec3d, int n10, int n11, long l10, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x5226B5AAD040L;
        if ((n12 & WatermarkWidget) != 0) {
            n10 = -1;
        }
        if ((n12 & 4) != 0) {
            n11 = 0;
        }
        this(vec3d, n10, l11, n11);
    }

    @NotNull
    public final Vec3d W() {
        return this.b;
    }

    public final int h() {
        return this.I;
    }

    public final void J(int n10) {
        this.I = n10;
    }

    public final int u() {
        return this.p;
    }

    public final void B(int n10) {
        this.p = n10;
    }

    @NotNull
    public final Vec3d q() {
        return this.b;
    }

    public final int Q() {
        return this.I;
    }

    public final int B() {
        return this.p;
    }

    @NotNull
    public final ReflectionUtil56 s(@NotNull Vec3d pos, int color, int age, int a10, byte a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x5767BA644672L;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)ReflectionUtil56.a("d", (int)5502, (long)(0x50155936312C6AFFL ^ l10))));
        return new ReflectionUtil56(pos, color, l11, age);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static ReflectionUtil56 b(ReflectionUtil56 var0, Vec3d var1Fixall, int var2_2, int var3_3, int var4_4, Object var5_5, long var6_6) {
        block17: {
            block16: {
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                EnumHolder135 = (var6_6 = ReflectionUtil56.a ^ var6_6) ^ 44260872886077L;
                                var8_7 = (int)(EnumHolder135 >>> 32);
                                var9_8 = (int)(EnumHolder135 << 32 >>> 56);
                                var10_9 = (int)(EnumHolder135 << 40 >>> 40);
                                var11_10 = ReflectionInterop.a("A", (long)-5700339046651127699L, (long)var6_6);
                                try {
                                    Proxy = var4_4 & 1;
                                    if (var11_10 != false) break block12;
                                    if (Proxy == 0) break block13;
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.b;
                            }
                            Proxy = var4_4 & WatermarkWidget;
                        }
                        try {
                            Internal36 = var11_10;
                            if (var6_6 > 0L) {
                                if (Internal36 != false) break block14;
                                if (Proxy == 0) break block15;
                            }
                            ** GOTO lbl39
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.I;
                    }
                    Proxy = var4_4 & 4;
                }
                try {
                    try {
                        Internal36 = var11_10;
lbl39:
                        // WatermarkWidget sources

                        if (Internal36 != false) break block16;
                        if (Proxy == 0) break block17;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                    Proxy = var0.p;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
            }
            var3_3 = Proxy;
        }
        try {
            ReflectionUtil157 = var0.s(var1Fixall, var2_2, var3_3, var8_7, (byte)var9_8, var10_9);
            if (var6_6 >= 0L && ReflectionInterop.a("A", (long)-5697448416255691388L, (long)var6_6) == null) {
                ReflectionInterop.a("A", (int)(++var11_10), (long)-5702062958870142154L, (long)var6_6);
            }
        }
        catch (NumberFormatException RenderUtil08) {
            throw new NumberFormatException();
        }
        return ReflectionUtil157;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x30845C356A68L;
        int n10 = this.p;
        int n11 = this.I;
        Vec3d vec3d = this.b;
        long cfr_ignored_0 = 0x2CE4FADFF2054497L ^ l10;
        long cfr_ignoredFixall = 0x43B0AE74848B1FFCL ^ l10;
        long cfr_ignored_2 = 0x8F3FCE769C84CA7L ^ l10;
        return "Effect(pos=" + vec3d + ", color=" + n11 + ", age=" + n10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x27C26F05C4FCL;
        int n11 = this.b.hashCode();
        long cfr_ignored_0 = 0x7C191D03A05126D9L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.I);
        long cfr_ignoredFixall = 0x7748D59BCA497BF2L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.p);
        int n12 = 0;
        try {
            n10 = n11;
            if (n12 != 0) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-6696668597270060885L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block29: {
            int n11;
            block27: {
                ReflectionUtil56 fr2;
                int n12;
                block28: {
                    block25: {
                        block26: {
                            Object object;
                            block23: {
                                block24: {
                                    block21: {
                                        block22: {
                                            long l10 = a ^ 0x4CB8F2D1AC38L;
                                            n12 = 0;
                                            try {
                                                try {
                                                    object = this;
                                                    if (n12 != 0) break block21;
                                                    if (object != other) break block22;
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
                                            if (n12 != 0) break block23;
                                            if (object instanceof ReflectionUtil56) break block24;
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
                            fr2 = (ReflectionUtil56)object;
                            try {
                                try {
                                    n10 = Intrinsics.areEqual(this.b, fr2.b);
                                    if (n12 != 0) break block25;
                                    if (n10 != 0) break block26;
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
                        n10 = this.I;
                    }
                    try {
                        try {
                            n11 = fr2.I;
                            if (n12 != 0) break block27;
                            if (n10 == n11) break block28;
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
                    n10 = this.p;
                    if (n12 != 0) break block29;
                    n11 = fr2.p;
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

    public static void A(int n10) {
        V = n10;
    }

    public static int L() {
        return V;
    }

    public static int z() {
        int n10 = ReflectionUtil56.L();
        try {
            if (n10 == 0) {
                return 84;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil56.a(numberFormatException);
        }
        return 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil56.a = KeyCombiner.a(5263649418039394330L, 4823668789156118744L, MethodHandles.lookup().lookupClass()).a(279661587309020L);
                        var20 = ReflectionUtil56.a ^ 15317494296898L;
                        ReflectionUtil56.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)31, (long)1613789629700195725L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "Pz\u00e5\u001f\"\u00c7\u0091\u0010-Z\u00e5\u00003\u0015\u00bb\u00f8/\u00eb\u0087Q\u00bd\u00f9j\u001e\u0093\u00f5,\u009b5\u00d3Q\u00f7\u0010\t\u009a\u00db\u00df\u001a\u00a0\u0007\u00f1\u00c1\u00a9Z\u000b\t\u0081`\u0091 \u00bc\u00d7'*\u00aa\u00da\u00bc\u0098[\u00eb\u00b1\u00029\u00b1N\u00c7\u0017\u00bfca\u00bc\u00f2\u00e1G\u009b\u00f0\u009f$\u00a1\u008e\u0006\u00d4";
                        var17_6 = "Pz\u00e5\u001f\"\u00c7\u0091\u0010-Z\u00e5\u00003\u0015\u00bb\u00f8/\u00eb\u0087Q\u00bd\u00f9j\u001e\u0093\u00f5,\u009b5\u00d3Q\u00f7\u0010\t\u009a\u00db\u00df\u001a\u00a0\u0007\u00f1\u00c1\u00a9Z\u000b\t\u0081`\u0091 \u00bc\u00d7'*\u00aa\u00da\u00bc\u0098[\u00eb\u00b1\u00029\u00b1N\u00c7\u0017\u00bfca\u00bc\u00f2\u00e1G\u009b\u00f0\u009f$\u00a1\u008e\u0006\u00d4".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil56.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00b8g\u0004\u0099F\u0019L\u00e0\u00f9\u0093n\u0095\u00c5\u007fne\u0010\\\u00fa\u00ec\u00b4\u00e4\u0012ky\u00b3\u00fa\u00843k \u00f7X";
                            var17_6 = "\u00b8g\u0004\u0099F\u0019L\u00e0\u00f9\u0093n\u0095\u00c5\u007fne\u0010\\\u00fa\u00ec\u00b4\u00e4\u0012ky\u00b3\u00fa\u00843k \u00f7X".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil56.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                ReflectionUtil56.c = var18_3;
                ReflectionUtil56.d = new String[5];
                ReflectionUtil56.h = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "9\u0082\u00c5\u001f\u00a0\u00ff\u00d62?s`\u00c2\u0018\u009c\u00bc\u00d2";
                var5_15 = "9\u0082\u00c5\u001f\u00a0\u00ff\u00d62?s`\u00c2\u0018\u009c\u00bc\u00d2".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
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
        ReflectionUtil56.f = var6_12;
        ReflectionUtil56.g = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3F46;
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
                throw new RuntimeException("su/catlean/ReflectionUtil56", exception);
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
            ReflectionUtil56.d[n11] = ReflectionUtil56.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil56.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil56" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E3;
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
                throw new RuntimeException("su/catlean/ReflectionUtil56", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil56.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil56.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil56" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil56.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil56.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

