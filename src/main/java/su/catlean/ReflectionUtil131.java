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

final class ReflectionUtil131 {
    private final double E;
    private final double p;
    private final double L;
    private final float I;
    private final float u;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil131(double x10, double y10, double z10, float yaw, float pitch) {
        this.E = x10;
        this.p = y10;
        this.L = z10;
        this.I = yaw;
        this.u = pitch;
    }

    public final double M() {
        return this.E;
    }

    public final double K() {
        return this.p;
    }

    public final double x() {
        return this.L;
    }

    public final float W() {
        return this.I;
    }

    public final float l() {
        return this.u;
    }

    public final double N() {
        return this.E;
    }

    public final double I() {
        return this.p;
    }

    public final double q() {
        return this.L;
    }

    public final float Z() {
        return this.I;
    }

    public final float E() {
        return this.u;
    }

    @NotNull
    public final ReflectionUtil131 k(double x10, double y10, double z10, float yaw, float pitch) {
        return new ReflectionUtil131(x10, y10, z10, yaw, pitch);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ReflectionUtil131 F(ReflectionUtil131 var0, double var1Fixall, double var3_2, double var5_3, float var7_4, float var8_5, int var9_6, char var10_7, Object var11_8, int var12_9, short var13_10) {
        block20: {
            block21: {
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                block14: {
                                    block15: {
                                        var14_11 = ((long)var10_7 << 48 | (long)var12_9 << 32 >>> 16 | (long)var13_10 << 48 >>> 48) ^ ReflectionUtil131.a;
                                        var16_12 = ReflectionInterop.a("A", (long)4910289590831566548L, (long)var14_11);
                                        try {
                                            EnumHolder135 = var9_6 & 1;
                                            if (var16_12 == null) break block14;
                                            if (EnumHolder135 == 0) break block15;
                                        }
                                        catch (NumberFormatException Proxy) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.E;
                                    }
                                    EnumHolder135 = var9_6 & WatermarkWidget;
                                }
                                try {
                                    ShaderManager = var16_12;
                                    if (var13_10 > 0) {
                                        if (ShaderManager == null) break block16;
                                        if (EnumHolder135 == 0) break block17;
                                    }
                                    ** GOTO lbl33
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                var3_2 = var0.p;
                            }
                            EnumHolder135 = var9_6 & 4;
                        }
                        try {
                            ShaderManager = var16_12;
lbl33:
                            // WatermarkWidget sources

                            if (var10_7 >= '\u0000') {
                                if (ShaderManager == null) break block18;
                                if (EnumHolder135 == 0) break block19;
                            }
                            ** GOTO lbl48
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var5_3 = var0.L;
                    }
                    EnumHolder135 = var9_6 & ReflectionUtil131.b("j", (int)8970, (long)(1951223197757757810L ^ var14_11));
                }
                try {
                    ShaderManager = var16_12;
lbl48:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block20;
                    if (EnumHolder135 == 0) break block21;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
                var7_4 = var0.I;
            }
            EnumHolder135 = var9_6 & ReflectionUtil131.b("j", (int)12182, (long)(7656686465817990636L ^ var14_11));
        }
        if (EnumHolder135 != 0) {
            var8_5 = var0.u;
        }
        try {
            EnumHolder137 = var0.k(var1Fixall, var3_2, var5_3, var7_4, var8_5);
            if (var13_10 > 0 && ReflectionInterop.a("A", (long)4955544148782629295L, (long)var14_11) == null) {
                ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)4941063399961320790L, (long)var14_11);
            }
        }
        catch (NumberFormatException ReflectionUtil157) {
            throw new NumberFormatException();
        }
        return EnumHolder137;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2985F8D357A3L;
        float f10 = this.u;
        float f11 = this.I;
        double d10 = this.L;
        double d11 = this.p;
        double d12 = this.E;
        long cfr_ignored_0 = 0x3A64F28477E780B9L ^ l10;
        long cfr_ignoredFixall = 0x29FD645D21D765F6L ^ l10;
        long cfr_ignored_2 = 0x1E987E6FF2ED125BL ^ l10;
        long cfr_ignored_3 = 0x2988057DFAA486C0L ^ l10;
        long cfr_ignored_4 = 0x4AADDB98B87B0457L ^ l10;
        return "PlayerState(x=" + d12 + ", y=" + d11 + ", z=" + d10 + ", yaw=" + f11 + ", pitch=" + f10 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x702E9126B0B9L;
        int n11 = Double.hashCode(this.E);
        String string = "[Ljava.lang.String;@6ccac6f4";
        long cfr_ignored_0 = 0x3A19865B2DFCE3B7L ^ l10;
        n11 = n11 * 31 + Double.hashCode(this.p);
        long cfr_ignoredFixall = 0x7086D01403C769C0L ^ l10;
        n11 = n11 * 31 + Double.hashCode(this.L);
        long cfr_ignored_2 = 0x7086D01403C769C0L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.I);
        long cfr_ignored_3 = 0x7086D01403C769C0L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.u);
        try {
            n10 = n11;
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-1302226391490548138L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block40: {
            block41: {
                String string;
                block38: {
                    ReflectionUtil131 rv2;
                    block39: {
                        block36: {
                            block37: {
                                block34: {
                                    block35: {
                                        block32: {
                                            block33: {
                                                Object object;
                                                block30: {
                                                    block31: {
                                                        block28: {
                                                            block29: {
                                                                long l10 = a ^ 0x4B2360920DD0L;
                                                                string = "[Ljava.lang.String;@6ccac6f4";
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (string == null) break block28;
                                                                        if (object != other) break block29;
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
                                                                if (string == null) break block30;
                                                                if (object instanceof ReflectionUtil131) break block31;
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
                                                rv2 = (ReflectionUtil131)object;
                                                try {
                                                    try {
                                                        n10 = Double.compare(this.E, rv2.E);
                                                        if (string == null) break block32;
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
                                            n10 = Double.compare(this.p, rv2.p);
                                        }
                                        try {
                                            try {
                                                if (string == null) break block34;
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
                                    n10 = Double.compare(this.L, rv2.L);
                                }
                                try {
                                    try {
                                        if (string == null) break block36;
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
                            n10 = Float.compare(this.I, rv2.I);
                        }
                        try {
                            try {
                                if (string == null) break block38;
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
                    n10 = Float.compare(this.u, rv2.u);
                }
                try {
                    try {
                        if (string == null) break block40;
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
                        ReflectionUtil131.a = KeyCombiner.a(6967929530090462635L, 294805118264469059L, MethodHandles.lookup().lookupClass()).a(202510647438538L);
                        ReflectionUtil131.d = new HashMap<K, V>(13);
                        var11 = ReflectionUtil131.a ^ 79871707512342L;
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
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u00b5\u0003ra\u00f8A1S\u00b4\u00da\u00f6\u00f0p\u000b\u00bcU\u008c\u0095\u0010\u00a6ynz\u0003\u00c4\u000bb\u0001\u00dc\u001ezT \u00a2\u00d8nk\u00dbg\u00eb\u009a\u001a-\u008c\u009a\u009d\u00ad'\u00ac\u00e4\u00bd\u00fb\u00120\u00c3\u0017R\u00fa\u00a7\u00f6\u0006k\u00f0{<\u0010\u00cf)X\u008c\u00b6u'3\u008e\u00da1rR*\u0084\f";
                        var19_6 = "\u00b5\u0003ra\u00f8A1S\u00b4\u00da\u00f6\u00f0p\u000b\u00bcU\u008c\u0095\u0010\u00a6ynz\u0003\u00c4\u000bb\u0001\u00dc\u001ezT \u00a2\u00d8nk\u00dbg\u00eb\u009a\u001a-\u008c\u009a\u009d\u00ad'\u00ac\u00e4\u00bd\u00fb\u00120\u00c3\u0017R\u00fa\u00a7\u00f6\u0006k\u00f0{<\u0010\u00cf)X\u008c\u00b6u'3\u008e\u00da1rR*\u0084\f".length();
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
                            var20_3[var18_4++] = ReflectionUtil131.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "Qq0\u00dci\u00ac\u00fal\u00a9.vA\u00d1\u00b6\u00bf\u0080\u0010\u00c0\u00d0\u0013O\u007f]J\u00e4C\u0004l\u00daP\u0096\u007f3";
                            var19_6 = "Qq0\u00dci\u00ac\u00fal\u00a9.vA\u00d1\u00b6\u00bf\u0080\u0010\u00c0\u00d0\u0013O\u007f]J\u00e4C\u0004l\u00daP\u0096\u007f3".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = ReflectionUtil131.a(var21_9).intern();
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
                ReflectionUtil131.b = var20_3;
                ReflectionUtil131.c = new String[5];
                ReflectionUtil131.g = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00d8q*\u00f4\u008cu4\u00af\u00e4@\u00f8\f\u008e\u0081\u0001\u00d7";
                var5_15 = "\u00d8q*\u00f4\u008cu4\u00af\u00e4@\u00f8\f\u008e\u0081\u0001\u00d7".length();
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
                    var4_14 = "T\u0081\u009e\u009fW\u00d9\u0005L\u0012\u0019&.\n\u00ea?\u009a";
                    var5_15 = "T\u0081\u009e\u009fW\u00d9\u0005L\u0012\u0019&.\n\u00ea?\u009a".length();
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
        ReflectionUtil131.e = var6_12;
        ReflectionUtil131.f = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1F74;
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
                throw new RuntimeException("su/catlean/ReflectionUtil131", exception);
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
            ReflectionUtil131.c[n11] = ReflectionUtil131.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil131.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil131" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3F69;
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
                throw new RuntimeException("su/catlean/ReflectionUtil131", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil131.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil131.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil131" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil131.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil131.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

