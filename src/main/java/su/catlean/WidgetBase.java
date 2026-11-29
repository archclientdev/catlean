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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.WidgetEditorScreen;
import su.catlean.Internal06;
import su.catlean.ReflectionUtil38;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.RenderShapeBatch;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.CoordWidget;
import su.catlean.SettingFactory;
import su.catlean.ScreenPosition;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil166;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn44;

public abstract class WidgetBase
implements ModuleApi,
Internal06 {
    static final KProperty[] z;
    @NotNull
    private final String J;
    @NotNull
    private final List N;
    @NotNull
    private final List a;
    @NotNull
    private final Icon v;
    @NotNull
    private final BooleanSetting r;
    @NotNull
    private final LambdaFn44 A;
    @NotNull
    private Icon g;
    private boolean Q;
    private float w;
    private float l;
    private float k;
    private float s;
    private boolean C;
    private float M;
    private float y;
    @NotNull
    private final String L;
    private static int[] h;
    private static final long b;
    private static final String[] f;
    private static final String[] o;
    private static final Map q;
    private static final long[] H;
    private static final Integer[] O;
    private static final Map Y;

    public WidgetBase(@NotNull String id2, long a10) {
        block6: {
            StringBuilder stringBuilder;
            long l10 = a10 = b ^ a10;
            long l11 = l10 ^ 0xEB2B45DC85DL;
            long l12 = l10 ^ 0x66B1AEA2DD39L;
            long l13 = l10 ^ 0x1DF916918A5BL;
            Intrinsics.checkNotNullParameter(id2, (String)((Object)WidgetBase.a("m", (int)11805, (long)(0x463C91D001952D08L ^ a10))));
            this.J = id2;
            this.N = new ArrayList();
            this.a = new ArrayList();
            this.v = new Icon((String)((Object)WidgetBase.a("m", (int)21676, (long)(0x3924E85677DCD7BAL ^ a10))), l11, (int)WidgetBase.c("m", (int)15291, (long)(0x46AE7B046025D55AL ^ a10)), (int)WidgetBase.c("m", (int)32594, (long)(0x381CCF567A1411B9L ^ a10)));
            this.r = SettingFactory.R(this, (String)((Object)WidgetBase.a("m", (int)18411, (long)(0x2C02317A26E144FFL ^ a10))), false, null, null, (int)WidgetBase.c("m", (int)32594, (long)(0x381CCF567A1411B9L ^ a10)), l12, null);
            this.A = SettingFactory.K(this, (String)((Object)WidgetBase.a("m", (int)32528, (long)(0x16FA9985D5AF7C1EL ^ a10))), new ScreenPosition(0.5f, 0.5f), null, null, (int)WidgetBase.c("m", (int)32594, (long)(0x381CCF567A1411B9L ^ a10)), null, l13);
            this.g = new Icon(this.J, l11, (int)WidgetBase.c("m", (int)11225, (long)(0x2531E3FB81A14536L ^ a10)), (int)WidgetBase.c("m", (int)25767, (long)(0x6D8F1B2D8A58A50L ^ a10)));
            StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
            WidgetBase nm2 = this;
            boolean bl2 = false;
            Object object = new String[]{"-"};
            object = StringsKt.split$default((CharSequence)this.J, (String[])object, false, 0, (int)WidgetBase.c("m", (int)20814, (long)(0x169308F30EED3FA0L ^ a10)), null);
            boolean bl3 = false;
            Iterator iterator2 = object.iterator();
            while (iterator2.hasNext()) {
                String string;
                int n10;
                Object t10 = iterator2.next();
                String string2 = (String)t10;
                boolean bl4 = false;
                if (a10 <= 0L) break block6;
                StringBuilder stringBuilder3 = stringBuilder2;
                String string3 = string2;
                try {
                    n10 = ((CharSequence)string3).length();
                    if (a10 > 0L) {
                        n10 = n10 > 0 ? 1 : 0;
                    }
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                if (n10 != 0) {
                    char c10 = string3.charAt(0);
                    StringBuilder stringBuilder4 = new StringBuilder();
                    StringBuilder stringBuilder5 = stringBuilder3;
                    int n11 = 0;
                    String string4 = String.valueOf(c10);
                    Intrinsics.checkNotNull(string4, (String)((Object)WidgetBase.a("m", (int)31714, (long)(0x4B2658F35E5F78F5L ^ a10))));
                    String string5 = string4.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string5, (String)((Object)WidgetBase.a("m", (int)17125, (long)(0x639C80255AD4C1E2L ^ a10))));
                    CharSequence charSequence = string5;
                    stringBuilder3 = stringBuilder5;
                    StringBuilder stringBuilder6 = stringBuilder4.append((Object)charSequence);
                    String string6 = string3;
                    n11 = 1;
                    String string7 = string6.substring(n11);
                    Intrinsics.checkNotNullExpressionValue(string7, (String)((Object)WidgetBase.a("m", (int)23725, (long)(0x16F6E7B75FE5FB0L ^ a10))));
                    string = stringBuilder6.append(string7).toString();
                } else {
                    string = string3;
                }
                stringBuilder3.append(string);
                stringBuilder2.append((char)WidgetBase.c("m", (int)16860, (long)(0x73513364E424AF2AL ^ a10)));
                StringsKt.trim(stringBuilder2);
                if (a10 >= 0L) continue;
                break;
            }
            nm2.L = stringBuilder.toString();
        }
    }

    @NotNull
    public final String h() {
        return this.J;
    }

    @Override
    @NotNull
    public List B() {
        return this.N;
    }

    @Override
    @NotNull
    public List F() {
        return this.a;
    }

    public final boolean O(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7D97D1DB389EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)this.r.k((short)n10, this, z[0], (short)n11, n12);
    }

    public final void r(long a10, boolean bl2) {
        long l10 = (a10 = b ^ a10) ^ 0x4F6B245A28F5L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        this.r.P(this, n10, z[0], (short)n11, bl2, (short)n12);
    }

    @NotNull
    public final ScreenPosition f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x52065702E11DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ScreenPosition)this.A.k((short)n10, this, z[1], (short)n11, n12);
    }

    public final void g(int a10, char a11, @NotNull ScreenPosition r12, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x787AA2C5627AL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(r12, (String)((Object)WidgetBase.a("m", (int)30219, (long)(0x38E7CFC24672A83FL ^ l10))));
        this.A.P(this, n10, z[1], (short)n11, r12, (short)n12);
    }

    @NotNull
    public final Icon t() {
        return this.g;
    }

    public final float n() {
        return this.M;
    }

    public final void B(float f10) {
        this.M = f10;
    }

    public final float A() {
        return this.y;
    }

    public final void y(float f10) {
        this.y = f10;
    }

    @NotNull
    public final String W() {
        return this.L;
    }

    @Override
    public void o(short s10, char c10, int n10) {
        block8: {
            WidgetBase nm2;
            long l10;
            block6: {
                long l11;
                long l12 = l11 = (long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32;
                l10 = l12 ^ 0x400962F48737L;
                long l13 = l12 ^ 0x29F8E0C19DC5L;
                int n11 = (int)(l13 >>> 32);
                int n12 = (int)(l13 << 32 >>> 40);
                int n13 = (int)(l13 << 56 >>> 56);
                long l14 = l12 ^ 0x17ED6027017FL;
                CallSite callSite = ReflectionInterop.a("A", (long)5423072991974404690L, (long)l11);
                try {
                    block7: {
                        try {
                            try {
                                nm2 = this;
                                if (callSite == null) break block6;
                                if (!nm2.O(l14)) break block7;
                            }
                            catch (UnsupportedOperationException unsupportedOperationException) {
                                throw new UnsupportedOperationException();
                            }
                            this.l(n11, n12, (byte)n13);
                            if (callSite != null) break block8;
                        }
                        catch (UnsupportedOperationException unsupportedOperationException) {
                            throw new UnsupportedOperationException();
                        }
                    }
                    nm2 = this;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
            }
            nm2.N(l10);
        }
    }

    @Override
    public void N(long l10) {
        long l11 = l10 ^ 0x6F70646B2639L;
        this.r(l11, true);
    }

    @Override
    public void l(int n10, int n11, byte by2) {
        long l10 = (long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56;
        long l11 = l10 ^ 0x681E65E3CCBL;
        this.r(l11, false);
    }

    public abstract void k(@NotNull DrawContext var1, long var2);

    public void O(@NotNull DrawContext context, long a10) {
        Intrinsics.checkNotNullParameter(context, (String)((Object)WidgetBase.a("m", (int)10496, (long)(0x872ACC62B1DFFA1L ^ a10))));
    }

    public void Y(long l10, char c10) {
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void T(long a, @NotNull DrawContext context) {
        block238: {
            block210: {
                block211: {
                    block234: {
                        block233: {
                            block232: {
                                block230: {
                                    block231: {
                                        block212: {
                                            block226: {
                                                block213: {
                                                    block208: {
                                                        block205: {
                                                            block206: {
                                                                block207: {
                                                                    block203: {
                                                                        block168: {
                                                                            block202: {
                                                                                EnumHolder135 = a = WidgetBase.b ^ a;
                                                                                Proxy = EnumHolder135 ^ 82259300917349L;
                                                                                var4_3 = (int)(Proxy >>> 48);
                                                                                var5_4 = (int)(Proxy << 16 >>> 48);
                                                                                var6_5 = (int)(Proxy << 32 >>> 32);
                                                                                var7_6 = EnumHolder135 ^ 115898894298227L;
                                                                                var9_7 = EnumHolder135 ^ 724656393280L;
                                                                                var11_8 = EnumHolder135 ^ 113359996292383L;
                                                                                ShaderManager = EnumHolder135 ^ 12378240424645L;
                                                                                var13_9 = (int)(ShaderManager >>> 32);
                                                                                var14_10 = (int)(ShaderManager << 32 >>> 48);
                                                                                var15_11 = (int)(ShaderManager << 48 >>> 48);
                                                                                var16_12 = EnumHolder135 ^ 43511731125060L;
                                                                                var18_13 = EnumHolder135 ^ 22494930999671L;
                                                                                Internal36 = EnumHolder135 ^ 48637786629993L;
                                                                                var20_14 = (int)(Internal36 >>> 48);
                                                                                var21_15 = (int)(Internal36 << 16 >>> 48);
                                                                                var22_16 = (int)(Internal36 << 32 >>> 32);
                                                                                var23_17 = EnumHolder135 ^ 54146028941282L;
                                                                                ReflectionUtil156 = EnumHolder135 ^ 124524263680825L;
                                                                                var25_18 = (int)(ReflectionUtil156 >>> 56);
                                                                                var26_19 = ReflectionUtil156 << 8 >>> 8;
                                                                                var28_20 = EnumHolder135 ^ 58475227137989L;
                                                                                EnumHolder136 = EnumHolder135 ^ 48052724174195L;
                                                                                var30_21 = (int)(EnumHolder136 >>> 32);
                                                                                var31_22 = (int)(EnumHolder136 << 32 >>> 40);
                                                                                var32_23 = (int)(EnumHolder136 << 56 >>> 56);
                                                                                var33_24 = EnumHolder135 ^ 115495195243590L;
                                                                                var35_25 = EnumHolder135 ^ 85616448582150L;
                                                                                var37_26 = EnumHolder135 ^ 54352623804071L;
                                                                                var39_27 = EnumHolder135 ^ 75971384785039L;
                                                                                var41_28 = EnumHolder135 ^ 29409083760198L;
                                                                                Intrinsics.checkNotNullParameter(context, (String)WidgetBase.a("m", (int)26510, (long)(8105255194622774462L ^ a)));
                                                                                EnumHolder137 = ReflectionInterop.a("A", (long)-3135721995489202837L, (long)a);
                                                                                this.k(context, var35_25);
                                                                                var53_29 = EnumHolder137;
                                                                                var54_30 = RenderShapeBatch.M.R().iterator();
                                                                                block126: while (true) {
                                                                                    ReflectionUtil157 = var54_30.hasNext();
                                                                                    while (ReflectionUtil157 != 0) {
                                                                                        block200: {
                                                                                            block201: {
                                                                                                block197: {
                                                                                                    block198: {
                                                                                                        block199: {
                                                                                                            block195: {
                                                                                                                block196: {
                                                                                                                    block194: {
                                                                                                                        block193: {
                                                                                                                            block191: {
                                                                                                                                block192: {
                                                                                                                                    block186: {
                                                                                                                                        block189: {
                                                                                                                                            block190: {
                                                                                                                                                block187: {
                                                                                                                                                    block188: {
                                                                                                                                                        block184: {
                                                                                                                                                            block185: {
                                                                                                                                                                block181: {
                                                                                                                                                                    block182: {
                                                                                                                                                                        block183: {
                                                                                                                                                                            block179: {
                                                                                                                                                                                block180: {
                                                                                                                                                                                    block177: {
                                                                                                                                                                                        block176: {
                                                                                                                                                                                            block178: {
                                                                                                                                                                                                block175: {
                                                                                                                                                                                                    block173: {
                                                                                                                                                                                                        block172: {
                                                                                                                                                                                                            block174: {
                                                                                                                                                                                                                block171: {
                                                                                                                                                                                                                    block170: {
                                                                                                                                                                                                                        block169: {
                                                                                                                                                                                                                            var55_34 = (WidgetBase)var54_30.next();
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    RenderUtil08 = Intrinsics.areEqual(var55_34, this);
                                                                                                                                                                                                                                    ItemUtil10 = var53_29;
                                                                                                                                                                                                                                    if (a > 0L && a >= 0L) {
                                                                                                                                                                                                                                        if (ItemUtil10 == null) break block168;
                                                                                                                                                                                                                                        if (var53_29 == null) break block169;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    ** GOTO lbl421
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (UnsupportedOperationException v10) {
                                                                                                                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                if (RenderUtil08 != 0) continue block126;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (UnsupportedOperationException v11) {
                                                                                                                                                                                                                                throw new UnsupportedOperationException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                v12 = var55_34;
                                                                                                                                                                                                                                if (var53_29 == null) break block170;
                                                                                                                                                                                                                                v13 = v12.O(var41_28);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (UnsupportedOperationException v14) {
                                                                                                                                                                                                                                throw new UnsupportedOperationException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        if (!v13) continue block126;
                                                                                                                                                                                                                        v12 = var55_34;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    var56_37 = v12.Q(var11_8);
                                                                                                                                                                                                                    var57_40 = var55_34.y + var55_34.Q(var11_8);
                                                                                                                                                                                                                    var58_43 = this.Q(var11_8);
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            v15 = var56_37 == var58_43 ? 0 : (var56_37 < var58_43 ? -1 : 1);
                                                                                                                                                                                                                            v16 = var53_29;
                                                                                                                                                                                                                            if (a > 0L) {
                                                                                                                                                                                                                                if (v16 == null) break block171;
                                                                                                                                                                                                                                if (v15 > 0) break block172;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            ** GOTO lbl106
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (UnsupportedOperationException v17) {
                                                                                                                                                                                                                            throw new UnsupportedOperationException();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        v15 = var58_43 == var57_40 ? 0 : (var58_43 < var57_40 ? -1 : 1);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (UnsupportedOperationException v18) {
                                                                                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        v16 = var53_29;
lbl106:
                                                                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                                                                        if (v16 == null) break block173;
                                                                                                                                                                                                                        if (v15 > 0) break block174;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (UnsupportedOperationException v19) {
                                                                                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    v15 = (float)true;
                                                                                                                                                                                                                    break block173;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (UnsupportedOperationException v20) {
                                                                                                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v15 = (float)false;
                                                                                                                                                                                                            break block173;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v15 = (float)false;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (v15 == false) break block186;
                                                                                                                                                                                                    var56_37 = var55_34.b(var7_6);
                                                                                                                                                                                                    var57_40 = var55_34.b(var7_6) + var55_34.M;
                                                                                                                                                                                                    var58_43 = this.b(var7_6);
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            v21 = var56_37 == var58_43 ? 0 : (var56_37 < var58_43 ? -1 : 1);
                                                                                                                                                                                                            v22 = var53_29;
                                                                                                                                                                                                            if (a > 0L) {
                                                                                                                                                                                                                if (v22 == null) break block175;
                                                                                                                                                                                                                if (v21 > 0) break block176;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            ** GOTO lbl152
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (UnsupportedOperationException v23) {
                                                                                                                                                                                                            throw new UnsupportedOperationException();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v21 = var58_43 == var57_40 ? 0 : (var58_43 < var57_40 ? -1 : 1);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (UnsupportedOperationException v24) {
                                                                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        v22 = var53_29;
lbl152:
                                                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                                                        if (v22 == null) break block177;
                                                                                                                                                                                                        if (v21 > 0) break block178;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (UnsupportedOperationException v25) {
                                                                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v21 = (float)true;
                                                                                                                                                                                                    break block177;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (UnsupportedOperationException v26) {
                                                                                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            v21 = (float)false;
                                                                                                                                                                                            break block177;
                                                                                                                                                                                        }
                                                                                                                                                                                        v21 = (float)false;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (v21 == false) break block186;
                                                                                                                                                                                    var56_37 = (var55_34.Q(var11_8) + var55_34.y + WatermarkWidget.0f) / (float)this.d((byte)var25_18, var26_19);
                                                                                                                                                                                    var57_40 = (var55_34.b(var7_6) + var55_34.M + WatermarkWidget.0f) / (float)this.S(var9_7);
                                                                                                                                                                                    var58_43 = Math.min(5.0f / (float)this.S(var9_7), 1.0f - this.M / (float)this.S(var9_7));
                                                                                                                                                                                    var59_46 = Math.max(5.0f / (float)this.S(var9_7), 1.0f - this.M / (float)this.S(var9_7));
                                                                                                                                                                                    try {
                                                                                                                                                                                        cfr_temp_0 = var55_34.Q(var11_8) - this.Q(var11_8);
                                                                                                                                                                                        v27 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                                                                        if (var53_29 == null) break block179;
                                                                                                                                                                                        if (v27 != false) break block180;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (UnsupportedOperationException v28) {
                                                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                                                    }
                                                                                                                                                                                    v27 = (float)true;
                                                                                                                                                                                    break block179;
                                                                                                                                                                                }
                                                                                                                                                                                v27 = (float)false;
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    if (a > 0L) {
                                                                                                                                                                                        if (v27 != false) break block181;
                                                                                                                                                                                        cfr_tempFixall = var55_34.b(var7_6) - this.b(var7_6);
                                                                                                                                                                                        v27 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                                                                                                                        if (var53_29 == null) break block182;
                                                                                                                                                                                    }
                                                                                                                                                                                    ** GOTO lbl229
                                                                                                                                                                                }
                                                                                                                                                                                catch (UnsupportedOperationException v29) {
                                                                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                                                                }
                                                                                                                                                                                if (v27 != false) break block183;
                                                                                                                                                                            }
                                                                                                                                                                            catch (UnsupportedOperationException v30) {
                                                                                                                                                                                throw new UnsupportedOperationException();
                                                                                                                                                                            }
                                                                                                                                                                            v27 = (float)true;
                                                                                                                                                                            break block182;
                                                                                                                                                                        }
                                                                                                                                                                        v27 = (float)false;
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        if (a >= 0L) {
                                                                                                                                                                            if (v27 != false) {
                                                                                                                                                                                this.f(var28_20).g(RangesKt.coerceIn(var56_37, 5.0f / (float)this.d((byte)var25_18, var26_19), 1.0f));
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl229
                                                                                                                                                                    }
                                                                                                                                                                    catch (UnsupportedOperationException v31) {
                                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    cfr_temp_2 = var55_34.b(var7_6) - this.b(var7_6);
                                                                                                                                                                    v27 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
lbl229:
                                                                                                                                                                    // 3 sources

                                                                                                                                                                    if (var53_29 == null) break block184;
                                                                                                                                                                    if (v27 != false) break block185;
                                                                                                                                                                }
                                                                                                                                                                catch (UnsupportedOperationException v32) {
                                                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                                                }
                                                                                                                                                                v27 = (float)true;
                                                                                                                                                                break block184;
                                                                                                                                                            }
                                                                                                                                                            v27 = (float)false;
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                if (a >= 0L) {
                                                                                                                                                                    if (v27 != false) break block186;
                                                                                                                                                                    cfr_temp_3 = var55_34.Q(var11_8) - this.Q(var11_8);
                                                                                                                                                                    v27 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                                                                                                                                    if (var53_29 == null) break block187;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl304
                                                                                                                                                            }
                                                                                                                                                            catch (UnsupportedOperationException v33) {
                                                                                                                                                                throw new UnsupportedOperationException();
                                                                                                                                                            }
                                                                                                                                                            if (v27 != false) break block188;
                                                                                                                                                        }
                                                                                                                                                        catch (UnsupportedOperationException v34) {
                                                                                                                                                            throw new UnsupportedOperationException();
                                                                                                                                                        }
                                                                                                                                                        v27 = (float)true;
                                                                                                                                                        break block187;
                                                                                                                                                    }
                                                                                                                                                    v27 = (float)false;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        block240: {
                                                                                                                                                            if (a < 0L) break block240;
                                                                                                                                                            if (v27 != false) ** GOTO lbl294
                                                                                                                                                            cfr_temp_4 = var55_34.Q(var11_8) + var55_34.y - (this.Q(var11_8) + this.y);
                                                                                                                                                            v27 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                                                                                                                                                        }
                                                                                                                                                        if (var53_29 == null) break block189;
                                                                                                                                                    }
                                                                                                                                                    catch (UnsupportedOperationException v35) {
                                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                                    }
                                                                                                                                                    if (v27 != false) break block190;
                                                                                                                                                }
                                                                                                                                                catch (UnsupportedOperationException v36) {
                                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                                }
                                                                                                                                                v27 = (float)true;
                                                                                                                                                break block189;
                                                                                                                                            }
                                                                                                                                            v27 = (float)false;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            if (a >= 0L) {
                                                                                                                                                if (v27 == false) break block186;
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl304
lbl294:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            this.f(var28_20).j(RangesKt.coerceIn(var57_40, var58_43, var59_46));
                                                                                                                                        }
                                                                                                                                        catch (UnsupportedOperationException v37) {
                                                                                                                                            throw new UnsupportedOperationException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        cfr_temp_5 = var55_34.b(var7_6) - this.b(var7_6);
                                                                                                                                        v27 = cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 < 0.0f ? -1 : 1);
lbl304:
                                                                                                                                        // 3 sources

                                                                                                                                        if (var53_29 == null) break block191;
                                                                                                                                        if (v27 != false) break block192;
                                                                                                                                    }
                                                                                                                                    catch (UnsupportedOperationException v38) {
                                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                                    }
                                                                                                                                    v27 = (float)true;
                                                                                                                                    break block191;
                                                                                                                                }
                                                                                                                                v27 = (float)false;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (a > 0L) {
                                                                                                                                        if (v27 == false) break block193;
                                                                                                                                        cfr_temp_6 = Math.abs(var55_34.Q(var11_8) + var55_34.y - this.Q(var11_8)) - 10.0f;
                                                                                                                                        v27 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                                                                                                                                    }
                                                                                                                                    v39 = var53_29;
                                                                                                                                    if (a >= 0L) {
                                                                                                                                        if (v39 == null) break block194;
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl344
                                                                                                                                }
                                                                                                                                catch (UnsupportedOperationException v40) {
                                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                                }
                                                                                                                                if (v27 >= 0) break block193;
                                                                                                                            }
                                                                                                                            catch (UnsupportedOperationException v41) {
                                                                                                                                throw new UnsupportedOperationException();
                                                                                                                            }
                                                                                                                            var56_37 = (var55_34.Q(var11_8) + var55_34.y + WatermarkWidget.0f) / (float)this.d((byte)var25_18, var26_19);
                                                                                                                            this.f(var28_20).g(RangesKt.coerceIn(var56_37, 5.0f / (float)this.d((byte)var25_18, var26_19), 1.0f));
                                                                                                                        }
                                                                                                                        v27 = (cfr_temp_7 = var55_34.Q(var11_8) - this.Q(var11_8)) == 0.0f ? 0 : (cfr_temp_7 < 0.0f ? -1 : 1);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        v39 = var53_29;
lbl344:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v39 == null) break block195;
                                                                                                                        if (v27 != false) break block196;
                                                                                                                    }
                                                                                                                    catch (UnsupportedOperationException v42) {
                                                                                                                        throw new UnsupportedOperationException();
                                                                                                                    }
                                                                                                                    v27 = (float)true;
                                                                                                                    break block195;
                                                                                                                }
                                                                                                                v27 = (float)false;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (a > 0L) {
                                                                                                                        if (v27 != false) break block197;
                                                                                                                        cfr_temp_8 = var55_34.Q(var11_8) + var55_34.y - (this.Q(var11_8) + this.y);
                                                                                                                        v27 = cfr_temp_8 == 0.0f ? 0 : (cfr_temp_8 < 0.0f ? -1 : 1);
                                                                                                                    }
                                                                                                                    if (var53_29 == null) break block198;
                                                                                                                }
                                                                                                                catch (UnsupportedOperationException v43) {
                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                }
                                                                                                                if (v27 != false) break block199;
                                                                                                            }
                                                                                                            catch (UnsupportedOperationException v44) {
                                                                                                                throw new UnsupportedOperationException();
                                                                                                            }
                                                                                                            v27 = (float)true;
                                                                                                            break block198;
                                                                                                        }
                                                                                                        v27 = (float)false;
                                                                                                    }
                                                                                                    if (v27 == false) continue block126;
                                                                                                }
                                                                                                try {
                                                                                                    v45 = Math.abs(var55_34.b(var7_6) + var55_34.M - this.b(var7_6));
                                                                                                    if (a < 0L) break block200;
                                                                                                    v46 = 10.0f;
                                                                                                    if (var53_29 == null) break block201;
                                                                                                    cfr_temp_9 = v45 - v46;
                                                                                                    ReflectionUtil157 = cfr_temp_9 == 0.0f ? 0 : (cfr_temp_9 < 0.0f ? -1 : 1);
                                                                                                    if (a < 0L) continue;
                                                                                                    if (ReflectionUtil157 >= 0) continue block126;
                                                                                                }
                                                                                                catch (UnsupportedOperationException v47) {
                                                                                                    throw new UnsupportedOperationException();
                                                                                                }
                                                                                                var56_37 = (var55_34.b(var7_6) + var55_34.M + WatermarkWidget.0f) / (float)this.S(var9_7);
                                                                                                var57_40 = Math.min(5.0f / (float)this.S(var9_7), 1.0f - this.M / (float)this.S(var9_7));
                                                                                                v48 = 5.0f / (float)this.S(var9_7);
                                                                                                v46 = 1.0f - this.M / (float)this.S(var9_7);
                                                                                            }
                                                                                            v45 = Math.max(v48, v46);
                                                                                        }
                                                                                        var58_43 = v45;
                                                                                        v49 = this;
                                                                                        v50 = var28_20;
                                                                                        if (a >= 0L) {
                                                                                            v49.f(v50).j(RangesKt.coerceIn(var56_37, var57_40, var58_43));
                                                                                            if (var53_29 == null) break block126;
                                                                                            continue block126;
                                                                                        }
                                                                                        break block202;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                v49 = this;
                                                                                v50 = var11_8;
                                                                            }
                                                                            RenderUtil08 = (cfr_temp_10 = v49.Q(v50) + this.y - ((float)Mc.H((short)var20_14, (short)var21_15, var22_16).getWindow().getScaledWidth() - 5.0f)) == 0.0f ? 0 : (cfr_temp_10 > 0.0f ? 1 : -1);
                                                                        }
                                                                        try {
                                                                            block204: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ItemUtil10 = var53_29;
lbl421:
                                                                                            // WatermarkWidget sources

                                                                                            if (ItemUtil10 == null) break block203;
                                                                                            if (RenderUtil08 > 0) break block204;
                                                                                        }
                                                                                        catch (UnsupportedOperationException v51) {
                                                                                            throw new UnsupportedOperationException();
                                                                                        }
                                                                                        cfr_temp_11 = Math.abs(this.Q(var11_8) + this.y - (float)Mc.H((short)var20_14, (short)var21_15, var22_16).getWindow().getScaledWidth() - 5.0f) - 60.0f;
                                                                                        v52 = cfr_temp_11 == 0.0f ? 0 : (cfr_temp_11 < 0.0f ? -1 : 1);
                                                                                        v53 = var53_29;
                                                                                        if (a >= 0L) {
                                                                                            if (v53 == null) break block205;
                                                                                        }
                                                                                        ** GOTO lbl466
                                                                                    }
                                                                                    catch (UnsupportedOperationException v54) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                    if (a <= 0L) break block206;
                                                                                    if (v52 >= 0) break block207;
                                                                                }
                                                                                catch (UnsupportedOperationException v55) {
                                                                                    throw new UnsupportedOperationException();
                                                                                }
                                                                            }
                                                                            RenderUtil08 = Mc.H((short)var20_14, (short)var21_15, var22_16).getWindow().getScaledWidth();
                                                                        }
                                                                        catch (UnsupportedOperationException v56) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                    }
                                                                    var54_31 = ((float)RenderUtil08 - this.y - 5.0f) / (float)this.d((byte)var25_18, var26_19);
                                                                    this.f(var28_20).g(RangesKt.coerceIn(var54_31, 5.0f / (float)this.d((byte)var25_18, var26_19), 1.0f));
                                                                }
                                                                v57 = (short)var20_14;
                                                            }
                                                            v52 = (float)(Mc.H((short)v57, (short)((short)var21_15), (int)var22_16).currentScreen instanceof ChatScreen);
                                                        }
                                                        try {
                                                            block209: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v53 = var53_29;
lbl466:
                                                                            // WatermarkWidget sources

                                                                            if (a > 0L) {
                                                                                if (v53 == null) break block208;
                                                                                if (v52 != false) break block209;
                                                                            }
                                                                            ** GOTO lbl498
                                                                        }
                                                                        catch (UnsupportedOperationException v58) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        v52 = (float)(Mc.H((short)((short)var20_14), (short)((short)var21_15), (int)var22_16).currentScreen instanceof WidgetEditorScreen);
                                                                        if (var53_29 == null) break block210;
                                                                    }
                                                                    catch (UnsupportedOperationException v59) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                    if (v52 == false) break block211;
                                                                }
                                                                catch (UnsupportedOperationException v60) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                            }
                                                            v52 = (float)this.Q;
                                                        }
                                                        catch (UnsupportedOperationException v61) {
                                                            throw new UnsupportedOperationException();
                                                        }
                                                    }
                                                    try {
                                                        v53 = var53_29;
lbl498:
                                                        // WatermarkWidget sources

                                                        if (a > 0L) {
                                                            if (v53 == null) break block212;
                                                            if (v52 == false) break block213;
                                                        }
                                                        ** GOTO lbl684
                                                    }
                                                    catch (UnsupportedOperationException v62) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    var54_32 = (this.a() - this.w) / (float)this.d((byte)var25_18, var26_19);
                                                    var55_35 = (this.c() - this.l) / (float)this.S(var9_7);
                                                    this.f(var28_20).g(RangesKt.coerceIn(var54_32, 5.0f / (float)this.d((byte)var25_18, var26_19), 1.0f - (this.y + 5.0f) / (float)this.d((byte)var25_18, var26_19)));
                                                    var56_37 = Math.min(5.0f / (float)this.S(var9_7), 1.0f - this.M / (float)this.S(var9_7));
                                                    var57_40 = Math.max(5.0f / (float)this.S(var9_7), 1.0f - this.M / (float)this.S(var9_7));
                                                    this.f(var28_20).j(RangesKt.coerceIn(var55_35, var56_37, var57_40));
                                                    var58_43 = 0.0f;
                                                    var59_46 = 0.0f;
                                                    var60_48 = 0.0f;
                                                    for (Object var62_68 : RenderShapeBatch.M.R()) {
                                                        block224: {
                                                            block225: {
                                                                block222: {
                                                                    block223: {
                                                                        block220: {
                                                                            block221: {
                                                                                block219: {
                                                                                    block241: {
                                                                                        block218: {
                                                                                            block217: {
                                                                                                block215: {
                                                                                                    block216: {
                                                                                                        block214: {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v52 = (float)Intrinsics.areEqual(var62_68, this);
                                                                                                                    v53 = var53_29;
                                                                                                                    if (a < 0L) ** GOTO lbl684
                                                                                                                    if (a > 0L) {
                                                                                                                        if (v53 == null) break block212;
                                                                                                                        v63 = var53_29;
                                                                                                                    }
                                                                                                                    if (a > 0L) {
                                                                                                                        if (v63 == null) break block214;
                                                                                                                    }
                                                                                                                    ** GOTO lbl543
                                                                                                                }
                                                                                                                catch (UnsupportedOperationException v64) {
                                                                                                                    throw new UnsupportedOperationException();
                                                                                                                }
                                                                                                                if (v52 != false) continue;
                                                                                                            }
                                                                                                            catch (UnsupportedOperationException v65) {
                                                                                                                throw new UnsupportedOperationException();
                                                                                                            }
                                                                                                            v66 = var62_68.O(var41_28);
                                                                                                        }
                                                                                                        try {
                                                                                                            v63 = var53_29;
lbl543:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (a > 0L) {
                                                                                                                if (v63 == null) break block215;
                                                                                                                if (v66) break block216;
                                                                                                            }
                                                                                                            ** GOTO lbl559
                                                                                                        }
                                                                                                        catch (UnsupportedOperationException v67) {
                                                                                                            throw new UnsupportedOperationException();
                                                                                                        }
                                                                                                        if (a >= 0L) continue;
                                                                                                    }
                                                                                                    v66 = this.G(var23_17, var62_68.Q(var11_8) + var62_68.y, this.Q(var11_8) + this.y);
                                                                                                }
                                                                                                try {
                                                                                                    v63 = var53_29;
lbl559:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (a < 0L) ** GOTO lbl585
                                                                                                    if (v63 == null) break block217;
                                                                                                    if (v66) {
                                                                                                    }
                                                                                                    ** GOTO lbl575
                                                                                                }
                                                                                                catch (UnsupportedOperationException v68) {
                                                                                                    throw new UnsupportedOperationException();
                                                                                                }
                                                                                                var58_43 = var62_68.Q(var11_8) + var62_68.y - this.y;
                                                                                                v69 = var62_68;
                                                                                                if (a <= 0L) break block241;
                                                                                                var59_46 = v69.Q(var11_8) + var62_68.y;
                                                                                                try {
                                                                                                    if (var53_29 != null) break block218;
lbl575:
                                                                                                    // WatermarkWidget sources

                                                                                                    v66 = this.G(var23_17, var62_68.Q(var11_8), this.Q(var11_8));
                                                                                                }
                                                                                                catch (UnsupportedOperationException v70) {
                                                                                                    throw new UnsupportedOperationException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                v63 = var53_29;
lbl585:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > 0L) {
                                                                                                    if (v63 == null) break block219;
                                                                                                    if (!v66) break block218;
                                                                                                }
                                                                                                ** GOTO lbl603
                                                                                            }
                                                                                            catch (UnsupportedOperationException v71) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                            var59_46 = var58_43 = var62_68.Q(var11_8);
                                                                                        }
                                                                                        v69 = this;
                                                                                    }
                                                                                    v66 = v69.G(var23_17, var62_68.b(var7_6), this.b(var7_6));
                                                                                }
                                                                                try {
                                                                                    v63 = var53_29;
lbl603:
                                                                                    // WatermarkWidget sources

                                                                                    if (a > 0L) {
                                                                                        if (v63 == null) break block220;
                                                                                        if (!v66) break block221;
                                                                                    }
                                                                                    ** GOTO lbl618
                                                                                }
                                                                                catch (UnsupportedOperationException v72) {
                                                                                    throw new UnsupportedOperationException();
                                                                                }
                                                                                var60_48 = var62_68.b(var7_6);
                                                                            }
                                                                            v66 = (cfr_temp_12 = var59_46 - 0.0f) == 0.0f ? 0 : (cfr_temp_12 < 0.0f ? -1 : 1);
                                                                        }
                                                                        try {
                                                                            v63 = var53_29;
lbl618:
                                                                            // WatermarkWidget sources

                                                                            if (v63 == null) break block222;
                                                                            if (v66) break block223;
                                                                        }
                                                                        catch (UnsupportedOperationException v73) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        v66 = true;
                                                                        break block222;
                                                                    }
                                                                    v66 = false;
                                                                }
                                                                if (!v66) {
                                                                    Intrinsics.checkNotNullExpressionValue(context.getMatrices(), (String)WidgetBase.a("m", (int)31500, (long)(8856340019854299193L ^ a)));
                                                                    v74 = (float)this.S(var9_7) - 5.0f;
                                                                    Intrinsics.checkNotNullExpressionValue(Color.WHITE, (String)WidgetBase.a("m", (int)28613, (long)(371033562651411690L ^ a)));
                                                                    var43_58 = null;
                                                                    var44_59 = WidgetBase.c("m", (int)16307, (long)(4407556248416156028L ^ a));
                                                                    var45_60 = null;
                                                                    var47_62 = v74;
                                                                    var48_63 = var59_46;
                                                                    var49_64 = 5.0f;
                                                                    var50_65 = var59_46;
                                                                    var52_67 = RenderUtil.E;
                                                                    RenderUtil.M(var30_21, var52_67, var31_22, var51_66, var50_65, (byte)var32_23, var49_64, var48_63, var47_62, var46_61, var45_60, (int)var44_59, var43_58);
                                                                    this.f(var28_20).g(var58_43 / (float)this.d((byte)var25_18, var26_19));
                                                                }
                                                                try {
                                                                    cfr_temp_13 = var60_48 - 0.0f;
                                                                    v75 = cfr_temp_13 == 0.0f ? 0 : (cfr_temp_13 < 0.0f ? -1 : 1);
                                                                    if (var53_29 == null) break block224;
                                                                    if (v75 != false) break block225;
                                                                }
                                                                catch (UnsupportedOperationException v76) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                                v75 = (float)true;
                                                                break block224;
                                                            }
                                                            v75 = (float)false;
                                                        }
                                                        if (v75 != false) continue;
                                                        Intrinsics.checkNotNullExpressionValue(context.getMatrices(), (String)WidgetBase.a("m", (int)31500, (long)(8856340019854299193L ^ a)));
                                                        v77 = (float)this.d((byte)var25_18, var26_19) - 5.0f;
                                                        Intrinsics.checkNotNullExpressionValue(Color.WHITE, (String)WidgetBase.a("m", (int)18333, (long)(5175479242120785079L ^ a)));
                                                        var43_58 = null;
                                                        var44_59 = WidgetBase.c("m", (int)16307, (long)(4407556248416156028L ^ a));
                                                        var45_60 = null;
                                                        var47_62 = var60_48;
                                                        var48_63 = v77;
                                                        var49_64 = var60_48;
                                                        var50_65 = 5.0f;
                                                        var52_67 = RenderUtil.E;
                                                        RenderUtil.M(var30_21, var52_67, var31_22, var51_66, var50_65, (byte)var32_23, var49_64, var48_63, var47_62, var46_61, var45_60, (int)var44_59, var43_58);
                                                        v78 = this;
                                                        if (a >= 0L) {
                                                            v78.f(var28_20).j(var60_48 / (float)this.S(var9_7));
                                                            if (var53_29 != null) continue;
                                                        }
                                                        break block226;
                                                    }
                                                }
                                                v78 = this;
                                            }
                                            v52 = (float)v78.C;
                                        }
                                        try {
                                            v53 = var53_29;
lbl684:
                                            // 3 sources

                                            if (a > 0L) {
                                                if (v53 == null) break block210;
                                                if (v52 == false) break block211;
                                            }
                                            ** GOTO lbl867
                                        }
                                        catch (UnsupportedOperationException v79) {
                                            throw new UnsupportedOperationException();
                                        }
                                        var54_33 = 0.0f;
                                        var56_38 = this.B();
                                        var57_41 = false;
                                        var58_44 = var56_38;
                                        var59_47 = new ArrayList<E>();
                                        var60_49 = false;
                                        for (Object var62_68 : var58_44) {
                                            block229: {
                                                block228: {
                                                    block227: {
                                                        var63_71 = (SettingBase)var62_68;
                                                        var64_72 = false;
                                                        try {
                                                            try {
                                                                try {
                                                                    v52 = (float)Intrinsics.areEqual(var63_71.M(), WidgetBase.a("m", (int)24640, (long)(940833255674727282L ^ a)));
                                                                    v80 = var53_29;
                                                                    if (a > 0L) {
                                                                        if (v80 == null) break block210;
                                                                        v80 = var53_29;
                                                                    }
                                                                    if (a > 0L) {
                                                                        if (v80 == null) break block227;
                                                                    }
                                                                    ** GOTO lbl733
                                                                }
                                                                catch (UnsupportedOperationException v81) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                                if (v52 != false) break block228;
                                                            }
                                                            catch (UnsupportedOperationException v82) {
                                                                throw new UnsupportedOperationException();
                                                            }
                                                            v83 = Intrinsics.areEqual(var63_71.M(), WidgetBase.a("m", (int)32187, (long)(4004096431364822659L ^ a)));
                                                        }
                                                        catch (UnsupportedOperationException v84) {
                                                            throw new UnsupportedOperationException();
                                                        }
                                                    }
                                                    try {
                                                        v80 = var53_29;
lbl733:
                                                        // WatermarkWidget sources

                                                        if (v80 == null) break block229;
                                                        if (v83) break block228;
                                                    }
                                                    catch (UnsupportedOperationException v85) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    v83 = true;
                                                    break block229;
                                                }
                                                v83 = false;
                                            }
                                            if (!v83) continue;
                                            var59_47.add(var62_68);
                                            if (var53_29 != null) continue;
                                            break;
                                        }
                                        var55_36 = (List)var59_47;
                                        var59_47 = ((Iterable)var55_36).iterator();
                                        try {
                                            try {
                                                if (a <= 0L) return;
                                                v86 = var59_47;
                                                if (var53_29 == null) break block230;
                                                if (v86.hasNext()) break block231;
                                            }
                                            catch (UnsupportedOperationException v87) {
                                                throw new UnsupportedOperationException();
                                            }
                                            v88 = null;
                                            break block232;
                                        }
                                        catch (UnsupportedOperationException v89) {
                                            throw new UnsupportedOperationException();
                                        }
                                    }
                                    v86 = var59_47.next();
                                }
                                var60_50 = (SettingBase)v86;
                                var61_54 = false;
                                var60_51 = ReflectionUtil61.K((char)var4_3, (char)var5_4, var6_5).e(var39_27, var60_50.m());
                                block130: while (var59_47.hasNext()) {
                                    var61_55 = (SettingBase)var59_47.next();
                                    var62_69 = false;
                                    var61_56 = ReflectionUtil61.K((char)var4_3, (char)var5_4, var6_5).e(var39_27, var61_55.m());
                                    var60_51 = Math.max(var60_51, var61_56);
                                    try {
                                        do {
                                            v90 = var53_29;
                                            if (a >= 0L) {
                                                if (v90 == null) break block233;
                                                v90 = var53_29;
                                            }
                                            if (v90 != null) continue block130;
                                        } while (a < 0L);
                                        break;
                                    }
                                    catch (UnsupportedOperationException v91) {
                                        throw new UnsupportedOperationException();
                                    }
                                }
                                v88 = Float.valueOf(var60_51);
                            }
                            try {
                                if (v88 == null) break block233;
                                v92 = v88.floatValue();
                                break block234;
                            }
                            catch (UnsupportedOperationException v93) {
                                throw new UnsupportedOperationException();
                            }
                        }
                        v92 = 0.0f;
                    }
                    var56_39 = v92 + 23.0f;
                    v94 = context.getMatrices();
                    Intrinsics.checkNotNullExpressionValue(v94, (String)WidgetBase.a("m", (int)31500, (long)(8856340019854299193L ^ a)));
                    ReflectionUtil02.M(v94, this.k, this.s, var56_39, 14.0f * (float)var55_36.size() + 6.0f, 3.0f, var13_9, 1.5f, 0.0f, (char)var14_10, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var15_11, 0.0f, (int)WidgetBase.c("m", (int)24374, (long)(1419035812268710378L ^ a)), null);
                    var57_42 = var55_36;
                    var58_45 = false;
                    for (T var60_52 : var57_42) {
                        block235: {
                            block236: {
                                block237: {
                                    var61_57 = (SettingBase)var60_52;
                                    var62_70 = false;
                                    try {
                                        try {
                                            try {
                                                ReflectionUtil61.K((char)var4_3, (char)var5_4, var6_5).o(var18_13, context, var61_57.m(), this.k + 3.0f, this.s + var54_33 + 3.0f, ColorPalette.I.M());
                                                v95 = context.getMatrices();
                                                Intrinsics.checkNotNullExpressionValue(v95, (String)WidgetBase.a("m", (int)31500, (long)(8856340019854299193L ^ a)));
                                                ReflectionUtil02.M(v95, this.k + var56_39 - 14.0f, this.s + 3.5f + var54_33, 11.0f, 11.0f, 3.0f, var13_9, WatermarkWidget.5f, 0.0f, (char)var14_10, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var15_11, 0.0f, (int)WidgetBase.c("m", (int)24374, (long)(1419035812268710378L ^ a)), null);
                                                v96 = var53_29;
                                                if (a <= 0L) break block235;
                                                if (v96 == null) break block236;
                                                v52 = (float)Intrinsics.areEqual(var61_57.B(), true);
                                                if (var53_29 == null) break block210;
                                            }
                                            catch (UnsupportedOperationException v97) {
                                                throw new UnsupportedOperationException();
                                            }
                                            if (v52 == false) break block237;
                                        }
                                        catch (UnsupportedOperationException v98) {
                                            throw new UnsupportedOperationException();
                                        }
                                        v99 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v99, (String)WidgetBase.a("m", (int)31500, (long)(8856340019854299193L ^ a)));
                                        Icon.J(this.v, (Matrix3x2f)v99, (double)(this.k + var56_39) - 14.5, (double)(this.s + var54_33) + WatermarkWidget.0, 0.0f, 0.0f, ColorPalette.I.O(), null, 0.0f, var33_24, (int)WidgetBase.c("m", (int)16251, (long)(3311715754085841339L ^ a)), null);
                                    }
                                    catch (UnsupportedOperationException v100) {
                                        throw new UnsupportedOperationException();
                                    }
                                }
                                var54_33 += 14.0f;
                            }
                            v96 = var53_29;
                        }
                        if (v96 != null) continue;
                    }
                    if (a <= 0L) return;
                }
                v52 = (float)this.M(var16_12);
            }
            try {
                block239: {
                    try {
                        try {
                            try {
                                v53 = var53_29;
lbl867:
                                // WatermarkWidget sources

                                if (v53 == null) break block238;
                                if (v52 == false) break block239;
                            }
                            catch (UnsupportedOperationException v101) {
                                throw new UnsupportedOperationException();
                            }
                            v52 = (float)(Mc.H((short)((short)var20_14), (short)((short)var21_15), (int)var22_16).currentScreen instanceof ChatScreen);
                            if (a <= 0L || var53_29 == null) break block238;
                        }
                        catch (UnsupportedOperationException v102) {
                            throw new UnsupportedOperationException();
                        }
                        if (v52 == false) {
                        }
                        ** GOTO lbl898
                    }
                    catch (UnsupportedOperationException v103) {
                        throw new UnsupportedOperationException();
                    }
                }
                v52 = (float)(Mc.H((short)((short)var20_14), (short)((short)var21_15), (int)var22_16).currentScreen instanceof WidgetEditorScreen);
            }
            catch (UnsupportedOperationException v104) {
                throw new UnsupportedOperationException();
            }
        }
        try {
            if (v52 == false) return;
lbl898:
            // WatermarkWidget sources

            this.j(var37_26);
            RenderShapeBatch.M.r(this);
            return;
        }
        catch (UnsupportedOperationException v105) {
            throw new UnsupportedOperationException();
        }
    }

    public final void G(@NotNull DrawContext context, long a10, @NotNull String text) {
        long l10 = a10 = b ^ a10;
        long l11 = l10 ^ 0x53687CAC2EF7L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 40);
        int n12 = (int)(l11 << 56 >>> 56);
        long l12 = l10 ^ 0x3B23755089FFL;
        long l13 = l10 ^ 0x35520B73A893L;
        long l14 = l10 ^ 0x1753D25B1D03L;
        long l15 = l10 ^ 0x167163ECCCE5L;
        long l16 = l15 >>> 16;
        int n13 = (int)(l15 << 48 >>> 48);
        long l17 = l10 ^ 0x177F7EB375EAL;
        long l18 = l10 ^ 0x177A06D11690L;
        long l19 = l10 ^ 0x6BF08E9BADECL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)WidgetBase.a("m", (int)26510, (long)(0x707BF4EC545D6932L ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)-1011058945856337689L, (long)a10);
        Intrinsics.checkNotNullParameter(text, (String)((Object)WidgetBase.a("m", (int)10102, (long)(0x15D1A8F6FF9AA9CDL ^ a10))));
        float f10 = ReflectionUtil61.D(l17).e(l14, text);
        CallSite callSite2 = callSite;
        try {
            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)WidgetBase.a("m", (int)31500, (long)(0x7AE858189841F5B5L ^ a10))));
            WidgetBase.x(this, matrix3x2fStack, this.Q(l13), l18, this.b(l12), f10 + 19.0f, 13.0f, 0.0f, false, (int)WidgetBase.c("m", (int)1790, (long)(0x2DFE1973E8E4E5B3L ^ a10)), null);
            Matrix3x2fStack matrix3x2fStack2 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)WidgetBase.a("m", (int)31500, (long)(0x7AE858189841F5B5L ^ a10))));
            WidgetBase.l(this, matrix3x2fStack2, this.Q(l13) + (float)WidgetBase.c("m", (int)29296, (long)(0x69F3AA6B1C1E1138L ^ a10)), this.b(l12) + 3.0f, l19, 0.0f, (int)WidgetBase.c("m", (int)29495, (long)(0x47E3196EBDCC1070L ^ a10)), null);
            Matrix3x2fStack matrix3x2fStack3 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack3, (String)((Object)WidgetBase.a("m", (int)31500, (long)(0x7AE858189841F5B5L ^ a10))));
            WidgetBase.d(this, this.g, matrix3x2fStack3, this.Q(l13) + WatermarkWidget.0f, this.b(l12), 10.0f, 10.0f, 0.0f, (int)WidgetBase.c("m", (int)16307, (long)(0x3D2A9B45E759DCF0L ^ a10)), l16, null, (short)n13);
            this.Y(context, text, n10, n11, this.Q(l13) + 16.0f, this.b(l12) + 1.0f, ColorPalette.I.M(), (byte)n12);
            this.y = f10 + 20.0f;
            this.M = 13.0f;
            if (ReflectionInterop.a("A", (long)-1014482884669803391L, (long)a10) == null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-1039512948220085553L, (long)a10);
            }
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw new UnsupportedOperationException();
        }
    }

    public final void G(@NotNull DrawContext context, @NotNull String header, int a10, int a11, float factor, boolean right) {
        block6: {
            float f10;
            float f11;
            long l10;
            long l11 = l10 = ((long)a10 << 32 | (long)a11 << 32 >>> 32) ^ b;
            long l12 = l11 ^ 0x7EAA9271C59BL;
            int n10 = (int)(l12 >>> 32);
            int n11 = (int)(l12 << 32 >>> 40);
            int n12 = (int)(l12 << 56 >>> 56);
            long l13 = l11 ^ 0x16E19B8D6293L;
            long l14 = l11 ^ 0x1890E5AE43FFL;
            long l15 = l11 ^ 0x3A913C86F66FL;
            long l16 = l11 ^ 0x3BB38D312789L;
            long l17 = l16 >>> 16;
            int n13 = (int)(l16 << 48 >>> 48);
            long l18 = l11 ^ 0x3ABD906E9E86L;
            long l19 = l11 ^ 0x3AB8E80CFDFCL;
            long l20 = l11 ^ 0x463260464680L;
            Intrinsics.checkNotNullParameter(context, (String)((Object)WidgetBase.a("m", (int)26510, (long)(0x707BD92EBA80825EL ^ l10))));
            Intrinsics.checkNotNullParameter(header, (String)((Object)WidgetBase.a("m", (int)445, (long)(0x709988E0BFB6646BL ^ l10))));
            float f12 = ReflectionUtil61.D(l18).e(l15, header);
            CallSite callSite = ReflectionInterop.a("A", (long)1917358047015822219L, (long)l10);
            float f13 = f12 + 24.0f;
            try {
                f11 = this.Q(l14);
                f10 = right ? this.y - f13 : 0.0f;
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                throw new UnsupportedOperationException();
            }
            float f14 = f11 + f10;
            try {
                context.getMatrices().pushMatrix();
                context.getMatrices().translate(f14 + f13 / WatermarkWidget.0f, this.b(l13) + 8.0f);
                context.getMatrices().scale(((Number)RangesKt.coerceIn((Comparable)Float.valueOf(factor), RangesKt.rangeTo(0.0f, WatermarkWidget.0f))).floatValue(), ((Number)RangesKt.coerceIn((Comparable)Float.valueOf(factor), RangesKt.rangeTo(0.0f, WatermarkWidget.0f))).floatValue());
                context.getMatrices().translate(-(f14 + f13 / WatermarkWidget.0f), -(this.b(l13) + 8.0f));
                Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)WidgetBase.a("m", (int)31500, (long)(0x7AE875DA769C1ED9L ^ l10))));
                WidgetBase.x(this, matrix3x2fStack, f14, l19, this.b(l13), f13, 16.0f, 0.0f, false, (int)WidgetBase.c("m", (int)1790, (long)(0x2DFE34B106390EDFL ^ l10)), null);
                Matrix3x2fStack matrix3x2fStack2 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)WidgetBase.a("m", (int)31500, (long)(0x7AE875DA769C1ED9L ^ l10))));
                WidgetBase.d(this, this.g, matrix3x2fStack2, f14 + WatermarkWidget.0f, this.b(l13) + 1.5f, 10.0f, 10.0f, 0.0f, (int)WidgetBase.c("m", (int)7540, (long)(0x4650B15A32ED9551L ^ l10)), l17, null, (short)n13);
                Matrix3x2fStack matrix3x2fStack3 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack3, (String)((Object)WidgetBase.a("m", (int)31500, (long)(0x7AE875DA769C1ED9L ^ l10))));
                WidgetBase.l(this, matrix3x2fStack3, f14 + (float)WidgetBase.c("m", (int)11016, (long)(0x4B701AD39550A326L ^ l10)), this.b(l13) + 4.0f, l20, 0.0f, (int)WidgetBase.c("m", (int)1317, (long)(0x254AA11C21490D0CL ^ l10)), null);
                this.Y(context, header, n10, n11, f14 + 18.0f, this.b(l13) + WatermarkWidget.0f, ColorPalette.I.M(), (byte)n12);
                context.getMatrices().popMatrix();
                Object object = callSite;
                if (a11 < 0) {
                    if (object != null) break block6;
                    object = new int[5];
                }
                ReflectionInterop.a("A", (Object)object, (long)1908553780585290183L, (long)l10);
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                throw new UnsupportedOperationException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void i(long a, int key, @NotNull InputEvent.Action action) {
        block103: {
            block132: {
                block133: {
                    block108: {
                        block106: {
                            block117: {
                                block116: {
                                    block115: {
                                        block114: {
                                            block112: {
                                                block113: {
                                                    block134: {
                                                        block107: {
                                                            block105: {
                                                                block99: {
                                                                    block104: {
                                                                        block101: {
                                                                            block100: {
                                                                                EnumHolder135 = a = WidgetBase.b ^ a;
                                                                                Proxy = EnumHolder135 ^ 137538446177172L;
                                                                                var5_4 = (int)(Proxy >>> 48);
                                                                                var6_5 = (int)(Proxy << 16 >>> 48);
                                                                                var7_6 = (int)(Proxy << 32 >>> 32);
                                                                                var8_7 = EnumHolder135 ^ 17959591733429L;
                                                                                var10_8 = EnumHolder135 ^ 43134493642220L;
                                                                                var12_9 = EnumHolder135 ^ 126302660340606L;
                                                                                var14_10 = ReflectionInterop.a("A", (long)-4068269223306084710L, (long)a);
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                ShaderManager = action;
                                                                                                if (var14_10 == null) break block99;
                                                                                                Intrinsics.checkNotNullParameter((Object)ShaderManager, (String)WidgetBase.a("m", (int)30167, (long)(2563151410957798658L ^ a)));
                                                                                                if (key == 0) {
                                                                                                }
                                                                                                ** GOTO lbl102
                                                                                            }
                                                                                            catch (UnsupportedOperationException Internal36) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                            if (!this.C) break block100;
                                                                                        }
                                                                                        catch (UnsupportedOperationException ReflectionUtil156) {
                                                                                            throw new UnsupportedOperationException();
                                                                                        }
                                                                                        EnumHolder136 = action;
                                                                                        EnumHolder137 = InputEvent.Action.Press;
                                                                                        if (a <= 0L || var14_10 == null) break block101;
                                                                                    }
                                                                                    catch (UnsupportedOperationException ReflectionUtil157) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                    if (EnumHolder136 != EnumHolder137) break block100;
                                                                                }
                                                                                catch (UnsupportedOperationException RenderUtil08) {
                                                                                    throw new UnsupportedOperationException();
                                                                                }
                                                                                var16_11 = this.B();
                                                                                var17_14 = false;
                                                                                var18_17 = var16_11;
                                                                                var19_19 = new ArrayList<E>();
                                                                                var20_22 = false;
                                                                                var21_27 = var18_17.iterator();
                                                                                break block134;
                                                                            }
                                                                            EnumHolder136 = action;
                                                                            EnumHolder137 = InputEvent.Action.Release;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        block102: {
                                                                                            try {
                                                                                                if (EnumHolder136 != EnumHolder137) break block102;
                                                                                                this.Q = false;
                                                                                                RenderShapeBatch.M.M(null);
                                                                                                if (var14_10 != null) break block103;
                                                                                            }
                                                                                            catch (UnsupportedOperationException ItemUtil10) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                        }
                                                                                        if (!this.M(var8_7)) break block103;
                                                                                    }
                                                                                    catch (UnsupportedOperationException v10) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                    if (action != InputEvent.Action.Press) break block103;
                                                                                }
                                                                                catch (UnsupportedOperationException v11) {
                                                                                    throw new UnsupportedOperationException();
                                                                                }
                                                                                v12 = RenderShapeBatch.M.q();
                                                                                if (a <= 0L || var14_10 == null) break block104;
                                                                            }
                                                                            catch (UnsupportedOperationException v13) {
                                                                                throw new UnsupportedOperationException();
                                                                            }
                                                                            if (v12 != null) break block103;
                                                                        }
                                                                        catch (UnsupportedOperationException v14) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        v12 = this;
                                                                    }
                                                                    try {
                                                                        v12.C(var10_8);
                                                                        if (var14_10 != null) break block103;
lbl102:
                                                                        // WatermarkWidget sources

                                                                        ShaderManager = action;
                                                                    }
                                                                    catch (UnsupportedOperationException v15) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (ShaderManager != InputEvent.Action.Press) break block103;
                                                                            v16 = this;
                                                                            if (var14_10 == null) break block105;
                                                                        }
                                                                        catch (UnsupportedOperationException v17) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        if (!v16.M(var8_7)) break block103;
                                                                    }
                                                                    catch (UnsupportedOperationException v18) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                    v16 = this;
                                                                }
                                                                catch (UnsupportedOperationException v19) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                            }
                                                            var15_33 = v16.B();
                                                            var16_13 = false;
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v20 = var15_33;
                                                                            if (var14_10 == null) break block106;
                                                                            if (!(v20 instanceof Collection)) break block107;
                                                                        }
                                                                        catch (UnsupportedOperationException v21) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        v20 = (Collection)var15_33;
                                                                        if (var14_10 == null) break block106;
                                                                    }
                                                                    catch (UnsupportedOperationException v22) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                    if (!v20.isEmpty()) break block107;
                                                                }
                                                                catch (UnsupportedOperationException v23) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                                v24 = false;
                                                                break block108;
                                                            }
                                                            catch (UnsupportedOperationException v25) {
                                                                throw new UnsupportedOperationException();
                                                            }
                                                        }
                                                        v20 = var15_33;
                                                        break block106;
                                                    }
                                                    block82: while (var21_27.hasNext()) {
                                                        v26 /* !! */  = var21_27.next();
lbl172:
                                                        // WatermarkWidget sources

                                                        while (true) {
                                                            block111: {
                                                                block110: {
                                                                    block109: {
                                                                        var22_34 = v26 /* !! */ ;
                                                                        var23_37 = (SettingBase)var22_34;
                                                                        var24_39 = false;
                                                                        try {
                                                                            try {
                                                                                v27 = Intrinsics.areEqual(var23_37.M(), WidgetBase.a("m", (int)24640, (long)(940888500458150019L ^ a)));
                                                                                v28 = var14_10;
                                                                                if (a > 0L) {
                                                                                    if (v28 == null) break block109;
                                                                                    if (v27) break block110;
                                                                                }
                                                                                ** GOTO lbl198
                                                                            }
                                                                            catch (UnsupportedOperationException v29) {
                                                                                throw new UnsupportedOperationException();
                                                                            }
                                                                            v27 = Intrinsics.areEqual(var23_37.M(), WidgetBase.a("m", (int)32187, (long)(4004086796374492530L ^ a)));
                                                                        }
                                                                        catch (UnsupportedOperationException v30) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        v28 = var14_10;
lbl198:
                                                                        // WatermarkWidget sources

                                                                        if (v28 == null) break block111;
                                                                        if (v27) break block110;
                                                                    }
                                                                    catch (UnsupportedOperationException v31) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                    v27 = true;
                                                                    break block111;
                                                                }
                                                                v27 = false;
                                                            }
                                                            if (!v27) continue block82;
                                                            var19_19.add(var22_34);
                                                            if (var14_10 != null) continue block82;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    var15_32 = (List)var19_19;
                                                    v26 /* !! */  = ((Iterable)var15_32).iterator();
                                                    ** while (a <= 0L)
lbl219:
                                                    // 1 sources

                                                    var19_19 = v26 /* !! */ ;
                                                    try {
                                                        try {
                                                            v32 = var19_19;
                                                            if (var14_10 == null) break block112;
                                                            if (v32.hasNext()) break block113;
                                                        }
                                                        catch (UnsupportedOperationException v33) {
                                                            throw new UnsupportedOperationException();
                                                        }
                                                        v34 = null;
                                                        break block114;
                                                    }
                                                    catch (UnsupportedOperationException v35) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                }
                                                v32 = var19_19.next();
                                            }
                                            var20_23 = (SettingBase)v32;
                                            var21_28 = false;
                                            var20_24 = ReflectionUtil61.K((char)var5_4, (char)var6_5, var7_6).e(var12_9, var20_23.m());
                                            block84: while (var19_19.hasNext()) {
                                                var21_29 = (SettingBase)var19_19.next();
                                                var22_35 = false;
                                                var21_30 = ReflectionUtil61.K((char)var5_4, (char)var6_5, var7_6).e(var12_9, var21_29.m());
                                                var20_24 = Math.max(var20_24, var21_30);
                                                try {
                                                    do {
                                                        v36 = var14_10;
                                                        if (a >= 0L) {
                                                            if (v36 == null) break block115;
                                                            v36 = var14_10;
                                                        }
                                                        if (v36 != null) continue block84;
                                                    } while (a <= 0L);
                                                    break;
                                                }
                                                catch (UnsupportedOperationException v37) {
                                                    throw new UnsupportedOperationException();
                                                }
                                            }
                                            v34 = Float.valueOf(var20_24);
                                        }
                                        try {
                                            if (v34 == null) break block115;
                                            v38 = v34.floatValue();
                                            break block116;
                                        }
                                        catch (UnsupportedOperationException v39) {
                                            throw new UnsupportedOperationException();
                                        }
                                    }
                                    v38 = 0.0f;
                                }
                                var16_12 = v38 + 23.0f;
                                var17_15 = 0.0f;
                                var18_17 = var15_32;
                                var19_20 = false;
                                for (T var21_31 : var18_17) {
                                    block126: {
                                        block128: {
                                            block129: {
                                                block127: {
                                                    block124: {
                                                        block123: {
                                                            block125: {
                                                                block122: {
                                                                    block120: {
                                                                        block119: {
                                                                            block121: {
                                                                                block118: {
                                                                                    var22_36 = (SettingBase)var21_31;
                                                                                    var23_38 = false;
                                                                                    var24_40 = this.k + var16_12 - 14.0f;
                                                                                    var25_42 = this.k + var16_12 - 3.0f;
                                                                                    var26_43 = RenderShapeBatch.M.b();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var14_10 == null) break block117;
                                                                                                v40 = var24_40 == var26_43 ? 0 : (var24_40 < var26_43 ? -1 : 1);
                                                                                                v41 = var14_10;
                                                                                                if (a > 0L) {
                                                                                                    if (v41 == null) break block118;
                                                                                                }
                                                                                                ** GOTO lbl315
                                                                                            }
                                                                                            catch (UnsupportedOperationException v42) {
                                                                                                throw new UnsupportedOperationException();
                                                                                            }
                                                                                            if (v40 > 0) break block119;
                                                                                        }
                                                                                        catch (UnsupportedOperationException v43) {
                                                                                            throw new UnsupportedOperationException();
                                                                                        }
                                                                                        v40 = var26_43 == var25_42 ? 0 : (var26_43 < var25_42 ? -1 : 1);
                                                                                    }
                                                                                    catch (UnsupportedOperationException v44) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v41 = var14_10;
lbl315:
                                                                                        // WatermarkWidget sources

                                                                                        if (v41 == null) break block120;
                                                                                        if (v40 > 0) break block121;
                                                                                    }
                                                                                    catch (UnsupportedOperationException v45) {
                                                                                        throw new UnsupportedOperationException();
                                                                                    }
                                                                                    v40 = (float)true;
                                                                                    break block120;
                                                                                }
                                                                                catch (UnsupportedOperationException v46) {
                                                                                    throw new UnsupportedOperationException();
                                                                                }
                                                                            }
                                                                            v40 = (float)false;
                                                                            break block120;
                                                                        }
                                                                        v40 = (float)false;
                                                                    }
                                                                    if (v40 == false) break block126;
                                                                    var24_40 = this.s + 3.5f + var17_15;
                                                                    var25_42 = this.s + 14.5f + var17_15;
                                                                    var26_43 = RenderShapeBatch.M.X();
                                                                    try {
                                                                        try {
                                                                            v47 = var24_40 == var26_43 ? 0 : (var24_40 < var26_43 ? -1 : 1);
                                                                            v48 = var14_10;
                                                                            if (a > 0L) {
                                                                                if (v48 == null) break block122;
                                                                                if (v47 > 0) break block123;
                                                                            }
                                                                            ** GOTO lbl361
                                                                        }
                                                                        catch (UnsupportedOperationException v49) {
                                                                            throw new UnsupportedOperationException();
                                                                        }
                                                                        v47 = var26_43 == var25_42 ? 0 : (var26_43 < var25_42 ? -1 : 1);
                                                                    }
                                                                    catch (UnsupportedOperationException v50) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        v48 = var14_10;
lbl361:
                                                                        // WatermarkWidget sources

                                                                        if (v48 == null) break block124;
                                                                        if (v47 > 0) break block125;
                                                                    }
                                                                    catch (UnsupportedOperationException v51) {
                                                                        throw new UnsupportedOperationException();
                                                                    }
                                                                    v47 = (float)true;
                                                                    break block124;
                                                                }
                                                                catch (UnsupportedOperationException v52) {
                                                                    throw new UnsupportedOperationException();
                                                                }
                                                            }
                                                            v47 = (float)false;
                                                            break block124;
                                                        }
                                                        v47 = (float)false;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (v47 == false) break block126;
                                                                v53 = var22_36;
                                                                if (var14_10 == null) break block127;
                                                            }
                                                            catch (UnsupportedOperationException v54) {
                                                                throw new UnsupportedOperationException();
                                                            }
                                                            if (!(v53.B() instanceof Boolean)) break block126;
                                                        }
                                                        catch (UnsupportedOperationException v55) {
                                                            throw new UnsupportedOperationException();
                                                        }
                                                        Intrinsics.checkNotNull(var22_36, (String)WidgetBase.a("m", (int)25894, (long)(7829861974990577147L ^ a)));
                                                        v53 = var22_36;
                                                    }
                                                    catch (UnsupportedOperationException v56) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                }
                                                var24_41 = v53;
                                                try {
                                                    v57 = var24_41;
                                                    v58 = (Boolean)var24_41.B();
                                                    if (var14_10 == null) break block128;
                                                    if (v58) break block129;
                                                }
                                                catch (UnsupportedOperationException v59) {
                                                    throw new UnsupportedOperationException();
                                                }
                                                v58 = true;
                                                break block128;
                                            }
                                            v58 = false;
                                        }
                                        v57.v(v58);
                                    }
                                    var17_15 += 14.0f;
                                    if (var14_10 != null) continue;
                                    break;
                                }
                                if (a > 0L) {
                                    // empty if block
                                }
                            }
                            return;
                        }
                        var17_16 = v20.iterator();
                        block87: while (true) {
                            if (!var17_16.hasNext()) {
                                v24 = false;
                                break;
                            }
                            var18_18 = var17_16.next();
                            var19_21 = (SettingBase)var18_18;
                            var20_26 = false;
                            v60 = Intrinsics.areEqual(var19_21.M(), WidgetBase.a("m", (int)24640, (long)(940888500458150019L ^ a)));
                            do {
                                v61 = var14_10;
                                do {
                                    block131: {
                                        block130: {
                                            if (v61 != null) {
                                                try {
                                                    if (v60) break block130;
                                                    v60 = Intrinsics.areEqual(var19_21.M(), WidgetBase.a("m", (int)32187, (long)(4004086796374492530L ^ a)));
                                                }
                                                catch (UnsupportedOperationException v62) {
                                                    throw new UnsupportedOperationException();
                                                }
                                            }
                                            try {
                                                if (var14_10 == null) break block131;
                                                if (v60) break block130;
                                            }
                                            catch (UnsupportedOperationException v63) {
                                                throw new UnsupportedOperationException();
                                            }
                                            v60 = true;
                                            break block131;
                                        }
                                        v60 = false;
                                    }
                                    if (!v60) continue block87;
                                    v64 = true;
                                    v61 = var14_10;
                                } while (a < 0L);
                            } while (v61 == null);
                            break;
                        }
                    }
                    try {
                        try {
                            if (!v24) break block103;
                            v65 = this;
                            v66 = this.C;
                            if (var14_10 == null) break block132;
                        }
                        catch (UnsupportedOperationException v67) {
                            throw new UnsupportedOperationException();
                        }
                        if (v66) break block133;
                    }
                    catch (UnsupportedOperationException v68) {
                        throw new UnsupportedOperationException();
                    }
                    v66 = true;
                    break block132;
                }
                v66 = false;
            }
            v65.C = v66;
            this.k = RenderShapeBatch.M.b();
            this.s = RenderShapeBatch.M.X();
        }
    }

    protected final void C(long l10) {
        block4: {
            WidgetBase nm2;
            long l11;
            long l12;
            block5: {
                long l13 = l10 = b ^ l10;
                l12 = l13 ^ 0x533A0A81F3DBL;
                l11 = l13 ^ 0x5D4B74A2D2B7L;
                long l14 = l13 ^ 0x34FC0DEE8812L;
                long l15 = l13 ^ 0x166E8713F8C1L;
                int n10 = (int)(l15 >>> 48);
                int n11 = (int)(l15 << 16 >>> 48);
                int n12 = (int)(l15 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-8371181085864627517L, (long)l10);
                try {
                    try {
                        nm2 = this;
                        if (callSite == null) break block4;
                        if (!(nm2 instanceof CoordWidget)) break block5;
                    }
                    catch (UnsupportedOperationException unsupportedOperationException) {
                        throw new UnsupportedOperationException();
                    }
                    GLFW.glfwSetClipboardString((long)Mc.H((short)n10, (short)n11, n12).getWindow().getHandle(), (CharSequence)((int)Mc.f(l14).getX() + " " + (int)Mc.f(l14).getY() + " " + (int)Mc.f(l14).getZ()));
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
            }
            this.w = RenderShapeBatch.M.b() - this.Q(l11);
            this.l = RenderShapeBatch.M.X() - this.b(l12);
            nm2 = this;
        }
        nm2.Q = true;
        RenderShapeBatch.M.M(this);
    }

    public final float Q(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x3CF63A5AA793L;
        int n10 = (int)(l12 >>> 56);
        long l13 = l12 << 8 >>> 8;
        long l14 = l11 ^ 0x7899F9FE4B6FL;
        return this.f(l14).q() * (float)this.d((byte)n10, l13);
    }

    public final float b(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x436EEC1A2186L;
        long l13 = l11 ^ 0x76E887DD6A03L;
        return this.f(l13).s() * (float)this.S(l12);
    }

    protected final float a() {
        return RenderShapeBatch.M.b();
    }

    protected final float c() {
        return RenderShapeBatch.M.X();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    protected final boolean M(long var1Fixall) {
        block27: {
            block28: {
                block25: {
                    block24: {
                        block26: {
                            block23: {
                                block21: {
                                    block20: {
                                        block22: {
                                            block19: {
                                                EnumHolder135 = var1Fixall = WidgetBase.b ^ var1Fixall;
                                                var3_2 = EnumHolder135 ^ 110314251081346L;
                                                var5_3 = EnumHolder135 ^ 116711300593646L;
                                                var8_4 = this.Q(var5_3);
                                                var7_5 = ReflectionInterop.a("A", (long)-5869702928365791334L, (long)var1Fixall);
                                                var9_6 = this.Q(var5_3) + this.y;
                                                var10_7 = this.a();
                                                try {
                                                    try {
                                                        Proxy = var8_4 == var10_7 ? 0 : (var8_4 < var10_7 ? -1 : 1);
                                                        if (var7_5 == null) break block19;
                                                        if (Proxy > 0) break block20;
                                                    }
                                                    catch (UnsupportedOperationException ShaderManager) {
                                                        throw new UnsupportedOperationException();
                                                    }
                                                    Proxy = var10_7 == var9_6 ? 0 : (var10_7 < var9_6 ? -1 : 1);
                                                }
                                                catch (UnsupportedOperationException Internal36) {
                                                    throw new UnsupportedOperationException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var7_5 == null) break block21;
                                                    if (Proxy > 0) break block22;
                                                }
                                                catch (UnsupportedOperationException ReflectionUtil156) {
                                                    throw new UnsupportedOperationException();
                                                }
                                                Proxy = (float)true;
                                                break block21;
                                            }
                                            catch (UnsupportedOperationException EnumHolder136) {
                                                throw new UnsupportedOperationException();
                                            }
                                        }
                                        Proxy = (float)false;
                                        break block21;
                                    }
                                    Proxy = (float)false;
                                }
                                if (Proxy == false) break block28;
                                var8_4 = this.b(var3_2);
                                var9_6 = this.b(var3_2) + this.M;
                                var10_7 = this.c();
                                try {
                                    try {
                                        EnumHolder137 = var8_4 == var10_7 ? 0 : (var8_4 < var10_7 ? -1 : 1);
                                        ReflectionUtil157 = var7_5;
                                        if (var1Fixall > 0L) {
                                            if (ReflectionUtil157 == null) break block23;
                                            if (EnumHolder137 > 0) break block24;
                                        }
                                        ** GOTO lbl74
                                    }
                                    catch (UnsupportedOperationException RenderUtil08) {
                                        throw new UnsupportedOperationException();
                                    }
                                    EnumHolder137 = var10_7 == var9_6 ? 0 : (var10_7 < var9_6 ? -1 : 1);
                                }
                                catch (UnsupportedOperationException ItemUtil10) {
                                    throw new UnsupportedOperationException();
                                }
                            }
                            try {
                                try {
                                    ReflectionUtil157 = var7_5;
lbl74:
                                    // WatermarkWidget sources

                                    if (ReflectionUtil157 == null) break block25;
                                    if (EnumHolder137 > 0) break block26;
                                }
                                catch (UnsupportedOperationException v10) {
                                    throw new UnsupportedOperationException();
                                }
                                EnumHolder137 = 1;
                                break block25;
                            }
                            catch (UnsupportedOperationException v11) {
                                throw new UnsupportedOperationException();
                            }
                        }
                        EnumHolder137 = 0;
                        break block25;
                    }
                    EnumHolder137 = 0;
                }
                try {
                    if (var1Fixall < 0L) break block27;
                    if (EnumHolder137 == 0) break block28;
                    EnumHolder137 = 1;
                    break block27;
                }
                catch (UnsupportedOperationException v12) {
                    throw new UnsupportedOperationException();
                }
            }
            EnumHolder137 = 0;
        }
        return (boolean)EnumHolder137;
    }

    protected final void j(long l10) {
        CallSite callSite;
        long l11 = (l10 = b ^ l10) ^ 0x37FC2DBEB87BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            callSite = RenderShapeBatch.M.q() != null ? WidgetBase.c("m", (int)28259, (long)(0x4FC71E0A86D037ACL ^ l10)) : WidgetBase.c("m", (int)9705, (long)(0x66C34EE419237C36L ^ l10));
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw new UnsupportedOperationException();
        }
        CallSite callSite2 = callSite;
        GLFW.glfwSetCursor((long)Mc.H((short)n10, (short)n11, n12).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)callSite2));
    }

    protected final void Z(float w2, float h10) {
        this.y = w2;
        this.M = h10;
    }

    protected final int S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x63A61882A9CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return Mc.H((short)n10, (short)n11, n12).getWindow().getScaledHeight();
    }

    protected final int d(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x77D3C9EB8DE5L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return Mc.H((short)n10, (short)n11, n12).getWindow().getScaledWidth();
    }

    protected final boolean G(long a10, float n12, float n22) {
        float f10;
        block2: {
            block3: {
                a10 = b ^ a10;
                CallSite callSite = ReflectionInterop.a("A", (long)8803612466907644732L, (long)a10);
                try {
                    float f11 = Math.abs(n12 - n22) - WatermarkWidget.0f;
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (callSite == null) break block2;
                    if (f10 >= 0) break block3;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
                f10 = 1.0f;
                break block2;
            }
            f10 = 0.0f;
        }
        return (boolean)f10;
    }

    protected final void r(@NotNull Matrix3x2fStack m10, float x10, long a10, float y10, float w2, float h10, float a11, boolean batch) {
        block8: {
            Matrix3x2fStack matrix3x2fStack;
            int n10;
            int n11;
            int n12;
            block6: {
                long l10 = (a10 = b ^ a10) ^ 0x3FDDD9FE301DL;
                n12 = (int)(l10 >>> 32);
                n11 = (int)(l10 << 32 >>> 48);
                n10 = (int)(l10 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)9125306503121405875L, (long)a10);
                try {
                    block7: {
                        try {
                            try {
                                matrix3x2fStack = m10;
                                if (callSite == null) break block6;
                                Intrinsics.checkNotNullParameter(matrix3x2fStack, "m");
                                if (!batch) break block7;
                            }
                            catch (UnsupportedOperationException unsupportedOperationException) {
                                throw new UnsupportedOperationException();
                            }
                            RenderShapeBatch.M.L().A(m10, x10, y10, w2, h10, a11);
                            if (callSite != null) break block8;
                        }
                        catch (UnsupportedOperationException unsupportedOperationException) {
                            throw new UnsupportedOperationException();
                        }
                    }
                    matrix3x2fStack = m10;
                }
                catch (UnsupportedOperationException unsupportedOperationException) {
                    throw new UnsupportedOperationException();
                }
            }
            ReflectionUtil02.M(matrix3x2fStack, x10, y10, w2, h10, 3.0f, n12, 1.5f, 0.0f, (char)n11, a11, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)n10, 0.0f, (int)WidgetBase.c("m", (int)8692, (long)(0x5758D591151E4DE0L ^ a10)), null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static void x(WidgetBase var0, Matrix3x2fStack var1Fixall, float var2_2, long var3_3, float var5_4, float var6_5, float var7_6, float var8_7, boolean var9_8, int var10_9, Object var11_10) {
        block11: {
            block10: {
                block8: {
                    block9: {
                        var12_11 = (var3_3 = WidgetBase.b ^ var3_3) ^ 124994060065220L;
                        var14_12 = ReflectionInterop.a("A", (long)7409198648850128834L, (long)var3_3);
                        try {
                            if (var11_10 != null) {
                                throw new UnsupportedOperationException((String)WidgetBase.a("m", (int)3437, (long)(2045085315442808063L ^ var3_3)));
                            }
                        }
                        catch (UnsupportedOperationException EnumHolder135) {
                            throw new UnsupportedOperationException();
                        }
                        try {
                            Proxy = var10_9 & WidgetBase.c("m", (int)25750, (long)(6944021188670525685L ^ var3_3));
                            ShaderManager = var14_12;
                            if (var3_3 >= 0L) {
                                if (ShaderManager == null) break block8;
                                if (Proxy == 0) break block9;
                            }
                            ** GOTO lbl30
                        }
                        catch (UnsupportedOperationException Internal36) {
                            throw new UnsupportedOperationException();
                        }
                        var8_7 = 1.0f;
                    }
                    Proxy = var10_9 & WidgetBase.c("m", (int)16307, (long)(4407518328732339157L ^ var3_3));
                }
                try {
                    ShaderManager = var14_12;
lbl30:
                    // WatermarkWidget sources

                    if (ShaderManager == null) break block10;
                    if (Proxy == 0) break block11;
                }
                catch (UnsupportedOperationException ReflectionUtil156) {
                    throw new UnsupportedOperationException();
                }
                Proxy = 1;
            }
            var9_8 = Proxy;
        }
        var0.r(var1Fixall, var2_2, var12_11, var5_4, var6_5, var7_6, var8_7, var9_8);
    }

    protected final void k(@NotNull Matrix3x2fStack m10, float x10, float y10, float a10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)m10);
        RenderShapeBatch.M.c().add(new ReflectionUtil166(matrix3x2f, x10, y10, 0.5f, 8.5f, a10));
    }

    public static void l(WidgetBase nm2, Matrix3x2fStack matrix3x2fStack, float f10, float f11, long l10, float f12, int n10, Object object) {
        l10 = b ^ l10;
        try {
            if (object != null) {
                throw new UnsupportedOperationException((String)((Object)WidgetBase.a("m", (int)12593, (long)(0x2359D024164093D5L ^ l10))));
            }
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw new UnsupportedOperationException();
        }
        if ((n10 & WidgetBase.c("m", (int)29495, (long)(0x47E35830B7C23C29L ^ l10))) != 0) {
            f12 = 1.0f;
        }
        nm2.k(matrix3x2fStack, f10, f11, f12);
    }

    protected final void c(@NotNull Icon image, @NotNull Matrix3x2fStack m10, char a10, float x10, int a11, float y10, float w2, float h10, char a12, float a13) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x70EBA8CC2C99L;
        Intrinsics.checkNotNullParameter(image, (String)((Object)WidgetBase.a("m", (int)32702, (long)(0x8CA280623A5A2B5L ^ l10))));
        Intrinsics.checkNotNullParameter(m10, "m");
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)m10);
        RenderShapeBatch.M.h().add(new ReflectionUtil38(image, matrix3x2f, x10, y10, w2, h10, a13, l11));
    }

    public static void d(WidgetBase nm2, Icon fs2, Matrix3x2fStack matrix3x2fStack, float f10, float f11, float f12, float f13, float f14, int n10, long l10, Object object, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x5F1357869F47L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 32);
        int n13 = (int)(l12 << 48 >>> 48);
        try {
            if (object != null) {
                throw new UnsupportedOperationException((String)((Object)WidgetBase.a("m", (int)26260, (long)(0x6E8E4A6FB72C257BL ^ l11))));
            }
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            throw new UnsupportedOperationException();
        }
        if ((n10 & WidgetBase.c("m", (int)16307, (long)(0x3D2AA79A002091A0L ^ l11))) != 0) {
            f14 = 1.0f;
        }
        nm2.c(fs2, matrix3x2fStack, (char)n11, f10, n12, f11, f12, f13, (char)n13, f14);
    }

    protected final void Y(@NotNull DrawContext context, @NotNull String s10, int a10, int a11, float x10, float y10, @NotNull Color color, byte a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 40 >>> 32 | (long)a12 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x7BB3F8CED26L;
        long l13 = l11 ^ 0x6EB9868ADAA8L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)WidgetBase.a("m", (int)26510, (long)(0x707B8D2AAC64C670L ^ l10))));
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(color, (String)((Object)WidgetBase.a("m", (int)17348, (long)(0x35914B1B07D46223L ^ l10))));
        LambdaFn10 fc2 = ReflectionUtil61.D(l13);
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)WidgetBase.a("m", (int)17347, (long)(0x70DCEB80EAC46220L ^ l10))));
        LambdaFn10.X(fc2, matrix3x2fStack, s10, x10, y10, color, false, 0, (int)WidgetBase.c("m", (int)5859, (long)(0x7490EDA49CD15AEEL ^ l10)), l12, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WidgetBase.b = KeyCombiner.a(161467168188734870L, 5476529601250160755L, MethodHandles.lookup().lookupClass()).a(40472675681152L);
                        var20 = WidgetBase.b ^ 19442547082965L;
                        WidgetBase.q = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)5102295008549834131L, (long)var20);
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
                        var18_3 = new String[28];
                        var16_4 = 0;
                        var15_5 = "r\u00b7\u0082\u0084@\u00907V\u00d4\u00e8\u00b4\u00b3u\u00b0\u0000\u00a1\u0010\u00c5\u0016\u00e0eW\u00ac\u0086\u00aa\n\u008e\u00e8\u00a0o\u00f7\u00cf\u00b9\u0010\u008er>\u00c85\u00a2[\u00fa\u009e&\u00eb\u00ba\u0003\u0094;\u00f5X\u00e1lv\u00af\u009e\u0092\u001b\u0016\u0007y\u00b3l.\t\u00e0I\r\u00e4\u00dc\u00efW#\u00e9\u00a2\u00c0\u001c\u00e2=:\u009d\u00c9FV]\u00a0\u00c7\u00d9~\u00c3u\u00b0Jv\u00d2\u00f7\u00f9\u00ad\u00960\u000e\u00a3\u00b0\u009f\u00c8*\u00c4\u0003\u00d5\u00e3}\u00d6%\u0089;P\u00c8\u00ffu\u008f\u0004\u00d6f\u00d3\u00f9\u00af\u00c1\u00c0D\t\u00a2q Ao\u00a2z6\u00a5\u0010\u00c0\u000f\u0017\u00e3\u001100\u00c3\u00da\u00c5\u00c4rP.\u00ef) q_\u00ced~\u00aaR\u00b1\u00f8\u00e0 \u00b6\u0016^DD\u00db\u00d3-\u00d7\u0090\u00d7 \u00e4\u00b9\u0088\u00fa;\u00030\u00ac\u001b\u0090\u00d2oU\u0088\u0006<\u0084\u0006\u009aN|\u00cf/}\u00fb\u00e3\u00a3\u00f3\u00ee5\u0097\u00dae\u00cd\u0011\u00e7(\u0098\u00016O3\u0013\u0083\u00de\u00a4\u0004\u00dd\u00e4\u0004\u0088\u00e7\u00adIc\u001b\u00bc\fQ\u00ee\u00a8\u00946,\u00f2\u00e8P\u00b8d\u00eb\u00e5\u0005\u00fe/;\u0002h\u001a\u00acC&\u00cb\u0015R\u00ce\u00135#\u001f\u000b\u00ceDa\u0012\u0000\u00ceEj\u00b5&F\u0001\u00f9_^\u00a0\u0098D\u00d3\u00ff\u00afK\u008d\u0018\u00a6BnO\u0010\u00b0-\u0012\u0000\u00ad\u00de\u00b9\u00c6\u0014q\u00da(\u0016L\u00c0\u00ba\u0092\u0082\u0088$\u00f8\u00cf<b2\u0088\u00c7\u0084\u008f\u0082\u00cf\u000f\u00be\u0087\u008c\u0010\u00c6\u00a0\u00e8\u00d3\u00c1\u00a6\u00fc\u00ec\u00e22y\u001f\u001dmiP \u00f0b\u001e\u00af \u00c0\u008f\u0083<\u0007\u00bdPL\u0098j\u00dcM\u00b2.\u0000\u00aa\t\u0082e\u00d8\u008b=\u0098/\ToolSaver\u0098\u0018$\u00b7\u0005\u009e\u0010\u00c7\u0003aX*\u00b6\u00a2VEK\u00dd+\u00b7\u008b{\u0019\u0086\u00c9\u0095\u0010\u000e\u00a99t\u0013r\u0088\u0090h\u00f7=\u00b4\u00d1tGr\u0010\u00c8\u00bc\u00a2\u00b8T\u00ec\u00dc]cOm\u00a5li\u00f3\b\u0088\u00e9\u00162\u00c8\u00db:\u00cdf\u00be\u00c6\u00a1\u00d5\u00d1\u00803\"`G\u009d\u00f2\u0095\u00e5\u00b9\u00166\u008c\u00fc\u00c6\u00a5\u008bc\u00184e\u00be\u00d1\u00e9 \u00b2\u0086\u0094\u00f3X\u00fd1\t:ZSb3x\u00ac<\u00ab1\u00d5T\u00ea\u00bb\u00d7\u00be8\u00b1\u00ebX\u00c5\u00168Hg\u00f2\u00b44U\u00d3\u00d6\u00db}\u00d8\u00b3 \u0092|\u00ea%\u0091\u00c4H\u00b4\u00af\u00c9\u00d7\u0093\u0092R+\u00fc\u00dd[\u00ae\u00c1\u0012.b\u00dcb\u00a4\u00e0\u00f5*G\u0001\"\u0099\u00dd\u007f\u00f67\u00f6/\u008f\u0010\u00b76\u0016\u00f9W\u0001\u00d1\u001a\u009e1<\u00d9L\u0010^\u0086\u00e5,+\u00ab\u0091\u00bb\u00ccV\u0017Y\u008e.\u00c7\u001ex\u00d5\u00c5G\u0018-\u00ed\u00be\u0006\u00c8\u00c2\u00fc \u00f4\u00cd\f\u0094M\u00beN`\u00c2\u0015\u00be\u0017\u00e0\u00f03\u009eE\u00a4\u00a5;\u0081\u00ec\u00e0i\u00bf\u00f0,\u0017an}\u00c7A\u00a0\u00e3bSQ\u00a1\u0086\u00af\u00eb[|\u008b\u00e6\u008a\u00can\u00c7A\t\u00b9\u001ava\u00fd\u0096\u00ce\u00ea\u00e6\u009b\u00c0^\u00bd\u009bY\u00ec\u00be\u00c3Q\u009a\u00a9\u00e4\u0011IL\u001f\u0007\u00a5\u0080\u0098\u00f3\u00db\"\bu\u00e9\u00bc\u00a3\u0097'\u008dG\u00fd\u00ff)\u00a5;\u00bc\u0006\u00be\u00c5\u00d8?\u000e!\u00c5\u0010=\u00e3\u0085O\u00cf\u00ec\u00f3Q]\u0012\u00ce\u00bc\u001c\u0095\u0010\u00c4 ]\u0085\u00eb'\u000e9\u00d5\u00e6\u00e4\u00fd>Qx\u0016\u00a6\u0096\u008f|\u00ef\u00b1\u0083N\u00f0\u009c\u001d\u00a2\"\u00c4s\u00fbo#\u0088\u00b0cT\u00df\u00ba\n\u0088\u00b0\u00b4%\u0011\u0096\u0019\t\u00e8\u0097\u001dt\u007fQ\u00e6\u0086l\\\u00d7\u00f7\u00f4\u00e9t\u001d/\u00fd%A\u00e1\u001c{5\u00e8\u0014\u00bb2[\u0097\u00bd\u00ac\u0083\r3&\u00b4\u00d1\u00ed\u00fb\u00be1U\u0093\u00bd\u00ce\u00d8Q\u00e9\u009c[f\u00a4\u00d6sCY\u00e3\u0013^\u00a2\u00fa;\u00f9]\u00c3\u008b\u00ac\u00da\u001d5_\u00c2q\u0096\u00b4\u001c0F\u00a4\u0012\u00fc7_W\u009f!~O\u008e^\u00c0lI!\u0094|\u00b5\u009f$\u00dc\u00f3\u0004p{\u001e\u000b\u0089\u00dfC\u00e8N\u0081\u00bb\u00b1\u0005\u0092\u0090F \u00d5@\u0010\u00e4\u0004\u0013\u00802$?$p\u009e\u0001\n\u0019p\u00bfu(\u00ca\u00f2\u008e\u0088]w\u00e01\u00e4\u00bc\u00e5\u008e\u0085\u0091+\u00b5\u00f1\u00a4\u00fdM\u00ac\u00ea^08H\u00d0]\u00c8\u00a9l\u0002&\u000eI\u00f2\u0089t\u00e1\u008f\u0010\u00f7'3\u0015\u00b1\u00bc/\u00bb\u00cc\u009bJf+F\u000e=\u0010\u0016\u0004S\u00d7\u00db\u00e6|K:\u00b6\u00aaJD]c\u0088(WP\u00c8g\u00e1Zmo\u00de\u00d2\u0098\u001a\u00c6X\u00e9UDn\u00ed\u0089\u00d7\b\u00e7dj\u0085^*\u0095\u000312~\u00b8\u0098\u00e4w\u00fe\u00c6\u0006\u0010\u0004\rh/\u00b6\u00b0(\u0098-\u00eb\u00e4Z[u2\u0088\u0010p\u00f6>\u00d4\u0015\u00913\u0093\u00c8\u00f9#\u00f1R\u00cc\u00aa(\u0010>4\u008e\u0083\u00a9A\u00c2\u00c6\u008d!Sa\u001bx\u00c9\u00e6";
                        var17_6 = "r\u00b7\u0082\u0084@\u00907V\u00d4\u00e8\u00b4\u00b3u\u00b0\u0000\u00a1\u0010\u00c5\u0016\u00e0eW\u00ac\u0086\u00aa\n\u008e\u00e8\u00a0o\u00f7\u00cf\u00b9\u0010\u008er>\u00c85\u00a2[\u00fa\u009e&\u00eb\u00ba\u0003\u0094;\u00f5X\u00e1lv\u00af\u009e\u0092\u001b\u0016\u0007y\u00b3l.\t\u00e0I\r\u00e4\u00dc\u00efW#\u00e9\u00a2\u00c0\u001c\u00e2=:\u009d\u00c9FV]\u00a0\u00c7\u00d9~\u00c3u\u00b0Jv\u00d2\u00f7\u00f9\u00ad\u00960\u000e\u00a3\u00b0\u009f\u00c8*\u00c4\u0003\u00d5\u00e3}\u00d6%\u0089;P\u00c8\u00ffu\u008f\u0004\u00d6f\u00d3\u00f9\u00af\u00c1\u00c0D\t\u00a2q Ao\u00a2z6\u00a5\u0010\u00c0\u000f\u0017\u00e3\u001100\u00c3\u00da\u00c5\u00c4rP.\u00ef) q_\u00ced~\u00aaR\u00b1\u00f8\u00e0 \u00b6\u0016^DD\u00db\u00d3-\u00d7\u0090\u00d7 \u00e4\u00b9\u0088\u00fa;\u00030\u00ac\u001b\u0090\u00d2oU\u0088\u0006<\u0084\u0006\u009aN|\u00cf/}\u00fb\u00e3\u00a3\u00f3\u00ee5\u0097\u00dae\u00cd\u0011\u00e7(\u0098\u00016O3\u0013\u0083\u00de\u00a4\u0004\u00dd\u00e4\u0004\u0088\u00e7\u00adIc\u001b\u00bc\fQ\u00ee\u00a8\u00946,\u00f2\u00e8P\u00b8d\u00eb\u00e5\u0005\u00fe/;\u0002h\u001a\u00acC&\u00cb\u0015R\u00ce\u00135#\u001f\u000b\u00ceDa\u0012\u0000\u00ceEj\u00b5&F\u0001\u00f9_^\u00a0\u0098D\u00d3\u00ff\u00afK\u008d\u0018\u00a6BnO\u0010\u00b0-\u0012\u0000\u00ad\u00de\u00b9\u00c6\u0014q\u00da(\u0016L\u00c0\u00ba\u0092\u0082\u0088$\u00f8\u00cf<b2\u0088\u00c7\u0084\u008f\u0082\u00cf\u000f\u00be\u0087\u008c\u0010\u00c6\u00a0\u00e8\u00d3\u00c1\u00a6\u00fc\u00ec\u00e22y\u001f\u001dmiP \u00f0b\u001e\u00af \u00c0\u008f\u0083<\u0007\u00bdPL\u0098j\u00dcM\u00b2.\u0000\u00aa\t\u0082e\u00d8\u008b=\u0098/\ToolSaver\u0098\u0018$\u00b7\u0005\u009e\u0010\u00c7\u0003aX*\u00b6\u00a2VEK\u00dd+\u00b7\u008b{\u0019\u0086\u00c9\u0095\u0010\u000e\u00a99t\u0013r\u0088\u0090h\u00f7=\u00b4\u00d1tGr\u0010\u00c8\u00bc\u00a2\u00b8T\u00ec\u00dc]cOm\u00a5li\u00f3\b\u0088\u00e9\u00162\u00c8\u00db:\u00cdf\u00be\u00c6\u00a1\u00d5\u00d1\u00803\"`G\u009d\u00f2\u0095\u00e5\u00b9\u00166\u008c\u00fc\u00c6\u00a5\u008bc\u00184e\u00be\u00d1\u00e9 \u00b2\u0086\u0094\u00f3X\u00fd1\t:ZSb3x\u00ac<\u00ab1\u00d5T\u00ea\u00bb\u00d7\u00be8\u00b1\u00ebX\u00c5\u00168Hg\u00f2\u00b44U\u00d3\u00d6\u00db}\u00d8\u00b3 \u0092|\u00ea%\u0091\u00c4H\u00b4\u00af\u00c9\u00d7\u0093\u0092R+\u00fc\u00dd[\u00ae\u00c1\u0012.b\u00dcb\u00a4\u00e0\u00f5*G\u0001\"\u0099\u00dd\u007f\u00f67\u00f6/\u008f\u0010\u00b76\u0016\u00f9W\u0001\u00d1\u001a\u009e1<\u00d9L\u0010^\u0086\u00e5,+\u00ab\u0091\u00bb\u00ccV\u0017Y\u008e.\u00c7\u001ex\u00d5\u00c5G\u0018-\u00ed\u00be\u0006\u00c8\u00c2\u00fc \u00f4\u00cd\f\u0094M\u00beN`\u00c2\u0015\u00be\u0017\u00e0\u00f03\u009eE\u00a4\u00a5;\u0081\u00ec\u00e0i\u00bf\u00f0,\u0017an}\u00c7A\u00a0\u00e3bSQ\u00a1\u0086\u00af\u00eb[|\u008b\u00e6\u008a\u00can\u00c7A\t\u00b9\u001ava\u00fd\u0096\u00ce\u00ea\u00e6\u009b\u00c0^\u00bd\u009bY\u00ec\u00be\u00c3Q\u009a\u00a9\u00e4\u0011IL\u001f\u0007\u00a5\u0080\u0098\u00f3\u00db\"\bu\u00e9\u00bc\u00a3\u0097'\u008dG\u00fd\u00ff)\u00a5;\u00bc\u0006\u00be\u00c5\u00d8?\u000e!\u00c5\u0010=\u00e3\u0085O\u00cf\u00ec\u00f3Q]\u0012\u00ce\u00bc\u001c\u0095\u0010\u00c4 ]\u0085\u00eb'\u000e9\u00d5\u00e6\u00e4\u00fd>Qx\u0016\u00a6\u0096\u008f|\u00ef\u00b1\u0083N\u00f0\u009c\u001d\u00a2\"\u00c4s\u00fbo#\u0088\u00b0cT\u00df\u00ba\n\u0088\u00b0\u00b4%\u0011\u0096\u0019\t\u00e8\u0097\u001dt\u007fQ\u00e6\u0086l\\\u00d7\u00f7\u00f4\u00e9t\u001d/\u00fd%A\u00e1\u001c{5\u00e8\u0014\u00bb2[\u0097\u00bd\u00ac\u0083\r3&\u00b4\u00d1\u00ed\u00fb\u00be1U\u0093\u00bd\u00ce\u00d8Q\u00e9\u009c[f\u00a4\u00d6sCY\u00e3\u0013^\u00a2\u00fa;\u00f9]\u00c3\u008b\u00ac\u00da\u001d5_\u00c2q\u0096\u00b4\u001c0F\u00a4\u0012\u00fc7_W\u009f!~O\u008e^\u00c0lI!\u0094|\u00b5\u009f$\u00dc\u00f3\u0004p{\u001e\u000b\u0089\u00dfC\u00e8N\u0081\u00bb\u00b1\u0005\u0092\u0090F \u00d5@\u0010\u00e4\u0004\u0013\u00802$?$p\u009e\u0001\n\u0019p\u00bfu(\u00ca\u00f2\u008e\u0088]w\u00e01\u00e4\u00bc\u00e5\u008e\u0085\u0091+\u00b5\u00f1\u00a4\u00fdM\u00ac\u00ea^08H\u00d0]\u00c8\u00a9l\u0002&\u000eI\u00f2\u0089t\u00e1\u008f\u0010\u00f7'3\u0015\u00b1\u00bc/\u00bb\u00cc\u009bJf+F\u000e=\u0010\u0016\u0004S\u00d7\u00db\u00e6|K:\u00b6\u00aaJD]c\u0088(WP\u00c8g\u00e1Zmo\u00de\u00d2\u0098\u001a\u00c6X\u00e9UDn\u00ed\u0089\u00d7\b\u00e7dj\u0085^*\u0095\u000312~\u00b8\u0098\u00e4w\u00fe\u00c6\u0006\u0010\u0004\rh/\u00b6\u00b0(\u0098-\u00eb\u00e4Z[u2\u0088\u0010p\u00f6>\u00d4\u0015\u00913\u0093\u00c8\u00f9#\u00f1R\u00cc\u00aa(\u0010>4\u008e\u0083\u00a9A\u00c2\u00c6\u008d!Sa\u001bx\u00c9\u00e6".length();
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
                            var18_3[var16_4++] = WidgetBase.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0088\u00a0\u00ae\u0090\u00bbVL\u00b75\\\u00b6\u0094\u00e0\u00b6\u009aW\u0086\u00c3C\u00c3\u00f9\u00aas\u00b9\u0003'\u00fc\u00ef\u00fdR\u00f7\u00d2\u0018\u0096#\u0092\u00cc\u0082\u00caT\u00de\u00ad\u00a6FIj\b\u00f4-\u000b\u009a\u008eV\u0096\u00b1\u00c3\u00cd";
                            var17_6 = "\u0088\u00a0\u00ae\u0090\u00bbVL\u00b75\\\u00b6\u0094\u00e0\u00b6\u009aW\u0086\u00c3C\u00c3\u00f9\u00aas\u00b9\u0003'\u00fc\u00ef\u00fdR\u00f7\u00d2\u0018\u0096#\u0092\u00cc\u0082\u00caT\u00de\u00ad\u00a6FIj\b\u00f4-\u000b\u009a\u008eV\u0096\u00b1\u00c3\u00cd".length();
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
                            var18_3[var16_4++] = WidgetBase.a(var19_9).intern();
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
                WidgetBase.f = var18_3;
                WidgetBase.o = new String[28];
                WidgetBase.Y = new HashMap<K, V>(13);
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
                var6_12 = new long[20];
                var3_13 = 0;
                var4_14 = "^\u00f7\u00e7+l\u000bj\u0006\u0086t\r:\u00b7N\u008a\u0085\u0080\u009a\u008d \u00f8\\\u001e\u00f6nT\u00bb\u00d5U3\u009e\u00a5)\u0089t\u00b4m\u00cd\u0093\u00e2\u0088]x\u00f3I.\u001a-\u00f9/\u00f4=\u00c3H{\u00d7\u0005r \u00bd^\u00fb\u008b\n\u00ce\u009a\u00b9\u00a8\u007f$\u00ba(\u00e8\u00061\u00c4\u00fd\u0005g; \u00ec9\u00a2\n\u00e7\u00bb\u00c3\u00ba\u008dmq\"\u0091\u0010\u00e0\u0017B\u00ddL\u00dc0\u00ba\u00f1\u00ff\u00c0\u00c1\u00d6\u008b\u00ebO\u00ae\u00c0GCfO\u0083#\u0083\u00b5\u0089=_\u007f\u000f\u001a\u00ea\u0004Cf\u00ba|\u00c0O6\u009c\u00a8\u00e6\u001d\u000b\u00dc\u00d8\u0014";
                var5_15 = "^\u00f7\u00e7+l\u000bj\u0006\u0086t\r:\u00b7N\u008a\u0085\u0080\u009a\u008d \u00f8\\\u001e\u00f6nT\u00bb\u00d5U3\u009e\u00a5)\u0089t\u00b4m\u00cd\u0093\u00e2\u0088]x\u00f3I.\u001a-\u00f9/\u00f4=\u00c3H{\u00d7\u0005r \u00bd^\u00fb\u008b\n\u00ce\u009a\u00b9\u00a8\u007f$\u00ba(\u00e8\u00061\u00c4\u00fd\u0005g; \u00ec9\u00a2\n\u00e7\u00bb\u00c3\u00ba\u008dmq\"\u0091\u0010\u00e0\u0017B\u00ddL\u00dc0\u00ba\u00f1\u00ff\u00c0\u00c1\u00d6\u008b\u00ebO\u00ae\u00c0GCfO\u0083#\u0083\u00b5\u0089=_\u007f\u000f\u001a\u00ea\u0004Cf\u00ba|\u00c0O6\u009c\u00a8\u00e6\u001d\u000b\u00dc\u00d8\u0014".length();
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
                    var4_14 = "\u00b3\u00bc\u0006\u008c\u001dJ+MOk\u000b,\u00e1\u0096z\u00a5";
                    var5_15 = "\u00b3\u00bc\u0006\u008c\u001dJ+MOk\u000b,\u00e1\u0096z\u00a5".length();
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
        WidgetBase.H = var6_12;
        WidgetBase.O = new Integer[20];
        var22_20 = new KProperty[WatermarkWidget];
        940907805719746978L ^ var20;
        4413394447926787679L ^ var20;
        var22_20[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(WidgetBase.class, "enabled", "getEnabled()Z", 0));
        6734597554077222567L ^ var20;
        6696649015442264258L ^ var20;
        var22_20[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(WidgetBase.class, "pos", "getPos()Lsu/catlean/ScreenPosition;", 0));
        WidgetBase.z = var22_20;
    }

    public static void Y(int[] nArray) {
        h = nArray;
    }

    public static int[] m() {
        return h;
    }

    private static UnsupportedOperationException a(UnsupportedOperationException unsupportedOperationException) {
        return unsupportedOperationException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E8D;
        if (o[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WidgetBase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = f[n11].getBytes("ISO-8859-1");
            WidgetBase.o[n11] = WidgetBase.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WidgetBase.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WidgetBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x137E;
        if (O[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = H[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])Y.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    Y.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WidgetBase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WidgetBase.O[n11] = n12;
        }
        return O[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WidgetBase.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/WidgetBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WidgetBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WidgetBase.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

