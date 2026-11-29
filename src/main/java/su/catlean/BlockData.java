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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class BlockData {
    @NotNull
    private final BlockPos q;
    @NotNull
    private final Vec3d E;
    @NotNull
    private final Direction X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public BlockData(@NotNull BlockPos bp2, long a10, @NotNull Vec3d vec3d, @NotNull Direction dir) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(bp2, (String)((Object)BlockData.a("y", (int)8475, (long)(0x7DA7AB2C034492BEL ^ a10))));
        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)BlockData.a("y", (int)29351, (long)(0x1201988C93124101L ^ a10))));
        Intrinsics.checkNotNullParameter(dir, (String)((Object)BlockData.a("y", (int)2867, (long)(0xBAAD2E1D54D3891L ^ a10))));
        this.q = bp2;
        this.E = vec3d;
        this.X = dir;
    }

    @NotNull
    public final BlockPos x() {
        return this.q;
    }

    @NotNull
    public final Vec3d J() {
        return this.E;
    }

    @NotNull
    public final Direction Z() {
        return this.X;
    }

    @NotNull
    public final BlockPos w() {
        return this.q;
    }

    @NotNull
    public final Vec3d H() {
        return this.E;
    }

    @NotNull
    public final Direction D() {
        return this.X;
    }

    @NotNull
    public final BlockData L(@NotNull BlockPos bp2, int a10, char a11, @NotNull Vec3d vec3d, short a12, @NotNull Direction dir) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x5AE7D52AA09L;
        Intrinsics.checkNotNullParameter(bp2, (String)((Object)BlockData.a("y", (int)18393, (long)(0x6FE5A2622959BEACL ^ l10))));
        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)BlockData.a("y", (int)11790, (long)(0x5008F87F2559577AL ^ l10))));
        Intrinsics.checkNotNullParameter(dir, (String)((Object)BlockData.a("y", (int)30643, (long)(0x50D26B5540320EC5L ^ l10))));
        return new BlockData(bp2, l11, vec3d, dir);
    }

    public static BlockData s(BlockData f12, BlockPos blockPos, Vec3d vec3d, Direction direction, long l10, int n10, Object object) {
        int n11;
        int n12;
        int n13;
        int n14;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        long l11 = (l10 = a ^ l10) ^ 0x4301D165860CL;
                        n14 = (int)(l11 >>> 32);
                        n13 = (int)(l11 << 32 >>> 48);
                        n12 = (int)(l11 << 48 >>> 48);
                        callSite = ReflectionInterop.a("A", (long)1369662882778358177L, (long)l10);
                        try {
                            n11 = n10 & 1;
                            if (callSite != null) break block5;
                            if (n11 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        blockPos = f12.q;
                    }
                    n11 = n10 & WatermarkWidget;
                }
                try {
                    if (callSite != null) break block7;
                    if (n11 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                vec3d = f12.E;
            }
            n11 = n10 & 4;
        }
        if (n11 != 0) {
            direction = f12.X;
        }
        return f12.L(blockPos, n14, (char)n13, vec3d, (short)n12, direction);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4E22CEE3582BL;
        Direction direction = this.X;
        Vec3d vec3d = this.E;
        BlockPos blockPos = this.q;
        long cfr_ignored_0 = 0x49668E7D7EFD493EL ^ l10;
        long cfr_ignoredFixall = 0x1F9CFCCC1EA282A1L ^ l10;
        long cfr_ignored_2 = 0x21C17E96A65372BBL ^ l10;
        return "BlockData(bp=" + blockPos + ", vec3d=" + vec3d + ", dir=" + direction + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x35DB04EA291CL;
        int n10 = this.q.hashCode();
        long cfr_ignored_0 = 0x1CFFA695FB935479L ^ l10;
        n10 = n10 * 31 + this.E.hashCode();
        long cfr_ignoredFixall = 0x534EDC888D552DE0L ^ l10;
        n10 = n10 * 31 + this.X.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        BlockData f12;
        BlockData f13;
        block26: {
            boolean bl2;
            block24: {
                CallSite callSite;
                block25: {
                    Object object;
                    block22: {
                        block23: {
                            block20: {
                                block21: {
                                    long l10 = a ^ 0x7B0E5CAEFA15L;
                                    callSite = ReflectionInterop.a("A", (long)-7263993719985133166L, (long)l10);
                                    try {
                                        try {
                                            object = this;
                                            if (callSite != null) break block20;
                                            if (object != other) break block21;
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
                                    if (callSite != null) break block22;
                                    if (object instanceof BlockData) break block23;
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
                    f13 = (BlockData)object;
                    try {
                        try {
                            bl2 = Intrinsics.areEqual(this.q, f13.q);
                            if (callSite != null) break block24;
                            if (bl2) break block25;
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
                try {
                    f12 = this;
                    if (callSite != null) break block26;
                    bl2 = Intrinsics.areEqual(f12.E, f13.E);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!bl2) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            f12 = this;
        }
        try {
            if (f12.X != f13.X) {
                return false;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        BlockData.a = KeyCombiner.a(7539751810343548462L, 6044172492068364310L, MethodHandles.lookup().lookupClass()).a(19453360100194L);
                        BlockData.d = new HashMap<K, V>(13);
                        var11 = BlockData.a ^ 114507926130981L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[9];
                        var18_4 = 0;
                        var17_5 = "8(~+!\u00d0g\u00fc\u00daB\u00db\u00d5\u00e7\u00dbi\u00f1 4_\u00ce\u009f\u00e1}\u00049\u0093w\u00a8\u00a9 \u00a0\u0015\u00d6r\u00d1l\u00e5g\u00a4\r\u00cb\u00b8\u0088\u00b3X\f\u00cf\u0080\u008f\u0010*\u008f\u0000 \u00dc\u00f7\u0006A56i_\u0097/h4\u0010<\u009ba'\u0000\u0082\u001a\u00e9\u008c\u00bb}V\u00c0\u00ee\u0098_\u0010\u00dc\u00ef\u00e1A\\<\f\\\u00b5BJ\u00fe\u007f\u0017\u00f9\u0006\u0010\u0097\b\u00b7hkO/\u00c3\f\t\u00c1\u0082\u0086\"OBFSTR\u0010\u00d3nb\u0094\u00c7\u0002VP\u000b7@\u0011\u0001\u00c0\u009b\u00a4";
                        var19_6 = "8(~+!\u00d0g\u00fc\u00daB\u00db\u00d5\u00e7\u00dbi\u00f1 4_\u00ce\u009f\u00e1}\u00049\u0093w\u00a8\u00a9 \u00a0\u0015\u00d6r\u00d1l\u00e5g\u00a4\r\u00cb\u00b8\u0088\u00b3X\f\u00cf\u0080\u008f\u0010*\u008f\u0000 \u00dc\u00f7\u0006A56i_\u0097/h4\u0010<\u009ba'\u0000\u0082\u001a\u00e9\u008c\u00bb}V\u00c0\u00ee\u0098_\u0010\u00dc\u00ef\u00e1A\\<\f\\\u00b5BJ\u00fe\u007f\u0017\u00f9\u0006\u0010\u0097\b\u00b7hkO/\u00c3\f\t\u00c1\u0082\u0086\"OBFSTR\u0010\u00d3nb\u0094\u00c7\u0002VP\u000b7@\u0011\u0001\u00c0\u009b\u00a4".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = BlockData.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "f\u00c8\u0004\u00d9\u00f4_\u00b2\u009a\u00c6\\E\u009c\u008e\u0088\u00b6\u008e\u0018\u00c6\u00eaC#\u0083VD\u00c4W;X\u0093E\u00fc=\u0002d\u00e3!\u008f\u00e8d\u00cf\u00ed";
                            var19_6 = "f\u00c8\u0004\u00d9\u00f4_\u00b2\u009a\u00c6\\E\u009c\u008e\u0088\u00b6\u008e\u0018\u00c6\u00eaC#\u0083VD\u00c4W;X\u0093E\u00fc=\u0002d\u00e3!\u008f\u00e8d\u00cf\u00ed".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = BlockData.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                BlockData.b = var20_3;
                BlockData.c = new String[9];
                BlockData.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u0099\u00dca\u001c\u001dy\u007f\u0099o\u00ee\u0001\u00c4\u00ac\u0013u\u0092";
                var5_15 = "\u0099\u00dca\u001c\u001dy\u007f\u0099o\u00ee\u0001\u00c4\u00ac\u0013u\u0092".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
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
        BlockData.e = var6_12;
        BlockData.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD59;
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
                throw new RuntimeException("su/catlean/BlockData", exception);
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
            BlockData.c[n11] = BlockData.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BlockData.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BlockData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1827;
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
                throw new RuntimeException("su/catlean/BlockData", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BlockData.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BlockData.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BlockData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockData.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

