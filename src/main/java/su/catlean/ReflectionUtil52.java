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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil52 {
    @NotNull
    private final Item E;
    private final boolean O;
    private final boolean m;
    @NotNull
    private final String U;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public ReflectionUtil52(@NotNull Item item, boolean another, long a10, boolean enchanted, @NotNull String name) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)ReflectionUtil52.a("f", (int)17330, (long)(0x1A48ACC7057DECCAL ^ a10))));
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil52.a("f", (int)27927, (long)(0x6A75673075D0426AL ^ a10))));
        this.E = item;
        this.O = another;
        this.m = enchanted;
        this.U = name;
    }

    public ReflectionUtil52(Item item, boolean bl2, boolean bl3, String string, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x2B924D00D68BL;
        if ((n10 & WatermarkWidget) != 0) {
            bl2 = false;
        }
        if ((n10 & 4) != 0) {
            bl3 = false;
        }
        if ((n10 & ReflectionUtil52.b("i", (int)28749, (long)(0x1C092E9E48F2B164L ^ l10))) != 0) {
            string = "";
        }
        this(item, bl2, l11, bl3, string);
    }

    @NotNull
    public final Item D() {
        return this.E;
    }

    public final boolean R() {
        return this.O;
    }

    public final boolean E() {
        return this.m;
    }

    @NotNull
    public final String q() {
        return this.U;
    }

    @NotNull
    public final Item w() {
        return this.E;
    }

    public final boolean x() {
        return this.O;
    }

    public final boolean c() {
        return this.m;
    }

    @NotNull
    public final String r() {
        return this.U;
    }

    @NotNull
    public final ReflectionUtil52 O(@NotNull Item item, boolean another, long a10, boolean enchanted, @NotNull String name) {
        long l10 = (a10 = a ^ a10) ^ 0x596CCB62202DL;
        Intrinsics.checkNotNullParameter(item, (String)((Object)ReflectionUtil52.a("f", (int)4021, (long)(0x1301197FDCF43D5EL ^ a10))));
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil52.a("f", (int)10616, (long)(0x3A50EDA646519B94L ^ a10))));
        return new ReflectionUtil52(item, another, l10, enchanted, name);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ReflectionUtil52 Q(int var0, ReflectionUtil52 var1Fixall, Item var2_2, int var3_3, boolean var4_4, boolean var5_5, byte var6_6, String var7_7, int var8_8, Object var9_9) {
        block15: {
            block16: {
                block13: {
                    block14: {
                        block11: {
                            block12: {
                                var10_10 = ((long)var0 << 32 | (long)var3_3 << 40 >>> 32 | (long)var6_6 << 56 >>> 56) ^ ReflectionUtil52.a;
                                var12_11 = var10_10 ^ 52011024501626L;
                                var14_12 = ReflectionInterop.a("A", (long)-430147352312413192L, (long)var10_10);
                                try {
                                    EnumHolder135 = var8_8 & 1;
                                    if (var14_12 != null) break block11;
                                    if (EnumHolder135 == 0) break block12;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = var1Fixall.E;
                            }
                            EnumHolder135 = var8_8 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var14_12;
                            if (var3_3 >= 0) {
                                if (ShaderManager != null) break block13;
                                if (EnumHolder135 == 0) break block14;
                            }
                            ** GOTO lbl35
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var4_4 = var1Fixall.O;
                    }
                    EnumHolder135 = var8_8 & 4;
                }
                try {
                    ShaderManager = var14_12;
lbl35:
                    // WatermarkWidget sources

                    if (ShaderManager != null) break block15;
                    if (EnumHolder135 == 0) break block16;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var5_5 = var1Fixall.m;
            }
            EnumHolder135 = var8_8 & ReflectionUtil52.b("i", (int)342, (long)(5596868901336367131L ^ var10_10));
        }
        if (EnumHolder135 != 0) {
            var7_7 = var1Fixall.U;
        }
        try {
            EnumHolder136 = var1Fixall.O(var2_2, var4_4, var12_11, var5_5, var7_7);
            if (var6_6 < 0 && ReflectionInterop.a("A", (long)-367361304727978100L, (long)var10_10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-412029088132751485L, (long)var10_10);
            }
        }
        catch (NumberFormatException EnumHolder137) {
            throw new NumberFormatException();
        }
        return EnumHolder136;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4E6168D9E097L;
        String string = this.U;
        boolean bl2 = this.m;
        boolean bl3 = this.O;
        Item item = this.E;
        long cfr_ignored_0 = 0x4313115EF5F85856L ^ l10;
        long cfr_ignoredFixall = 0x19FD6AA753559BBL ^ l10;
        long cfr_ignored_2 = 0x6D81C02C112CFD45L ^ l10;
        long cfr_ignored_3 = 0x2C8D81BC833C9368L ^ l10;
        return "RequiredItem(item=" + item + ", another=" + bl3 + ", enchanted=" + bl2 + ", name=" + string + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x6B03A849590DL;
        int n11 = this.E.hashCode();
        long cfr_ignored_0 = 0x6F60B2E758C95CE3L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.O);
        long cfr_ignoredFixall = 0x5A9C0CEA96760FC6L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.m);
        CallSite callSite = ReflectionInterop.a("A", (long)-1908973241341043586L, (long)l10);
        long cfr_ignored_2 = 0x5A9C0CEA96760FC6L ^ l10;
        n11 = n11 * 31 + this.U.hashCode();
        try {
            n10 = n11;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-1901763581131741664L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block34: {
            block35: {
                CallSite callSite;
                block33: {
                    boolean bl3;
                    ReflectionUtil52 fe2;
                    block31: {
                        block32: {
                            block29: {
                                block30: {
                                    Object object;
                                    block27: {
                                        block28: {
                                            block25: {
                                                block26: {
                                                    long l10 = a ^ 0x4B68BBB41B16L;
                                                    callSite = ReflectionInterop.a("A", (long)-6369542772158275995L, (long)l10);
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
                                                    if (object instanceof ReflectionUtil52) break block28;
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
                                    fe2 = (ReflectionUtil52)object;
                                    try {
                                        try {
                                            bl2 = Intrinsics.areEqual(this.E, fe2.E);
                                            if (callSite != null) break block29;
                                            if (bl2) break block30;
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
                                bl2 = this.O;
                            }
                            try {
                                try {
                                    bl3 = fe2.O;
                                    if (callSite != null) break block31;
                                    if (bl2 == bl3) break block32;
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
                            bl2 = this.m;
                            if (callSite != null) break block33;
                            bl3 = fe2.m;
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
                    bl2 = Intrinsics.areEqual(this.U, fe2.U);
                }
                try {
                    try {
                        if (callSite != null) break block34;
                        if (bl2) break block35;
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
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil52.a = KeyCombiner.a(2140760461589439884L, 5168843142317611331L, MethodHandles.lookup().lookupClass()).a(131378890365921L);
                        ReflectionUtil52.d = new HashMap<K, V>(13);
                        var11 = ReflectionUtil52.a ^ 70898712112272L;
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
                        var17_5 = "d0\u00b1\u001a6cb\u00cf\u00ff\u00ad\u00c8\b+\u00fd\u00f3=\u0010\u00b1\u00bbK\u009d\u00c2h\u00a1\u00e0\u00d5\t AutoTrader\u00a2@G\u0018\u00c7_\u0093\\\t\u00e2\u001e\u00d2r\u00a7\u0001@\u00c3\u0081\u00c4\u0004\u00a2\u00e7\u00bd[\b\u00ab\u0091\u00c8 \u0010\u00dc\f\u00ff\u0081\u001b\u008b\u009f\u00bd3X\u00d8\u00f1*\u0019v\u00e74\u0011\u00c8\u00a5\u009a{z+\u00ea\u0015Nk\u00e7\u001c+\u0010\u00bc\u0018\u0099[\u00c0\nL\u00feB\u00ce$<\u00d4Yp\u00e3(L\u0000u\u00bf\u00eb\f\u00e5_~\u00b7:{)\u00e1\u00d3~y\u00f1\u00bc\u00a7\u00af\u00c0RW\u00fc\u0018\u009f\u0012\u00f3\u00f0\u00a5\u00f1\u008f\tJ<\u00d4\u00ed\u00bf.";
                        var19_6 = "d0\u00b1\u001a6cb\u00cf\u00ff\u00ad\u00c8\b+\u00fd\u00f3=\u0010\u00b1\u00bbK\u009d\u00c2h\u00a1\u00e0\u00d5\t AutoTrader\u00a2@G\u0018\u00c7_\u0093\\\t\u00e2\u001e\u00d2r\u00a7\u0001@\u00c3\u0081\u00c4\u0004\u00a2\u00e7\u00bd[\b\u00ab\u0091\u00c8 \u0010\u00dc\f\u00ff\u0081\u001b\u008b\u009f\u00bd3X\u00d8\u00f1*\u0019v\u00e74\u0011\u00c8\u00a5\u009a{z+\u00ea\u0015Nk\u00e7\u001c+\u0010\u00bc\u0018\u0099[\u00c0\nL\u00feB\u00ce$<\u00d4Yp\u00e3(L\u0000u\u00bf\u00eb\f\u00e5_~\u00b7:{)\u00e1\u00d3~y\u00f1\u00bc\u00a7\u00af\u00c0RW\u00fc\u0018\u009f\u0012\u00f3\u00f0\u00a5\u00f1\u008f\tJ<\u00d4\u00ed\u00bf.".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = ReflectionUtil52.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "cUz\u0000q\u0092,\u0015\u00ed\u008ec\u00f3&\u009dm\u0017\u0010i=\u00ea\u00957U\u00e1G\u00a7*`N<x\u00f7\u00ff";
                            var19_6 = "cUz\u0000q\u0092,\u0015\u00ed\u008ec\u00f3&\u009dm\u0017\u0010i=\u00ea\u00957U\u00e1G\u00a7*`N<x\u00f7\u00ff".length();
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
                            var20_3[var18_4++] = ReflectionUtil52.a(var21_9).intern();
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
                ReflectionUtil52.b = var20_3;
                ReflectionUtil52.c = new String[8];
                ReflectionUtil52.g = new HashMap<K, V>(13);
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
                var4_14 = "V\u0093 KNu&\u00c0\u00889Z\u001d\u001b\u00fa\u00fe\u00c8";
                var5_15 = "V\u0093 KNu&\u00c0\u00889Z\u001d\u001b\u00fa\u00fe\u00c8".length();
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
                    var4_14 = "\u0085\u001c$\u00fc\u00df\u00d9)c\u00b9\u00fa\u00cb\u00e6S\u0090\u00e0*";
                    var5_15 = "\u0085\u001c$\u00fc\u00df\u00d9)c\u00b9\u00fa\u00cb\u00e6S\u0090\u00e0*".length();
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
        ReflectionUtil52.e = var6_12;
        ReflectionUtil52.f = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3F1A;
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
                throw new RuntimeException("su/catlean/ReflectionUtil52", exception);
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
            ReflectionUtil52.c[n11] = ReflectionUtil52.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil52.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil52" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3A7E;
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
                throw new RuntimeException("su/catlean/ReflectionUtil52", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil52.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil52.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil52" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil52.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil52.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

