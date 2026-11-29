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
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.EntityUtil08;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil15
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil15 y;
    private static int g;
    @NotNull
    private static Rotation n;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map i;

    private EntityUtil15(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x5B7849DD380CL;
        super(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a, boolean attackTick) {
        block26: {
            block25: {
                block27: {
                    block24: {
                        block23: {
                            block21: {
                                block22: {
                                    block19: {
                                        block20: {
                                            EnumHolder135 = a;
                                            var6_5 = EnumHolder135 ^ 127830195901789L;
                                            var8_6 = EnumHolder135 ^ 95428472334638L;
                                            var10_7 = EnumHolder135 ^ 6810289801789L;
                                            var12_8 = EnumHolder135 ^ 13940059424745L;
                                            Proxy = EnumHolder135 ^ 127921956887037L;
                                            var14_9 = (int)(Proxy >>> 48);
                                            var15_10 = (int)(Proxy << 16 >>> 48);
                                            var16_11 = (int)(Proxy << 32 >>> 32);
                                            var17_12 = EnumHolder135 ^ 45987329486815L;
                                            var19_13 = EnumHolder135 ^ 135466738001879L;
                                            var21_14 = EnumHolder135 ^ 67487019729257L;
                                            ShaderManager = EnumHolder135 ^ 97360978782175L;
                                            var23_15 = (int)(ShaderManager >>> 48);
                                            var24_16 = (int)(ShaderManager << 16 >>> 48);
                                            var25_17 = (int)(ShaderManager << 32 >>> 32);
                                            Internal36 = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                                            Intrinsics.checkNotNullParameter(target, (String)EntityUtil15.b("k", (int)22997, (long)(1621232046574593973L ^ a)));
                                            Intrinsics.checkNotNullParameter(currentRotation, (String)EntityUtil15.b("k", (int)26077, (long)(1025916311542979518L ^ a)));
                                            var26_18 = Internal36;
                                            var27_19 = EntityUtil15.g;
                                            EntityUtil15.g = var27_19 + 1;
                                            var27_20 = this.V(var19_13, target);
                                            var28_21 = 0.0f;
                                            var29_22 = this.l(false, var6_5) + EntityUtil15.ReflectionUtil98.C();
                                            try {
                                                try {
                                                    try {
                                                        ReflectionUtil156 = attackTick;
                                                        if (var26_18 != null) break block19;
                                                        if (ReflectionUtil156 == 0) break block20;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder137 = Mc.f(var8_6).getEyePos().distanceTo(target.getEyePos());
                                                    ReflectionUtil157 = Aura.B.ho(var12_8) + 0.3f;
                                                    if (a <= 0L) break block21;
                                                    cfr_temp_0 = EnumHolder137 - ReflectionUtil157;
                                                    RenderUtil08 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                    if (var26_18 != null) break block22;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                                if (RenderUtil08 > 0) {
                                                }
                                                ** GOTO lbl68
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        ReflectionUtil156 = EntityUtil15.g;
                                    }
                                    if (ReflectionUtil156 > EntityUtil15.c("a", (int)13972, (long)(8911584876076286152L ^ a))) {
                                        var30_23 = ReflectionUtil69.Y(25.0f, (short)var23_15, 45.0f, false, (char)var24_16, 4, var25_17, null);
                                        var31_26 = RangesKt.coerceIn(MathHelper.wrapDegrees((float)(this.l(true, var6_5) + Mc.H((short)((short)var14_9), (short)((short)var15_10), (int)var16_11).gameRenderer.getCamera().getYaw() - currentRotation.M())), -var30_23, var30_23);
                                        return new Rotation(currentRotation.M() + var31_26, var29_22, var17_12, false, null, (int)EntityUtil15.c("a", (int)2724, (long)(3852795783017135356L ^ a)), null);
                                    }
                                    var28_21 = this.l(true, var6_5) + EntityUtil15.n.M();
                                    try {
                                        if (var26_18 == null) break block23;
lbl68:
                                        // WatermarkWidget sources

                                        RenderUtil08 = 0;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                }
                                EntityUtil15.g = RenderUtil08;
                                EnumHolder137 = Math.toDegrees(Math.atan2(var27_20.z - Mc.f(var8_6).getZ(), var27_20.x - Mc.f(var8_6).getX())) - (double)90.0f;
                                ReflectionUtil157 = currentRotation.M();
                            }
                            var30_24 = (float)MathHelper.wrapDegrees((double)(EnumHolder137 - ReflectionUtil157));
                            var31_27 = -((float)Math.toDegrees(Math.atan2(var27_20.y - (EntityUtil03.R((long)var21_14, (Entity)((Entity)Mc.f((long)var8_6))).y + (double)Mc.f(var8_6).getEyeHeight(Mc.f(var8_6).getPose())), Math.hypot(var27_20.x - Mc.f(var8_6).getX(), var27_20.z - Mc.f(var8_6).getZ())))) - currentRotation.C();
                            var28_21 = currentRotation.M() + RangesKt.coerceIn(var30_24, -95.0f, 95.0f);
                            var29_22 = currentRotation.C() + var31_27;
                            EntityUtil15.n = new Rotation(var28_21, var29_22, var17_12, false, null, (int)EntityUtil15.c("a", (int)5732, (long)(3254506610568257593L ^ a)), null);
                        }
                        var30_25 = Mc.f((long)var8_6).age % EntityUtil15.c("a", (int)15420, (long)(8368268530550819429L ^ a));
                        try {
                            try {
                                try {
                                    v12 = 0;
                                    v13 /* !! */  = var30_25;
                                    if (a <= 0L || var26_18 != null) break block24;
                                    if (v12 > v13 /* !! */ ) break block25;
                                }
                                catch (NumberFormatException v14) {
                                    throw new NumberFormatException();
                                }
                                v12 = var30_25;
                                if (var26_18 != null) break block26;
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                            v13 /* !! */  = (int)EntityUtil15.c("a", (int)19599, (long)(1999928109223394001L ^ a));
                        }
                        catch (NumberFormatException v16) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (v12 >= v13 /* !! */ ) break block27;
                        v12 = 1;
                        break block26;
                    }
                    catch (NumberFormatException v17) {
                        throw new NumberFormatException();
                    }
                }
                v12 = 0;
                break block26;
            }
            v12 = 0;
        }
        if (v12 != 0) {
            var29_22 = -90.0f + ReflectionUtil69.Y(18.0f, (short)var23_15, 20.0f, false, (char)var24_16, 4, var25_17, null) * ((float)(Mc.f((long)var8_6).age % EntityUtil15.c("a", (int)30080, (long)(8480843148729123807L ^ a))) / 10.0f) + ReflectionUtil69.h(var10_7, RangesKt.rangeTo(-1.0f, 1.0f), false, WatermarkWidget, null);
        }
        return new Rotation(var28_21, var29_22, var17_12, false, null, (int)EntityUtil15.c("a", (int)5732, (long)(3254506610568257593L ^ a)), null);
    }

    private final float l(boolean n10, long l10) {
        int n11;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x2AE868C490EDL;
                CallSite callSite = ReflectionInterop.a("A", (long)-7827467975890337622L, (long)l10);
                try {
                    n11 = n10;
                    if (callSite != null) break block2;
                    if (n11 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                float f10 = Mc.f((long)l11).age;
                float f11 = (float)Math.sin(f10) + ReflectionUtil69.z(-0.1f, 0.1f, false);
                return f11 * 15.0f;
            }
            n11 = Mc.f((long)l11).age;
        }
        float f12 = (float)n11 + WatermarkWidget.0f;
        float f13 = (float)Math.sin(f12);
        double d10 = 0.WatermarkWidget * Math.sin(0.4 * (double)f12 * 0.7 + 1.23);
        double d11 = 1.0 + 0.3 * Math.sin(0.4 * (double)f12 * 0.5 + WatermarkWidget.45);
        float f14 = (float)(d11 * (double)f13 + d10);
        return f14 * 6.0f;
    }

    @Override
    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil15.b("k", (int)28797, (long)(0x7F5CD6DB1498E9C8L ^ a10))));
        Vec3d vec3d = target.getBoundingBox().getCenter();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil15.b("k", (int)24940, (long)(0x470E28001A3878DAL ^ a10))));
        Vec3d vec3d2 = vec3d;
        return new Vec3d(vec3d2.x, vec3d2.y, vec3d2.z);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil15.a = KeyCombiner.a(6496961458063900716L, 2392002672021325123L, MethodHandles.lookup().lookupClass()).a(241610156091526L);
                        EnumHolder135 = var20 = EntityUtil15.a ^ 134076066148573L;
                        var22Fixall = EnumHolder135 ^ 139982061836472L;
                        var24_2 = EnumHolder135 ^ 41738555686863L;
                        EntityUtil15.d = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[4];
                        var16_6 = 0;
                        var15_7 = "\u0017+\u009cK~\u00fc\u00a5\u0003\u000e\u00ea$)s\u00f8\u00ecw+\u00b2\u001a0\u00a3\u00dd\u00a7s\u0096\u00b2v\u0092c\u00b0-\u00cb\u0010\u00b8\u00ce\u00e2\u00f14\u0005\u00f0\u00be\u0004\u0095\u009fS4e\u001fQ";
                        var17_8 = "\u0017+\u009cK~\u00fc\u00a5\u0003\u000e\u00ea$)s\u00f8\u00ecw+\u00b2\u001a0\u00a3\u00dd\u00a7s\u0096\u00b2v\u0092c\u00b0-\u00cb\u0010\u00b8\u00ce\u00e2\u00f14\u0005\u00f0\u00be\u0004\u0095\u009fS4e\u001fQ".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = EntityUtil15.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00be\u00e4\u0015\u0013X\u00b8\u009b7k||\u0082\u00aa&\u0090\u00a2\u00ca\u00ba\u00a2n\u0082Bj\u00aa\u00f8\u008b\u00a2%q\u007f\u000f\u00fc\u0010v&\u00cer\u0017\u00ff,\u0096\u00e5\u00ec\u00f1\u00b0\u00f3,Za";
                            var17_8 = "\u00be\u00e4\u0015\u0013X\u00b8\u009b7k||\u0082\u00aa&\u0090\u00a2\u00ca\u00ba\u00a2n\u0082Bj\u00aa\u00f8\u008b\u00a2%q\u007f\u000f\u00fc\u0010v&\u00cer\u0017\u00ff,\u0096\u00e5\u00ec\u00f1\u00b0\u00f3,Za".length();
                            var14_9 = 32;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = EntityUtil15.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                EntityUtil15.b = var18_5;
                EntityUtil15.c = new String[4];
                EntityUtil15.i = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[6];
                var3_15 = 0;
                var4_16 = "\u00e4\u00a9\u00d6Z\u00e8\u00e1\u00d0\"N?\u00ed\u00a6{$\u000f\u0005\u00c7\u0006\u00e7\u00d9Ny\u000e\u00e3\u00ef\u008b9\u00dd\u00b6\u00d0!\u00cd";
                var5_17 = "\u00e4\u00a9\u00d6Z\u00e8\u00e1\u00d0\"N?\u00ed\u00a6{$\u000f\u0005\u00c7\u0006\u00e7\u00d9Ny\u000e\u00e3\u00ef\u008b9\u00dd\u00b6\u00d0!\u00cd".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u0006\u009d\u00cd\u00b4_\u00ef4\u00aa6s\u009b\u00e8\u00b9\u00dd\u009f$";
                    var5_17 = "\u0006\u009d\u00cd\u00b4_\u00ef4\u00aa6s\u009b\u00e8\u00b9\u00dd\u009f$".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil15.e = var6_14;
        EntityUtil15.f = new Integer[6];
        EntityUtil15.y = new EntityUtil15(var24_2);
        3254415912861095774L ^ var20;
        EntityUtil15.n = new Rotation(0.0f, 0.0f, var22Fixall, false, null, 12, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5547;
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
                throw new RuntimeException("su/catlean/EntityUtil15", exception);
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
            EntityUtil15.c[n11] = EntityUtil15.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil15.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D79;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil15", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil15.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil15.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil15.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil15.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

