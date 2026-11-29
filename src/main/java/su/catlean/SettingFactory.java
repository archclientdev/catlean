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
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ReflectionUtil59;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.J05z9;
import su.catlean.Bind;
import su.catlean.SettingGroup;
import su.catlean.ScreenPosition;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.ItemsValue;
import su.catlean.ReflectionUtil158;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn30;
import su.catlean.LambdaFn31;
import su.catlean.LambdaFn32;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.LambdaFn37;
import su.catlean.LambdaFn38;
import su.catlean.LambdaFn39;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn40;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn42;
import su.catlean.LambdaFn43;
import su.catlean.LambdaFn44;

public final class SettingFactory {
    private static int W;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    @NotNull
    public static final BooleanSetting j(int a10, char a11, @NotNull ModuleApi $this$setting, @NotNull String id2, boolean defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x6359B806EB4FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DFE595E5C720CL ^ l10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF4AD7D14C6BD6L ^ l10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BECAFD4640034DL ^ l10))));
        BooleanSetting zo2 = new BooleanSetting((short)n10, id2, defaultValue, n11, n12, group, visible);
        ((Collection)$this$setting.B()).add(zo2);
        return zo2;
    }

    public static /* synthetic */ BooleanSetting R(ModuleApi il2, String string, boolean bl2, SettingGroup pj2, Function0 function0, int n10, long l10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x33D5C1DD4ACCL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        int n14 = n10 & SettingFactory.b("u", (int)28976, (long)(0xA235C26E8B16DC7L ^ l10));
        if (l10 > 0L) {
            if (n14 != 0) {
                function0 = SettingFactory::W;
            }
            n14 = n11;
        }
        return SettingFactory.j(n14, (char)n12, il2, string, bl2, pj2, function0, (char)n13);
    }

    @NotNull
    public static final LambdaFn29 h(@NotNull ModuleApi $this$setting, int a10, @NotNull String id2, int defaultValue, char a11, char a12, @NotNull IntRange range, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x49E5E0DCFE5L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5D96FE38BEC38FL ^ l10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF2270B7AEDA55L ^ l10))));
        Intrinsics.checkNotNullParameter(range, (String)((Object)SettingFactory.a("h", (int)13947, (long)(0x55273AE0000AE5C3L ^ l10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEA25A20A2B2CEL ^ l10))));
        LambdaFn29 z02 = new LambdaFn29(id2, l11, defaultValue, range, group, visible);
        ((Collection)$this$setting.B()).add(z02);
        return z02;
    }

    public static /* synthetic */ LambdaFn29 o(ModuleApi il2, String string, int n10, IntRange intRange, long l10, SettingGroup pj2, Function0 function0, int n11, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x7C0A420C7589L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        if ((n11 & SettingFactory.b("u", (int)28976, (long)(0xA237B5E0D82E301L ^ l10))) != 0) {
            pj2 = null;
        }
        if ((n11 & SettingFactory.b("u", (int)14172, (long)(0x626B578495DFA568L ^ l10))) != 0) {
            function0 = SettingFactory::h;
        }
        return SettingFactory.h(il2, n12, string, n10, (char)n13, (char)n14, intRange, pj2, function0);
    }

    @NotNull
    public static final LambdaFn33 o(@NotNull ModuleApi $this$setting, @NotNull String id2, float defaultValue, @NotNull ClosedFloatingPointRange range, @Nullable SettingGroup group, long a10, @NotNull Function0 visible, short a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x39E8B6B5EB31L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)28454, (long)(0x37BFE065235C0609L ^ l10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF4A28177F60C7L ^ l10))));
        Intrinsics.checkNotNullParameter(range, (String)((Object)SettingFactory.a("h", (int)19205, (long)(0x36361B30D20A227L ^ l10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BECA028073085CL ^ l10))));
        LambdaFn33 zc2 = new LambdaFn33(id2, defaultValue, range, group, visible, l11);
        ((Collection)$this$setting.B()).add(zc2);
        return zc2;
    }

    public static /* synthetic */ LambdaFn33 g(ModuleApi il2, String string, float f10, ClosedFloatingPointRange closedFloatingPointRange, SettingGroup pj2, Function0 function0, int n10, long l10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x6729EEA67DCAL;
        long l12 = l11 >>> 16;
        int n11 = (int)(l11 << 48 >>> 48);
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA23082501F951D0L ^ l10))) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)14172, (long)(0x626B24FF99A417B9L ^ l10))) != 0) {
            function0 = SettingFactory::w;
        }
        return SettingFactory.o(il2, string, f10, closedFloatingPointRange, pj2, l12, function0, (short)n11);
    }

    @NotNull
    public static final LambdaFn37 m(@NotNull ModuleApi $this$setting, @NotNull String id2, long a10, @NotNull String defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x134A7A291316L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DC9E013276171L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF7D6E9C3778ABL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)27093, (long)(0x18D25190C08E1898L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEFD440B3B1030L ^ a10))));
        LambdaFn37 zl2 = new LambdaFn37(id2, defaultValue, group, visible, l10);
        ((Collection)$this$setting.B()).add(zl2);
        return zl2;
    }

    public static /* synthetic */ LambdaFn37 P(ModuleApi il2, String string, long l10, String string2, SettingGroup pj2, Function0 function0, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x14C63D86E2DBL;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA234C8C5991D6ADL ^ l10))) != 0) {
            function0 = SettingFactory::f;
        }
        return SettingFactory.m(il2, string, l11, string2, pj2, function0);
    }

    @NotNull
    public static final LambdaFn30 M(@NotNull ModuleApi $this$setting, @NotNull String id2, long a10, @NotNull Bind defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x6441421EBB5EL;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DA19CE12D3DC1L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF15126E3D241BL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x709124BB9BB9BCA7L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BE9538F9314C80L ^ a10))));
        LambdaFn30 z72 = new LambdaFn30(l10, id2, defaultValue, visible);
        z72.F(group);
        ((Collection)$this$setting.B()).add(z72);
        return z72;
    }

    public static /* synthetic */ LambdaFn30 b(int n10, ModuleApi il2, String string, char c10, Bind n_2, SettingGroup pj2, Function0 function0, int n11, Object object, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x14D634B40F9CL;
        if ((n11 & 4) != 0) {
            pj2 = null;
        }
        if ((n11 & SettingFactory.b("u", (int)28976, (long)(0xA2324E0A2A9675AL ^ l10))) != 0) {
            function0 = SettingFactory::H;
        }
        return SettingFactory.M(il2, string, l11, n_2, pj2, function0);
    }

    @NotNull
    public static final LambdaFn41 N(@NotNull ModuleApi $this$setting, @NotNull String id2, @NotNull Enum defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x1A78A379322CL;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5D9D888B001F7EL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF2906041006A4L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x709118AFF1949E18L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEA92C931C6E3FL ^ a10))));
        LambdaFn41 zr2 = new LambdaFn41(id2, l10, defaultValue, group, visible);
        ((Collection)$this$setting.B()).add(zr2);
        return zr2;
    }

    public static /* synthetic */ LambdaFn41 M(ModuleApi il2, String string, Enum enum_, SettingGroup pj2, Function0 function0, int n10, Object object, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x6236ED76E04DL;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA236E141146AA34L ^ l10))) != 0) {
            function0 = SettingFactory::s;
        }
        return SettingFactory.N(il2, string, enum_, pj2, function0, l11);
    }

    @NotNull
    public static final LambdaFn44 a(@NotNull ModuleApi $this$setting, @NotNull String id2, char a10, @NotNull ScreenPosition defaultValue, @Nullable SettingGroup group, long a11, @NotNull Function0 visible) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
        long l11 = l10 ^ 0x64F617D81AF9L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DDFA46F75FC0BL ^ l10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF6B2AE065E5D1L ^ l10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x70915A8315E17D6DL ^ l10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEEB0077698D4AL ^ l10))));
        LambdaFn44 zy2 = new LambdaFn44(id2, defaultValue, l11, group, visible);
        $this$setting.B().add(zy2);
        return zy2;
    }

    public static /* synthetic */ LambdaFn44 K(ModuleApi il2, String string, ScreenPosition r12, SettingGroup pj2, Function0 function0, int n10, Object object, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x696048C793A9L;
        int n11 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA23276E50823AA5L ^ l10))) != 0) {
            function0 = SettingFactory::I;
        }
        return SettingFactory.a(il2, string, (char)n11, r12, pj2, l12, function0);
    }

    @NotNull
    public static final LambdaFn43 M(@NotNull ModuleApi $this$setting, long a10, @NotNull String id2, @NotNull Color defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x3A74671F397FL;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DE35E23A1E05BL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF57D0ACB1F981L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x709166795935613DL ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BED7FA3BBD911AL ^ a10))));
        LambdaFn43 zv2 = new LambdaFn43(id2, defaultValue, group, visible, l10);
        $this$setting.B().add(zv2);
        return zv2;
    }

    public static /* synthetic */ LambdaFn43 F(ModuleApi il2, String string, Color color, SettingGroup pj2, Function0 function0, int n10, long l10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x189FED2725B9L;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA236A6BB9B690E5L ^ l10))) != 0) {
            function0 = SettingFactory::n;
        }
        return SettingFactory.M(il2, l11, string, color, pj2, function0);
    }

    @NotNull
    public static final LambdaFn40 l(@NotNull ModuleApi $this$setting, @NotNull String id2, @NotNull J05z9 defaultValue, @Nullable SettingGroup group, long a10, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x160ADE0DF2B7L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DA9F195C7FC5DL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF1D7F1AD7E587L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x70912CD6EF537D3BL ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BE9D558DDB8D1CL ^ a10))));
        LambdaFn40 zq2 = new LambdaFn40(l10, id2, defaultValue, group, visible);
        $this$setting.B().add(zq2);
        return zq2;
    }

    public static /* synthetic */ LambdaFn40 K(ModuleApi il2, int n10, String string, J05z9 kq2, SettingGroup pj2, short s10, Function0 function0, char c10, int n11, Object object) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3F76121CF7AFL;
        if ((n11 & 4) != 0) {
            pj2 = null;
        }
        if ((n11 & SettingFactory.b("u", (int)26515, (long)(0x6C7A7B2D2233C851L ^ l10))) != 0) {
            function0 = SettingFactory::b;
        }
        return SettingFactory.l(il2, string, kq2, pj2, l11, function0);
    }

    @NotNull
    public static final LambdaFn31 K(long a10, @NotNull ModuleApi $this$setting, @NotNull String id2, @NotNull ReflectionUtil158 defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x27EBD3D26612L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5D88F4693062D3L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF3C7AE6207B09L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x70910DD313A4E3B5L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEBC50712C1392L ^ a10))));
        LambdaFn31 z92 = new LambdaFn31(id2, defaultValue, group, l10, visible);
        $this$setting.B().add(z92);
        return z92;
    }

    public static /* synthetic */ LambdaFn31 d(ModuleApi il2, String string, long l10, ReflectionUtil158 vh2, SettingGroup pj2, Function0 function0, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x566FDACBA71FL;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA234F31C4CB90CBL ^ l10))) != 0) {
            function0 = SettingFactory::r;
        }
        return SettingFactory.K(l11, il2, string, vh2, pj2, function0);
    }

    @NotNull
    public static final LambdaFn32 W(@NotNull ModuleApi $this$setting, @NotNull String id2, long a10, @NotNull ItemsValue defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x71AD46FCF86FL;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DE443A9B0D7C0L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF50CD26A0CE1AL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x70916164D32456A6L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BED0E7B1ACA681L ^ a10))));
        LambdaFn32 z_2 = new LambdaFn32(l10, id2, defaultValue, group, visible);
        $this$setting.B().add(z_2);
        return z_2;
    }

    public static /* synthetic */ LambdaFn32 M(ModuleApi il2, String string, ItemsValue uj2, SettingGroup pj2, Function0 function0, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x5F50515F90CBL;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA232AB98FDF120CL ^ l10))) != 0) {
            function0 = SettingFactory::G;
        }
        return SettingFactory.W(il2, string, l11, uj2, pj2, function0);
    }

    @NotNull
    public static final LambdaFn39 F(long a10, @NotNull ModuleApi $this$setting, @NotNull String id2, @NotNull Function0 defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x2DAB52F57F04L;
        long l12 = l10 ^ 0x71692239A895L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DF40677F54A20L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF4088F8E553FAL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x709171210D61CB46L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEC0A26FE93B61L ^ a10))));
        Function0 function0 = visible;
        SettingGroup pj2 = group;
        LambdaFn42 zu2 = new LambdaFn42(l12, defaultValue);
        LambdaFn39 zPhaseWidget = new LambdaFn39(id2, l11, zu2, pj2, function0);
        $this$setting.B().add(zPhaseWidget);
        return zPhaseWidget;
    }

    public static /* synthetic */ LambdaFn39 w(ModuleApi il2, String string, byte by2, Function0 function0, SettingGroup pj2, int n10, Function0 function02, int n11, int n12, Object object) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x57A30AF502FEL;
        if ((n11 & 4) != 0) {
            pj2 = null;
        }
        if ((n11 & SettingFactory.b("u", (int)28976, (long)(0xA23320F0A301DD9L ^ l10))) != 0) {
            function02 = SettingFactory::R;
        }
        return SettingFactory.F(l11, il2, string, function0, pj2, function02);
    }

    @NotNull
    public static final LambdaFn38 d(long a10, @NotNull ModuleApi $this$setting, @NotNull String id2, @NotNull ReflectionUtil59 defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x2D1D1D235DE2L;
        Intrinsics.checkNotNullParameter($this$setting, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DCB01694271B9L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF7F8FE6526863L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x70914E2613D6F0DFL ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEFFA5715E00F8L ^ a10))));
        LambdaFn38 zm2 = new LambdaFn38(id2, defaultValue, l10, group, visible);
        $this$setting.B().add(zm2);
        return zm2;
    }

    public static /* synthetic */ LambdaFn38 v(ModuleApi il2, String string, long l10, ReflectionUtil59 g02, SettingGroup pj2, Function0 function0, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x629B41725F48L;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA2338305F007BF6L ^ l10))) != 0) {
            function0 = SettingFactory::t;
        }
        return SettingFactory.d(l11, il2, string, g02, pj2, function0);
    }

    @NotNull
    public static final LambdaFn36 a(@NotNull ModuleApi $this$group, @NotNull String id2, @NotNull EnumHolder108 type, @NotNull Function0 visible, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x40D817C6253EL;
        long l12 = l10 ^ 0x7C91DA6EE909L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter($this$group, (String)((Object)SettingFactory.a("h", (int)4153, (long)(0x2F5DC65B2646A44FL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF72D5A956BD95L ^ a10))));
        Intrinsics.checkNotNullParameter((Object)type, (String)((Object)SettingFactory.a("h", (int)915, (long)(0x6024DC1B6DC37EFL ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEF2FF3E5AD50EL ^ a10))));
        SettingGroup pj2 = new SettingGroup(l11, false, type);
        LambdaFn36 zk2 = new LambdaFn36((short)n10, id2, (short)n11, n12, pj2, visible);
        $this$group.B().add(zk2);
        return zk2;
    }

    public static /* synthetic */ LambdaFn36 G(ModuleApi il2, String string, EnumHolder108 r62, Function0 function0, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x1F895965474AL;
        if ((n10 & WatermarkWidget) != 0) {
            r62 = EnumHolder108.DEFAULT;
        }
        if ((n10 & 4) != 0) {
            function0 = SettingFactory::D;
        }
        return SettingFactory.a(il2, string, r62, function0, l11);
    }

    @NotNull
    public static final LambdaFn36 T(@NotNull ModuleBase parent, @NotNull String id2, @NotNull EnumHolder108 type, @NotNull Function0 visible, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x58EF70BB8E5EL;
        long l12 = l10 ^ 0x64A6BD134269L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(parent, (String)((Object)SettingFactory.a("h", (int)24566, (long)(0x236BAD1D9DAE40E9L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)22204, (long)(0x76FBA720E9C149ADL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)type, (String)((Object)SettingFactory.a("h", (int)2816, (long)(0x5861042D0C9A9417L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)21978, (long)(0x2DB91CF120924AC8L ^ a10))));
        SettingGroup pj2 = new SettingGroup(l11, false, type);
        LambdaFn36 zk2 = new LambdaFn36((short)n10, id2, (short)n11, n12, pj2, visible);
        ((Collection)parent.B()).add(zk2);
        return zk2;
    }

    public static /* synthetic */ LambdaFn36 S(ModuleBase k92, String string, EnumHolder108 r62, long l10, Function0 function0, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x27B1475CE81AL;
        if ((n10 & 4) != 0) {
            r62 = EnumHolder108.DEFAULT;
        }
        if ((n10 & SettingFactory.b("u", (int)28976, (long)(0xA2368777157B232L ^ l10))) != 0) {
            function0 = SettingFactory::c;
        }
        return SettingFactory.T(k92, string, r62, function0, l11);
    }

    @NotNull
    public static final LambdaFn33 t(@NotNull ModuleBase parent, @NotNull String id2, float defaultValue, @NotNull ClosedFloatingPointRange range, @Nullable SettingGroup group, @NotNull Function0 visible, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x5376EDBC241DL;
        Intrinsics.checkNotNullParameter(parent, (String)((Object)SettingFactory.a("h", (int)18337, (long)(0x30D6873FA6A961A1L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF20B64C76AFEBL ^ a10))));
        Intrinsics.checkNotNullParameter(range, (String)((Object)SettingFactory.a("h", (int)13947, (long)(0x55273826FBD2907DL ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEA09CDB7AC770L ^ a10))));
        LambdaFn33 zc2 = new LambdaFn33(id2, defaultValue, range, group, visible, l10);
        ((Collection)parent.B()).add(zc2);
        return zc2;
    }

    public static /* synthetic */ LambdaFn33 b(ModuleBase k92, String string, float f10, ClosedFloatingPointRange closedFloatingPointRange, SettingGroup pj2, long l10, Function0 function0, int n10, Object object) {
        LambdaFn33 zc2;
        block9: {
            boolean bl2;
            block11: {
                block10: {
                    int n11;
                    CallSite callSite;
                    long l11;
                    block7: {
                        block8: {
                            l11 = (l10 = a ^ l10) ^ 0x48F0639D2C98L;
                            callSite = ReflectionInterop.a("A", (long)-3181151583722666051L, (long)l10);
                            try {
                                n11 = n10 & SettingFactory.b("u", (int)9420, (long)(0x4AA85D306F5D1A54L ^ l10));
                                if (callSite != false) break block7;
                                if (n11 == 0) break block8;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            pj2 = null;
                        }
                        n11 = n10 & SettingFactory.b("u", (int)5971, (long)(0x604B5AA85A5B29CCL ^ l10));
                    }
                    if (n11 != 0) {
                        function0 = SettingFactory::B;
                    }
                    try {
                        try {
                            zc2 = SettingFactory.t(k92, string, f10, closedFloatingPointRange, pj2, function0, l11);
                            if (ReflectionInterop.a("A", (long)-3231966720668215729L, (long)l10) != null) break block9;
                            if (callSite == false) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-3173987250425183505L, (long)l10);
        }
        return zc2;
    }

    @NotNull
    public static final LambdaFn29 P(@NotNull ModuleBase parent, short a10, @NotNull String id2, int defaultValue, int a11, @NotNull IntRange range, @Nullable SettingGroup group, @NotNull Function0 visible, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x714D6F0CE92L;
        Intrinsics.checkNotNullParameter(parent, (String)((Object)SettingFactory.a("h", (int)18337, (long)(0x30D68673D58C1568L ^ l10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF21FA3F53DB22L ^ l10))));
        Intrinsics.checkNotNullParameter(range, (String)((Object)SettingFactory.a("h", (int)13947, (long)(0x5527396A88F7E4B4L ^ l10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEA1D0A85FB3B9L ^ l10))));
        LambdaFn29 z02 = new LambdaFn29(id2, l11, defaultValue, range, group, visible);
        ((Collection)parent.B()).add(z02);
        return z02;
    }

    public static /* synthetic */ LambdaFn29 d(ModuleBase k92, String string, int n10, IntRange intRange, SettingGroup pj2, Function0 function0, int n11, long l10, Object object) {
        LambdaFn29 z02;
        block9: {
            int n12;
            CallSite callSite;
            int n13;
            int n14;
            int n15;
            block7: {
                block8: {
                    long l11 = (l10 = a ^ l10) ^ 0x6204356FF4E0L;
                    n15 = (int)(l11 >>> 48);
                    n14 = (int)(l11 << 16 >>> 32);
                    n13 = (int)(l11 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)9181551859064482572L, (long)l10);
                    try {
                        n12 = n11 & SettingFactory.b("u", (int)14172, (long)(0x626B4A006A412576L ^ l10));
                        if (callSite != false) break block7;
                        if (n12 == 0) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    pj2 = null;
                }
                n12 = n11 & SettingFactory.b("u", (int)29163, (long)(0x2D3BAE460DC5E3C0L ^ l10));
            }
            if (n12 != 0) {
                function0 = SettingFactory::A;
            }
            try {
                z02 = SettingFactory.P(k92, (short)n15, string, n10, n14, intRange, pj2, function0, (short)n13);
                Object object2 = callSite;
                if (l10 > 0L) {
                    if (object2 == false) break block9;
                    object2 = 3;
                }
                ReflectionInterop.a("A", (Object)new int[object2], (long)9182812853330820308L, (long)l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return z02;
    }

    @NotNull
    public static final BooleanSetting z(@NotNull ModuleBase parent, long a10, @NotNull String id2, boolean defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x2298FE4AE92EL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(parent, (String)((Object)SettingFactory.a("h", (int)18337, (long)(0x30D6AC9F7DDFA7FDL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF0B16970069B7L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BE8B3C000C012CL ^ a10))));
        BooleanSetting zo2 = new BooleanSetting((short)n10, id2, defaultValue, n11, n12, group, visible);
        ((Collection)parent.B()).add(zo2);
        return zo2;
    }

    public static /* synthetic */ BooleanSetting Y(long l10, ModuleBase k92, String string, boolean bl2, SettingGroup pj2, Function0 function0, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x3A626B0D0F44L;
                CallSite callSite = ReflectionInterop.a("A", (long)3916476154368549437L, (long)l10);
                try {
                    n11 = n10 & SettingFactory.b("u", (int)28976, (long)(0xA231450042D2A2EL ^ l10));
                    if (callSite != false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                pj2 = null;
            }
            n11 = n10 & SettingFactory.b("u", (int)14172, (long)(0x626B388A9C706C47L ^ l10));
        }
        if (n11 != 0) {
            function0 = SettingFactory::F;
        }
        return SettingFactory.z(k92, l11, string, bl2, pj2, function0);
    }

    @NotNull
    public static final LambdaFn41 b(@NotNull ModuleBase parent, @NotNull String id2, @NotNull Enum defaultValue, @Nullable SettingGroup group, long a10, @NotNull Function0 visible) {
        long l10 = (a10 = a ^ a10) ^ 0x443AE1E64521L;
        Intrinsics.checkNotNullParameter(parent, (String)((Object)SettingFactory.a("h", (int)18337, (long)(0x30D6D0CDAC50BFE3L ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)SettingFactory.a("h", (int)2543, (long)(0x47AF7744468F71A9L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)SettingFactory.a("h", (int)4434, (long)(0x709146EDB30BE915L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)SettingFactory.a("h", (int)24951, (long)(0x23BEF76ED1831932L ^ a10))));
        LambdaFn41 zr2 = new LambdaFn41(id2, l10, defaultValue, group, visible);
        ((Collection)parent.B()).add(zr2);
        return zr2;
    }

    public static /* synthetic */ LambdaFn41 O(ModuleBase k92, long l10, String string, Enum enum_, SettingGroup pj2, Function0 function0, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x201F127372B5L;
                CallSite callSite = ReflectionInterop.a("A", (long)6031859630863124434L, (long)l10);
                try {
                    n11 = n10 & SettingFactory.b("u", (int)28976, (long)(0xA23727FACDC4FC1L ^ l10));
                    if (callSite != false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                pj2 = null;
            }
            n11 = n10 & SettingFactory.b("u", (int)14172, (long)(0x626B5EA5348109A8L ^ l10));
        }
        if (n11 != 0) {
            function0 = SettingFactory::v;
        }
        return SettingFactory.b(k92, string, enum_, pj2, l11, function0);
    }

    private static final boolean W() {
        return true;
    }

    private static final boolean h() {
        return true;
    }

    private static final boolean w() {
        return true;
    }

    private static final boolean f() {
        return true;
    }

    private static final boolean H() {
        return true;
    }

    private static final boolean s() {
        return true;
    }

    private static final boolean I() {
        return true;
    }

    private static final boolean n() {
        return true;
    }

    private static final boolean b() {
        return true;
    }

    private static final boolean r() {
        return true;
    }

    private static final boolean G() {
        return true;
    }

    private static final boolean R() {
        return true;
    }

    private static final boolean t() {
        return true;
    }

    private static final boolean D() {
        return true;
    }

    private static final boolean c() {
        return true;
    }

    private static final boolean B() {
        return true;
    }

    private static final boolean A() {
        return true;
    }

    private static final boolean F() {
        return true;
    }

    private static final boolean v() {
        return true;
    }

    public static void N(int n10) {
        W = n10;
    }

    public static int O() {
        return W;
    }

    public static int d() {
        int n10 = SettingFactory.O();
        try {
            if (n10 == 0) {
                return 48;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw SettingFactory.a(numberFormatException);
        }
        return 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SettingFactory.a = KeyCombiner.a(388037250517661272L, 1839214685165513282L, MethodHandles.lookup().lookupClass()).a(17169056664373L);
                        var20 = SettingFactory.a ^ 96166600906555L;
                        SettingFactory.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)108, (long)-4154115805479517406L, (long)var20);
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
                        var18_3 = new String[14];
                        var16_4 = 0;
                        var15_5 = "U(E\u00ae\u00a1\u00edE\u00b7\u00a2yiS(;\u00df\u00d8(!\u008e\u00af\u00b3y\u00e88\u00db\u0018\u00b6,\u0094o1\u0010\u0010\u00bb\r\u001c\u00cb\u00fb\r1\u0002\u00d3\u00e7\u00db\u00a9\u001c/\rr\u0010aP\u00afp\u00de\u00cf#\u00afF\u00d6\u00c2k\u00aa3\u00d0\u00cd\u0010}AirPlace(\u00ba\u00e00&\u009c\u00d1#0\u0085O\u00d0\u0091\u0010H\u00d0\u00cc\u00e8\u00b2\u0007:\u00fdw#\u0013\u00f8+\u0016@~\u0010\u0098\u00d2\u007f\u00f5\u0005\u00e0\u00de\u00fei\u00f0\u00f56\u008f:TraceThrough\u0010.\u00e3\u007f\u009fx\u00d4gV\u00b8\u0019Z\u00e2\t''\u00e7\u0010\"~\u00da\u00de\u0084T\u0098\u008a\u0093L\u00e2\u00ad\u00b2)H[ \u00b0\u0000\u00c6\u00ce\u00e0,\u000b\u00dd\u00d5Zi\u00c3=&\u00a4\u00ebJ[\u0086hb\u009b\u0013T\u008f\u009a\u009f\u0095\u00baz\u00d2Z\u0010\u009c\u00e1V\u00c5\u000e\u00e0]\u0013\u00a9\u00ec\n\u008e+\u00a3\u0081|\u0010\u00b7\nKU\u0084(\u008br\tPS\u00a0Z\u00b5\u0006\u0096\u0010\u009a\u00f2\u0082B_\u00e0(g\u00f4\u009a\u00ce\u0015\u00fc\u00dbk\u00c0";
                        var17_6 = "U(E\u00ae\u00a1\u00edE\u00b7\u00a2yiS(;\u00df\u00d8(!\u008e\u00af\u00b3y\u00e88\u00db\u0018\u00b6,\u0094o1\u0010\u0010\u00bb\r\u001c\u00cb\u00fb\r1\u0002\u00d3\u00e7\u00db\u00a9\u001c/\rr\u0010aP\u00afp\u00de\u00cf#\u00afF\u00d6\u00c2k\u00aa3\u00d0\u00cd\u0010}AirPlace(\u00ba\u00e00&\u009c\u00d1#0\u0085O\u00d0\u0091\u0010H\u00d0\u00cc\u00e8\u00b2\u0007:\u00fdw#\u0013\u00f8+\u0016@~\u0010\u0098\u00d2\u007f\u00f5\u0005\u00e0\u00de\u00fei\u00f0\u00f56\u008f:TraceThrough\u0010.\u00e3\u007f\u009fx\u00d4gV\u00b8\u0019Z\u00e2\t''\u00e7\u0010\"~\u00da\u00de\u0084T\u0098\u008a\u0093L\u00e2\u00ad\u00b2)H[ \u00b0\u0000\u00c6\u00ce\u00e0,\u000b\u00dd\u00d5Zi\u00c3=&\u00a4\u00ebJ[\u0086hb\u009b\u0013T\u008f\u009a\u009f\u0095\u00baz\u00d2Z\u0010\u009c\u00e1V\u00c5\u000e\u00e0]\u0013\u00a9\u00ec\n\u008e+\u00a3\u0081|\u0010\u00b7\nKU\u0084(\u008br\tPS\u00a0Z\u00b5\u0006\u0096\u0010\u009a\u00f2\u0082B_\u00e0(g\u00f4\u009a\u00ce\u0015\u00fc\u00dbk\u00c0".length();
                        var14_7 = 32;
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
                            var18_3[var16_4++] = SettingFactory.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "-6\u00a8|\u00df>Q\u00ff\u00b7D\u00df^\u00e4\u00ae\u00e4\u0084\u0010\u0084\u00ea\u0003\u0015c\nP\u00897\u0018\u00d9c\u0082\u007f\u00fe\u000e";
                            var17_6 = "-6\u00a8|\u00df>Q\u00ff\u00b7D\u00df^\u00e4\u00ae\u00e4\u0084\u0010\u0084\u00ea\u0003\u0015c\nP\u00897\u0018\u00d9c\u0082\u007f\u00fe\u000e".length();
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
                            var18_3[var16_4++] = SettingFactory.a(var19_9).intern();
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
                SettingFactory.b = var18_3;
                SettingFactory.c = new String[14];
                SettingFactory.g = new HashMap<K, V>(13);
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
                var4_14 = "\u001e\u00b5\u00d3t\u00ba\u0007\u009a\u00e6\u00ea]_\u00b9\u008c\u00c6\u00c5\u0080\u00f4C\u00c4&Y\u00df\u00b7\u00f8\u00f3U\u000e\tA\u009b\u0015\u00a3";
                var5_15 = "\u001e\u00b5\u00d3t\u00ba\u0007\u009a\u00e6\u00ea]_\u00b9\u008c\u00c6\u00c5\u0080\u00f4C\u00c4&Y\u00df\u00b7\u00f8\u00f3U\u000e\tA\u009b\u0015\u00a3".length();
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
                    var4_14 = "|\u0099\u00ad?\u0013]\u0080\u00e2\u00c0;F1d\u00bb\u007f\u00ed";
                    var5_15 = "|\u0099\u00ad?\u0013]\u0080\u00e2\u00c0;F1d\u00bb\u007f\u00ed".length();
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
        SettingFactory.e = var6_12;
        SettingFactory.f = new Integer[6];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x854;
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
                throw new RuntimeException("su/catlean/SettingFactory", exception);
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
            SettingFactory.c[n11] = SettingFactory.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SettingFactory.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingFactory" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6C69;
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
                throw new RuntimeException("su/catlean/SettingFactory", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SettingFactory.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SettingFactory.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SettingFactory" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SettingFactory.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SettingFactory.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

