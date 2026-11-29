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
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ItemUtil09 {
    @NotNull
    private final String W;
    @NotNull
    private final ItemStack K;
    private final long q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ItemUtil09(@NotNull String itemName, long a10, @NotNull ItemStack i10, long startTime) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(itemName, (String)((Object)ItemUtil09.a("q", (int)3224, (long)(0x1393FBC71C1C6F4DL ^ a10))));
        Intrinsics.checkNotNullParameter(i10, "i");
        this.W = itemName;
        this.K = i10;
        this.q = startTime;
    }

    @NotNull
    public final String M() {
        return this.W;
    }

    @NotNull
    public final ItemStack F() {
        return this.K;
    }

    public final long m() {
        return this.q;
    }

    @NotNull
    public final String d() {
        return this.W;
    }

    @NotNull
    public final ItemStack y() {
        return this.K;
    }

    public final long P() {
        return this.q;
    }

    @NotNull
    public final ItemUtil09 L(@NotNull String itemName, long a10, @NotNull ItemStack i10, long startTime) {
        long l10 = (a10 = a ^ a10) ^ 0x7C6391806E93L;
        Intrinsics.checkNotNullParameter(itemName, (String)((Object)ItemUtil09.a("q", (int)8758, (long)(0x28914A8601E162EEL ^ a10))));
        Intrinsics.checkNotNullParameter(i10, "i");
        return new ItemUtil09(itemName, l10, i10, startTime);
    }

    public static ItemUtil09 X(ItemUtil09 qu2, String string, ItemStack itemStack, long l10, long l11, int n10, Object object) {
        ItemUtil09 qu3;
        block13: {
            boolean bl2;
            block15: {
                block14: {
                    int n11;
                    CallSite callSite;
                    long l12;
                    block11: {
                        block12: {
                            block9: {
                                block10: {
                                    l12 = (l11 = a ^ l11) ^ 0x590298C4E010L;
                                    callSite = ReflectionInterop.a("A", (long)3051962121654995752L, (long)l11);
                                    try {
                                        n11 = n10 & 1;
                                        if (callSite == false) break block9;
                                        if (n11 == 0) break block10;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    string = qu2.W;
                                }
                                n11 = n10 & WatermarkWidget;
                            }
                            try {
                                if (callSite == false) break block11;
                                if (n11 == 0) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            itemStack = qu2.K;
                        }
                        n11 = n10 & 4;
                    }
                    if (n11 != 0) {
                        l10 = qu2.q;
                    }
                    try {
                        try {
                            qu3 = qu2.L(string, l12, itemStack, l10);
                            if (ReflectionInterop.a("A", (long)3072541116263116745L, (long)l11) != null) break block13;
                            if (callSite == false) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)3031401754179633967L, (long)l11);
        }
        return qu3;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x2DC69747AD2DL;
        long l11 = this.q;
        ItemStack itemStack = this.K;
        String string = this.W;
        long cfr_ignored_0 = 0x1133D2491B2F4F6AL ^ l10;
        long cfr_ignoredFixall = 0x69280FA87F70FCE4L ^ l10;
        long cfr_ignored_2 = 0x3169F7FDDFFFCE82L ^ l10;
        return "UsageInfo(itemName=" + string + ", i=" + itemStack + ", startTime=" + l11 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x788118B60CD3L;
        int n11 = this.W.hashCode();
        long cfr_ignored_0 = 0x19BC1889F9E80B89L ^ l10;
        n11 = n11 * 31 + this.K.hashCode();
        long cfr_ignoredFixall = 0x5DB6299642B53CAAL ^ l10;
        n11 = n11 * 31 + Long.hashCode(this.q);
        boolean bl2 = true;
        try {
            n10 = n11;
            if (!bl2) {
                ReflectionInterop.a("A", (Object)new int[4], (long)4639495657424913369L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                boolean bl3;
                block26: {
                    ItemUtil09 qu2;
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0x7A1BBE1EED55L;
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
                                                if (object instanceof ItemUtil09) break block23;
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
                                qu2 = (ItemUtil09)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.W, qu2.W);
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
                            bl2 = Intrinsics.areEqual(this.K, qu2.K);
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
                    long l10 = this.q - qu2.q;
                    bl2 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                }
                try {
                    try {
                        if (!bl3) break block28;
                        if (!bl2) break block29;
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
                        ItemUtil09.a = KeyCombiner.a(828761378604138103L, 3957562215906943487L, MethodHandles.lookup().lookupClass()).a(266934460384717L);
                        ItemUtil09.d = new HashMap<K, V>(13);
                        var11 = ItemUtil09.a ^ 138111713039513L;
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
                        var17_5 = "\u00df\u008f\u008e\u0004\u00c4@\u00d5(\u000fP1\u00b3\u00fb:`\u0083\u00f70 \u00d2M\u009b\u0099\u00e0\u009f\u00bb\u00b1t\u00d6!\u0089V\u0018\u00f0\u00c4\u0085\u009ah]\u00c6Fxa\u00c9\u009b\u000b9l\u00d1b\u00b6\u00d6\u00d0\u008b\n0\u0098 \u00d3\u00dd\u0095\u0011zj\u00e4\u00ecm\u001f\"V\u00d07wi\u00e2\u00ac\u009f\u00f7\u0011\u00bb\u00e2\u00ef\u0092dMF^\u00c7\u0006W";
                        var19_6 = "\u00df\u008f\u008e\u0004\u00c4@\u00d5(\u000fP1\u00b3\u00fb:`\u0083\u00f70 \u00d2M\u009b\u0099\u00e0\u009f\u00bb\u00b1t\u00d6!\u0089V\u0018\u00f0\u00c4\u0085\u009ah]\u00c6Fxa\u00c9\u009b\u000b9l\u00d1b\u00b6\u00d6\u00d0\u008b\n0\u0098 \u00d3\u00dd\u0095\u0011zj\u00e4\u00ecm\u001f\"V\u00d07wi\u00e2\u00ac\u009f\u00f7\u0011\u00bb\u00e2\u00ef\u0092dMF^\u00c7\u0006W".length();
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
                            var20_3[var18_4++] = ItemUtil09.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00fd\u0019\u00b8p\u00c8\fW\u00bb\u00fe\u00aeeu\u0082\u00f5\u00b4a\u009c\u0082\u0006\u008f\u0014\u00a7o\u0083\u00b4\"\u0014\u0094\u009e\u0015\u00e6u'\u00bd\u00cd\u00da\u00b8\u00af\u00a7\u00a6\u0010\u008fk\u00a8 ,B\u00a5\u0004\u00bc\u00e1,bW\u0000[\u0091";
                            var19_6 = "\u00fd\u0019\u00b8p\u00c8\fW\u00bb\u00fe\u00aeeu\u0082\u00f5\u00b4a\u009c\u0082\u0006\u008f\u0014\u00a7o\u0083\u00b4\"\u0014\u0094\u009e\u0015\u00e6u'\u00bd\u00cd\u00da\u00b8\u00af\u00a7\u00a6\u0010\u008fk\u00a8 ,B\u00a5\u0004\u00bc\u00e1,bW\u0000[\u0091".length();
                            var16_7 = 40;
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
                            var20_3[var18_4++] = ItemUtil09.a(var21_9).intern();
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
                ItemUtil09.b = var20_3;
                ItemUtil09.c = new String[5];
                ItemUtil09.g = new HashMap<K, V>(13);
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
                var4_14 = ",\u00ae\n=\"4\u007f\u00f7\u00d1+)!d\u0088\OBFSTR";
                var5_15 = ",\u00ae\n=\"4\u007f\u00f7\u00d1+)!d\u0088\OBFSTR".length();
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
        ItemUtil09.e = var6_12;
        ItemUtil09.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4620;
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
                throw new RuntimeException("su/catlean/ItemUtil09", exception);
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
            ItemUtil09.c[n11] = ItemUtil09.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemUtil09.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AC9;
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
                throw new RuntimeException("su/catlean/ItemUtil09", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemUtil09.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemUtil09.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtil09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtil09.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

