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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.PanelScreen;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.WidgetEditorScreen;
import su.catlean.ItemUtil;
import su.catlean.ClickGuiScreen;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil98;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;

public final class ReFiller
extends ModuleBase {
    @NotNull
    public static final ReFiller g;
    @NotNull
    private static final n v;
    private static int K;
    private static int O;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] i;
    private static final Map k;

    private ReFiller(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x44AB901738FCL;
        super(l11, (String)((Object)ReFiller.b("y", (int)8586, (long)(0x650BFD38C69DD84FL ^ l10))), CategoryRegistry.b(), null, 4, null);
    }

    public final int Y() {
        return K;
    }

    public final void d(int n10) {
        K = n10;
    }

    public final int i() {
        return O;
    }

    public final void t(int n10) {
        O = n10;
    }

    @Flow
    private final void V(PlayerUpdateEvent playerUpdateEvent) {
        int n10;
        CallSite callSite;
        int n11;
        int n12;
        int n13;
        long l10;
        block47: {
            int n14;
            block48: {
                block44: {
                    long l11;
                    block43: {
                        int n15;
                        block45: {
                            block46: {
                                int n16;
                                int n17;
                                int n18;
                                long l12;
                                int n19;
                                long l13;
                                block41: {
                                    block40: {
                                        block39: {
                                            Screen screen;
                                            int n20;
                                            int n21;
                                            int n22;
                                            block38: {
                                                long l14 = l10 = b ^ 0xA1C802CC24DL;
                                                l13 = l14 ^ 0x1F3898136C9EL;
                                                long l15 = l14 ^ 0x57E1EFC13881L;
                                                n13 = (int)(l15 >>> 32);
                                                n12 = (int)(l15 << 32 >>> 48);
                                                n11 = (int)(l15 << 48 >>> 48);
                                                long l16 = l14 ^ 0x3DAA12EE1C4DL;
                                                n22 = (int)(l16 >>> 48);
                                                n21 = (int)(l16 << 16 >>> 48);
                                                n20 = (int)(l16 << 32 >>> 32);
                                                long l17 = l14 ^ 0x6D0130C8851CL;
                                                n19 = (int)(l17 >>> 32);
                                                l12 = l17 << 32 >>> 32;
                                                long l18 = l14 ^ 0x5B855859B5C1L;
                                                n18 = (int)(l18 >>> 32);
                                                n17 = (int)(l18 << 32 >>> 48);
                                                n16 = (int)(l18 << 48 >>> 48);
                                                l11 = l14 ^ 0x8EC804B8930L;
                                                callSite = ReflectionInterop.a("A", (long)7955711194201723640L, (long)l10);
                                                try {
                                                    try {
                                                        screen = Mc.H((short)((short)n22), (short)((short)n21), (int)n20).currentScreen;
                                                        if (callSite != false) break block38;
                                                        if (screen == null) break block39;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                    }
                                                    screen = Mc.H((short)((short)n22), (short)((short)n21), (int)n20).currentScreen;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    n14 = screen instanceof ClickGuiScreen;
                                                                    if (callSite != false) break block40;
                                                                    if (n14 != 0) break block39;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                                }
                                                                n14 = Mc.H((short)((short)n22), (short)((short)n21), (int)n20).currentScreen instanceof PanelScreen;
                                                                if (callSite != false) break block40;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                            }
                                                            if (n14 != 0) break block39;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                        }
                                                        n14 = Mc.H((short)((short)n22), (short)((short)n21), (int)n20).currentScreen instanceof WidgetEditorScreen;
                                                        if (callSite != false) break block40;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                    }
                                                    if (n14 != 0) break block39;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                }
                                                K = 0;
                                                return;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                            }
                                        }
                                        n14 = Intrinsics.areEqual(Mc.f(l13).getMainHandStack().getItem(), Items.TOTEM_OF_UNDYING);
                                    }
                                    try {
                                        block42: {
                                            try {
                                                try {
                                                    if (callSite != false) break block41;
                                                    if (n14 == 0) break block42;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                                }
                                                K = (int)ReFiller.c("f", (int)17694, (long)(0x24755DCE07F3ACF6L ^ l10));
                                                O = Mc.f(l13).getInventory().getSelectedSlot();
                                                if (callSite == false) break block43;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                            }
                                        }
                                        n14 = K;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (callSite != false) break block44;
                                            if (n14 <= 0) break block43;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                        }
                                        n15 = Intrinsics.areEqual(Mc.f(l13).getInventory().getStack(O).getItem(), Items.TOTEM_OF_UNDYING);
                                        if (callSite != false) break block45;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                    }
                                    if (n15 != 0) break block46;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                }
                                Item[] itemArray = new Item[1];
                                Intrinsics.checkNotNullExpressionValue(Items.TOTEM_OF_UNDYING, (String)((Object)ReFiller.b("y", (int)32211, (long)(0x597BF3DE738BC903L ^ l10))));
                                SearchInvResult s12 = ItemUtil.I.Q(n18, (short)n17, itemArray, n16);
                                try {
                                    try {
                                        n15 = s12.y() ? 1 : 0;
                                        if (callSite != false) break block45;
                                        if (n15 == 0) break block46;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                    }
                                    EntityUtil17.K(s12.I(), O, SlotActionType.SWAP, true, n19, l12);
                                    K = 0;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                                }
                            }
                            n15 = K;
                        }
                        n10 = n15;
                        K = n10 + -1;
                    }
                    n14 = v.s(l11, (int)ReFiller.c("f", (int)23010, (long)(0x37772E3BF3DF3002L ^ l10))) ? 1 : 0;
                }
                try {
                    if (callSite != false) break block47;
                    if (n14 != 0) break block48;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
                }
                return;
            }
            n14 = n10 = 0;
        }
        while (n10 < ReFiller.c("f", (int)3173, (long)(0x557744142FAAE58BL ^ l10))) {
            try {
                if (this.V(n10, n13, (char)n12, n11)) {
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7953883152600018791L, (long)l10);
            }
            ++n10;
            if (callSite == false) continue;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean V(int var1Fixall, int var2_2, char var3_3, int var4_4) {
        block68: {
            block63: {
                block65: {
                    block64: {
                        block61: {
                            block62: {
                                block59: {
                                    block60: {
                                        block57: {
                                            block58: {
                                                EnumHolder135 = var5_5 = ((long)var2_2 << 32 | (long)var3_3 << 48 >>> 32 | (long)var4_4 << 48 >>> 48) ^ ReFiller.b;
                                                Proxy = EnumHolder135 ^ 19827948484033L;
                                                var7_6 = (int)(Proxy >>> 32);
                                                var8_7 = (int)(Proxy << 32 >>> 48);
                                                var9_8 = (int)(Proxy << 48 >>> 48);
                                                var10_9 = EnumHolder135 ^ 48539932293318L;
                                                ShaderManager = EnumHolder135 ^ 103475387044164L;
                                                var12_10 = (int)(ShaderManager >>> 32);
                                                var13_11 = ShaderManager << 32 >>> 32;
                                                Internal36 = EnumHolder135 ^ 12434596606708L;
                                                var15_12 = (int)(Internal36 >>> 32);
                                                var16_13 = Internal36 << 32 >>> 32;
                                                var18_14 = EnumHolder135 ^ 15987145643712L;
                                                ReflectionUtil156 = ReflectionInterop.a("A", (long)-418713599544490336L, (long)var5_5);
                                                EnumHolder136 = Mc.f(var10_9).getInventory().getStack(var1Fixall);
                                                Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)ReFiller.b("y", (int)3344, (long)(1829619884644740506L ^ var5_5)));
                                                var25_15 = EnumHolder136;
                                                var24_16 = ReflectionUtil156;
                                                try {
                                                    try {
                                                        try {
                                                            EnumHolder137 = var25_15.isEmpty();
                                                            if (var24_16 != false) break block57;
                                                            if (EnumHolder137) break block58;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-416040317976265921L, (long)var5_5);
                                                        }
                                                        RenderUtil08 /* !! */  = var25_15.isStackable();
                                                        ItemUtil10 = var24_16;
                                                        if (var3_3 > '\u0000') {
                                                            if (ItemUtil10 != false) break block59;
                                                        }
                                                        ** GOTO lbl56
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw ReflectionInterop.a("A", (Object)v10, (long)-416040317976265921L, (long)var5_5);
                                                    }
                                                    if (RenderUtil08 /* !! */  != 0) break block60;
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw ReflectionInterop.a("A", (Object)v11, (long)-416040317976265921L, (long)var5_5);
                                                }
                                            }
                                            EnumHolder137 = false;
                                        }
                                        return EnumHolder137;
                                    }
                                    RenderUtil08 /* !! */  = var25_15.getMaxCount();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                ItemUtil10 = ReFiller.c("f", (int)31329, (long)(9135008764977711067L ^ var5_5));
lbl56:
                                                // WatermarkWidget sources

                                                if (var24_16 != false) break block61;
                                                if (RenderUtil08 /* !! */  != ItemUtil10) break block62;
                                            }
                                            catch (NumberFormatException v12) {
                                                throw ReflectionInterop.a("A", (Object)v12, (long)-416040317976265921L, (long)var5_5);
                                            }
                                            RenderUtil08 /* !! */  = var25_15.getCount();
                                            ItemUtil10 = ReFiller.c("f", (int)25771, (long)(5278897955895875864L ^ var5_5));
                                            if (var4_4 < 0 || var24_16 != false) break block61;
                                        }
                                        catch (NumberFormatException v13) {
                                            throw ReflectionInterop.a("A", (Object)v13, (long)-416040317976265921L, (long)var5_5);
                                        }
                                        if (var3_3 >= '\u0000') {
                                            if (RenderUtil08 /* !! */  <= ItemUtil10) break block62;
                                        }
                                        ** GOTO lbl80
                                    }
                                    catch (NumberFormatException v14) {
                                        throw ReflectionInterop.a("A", (Object)v14, (long)-416040317976265921L, (long)var5_5);
                                    }
                                    return false;
                                }
                                catch (NumberFormatException v15) {
                                    throw ReflectionInterop.a("A", (Object)v15, (long)-416040317976265921L, (long)var5_5);
                                }
                            }
                            try {
                                RenderUtil08 /* !! */  = var25_15.getMaxCount();
                                ItemUtil10 = var24_16;
lbl80:
                                // WatermarkWidget sources

                                if (var2_2 < 0) break block61;
                                if (ItemUtil10 != false) break block63;
                                ItemUtil10 = ReFiller.c("f", (int)14755, (long)(7232371904242172948L ^ var5_5));
                            }
                            catch (NumberFormatException v16) {
                                throw ReflectionInterop.a("A", (Object)v16, (long)-416040317976265921L, (long)var5_5);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (var2_2 > 0) {
                                        if (RenderUtil08 /* !! */  != ItemUtil10) break block64;
                                        RenderUtil08 /* !! */  = var25_15.getCount();
                                        ItemUtil10 = var24_16;
                                    }
                                    if (ItemUtil10 != false) break block63;
                                }
                                catch (NumberFormatException v17) {
                                    throw ReflectionInterop.a("A", (Object)v17, (long)-416040317976265921L, (long)var5_5);
                                }
                                if (var2_2 < 0) break block65;
                                if (RenderUtil08 /* !! */  <= ReFiller.c("f", (int)28247, (long)(1552759921108915171L ^ var5_5))) break block64;
                            }
                            catch (NumberFormatException v18) {
                                throw ReflectionInterop.a("A", (Object)v18, (long)-416040317976265921L, (long)var5_5);
                            }
                            return false;
                        }
                        catch (NumberFormatException v19) {
                            throw ReflectionInterop.a("A", (Object)v19, (long)-416040317976265921L, (long)var5_5);
                        }
                    }
                    v20 = 21881;
                }
                RenderUtil08 /* !! */  = var26_17 = (int)ReFiller.c("f", (int)v20, (long)(8426662968126515404L ^ var5_5));
            }
            while (var26_17 < ReFiller.c("f", (int)29175, (long)(2845245945332042821L ^ var5_5))) {
                block66: {
                    block67: {
                        block69: {
                            block82: {
                                block76: {
                                    block77: {
                                        block80: {
                                            block81: {
                                                block83: {
                                                    block79: {
                                                        block78: {
                                                            block74: {
                                                                block72: {
                                                                    block73: {
                                                                        block70: {
                                                                            block71: {
                                                                                Intrinsics.checkNotNullExpressionValue(Mc.f(var10_9).getInventory().getStack(var26_17), (String)ReFiller.b("y", (int)5071, (long)(8798900456378020676L ^ var5_5)));
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v21 = var24_16;
                                                                                                if (var3_3 < '\u0000') break block66;
                                                                                                if (v21 != false) break block67;
                                                                                                v22 = var27_18.isEmpty();
                                                                                                if (var24_16 != false) break block68;
                                                                                            }
                                                                                            catch (NumberFormatException v23) {
                                                                                                throw ReflectionInterop.a("A", (Object)v23, (long)-416040317976265921L, (long)var5_5);
                                                                                            }
                                                                                            if (v22) break block69;
                                                                                        }
                                                                                        catch (NumberFormatException v24) {
                                                                                            throw ReflectionInterop.a("A", (Object)v24, (long)-416040317976265921L, (long)var5_5);
                                                                                        }
                                                                                        v25 = this.q(var7_6, var25_15, var8_7, var27_18, var9_8);
                                                                                        v26 /* !! */  = var24_16;
                                                                                        if (var3_3 > '\u0000') {
                                                                                            if (v26 /* !! */  != false) break block70;
                                                                                        }
                                                                                        ** GOTO lbl148
                                                                                    }
                                                                                    catch (NumberFormatException v27) {
                                                                                        throw ReflectionInterop.a("A", (Object)v27, (long)-416040317976265921L, (long)var5_5);
                                                                                    }
                                                                                    if (v25 != false) break block71;
                                                                                }
                                                                                catch (NumberFormatException v28) {
                                                                                    throw ReflectionInterop.a("A", (Object)v28, (long)-416040317976265921L, (long)var5_5);
                                                                                }
                                                                                if (var2_2 >= 0) break block69;
                                                                            }
                                                                            v25 = var27_18.getCount() + var25_15.getCount();
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v26 /* !! */  = var24_16;
lbl148:
                                                                                // WatermarkWidget sources

                                                                                if (var4_4 >= 0) {
                                                                                    if (v26 /* !! */  != false) break block72;
                                                                                    v26 /* !! */  = (CallSite)var27_18.getMaxCount();
                                                                                }
                                                                                if (v25 <= v26 /* !! */ ) break block73;
                                                                            }
                                                                            catch (NumberFormatException v29) {
                                                                                throw ReflectionInterop.a("A", (Object)v29, (long)-416040317976265921L, (long)var5_5);
                                                                            }
                                                                            v25 = true;
                                                                            break block72;
                                                                        }
                                                                        catch (NumberFormatException v30) {
                                                                            throw ReflectionInterop.a("A", (Object)v30, (long)-416040317976265921L, (long)var5_5);
                                                                        }
                                                                    }
                                                                    v25 = false;
                                                                }
                                                                var28_19 = v25;
                                                                try {
                                                                    block75: {
                                                                        try {
                                                                            try {
                                                                                v31 /* !! */  = var27_18.getMaxCount();
                                                                                v32 /* !! */  = var27_18.getCount();
                                                                                v33 = var24_16;
                                                                                if (var2_2 > 0) {
                                                                                    if (v33 != false) break block74;
                                                                                    if (v31 /* !! */  != v32 /* !! */ ) break block75;
                                                                                }
                                                                                ** GOTO lbl193
                                                                            }
                                                                            catch (NumberFormatException v34) {
                                                                                throw ReflectionInterop.a("A", (Object)v34, (long)-416040317976265921L, (long)var5_5);
                                                                            }
                                                                            EntityUtil17.K(var26_17, var1Fixall, SlotActionType.SWAP, true, var12_10, var13_11);
                                                                            if (var4_4 <= 0) break block76;
                                                                            if (var24_16 == false) break block77;
                                                                        }
                                                                        catch (NumberFormatException v35) {
                                                                            throw ReflectionInterop.a("A", (Object)v35, (long)-416040317976265921L, (long)var5_5);
                                                                        }
                                                                    }
                                                                    EntityUtil17.G(var26_17, 0, var15_12, null, false, (int)ReFiller.c("f", (int)13494, (long)(4691486690507901197L ^ var5_5)), var16_13, null);
                                                                    v31 /* !! */  = var1Fixall;
                                                                    v32 /* !! */  = (int)ReFiller.c("f", (int)21881, (long)(8426662968126515404L ^ var5_5));
                                                                }
                                                                catch (NumberFormatException v36) {
                                                                    throw ReflectionInterop.a("A", (Object)v36, (long)-416040317976265921L, (long)var5_5);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    v33 = var24_16;
lbl193:
                                                                    // WatermarkWidget sources

                                                                    if (v33 != false) break block78;
                                                                    if (v31 /* !! */  >= v32 /* !! */ ) break block79;
                                                                }
                                                                catch (NumberFormatException v37) {
                                                                    throw ReflectionInterop.a("A", (Object)v37, (long)-416040317976265921L, (long)var5_5);
                                                                }
                                                                v31 /* !! */  = (int)ReFiller.c("f", (int)6207, (long)(4759104431183979907L ^ var5_5));
                                                                v32 /* !! */  = var1Fixall;
                                                            }
                                                            catch (NumberFormatException v38) {
                                                                throw ReflectionInterop.a("A", (Object)v38, (long)-416040317976265921L, (long)var5_5);
                                                            }
                                                        }
                                                        v39 = v31 /* !! */  + v32 /* !! */ ;
                                                        break block83;
                                                    }
                                                    v39 = var1Fixall;
                                                }
                                                try {
                                                    v40 = 0;
                                                    v41 = null;
                                                    v42 = var28_19;
                                                    if (var24_16 != false) break block80;
                                                    if (v42) break block81;
                                                }
                                                catch (NumberFormatException v43) {
                                                    throw ReflectionInterop.a("A", (Object)v43, (long)-416040317976265921L, (long)var5_5);
                                                }
                                                v42 = true;
                                                break block80;
                                            }
                                            v42 = false;
                                        }
                                        var20_20 = null;
                                        var21_21 = ReFiller.c("f", (int)8256, (long)(5070595192685223417L ^ var5_5));
                                        var22_22 = v42;
                                        var23_23 = v41;
                                        try {
                                            try {
                                                EntityUtil17.G(v39, v40, var15_12, var23_23, var22_22, (int)var21_21, var16_13, var20_20);
                                                v44 = var28_19;
                                                if (var24_16 != false) break block82;
                                                if (!v44) break block77;
                                            }
                                            catch (NumberFormatException v45) {
                                                throw ReflectionInterop.a("A", (Object)v45, (long)-416040317976265921L, (long)var5_5);
                                            }
                                            EntityUtil17.G(var26_17, 0, var15_12, null, true, (int)ReFiller.c("f", (int)7703, (long)(4331551350075614118L ^ var5_5)), var16_13, null);
                                        }
                                        catch (NumberFormatException v46) {
                                            throw ReflectionInterop.a("A", (Object)v46, (long)-416040317976265921L, (long)var5_5);
                                        }
                                    }
                                    ReFiller.v.S(var18_14);
                                }
                                v44 = true;
                            }
                            return v44;
                        }
                        ++var26_17;
                    }
                    v21 = var24_16;
                }
                if (v21 == false) continue;
            }
            v22 = false;
        }
        return v22;
    }

    private final boolean q(int n10, ItemStack itemStack, int n11, ItemStack itemStack2, int n12) {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
                    callSite = ReflectionInterop.a("A", (long)2517247451728782126L, (long)l10);
                    try {
                        try {
                            bl2 = Intrinsics.areEqual(itemStack.getItem(), itemStack2.getItem());
                            if (callSite == false) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2531475424947626535L, (long)l10);
                        }
                        bl2 = Intrinsics.areEqual(itemStack.getName(), itemStack2.getName());
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2531475424947626535L, (long)l10);
                    }
                }
                try {
                    if (callSite == false) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2531475424947626535L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReFiller.b = KeyCombiner.a(6240126292990674952L, 8985696861610363760L, MethodHandles.lookup().lookupClass()).a(102538960173034L);
                        EnumHolder135 = var20 = ReFiller.b ^ 28018074110818L;
                        Proxy = EnumHolder135 ^ 51804197328607L;
                        var22Fixall = (int)(Proxy >>> 48);
                        var23_2 = (int)(Proxy << 16 >>> 32);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 12160382200034L;
                        ReFiller.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[4];
                        var16_8 = 0;
                        var15_9 = "\u0087\u00ca\u00017O\u0010L/+\u00baK\u00fe\u00e2\u00b9\u00e9\u00b7\u0080u\u00a1\u00a6\u00d3yI\u0018{\u00fb\\\u00fb\u008a\u00dc\u00d2\u00b3\u00ca\u00c2\u00b0\u00ca)AQ\u00d7\u0018\u00c1\u0094\u00d5\u0098\u007fB\u0090\u00e4\u0001\u00d5\u00c5rf\u00c1\u00c4N\u00f6\u00b7\u00a5Q\r\u00b2SL";
                        var17_10 = "\u0087\u00ca\u00017O\u0010L/+\u00baK\u00fe\u00e2\u00b9\u00e9\u00b7\u0080u\u00a1\u00a6\u00d3yI\u0018{\u00fb\\\u00fb\u008a\u00dc\u00d2\u00b3\u00ca\u00c2\u00b0\u00ca)AQ\u00d7\u0018\u00c1\u0094\u00d5\u0098\u007fB\u0090\u00e4\u0001\u00d5\u00c5rf\u00c1\u00c4N\u00f6\u00b7\u00a5Q\r\u00b2SL".length();
                        var14_11 = 40;
                        var13_12 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_12;
                            EnumHolder137 = var15_9.substring(EnumHolder136, EnumHolder136 + var14_11);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = ReFiller.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00dc\u00a0\u00a5\u00e21\u00f0E\u00f6\u007f\u00eaw\u0083\u00c3g\u00c8@R\u0000\u008axKf\u009ep i\u00be\u009a\u00fe#\u009d\u0099\u00036b\u000b\u00d1|\u000e\u00aa\u00ab{VB\u001c\u00f4\u00e1\u000b\u00b7k\u00f6\u00a4<#4*WatermarkWidget";
                            var17_10 = "\u00dc\u00a0\u00a5\u00e21\u00f0E\u00f6\u007f\u00eaw\u0083\u00c3g\u00c8@R\u0000\u008axKf\u009ep i\u00be\u009a\u00fe#\u009d\u0099\u00036b\u000b\u00d1|\u000e\u00aa\u00ab{VB\u001c\u00f4\u00e1\u000b\u00b7k\u00f6\u00a4<#4*WatermarkWidget".length();
                            var14_11 = 24;
                            var13_12 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_12;
                                EnumHolder137 = var15_9.substring(RenderUtil08, RenderUtil08 + var14_11);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = ReFiller.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                ReFiller.c = var18_7;
                ReFiller.d = new String[4];
                ReFiller.k = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v11 = v11;
                    v11[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[13];
                var3_17 = 0;
                var4_18 = "\u00bas\u00a0\u00fa\u0017\u00c9Um\u009b\u0082\u00ad\u00beP\u000f!\u00beAy,5\t\u0095-\u00e3\u00acg\\\u001e1-\u0003\u001d\u0097<\u009ft\u009aM\u0099[\u00d5\u009d\u00cc8\u00c777\u00d7\u00ef+\u00a6J?M\u0081\u00bd \u00ec\u00f7\u00f7l!\u00b5\u0012\u00fa\u00f2:\u00f5\u00ee\u000b\u00eb\u0091<\u0018y\u00b1\u00dc\u00b4\u0087\u00fd\u001c\u00af\u0086MW!\u00d69";
                var5_19 = "\u00bas\u00a0\u00fa\u0017\u00c9Um\u009b\u0082\u00ad\u00beP\u000f!\u00beAy,5\t\u0095-\u00e3\u00acg\\\u001e1-\u0003\u001d\u0097<\u009ft\u009aM\u0099[\u00d5\u009d\u00cc8\u00c777\u00d7\u00ef+\u00a6J?M\u0081\u00bd \u00ec\u00f7\u00f7l!\u00b5\u0012\u00fa\u00f2:\u00f5\u00ee\u000b\u00eb\u0091<\u0018y\u00b1\u00dc\u00b4\u0087\u00fd\u001c\u00af\u0086MW!\u00d69".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v12 = var6_16;
                    v13 = var3_17++;
                    v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "@\u00ceTeE:\u008e\u0011\u008c\u00e9\u00b3\u00a4\u00beL\u00e9\u00dd";
                    var5_19 = "@\u00ceTeE:\u008e\u0011\u008c\u00e9\u00b3\u00a4\u00beL\u00e9\u00dd".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v12 = var6_16;
                        v13 = var3_17++;
                        v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v14;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v16 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        ReFiller.f = var6_16;
        ReFiller.i = new Integer[13];
        ReFiller.g = new ReFiller(var25_4);
        ReFiller.v = new ReflectionUtil98((char)var22Fixall, var23_2, (char)var24_3);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5A44;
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
                throw new RuntimeException("su/catlean/ReFiller", exception);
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
            ReFiller.d[n11] = ReFiller.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReFiller.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x77C;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReFiller", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReFiller.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReFiller.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReFiller.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReFiller.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

