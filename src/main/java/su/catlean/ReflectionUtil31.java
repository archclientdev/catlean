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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil31 {
    private final double c;
    private final double U;
    private final double G;
    private final double E;
    private final double H;
    private final double k;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public ReflectionUtil31(double westDelta, double eastDelta, double northDelta, double southDelta, double upDelta, double downDelta) {
        this.c = westDelta;
        this.U = eastDelta;
        this.G = northDelta;
        this.E = southDelta;
        this.H = upDelta;
        this.k = downDelta;
    }

    public final double g() {
        return this.c;
    }

    public final double I() {
        return this.U;
    }

    public final double e() {
        return this.G;
    }

    public final double P() {
        return this.E;
    }

    public final double q() {
        return this.H;
    }

    public final double U() {
        return this.k;
    }

    public final double H() {
        return this.c;
    }

    public final double j() {
        return this.U;
    }

    public final double W() {
        return this.G;
    }

    public final double d() {
        return this.E;
    }

    public final double x() {
        return this.H;
    }

    public final double E() {
        return this.k;
    }

    @NotNull
    public final ReflectionUtil31 Q(double westDelta, double eastDelta, double northDelta, double southDelta, double upDelta, double downDelta) {
        return new ReflectionUtil31(westDelta, eastDelta, northDelta, southDelta, upDelta, downDelta);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ReflectionUtil31 i(ReflectionUtil31 var0, long var1_2, double var3_3, double var5_4, double var7_5, double var9_6, double var11_7, double var13_8, int var15_9, Object var16Fixall) {
        block22: {
            block23: {
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        block14: {
                                            block15: {
                                                var1_2 = ReflectionUtil31.a ^ var1_2;
                                                var17_10 = ReflectionInterop.a("A", (long)-4618187196084515636L, (long)var1_2);
                                                try {
                                                    EnumHolder135 = var15_9 & 1;
                                                    if (var17_10 != false) break block14;
                                                    if (EnumHolder135 == 0) break block15;
                                                }
                                                catch (NumberFormatException Proxy) {
                                                    throw new NumberFormatException();
                                                }
                                                var3_3 = var0.c;
                                            }
                                            EnumHolder135 = var15_9 & WatermarkWidget;
                                        }
                                        try {
                                            ShaderManager = var17_10;
                                            if (var1_2 > 0L) {
                                                if (ShaderManager != false) break block16;
                                                if (EnumHolder135 == 0) break block17;
                                            }
                                            ** GOTO lbl33
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        var5_4 = var0.U;
                                    }
                                    EnumHolder135 = var15_9 & 4;
                                }
                                try {
                                    ShaderManager = var17_10;
lbl33:
                                    // WatermarkWidget sources

                                    if (var1_2 > 0L) {
                                        if (ShaderManager != false) break block18;
                                        if (EnumHolder135 == 0) break block19;
                                    }
                                    ** GOTO lbl48
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var7_5 = var0.G;
                            }
                            EnumHolder135 = var15_9 & ReflectionUtil31.b("a", (int)28490, (long)(6113631779017065694L ^ var1_2));
                        }
                        try {
                            ShaderManager = var17_10;
lbl48:
                            // WatermarkWidget sources

                            if (var1_2 > 0L) {
                                if (ShaderManager != false) break block20;
                                if (EnumHolder135 == 0) break block21;
                            }
                            ** GOTO lbl63
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var9_6 = var0.E;
                    }
                    EnumHolder135 = var15_9 & ReflectionUtil31.b("a", (int)14872, (long)(784016708649341325L ^ var1_2));
                }
                try {
                    ShaderManager = var17_10;
lbl63:
                    // WatermarkWidget sources

                    if (ShaderManager != false) break block22;
                    if (EnumHolder135 == 0) break block23;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var11_7 = var0.H;
            }
            EnumHolder135 = var15_9 & ReflectionUtil31.b("a", (int)31418, (long)(7763483748068495656L ^ var1_2));
        }
        if (EnumHolder135 != 0) {
            var13_8 = var0.k;
        }
        return var0.Q(var3_3, var5_4, var7_5, var9_6, var11_7, var13_8);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1435005CE358L;
        double d10 = this.k;
        double d11 = this.H;
        double d12 = this.E;
        double d13 = this.G;
        double d14 = this.U;
        double d15 = this.c;
        long cfr_ignored_0 = 0x1710E9FD4252DD00L ^ l10;
        long cfr_ignoredFixall = 0x6526445924678120L ^ l10;
        long cfr_ignored_2 = 0x56CC8CF9A244F908L ^ l10;
        long cfr_ignored_3 = 0x574DEB8575467762L ^ l10;
        long cfr_ignored_4 = 0x51593232BDA4E367L ^ l10;
        long cfr_ignored_5 = 0x5EBC8EEFFB098849L ^ l10;
        return "DirectionDeltas(westDelta=" + d15 + ", eastDelta=" + d14 + ", northDelta=" + d13 + ", southDelta=" + d12 + ", upDelta=" + d11 + ", downDelta=" + d10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x19255BF845CAL;
        int n10 = Double.hashCode(this.c);
        long cfr_ignored_0 = 0x5D7FB9EFBCA74C50L ^ l10;
        n10 = n10 * 31 + Double.hashCode(this.U);
        long cfr_ignoredFixall = 0x3E745AAB7D4AAB52L ^ l10;
        n10 = n10 * 31 + Double.hashCode(this.G);
        long cfr_ignored_2 = 0x3E745AAB7D4AAB52L ^ l10;
        n10 = n10 * 31 + Double.hashCode(this.E);
        long cfr_ignored_3 = 0x3E745AAB7D4AAB52L ^ l10;
        n10 = n10 * 31 + Double.hashCode(this.H);
        long cfr_ignored_4 = 0x3E745AAB7D4AAB52L ^ l10;
        n10 = n10 * 31 + Double.hashCode(this.k);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block46: {
            block47: {
                int n11;
                block44: {
                    ReflectionUtil31 cx2;
                    block45: {
                        block42: {
                            block43: {
                                block40: {
                                    block41: {
                                        block38: {
                                            block39: {
                                                block36: {
                                                    block37: {
                                                        Object object;
                                                        block34: {
                                                            block35: {
                                                                block32: {
                                                                    block33: {
                                                                        long l10 = a ^ 0x41216859D4C4L;
                                                                        n11 = 37;
                                                                        try {
                                                                            try {
                                                                                object = this;
                                                                                if (n11 == 0) break block32;
                                                                                if (object != other) break block33;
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
                                                                        if (n11 == 0) break block34;
                                                                        if (object instanceof ReflectionUtil31) break block35;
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
                                                        cx2 = (ReflectionUtil31)object;
                                                        try {
                                                            try {
                                                                n10 = Double.compare(this.c, cx2.c);
                                                                if (n11 == 0) break block36;
                                                                if (n10 == 0) break block37;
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
                                                    n10 = Double.compare(this.U, cx2.U);
                                                }
                                                try {
                                                    try {
                                                        if (n11 == 0) break block38;
                                                        if (n10 == 0) break block39;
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
                                            n10 = Double.compare(this.G, cx2.G);
                                        }
                                        try {
                                            try {
                                                if (n11 == 0) break block40;
                                                if (n10 == 0) break block41;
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
                                    n10 = Double.compare(this.E, cx2.E);
                                }
                                try {
                                    try {
                                        if (n11 == 0) break block42;
                                        if (n10 == 0) break block43;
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
                            n10 = Double.compare(this.H, cx2.H);
                        }
                        try {
                            try {
                                if (n11 == 0) break block44;
                                if (n10 == 0) break block45;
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
                    n10 = Double.compare(this.k, cx2.k);
                }
                try {
                    try {
                        if (n11 == 0) break block46;
                        if (n10 == 0) break block47;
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
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil31.a = KeyCombiner.a(5294132726303372715L, 4094330852851735031L, MethodHandles.lookup().lookupClass()).a(137813031206266L);
                        ReflectionUtil31.e = new HashMap<K, V>(13);
                        var11 = ReflectionUtil31.a ^ 47575461363217L;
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
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "\u00cfAO 1\u00d5\u0018\u00ec\u0097\u0019\u00b4+\u00ecy\u00a8\u008d\u0099\OBFSTR\u0018\u0005\u00c92-\u00b862\u008fdHr\u00e1 \u0000\u00b2\u0096\t&\u00b9\u0083~@\u009d\u0016\u00b5\u00f1\u008a\u000f\rFn)\u0085\u00c4\\\u0001z\u00ec\u009b\u00ea\u001b\u00a0\u00f5\u00de\u0003 f\n\u00006t'\u00d4\u00ec\n:z:\u00fa\u00ab\u00fa\u00d6M\u0080l\u00fc\u0018Ul\u0019\u00eb\u00d0\u00a8\u0003\u00b2i\u00dfd \u00c9\"\u00f3^\u00cdAuh\u000bO\u00de\u0016\u00f8\u00c0\u00e3\u00da\u0099c\u00e8\u009cJ\u0018\u00c0\u009d\u00fd\t\u00cdD\u00d9h\u00e4\u00fb";
                        var19_6 = "\u00cfAO 1\u00d5\u0018\u00ec\u0097\u0019\u00b4+\u00ecy\u00a8\u008d\u0099\OBFSTR\u0018\u0005\u00c92-\u00b862\u008fdHr\u00e1 \u0000\u00b2\u0096\t&\u00b9\u0083~@\u009d\u0016\u00b5\u00f1\u008a\u000f\rFn)\u0085\u00c4\\\u0001z\u00ec\u009b\u00ea\u001b\u00a0\u00f5\u00de\u0003 f\n\u00006t'\u00d4\u00ec\n:z:\u00fa\u00ab\u00fa\u00d6M\u0080l\u00fc\u0018Ul\u0019\u00eb\u00d0\u00a8\u0003\u00b2i\u00dfd \u00c9\"\u00f3^\u00cdAuh\u000bO\u00de\u0016\u00f8\u00c0\u00e3\u00da\u0099c\u00e8\u009cJ\u0018\u00c0\u009d\u00fd\t\u00cdD\u00d9h\u00e4\u00fb".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil31.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "g\u001b\u0014\u00e5\u0083\u00f6j\u0015\u00d9\t\u0011\u00c4\u00ec\u0001\u00b4&\u008d\u00ddd\u00f0' \u00c19\u00dad\u0003\u00b6\u009e:q\u0082,\u001a\u00a3pYe\u00f8R\u00a6\u0080n\u00c7Q\u00b7\u0007\u00a6\u0018S|\u00a9\u00e5\u0012\t\u00ab\u00da\u00basJ\b[@r\u0005\u00a0\u00e8\u008d'\u00a7K\u0081\u009f";
                            var19_6 = "g\u001b\u0014\u00e5\u0083\u00f6j\u0015\u00d9\t\u0011\u00c4\u00ec\u0001\u00b4&\u008d\u00ddd\u00f0' \u00c19\u00dad\u0003\u00b6\u009e:q\u0082,\u001a\u00a3pYe\u00f8R\u00a6\u0080n\u00c7Q\u00b7\u0007\u00a6\u0018S|\u00a9\u00e5\u0012\t\u00ab\u00da\u00basJ\b[@r\u0005\u00a0\u00e8\u008d'\u00a7K\u0081\u009f".length();
                            var16_7 = 48;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil31.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                ReflectionUtil31.b = var20_3;
                ReflectionUtil31.d = new String[6];
                ReflectionUtil31.h = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "z\u0019'`FXt!\u00a5#\u00ad\u00ef\u00adT^\u0091m\u009f\u00bcC\u00a9D\u00e6\u00d5";
                var5_15 = "z\u0019'`FXt!\u00a5#\u00ad\u00ef\u00adT^\u0091m\u009f\u00bcC\u00a9D\u00e6\u00d5".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0087!\u0001#J\u001eX'<\u00d4\u0091*T+L\u00ae";
                    var5_15 = "\u0087!\u0001#J\u001eX'<\u00d4\u0091*T+L\u00ae".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil31.f = var6_12;
        ReflectionUtil31.g = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5692;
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
                throw new RuntimeException("su/catlean/ReflectionUtil31", exception);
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
            ReflectionUtil31.d[n11] = ReflectionUtil31.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil31.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5515;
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
                throw new RuntimeException("su/catlean/ReflectionUtil31", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil31.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil31.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil31.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil31.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

