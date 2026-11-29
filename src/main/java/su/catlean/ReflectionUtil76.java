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
import net.minecraft.entity.effect.StatusEffectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class ReflectionUtil76 {
    @NotNull
    private final StatusEffectInstance A;
    @NotNull
    private final ClickGuiState E;
    private boolean e;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public ReflectionUtil76(@NotNull StatusEffectInstance instance, @NotNull ClickGuiState animation, boolean removing, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(instance, (String)((Object)ReflectionUtil76.a("l", (int)19157, (long)(0x6D54EBC2756195EFL ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil76.a("l", (int)12947, (long)(0x722A389981206DAEL ^ a10))));
        this.A = instance;
        this.E = animation;
        this.e = removing;
    }

    public /* synthetic */ ho(StatusEffectInstance statusEffectInstance, ClickGuiState aa2, boolean bl2, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x5079D728AFD1L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x6DBEAE9B137EL;
        if ((n10 & WatermarkWidget) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_QUINT, i, (short)n11, (short)n12, n13);
        }
        if ((n10 & 4) != 0) {
            bl2 = false;
        }
        this(statusEffectInstance, aa2, bl2, l13);
    }

    @NotNull
    public final StatusEffectInstance w() {
        return this.A;
    }

    @NotNull
    public final ClickGuiState d() {
        return this.E;
    }

    public final boolean j() {
        return this.e;
    }

    public final void C(boolean bl2) {
        this.e = bl2;
    }

    @NotNull
    public final StatusEffectInstance J() {
        return this.A;
    }

    @NotNull
    public final ClickGuiState p() {
        return this.E;
    }

    public final boolean n() {
        return this.e;
    }

    @NotNull
    public final ReflectionUtil76 A(@NotNull StatusEffectInstance instance, @NotNull ClickGuiState animation, long a10, boolean removing) {
        long l10 = (a10 = a ^ a10) ^ 0x44F4CDA3DD55L;
        Intrinsics.checkNotNullParameter(instance, (String)((Object)ReflectionUtil76.a("l", (int)20910, (long)(0x555DE2C06B9CDC78L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil76.a("l", (int)31506, (long)(0x4D05C6CB9EF976C3L ^ a10))));
        return new ReflectionUtil76(instance, animation, removing, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ ReflectionUtil76 k(ReflectionUtil76 var0, StatusEffectInstance var1Fixall, ClickGuiState var2_2, boolean var3_3, int var4_4, Object var5_5, long var6_6) {
        block14: {
            block13: {
                block11: {
                    block12: {
                        block9: {
                            block10: {
                                var8_7 = (var6_6 = ReflectionUtil76.a ^ var6_6) ^ 122605893633426L;
                                var10_8 = ReflectionInterop.a("A", (long)-8676142675761809888L, (long)var6_6);
                                try {
                                    EnumHolder135 = var4_4 & 1;
                                    if (var10_8 != null) break block9;
                                    if (EnumHolder135 == 0) break block10;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.A;
                            }
                            EnumHolder135 = var4_4 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var10_8;
                            if (var6_6 >= 0L) {
                                if (ShaderManager != null) break block11;
                                if (EnumHolder135 == 0) break block12;
                            }
                            ** GOTO lbl35
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.E;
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
                    EnumHolder135 = (int)var0.e;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            var3_3 = EnumHolder135;
        }
        return var0.A(var1Fixall, var2_2, var8_7, var3_3);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x122305838D4AL;
        boolean bl2 = this.e;
        ClickGuiState aa2 = this.E;
        StatusEffectInstance statusEffectInstance = this.A;
        long cfr_ignored_0 = 0x19A571A4EEF1A406L ^ l10;
        long cfr_ignoredFixall = 0x52F694809D856F76L ^ l10;
        long cfr_ignored_2 = 0x2B2117E67C815BA1L ^ l10;
        return "PotionHolder(instance=" + statusEffectInstance + ", animation=" + aa2 + ", removing=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x1AB93AF4CCD7L;
        int n10 = this.A.hashCode();
        long cfr_ignored_0 = 0x5FD7E59B260AF4B7L ^ l10;
        n10 = n10 * 31 + this.E.hashCode();
        long cfr_ignoredFixall = 0x4F052F16F2A8C8BL ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.e);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                ReflectionUtil76 ho2;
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
                                                long l10 = a ^ 0x281A2244FA06L;
                                                callSite = ReflectionInterop.a("A", (long)-770034469773622040L, (long)l10);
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
                                                if (object instanceof ReflectionUtil76) break block23;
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
                                ho2 = (ReflectionUtil76)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.A, ho2.A);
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
                            bl2 = Intrinsics.areEqual(this.E, ho2.E);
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
                    bl2 = this.e;
                }
                try {
                    try {
                        if (callSite != null) break block28;
                        if (bl2 == ho2.e) break block29;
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
                            ReflectionUtil76.a = KeyCombiner.a(34957932755856555L, 75615022353259028L, MethodHandles.lookup().lookupClass()).a(114819491740899L);
                            ReflectionUtil76.d = new HashMap<K, V>(13);
                            var16 = ReflectionUtil76.a ^ 75271087084503L;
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
                            var22_5 = "\u00fc\u0011\u009d\u0006~\u00ffQPX\u000f|p~D{\u001c\u00ec\u0099xQGc\u008e6;G\u00b0\u00a0\u00e8\u00ba\u00dfl7\u0000.t\u00f5U\u00d5' \n003\u00c6\u0094k\u00b4\u0089uu\u000fy\bh\u00a2\u00c7\u00f9yJ\u0084\u0003\u0092\u00d7\u00f3\u00fe\u0007\u009c\u00b7g\u00e0\u00db \f\\\u001e\u007f\u009e\u00a9?qZ\u00ad,c\u0014\u00ce\u00903\r\u00f1\u0082\u00bf\b\u008fv\u008c\u0002O\u00d7x\u00b9\u008fAx\u0018i\u00e1\t\u0007\u00bf\u00d7\u0099v\u00ae\u00e11\u000b\u00af-\u00ac\u00ce\u0090\u00f6\u00eb\u00d6\u000b\u00cc\u000eM \u00c7fR\u00cb\u00fa=\u009f?\t\u0081\u00e9Ef\u00ad*\u0096Q\u001cV\u00ed^\u00ff\u00d7t\u00be\u00ff\u00dc\u00c6M\u000f4\u00cb";
                            var24_6 = "\u00fc\u0011\u009d\u0006~\u00ffQPX\u000f|p~D{\u001c\u00ec\u0099xQGc\u008e6;G\u00b0\u00a0\u00e8\u00ba\u00dfl7\u0000.t\u00f5U\u00d5' \n003\u00c6\u0094k\u00b4\u0089uu\u000fy\bh\u00a2\u00c7\u00f9yJ\u0084\u0003\u0092\u00d7\u00f3\u00fe\u0007\u009c\u00b7g\u00e0\u00db \f\\\u001e\u007f\u009e\u00a9?qZ\u00ad,c\u0014\u00ce\u00903\r\u00f1\u0082\u00bf\b\u008fv\u008c\u0002O\u00d7x\u00b9\u008fAx\u0018i\u00e1\t\u0007\u00bf\u00d7\u0099v\u00ae\u00e11\u000b\u00af-\u00ac\u00ce\u0090\u00f6\u00eb\u00d6\u000b\u00cc\u000eM \u00c7fR\u00cb\u00fa=\u009f?\t\u0081\u00e9Ef\u00ad*\u0096Q\u001cV\u00ed^\u00ff\u00d7t\u00be\u00ff\u00dc\u00c6M\u000f4\u00cb".length();
                            var21_7 = 40;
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
                                var25_3[var23_4++] = ReflectionUtil76.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "i\u00a70(\u0002\u00de\u0012Y\u00b2^~(\u00ce\u0080i\u00e4\u00fbI\u0093\u00c1\u00c7\u00bb@q>\u00f7\ff,\u00da\u00e6\u000f\u0018\u00edX\u0089\u0090\u00d2\u00c4\u009e\u0098\u0088X\u00cb\u001e\u001b\u00a1~\u009e\u0090\u00c0\u0086\u0013$\u00c1\u00e5\u00cf";
                                var24_6 = "i\u00a70(\u0002\u00de\u0012Y\u00b2^~(\u00ce\u0080i\u00e4\u00fbI\u0093\u00c1\u00c7\u00bb@q>\u00f7\ff,\u00da\u00e6\u000f\u0018\u00edX\u0089\u0090\u00d2\u00c4\u009e\u0098\u0088X\u00cb\u001e\u001b\u00a1~\u009e\u0090\u00c0\u0086\u0013$\u00c1\u00e5\u00cf".length();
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
                                var25_3[var23_4++] = ReflectionUtil76.a(var26_9).intern();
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
                    ReflectionUtil76.b = var25_3;
                    ReflectionUtil76.c = new String[7];
                    ReflectionUtil76.h = new HashMap<K, V>(13);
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
                    var9_14 = "\u00ae\u0085\u000ev\u0012\u00abq\u00d1I\u00b8\u008d\u0095\u00c6\u00f8~q";
                    var10_15 = "\u00ae\u0085\u000ev\u0012\u00abq\u00d1I\u00b8\u008d\u0095\u00c6\u00f8~q".length();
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
            ReflectionUtil76.f = var11_12;
            ReflectionUtil76.g = new Integer[WatermarkWidget];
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
        var2_22 = -8871807601527000538L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ReflectionUtil76.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x408F;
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
                throw new RuntimeException("su/catlean/ReflectionUtil76", exception);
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
            ReflectionUtil76.c[n11] = ReflectionUtil76.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil76.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil76" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x34C7;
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
                throw new RuntimeException("su/catlean/ReflectionUtil76", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil76.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil76.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil76" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil76.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil76.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

