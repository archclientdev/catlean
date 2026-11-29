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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class ReflectionUtil102 {
    @NotNull
    private final String D;
    @NotNull
    private final ClickGuiState j;
    private boolean M;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;

    public ReflectionUtil102(long a10, @NotNull String name, @NotNull ClickGuiState animation, boolean removing) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil102.a("f", (int)25898, (long)(0x45FF82782107057BL ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil102.a("f", (int)19407, (long)(0x6CFC0EE2259A2B9BL ^ a10))));
        this.D = name;
        this.j = animation;
        this.M = removing;
    }

    public /* synthetic */ pf(String string, ClickGuiState aa2, boolean bl2, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x400B3F1CE942L;
        long l13 = l11 ^ 0x14FA7B468B92L;
        int n11 = (int)(l13 >>> 48);
        int n12 = (int)(l13 << 16 >>> 48);
        int n13 = (int)(l13 << 32 >>> 32);
        if ((n10 & WatermarkWidget) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_QUINT, h, (short)n11, (short)n12, n13);
        }
        if ((n10 & 4) != 0) {
            bl2 = false;
        }
        this(l12, string, aa2, bl2);
    }

    @NotNull
    public final String O() {
        return this.D;
    }

    @NotNull
    public final ClickGuiState t() {
        return this.j;
    }

    public final boolean Y() {
        return this.M;
    }

    public final void F(boolean bl2) {
        this.M = bl2;
    }

    @NotNull
    public final String B() {
        return this.D;
    }

    @NotNull
    public final ClickGuiState p() {
        return this.j;
    }

    public final boolean C() {
        return this.M;
    }

    @NotNull
    public final ReflectionUtil102 H(@NotNull String name, @NotNull ClickGuiState animation, boolean removing, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x6E1B4BE7DC13L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil102.a("f", (int)25572, (long)(0x9C5CB68B3B0553EL ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil102.a("f", (int)20012, (long)(0x775103F23348F8F7L ^ a10))));
        return new ReflectionUtil102(l10, name, animation, removing);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ ReflectionUtil102 e(ReflectionUtil102 var0, String var1Fixall, ClickGuiState var2_2, boolean var3_3, int var4_4, long var5_5, Object var7_6) {
        block14: {
            block13: {
                block11: {
                    block12: {
                        block9: {
                            block10: {
                                var8_7 = (var5_5 = ReflectionUtil102.a ^ var5_5) ^ 85746346295474L;
                                var10_8 = ReflectionInterop.a("A", (long)1776165632062105886L, (long)var5_5);
                                try {
                                    EnumHolder135 = var4_4 & 1;
                                    if (var10_8 != null) break block9;
                                    if (EnumHolder135 == 0) break block10;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.D;
                            }
                            EnumHolder135 = var4_4 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var10_8;
                            if (var5_5 > 0L) {
                                if (ShaderManager != null) break block11;
                                if (EnumHolder135 == 0) break block12;
                            }
                            ** GOTO lbl35
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.j;
                    }
                    EnumHolder135 = var4_4 & 4;
                }
                try {
                    try {
                        ShaderManager = var10_8;
lbl35:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block13;
                        if (EnumHolder135 == 0) break block14;
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.M;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            var3_3 = EnumHolder135;
        }
        return var0.H(var1Fixall, var2_2, var3_3, var8_7);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x42472F81ADFDL;
        boolean bl2 = this.M;
        ClickGuiState aa2 = this.j;
        String string = this.D;
        long cfr_ignored_0 = 0x3327C504B9C082F2L ^ l10;
        long cfr_ignoredFixall = 0xE312E79AA93E631L ^ l10;
        long cfr_ignored_2 = 0x2EEEA79B2831AEB7L ^ l10;
        return "Staff(name=" + string + ", animation=" + aa2 + ", removing=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x2B32DE8ED9ADL;
        int n10 = this.D.hashCode();
        long cfr_ignored_0 = 0x335285723E0D2BBL ^ l10;
        n10 = n10 * 31 + this.j.hashCode();
        long cfr_ignoredFixall = 0x1BCD277183A885C9L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.M);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                ReflectionUtil102 pf2;
                CallSite callSite;
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = a ^ 0x5C83C5E257DBL;
                                                callSite = ReflectionInterop.a("A", (long)-2474077584322761710L, (long)l10);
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
                                                if (object instanceof ReflectionUtil102) break block23;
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
                                pf2 = (ReflectionUtil102)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.D, pf2.D);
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
                            bl2 = Intrinsics.areEqual(this.j, pf2.j);
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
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
                    bl2 = this.M;
                }
                try {
                    try {
                        if (callSite != null) break block28;
                        if (bl2 == pf2.M) break block29;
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
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            ReflectionUtil102.a = KeyCombiner.a(7840949488330451932L, 5113948605908856805L, MethodHandles.lookup().lookupClass()).a(123723367358098L);
                            ReflectionUtil102.d = new HashMap<K, V>(13);
                            var16 = ReflectionUtil102.a ^ 116746237344457L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[7];
                            var23_4 = 0;
                            var22_5 = "j\u00cb\u00d4\u00afEK\u009bH\u0005\u00dfM\u00fc'!\u00d5\u0098\u00d8u\u00f4;~\u00b5I\u008a\u00148\u0099\u009d\u0091?\u0093\u001a :LF\u00f6\u009b\u0086\u009e\u000e\t\u00ec\u00a8\u00ce\u00c7\u0007\u00f1>\u00db\u0085\u00d6\u00ad\u00b5\u0093\u00ae\u00dbBj0\u008f+S\u00a0\u00bb\u0018\u00a4\u0089\u00e7}\u00b0\u0013\u00be\u00f9g\u0011q\u00cc9\u00d9\u00a2j\u00bb\u00ce\u00c36=\u00a5\u008a\u00cb\u0010\\$7\u00b6\u001d\u00fd\u00b5\u00e2F\u0012'i.\u009c-\u00ed\u0010Bk\u0084r\u0089*\u00c6Z:\u001cg\u0012\u00f7\u0007\u00e4\u00af";
                            var24_6 = "j\u00cb\u00d4\u00afEK\u009bH\u0005\u00dfM\u00fc'!\u00d5\u0098\u00d8u\u00f4;~\u00b5I\u008a\u00148\u0099\u009d\u0091?\u0093\u001a :LF\u00f6\u009b\u0086\u009e\u000e\t\u00ec\u00a8\u00ce\u00c7\u0007\u00f1>\u00db\u0085\u00d6\u00ad\u00b5\u0093\u00ae\u00dbBj0\u008f+S\u00a0\u00bb\u0018\u00a4\u0089\u00e7}\u00b0\u0013\u00be\u00f9g\u0011q\u00cc9\u00d9\u00a2j\u00bb\u00ce\u00c36=\u00a5\u008a\u00cb\u0010\\$7\u00b6\u001d\u00fd\u00b5\u00e2F\u0012'i.\u009c-\u00ed\u0010Bk\u0084r\u0089*\u00c6Z:\u001cg\u0012\u00f7\u0007\u00e4\u00af".length();
                            var21_7 = 32;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ReflectionUtil102.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u0012\u0007\u00a7\u000e\u000b\u0080\u0012A\u00a3 \u00b2\u00c3\u00add\u00b2\r)\u008a:QX\u00cc\t75B\u00d5\\R:\u00fbV H2Ma\u00ba\u00d4\u00b9\u00023Z\u00a1\u00aa\u00d8\u00d7\u001d\u00ebhKu|\u00da\u00d3\u00f4\u00fe\u00c9\u0098\u00a9_\u00f3?`\u007f";
                                var24_6 = "\u0012\u0007\u00a7\u000e\u000b\u0080\u0012A\u00a3 \u00b2\u00c3\u00add\u00b2\r)\u008a:QX\u00cc\t75B\u00d5\\R:\u00fbV H2Ma\u00ba\u00d4\u00b9\u00023Z\u00a1\u00aa\u00d8\u00d7\u001d\u00ebhKu|\u00da\u00d3\u00f4\u00fe\u00c9\u0098\u00a9_\u00f3?`\u007f".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ReflectionUtil102.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    ReflectionUtil102.b = var25_3;
                    ReflectionUtil102.c = new String[7];
                    ReflectionUtil102.g = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[WatermarkWidget];
                    var8_13 = 0;
                    var9_14 = "\u0004\u00b2\u000b^WatermarkWidget\u00cf\u00dc0\u00d6t^m\u00e6\u00b6\u00a4%";
                    var10_15 = "\u0004\u00b2\u000b^WatermarkWidget\u00cf\u00dc0\u00d6t^m\u00e6\u00b6\u00a4%".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl73:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            ReflectionUtil102.e = var11_12;
            ReflectionUtil102.f = new Integer[WatermarkWidget];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl99:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = 1320295751638323476L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ReflectionUtil102.h = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x24BB;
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
                throw new RuntimeException("su/catlean/ReflectionUtil102", exception);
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
            ReflectionUtil102.c[n11] = ReflectionUtil102.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil102.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil102" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x27E7;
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
                throw new RuntimeException("su/catlean/ReflectionUtil102", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil102.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil102.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil102" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil102.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil102.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

