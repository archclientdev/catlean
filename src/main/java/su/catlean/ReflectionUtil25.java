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
import su.catlean.SettingBase;

public final class ReflectionUtil25 {
    private final float P;
    private final float Q;
    private final float S;
    @NotNull
    private final SettingBase Z;
    @NotNull
    private final ClickGuiState n;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long h;

    public ReflectionUtil25(long a10, float x10, float y10, float w2, @NotNull SettingBase setting, @NotNull ClickGuiState animation) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)ReflectionUtil25.a("g", (int)14948, (long)(0x11ADC127658CF965L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil25.a("g", (int)29833, (long)(0x2E432BD497D3B789L ^ a10))));
        this.P = x10;
        this.Q = y10;
        this.S = w2;
        this.Z = setting;
        this.n = animation;
    }

    public /* synthetic */ cj(float f10, float f11, long l10, char c10, float f12, SettingBase zf2, ClickGuiState aa2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11;
        long l12 = l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ a;
        long l13 = l12 ^ 0x4D82D314D564L;
        long l14 = l12 ^ 0x3E664AE61077L;
        int n11 = (int)(l14 >>> 48);
        int n12 = (int)(l14 << 16 >>> 48);
        int n13 = (int)(l14 << 32 >>> 32);
        if ((n10 & ReflectionUtil25.b("w", (int)25608, (long)(0x1FABB1394D8B63B1L ^ l11))) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_EXPO, h, (short)n11, (short)n12, n13);
        }
        this(l13, f10, f11, f12, zf2, aa2);
    }

    public final float c() {
        return this.P;
    }

    public final float Y() {
        return this.Q;
    }

    public final float w() {
        return this.S;
    }

    @NotNull
    public final SettingBase P() {
        return this.Z;
    }

    @NotNull
    public final ClickGuiState E() {
        return this.n;
    }

    public final float D() {
        return this.P;
    }

    public final float K() {
        return this.Q;
    }

    public final float r() {
        return this.S;
    }

    @NotNull
    public final SettingBase x() {
        return this.Z;
    }

    @NotNull
    public final ClickGuiState S() {
        return this.n;
    }

    @NotNull
    public final ReflectionUtil25 V(float x10, int a10, float y10, float w2, @NotNull SettingBase setting, char a11, @NotNull ClickGuiState animation, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x28411E9F146EL;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)ReflectionUtil25.a("g", (int)11808, (long)(0x5C10A8B938FFD4DCL ^ l10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil25.a("g", (int)16522, (long)(0x6F846B8908B3A72L ^ l10))));
        return new ReflectionUtil25(l11, x10, y10, w2, setting, animation);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static /* synthetic */ ReflectionUtil25 b(ReflectionUtil25 var0, float var1Fixall, float var2_2, float var3_3, SettingBase var4_4, ClickGuiState var5_5, long var6_6, int var8_7, Object var9_8) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        EnumHolder135 = (var6_6 = ReflectionUtil25.a ^ var6_6) ^ 60014725557174L;
                                        var10_9 = (int)(EnumHolder135 >>> 32);
                                        var11_10 = (int)(EnumHolder135 << 32 >>> 48);
                                        var12_11 = (int)(EnumHolder135 << 48 >>> 48);
                                        var13_12 = ReflectionInterop.a("A", (long)-4995735708001976410L, (long)var6_6);
                                        try {
                                            Proxy = var8_7 & 1;
                                            if (var13_12 != null) break block11;
                                            if (Proxy == 0) break block12;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall = var0.P;
                                    }
                                    Proxy = var8_7 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var13_12;
                                    if (var6_6 >= 0L) {
                                        if (Internal36 != null) break block13;
                                        if (Proxy == 0) break block14;
                                    }
                                    ** GOTO lbl38
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = var0.Q;
                            }
                            Proxy = var8_7 & 4;
                        }
                        try {
                            Internal36 = var13_12;
lbl38:
                            // WatermarkWidget sources

                            if (var6_6 >= 0L) {
                                if (Internal36 != null) break block15;
                                if (Proxy == 0) break block16;
                            }
                            ** GOTO lbl53
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var3_3 = var0.S;
                    }
                    Proxy = var8_7 & ReflectionUtil25.b("w", (int)5020, (long)(3838375102509650702L ^ var6_6));
                }
                try {
                    Internal36 = var13_12;
lbl53:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block17;
                    if (Proxy == 0) break block18;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var4_4 = var0.Z;
            }
            Proxy = var8_7 & ReflectionUtil25.b("w", (int)12904, (long)(3011718777738081017L ^ var6_6));
        }
        if (Proxy != 0) {
            var5_5 = var0.n;
        }
        return var0.V(var1Fixall, var10_9, var2_2, var3_3, var4_4, (char)var11_10, var5_5, (char)var12_11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1AE5D766459DL;
        ClickGuiState aa2 = this.n;
        SettingBase zf2 = this.Z;
        float f10 = this.S;
        float f11 = this.Q;
        float f12 = this.P;
        long cfr_ignored_0 = 0x34DC9DC9E7DE7376L ^ l10;
        long cfr_ignoredFixall = 0x3F7BE212C7369193L ^ l10;
        long cfr_ignored_2 = 0x1C73EAC0B888BE29L ^ l10;
        long cfr_ignored_3 = 0x5057394953CF6CF9L ^ l10;
        long cfr_ignored_4 = 0x7E213B1E22F68B50L ^ l10;
        return "GroupSelector(x=" + f12 + ", y=" + f11 + ", w=" + f10 + ", setting=" + zf2 + ", animation=" + aa2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x6E1BE6888DADL;
        int n10 = Float.hashCode(this.P);
        long cfr_ignored_0 = 0x2F544D8D406FE2C6L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.Q);
        long cfr_ignoredFixall = 0x6CB70A7DD1C97920L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.S);
        long cfr_ignored_2 = 0x6CB70A7DD1C97920L ^ l10;
        n10 = n10 * 31 + this.Z.hashCode();
        long cfr_ignored_3 = 0x6CB70A7DD1C97920L ^ l10;
        n10 = n10 * 31 + this.n.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                CallSite callSite;
                block38: {
                    ReflectionUtil25 cj2;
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
                                                                long l10 = a ^ 0x40F500AD8A02L;
                                                                callSite = ReflectionInterop.a("A", (long)2793612992657826761L, (long)l10);
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (callSite != null) break block28;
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
                                                                if (callSite != null) break block30;
                                                                if (object instanceof ReflectionUtil25) break block31;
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
                                                cj2 = (ReflectionUtil25)object;
                                                try {
                                                    try {
                                                        bl2 = Float.compare(this.P, cj2.P);
                                                        if (callSite != null) break block32;
                                                        if (!bl2) break block33;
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
                                            bl2 = Float.compare(this.Q, cj2.Q);
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block34;
                                                if (!bl2) break block35;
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
                                    bl2 = Float.compare(this.S, cj2.S);
                                }
                                try {
                                    try {
                                        if (callSite != null) break block36;
                                        if (!bl2) break block37;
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
                            bl2 = Intrinsics.areEqual(this.Z, cj2.Z);
                        }
                        try {
                            try {
                                if (callSite != null) break block38;
                                if (bl2) break block39;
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
                    bl2 = Intrinsics.areEqual(this.n, cj2.n);
                }
                try {
                    try {
                        if (callSite != null) break block40;
                        if (bl2) break block41;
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
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            ReflectionUtil25.a = KeyCombiner.a(1460758154920457464L, 4816363420086962785L, MethodHandles.lookup().lookupClass()).a(105203416580580L);
                            ReflectionUtil25.d = new HashMap<K, V>(13);
                            var16 = ReflectionUtil25.a ^ 24250732045598L;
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
                            var25_3 = new String[9];
                            var23_4 = 0;
                            var22_5 = "\u0083\u00f9m\u0097\u00b0z\u00dd\u0005\u00b1=\u0096\u00ead\u00a4\u00e0\u008a-\u0016\u00f55S\u0095F-\u00a3\u0081\u00fd;E\u00d1\u0000\u00c5\t\u008f\u008e\u00af\u0080\u00f7;\u0095\u0010E\u00b44'X0\t-\u00f4`\u0014\u0000\u00a1\u009c2\u009c y\u009e\u0081/\u00d5SA\u0086\u00b9Z\u00df\u00de\u00f0\u0080\u00ca<S\u0016\u00d8Q\u00bcG\u00dcU\u00acK\u008fS\u00ea\u000e\u008c=\u0010Tm\u00d7{\u00bdj>\u000f\u00c2@\u0006\u00fe\u00aa{\u0096\u00f1\u0010\u0002\u0006*\u00d8\u0082\u0090\u008a\u00c3=-&\u00e6\u00a8\u00f9\u0089m \u001a\u00a9#\u00fe(\u00b9U\u00fe\u00e3\u0019\u0083o\u00c2\u00a1\u00c3(\u00a9\u00cd\u00eb_\u009e\u00fda:jK\u0000\u0088/q\u00f9v \u00e8a\u00d4?\u00deQ\u00b4\u0011\u0004\u00c9\u0012BD\u0012\u00f4\u00a1k\u00bco\u00ed\u00f0\u00e6\u00c3KQ\u00e0\u008e$E\u00b4d\u0013";
                            var24_6 = "\u0083\u00f9m\u0097\u00b0z\u00dd\u0005\u00b1=\u0096\u00ead\u00a4\u00e0\u008a-\u0016\u00f55S\u0095F-\u00a3\u0081\u00fd;E\u00d1\u0000\u00c5\t\u008f\u008e\u00af\u0080\u00f7;\u0095\u0010E\u00b44'X0\t-\u00f4`\u0014\u0000\u00a1\u009c2\u009c y\u009e\u0081/\u00d5SA\u0086\u00b9Z\u00df\u00de\u00f0\u0080\u00ca<S\u0016\u00d8Q\u00bcG\u00dcU\u00acK\u008fS\u00ea\u000e\u008c=\u0010Tm\u00d7{\u00bdj>\u000f\u00c2@\u0006\u00fe\u00aa{\u0096\u00f1\u0010\u0002\u0006*\u00d8\u0082\u0090\u008a\u00c3=-&\u00e6\u00a8\u00f9\u0089m \u001a\u00a9#\u00fe(\u00b9U\u00fe\u00e3\u0019\u0083o\u00c2\u00a1\u00c3(\u00a9\u00cd\u00eb_\u009e\u00fda:jK\u0000\u0088/q\u00f9v \u00e8a\u00d4?\u00deQ\u00b4\u0011\u0004\u00c9\u0012BD\u0012\u00f4\u00a1k\u00bco\u00ed\u00f0\u00e6\u00c3KQ\u00e0\u008e$E\u00b4d\u0013".length();
                            var21_7 = 40;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ReflectionUtil25.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00f9R\u00a0\u00b2h\u00ec\u00fay\u00c9\u000f\u00a4\u0097\b_W\u00ac \u00da\u0082[\u00e7rQA\u00f3\u00faO\u00b2\u00f0\u00cdz\u001c\u00fbNF\u0098\u008c;\u00cbj\u000b\u00e5\u0007a\u00bf\u0099R~\u000e";
                                var24_6 = "\u00f9R\u00a0\u00b2h\u00ec\u00fay\u00c9\u000f\u00a4\u0097\b_W\u00ac \u00da\u0082[\u00e7rQA\u00f3\u00faO\u00b2\u00f0\u00cdz\u001c\u00fbNF\u0098\u008c;\u00cbj\u000b\u00e5\u0007a\u00bf\u0099R~\u000e".length();
                                var21_7 = 16;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ReflectionUtil25.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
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
                    ReflectionUtil25.b = var25_3;
                    ReflectionUtil25.c = new String[9];
                    ReflectionUtil25.g = new HashMap<K, V>(13);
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
                    var11_12 = new long[5];
                    var8_13 = 0;
                    var9_14 = "\u0012\u00d1dX\u00ed\u009bK9\u00e2M$\u0002]\u000fd\u00fb,\u00038g\u00c4\u00b5\u0010\u0011";
                    var10_15 = "\u0012\u00d1dX\u00ed\u009bK9\u00e2M$\u0002]\u000fd\u00fb,\u00038g\u00c4\u00b5\u0010\u0011".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl78:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u000eA\u008e\u0004Z\u0019\u00fd\u00a7X\u0099\u00f1\u00d8T\u00c5x\u00ca";
                        var10_15 = "\u000eA\u008e\u0004Z\u0019\u00fd\u00a7X\u0099\u00f1\u00d8T\u00c5x\u00ca".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl91:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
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
            ReflectionUtil25.e = var11_12;
            ReflectionUtil25.f = new Integer[5];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl118:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 4566954410465752267L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ReflectionUtil25.h = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x726;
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
                throw new RuntimeException("su/catlean/ReflectionUtil25", exception);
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
            ReflectionUtil25.c[n11] = ReflectionUtil25.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil25.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil25" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3B69;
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
                throw new RuntimeException("su/catlean/ReflectionUtil25", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil25.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil25.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil25" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil25.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil25.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

