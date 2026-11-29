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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil79 {
    private final int i;
    private final int e;
    @NotNull
    private final List f;
    private boolean K;
    private static String[] v;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map j;

    public ReflectionUtil79(int x10, int z10, int a10, @NotNull List list, char a11, boolean recalc, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(list, (String)((Object)ReflectionUtil79.a("m", (int)20073, (long)(0x11144795690CF86EL ^ l10))));
        this.i = x10;
        this.e = z10;
        this.f = list;
        this.K = recalc;
    }

    public /* synthetic */ i9(int n10, int n11, List list, boolean bl2, int n12, DefaultConstructorMarker defaultConstructorMarker, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x54EBAE6DB8AL;
        int n13 = (int)(l11 >>> 32);
        int n14 = (int)(l11 << 32 >>> 48);
        int n15 = (int)(l11 << 48 >>> 48);
        if ((n12 & ReflectionUtil79.b("s", (int)11174, (long)(0x155358A902247FEDL ^ l10))) != 0) {
            bl2 = false;
        }
        this(n10, n11, n13, list, (char)n14, bl2, (char)n15);
    }

    public final int u() {
        return this.i;
    }

    public final int a() {
        return this.e;
    }

    @NotNull
    public final List c() {
        return this.f;
    }

    public final boolean W() {
        return this.K;
    }

    public final void S(boolean bl2) {
        this.K = bl2;
    }

    public final int R() {
        return this.i;
    }

    public final int F() {
        return this.e;
    }

    @NotNull
    public final List s() {
        return this.f;
    }

    public final boolean q() {
        return this.K;
    }

    @NotNull
    public final ReflectionUtil79 O(int x10, int z10, long a10, @NotNull List list, boolean recalc) {
        long l10 = (a10 = a ^ a10) ^ 0x6A1E1C3E47F4L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(list, (String)((Object)ReflectionUtil79.a("m", (int)26560, (long)(0x670D4F555677C54EL ^ a10))));
        return new ReflectionUtil79(x10, z10, n10, list, (char)n11, recalc, (char)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ ReflectionUtil79 T(ReflectionUtil79 var0, int var1Fixall, int var2_2, long var3_3, List var5_4, boolean var6_5, int var7_6, Object var8_7) {
        block19: {
            block18: {
                block16: {
                    block17: {
                        block14: {
                            block15: {
                                block12: {
                                    block13: {
                                        var9_8 = (var3_3 = ReflectionUtil79.a ^ var3_3) ^ 95920347667950L;
                                        var11_9 = ReflectionInterop.a("A", (long)2624673191016555058L, (long)var3_3);
                                        try {
                                            EnumHolder135 = var7_6 & 1;
                                            if (var11_9 != null) break block12;
                                            if (EnumHolder135 == 0) break block13;
                                        }
                                        catch (NumberFormatException Proxy) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.i;
                                    }
                                    EnumHolder135 = var7_6 & WatermarkWidget;
                                }
                                try {
                                    ShaderManager = var11_9;
                                    if (var3_3 > 0L) {
                                        if (ShaderManager != null) break block14;
                                        if (EnumHolder135 == 0) break block15;
                                    }
                                    ** GOTO lbl34
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = var0.e;
                            }
                            EnumHolder135 = var7_6 & 4;
                        }
                        try {
                            ShaderManager = var11_9;
lbl34:
                            // WatermarkWidget sources

                            if (var3_3 > 0L) {
                                if (ShaderManager != null) break block16;
                                if (EnumHolder135 == 0) break block17;
                            }
                            ** GOTO lbl50
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var5_4 = var0.f;
                    }
                    EnumHolder135 = var7_6 & ReflectionUtil79.b("s", (int)793, (long)(4732537257571337660L ^ var3_3));
                }
                try {
                    try {
                        ShaderManager = var11_9;
lbl50:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block18;
                        if (EnumHolder135 == 0) break block19;
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.K;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
            }
            var6_5 = EnumHolder135;
        }
        return var0.O(var1Fixall, var2_2, var9_8, var5_4, var6_5);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x46BAEC6766A6L;
        boolean bl2 = this.K;
        List list = this.f;
        int n10 = this.e;
        int n11 = this.i;
        long cfr_ignored_0 = 0x3FAD82244ECB420BL ^ l10;
        long cfr_ignoredFixall = 0x71EF25CA3D74BC51L ^ l10;
        long cfr_ignored_2 = 0x6751DE0AE816A8F0L ^ l10;
        long cfr_ignored_3 = 0x67D66E1C760A6777L ^ l10;
        return "SearchChunk(x=" + n11 + ", z=" + n10 + ", list=" + list + ", recalc=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x2A2F6B9A96C1L;
        int n10 = Integer.hashCode(this.i);
        long cfr_ignored_0 = 0x6E7C006810A2FCCFL ^ l10;
        n10 = n10 * 31 + Integer.hashCode(this.e);
        long cfr_ignoredFixall = 0x794A4898BB8D6B67L ^ l10;
        n10 = n10 * 31 + ((Object)this.f).hashCode();
        long cfr_ignored_2 = 0x794A4898BB8D6B67L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.K);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block34: {
            block35: {
                ReflectionUtil79 i92;
                CallSite callSite;
                block32: {
                    block33: {
                        block31: {
                            int n11;
                            block29: {
                                block30: {
                                    Object object;
                                    block27: {
                                        block28: {
                                            block25: {
                                                block26: {
                                                    long l10 = a ^ 0xBD5AD2079DAL;
                                                    callSite = ReflectionInterop.a("A", (long)3117833747484011802L, (long)l10);
                                                    try {
                                                        try {
                                                            object = this;
                                                            if (callSite != null) break block25;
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
                                                    if (callSite != null) break block27;
                                                    if (object instanceof ReflectionUtil79) break block28;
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
                                    i92 = (ReflectionUtil79)object;
                                    try {
                                        try {
                                            n10 = this.i;
                                            n11 = i92.i;
                                            if (callSite != null) break block29;
                                            if (n10 == n11) break block30;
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
                                    n10 = this.e;
                                    if (callSite != null) break block31;
                                    n11 = i92.e;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (n10 != n11) {
                                    return false;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = Intrinsics.areEqual(this.f, i92.f) ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite != null) break block32;
                                if (n10) break block33;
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
                    n10 = this.K ? 1 : 0;
                }
                try {
                    try {
                        if (callSite != null) break block34;
                        if (n10 == i92.K) break block35;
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
        return n10;
    }

    public static void u(String[] stringArray) {
        v = stringArray;
    }

    public static String[] X() {
        return v;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil79.a = KeyCombiner.a(393086863770650136L, 6145353923624714618L, MethodHandles.lookup().lookupClass()).a(234564745669073L);
                        var20 = ReflectionUtil79.a ^ 43488820075443L;
                        ReflectionUtil79.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)5315961528682545187L, (long)var20);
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
                        var18_3 = new String[6];
                        var16_4 = 0;
                        var15_5 = "\u0093\u00d5\u00c1\u00eb\u00cd\u009d\u00d4\u00f7\u0087-\u00ac\u009d\u00e7\u0014<Y\u00ce)\u00020\u0007RW\u00a8\u0010\u00c9\u001a\u0083\u0007#?\u00de\u00fd~\u0017\u009f\u00c7\u00a7\u00d8\u0087\u0003\u0010ZA\u009e\u008f\u00d5*/\u008f\u00ef^\u00f8\u0098\u0088\u00e1\u00eai\u0010\u00bd\u001d\u00b9\u00f6\u00be\u00a5\u001f\u00ee\u0089\u008a8\u0090'\u00e8\u00db$";
                        var17_6 = "\u0093\u00d5\u00c1\u00eb\u00cd\u009d\u00d4\u00f7\u0087-\u00ac\u009d\u00e7\u0014<Y\u00ce)\u00020\u0007RW\u00a8\u0010\u00c9\u001a\u0083\u0007#?\u00de\u00fd~\u0017\u009f\u00c7\u00a7\u00d8\u0087\u0003\u0010ZA\u009e\u008f\u00d5*/\u008f\u00ef^\u00f8\u0098\u0088\u00e1\u00eai\u0010\u00bd\u001d\u00b9\u00f6\u00be\u00a5\u001f\u00ee\u0089\u008a8\u0090'\u00e8\u00db$".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil79.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u001b\u0006\u00aaXw\u0084H\u00de\OBFSTR\u0092\u0099\u009d\u001a\u0082L \u0083\u00a7yi\u001a\u00f2\u00bf\u00cc1r:\u00b3\u0018\u00124d\u0082A-[\u00bc.\u00ce)\u00f1pva ,\u00c7i";
                            var17_6 = "\u001b\u0006\u00aaXw\u0084H\u00de\OBFSTR\u0092\u0099\u009d\u001a\u0082L \u0083\u00a7yi\u001a\u00f2\u00bf\u00cc1r:\u00b3\u0018\u00124d\u0082A-[\u00bc.\u00ce)\u00f1pva ,\u00c7i".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil79.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                ReflectionUtil79.b = var18_3;
                ReflectionUtil79.c = new String[6];
                ReflectionUtil79.j = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u000fVj\u001f\r\u00cd\u00e5\u00b4;{\u0094#\u001d\u00fd\u00de\u0081";
                var5_15 = "\u000fVj\u001f\r\u00cd\u00e5\u00b4;{\u0094#\u001d\u00fd\u00de\u0081".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "G\u00c6}\u008e\u00f9T,t\u001e`\u00d1}\u0090i\u00d2A";
                    var5_15 = "G\u00c6}\u008e\u00f9T,t\u001e`\u00d1}\u0090i\u00d2A".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil79.g = var6_12;
        ReflectionUtil79.h = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x993;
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
                throw new RuntimeException("su/catlean/ReflectionUtil79", exception);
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
            ReflectionUtil79.c[n11] = ReflectionUtil79.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil79.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil79" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6329;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil79", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil79.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil79.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil79" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil79.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil79.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

