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
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.EntityUtil08;
import su.catlean.KeyCombiner;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil11
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil11 p;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil11(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x4750F5A32264L;
        super(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a, boolean attackTick) {
        block11: {
            block10: {
                block9: {
                    EnumHolder135 = a;
                    var6_5 = EnumHolder135 ^ 135466738001879L;
                    var8_6 = EnumHolder135 ^ 95428472334638L;
                    var10_7 = EnumHolder135 ^ 45987329486815L;
                    var12_8 = EnumHolder135 ^ 67487019729257L;
                    Proxy = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                    Intrinsics.checkNotNullParameter(target, (String)EntityUtil11.b("m", (int)16028, (long)(1659006151056544728L ^ a)));
                    var14_9 = Proxy;
                    Intrinsics.checkNotNullParameter(currentRotation, (String)EntityUtil11.b("m", (int)7787, (long)(6172455938214064941L ^ a)));
                    var15_10 = this.V(var6_5, target);
                    var16_11 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(var15_10.z - Mc.f(var8_6).getZ(), var15_10.x - Mc.f(var8_6).getX())) - (double)EntityUtil11.c("b", (int)16951, (long)(9211879526414565198L ^ a)) - (double)currentRotation.M()));
                    var18_12 = -Math.toDegrees(Math.atan2(var15_10.y - (EntityUtil03.R((long)var12_8, (Entity)((Entity)Mc.f((long)var8_6))).y + (double)Mc.f(var8_6).getEyeHeight(Mc.f(var8_6).getPose())), Math.hypot(var15_10.x - Mc.f(var8_6).getX(), var15_10.z - Mc.f(var8_6).getZ()))) - (double)currentRotation.C();
                    try {
                        ShaderManager = Mc.f(var8_6).isGliding() != false ? 360.0 : 360.0;
                    }
                    catch (NumberFormatException Internal36) {
                        throw new NumberFormatException();
                    }
                    var20_13 = ShaderManager;
                    try {
                        try {
                            ReflectionUtil156 = attackTick;
                            if (a < 0L || var14_9 != null) break block9;
                            if (!ReflectionUtil156) {
                            }
                            ** GOTO lbl42
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil156 = Mc.f(var8_6).isGliding();
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!ReflectionUtil156) break block10;
lbl42:
                    // WatermarkWidget sources

                    ReflectionUtil157 = 180.0;
                    break block11;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
            }
            ReflectionUtil157 = 180.0;
        }
        var22_14 = ReflectionUtil157;
        var24_15 = (double)currentRotation.M() + Math.clamp(var16_11, -var20_13, var20_13);
        var26_16 = (double)currentRotation.C() + Math.clamp(var18_12, -var22_14, var22_14) + Math.sin(Math.toRadians(var16_11));
        return new Rotation((float)var24_15, (float)var26_16, var10_7, false, null, (int)EntityUtil11.c("b", (int)17067, (long)(1915035682407071699L ^ a)), null);
    }

    @Override
    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        ClientPlayerEntity clientPlayerEntity;
        long l10;
        block4: {
            block5: {
                l10 = a10 ^ 0x2DFE62FDCEF9L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3653764760920990018L, (long)a10);
                Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil11.b("m", (int)654, (long)(0x51E821551F77481CL ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        clientPlayerEntity = Mc.f(l10);
                        if (callSite2 != null) break block4;
                        if (!clientPlayerEntity.isGliding()) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Vec3d vec3d = target.getEyePos();
                    Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil11.b("m", (int)28359, (long)(0x6BB3C4E007B2453L ^ a10))));
                    return vec3d;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity = target;
        }
        Box box = clientPlayerEntity.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(box, (String)((Object)EntityUtil11.b("m", (int)21290, (long)(0x23D5967BCE4099BAL ^ a10))));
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
                        EntityUtil11.a = KeyCombiner.a(3444889460642825296L, 1447637692085573097L, MethodHandles.lookup().lookupClass()).a(272002929495940L);
                        var20 = EntityUtil11.a ^ 46517629288436L;
                        var22Fixall = var20 ^ 116964864928398L;
                        EntityUtil11.d = new HashMap<K, V>(13);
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
                        var18_4 = new String[5];
                        var16_5 = 0;
                        var15_6 = "\u00e3K\u00fe$\u00f0;\u00f29\u00fe\u00af\u00d1\u000e\u00b4\u00f2\u0016\b%\u00d5\u0093V(/\u00a1\u00a6\u0092\u00ae\u00a6k\u009bc\u00e6\u00d0\u001a\u00b9\u00b2_\u00ae0\u00980\u0018Z\u0006\u00a1\u00dc\u00eb`d\u00aa\u009c\u00ef\u0007L\u00ecf\u00c88\u00e2\u00c5\u00b2TU\u0018\u0084\u0085\u0010\u009c\u00c9>B\u009c\u0099\u00d8\u00de+\u00e1\u00d3\u00f4z\u0095\u00adO";
                        var17_7 = "\u00e3K\u00fe$\u00f0;\u00f29\u00fe\u00af\u00d1\u000e\u00b4\u00f2\u0016\b%\u00d5\u0093V(/\u00a1\u00a6\u0092\u00ae\u00a6k\u009bc\u00e6\u00d0\u001a\u00b9\u00b2_\u00ae0\u00980\u0018Z\u0006\u00a1\u00dc\u00eb`d\u00aa\u009c\u00ef\u0007L\u00ecf\u00c88\u00e2\u00c5\u00b2TU\u0018\u0084\u0085\u0010\u009c\u00c9>B\u009c\u0099\u00d8\u00de+\u00e1\u00d3\u00f4z\u0095\u00adO".length();
                        var14_8 = 40;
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
                            var18_4[var16_5++] = EntityUtil11.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u0080\u00d2\u00ce\u00cf\u00ac\u00fe/\u00de}\u00d0-a\u00e8}\u00a69(-\u00fdG\u00ef\u0093M\u001c\u00b66\u0003|F\u008c\u00c0\u00ca\u00e3\u001dZR\u00f0\u00b1\u000f\u0012\u00fd\u00e5\u00ef4L\u00d2p\u00ca\u00dc)\u00fa\u0084(\u0097\u0080wt";
                            var17_7 = "\u0080\u00d2\u00ce\u00cf\u00ac\u00fe/\u00de}\u00d0-a\u00e8}\u00a69(-\u00fdG\u00ef\u0093M\u001c\u00b66\u0003|F\u008c\u00c0\u00ca\u00e3\u001dZR\u00f0\u00b1\u000f\u0012\u00fd\u00e5\u00ef4L\u00d2p\u00ca\u00dc)\u00fa\u0084(\u0097\u0080wt".length();
                            var14_8 = 16;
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
                            var18_4[var16_5++] = EntityUtil11.b(var19_10).intern();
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
                EntityUtil11.b = var18_4;
                EntityUtil11.c = new String[5];
                EntityUtil11.g = new HashMap<K, V>(13);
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
                var4_15 = "7\u0007yV(\u00e3\u00a2\u00b0\u0017\u00ad\u00e4\u0099\u00cd'F\u00d1";
                var5_16 = "7\u0007yV(\u00e3\u00a2\u00b0\u0017\u00ad\u00e4\u0099\u00cd'F\u00d1".length();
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
        EntityUtil11.e = var6_13;
        EntityUtil11.f = new Integer[WatermarkWidget];
        EntityUtil11.p = new EntityUtil11(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x663;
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
                throw new RuntimeException("su/catlean/EntityUtil11", exception);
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
            EntityUtil11.c[n11] = EntityUtil11.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil11.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x165D;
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
                throw new RuntimeException("su/catlean/EntityUtil11", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil11.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil11.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil11.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil11.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

