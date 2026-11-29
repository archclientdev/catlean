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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil08;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.AntiKnockBack;
import su.catlean.InteractUtil;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil07
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil07 T;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil07(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x38AA9BE12394L;
        super(l11);
    }

    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a10, boolean attackTick) {
        Rotation qq2;
        double d10;
        double d11;
        CallSite callSite;
        long l10;
        block37: {
            Object object;
            double d12;
            block38: {
                block39: {
                    long l11;
                    block36: {
                        double d13;
                        double d14;
                        double d15;
                        double d16;
                        block34: {
                            block35: {
                                double d17;
                                double d18;
                                block40: {
                                    block31: {
                                        double d19;
                                        double d20;
                                        block32: {
                                            block33: {
                                                double d21;
                                                block30: {
                                                    block28: {
                                                        int n10;
                                                        int n11;
                                                        int n12;
                                                        block29: {
                                                            boolean bl2;
                                                            long l12;
                                                            block27: {
                                                                boolean bl3;
                                                                float f10;
                                                                Rotation qq3;
                                                                Entity entity;
                                                                InteractUtil ml2;
                                                                long l13;
                                                                block25: {
                                                                    block26: {
                                                                        long l14 = a10;
                                                                        long l15 = l14 ^ 0x71E8786C45BL;
                                                                        l13 = l14 ^ 0x790A1AF439D7L;
                                                                        l11 = l14 ^ 0x56CAAC31E92EL;
                                                                        long l16 = l14 ^ 0xCADAC4A47E9L;
                                                                        l10 = l14 ^ 0x29D342702FDFL;
                                                                        long l17 = l14 ^ 0x6F445D3E663CL;
                                                                        l12 = l14 ^ 0x61DC068BED9FL;
                                                                        long l18 = l14 ^ 0x7B34CECC27D7L;
                                                                        long l19 = l14 ^ 0x588C9E8E27DFL;
                                                                        n12 = (int)(l19 >>> 48);
                                                                        n11 = (int)(l19 << 16 >>> 48);
                                                                        n10 = (int)(l19 << 32 >>> 32);
                                                                        CallSite callSite2 = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a10);
                                                                        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil07.b("c", (int)26133, (long)(0x1A51D500F10CE9BCL ^ a10))));
                                                                        Intrinsics.checkNotNullParameter(currentRotation, (String)((Object)EntityUtil07.b("c", (int)31149, (long)(0x6DD774D6D2C67605L ^ a10))));
                                                                        callSite = callSite2;
                                                                        Vec3d vec3d = this.V(l18, target);
                                                                        d18 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(vec3d.z - Mc.f(l11).getZ(), vec3d.x - Mc.f(l11).getX())) - (double)EntityUtil07.c("m", (int)17855, (long)(0xF72B6518D527F80L ^ a10)) - (double)currentRotation.M())) + (double)ReflectionUtil69.Y(-1.0f, (short)n12, 1.0f, false, (char)n11, 4, n10, null);
                                                                        d16 = -Math.toDegrees(Math.atan2(vec3d.y - (AntiKnockBack.Y.W((long)l17, (Entity)((Entity)Mc.f((long)l11))).y + (double)Mc.f(l11).getEyeHeight(Mc.f(l11).getPose())), Math.hypot(vec3d.x - Mc.f(l11).getX(), vec3d.z - Mc.f(l11).getZ()))) - (double)currentRotation.C();
                                                                        try {
                                                                            ml2 = InteractUtil.j;
                                                                            entity = target;
                                                                            qq3 = new Rotation(currentRotation.M(), currentRotation.C(), l10, false, null, (int)EntityUtil07.c("m", (int)28890, (long)(0x7F0B953E453DCAE0L ^ a10)), null);
                                                                            f10 = Aura.B.ho(l16) + WatermarkWidget.0f;
                                                                            bl3 = Aura.B.m(l15);
                                                                            if (callSite != null) break block25;
                                                                            if (bl3) break block26;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        bl3 = true;
                                                                        break block25;
                                                                    }
                                                                    bl3 = false;
                                                                }
                                                                boolean bl4 = bl3;
                                                                float f11 = f10;
                                                                Rotation qq4 = qq3;
                                                                boolean bl5 = ml2.G(entity, l13, qq4, f11, bl4);
                                                                try {
                                                                    bl2 = Mc.f(l11).isGliding();
                                                                    if (a10 <= 0L || callSite != null) break block27;
                                                                    if (bl2) break block28;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                bl2 = bl5;
                                                            }
                                                            try {
                                                                if (!bl2) break block29;
                                                                d21 = ReflectionUtil69.H(0.15, 0.21, false, l12, 4, null);
                                                                break block30;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        d21 = Math.abs(d18) / (double)ReflectionUtil69.Y(1.4f, (short)n12, 1.8f, false, (char)n11, 4, n10, null);
                                                        break block30;
                                                    }
                                                    d21 = 180.0;
                                                }
                                                d15 = d21;
                                                try {
                                                    try {
                                                        try {
                                                            if (Mc.f(l11).isGliding()) break block31;
                                                            d20 = Math.max(Math.abs(d16) - WatermarkWidget.0, 0.0);
                                                            d19 = WatermarkWidget.0;
                                                            if (callSite != null) break block32;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        d20 = d20 / d19;
                                                        if (Mc.f((long)l11).age % EntityUtil07.c("m", (int)22104, (long)(0x61505666E8D6C66L ^ a10)) != 0) break block33;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    d19 = WatermarkWidget.0 * Math.random();
                                                    break block32;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            d19 = 0.0;
                                        }
                                        d17 = d20 + d19;
                                        break block40;
                                    }
                                    d17 = 90.0;
                                }
                                d14 = d17;
                                try {
                                    try {
                                        d13 = Math.abs(d18);
                                        if (callSite != null) break block34;
                                        if (!(d13 > 0.3)) break block35;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    d13 = d18;
                                    break block34;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            d13 = 0.0;
                        }
                        double d22 = d13;
                        d11 = (double)currentRotation.M() + Math.clamp(d22, -d15, d15) + Math.sin(Math.toRadians((double)Mc.f((long)l11).age * (double)20.0f)) * (double)0.5f;
                        d10 = (double)currentRotation.C() + Math.clamp(d16, -d14, d14) + Math.sin(Math.toRadians(d11)) * (double)1.5f;
                        double d23 = d11 - (double)currentRotation.M();
                        double d24 = Math.abs((double)MathKt.roundToInt(d23) - d23);
                        try {
                            try {
                                d12 = d24;
                                if (a10 <= 0L || callSite != null) break block36;
                                if (!(d12 < 1.0)) break block37;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            d12 = d11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        object = Mc.f((long)l11).age % WatermarkWidget;
                        if (callSite != null) break block38;
                        if (object != 0) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    object = 1;
                    break block38;
                }
                object = EntityUtil07.c("m", (int)22015, (long)(0x11BF8FDFC50C6FC2L ^ a10));
            }
            d11 = d12 + (double)object;
        }
        try {
            qq2 = new Rotation((float)d11, (float)d10, l10, false, null, (int)EntityUtil07.c("m", (int)11776, (long)(0x66CA70E3050B143CL ^ a10)), null);
            if (a10 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-1582825740195321421L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return qq2;
    }

    @Override
    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        long l10 = a10 ^ 0x2DFE62FDCEF9L;
        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil07.b("c", (int)975, (long)(0x44AF9E05D8AAABB2L ^ a10))));
        Box box = target.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(box, (String)((Object)EntityUtil07.b("c", (int)7683, (long)(0x2C101C3976E4367FL ^ a10))));
        Box box2 = box;
        return new Vec3d(RangesKt.coerceIn(Mc.f((long)l10).getEyePos().x, box2.minX, box2.maxX), RangesKt.coerceIn(Mc.f((long)l10).getEyePos().y, box2.minY, box2.maxY), RangesKt.coerceIn(Mc.f((long)l10).getEyePos().z, box2.minZ, box2.maxZ));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil07.a = KeyCombiner.a(-7421022792535212228L, 7002926659383244380L, MethodHandles.lookup().lookupClass()).a(148614853202341L);
                        var20 = EntityUtil07.a ^ 137533562536276L;
                        EnumHolder135 = var20 ^ 73408819533278L;
                        var22Fixall = (int)(EnumHolder135 >>> 48);
                        var23_2 = (int)(EnumHolder135 << 16 >>> 48);
                        var24_3 = (int)(EnumHolder135 << 32 >>> 32);
                        EntityUtil07.d = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[4];
                        var16_7 = 0;
                        var15_8 = "\u00c8\u00d0\f\u0004\u00f8YR\u00ea\u001e\u00b6q\u0001\u00b5,\u00ee\u00b9Y;\\k\u00be\u00a5\u00a7\u00ef\u0010/\u0001\u00cd\f\u0096\u00b7|?A\u00f5 n\u000ex\u00a5p";
                        var17_9 = "\u00c8\u00d0\f\u0004\u00f8YR\u00ea\u001e\u00b6q\u0001\u00b5,\u00ee\u00b9Y;\\k\u00be\u00a5\u00a7\u00ef\u0010/\u0001\u00cd\f\u0096\u00b7|?A\u00f5 n\u000ex\u00a5p".length();
                        var14_10 = 24;
                        var13_11 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = EntityUtil07.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\r*\u00da.\u00a7!#\u00b0'\u00e6\u00aa\u00d0\u0014f1?(\u00e2\u0003\u00e5\u00bd\u00c6\u0005S\u00ba=\u0014\u00b2d=\u00b6+\u0096\u00cf\u00ff\u00be\u00c2\u0093*\u00cb\u00cbj\u00daF.\u00fcK\u008b\u00af\u0096\u00ae)s\u0086\u00ec\u00ee\u00ff";
                            var17_9 = "\r*\u00da.\u00a7!#\u00b0'\u00e6\u00aa\u00d0\u0014f1?(\u00e2\u0003\u00e5\u00bd\u00c6\u0005S\u00ba=\u0014\u00b2d=\u00b6+\u0096\u00cf\u00ff\u00be\u00c2\u0093*\u00cb\u00cbj\u00daF.\u00fcK\u008b\u00af\u0096\u00ae)s\u0086\u00ec\u00ee\u00ff".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = EntityUtil07.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                EntityUtil07.b = var18_6;
                EntityUtil07.c = new String[4];
                EntityUtil07.g = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[5];
                var3_16 = 0;
                var4_17 = "]\u00b2\u0082\u00e7\u00f3+\u0082\u00bbN\u00fb\u00a5!a$C\u00f7\u00b86\u0088\u0005M\u0018\u0088\u00be";
                var5_18 = "]\u00b2\u0082\u00e7\u00f3+\u0082\u00bbN\u00fb\u00a5!a$C\u00f7\u00b86\u0088\u0005M\u0018\u0088\u00be".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl84:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u00ac\u008e.\u00bai\u0001\u0006U\u0098%\u00a7\u00b4cm\u008b0";
                    var5_18 = "\u00ac\u008e.\u00bai\u0001\u0006U\u0098%\u00a7\u00b4cm\u008b0".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl110:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil07.e = var6_15;
        EntityUtil07.f = new Integer[5];
        EntityUtil07.T = new EntityUtil07((short)var22Fixall, (short)var23_2, var24_3);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x648C;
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
                throw new RuntimeException("su/catlean/EntityUtil07", exception);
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
            EntityUtil07.c[n11] = EntityUtil07.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil07.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x511A;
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
                throw new RuntimeException("su/catlean/EntityUtil07", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil07.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil07.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil07.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil07.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

