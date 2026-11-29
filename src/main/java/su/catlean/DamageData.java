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
import su.catlean.DamageComparatorResult;
import su.catlean.ReflectionInterop;

public final class DamageData {
    private final Object I;
    @NotNull
    private final DamageComparatorResult K;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public DamageData(long a10, Object data, @NotNull DamageComparatorResult damageData) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(damageData, (String)((Object)DamageData.a("p", (int)15425, (long)(0x12A57E2E7A85F95AL ^ a10))));
        this.I = data;
        this.K = damageData;
    }

    public final Object C() {
        return this.I;
    }

    @NotNull
    public final DamageComparatorResult R() {
        return this.K;
    }

    public final Object u() {
        return this.I;
    }

    @NotNull
    public final DamageComparatorResult I() {
        return this.K;
    }

    @NotNull
    public final DamageData j(Object data, long a10, @NotNull DamageComparatorResult damageData) {
        long l10 = (a10 = a ^ a10) ^ 0x1F3E1E63F770L;
        Intrinsics.checkNotNullParameter(damageData, (String)((Object)DamageData.a("p", (int)6293, (long)(0x70A4C433AB2F0C25L ^ a10))));
        return new DamageData(l10, data, damageData);
    }

    public static /* synthetic */ DamageData c(DamageData pk2, int n10, char c10, Object object, char c11, DamageComparatorResult mg2, int n11, Object object2) {
        int n12;
        long l10;
        block3: {
            block4: {
                long l11 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ a;
                l10 = l11 ^ 0x4D88ED397B8DL;
                CallSite callSite = ReflectionInterop.a("A", (long)5908173979605111268L, (long)l11);
                try {
                    n12 = n11 & 1;
                    if (callSite == false) break block3;
                    if (n12 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                object = pk2.I;
            }
            n12 = n11 & WatermarkWidget;
        }
        if (n12 != 0) {
            mg2 = pk2.K;
        }
        return pk2.j(object, l10, mg2);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0xD709BF9EA96L;
        long cfr_ignored_0 = 0x3E433233DB1FA8D3L ^ l10;
        long cfr_ignoredFixall = 0x70EADE2AFECDF557L ^ l10;
        return "DamageData(data=" + this.I + ", damageData=" + this.K + ")";
    }

    public int hashCode() {
        int n10;
        block6: {
            Object object;
            block4: {
                block5: {
                    long l10 = a ^ 0x7224D1B350DBL;
                    boolean bl2 = true;
                    try {
                        try {
                            object = this.I;
                            if (!bl2) break block4;
                            if (object != null) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = 0;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                object = this.I;
            }
            n10 = object.hashCode();
        }
        int n11 = n10;
        n11 = n11 * (int)e + this.K.hashCode();
        return n11;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                boolean bl3;
                block20: {
                    DamageData pk2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x667E07E99F59L;
                                        bl3 = false;
                                        try {
                                            try {
                                                object = this;
                                                if (bl3) break block16;
                                                if (object != other) break block17;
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
                                        if (bl3) break block18;
                                        if (object instanceof DamageData) break block19;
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
                        pk2 = (DamageData)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.I, pk2.I);
                                if (bl3) break block20;
                                if (bl2) break block21;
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
                    bl2 = Intrinsics.areEqual(this.K, pk2.K);
                }
                try {
                    try {
                        if (bl3) break block22;
                        if (bl2) break block23;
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
        block14: {
            block13: {
                block12: {
                    DamageData.a = KeyCombiner.a(701300033725605446L, 6666847375249754196L, MethodHandles.lookup().lookupClass()).a(88007441825360L);
                    DamageData.d = new HashMap<K, V>(13);
                    var5 = DamageData.a ^ 69041475078568L;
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
                    var11_5 = "\f:\u00cbQ\u00d9\u00ab\u008e\u0090\u0086\u0000z\u00c7\u0016G\u0010\u00e5s\u00a6G\u00e8\u00ef\u008c\u0094\u0004\u0088]\u0006e[J6\u00f9 $\u0092\u00ed1\r!\u00b8\u0099c\u0095\u00d5b\u00dca\u0006nv\u0091_/j\u00ed=\u0093 \u008a\r\u00d4m\u008a\u00a4u";
                    var13_6 = "\f:\u00cbQ\u00d9\u00ab\u008e\u0090\u0086\u0000z\u00c7\u0016G\u0010\u00e5s\u00a6G\u00e8\u00ef\u008c\u0094\u0004\u0088]\u0006e[J6\u00f9 $\u0092\u00ed1\r!\u00b8\u0099c\u0095\u00d5b\u00dca\u0006nv\u0091_/j\u00ed=\u0093 \u008a\r\u00d4m\u008a\u00a4u".length();
                    var10_7 = 32;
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
                        var14_3[var12_4++] = DamageData.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "Ch7%\u00eb\u00a5\u0087\u00a4?\u008c\u00b4sR'\u00b9\u0097\u00ef\u00cd\\\f\u00e2\u00f9\u008b\u00c6(>\u00bd\u00f8\u0011\u009a\u00a0\u00d2\u00dc\u00be\u0010\u009cF)\u00cfi\u00ce\u00d7[\u008b;[\u000b~H\u001f\u009a.\u00cc\u0012\u000f~\u00b4\u00c9&_\u0007\u00aeL\u00fd\u0086";
                        var13_6 = "Ch7%\u00eb\u00a5\u0087\u00a4?\u008c\u00b4sR'\u00b9\u0097\u00ef\u00cd\\\f\u00e2\u00f9\u008b\u00c6(>\u00bd\u00f8\u0011\u009a\u00a0\u00d2\u00dc\u00be\u0010\u009cF)\u00cfi\u00ce\u00d7[\u008b;[\u000b~H\u001f\u009a.\u00cc\u0012\u000f~\u00b4\u00c9&_\u0007\u00aeL\u00fd\u0086".length();
                        var10_7 = 24;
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
                        var14_3[var12_4++] = DamageData.a(var15_9).intern();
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
            DamageData.b = var14_3;
            DamageData.c = new String[4];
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
        var2_12 = 2987883434834109868L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        DamageData.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1955;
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
                throw new RuntimeException("su/catlean/DamageData", exception);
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
            DamageData.c[n11] = DamageData.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DamageData.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageData" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DamageData.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

