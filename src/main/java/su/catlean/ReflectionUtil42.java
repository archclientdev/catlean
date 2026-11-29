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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil42 {
    @NotNull
    private final String i;
    @NotNull
    private final Number y;
    @NotNull
    private final String X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil42(long a10, @NotNull String name, @NotNull Number value, @NotNull String overrideName) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil42.a("n", (int)21052, (long)(0x4CC17AFC053D3843L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ReflectionUtil42.a("n", (int)16820, (long)(0x37D4BCC579882BC8L ^ a10))));
        Intrinsics.checkNotNullParameter(overrideName, (String)((Object)ReflectionUtil42.a("n", (int)7811, (long)(0x5C0754EFE933F4FDL ^ a10))));
        this.i = name;
        this.y = value;
        this.X = overrideName;
    }

    @NotNull
    public final String y() {
        return this.i;
    }

    @NotNull
    public final Number b() {
        return this.y;
    }

    @NotNull
    public final String B() {
        return this.X;
    }

    @NotNull
    public final String u() {
        return this.i;
    }

    @NotNull
    public final Number D() {
        return this.y;
    }

    @NotNull
    public final String f() {
        return this.X;
    }

    @NotNull
    public final ReflectionUtil42 S(byte a10, @NotNull String name, @NotNull Number value, long a11, @NotNull String overrideName) {
        long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
        long l11 = l10 ^ 0x21A8011B98E9L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil42.a("n", (int)13647, (long)(0x1A0DFE5F492648CDL ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ReflectionUtil42.a("n", (int)4524, (long)(0x32FD186BE4F1EC29L ^ l10))));
        Intrinsics.checkNotNullParameter(overrideName, (String)((Object)ReflectionUtil42.a("n", (int)10555, (long)(0x351736A7BB1CD4BBL ^ l10))));
        return new ReflectionUtil42(l11, name, value, overrideName);
    }

    public static ReflectionUtil42 g(long l10, ReflectionUtil42 em2, String string, Number number, String string2, int n10, Object object) {
        int n11;
        long l11;
        int n12;
        block7: {
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        long l12 = (l10 = a ^ l10) ^ 0x433D4C4E07E1L;
                        n12 = (int)(l12 >>> 56);
                        l11 = l12 << 8 >>> 8;
                        callSite = ReflectionInterop.a("A", (long)-3400628853504441008L, (long)l10);
                        try {
                            n11 = n10 & 1;
                            if (callSite != false) break block5;
                            if (n11 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        string = em2.i;
                    }
                    n11 = n10 & WatermarkWidget;
                }
                try {
                    if (callSite != false) break block7;
                    if (n11 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                number = em2.y;
            }
            n11 = n10 & 4;
        }
        if (n11 != 0) {
            string2 = em2.X;
        }
        return em2.S((byte)n12, string, number, l11, string2);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5939F40C6C08L;
        String string = this.X;
        Number number = this.y;
        String string2 = this.i;
        long cfr_ignored_0 = 0x5D77C0C5693F9B40L ^ l10;
        long cfr_ignoredFixall = 0x4DC5FCD4A94A210AL ^ l10;
        long cfr_ignored_2 = 0xD10734FB766AB17L ^ l10;
        return "SettingNameOverride(name=" + string2 + ", value=" + number + ", overrideName=" + string + ")";
    }

    public int hashCode() {
        int n10;
        block4: {
            boolean bl2;
            long l10;
            block6: {
                block5: {
                    l10 = a ^ 0x117C1BD6C8F8L;
                    int n11 = this.i.hashCode();
                    long cfr_ignored_0 = 0x4507099BDB403056L ^ l10;
                    n11 = n11 * 31 + this.y.hashCode();
                    boolean bl3 = false;
                    long cfr_ignoredFixall = 0xA7958072D3F133CL ^ l10;
                    n11 = n11 * 31 + this.X.hashCode();
                    try {
                        try {
                            n10 = n11;
                            if ("[I@b8e246c" != null) break block4;
                            if (!bl3) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)5059885309085040705L, (long)l10);
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                boolean bl3;
                block26: {
                    ReflectionUtil42 em2;
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0x75C0C47D406CL;
                                                bl3 = true;
                                                try {
                                                    try {
                                                        object = this;
                                                        if (!bl3) break block20;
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
                                                if (!bl3) break block22;
                                                if (object instanceof ReflectionUtil42) break block23;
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
                                em2 = (ReflectionUtil42)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.i, em2.i);
                                        if (!bl3) break block24;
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
                            bl2 = Intrinsics.areEqual(this.y, em2.y);
                        }
                        try {
                            try {
                                if (!bl3) break block26;
                                if (bl2) break block27;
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
                    bl2 = Intrinsics.areEqual(this.X, em2.X);
                }
                try {
                    try {
                        if (!bl3) break block28;
                        if (bl2) break block29;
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
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil42.a = KeyCombiner.a(5444598616078607121L, 214461262480444547L, MethodHandles.lookup().lookupClass()).a(147652322694773L);
                        ReflectionUtil42.d = new HashMap<K, V>(13);
                        var11 = ReflectionUtil42.a ^ 63144463728508L;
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
                        var17_5 = "8\u001a\u00a9\u00aeP\u00dc\u00cd0^\u0099OI\u0096\u00f6\u00be\u00e8\u007f\u001d\u0013\u0085\u00f1\u00b1\u0095l\u00d6Sy\nce\u00d8d\u0018\u00af\u0003\u00edg\u0018\u0002\u0002\u00b2\u00dd\u009d\u00dc\u00b2c\u009c\u00d4[\u00f9M\u00ff{\u00da@|\u0012\u0010\u00ec\t\u00f5\u001d\u008aD)\u008e\u0086j\u0091\u00f5\u001ci\u00c9\u000b8_\u00a3\u00ea\u0084r\u00cb\u00e3KNa\u0002h\u00ef\u00ab\u00cd\u00e8B\u00e95|GOv\u0089\u00b8\u00fb\u00c3\u008dY\u00fb6\u00b8\u0006\u00fc\u00e3\u00d8\u00ec\u00dc\u00005\u00bc\u00d9\u00a5\u0011G\u00f2\u00c4\u00a6jf\u00bc\u00d0\u00c5\u00f1q\u00fe\u0010\u00b1\u0011\u00a6 zi\u00b0\u0001\u00ee\u00e3}y\u0097\u00b9\u00e2\u0080\u0010\n\u00b8\u000e\u00ac\u0014\u00eev\u008f\u00cd\u00be\u0081E\u00d5\u00bb?P\u0018\u00ac{\u0002\u0003s \u001e\u0016'\u0005:\u00e4\u0093H\u00aa\u00eal\u00ac`\u00db\u0081X^u";
                        var19_6 = "8\u001a\u00a9\u00aeP\u00dc\u00cd0^\u0099OI\u0096\u00f6\u00be\u00e8\u007f\u001d\u0013\u0085\u00f1\u00b1\u0095l\u00d6Sy\nce\u00d8d\u0018\u00af\u0003\u00edg\u0018\u0002\u0002\u00b2\u00dd\u009d\u00dc\u00b2c\u009c\u00d4[\u00f9M\u00ff{\u00da@|\u0012\u0010\u00ec\t\u00f5\u001d\u008aD)\u008e\u0086j\u0091\u00f5\u001ci\u00c9\u000b8_\u00a3\u00ea\u0084r\u00cb\u00e3KNa\u0002h\u00ef\u00ab\u00cd\u00e8B\u00e95|GOv\u0089\u00b8\u00fb\u00c3\u008dY\u00fb6\u00b8\u0006\u00fc\u00e3\u00d8\u00ec\u00dc\u00005\u00bc\u00d9\u00a5\u0011G\u00f2\u00c4\u00a6jf\u00bc\u00d0\u00c5\u00f1q\u00fe\u0010\u00b1\u0011\u00a6 zi\u00b0\u0001\u00ee\u00e3}y\u0097\u00b9\u00e2\u0080\u0010\n\u00b8\u000e\u00ac\u0014\u00eev\u008f\u00cd\u00be\u0081E\u00d5\u00bb?P\u0018\u00ac{\u0002\u0003s \u001e\u0016'\u0005:\u00e4\u0093H\u00aa\u00eal\u00ac`\u00db\u0081X^u".length();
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
                            var20_3[var18_4++] = ReflectionUtil42.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e7\n\u00d8\u00cb\u00dd\u001b\u0016\b7\u0084\u00b0\u0018\u001e\u00de2\u0081 >\u00af\u00e3\u00d8q\u00c0Q\u0004\u0003\u0082\u0089\u00e8.\u00be\u0080\u00aa\u0010%\u00cc\u00ba@S\u009c\u00c8Df\u00e7*Y48D";
                            var19_6 = "\u00e7\n\u00d8\u00cb\u00dd\u001b\u0016\b7\u0084\u00b0\u0018\u001e\u00de2\u0081 >\u00af\u00e3\u00d8q\u00c0Q\u0004\u0003\u0082\u0089\u00e8.\u00be\u0080\u00aa\u0010%\u00cc\u00ba@S\u009c\u00c8Df\u00e7*Y48D".length();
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
                            var20_3[var18_4++] = ReflectionUtil42.a(var21_9).intern();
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
                ReflectionUtil42.b = var20_3;
                ReflectionUtil42.c = new String[9];
                ReflectionUtil42.g = new HashMap<K, V>(13);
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
                var4_14 = "\u00ec+M\u00c4\u00902\u00c7\u00ac\t\u00e7\u00ca\u00bdY\r\u00b1.";
                var5_15 = "\u00ec+M\u00c4\u00902\u00c7\u00ac\t\u00e7\u00ca\u00bdY\r\u00b1.".length();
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
        ReflectionUtil42.e = var6_12;
        ReflectionUtil42.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x24E6;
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
                throw new RuntimeException("su/catlean/ReflectionUtil42", exception);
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
            ReflectionUtil42.c[n11] = ReflectionUtil42.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil42.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil42" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x57DA;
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
                throw new RuntimeException("su/catlean/ReflectionUtil42", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil42.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil42.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil42" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil42.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil42.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

