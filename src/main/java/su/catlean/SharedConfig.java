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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil07;
import su.catlean.ReflectionUtil82;
import su.catlean.KeyCombiner;
import su.catlean.ConfigManager;
import su.catlean.ReflectionInterop;

@Serializable
public final class SharedConfig {
    @NotNull
    public static final JsonUtil07 w;
    @NotNull
    private String X;
    @NotNull
    private String r;
    @NotNull
    private String F;
    @NotNull
    private String H;
    private boolean R;
    private static int[] B;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public SharedConfig(@NotNull String modulesConfig, short a10, int a11, @NotNull String widgetsConfig, @NotNull String inventoriesConfig, short a12, @NotNull String themeConfig, boolean rpcAsked) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(modulesConfig, (String)((Object)SharedConfig.a("n", (int)13816, (long)(0x7D74C47D3F17F8D4L ^ l10))));
        Intrinsics.checkNotNullParameter(widgetsConfig, (String)((Object)SharedConfig.a("n", (int)17780, (long)(0x616023CC9EBD0847L ^ l10))));
        Intrinsics.checkNotNullParameter(inventoriesConfig, (String)((Object)SharedConfig.a("n", (int)25481, (long)(0x51F72F21372FAEBBL ^ l10))));
        Intrinsics.checkNotNullParameter(themeConfig, (String)((Object)SharedConfig.a("n", (int)31575, (long)(0x5F59762F8BC6B661L ^ l10))));
        this.X = modulesConfig;
        this.r = widgetsConfig;
        this.F = inventoriesConfig;
        this.H = themeConfig;
        this.R = rpcAsked;
    }

    public SharedConfig(String object, long l10, String object2, String object3, String string, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x223270BD94E4L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 32);
        int n13 = (int)(l11 << 48 >>> 48);
        if ((n10 & 1) != 0) {
            object = SharedConfig.a("n", (int)21112, (long)(0x413869BF268320EEL ^ l10));
        }
        if ((n10 & WatermarkWidget) != 0) {
            object2 = SharedConfig.a("n", (int)19234, (long)(0x7D823EC079CDB9BDL ^ l10));
        }
        if ((n10 & 4) != 0) {
            object3 = SharedConfig.a("n", (int)19234, (long)(0x7D823EC079CDB9BDL ^ l10));
        }
        if ((n10 & SharedConfig.b("f", (int)22899, (long)(0x3BAA62A59EB97DA2L ^ l10))) != 0) {
            string = ReflectionUtil82.p().F();
        }
        if ((n10 & SharedConfig.b("f", (int)16701, (long)(0x26058F003FABE5EDL ^ l10))) != 0) {
            bl2 = false;
        }
        this((String)object, (short)n11, n12, (String)object2, (String)object3, (short)n13, string, bl2);
    }

    @NotNull
    public final String E() {
        return this.X;
    }

    public final void R(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SharedConfig.a("n", (int)32390, (long)(0x32A79294F0FCB307L ^ a10))));
        this.X = string;
    }

    @NotNull
    public final String A() {
        return this.r;
    }

    public final void f(@NotNull String string, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SharedConfig.a("n", (int)22547, (long)(0x23C33C3B3C4CD264L ^ a10))));
        this.r = string;
    }

    @NotNull
    public final String x() {
        return this.F;
    }

    public final void B(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SharedConfig.a("n", (int)22547, (long)(0x23C3772ACB3D7EAEL ^ a10))));
        this.F = string;
    }

    @NotNull
    public final String U() {
        return this.H;
    }

    public final void n(@NotNull String string, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SharedConfig.a("n", (int)22547, (long)(0x23C34760A02B3FE6L ^ a10))));
        this.H = string;
    }

    public final boolean k() {
        return this.R;
    }

    public final void i(boolean bl2) {
        this.R = bl2;
    }

    @NotNull
    public final String Y() {
        return this.X;
    }

    @NotNull
    public final String o() {
        return this.r;
    }

    @NotNull
    public final String c() {
        return this.F;
    }

    @NotNull
    public final String W() {
        return this.H;
    }

    public final boolean Q() {
        return this.R;
    }

    @NotNull
    public final SharedConfig v(@NotNull String modulesConfig, @NotNull String widgetsConfig, long a10, @NotNull String inventoriesConfig, @NotNull String themeConfig, boolean rpcAsked) {
        long l10 = (a10 = a ^ a10) ^ 0x70C981418EFFL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(modulesConfig, (String)((Object)SharedConfig.a("n", (int)24157, (long)(0x38A1A7482109B6D4L ^ a10))));
        Intrinsics.checkNotNullParameter(widgetsConfig, (String)((Object)SharedConfig.a("n", (int)31686, (long)(0x2533DBA8884C1343L ^ a10))));
        Intrinsics.checkNotNullParameter(inventoriesConfig, (String)((Object)SharedConfig.a("n", (int)14533, (long)(0x7BA911A18D86D043L ^ a10))));
        Intrinsics.checkNotNullParameter(themeConfig, (String)((Object)SharedConfig.a("n", (int)26678, (long)(0x7B9D2E1DCC9900BEL ^ a10))));
        return new SharedConfig(modulesConfig, (short)n10, n11, widgetsConfig, inventoriesConfig, (short)n12, themeConfig, rpcAsked);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static SharedConfig l(SharedConfig var0, String var1Fixall, String var2_2, String var3_3, String var4_4, long var5_5, boolean var7_6, int var8_7, Object var9_8) {
        block24: {
            block23: {
                block21: {
                    block22: {
                        block19: {
                            block20: {
                                block17: {
                                    block18: {
                                        block15: {
                                            block16: {
                                                var10_9 = (var5_5 = SharedConfig.a ^ var5_5) ^ 106725201844146L;
                                                var12_10 = ReflectionInterop.a("A", (long)-3724203129000521638L, (long)var5_5);
                                                try {
                                                    EnumHolder135 = var8_7 & 1;
                                                    if (var12_10 != false) break block15;
                                                    if (EnumHolder135 == 0) break block16;
                                                }
                                                catch (NumberFormatException Proxy) {
                                                    throw new NumberFormatException();
                                                }
                                                var1Fixall = var0.X;
                                            }
                                            EnumHolder135 = var8_7 & WatermarkWidget;
                                        }
                                        try {
                                            ShaderManager = var12_10;
                                            if (var5_5 >= 0L) {
                                                if (ShaderManager != false) break block17;
                                                if (EnumHolder135 == 0) break block18;
                                            }
                                            ** GOTO lbl34
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        var2_2 = var0.r;
                                    }
                                    EnumHolder135 = var8_7 & 4;
                                }
                                try {
                                    ShaderManager = var12_10;
lbl34:
                                    // WatermarkWidget sources

                                    if (var5_5 >= 0L) {
                                        if (ShaderManager != false) break block19;
                                        if (EnumHolder135 == 0) break block20;
                                    }
                                    ** GOTO lbl49
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var3_3 = var0.F;
                            }
                            EnumHolder135 = var8_7 & SharedConfig.b("f", (int)29493, (long)(5569860617522573580L ^ var5_5));
                        }
                        try {
                            ShaderManager = var12_10;
lbl49:
                            // WatermarkWidget sources

                            if (var5_5 > 0L) {
                                if (ShaderManager != false) break block21;
                                if (EnumHolder135 == 0) break block22;
                            }
                            ** GOTO lbl65
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var4_4 = var0.H;
                    }
                    EnumHolder135 = var8_7 & SharedConfig.b("f", (int)10240, (long)(7465267493138573885L ^ var5_5));
                }
                try {
                    try {
                        ShaderManager = var12_10;
lbl65:
                        // WatermarkWidget sources

                        if (ShaderManager != false) break block23;
                        if (EnumHolder135 == 0) break block24;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.R;
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
            }
            var7_6 = EnumHolder135;
        }
        return var0.v(var1Fixall, var2_2, var10_9, var3_3, var4_4, var7_6);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x5D68FAD79688L;
        boolean bl2 = this.R;
        String string = this.H;
        String string2 = this.F;
        String string3 = this.r;
        String string4 = this.X;
        long cfr_ignored_0 = 0x34375C07FA828A56L ^ l10;
        long cfr_ignoredFixall = 0xE8B293D080B4011L ^ l10;
        long cfr_ignored_2 = 0x65B98C92807E3771L ^ l10;
        long cfr_ignored_3 = 0x4CB8BAD6F9C47ACEL ^ l10;
        long cfr_ignored_4 = 0x52B4D9572F293E1BL ^ l10;
        return "SharedConfig(modulesConfig=" + string4 + ", widgetsConfig=" + string3 + ", inventoriesConfig=" + string2 + ", themeConfig=" + string + ", rpcAsked=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x34147853CB72L;
        int n10 = this.X.hashCode();
        long cfr_ignored_0 = 0x42944DCC107F17D0L ^ l10;
        n10 = n10 * 31 + this.r.hashCode();
        long cfr_ignoredFixall = 0x67FB1F6893408E46L ^ l10;
        n10 = n10 * 31 + this.F.hashCode();
        long cfr_ignored_2 = 0x67FB1F6893408E46L ^ l10;
        n10 = n10 * 31 + this.H.hashCode();
        long cfr_ignored_3 = 0x67FB1F6893408E46L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.R);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block40: {
            block41: {
                SharedConfig zw2;
                int n10;
                block38: {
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
                                                                long l10 = a ^ 0x78683BAF60B5L;
                                                                n10 = 109;
                                                                try {
                                                                    try {
                                                                        object = this;
                                                                        if (n10 == 0) break block28;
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
                                                                if (n10 == 0) break block30;
                                                                if (object instanceof SharedConfig) break block31;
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
                                                zw2 = (SharedConfig)object;
                                                try {
                                                    try {
                                                        bl2 = Intrinsics.areEqual(this.X, zw2.X);
                                                        if (n10 == 0) break block32;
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
                                            bl2 = Intrinsics.areEqual(this.r, zw2.r);
                                        }
                                        try {
                                            try {
                                                if (n10 == 0) break block34;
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
                                    bl2 = Intrinsics.areEqual(this.F, zw2.F);
                                }
                                try {
                                    try {
                                        if (n10 == 0) break block36;
                                        if (bl2) break block37;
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
                            bl2 = Intrinsics.areEqual(this.H, zw2.H);
                        }
                        try {
                            try {
                                if (n10 == 0) break block38;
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
                    bl2 = this.R;
                }
                try {
                    try {
                        if (n10 == 0) break block40;
                        if (bl2 == zw2.R) break block41;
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
    @JvmStatic
    public static final void A(SharedConfig self, CompositeEncoder output, long a, SerialDescriptor serialDesc) {
        block71: {
            block72: {
                block69: {
                    block70: {
                        block67: {
                            block68: {
                                block65: {
                                    block66: {
                                        block63: {
                                            block64: {
                                                block61: {
                                                    block62: {
                                                        block59: {
                                                            block60: {
                                                                block57: {
                                                                    block58: {
                                                                        block55: {
                                                                            block56: {
                                                                                block53: {
                                                                                    block54: {
                                                                                        a = SharedConfig.a ^ a;
                                                                                        var5_4 = ReflectionInterop.a("A", (long)-6143293246955814038L, (long)a);
                                                                                        try {
                                                                                            try {
                                                                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 0);
                                                                                                if (var5_4 == false) break block53;
                                                                                                if (!EnumHolder135) break block54;
                                                                                            }
                                                                                            catch (NumberFormatException Proxy) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            EnumHolder135 = true;
                                                                                            break block55;
                                                                                        }
                                                                                        catch (NumberFormatException ShaderManager) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    EnumHolder135 = Intrinsics.areEqual(self.X, SharedConfig.a("n", (int)19234, (long)(9043902744442730773L ^ a)));
                                                                                }
                                                                                try {
                                                                                    if (var5_4 == false) break block55;
                                                                                    if (EnumHolder135) break block56;
                                                                                }
                                                                                catch (NumberFormatException Internal36) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                EnumHolder135 = true;
                                                                                break block55;
                                                                            }
                                                                            EnumHolder135 = false;
                                                                        }
                                                                        try {
                                                                            if (a > 0L) {
                                                                                if (EnumHolder135) {
                                                                                    output.encodeStringElement(serialDesc, 0, self.X);
                                                                                }
                                                                            }
                                                                            ** GOTO lbl48
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        try {
                                                                            try {
                                                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 1);
lbl48:
                                                                                // WatermarkWidget sources

                                                                                EnumHolder136 = var5_4;
                                                                                if (a >= 0L) {
                                                                                    if (EnumHolder136 == false) break block57;
                                                                                    if (!EnumHolder135) break block58;
                                                                                }
                                                                                ** GOTO lbl69
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            EnumHolder135 = true;
                                                                            break block59;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    EnumHolder135 = Intrinsics.areEqual(self.r, SharedConfig.a("n", (int)19234, (long)(9043902744442730773L ^ a)));
                                                                }
                                                                try {
                                                                    EnumHolder136 = var5_4;
lbl69:
                                                                    // WatermarkWidget sources

                                                                    if (EnumHolder136 == false) break block59;
                                                                    if (EnumHolder135) break block60;
                                                                }
                                                                catch (NumberFormatException RenderUtil08) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder135 = true;
                                                                break block59;
                                                            }
                                                            EnumHolder135 = false;
                                                        }
                                                        try {
                                                            if (a >= 0L) {
                                                                if (EnumHolder135) {
                                                                    output.encodeStringElement(serialDesc, 1, self.r);
                                                                }
                                                            }
                                                            ** GOTO lbl94
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        try {
                                                            try {
                                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, WatermarkWidget);
lbl94:
                                                                // WatermarkWidget sources

                                                                v10 = var5_4;
                                                                if (a >= 0L) {
                                                                    if (v10 == false) break block61;
                                                                    if (!EnumHolder135) break block62;
                                                                }
                                                                ** GOTO lbl115
                                                            }
                                                            catch (NumberFormatException v11) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder135 = true;
                                                            break block63;
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    EnumHolder135 = Intrinsics.areEqual(self.F, SharedConfig.a("n", (int)19234, (long)(9043902744442730773L ^ a)));
                                                }
                                                try {
                                                    v10 = var5_4;
lbl115:
                                                    // WatermarkWidget sources

                                                    if (v10 == false) break block63;
                                                    if (EnumHolder135) break block64;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder135 = true;
                                                break block63;
                                            }
                                            EnumHolder135 = false;
                                        }
                                        try {
                                            if (a > 0L) {
                                                if (EnumHolder135) {
                                                    output.encodeStringElement(serialDesc, WatermarkWidget, self.F);
                                                }
                                            }
                                            ** GOTO lbl140
                                        }
                                        catch (NumberFormatException v14) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            try {
                                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 3);
lbl140:
                                                // WatermarkWidget sources

                                                v15 = var5_4;
                                                if (a >= 0L) {
                                                    if (v15 == false) break block65;
                                                    if (!EnumHolder135) break block66;
                                                }
                                                ** GOTO lbl161
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = true;
                                            break block67;
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = Intrinsics.areEqual(self.H, ReflectionUtil82.p().F());
                                }
                                try {
                                    v15 = var5_4;
lbl161:
                                    // WatermarkWidget sources

                                    if (v15 == false) break block67;
                                    if (EnumHolder135) break block68;
                                }
                                catch (NumberFormatException v18) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = true;
                                break block67;
                            }
                            EnumHolder135 = false;
                        }
                        try {
                            if (a > 0L) {
                                if (EnumHolder135) {
                                    output.encodeStringElement(serialDesc, 3, self.H);
                                }
                            }
                            ** GOTO lbl186
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                        try {
                            try {
                                EnumHolder135 = output.shouldEncodeElementDefault(serialDesc, 4);
lbl186:
                                // WatermarkWidget sources

                                v20 = var5_4;
                                if (a > 0L) {
                                    if (v20 == false) break block69;
                                    if (!EnumHolder135) break block70;
                                }
                                ** GOTO lbl208
                            }
                            catch (NumberFormatException v21) {
                                throw new NumberFormatException();
                            }
                            EnumHolder135 = true;
                            break block71;
                        }
                        catch (NumberFormatException v22) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = self.R;
                }
                try {
                    v20 = var5_4;
lbl208:
                    // WatermarkWidget sources

                    if (v20 == false) break block71;
                    if (!EnumHolder135) break block72;
                }
                catch (NumberFormatException v23) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = true;
                break block71;
            }
            EnumHolder135 = false;
        }
        try {
            if (EnumHolder135) {
                output.encodeBooleanElement(serialDesc, 4, self.R);
            }
        }
        catch (NumberFormatException v24) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public SharedConfig(int seen0, String modulesConfig, String widgetsConfig, String inventoriesConfig, String themeConfig, boolean rpcAsked, SerializationConstructorMarker serializationConstructorMarker, long a) {
        block34: {
            block32: {
                block30: {
                    block28: {
                        block27: {
                            block36: {
                                a = SharedConfig.a ^ a;
                                var10_9 = ReflectionInterop.a("A", (long)-5461294173811578817L, (long)a);
                                if ((0 & seen0) != 0) {
                                    PluginExceptionsKt.throwMissingFieldException(seen0, 0, su.catlean.ConfigManager.q.getDescriptor());
                                }
                                super();
                                EnumHolder135 /* !! */  = var10_9;
                                if (a < 0L) ** GOTO lbl21
                                if (EnumHolder135 /* !! */  != false) break block36;
                                try {
                                    if ((seen0 & 1) == 0) {
                                        this.X = SharedConfig.a("n", (int)19234, (long)(9043841993448187699L ^ a));
                                    }
                                    ** GOTO lbl24
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                EnumHolder135 /* !! */  = var10_9;
lbl21:
                                // WatermarkWidget sources

                                if (a > 0L) {
                                    if (EnumHolder135 /* !! */  == false) break block27;
                                }
                                ** GOTO lbl35
lbl24:
                                // WatermarkWidget sources

                                this.X = modulesConfig;
                            }
                            catch (NumberFormatException ShaderManager) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            block29: {
                                try {
                                    if (a < 0L) break block28;
                                    EnumHolder135 /* !! */  = (CallSite)(seen0 & WatermarkWidget);
lbl35:
                                    // WatermarkWidget sources

                                    if (EnumHolder135 /* !! */  != false) break block29;
                                    this.r = SharedConfig.a("n", (int)19234, (long)(9043841993448187699L ^ a));
                                    Internal36 /* !! */  = var10_9;
                                    if (a > 0L) {
                                        if (Internal36 /* !! */  == false) break block28;
                                    }
                                    ** GOTO lbl58
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                            }
                            this.r = widgetsConfig;
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        block31: {
                            try {
                                if (a < 0L) break block30;
                                Internal36 /* !! */  = (CallSite)(seen0 & 4);
lbl58:
                                // WatermarkWidget sources

                                if (Internal36 /* !! */  != false) break block31;
                                this.F = SharedConfig.a("n", (int)19234, (long)(9043841993448187699L ^ a));
                                EnumHolder137 /* !! */  = var10_9;
                                if (a > 0L) {
                                    if (EnumHolder137 /* !! */  == false) break block30;
                                }
                                ** GOTO lbl81
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                        }
                        this.F = inventoriesConfig;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block33: {
                        try {
                            if (a <= 0L) break block32;
                            EnumHolder137 /* !! */  = (CallSite)(seen0 & SharedConfig.b("f", (int)29493, (long)(5569953998491126121L ^ a)));
lbl81:
                            // WatermarkWidget sources

                            if (EnumHolder137 /* !! */  != false) break block33;
                            this.H = ReflectionUtil82.p().F();
                            ItemUtil10 /* !! */  = var10_9;
                            if (a >= 0L) {
                                if (ItemUtil10 /* !! */  == false) break block32;
                            }
                            ** GOTO lbl104
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                    }
                    this.H = themeConfig;
                }
                catch (NumberFormatException v11) {
                    throw new NumberFormatException();
                }
            }
            try {
                block35: {
                    try {
                        if (a <= 0L) break block34;
                        ItemUtil10 /* !! */  = (CallSite)(seen0 & SharedConfig.b("f", (int)10240, (long)(7465165143320679000L ^ a)));
lbl104:
                        // WatermarkWidget sources

                        if (ItemUtil10 /* !! */  != false) break block35;
                        this.R = false;
                        if (var10_9 == false) break block34;
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                }
                this.R = rpcAsked;
            }
            catch (NumberFormatException v13) {
                throw new NumberFormatException();
            }
        }
    }

    public SharedConfig(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x269D4E67190DL;
        this(null, l11, null, null, null, false, (int)SharedConfig.b("f", (int)8662, (long)(0x67FB25959A20374EL ^ l10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SharedConfig.a = KeyCombiner.a(1664945476194771494L, 8132128329832576760L, MethodHandles.lookup().lookupClass()).a(149191085522719L);
                        var20 = SharedConfig.a ^ 18189154677324L;
                        SharedConfig.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)6406787909633923385L, (long)var20);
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
                        var18_3 = new String[17];
                        var16_4 = 0;
                        var15_5 = "\u00e4\u0095\u009c\u00e7\u00b9{\u00cah\u0004\u0015\u00eb\u0085~\u00eanR(\u00db\u00d4\u0080\u008a\u001a\u00c0!\u0019k\u008d?\u00c6\u009a{B!\u000bP\u009c\u00e17\u009f\u00ce\u0080\u00da7\u0019\"\u00de>\u00bbF~\u0000\u0083\u008c^:z\u0007\u0010B\u00b5\u00e53\u00a1\u00a0\u00061\u00a5%\u00b7T@\u00f6\u00eb\u00f4 \u00e7\u00f7\u00d75\AutoArmor\ToolSaver:;\\\u001ae`\u0010\u00a3\u00c7\u00c1q\u00ea\u0084EX\u00f9\u008eB\u008c\u00bd\u00e3b7\u00eb\u0018S\u00db\u0007\u001c\u0091I\u008a\u00b6Y+\u00a8\u00f0\u0092\u00d0\u0088\u0081v\u00fc\u00e30\u00e4\u00fbF\u00c9\u0010\u00c1@=\u00bep\u0092\u001e\u00c4(\u00eb\u0092\u0087\u0085&\u00ca\u00140l\u001c\u0089\u00c0\u0095\u00b8$m\u0017 4\u00ab\u008f\u00bfEmK\u00b9\u00f4\u00d4\u008f\u00b4\u001a\u00a1D\u00b2\u0085y\u00a4\u00dd\u00ca\u0016\u0013\u00dc\u0016\u00c1\u00ee^\u00d8&\u001c}S\u001f\u00e1uP`(\u001ap\u0092\u00c9\u0002\u0001?&\u009d\u00ae\u0000G\u00d5G\u00dc\u00fb\u0013M\u0011\u00b6\u0018\u009a`\u00b0\u0099\u00d9\u00ca\u00ef\u00d6\u0094\u00b9\u0082\u000e\u00d7\u00f6FFm\u00ffJ\u0018\u00c4\u00da\u0000\u008cZ\u00e45\u00b4.)V\u00f3G\u00d8\u0000^a?\u00f4\u00a3r\u00a7\u00a0\u008e\u00183#\r8go\u00b4\u0012\u00cd\u00b2\u00f8G\u0014\u00d4T\u0011]\u00fb\u00a7\u00e9\u00b8S\u0093\u009c \u00d8\u00a0\u0019\u00f3\u0019}9\u001b\u0018\u00fe\u0017\u00d1\u00f1\u00b6\u009b'\u00b2B\u0085\u0010\u0081\u00d2a@\u00c7\u00d4\u0017DxR(\n \u00e4e\u0095\u009e\u0087\u00bf2E\u0095\u00c8{\u0010\u0084\t\u00d9\u001eC\u00ea`S\u0091\u00aa\u0086)\u00d0v\u00d6:\u00a8Z\u00f3@\u0010U=\u001a\u0011\u0013\u00e4[\u00e0\u00c7\u00cd!8{\u0006\u0081q(\u00cb\u008at\u00ac\u00c5>\u001c,\u0017\u00e7?e\u0096\u00fa\u0012/\u00fe\u00d3\u00c2\u00aa[\u00a7\u0084W\u009a\u00ba\u0016\u00c18\u008f\u00c9\u00cf\u00e4\u001e\u008d\u00fbNg\u00ec](\u0092B\u00fa\u00b0\u00d5*Y\u0006\u00f8{<y[ WatermarkWidget\u00072]\u00b8\u00c5b\u00bd\u008e\u00c237U\u00a5e\u001d\u001a'\u00bddu\u00fbq\u00ea\u0090A";
                        var17_6 = "\u00e4\u0095\u009c\u00e7\u00b9{\u00cah\u0004\u0015\u00eb\u0085~\u00eanR(\u00db\u00d4\u0080\u008a\u001a\u00c0!\u0019k\u008d?\u00c6\u009a{B!\u000bP\u009c\u00e17\u009f\u00ce\u0080\u00da7\u0019\"\u00de>\u00bbF~\u0000\u0083\u008c^:z\u0007\u0010B\u00b5\u00e53\u00a1\u00a0\u00061\u00a5%\u00b7T@\u00f6\u00eb\u00f4 \u00e7\u00f7\u00d75\AutoArmor\ToolSaver:;\\\u001ae`\u0010\u00a3\u00c7\u00c1q\u00ea\u0084EX\u00f9\u008eB\u008c\u00bd\u00e3b7\u00eb\u0018S\u00db\u0007\u001c\u0091I\u008a\u00b6Y+\u00a8\u00f0\u0092\u00d0\u0088\u0081v\u00fc\u00e30\u00e4\u00fbF\u00c9\u0010\u00c1@=\u00bep\u0092\u001e\u00c4(\u00eb\u0092\u0087\u0085&\u00ca\u00140l\u001c\u0089\u00c0\u0095\u00b8$m\u0017 4\u00ab\u008f\u00bfEmK\u00b9\u00f4\u00d4\u008f\u00b4\u001a\u00a1D\u00b2\u0085y\u00a4\u00dd\u00ca\u0016\u0013\u00dc\u0016\u00c1\u00ee^\u00d8&\u001c}S\u001f\u00e1uP`(\u001ap\u0092\u00c9\u0002\u0001?&\u009d\u00ae\u0000G\u00d5G\u00dc\u00fb\u0013M\u0011\u00b6\u0018\u009a`\u00b0\u0099\u00d9\u00ca\u00ef\u00d6\u0094\u00b9\u0082\u000e\u00d7\u00f6FFm\u00ffJ\u0018\u00c4\u00da\u0000\u008cZ\u00e45\u00b4.)V\u00f3G\u00d8\u0000^a?\u00f4\u00a3r\u00a7\u00a0\u008e\u00183#\r8go\u00b4\u0012\u00cd\u00b2\u00f8G\u0014\u00d4T\u0011]\u00fb\u00a7\u00e9\u00b8S\u0093\u009c \u00d8\u00a0\u0019\u00f3\u0019}9\u001b\u0018\u00fe\u0017\u00d1\u00f1\u00b6\u009b'\u00b2B\u0085\u0010\u0081\u00d2a@\u00c7\u00d4\u0017DxR(\n \u00e4e\u0095\u009e\u0087\u00bf2E\u0095\u00c8{\u0010\u0084\t\u00d9\u001eC\u00ea`S\u0091\u00aa\u0086)\u00d0v\u00d6:\u00a8Z\u00f3@\u0010U=\u001a\u0011\u0013\u00e4[\u00e0\u00c7\u00cd!8{\u0006\u0081q(\u00cb\u008at\u00ac\u00c5>\u001c,\u0017\u00e7?e\u0096\u00fa\u0012/\u00fe\u00d3\u00c2\u00aa[\u00a7\u0084W\u009a\u00ba\u0016\u00c18\u008f\u00c9\u00cf\u00e4\u001e\u008d\u00fbNg\u00ec](\u0092B\u00fa\u00b0\u00d5*Y\u0006\u00f8{<y[ WatermarkWidget\u00072]\u00b8\u00c5b\u00bd\u008e\u00c237U\u00a5e\u001d\u001a'\u00bddu\u00fbq\u00ea\u0090A".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = SharedConfig.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d1G\u007f:\u00a8h\u0003\u0098\u00e1\u00a4NI\u00f5\u00e4,oOUD\u009bh\u00d6/\u00dd\u00a33\f\u0088\u0014\u00fb\u00a4\\ \u00d3\u0083x\u00f5\u00dc\u00b5\u0011\u00few+\u008c\u00dfrN\u00f4\u00b3w\u0006x#\u00aa~\u00f5\u00aeQ\u00b4\u009c\u00d7\u00ec\u00a3\u00e8\u00f9";
                            var17_6 = "\u00d1G\u007f:\u00a8h\u0003\u0098\u00e1\u00a4NI\u00f5\u00e4,oOUD\u009bh\u00d6/\u00dd\u00a33\f\u0088\u0014\u00fb\u00a4\\ \u00d3\u0083x\u00f5\u00dc\u00b5\u0011\u00few+\u008c\u00dfrN\u00f4\u00b3w\u0006x#\u00aa~\u00f5\u00aeQ\u00b4\u009c\u00d7\u00ec\u00a3\u00e8\u00f9".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = SharedConfig.a(var19_9).intern();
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
                SharedConfig.b = var18_3;
                SharedConfig.c = new String[17];
                SharedConfig.g = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "\u00e3\u00bd\u0087k\u00a4\f\u00b8\u0098E\u009d_\u007fW%\u00f9\u008b\u00d2iG'R9W\u00f3\u00ae\u007f \u00a2\u00b2\u00eb\u0081;";
                var5_15 = "\u00e3\u00bd\u0087k\u00a4\f\u00b8\u0098E\u009d_\u007fW%\u00f9\u008b\u00d2iG'R9W\u00f3\u00ae\u007f \u00a2\u00b2\u00eb\u0081;".length();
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
                    var4_14 = "\u0000N4\u00f0\u0018\u009av\u00b5\u009d\u0087\u00ff[\u00f1\u00ba\u00a3m";
                    var5_15 = "\u0000N4\u00f0\u0018\u009av\u00b5\u009d\u0087\u00ff[\u00f1\u00ba\u00a3m".length();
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
        SharedConfig.e = var6_12;
        SharedConfig.f = new Integer[6];
        SharedConfig.w = new JsonUtil07(null);
    }

    public static void b(int[] nArray) {
        B = nArray;
    }

    public static int[] i() {
        return B;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x19ED;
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
                throw new RuntimeException("su/catlean/SharedConfig", exception);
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
            SharedConfig.c[n11] = SharedConfig.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SharedConfig.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SharedConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4FA5;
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
                throw new RuntimeException("su/catlean/SharedConfig", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SharedConfig.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SharedConfig.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SharedConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SharedConfig.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SharedConfig.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

