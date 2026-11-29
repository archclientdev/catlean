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
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil03;
import su.catlean.EntityUtil08;
import su.catlean.ReflectionUtil69;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.InteractUtil;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EntityUtil12
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil12 R;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil12(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x36A0803C2801L;
        super(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a, boolean attackTick) {
        block36: {
            block32: {
                block34: {
                    block35: {
                        block33: {
                            block31: {
                                block30: {
                                    block27: {
                                        block29: {
                                            block28: {
                                                block26: {
                                                    block24: {
                                                        block25: {
                                                            EnumHolder135 = a;
                                                            var6_5 = EnumHolder135 ^ 7827704169563L;
                                                            var8_6 = EnumHolder135 ^ 135466738001879L;
                                                            var10_7 = EnumHolder135 ^ 133084308847063L;
                                                            var12_8 = EnumHolder135 ^ 95428472334638L;
                                                            var14_9 = EnumHolder135 ^ 13940059424745L;
                                                            var16_10 = EnumHolder135 ^ 45987329486815L;
                                                            var18_11 = EnumHolder135 ^ 67487019729257L;
                                                            var20_12 = EnumHolder135 ^ 107597630533023L;
                                                            Proxy = EnumHolder135 ^ 97360978782175L;
                                                            var22_13 = (int)(Proxy >>> 48);
                                                            var23_14 = (int)(Proxy << 16 >>> 48);
                                                            var24_15 = (int)(Proxy << 32 >>> 32);
                                                            var25_16 = EnumHolder135 ^ 103802678359268L;
                                                            var27_17 = EnumHolder135 ^ 130028824357113L;
                                                            Intrinsics.checkNotNullParameter(target, (String)EntityUtil12.b("t", (int)12556, (long)(5295965233064127427L ^ a)));
                                                            ShaderManager = ReflectionInterop.a("A", (long)-1541282780217149079L, (long)a);
                                                            Intrinsics.checkNotNullParameter(currentRotation, (String)EntityUtil12.b("t", (int)10851, (long)(7330776719178018991L ^ a)));
                                                            var33_18 = this.V(var8_6, target);
                                                            var32_19 = ShaderManager;
                                                            try {
                                                                target.setBoundingBox(target.getBoundingBox().expand(-0.15, 0.0, -0.15));
                                                                Internal36 = InteractUtil.j;
                                                                ReflectionUtil156 = target;
                                                                EnumHolder136 = new Rotation(MovementEngine.v.V(var25_16), MovementEngine.v.C(var27_17), var16_10, false, null, (int)EntityUtil12.c("z", (int)29423, (long)(676889228503987927L ^ a)), null);
                                                                EnumHolder137 = Aura.B.ho(var14_9) + WatermarkWidget.0f;
                                                                ReflectionUtil157 = Aura.B.m(var6_5);
                                                                if (var32_19 != null) break block24;
                                                                if (ReflectionUtil157) break block25;
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ReflectionUtil157 = true;
                                                            break block24;
                                                        }
                                                        ReflectionUtil157 = false;
                                                    }
                                                    var29_20 = ReflectionUtil157;
                                                    var30_21 = EnumHolder137;
                                                    var31_22 = EnumHolder136;
                                                    var34_23 = Internal36.G(ReflectionUtil156, var10_7, var31_22, var30_21, var29_20);
                                                    target.setBoundingBox(target.getBoundingBox().expand(0.15, 0.0, 0.15));
                                                    var35_24 = MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(var33_18.z - Mc.f(var12_8).getZ(), var33_18.x - Mc.f(var12_8).getX())) - (double)EntityUtil12.c("z", (int)2825, (long)(8297866273507135287L ^ a)) - (double)currentRotation.M())) + (double)ReflectionUtil69.Y(-1.0f, (short)var22_13, 1.0f, false, (char)var23_14, 4, var24_15, null);
                                                    var37_25 = -Math.toDegrees(Math.atan2(var33_18.y - (EntityUtil03.R((long)var18_11, (Entity)((Entity)Mc.f((long)var12_8))).y + (double)Mc.f(var12_8).getEyeHeight(Mc.f(var12_8).getPose())), Math.hypot(var33_18.x - Mc.f(var12_8).getX(), var33_18.z - Mc.f(var12_8).getZ()))) - (double)currentRotation.C();
                                                    try {
                                                        try {
                                                            ItemUtil10 = Mc.f(var12_8).isGliding();
                                                            v10 = var32_19;
                                                            if (a >= 0L) {
                                                                if (v10 != null) break block26;
                                                                if (ItemUtil10 != 0) break block27;
                                                            }
                                                            ** GOTO lbl74
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_temp_0 = (double)Aura.B.ho(var14_9) - 4.0;
                                                        ItemUtil10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v12) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    if (a <= 0L) break block28;
                                                    v10 = var32_19;
lbl74:
                                                    // WatermarkWidget sources

                                                    if (v10 != null) break block28;
                                                    if (ItemUtil10 >= 0) break block27;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                ItemUtil10 = (int)var34_23;
                                            }
                                            try {
                                                if (ItemUtil10 == 0) break block29;
                                                v14 = ReflectionUtil69.H(0.15, 0.21, false, var20_12, 4, null);
                                                break block30;
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v14 = Math.abs(var35_24) / (double)ReflectionUtil69.Y(1.4f, (short)var22_13, 1.8f, false, (char)var23_14, 4, var24_15, null);
                                        break block30;
                                    }
                                    v14 = 360.0;
                                }
                                var39_26 = v14;
                                try {
                                    try {
                                        try {
                                            v16 = Mc.f(var12_8).isGliding();
                                            if (a < 0L || var32_19 != null) break block31;
                                            if (v16 != 0) break block32;
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                        v18 = Aura.B.ho(var14_9);
                                        v19 = 4.0;
                                        v20 = var32_19;
                                        if (a > 0L) {
                                            if (v20 != null) break block33;
                                        }
                                        ** GOTO lbl141
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                    cfr_tempFixall = v18 - v19;
                                    v16 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                }
                                catch (NumberFormatException v22) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (v16 >= 0) break block32;
                                v18 = Math.max(Math.abs(var37_25) - 15.0, 0.0);
                                v19 = WatermarkWidget.0;
                            }
                            catch (NumberFormatException v23) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v20 = var32_19;
lbl141:
                                // WatermarkWidget sources

                                if (v20 != null) break block34;
                                v18 = v18 / v19;
                                if (Mc.f((long)var12_8).age % EntityUtil12.c("z", (int)27375, (long)(3559777176722058965L ^ a)) != 0) break block35;
                            }
                            catch (NumberFormatException v24) {
                                throw new NumberFormatException();
                            }
                            v19 = WatermarkWidget.0 * Math.random();
                            break block34;
                        }
                        catch (NumberFormatException v25) {
                            throw new NumberFormatException();
                        }
                    }
                    v19 = 0.0;
                }
                v26 = v18 + v19;
                break block36;
            }
            v26 = 180.0;
        }
        var41_27 = v26;
        var43_28 = (double)currentRotation.M() + Math.clamp(var35_24, -var39_26, var39_26);
        var45_29 = (double)currentRotation.C() + Math.clamp(var37_25, -var41_27, var41_27) + Math.sin(Math.toRadians(var35_24));
        return new Rotation((float)var43_28, (float)var45_29, var16_10, false, null, (int)EntityUtil12.c("z", (int)17857, (long)(7631376785774510586L ^ a)), null);
    }

    @Override
    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        ClientPlayerEntity clientPlayerEntity;
        long l10;
        block4: {
            block5: {
                long l11 = a10;
                long l12 = l11 ^ 0x2DFE62FDCEF9L;
                l10 = l11 ^ 0x4655C51AA6BEL;
                CallSite callSite = ReflectionInterop.a("A", (long)-3653764760920990018L, (long)a10);
                Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil12.b("t", (int)19448, (long)(0x200A825ADA9476E5L ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        clientPlayerEntity = Mc.f(l12);
                        if (callSite2 != null) break block4;
                        if (!clientPlayerEntity.isGliding()) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Vec3d vec3d = target.getEyePos();
                    Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil12.b("t", (int)10687, (long)(0x7CB04FA274CF94A6L ^ a10))));
                    return vec3d;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity = target;
        }
        double d10 = clientPlayerEntity.getBoundingBox().getLengthX() / WatermarkWidget.1 * Math.sin(Math.toRadians(target.age));
        double d11 = target.getBoundingBox().getLengthY() / (double)EntityUtil12.c("z", (int)20437, (long)(0xB04565C57A7AC3BL ^ a10)) * Math.sin(Math.toRadians((double)target.age + 10.0));
        double d12 = target.getBoundingBox().getLengthZ() / WatermarkWidget.1 * -Math.cos(Math.toRadians(target.age));
        Vec3d vec3d = EntityUtil03.R(l10, target).add(d10, (double)target.getHeight() / WatermarkWidget.0 + d11, d12);
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil12.b("t", (int)19656, (long)(0x37518556863671D2L ^ a10))));
        return vec3d;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil12.a = KeyCombiner.a(-8847173123559585572L, 6639013075290298522L, MethodHandles.lookup().lookupClass()).a(218657831231451L);
                        var20 = EntityUtil12.a ^ 475779444080L;
                        var22Fixall = var20 ^ 54636426326639L;
                        EntityUtil12.d = new HashMap<K, V>(13);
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
                        var15_6 = "c\u00bf\u00d8\u0094b;s\u0099\u00d9\u00c1\u00e9\u00cf|9\u0091 \u00ff\OBFSTR\u009d\u00f5\u008fJ\u00ed\b\u00ccG\u0010oJ\u00d6\u007f\u00f4\u00f6K\r!v![\u0010\u00e6\u00a9\u00edy\u000b<\b\u00067W\u00a3\u00ad\u008cgF\u00f8\u0018\u001e\u00daw\u00a1\u0004U\u000eL\u008e\u009e\u000b\u00c1\u0099\u00fd\u008c9\u001dk\u00f8\u0098\u0006\u00b4d\u00da";
                        var17_7 = "c\u00bf\u00d8\u0094b;s\u0099\u00d9\u00c1\u00e9\u00cf|9\u0091 \u00ff\OBFSTR\u009d\u00f5\u008fJ\u00ed\b\u00ccG\u0010oJ\u00d6\u007f\u00f4\u00f6K\r!v![\u0010\u00e6\u00a9\u00edy\u000b<\b\u00067W\u00a3\u00ad\u008cgF\u00f8\u0018\u001e\u00daw\u00a1\u0004U\u000eL\u008e\u009e\u000b\u00c1\u0099\u00fd\u008c9\u001dk\u00f8\u0098\u0006\u00b4d\u00da".length();
                        var14_8 = 40;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil12.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\fR\u0017^\u0083$\u0093mX\u00c3\u0010\u00e0\u00d8j\u0081D~\u0083=y\u00c8\u0005\u00fd\u0099\u0010KV)\u0091\u00b9\u00c1F\u00fd\u0082\u0003y\u0085\u00a5\u00b6~;";
                            var17_7 = "\fR\u0017^\u0083$\u0093mX\u00c3\u0010\u00e0\u00d8j\u0081D~\u0083=y\u00c8\u0005\u00fd\u0099\u0010KV)\u0091\u00b9\u00c1F\u00fd\u0082\u0003y\u0085\u00a5\u00b6~;".length();
                            var14_8 = 24;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = EntityUtil12.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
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
                EntityUtil12.b = var18_4;
                EntityUtil12.c = new String[5];
                EntityUtil12.g = new HashMap<K, V>(13);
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
                var6_13 = new long[5];
                var3_14 = 0;
                var4_15 = "\u007f\u00ce\u009c9m\u000eIK\u00c2\u001b\u00b2\u0011\u00c1\u00fc\u0011g\u0002\u0015mr\u00ef\u00b6\u0084u";
                var5_16 = "\u007f\u00ce\u009c9m\u000eIK\u00c2\u001b\u00b2\u0011\u00c1\u00fc\u0011g\u0002\u0015mr\u00ef\u00b6\u0084u".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl80:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "K v;\n\u00b1\u0011\u0096\u00cf\u00ddF\u00d9Q\u0016\u0084p";
                    var5_16 = "K v;\n\u00b1\u0011\u0096\u00cf\u00ddF\u00d9Q\u0016\u0084p".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl106:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil12.e = var6_13;
        EntityUtil12.f = new Integer[5];
        EntityUtil12.R = new EntityUtil12(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x71EA;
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
                throw new RuntimeException("su/catlean/EntityUtil12", exception);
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
            EntityUtil12.c[n11] = EntityUtil12.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil12.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2F1E;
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
                throw new RuntimeException("su/catlean/EntityUtil12", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil12.f[n11] = n12;
        }
        return f[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil12.c(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil12.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil12.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

