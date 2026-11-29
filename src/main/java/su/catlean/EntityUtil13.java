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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil08;
import su.catlean.KeyCombiner;
import su.catlean.InteractUtil;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil13
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil13 m;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil13(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x779B27AE5487L;
        super(l11);
    }

    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a10, boolean attackTick) {
        float f10;
        float f11;
        long l10;
        block11: {
            boolean bl2;
            float f12;
            Rotation qq2;
            Entity entity;
            InteractUtil ml2;
            int n10;
            int n11;
            int n12;
            long l11;
            block12: {
                block13: {
                    boolean bl3;
                    CallSite callSite;
                    long l12;
                    long l13;
                    block9: {
                        long l14;
                        block10: {
                            long l15 = a10;
                            l13 = l15 ^ 0x71E8786C45BL;
                            long l16 = l15 ^ 0x7B34CECC27D7L;
                            l11 = l15 ^ 0x790A1AF439D7L;
                            long l17 = l15 ^ 0x56CAAC31E92EL;
                            l12 = l15 ^ 0xCADAC4A47E9L;
                            l14 = l15 ^ 0x6ABB2B8ED42EL;
                            long l18 = l15 ^ 0x745826CC99FDL;
                            n12 = (int)(l18 >>> 48);
                            n11 = (int)(l18 << 16 >>> 48);
                            n10 = (int)(l18 << 32 >>> 32);
                            l10 = l15 ^ 0x29D342702FDFL;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a10);
                            Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil13.b("b", (int)6069, (long)(0x749065B9BCBBE3C8L ^ a10))));
                            callSite = callSite2;
                            Intrinsics.checkNotNullParameter(currentRotation, (String)((Object)EntityUtil13.b("b", (int)4893, (long)(0xEBC9AFB91436762L ^ a10))));
                            Vec3d vec3d = this.V(l16, target);
                            double d10 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(vec3d.z - Mc.f(l17).getZ(), vec3d.x - Mc.f(l17).getX())) - (double)90.0f - (double)currentRotation.M()));
                            double d11 = -Math.toDegrees(Math.atan2(vec3d.y - Mc.f((long)l17).getEyePos().y, Math.hypot(vec3d.x - Mc.f(l17).getX(), vec3d.z - Mc.f(l17).getZ()))) - (double)currentRotation.C();
                            f11 = currentRotation.M() + (float)d10;
                            f10 = currentRotation.C() + (float)d11 + (float)Math.sin(d10);
                            try {
                                bl3 = attackTick;
                                if (callSite != null) break block9;
                                if (bl3) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f11 = Mc.f(l17).getYaw();
                            f10 = Mc.f(l17).getPitch();
                        }
                        bl3 = Aura.B.hN(l14);
                    }
                    try {
                        try {
                            if (!bl3) break block11;
                            ml2 = InteractUtil.j;
                            Entity entity2 = Aura.B.hL();
                            entity = entity2;
                            Intrinsics.checkNotNull(entity2);
                            qq2 = currentRotation;
                            f12 = Aura.B.ho(l12);
                            bl2 = Aura.B.m(l13);
                            if (callSite != null) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (bl2) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = true;
                    break block12;
                }
                bl2 = false;
            }
            boolean bl4 = bl2;
            float f13 = f12;
            Rotation qq3 = qq2;
            try {
                if (ml2.G(entity, l11, qq3, f13, bl4)) {
                    return new Rotation(Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getCamera().getYaw(), Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getCamera().getPitch(), l10, false, null, (int)EntityUtil13.c("a", (int)8547, (long)(0x71854B20B122767BL ^ a10)), null);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return new Rotation(f11, f10, l10, false, null, (int)EntityUtil13.c("a", (int)18029, (long)(0x3986BD27E0C11174L ^ a10)), null);
    }

    @Override
    public boolean w() {
        return false;
    }

    @Override
    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        long l10 = a10 ^ 0x2DFE62FDCEF9L;
        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil13.b("b", (int)22158, (long)(0x213A8FAC95548527L ^ a10))));
        Box box = target.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(box, (String)((Object)EntityUtil13.b("b", (int)5838, (long)(0x2F28C3E809234565L ^ a10))));
        Box box2 = box;
        return new Vec3d(RangesKt.coerceIn(Mc.f((long)l10).getEyePos().x, box2.minX, box2.maxX), RangesKt.coerceIn(Mc.f((long)l10).getEyePos().y, box2.minY, box2.maxY), RangesKt.coerceIn(Mc.f((long)l10).getEyePos().z, box2.minZ, box2.maxZ));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EntityUtil13.a = KeyCombiner.a(1200801769970696798L, 4204427932770920374L, MethodHandles.lookup().lookupClass()).a(116761740884084L);
                        var20 = EntityUtil13.a ^ 96776641437868L;
                        var22Fixall = var20 ^ 44946709398325L;
                        EntityUtil13.d = new HashMap<K, V>(13);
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
                        var18_4 = new String[4];
                        var16_5 = 0;
                        var15_6 = "\u00e4=\u0002\u00e2!\u00aa(0\fM\u00f89;\u008f\u0094\u0004(u%'\u00a8\u0086 \u009ek\u000f\u00bf9\u00b4\u009cH{\u00dd<\u00b3hu\u00f8\u0089+3\u008a\fsq\u00f8\u001e\n\u00a5a\u009c\u00ef\u008e\u00cb\u00b2\u0019\\";
                        var17_7 = "\u00e4=\u0002\u00e2!\u00aa(0\fM\u00f89;\u008f\u0094\u0004(u%'\u00a8\u0086 \u009ek\u000f\u00bf9\u00b4\u009cH{\u00dd<\u00b3hu\u00f8\u0089+3\u008a\fsq\u00f8\u001e\n\u00a5a\u009c\u00ef\u008e\u00cb\u00b2\u0019\\".length();
                        var14_8 = 16;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil13.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u00f5\u0004uMP\u0005V\u0002H\u00da\u0094\u00f64\u0083\u00976\u00ac7`W\u00c8kq2<\u0088\u0015\u00ea\u00ab<\u0082\u0099\u0010\u0003\u00f2\u001c\u00d9&G\u008e\u00c7\u00edc\u00dd\u00d7\u008a\u00fbV\u00b0";
                            var17_7 = "\u00f5\u0004uMP\u0005V\u0002H\u00da\u0094\u00f64\u0083\u00976\u00ac7`W\u00c8kq2<\u0088\u0015\u00ea\u00ab<\u0082\u0099\u0010\u0003\u00f2\u001c\u00d9&G\u008e\u00c7\u00edc\u00dd\u00d7\u008a\u00fbV\u00b0".length();
                            var14_8 = 32;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil13.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                EntityUtil13.b = var18_4;
                EntityUtil13.c = new String[4];
                EntityUtil13.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[WatermarkWidget];
                var3_14 = 0;
                var4_15 = "\u0001\u00daUJ\u00d2V\u007fQN\u00e1\u00a7\u0085Q@\u0004\u0083";
                var5_16 = "\u0001\u00daUJ\u00d2V\u007fQN\u00e1\u00a7\u0085Q@\u0004\u0083".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        EntityUtil13.e = var6_13;
        EntityUtil13.f = new Integer[WatermarkWidget];
        EntityUtil13.m = new EntityUtil13(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1F59;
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
                throw new RuntimeException("su/catlean/EntityUtil13", exception);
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
            EntityUtil13.c[n11] = EntityUtil13.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil13.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C3C;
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
                throw new RuntimeException("su/catlean/EntityUtil13", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil13.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil13.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil13.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil13.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

