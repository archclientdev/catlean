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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class LambdaFn18 {
    private final float M;
    @NotNull
    private final String f;
    @NotNull
    private final ClickGuiState z;
    @NotNull
    private final Function0 k;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public LambdaFn18(long a10, float x10, @NotNull String name, @NotNull ClickGuiState animation, @NotNull Function0 action) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)LambdaFn18.a("n", (int)26718, (long)(0x4BB63D61B10E7340L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)LambdaFn18.a("n", (int)1980, (long)(0x3D03154BE09F1CA8L ^ a10))));
        Intrinsics.checkNotNullParameter(action, (String)((Object)LambdaFn18.a("n", (int)3673, (long)(0x68B05289E80E1545L ^ a10))));
        this.M = x10;
        this.f = name;
        this.z = animation;
        this.k = action;
    }

    public /* synthetic */ mj(float f10, String string, ClickGuiState aa2, char c10, long l10, Function0 function0, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11;
        long l12 = l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ a;
        long l13 = l12 ^ 0x17AA0B0E1ABFL;
        long l14 = l12 ^ 0x190286BA0E1L;
        int n11 = (int)(l14 >>> 48);
        int n12 = (int)(l14 << 16 >>> 48);
        int n13 = (int)(l14 << 32 >>> 32);
        if ((n10 & 4) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_EXPO, i, (short)n11, (short)n12, n13);
        }
        this(l13, f10, string, aa2, function0);
    }

    public final float I() {
        return this.M;
    }

    @NotNull
    public final String Q() {
        return this.f;
    }

    @NotNull
    public final ClickGuiState E() {
        return this.z;
    }

    @NotNull
    public final Function0 v() {
        return this.k;
    }

    public final float X() {
        return this.M;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    @NotNull
    public final ClickGuiState n() {
        return this.z;
    }

    @NotNull
    public final Function0 Z() {
        return this.k;
    }

    @NotNull
    public final LambdaFn18 O(float x10, @NotNull String name, @NotNull ClickGuiState animation, @NotNull Function0 action, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x1177470C2DEAL;
        Intrinsics.checkNotNullParameter(name, (String)((Object)LambdaFn18.a("n", (int)1255, (long)(0x4473FB43D24B0EEBL ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)LambdaFn18.a("n", (int)1214, (long)(0x2262EC6AD0B38EB1L ^ a10))));
        Intrinsics.checkNotNullParameter(action, (String)((Object)LambdaFn18.a("n", (int)19023, (long)(0x27F0BE679E3D4041L ^ a10))));
        return new LambdaFn18(l10, x10, name, animation, action);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ LambdaFn18 p(LambdaFn18 var0, float var1Fixall, String var2_2, ClickGuiState var3_3, Function0 var4_4, long var5_5, int var7_6, Object var8_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var9_8 = (var5_5 = LambdaFn18.a ^ var5_5) ^ 36179504197505L;
                                var11_9 = ReflectionInterop.a("A", (long)-1595494587438691128L, (long)var5_5);
                                try {
                                    EnumHolder135 = var7_6 & 1;
                                    if (var11_9 == null) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.M;
                            }
                            EnumHolder135 = var7_6 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var5_5 >= 0L) {
                                if (ShaderManager == null) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.f;
                    }
                    EnumHolder135 = var7_6 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var3_3 = var0.z;
            }
            EnumHolder135 = var7_6 & LambdaFn18.b("h", (int)3261, (long)(2746145654315011424L ^ var5_5));
        }
        if (EnumHolder135 != 0) {
            var4_4 = var0.k;
        }
        return var0.O(var1Fixall, var2_2, var3_3, var4_4, var9_8);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x4C61A2696ADBL;
        Function0 function0 = this.k;
        ClickGuiState aa2 = this.z;
        String string = this.f;
        float f10 = this.M;
        long cfr_ignored_0 = 0x6A694D7BB6A82400L ^ l10;
        long cfr_ignoredFixall = 0x3084732250CB039BL ^ l10;
        long cfr_ignored_2 = 0xFDB82E21745B666L ^ l10;
        long cfr_ignored_3 = 0x4184561607C76DE2L ^ l10;
        return "HubSelector(x=" + f10 + ", name=" + string + ", animation=" + aa2 + ", action=" + function0 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x572FD5B237A4L;
        int n10 = Float.hashCode(this.M);
        long cfr_ignored_0 = 0x5DC6E415C0F5C4CAL ^ l10;
        n10 = n10 * 31 + this.f.hashCode();
        long cfr_ignoredFixall = 0x6D0624D505E8F761L ^ l10;
        n10 = n10 * 31 + this.z.hashCode();
        long cfr_ignored_2 = 0x6D0624D505E8F761L ^ l10;
        n10 = n10 * 31 + this.k.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block34: {
            block35: {
                String string;
                block32: {
                    LambdaFn18 mj2;
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = a ^ 0x2EC5C8CF1930L;
                                                        string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (string == null) break block24;
                                                                if (object != other) break block25;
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
                                                        if (string == null) break block26;
                                                        if (object instanceof LambdaFn18) break block27;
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
                                        mj2 = (LambdaFn18)object;
                                        try {
                                            try {
                                                bl2 = Float.compare(this.M, mj2.M);
                                                if (string == null) break block28;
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
                                    bl2 = Intrinsics.areEqual(this.f, mj2.f);
                                }
                                try {
                                    try {
                                        if (string == null) break block30;
                                        if (bl2) break block31;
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
                            bl2 = Intrinsics.areEqual(this.z, mj2.z);
                        }
                        try {
                            try {
                                if (string == null) break block32;
                                if (bl2) break block33;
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
                    bl2 = Intrinsics.areEqual(this.k, mj2.k);
                }
                try {
                    try {
                        if (string == null) break block34;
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
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            LambdaFn18.a = KeyCombiner.a(7865650947104223661L, 5965757312997180779L, MethodHandles.lookup().lookupClass()).a(93326808905905L);
                            LambdaFn18.d = new HashMap<K, V>(13);
                            var16 = LambdaFn18.a ^ 118777796147127L;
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
                            var25_3 = new String[10];
                            var23_4 = 0;
                            var22_5 = "NG\u00a2\u00a3Cy\u000e\u00b8\u00b5\u00d0\u0012=\u00df\r\u001f\u00ea\u0018\u009a\u0087I\u0013\u0088%\u00a1sq\u00ac\u00e5\u0093\u00ab\u00a9\u00cf:\u00ad'ni5([+\u0010\u00d64w\u00bc\u00d7\u00b4\u0015\u00c6\u0086\f\u00ce\OBFSTR\u0014\u00ad\u00cf\u0018\u00fb\u000b~\u000f\t\u00e4\u0007\u00d9YV\u00e7\u00f16\u0089\b\u0012c\u00b2\u00d8C4\u00be/\u00af \u000b\u00be*L\u00e0\u0091\u00b5\u00a9\u00b1\u00b2\u00ad\u007f\u00f6Q\u00a9rm\u00d2w\u00c3 \u00c2\u00934\b\u00df\u0087\u0094@\t\u00fd\u00bb\u0010v[:u_\u00db\u00df\u00e8\b\u00dd\u00d9\u00fd\u00ba9\u00d2\u0082\u0018x\u00f4\u00ec\u00dfV\u00f4Gq\u0083\u00c6\u0080\u00e9\u00f2\u0015^\u0094\u00dcr\u00c7U\u0081\u00e0\u00ac\u0015\u0010$\u000f\u00ac9F\u0000\u00fb\u00c3\u00bb\u0096VS\u00dc\u001fhl";
                            var24_6 = "NG\u00a2\u00a3Cy\u000e\u00b8\u00b5\u00d0\u0012=\u00df\r\u001f\u00ea\u0018\u009a\u0087I\u0013\u0088%\u00a1sq\u00ac\u00e5\u0093\u00ab\u00a9\u00cf:\u00ad'ni5([+\u0010\u00d64w\u00bc\u00d7\u00b4\u0015\u00c6\u0086\f\u00ce\OBFSTR\u0014\u00ad\u00cf\u0018\u00fb\u000b~\u000f\t\u00e4\u0007\u00d9YV\u00e7\u00f16\u0089\b\u0012c\u00b2\u00d8C4\u00be/\u00af \u000b\u00be*L\u00e0\u0091\u00b5\u00a9\u00b1\u00b2\u00ad\u007f\u00f6Q\u00a9rm\u00d2w\u00c3 \u00c2\u00934\b\u00df\u0087\u0094@\t\u00fd\u00bb\u0010v[:u_\u00db\u00df\u00e8\b\u00dd\u00d9\u00fd\u00ba9\u00d2\u0082\u0018x\u00f4\u00ec\u00dfV\u00f4Gq\u0083\u00c6\u0080\u00e9\u00f2\u0015^\u0094\u00dcr\u00c7U\u0081\u00e0\u00ac\u0015\u0010$\u000f\u00ac9F\u0000\u00fb\u00c3\u00bb\u0096VS\u00dc\u001fhl".length();
                            var21_7 = 16;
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
                                var25_3[var23_4++] = LambdaFn18.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "!\u001a\u0019\u001c\u00ab\u0014\u00d5x\u00dbff\u00bfW4>\u00d7\u0012\u0001v\u00be\u000b\u00a4*\u0004X\u00e5@\u0014\u0006mE\u0011\u0010\u00aa\u0092\u0086W<\u00f4pD\u0011\u00d2\u00ee\u008a\u00ab=\u0094\u00d2";
                                var24_6 = "!\u001a\u0019\u001c\u00ab\u0014\u00d5x\u00dbff\u00bfW4>\u00d7\u0012\u0001v\u00be\u000b\u00a4*\u0004X\u00e5@\u0014\u0006mE\u0011\u0010\u00aa\u0092\u0086W<\u00f4pD\u0011\u00d2\u00ee\u008a\u00ab=\u0094\u00d2".length();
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
                                var25_3[var23_4++] = LambdaFn18.a(var26_9).intern();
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
                    LambdaFn18.b = var25_3;
                    LambdaFn18.c = new String[10];
                    LambdaFn18.h = new HashMap<K, V>(13);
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
                    var11_12 = new long[3];
                    var8_13 = 0;
                    var9_14 = "eK\u00c7\u00c8\u0083\b\u00feW\u001a\u00c4ox\u00dc\fk\u0014pQk\u0012\u0017\u001cV\u009f";
                    var10_15 = "eK\u00c7\u00c8\u0083\b\u00feW\u001a\u00c4ox\u00dc\fk\u0014pQk\u0012\u0017\u001cV\u009f".length();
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
            LambdaFn18.e = var11_12;
            LambdaFn18.g = new Integer[3];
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
        var2_22 = 1221486602037761258L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LambdaFn18.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x311B;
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
                throw new RuntimeException("su/catlean/LambdaFn18", exception);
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
            LambdaFn18.c[n11] = LambdaFn18.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn18.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x29B1;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/LambdaFn18", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn18.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn18.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn18.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn18.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

