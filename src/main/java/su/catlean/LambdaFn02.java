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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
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
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.GuiSelector;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.Comparator19;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class LambdaFn02
extends GuiComponent {
    @NotNull
    private final SettingBase v;
    private boolean E;
    @NotNull
    private final ClickGuiState n;
    @NotNull
    private List x;
    private float p;
    private boolean c;
    private static final long a;
    private static final String[] g;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;
    private static final long m;

    public LambdaFn02(long a10, @NotNull SettingBase setting) {
        block8: {
            boolean bl2;
            Enum enum_;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            block7: {
                long l12 = a10 = a ^ a10;
                l11 = l12 ^ 0x29660D1038FBL;
                long l13 = l12 ^ 0x604B9CD2D416L;
                l10 = l12 ^ 0x4E8BA2807FE4L;
                long l14 = l12 ^ 0x25C09C40BE7DL;
                int n13 = (int)(l14 >>> 48);
                int n14 = (int)(l14 << 16 >>> 48);
                int n15 = (int)(l14 << 32 >>> 32);
                long l15 = l12 ^ 0x5AF43F6D4FB1L;
                n12 = (int)(l15 >>> 32);
                n11 = (int)(l15 << 32 >>> 48);
                n10 = (int)(l15 << 48 >>> 48);
                Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn02.a("s", (int)17788, (long)(0x68B54CA3607A6F1EL ^ a10))));
                super(l13, setting);
                this.v = setting;
                this.n = new ClickGuiState(Easing.OUT_QUINT, m, (short)n13, (short)n14, n15);
                this.x = new ArrayList();
                if (!this.c) break block7;
                ?[] objArray = this.t().B().getClass().getEnumConstants();
                Intrinsics.checkNotNullExpressionValue(objArray, (String)((Object)LambdaFn02.a("s", (int)23931, (long)(0x5A868670AB8FF710L ^ a10))));
                ?[] objArray2 = objArray;
                boolean bl3 = false;
                for (Object object2 : objArray2) {
                    enum_ = (Enum)object2;
                    bl2 = false;
                    float f10 = this.L() - 11.0f;
                    Intrinsics.checkNotNull(enum_);
                    this.x.add(new GuiSelector(n12, 1.0f, this.p, f10, enum_, (char)n11, null, (int)LambdaFn02.b("z", (int)2008, (long)(0x7D173127A4029BB0L ^ a10)), null, (char)n10));
                    this.p += 15.0f;
                    if (a10 <= 0L) break;
                    if (a10 > 0L) continue;
                    break;
                }
                if (a10 > 0L) break block8;
            }
            float f11 = 0.0f;
            f11 = WatermarkWidget.0f;
            ?[] objArray = this.t().B().getClass().getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(objArray, (String)((Object)LambdaFn02.a("s", (int)30002, (long)(0x650983BA7FBFDF57L ^ a10))));
            Object object = objArray;
            int n16 = 0;
            object = ArraysKt.sortedWith(object, new Comparator19());
            n16 = 0;
            Iterator iterator2 = object.iterator();
            while (iterator2.hasNext()) {
                Object object2;
                object2 = iterator2.next();
                enum_ = (Enum)object2;
                bl2 = false;
                String string = enum_.name();
                float f12 = ReflectionUtil61.X(l11).e(l10, string) + 4.0f;
                if (a10 < 0L) break;
                float f13 = f11 + f12 - (this.L() - 10.0f);
                float f14 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                if (a10 > 0L) {
                    if (f14 > 0) {
                        this.p += 12.0f;
                        f11 = WatermarkWidget.0f;
                    }
                    Intrinsics.checkNotNull(enum_);
                    f14 = (float)this.x.add(new GuiSelector(n12, f11, this.p, f12, enum_, (char)n11, null, (int)LambdaFn02.b("z", (int)9539, (long)(0x7DE7CC9855F8B925L ^ a10)), null, (char)n10));
                }
                f11 += f12 + WatermarkWidget.0f;
                if (a10 > 0L) continue;
                break;
            }
        }
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.v;
    }

    @NotNull
    public final List D() {
        return this.x;
    }

    public final void k(@NotNull List list, int a10, char a11, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(list, (String)((Object)LambdaFn02.a("s", (int)13083, (long)(0x52FBD600FEA6D5C4L ^ l10))));
        this.x = list;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block60: {
            block61: {
                block76: {
                    block56: {
                        block57: {
                            block59: {
                                block58: {
                                    EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                    Proxy = EnumHolder135 ^ 7012679101613L;
                                    var10_8 = (int)(Proxy >>> 48);
                                    var11_9 = (int)(Proxy << 16 >>> 48);
                                    var12_10 = (int)(Proxy << 32 >>> 32);
                                    var13_11 = EnumHolder135 ^ 13629749432175L;
                                    var15_12 = EnumHolder135 ^ 19584948679732L;
                                    ShaderManager = EnumHolder135 ^ 79107673658893L;
                                    var17_13 = (int)(ShaderManager >>> 32);
                                    var18_14 = (int)(ShaderManager << 32 >>> 48);
                                    var19_15 = (int)(ShaderManager << 48 >>> 48);
                                    var20_16 = EnumHolder135 ^ 106132313959200L;
                                    var22_17 = EnumHolder135 ^ 90179089267587L;
                                    Internal36 = EnumHolder135 ^ 106158264724385L;
                                    var24_18 = (int)(Internal36 >>> 48);
                                    var25_19 = (int)(Internal36 << 16 >>> 48);
                                    var26_20 = (int)(Internal36 << 32 >>> 32);
                                    var27_21 = EnumHolder135 ^ 34033637191648L;
                                    var29_22 = EnumHolder135 ^ 101429269061261L;
                                    var31_23 = EnumHolder135 ^ 121244252992344L;
                                    var33_24 = EnumHolder135 ^ 68885154646765L;
                                    var35_25 = EnumHolder135 ^ 10620635264071L;
                                    var37_26 = EnumHolder135 ^ 53760895617237L;
                                    ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                    Intrinsics.checkNotNullParameter(context, (String)LambdaFn02.a("s", (int)19871, (long)(6682258268038573137L ^ var8_7)));
                                    var39_27 = ReflectionUtil156;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    EnumHolder136 = this;
                                                    EnumHolder137 = this.c;
                                                    if (var39_27 != null) break block56;
                                                    if (!EnumHolder137) break block57;
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw new NumberFormatException();
                                                }
                                                RenderUtil08 = this;
                                                if (var39_27 != null) break block58;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            if (!RenderUtil08.E) break block59;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        RenderUtil08 = this;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v12 = RenderUtil08.p + 15.0f;
                                break block76;
                            }
                            v12 = 14.0f;
                            break block76;
                        }
                        try {
                            v13 = this;
                            if (var39_27 == null) {
                                EnumHolder137 = v13.E;
                            }
                            ** GOTO lbl83
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    if (EnumHolder137) {
                        v13 = this;
lbl83:
                        // WatermarkWidget sources

                        v12 = v13.p + 28.0f;
                    } else {
                        v12 = 14.0f;
                    }
                }
                try {
                    EnumHolder136.H(v12);
                    v15 = this.n;
                    v16 = this.E != false ? 1.0f : 0.0f;
                }
                catch (NumberFormatException v17) {
                    throw new NumberFormatException();
                }
                v15.j(v16, var29_22);
                v18 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v18, (String)LambdaFn02.a("s", (int)17180, (long)(4681835377687372507L ^ var8_7)));
                ReflectionUtil02.M(v18, this.i(), this.R() - 1.0f, this.L() - 7.0f, this.ReflectionUtil98.a() * (this.l() - 14.0f) + 14.0f - 1.0f, 3.0f, var17_13, WatermarkWidget.5f, 0.0f, (char)var18_14, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var19_15, 0.0f, (int)LambdaFn02.b("z", (int)6797, (long)(1361363647925898574L ^ var8_7)), null);
                RenderUtil.E.h(context, var13_11, new Rectangle(this.i(), this.R() - 1.0f, this.i() + this.L() - 7.0f, this.R() - 1.0f + (this.ReflectionUtil98.a() * (this.l() - 14.0f) + 14.0f - 1.0f)));
                var40_28 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10).e(var35_25, this.t().m()) / WatermarkWidget.0f;
                var41_29 = ((this.L() - 16.0f) / WatermarkWidget.0f - var40_28) * this.ReflectionUtil98.a();
                v19 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
                v20 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v20, (String)LambdaFn02.a("s", (int)20991, (long)(5178888790896881725L ^ var8_7)));
                LambdaFn10.X(v19, v20, this.t().m(), this.i() + 3.0f + var41_29, this.R(), ColorPalette.I.M(), false, 0, (int)LambdaFn02.b("z", (int)25976, (long)(1850867843778818745L ^ var8_7)), var20_16, null);
                v21 = ((Enum)this.t().B()).name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(v21, (String)LambdaFn02.a("s", (int)30363, (long)(1768687133486126935L ^ var8_7)));
                var43_30 = new String[]{"_"};
                var42_32 = StringsKt.trim((CharSequence)CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence)v21, var43_30, false, 0, (int)LambdaFn02.b("z", (int)27161, (long)(791153267432242646L ^ var8_7)), null), " ", null, null, 0, null, (Function1<String, CharSequence>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, B(java.lang.String ), (Ljava/lang/String;)Ljava/lang/CharSequence;)(), (int)LambdaFn02.b("z", (int)13352, (long)(8991160939328070632L ^ var8_7)), null)).toString();
                var43_31 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10).e(var35_25, var42_32);
                try {
                    v22 = (char)var10_8;
                    if (a > '\u0000') {
                        v23 = ReflectionUtil61.K(v22, (char)var11_9, var12_10);
                        v24 = context.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(v24, (String)LambdaFn02.a("s", (int)20991, (long)(5178888790896881725L ^ var8_7)));
                        LambdaFn10.U(v23, v24, var42_32, this.i() + this.L() - 11.0f - var43_31 + var41_29, this.R(), var37_26, RenderUtil.E.e(var33_24, ColorPalette.I.O(), 1.0f - this.ReflectionUtil98.a()), false, 0, (int)LambdaFn02.b("z", (int)31435, (long)(7709366386149764364L ^ var8_7)), null);
                        if (var39_27 != null) break block60;
                        v22 = (char)this.E;
                    }
                    if (v22 == '\u0000') break block61;
                }
                catch (NumberFormatException v25) {
                    throw new NumberFormatException();
                }
                var44_33 = this.x;
                var45_34 = false;
                for (T var47_36 : var44_33) {
                    block75: {
                        block73: {
                            block72: {
                                block74: {
                                    block71: {
                                        block69: {
                                            block68: {
                                                block70: {
                                                    block67: {
                                                        block66: {
                                                            block64: {
                                                                block65: {
                                                                    block63: {
                                                                        block62: {
                                                                            var48_37 = (GuiSelector)var47_36;
                                                                            var49_38 = false;
                                                                            try {
                                                                                try {
                                                                                    if (var39_27 != null) break block60;
                                                                                    v26 = var48_37.l();
                                                                                    if (!Intrinsics.areEqual(var48_37.I(), this.t().B())) break block62;
                                                                                }
                                                                                catch (NumberFormatException v27) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v28 = 1.0f;
                                                                                break block63;
                                                                            }
                                                                            catch (NumberFormatException v29) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        v28 = 0.0f;
                                                                    }
                                                                    v26.j(v28, var29_22);
                                                                    var50_39 = RenderUtil.E.c(var15_12, ColorPalette.I.a(), ColorPalette.I.U(), var48_37.l().a()).brighter();
                                                                    var51_40 = RenderUtil.E.c(var15_12, ColorPalette.I.p(), ColorPalette.I.V(), var48_37.l().a()).brighter();
                                                                    try {
                                                                        if (var39_27 != null) break block64;
                                                                        if (!this.c) break block65;
                                                                    }
                                                                    catch (NumberFormatException v30) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v31 = context.getMatrices();
                                                                    Intrinsics.checkNotNullExpressionValue(v31, (String)LambdaFn02.a("s", (int)20991, (long)(5178888790896881725L ^ var8_7)));
                                                                    v32 = this.i() + var48_37.a() + 1.0f;
                                                                    v33 = this.R() + var48_37.G() + 13.0f;
                                                                    v34 = var48_37.Y();
                                                                    v35 = (char)var18_14;
                                                                    Intrinsics.checkNotNull(var50_39);
                                                                    Intrinsics.checkNotNull(var51_40);
                                                                    ReflectionUtil02.M(v31, v32, v33, v34, 13.0f, WatermarkWidget.0f, var17_13, WatermarkWidget.5f, 0.8f, v35, 1.0f, var50_39, var51_40, 0.0f, 0.0f, (short)var19_15, 0.0f, (int)LambdaFn02.b("z", (int)4989, (long)(7742639958106031291L ^ var8_7)), null);
                                                                    v36 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
                                                                    v37 = var48_37.I().name().toLowerCase(Locale.ROOT);
                                                                    Intrinsics.checkNotNullExpressionValue(v37, (String)LambdaFn02.a("s", (int)25428, (long)(4956850198541763227L ^ var8_7)));
                                                                    var52_42 = new String[1];
                                                                    try {
                                                                        var52_42[0] = "_";
                                                                        v36.R(context, StringsKt.trim((CharSequence)CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence)v37, var52_42, false, 0, (int)LambdaFn02.b("z", (int)14647, (long)(2421819904484044531L ^ var8_7)), null), " ", null, null, 0, null, (Function1<String, CharSequence>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, X(java.lang.String ), (Ljava/lang/String;)Ljava/lang/CharSequence;)(), (int)LambdaFn02.b("z", (int)16313, (long)(797640735396718711L ^ var8_7)), null)).toString(), this.i() + var48_37.a() + 1.0f + var48_37.Y() / WatermarkWidget.0f, this.R() + var48_37.G() + 18.0f, var27_21, ColorPalette.I.M());
                                                                        v38 = var39_27;
                                                                        if (a > 0L) {
                                                                            if (v38 == null) break block66;
                                                                            v38 = new int[WatermarkWidget];
                                                                        }
                                                                        ReflectionInterop.a("A", (Object)v38, (long)-2858456776528618513L, (long)var8_7);
                                                                    }
                                                                    catch (NumberFormatException v39) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v40 = context.getMatrices();
                                                                Intrinsics.checkNotNullExpressionValue(v40, (String)LambdaFn02.a("s", (int)20991, (long)(5178888790896881725L ^ var8_7)));
                                                                v41 = this.i() + var48_37.a() + 1.0f;
                                                                v42 = this.R() + var48_37.G() + 13.0f;
                                                                v43 = var48_37.Y();
                                                                v44 = (char)var18_14;
                                                                Intrinsics.checkNotNull(var50_39);
                                                                Intrinsics.checkNotNull(var51_40);
                                                                ReflectionUtil02.M(v40, v41, v42, v43, 10.0f, WatermarkWidget.0f, var17_13, WatermarkWidget.5f, 0.8f, v44, 1.0f, var50_39, var51_40, 0.0f, 0.0f, (short)var19_15, 0.0f, (int)LambdaFn02.b("z", (int)4989, (long)(7742639958106031291L ^ var8_7)), null);
                                                            }
                                                            v45 = ReflectionUtil61.X(var31_23);
                                                            v46 = var48_37.I().name().toLowerCase(Locale.ROOT);
                                                            Intrinsics.checkNotNullExpressionValue(v46, (String)LambdaFn02.a("s", (int)25428, (long)(4956850198541763227L ^ var8_7)));
                                                            var52_42 = new String[]{"_"};
                                                            v45.R(context, StringsKt.trim((CharSequence)CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence)v46, var52_42, false, 0, (int)LambdaFn02.b("z", (int)14647, (long)(2421819904484044531L ^ var8_7)), null), " ", null, null, 0, null, (Function1<String, CharSequence>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, I(java.lang.String ), (Ljava/lang/String;)Ljava/lang/CharSequence;)(), (int)LambdaFn02.b("z", (int)16313, (long)(797640735396718711L ^ var8_7)), null)).toString(), this.i() + var48_37.a() + 1.0f + var48_37.Y() / WatermarkWidget.0f, this.R() - 1.0f + var48_37.G() + 18.0f, var27_21, ColorPalette.I.M());
                                                        }
                                                        var52_41 = this.i() + var48_37.a() + 1.0f;
                                                        var53_43 = this.i() + var48_37.a() + 1.0f + var48_37.Y();
                                                        var54_44 = mouseX;
                                                        try {
                                                            try {
                                                                v47 = var52_41 == var54_44 ? 0 : (var52_41 < var54_44 ? -1 : 1);
                                                                v48 = var39_27;
                                                                if (a >= 0L) {
                                                                    if (v48 != null) break block67;
                                                                    if (v47 > 0) break block68;
                                                                }
                                                                ** GOTO lbl238
                                                            }
                                                            catch (NumberFormatException v49) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v47 = var54_44 == var53_43 ? 0 : (var54_44 < var53_43 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException v50) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v48 = var39_27;
lbl238:
                                                            // WatermarkWidget sources

                                                            if (v48 != null) break block69;
                                                            if (v47 > 0) break block70;
                                                        }
                                                        catch (NumberFormatException v51) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v47 = (float)true;
                                                        break block69;
                                                    }
                                                    catch (NumberFormatException v52) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v47 = (float)false;
                                                break block69;
                                            }
                                            v47 = (float)false;
                                        }
                                        if (v47 == false) break block75;
                                        var52_41 = this.R() - 1.0f + var48_37.G() + 14.0f;
                                        var53_43 = this.R() + var48_37.G() + 23.0f;
                                        var54_44 = mouseY;
                                        try {
                                            try {
                                                v53 = var52_41 == var54_44 ? 0 : (var52_41 < var54_44 ? -1 : 1);
                                                v54 = var39_27;
                                                if (a > '\u0000') {
                                                    if (v54 != null) break block71;
                                                    if (v53 > 0) break block72;
                                                }
                                                ** GOTO lbl284
                                            }
                                            catch (NumberFormatException v55) {
                                                throw new NumberFormatException();
                                            }
                                            v53 = var54_44 == var53_43 ? 0 : (var54_44 < var53_43 ? -1 : 1);
                                        }
                                        catch (NumberFormatException v56) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            v54 = var39_27;
lbl284:
                                            // WatermarkWidget sources

                                            if (v54 != null) break block73;
                                            if (v53 > 0) break block74;
                                        }
                                        catch (NumberFormatException v57) {
                                            throw new NumberFormatException();
                                        }
                                        v53 = (float)true;
                                        break block73;
                                    }
                                    catch (NumberFormatException v58) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v53 = (float)false;
                                break block73;
                            }
                            v53 = (float)false;
                        }
                        try {
                            try {
                                if (a > 0L) {
                                    if (v53 == false) break block75;
                                    v53 = GLFW.glfwGetPlatform();
                                }
                                if (v53 == LambdaFn02.b("z", (int)4197, (long)(813064764570552231L ^ var8_7))) break block75;
                            }
                            catch (NumberFormatException v59) {
                                throw new NumberFormatException();
                            }
                            GLFW.glfwSetCursor((long)Mc.H((short)var24_18, (short)var25_19, var26_20).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)LambdaFn02.b("z", (int)10359, (long)(1529739927210688442L ^ var8_7))));
                            ClickGuiScreen.D.k(false);
                        }
                        catch (NumberFormatException v60) {
                            throw new NumberFormatException();
                        }
                    }
                    if (var39_27 == null) continue;
                }
                if (a < 0L) break block60;
            }
            RenderUtil.E.a(var22_17, context);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block63: {
            block62: {
                block59: {
                    block60: {
                        block61: {
                            block57: {
                                block56: {
                                    block58: {
                                        block55: {
                                            block53: {
                                                block52: {
                                                    block54: {
                                                        block51: {
                                                            var9_5 = this.i();
                                                            var8_7 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                            try {
                                                                try {
                                                                    cfr_temp_0 = mouseX - (double)(this.i() + this.L() - 7.0f);
                                                                    EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                    Proxy = var8_7;
                                                                    if (a > 0L) {
                                                                        if (Proxy != null) break block51;
                                                                        if (EnumHolder135 > 0) break block52;
                                                                    }
                                                                    ** GOTO lbl28
                                                                }
                                                                catch (NumberFormatException ShaderManager) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_tempFixall = (double)var9_5 - mouseX;
                                                                EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException Internal36) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                Proxy = var8_7;
lbl28:
                                                                // WatermarkWidget sources

                                                                if (Proxy != null) break block53;
                                                                if (EnumHolder135 > 0) break block54;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder135 = (double)true;
                                                            break block53;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    EnumHolder135 = (double)false;
                                                    break block53;
                                                }
                                                EnumHolder135 = (double)false;
                                            }
                                            if (EnumHolder135 == false) break block59;
                                            var9_5 = this.R();
                                            try {
                                                try {
                                                    cfr_temp_2 = mouseY - (double)(this.R() + (float)LambdaFn02.b("z", (int)16125, (long)(1628104474701020182L ^ a)));
                                                    EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                    ReflectionUtil157 = var8_7;
                                                    if (a > 0L) {
                                                        if (ReflectionUtil157 != null) break block55;
                                                        if (EnumHolder137 > 0) break block56;
                                                    }
                                                    ** GOTO lbl74
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_temp_3 = (double)var9_5 - mouseY;
                                                EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                ReflectionUtil157 = var8_7;
lbl74:
                                                // WatermarkWidget sources

                                                if (ReflectionUtil157 != null) break block57;
                                                if (EnumHolder137 > 0) break block58;
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = (double)true;
                                            break block57;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder137 = (double)false;
                                    break block57;
                                }
                                EnumHolder137 = (double)false;
                            }
                            try {
                                try {
                                    if (EnumHolder137 == false) break block59;
                                    v12 = this;
                                    v13 = this.E;
                                    if (var8_7 != null) break block60;
                                }
                                catch (NumberFormatException v14) {
                                    throw new NumberFormatException();
                                }
                                if (v13) break block61;
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                            v13 = true;
                            break block60;
                        }
                        v13 = false;
                    }
                    v12.E = v13;
                }
                try {
                    try {
                        v16 = this;
                        if (var8_7 != null) break block62;
                        if (!v16.E) break block63;
                    }
                    catch (NumberFormatException v17) {
                        throw new NumberFormatException();
                    }
                    v16 = this;
                }
                catch (NumberFormatException v18) {
                    throw new NumberFormatException();
                }
            }
            var9_6 = v16.x;
            var10_8 = false;
            for (T var12_10 : var9_6) {
                block72: {
                    block70: {
                        block69: {
                            block71: {
                                block68: {
                                    block66: {
                                        block65: {
                                            block67: {
                                                block64: {
                                                    var13_11 = (GuiSelector)var12_10;
                                                    var14_12 = false;
                                                    var15_13 = this.i() + var13_11.a() + 1.0f;
                                                    try {
                                                        try {
                                                            try {
                                                                if (var8_7 != null) break block63;
                                                                cfr_temp_4 = mouseX - (double)(this.i() + var13_11.a() + 1.0f + var13_11.Y());
                                                                v19 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                                v20 = var8_7;
                                                                if (a > 0L) {
                                                                    if (v20 != null) break block64;
                                                                }
                                                                ** GOTO lbl172
                                                            }
                                                            catch (NumberFormatException v21) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v19 > 0) break block65;
                                                        }
                                                        catch (NumberFormatException v22) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_temp_5 = (double)var15_13 - mouseX;
                                                        v19 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v23) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v20 = var8_7;
lbl172:
                                                        // WatermarkWidget sources

                                                        if (v20 != null) break block66;
                                                        if (v19 > 0) break block67;
                                                    }
                                                    catch (NumberFormatException v24) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v19 = (double)true;
                                                    break block66;
                                                }
                                                catch (NumberFormatException v25) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v19 = (double)false;
                                            break block66;
                                        }
                                        v19 = (double)false;
                                    }
                                    if (v19 == false) break block72;
                                    var15_13 = this.R() - 1.0f + var13_11.G() + 14.0f;
                                    try {
                                        try {
                                            cfr_temp_6 = mouseY - (double)(this.R() + var13_11.G() + 23.0f);
                                            v26 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                            v27 = var8_7;
                                            if (a >= 0L) {
                                                if (v27 != null) break block68;
                                                if (v26 > 0) break block69;
                                            }
                                            ** GOTO lbl218
                                        }
                                        catch (NumberFormatException v28) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_7 = (double)var15_13 - mouseY;
                                        v26 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v29) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v27 = var8_7;
lbl218:
                                        // WatermarkWidget sources

                                        if (v27 != null) break block70;
                                        if (v26 > 0) break block71;
                                    }
                                    catch (NumberFormatException v30) {
                                        throw new NumberFormatException();
                                    }
                                    v26 = (double)true;
                                    break block70;
                                }
                                catch (NumberFormatException v31) {
                                    throw new NumberFormatException();
                                }
                            }
                            v26 = (double)false;
                            break block70;
                        }
                        v26 = (double)false;
                    }
                    try {
                        if (v26 != false) {
                            this.t().v(var13_11.I());
                        }
                    }
                    catch (NumberFormatException v32) {
                        throw new NumberFormatException();
                    }
                }
                if (var8_7 == null) continue;
            }
            if (a >= 0L) {
            }
        }
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
    }

    @Override
    public void Z(long a10, int key) {
    }

    @Override
    public void G(long a10, char c10) {
    }

    @Override
    public boolean i(int a10, int a11, int a12, double mouseX, double mouseY, double verticalAmount) {
        return false;
    }

    @Override
    public void e() {
    }

    private static final CharSequence B(String string) {
        String string2;
        int n10;
        String string3;
        long l10;
        block4: {
            block5: {
                l10 = a ^ 0x45555BB6CBFL;
                Intrinsics.checkNotNullParameter(string, "s");
                string3 = string;
                CallSite callSite = ReflectionInterop.a("A", (long)-7973104158010010540L, (long)l10);
                try {
                    n10 = ((CharSequence)string3).length();
                    if (callSite != null) break block4;
                    if (n10 <= 0) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block4;
            }
            n10 = 0;
        }
        if (n10 != 0) {
            char c10 = string3.charAt(0);
            StringBuilder stringBuilder = new StringBuilder();
            int n11 = 0;
            String string4 = String.valueOf(c10);
            long cfr_ignored_0 = 0x4BF19A7312F5B0F4L ^ l10;
            Intrinsics.checkNotNull(string4, "null cannot be cast AutoArmor non-null type java.lang.String");
            String string5 = string4.toUpperCase(Locale.ROOT);
            long cfr_ignoredFixall = 0x6BA265D86DECC289L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string5, "toUpperCase(...)");
            StringBuilder stringBuilder2 = stringBuilder.append((Object)string5);
            String string6 = string3;
            n11 = 1;
            String string7 = string6.substring(n11);
            long cfr_ignored_2 = 0x690509AF2C255AF0L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string7, "substring(...)");
            string2 = stringBuilder2.append(string7).toString();
        } else {
            string2 = string3;
        }
        return string2;
    }

    private static final CharSequence X(String string) {
        String string2;
        int n10;
        String string3;
        long l10;
        block4: {
            block5: {
                l10 = a ^ 0xF16CDE33277L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3489775958485382500L, (long)l10);
                Intrinsics.checkNotNullParameter(string, "s");
                string3 = string;
                CallSite callSite2 = callSite;
                try {
                    n10 = ((CharSequence)string3).length();
                    if (callSite2 != null) break block4;
                    if (n10 <= 0) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block4;
            }
            n10 = 0;
        }
        if (n10 != 0) {
            char c10 = string3.charAt(0);
            StringBuilder stringBuilder = new StringBuilder();
            int n11 = 0;
            String string4 = String.valueOf(c10);
            long cfr_ignored_0 = 0xDCF8A9425EF3669L ^ l10;
            Intrinsics.checkNotNull(string4, "null cannot be cast AutoArmor non-null type java.lang.String");
            String string5 = string4.toUpperCase(Locale.ROOT);
            long cfr_ignoredFixall = 0x5FC85D5D2530E793L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string5, "toUpperCase(...)");
            StringBuilder stringBuilder2 = stringBuilder.append((Object)string5);
            String string6 = string3;
            n11 = 1;
            String string7 = string6.substring(n11);
            long cfr_ignored_2 = 0x26A52347F136F191L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string7, "substring(...)");
            string2 = stringBuilder2.append(string7).toString();
        } else {
            string2 = string3;
        }
        return string2;
    }

    private static final CharSequence I(String string) {
        String string2;
        int n10;
        String string3;
        long l10;
        block4: {
            block5: {
                l10 = a ^ 0x7AE32961CB1DL;
                CallSite callSite = ReflectionInterop.a("A", (long)3961943591445935094L, (long)l10);
                Intrinsics.checkNotNullParameter(string, "s");
                CallSite callSite2 = callSite;
                string3 = string;
                try {
                    n10 = ((CharSequence)string3).length();
                    if (callSite2 != null) break block4;
                    if (n10 <= 0) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block4;
            }
            n10 = 0;
        }
        if (n10 != 0) {
            char c10 = string3.charAt(0);
            StringBuilder stringBuilder = new StringBuilder();
            int n11 = 0;
            String string4 = String.valueOf(c10);
            long cfr_ignored_0 = 0xDCFFF61C16DCF03L ^ l10;
            Intrinsics.checkNotNull(string4, "null cannot be cast AutoArmor non-null type java.lang.String");
            String string5 = string4.toUpperCase(Locale.ROOT);
            long cfr_ignoredFixall = 0x5FC828A8C1B21EF9L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string5, "toUpperCase(...)");
            StringBuilder stringBuilder2 = stringBuilder.append((Object)string5);
            String string6 = string3;
            n11 = 1;
            String string7 = string6.substring(n11);
            long cfr_ignored_2 = 0x26A556B215B408FBL ^ l10;
            Intrinsics.checkNotNullExpressionValue(string7, "substring(...)");
            string2 = stringBuilder2.append(string7).toString();
        } else {
            string2 = string3;
        }
        return string2;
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
                            LambdaFn02.a = KeyCombiner.a(-5486993090970200457L, 844142988670579792L, MethodHandles.lookup().lookupClass()).a(52728942074922L);
                            LambdaFn02.i = new HashMap<K, V>(13);
                            var16 = LambdaFn02.a ^ 62316015783927L;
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
                            var25_3 = new String[15];
                            var23_4 = 0;
                            var22_5 = "e\\\u0089\u00dd\u00fa\u0018\u00d4\u00c8\u00b9\u008f\u0091\u00e2\u00ed\f\u00fa\"\u00ea\u001b\u0010\u009c[$\u0080\u00e1X[\u00e9\u00b1\u00f4(\u00b9\u001a\u0097 +\u00deC!`8\u00d4\u00c8\u00d9\u009f\u0098\u0091\u001a\u00ae{<(uu\u00ff\u009aK\u001c\u00ed\u0088\u0098\u00c6\u00cf\u001f\u00c1\u00ec\u00dc\u0088\u00b4\u0015\u0001J\u00b2\u00dfs\u00b4\u00cd[\u001a\u0099\u008f\u0094J\u0085]/\u00c0\u00cb\t\u0007\u008e\u00ba\u0001D\u0084]\u0017R\u00bf6He{\u00aed4\u00d0\u00a6\u00ad\u00dd\u00193\u00fa\u0085(\u0084\u00a5{Xk7\u00fe81\u00b4\u00bd.\u00eb\u00a8R\u0094#\u00be\u00c4ff4\u00d3HU\u008be\u00ca\u00d7\Assistant#\u00b3oP\u00e6->H@\u0010b\u00d0p\u0092\u0013P\u0013\u00ed\u00f9o\u00ffC\u0013\u00ac'g(/\u000bA\u0088x9\u0086\u008c\u00a8\\0\u009b\u009a\u00db\u00ac\u00af\u00dc\u00d6\u008c\u00a00\u00b77\u009c\u00ef\u00eaL\u00dc\u00da\u00e4\u00f4Y\u00a2\t\u00b6\\d\u0013 E \u00fe\u00d2\u00bd\u0081\u00bc\u0082\u00bf\u00fan\u00ed\u00a4\u001f(\\C\u0093(\u00f8\u00dd\u00187\u00cb*\u00ca=\u00af\u009d\u00e6\u00b2B\u008e\u00f2\u0010\u008e^mR\u00999\b9xu\u00c1\t\u0081\u0003.\u00a6\u00185\u00ca\u00b2PXg\u00f0\u001e\u0086\u00cb\u0019\u00a6\u0000\u00aaR*\u00a2B\u00f3A\u0002z![(\u0098\u00ff2\u00b2m\u0089n\u009fU*'9f#\u0095\u0095\u00b3\u00e8\n\u00b1\u00f8\u0015\u00cc\u00c16Uz\u00d1\u00cf\u00edf\u00f66\u00d6\u00a8\u00d2\u00e2\"\u0081\u00f9`\u00f6\u00da,\u001a%\u00d0\u00bc\u0007\u0081\u009eO\u001a\u00ea\u0006Y\u00a1\u008d\u0083#\u00f3\u00d2\n\u0090\u00deK'\u00f3\u0080{&\u00e9\u0095\u00ab\u000e9v\u001f\u0083S+\u0098\u00f8/\u00ae*\u00a2\u00cev\u00a6\u00de\u0085\u00db\u0082\u0017\u001a\u0007\u00ee\u0018\u001c\u000b\u00d7\u00fb\u008e\u00d0U\u0016sz8\u00cc\u00d3K\u0002t\u007f\u00b8\u000e\u00008\u00a2&9\u00c4\u00cck\u00fc\u00c6\u001f~\\\u00bb\u00b5\u00e6<\u00bc1(n\u00f8>\u00fd\u00eclD\u00b2P\u00bd\u00f3y4\u001e2\u009c\u00bfk\u0096\u0013\u00aa\u00bb\u00e9\"h\u00b8Ai\u009a\u00c9X\u001e\u00e2I\u0001\u00d9u\u0013\u009c\u00c8 \b\u00bc\u00bd\u0003\u001e^q\u00c8\u00a3\u00d4\u00bd\u0000\u00be\u00a2\u00f4\u00c8\u000b\u0086fL\u0003\u00e7\u007f\u00b0\u0092\u009f\u0087O:\u00e6\u00d8~\u0010rx\u0004\t\u0092\u0011\u0087E\u0005L\u0002\u00c2`\u00a4\u00f2\u00da";
                            var24_6 = "e\\\u0089\u00dd\u00fa\u0018\u00d4\u00c8\u00b9\u008f\u0091\u00e2\u00ed\f\u00fa\"\u00ea\u001b\u0010\u009c[$\u0080\u00e1X[\u00e9\u00b1\u00f4(\u00b9\u001a\u0097 +\u00deC!`8\u00d4\u00c8\u00d9\u009f\u0098\u0091\u001a\u00ae{<(uu\u00ff\u009aK\u001c\u00ed\u0088\u0098\u00c6\u00cf\u001f\u00c1\u00ec\u00dc\u0088\u00b4\u0015\u0001J\u00b2\u00dfs\u00b4\u00cd[\u001a\u0099\u008f\u0094J\u0085]/\u00c0\u00cb\t\u0007\u008e\u00ba\u0001D\u0084]\u0017R\u00bf6He{\u00aed4\u00d0\u00a6\u00ad\u00dd\u00193\u00fa\u0085(\u0084\u00a5{Xk7\u00fe81\u00b4\u00bd.\u00eb\u00a8R\u0094#\u00be\u00c4ff4\u00d3HU\u008be\u00ca\u00d7\Assistant#\u00b3oP\u00e6->H@\u0010b\u00d0p\u0092\u0013P\u0013\u00ed\u00f9o\u00ffC\u0013\u00ac'g(/\u000bA\u0088x9\u0086\u008c\u00a8\\0\u009b\u009a\u00db\u00ac\u00af\u00dc\u00d6\u008c\u00a00\u00b77\u009c\u00ef\u00eaL\u00dc\u00da\u00e4\u00f4Y\u00a2\t\u00b6\\d\u0013 E \u00fe\u00d2\u00bd\u0081\u00bc\u0082\u00bf\u00fan\u00ed\u00a4\u001f(\\C\u0093(\u00f8\u00dd\u00187\u00cb*\u00ca=\u00af\u009d\u00e6\u00b2B\u008e\u00f2\u0010\u008e^mR\u00999\b9xu\u00c1\t\u0081\u0003.\u00a6\u00185\u00ca\u00b2PXg\u00f0\u001e\u0086\u00cb\u0019\u00a6\u0000\u00aaR*\u00a2B\u00f3A\u0002z![(\u0098\u00ff2\u00b2m\u0089n\u009fU*'9f#\u0095\u0095\u00b3\u00e8\n\u00b1\u00f8\u0015\u00cc\u00c16Uz\u00d1\u00cf\u00edf\u00f66\u00d6\u00a8\u00d2\u00e2\"\u0081\u00f9`\u00f6\u00da,\u001a%\u00d0\u00bc\u0007\u0081\u009eO\u001a\u00ea\u0006Y\u00a1\u008d\u0083#\u00f3\u00d2\n\u0090\u00deK'\u00f3\u0080{&\u00e9\u0095\u00ab\u000e9v\u001f\u0083S+\u0098\u00f8/\u00ae*\u00a2\u00cev\u00a6\u00de\u0085\u00db\u0082\u0017\u001a\u0007\u00ee\u0018\u001c\u000b\u00d7\u00fb\u008e\u00d0U\u0016sz8\u00cc\u00d3K\u0002t\u007f\u00b8\u000e\u00008\u00a2&9\u00c4\u00cck\u00fc\u00c6\u001f~\\\u00bb\u00b5\u00e6<\u00bc1(n\u00f8>\u00fd\u00eclD\u00b2P\u00bd\u00f3y4\u001e2\u009c\u00bfk\u0096\u0013\u00aa\u00bb\u00e9\"h\u00b8Ai\u009a\u00c9X\u001e\u00e2I\u0001\u00d9u\u0013\u009c\u00c8 \b\u00bc\u00bd\u0003\u001e^q\u00c8\u00a3\u00d4\u00bd\u0000\u00be\u00a2\u00f4\u00c8\u000b\u0086fL\u0003\u00e7\u007f\u00b0\u0092\u009f\u0087O:\u00e6\u00d8~\u0010rx\u0004\t\u0092\u0011\u0087E\u0005L\u0002\u00c2`\u00a4\u00f2\u00da".length();
                            var21_7 = 24;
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
                                var25_3[var23_4++] = LambdaFn02.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00f7\u00f6\u00bf9I\b\u00c1\u00ef\u000bq\u0017^\u001d\u0003\u0099\u0092\u00da\u0007\u0082]\u00c8|\u00fe\u008a&\u0004Nl\u00e4\u0092\u0091\u0097\u00d6\u0083\u00fa\u00f5\u00ac0y\u00f1(&\u007fbO\u000bi\u008d\u00d0\u00bb\u0003(\u00be\u00e0\u00df\u009dVR\u0003]\u00d6R\u00abS\u00d9\u00f4\u00d0\u0098\u00dc\u00ab\n\u0013\u00e0\u00db\u00e2s\u0004\u007f\u00b7\rW";
                                var24_6 = "\u00f7\u00f6\u00bf9I\b\u00c1\u00ef\u000bq\u0017^\u001d\u0003\u0099\u0092\u00da\u0007\u0082]\u00c8|\u00fe\u008a&\u0004Nl\u00e4\u0092\u0091\u0097\u00d6\u0083\u00fa\u00f5\u00ac0y\u00f1(&\u007fbO\u000bi\u008d\u00d0\u00bb\u0003(\u00be\u00e0\u00df\u009dVR\u0003]\u00d6R\u00abS\u00d9\u00f4\u00d0\u0098\u00dc\u00ab\n\u0013\u00e0\u00db\u00e2s\u0004\u007f\u00b7\rW".length();
                                var21_7 = 40;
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
                                var25_3[var23_4++] = LambdaFn02.b(var26_9).intern();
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
                    LambdaFn02.g = var25_3;
                    LambdaFn02.h = new String[15];
                    LambdaFn02.l = new HashMap<K, V>(13);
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
                    var11_12 = new long[13];
                    var8_13 = 0;
                    var9_14 = "\u008d\u00eed\u00a0\u00ec\u00f5\u00f6\u00fb\u00a1\f\u0018\u00b2\u001dW\u0088\u00ed\n\\\u0090\u001b\u0098\u00ca\u00df:\u0013\u00c8\u00c1\u00b0l\u00f2\u001c\u009f\u009d\u00e8\u00eaA?\u00c3\u00da\u009e\u001b\u00e7\u001b\u0019\b\u00f9K\u0099\u00f5\u00ca\"\u00be\u0016\u00db\u0013\u0015\u00c0\u001c\u00e2\u00aa\u00f1\u0083Z\u00b8X\u0013\u00800\u00ba9\u001c\u00ec\u00fa\u00c5\u0089\u0016\u001b\u0015K\u00f9K\u00fb\u00926A\u00ac1d";
                    var10_15 = "\u008d\u00eed\u00a0\u00ec\u00f5\u00f6\u00fb\u00a1\f\u0018\u00b2\u001dW\u0088\u00ed\n\\\u0090\u001b\u0098\u00ca\u00df:\u0013\u00c8\u00c1\u00b0l\u00f2\u001c\u009f\u009d\u00e8\u00eaA?\u00c3\u00da\u009e\u001b\u00e7\u001b\u0019\b\u00f9K\u0099\u00f5\u00ca\"\u00be\u0016\u00db\u0013\u0015\u00c0\u001c\u00e2\u00aa\u00f1\u0083Z\u00b8X\u0013\u00800\u00ba9\u001c\u00ec\u00fa\u00c5\u0089\u0016\u001b\u0015K\u00f9K\u00fb\u00926A\u00ac1d".length();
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
                        var9_14 = "\u0001~\u0003\u00ab\u009ch\u00e12\u009e2\u00b9nJI\u00c40";
                        var10_15 = "\u0001~\u0003\u00ab\u009ch\u00e12\u009e2\u00b9nJI\u00c40".length();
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
            LambdaFn02.j = var11_12;
            LambdaFn02.k = new Integer[13];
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
        var2_22 = 2514800870272563631L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LambdaFn02.m = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x38BA;
        if (h[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn02", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = g[n11].getBytes("ISO-8859-1");
            LambdaFn02.h[n11] = LambdaFn02.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xEBF;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn02.k[n11] = n12;
        }
        return k[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn02.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

