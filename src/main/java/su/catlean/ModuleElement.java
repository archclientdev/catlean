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
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.RenderUtil01;
import su.catlean.GuiUtil01;
import su.catlean.LambdaFn02;
import su.catlean.LambdaFn03;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.GuiUtil02;
import su.catlean.ReflectionUtil09;
import su.catlean.GuiUtil03;
import su.catlean.GuiUtil04;
import su.catlean.GuiUtil05;
import su.catlean.GuiUtil06;
import su.catlean.GuiLayoutManager;
import su.catlean.ReflectionUtil14;
import su.catlean.GuiUtil07;
import su.catlean.GuiUtil08;
import su.catlean.ReflectionUtil22;
import su.catlean.GuiRenderer;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil59;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Rectangle;
import su.catlean.J05z9;
import su.catlean.Bind;
import su.catlean.SettingGroup;
import su.catlean.KeyNames;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.EnumHolder121;
import su.catlean.UI;
import su.catlean.ItemsValue;
import su.catlean.ReflectionUtil158;
import su.catlean.EnumHolder156;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;
import su.catlean.LambdaFn42;

public final class ModuleElement {
    @NotNull
    private final GuiRenderer Z;
    @NotNull
    private final ModuleBase F;
    private float G;
    private float H;
    private float S;
    private float I;
    @NotNull
    private final ClickGuiState L;
    @NotNull
    private final ClickGuiState x;
    @NotNull
    private final ClickGuiState c;
    @NotNull
    private final ClickGuiState r;
    @NotNull
    private final ClickGuiState t;
    @NotNull
    private final ClickGuiState q;
    @NotNull
    private final ClickGuiState w;
    @NotNull
    private final List g;
    private boolean T;
    private boolean M;
    private long P;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map l;

    /*
     * Unable AutoArmor fully structure code
     */
    public ModuleElement(@NotNull GuiRenderer catComponent, @NotNull ModuleBase module, long a, float x, float y) {
        EnumHolder135 = a = ModuleElement.a ^ a;
        var7_6 = EnumHolder135 ^ 111795305791369L;
        Proxy = EnumHolder135 ^ 19310023686335L;
        var9_7 = (int)(Proxy >>> 48);
        var10_8 = Proxy << 16 >>> 16;
        var12_9 = EnumHolder135 ^ 17569303346185L;
        var14_10 = EnumHolder135 ^ 61711803471991L;
        var16_11 = EnumHolder135 ^ 106115196863528L;
        ShaderManager = EnumHolder135 ^ 50175108998782L;
        var18_12 = (int)(ShaderManager >>> 48);
        var19_13 = (int)(ShaderManager << 16 >>> 32);
        var20_14 = (int)(ShaderManager << 48 >>> 48);
        Internal36 = EnumHolder135 ^ 108619662327020L;
        var21_15 = (int)(Internal36 >>> 56);
        var22_16 = (int)(Internal36 << 8 >>> 32);
        var23_17 = (int)(Internal36 << 40 >>> 40);
        var24_18 = EnumHolder135 ^ 24966460655170L;
        ReflectionUtil156 = EnumHolder135 ^ 46346892377409L;
        var26_19 = (int)(ReflectionUtil156 >>> 48);
        var27_20 = (int)(ReflectionUtil156 << 16 >>> 48);
        var28_21 = (int)(ReflectionUtil156 << 32 >>> 32);
        EnumHolder136 = EnumHolder135 ^ 3690159878957L;
        var29_22 = (int)(EnumHolder136 >>> 48);
        var30_23 = (int)(EnumHolder136 << 16 >>> 48);
        var31_24 = (int)(EnumHolder136 << 32 >>> 32);
        EnumHolder137 = EnumHolder135 ^ 110560615175589L;
        var32_25 = (int)(EnumHolder137 >>> 32);
        var33_26 = (int)(EnumHolder137 << 32 >>> 48);
        var34_27 = (int)(EnumHolder137 << 48 >>> 48);
        var35_28 = EnumHolder135 ^ 126240532432604L;
        var37_29 = EnumHolder135 ^ 28802126869174L;
        ReflectionUtil157 = EnumHolder135 ^ 72856719768766L;
        var39_30 = (int)(ReflectionUtil157 >>> 48);
        var40_31 = (int)(ReflectionUtil157 << 16 >>> 32);
        var41_32 = (int)(ReflectionUtil157 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(catComponent, (String)ModuleElement.a("j", (int)12094, (long)(3593754516604983725L ^ a)));
        Intrinsics.checkNotNullParameter(module, (String)ModuleElement.a("j", (int)28238, (long)(5996955420399294666L ^ a)));
        super();
        this.Z = catComponent;
        this.F = module;
        this.G = x;
        this.H = y;
        this.S = 120.0f;
        this.I = 17.0f;
        this.L = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)2003, (long)(2171436929485452311L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.x = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)20109, (long)(6817211494138576202L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.c = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)11644, (long)(7031197247989948089L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.r = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)20109, (long)(6817211494138576202L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.t = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)20109, (long)(6817211494138576202L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.q = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)20109, (long)(6817211494138576202L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.w = new ClickGuiState(Easing.OUT_QUINT, (long)ModuleElement.c("u", (int)20109, (long)(6817211494138576202L ^ a)), (short)var26_19, (short)var27_20, var28_21);
        this.g = new ArrayList<E>();
        var42_33 = this.F.B();
        var43_34 = false;
        for (T var45_36 : var42_33) {
            block51: {
                block39: {
                    block50: {
                        block49: {
                            block48: {
                                block47: {
                                    block46: {
                                        block45: {
                                            block44: {
                                                block43: {
                                                    block42: {
                                                        block41: {
                                                            block40: {
                                                                block38: {
                                                                    var46_37 = (SettingBase)var45_36;
                                                                    var47_38 = false;
                                                                    var48_39 = var46_37.B();
                                                                    try {
                                                                        if (a <= 0L) break;
                                                                        RenderUtil08 = var48_39 instanceof Boolean;
                                                                        if (a > 0L) {
                                                                            if (!RenderUtil08) break block38;
                                                                            Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)20266, (long)(4032477098919721385L ^ a)));
                                                                            ItemUtil10 = new GuiUtil07(var14_10, var46_37);
                                                                            break block39;
                                                                        }
                                                                        ** GOTO lbl84
                                                                    }
                                                                    catch (NoSuchElementException v10) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                }
                                                                try {
                                                                    RenderUtil08 = var48_39 instanceof Float;
lbl84:
                                                                    // WatermarkWidget sources

                                                                    if (a > 0L) {
                                                                        if (!RenderUtil08) break block40;
                                                                        Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)6760, (long)(2070469539463343345L ^ a)));
                                                                        ItemUtil10 = new ReflectionUtil14(var35_28, var46_37);
                                                                        break block39;
                                                                    }
                                                                    ** GOTO lbl97
                                                                }
                                                                catch (NoSuchElementException v11) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                            }
                                                            try {
                                                                RenderUtil08 = var48_39 instanceof Integer;
lbl97:
                                                                // WatermarkWidget sources

                                                                if (a >= 0L) {
                                                                    if (!RenderUtil08) break block41;
                                                                    Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)15653, (long)(4006900109795855291L ^ a)));
                                                                    ItemUtil10 = new ReflectionUtil09((char)var39_30, var46_37, var40_31, (char)var41_32);
                                                                    break block39;
                                                                }
                                                                ** GOTO lbl110
                                                            }
                                                            catch (NoSuchElementException v12) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        try {
                                                            RenderUtil08 = var48_39 instanceof Bind;
lbl110:
                                                            // WatermarkWidget sources

                                                            if (a > 0L) {
                                                                if (!RenderUtil08) break block42;
                                                                Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)26843, (long)(2297882328133459549L ^ a)));
                                                                ItemUtil10 = new GuiUtil08((char)var29_22, (short)var30_23, var31_24, var46_37);
                                                                break block39;
                                                            }
                                                            ** GOTO lbl123
                                                        }
                                                        catch (NoSuchElementException v13) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    try {
                                                        RenderUtil08 = var48_39 instanceof String;
lbl123:
                                                        // WatermarkWidget sources

                                                        if (a >= 0L) {
                                                            if (!RenderUtil08) break block43;
                                                            Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)15114, (long)(384256832529304965L ^ a)));
                                                            ItemUtil10 = new GuiUtil01(var32_25, var46_37, var33_26, var34_27);
                                                            break block39;
                                                        }
                                                        ** GOTO lbl136
                                                    }
                                                    catch (NoSuchElementException v14) {
                                                        throw new NoSuchElementException();
                                                    }
                                                }
                                                try {
                                                    RenderUtil08 = var48_39 instanceof Color;
lbl136:
                                                    // WatermarkWidget sources

                                                    if (a >= 0L) {
                                                        if (!RenderUtil08) break block44;
                                                        Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)32047, (long)(4044313745504750497L ^ a)));
                                                        ItemUtil10 = new GuiLayoutManager(var46_37, (short)var9_7, var10_8);
                                                        break block39;
                                                    }
                                                    ** GOTO lbl149
                                                }
                                                catch (NoSuchElementException v15) {
                                                    throw new NoSuchElementException();
                                                }
                                            }
                                            try {
                                                RenderUtil08 = var48_39 instanceof SettingGroup;
lbl149:
                                                // WatermarkWidget sources

                                                if (a > 0L) {
                                                    if (!RenderUtil08) break block45;
                                                    Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)28345, (long)(5215608728010643499L ^ a)));
                                                    ItemUtil10 = new GuiUtil02(var46_37, (byte)var21_15, var22_16, var23_17, this);
                                                    break block39;
                                                }
                                                ** GOTO lbl162
                                            }
                                            catch (NoSuchElementException v16) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        try {
                                            RenderUtil08 = var48_39 instanceof J05z9;
lbl162:
                                            // WatermarkWidget sources

                                            if (a >= 0L) {
                                                if (!RenderUtil08) break block46;
                                                Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)1085, (long)(2520663844093604534L ^ a)));
                                                ItemUtil10 = new GuiUtil05(var24_18, var46_37);
                                                break block39;
                                            }
                                            ** GOTO lbl175
                                        }
                                        catch (NoSuchElementException v17) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    try {
                                        RenderUtil08 = var48_39 instanceof ReflectionUtil158;
lbl175:
                                        // WatermarkWidget sources

                                        if (a >= 0L) {
                                            if (!RenderUtil08) break block47;
                                            Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)7442, (long)(7881778524602706818L ^ a)));
                                            ItemUtil10 = new GuiUtil04(var46_37, var12_9);
                                            break block39;
                                        }
                                        ** GOTO lbl188
                                    }
                                    catch (NoSuchElementException v18) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                try {
                                    RenderUtil08 = var48_39 instanceof ItemsValue;
lbl188:
                                    // WatermarkWidget sources

                                    if (a > 0L) {
                                        if (!RenderUtil08) break block48;
                                        Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)24118, (long)(6482870358732269742L ^ a)));
                                        ItemUtil10 = new LambdaFn03(var46_37, (char)var18_12, var19_13, (char)var20_14);
                                        break block39;
                                    }
                                    ** GOTO lbl201
                                }
                                catch (NoSuchElementException v19) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                RenderUtil08 = var48_39 instanceof LambdaFn42;
lbl201:
                                // WatermarkWidget sources

                                if (a > 0L) {
                                    if (!RenderUtil08) break block49;
                                    Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)9610, (long)(1358715934165308176L ^ a)));
                                    ItemUtil10 = new GuiUtil06(var16_11, var46_37);
                                    break block39;
                                }
                                ** GOTO lbl214
                            }
                            catch (NoSuchElementException v20) {
                                throw new NoSuchElementException();
                            }
                        }
                        try {
                            RenderUtil08 = var48_39 instanceof ReflectionUtil59;
lbl214:
                            // WatermarkWidget sources

                            if (!RenderUtil08) break block50;
                            Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)16933, (long)(5981011385960789167L ^ a)));
                            ItemUtil10 = new GuiUtil03(var46_37, var37_29);
                            break block39;
                        }
                        catch (NoSuchElementException v21) {
                            throw new NoSuchElementException();
                        }
                    }
                    Intrinsics.checkNotNull(var46_37, (String)ModuleElement.a("j", (int)16772, (long)(8534558362639038214L ^ a)));
                    ItemUtil10 = new LambdaFn02(var7_6, var46_37);
                }
                var49_40 = ItemUtil10;
                try {
                    if (a < 0L || Intrinsics.areEqual(var46_37.M(), ModuleElement.a("j", (int)3491, (long)(1662067856602839850L ^ a))) || Intrinsics.areEqual(var46_37.M(), ModuleElement.a("j", (int)10902, (long)(1913939548488997898L ^ a)))) break block51;
                }
                catch (NoSuchElementException v22) {
                    throw new NoSuchElementException();
                }
                var50_41 = var49_40;
                var51_42 = false;
                this.g.add(var50_41);
            }
            if (a >= 0L) continue;
            break;
        }
    }

    @NotNull
    public final ModuleBase x() {
        return this.F;
    }

    public final float I() {
        return this.G;
    }

    public final void c(float f10) {
        this.G = f10;
    }

    public final float H() {
        return this.H;
    }

    public final void b(float f10) {
        this.H = f10;
    }

    public final float P() {
        return this.S;
    }

    public final void F(float f10) {
        this.S = f10;
    }

    public final float b() {
        return this.I;
    }

    public final void x(float f10) {
        this.I = f10;
    }

    @NotNull
    public final List R(long l10) {
        Object object;
        l10 = a ^ l10;
        Iterable iterable = this.g;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl3 = false;
        Iterator iterator2 = iterable2.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)973900236659475332L, (long)l10);
        block2: while (iterator2.hasNext()) {
            object = iterator2.next();
            do {
                Object object2;
                block4: {
                    block5: {
                        Object object3 = object;
                        GuiComponent a_2 = (GuiComponent)object3;
                        boolean bl4 = false;
                        try {
                            object2 = (Boolean)a_2.t().U().invoke();
                            if (l10 <= 0L) break block4;
                            if (callSite == false) break block5;
                            if (!object2) continue block2;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        collection.add(object3);
                    }
                    object2 = callSite;
                }
                if (object2) continue block2;
                object = (List)collection;
            } while (l10 < 0L);
        }
        return object;
    }

    public final void E(@NotNull List value, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(value, (String)((Object)ModuleElement.a("j", (int)28499, (long)(0x133A5335A11B34EL ^ a10))));
        this.g.addAll(value);
    }

    public final boolean O() {
        return this.T;
    }

    public final void Y(boolean bl2) {
        this.T = bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void Z(@NotNull DrawContext context, int mouseX, int mouseY, long a, float factor, boolean hAnimation) {
        block152: {
            block154: {
                block153: {
                    block156: {
                        block150: {
                            block151: {
                                block148: {
                                    block149: {
                                        block145: {
                                            block147: {
                                                block146: {
                                                    block143: {
                                                        block144: {
                                                            block155: {
                                                                block142: {
                                                                    block140: {
                                                                        block139: {
                                                                            block137: {
                                                                                block138: {
                                                                                    block135: {
                                                                                        block136: {
                                                                                            block128: {
                                                                                                block126: {
                                                                                                    block125: {
                                                                                                        block124: {
                                                                                                            block122: {
                                                                                                                block121: {
                                                                                                                    block123: {
                                                                                                                        block120: {
                                                                                                                            block118: {
                                                                                                                                block117: {
                                                                                                                                    block119: {
                                                                                                                                        block116: {
                                                                                                                                            EnumHolder135 = a = ModuleElement.a ^ a;
                                                                                                                                            var8_7 = EnumHolder135 ^ 6079161294096L;
                                                                                                                                            var10_8 = EnumHolder135 ^ 92366383950818L;
                                                                                                                                            Proxy = EnumHolder135 ^ 2460758313435L;
                                                                                                                                            var12_9 = (int)(Proxy >>> 32);
                                                                                                                                            var13_10 = (int)(Proxy << 32 >>> 48);
                                                                                                                                            var14_11 = (int)(Proxy << 48 >>> 48);
                                                                                                                                            var15_12 = EnumHolder135 ^ 40993763554550L;
                                                                                                                                            var17_13 = EnumHolder135 ^ 122166542547577L;
                                                                                                                                            var19_14 = EnumHolder135 ^ 82786413161195L;
                                                                                                                                            ShaderManager = EnumHolder135 ^ 32603587590020L;
                                                                                                                                            var21_15 = (int)(ShaderManager >>> 56);
                                                                                                                                            var22_16 = (int)(ShaderManager << 8 >>> 32);
                                                                                                                                            var23_17 = (int)(ShaderManager << 40 >>> 40);
                                                                                                                                            var24_18 = EnumHolder135 ^ 28525426164059L;
                                                                                                                                            var26_19 = EnumHolder135 ^ 101648231097862L;
                                                                                                                                            var28_20 = EnumHolder135 ^ 72451504707551L;
                                                                                                                                            var30_21 = EnumHolder135 ^ 135690151384379L;
                                                                                                                                            var32_22 = EnumHolder135 ^ 84003375328145L;
                                                                                                                                            Internal36 = EnumHolder135 ^ 74057639157870L;
                                                                                                                                            var34_23 = (int)(Internal36 >>> 48);
                                                                                                                                            var35_24 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                            var36_25 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 66422076261310L;
                                                                                                                                            var37_26 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                            var38_27 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                                            var39_28 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                            var40_29 = EnumHolder135 ^ 125982198850544L;
                                                                                                                                            EnumHolder136 = ReflectionInterop.a("A", (long)5170361485738124432L, (long)a);
                                                                                                                                            Intrinsics.checkNotNullParameter(context, (String)ModuleElement.a("j", (int)220, (long)(3674210325953782020L ^ a)));
                                                                                                                                            var45_30 = EnumHolder136;
                                                                                                                                            try {
                                                                                                                                                EnumHolder137 = this;
                                                                                                                                                ReflectionUtil157 = this.T != false ? 31.0f : 17.0f;
                                                                                                                                            }
                                                                                                                                            catch (NoSuchElementException RenderUtil08) {
                                                                                                                                                throw new NoSuchElementException();
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                EnumHolder137.I = ReflectionUtil157;
                                                                                                                                                ItemUtil10 = this.L;
                                                                                                                                                v10 = this.F.Z(var17_13) != false ? 1.0f : 0.0f;
                                                                                                                                            }
                                                                                                                                            catch (NoSuchElementException v11) {
                                                                                                                                                throw new NoSuchElementException();
                                                                                                                                            }
                                                                                                                                            ItemUtil10.j(v10, var24_18);
                                                                                                                                            v12 = this.x;
                                                                                                                                            var46_31 = this.G;
                                                                                                                                            var47_33 = this.G + this.S - (float)ModuleElement.b("i", (int)29620, (long)(5582943124518239938L ^ a));
                                                                                                                                            var48_35 = mouseX;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v13 = var46_31 == var48_35 ? 0 : (var46_31 < var48_35 ? -1 : 1);
                                                                                                                                                    v14 = var45_30;
                                                                                                                                                    if (a > 0L) {
                                                                                                                                                        if (v14 != false) break block116;
                                                                                                                                                        if (v13 > 0) break block117;
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl80
                                                                                                                                                }
                                                                                                                                                catch (NoSuchElementException v15) {
                                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                                }
                                                                                                                                                v13 = var48_35 == var47_33 ? 0 : (var48_35 < var47_33 ? -1 : 1);
                                                                                                                                            }
                                                                                                                                            catch (NoSuchElementException v16) {
                                                                                                                                                throw new NoSuchElementException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v14 = var45_30;
lbl80:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                if (v14 != false) break block118;
                                                                                                                                                if (v13 > 0) break block119;
                                                                                                                                            }
                                                                                                                                            catch (NoSuchElementException v17) {
                                                                                                                                                throw new NoSuchElementException();
                                                                                                                                            }
                                                                                                                                            v13 = (float)true;
                                                                                                                                            break block118;
                                                                                                                                        }
                                                                                                                                        catch (NoSuchElementException v18) {
                                                                                                                                            throw new NoSuchElementException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v13 = (float)false;
                                                                                                                                    break block118;
                                                                                                                                }
                                                                                                                                v13 = (float)false;
                                                                                                                            }
                                                                                                                            if (v13 == false) break block124;
                                                                                                                            var46_31 = this.H;
                                                                                                                            var47_33 = this.H + this.I;
                                                                                                                            var48_35 = mouseY;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v19 = var46_31 == var48_35 ? 0 : (var46_31 < var48_35 ? -1 : 1);
                                                                                                                                    v20 = var45_30;
                                                                                                                                    if (a > 0L) {
                                                                                                                                        if (v20 != false) break block120;
                                                                                                                                        if (v19 > 0) break block121;
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl126
                                                                                                                                }
                                                                                                                                catch (NoSuchElementException v21) {
                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                }
                                                                                                                                v19 = var48_35 == var47_33 ? 0 : (var48_35 < var47_33 ? -1 : 1);
                                                                                                                            }
                                                                                                                            catch (NoSuchElementException v22) {
                                                                                                                                throw new NoSuchElementException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v20 = var45_30;
lbl126:
                                                                                                                                // WatermarkWidget sources

                                                                                                                                if (v20 != false) break block122;
                                                                                                                                if (v19 > 0) break block123;
                                                                                                                            }
                                                                                                                            catch (NoSuchElementException v23) {
                                                                                                                                throw new NoSuchElementException();
                                                                                                                            }
                                                                                                                            v19 = (float)true;
                                                                                                                            break block122;
                                                                                                                        }
                                                                                                                        catch (NoSuchElementException v24) {
                                                                                                                            throw new NoSuchElementException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v19 = (float)false;
                                                                                                                    break block122;
                                                                                                                }
                                                                                                                v19 = (float)false;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (a > 0L) {
                                                                                                                        if (v19 == false) break block124;
                                                                                                                        v19 = (float)this.T;
                                                                                                                    }
                                                                                                                    if (v19 != false) break block124;
                                                                                                                }
                                                                                                                catch (NoSuchElementException v25) {
                                                                                                                    throw new NoSuchElementException();
                                                                                                                }
                                                                                                                v26 = 0.5f;
                                                                                                                break block125;
                                                                                                            }
                                                                                                            catch (NoSuchElementException v27) {
                                                                                                                throw new NoSuchElementException();
                                                                                                            }
                                                                                                        }
                                                                                                        v26 = 0.0f;
                                                                                                    }
                                                                                                    try {
                                                                                                        if (a > 0L) {
                                                                                                            v12.j(v26, var24_18);
                                                                                                            v12 = this.c;
                                                                                                            v26 = this.T != false ? 1.0f : 0.0f;
                                                                                                        }
                                                                                                    }
                                                                                                    catch (NoSuchElementException v28) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    try {
                                                                                                        if (a > 0L) {
                                                                                                            v12.j(v26, var24_18);
                                                                                                            v12 = this.w;
                                                                                                            v26 = RenderUtil01.O((int)ModuleElement.b("i", (int)4044, (long)(5752229253240816315L ^ a)), var26_19) != false ? 0.0f : 1.0f;
                                                                                                        }
                                                                                                    }
                                                                                                    catch (NoSuchElementException v29) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    v12.j(v26, var24_18);
                                                                                                    this.I = 17.0f + 14.0f * this.EnumHolder20.a();
                                                                                                    var46_32 = RenderUtil.E.c(var10_8, ColorPalette.I.a(), ColorPalette.I.U(), this.L.a());
                                                                                                    var47_34 = RenderUtil.E.c(var10_8, ColorPalette.I.p(), ColorPalette.I.V(), this.L.a());
                                                                                                    try {
                                                                                                        try {
                                                                                                            block127: {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v30 = UI.e.S(var19_14);
                                                                                                                        v31 = EnumHolder121.DEFAULT;
                                                                                                                        if (var45_30 != false) break block126;
                                                                                                                        if (v30 != v31) break block127;
                                                                                                                    }
                                                                                                                    catch (NoSuchElementException v32) {
                                                                                                                        throw new NoSuchElementException();
                                                                                                                    }
                                                                                                                    v33 = context.getMatrices();
                                                                                                                    Intrinsics.checkNotNullExpressionValue(v33, (String)ModuleElement.a("j", (int)23197, (long)(3676806904511396687L ^ a)));
                                                                                                                    ReflectionUtil02.M(v33, this.G, this.H, this.S - (float)ModuleElement.b("i", (int)32008, (long)(1416806556534435963L ^ a)), 17.0f + 14.0f * this.EnumHolder20.a(), 4.0f, var12_9, WatermarkWidget.5f + this.LambdaFn27.a(), 1.0f, (char)var13_10, 1.0f, var46_32, var47_34, 0.0f, 0.0f, (short)var14_11, 0.0f, (int)ModuleElement.b("i", (int)8071, (long)(9115616125512717053L ^ a)), null);
                                                                                                                    if (var45_30 == false) break block128;
                                                                                                                }
                                                                                                                catch (NoSuchElementException v34) {
                                                                                                                    throw new NoSuchElementException();
                                                                                                                }
                                                                                                            }
                                                                                                            v35 = UI.e;
                                                                                                            if (a <= 0L || var45_30 != false) break block129;
                                                                                                        }
                                                                                                        catch (NoSuchElementException v36) {
                                                                                                            throw new NoSuchElementException();
                                                                                                        }
                                                                                                        v30 = v35.S(var19_14);
                                                                                                        v31 = EnumHolder121.RECT;
                                                                                                    }
                                                                                                    catch (NoSuchElementException v37) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                }
                                                                                                if (v30 == v31) {
                                                                                                    block130: {
                                                                                                        var48_36 = this.Z.m();
                                                                                                        var49_39 = false;
                                                                                                        var50_40 = var48_36.listIterator(var48_36.size());
                                                                                                        block90: while (var50_40.hasPrevious()) {
                                                                                                            v38 = var50_40.previous();
                                                                                                            block91: while (true) {
                                                                                                                v39 = var51_41 /* !! */  = v38;
                                                                                                                do {
                                                                                                                    var52_42 = (ModuleElement)v39;
                                                                                                                    var53_44 = false;
                                                                                                                    if (!Intrinsics.areEqual(var52_42.F.X(), this.Z.D().v())) continue block90;
                                                                                                                    v38 = var51_41 /* !! */ ;
                                                                                                                    if (a < 0L) continue block91;
                                                                                                                } while (var45_30 != false);
                                                                                                                break;
                                                                                                            }
                                                                                                            break block130;
                                                                                                        }
                                                                                                        throw new NoSuchElementException((String)ModuleElement.a("j", (int)211, (long)(2714973727870034207L ^ a)));
                                                                                                    }
                                                                                                    try {
                                                                                                        block131: {
                                                                                                            try {
                                                                                                                v40 /* !! */  = Intrinsics.areEqual(((ModuleElement)v38).F.D(), this.F.D());
                                                                                                                if (a > 0L) {
                                                                                                                    if (!v40 /* !! */ ) break block131;
                                                                                                                    v41 = context.getMatrices();
                                                                                                                    Intrinsics.checkNotNullExpressionValue(v41, (String)ModuleElement.a("j", (int)11950, (long)(4756425465715593066L ^ a)));
                                                                                                                    ReflectionUtil02.O(v41, this.G, this.H, this.S - (float)ModuleElement.b("i", (int)32008, (long)(1416806556534435963L ^ a)), 17.0f + 14.0f * this.EnumHolder20.a(), 0.0f, WatermarkWidget.5f + this.LambdaFn27.a(), 1.0f, 1.0f, var46_32, var47_34, 4.0f, 4.0f, 0.0f, var8_7);
                                                                                                                    v40 /* !! */  = var45_30;
                                                                                                                }
                                                                                                                if (!v40 /* !! */ ) ** GOTO lbl331
                                                                                                            }
                                                                                                            catch (NoSuchElementException v42) {
                                                                                                                throw new NoSuchElementException();
                                                                                                            }
                                                                                                        }
                                                                                                        v43 = context.getMatrices();
                                                                                                        Intrinsics.checkNotNullExpressionValue(v43, (String)ModuleElement.a("j", (int)11950, (long)(4756425465715593066L ^ a)));
                                                                                                        ReflectionUtil02.M(v43, this.G, this.H, this.S - (float)ModuleElement.b("i", (int)32008, (long)(1416806556534435963L ^ a)), 17.0f + 14.0f * this.EnumHolder20.a(), 0.0f, var12_9, WatermarkWidget.5f + this.LambdaFn27.a(), 1.0f, (char)var13_10, 1.0f, var46_32, var47_34, 0.0f, 0.0f, (short)var14_11, 0.0f, (int)ModuleElement.b("i", (int)27822, (long)(3539757088159556063L ^ a)), null);
                                                                                                    }
                                                                                                    catch (NoSuchElementException v44) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                } else {
                                                                                                    block133: {
                                                                                                        block132: {
                                                                                                            block129: {
                                                                                                                try {
                                                                                                                    v45 = this;
                                                                                                                    if (var45_30 != false) break block132;
                                                                                                                    v35 = v45.F;
                                                                                                                }
                                                                                                                catch (NoSuchElementException v46) {
                                                                                                                    throw new NoSuchElementException();
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                if (!v35.Z(var17_13)) break block128;
                                                                                                                v45 = this;
                                                                                                            }
                                                                                                            catch (NoSuchElementException v47) {
                                                                                                                throw new NoSuchElementException();
                                                                                                            }
                                                                                                        }
                                                                                                        var48_37 = v45.Z.m();
                                                                                                        var49_39 = false;
                                                                                                        var50_40 = var48_37.listIterator(var48_37.size());
                                                                                                        block93: while (var50_40.hasPrevious()) {
                                                                                                            v48 = var50_40.previous();
                                                                                                            block94: while (true) {
                                                                                                                v49 = var51_41 /* !! */  = v48;
                                                                                                                do {
                                                                                                                    var52_43 = (ModuleElement)v49;
                                                                                                                    var53_45 = false;
                                                                                                                    if (!Intrinsics.areEqual(var52_43.F.X(), this.Z.D().v())) continue block93;
                                                                                                                    v48 = var51_41 /* !! */ ;
                                                                                                                    if (a < 0L) continue block94;
                                                                                                                } while (var45_30 != false);
                                                                                                                break;
                                                                                                            }
                                                                                                            break block133;
                                                                                                        }
                                                                                                        throw new NoSuchElementException((String)ModuleElement.a("j", (int)20232, (long)(2699837413828488897L ^ a)));
                                                                                                    }
                                                                                                    try {
                                                                                                        block134: {
                                                                                                            try {
                                                                                                                v50 /* !! */  = Intrinsics.areEqual(((ModuleElement)v48).F.D(), this.F.D());
                                                                                                                if (a >= 0L) {
                                                                                                                    if (!v50 /* !! */ ) break block134;
                                                                                                                    v51 = context.getMatrices();
                                                                                                                    Intrinsics.checkNotNullExpressionValue(v51, (String)ModuleElement.a("j", (int)11950, (long)(4756425465715593066L ^ a)));
                                                                                                                    ReflectionUtil02.O(v51, this.G - 3.0f, this.H, this.S, 20.0f + 14.0f * this.EnumHolder20.a(), 0.0f, 0.0f, 1.0f, 1.0f, var46_32, var47_34, 7.0f, 7.0f, 0.0f, var8_7);
                                                                                                                    v50 /* !! */  = var45_30;
                                                                                                                }
                                                                                                                if (!v50 /* !! */ ) break block128;
                                                                                                            }
                                                                                                            catch (NoSuchElementException v52) {
                                                                                                                throw new NoSuchElementException();
                                                                                                            }
                                                                                                        }
                                                                                                        v53 = context.getMatrices();
                                                                                                        Intrinsics.checkNotNullExpressionValue(v53, (String)ModuleElement.a("j", (int)11950, (long)(4756425465715593066L ^ a)));
                                                                                                        ReflectionUtil02.M(v53, this.G - 3.0f, this.H, this.S, 19.0f + 14.0f * this.EnumHolder20.a(), 0.0f, var12_9, 0.0f, 1.0f, (char)var13_10, 1.0f, var46_32, var47_34, 0.0f, 0.0f, (short)var14_11, 0.0f, (int)ModuleElement.b("i", (int)27822, (long)(3539757088159556063L ^ a)), null);
                                                                                                    }
                                                                                                    catch (NoSuchElementException v54) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            v55 = Color.BLACK;
                                                                                            Intrinsics.checkNotNullExpressionValue(v55, (String)ModuleElement.a("j", (int)27181, (long)(1566586880232410107L ^ a)));
                                                                                            var42_46 = factor;
                                                                                            var43_47 = ColorPalette.I.M();
                                                                                            var44_48 = v55;
                                                                                            var48_38 = RenderUtil.E.c(var10_8, var44_48, var43_47, var42_46);
                                                                                            try {
                                                                                                cfr_temp_0 = this.LambdaFn27.a() - 0.0f;
                                                                                                v56 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                if (var45_30 != false) break block135;
                                                                                                if (v56 != false) break block136;
                                                                                            }
                                                                                            catch (NoSuchElementException v57) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                            v56 = (float)true;
                                                                                            break block135;
                                                                                        }
                                                                                        v56 = (float)false;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (a >= 0L) {
                                                                                                    if (v56 != false) break block137;
                                                                                                    v56 = (float)RenderUtil01.O((int)ModuleElement.b("i", (int)28839, (long)(2508933209410436562L ^ a)), var26_19);
                                                                                                }
                                                                                                v58 = var45_30;
                                                                                                if (a > 0L) {
                                                                                                    if (v58 != false) break block138;
                                                                                                }
                                                                                                ** GOTO lbl383
                                                                                            }
                                                                                            catch (NoSuchElementException v59) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                            if (v56 == false) break block137;
                                                                                        }
                                                                                        catch (NoSuchElementException v60) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                        v56 = (float)RenderUtil01.O((int)ModuleElement.b("i", (int)27941, (long)(5991981800403951710L ^ a)), var26_19);
                                                                                    }
                                                                                    catch (NoSuchElementException v61) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    v58 = var45_30;
lbl383:
                                                                                    // WatermarkWidget sources

                                                                                    if (v58 != false) break block139;
                                                                                    if (v56 == false) break block137;
                                                                                }
                                                                                catch (NoSuchElementException v62) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                                v56 = (float)true;
                                                                                break block139;
                                                                            }
                                                                            v56 = (float)false;
                                                                        }
                                                                        var49_39 = v56;
                                                                        try {
                                                                            block141: {
                                                                                try {
                                                                                    try {
                                                                                        v63 = System.currentTimeMillis() - this.P;
                                                                                        if (a <= 0L || var45_30 != false) break block140;
                                                                                        if (v63 < ModuleElement.c("u", (int)20001, (long)(4930897360871058094L ^ a))) break block141;
                                                                                    }
                                                                                    catch (NoSuchElementException v64) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                    if (!var49_39) break block142;
                                                                                }
                                                                                catch (NoSuchElementException v65) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                            }
                                                                            v63 = System.currentTimeMillis();
                                                                        }
                                                                        catch (NoSuchElementException v66) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        v67 = Math.sin((double)v63 / 15.0);
                                                                        v68 = var49_39 != false ? 0.5f : 1.0f;
                                                                    }
                                                                    catch (NoSuchElementException v69) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    v70 /* !! */  = v67 * (double)v68;
                                                                    break block155;
                                                                }
                                                                v70 /* !! */  = Float.valueOf(0.0f);
                                                            }
                                                            var50_40 = v70 /* !! */ ;
                                                            try {
                                                                try {
                                                                    v71 = ReflectionUtil61.C(var40_29);
                                                                    v72 = context.getMatrices();
                                                                    v73 = v72;
                                                                    Intrinsics.checkNotNullExpressionValue(v72, (String)ModuleElement.a("j", (int)11950, (long)(4756425465715593066L ^ a)));
                                                                    v74 = this.F.g();
                                                                    v75 = this.G + 4.0f + ((Number)var50_40).floatValue();
                                                                    v76 = (this.S - 8.0f) / WatermarkWidget.0f - ReflectionUtil61.C(var40_29).e(var32_22, this.F.g()) / WatermarkWidget.0f;
                                                                    v77 /* !! */  = UI.e;
                                                                    v78 = var45_30;
                                                                    if (a >= 0L) {
                                                                        if (v78 != false) break block143;
                                                                        if (v77 /* !! */ .M((char)var34_23, (short)var35_24, var36_25) != EnumHolder156.LEFT) break block144;
                                                                    }
                                                                    ** GOTO lbl474
                                                                }
                                                                catch (NoSuchElementException v79) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                v80 = 0.0f;
                                                                break block145;
                                                            }
                                                            catch (NoSuchElementException v81) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        try {
                                                            v82 = this;
                                                            if (var45_30 != false) break block146;
                                                            v77 /* !! */  = v82.F;
                                                        }
                                                        catch (NoSuchElementException v83) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    try {
                                                        v78 = (byte)var21_15;
lbl474:
                                                        // WatermarkWidget sources

                                                        if (v77 /* !! */ .E(v78, var22_16, var23_17).y() == -1) break block147;
                                                        v82 = this;
                                                    }
                                                    catch (NoSuchElementException v84) {
                                                        throw new NoSuchElementException();
                                                    }
                                                }
                                                v80 = v82.ReflectionUtil163.a();
                                                break block145;
                                            }
                                            v80 = 1.0f;
                                        }
                                        try {
                                            try {
                                                try {
                                                    LambdaFn10.X(v71, v73, v74, v75 + v76 * v80, this.H + this.I / WatermarkWidget.0f - 7.0f, RenderUtil.E.e(var30_21, var48_38, 1.0f - this.EnumHolder20.a()), false, 0, (int)ModuleElement.b("i", (int)9292, (long)(4743162625860741432L ^ a)), var15_12, null);
                                                    cfr_tempFixall = this.ReflectionUtil163.a() - 1.0f;
                                                    v85 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                    if (var45_30 != false) break block148;
                                                    if (v85 >= 0) break block149;
                                                }
                                                catch (NoSuchElementException v86) {
                                                    throw new NoSuchElementException();
                                                }
                                                v85 = (float)this.T;
                                                if (var45_30 != false) break block148;
                                            }
                                            catch (NoSuchElementException v87) {
                                                throw new NoSuchElementException();
                                            }
                                            if (v85 != false) break block149;
                                        }
                                        catch (NoSuchElementException v88) {
                                            throw new NoSuchElementException();
                                        }
                                        var51_41 /* !! */  = KeyNames.K.m(this.F.E((byte)var21_15, var22_16, var23_17).y(), var28_20);
                                        try {
                                            try {
                                                v85 = this.F.E((byte)var21_15, var22_16, var23_17).y();
                                                v89 /* !! */  = var45_30;
                                                if (a >= 0L) {
                                                    if (v89 /* !! */  != false) break block148;
                                                    v89 /* !! */  = (CallSite)-1;
                                                }
                                                if (v85 == v89 /* !! */ ) break block149;
                                            }
                                            catch (NoSuchElementException v90) {
                                                throw new NoSuchElementException();
                                            }
                                            v91 = ReflectionUtil61.C(var40_29);
                                            v92 = context.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v92, (String)ModuleElement.a("j", (int)11950, (long)(4756425465715593066L ^ a)));
                                            LambdaFn10.X(v91, v92, var51_41 /* !! */ , this.G + this.S - 10.0f - ReflectionUtil61.C(var40_29).e(var32_22, (String)var51_41 /* !! */ ), this.H + this.I / WatermarkWidget.0f - 7.0f, RenderUtil.E.e(var30_21, ColorPalette.I.N(), 1.0f - this.ReflectionUtil163.a()), false, 0, (int)ModuleElement.b("i", (int)13968, (long)(8055416423624096738L ^ a)), var15_12, null);
                                        }
                                        catch (NoSuchElementException v93) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    try {
                                        v94 = this;
                                        v95 /* !! */  = (int)var45_30;
                                        if (a < 0L) break block150;
                                        if (v95 /* !! */  != 0) break block151;
                                        cfr_temp_2 = v94.EnumHolder20.a() - 0.0f;
                                        v85 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                    }
                                    catch (NoSuchElementException v96) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                if (v85 <= 0) break block156;
                                v94 = this;
                            }
                            v95 /* !! */  = var37_26;
                        }
                        v94.Z(v95 /* !! */ , var38_27, context, mouseX, (short)var39_28, mouseY, var48_38, var47_34);
                    }
                    try {
                        try {
                            if (ReflectionInterop.a("A", (long)5150303803710980627L, (long)a) != null) break block152;
                            if (var45_30 == false) break block153;
                        }
                        catch (NoSuchElementException v97) {
                            throw new NoSuchElementException();
                        }
                        v98 = false;
                        break block154;
                    }
                    catch (NoSuchElementException v99) {
                        throw new NoSuchElementException();
                    }
                }
                v98 = true;
            }
            ReflectionInterop.a("A", (boolean)v98, (long)5169134299187638736L, (long)a);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void Z(int var1Fixall, int var2_2, DrawContext var3_3, int var4_4, short var5_5, int var6_6, Color var7_7, Color var8_8) {
        block61: {
            block60: {
                block58: {
                    block57: {
                        block59: {
                            block56: {
                                block54: {
                                    block53: {
                                        block55: {
                                            block52: {
                                                block51: {
                                                    block50: {
                                                        block48: {
                                                            block47: {
                                                                block49: {
                                                                    block46: {
                                                                        block44: {
                                                                            block43: {
                                                                                block45: {
                                                                                    block42: {
                                                                                        EnumHolder135 = var9_9 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var5_5 << 48 >>> 48) ^ ModuleElement.a;
                                                                                        var11_10 = EnumHolder135 ^ 121976079578661L;
                                                                                        var13_11 = EnumHolder135 ^ 68949244258247L;
                                                                                        var15_12 = EnumHolder135 ^ 38619985288348L;
                                                                                        Proxy = EnumHolder135 ^ 128791634525861L;
                                                                                        var17_13 = (int)(Proxy >>> 32);
                                                                                        var18_14 = (int)(Proxy << 32 >>> 48);
                                                                                        var19_15 = (int)(Proxy << 48 >>> 48);
                                                                                        var20_16 = EnumHolder135 ^ 90532704863112L;
                                                                                        var22_17 = EnumHolder135 ^ 106465393988395L;
                                                                                        var24_18 = EnumHolder135 ^ 116639121063191L;
                                                                                        var26_19 = EnumHolder135 ^ 13703097737797L;
                                                                                        var28_20 = EnumHolder135 ^ 63784030892086L;
                                                                                        var30_21 = EnumHolder135 ^ 6093874254990L;
                                                                                        var32_22 = ReflectionInterop.a("A", (long)8137937262052425448L, (long)var9_9);
                                                                                        var33_23 = this.G + 58.0f;
                                                                                        var34_24 = this.G + 58.0f + this.S / WatermarkWidget.0f - (float)ModuleElement.b("i", (int)32008, (long)(1416933007636154117L ^ var9_9));
                                                                                        var35_25 = var4_4;
                                                                                        try {
                                                                                            try {
                                                                                                ShaderManager = var33_23 == var35_25 ? 0 : (var33_23 < var35_25 ? -1 : 1);
                                                                                                if (var32_22 == false) break block42;
                                                                                                if (ShaderManager > 0) break block43;
                                                                                            }
                                                                                            catch (NoSuchElementException Internal36) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                            ShaderManager = var35_25 == var34_24 ? 0 : (var35_25 < var34_24 ? -1 : 1);
                                                                                        }
                                                                                        catch (NoSuchElementException ReflectionUtil156) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (var32_22 == false) break block44;
                                                                                            if (ShaderManager > 0) break block45;
                                                                                        }
                                                                                        catch (NoSuchElementException EnumHolder136) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                        ShaderManager = (float)true;
                                                                                        break block44;
                                                                                    }
                                                                                    catch (NoSuchElementException EnumHolder137) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                }
                                                                                ShaderManager = (float)false;
                                                                                break block44;
                                                                            }
                                                                            ShaderManager = (float)false;
                                                                        }
                                                                        if (ShaderManager == false) break block50;
                                                                        var33_23 = this.H + 15.0f;
                                                                        var34_24 = this.H + 27.0f;
                                                                        var35_25 = var6_6;
                                                                        try {
                                                                            try {
                                                                                ReflectionUtil157 = var33_23 == var35_25 ? 0 : (var33_23 < var35_25 ? -1 : 1);
                                                                                RenderUtil08 = var32_22;
                                                                                if (var1Fixall > 0) {
                                                                                    if (RenderUtil08 == false) break block46;
                                                                                    if (ReflectionUtil157 > 0) break block47;
                                                                                }
                                                                                ** GOTO lbl86
                                                                            }
                                                                            catch (NoSuchElementException ItemUtil10) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            ReflectionUtil157 = var35_25 == var34_24 ? 0 : (var35_25 < var34_24 ? -1 : 1);
                                                                        }
                                                                        catch (NoSuchElementException v10) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            RenderUtil08 = var32_22;
lbl86:
                                                                            // WatermarkWidget sources

                                                                            if (RenderUtil08 == false) break block48;
                                                                            if (ReflectionUtil157 > 0) break block49;
                                                                        }
                                                                        catch (NoSuchElementException v11) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        ReflectionUtil157 = (float)true;
                                                                        break block48;
                                                                    }
                                                                    catch (NoSuchElementException v12) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                }
                                                                ReflectionUtil157 = (float)false;
                                                                break block48;
                                                            }
                                                            ReflectionUtil157 = (float)false;
                                                        }
                                                        try {
                                                            if (ReflectionUtil157 == false) break block50;
                                                            v13 = 1.0f;
                                                            break block51;
                                                        }
                                                        catch (NoSuchElementException v14) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    v13 = 0.0f;
                                                }
                                                this.t.j(v13, var11_10);
                                                v15 = this.r;
                                                var33_23 = this.G + WatermarkWidget.0f;
                                                var34_24 = this.G + WatermarkWidget.0f + this.S / WatermarkWidget.0f - (float)ModuleElement.b("i", (int)32008, (long)(1416933007636154117L ^ var9_9));
                                                var35_25 = var4_4;
                                                try {
                                                    try {
                                                        v16 = var33_23 == var35_25 ? 0 : (var33_23 < var35_25 ? -1 : 1);
                                                        v17 = var32_22;
                                                        if (var2_2 > 0) {
                                                            if (v17 == false) break block52;
                                                            if (v16 > 0) break block53;
                                                        }
                                                        ** GOTO lbl144
                                                    }
                                                    catch (NoSuchElementException v18) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    v16 = var35_25 == var34_24 ? 0 : (var35_25 < var34_24 ? -1 : 1);
                                                }
                                                catch (NoSuchElementException v19) {
                                                    throw new NoSuchElementException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v17 = var32_22;
lbl144:
                                                    // WatermarkWidget sources

                                                    if (v17 == false) break block54;
                                                    if (v16 > 0) break block55;
                                                }
                                                catch (NoSuchElementException v20) {
                                                    throw new NoSuchElementException();
                                                }
                                                v16 = (float)true;
                                                break block54;
                                            }
                                            catch (NoSuchElementException v21) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        v16 = (float)false;
                                        break block54;
                                    }
                                    v16 = (float)false;
                                }
                                if (v16 == false) break block60;
                                var33_23 = this.H + 15.0f;
                                var34_24 = this.H + 27.0f;
                                var35_25 = var6_6;
                                try {
                                    try {
                                        v22 = var33_23 == var35_25 ? 0 : (var33_23 < var35_25 ? -1 : 1);
                                        v23 = var32_22;
                                        if (var1Fixall >= 0) {
                                            if (v23 == false) break block56;
                                            if (v22 > 0) break block57;
                                        }
                                        ** GOTO lbl190
                                    }
                                    catch (NoSuchElementException v24) {
                                        throw new NoSuchElementException();
                                    }
                                    v22 = var35_25 == var34_24 ? 0 : (var35_25 < var34_24 ? -1 : 1);
                                }
                                catch (NoSuchElementException v25) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                try {
                                    v23 = var32_22;
lbl190:
                                    // WatermarkWidget sources

                                    if (v23 == false) break block58;
                                    if (v22 > 0) break block59;
                                }
                                catch (NoSuchElementException v26) {
                                    throw new NoSuchElementException();
                                }
                                v22 = (float)true;
                                break block58;
                            }
                            catch (NoSuchElementException v27) {
                                throw new NoSuchElementException();
                            }
                        }
                        v22 = (float)false;
                        break block58;
                    }
                    v22 = (float)false;
                }
                try {
                    if (v22 == false) break block60;
                    v28 = 1.0f;
                    break block61;
                }
                catch (NoSuchElementException v29) {
                    throw new NoSuchElementException();
                }
            }
            v28 = 0.0f;
        }
        try {
            if (var5_5 <= 0) {
                v15.j(v28, var11_10);
                v15 = this.q;
                v28 = this.M != false ? 1.0f : 0.0f;
            }
        }
        catch (NoSuchElementException v30) {
            throw new NoSuchElementException();
        }
        v15.j(v28, var11_10);
        RenderUtil.E.h(var3_3, var13_11, new Rectangle(this.G, this.H, this.G + this.S, this.H + this.I));
        v31 = ReflectionUtil61.C(var30_21);
        v32 = var3_3.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v32, (String)ModuleElement.a("j", (int)11950, (long)(4756435474381912084L ^ var9_9)));
        LambdaFn10.X(v31, v32, StringsKt.dropLast((String)ModuleElement.a("j", (int)18396, (long)(1293340203048456566L ^ var9_9)), 3 - (int)((double)4 * ((double)(System.currentTimeMillis() % (long)ModuleElement.b("i", (int)19735, (long)(3430548819065403157L ^ var9_9))) / 700.0))), this.G + 3.0f + (float)ModuleElement.b("i", (int)28808, (long)(2451598733534939787L ^ var9_9)) * (1.0f - this.EnumHolder20.a()), this.H + WatermarkWidget.0f, RenderUtil.E.e(var26_19, var7_7, this.EnumHolder20.a() - 0.1f), false, 0, (int)ModuleElement.b("i", (int)13968, (long)(8055498894730464412L ^ var9_9)), var20_16, null);
        v33 = var3_3.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v33, (String)ModuleElement.a("j", (int)11950, (long)(4756435474381912084L ^ var9_9)));
        ReflectionUtil02.M(v33, this.G + WatermarkWidget.0f, this.H + 17.0f, this.S / WatermarkWidget.0f - (float)ModuleElement.b("i", (int)32008, (long)(1416933007636154117L ^ var9_9)), 12.0f, 3.0f, var17_13, WatermarkWidget.5f + this.ConfigManager.a() / WatermarkWidget.0f, 1.0f - this.ReflectionUtil109.a(), (char)var18_14, 1.0f, RenderUtil.E.c(var15_12, ColorPalette.I.a(), ColorPalette.I.U(), 1.0f - this.ReflectionUtil109.a()), var8_8, 0.0f, 0.0f, (short)var19_15, 0.0f, (int)ModuleElement.b("i", (int)27822, (long)(3539769174986053281L ^ var9_9)), null);
        ReflectionUtil61.V(var28_20).o(var24_18, var3_3, (String)ModuleElement.a("j", (int)9361, (long)(4927045492302623271L ^ var9_9)), this.G + 15.0f, this.H + 17.0f, RenderUtil.E.c(var15_12, ColorPalette.I.N(), ColorPalette.I.M(), this.ConfigManager.a() + (1.0f - this.ReflectionUtil109.a()) / WatermarkWidget.0f));
        v34 = var3_3.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v34, (String)ModuleElement.a("j", (int)11950, (long)(4756435474381912084L ^ var9_9)));
        ReflectionUtil02.M(v34, this.G + 58.0f, this.H + 17.0f, this.S / WatermarkWidget.0f - (float)ModuleElement.b("i", (int)32008, (long)(1416933007636154117L ^ var9_9)), 12.0f, 3.0f, var17_13, WatermarkWidget.5f + this.CatleanPacket.a() / WatermarkWidget.0f, this.ReflectionUtil109.a(), (char)var18_14, 1.0f, RenderUtil.E.c(var15_12, ColorPalette.I.a(), ColorPalette.I.U(), this.ReflectionUtil109.a()), var8_8, 0.0f, 0.0f, (short)var19_15, 0.0f, (int)ModuleElement.b("i", (int)27822, (long)(3539769174986053281L ^ var9_9)), null);
        ReflectionUtil61.V(var28_20).o(var24_18, var3_3, (String)ModuleElement.a("j", (int)24724, (long)(6743365824033879595L ^ var9_9)), this.G + 76.0f, this.H + 17.0f, RenderUtil.E.c(var15_12, ColorPalette.I.N(), ColorPalette.I.M(), this.CatleanPacket.a() + this.ReflectionUtil109.a() / WatermarkWidget.0f));
        RenderUtil.E.a(var22_17, var3_3);
    }

    /*
     * Exception decompiling
     */
    public final void Z(double mouseX, double mouseY, long a, int button) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [44[TRYBLOCK]], but top level block is 48[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void Y(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x643B42A2E90AL;
        ReflectionUtil22.x.G().S(l11);
        this.P = System.currentTimeMillis();
    }

    public final void b(long a10, int key) {
        block15: {
            block16: {
                Bind n_2;
                char c10;
                char c11;
                int n10;
                ModuleBase k92;
                int n11;
                CallSite callSite;
                int n12;
                int n13;
                int n14;
                block14: {
                    block12: {
                        block13: {
                            long l10 = a10 = a ^ a10;
                            long l11 = l10 ^ 0x1C8E0575E93AL;
                            long l12 = l10 ^ 0x56AF5BEC9D45L;
                            n14 = (int)(l12 >>> 32);
                            n13 = (int)(l12 << 32 >>> 48);
                            n12 = (int)(l12 << 48 >>> 48);
                            callSite = ReflectionInterop.a("A", (long)7155242734022361116L, (long)a10);
                            try {
                                n11 = Intrinsics.areEqual(this.Z.a(), this);
                                if (callSite != false) break block12;
                                if (n11 == 0) break block13;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            Iterable iterable = this.g;
                            boolean bl2 = false;
                            block9: for (Object t10 : iterable) {
                                GuiComponent a_2 = (GuiComponent)t10;
                                boolean bl3 = false;
                                try {
                                    a_2.Z(l11, key);
                                    do {
                                        CallSite callSite2 = callSite;
                                        if (a10 >= 0L) {
                                            if (callSite2 != false) break block9;
                                            callSite2 = callSite;
                                        }
                                        if (callSite2 == false) continue block9;
                                    } while (a10 < 0L);
                                    break;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                            }
                        }
                        n11 = this.T;
                    }
                    try {
                        if (callSite != false) break block14;
                        if (n11 == 0) break block15;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                    n11 = key;
                }
                switch (n11) {
                    case 256: 
                    case 261: {
                        k92 = this.F;
                        Bind n_3 = new Bind(-1, this.M, false);
                        n10 = n14;
                        char c10 = (char)n13;
                        c10 = (char)n12;
                        n_2 = n_3;
                        if (a10 < 0L) break;
                        k92.r(n10, c11, c10, n_2);
                        if (callSite == false) break block16;
                    }
                    default: {
                        k92 = this.F;
                        Bind n_3 = new Bind(key, this.M, false);
                        n10 = n14;
                        char c10 = (char)n13;
                        c10 = (char)n12;
                        n_2 = n_3;
                    }
                }
                k92.r(n10, c11, c10, n_2);
            }
            this.T = false;
        }
    }

    public final void i(long a10, char c10) {
        block10: {
            ModuleElement ba2;
            CallSite callSite;
            long l10;
            block9: {
                l10 = (a10 = a ^ a10) ^ 0x1ADC8719B446L;
                callSite = ReflectionInterop.a("A", (long)-2306519830853141331L, (long)a10);
                try {
                    try {
                        ba2 = this.Z.a();
                        if (callSite != false) break block9;
                        if (!Intrinsics.areEqual(ba2, this)) break block10;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                    ba2 = this;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
            }
            Iterable iterable = ba2.g;
            boolean bl2 = false;
            block6: for (Object t10 : iterable) {
                GuiComponent a_2 = (GuiComponent)t10;
                boolean bl3 = false;
                try {
                    a_2.G(l10, c10);
                    do {
                        CallSite callSite2 = callSite;
                        if (a10 > 0L) {
                            if (callSite2 != false) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) continue block6;
                    } while (a10 <= 0L);
                    break;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final boolean T(long a, double mouseX, double mouseY, double verticalAmount) {
        block26: {
            block27: {
                EnumHolder135 = (a = ModuleElement.a ^ a) ^ 82009520409158L;
                var9_5 = (int)(EnumHolder135 >>> 32);
                var10_6 = (int)(EnumHolder135 << 32 >>> 48);
                var11_7 = (int)(EnumHolder135 << 48 >>> 48);
                var13_8 = false;
                var12_9 = ReflectionInterop.a("A", (long)8208009530651644600L, (long)a);
                try {
                    Proxy = Intrinsics.areEqual(this.Z.a(), this);
                    if (var12_9 != false) break block26;
                    if (!Proxy) break block27;
                }
                catch (NoSuchElementException ShaderManager) {
                    throw new NoSuchElementException();
                }
                var14_10 = this.g;
                var15_11 = false;
                for (T var17_13 : var14_10) {
                    block30: {
                        block31: {
                            block33: {
                                block32: {
                                    block28: {
                                        block29: {
                                            var18_14 = (GuiComponent)var17_13;
                                            var19_15 = false;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (var12_9 != false) break block27;
                                                                Internal36 /* !! */  = var18_14.t().s();
                                                                if (var12_9 != false) break block28;
                                                            }
                                                            catch (NoSuchElementException ReflectionUtil156) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            if (a <= 0L) break block28;
                                                            if (Internal36 /* !! */  != null) {
                                                            }
                                                            ** GOTO lbl80
                                                        }
                                                        catch (NoSuchElementException EnumHolder136) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        EnumHolder137 = var18_14.t().s();
                                                        ReflectionUtil157 = EnumHolder137;
                                                        Intrinsics.checkNotNull(EnumHolder137);
                                                        if (a <= 0L || var12_9 != false) break block29;
                                                    }
                                                    catch (NoSuchElementException RenderUtil08) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    ItemUtil10 /* !! */  = (CallSite)ReflectionUtil157.C();
                                                    if (a <= 0L) break block30;
                                                    if (ItemUtil10 /* !! */  == false) break block31;
                                                }
                                                catch (NoSuchElementException v10) {
                                                    throw new NoSuchElementException();
                                                }
                                                v11 = var18_14.t().s();
                                                ReflectionUtil157 = v11;
                                                Intrinsics.checkNotNull(v11);
                                            }
                                            catch (NoSuchElementException v12) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        try {
                                            try {
                                                Internal36 /* !! */  = ReflectionUtil157.V();
                                                if (a <= 0L || var12_9 != false) break block28;
                                                if (Internal36 /* !! */  == EnumHolder108.BOOLS) break block31;
                                            }
                                            catch (NoSuchElementException v13) {
                                                throw new NoSuchElementException();
                                            }
lbl80:
                                            // WatermarkWidget sources

                                            Internal36 /* !! */  = var18_14.t().U().invoke();
                                        }
                                        catch (NoSuchElementException v14) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    try {
                                        try {
                                            v15 = (Boolean)Internal36 /* !! */ ;
                                            v16 = var12_9;
                                            if (a > 0L) {
                                                if (v16 != false) break block32;
                                                if (!v15) break block31;
                                            }
                                            ** GOTO lbl109
                                        }
                                        catch (NoSuchElementException v17) {
                                            throw new NoSuchElementException();
                                        }
                                        v15 = var18_14.i(var9_5, var10_6, var11_7, mouseX, mouseY, verticalAmount);
                                    }
                                    catch (NoSuchElementException v18) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                try {
                                    v16 = var12_9;
lbl109:
                                    // WatermarkWidget sources

                                    if (v16 != false) break block33;
                                    if (!v15) break block31;
                                }
                                catch (NoSuchElementException v19) {
                                    throw new NoSuchElementException();
                                }
                                v15 = true;
                            }
                            var13_8 = v15;
                        }
                        ItemUtil10 /* !! */  = var12_9;
                    }
                    if (ItemUtil10 /* !! */  == false) continue;
                }
                if (a > 0L) {
                }
            }
            Proxy = var13_8;
        }
        return Proxy;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final float n(long a, @NotNull SettingGroup group) {
        block26: {
            block22: {
                block21: {
                    a = ModuleElement.a ^ a;
                    EnumHolder135 = ReflectionInterop.a("A", (long)-4217744894696617104L, (long)a);
                    Intrinsics.checkNotNullParameter(group, (String)ModuleElement.a("j", (int)20779, (long)(5994385846416929288L ^ a)));
                    var4_3 = EnumHolder135;
                    try {
                        try {
                            Proxy = group;
                            if (var4_3 == false) break block21;
                            if (Proxy.C()) break block22;
                        }
                        catch (NoSuchElementException ShaderManager) {
                            throw new NoSuchElementException();
                        }
                        Proxy = group;
                    }
                    catch (NoSuchElementException Internal36) {
                        throw new NoSuchElementException();
                    }
                }
                try {
                    if (Proxy.V() != EnumHolder108.BOOLS) {
                        return 13.0f;
                    }
                }
                catch (NoSuchElementException ReflectionUtil156) {
                    throw new NoSuchElementException();
                }
            }
            var5_4 = 0.0f;
            var5_4 = 13.0f;
            var7_5 = this.g;
            var8_6 = false;
            var9_7 = var7_5;
            var10_8 = new ArrayList<E>();
            var11_9 = false;
            var12_11 = var9_7.iterator();
            block14: while (var12_11.hasNext()) {
                EnumHolder136 /* !! */  = var12_11.next();
lbl41:
                // WatermarkWidget sources

                while (true) {
                    block25: {
                        block24: {
                            block23: {
                                var13_14 = EnumHolder136 /* !! */ ;
                                var14_15 = (GuiComponent)var13_14;
                                var15_16 = false;
                                try {
                                    try {
                                        EnumHolder137 = Intrinsics.areEqual(var14_15.t().s(), group);
                                        ReflectionUtil157 = var4_3;
                                        if (a >= 0L) {
                                            if (ReflectionUtil157 == false) break block23;
                                            if (!EnumHolder137) break block24;
                                        }
                                        ** GOTO lbl67
                                    }
                                    catch (NoSuchElementException RenderUtil08) {
                                        throw new NoSuchElementException();
                                    }
                                    EnumHolder137 = (Boolean)var14_15.t().U().invoke();
                                }
                                catch (NoSuchElementException ItemUtil10) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                ReflectionUtil157 = var4_3;
lbl67:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 == false) break block25;
                                if (!EnumHolder137) break block24;
                            }
                            catch (NoSuchElementException v10) {
                                throw new NoSuchElementException();
                            }
                            EnumHolder137 = true;
                            break block25;
                        }
                        EnumHolder137 = false;
                    }
                    if (!EnumHolder137) continue block14;
                    var10_8.add(var13_14);
                    if (var4_3 != false) continue block14;
                    break;
                }
                break;
            }
            var6_13 = (List)var10_8;
            var7_5 = var6_13;
            var8_6 = false;
            EnumHolder136 /* !! */  = var7_5.iterator();
            ** while (a < 0L)
lbl90:
            // 1 sources

            var9_7 = EnumHolder136 /* !! */ ;
            block16: while (var9_7.hasNext()) {
                var10_8 = var9_7.next();
                var11_10 = (GuiComponent)var10_8;
                var12_12 = false;
                v11 = var5_4 + (var11_10.l() + WatermarkWidget.0f);
                if (a >= 0L) {
                    var5_4 = v11;
                    try {
                        while (var4_3 != false) {
                            if (var4_3 != false) continue block16;
                            if (a <= 0L) continue;
                            break block16;
                        }
                        break;
                    }
                    catch (NoSuchElementException v12) {
                        throw new NoSuchElementException();
                    }
                }
                break block26;
            }
            v11 = var5_4;
        }
        return v11;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                ModuleElement.a = KeyCombiner.a(8444722576647396164L, 5656313608775630292L, MethodHandles.lookup().lookupClass()).a(133265240845848L);
                                ModuleElement.e = new HashMap<K, V>(13);
                                var22 = ModuleElement.a ^ 38418618140718L;
                                var24Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                                Proxy = new byte[8];
                                ShaderManager = Proxy;
                                Proxy[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    ShaderManager = ShaderManager;
                                    ShaderManager[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[28];
                                var29_4 = 0;
                                var28_5 = "\u001a\u00e3`}\u00d1|\u00ff\u009e\u00b7\u008d\u00f0-'\u0000c\u00a6R\u00e5l\u00eb\u0013\u00df6\u00ed\u00c7\u00e9\u0087\u0018\u00df\u00f7\u0082\u00dcZ%7\u00a1+\u000e7}\u0092B\u00fcH\u0018\u00a1I%8\u00de\u0011\u00e3\u0005\u00a6\rlEL\u00bb\u0091T\u00af6\u0012\u00a2\u00c0\u00cf\u00ee\f~\u00f9\b\u0007\u00bd\u00d9\u0087\u008d\u00a7EC\u009cq\u00fa\u007f,\u0094j8\u009a\u00b88\u0098\u009fN\u000bv\u00ee\u0087\u008b\u00e0\u00e6!\u00eb\u00fcLr\u00bb6Z\u00a5\u00fd!\u00bb\u0099t\u009arf\u0000\u00c5\u001a\u00d4b\u0081\fK\u00c3c\u008aG\u0096\u0085\u00e1\u00f5\u0016\u00b3kq\\\u00bb\u00bav\u00a1\u00f8zlq]b\u00b2\u00f7E\u0086@\\h\u00d8\u00cb J\u00ba|C\u0001\u00fa\u0081\u00a9\u00c6\u00df\"\u00fe\u00bb]\u00b7\u00c7\u00a3`\u00c4\u00d5\u0083\u00d4\u00d6-\u00e6\u0010h\u0099\u00cf\u0099^\u00c9\u00ce\u00b0\u00d5K\u009c/\u00cbV\u00c3(\u00c6\u008c\u0089\u00cb\u00af:\u00df\u00810Q\u0093k\u0082\u0003\u00153\u009e>\u00ab\r\u0096\u0014\tyY\u00ca\u00b29\u009d\u00ac\u00b8\u00efj!\u00b9I\u0087\u00af\u00de*\u00a2*\u0083\u0081\u00ce\u00aa\u001e\u00d5=Qt\u0082>\u00c0{.v\u00f9\u00da\Trigger\u00d0i0y\u00f3Wj|\u0014\u00c1\u00d6\u009ef1\u001ee\u0017.\u00a5{cROq\u00ee\u00c3\u0090\u00b0\u00ac\u00ed_\u00c1\u0005\u00d5\u00fe!\u00c5~\u008f\u0095\u00c8\r~\u00a92\u00b5B\u00ab\u00e6\u00f2aN\u00cb\u00aaJ\u00cd\u0094\u00b9\u00d3\u00e5\u007f\u00df:X\u00d3\u00ae\u0019nh\u0088\u0005D\u00bc9-\u00ed\u001b\u00b9\u00ce$\u0018\u00ad\u00a7\u00b4\u00d9N\u0012\u009b\u00c2\u00c8\u00f9\u0081\u00cd\u00d8\u00d9XPR3\u0088&\u00d1C\u00cb\u00be\u00d4\u000e\u0010\u00e3\u00c67\u008c\u00f2\u00e4?\u001b3\u00b1\u00ec\u00e1bA\u008ed\u0010[D7^\u00c0X\u0017&\u00d6\u00cbHe\u00a8?\u00d0\f\u0088\u00a5S\u00f5x@+v\u000b\u00e8\u00978\u00a5g\u00b9?\u00b2\u00cf\u00a4(G\u00f7\u008cg\u00a8M\u00f1\u009e\u00c2\u00ae\u00af\nB\u00b6\u00ff\u00a1\u00a0\u00fe[\u00f3\u00c3\u00bc\u00c1\u00fc\u008c\u00e3\u0084=\u00c6\u00ca\u009f\u00cc\u00e9d;WatermarkWidget\u00f2]+&\u00b2\u0082x\n~\u009fi|\u008aj-\u00bb\u00ca\u00a1gB\u00be*\u0095\u00de\u00b5\u00fa$Z\u00df\u0011az\u001bs.\u00c5\u00dc\u00064DJ\u0013G\u0095\u00fbL\u00a3\u0081\u009e \u00fe\u00ffH\f\u00df\u0006\n\u0007\fcf\u00a0o$\u00f2\u00e1\u00e6\u001e<\u00abx\u008f3d\u0083\u0088d\u009e\u009av\u00e6\u0088H\u0001\u00d4\u0015\u00af\u00bf\u00f5\u001b\u000e\u00d9\u00f2\u00b7\u0094\u00eb\u00d6N\u00ae\u0014\u009c\u00e6\u00e0f\bY\\?\u00f8K\u00b9\u00acQ'\u008b\u00feT\u0004\u0019M\u00aaQ\u0097\u00fc\u00b8\u0010\u00c6\u0088VE*\u00cd\u00efV\u00b3W\u0097CF\u0080\u000b\u00cd3C\u0080M\u008c?\u00e2_\u00f7\u00d9\u0002\u00c5z8\u0010\u0012\u00890\u0089N+\u00d8\u00ae\u00e3*\u00c4z\u0000\u00ccfR7\u00dc[\n\u0097\u00ef\u001b\u0005k\u00d4a\u00d3\u009b\u0014\u0082\u0011\u0001Y\u00ce\u00e2]\u00a1,(\u0090Q\u00c9\u00bd\u00d9S\u00eb\u00eaV\u00fd\u008a\u0004uf,\u0095\u00e4\u00ae\u00eb.q\u0010\u00f9\u00bdcm\u00dd]y\u0000l\u00ec\u00ff\u00be.\u009a\u00cd\u00ad D0f\u0093y\u00dc\"\u00110\u001a2\u0007I@\u00cd\u00c8\u0007\u00a4\u0014\"\u0080W\u00edp\u00bd\u0018\u0005R\u00dd\u00d3J\u0089\u0088\u0015\u0096 \u0093j#\u00a6\u00f4\u0088\u0019\u00cc\u008b\u00ae\u0004D\u00b7\u000463\u00cc\u00ca\u00eb*\u00f6\u00a6\u009b\u00b7G\u0018\u0010\u00e4^^\\\u0083WP\u00d9O\u00bc.\u008f\u0089\u00a6\u009f9\u009b\u00d5\u009b\u0096\u00d6B\u00dd\u00e931\u00a0\u00c3'\u00ba8\u001aD\u0092\u00cd\u00eb\u00d1\u00fa\t\u00ad\u00bf\u0099W\u00bc\u00df\u001e\f\u009b\u0099R\\\u00a0\u00a2\u0016\u0098\u0010,MI\fv\u009cOq\u0080\u00f1\u00d5F\u0011\u00d5\u0014(\n\u00b3\u0017!F\u001b\u00f7*6\u0015K\u00baw\u00ae\u00cexG\t\u00c1U-\u00dao)\u00e8X\u00df\u00e8DV\u00f4\u00c7\u008d\u00ea\u0088 s\u0011&\u0084b\u00c7\u00c2\u0086\u00d5\u00f6\u009a\u00a2\u00b2\u0092tj\u00b2Pm\u0012\u00ccu_\u00cd}L\u00c4\u001f\u0082t\u00df6\u00940\u0007\u000e\u00fe-\u00ff*-\u0089\u008c\u00f5q\u00f6a\u00dfk\bt\u009et\u0096\u00d7\u00a8\u00ac\u00fc\u0000\u00137e\u00f8oK2\u0084\u0092\u0085\u00c2\u0093r\u00f9yPM\u00b1\u00b7\u00a3 Q2\u00b9\u00fa\u0091\u0017\u0086\u00f9\b\u009e\u00d5\u00a5i]\u0093\u00d5B\u00bf\u00b9b#\u008bz\u00c8\u00f6.\u0092\u00d5\u00eb\u00d5\u00ad\u001d\u0097`!\u00fd\u00ed-\f\u001f\u009b\u00ec3GW\u00f1n\u0085\u0001m\u00cd}y\u00feoXM\u00e4\b\u001f\u00a5\u00d4\u0090bB\u008b\u000b\u0093~6\u00c5\u000b\"W\u009ea\u0003\u001f`D\u00e8\u00f8Ra\u00d5/\u00b9O\tA\u0018\u001e\u0013\u00f6\u0012J;|\u0004\u0093~\u00bc\u00a5\u0085s;\u00da\u00d4\u00d2b\u00d7\u00ba50\u00d4h\u00be\u00eb\u00fa\u0001\u00d3\u00e8`S\u00b9\u00ef#4{\u00d4\u00af\u001f}\u00b9\u0098^\u0084\u001a,\u00e66\u0014\u00ce\u00f3\u0010\u00c4`;\u00f4\u0092\u00e7\u00de\u00b2\u008b\u00ab\u0004O\u008a=\u00e0C\u00a8\b\u009bBZ^t\u00ba\r\u00b9\u00c4\u009c\r\"\u001fH_\u0083\u00051\u00c4\u0015\u00a7EP7\u00a4+\u0095\u00ed\u0006\u0011{S(\u0097\u0087\u0007\u00f2\u00e32\u00db\u00aa7\u00e2\u009c/\u00a0\u00ba\u001e\u00f8\u00d1\u00a50\u00b81\u00dc\u0086\u00db}{vjT\u0001\u001e\u0004\u00e6D\u00c5\u0003N\n\u00f4\u00fa\u00b7sUkt\u00c1\u00dd\u00ab\u001e}bS\u0002\u00cdT\u00edaY\u009b\u008cSI\u009e\u00be\u0095\u008cW\u00ae\u000e\u0017N\u00a6\u00eb:\u00b2d\u00e3@\u00b4\u0013;\u0088_\u0000\u00d7\u008c\u0084\u00ad\f\u0099l\u00b3cM\u00a5\u0011\u008dZ\u0005n\fl\u00ddC\u000eo\u00ce\u00c3\u00a6\u00197\u00a9\u00bf\u00a8O\u00b2F\u00aa\u00ebb\u000b\f\u0005\u00cb\u0093/5?\u009f\u0082y\u00b0n+\u0010\u00b7]\b\u008d\u00bbHY\u00b9\u00ed\\Z\u00b8\u00fb,c\u00e3\u0010\u00f1\u00b1\u00131\u00bf\u00b8X\u00ca`\u00ce\u00e2\u00cf\fx\u009bVX^bRj\u00d7\u0094W\u00cf+\u008dk\u00d8~\u0095-R\u007f\u00a4\u00e3.\u00c6\u0012\u008f\u0082\u00dd\u00d9\u00c6\u009f\u00b0(A\u00a7z\u009c\u00bds4\u00ba\u0004\u00f1\u0094\u00a1\u0013>\u00fe\u009fx\u0004\u00fd\u009bX\u00d4=y\u0007\u00c0\u001aH\u00f8\u00ce\u0097\u0098-\u00d9\u00aa[\u00ecMh'\n5q\u00a8\u00d4P\u00d3\u0096\u00c2\u0019\u0086\u0082\u0018^E\u0001\u00fb\u00b0\u00b0\u009e\u00f4v\u00c4\u00d1-V|'\u00eb\u0090\u00f7\u0082+H\u00d5P\u00c6\u00c1T\b\u00d3n\u0088n\u008e\u00b2\u008d\u0011@J\u008cm,\u00e8\u00b0\u00c8j\u00ecu\u00f6S\u0080\u00a1Z\u00d0e\u00f7\u0087\u00fb\u00cd\u00b4wf\u00b8\u000ex\u0096\u00ee(\u00f1\u00d1\u00ee\u00964V\u0093\u00a4\u0002\u00c0\u0012^\u008as\u008b\u0088L\u00ce.>-\u00f6\u00bdN\u0099\u00c0\u00fb\u00d6 l\u00dcQ\u009a8\u00e8\u00de\t\u0097\u00b5_\u00cf\u0097g\u00c6\u00ed\u00fa>\u0005{\u00d7+Mm\u00c6\f\u00b2>g7\u00ff\u009a\u0006<\u00990\u00bb\u00c3F\u00d2\u00bc\u00b9{\u00dc\u009b\u000f\u00f2\u00a7\u00c6\u00e5{`\u00ee\u001c\u00c2\u0015\u0006VZ\u00f1\u0090\u00b8w\u0012\u00ac\u00e0VZGf_\u00d8\u00877\u007f&\u00d6\u00a8\u008b=\u00e79\u00f6(\u00f2r\b \u008ag\u0004\u00d0\u0089C+u\u001b\u00f1\u00af_\u00a5>:G\u00f9\u00e2\u00c9\u0088\u0007\f\u00f6D\u00de\u00c7=Koy<\u00cb\u00b8\u001b3c\u00fc[\u00fat,K\u0094\u0019\u00c6Pl\u009d\u0010\u00fd\u0000\u00a2\u00ea)\u001e\u00cd\u008c3P9\u0018\u001a\u008e\u00e3R\u00fc\u0014\u0003\u00e3\u00d6\u0080w\u00f3v\u00ff\u00cd\u00b0\u001bbGk\u00d6\u0003\u00a9\u009a\u001c\u001f>N\u00b7A\u0088'\u00b82N\u0085\u00864*\u008f0\u0080w\u00b8PC\u0091\u00bf/\u0015\u00dcrgd0\u00f1\u00b2-\u00d2n\u0097\u00d7\u00b85\u00ad9\u00c4\u00d3_5\u00e5\u001c\u00cf\u0007lo\u00f3S\u00cb\u00c0\u00bd\u00dc,\\\u0083\u00e0\u009c\u00ec\u00ea\u00b3Z\u00f8\u0017l9\u0018\u0098+\u0019\u00dfWD\u0003m\u00e8c.i\u008c\u009d\u0088\u001a\u00b9n\u00c3\u00ff\u0091\u0016\u00c9\u009eG\u00ca\u000e\u00dc\u00a6\u00f5z\u0011t_\u007f/\u0013\u0005\u00ea\u00a8\u0010/\u00cb\u0013W\u00fbP\u00c8\u00cb%\u00d2\u00c7pn\u0014_\n\u00ecW\u0090\u0088\u0014\u00f0=\u00c2\u00f4\u008d\u00cd(\u009f\u00cc\u00dd\u00a2\u0003C\u0093\u00cf\u0094\u008aT\u00afm\u0016\u00ed]\u00b9\u00ff\u0006\u00ed\u00e5\u00ca<&\u00bb\u00d6I=\u00c4?\u00de\u0090(\u00d5\u00de\u00fe\u008d\u000f\u00da$@\u0001\u00fe\u0092:R)\u00b3{f\u008e\u0085-5\u00bb/\u00a7b\u00851\u00ff(\u00ed\u00a8\u0095;\u00bc,\u0010\u00c8\u0090`\u00afJ\u0091<\u00cb\u008d\u00a2\u00dc\u00af\u00f3\u0081\u00e7#!J?\u00a5\u0016I{\u0081\u00a5R\u00ae\u0010bM&\u00cb\u00d2\u00eb(\u00c7'~(\u000e\u00e4\u00ab\u00c6\u001b,\u00cdp\u00cb}\t\u00b4\u00dbv\u00aas\u008e-\u00d7\u00a8\u0080\u00ae\u00e652\u00b6\u0003\u0019\u00f2\u0003&\u007f\u0089q\u0082D`\u00e4\u00051f\u00b2\u0090C\u00c4\u0096\u0013#\u00d8b\u009c7\u00d0\u008d\u00f6\u008c\fH\u00f6>\u0095\u00ac\u00f7[7\u00b8\u0098$\u0085\t\u00f4\u0097\u00f5tUz\u00d0\u00d8z!\u00f0\u00bc\u00a3\u00af-\u00b0\u00bc;y\u00f3\u0010X\u009e4a\u00a7ce\u00a5r\u00b0\u001c\u00ed\u001a\u00ca\u0006T\u00b5\u00a7\n:\u00af:\u00f1\u00cf;y$}\u009a\u00cd\u00d6\u00d1\b\u00e6/\u0007\u00b7\u0081\u00ed\u00de\u00ed\u00a7\u00f8\u0002+\u009e\u00ff\u001a\u00aa\u00db\u008e\u0097Z=YG\u0012\u00a7\u0010\u00cf_\u00df$J}\u000f\u00e78\u00c6\u00d0\u00a8^\t\u008e+\u0010\u00b8\u0010#\u00cf`5\u00d5d^\u00e1\u00d5\u0015\u0088\u00b86\u00bc@\u00db4m\u00b8\u00ed\u00db\t\u00f6\u0004!zc_0\u00cdBS;mE\u00ad3\u0092\u00ce2mH\u0013{\u0010p\u00c5\u00e8\u00d5ld\u00d5\u00d6:\u00d03Xm\u00e4\u00c3y\u008c\u0081\u0098\u0002\u00ee\u00ee.e\u00b2\u00cd\u000f;\u00f3\u00f8\u00f4<,\u00bd\u00a02\u00eac:-t\u00a8\u00f9n\u00e7\u00a9\u001e\u009bfmw\u00dfB\u001e\u0013\u00d0\u00d9\u00ab\u009b\u0012\u008a\u0094]\u00aa\u00a8\u00ee\u00e5\u00f6S\u001fd\u00aa\u00ed\u0092\u00f5\u00f25\u00d1e\u00d8\u00ed\u00d5C\u00eb9\u009em\u00f5'\u00b0\u0086\u001f/\u00cc Kzp\u009a\u00c7g\u00f8[\u00c0\u0086\u00c0\u00f4\u001d\u00f3\u0015\u00bf\u00d2\u001b\u00ec\u0099'\u00cbt\u001d\u0082U\u00a1\u00e1\u00fc\u00c7\u00ba+N\u00d6ijD1\u0003\u0003\u00be\u009a\u00ee\u00d1\u0080\u00daDj\u00a8\u008a_\u00e4\u00bc\u00e1Q\\o\u0019e\u0018i\u00f6\u0007\u0012\u0002t\u00a6\u0016TC\u0096\u001b.\u00b5\u001e\u0083\u0014IW\u00c2\u00d5Rbj\n\u00b4\u0098\u0093\u00a5c]\u0093\u00d02\u0083\u00f4\u00b3\u00fan{ \u009e/R\u009eX\u00d5\u009d\u0018\NameProtect\u0090\u00ad\u00d2\u0003\u009ei\u00c4+\u00ab\u00f7\u00167\u00df\u00be8\u0093S\u00d7\u00c4\u00eaN\u00d0";
                                var30_6 = "\u001a\u00e3`}\u00d1|\u00ff\u009e\u00b7\u008d\u00f0-'\u0000c\u00a6R\u00e5l\u00eb\u0013\u00df6\u00ed\u00c7\u00e9\u0087\u0018\u00df\u00f7\u0082\u00dcZ%7\u00a1+\u000e7}\u0092B\u00fcH\u0018\u00a1I%8\u00de\u0011\u00e3\u0005\u00a6\rlEL\u00bb\u0091T\u00af6\u0012\u00a2\u00c0\u00cf\u00ee\f~\u00f9\b\u0007\u00bd\u00d9\u0087\u008d\u00a7EC\u009cq\u00fa\u007f,\u0094j8\u009a\u00b88\u0098\u009fN\u000bv\u00ee\u0087\u008b\u00e0\u00e6!\u00eb\u00fcLr\u00bb6Z\u00a5\u00fd!\u00bb\u0099t\u009arf\u0000\u00c5\u001a\u00d4b\u0081\fK\u00c3c\u008aG\u0096\u0085\u00e1\u00f5\u0016\u00b3kq\\\u00bb\u00bav\u00a1\u00f8zlq]b\u00b2\u00f7E\u0086@\\h\u00d8\u00cb J\u00ba|C\u0001\u00fa\u0081\u00a9\u00c6\u00df\"\u00fe\u00bb]\u00b7\u00c7\u00a3`\u00c4\u00d5\u0083\u00d4\u00d6-\u00e6\u0010h\u0099\u00cf\u0099^\u00c9\u00ce\u00b0\u00d5K\u009c/\u00cbV\u00c3(\u00c6\u008c\u0089\u00cb\u00af:\u00df\u00810Q\u0093k\u0082\u0003\u00153\u009e>\u00ab\r\u0096\u0014\tyY\u00ca\u00b29\u009d\u00ac\u00b8\u00efj!\u00b9I\u0087\u00af\u00de*\u00a2*\u0083\u0081\u00ce\u00aa\u001e\u00d5=Qt\u0082>\u00c0{.v\u00f9\u00da\Trigger\u00d0i0y\u00f3Wj|\u0014\u00c1\u00d6\u009ef1\u001ee\u0017.\u00a5{cROq\u00ee\u00c3\u0090\u00b0\u00ac\u00ed_\u00c1\u0005\u00d5\u00fe!\u00c5~\u008f\u0095\u00c8\r~\u00a92\u00b5B\u00ab\u00e6\u00f2aN\u00cb\u00aaJ\u00cd\u0094\u00b9\u00d3\u00e5\u007f\u00df:X\u00d3\u00ae\u0019nh\u0088\u0005D\u00bc9-\u00ed\u001b\u00b9\u00ce$\u0018\u00ad\u00a7\u00b4\u00d9N\u0012\u009b\u00c2\u00c8\u00f9\u0081\u00cd\u00d8\u00d9XPR3\u0088&\u00d1C\u00cb\u00be\u00d4\u000e\u0010\u00e3\u00c67\u008c\u00f2\u00e4?\u001b3\u00b1\u00ec\u00e1bA\u008ed\u0010[D7^\u00c0X\u0017&\u00d6\u00cbHe\u00a8?\u00d0\f\u0088\u00a5S\u00f5x@+v\u000b\u00e8\u00978\u00a5g\u00b9?\u00b2\u00cf\u00a4(G\u00f7\u008cg\u00a8M\u00f1\u009e\u00c2\u00ae\u00af\nB\u00b6\u00ff\u00a1\u00a0\u00fe[\u00f3\u00c3\u00bc\u00c1\u00fc\u008c\u00e3\u0084=\u00c6\u00ca\u009f\u00cc\u00e9d;WatermarkWidget\u00f2]+&\u00b2\u0082x\n~\u009fi|\u008aj-\u00bb\u00ca\u00a1gB\u00be*\u0095\u00de\u00b5\u00fa$Z\u00df\u0011az\u001bs.\u00c5\u00dc\u00064DJ\u0013G\u0095\u00fbL\u00a3\u0081\u009e \u00fe\u00ffH\f\u00df\u0006\n\u0007\fcf\u00a0o$\u00f2\u00e1\u00e6\u001e<\u00abx\u008f3d\u0083\u0088d\u009e\u009av\u00e6\u0088H\u0001\u00d4\u0015\u00af\u00bf\u00f5\u001b\u000e\u00d9\u00f2\u00b7\u0094\u00eb\u00d6N\u00ae\u0014\u009c\u00e6\u00e0f\bY\\?\u00f8K\u00b9\u00acQ'\u008b\u00feT\u0004\u0019M\u00aaQ\u0097\u00fc\u00b8\u0010\u00c6\u0088VE*\u00cd\u00efV\u00b3W\u0097CF\u0080\u000b\u00cd3C\u0080M\u008c?\u00e2_\u00f7\u00d9\u0002\u00c5z8\u0010\u0012\u00890\u0089N+\u00d8\u00ae\u00e3*\u00c4z\u0000\u00ccfR7\u00dc[\n\u0097\u00ef\u001b\u0005k\u00d4a\u00d3\u009b\u0014\u0082\u0011\u0001Y\u00ce\u00e2]\u00a1,(\u0090Q\u00c9\u00bd\u00d9S\u00eb\u00eaV\u00fd\u008a\u0004uf,\u0095\u00e4\u00ae\u00eb.q\u0010\u00f9\u00bdcm\u00dd]y\u0000l\u00ec\u00ff\u00be.\u009a\u00cd\u00ad D0f\u0093y\u00dc\"\u00110\u001a2\u0007I@\u00cd\u00c8\u0007\u00a4\u0014\"\u0080W\u00edp\u00bd\u0018\u0005R\u00dd\u00d3J\u0089\u0088\u0015\u0096 \u0093j#\u00a6\u00f4\u0088\u0019\u00cc\u008b\u00ae\u0004D\u00b7\u000463\u00cc\u00ca\u00eb*\u00f6\u00a6\u009b\u00b7G\u0018\u0010\u00e4^^\\\u0083WP\u00d9O\u00bc.\u008f\u0089\u00a6\u009f9\u009b\u00d5\u009b\u0096\u00d6B\u00dd\u00e931\u00a0\u00c3'\u00ba8\u001aD\u0092\u00cd\u00eb\u00d1\u00fa\t\u00ad\u00bf\u0099W\u00bc\u00df\u001e\f\u009b\u0099R\\\u00a0\u00a2\u0016\u0098\u0010,MI\fv\u009cOq\u0080\u00f1\u00d5F\u0011\u00d5\u0014(\n\u00b3\u0017!F\u001b\u00f7*6\u0015K\u00baw\u00ae\u00cexG\t\u00c1U-\u00dao)\u00e8X\u00df\u00e8DV\u00f4\u00c7\u008d\u00ea\u0088 s\u0011&\u0084b\u00c7\u00c2\u0086\u00d5\u00f6\u009a\u00a2\u00b2\u0092tj\u00b2Pm\u0012\u00ccu_\u00cd}L\u00c4\u001f\u0082t\u00df6\u00940\u0007\u000e\u00fe-\u00ff*-\u0089\u008c\u00f5q\u00f6a\u00dfk\bt\u009et\u0096\u00d7\u00a8\u00ac\u00fc\u0000\u00137e\u00f8oK2\u0084\u0092\u0085\u00c2\u0093r\u00f9yPM\u00b1\u00b7\u00a3 Q2\u00b9\u00fa\u0091\u0017\u0086\u00f9\b\u009e\u00d5\u00a5i]\u0093\u00d5B\u00bf\u00b9b#\u008bz\u00c8\u00f6.\u0092\u00d5\u00eb\u00d5\u00ad\u001d\u0097`!\u00fd\u00ed-\f\u001f\u009b\u00ec3GW\u00f1n\u0085\u0001m\u00cd}y\u00feoXM\u00e4\b\u001f\u00a5\u00d4\u0090bB\u008b\u000b\u0093~6\u00c5\u000b\"W\u009ea\u0003\u001f`D\u00e8\u00f8Ra\u00d5/\u00b9O\tA\u0018\u001e\u0013\u00f6\u0012J;|\u0004\u0093~\u00bc\u00a5\u0085s;\u00da\u00d4\u00d2b\u00d7\u00ba50\u00d4h\u00be\u00eb\u00fa\u0001\u00d3\u00e8`S\u00b9\u00ef#4{\u00d4\u00af\u001f}\u00b9\u0098^\u0084\u001a,\u00e66\u0014\u00ce\u00f3\u0010\u00c4`;\u00f4\u0092\u00e7\u00de\u00b2\u008b\u00ab\u0004O\u008a=\u00e0C\u00a8\b\u009bBZ^t\u00ba\r\u00b9\u00c4\u009c\r\"\u001fH_\u0083\u00051\u00c4\u0015\u00a7EP7\u00a4+\u0095\u00ed\u0006\u0011{S(\u0097\u0087\u0007\u00f2\u00e32\u00db\u00aa7\u00e2\u009c/\u00a0\u00ba\u001e\u00f8\u00d1\u00a50\u00b81\u00dc\u0086\u00db}{vjT\u0001\u001e\u0004\u00e6D\u00c5\u0003N\n\u00f4\u00fa\u00b7sUkt\u00c1\u00dd\u00ab\u001e}bS\u0002\u00cdT\u00edaY\u009b\u008cSI\u009e\u00be\u0095\u008cW\u00ae\u000e\u0017N\u00a6\u00eb:\u00b2d\u00e3@\u00b4\u0013;\u0088_\u0000\u00d7\u008c\u0084\u00ad\f\u0099l\u00b3cM\u00a5\u0011\u008dZ\u0005n\fl\u00ddC\u000eo\u00ce\u00c3\u00a6\u00197\u00a9\u00bf\u00a8O\u00b2F\u00aa\u00ebb\u000b\f\u0005\u00cb\u0093/5?\u009f\u0082y\u00b0n+\u0010\u00b7]\b\u008d\u00bbHY\u00b9\u00ed\\Z\u00b8\u00fb,c\u00e3\u0010\u00f1\u00b1\u00131\u00bf\u00b8X\u00ca`\u00ce\u00e2\u00cf\fx\u009bVX^bRj\u00d7\u0094W\u00cf+\u008dk\u00d8~\u0095-R\u007f\u00a4\u00e3.\u00c6\u0012\u008f\u0082\u00dd\u00d9\u00c6\u009f\u00b0(A\u00a7z\u009c\u00bds4\u00ba\u0004\u00f1\u0094\u00a1\u0013>\u00fe\u009fx\u0004\u00fd\u009bX\u00d4=y\u0007\u00c0\u001aH\u00f8\u00ce\u0097\u0098-\u00d9\u00aa[\u00ecMh'\n5q\u00a8\u00d4P\u00d3\u0096\u00c2\u0019\u0086\u0082\u0018^E\u0001\u00fb\u00b0\u00b0\u009e\u00f4v\u00c4\u00d1-V|'\u00eb\u0090\u00f7\u0082+H\u00d5P\u00c6\u00c1T\b\u00d3n\u0088n\u008e\u00b2\u008d\u0011@J\u008cm,\u00e8\u00b0\u00c8j\u00ecu\u00f6S\u0080\u00a1Z\u00d0e\u00f7\u0087\u00fb\u00cd\u00b4wf\u00b8\u000ex\u0096\u00ee(\u00f1\u00d1\u00ee\u00964V\u0093\u00a4\u0002\u00c0\u0012^\u008as\u008b\u0088L\u00ce.>-\u00f6\u00bdN\u0099\u00c0\u00fb\u00d6 l\u00dcQ\u009a8\u00e8\u00de\t\u0097\u00b5_\u00cf\u0097g\u00c6\u00ed\u00fa>\u0005{\u00d7+Mm\u00c6\f\u00b2>g7\u00ff\u009a\u0006<\u00990\u00bb\u00c3F\u00d2\u00bc\u00b9{\u00dc\u009b\u000f\u00f2\u00a7\u00c6\u00e5{`\u00ee\u001c\u00c2\u0015\u0006VZ\u00f1\u0090\u00b8w\u0012\u00ac\u00e0VZGf_\u00d8\u00877\u007f&\u00d6\u00a8\u008b=\u00e79\u00f6(\u00f2r\b \u008ag\u0004\u00d0\u0089C+u\u001b\u00f1\u00af_\u00a5>:G\u00f9\u00e2\u00c9\u0088\u0007\f\u00f6D\u00de\u00c7=Koy<\u00cb\u00b8\u001b3c\u00fc[\u00fat,K\u0094\u0019\u00c6Pl\u009d\u0010\u00fd\u0000\u00a2\u00ea)\u001e\u00cd\u008c3P9\u0018\u001a\u008e\u00e3R\u00fc\u0014\u0003\u00e3\u00d6\u0080w\u00f3v\u00ff\u00cd\u00b0\u001bbGk\u00d6\u0003\u00a9\u009a\u001c\u001f>N\u00b7A\u0088'\u00b82N\u0085\u00864*\u008f0\u0080w\u00b8PC\u0091\u00bf/\u0015\u00dcrgd0\u00f1\u00b2-\u00d2n\u0097\u00d7\u00b85\u00ad9\u00c4\u00d3_5\u00e5\u001c\u00cf\u0007lo\u00f3S\u00cb\u00c0\u00bd\u00dc,\\\u0083\u00e0\u009c\u00ec\u00ea\u00b3Z\u00f8\u0017l9\u0018\u0098+\u0019\u00dfWD\u0003m\u00e8c.i\u008c\u009d\u0088\u001a\u00b9n\u00c3\u00ff\u0091\u0016\u00c9\u009eG\u00ca\u000e\u00dc\u00a6\u00f5z\u0011t_\u007f/\u0013\u0005\u00ea\u00a8\u0010/\u00cb\u0013W\u00fbP\u00c8\u00cb%\u00d2\u00c7pn\u0014_\n\u00ecW\u0090\u0088\u0014\u00f0=\u00c2\u00f4\u008d\u00cd(\u009f\u00cc\u00dd\u00a2\u0003C\u0093\u00cf\u0094\u008aT\u00afm\u0016\u00ed]\u00b9\u00ff\u0006\u00ed\u00e5\u00ca<&\u00bb\u00d6I=\u00c4?\u00de\u0090(\u00d5\u00de\u00fe\u008d\u000f\u00da$@\u0001\u00fe\u0092:R)\u00b3{f\u008e\u0085-5\u00bb/\u00a7b\u00851\u00ff(\u00ed\u00a8\u0095;\u00bc,\u0010\u00c8\u0090`\u00afJ\u0091<\u00cb\u008d\u00a2\u00dc\u00af\u00f3\u0081\u00e7#!J?\u00a5\u0016I{\u0081\u00a5R\u00ae\u0010bM&\u00cb\u00d2\u00eb(\u00c7'~(\u000e\u00e4\u00ab\u00c6\u001b,\u00cdp\u00cb}\t\u00b4\u00dbv\u00aas\u008e-\u00d7\u00a8\u0080\u00ae\u00e652\u00b6\u0003\u0019\u00f2\u0003&\u007f\u0089q\u0082D`\u00e4\u00051f\u00b2\u0090C\u00c4\u0096\u0013#\u00d8b\u009c7\u00d0\u008d\u00f6\u008c\fH\u00f6>\u0095\u00ac\u00f7[7\u00b8\u0098$\u0085\t\u00f4\u0097\u00f5tUz\u00d0\u00d8z!\u00f0\u00bc\u00a3\u00af-\u00b0\u00bc;y\u00f3\u0010X\u009e4a\u00a7ce\u00a5r\u00b0\u001c\u00ed\u001a\u00ca\u0006T\u00b5\u00a7\n:\u00af:\u00f1\u00cf;y$}\u009a\u00cd\u00d6\u00d1\b\u00e6/\u0007\u00b7\u0081\u00ed\u00de\u00ed\u00a7\u00f8\u0002+\u009e\u00ff\u001a\u00aa\u00db\u008e\u0097Z=YG\u0012\u00a7\u0010\u00cf_\u00df$J}\u000f\u00e78\u00c6\u00d0\u00a8^\t\u008e+\u0010\u00b8\u0010#\u00cf`5\u00d5d^\u00e1\u00d5\u0015\u0088\u00b86\u00bc@\u00db4m\u00b8\u00ed\u00db\t\u00f6\u0004!zc_0\u00cdBS;mE\u00ad3\u0092\u00ce2mH\u0013{\u0010p\u00c5\u00e8\u00d5ld\u00d5\u00d6:\u00d03Xm\u00e4\u00c3y\u008c\u0081\u0098\u0002\u00ee\u00ee.e\u00b2\u00cd\u000f;\u00f3\u00f8\u00f4<,\u00bd\u00a02\u00eac:-t\u00a8\u00f9n\u00e7\u00a9\u001e\u009bfmw\u00dfB\u001e\u0013\u00d0\u00d9\u00ab\u009b\u0012\u008a\u0094]\u00aa\u00a8\u00ee\u00e5\u00f6S\u001fd\u00aa\u00ed\u0092\u00f5\u00f25\u00d1e\u00d8\u00ed\u00d5C\u00eb9\u009em\u00f5'\u00b0\u0086\u001f/\u00cc Kzp\u009a\u00c7g\u00f8[\u00c0\u0086\u00c0\u00f4\u001d\u00f3\u0015\u00bf\u00d2\u001b\u00ec\u0099'\u00cbt\u001d\u0082U\u00a1\u00e1\u00fc\u00c7\u00ba+N\u00d6ijD1\u0003\u0003\u00be\u009a\u00ee\u00d1\u0080\u00daDj\u00a8\u008a_\u00e4\u00bc\u00e1Q\\o\u0019e\u0018i\u00f6\u0007\u0012\u0002t\u00a6\u0016TC\u0096\u001b.\u00b5\u001e\u0083\u0014IW\u00c2\u00d5Rbj\n\u00b4\u0098\u0093\u00a5c]\u0093\u00d02\u0083\u00f4\u00b3\u00fan{ \u009e/R\u009eX\u00d5\u009d\u0018\NameProtect\u0090\u00ad\u00d2\u0003\u009ei\u00c4+\u00ab\u00f7\u00167\u00df\u00be8\u0093S\u00d7\u00c4\u00eaN\u00d0".length();
                                var27_7 = 192;
                                var26_8 = -1;
lbl20:
                                // WatermarkWidget sources

                                while (true) {
                                    Internal36 = ++var26_8;
                                    ReflectionUtil156 = var28_5.substring(Internal36, Internal36 + var27_7);
                                    EnumHolder136 = -1;
                                    break block26;
                                    break;
                                }
lbl25:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = ModuleElement.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\u00fc\u00e6Y\u00a5\u00ad\u00bc?'\u00baf\u00d1R|\u0087\u0018\u0098\u00ba\u0090\u00d9<\u00f8S\u00ac\u00da\u001e\u00b1 \u00e6\u00eaw\u00e2\u0093\u00a7\u00d5\u009e^^\u00a9t\u00f4\u007fs\u00cch>^\u0012\u00aap<\u0098\u001d\u00ef\u00eb\u00fcev\u00d8\u00e0R\u00c5\u00bd\u00ab\u00f4\u0085\u00d3\b\u00bf\u00beO\u00b4\\?\u00b48!\u00d7\u0012\u00e7(\u0091~\u000e0\u0015\u00db\u00faIN\u0089\u00bb\u00a1\u001b*\u00d1\u008f\u00e3\u00f2\u00dc\u00fdtZtY!AutoGapple\u0094\u007fM,\u00b0\u00d0\u00fd\u00a2\u00a1\u00aa\u00c5\u0013\u0089N\u00acd\u00cb\u00b0\u00bcb\u0014\u00b4\u00c0b\u009ex;\u00c4IRu\u008d\u00eaOr\u00fe7vd\u009c\u00a0\u00ab\u00ca1\u00b4\u009bM\u000b7\u00d34@r\u0017\u00ce\u0004IC\u0018\u00f7{\u0017\u00ac\u00b3[\u001aN\u00e9.PJ4XHK\u00c1>\u0010\u008b\u00a7\u00b0*\u001f^\u008c\u0015\u00b0\u00f8\u00e6\u00e3\u000et\u00dd\u00e7";
                                    var30_6 = "\u00fc\u00e6Y\u00a5\u00ad\u00bc?'\u00baf\u00d1R|\u0087\u0018\u0098\u00ba\u0090\u00d9<\u00f8S\u00ac\u00da\u001e\u00b1 \u00e6\u00eaw\u00e2\u0093\u00a7\u00d5\u009e^^\u00a9t\u00f4\u007fs\u00cch>^\u0012\u00aap<\u0098\u001d\u00ef\u00eb\u00fcev\u00d8\u00e0R\u00c5\u00bd\u00ab\u00f4\u0085\u00d3\b\u00bf\u00beO\u00b4\\?\u00b48!\u00d7\u0012\u00e7(\u0091~\u000e0\u0015\u00db\u00faIN\u0089\u00bb\u00a1\u001b*\u00d1\u008f\u00e3\u00f2\u00dc\u00fdtZtY!AutoGapple\u0094\u007fM,\u00b0\u00d0\u00fd\u00a2\u00a1\u00aa\u00c5\u0013\u0089N\u00acd\u00cb\u00b0\u00bcb\u0014\u00b4\u00c0b\u009ex;\u00c4IRu\u008d\u00eaOr\u00fe7vd\u009c\u00a0\u00ab\u00ca1\u00b4\u009bM\u000b7\u00d34@r\u0017\u00ce\u0004IC\u0018\u00f7{\u0017\u00ac\u00b3[\u001aN\u00e9.PJ4XHK\u00c1>\u0010\u008b\u00a7\u00b0*\u001f^\u008c\u0015\u00b0\u00f8\u00e6\u00e3\u000et\u00dd\u00e7".length();
                                    var27_7 = 184;
                                    var26_8 = -1;
lbl34:
                                    // WatermarkWidget sources

                                    while (true) {
                                        EnumHolder137 = ++var26_8;
                                        ReflectionUtil156 = var28_5.substring(EnumHolder137, EnumHolder137 + var27_7);
                                        EnumHolder136 = 0;
                                        break block26;
                                        break;
                                    }
                                    break;
                                }
lbl39:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = ModuleElement.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block27;
                                    break;
                                }
                            }
                            var32_9 = var24Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                        ModuleElement.b = var31_3;
                        ModuleElement.d = new String[28];
                        ModuleElement.i = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                        RenderUtil08 = new byte[8];
                        ItemUtil10 = RenderUtil08;
                        RenderUtil08[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ItemUtil10 = ItemUtil10;
                            ItemUtil10[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[14];
                        var14_13 = 0;
                        var15_14 = "\u0083\u000b\u00c5d\u0019\u0098\u00c6\u00f8\u00f4\u00e0\u00c0\u00c7?W\u001c>\u00ae\u00d5\u008agC\u009c\u00e5\u00fc4g4T\u00fe\u0012\u00d845\u0015\u00fe\u00a9\u00f5v\u00eb\u00ff\u00cc\u0092\u00ebGA\u00fa\u0005\u00b9Ff\"\u00d8e\u0002\u00bd\u0081\u001a4\u00d6O\u00b4\u00b4\u00e3)9\u00af\u0097\u00cd\u00afv\u00975\u00deV\u0098\u00a5\u00bb5\u009b\u007fg3\u00abm\u008b\u0018\u008a\u0018!u\u0000\u00d2\u00b1[\u0006\u0093";
                        var16_15 = "\u0083\u000b\u00c5d\u0019\u0098\u00c6\u00f8\u00f4\u00e0\u00c0\u00c7?W\u001c>\u00ae\u00d5\u008agC\u009c\u00e5\u00fc4g4T\u00fe\u0012\u00d845\u0015\u00fe\u00a9\u00f5v\u00eb\u00ff\u00cc\u0092\u00ebGA\u00fa\u0005\u00b9Ff\"\u00d8e\u0002\u00bd\u0081\u001a4\u00d6O\u00b4\u00b4\u00e3)9\u00af\u0097\u00cd\u00afv\u00975\u00deV\u0098\u00a5\u00bb5\u009b\u007fg3\u00abm\u008b\u0018\u008a\u0018!u\u0000\u00d2\u00b1[\u0006\u0093".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block28;
                            break;
                        }
lbl78:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u00f4w=\u0096\u00d2\u00952\u0083f\u00c2N\u00bd_\u0014\u00c3t";
                            var16_15 = "\u00f4w=\u0096\u00d2\u00952\u0083f\u00c2N\u00bd_\u0014\u00c3t".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block28;
                                break;
                            }
                            break;
                        }
lbl91:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block29;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[WatermarkWidget] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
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
                ModuleElement.f = var17_12;
                ModuleElement.h = new Integer[14];
                ModuleElement.l = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[4];
                var3_23 = 0;
                var4_24 = "\u00f5\u009eF\u00efm\u001b(\u00ac\u00e7\u00b2q\u00fd?\u00d7\u0085\u001b";
                var5_25 = "\u00f5\u009eF\u00efm\u001b(\u00ac\u00e7\u00b2q\u00fd?\u00d7\u0085\u001b".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v18 = var6_22;
                    v19 = var3_23++;
                    v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v21 = -1;
                    break block30;
                    break;
                }
lbl131:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "JB2\u00ab\u008a^\u00195\u00d4N'\u00a5\u00ca\u00d6\u00ad\u00b4";
                    var5_25 = "JB2\u00ab\u008a^\u00195\u00d4N'\u00a5\u00ca\u00d6\u00ad\u00b4".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v18 = var6_22;
                        v19 = var3_23++;
                        v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v21 = 0;
                        break block30;
                        break;
                    }
                    break;
                }
lbl144:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    break block31;
                    break;
                }
            }
            var8_28 = v20;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v22 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v21) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl157:
                // 1 sources

                ** continue;
            }
        }
        ModuleElement.j = var6_22;
        ModuleElement.k = new Long[4];
    }

    private static NoSuchElementException a(NoSuchElementException noSuchElementException) {
        return noSuchElementException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x676D;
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
                throw new RuntimeException("su/catlean/ModuleElement", exception);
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
            ModuleElement.d[n11] = ModuleElement.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ModuleElement.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ModuleElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4BD9;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/ModuleElement", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ModuleElement.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ModuleElement.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ModuleElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6220;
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
                throw new RuntimeException("su/catlean/ModuleElement", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            ModuleElement.k[n11] = l13;
        }
        return k[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = ModuleElement.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ModuleElement" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleElement.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleElement.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(ModuleElement.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

