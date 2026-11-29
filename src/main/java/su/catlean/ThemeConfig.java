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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil02;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ThemeManager;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil52;

@Serializable
public final class ThemeConfig {
    @NotNull
    public static final JsonUtil52 n;
    @NotNull
    private final String v;
    @NotNull
    private Color B;
    @NotNull
    private Color Q;
    @NotNull
    private Color R;
    @NotNull
    private Color u;
    @NotNull
    private Color X;
    @NotNull
    private Color U;
    @NotNull
    private Color C;
    @NotNull
    private Color H;
    @NotNull
    private Color j;
    @NotNull
    private Color f;
    @NotNull
    private Color D;
    @NotNull
    private Color x;
    @JvmField
    @NotNull
    private static final Lazy[] c;
    private static ModuleBase[] t;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    public ThemeConfig(@NotNull String id2, long a10, @NotNull Color primaryColor, @NotNull Color secondaryColor, @NotNull Color blurColor, @NotNull Color widgetBlurColor, @NotNull Color outlineColor, @NotNull Color textColor, @NotNull Color nonactiveTextColor, @NotNull Color slidersColor, @NotNull Color nonActiveModuleColor, @NotNull Color moduleColor, @NotNull Color moduleOutlineColor, @NotNull Color nonActiveOutlineModuleColor) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ThemeConfig.a("c", (int)15790, (long)(0x55B18B32015D6CB8L ^ a10))));
        Intrinsics.checkNotNullParameter(primaryColor, (String)((Object)ThemeConfig.a("c", (int)13017, (long)(0x569C79DB3943E3C5L ^ a10))));
        Intrinsics.checkNotNullParameter(secondaryColor, (String)((Object)ThemeConfig.a("c", (int)1988, (long)(0x591ECFA06226D6CAL ^ a10))));
        Intrinsics.checkNotNullParameter(blurColor, (String)((Object)ThemeConfig.a("c", (int)15638, (long)(0x98E6F0DD91C6C19L ^ a10))));
        Intrinsics.checkNotNullParameter(widgetBlurColor, (String)((Object)ThemeConfig.a("c", (int)21980, (long)(0x5A284005CC4A04C7L ^ a10))));
        Intrinsics.checkNotNullParameter(outlineColor, (String)((Object)ThemeConfig.a("c", (int)15445, (long)(0x3E42134A1F8CED61L ^ a10))));
        Intrinsics.checkNotNullParameter(textColor, (String)((Object)ThemeConfig.a("c", (int)24026, (long)(0x605CAFC6381C8CC4L ^ a10))));
        Intrinsics.checkNotNullParameter(nonactiveTextColor, (String)((Object)ThemeConfig.a("c", (int)28355, (long)(0x283CB56CF6A43FD9L ^ a10))));
        Intrinsics.checkNotNullParameter(slidersColor, (String)((Object)ThemeConfig.a("c", (int)10535, (long)(0x61C11E62D067783AL ^ a10))));
        Intrinsics.checkNotNullParameter(nonActiveModuleColor, (String)((Object)ThemeConfig.a("c", (int)17466, (long)(0xA7DB39B46029528L ^ a10))));
        Intrinsics.checkNotNullParameter(moduleColor, (String)((Object)ThemeConfig.a("c", (int)3551, (long)(0x4537CFD7EB0EDCD6L ^ a10))));
        Intrinsics.checkNotNullParameter(moduleOutlineColor, (String)((Object)ThemeConfig.a("c", (int)7650, (long)(0x512D7440D17CCFDL ^ a10))));
        Intrinsics.checkNotNullParameter(nonActiveOutlineModuleColor, (String)((Object)ThemeConfig.a("c", (int)9341, (long)(0x2FAC86AD4611757CL ^ a10))));
        this.v = id2;
        this.B = primaryColor;
        this.Q = secondaryColor;
        this.R = blurColor;
        this.u = widgetBlurColor;
        this.X = outlineColor;
        this.U = textColor;
        this.C = nonactiveTextColor;
        this.H = slidersColor;
        this.j = nonActiveModuleColor;
        this.f = moduleColor;
        this.D = moduleOutlineColor;
        this.x = nonActiveOutlineModuleColor;
    }

    @NotNull
    public final String F() {
        return this.v;
    }

    @NotNull
    public final Color a() {
        return this.B;
    }

    public final void a(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)28263, (long)(0x463586C90BF622C3L ^ a10))));
        this.B = color;
    }

    @NotNull
    public final Color h() {
        return this.Q;
    }

    public final void k(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FE31C04AC0B63L ^ a10))));
        this.Q = color;
    }

    @NotNull
    public final Color b() {
        return this.R;
    }

    public final void z(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8F9E2C9573A484L ^ a10))));
        this.R = color;
    }

    @NotNull
    public final Color x() {
        return this.u;
    }

    public final void N(@NotNull Color color, byte a10, long a11) {
        long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FCACA9C944D0BL ^ l10))));
        this.u = color;
    }

    @NotNull
    public final Color J() {
        return this.X;
    }

    public final void w(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FA8F6EEDAA9B7L ^ a10))));
        this.X = color;
    }

    @NotNull
    public final Color G() {
        return this.U;
    }

    public final void d(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FF416489DB240L ^ a10))));
        this.U = color;
    }

    @NotNull
    public final Color c() {
        return this.C;
    }

    public final void h(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FEEC9F9EE75D1L ^ a10))));
        this.C = color;
    }

    @NotNull
    public final Color v() {
        return this.H;
    }

    public final void m(@NotNull Color color, int a10, char a11, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FE9F6AE11D2AFL ^ l10))));
        this.H = color;
    }

    @NotNull
    public final Color Z() {
        return this.j;
    }

    public final void f(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FEC93C5B8E391L ^ a10))));
        this.j = color;
    }

    @NotNull
    public final Color R() {
        return this.f;
    }

    public final void s(@NotNull Color color, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8F831966EE520BL ^ a10))));
        this.f = color;
    }

    @NotNull
    public final Color H() {
        return this.D;
    }

    public final void E(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FCF9B3E430261L ^ a10))));
        this.D = color;
    }

    @NotNull
    public final Color g() {
        return this.x;
    }

    public final void i(long a10, @NotNull Color color) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)ThemeConfig.a("c", (int)423, (long)(0x7F8FC20315C64918L ^ a10))));
        this.x = color;
    }

    @NotNull
    public final String K() {
        return this.v;
    }

    @NotNull
    public final Color I() {
        return this.B;
    }

    @NotNull
    public final Color w() {
        return this.Q;
    }

    @NotNull
    public final Color q() {
        return this.R;
    }

    @NotNull
    public final Color j() {
        return this.u;
    }

    @NotNull
    public final Color z() {
        return this.X;
    }

    @NotNull
    public final Color o() {
        return this.U;
    }

    @NotNull
    public final Color t() {
        return this.C;
    }

    @NotNull
    public final Color s() {
        return this.H;
    }

    @NotNull
    public final Color W() {
        return this.j;
    }

    @NotNull
    public final Color l() {
        return this.f;
    }

    @NotNull
    public final Color e() {
        return this.D;
    }

    @NotNull
    public final Color V() {
        return this.x;
    }

    @NotNull
    public final ThemeConfig F(@NotNull String id2, @NotNull Color primaryColor, @NotNull Color secondaryColor, @NotNull Color blurColor, @NotNull Color widgetBlurColor, @NotNull Color outlineColor, @NotNull Color textColor, @NotNull Color nonactiveTextColor, @NotNull Color slidersColor, @NotNull Color nonActiveModuleColor, @NotNull Color moduleColor, long a10, @NotNull Color moduleOutlineColor, @NotNull Color nonActiveOutlineModuleColor) {
        long l10 = (a10 = a ^ a10) ^ 0x5969E27ED84L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ThemeConfig.a("c", (int)17016, (long)(0x10C538D4FB07BE4BL ^ a10))));
        Intrinsics.checkNotNullParameter(primaryColor, (String)((Object)ThemeConfig.a("c", (int)9143, (long)(0x341E7FFF6A33DFBEL ^ a10))));
        Intrinsics.checkNotNullParameter(secondaryColor, (String)((Object)ThemeConfig.a("c", (int)24465, (long)(0xE48B6DC55AC2395L ^ a10))));
        Intrinsics.checkNotNullParameter(blurColor, (String)((Object)ThemeConfig.a("c", (int)26283, (long)(0x34DC98ABDE09A83L ^ a10))));
        Intrinsics.checkNotNullParameter(widgetBlurColor, (String)((Object)ThemeConfig.a("c", (int)10612, (long)(0x1BA7EBD514B7554BL ^ a10))));
        Intrinsics.checkNotNullParameter(outlineColor, (String)((Object)ThemeConfig.a("c", (int)17201, (long)(0x67EB5BC49264BF11L ^ a10))));
        Intrinsics.checkNotNullParameter(textColor, (String)((Object)ThemeConfig.a("c", (int)7561, (long)(0x1BC0639096E4E1A4L ^ a10))));
        Intrinsics.checkNotNullParameter(nonactiveTextColor, (String)((Object)ThemeConfig.a("c", (int)28151, (long)(0x4645D38AF98711CFL ^ a10))));
        Intrinsics.checkNotNullParameter(slidersColor, (String)((Object)ThemeConfig.a("c", (int)26132, (long)(0x299061E70EA61A1AL ^ a10))));
        Intrinsics.checkNotNullParameter(nonActiveModuleColor, (String)((Object)ThemeConfig.a("c", (int)15873, (long)(0x4CA54EE89DB0C209L ^ a10))));
        Intrinsics.checkNotNullParameter(moduleColor, (String)((Object)ThemeConfig.a("c", (int)32735, (long)(0x570B6A58F0F683EBL ^ a10))));
        Intrinsics.checkNotNullParameter(moduleOutlineColor, (String)((Object)ThemeConfig.a("c", (int)18114, (long)(0x3286F92DAB9E3AF2L ^ a10))));
        Intrinsics.checkNotNullParameter(nonActiveOutlineModuleColor, (String)((Object)ThemeConfig.a("c", (int)22962, (long)(0x49C3D1D8DE87A59EL ^ a10))));
        return new ThemeConfig(id2, l10, primaryColor, secondaryColor, blurColor, widgetBlurColor, outlineColor, textColor, nonactiveTextColor, slidersColor, nonActiveModuleColor, moduleColor, moduleOutlineColor, nonActiveOutlineModuleColor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static ThemeConfig I(ThemeConfig var0, String var1Fixall, Color var2_2, Color var3_3, Color var4_4, Color var5_5, long var6_6, Color var8_7, Color var9_8, Color var10_9, Color var11_10, Color var12_11, Color var13_12, Color var14_13, Color var15_14, int var16_15, Object var17_16) {
        block57: {
            block58: {
                block55: {
                    block56: {
                        block53: {
                            block54: {
                                block51: {
                                    block52: {
                                        block49: {
                                            block50: {
                                                block47: {
                                                    block48: {
                                                        block45: {
                                                            block46: {
                                                                block43: {
                                                                    block44: {
                                                                        block41: {
                                                                            block42: {
                                                                                block39: {
                                                                                    block40: {
                                                                                        block37: {
                                                                                            block38: {
                                                                                                block35: {
                                                                                                    block36: {
                                                                                                        var18_17 = (var6_6 = ThemeConfig.a ^ var6_6) ^ 61070137594767L;
                                                                                                        var20_18 = ReflectionInterop.a("A", (long)-8381838137870933383L, (long)var6_6);
                                                                                                        try {
                                                                                                            EnumHolder135 = var16_15 & 1;
                                                                                                            if (var20_18 == false) break block35;
                                                                                                            if (EnumHolder135 == 0) break block36;
                                                                                                        }
                                                                                                        catch (NumberFormatException Proxy) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        var1Fixall = var0.v;
                                                                                                    }
                                                                                                    EnumHolder135 = var16_15 & WatermarkWidget;
                                                                                                }
                                                                                                try {
                                                                                                    ShaderManager = var20_18;
                                                                                                    if (var6_6 >= 0L) {
                                                                                                        if (ShaderManager == false) break block37;
                                                                                                        if (EnumHolder135 == 0) break block38;
                                                                                                    }
                                                                                                    ** GOTO lbl34
                                                                                                }
                                                                                                catch (NumberFormatException Internal36) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                var2_2 = var0.B;
                                                                                            }
                                                                                            EnumHolder135 = var16_15 & 4;
                                                                                        }
                                                                                        try {
                                                                                            ShaderManager = var20_18;
lbl34:
                                                                                            // WatermarkWidget sources

                                                                                            if (var6_6 >= 0L) {
                                                                                                if (ShaderManager == false) break block39;
                                                                                                if (EnumHolder135 == 0) break block40;
                                                                                            }
                                                                                            ** GOTO lbl49
                                                                                        }
                                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var3_3 = var0.Q;
                                                                                    }
                                                                                    EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)12122, (long)(5306173783782075618L ^ var6_6));
                                                                                }
                                                                                try {
                                                                                    ShaderManager = var20_18;
lbl49:
                                                                                    // WatermarkWidget sources

                                                                                    if (var6_6 >= 0L) {
                                                                                        if (ShaderManager == false) break block41;
                                                                                        if (EnumHolder135 == 0) break block42;
                                                                                    }
                                                                                    ** GOTO lbl64
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                var4_4 = var0.R;
                                                                            }
                                                                            EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)15429, (long)(3851005892246224886L ^ var6_6));
                                                                        }
                                                                        try {
                                                                            ShaderManager = var20_18;
lbl64:
                                                                            // WatermarkWidget sources

                                                                            if (var6_6 > 0L) {
                                                                                if (ShaderManager == false) break block43;
                                                                                if (EnumHolder135 == 0) break block44;
                                                                            }
                                                                            ** GOTO lbl79
                                                                        }
                                                                        catch (NumberFormatException EnumHolder137) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var5_5 = var0.u;
                                                                    }
                                                                    EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)17586, (long)(5257535494720276247L ^ var6_6));
                                                                }
                                                                try {
                                                                    ShaderManager = var20_18;
lbl79:
                                                                    // WatermarkWidget sources

                                                                    if (var6_6 > 0L) {
                                                                        if (ShaderManager == false) break block45;
                                                                        if (EnumHolder135 == 0) break block46;
                                                                    }
                                                                    ** GOTO lbl94
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var8_7 = var0.X;
                                                            }
                                                            EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)24390, (long)(6907215340425141501L ^ var6_6));
                                                        }
                                                        try {
                                                            ShaderManager = var20_18;
lbl94:
                                                            // WatermarkWidget sources

                                                            if (var6_6 >= 0L) {
                                                                if (ShaderManager == false) break block47;
                                                                if (EnumHolder135 == 0) break block48;
                                                            }
                                                            ** GOTO lbl109
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var9_8 = var0.U;
                                                    }
                                                    EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)24595, (long)(5385659658948305848L ^ var6_6));
                                                }
                                                try {
                                                    ShaderManager = var20_18;
lbl109:
                                                    // WatermarkWidget sources

                                                    if (var6_6 > 0L) {
                                                        if (ShaderManager == false) break block49;
                                                        if (EnumHolder135 == 0) break block50;
                                                    }
                                                    ** GOTO lbl124
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                                var10_9 = var0.C;
                                            }
                                            EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)760, (long)(4366976664038474049L ^ var6_6));
                                        }
                                        try {
                                            ShaderManager = var20_18;
lbl124:
                                            // WatermarkWidget sources

                                            if (var6_6 >= 0L) {
                                                if (ShaderManager == false) break block51;
                                                if (EnumHolder135 == 0) break block52;
                                            }
                                            ** GOTO lbl139
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        var11_10 = var0.H;
                                    }
                                    EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)10789, (long)(8482993517116893577L ^ var6_6));
                                }
                                try {
                                    ShaderManager = var20_18;
lbl139:
                                    // WatermarkWidget sources

                                    if (var6_6 > 0L) {
                                        if (ShaderManager == false) break block53;
                                        if (EnumHolder135 == 0) break block54;
                                    }
                                    ** GOTO lbl154
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                                var12_11 = var0.j;
                            }
                            EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)31240, (long)(7113435070489098667L ^ var6_6));
                        }
                        try {
                            ShaderManager = var20_18;
lbl154:
                            // WatermarkWidget sources

                            if (var6_6 > 0L) {
                                if (ShaderManager == false) break block55;
                                if (EnumHolder135 == 0) break block56;
                            }
                            ** GOTO lbl169
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                        var13_12 = var0.f;
                    }
                    EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)25520, (long)(1317700218458136578L ^ var6_6));
                }
                try {
                    ShaderManager = var20_18;
lbl169:
                    // WatermarkWidget sources

                    if (ShaderManager == false) break block57;
                    if (EnumHolder135 == 0) break block58;
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
                var14_13 = var0.D;
            }
            EnumHolder135 = var16_15 & ThemeConfig.b("r", (int)11296, (long)(1937201095705833344L ^ var6_6));
        }
        if (EnumHolder135 != 0) {
            var15_14 = var0.x;
        }
        return var0.F(var1Fixall, var2_2, var3_3, var4_4, var5_5, var8_7, var9_8, var10_9, var11_10, var12_11, var13_12, var18_17, var14_13, var15_14);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x25FF4461B6F4L;
        Color color = this.x;
        Color color2 = this.D;
        Color color3 = this.f;
        Color color4 = this.j;
        Color color5 = this.H;
        Color color6 = this.C;
        Color color7 = this.U;
        Color color8 = this.X;
        Color color9 = this.u;
        Color color10 = this.R;
        Color color11 = this.Q;
        Color color12 = this.B;
        String string = this.v;
        long cfr_ignored_0 = 0x65431A7C38497AA8L ^ l10;
        long cfr_ignoredFixall = 0x4956FB10E0546CCBL ^ l10;
        long cfr_ignored_2 = 0x68CF72F88C4AD37FL ^ l10;
        long cfr_ignored_3 = 0x7EF4A5228C63B883L ^ l10;
        long cfr_ignored_4 = 0x593070AC14A20E5BL ^ l10;
        long cfr_ignored_5 = 0x62CB391CEC24D92AL ^ l10;
        long cfr_ignored_6 = 0x2F20305A41E96B40L ^ l10;
        long cfr_ignored_7 = 0x34FC4C9F1B0C0080L ^ l10;
        long cfr_ignored_8 = 0x4E3BAB2CAF5D3618L ^ l10;
        long cfr_ignored_9 = 0x5C2D5AD69FE25BB8L ^ l10;
        long cfr_ignored_10 = 0x7EAC5AE6D5B05867L ^ l10;
        long cfr_ignored_11 = 0x669A999DF4BE62E4L ^ l10;
        long cfr_ignored_12 = 0x1746627C56D44098L ^ l10;
        return "ThemeConfig(id=" + string + ", primaryColor=" + color12 + ", secondaryColor=" + color11 + ", blurColor=" + color10 + ", widgetBlurColor=" + color9 + ", outlineColor=" + color8 + ", textColor=" + color7 + ", nonactiveTextColor=" + color6 + ", slidersColor=" + color5 + ", nonActiveModuleColor=" + color4 + ", moduleColor=" + color3 + ", moduleOutlineColor=" + color2 + ", nonActiveOutlineModuleColor=" + color + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = a ^ 0x724E84FC1181L;
        int n11 = this.v.hashCode();
        long cfr_ignored_0 = 0x5C260B4ABE1636C9L ^ l10;
        n11 = n11 * 31 + this.B.hashCode();
        long cfr_ignoredFixall = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.Q.hashCode();
        long cfr_ignored_2 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.R.hashCode();
        long cfr_ignored_3 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.u.hashCode();
        long cfr_ignored_4 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.X.hashCode();
        long cfr_ignored_5 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.U.hashCode();
        long cfr_ignored_6 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.C.hashCode();
        int n12 = 109;
        long cfr_ignored_7 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.H.hashCode();
        long cfr_ignored_8 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.j.hashCode();
        long cfr_ignored_9 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.f.hashCode();
        long cfr_ignored_10 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.D.hashCode();
        long cfr_ignored_11 = 0x297C57FBC000986DL ^ l10;
        n11 = n11 * 31 + this.x.hashCode();
        try {
            n10 = n11;
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (int)(++n12), (long)5801321036758308682L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block88: {
            block89: {
                int n10;
                block86: {
                    ThemeConfig mm2;
                    block87: {
                        block84: {
                            block85: {
                                block82: {
                                    block83: {
                                        block80: {
                                            block81: {
                                                block78: {
                                                    block79: {
                                                        block76: {
                                                            block77: {
                                                                block74: {
                                                                    block75: {
                                                                        block72: {
                                                                            block73: {
                                                                                block70: {
                                                                                    block71: {
                                                                                        block68: {
                                                                                            block69: {
                                                                                                block66: {
                                                                                                    block67: {
                                                                                                        block64: {
                                                                                                            block65: {
                                                                                                                Object object;
                                                                                                                block62: {
                                                                                                                    block63: {
                                                                                                                        block60: {
                                                                                                                            block61: {
                                                                                                                                long l10 = a ^ 0xC14E65C4E31L;
                                                                                                                                n10 = 0;
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        object = this;
                                                                                                                                        if (n10 != 0) break block60;
                                                                                                                                        if (object != other) break block61;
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
                                                                                                                                if (n10 != 0) break block62;
                                                                                                                                if (object instanceof ThemeConfig) break block63;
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
                                                                                                                mm2 = (ThemeConfig)object;
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        bl2 = Intrinsics.areEqual(this.v, mm2.v);
                                                                                                                        if (n10 != 0) break block64;
                                                                                                                        if (bl2) break block65;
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
                                                                                                            bl2 = Intrinsics.areEqual(this.B, mm2.B);
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (n10 != 0) break block66;
                                                                                                                if (bl2) break block67;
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
                                                                                                    bl2 = Intrinsics.areEqual(this.Q, mm2.Q);
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (n10 != 0) break block68;
                                                                                                        if (bl2) break block69;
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
                                                                                            bl2 = Intrinsics.areEqual(this.R, mm2.R);
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (n10 != 0) break block70;
                                                                                                if (bl2) break block71;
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
                                                                                    bl2 = Intrinsics.areEqual(this.u, mm2.u);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (n10 != 0) break block72;
                                                                                        if (bl2) break block73;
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
                                                                            bl2 = Intrinsics.areEqual(this.X, mm2.X);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (n10 != 0) break block74;
                                                                                if (bl2) break block75;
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
                                                                    bl2 = Intrinsics.areEqual(this.U, mm2.U);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (n10 != 0) break block76;
                                                                        if (bl2) break block77;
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
                                                            bl2 = Intrinsics.areEqual(this.C, mm2.C);
                                                        }
                                                        try {
                                                            try {
                                                                if (n10 != 0) break block78;
                                                                if (bl2) break block79;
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
                                                    bl2 = Intrinsics.areEqual(this.H, mm2.H);
                                                }
                                                try {
                                                    try {
                                                        if (n10 != 0) break block80;
                                                        if (bl2) break block81;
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
                                            bl2 = Intrinsics.areEqual(this.j, mm2.j);
                                        }
                                        try {
                                            try {
                                                if (n10 != 0) break block82;
                                                if (bl2) break block83;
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
                                    bl2 = Intrinsics.areEqual(this.f, mm2.f);
                                }
                                try {
                                    try {
                                        if (n10 != 0) break block84;
                                        if (bl2) break block85;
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
                            bl2 = Intrinsics.areEqual(this.D, mm2.D);
                        }
                        try {
                            try {
                                if (n10 != 0) break block86;
                                if (bl2) break block87;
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
                    bl2 = Intrinsics.areEqual(this.x, mm2.x);
                }
                try {
                    try {
                        if (n10 != 0) break block88;
                        if (bl2) break block89;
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
    public static final void f(int a10, ThemeConfig self, CompositeEncoder output, short a11, SerialDescriptor serialDesc, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        CallSite callSite = ReflectionInterop.a("A", (long)3713644179354557021L, (long)l10);
        Lazy[] lazyArray = c;
        output.encodeStringElement(serialDesc, 0, self.v);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.B);
        CallSite callSite2 = callSite;
        try {
            output.encodeSerializableElement(serialDesc, WatermarkWidget, (SerializationStrategy)lazyArray[WatermarkWidget].getValue(), self.Q);
            output.encodeSerializableElement(serialDesc, 3, (SerializationStrategy)lazyArray[3].getValue(), self.R);
            output.encodeSerializableElement(serialDesc, 4, (SerializationStrategy)lazyArray[4].getValue(), self.u);
            output.encodeSerializableElement(serialDesc, 5, (SerializationStrategy)lazyArray[5].getValue(), self.X);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)19304, (long)(0xB0163EFD25AF0EDL ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)19304, (long)(0xB0163EFD25AF0EDL ^ l10))].getValue(), self.U);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)22303, (long)(0x1407406670EB6C92L ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)22303, (long)(0x1407406670EB6C92L ^ l10))].getValue(), self.C);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)30858, (long)(0x58B78AD0FC96C309L ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)30858, (long)(0x58B78AD0FC96C309L ^ l10))].getValue(), self.H);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)23715, (long)(0x2AF729162FC46737L ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)23715, (long)(0x2AF729162FC46737L ^ l10))].getValue(), self.j);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)21407, (long)(0x13DFDF64B10A6807L ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)21407, (long)(0x13DFDF64B10A6807L ^ l10))].getValue(), self.f);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)32440, (long)(0x52FF12D8C36BC531L ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)32440, (long)(0x52FF12D8C36BC531L ^ l10))].getValue(), self.D);
            output.encodeSerializableElement(serialDesc, (int)ThemeConfig.b("r", (int)27125, (long)(0x4E2CCE223F95526BL ^ l10)), (SerializationStrategy)lazyArray[ThemeConfig.b("r", (int)27125, (long)(0x4E2CCE223F95526BL ^ l10))].getValue(), self.x);
            if (callSite2 == false) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)3730344455288057983L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public ThemeConfig(int seen0, String id2, Color primaryColor, int a10, Color secondaryColor, Color blurColor, Color widgetBlurColor, Color outlineColor, Color textColor, Color nonactiveTextColor, Color slidersColor, int a11, Color nonActiveModuleColor, Color moduleColor, Color moduleOutlineColor, Color nonActiveOutlineModuleColor, SerializationConstructorMarker serializationConstructorMarker) {
        long l10 = ((long)a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        if (ThemeConfig.b("r", (int)20595, (long)(0x36C4443CDEBBDE69L ^ l10)) != (ThemeConfig.b("r", (int)7762, (long)(0x1298A0331CB09044L ^ l10)) & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, (int)ThemeConfig.b("r", (int)7762, (long)(0x1298A0331CB09044L ^ l10)), ThemeManager.e.getDescriptor());
        }
        this.v = id2;
        this.B = primaryColor;
        this.Q = secondaryColor;
        this.R = blurColor;
        this.u = widgetBlurColor;
        this.X = outlineColor;
        this.U = textColor;
        this.C = nonactiveTextColor;
        this.H = slidersColor;
        this.j = nonActiveModuleColor;
        this.f = moduleColor;
        this.D = moduleOutlineColor;
        this.x = nonActiveOutlineModuleColor;
    }

    private static final KSerializer i() {
        long l10 = a ^ 0x20C5F84645ADL;
        long l11 = l10 ^ 0x5E4B235872B1L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer M() {
        long l10 = a ^ 0x6979BC379C7EL;
        long l11 = l10 ^ 0x17F76729AB62L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer D() {
        long l10 = a ^ 0x9EB2FF9495CL;
        long l11 = l10 ^ 0x7765F4E77E40L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer P() {
        long l10 = a ^ 0x5F459BE20855L;
        long l11 = l10 ^ 0x21CB40FC3F49L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer L() {
        long l10 = a ^ 0x37F3BABD7181L;
        long l11 = l10 ^ 0x497D61A3469DL;
        return new JsonUtil02(l11);
    }

    private static final KSerializer N() {
        long l10 = a ^ 0x564667462A7FL;
        long l11 = l10 ^ 0x28C8BC581D63L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer B() {
        long l10 = a ^ 0x5CE9A31AF578L;
        long l11 = l10 ^ 0x22677804C264L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer U() {
        long l10 = a ^ 0x9C276EE2A20L;
        long l11 = l10 ^ 0x774CADF01D3CL;
        return new JsonUtil02(l11);
    }

    private static final KSerializer m() {
        long l10 = a ^ 0x1D6F77641794L;
        long l11 = l10 ^ 0x63E1AC7A2088L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer r() {
        long l10 = a ^ 0x693110600400L;
        long l11 = l10 ^ 0x17BFCB7E331CL;
        return new JsonUtil02(l11);
    }

    private static final KSerializer u() {
        long l10 = a ^ 0x181D9B31D9E4L;
        long l11 = l10 ^ 0x6693402FEEF8L;
        return new JsonUtil02(l11);
    }

    private static final KSerializer Q() {
        long l10 = a ^ 0x19C59749E339L;
        long l11 = l10 ^ 0x674B4C57D425L;
        return new JsonUtil02(l11);
    }

    public static final Lazy[] C() {
        return c;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ThemeConfig.a = KeyCombiner.a(8100595427034686717L, 3287180635585825661L, MethodHandles.lookup().lookupClass()).a(123488255327936L);
                        var20 = ThemeConfig.a ^ 63638178953630L;
                        ThemeConfig.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-5057976103932047430L, (long)var20);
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
                        var18_3 = new String[41];
                        var16_4 = 0;
                        var15_5 = "\u008c/\u00ae%\u0001l&\u0006>n\u00a2\u00d4\u009c\u00e8>\u00ab/\u0080\f\u00a5\u0001Ub)\u00d2\u0010:\u0011\u00b86F\u00fc1\u00c4\u00d9\u0088\u00a4\u0091\u009bk\u00aa\u00dc\u0013\u00e0\u00a2F!\u0094\u00aa}\u0083\u00ab\u0088;n\u008d \u008e\u00e7k\u00de.J\u00cfsh\u0017\u00b4\u0092r\u009f?f\u0018\u00f9\u00dd\u00b0\u0091\u00ef\u00bc8\u001a$\u00bbJ \u0017\u00ac\u0092\u0010\u00ac\f\u00ec=~$\u00c5c\u00e3\\`\u00b4\u00f0p\u000e\u00c2 \u008b\u009c\u00fe/\u0005Cx>\u00b1\u00c8\u00ef\r\u00d7\u00f1\u0080d\u00a9%\u001a\u000b\u0017\u0002f\u00edaW\u00c0\u0094\u00b6s$\u00aa \u00cb\u0004\u00eav\u00ae\u0086\u0081+\u0081\u00fb\u00ab\u009eG\u00b6\u0087\u0092t!\u00f8\u0011n\u00b64\u0011\u00e2b\u00a7\u008e)o\u0019\u001c\u0010\u00a2.i\u00c0\u00c8P\u00b0\u0012\u0095\u00f3\u001b:O\u00e1\u00b4\u00ba(7\u009a\u0091t\u0011G>\u00a6Eh\u00c6\u0097/\u00c1\u00cd1\u0090ef\u00db\u0000\t\u00ad\u00f5\u00f7,\u00c0\nk\u0097nl\u008e\\\u00a17\u00c0*\u0093Q(\u0096\u0001\u00c5\u008b\u00fdq\u009al0\u0094z{WatermarkWidget\u00a4(#\u0007\u00b0\u00bfmh\u00d86\u00b7~OF\u0081\u00e7\u00b8\u00f7\u00a0L\u0084d\b\u00bfV\u00d3\u00b7\u0018gV=\u00c59\u00d1\f\u00fc\u008c\u00b8\u00ab\u0089K\u00da\u001d\u00cd\u00cc\u00dds\u00b3Z\u00ce\u008e\u00f7 +\u00e0\u00bao\u0085\u00ebW\u00d9\u00dfB\\\u0015#\u0089\u0088\u00b4\u0085\u001f\u00ed\"\u008a@\u00d0m\u00f9\u00a7\u008a}\u00a4\u0083A# \u00a7_\u0000g\rq\u0003\u00de1\u00f6X\u001b;K4\u00c4\u000fG6K^(\u00c1\u00c5\u00d9\u00c4\u00b2\\#9cL(\u0091\u0018\u00bd\u0003\u00bb\u00a8\u00e4~\u00e2\u0013ngr\u009c;^xy'4\u00aa4\u0093\u00051.\u00f9\u00ffl@7\u00fe\u0082z\u00a8\u0097\u000f\u00cd\u00e6\u00f0\u0018\u00ff\u00056\u001c\u00b3\u00a9\u0014\u0013\u00fc7\u001b\u00e5\u00df+\u009a\u00c4\"\u0088\u00be$\u00f2*\u00ad\u00fb\u0018\bUu'\u00f9\u00bf\u001b \u0004`\u00c2\u00f3A\u00f4\u00c4\u00eeX\u0000\u00d5\u00adn\u00dc\u0018\u008d0\u00b8\u0005\u00d1\u0093|AutoEat\u00ba<\u00d7\u0081\u00992)V\n\u00c7\u00a9\u00faY\u001f\u00ec3y\u0098\u0019KYf\u00d1Um\u00ad9{>\u0095~ls6\u00e0*\u00ed\u0099\u00c2\u00c6D \u000f'\u00ee\u00e7D\u00d7jb\b\u00b2\u00f3\u008d2\u00c8\u0090i\u00d8\u00b9pl:\u00d5\u00c5\u00ff\u00c4N}\u0087\u001d=b\u00dc(\u00e4\u00cb \u00c0\u0012\u0088\u00ba\u00e0@\u009b\u00ad\u008a\u00ed\u00cc\u00dc\u00bat\u001f\u000f<\u00f7W\u008f\u00be\b\u00ef^IF\u0097\u00b4\u001f\NoServerSlot\u0000\u00b4\u00c1;\u00e5\u00f3\u0018h\u0097\u00e1\u009e\u0003L\u00ca[\u00b0\u009d\u008f\u00e8;\u00a1\u0015\u00ea\u00a7\u0088\u007f8\u00ceF\u0085\u00dd\u0010\u00ae\u00bfT\u00bf\u0087\u00d6\u00f3\u00d0<\u0012S+|\u0011\u00a0U \u00121\u00a5\u00b4F\u00d6`\u00af\u008a\u009e\u00e0\u00f1-*\u00aa\u00ad\u00cdZ\u001el\u001a\u00a7e\u007fRl\u00fd\u00ee\u0005\u0091\u0003h(\u0019[\u00dciCc\u009a_@\u0016\u00c4\u00dfn\u0017\u0007O\u0096\u008e\"\f\u0092\u0099WV+\u00bbb\u009c\u009b\u009ew\u00a1\u00f4\u00b3-'be\u00b2U0(\u007f,\u00fc\u00c1\u008c\r\u0001\u00a5\u00d4\u008f\u00f0j\u00bf\u00c4\u0084y1\u00e1\u00fa\u0002c\u00a7\u00c1s\u00ae7\u00f4\u00e3\u00cb\u00e3\u00d53\u00b7=\u001e\u0003\u00ac74\u008cb\u00b0}`d\u00e8\u000e(\u001e\u00a94y\u00c5\u00e3l\u0080\u00bc\u0004\u00d1\u00bc\u00b3\u00e2&5O4\u00d1^\u00e1\u00fe\"\u00d1\u00cb\u00ecX]F\u0006\u00fe[1\u00b0\u000e$D\u00a5\u00f0h8\u00e0\u00a9\u009f\u0085r\u00fbqU\u0019\u009a\u00a9\u009a\u00ee8\u00d2fZ\u00dd\u00e9W\u00bb\r\u00c8;\u0003\u00ed\u00b1\u00e5\u00f5\u00e8\u00b9\u00e5\u00bdK\u0092C\u00b6\u00ad\u009dT\u0094@&\u0010\u00f9h\u00a6\u00e7UEw`\u00f7\u00de}\u00b2 !T|P\u0010g0\u00e8#-\u00d8\u0089\u00f5e\u0080\u00e1\u0015\u00b2\u00f3\u0002H\u00beZ\f\u00ed\u00d8\u0094(\u00bdA\u00db\u001d\u0018\u00desD\u00d30\t\"`,\u00b1\u00f7CK\u00dfxX\u00c2\u00aaH\u00d5_\u009cA( \u00edO\u0087~\u00fe\u00ab\u0089\u009d\u0085D\u00deAa\u00b9D\u00cf\u00e4\u00ef\u00bc\u00bb\u00b7\u008d\u0097\u0087\u00f1\u000f\u00b2\u009d\u008d\u00ad\u00bf\u00a5\u0018\u008a(P\u00b5}\u00abm\u009dO\u0015\u0016\u0082\u001f\u00ceQ\u00c3\u00a8\u0090_\u00ec\u00b0Q!t(\u009b}q\u0001\u00c7b\u00f5\u00fba)]dfk\u00c5\u0096\u00a7\u00ef\u00bf\u00fd\u008cu#\u0096\u00a6\u0083[\u0097\u00aa\u000b,\u00a5v\u00bf\u0000<\u00da\u00d7\u00f2,\u0018\n\u0001\u00f3pZ\u00fc\u00ca2\u00f8\u00a5\u00b3\u00c4\u00b9X\u00a6\u009c$\u00ee.g\u00cbn\u00e2\u00d3\u0018\u00f2?<k\u00ef\u00a47Do\u00ba\u009d\u00df\u00d7L<\u00ca\u00f4\u00f6\u007fo\u00f9\u0083\u0089\u0089\u0010\u00f3r\u00fc\u00b3\u00f9\u0084~'\u001cRS\u00ab\u00b8\u00cb\u0001>\u0018+\u0005\u00c3\u0096ww{(\u008b>\u00b4\u0015\u00a9\u00e6t\u0019\u00e2\u00db\u0018\u00e1\u00f4S\u00d1\u00c1\u0018\u007f\u00fb&\u009c\u00fcb\u00c5\u00a5\u00b4e\u008c\u008c\u0095f\u00b4u\u00d6\fEy/V\u00abB S_\u0091\u00d3\u00bc\u0092\u00cb\u00a7N f\u0086\fD\u008e\u0086\u00bf\u00d8[\u0016t\u00cc\u0095\u00f8\u00e5\u0087\u00f4V5p\u00f5\u00120\t\u00e4\u009e@\u000e\u00c8B\u00ec\u000e\u00edl\u000f\u00d4]\u00b5\u00ba*\u008e\n\u00da{\u00d9\u0019O\u001dj\u009dZ\u00ce\u00e7,0\u000b\u0006M\u0099\u00868[|\u00ad\\\u00d10\u001c\u0099M)(\u00ec\u00e7Oo\u001d\u00ff\u00a3h\u00a9\u0014\u00ac\u0085\u00b3\u0019\u001aGo\u00c4D\u0082\u0090\u00e4\u00f4v\u0080W\u00d4\u00d1\u00c7Q\u00b2\u00f2.'\u0081\u00be\ff\u001f< Hc\u00104\u00023\u0018\u00cc\u00be\u0013\u0097\u00cc\u00da8A\u00c7\u0002s\u009c\u00a2lFc\u00903\u00a3\u00d6!Q:&\u0093(\u00f3\u00ce\u00ff\u00e6\u0002\u00a6Q\u00ces\u00f9jV*\u0006\u00e3\u00c6\u007f\u00a3\u0099\u00f3\u0084lh\u0080\u00cd\u00c6\u00c4\u00d6\u00b6O\u00b5\u00ea\u00d5\u0001\u00f50t\u0090zN";
                        var17_6 = "\u008c/\u00ae%\u0001l&\u0006>n\u00a2\u00d4\u009c\u00e8>\u00ab/\u0080\f\u00a5\u0001Ub)\u00d2\u0010:\u0011\u00b86F\u00fc1\u00c4\u00d9\u0088\u00a4\u0091\u009bk\u00aa\u00dc\u0013\u00e0\u00a2F!\u0094\u00aa}\u0083\u00ab\u0088;n\u008d \u008e\u00e7k\u00de.J\u00cfsh\u0017\u00b4\u0092r\u009f?f\u0018\u00f9\u00dd\u00b0\u0091\u00ef\u00bc8\u001a$\u00bbJ \u0017\u00ac\u0092\u0010\u00ac\f\u00ec=~$\u00c5c\u00e3\\`\u00b4\u00f0p\u000e\u00c2 \u008b\u009c\u00fe/\u0005Cx>\u00b1\u00c8\u00ef\r\u00d7\u00f1\u0080d\u00a9%\u001a\u000b\u0017\u0002f\u00edaW\u00c0\u0094\u00b6s$\u00aa \u00cb\u0004\u00eav\u00ae\u0086\u0081+\u0081\u00fb\u00ab\u009eG\u00b6\u0087\u0092t!\u00f8\u0011n\u00b64\u0011\u00e2b\u00a7\u008e)o\u0019\u001c\u0010\u00a2.i\u00c0\u00c8P\u00b0\u0012\u0095\u00f3\u001b:O\u00e1\u00b4\u00ba(7\u009a\u0091t\u0011G>\u00a6Eh\u00c6\u0097/\u00c1\u00cd1\u0090ef\u00db\u0000\t\u00ad\u00f5\u00f7,\u00c0\nk\u0097nl\u008e\\\u00a17\u00c0*\u0093Q(\u0096\u0001\u00c5\u008b\u00fdq\u009al0\u0094z{WatermarkWidget\u00a4(#\u0007\u00b0\u00bfmh\u00d86\u00b7~OF\u0081\u00e7\u00b8\u00f7\u00a0L\u0084d\b\u00bfV\u00d3\u00b7\u0018gV=\u00c59\u00d1\f\u00fc\u008c\u00b8\u00ab\u0089K\u00da\u001d\u00cd\u00cc\u00dds\u00b3Z\u00ce\u008e\u00f7 +\u00e0\u00bao\u0085\u00ebW\u00d9\u00dfB\\\u0015#\u0089\u0088\u00b4\u0085\u001f\u00ed\"\u008a@\u00d0m\u00f9\u00a7\u008a}\u00a4\u0083A# \u00a7_\u0000g\rq\u0003\u00de1\u00f6X\u001b;K4\u00c4\u000fG6K^(\u00c1\u00c5\u00d9\u00c4\u00b2\\#9cL(\u0091\u0018\u00bd\u0003\u00bb\u00a8\u00e4~\u00e2\u0013ngr\u009c;^xy'4\u00aa4\u0093\u00051.\u00f9\u00ffl@7\u00fe\u0082z\u00a8\u0097\u000f\u00cd\u00e6\u00f0\u0018\u00ff\u00056\u001c\u00b3\u00a9\u0014\u0013\u00fc7\u001b\u00e5\u00df+\u009a\u00c4\"\u0088\u00be$\u00f2*\u00ad\u00fb\u0018\bUu'\u00f9\u00bf\u001b \u0004`\u00c2\u00f3A\u00f4\u00c4\u00eeX\u0000\u00d5\u00adn\u00dc\u0018\u008d0\u00b8\u0005\u00d1\u0093|AutoEat\u00ba<\u00d7\u0081\u00992)V\n\u00c7\u00a9\u00faY\u001f\u00ec3y\u0098\u0019KYf\u00d1Um\u00ad9{>\u0095~ls6\u00e0*\u00ed\u0099\u00c2\u00c6D \u000f'\u00ee\u00e7D\u00d7jb\b\u00b2\u00f3\u008d2\u00c8\u0090i\u00d8\u00b9pl:\u00d5\u00c5\u00ff\u00c4N}\u0087\u001d=b\u00dc(\u00e4\u00cb \u00c0\u0012\u0088\u00ba\u00e0@\u009b\u00ad\u008a\u00ed\u00cc\u00dc\u00bat\u001f\u000f<\u00f7W\u008f\u00be\b\u00ef^IF\u0097\u00b4\u001f\NoServerSlot\u0000\u00b4\u00c1;\u00e5\u00f3\u0018h\u0097\u00e1\u009e\u0003L\u00ca[\u00b0\u009d\u008f\u00e8;\u00a1\u0015\u00ea\u00a7\u0088\u007f8\u00ceF\u0085\u00dd\u0010\u00ae\u00bfT\u00bf\u0087\u00d6\u00f3\u00d0<\u0012S+|\u0011\u00a0U \u00121\u00a5\u00b4F\u00d6`\u00af\u008a\u009e\u00e0\u00f1-*\u00aa\u00ad\u00cdZ\u001el\u001a\u00a7e\u007fRl\u00fd\u00ee\u0005\u0091\u0003h(\u0019[\u00dciCc\u009a_@\u0016\u00c4\u00dfn\u0017\u0007O\u0096\u008e\"\f\u0092\u0099WV+\u00bbb\u009c\u009b\u009ew\u00a1\u00f4\u00b3-'be\u00b2U0(\u007f,\u00fc\u00c1\u008c\r\u0001\u00a5\u00d4\u008f\u00f0j\u00bf\u00c4\u0084y1\u00e1\u00fa\u0002c\u00a7\u00c1s\u00ae7\u00f4\u00e3\u00cb\u00e3\u00d53\u00b7=\u001e\u0003\u00ac74\u008cb\u00b0}`d\u00e8\u000e(\u001e\u00a94y\u00c5\u00e3l\u0080\u00bc\u0004\u00d1\u00bc\u00b3\u00e2&5O4\u00d1^\u00e1\u00fe\"\u00d1\u00cb\u00ecX]F\u0006\u00fe[1\u00b0\u000e$D\u00a5\u00f0h8\u00e0\u00a9\u009f\u0085r\u00fbqU\u0019\u009a\u00a9\u009a\u00ee8\u00d2fZ\u00dd\u00e9W\u00bb\r\u00c8;\u0003\u00ed\u00b1\u00e5\u00f5\u00e8\u00b9\u00e5\u00bdK\u0092C\u00b6\u00ad\u009dT\u0094@&\u0010\u00f9h\u00a6\u00e7UEw`\u00f7\u00de}\u00b2 !T|P\u0010g0\u00e8#-\u00d8\u0089\u00f5e\u0080\u00e1\u0015\u00b2\u00f3\u0002H\u00beZ\f\u00ed\u00d8\u0094(\u00bdA\u00db\u001d\u0018\u00desD\u00d30\t\"`,\u00b1\u00f7CK\u00dfxX\u00c2\u00aaH\u00d5_\u009cA( \u00edO\u0087~\u00fe\u00ab\u0089\u009d\u0085D\u00deAa\u00b9D\u00cf\u00e4\u00ef\u00bc\u00bb\u00b7\u008d\u0097\u0087\u00f1\u000f\u00b2\u009d\u008d\u00ad\u00bf\u00a5\u0018\u008a(P\u00b5}\u00abm\u009dO\u0015\u0016\u0082\u001f\u00ceQ\u00c3\u00a8\u0090_\u00ec\u00b0Q!t(\u009b}q\u0001\u00c7b\u00f5\u00fba)]dfk\u00c5\u0096\u00a7\u00ef\u00bf\u00fd\u008cu#\u0096\u00a6\u0083[\u0097\u00aa\u000b,\u00a5v\u00bf\u0000<\u00da\u00d7\u00f2,\u0018\n\u0001\u00f3pZ\u00fc\u00ca2\u00f8\u00a5\u00b3\u00c4\u00b9X\u00a6\u009c$\u00ee.g\u00cbn\u00e2\u00d3\u0018\u00f2?<k\u00ef\u00a47Do\u00ba\u009d\u00df\u00d7L<\u00ca\u00f4\u00f6\u007fo\u00f9\u0083\u0089\u0089\u0010\u00f3r\u00fc\u00b3\u00f9\u0084~'\u001cRS\u00ab\u00b8\u00cb\u0001>\u0018+\u0005\u00c3\u0096ww{(\u008b>\u00b4\u0015\u00a9\u00e6t\u0019\u00e2\u00db\u0018\u00e1\u00f4S\u00d1\u00c1\u0018\u007f\u00fb&\u009c\u00fcb\u00c5\u00a5\u00b4e\u008c\u008c\u0095f\u00b4u\u00d6\fEy/V\u00abB S_\u0091\u00d3\u00bc\u0092\u00cb\u00a7N f\u0086\fD\u008e\u0086\u00bf\u00d8[\u0016t\u00cc\u0095\u00f8\u00e5\u0087\u00f4V5p\u00f5\u00120\t\u00e4\u009e@\u000e\u00c8B\u00ec\u000e\u00edl\u000f\u00d4]\u00b5\u00ba*\u008e\n\u00da{\u00d9\u0019O\u001dj\u009dZ\u00ce\u00e7,0\u000b\u0006M\u0099\u00868[|\u00ad\\\u00d10\u001c\u0099M)(\u00ec\u00e7Oo\u001d\u00ff\u00a3h\u00a9\u0014\u00ac\u0085\u00b3\u0019\u001aGo\u00c4D\u0082\u0090\u00e4\u00f4v\u0080W\u00d4\u00d1\u00c7Q\u00b2\u00f2.'\u0081\u00be\ff\u001f< Hc\u00104\u00023\u0018\u00cc\u00be\u0013\u0097\u00cc\u00da8A\u00c7\u0002s\u009c\u00a2lFc\u00903\u00a3\u00d6!Q:&\u0093(\u00f3\u00ce\u00ff\u00e6\u0002\u00a6Q\u00ces\u00f9jV*\u0006\u00e3\u00c6\u007f\u00a3\u0099\u00f3\u0084lh\u0080\u00cd\u00c6\u00c4\u00d6\u00b6O\u00b5\u00ea\u00d5\u0001\u00f50t\u0090zN".length();
                        var14_7 = 56;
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
                            var18_3[var16_4++] = ThemeConfig.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00bf\u00e8\u00fb\u00d0\u0090ba\u008f\u00d1\u00a1\u009c\u00f5\u001f\u00ef\u00acJ\u0093\u00ef\u00b6_J\u009d \u00fa %\u0093ir\u00f8\u00c4k9\u00d46c\u0004\u00bcm\u00ab\u00b6j\u0015Z\u00e8\u00d4\u00dc3\u0012S\u008aM?\u0085\u00dcq\u00f7";
                            var17_6 = "\u00bf\u00e8\u00fb\u00d0\u0090ba\u008f\u00d1\u00a1\u009c\u00f5\u001f\u00ef\u00acJ\u0093\u00ef\u00b6_J\u009d \u00fa %\u0093ir\u00f8\u00c4k9\u00d46c\u0004\u00bcm\u00ab\u00b6j\u0015Z\u00e8\u00d4\u00dc3\u0012S\u008aM?\u0085\u00dcq\u00f7".length();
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
                            var18_3[var16_4++] = ThemeConfig.a(var19_9).intern();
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
                ThemeConfig.b = var18_3;
                ThemeConfig.d = new String[41];
                ThemeConfig.i = new HashMap<K, V>(13);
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
                var6_12 = new long[28];
                var3_13 = 0;
                var4_14 = "\u00f5\u0015\u00bd\u00de\u008a\u00cfO\u00b8%\u009e \u00a3q\u00f3k\u00ffk\u00bc\u00a9U\u00b0{VlJO\u0089\u00f3\u0082RI\u0087\u0092v6T\u00a7\u00fb\u00d0\u00d5>\u0081\u00ed\u00e3\u000ex@l\u001c\u00e6\u0095836R\u0001\u0001\u00ae\u00f2:\u009d\u0092\u00d8\u0015\u00cbPV$\u000bp\u0017\u008d\u00ce\u0094\u00b1\u00b3\u00f5::\u00ebi\u009d\u0091\u00cc\u00b8.\u0011\u00d0j\u00a8V5\u00f2\u00057['\u00ad\u00c7Fm\u00ba\u0003g=RE\u00ed\u00fe\u00de\u00c9\u00a4\u00fa\n\u00ff\u00c9!\u009b\u0014\u00d9\u00e8\u00fc\u00cep\u00c4;e\u00c7\u00fb\u00ba\u0011\u00f82\u001aM\u00c1%e\u00f5\u00a4\n= \u008aH\u00d9\u00d3\f\u001a\u0097\u0090f\u0091\u00f7\u0003\u0097\u009a@\u00d2&\u00fa\u0088\u009f\u0014iR\u0000\u00cb\u00cdD\u0097\u00ce(\u00dd[\u0094\u0095\u001e\u00f4\u0000\u00cb|\u0080k\u00a8\u00f3\u00da\u001ca|Y\u0088\u00c0\u000e\u00cad\t\u009c\u0002\u00ce+\u00ac4\u00ef\u00f6\t\u009a\u0001";
                var5_15 = "\u00f5\u0015\u00bd\u00de\u008a\u00cfO\u00b8%\u009e \u00a3q\u00f3k\u00ffk\u00bc\u00a9U\u00b0{VlJO\u0089\u00f3\u0082RI\u0087\u0092v6T\u00a7\u00fb\u00d0\u00d5>\u0081\u00ed\u00e3\u000ex@l\u001c\u00e6\u0095836R\u0001\u0001\u00ae\u00f2:\u009d\u0092\u00d8\u0015\u00cbPV$\u000bp\u0017\u008d\u00ce\u0094\u00b1\u00b3\u00f5::\u00ebi\u009d\u0091\u00cc\u00b8.\u0011\u00d0j\u00a8V5\u00f2\u00057['\u00ad\u00c7Fm\u00ba\u0003g=RE\u00ed\u00fe\u00de\u00c9\u00a4\u00fa\n\u00ff\u00c9!\u009b\u0014\u00d9\u00e8\u00fc\u00cep\u00c4;e\u00c7\u00fb\u00ba\u0011\u00f82\u001aM\u00c1%e\u00f5\u00a4\n= \u008aH\u00d9\u00d3\f\u001a\u0097\u0090f\u0091\u00f7\u0003\u0097\u009a@\u00d2&\u00fa\u0088\u009f\u0014iR\u0000\u00cb\u00cdD\u0097\u00ce(\u00dd[\u0094\u0095\u001e\u00f4\u0000\u00cb|\u0080k\u00a8\u00f3\u00da\u001ca|Y\u0088\u00c0\u000e\u00cad\t\u009c\u0002\u00ce+\u00ac4\u00ef\u00f6\t\u009a\u0001".length();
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
                    var4_14 = "l\u00e8[1\u00ca\u00d3\u00c3\u00e4\u008c\u00e1U)\u00cbk\u00aa|";
                    var5_15 = "l\u00e8[1\u00ca\u00d3\u00c3\u00e4\u008c\u00e1U)\u00cbk\u00aa|".length();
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
        ThemeConfig.g = var6_12;
        ThemeConfig.h = new Integer[28];
        ThemeConfig.n = new JsonUtil52(null);
        4083788743651003231L ^ var20;
        var22_20 = new Lazy[13];
        var22_20[0] = null;
        var22_20[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, i(), ()Lkotlinx/serialization/KSerializer;)());
        var22_20[WatermarkWidget] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Lkotlinx/serialization/KSerializer;)());
        var22_20[3] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, D(), ()Lkotlinx/serialization/KSerializer;)());
        var22_20[4] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(), ()Lkotlinx/serialization/KSerializer;)());
        var22_20[5] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Lkotlinx/serialization/KSerializer;)());
        531871570032535377L ^ var20;
        var22_20[6] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, N(), ()Lkotlinx/serialization/KSerializer;)());
        9006875428532387299L ^ var20;
        var22_20[7] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, B(), ()Lkotlinx/serialization/KSerializer;)());
        6392808163919415491L ^ var20;
        var22_20[8] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Lkotlinx/serialization/KSerializer;)());
        6661005208197309212L ^ var20;
        var22_20[9] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Lkotlinx/serialization/KSerializer;)());
        5170662203826763649L ^ var20;
        var22_20[10] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Lkotlinx/serialization/KSerializer;)());
        1610218855529374596L ^ var20;
        var22_20[11] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Lkotlinx/serialization/KSerializer;)());
        1836884625485224033L ^ var20;
        var22_20[12] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Lkotlinx/serialization/KSerializer;)());
        ThemeConfig.c = var22_20;
    }

    public static void H(ModuleBase[] k9Array) {
        t = k9Array;
    }

    public static ModuleBase[] y() {
        return t;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x25D3;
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
                throw new RuntimeException("su/catlean/ThemeConfig", exception);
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
            ThemeConfig.d[n11] = ThemeConfig.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ThemeConfig.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ThemeConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x965;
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
                throw new RuntimeException("su/catlean/ThemeConfig", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ThemeConfig.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ThemeConfig.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ThemeConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ThemeConfig.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ThemeConfig.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

