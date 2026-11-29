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
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil119 {
    @NotNull
    private Object D;
    @Nullable
    private String X;
    @Nullable
    private String r;
    @Nullable
    private Pair o;
    @Nullable
    private Pair q;
    @Nullable
    private Pair w;
    @Nullable
    private Pair z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil119(@NotNull Object draftId, @Nullable String details, @Nullable String state, long a10, @Nullable Pair largeImage, @Nullable Pair smallImage, @Nullable Pair button1, @Nullable Pair buttoPhaseWidget) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(draftId, (String)((Object)ReflectionUtil119.a("y", (int)5369, (long)(0x1A911C704090BA02L ^ a10))));
        this.D = draftId;
        this.X = details;
        this.r = state;
        this.o = largeImage;
        this.q = smallImage;
        this.w = button1;
        this.z = buttoPhaseWidget;
    }

    public /* synthetic */ qt(Object object, String string, String string2, Pair pair, Pair pair2, Pair pair3, Pair pair4, long l10, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x3649622EFCDFL;
        CallSite callSite = ReflectionInterop.a("A", (long)-6664373539802965475L, (long)l10);
        if ((n10 & 1) != 0) {
            object = 0;
        }
        if ((n10 & WatermarkWidget) != 0) {
            string = null;
        }
        if ((n10 & 4) != 0) {
            string2 = null;
        }
        if ((n10 & ReflectionUtil119.b("c", (int)30064, (long)(0x48F1660B2890098AL ^ l10))) != 0) {
            pair = null;
        }
        if ((n10 & ReflectionUtil119.b("c", (int)3019, (long)(0x47F60CA3AA90F736L ^ l10))) != 0) {
            pair2 = null;
        }
        if ((n10 & ReflectionUtil119.b("c", (int)5331, (long)(0x13BD4E2C209B682AL ^ l10))) != 0) {
            pair3 = null;
        }
        if ((n10 & ReflectionUtil119.b("c", (int)28751, (long)(0x5307E9728E2A8CB4L ^ l10))) != 0) {
            pair4 = null;
        }
        this(object, string, string2, l11, pair, pair2, pair3, pair4);
        if (callSite == null) {
            ReflectionInterop.a("A", (Object)new int[5], (long)-6747041012126096922L, (long)l10);
        }
    }

    @NotNull
    public final Object b() {
        return this.D;
    }

    public final void m(@NotNull Object object, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(object, (String)((Object)ReflectionUtil119.a("y", (int)21985, (long)(0x60619580B5B6EE7BL ^ a10))));
        this.D = object;
    }

    @Nullable
    public final String M() {
        return this.X;
    }

    public final void p(@Nullable String string) {
        this.X = string;
    }

    @Nullable
    public final String x() {
        return this.r;
    }

    public final void y(@Nullable String string) {
        this.r = string;
    }

    @Nullable
    public final Pair Q() {
        return this.o;
    }

    public final void G(@Nullable Pair pair) {
        this.o = pair;
    }

    @Nullable
    public final Pair l() {
        return this.q;
    }

    public final void n(@Nullable Pair pair) {
        this.q = pair;
    }

    @Nullable
    public final Pair O() {
        return this.w;
    }

    public final void z(@Nullable Pair pair) {
        this.w = pair;
    }

    @Nullable
    public final Pair q() {
        return this.z;
    }

    public final void O(@Nullable Pair pair) {
        this.z = pair;
    }

    public ReflectionUtil119(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x649C9F2C9BD5L;
        this(null, null, null, null, null, null, null, l11, (int)ReflectionUtil119.b("c", (int)30473, (long)(0x2EE5AC28CC986DD0L ^ l10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil119.a = KeyCombiner.a(6265714268811740916L, 46210460357064888L, MethodHandles.lookup().lookupClass()).a(63336425263824L);
                    ReflectionUtil119.d = new HashMap<K, V>(13);
                    var11 = ReflectionUtil119.a ^ 54664849332556L;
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
                    var20_3 = new String[WatermarkWidget];
                    var18_4 = 0;
                    var17_5 = "\u00ac\u00a5v\u008e1\u00e5\u00c0\u00a7\u0084\u0090X:G\u000f\u00b6\u0000\u0010\u009c\u00b2\u00f5\u007f3\u00c8\nZB\u000b`\u00dc\u0012\u0095\r*";
                    var19_6 = "\u00ac\u00a5v\u008e1\u00e5\u00c0\u00a7\u0084\u0090X:G\u000f\u00b6\u0000\u0010\u009c\u00b2\u00f5\u007f3\u00c8\nZB\u000b`\u00dc\u0012\u0095\r*".length();
                    var16_7 = 16;
                    var15_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl22:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = ReflectionUtil119.a(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var15_8;
                    var21_9 = var13Fixall.doFinal(var17_5.substring(Internal36, Internal36 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                ReflectionUtil119.b = var20_3;
                ReflectionUtil119.c = new String[WatermarkWidget];
                ReflectionUtil119.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u0016(\u001e\u00d1\u00c4X\u0096g-H-\u0085co\u00b5\u0015\u0002,E\InventoryManager;H\u00f4";
                var5_15 = "\u0016(\u001e\u00d1\u00c4X\u0096g-H-\u0085co\u00b5\u0015\u0002,E\InventoryManager;H\u00f4".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_12;
                    RenderUtil08 = var3_13++;
                    ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl58:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "f\u00fa\u0084\u0007t\u008a\u00ef\u0097\u00dcu\u00c8\u0006\u00e4\u0011\u0011\u008c";
                    var5_15 = "f\u00fa\u0084\u0007t\u008a\u00ef\u0097\u00dcu\u00c8\u0006\u00e4\u0011\u0011\u008c".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_12;
                        RenderUtil08 = var3_13++;
                        ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl71:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = ItemUtil10;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl84:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil119.e = var6_12;
        ReflectionUtil119.f = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xCA0;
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
                throw new RuntimeException("su/catlean/ReflectionUtil119", exception);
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
            ReflectionUtil119.c[n11] = ReflectionUtil119.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil119.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil119" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5F88;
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
                throw new RuntimeException("su/catlean/ReflectionUtil119", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil119.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil119.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil119" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil119.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil119.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

