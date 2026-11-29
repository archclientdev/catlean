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

import java.io.File;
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
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Internal41;
import su.catlean.SharedConfig;

public final class ReflectionUtil161
implements Internal41 {
    @NotNull
    private final Json N;
    @NotNull
    private final File C;
    public SharedConfig H;
    private static boolean t;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil161(long a10, @NotNull Json json) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(json, (String)((Object)ReflectionUtil161.a("f", (int)28126, (long)(0x4189BD0BF98D10D9L ^ a10))));
        this.N = json;
        this.C = new File(ReflectionUtil87.e(), (String)((Object)ReflectionUtil161.a("f", (int)1605, (long)(0x65C9BC3EF55E7B40L ^ a10))));
    }

    @NotNull
    public final SharedConfig A(long l10) {
        block4: {
            block5: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)5524868001525147384L, (long)l10);
                try {
                    SharedConfig zw2;
                    try {
                        if (callSite != false) break block4;
                        zw2 = this.H;
                        if (zw2 == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    return zw2;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil161.a("f", (int)30631, (long)(0x2C7D1DEBEBBB07DFL ^ l10))));
        }
        return null;
    }

    public final void J(long a10, @NotNull SharedConfig zw2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(zw2, (String)((Object)ReflectionUtil161.a("f", (int)30636, (long)(0x61D5198E07EE794AL ^ a10))));
        this.H = zw2;
    }

    @Override
    public void N(long l10) {
        Object object;
        ReflectionUtil161 vp2;
        long l11;
        block5: {
            Object object2;
            long l12;
            block4: {
                long l13 = l10;
                l11 = l13 ^ 0x484DE8CB7DD1L;
                l12 = l13 ^ 0xB42160F410AL;
                try {
                    vp2 = this;
                    if (!this.C.createNewFile()) break block4;
                    object = new SharedConfig(null, l12, null, null, null, false, (int)ReflectionUtil161.b("b", (int)5626, (long)(0x3BA1C99C5FC897B9L ^ l10)), null);
                    break block5;
                }
                catch (Exception exception) {
                    throw new Exception();
                }
            }
            ReflectionUtil161 vp3 = vp2;
            try {
                vp2 = vp3;
                object2 = this.N;
                String string = FilesKt.readText$default(this.C, null, 1, null);
                boolean bl2 = false;
                ((Json)object2).getSerializersModule();
                object2 = (SharedConfig)((Json)object2).decodeFromString(SharedConfig.w.h(), string);
            }
            catch (Exception exception) {
                vp2 = vp3;
                Mc.T().warn((String)((Object)ReflectionUtil161.a("f", (int)21806, (long)(0x12036802CA5669E9L ^ l10))));
                object2 = new SharedConfig(null, l12, null, null, null, false, (int)ReflectionUtil161.b("b", (int)16875, (long)(0x2035D5E7696143A9L ^ l10)), null);
            }
            object = object2;
        }
        vp2.J(l11, (SharedConfig)object);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x365B70317CFCL;
        Json json = this.N;
        SharedConfig zw2 = this.A(l11);
        boolean bl2 = false;
        json.getSerializersModule();
        FilesKt.writeText$default(this.C, json.encodeToString(SharedConfig.w.h(), zw2), null, WatermarkWidget, null);
    }

    public static void I(boolean bl2) {
        t = bl2;
    }

    public static boolean Y() {
        return t;
    }

    public static boolean h() {
        boolean bl2 = ReflectionUtil161.Y();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil161.a(numberFormatException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil161.a = KeyCombiner.a(8482303137219059375L, 733334640613306951L, MethodHandles.lookup().lookupClass()).a(103262147764874L);
                        var20 = ReflectionUtil161.a ^ 135324028249070L;
                        ReflectionUtil161.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)-1359841415421287722L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u0005Q\u00983\u00a3v\u00f2\u0087+\nGM\u00814\u00f6l$Zm\u0095\u00b7R]\u0082;\u00ea\u00b0\u00a2\u00d3D\u00f2%u!!\u0080(\u001fE*\u00dbA\u00faZ\u00dc\u0093\u00e6\u009b\u00dc\"r\u009d\u00f5C\u00b0\u0090\u00ba\u00aej\u0016\u00a6\bc\u00d6\u0000\u00e4\"\u00c3\u0080\u0003\u00ce\u00e2\u00c8i\r\u00d4\f\u00eev\u00a2]\u00c3\u00f6\u00c8v\u0015\u0013{ \u00cd\u00a8\u00e6\u008c\u001aJ\u00bd\u00ae\u00c2\u0094\u00c7)6P\u00f8EabkD\u0003\u00bb\u000e\u001c<\u00c7q\u0089tD\u00f3\u001b\u0010\u00eeb\u00e3\u00f8\"J\u00a3\u00e0\u00fc\u0011X\u00f4\u000f(\u00b2\u00b4";
                        var17_6 = "\u0005Q\u00983\u00a3v\u00f2\u0087+\nGM\u00814\u00f6l$Zm\u0095\u00b7R]\u0082;\u00ea\u00b0\u00a2\u00d3D\u00f2%u!!\u0080(\u001fE*\u00dbA\u00faZ\u00dc\u0093\u00e6\u009b\u00dc\"r\u009d\u00f5C\u00b0\u0090\u00ba\u00aej\u0016\u00a6\bc\u00d6\u0000\u00e4\"\u00c3\u0080\u0003\u00ce\u00e2\u00c8i\r\u00d4\f\u00eev\u00a2]\u00c3\u00f6\u00c8v\u0015\u0013{ \u00cd\u00a8\u00e6\u008c\u001aJ\u00bd\u00ae\u00c2\u0094\u00c7)6P\u00f8EabkD\u0003\u00bb\u000e\u001c<\u00c7q\u0089tD\u00f3\u001b\u0010\u00eeb\u00e3\u00f8\"J\u00a3\u00e0\u00fc\u0011X\u00f4\u000f(\u00b2\u00b4".length();
                        var14_7 = 88;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil161.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u009d/\u0013\u00dfA\u00eb>l~F\u00de\u00bd\u0083\u00c3\u00a2\u00ac\u0010\u00c3\u00b898\u00e8uha\u009dZO\u00e4\u0088\u009e\u00ca\u00e7";
                            var17_6 = "\u009d/\u0013\u00dfA\u00eb>l~F\u00de\u00bd\u0083\u00c3\u00a2\u00ac\u0010\u00c3\u00b898\u00e8uha\u009dZO\u00e4\u0088\u009e\u00ca\u00e7".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil161.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ReflectionUtil161.b = var18_3;
                ReflectionUtil161.c = new String[5];
                ReflectionUtil161.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u0002z\u00c4\u00eek\u00827[\u00db\u0001\u00a1@1\u00cf\u009f\u00d2";
                var5_15 = "\u0002z\u00c4\u00eek\u00827[\u00db\u0001\u00a1@1\u00cf\u009f\u00d2".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ReflectionUtil161.e = var6_12;
        ReflectionUtil161.f = new Integer[WatermarkWidget];
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3DF8;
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
                throw new RuntimeException("su/catlean/ReflectionUtil161", exception);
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
            ReflectionUtil161.c[n11] = ReflectionUtil161.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil161.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil161" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x37C;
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
                throw new RuntimeException("su/catlean/ReflectionUtil161", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil161.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil161.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil161" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil161.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil161.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

