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

import com.google.common.collect.Maps;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.FileUtil;
import su.catlean.ReflectionUtil35;
import su.catlean.InventorySnapshot;
import su.catlean.NMdtvc;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.Internal15;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn34;
import su.catlean.PanelTab;
import su.catlean.LambdaFn45;

public final class LambdaFn35
extends PanelTab {
    @NotNull
    public static final Internal15 E;
    @NotNull
    private final Map S;
    @NotNull
    private final NMdtvc r;
    @Nullable
    private static PanelTab x;
    private static int[] A;
    private static final long a;
    private static final String[] c;
    private static final String[] f;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map m;

    public LambdaFn35(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x34DBEE369D6FL;
        long l13 = l11 ^ 0x30C5CECE0900L;
        long l14 = l11 ^ 0x18313D159752L;
        super(l13);
        this.S = new LinkedHashMap();
        CallSite callSite = ReflectionInterop.a("A", (long)8148080865699098810L, (long)l10);
        try {
            this.r = new NMdtvc(0.0f, 0.0f, 40.0f, l14, 15.0f, "", () -> LambdaFn35.b(this), 0, ColorPalette.I.a(), ColorPalette.I.p(), 0.0f, 0.0f, (int)LambdaFn35.c("q", (int)9775, (long)(0x5B0F7805EDA29636L ^ l10)), null);
            this.P(l12);
            if (ReflectionInterop.a("A", (long)8173339116239483911L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)8089603445887533535L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final void U(String string, int n10, int n11) {
        InventorySnapshot f62;
        ReflectionUtil35 df2;
        Object v122;
        ReflectionUtil35 df3;
        long l10;
        long l11;
        block6: {
            long l12;
            long l13 = l12 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ a;
            l11 = l13 ^ 0x2774F30390B9L;
            long l14 = l13 ^ 0x682C2339E78L;
            l10 = l13 ^ 0xD1C3DF58CE9L;
            Iterable iterable = FileUtil.S.T().L(l14);
            df3 = FileUtil.S.T();
            CallSite callSite = ReflectionInterop.a("A", (long)8990838313884843372L, (long)l12);
            boolean bl2 = false;
            block2: for (Object v122 : iterable) {
                block3: while (true) {
                    Object var16_13;
                    Object v22 = var16_13 = v122;
                    do {
                        InventorySnapshot f63 = v22;
                        boolean bl3 = false;
                        if (!Intrinsics.areEqual(f63.h(), string)) continue block2;
                        v122 = var16_13;
                        if (n11 >= 0) continue block3;
                    } while (callSite != null);
                    break;
                }
                break block6;
            }
            v122 = null;
        }
        try {
            df2 = df3;
            f62 = v122;
            if (f62 == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        df2.d(l10, f62);
        this.P(l11);
    }

    private final void p(String string, long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x1F7250CB826DL;
        long l13 = l11 ^ 0x3E8461FB8CACL;
        FileUtil.S.T().L(l13).removeIf(arg_0 -> LambdaFn35.S(arg_0 -> LambdaFn35.U(string, arg_0), arg_0));
        this.P(l12);
    }

    public final void P(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x299D0B709539L;
        long l13 = l11 ^ 0x67657CE23486L;
        this.y(188.0f);
        CallSite callSite = ReflectionInterop.a("A", (long)-3258438766224649362L, (long)l10);
        this.e(119.0f);
        CallSite callSite2 = callSite;
        this.S.clear();
        int n10 = 0;
        int n11 = 0;
        while (n11 < 4) {
            CallSite callSite3;
            block9: {
                block10: {
                    for (int i10 = 0; i10 < LambdaFn35.c("q", (int)2448, (long)(0xA642E8759209A50L ^ l10)); ++i10) {
                        Item item;
                        int n12;
                        block14: {
                            Object v10;
                            block11: {
                                Object v11;
                                block12: {
                                    block13: {
                                        n12 = n10;
                                        try {
                                            try {
                                                try {
                                                    callSite3 = callSite2;
                                                    if (l10 <= 0L) break block9;
                                                    if (callSite3 != null) break block10;
                                                    v10 = FileUtil.S.T().G(l12).X().get(n10);
                                                    if (callSite2 != null) break block11;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (l10 <= 0L) break block12;
                                                if (v10 != null) break block13;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            item = Items.AIR;
                                            break block14;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v11 = FileUtil.S.T().G(l12).X().get(n10);
                                }
                                v10 = v11;
                                Intrinsics.checkNotNull(v11);
                            }
                            item = (Item)v10;
                        }
                        Item item2 = item;
                        Intrinsics.checkNotNull(item2);
                        Item item3 = item2;
                        this.S.put(new NMdtvc((float)i10 * 20.0f, (float)n11 * 20.0f, 18.0f, l13, 18.0f, "", () -> LambdaFn35.e(item3, this, n12), n10, ColorPalette.I.a(), ColorPalette.I.p(), 0.0f, 0.0f, (int)LambdaFn35.c("q", (int)16870, (long)(0x230E9BA57705229L ^ l10)), null), item3);
                        ++n10;
                        if (callSite2 == null) continue;
                    }
                    if (l10 >= 0L) {
                        ++n11;
                    }
                }
                callSite3 = callSite2;
            }
            if (callSite3 == null) continue;
        }
    }

    /*
     * Could not resolve type clashes
     * Unable AutoArmor fully structure code
     */
    private final void G(int var1Fixall, Item var2_2, long var3_3) {
        block10: {
            var5_4 = (var3_3 = LambdaFn35.a ^ var3_3) ^ 50995885639836L;
            EnumHolder135 = ReflectionInterop.a("A", (long)5720333250686602955L, (long)var3_3);
            Proxy = Maps.newHashMap((Map)this.S);
            Intrinsics.checkNotNullExpressionValue(Proxy, (String)LambdaFn35.b("i", (int)15151, (long)(8793540908198999373L ^ var3_3)));
            var8_5 = Proxy;
            var7_6 = EnumHolder135;
            var9_7 = false;
            block6: for (Object ShaderManager : var8_5.entrySet()) lbl-1000:
            // WatermarkWidget sources

            {
                while (true) {
                    block8: {
                        block9: {
                            var12_10 = var11_9 = ShaderManager;
                            var13_11 = false;
                            try {
                                try {
                                    try {
                                        Internal36 = var7_6;
                                        if (var3_3 <= 0L) break block8;
                                        if (Internal36 != null) break block9;
                                        ReflectionUtil156 = (NMdtvc)var12_10.getKey();
                                        if (var7_6 != null) break block10;
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw new NumberFormatException();
                                    }
                                    if (ReflectionUtil156.D() != var1Fixall) break block9;
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                this.S.put(var12_10.getKey(), var2_2);
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                        }
                        Internal36 = var7_6;
                    }
                    if (Internal36 == null) continue block6;
                    break;
                }
                break;
            }
            ShaderManager = FileUtil.S.T().G(var5_4).X();
            ** while (var3_3 < 0L)
lbl47:
            // 1 sources

            ReflectionUtil156 = ShaderManager.put(var1Fixall, var2_2);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void X(@NotNull DrawContext context, int mouseX, int mouseY, long a) {
        block65: {
            EnumHolder135 = a;
            Proxy = EnumHolder135 ^ 108375153159173L;
            var6_5 = (int)(Proxy >>> 48);
            var7_6 = (int)(Proxy << 16 >>> 48);
            var8_7 = (int)(Proxy << 32 >>> 32);
            var9_8 = EnumHolder135 ^ 31791246469188L;
            var11_9 = EnumHolder135 ^ 49126815337239L;
            ShaderManager = EnumHolder135 ^ 133655327970890L;
            var13_10 = (int)(ShaderManager >>> 48);
            var14_11 = (int)(ShaderManager << 16 >>> 32);
            var15_12 = (int)(ShaderManager << 48 >>> 48);
            var16_13 = EnumHolder135 ^ 25840604453003L;
            Internal36 = EnumHolder135 ^ 98320791175348L;
            var18_14 = (int)(Internal36 >>> 32);
            var19_15 = Internal36 << 32 >>> 32;
            var21_16 = EnumHolder135 ^ 58579855178626L;
            Intrinsics.checkNotNullParameter(context, (String)LambdaFn35.b("i", (int)7917, (long)(8420360907753291935L ^ a)));
            var24_17 = (float)Mc.H((short)var6_5, (short)var7_6, var8_7).getWindow().getScaledWidth() / WatermarkWidget.0f - this.M() / WatermarkWidget.0f;
            var25_18 = (float)Mc.H((short)var6_5, (short)var7_6, var8_7).getWindow().getScaledHeight() / WatermarkWidget.0f - this.G() / WatermarkWidget.0f - 50.0f;
            ReflectionUtil156 = ReflectionInterop.a("A", (long)-2344812820661707044L, (long)a);
            EnumHolder136 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)LambdaFn35.b("i", (int)3917, (long)(7852459072125112636L ^ a)));
            var26_19 = new Color[]{new Color((int)LambdaFn35.c("q", (int)22600, (long)(4956649612742936115L ^ a)), true)};
            RenderUtil.E.r(EnumHolder136, (short)var13_10, var24_17 + (float)LambdaFn35.c("q", (int)27120, (long)(5227486953699833735L ^ a)), var25_18 + 91.5f, var14_11, this.M() - (float)LambdaFn35.c("q", (int)18007, (long)(2892440004630304811L ^ a)), var15_12, 0.5f, var26_19);
            this.r.l(var24_17 + (float)LambdaFn35.c("q", (int)32731, (long)(7817218079117959587L ^ a)), var18_14, var25_18 + 5.0f, mouseX, var19_15, mouseY, context);
            ReflectionUtil61.C(var21_16).R(context, (String)LambdaFn35.b("i", (int)2040, (long)(2977671817241205132L ^ a)), var24_17 + 25.0f, var25_18 + 11.0f, var9_8, ColorPalette.I.N());
            ReflectionUtil61.C(var21_16).R(context, (String)LambdaFn35.b("i", (int)7360, (long)(2296823486262444726L ^ a)) + FileUtil.S.T().G(var16_13).h(), var24_17 + this.M() / WatermarkWidget.0f, var25_18 + 11.0f, var9_8, ColorPalette.I.N());
            var23_21 = ReflectionUtil156;
            var26_20 = 0;
            var27_22 = this.S;
            var28_23 = false;
            var29_24 = var27_22.entrySet().iterator();
            block40: while (var29_24.hasNext()) {
                block62: {
                    block63: {
                        block64: {
                            block50: {
                                block60: {
                                    block61: {
                                        block58: {
                                            block57: {
                                                block59: {
                                                    block56: {
                                                        block55: {
                                                            block53: {
                                                                block52: {
                                                                    block54: {
                                                                        block51: {
                                                                            block49: {
                                                                                block47: {
                                                                                    block46: {
                                                                                        block48: {
                                                                                            block44: {
                                                                                                var31_26 = var30_25 = var29_24.next();
                                                                                                var32_27 = false;
                                                                                                var33_28 = var26_20;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            block45: {
                                                                                                                try {
                                                                                                                    EnumHolder137 = var23_21;
lbl49:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    while (a >= 0L) {
                                                                                                                        if (EnumHolder137 != null) break block40;
                                                                                                                        ReflectionUtil157 = 0;
                                                                                                                        RenderUtil08 /* !! */  = var33_28;
                                                                                                                        if (a <= 0L || var23_21 != null) break block44;
                                                                                                                        break block45;
                                                                                                                    }
                                                                                                                    ** GOTO lbl253
                                                                                                                }
                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            if (ReflectionUtil157 > RenderUtil08 /* !! */ ) break block46;
                                                                                                        }
                                                                                                        catch (NumberFormatException v10) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        ReflectionUtil157 = var33_28;
                                                                                                        if (var23_21 != null) break block47;
                                                                                                    }
                                                                                                    catch (NumberFormatException v11) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    RenderUtil08 /* !! */  = LambdaFn35.c("q", (int)12985, (long)(7554480780774288589L ^ a));
                                                                                                }
                                                                                                catch (NumberFormatException v12) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                if (ReflectionUtil157 >= RenderUtil08 /* !! */ ) break block48;
                                                                                                ReflectionUtil157 = 1;
                                                                                                break block47;
                                                                                            }
                                                                                            catch (NumberFormatException v13) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        ReflectionUtil157 = 0;
                                                                                        break block47;
                                                                                    }
                                                                                    ReflectionUtil157 = 0;
                                                                                }
                                                                                try {
                                                                                    if (a > 0L) {
                                                                                        if (ReflectionUtil157 == 0) break block49;
                                                                                        v14 /* !! */  = false;
                                                                                        break block50;
                                                                                    }
                                                                                    ** GOTO lbl110
                                                                                }
                                                                                catch (NumberFormatException v15) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        ReflectionUtil157 = LambdaFn35.c("q", (int)12985, (long)(7554480780774288589L ^ a));
lbl110:
                                                                                        // WatermarkWidget sources

                                                                                        v16 /* !! */  = var33_28;
                                                                                        if (a < 0L || var23_21 != null) break block51;
                                                                                        if (ReflectionUtil157 > v16 /* !! */ ) break block52;
                                                                                    }
                                                                                    catch (NumberFormatException v17) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ReflectionUtil157 = var33_28;
                                                                                    if (var23_21 != null) break block53;
                                                                                }
                                                                                catch (NumberFormatException v18) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v16 /* !! */  = LambdaFn35.c("q", (int)18285, (long)(9118032515390265627L ^ a));
                                                                            }
                                                                            catch (NumberFormatException v19) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (ReflectionUtil157 >= v16 /* !! */ ) break block54;
                                                                            ReflectionUtil157 = 1;
                                                                            break block53;
                                                                        }
                                                                        catch (NumberFormatException v20) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    ReflectionUtil157 = 0;
                                                                    break block53;
                                                                }
                                                                ReflectionUtil157 = 0;
                                                            }
                                                            try {
                                                                if (a >= 0L) {
                                                                    if (ReflectionUtil157 == 0) break block55;
                                                                    v14 /* !! */  = LambdaFn35.c("q", (int)29434, (long)(8266230314782583945L ^ a));
                                                                    break block50;
                                                                }
                                                                ** GOTO lbl161
                                                            }
                                                            catch (NumberFormatException v21) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    ReflectionUtil157 = LambdaFn35.c("q", (int)14778, (long)(6167428494173185987L ^ a));
lbl161:
                                                                    // WatermarkWidget sources

                                                                    v22 /* !! */  = var33_28;
                                                                    if (a <= 0L || var23_21 != null) break block56;
                                                                    if (ReflectionUtil157 > v22 /* !! */ ) break block57;
                                                                }
                                                                catch (NumberFormatException v23) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil157 = var33_28;
                                                                if (var23_21 != null) break block58;
                                                            }
                                                            catch (NumberFormatException v24) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v22 /* !! */  = LambdaFn35.c("q", (int)20860, (long)(2447106078106406665L ^ a));
                                                        }
                                                        catch (NumberFormatException v25) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        if (ReflectionUtil157 >= v22 /* !! */ ) break block59;
                                                        ReflectionUtil157 = 1;
                                                        break block58;
                                                    }
                                                    catch (NumberFormatException v26) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ReflectionUtil157 = 0;
                                                break block58;
                                            }
                                            ReflectionUtil157 = 0;
                                        }
                                        try {
                                            if (a <= 0L) break block60;
                                            if (ReflectionUtil157 == 0) break block61;
                                            v14 /* !! */  = LambdaFn35.c("q", (int)30098, (long)(1806872065181543400L ^ a));
                                            break block50;
                                        }
                                        catch (NumberFormatException v27) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil157 = 16916;
                                }
                                v14 /* !! */  = LambdaFn35.c("q", (int)ReflectionUtil157, (long)(8037145213569457252L ^ a));
                            }
                            var34_29 = v14 /* !! */ ;
                            try {
                                try {
                                    ((NMdtvc)var31_26.getKey()).l((float)(var26_20 % LambdaFn35.c("q", (int)12985, (long)(7554480780774288589L ^ a))) * 20.0f + var24_17 + 5.0f, var18_14, (float)var34_29 + var25_18 + 30.0f, mouseX, var19_15, mouseY, context);
                                    v28 = var23_21;
                                    if (a < 0L) break block62;
                                    if (v28 != null) break block63;
                                    if (LambdaFn35.x != null) break block64;
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                                context.getMatrices().pushMatrix();
                                context.getMatrices().translate((float)(var26_20 % LambdaFn35.c("q", (int)12985, (long)(7554480780774288589L ^ a))) * 20.0f + var24_17 + 6.0f, (float)var34_29 + var25_18 + 31.0f);
                                context.drawItem(((Item)var31_26.getValue()).asItem().getDefaultStack(), 0, 0);
                                context.getMatrices().popMatrix();
                            }
                            catch (NumberFormatException v30) {
                                throw new NumberFormatException();
                            }
                        }
                        ++var26_20;
                    }
                    v28 = var23_21;
                }
                if (v28 == null) continue;
                v31 = new int[WatermarkWidget];
                if (a < 0L) ** GOTO lbl49
                ReflectionInterop.a("A", (Object)v31, (long)-2310141372920947637L, (long)a);
                break;
            }
            try {
                try {
                    EnumHolder137 = var23_21;
lbl253:
                    // WatermarkWidget sources

                    if (EnumHolder137 != null || (v32 = LambdaFn35.x) == null) break block65;
                }
                catch (NumberFormatException v33) {
                    throw new NumberFormatException();
                }
                v32.B(context, var11_9, mouseX, mouseY);
            }
            catch (NumberFormatException v34) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void p(int a10, char a11, int mouseX, short a12, int mouseY, int mouseButton) {
        block13: {
            long l10;
            float f10;
            float f11;
            NMdtvc f92;
            block14: {
                LambdaFn35 zj2;
                CallSite callSite;
                long l11;
                block11: {
                    long l12;
                    long l13 = l12 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
                    l11 = l13 ^ 0x3DE1A33ECAC5L;
                    long l14 = l13 ^ 0L;
                    int n10 = (int)(l14 >>> 32);
                    int n11 = (int)(l14 << 32 >>> 48);
                    int n12 = (int)(l14 << 48 >>> 48);
                    callSite = ReflectionInterop.a("A", (long)-3373841624768556924L, (long)l12);
                    try {
                        block12: {
                            try {
                                try {
                                    zj2 = this;
                                    if (callSite != null) break block11;
                                    super.p(n10, (char)n11, mouseX, (short)n12, mouseY, mouseButton);
                                    if (x == null) break block12;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                PanelTab zt2 = x;
                                Intrinsics.checkNotNull(zt2);
                                zt2.p(n10, (char)n11, mouseX, (short)n12, mouseY, mouseButton);
                                if (callSite == null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        zj2 = this;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Map map = zj2.S;
                boolean bl2 = false;
                Iterator iterator2 = map.entrySet().iterator();
                block8: while (iterator2.hasNext()) {
                    Map.Entry entry;
                    Map.Entry entry2 = entry = iterator2.next();
                    boolean bl3 = false;
                    try {
                        f92 = (NMdtvc)entry2.getKey();
                        f11 = mouseX;
                        f10 = mouseY;
                        l10 = l11;
                        if (a12 <= 0) {
                            f92.k(f11, f10, l10);
                            while (callSite == null) {
                                if (callSite == null) continue block8;
                                if (a10 < 0) continue;
                                break block8;
                            }
                            break;
                        }
                        break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f92 = this.r;
                f11 = mouseX;
                f10 = mouseY;
                l10 = l11;
            }
            f92.k(f11, f10, l10);
        }
    }

    @Override
    public void P(int key, long a10) {
        block4: {
            long l10 = a10 ^ 0L;
            CallSite callSite = ReflectionInterop.a("A", (long)-8256013294157296443L, (long)a10);
            super.P(key, l10);
            CallSite callSite2 = callSite;
            try {
                PanelTab zt2;
                try {
                    if (callSite2 != null || (zt2 = x) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                zt2.P(key, l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void B(char c10, int a10, int a11) {
        block4: {
            long l10 = (long)a10 << 32 | (long)a11 << 32 >>> 32;
            long l11 = l10 ^ 0L;
            int n10 = (int)(l11 >>> 32);
            int n11 = (int)(l11 << 32 >>> 32);
            CallSite callSite = ReflectionInterop.a("A", (long)-7842487189402348928L, (long)l10);
            super.B(c10, n10, n11);
            CallSite callSite2 = callSite;
            try {
                PanelTab zt2;
                try {
                    if (callSite2 != null || (zt2 = x) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                zt2.B(c10, n10, n11);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void w(double mouseX, double mouseY, double verticalAmount, long a10) {
        block4: {
            long l10 = a10 ^ 0L;
            CallSite callSite = ReflectionInterop.a("A", (long)4133081662583781618L, (long)a10);
            super.w(mouseX, mouseY, verticalAmount, l10);
            CallSite callSite2 = callSite;
            try {
                PanelTab zt2;
                try {
                    if (callSite2 != null || (zt2 = x) == null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                zt2.w(mouseX, mouseY, verticalAmount, l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private static final Unit H(LambdaFn35 zj2, String string) {
        long l10 = a ^ 0x7873374C870L;
        long l11 = l10 ^ 0x64BA6630B51CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x724B281E2715A096L ^ l10;
        Intrinsics.checkNotNullParameter(string, "it");
        zj2.U(string, n10, n11);
        PanelTab zt2 = x;
        Intrinsics.checkNotNull(zt2);
        zt2.g(true);
        return Unit.INSTANCE;
    }

    private static final Unit f(LambdaFn35 zj2, String string) {
        long l10 = a ^ 0x7B4AE1C2D22L;
        long l11 = l10 ^ 0x5C8F5890429AL;
        long cfr_ignored_0 = 0x724B282DBA7D45C4L ^ l10;
        Intrinsics.checkNotNullParameter(string, "it");
        zj2.p(string, l11);
        return Unit.INSTANCE;
    }

    private static final Unit b(LambdaFn35 zj2) {
        Collection collection;
        int n10;
        int n11;
        int n12;
        block2: {
            long l10;
            long l11 = l10 = a ^ 0x1BA7F5D62798L;
            long l12 = l11 ^ 0x2E1EFE255EEFL;
            n12 = (int)(l12 >>> 48);
            n11 = (int)(l12 << 16 >>> 32);
            n10 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x3597CD60FA37L;
            Iterable iterable = FileUtil.S.T().L(l13);
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            long cfr_ignored_0 = 0x2DB4230FE5C78D83L ^ l10;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            CallSite callSite = ReflectionInterop.a("A", (long)1768486227213850915L, (long)l10);
            boolean bl3 = false;
            for (Object t10 : iterable2) {
                collection = collectioPhaseWidget;
                InventorySnapshot f62 = (InventorySnapshot)t10;
                if (callSite == null) {
                    Collection collection3 = collection;
                    boolean bl4 = false;
                    collection3.add(f62.h());
                    if (callSite == null) continue;
                }
                break block2;
            }
            collection = collectioPhaseWidget;
        }
        Function1<String, Unit> function1 = arg_0 -> LambdaFn35.f(zj2, arg_0);
        Function1<String, Unit> function12 = arg_0 -> LambdaFn35.H(zj2, arg_0);
        List list = (List)collection;
        x = new LambdaFn45((short)n12, list, n11, function12, (char)n10, function1);
        return Unit.INSTANCE;
    }

    private static final boolean U(String string, InventorySnapshot f62) {
        long l10 = a ^ 0x16F61DA7CCF6L;
        long cfr_ignored_0 = 0x3ED1FB8FA3086A74L ^ l10;
        Intrinsics.checkNotNullParameter(f62, "it");
        return Intrinsics.areEqual(f62.h(), string);
    }

    private static final boolean S(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final Unit u(LambdaFn35 zj2, int n10, Item item) {
        long l10 = a ^ 0x1AA826933277L;
        long l11 = l10 ^ 0x129243C37CBCL;
        long cfr_ignored_0 = 0x6F844B09E95236A2L ^ l10;
        Intrinsics.checkNotNullParameter(item, "item");
        zj2.G(n10, item, l11);
        PanelTab zt2 = x;
        Intrinsics.checkNotNull(zt2);
        zt2.g(true);
        return Unit.INSTANCE;
    }

    private static final Unit e(Item item, LambdaFn35 zj2, int n10) {
        long l10 = a ^ 0x1305FD4128EDL;
        long l11 = l10 ^ 0x666658E36A64L;
        int n11 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        Item[] itemArray = new Item[]{item};
        x = new LambdaFn34(CollectionsKt.mutableListOf(itemArray), (char)n11, arg_0 -> LambdaFn35.u(zj2, n10, arg_0), l12);
        return Unit.INSTANCE;
    }

    public static final PanelTab A() {
        return x;
    }

    public static final void p(PanelTab zt2) {
        x = zt2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LambdaFn35.a = KeyCombiner.a(-5946887857901503404L, 5881591377469450637L, MethodHandles.lookup().lookupClass()).a(275824764764534L);
                        var20 = LambdaFn35.a ^ 45244816598589L;
                        LambdaFn35.h = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-7460185008470234653L, (long)var20);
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
                        var18_3 = new String[8];
                        var16_4 = 0;
                        var15_5 = "\u001dG\u00ee.>\u00bad\u00ca<p`\u0095\u00aez#\u009e\u00e5O\u0096\u00b0\u00f6D\u00bc\u00e8\u00fe\u00b7\u0096&\u0016^\u00f1\u00f5\u0010<g\u0080\u0098\u00adK\u008a\u00ceBm\u007f4\u00fd+\u00ed\u00a4\u0010f?PE\u00fb%2g\u00ba\u00c5\u0093\u007fY\u00e5)\u00ad\u0010\rw\u001e\u00ce\u00a7p\u00aeE\u0089\u00d2\u0003Hy\u00c1\u0012r \u00b7`\u00d4mA@\u0097s\u00cfi\u009e\u00d1r\u0011\u00e2\u00e6TT68\u0099\u0012#\u00c1\u00cb\u0005=\u00a0\u00e4\u00d5\u0094x\u0010\u00b1YDTr\u00b5,1lr5\u00cdW\u000f\u00f2`";
                        var17_6 = "\u001dG\u00ee.>\u00bad\u00ca<p`\u0095\u00aez#\u009e\u00e5O\u0096\u00b0\u00f6D\u00bc\u00e8\u00fe\u00b7\u0096&\u0016^\u00f1\u00f5\u0010<g\u0080\u0098\u00adK\u008a\u00ceBm\u007f4\u00fd+\u00ed\u00a4\u0010f?PE\u00fb%2g\u00ba\u00c5\u0093\u007fY\u00e5)\u00ad\u0010\rw\u001e\u00ce\u00a7p\u00aeE\u0089\u00d2\u0003Hy\u00c1\u0012r \u00b7`\u00d4mA@\u0097s\u00cfi\u009e\u00d1r\u0011\u00e2\u00e6TT68\u0099\u0012#\u00c1\u00cb\u0005=\u00a0\u00e4\u00d5\u0094x\u0010\u00b1YDTr\u00b5,1lr5\u00cdW\u000f\u00f2`".length();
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
                            var18_3[var16_4++] = LambdaFn35.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u001e$hL\u0087\u0082\u0096=\u00df]\u008cS\u0086\u00c4b\u001f \u00a8\u008cA\u0080>\u00dc\u00c6\u00ce\u00d6\u00e1\u001ajc\u00ca\u0090[\u009e\u008c&\u0018gT<\u00dcW\u00fc\u0015\" \u001c=S";
                            var17_6 = "\u001e$hL\u0087\u0082\u0096=\u00df]\u008cS\u0086\u00c4b\u001f \u00a8\u008cA\u0080>\u00dc\u00c6\u00ce\u00d6\u00e1\u001ajc\u00ca\u0090[\u009e\u008c&\u0018gT<\u00dcW\u00fc\u0015\" \u001c=S".length();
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
                            var18_3[var16_4++] = LambdaFn35.b(var19_9).intern();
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
                LambdaFn35.c = var18_3;
                LambdaFn35.f = new String[8];
                LambdaFn35.m = new HashMap<K, V>(13);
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
                var6_12 = new long[15];
                var3_13 = 0;
                var4_14 = "f\u008d\u00a7\u00d2\u00bf\u0007T\u00a0Pju\u0093\u00d3fv\u00ef\u00b7\u00bd\u0005\u00f4\"I\u009a\u00b5\u0083\u00ad\u00e0Y\u00dc\u0093\u00ad\u00c7\u00f8+oU\u00ae8\u008e\u00eaE\u00db\u0095\u00caG\u0012F\u009f\u00fa+xf@y$a\u00f6\u008b\u00d6^\u0086@\u0092\u00e7\u00d5Ou\u00f2%\f\u00b8\u00cf\u001e\u00ce\u0085h\u00c9\u00bbPP\u00c0\u000b\u001d$\u0093\u009e[\u00cc\u001e\u001a\u00feT\u00b1Sy\u00b8\u00f5\u0018\u00e1\u0084\u0080\u00cbV\u0089";
                var5_15 = "f\u008d\u00a7\u00d2\u00bf\u0007T\u00a0Pju\u0093\u00d3fv\u00ef\u00b7\u00bd\u0005\u00f4\"I\u009a\u00b5\u0083\u00ad\u00e0Y\u00dc\u0093\u00ad\u00c7\u00f8+oU\u00ae8\u008e\u00eaE\u00db\u0095\u00caG\u0012F\u009f\u00fa+xf@y$a\u00f6\u008b\u00d6^\u0086@\u0092\u00e7\u00d5Ou\u00f2%\f\u00b8\u00cf\u001e\u00ce\u0085h\u00c9\u00bbPP\u00c0\u000b\u001d$\u0093\u009e[\u00cc\u001e\u001a\u00feT\u00b1Sy\u00b8\u00f5\u0018\u00e1\u0084\u0080\u00cbV\u0089".length();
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
                    var4_14 = "\u00f6\u0082\u0085:.\u0098\u00dd!\u00f5ms\u00c9J\u00d1\u00f5\u0088";
                    var5_15 = "\u00f6\u0082\u0085:.\u0098\u00dd!\u00f5ms\u00c9J\u00d1\u00f5\u0088".length();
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
        LambdaFn35.i = var6_12;
        LambdaFn35.l = new Integer[15];
        LambdaFn35.E = new Internal15(null);
    }

    public static void z(int[] nArray) {
        A = nArray;
    }

    public static int[] F() {
        return A;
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x40AD;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn35", exception);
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
            LambdaFn35.f[n11] = LambdaFn35.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn35.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn35" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x40A2;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn35", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn35.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn35.c(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn35" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn35.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn35.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

