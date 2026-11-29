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
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.ReflectionUtil22;
import su.catlean.FileUtil;
import su.catlean.GuiUtil16;
import su.catlean.ReflectionUtil61;
import su.catlean.LambdaFn12;
import su.catlean.FjNNFc;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.LambdaFn19;
import su.catlean.ReflectionInterop;
import su.catlean.ConfigPanel;
import su.catlean.EnumHolder144;
import su.catlean.ColorPalette;

public final class GuiUtil22 {
    @NotNull
    private EnumHolder144 r;
    private float o;
    private float M;
    @NotNull
    private String n;
    @NotNull
    private FjNNFc J;
    @NotNull
    private final List p;
    private float z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public GuiUtil22(@NotNull EnumHolder144 type, float x10, float y10, @NotNull String elementId, @NotNull FjNNFc configType, long a10) {
        block4: {
            boolean bl2;
            GuiUtil22 q92;
            long l10;
            long l11;
            block2: {
                block3: {
                    long l12 = a10 = a ^ a10;
                    l11 = l12 ^ 0x5F15E64C61E0L;
                    l10 = l12 ^ 0x5D0238C0F20AL;
                    Intrinsics.checkNotNullParameter((Object)type, (String)((Object)GuiUtil22.a("x", (int)21525, (long)(0x29C87457E057CA5EL ^ a10))));
                    Intrinsics.checkNotNullParameter(elementId, (String)((Object)GuiUtil22.a("x", (int)9079, (long)(0x21F5F723D9023D39L ^ a10))));
                    Intrinsics.checkNotNullParameter((Object)configType, (String)((Object)GuiUtil22.a("x", (int)21885, (long)(0x421C5184B32DCB35L ^ a10))));
                    this.r = type;
                    this.o = x10;
                    this.M = y10;
                    this.n = elementId;
                    this.J = configType;
                    this.p = new ArrayList();
                    this.z = 62.0f;
                    CallSite callSite = ReflectionInterop.a("A", (long)2243587239539272088L, (long)a10);
                    try {
                        q92 = this;
                        if (callSite == null) break block2;
                        if (q92.r != EnumHolder144.Config) break block3;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    LambdaFn12[] h6Array = new LambdaFn12[3];
                    h6Array[0] = new LambdaFn12(ReflectionUtil99.s.G((String)((Object)GuiUtil22.a("x", (int)20880, (long)(0x108D50A910CD4FD4L ^ a10))), l10, new Object[0]), arg_0 -> GuiUtil22.W(this, arg_0), l11);
                    h6Array[1] = new LambdaFn12(ReflectionUtil99.s.G((String)((Object)GuiUtil22.a("x", (int)12193, (long)(0x283FD64DB7D731EEL ^ a10))), l10, new Object[0]), arg_0 -> GuiUtil22.P(this, arg_0), l11);
                    h6Array[WatermarkWidget] = new LambdaFn12(ReflectionUtil99.s.G((String)((Object)GuiUtil22.a("x", (int)10008, (long)(0x45B45492E866395FL ^ a10))), l10, new Object[0]), arg_0 -> GuiUtil22.R(this, arg_0), l11);
                    bl2 = this.p.addAll((Collection)CollectionsKt.listOf(h6Array));
                    break block4;
                }
                q92 = this;
            }
            bl2 = q92.p.add(new LambdaFn12(ReflectionUtil99.s.G((String)((Object)GuiUtil22.a("x", (int)32505, (long)(0x3DEAAE2C91FB60B0L ^ a10))), l10, new Object[0]), arg_0 -> GuiUtil22.b(this, arg_0), l11));
        }
    }

    public GuiUtil22(EnumHolder144 vs2, float f10, float f11, long l10, String string, FjNNFc hh2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x820F35D185DL;
        if ((n10 & WatermarkWidget) != 0) {
            f10 = 0.0f;
        }
        if ((n10 & 4) != 0) {
            f11 = 0.0f;
        }
        if ((n10 & GuiUtil22.b("x", (int)13517, (long)(0x220D0DD1130E068L ^ l10))) != 0) {
            string = "";
        }
        if ((n10 & GuiUtil22.b("x", (int)3852, (long)(0x16AD94A1ADAF5BAAL ^ l10))) != 0) {
            hh2 = FjNNFc.MODULES;
        }
        this(vs2, f10, f11, string, hh2, l11);
    }

    @NotNull
    public final EnumHolder144 z() {
        return this.r;
    }

    public final void u(long a10, @NotNull EnumHolder144 vs2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter((Object)vs2, (String)((Object)GuiUtil22.a("x", (int)12316, (long)(0x26D9B88023DE9607L ^ a10))));
        this.r = vs2;
    }

    public final float O() {
        return this.o;
    }

    public final void J(float f10) {
        this.o = f10;
    }

    public final float x() {
        return this.M;
    }

    public final void q(float f10) {
        this.M = f10;
    }

    @NotNull
    public final FjNNFc g() {
        return this.J;
    }

    public final void r(@NotNull FjNNFc hh2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter((Object)hh2, (String)((Object)GuiUtil22.a("x", (int)22817, (long)(0x6B969EC8DB044E03L ^ a10))));
        this.J = hh2;
    }

    public final float o() {
        return this.z;
    }

    public final void e(float f10) {
        this.z = f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void X(@NotNull DrawContext context, int mouseX, char a, int mouseY, int a, char a) {
        block31: {
            EnumHolder135 = var7_7 = ((long)a << 48 | (long)a << 32 >>> 16 | (long)a << 48 >>> 48) ^ GuiUtil22.a;
            Proxy = EnumHolder135 ^ 24867442203852L;
            var9_8 = (int)(Proxy >>> 32);
            var10_9 = (int)(Proxy << 32 >>> 48);
            var11_10 = (int)(Proxy << 48 >>> 48);
            var12_11 = EnumHolder135 ^ 10627591413630L;
            var14_12 = EnumHolder135 ^ 97767215060591L;
            Intrinsics.checkNotNullParameter(context, (String)GuiUtil22.a("x", (int)19164, (long)(7503347730468575485L ^ var7_7)));
            ShaderManager = ReflectionInterop.a("A", (long)5999068211036694010L, (long)var7_7);
            var22_13 = (float)this.p.size() * 14.0f + WatermarkWidget.0f;
            Internal36 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(Internal36, (String)GuiUtil22.a("x", (int)31814, (long)(2708024170576588392L ^ var7_7)));
            ReflectionUtil156 = (char)var10_9;
            EnumHolder136 = ColorPalette.I.r().darker();
            Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)GuiUtil22.a("x", (int)1639, (long)(4593910257793324103L ^ var7_7)));
            EnumHolder137 = ColorPalette.I.E().darker();
            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)GuiUtil22.a("x", (int)26272, (long)(6579522910380799107L ^ var7_7)));
            ReflectionUtil02.M(Internal36, this.o, this.M, this.z, var22_13, 4.0f, var9_8, 1.0f, 0.07f, ReflectionUtil156, 1.0f, EnumHolder136, EnumHolder137, 0.0f, 0.0f, (short)var11_10, 0.0f, (int)GuiUtil22.b("x", (int)6716, (long)(1515376980607395057L ^ var7_7)), null);
            var23_14 = 0;
            var24_15 = this.p;
            var21_16 = ShaderManager;
            var25_17 = false;
            for (T var27_24 : var24_15) {
                block42: {
                    block41: {
                        block40: {
                            block43: {
                                block38: {
                                    block37: {
                                        block39: {
                                            block36: {
                                                block34: {
                                                    block33: {
                                                        block35: {
                                                            block32: {
                                                                var28_25 = (LambdaFn12)var27_24;
                                                                var29_26 = false;
                                                                var30_28 = this.o;
                                                                var31_29 = this.o + this.z;
                                                                var32_30 = mouseX;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var21_16 == null) break block31;
                                                                            ReflectionUtil157 = var30_28 == var32_30 ? 0 : (var30_28 < var32_30 ? -1 : 1);
                                                                            RenderUtil08 = var21_16;
                                                                            if (a >= '\u0000') {
                                                                                if (RenderUtil08 == null) break block32;
                                                                            }
                                                                            ** GOTO lbl61
                                                                        }
                                                                        catch (NumberFormatException ItemUtil10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (ReflectionUtil157 > 0) break block33;
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ReflectionUtil157 = var32_30 == var31_29 ? 0 : (var32_30 < var31_29 ? -1 : 1);
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    RenderUtil08 = var21_16;
lbl61:
                                                                    // WatermarkWidget sources

                                                                    if (RenderUtil08 == null) break block34;
                                                                    if (ReflectionUtil157 > 0) break block35;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil157 = (float)true;
                                                                break block34;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        ReflectionUtil157 = (float)false;
                                                        break block34;
                                                    }
                                                    ReflectionUtil157 = (float)false;
                                                }
                                                if (ReflectionUtil157 == false) break block43;
                                                var30_28 = this.M + (float)WatermarkWidget + (float)(var23_14 * GuiUtil22.b("x", (int)25225, (long)(8128453024896687171L ^ var7_7)));
                                                var31_29 = this.M + (float)GuiUtil22.b("x", (int)975, (long)(6978596131491478784L ^ var7_7)) + (float)(var23_14 * GuiUtil22.b("x", (int)975, (long)(6978596131491478784L ^ var7_7)));
                                                var32_30 = mouseY;
                                                try {
                                                    try {
                                                        v14 = var30_28 == var32_30 ? 0 : (var30_28 < var32_30 ? -1 : 1);
                                                        v15 = var21_16;
                                                        if (a >= '\u0000') {
                                                            if (v15 == null) break block36;
                                                            if (v14 > 0) break block37;
                                                        }
                                                        ** GOTO lbl107
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v14 = var32_30 == var31_29 ? 0 : (var32_30 < var31_29 ? -1 : 1);
                                                }
                                                catch (NumberFormatException v17) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v15 = var21_16;
lbl107:
                                                    // WatermarkWidget sources

                                                    if (v15 == null) break block38;
                                                    if (v14 > 0) break block39;
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw new NumberFormatException();
                                                }
                                                v14 = (float)true;
                                                break block38;
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v14 = (float)false;
                                        break block38;
                                    }
                                    v14 = (float)false;
                                }
                                try {
                                    if (v14 != false) {
                                        v20 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v20, (String)GuiUtil22.a("x", (int)17174, (long)(8650598314373845305L ^ var7_7)));
                                        ReflectionUtil02.M(v20, this.o + (float)WatermarkWidget, this.M + (float)WatermarkWidget + (float)(var23_14 * GuiUtil22.b("x", (int)975, (long)(6978596131491478784L ^ var7_7))), this.z - (float)4, 12.0f, WatermarkWidget.0f, var9_8, WatermarkWidget.0f, 0.1f, (char)var10_9, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var11_10, 0.0f, (int)GuiUtil22.b("x", (int)20834, (long)(5646222296070696875L ^ var7_7)), null);
                                    }
                                }
                                catch (NumberFormatException v21) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    v22 = ReflectionUtil61.D(var14_12);
                                    v23 = context;
                                    v24 = var28_25.M();
                                    v25 = this.o + (float)5;
                                    v26 = this.M + (float)WatermarkWidget + (float)(var23_14 * GuiUtil22.b("x", (int)975, (long)(6978596131491478784L ^ var7_7)));
                                    v27 = var23_14;
                                    v28 = this.p.size() - 1;
                                    if (a < '\u0000' || var21_16 == null) break block40;
                                    if (v27 != v28) break block41;
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                                v27 = this.p.size();
                                v28 = 1;
                            }
                            catch (NumberFormatException v30) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (v27 <= v28) break block41;
                            v31 = new Color((int)GuiUtil22.b("x", (int)25350, (long)(4740969137900821960L ^ var7_7)), 0, 0, (int)GuiUtil22.b("x", (int)24723, (long)(7777368611322338911L ^ var7_7)));
                            break block42;
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                    }
                    v31 = Color.WHITE;
                }
                var30_27 = v31;
                Intrinsics.checkNotNull(var30_27);
                var16_19 = var30_27;
                var17_20 = v26;
                var18_21 = v25;
                var19_22 = v24;
                var20_23 = v23;
                v22.o(var12_11, var20_23, var19_22, var18_21, var17_20, var16_19);
                ++var23_14;
                if (var21_16 != null) continue;
                break;
            }
            if (a >= 0) {
                // empty if block
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void E(float mX, float mY, long a, int button) {
        block25: {
            a = GuiUtil22.a ^ a;
            var7_5 = 0;
            var8_6 = this.p;
            var6_7 = ReflectionInterop.a("A", (long)-5407449869045480882L, (long)a);
            var9_8 = false;
            for (T var11_10 : var8_6) {
                block34: {
                    block35: {
                        block32: {
                            block31: {
                                block33: {
                                    block30: {
                                        block28: {
                                            block27: {
                                                block29: {
                                                    block26: {
                                                        var12_11 = (LambdaFn12)var11_10;
                                                        var13_12 = false;
                                                        var14_13 = this.o;
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var6_7 == null) break block25;
                                                                    cfr_temp_0 = mX - (this.o + this.z);
                                                                    EnumHolder135 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                    Proxy = var6_7;
                                                                    if (a > 0L) {
                                                                        if (Proxy == null) break block26;
                                                                    }
                                                                    ** GOTO lbl41
                                                                }
                                                                catch (NumberFormatException ShaderManager) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (EnumHolder135 > 0) break block27;
                                                            }
                                                            catch (NumberFormatException Internal36) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder135 = var14_13 == mX ? 0 : (var14_13 < mX ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            Proxy = var6_7;
lbl41:
                                                            // WatermarkWidget sources

                                                            if (Proxy == null) break block28;
                                                            if (EnumHolder135 > 0) break block29;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder135 = (float)true;
                                                        break block28;
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                EnumHolder135 = (float)false;
                                                break block28;
                                            }
                                            EnumHolder135 = (float)false;
                                        }
                                        if (EnumHolder135 == false) break block35;
                                        var14_13 = this.M + (float)WatermarkWidget + (float)(var7_5 * GuiUtil22.b("x", (int)975, (long)(6978587156890983092L ^ a)));
                                        try {
                                            try {
                                                cfr_tempFixall = mY - (this.M + (float)GuiUtil22.b("x", (int)975, (long)(6978587156890983092L ^ a)) + (float)(var7_5 * GuiUtil22.b("x", (int)975, (long)(6978587156890983092L ^ a))));
                                                ReflectionUtil157 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                RenderUtil08 = var6_7;
                                                if (a > 0L) {
                                                    if (RenderUtil08 == null) break block30;
                                                    if (ReflectionUtil157 > 0) break block31;
                                                }
                                                ** GOTO lbl86
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil157 = var14_13 == mY ? 0 : (var14_13 < mY ? -1 : 1);
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            RenderUtil08 = var6_7;
lbl86:
                                            // WatermarkWidget sources

                                            if (RenderUtil08 == null) break block32;
                                            if (ReflectionUtil157 > 0) break block33;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil157 = 1;
                                        break block32;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ReflectionUtil157 = 0;
                                break block32;
                            }
                            ReflectionUtil157 = 0;
                        }
                        try {
                            if (a < 0L) break block34;
                            if (ReflectionUtil157 != 0) {
                                var12_11.N().invoke(this.n);
                            }
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                    }
                    ReflectionUtil157 = var7_5 + 1;
                }
                var7_5 = ReflectionUtil157;
                if (var6_7 != null) continue;
                break;
            }
            if (a >= 0L) {
                // empty if block
            }
        }
    }

    private static final Unit W(GuiUtil22 q92, String string) {
        boolean bl2;
        long l10;
        int n10;
        int n11;
        int n12;
        block5: {
            block6: {
                long l11;
                long l12 = l11 = a ^ 0x1F5F523D3A9AL;
                long l13 = l12 ^ 0x7DDBA0F54B71L;
                n12 = (int)(l13 >>> 48);
                n11 = (int)(l13 << 16 >>> 32);
                n10 = (int)(l13 << 48 >>> 48);
                l10 = l12 ^ 0x1B66A38020ADL;
                long cfr_ignored_0 = 0x67FCEC646A1A7C5FL ^ l11;
                Intrinsics.checkNotNullParameter(string, "it");
                String string2 = "[Ljava.lang.String;@ae7950d";
                try {
                    bl2 = StringsKt.isBlank(q92.n);
                    if (string2 == null) break block5;
                    if (bl2) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block5;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                LambdaFn19.j((char)n12, n11, n10, q92.n, q92.J);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        ReflectionUtil22.x.V().S(l10);
        return Unit.INSTANCE;
    }

    private static final Unit P(GuiUtil22 q92, String string) {
        block15: {
            Util.OperatingSystem operatingSystem;
            File file;
            block19: {
                boolean bl2;
                File file2;
                String string2;
                block16: {
                    block17: {
                        block18: {
                            boolean bl3;
                            block13: {
                                block14: {
                                    long l10 = a ^ 0x76A677C8059CL;
                                    long cfr_ignored_0 = 0x7DC0632A5AAA546L ^ l10;
                                    Intrinsics.checkNotNullParameter(string, "it");
                                    string2 = "[Ljava.lang.String;@ae7950d";
                                    try {
                                        bl3 = StringsKt.isBlank(q92.n);
                                        if (string2 == null) break block13;
                                        if (bl3) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = true;
                                    break block13;
                                }
                                bl3 = false;
                            }
                            try {
                                if (!bl3) break block15;
                                if (q92.J != FjNNFc.MODULES) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            file2 = file = FileUtil.S.H().K();
                            operatingSystem = Util.getOperatingSystem();
                            bl2 = false;
                            try {
                                try {
                                    if (string2 == null) break block17;
                                    if (file2.exists()) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                file2.createNewFile();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        operatingSystem.open(file);
                    }
                    if (string2 != null) break block15;
                }
                file2 = file = FileUtil.S.A().K();
                operatingSystem = Util.getOperatingSystem();
                bl2 = false;
                try {
                    boolean bl4;
                    try {
                        bl4 = file2.exists();
                        if (string2 == null || bl4) break block19;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl4 = file2.createNewFile();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            operatingSystem.open(file);
        }
        return Unit.INSTANCE;
    }

    private static final Unit R(GuiUtil22 q92, String string) {
        boolean bl2;
        long l10;
        long l11;
        block5: {
            block6: {
                long l12;
                long l13 = l12 = a ^ 0x7852D64E0C61L;
                l11 = l13 ^ 0x276342426BD6L;
                l10 = l13 ^ 0x1DFD91620322L;
                long cfr_ignored_0 = 0x67FC8B69EE694AA4L ^ l12;
                Intrinsics.checkNotNullParameter(string, "it");
                String string2 = "[Ljava.lang.String;@ae7950d";
                try {
                    bl2 = StringsKt.isBlank(q92.n);
                    if (string2 == null) break block5;
                    if (bl2) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block5;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                LambdaFn19.D(string, l11, q92.J);
                ConfigPanel.P.K(null);
                ConfigPanel.P.y(l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return Unit.INSTANCE;
    }

    private static final Unit b(GuiUtil22 q92, String string) {
        long l10 = a ^ 0x2D8EF6F1E90CL;
        long l11 = l10 ^ 0x1AB7D26CAB4DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        long cfr_ignored_0 = 0x67FCDEB5CED6AFC9L ^ l10;
        Intrinsics.checkNotNullParameter(string, "it");
        ConfigPanel.P.T(null);
        ConfigPanel.P.K(new GuiUtil16((short)n10, n11, (short)n12, q92.J));
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GuiUtil22.a = KeyCombiner.a(4734251361156037826L, 2235534123923241425L, MethodHandles.lookup().lookupClass()).a(72855687053547L);
                        GuiUtil22.d = new HashMap<K, V>(13);
                        var11 = GuiUtil22.a ^ 20994579589020L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[16];
                        var18_4 = 0;
                        var17_5 = "D\u008c\u000b\u008f\u00bcO\u0007\u00e2\u008aXj\u00c1V\u00eb)P\u00ed\u00e3a=\u0005\u00e5\u0088\u00d6 R/\u0096\u001c\u00a3$'\u0083P\u00b3\u00a8>\u00c0\u00d2Y\u0013\u00dd$|\u008c\u00c4\u009a!Do\u00f4\u00ac\u00a9\u00c7(\u0080\u00d0 \u0091\u0086\u009b\u0085\u00c4\u000b\u0000RS\u00b1\u0081\u00f8\u00d6F:\u001a\u00af4\u0094\u001f!f\u0081\u0083\u00ae\u0088\u0099\u0087\u001e\u0097\u00a2A8\u00d3\u00c7\u00ff3\u0081\"bx\u00f7\u00fd\u009a\u0003\u009d\u00e4\u0099oc\u00b0\u00f64=\u00e6\u00db{\u00b9[\u00e2f@\r\u0001r\u00a8\u0093r\u00c3\u00b1\u00f4\u00a5\u0004n0\u0088\u0011\u009f\u00bau\u0001a\u000fJ\u00fd\u00ae\u0086&\u00f5\u0018\u00a5\u008a\u008a\u0015\u00feE\u0089a\u00ba\u000bD\u00b4\u001d\u0081\\\u000b\u0095\u0088|J@L\u00fe\u00b5(\u0098U\u009a\u00cbNj\u00e7\u00edf\u00ea^\u001d\u0084DzvE\u0099#\u00be){h:\UI\u00bd\u00a6v\u00f8\u00ae`\u00f9\u00a4\u007f\u00a2\u00baFR\u0018\u0010\u00edB\u000b06\u00b6b4\u0089\u00e8H\u0003\u00e4\u00ea\u0082\b\u0010\u0006\u0080!\u00f7\u00a3l\u001fG\u0090Q\u00f0)\u00ea:\u00a2\u00ae 98\u0085\u00129e\u00d8r\u00de\u00a6\u001b\u0019\u00b890\u00a7I\u0088ORvk\u00a0\u00c1\u00bac\u009f!<?:V\u0010b\f\u00c8\u00a3l6\u00f7\u001f.~\u00b5\u0003\u00fa\u00b4\u0088|\u0010H\u00cekY\u00d5\b\ConfigPanel:&\u00fa\u000f\u00fa\u00a5\u0098t(\u0082\u00a0@5\u0086\u00ed\u00de;\u00a1z\u00ed\u0001\u00c5\u00c2\u0012\u0019<\u00d2\u00a0\u00cd\u0090`,\t\u0005\u00e2\u00af\u00c6\f\u008bv;\b\u008b\u0092\u0015\u00bdK\u0091\u0096\u0010\u0014bQ?\u0086\u0080p\u00e689;\u008b\u00c7?\u00e3\u00dd <\u00b4m\u00c7v4\u0004>\u0019V\u00f1\u00bf\u00c2G\u00be\u00e8o!\u00be\u00a3\u00f4_}\u0080\u00a6\u00bc\u0015\u00a1\u0003\u00b6\u0082\u0095";
                        var19_6 = "D\u008c\u000b\u008f\u00bcO\u0007\u00e2\u008aXj\u00c1V\u00eb)P\u00ed\u00e3a=\u0005\u00e5\u0088\u00d6 R/\u0096\u001c\u00a3$'\u0083P\u00b3\u00a8>\u00c0\u00d2Y\u0013\u00dd$|\u008c\u00c4\u009a!Do\u00f4\u00ac\u00a9\u00c7(\u0080\u00d0 \u0091\u0086\u009b\u0085\u00c4\u000b\u0000RS\u00b1\u0081\u00f8\u00d6F:\u001a\u00af4\u0094\u001f!f\u0081\u0083\u00ae\u0088\u0099\u0087\u001e\u0097\u00a2A8\u00d3\u00c7\u00ff3\u0081\"bx\u00f7\u00fd\u009a\u0003\u009d\u00e4\u0099oc\u00b0\u00f64=\u00e6\u00db{\u00b9[\u00e2f@\r\u0001r\u00a8\u0093r\u00c3\u00b1\u00f4\u00a5\u0004n0\u0088\u0011\u009f\u00bau\u0001a\u000fJ\u00fd\u00ae\u0086&\u00f5\u0018\u00a5\u008a\u008a\u0015\u00feE\u0089a\u00ba\u000bD\u00b4\u001d\u0081\\\u000b\u0095\u0088|J@L\u00fe\u00b5(\u0098U\u009a\u00cbNj\u00e7\u00edf\u00ea^\u001d\u0084DzvE\u0099#\u00be){h:\UI\u00bd\u00a6v\u00f8\u00ae`\u00f9\u00a4\u007f\u00a2\u00baFR\u0018\u0010\u00edB\u000b06\u00b6b4\u0089\u00e8H\u0003\u00e4\u00ea\u0082\b\u0010\u0006\u0080!\u00f7\u00a3l\u001fG\u0090Q\u00f0)\u00ea:\u00a2\u00ae 98\u0085\u00129e\u00d8r\u00de\u00a6\u001b\u0019\u00b890\u00a7I\u0088ORvk\u00a0\u00c1\u00bac\u009f!<?:V\u0010b\f\u00c8\u00a3l6\u00f7\u001f.~\u00b5\u0003\u00fa\u00b4\u0088|\u0010H\u00cekY\u00d5\b\ConfigPanel:&\u00fa\u000f\u00fa\u00a5\u0098t(\u0082\u00a0@5\u0086\u00ed\u00de;\u00a1z\u00ed\u0001\u00c5\u00c2\u0012\u0019<\u00d2\u00a0\u00cd\u0090`,\t\u0005\u00e2\u00af\u00c6\f\u008bv;\b\u008b\u0092\u0015\u00bdK\u0091\u0096\u0010\u0014bQ?\u0086\u0080p\u00e689;\u008b\u00c7?\u00e3\u00dd <\u00b4m\u00c7v4\u0004>\u0019V\u00f1\u00bf\u00c2G\u00be\u00e8o!\u00be\u00a3\u00f4_}\u0080\u00a6\u00bc\u0015\u00a1\u0003\u00b6\u0082\u0095".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiUtil22.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ea}\u00ec\u000e9U]h\u0082\u007f\u0000,\u00c5\u00a4\u000f\u00d7\u00c2\u0092^\u008f\u00aa\u0085\u00cb\u0084j\u0012@?\u007f5\u00d5\u00c4\u0010\u00a8;S\u00d7\u00e2\u00f6,S`\u00bc:\u0090k\u0005Y\u00f5";
                            var19_6 = "\u00ea}\u00ec\u000e9U]h\u0082\u007f\u0000,\u00c5\u00a4\u000f\u00d7\u00c2\u0092^\u008f\u00aa\u0085\u00cb\u0084j\u0012@?\u007f5\u00d5\u00c4\u0010\u00a8;S\u00d7\u00e2\u00f6,S`\u00bc:\u0090k\u0005Y\u00f5".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiUtil22.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                GuiUtil22.b = var20_3;
                GuiUtil22.c = new String[16];
                GuiUtil22.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = ">\u00e2?\u008e\u00ed{K\u00cbEi\u00d0)6!N\b\u001b\u00a9\u00e5\u00f8\u00c8\u00a8\u0002\u00ee\u00b2\u00fe\u0081\u00ca\u0005\u00b5\u00d5\u00d6A\u00e2\u00ec(\u00b9\u00ef\u00ea\u00c3\u00c6\u00c9\u00c9\u00cf\u00e1HT\u0082";
                var5_15 = ">\u00e2?\u008e\u00ed{K\u00cbEi\u00d0)6!N\b\u001b\u00a9\u00e5\u00f8\u00c8\u00a8\u0002\u00ee\u00b2\u00fe\u0081\u00ca\u0005\u00b5\u00d5\u00d6A\u00e2\u00ec(\u00b9\u00ef\u00ea\u00c3\u00c6\u00c9\u00c9\u00cf\u00e1HT\u0082".length();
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
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00b9\u00dc\u0086;\u0087\t!\u00bb\u007f\"r\u00aa\u00fa@)\u009a";
                    var5_15 = "\u00b9\u00dc\u0086;\u0087\t!\u00bb\u007f\"r\u00aa\u00fa@)\u009a".length();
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
lbl91:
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        GuiUtil22.e = var6_12;
        GuiUtil22.f = new Integer[8];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x197;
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
                throw new RuntimeException("su/catlean/GuiUtil22", exception);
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
            GuiUtil22.c[n11] = GuiUtil22.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil22.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2D72;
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
                throw new RuntimeException("su/catlean/GuiUtil22", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil22.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil22.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil22" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil22.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil22.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

