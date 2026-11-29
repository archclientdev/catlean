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
import net.minecraft.entity.decoration.EndCrystalEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class CrystalWrapper {
    @NotNull
    private final EndCrystalEntity F;
    private final boolean L;
    private static String z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public CrystalWrapper(long a10, @NotNull EndCrystalEntity crystal, boolean block) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(crystal, (String)((Object)CrystalWrapper.a("j", (int)30639, (long)(0x29295780C4758C2L ^ a10))));
        this.F = crystal;
        this.L = block;
    }

    public /* synthetic */ f_(EndCrystalEntity endCrystalEntity, long l10, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x45F2BB290D1CL;
        if ((n10 & WatermarkWidget) != 0) {
            bl2 = false;
        }
        this(l11, endCrystalEntity, bl2);
    }

    @NotNull
    public final EndCrystalEntity z() {
        return this.F;
    }

    public final boolean m() {
        return this.L;
    }

    @NotNull
    public final EndCrystalEntity t() {
        return this.F;
    }

    public final boolean f() {
        return this.L;
    }

    @NotNull
    public final CrystalWrapper h(@NotNull EndCrystalEntity crystal, boolean block, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x37269723D565L;
        Intrinsics.checkNotNullParameter(crystal, (String)((Object)CrystalWrapper.a("j", (int)19539, (long)(0x1F394A197B63FAB9L ^ a10))));
        return new CrystalWrapper(l10, crystal, block);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ CrystalWrapper z(CrystalWrapper f_2, EndCrystalEntity endCrystalEntity, boolean bl2, int n10, Object object, long l10) {
        CrystalWrapper f_3;
        boolean bl3;
        long l11;
        long l12;
        block12: {
            boolean bl4;
            block11: {
                CallSite callSite;
                block9: {
                    void var3_4;
                    block10: {
                        l11 = (l12 = a ^ l12) ^ 0x7A589FB81BB7L;
                        callSite = ReflectionInterop.a("A", (long)2962037681947586882L, (long)l12);
                        try {
                            bl4 = var3_4 & 1;
                            if (callSite != null) break block9;
                            if (!bl4) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        endCrystalEntity = f_2.F;
                    }
                    bl4 = var3_4 & WatermarkWidget;
                }
                try {
                    try {
                        if (callSite != null) break block11;
                        if (!bl4) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl4 = f_2.L;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl3 = bl4;
        }
        try {
            f_3 = f_2.h(endCrystalEntity, bl3, l11);
            if (l12 > 0L && ReflectionInterop.a("A", (long)3023199956174449822L, (long)l12) == null) {
                ReflectionInterop.a("A", "XNmYMc", (long)3020536072468452791L, (long)l12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f_3;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1735E7062EBDL;
        long cfr_ignored_0 = 0x20D798A382C64660L ^ l10;
        long cfr_ignoredFixall = 0x48CCCE5B7D55C72FL ^ l10;
        return "CrystalWrapper(crystal=" + this.F + ", block=" + this.L + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x221009836097L;
        int n11 = this.F.hashCode();
        CallSite callSite = ReflectionInterop.a("A", (long)-5958763546597313257L, (long)l10);
        n11 = n11 * (int)e + Boolean.hashCode(this.L);
        try {
            n10 = n11;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-5955273161718206751L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CrystalWrapper f_2;
                CallSite callSite;
                block20: {
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x11C90A69C32DL;
                                        callSite = ReflectionInterop.a("A", (long)1077499375249233581L, (long)l10);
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
                                        if (object instanceof CrystalWrapper) break block19;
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
                        f_2 = (CrystalWrapper)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.F, f_2.F);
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
                    bl2 = this.L;
                }
                try {
                    try {
                        if (callSite != null) break block22;
                        if (bl2 == f_2.L) break block23;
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

    public static void i(String string) {
        z = string;
    }

    public static String V() {
        return z;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    CrystalWrapper.a = KeyCombiner.a(129579877037407003L, 2329864182779465794L, MethodHandles.lookup().lookupClass()).a(82932538751638L);
                    var14 = CrystalWrapper.a ^ 74844598170405L;
                    CrystalWrapper.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", null, (long)4470950986421846608L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[4];
                    var10_4 = 0;
                    var9_5 = "X\u009bI[\u0093&#\u0003\u00ba\u00a8_7ij-\u001c \u0012NSI\u0010\u00b8\u0000YQ->{\u0003\u00b0\f\u00bd\t\u0097\u0018\u00bd\u00e9G\u00d1\u0006\u00a5\u00fcT`&\u00d5 \"";
                    var11_6 = "X\u009bI[\u0093&#\u0003\u00ba\u00a8_7ij-\u001c \u0012NSI\u0010\u00b8\u0000YQ->{\u0003\u00b0\f\u00bd\t\u0097\u0018\u00bd\u00e9G\u00d1\u0006\u00a5\u00fcT`&\u00d5 \"".length();
                    var8_7 = 16;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = CrystalWrapper.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00dd\u00be\u00c8Y~\u0007\u0094!\u0090\u00eb\u00f863\u00c10\u0006\u00e8P\u00f4\u0093\f\u0098\u00fbE\u00e0\u00b0e\u00c8\u0017~q\u0013ml5\u001f$\u000f\u0019\b\u0010\u00cajt\u00d7Gt\u00f0\u00f6d\u00f8(\u00f9\u009aY\u00e8\u00d0";
                        var11_6 = "\u00dd\u00be\u00c8Y~\u0007\u0094!\u0090\u00eb\u00f863\u00c10\u0006\u00e8P\u00f4\u0093\f\u0098\u00fbE\u00e0\u00b0e\u00c8\u0017~q\u0013ml5\u001f$\u000f\u0019\b\u0010\u00cajt\u00d7Gt\u00f0\u00f6d\u00f8(\u00f9\u009aY\u00e8\u00d0".length();
                        var8_7 = 40;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = CrystalWrapper.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            CrystalWrapper.b = var12_3;
            CrystalWrapper.c = new String[4];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -3147317110869837387L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        CrystalWrapper.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x499F;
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
                throw new RuntimeException("su/catlean/CrystalWrapper", exception);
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
            CrystalWrapper.c[n11] = CrystalWrapper.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrystalWrapper.a(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalWrapper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrystalWrapper.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

