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
import kotlin.ranges.RangesKt;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil08;
import su.catlean.KeyCombiner;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil06
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil06 l;
    private static int P;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil06(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x21DA17C9E66CL;
        super(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a, boolean attackTick) {
        block29: {
            block26: {
                block27: {
                    block28: {
                        block24: {
                            block25: {
                                block21: {
                                    block22: {
                                        block23: {
                                            EnumHolder135 = a;
                                            var6_5 = EnumHolder135 ^ 95428472334638L;
                                            var8_6 = EnumHolder135 ^ 135466738001879L;
                                            var10_7 = EnumHolder135 ^ 45987329486815L;
                                            var12_8 = EnumHolder135 ^ 24489331131451L;
                                            var14_9 = EnumHolder135 ^ 122339412829756L;
                                            Proxy = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                                            Intrinsics.checkNotNullParameter(target, (String)EntityUtil06.b("x", (int)5127, (long)(1549545073964908660L ^ a)));
                                            Intrinsics.checkNotNullParameter(currentRotation, (String)EntityUtil06.b("x", (int)10936, (long)(884836210460081866L ^ a)));
                                            var16_10 = Proxy;
                                            try {
                                                try {
                                                    try {
                                                        ShaderManager = attackTick;
                                                        if (var16_10 != null) break block21;
                                                        if (ShaderManager != 0) {
                                                        }
                                                        ** GOTO lbl46
                                                    }
                                                    catch (NumberFormatException Internal36) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ShaderManager = (int)Aura.B.y(var12_8);
                                                    if (var16_10 != null) break block22;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                if (ShaderManager == 0) break block23;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            ShaderManager = 1;
                                            break block22;
                                        }
                                        ShaderManager = 4;
                                    }
                                    try {
                                        if (a <= 0L) break block21;
                                        EntityUtil06.P = ShaderManager;
                                        if (var16_10 == null) break block24;
lbl46:
                                        // WatermarkWidget sources

                                        ShaderManager = EntityUtil06.P;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (var16_10 != null) break block25;
                                    if (ShaderManager <= 0) break block24;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                ShaderManager = EntityUtil06.P;
                            }
                            var17_11 = ShaderManager;
                            EntityUtil06.P = var17_11 + -1;
                        }
                        var17_12 = this.V(var8_6, target);
                        var18_13 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(var17_12.z - Mc.f(var6_5).getZ(), var17_12.x - Mc.f(var6_5).getX())) - (double)EntityUtil06.c("a", (int)10542, (long)(7369957493113775801L ^ a)) - (double)currentRotation.M()));
                        var20_14 = -Math.toDegrees(Math.atan2(var17_12.y - (Aura.B.W((long)var14_9, (Entity)((Entity)Mc.f((long)var6_5))).y + (double)Mc.f(var6_5).getEyeHeight(Mc.f(var6_5).getPose())), Math.hypot(var17_12.x - Mc.f(var6_5).getX(), var17_12.z - Mc.f(var6_5).getZ()))) - (double)currentRotation.C();
                        try {
                            RenderUtil08 = Mc.f(var6_5).isGliding() == false ? RangesKt.coerceAtLeast(Math.abs(var18_13 / 1.5), 35.0) : 180.0;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        var22_15 = RenderUtil08;
                        try {
                            try {
                                try {
                                    if (Mc.f(var6_5).isGliding()) break block26;
                                    v10 = Math.max(Math.abs(var20_14) - 15.0, 0.0);
                                    v11 = WatermarkWidget.0;
                                    if (var16_10 != null) break block27;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                v10 = v10 / v11;
                                if (Mc.f((long)var6_5).age % EntityUtil06.c("a", (int)2131, (long)(2837175038738745287L ^ a)) != 0) break block28;
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                            v11 = WatermarkWidget.0 * Math.random();
                            break block27;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    v11 = 0.0;
                }
                v15 = v10 + v11;
                break block29;
            }
            v15 = 90.0;
        }
        var24_16 = v15;
        var26_17 = (double)currentRotation.M() + RangesKt.coerceIn(var18_13, -var22_15, var22_15);
        var28_18 = (double)currentRotation.C() + RangesKt.coerceIn(var20_14, -var24_16, var24_16) + Math.sin(var18_13);
        try {
            v16 = EntityUtil06.P > 0 ? new Rotation((float)var26_17, (float)var28_18, var10_7, false, null, (int)EntityUtil06.c("a", (int)31193, (long)(5199018464225801807L ^ a)), null) : new Rotation(Mc.f(var6_5).getYaw(), Mc.f(var6_5).getPitch(), var10_7, false, null, (int)EntityUtil06.c("a", (int)15643, (long)(3498630511983030926L ^ a)), null);
        }
        catch (NumberFormatException v17) {
            throw new NumberFormatException();
        }
        return v16;
    }

    @Override
    public boolean w() {
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil06.a = KeyCombiner.a(5888067149175482246L, 7308296414118233776L, MethodHandles.lookup().lookupClass()).a(101289175131503L);
                    var20 = EntityUtil06.a ^ 129447336745870L;
                    var22Fixall = var20 ^ 91388701149948L;
                    EntityUtil06.d = new HashMap<K, V>(13);
                    var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var20 >>> 56);
                    for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                    }
                    var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var18_4 = new String[WatermarkWidget];
                    var16_5 = 0;
                    var15_6 = "\u008dP\u00db\u00e8\u00d5mv`^-\u0093\u00e0\u00a6\u00ffch\u0018\u0094\u009b\u008c\u00e2\u0091\u00c4\u00f4Om\u00e4\u0019\u0096\u0089\u0013\u008al\u00d2R+\u00dftN9Q";
                    var17_7 = "\u008dP\u00db\u00e8\u00d5mv`^-\u0093\u00e0\u00a6\u00ffch\u0018\u0094\u009b\u008c\u00e2\u0091\u00c4\u00f4Om\u00e4\u0019\u0096\u0089\u0013\u008al\u00d2R+\u00dftN9Q".length();
                    var14_8 = 16;
                    var13_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl24:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = EntityUtil06.b(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(Internal36, Internal36 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                EntityUtil06.b = var18_4;
                EntityUtil06.c = new String[WatermarkWidget];
                EntityUtil06.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[4];
                var3_14 = 0;
                var4_15 = "\u00e0x\u00a4\u00b7\u0086<t;\u00adh%\u00dd\u00de\u0011\u0094\u00f3";
                var5_16 = "\u00e0x\u00a4\u00b7\u0086<t;\u00adh%\u00dd\u00de\u0011\u0094\u00f3".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_13;
                    RenderUtil08 = var3_14++;
                    ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl60:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u00b1\u00ee\u0094\u00fd\u00d76\u0005\u00b2I\u0019\u0001\u00ca\u00e2\r\u00d5\u0087";
                    var5_16 = "\u00b1\u00ee\u0094\u00fd\u00d76\u0005\u00b2I\u0019\u0001\u00ca\u00e2\r\u00d5\u0087".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_13;
                        RenderUtil08 = var3_14++;
                        ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    break block14;
                    break;
                }
            }
            var8_19 = ItemUtil10;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl86:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil06.e = var6_13;
        EntityUtil06.f = new Integer[4];
        EntityUtil06.l = new EntityUtil06(var22Fixall);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F57;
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
                throw new RuntimeException("su/catlean/EntityUtil06", exception);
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
            EntityUtil06.c[n11] = EntityUtil06.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil06.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x24B0;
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
                throw new RuntimeException("su/catlean/EntityUtil06", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil06.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil06.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil06.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil06.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

