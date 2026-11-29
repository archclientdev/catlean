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
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

final class ReflectionUtil146 {
    @NotNull
    private final Vec3d w;
    @NotNull
    private final ClickGuiState A;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long f;

    public ReflectionUtil146(@NotNull Vec3d vec, long a10, @NotNull ClickGuiState animation) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(vec, (String)((Object)ReflectionUtil146.a("i", (int)22305, (long)(0x7034BB312211DEE0L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil146.a("i", (int)8356, (long)(0x169CE133BEF2A966L ^ a10))));
        this.w = vec;
        this.A = animation;
    }

    public /* synthetic */ uc(Vec3d vec3d, ClickGuiState aa2, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x162E4FD86615L;
        long l13 = l11 ^ 0x17D51042F227L;
        int n11 = (int)(l13 >>> 48);
        int n12 = (int)(l13 << 16 >>> 48);
        int n13 = (int)(l13 << 32 >>> 32);
        if ((n10 & WatermarkWidget) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_QUINT, f, (short)n11, (short)n12, n13);
        }
        this(vec3d, l12, aa2);
    }

    @NotNull
    public final Vec3d c() {
        return this.w;
    }

    @NotNull
    public final ClickGuiState H() {
        return this.A;
    }

    @NotNull
    public final Vec3d X() {
        return this.w;
    }

    @NotNull
    public final ClickGuiState g() {
        return this.A;
    }

    @NotNull
    public final ReflectionUtil146 W(@NotNull Vec3d vec, @NotNull ClickGuiState animation, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x3360F843A1CFL;
        Intrinsics.checkNotNullParameter(vec, (String)((Object)ReflectionUtil146.a("i", (int)16159, (long)(0x488726F1914C0896L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil146.a("i", (int)27773, (long)(0x16A4D6C3658ADBF7L ^ a10))));
        return new ReflectionUtil146(vec, l10, animation);
    }

    public static /* synthetic */ ReflectionUtil146 u(ReflectionUtil146 uc2, Vec3d vec3d, ClickGuiState aa2, int n10, long l10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x3E7EAEE9433L;
                CallSite callSite = ReflectionInterop.a("A", (long)-7815388444634232925L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                vec3d = uc2.w;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            aa2 = uc2.A;
        }
        return uc2.W(vec3d, aa2, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x57C28A90C880L;
        long cfr_ignored_0 = 0x758AD785A64DE59L ^ l10;
        long cfr_ignoredFixall = 0x78236220C056BFD7L ^ l10;
        return "Hit(vec=" + this.w + ", animation=" + this.A + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x636A59949148L;
        int n10 = this.w.hashCode();
        n10 = n10 * (int)e + this.A.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    ReflectionUtil146 uc2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x3768AC48D537L;
                                        callSite = ReflectionInterop.a("A", (long)-3758959021692870660L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite != null) break block16;
                                                if (object != other) break block17;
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
                                        if (callSite != null) break block18;
                                        if (object instanceof ReflectionUtil146) break block19;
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
                        uc2 = (ReflectionUtil146)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.w, uc2.w);
                                if (callSite != null) break block20;
                                if (bl2) break block21;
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
                    bl2 = Intrinsics.areEqual(this.A, uc2.A);
                }
                try {
                    try {
                        if (callSite != null) break block22;
                        if (bl2) break block23;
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
        block17: {
            block16: {
                block15: {
                    block14: {
                        ReflectionUtil146.a = KeyCombiner.a(1553032666904543277L, 5095364284505924644L, MethodHandles.lookup().lookupClass()).a(152295800910237L);
                        ReflectionUtil146.d = new HashMap<K, V>(13);
                        var10 = ReflectionUtil146.a ^ 72837077356506L;
                        var12Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var10 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var13_2] = (byte)(var10 << var13_2 * 8 >>> 56);
                        }
                        var12Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var19_3 = new String[6];
                        var17_4 = 0;
                        var16_5 = "\u0099\u00c2\u00a6E\u00b6\t3md\u00f3\u00ab\u00deJ\u0097\u0095\u0093\r2>\u00d1O\"RC\u0010\u0012\u00cc!J\u00c9\u009f\u00cf\u0085\u00ad\u0005\u0090\u0083]\u00ect\u00f2\u0018\u00d9\u00a6f]\u00bc\u00ff\u008dk\u0013\u00ef#\u0091\u00a6\u00ea\u00b4\u00e7\u008b\u009f;\t\u0019\u008b\u00cb\u00f4\u0010\u00e9\\X$\u00ce^ghDZ\u00d2Mg\u00feY)";
                        var18_6 = "\u0099\u00c2\u00a6E\u00b6\t3md\u00f3\u00ab\u00deJ\u0097\u0095\u0093\r2>\u00d1O\"RC\u0010\u0012\u00cc!J\u00c9\u009f\u00cf\u0085\u00ad\u0005\u0090\u0083]\u00ect\u00f2\u0018\u00d9\u00a6f]\u00bc\u00ff\u008dk\u0013\u00ef#\u0091\u00a6\u00ea\u00b4\u00e7\u008b\u009f;\t\u0019\u008b\u00cb\u00f4\u0010\u00e9\\X$\u00ce^ghDZ\u00d2Mg\u00feY)".length();
                        var15_7 = 24;
                        var14_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_8;
                            ReflectionUtil156 = var16_5.substring(Internal36, Internal36 + var15_7);
                            EnumHolder136 = -1;
                            break block14;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = ReflectionUtil146.a(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "\u00b5\u00c3\u00a8\u0096-\u00e7\u009d_\u00dfj9K\u00c4y\u00d3\u00ce\u0006Z\u0003v1\f\u00e37;\u001bE\u0099=\u0010\u000f) \u0001\u00c2+\u00fbG\u000egW&\u00c83\u00f8\u0015\u00b0\u00c19\u0085-\u00eb\u00f8\u0017\u00d5w&\u00db;\u00a4\u00c4\u0081\u00de{g";
                            var18_6 = "\u00b5\u00c3\u00a8\u0096-\u00e7\u009d_\u00dfj9K\u00c4y\u00d3\u00ce\u0006Z\u0003v1\f\u00e37;\u001bE\u0099=\u0010\u000f) \u0001\u00c2+\u00fbG\u000egW&\u00c83\u00f8\u0015\u00b0\u00c19\u0085-\u00eb\u00f8\u0017\u00d5w&\u00db;\u00a4\u00c4\u0081\u00de{g".length();
                            var15_7 = 32;
                            var14_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_8;
                                ReflectionUtil156 = var16_5.substring(EnumHolder137, EnumHolder137 + var15_7);
                                EnumHolder136 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = ReflectionUtil146.a(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var20_9 = var12Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ReflectionUtil146.b = var19_3;
                ReflectionUtil146.c = new String[6];
                var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var10 >>> 56);
                for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var6_11] = (byte)(var10 << var6_11 * 8 >>> 56);
                }
                break block16;
lbl65:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
            var7_12 = 3236565167422697463L;
            var9_13 = var5_10.doFinal(new byte[]{(byte)(var7_12 >>> 56), (byte)(var7_12 >>> 48), (byte)(var7_12 >>> 40), (byte)(var7_12 >>> 32), (byte)(var7_12 >>> 24), (byte)(var7_12 >>> 16), (byte)(var7_12 >>> 8), (byte)var7_12});
            ** while (true)
            ReflectionUtil146.e = ((long)var9_13[0] & 255L) << 56 | ((long)var9_13[1] & 255L) << 48 | ((long)var9_13[WatermarkWidget] & 255L) << 40 | ((long)var9_13[3] & 255L) << 32 | ((long)var9_13[4] & 255L) << 24 | ((long)var9_13[5] & 255L) << 16 | ((long)var9_13[6] & 255L) << 8 | (long)var9_13[7] & 255L;
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var10 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v12 = v12;
                v12[var1_15] = (byte)(var10 << var1_15 * 8 >>> 56);
            }
            break block17;
lbl86:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var2_16 = 2747292310991637384L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        ReflectionUtil146.f = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[WatermarkWidget] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2ED3;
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
                throw new RuntimeException("su/catlean/ReflectionUtil146", exception);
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
            ReflectionUtil146.c[n11] = ReflectionUtil146.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil146.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil146" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil146.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

