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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.Bind;
import su.catlean.JsonUtil37;
import su.catlean.SettingMacroSerializer;
import su.catlean.ReflectionInterop;
import su.catlean.Internal34;
import su.catlean.JsonUtil53;

@Serializable
public final class SettingMacro
implements Internal34 {
    @NotNull
    public static final JsonUtil37 A;
    @NotNull
    private String a;
    @NotNull
    private Bind f;
    private boolean T;
    @NotNull
    private String R;
    @NotNull
    private String K;
    @NotNull
    private String P;
    @NotNull
    private String z;
    private boolean S;
    private static String[] j;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public SettingMacro(@NotNull String id2, @NotNull Bind bind, boolean enabled, @NotNull String module, @NotNull String setting, @NotNull String pressValue, @NotNull String releaseValue, long a10, boolean hold) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingMacro.a("i", (int)11158, (long)(0x716018683F64D507L ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)-5364225958872043852L, (long)a10);
        Intrinsics.checkNotNullParameter(bind, (String)((Object)SettingMacro.a("i", (int)29980, (long)(0x32F569BBFBC70B96L ^ a10))));
        CallSite callSite2 = callSite;
        Intrinsics.checkNotNullParameter(module, (String)((Object)SettingMacro.a("i", (int)29866, (long)(0x4A20A22E9ACA8A25L ^ a10))));
        Intrinsics.checkNotNullParameter(setting, (String)((Object)SettingMacro.a("i", (int)4716, (long)(0x288A60EC02EBECFAL ^ a10))));
        Intrinsics.checkNotNullParameter(pressValue, (String)((Object)SettingMacro.a("i", (int)8123, (long)(0x40976C6493D4E125L ^ a10))));
        Intrinsics.checkNotNullParameter(releaseValue, (String)((Object)SettingMacro.a("i", (int)20806, (long)(0x79A0A535F3552FDFL ^ a10))));
        this.a = id2;
        this.f = bind;
        this.T = enabled;
        this.R = module;
        this.K = setting;
        this.P = pressValue;
        this.z = releaseValue;
        this.S = hold;
        if (ReflectionInterop.a("A", (long)-5333130734877233002L, (long)a10) == null) {
            Object object;
            try {
                object = callSite2;
                if (a10 > 0L) {
                    object = object != false ? (Object)false : (Object)true;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            ReflectionInterop.a("A", (boolean)object, (long)-5365819665341286287L, (long)a10);
        }
    }

    @Override
    @NotNull
    public String L() {
        return this.a;
    }

    @Override
    public void T(@NotNull String string, long a10) {
        Intrinsics.checkNotNullParameter(string, (String)((Object)SettingMacro.a("i", (int)894, (long)(0x50A1F68D362DE65AL ^ a10))));
        this.a = string;
    }

    @Override
    @NotNull
    public Bind f() {
        return this.f;
    }

    @Override
    public void d(long a10, @NotNull Bind n_2) {
        Intrinsics.checkNotNullParameter(n_2, (String)((Object)SettingMacro.a("i", (int)5998, (long)(0x32EB445E73F97763L ^ a10))));
        this.f = n_2;
    }

    @Override
    public boolean X() {
        return this.T;
    }

    @Override
    public void l(boolean bl2) {
        this.T = bl2;
    }

    @NotNull
    public final String m() {
        return this.R;
    }

    public final void r(int a10, char a11, int a12, @NotNull String string) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SettingMacro.a("i", (int)5998, (long)(0x32EB4130E5321BCBL ^ l10))));
        this.R = string;
    }

    @NotNull
    public final String B() {
        return this.K;
    }

    public final void U(long a10, @NotNull String string) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SettingMacro.a("i", (int)5998, (long)(0x32EB112BE2355544L ^ a10))));
        this.K = string;
    }

    @NotNull
    public final String h() {
        return this.P;
    }

    public final void v(char a10, @NotNull String string, int a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SettingMacro.a("i", (int)5998, (long)(0x32EB7063469020DBL ^ l10))));
        this.P = string;
    }

    @NotNull
    public final String a() {
        return this.z;
    }

    public final void b(long a10, @NotNull String string) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)SettingMacro.a("i", (int)5998, (long)(0x32EB6150C82E3F34L ^ a10))));
        this.z = string;
    }

    public final boolean j() {
        return this.S;
    }

    public final void L(boolean bl2) {
        this.S = bl2;
    }

    @NotNull
    public final String z() {
        return this.a;
    }

    @NotNull
    public final Bind C() {
        return this.f;
    }

    public final boolean b() {
        return this.T;
    }

    @NotNull
    public final String J() {
        return this.R;
    }

    @NotNull
    public final String T() {
        return this.K;
    }

    @NotNull
    public final String H() {
        return this.P;
    }

    @NotNull
    public final String Y() {
        return this.z;
    }

    public final boolean i() {
        return this.S;
    }

    @NotNull
    public final SettingMacro v(@NotNull String id2, @NotNull Bind bind, boolean enabled, @NotNull String module, @NotNull String setting, @NotNull String pressValue, @NotNull String releaseValue, long a10, boolean hold) {
        long l10 = (a10 = b ^ a10) ^ 0x74D40B224A7BL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingMacro.a("i", (int)22856, (long)(0x39B6E9FD26916907L ^ a10))));
        Intrinsics.checkNotNullParameter(bind, (String)((Object)SettingMacro.a("i", (int)32286, (long)(0x5ED77332EF40CE5FL ^ a10))));
        Intrinsics.checkNotNullParameter(module, (String)((Object)SettingMacro.a("i", (int)8122, (long)(0x6D6DA64B6FF6AFE2L ^ a10))));
        Intrinsics.checkNotNullParameter(setting, (String)((Object)SettingMacro.a("i", (int)30227, (long)(0x5337F135B40AC648L ^ a10))));
        Intrinsics.checkNotNullParameter(pressValue, (String)((Object)SettingMacro.a("i", (int)7720, (long)(0x7874C8A639D92E6CL ^ a10))));
        Intrinsics.checkNotNullParameter(releaseValue, (String)((Object)SettingMacro.a("i", (int)32071, (long)(0x38838D402B0F4D01L ^ a10))));
        return new SettingMacro(id2, bind, enabled, module, setting, pressValue, releaseValue, l10, hold);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static SettingMacro f(SettingMacro var0, String var1Fixall, Bind var2_2, boolean var3_3, String var4_4, String var5_5, String var6_6, long var7_7, String var9_8, boolean var10_9, int var11_10, Object var12_11) {
        block39: {
            block38: {
                block36: {
                    block37: {
                        block34: {
                            block35: {
                                block32: {
                                    block33: {
                                        block30: {
                                            block31: {
                                                block28: {
                                                    block29: {
                                                        block26: {
                                                            block27: {
                                                                block24: {
                                                                    block25: {
                                                                        var13_12 = (var7_7 = SettingMacro.b ^ var7_7) ^ 102079546786330L;
                                                                        var15_13 = ReflectionInterop.a("A", (long)-148802498511837483L, (long)var7_7);
                                                                        try {
                                                                            EnumHolder135 = var11_10 & 1;
                                                                            if (var15_13 == false) break block24;
                                                                            if (EnumHolder135 == 0) break block25;
                                                                        }
                                                                        catch (NumberFormatException Proxy) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var1Fixall = var0.a;
                                                                    }
                                                                    EnumHolder135 = var11_10 & WatermarkWidget;
                                                                }
                                                                try {
                                                                    ShaderManager = var15_13;
                                                                    if (var7_7 > 0L) {
                                                                        if (ShaderManager == false) break block26;
                                                                        if (EnumHolder135 == 0) break block27;
                                                                    }
                                                                    ** GOTO lbl34
                                                                }
                                                                catch (NumberFormatException Internal36) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var2_2 = var0.f;
                                                            }
                                                            EnumHolder135 = var11_10 & 4;
                                                        }
                                                        try {
                                                            ShaderManager = var15_13;
lbl34:
                                                            // WatermarkWidget sources

                                                            if (var7_7 >= 0L) {
                                                                if (ShaderManager == false) break block28;
                                                                if (EnumHolder135 == 0) break block29;
                                                            }
                                                            ** GOTO lbl49
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var3_3 = var0.T;
                                                    }
                                                    EnumHolder135 = var11_10 & SettingMacro.b("w", (int)9975, (long)(6926717368194553809L ^ var7_7));
                                                }
                                                try {
                                                    ShaderManager = var15_13;
lbl49:
                                                    // WatermarkWidget sources

                                                    if (var7_7 >= 0L) {
                                                        if (ShaderManager == false) break block30;
                                                        if (EnumHolder135 == 0) break block31;
                                                    }
                                                    ** GOTO lbl64
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                                var4_4 = var0.R;
                                            }
                                            EnumHolder135 = var11_10 & SettingMacro.b("w", (int)839, (long)(5798590942505988708L ^ var7_7));
                                        }
                                        try {
                                            ShaderManager = var15_13;
lbl64:
                                            // WatermarkWidget sources

                                            if (var7_7 > 0L) {
                                                if (ShaderManager == false) break block32;
                                                if (EnumHolder135 == 0) break block33;
                                            }
                                            ** GOTO lbl79
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                        var5_5 = var0.K;
                                    }
                                    EnumHolder135 = var11_10 & SettingMacro.b("w", (int)8554, (long)(2659124001456640071L ^ var7_7));
                                }
                                try {
                                    ShaderManager = var15_13;
lbl79:
                                    // WatermarkWidget sources

                                    if (var7_7 >= 0L) {
                                        if (ShaderManager == false) break block34;
                                        if (EnumHolder135 == 0) break block35;
                                    }
                                    ** GOTO lbl94
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                var6_6 = var0.P;
                            }
                            EnumHolder135 = var11_10 & SettingMacro.b("w", (int)31698, (long)(5223063463683689206L ^ var7_7));
                        }
                        try {
                            ShaderManager = var15_13;
lbl94:
                            // WatermarkWidget sources

                            if (var7_7 >= 0L) {
                                if (ShaderManager == false) break block36;
                                if (EnumHolder135 == 0) break block37;
                            }
                            ** GOTO lbl110
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        var9_8 = var0.z;
                    }
                    EnumHolder135 = var11_10 & SettingMacro.b("w", (int)11088, (long)(2174760018963126911L ^ var7_7));
                }
                try {
                    try {
                        ShaderManager = var15_13;
lbl110:
                        // WatermarkWidget sources

                        if (ShaderManager == false) break block38;
                        if (EnumHolder135 == 0) break block39;
                    }
                    catch (NumberFormatException ItemUtil10) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.S;
                }
                catch (NumberFormatException v10) {
                    throw new NumberFormatException();
                }
            }
            var10_9 = EnumHolder135;
        }
        return var0.v(var1Fixall, var2_2, var3_3, var4_4, var5_5, var6_6, var9_8, var13_12, var10_9);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x45C1927423CBL;
        boolean bl2 = this.S;
        String string = this.z;
        String string2 = this.P;
        String string3 = this.K;
        String string4 = this.R;
        boolean bl3 = this.T;
        Bind n_2 = this.f;
        String string5 = this.a;
        long cfr_ignored_0 = 0x4424A05C50293B61L ^ l10;
        long cfr_ignoredFixall = 0x5B8D5F18A5F15F3DL ^ l10;
        long cfr_ignored_2 = 0x34FBFE03A485567FL ^ l10;
        long cfr_ignored_3 = 0x37B9659DE966C529L ^ l10;
        long cfr_ignored_4 = 0x5FD88624017B9294L ^ l10;
        long cfr_ignored_5 = 0x47AADC46D25CB655L ^ l10;
        long cfr_ignored_6 = 0x17E9D2082F7F3792L ^ l10;
        long cfr_ignored_7 = 0x4D662E6732752050L ^ l10;
        return "SettingMacro(id=" + string5 + ", bind=" + n_2 + ", enabled=" + bl3 + ", module=" + string4 + ", setting=" + string3 + ", pressValue=" + string2 + ", releaseValue=" + string + ", hold=" + bl2 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = b ^ 0x945858124AL;
        int n11 = this.a.hashCode();
        long cfr_ignored_0 = 0x2E177A461E8EFB2DL ^ l10;
        n11 = n11 * 31 + this.f.hashCode();
        long cfr_ignoredFixall = 0x749D25FBD2D92823L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.T);
        long cfr_ignored_2 = 0x749D25FBD2D92823L ^ l10;
        n11 = n11 * 31 + this.R.hashCode();
        boolean bl2 = true;
        long cfr_ignored_3 = 0x749D25FBD2D92823L ^ l10;
        n11 = n11 * 31 + this.K.hashCode();
        long cfr_ignored_4 = 0x749D25FBD2D92823L ^ l10;
        n11 = n11 * 31 + this.P.hashCode();
        long cfr_ignored_5 = 0x749D25FBD2D92823L ^ l10;
        n11 = n11 * 31 + this.z.hashCode();
        long cfr_ignored_6 = 0x749D25FBD2D92823L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.S);
        try {
            n10 = n11;
            if (!bl2) {
                ReflectionInterop.a("A", (Object)new int[5], (long)1715484317910619253L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block58: {
            block59: {
                SettingMacro mt2;
                boolean bl3;
                block56: {
                    block57: {
                        block54: {
                            block55: {
                                block52: {
                                    block53: {
                                        block50: {
                                            block51: {
                                                block48: {
                                                    block49: {
                                                        block46: {
                                                            block47: {
                                                                block44: {
                                                                    block45: {
                                                                        Object object;
                                                                        block42: {
                                                                            block43: {
                                                                                block40: {
                                                                                    block41: {
                                                                                        long l10 = b ^ 0x1B1AAEE95102L;
                                                                                        bl3 = true;
                                                                                        try {
                                                                                            try {
                                                                                                object = this;
                                                                                                if (!bl3) break block40;
                                                                                                if (object != other) break block41;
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
                                                                                        if (!bl3) break block42;
                                                                                        if (object instanceof SettingMacro) break block43;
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
                                                                        mt2 = (SettingMacro)object;
                                                                        try {
                                                                            try {
                                                                                bl2 = Intrinsics.areEqual(this.a, mt2.a);
                                                                                if (!bl3) break block44;
                                                                                if (bl2) break block45;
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
                                                                    bl2 = Intrinsics.areEqual(this.f, mt2.f);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!bl3) break block46;
                                                                        if (bl2) break block47;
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
                                                            bl2 = this.T;
                                                        }
                                                        try {
                                                            try {
                                                                if (!bl3) break block48;
                                                                if (bl2 == mt2.T) break block49;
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
                                                    bl2 = Intrinsics.areEqual(this.R, mt2.R);
                                                }
                                                try {
                                                    try {
                                                        if (!bl3) break block50;
                                                        if (bl2) break block51;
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
                                            bl2 = Intrinsics.areEqual(this.K, mt2.K);
                                        }
                                        try {
                                            try {
                                                if (!bl3) break block52;
                                                if (bl2) break block53;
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
                                    bl2 = Intrinsics.areEqual(this.P, mt2.P);
                                }
                                try {
                                    try {
                                        if (!bl3) break block54;
                                        if (bl2) break block55;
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
                            bl2 = Intrinsics.areEqual(this.z, mt2.z);
                        }
                        try {
                            try {
                                if (!bl3) break block56;
                                if (bl2) break block57;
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
                    bl2 = this.S;
                }
                try {
                    try {
                        if (!bl3) break block58;
                        if (bl2 == mt2.S) break block59;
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

    @JvmStatic
    public static final void G(SettingMacro self, CompositeEncoder output, long a10, SerialDescriptor serialDesc) {
        a10 = b ^ a10;
        output.encodeStringElement(serialDesc, 0, self.L());
        output.encodeSerializableElement(serialDesc, 1, JsonUtil53.v, self.f());
        output.encodeBooleanElement(serialDesc, WatermarkWidget, self.X());
        output.encodeStringElement(serialDesc, 3, self.R);
        output.encodeStringElement(serialDesc, 4, self.K);
        output.encodeStringElement(serialDesc, 5, self.P);
        output.encodeStringElement(serialDesc, (int)SettingMacro.b("w", (int)31215, (long)(0x2713F9E355113860L ^ a10)), self.z);
        output.encodeBooleanElement(serialDesc, (int)SettingMacro.b("w", (int)22216, (long)(0x7A361F501495974AL ^ a10)), self.S);
    }

    public SettingMacro(short a10, int seen0, String id2, Bind bind, boolean enabled, String module, String setting, String pressValue, String releaseValue, boolean hold, int a11, SerializationConstructorMarker serializationConstructorMarker, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        if (SettingMacro.b("w", (int)1715, (long)(0x2F7CC6082D3FB13FL ^ l10)) != (SettingMacro.b("w", (int)30052, (long)(0x5F480B122E4842EDL ^ l10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)SettingMacro.b("w", (int)30052, (long)(0x5F480B122E4842EDL ^ l10)), SettingMacroSerializer.DiscordRpcAssets.getDescriptor());
        }
        this.a = id2;
        this.f = bind;
        this.T = enabled;
        this.R = module;
        this.K = setting;
        this.P = pressValue;
        this.z = releaseValue;
        this.S = hold;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SettingMacro.b = KeyCombiner.a(7847469246748855625L, 4351701242149286730L, MethodHandles.lookup().lookupClass()).a(160050455354469L);
                        var20 = SettingMacro.b ^ 51343181457922L;
                        SettingMacro.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)-5765967049230133225L, (long)var20);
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
                        var18_3 = new String[22];
                        var16_4 = 0;
                        var15_5 = "\u00c6eh\u0012zg4:\u00c1\u0083\u0001q\u001a%\u0091*\u0010\u0012\u0019\u00db'?\u0085f\u0086\u0085\u009e\u00f2\u00d5K\u008a\u00dfw\u0018#\u0004\u0015\u0098}\u0013R\u00ae\u008b\u00c2K-\u009fa\u00eb\u00e0\u00d5\u00f0\u0081.\u0099O\u00d8\u00d8 <\f\u00d3\u00ff-\u00af\u00bb\\\u00faK\u00bc$_\u00b7\u0002\u00a3\\\u0013\u00b9\u00e7\u00b6T\u00ad\u00bc\u001fg\u009dz\u00f7X\"\u000f\u0018k\u00dfS+{\u00da\u0019\u008a\u000bZw\u00ea\u0082(\u0002\u00c8\u009bhm\u00ed\u00fd\u008aW\u00ce\u0018}\u008dJY\u00be(\u00a0\u00e4u\u0006\u00c3\u00a2\u00a7\u008e8\u0019\u00db\u00acQ\u00e1\f\u00ce\u00c3\u00ea\u0010k\u0004\u00c3W\u0084b]Gg\f->\u00b1\u00d2H)\u0010\u00c7o)L\u00c4F\r9\u0090/\u00a4\u00e0\u001c=\u00b4t\u0010\u001f\u00f3\u001cAt}\u001bffO\u0000\u00f0\u00c9\u00b6\u00d5x(\u0080o95\u001c\u009ea\u00fb\u00c7\u0083<\u0092Y}\u00f5\u0087k\u0012Vqc\u00c6\u00eczH\u008e\u00f6k\u001b\n\u009e\u00e8\u0085\u00aab\u00bea\u0091\u00d8\u00ec\u0018\u0015\u00ab\u0002\u00e8\u00ee\u00a0[\u0003\u00e9\u00fbp\u00d4\u000ev>u\u00ee\u0080\u0097\u00f4QT\u009e\u00ab\u0010\u0099\u00db\u00a9\u00ac\u008f\u00ed\u00b2\u00cf\u008c!^oF\u00d4\u00b0\u0089\u00105\u00c8'\u009fO\u00fc\n\u0099\u00b0\u00b1\u00d2?O\u008f&\u0013\u0018\u00f1\u0019\u0086R\u00a5\u00f3\u007f^%\u0005\u001di6\u009c\u00ac\u00caB_<\u00b0\u0013y\u00f0\b\u0018\u001e\u00ec\u00e1\u008cp\u0099\u00ceLx\u00c1\u00bd\u00cf\"\u00ff\u00f27\u0099\u0019u8\u00e4H\u0089\u00af\u0018\u00e2\u00efD\u00bbN\u0095\u00a4\u00a5\u0098;9\u0013\u00a3`\u009d\u00e8\u0014\u00dba\u009cY!5\u0007\u0010\u00b5x\u00d3>\u0087\b\u00fd.\u00ee)\u008dZ\u0015\u0091\u00b8t\u0010|R\u009b\u0080\u001c\u0086\u009d\u00a0\u00ee\u00fe\f\u008a\u008e\u00dai\\\u0010\u00c8\u00ea;0\u00e8u\u0080\u00b1\u00e4\u0007\u0012>\u0090\u00ed\u00ddD\u0010\u00c7b\u00a4m-\u001f\u0013\u00e0$\u00dc\u00e9\u0001\u0084\u00d7|\u00a2";
                        var17_6 = "\u00c6eh\u0012zg4:\u00c1\u0083\u0001q\u001a%\u0091*\u0010\u0012\u0019\u00db'?\u0085f\u0086\u0085\u009e\u00f2\u00d5K\u008a\u00dfw\u0018#\u0004\u0015\u0098}\u0013R\u00ae\u008b\u00c2K-\u009fa\u00eb\u00e0\u00d5\u00f0\u0081.\u0099O\u00d8\u00d8 <\f\u00d3\u00ff-\u00af\u00bb\\\u00faK\u00bc$_\u00b7\u0002\u00a3\\\u0013\u00b9\u00e7\u00b6T\u00ad\u00bc\u001fg\u009dz\u00f7X\"\u000f\u0018k\u00dfS+{\u00da\u0019\u008a\u000bZw\u00ea\u0082(\u0002\u00c8\u009bhm\u00ed\u00fd\u008aW\u00ce\u0018}\u008dJY\u00be(\u00a0\u00e4u\u0006\u00c3\u00a2\u00a7\u008e8\u0019\u00db\u00acQ\u00e1\f\u00ce\u00c3\u00ea\u0010k\u0004\u00c3W\u0084b]Gg\f->\u00b1\u00d2H)\u0010\u00c7o)L\u00c4F\r9\u0090/\u00a4\u00e0\u001c=\u00b4t\u0010\u001f\u00f3\u001cAt}\u001bffO\u0000\u00f0\u00c9\u00b6\u00d5x(\u0080o95\u001c\u009ea\u00fb\u00c7\u0083<\u0092Y}\u00f5\u0087k\u0012Vqc\u00c6\u00eczH\u008e\u00f6k\u001b\n\u009e\u00e8\u0085\u00aab\u00bea\u0091\u00d8\u00ec\u0018\u0015\u00ab\u0002\u00e8\u00ee\u00a0[\u0003\u00e9\u00fbp\u00d4\u000ev>u\u00ee\u0080\u0097\u00f4QT\u009e\u00ab\u0010\u0099\u00db\u00a9\u00ac\u008f\u00ed\u00b2\u00cf\u008c!^oF\u00d4\u00b0\u0089\u00105\u00c8'\u009fO\u00fc\n\u0099\u00b0\u00b1\u00d2?O\u008f&\u0013\u0018\u00f1\u0019\u0086R\u00a5\u00f3\u007f^%\u0005\u001di6\u009c\u00ac\u00caB_<\u00b0\u0013y\u00f0\b\u0018\u001e\u00ec\u00e1\u008cp\u0099\u00ceLx\u00c1\u00bd\u00cf\"\u00ff\u00f27\u0099\u0019u8\u00e4H\u0089\u00af\u0018\u00e2\u00efD\u00bbN\u0095\u00a4\u00a5\u0098;9\u0013\u00a3`\u009d\u00e8\u0014\u00dba\u009cY!5\u0007\u0010\u00b5x\u00d3>\u0087\b\u00fd.\u00ee)\u008dZ\u0015\u0091\u00b8t\u0010|R\u009b\u0080\u001c\u0086\u009d\u00a0\u00ee\u00fe\f\u008a\u008e\u00dai\\\u0010\u00c8\u00ea;0\u00e8u\u0080\u00b1\u00e4\u0007\u0012>\u0090\u00ed\u00ddD\u0010\u00c7b\u00a4m-\u001f\u0013\u00e0$\u00dc\u00e9\u0001\u0084\u00d7|\u00a2".length();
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
                            var18_3[var16_4++] = SettingMacro.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u001c\u00ed\u00b0\u007fcv\ttS~\u00e7\u0018\u009d\u00fc\u00cc*v\u00e3\u00de\u00ce\u0011\u00efI\u00c7\u0010\u00eb\u00bf?\u00d9\u0081\u00d0\u00b9@/GCV\u00c2c'z";
                            var17_6 = "\u001c\u00ed\u00b0\u007fcv\ttS~\u00e7\u0018\u009d\u00fc\u00cc*v\u00e3\u00de\u00ce\u0011\u00efI\u00c7\u0010\u00eb\u00bf?\u00d9\u0081\u00d0\u00b9@/GCV\u00c2c'z".length();
                            var14_7 = 24;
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
                            var18_3[var16_4++] = SettingMacro.a(var19_9).intern();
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
                SettingMacro.c = var18_3;
                SettingMacro.d = new String[22];
                SettingMacro.i = new HashMap<K, V>(13);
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
                var6_12 = new long[11];
                var3_13 = 0;
                var4_14 = "\u00b2\u0093M\u00ab3\u00a9\u00e0\u00fa\t\u00f1\u0013>\u00b9w_\u009b;\u008c0\u00cf\u00af\u00bb\u0092\u00e96\u0004\u001a\u0098\u00cauq\u0001xP\u0003v\u00a9\u00b1>\u0083\u00f3\u00ffj\u0011\"?\u00af\u0094\u00e3\u00b4I\u0087\u00d1\u00c7%\u0001%\u008a\u001f7\u001c\u000b\u0085\u00d1]y\u0002\u00ff\u00f8\u00b4WJ";
                var5_15 = "\u00b2\u0093M\u00ab3\u00a9\u00e0\u00fa\t\u00f1\u0013>\u00b9w_\u009b;\u008c0\u00cf\u00af\u00bb\u0092\u00e96\u0004\u001a\u0098\u00cauq\u0001xP\u0003v\u00a9\u00b1>\u0083\u00f3\u00ffj\u0011\"?\u00af\u0094\u00e3\u00b4I\u0087\u00d1\u00c7%\u0001%\u008a\u001f7\u001c\u000b\u0085\u00d1]y\u0002\u00ff\u00f8\u00b4WJ".length();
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
                    var4_14 = "\u00b3\u007f\u009f\u00f2 \u00a1\u00c6\u00f14\u0002\u00d5\u0096@\u00ce\u001f@";
                    var5_15 = "\u00b3\u007f\u009f\u00f2 \u00a1\u00c6\u00f14\u0002\u00d5\u0096@\u00ce\u001f@".length();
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
        SettingMacro.g = var6_12;
        SettingMacro.h = new Integer[11];
        SettingMacro.A = new JsonUtil37(null);
    }

    public static void Q(String[] stringArray) {
        j = stringArray;
    }

    public static String[] x() {
        return j;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4AB1;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SettingMacro", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            SettingMacro.d[n11] = SettingMacro.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SettingMacro.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingMacro" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD6F;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SettingMacro", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SettingMacro.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SettingMacro.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingMacro" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingMacro.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SettingMacro.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

