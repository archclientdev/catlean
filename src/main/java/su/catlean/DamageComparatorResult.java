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

public final class DamageComparatorResult {
    private final float D;
    private final float K;
    private final boolean r;
    private final boolean a;
    private static boolean x;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public DamageComparatorResult(float damage, float selfDamage, boolean override, boolean lethal) {
        this.D = damage;
        this.K = selfDamage;
        this.r = override;
        this.a = lethal;
    }

    public final float e() {
        return this.D;
    }

    public final float X() {
        return this.K;
    }

    public final boolean c() {
        return this.r;
    }

    public final boolean m() {
        return this.a;
    }

    public final float R() {
        return this.D;
    }

    public final float S() {
        return this.K;
    }

    public final boolean A() {
        return this.r;
    }

    public final boolean y() {
        return this.a;
    }

    @NotNull
    public final DamageComparatorResult g(float damage, float selfDamage, boolean override, boolean lethal) {
        return new DamageComparatorResult(damage, selfDamage, override, lethal);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ DamageComparatorResult i(int var0, DamageComparatorResult var1Fixall, float var2_2, float var3_3, boolean var4_4, boolean var5_5, int var6_6, int var7_7, Object var8_8) {
        block19: {
            block18: {
                block16: {
                    block17: {
                        block14: {
                            block15: {
                                block12: {
                                    block13: {
                                        var9_9 = ((long)var0 << 32 | (long)var7_7 << 32 >>> 32) ^ DamageComparatorResult.b;
                                        var11_10 = ReflectionInterop.a("A", (long)4153487143190460449L, (long)var9_9);
                                        try {
                                            EnumHolder135 = var6_6 & 1;
                                            if (var11_10 != false) break block12;
                                            if (EnumHolder135 == 0) break block13;
                                        }
                                        catch (NumberFormatException Proxy) {
                                            throw new NumberFormatException();
                                        }
                                        var2_2 = var1Fixall.D;
                                    }
                                    EnumHolder135 = var6_6 & WatermarkWidget;
                                }
                                try {
                                    ShaderManager = var11_10;
                                    if (var0 >= 0) {
                                        if (ShaderManager != false) break block14;
                                        if (EnumHolder135 == 0) break block15;
                                    }
                                    ** GOTO lbl33
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                var3_3 = var1Fixall.K;
                            }
                            EnumHolder135 = var6_6 & 4;
                        }
                        try {
                            ShaderManager = var11_10;
lbl33:
                            // WatermarkWidget sources

                            if (var7_7 >= 0) {
                                if (ShaderManager != false) break block16;
                                if (EnumHolder135 == 0) break block17;
                            }
                            ** GOTO lbl49
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var4_4 = var1Fixall.r;
                    }
                    EnumHolder135 = var6_6 & DamageComparatorResult.b("d", (int)3449, (long)(9065301634775039092L ^ var9_9));
                }
                try {
                    try {
                        ShaderManager = var11_10;
lbl49:
                        // WatermarkWidget sources

                        if (ShaderManager != false) break block18;
                        if (EnumHolder135 == 0) break block19;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var1Fixall.a;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
            }
            var5_5 = EnumHolder135;
        }
        return var1Fixall.g(var2_2, var3_3, var4_4, var5_5);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x61E82F3BA71BL;
        boolean bl2 = this.a;
        boolean bl3 = this.r;
        float f10 = this.K;
        float f11 = this.D;
        long cfr_ignored_0 = 0x6A8B14F0AE1124EAL ^ l10;
        long cfr_ignoredFixall = 0x43B1137482D01099L ^ l10;
        long cfr_ignored_2 = 0x40F6B0CAB5F18774L ^ l10;
        long cfr_ignored_3 = 0x2987C745B9E5D8F9L ^ l10;
        return "DamageComparatorResult(damage=" + f11 + ", selfDamage=" + f10 + ", override=" + bl3 + ", lethal=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x778FD4CE2C3FL;
        int n10 = Float.hashCode(this.D);
        long cfr_ignored_0 = 0x6725842D113B43F0L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.K);
        long cfr_ignoredFixall = 0x587FBEA39C098060L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.r);
        long cfr_ignored_2 = 0x587FBEA39C098060L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.a);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block35: {
            boolean bl3;
            block33: {
                DamageComparatorResult mg2;
                boolean bl4;
                block34: {
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    Object object;
                                    block27: {
                                        block28: {
                                            block25: {
                                                block26: {
                                                    long l10 = b ^ 0x1E36170B6AFFL;
                                                    bl4 = true;
                                                    try {
                                                        try {
                                                            object = this;
                                                            if (!bl4) break block25;
                                                            if (object != other) break block26;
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
                                                    if (!bl4) break block27;
                                                    if (object instanceof DamageComparatorResult) break block28;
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
                                    mg2 = (DamageComparatorResult)object;
                                    try {
                                        try {
                                            bl2 = Float.compare(this.D, mg2.D);
                                            if (!bl4) break block29;
                                            if (!bl2) break block30;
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
                                bl2 = Float.compare(this.K, mg2.K);
                            }
                            try {
                                try {
                                    if (!bl4) break block31;
                                    if (!bl2) break block32;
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
                        bl2 = this.r;
                    }
                    try {
                        try {
                            bl3 = mg2.r;
                            if (!bl4) break block33;
                            if (bl2 == bl3) break block34;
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
                    bl2 = this.a;
                    if (!bl4) break block35;
                    bl3 = mg2.a;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2 != bl3) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            bl2 = true;
        }
        return bl2;
    }

    public static void m(boolean bl2) {
        x = bl2;
    }

    public static boolean B() {
        return x;
    }

    public static boolean k() {
        boolean bl2 = DamageComparatorResult.B();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw DamageComparatorResult.a(numberFormatException);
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
                        DamageComparatorResult.b = KeyCombiner.a(2918582621079994859L, 4821218366183244153L, MethodHandles.lookup().lookupClass()).a(50146045684405L);
                        var20 = DamageComparatorResult.b ^ 115864550790068L;
                        DamageComparatorResult.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)true, (long)-2156270835723781559L, (long)var20);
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
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "J^\u00a7\t\u008d\u008f\u00e1\u0011\b\u00a5$\u0094r`\u001c\u00ea>8\u0091+\u0094\u0096\u00c4p\u0018\u00bcc\u0085\u00bf/~b\u00aa\u00ce\u001fr\u00e8\u0003k\u000eq]\u00a8q^Ok\u00ee\u00ef";
                        var17_6 = "J^\u00a7\t\u008d\u008f\u00e1\u0011\b\u00a5$\u0094r`\u001c\u00ea>8\u0091+\u0094\u0096\u00c4p\u0018\u00bcc\u0085\u00bf/~b\u00aa\u00ce\u001fr\u00e8\u0003k\u000eq]\u00a8q^Ok\u00ee\u00ef".length();
                        var14_7 = 24;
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
                            var18_3[var16_4++] = DamageComparatorResult.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0098\u00f0Q\u0007p\u00be\u00f0\u0086R)H\u00a4tp\u009aFm\u00b0\n\u00ab\u00f0\u00bf\u00cb\u00825&\u00e3\u00c6\u00edJ\u00d3\u00da0\u00bf\u001b\u00a3\u008b\u0082\u009a\u00e9\u00ado\u0097\u00fd\u001bE\u00a0\u00e8\u00c3&\u00de&\u0089\u0003fv)L\u0099\u00c2\u00e6\u00f7\u0018J24\u008a\u00a0\u00d4\"\u00ee\u00dd}\u00edN]i\u00f4_\u00b9\u0098";
                            var17_6 = "\u0098\u00f0Q\u0007p\u00be\u00f0\u0086R)H\u00a4tp\u009aFm\u00b0\n\u00ab\u00f0\u00bf\u00cb\u00825&\u00e3\u00c6\u00edJ\u00d3\u00da0\u00bf\u001b\u00a3\u008b\u0082\u009a\u00e9\u00ado\u0097\u00fd\u001bE\u00a0\u00e8\u00c3&\u00de&\u0089\u0003fv)L\u0099\u00c2\u00e6\u00f7\u0018J24\u008a\u00a0\u00d4\"\u00ee\u00dd}\u00edN]i\u00f4_\u00b9\u0098".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = DamageComparatorResult.a(var19_9).intern();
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
                DamageComparatorResult.c = var18_3;
                DamageComparatorResult.d = new String[4];
                DamageComparatorResult.h = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u0088\u00ac\u0003\u00a9\u00e3\u00b0\u00e2\u00a1\u00b4\u00a7\u009e\u00db\u00a9V\u00a9\u00a0\u00ffX\u00ba}\u0089j+t";
                var5_15 = "\u0088\u00ac\u0003\u00a9\u00e3\u00b0\u00e2\u00a1\u00b4\u00a7\u009e\u00db\u00a9V\u00a9\u00a0\u00ffX\u00ba}\u0089j+t".length();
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
        DamageComparatorResult.f = var6_12;
        DamageComparatorResult.g = new Integer[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5554;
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
                throw new RuntimeException("su/catlean/DamageComparatorResult", exception);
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
            DamageComparatorResult.d[n11] = DamageComparatorResult.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DamageComparatorResult.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageComparatorResult" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x985;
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
                throw new RuntimeException("su/catlean/DamageComparatorResult", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            DamageComparatorResult.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = DamageComparatorResult.b(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageComparatorResult" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DamageComparatorResult.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DamageComparatorResult.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

