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

import java.awt.Color;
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
import su.catlean.KeyCombiner;

public final class ReflectionUtil156 {
    @NotNull
    private final Vec3d O;
    @NotNull
    private final Vec3d z;
    @NotNull
    private final Color a;
    @NotNull
    private final Color R;
    private final boolean Z;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    public ReflectionUtil156(@NotNull Vec3d start, @NotNull Vec3d end, @NotNull Color startColor, @NotNull Color endColor, long a10, boolean ignoreFrustrum) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(start, (String)((Object)ReflectionUtil156.a("v", (int)19602, (long)(0x5B60FE48AE9C7F32L ^ a10))));
        Intrinsics.checkNotNullParameter(end, (String)((Object)ReflectionUtil156.a("v", (int)30312, (long)(0x319D553CC11045CAL ^ a10))));
        Intrinsics.checkNotNullParameter(startColor, (String)((Object)ReflectionUtil156.a("v", (int)6096, (long)(0x399A87F99657A471L ^ a10))));
        Intrinsics.checkNotNullParameter(endColor, (String)((Object)ReflectionUtil156.a("v", (int)28013, (long)(0x2CC4ABD412785ECEL ^ a10))));
        this.O = start;
        this.z = end;
        this.a = startColor;
        this.R = endColor;
        this.Z = ignoreFrustrum;
    }

    public /* synthetic */ v4(Vec3d vec3d, char c10, Vec3d vec3d2, Color color, long l10, Color color2, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x6CC8B6B65EEFL;
        if ((n10 & (int)f) != 0) {
            bl2 = false;
        }
        this(vec3d, vec3d2, color, color2, l12, bl2);
    }

    @NotNull
    public final Vec3d j() {
        return this.O;
    }

    @NotNull
    public final Vec3d D() {
        return this.z;
    }

    @NotNull
    public final Color T() {
        return this.a;
    }

    @NotNull
    public final Color E() {
        return this.R;
    }

    public final boolean k() {
        return this.Z;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil156.b = KeyCombiner.a(6486390720279403181L, 572086267155791475L, MethodHandles.lookup().lookupClass()).a(105295636332530L);
                    ReflectionUtil156.e = new HashMap<K, V>(13);
                    var5 = ReflectionUtil156.b ^ 94218011081779L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[4];
                    var12_4 = 0;
                    var11_5 = "\u00b0IX\u00d4\u00e2\u0018#\u00a8X\u00fa\u00a4\u0011\u00d4c\u00ae\u00d2 \u009c{\u00bd](\u008f\u0082\u00c3\u00b8\u00fe\u0017/u\u001c\u00d4\u009at\u001ak\u00cdaY\u00e1\u00f7\u00fa1\u0096\u00d6\u00e8\u001dT\u0007";
                    var13_6 = "\u00b0IX\u00d4\u00e2\u0018#\u00a8X\u00fa\u00a4\u0011\u00d4c\u00ae\u00d2 \u009c{\u00bd](\u008f\u0082\u00c3\u00b8\u00fe\u0017/u\u001c\u00d4\u009at\u001ak\u00cdaY\u00e1\u00f7\u00fa1\u0096\u00d6\u00e8\u001dT\u0007".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil156.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = ">A\u00cb\"5\u009em\"\u00a6\u00c9\u00d5R:\u009fuv\u0018m\u0005\u00aa\f\u00ea\u0012\u00d9\u0013\u0091\u00ae\u00d3\u00eb2\u00a6eh\u00a6>Q\u00eb\u00d0\u0086X\\";
                        var13_6 = ">A\u00cb\"5\u009em\"\u00a6\u00c9\u00d5R:\u009fuv\u0018m\u0005\u00aa\f\u00ea\u0012\u00d9\u0013\u0091\u00ae\u00d3\u00eb2\u00a6eh\u00a6>Q\u00eb\u00d0\u0086X\\".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ReflectionUtil156.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            ReflectionUtil156.c = var14_3;
            ReflectionUtil156.d = new String[4];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -8827292019377997308L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ReflectionUtil156.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6EB6;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil156", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            ReflectionUtil156.d[n11] = ReflectionUtil156.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil156.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil156" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil156.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

