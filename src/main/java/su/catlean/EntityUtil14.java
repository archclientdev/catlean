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
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil08;
import su.catlean.KeyCombiner;
import su.catlean.Rotation;
import su.catlean.Mc;

public final class EntityUtil14
extends EntityUtil08 {
    @NotNull
    public static final EntityUtil14 B;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    private EntityUtil14(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x2CD94634814BL;
        super(l11);
    }

    @Override
    @NotNull
    public Rotation J(@NotNull Entity target, @NotNull Rotation currentRotation, long a10, boolean attackTick) {
        long l10 = a10;
        long l11 = l10 ^ 0x56CAAC31E92EL;
        long l12 = l10 ^ 0x29D342702FDFL;
        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil14.b("t", (int)15531, (long)(0x68A06E3CBA29FE0L ^ a10))));
        Intrinsics.checkNotNullParameter(currentRotation, (String)((Object)EntityUtil14.b("t", (int)22573, (long)(0x38FE7CDEB96D7B64L ^ a10))));
        return new Rotation(Mc.f(l11).getYaw(), Mc.f(l11).getPitch(), l12, false, null, (int)e, null);
    }

    @Override
    @NotNull
    public Vec3d V(long a10, @NotNull Entity target) {
        Intrinsics.checkNotNullParameter(target, (String)((Object)EntityUtil14.b("t", (int)6823, (long)(0x2716A1021DAD9E38L ^ a10))));
        Vec3d vec3d = target.getEyePos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EntityUtil14.b("t", (int)30525, (long)(0x69F7A4D9A67B73A0L ^ a10))));
        return vec3d;
    }

    @Override
    public boolean r() {
        return false;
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
                    EntityUtil14.a = KeyCombiner.a(1026881225270153558L, 7350671289281207522L, MethodHandles.lookup().lookupClass()).a(49591951358482L);
                    var14 = EntityUtil14.a ^ 116856772947004L;
                    EnumHolder135 = var14 ^ 72438349699689L;
                    var16Fixall = (int)(EnumHolder135 >>> 32);
                    var17_2 = (int)(EnumHolder135 << 32 >>> 48);
                    var18_3 = (int)(EnumHolder135 << 48 >>> 48);
                    EntityUtil14.d = new HashMap<K, V>(13);
                    var5_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var14 >>> 56);
                    for (var6_5 = 1; var6_5 < 8; ++var6_5) {
                        Internal36 = Internal36;
                        Internal36[var6_5] = (byte)(var14 << var6_5 * 8 >>> 56);
                    }
                    var5_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var12_6 = new String[4];
                    var10_7 = 0;
                    var9_8 = "\u00a9\u00c6\u00e7Y\u00a2\b\u00e7\u0086\u00ac\\\u00e1\u008b\u00a3\u0010\u00a4<Z\u00efx\u008aU\u00c0y\u00d7\u00c0_K\u00f2%\u00f6\u0016\u0013#]A\"\u00c9\u00c9\u0014\u00e0\u0010]\u0017\u0019\u001fv\u001e\u0086\u009dk\u00bf\u007f\u0091G\t\u00bb\u0092";
                    var11_9 = "\u00a9\u00c6\u00e7Y\u00a2\b\u00e7\u0086\u00ac\\\u00e1\u008b\u00a3\u0010\u00a4<Z\u00efx\u008aU\u00c0y\u00d7\u00c0_K\u00f2%\u00f6\u0016\u0013#]A\"\u00c9\u00c9\u0014\u00e0\u0010]\u0017\u0019\u001fv\u001e\u0086\u009dk\u00bf\u007f\u0091G\t\u00bb\u0092".length();
                    var8_10 = 40;
                    var7_11 = -1;
lbl26:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var7_11;
                        EnumHolder136 = var9_8.substring(ReflectionUtil156, ReflectionUtil156 + var8_10);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl31:
                    // 1 sources

                    while (true) {
                        var12_6[var10_7++] = EntityUtil14.b(var13_12).intern();
                        if ((var7_11 += var8_10) < var11_9) {
                            var8_10 = var9_8.charAt(var7_11);
                            ** continue;
                        }
                        var9_8 = "NR\u00cd;\u00a4-v\bj\u0099\u00a3rW\u00a7\u001d< P\u008b\u00f1\u0019_\u00aa\u00d9+\u00df\u0011|\u00f1iR\u00d2\u009cK\u00ee\u00cd\u00b6\u000b\u0007\fK\u00c1\n\u000f\u009b[\u00c7\u00c8\u0082";
                        var11_9 = "NR\u00cd;\u00a4-v\bj\u0099\u00a3rW\u00a7\u001d< P\u008b\u00f1\u0019_\u00aa\u00d9+\u00df\u0011|\u00f1iR\u00d2\u009cK\u00ee\u00cd\u00b6\u000b\u0007\fK\u00c1\n\u000f\u009b[\u00c7\u00c8\u0082".length();
                        var8_10 = 16;
                        var7_11 = -1;
lbl40:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var7_11;
                            EnumHolder136 = var9_8.substring(ReflectionUtil157, ReflectionUtil157 + var8_10);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl45:
                    // 1 sources

                    while (true) {
                        var12_6[var10_7++] = EntityUtil14.b(var13_12).intern();
                        if ((var7_11 += var8_10) < var11_9) {
                            var8_10 = var9_8.charAt(var7_11);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_12 = var5_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
            EntityUtil14.b = var12_6;
            EntityUtil14.c = new String[4];
            var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var14 >>> 56);
            for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                v10 = v10;
                v10[var1_14] = (byte)(var14 << var1_14 * 8 >>> 56);
            }
            break block14;
lbl71:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_15 = -5163655321860327797L;
        var4_16 = var0_13.doFinal(new byte[]{(byte)(var2_15 >>> 56), (byte)(var2_15 >>> 48), (byte)(var2_15 >>> 40), (byte)(var2_15 >>> 32), (byte)(var2_15 >>> 24), (byte)(var2_15 >>> 16), (byte)(var2_15 >>> 8), (byte)var2_15});
        ** while (true)
        EntityUtil14.e = ((long)var4_16[0] & 255L) << 56 | ((long)var4_16[1] & 255L) << 48 | ((long)var4_16[WatermarkWidget] & 255L) << 40 | ((long)var4_16[3] & 255L) << 32 | ((long)var4_16[4] & 255L) << 24 | ((long)var4_16[5] & 255L) << 16 | ((long)var4_16[6] & 255L) << 8 | (long)var4_16[7] & 255L;
        EntityUtil14.B = new EntityUtil14(var16Fixall, var17_2, (char)var18_3);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x486E;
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
                throw new RuntimeException("su/catlean/EntityUtil14", exception);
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
            EntityUtil14.c[n11] = EntityUtil14.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil14.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil14.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

