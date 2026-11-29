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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class RenderPosition {
    @NotNull
    private final BlockPos E;
    @NotNull
    private final Direction t;
    private final float c;
    private final float T;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public RenderPosition(@NotNull BlockPos pos, @NotNull Direction side, float damage, float selfDamage, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)RenderPosition.a("s", (int)22860, (long)(0x3A27F5A42CB7B0BBL ^ a10))));
        Intrinsics.checkNotNullParameter(side, (String)((Object)RenderPosition.a("s", (int)8004, (long)(0x6DC8F6C31FE9F6B4L ^ a10))));
        this.E = pos;
        this.t = side;
        this.c = damage;
        this.T = selfDamage;
    }

    @NotNull
    public final BlockPos z() {
        return this.E;
    }

    @NotNull
    public final Direction K() {
        return this.t;
    }

    public final float N() {
        return this.c;
    }

    public final float x() {
        return this.T;
    }

    @NotNull
    public final BlockPos s() {
        return this.E;
    }

    @NotNull
    public final Direction T() {
        return this.t;
    }

    public final float g() {
        return this.c;
    }

    public final float m() {
        return this.T;
    }

    @NotNull
    public final RenderPosition I(@NotNull BlockPos pos, @NotNull Direction side, float damage, long a10, float selfDamage) {
        long l10 = (a10 = a ^ a10) ^ 0x5D13E91CD578L;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)RenderPosition.a("s", (int)3443, (long)(0x35902CF1297D8C42L ^ a10))));
        Intrinsics.checkNotNullParameter(side, (String)((Object)RenderPosition.a("s", (int)9392, (long)(0x551AFA25F5FF2587L ^ a10))));
        return new RenderPosition(pos, side, damage, selfDamage, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ RenderPosition y(RenderPosition var0, BlockPos var1Fixall, Direction var2_2, float var3_3, float var4_4, int var5_5, Object var6_6, long var7_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var9_8 = (var7_7 = RenderPosition.a ^ var7_7) ^ 131628706669347L;
                                var11_9 = ReflectionInterop.a("A", (long)-7296662108817761625L, (long)var7_7);
                                try {
                                    EnumHolder135 = var5_5 & 1;
                                    if (var11_9 == false) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.E;
                            }
                            EnumHolder135 = var5_5 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var7_7 >= 0L) {
                                if (ShaderManager == false) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.t;
                    }
                    EnumHolder135 = var5_5 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager == false) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var3_3 = var0.c;
            }
            EnumHolder135 = var5_5 & RenderPosition.b("p", (int)5028, (long)(1782858075560942776L ^ var7_7));
        }
        if (EnumHolder135 != 0) {
            var4_4 = var0.T;
        }
        return var0.I(var1Fixall, var2_2, var3_3, var9_8, var4_4);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x51E485B8D400L;
        float f10 = this.T;
        float f11 = this.c;
        Direction direction = this.t;
        BlockPos blockPos = this.E;
        long cfr_ignored_0 = 0x27AB9DCFE010A755L ^ l10;
        long cfr_ignoredFixall = 0x4EC2DCA16B5AF10CL ^ l10;
        long cfr_ignored_2 = 0x115918CD99A13E8CL ^ l10;
        long cfr_ignored_3 = 0x536E98570BBB64E3L ^ l10;
        return "RenderPosition(pos=" + blockPos + ", side=" + direction + ", damage=" + f11 + ", selfDamage=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x7A4CBA73C5C5L;
        int n10 = this.E.hashCode();
        long cfr_ignored_0 = 0x31BE0571A110D1D0L ^ l10;
        n10 = n10 * 31 + this.CatleanPacket.hashCode();
        long cfr_ignoredFixall = 0x473B6BEB1BFD3833L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.c);
        long cfr_ignored_2 = 0x473B6BEB1BFD3833L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.T);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block34: {
            block35: {
                boolean bl2;
                block32: {
                    RenderPosition by2;
                    block33: {
                        RenderPosition by3;
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = a ^ 0x7067004293FDL;
                                                        bl2 = false;
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (bl2) break block24;
                                                                if (object != other) break block25;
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
                                                        if (bl2) break block26;
                                                        if (object instanceof RenderPosition) break block27;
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
                                        by2 = (RenderPosition)object;
                                        try {
                                            try {
                                                by3 = this;
                                                if (bl2) break block28;
                                                if (Intrinsics.areEqual(by3.E, by2.E)) break block29;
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
                                    by3 = this;
                                }
                                try {
                                    try {
                                        if (bl2) break block30;
                                        if (by3.t == by2.t) break block31;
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
                            by3 = this;
                        }
                        try {
                            try {
                                n10 = Float.compare(by3.c, by2.c);
                                if (bl2) break block32;
                                if (n10 == 0) break block33;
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
                    n10 = Float.compare(this.T, by2.T);
                }
                try {
                    try {
                        if (bl2) break block34;
                        if (n10 == 0) break block35;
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
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        RenderPosition.a = KeyCombiner.a(5903710198460558439L, 3156393677444980432L, MethodHandles.lookup().lookupClass()).a(160613932945789L);
                        RenderPosition.e = new HashMap<K, V>(13);
                        var11 = RenderPosition.a ^ 71342651894401L;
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
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "|\u00d2e\u0093\b=&\u0013\u0010o\u00e2\u00ac\u00f0l\u008b\u0086\u007f\u0097\u00c3\u00e1\u009cG\u007f[\u00de\u00c7\u00d1\u0092\u0097\u0006\u00b1D\u0010{\u00cb\u0080\u00c9*\u0080\u00d4\u009aqVPFJ]\u00c8[ .\u009b2\u00b9\u008a\u00e2\u0010L0\u00e1\u00a4[\u00edkGq\u00d9;j\u00d7X\u00b1t\u00d3\u00e4\u0007\u00fa\u00cb\u00a5\u0095\u0001\u00be\u0010\u000e \u0012\u00cd2n\u00dd1|\u009e\u008b\u009c\r.\u008d\u0086\u0010\u00fcT\u0090\u0090`\u00c4>Ss\u00da\u00d2\u00cajZ$E0\u008bl\u00e1\u00ce+\u00b1\u0091\u0081\u00ee\u007f\u00d8'\u00c1q\u0089_\u00b8uP+\"\u00e4\u00a6R2\u00e1\u0014h\u00a7Q\u0098\r\u0016\u000b\u001aB!\nJ\u00f3\u00a5\u00a6\u00f4\u00f0/o\u00ce)";
                        var19_6 = "|\u00d2e\u0093\b=&\u0013\u0010o\u00e2\u00ac\u00f0l\u008b\u0086\u007f\u0097\u00c3\u00e1\u009cG\u007f[\u00de\u00c7\u00d1\u0092\u0097\u0006\u00b1D\u0010{\u00cb\u0080\u00c9*\u0080\u00d4\u009aqVPFJ]\u00c8[ .\u009b2\u00b9\u008a\u00e2\u0010L0\u00e1\u00a4[\u00edkGq\u00d9;j\u00d7X\u00b1t\u00d3\u00e4\u0007\u00fa\u00cb\u00a5\u0095\u0001\u00be\u0010\u000e \u0012\u00cd2n\u00dd1|\u009e\u008b\u009c\r.\u008d\u0086\u0010\u00fcT\u0090\u0090`\u00c4>Ss\u00da\u00d2\u00cajZ$E0\u008bl\u00e1\u00ce+\u00b1\u0091\u0081\u00ee\u007f\u00d8'\u00c1q\u0089_\u00b8uP+\"\u00e4\u00a6R2\u00e1\u0014h\u00a7Q\u0098\r\u0016\u000b\u001aB!\nJ\u00f3\u00a5\u00a6\u00f4\u00f0/o\u00ce)".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = RenderPosition.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\bW\u00a6K6QD\u000b{\u00cc\u00bdIe\u00fcz\u00b4\u0010H*\u00a269\u00b2\u00cch\u00e7o\u001c\u00d9J\u00adE\u0083";
                            var19_6 = "\bW\u00a6K6QD\u000b{\u00cc\u00bdIe\u00fcz\u00b4\u0010H*\u00a269\u00b2\u00cch\u00e7o\u001c\u00d9J\u00adE\u0083".length();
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
                            var20_3[var18_4++] = RenderPosition.a(var21_9).intern();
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
                RenderPosition.b = var20_3;
                RenderPosition.d = new String[8];
                RenderPosition.h = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = ":u\u0005\u001ej\u00fa\u0014d\u0081UWmF\u00bd\u009dl#{\u00e9 \u00985U\u00d8";
                var5_15 = ":u\u0005\u001ej\u00fa\u0014d\u0081UWmF\u00bd\u009dl#{\u00e9 \u00985U\u00d8".length();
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
        RenderPosition.f = var6_12;
        RenderPosition.g = new Integer[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x459;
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
                throw new RuntimeException("su/catlean/RenderPosition", exception);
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
            RenderPosition.d[n11] = RenderPosition.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderPosition.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderPosition" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x14EF;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/RenderPosition", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderPosition.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RenderPosition.b(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderPosition" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderPosition.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderPosition.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

