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

import ReflectionUtil82.unimi.dsi.fastutil.ints.IntArrayList;
import ReflectionUtil82.unimi.dsi.fastutil.ints.IntList;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import org.joml.Vector4d;
import su.catlean.LambdaFn01;
import su.catlean.ReflectionUtil02;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.SlotRenderEvent;
import su.catlean.ReflectionUtil23;
import su.catlean.ReflectionUtil48;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.ClientboundRemoveEntitiesPacketAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;
import su.catlean.BooleanSetting;

public final class ServerHelper
extends ModuleBase {
    @NotNull
    public static final ServerHelper Q;
    static final KProperty[] l;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting U;
    private static final boolean V;
    @NotNull
    private static final List n;
    @NotNull
    private static final List J;
    @NotNull
    private static final IntArrayList R;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long k;

    private ServerHelper(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3DD5656749DEL;
        long cfr_ignored_0 = 0x4F601AC6BEA458CFL ^ l10;
        super(l11, "server-helper", CategoryRegistry.m(), null, 4, null);
    }

    private final boolean V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3FBB89079A1AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, l[0], (short)n11, n12);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xBD26BE558E6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, l[1], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void i(ReceivePacket var1Fixall) {
        block61: {
            block66: {
                block64: {
                    block63: {
                        block62: {
                            block60: {
                                block50: {
                                    block51: {
                                        EnumHolder135 = var2_2 = ServerHelper.b ^ 114088196511844L;
                                        Proxy = EnumHolder135 ^ 26820666671764L;
                                        var4_3 = (int)(Proxy >>> 48);
                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                        var7_6 = EnumHolder135 ^ 104322553524831L;
                                        var9_7 = EnumHolder135 ^ 88229818273786L;
                                        var11_8 = ReflectionInterop.a("A", (long)326380457977942462L, (long)var2_2);
                                        try {
                                            try {
                                                try {
                                                    ShaderManager = ServerHelper.V;
                                                    if (var11_8 != null) break block50;
                                                    if (!ShaderManager) break block51;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new Exception();
                                                }
                                                ShaderManager = var1Fixall.getPacket() instanceof EntitiesDestroyS2CPacket;
                                                if (var11_8 != null) break block50;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new Exception();
                                            }
                                            if (!ShaderManager) break block51;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new Exception();
                                        }
                                        EnumHolder137 = var1Fixall.getPacket();
                                        6145308796163068606L ^ var2_2;
                                        Intrinsics.checkNotNull(EnumHolder137, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientboundRemoveEntitiesPacketAccessor");
                                        var12_9 = (ClientboundRemoveEntitiesPacketAccessor)EnumHolder137;
                                        var13_10 = new IntArrayList();
                                        ReflectionUtil157 = var12_9.getIds();
                                        429284313903501557L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "getIds(...)");
                                        var14_11 = (Iterable)ReflectionUtil157;
                                        var15_12 = false;
                                        for (T var17_14 : var14_11) {
                                            block59: {
                                                block58: {
                                                    block54: {
                                                        block52: {
                                                            block53: {
                                                                var18_15 = (Integer)var17_14;
                                                                var19_16 = false;
                                                                RenderUtil08 = Mc.i((char)var4_3, var5_4, (short)var6_5).getPlayers();
                                                                3258240395092312765L ^ var2_2;
                                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, "players(...)");
                                                                var20_17 = RenderUtil08;
                                                                var21_18 = false;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    ItemUtil10 = var20_17;
                                                                                    if (var11_8 != null) break block52;
                                                                                    ShaderManager = ItemUtil10 instanceof Collection;
                                                                                    if (var11_8 != null) break block50;
                                                                                }
                                                                                catch (NumberFormatException v10) {
                                                                                    throw new Exception();
                                                                                }
                                                                                if (!ShaderManager) break block53;
                                                                            }
                                                                            catch (NumberFormatException v11) {
                                                                                throw new Exception();
                                                                            }
                                                                            ItemUtil10 = (Collection)var20_17;
                                                                            if (var11_8 != null) break block52;
                                                                        }
                                                                        catch (NumberFormatException v12) {
                                                                            throw new Exception();
                                                                        }
                                                                        if (!ItemUtil10.isEmpty()) break block53;
                                                                    }
                                                                    catch (NumberFormatException v13) {
                                                                        throw new Exception();
                                                                    }
                                                                    v14 = true;
                                                                    break block54;
                                                                }
                                                                catch (NumberFormatException v15) {
                                                                    throw new Exception();
                                                                }
                                                            }
                                                            ItemUtil10 = var20_17;
                                                        }
                                                        block45: for (T var23_20 : ItemUtil10) {
                                                            var24_21 = (AbstractClientPlayerEntity)var23_20;
                                                            var25_22 = false;
                                                            v16 = var24_21.getId();
                                                            do {
                                                                block57: {
                                                                    block56: {
                                                                        if (var11_8 == null) {
                                                                            try {
                                                                                if (var18_15 == null) {
                                                                                }
                                                                            }
                                                                            catch (NumberFormatException v17) {
                                                                                throw new Exception();
                                                                            }
                                                                            try {
                                                                                if (v16 != v18) break block56;
                                                                                v19 = true;
                                                                                break block57;
                                                                            }
                                                                            catch (NumberFormatException v20) {
                                                                                throw new Exception();
                                                                            }
                                                                        }
                                                                    }
                                                                    v19 = false;
                                                                }
                                                                if (!v19) continue block45;
                                                                v16 = 0;
                                                            } while (var11_8 != null);
                                                            break block54;
                                                        }
                                                        v14 = true;
                                                    }
                                                    try {
                                                        if (!v14) break block58;
                                                        Intrinsics.checkNotNull(var18_15);
                                                        v21 = var13_10.add(var18_15.intValue());
                                                        break block59;
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new Exception();
                                                    }
                                                }
                                                Intrinsics.checkNotNull(var18_15);
                                                v21 = ServerHelper.R.add(var18_15.intValue());
                                            }
                                            if (var11_8 == null) continue;
                                            break;
                                        }
                                        ((ClientboundRemoveEntitiesPacketAccessor)var1Fixall.getPacket()).setIds((IntList)var13_10);
                                    }
                                    ShaderManager = this.h(var7_6);
                                }
                                try {
                                    try {
                                        if (var11_8 != null) break block60;
                                        if (!ShaderManager) break block61;
                                    }
                                    catch (NumberFormatException v23) {
                                        throw new Exception();
                                    }
                                    ShaderManager = var1Fixall.getPacket() instanceof PlaySoundS2CPacket;
                                }
                                catch (NumberFormatException v24) {
                                    throw new Exception();
                                }
                            }
                            try {
                                try {
                                    if (var11_8 != null) break block62;
                                    if (!ShaderManager) break block61;
                                }
                                catch (NumberFormatException v25) {
                                    throw new Exception();
                                }
                                ShaderManager = Intrinsics.areEqual(((PlaySoundS2CPacket)var1Fixall.getPacket()).getSound().value(), SoundEvents.BLOCK_PISTON_CONTRACT);
                            }
                            catch (NumberFormatException v26) {
                                throw new Exception();
                            }
                        }
                        try {
                            try {
                                if (var11_8 != null) break block63;
                                if (!ShaderManager) {
                                }
                                ** GOTO lbl215
                            }
                            catch (NumberFormatException v27) {
                                throw new Exception();
                            }
                            ShaderManager = Intrinsics.areEqual(((PlaySoundS2CPacket)var1Fixall.getPacket()).getSound().value(), SoundEvents.BLOCK_PISTON_EXTEND);
                        }
                        catch (NumberFormatException v28) {
                            throw new Exception();
                        }
                    }
                    try {
                        try {
                            block65: {
                                try {
                                    try {
                                        if (var11_8 != null) break block64;
                                        if (!ShaderManager) break block65;
                                    }
                                    catch (NumberFormatException v29) {
                                        throw new Exception();
                                    }
lbl215:
                                    // WatermarkWidget sources

                                    7938217593209499923L ^ var2_2;
                                    LambdaFn01.K(LambdaFn01.V, 0, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, z(su.catlean.api.event.events.network.ReceivePacket ), ()V)((ReceivePacket)var1Fixall), 7, var9_7, null);
                                    if (var11_8 == null) break block61;
                                }
                                catch (NumberFormatException v30) {
                                    throw new Exception();
                                }
                            }
                            v31 = (PlaySoundS2CPacket)var1Fixall.getPacket();
                            if (var11_8 != null) break block66;
                        }
                        catch (NumberFormatException v32) {
                            throw new Exception();
                        }
                        ShaderManager = Intrinsics.areEqual(v31.getSound().value(), SoundEvents.BLOCK_ANVIL_PLACE);
                    }
                    catch (NumberFormatException v33) {
                        throw new Exception();
                    }
                }
                try {
                    if (!ShaderManager) break block61;
                    v31 = (PlaySoundS2CPacket)var1Fixall.getPacket();
                }
                catch (NumberFormatException v34) {
                    throw new Exception();
                }
            }
            v35 = BlockPos.ofFloored((double)v31.getX(), (double)((PlaySoundS2CPacket)var1Fixall.getPacket()).getY(), (double)((PlaySoundS2CPacket)var1Fixall.getPacket()).getZ());
            5504996340125283223L ^ var2_2;
            Intrinsics.checkNotNullExpressionValue(v35, "containing(...)");
            var12_9 = v35;
            512532446430791484L ^ var2_2;
            LambdaFn01.K(LambdaFn01.V, 5, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, x(net.minecraft.util.math.BlockPos ), ()V)((BlockPos)var12_9), 6, var9_7, null);
        }
    }

    @Flow
    private final void D(Render2DEvent render2DEvent) {
        block10: {
            CallSite callSite;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            long l12;
            int n13;
            int n14;
            int n15;
            int n16;
            int n17;
            int n18;
            long l13;
            block9: {
                long l14 = l13 = b ^ 0x3F433D72B11EL;
                long l15 = l14 ^ 0x6505F09F12D9L;
                n18 = (int)(l15 >>> 32);
                n17 = (int)(l15 << 32 >>> 48);
                n16 = (int)(l15 << 48 >>> 48);
                long l16 = l14 ^ 0x2513A649E324L;
                n15 = (int)(l16 >>> 32);
                n14 = (int)(l16 << 32 >>> 48);
                n13 = (int)(l16 << 48 >>> 48);
                l12 = l14 ^ 0x3A242C896096L;
                l11 = l14 ^ 0x6B49D9B1416EL;
                long l17 = l14 ^ 0x6617BA11B25L;
                l10 = l14 ^ 0x6B6575592987L;
                long l18 = l14 ^ 0x1973F3F1E4C7L;
                n12 = (int)(l18 >>> 48);
                n11 = (int)(l18 << 16 >>> 32);
                n10 = (int)(l18 << 48 >>> 48);
                callSite = ReflectionInterop.a("A", (long)-5909336461459048252L, (long)l13);
                try {
                    boolean bl2;
                    try {
                        bl2 = this.h(l17);
                        if (callSite != null) break block9;
                        if (!bl2) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    bl2 = n.removeIf(arg_0 -> ServerHelper.Y(ServerHelper::h, arg_0));
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            Iterable iterable = n;
            boolean bl3 = false;
            for (Object t10 : iterable) {
                block11: {
                    ReflectionUtil23 bz2 = (ReflectionUtil23)t10;
                    boolean bl4 = false;
                    Vector4d vector4d = RenderUtil.E.j(n18, (short)n17, (short)n16, bz2.v());
                    int n19 = (int)((double)(bz2.w() - Mc.Z()) / (double)50.0f);
                    long cfr_ignored_0 = 0x62F7A8B1785154F9L ^ l13;
                    int n20 = n19 / 1200;
                    long cfr_ignoredFixall = 0x5F628F590044C4C7L ^ l13;
                    String string = "%02d";
                    Object[] objectArray = new Object[1];
                    long cfr_ignored_2 = 0x44139BC788F57A56L ^ l13;
                    long cfr_ignored_3 = 0x3FC074406510A3FCL ^ l13;
                    objectArray[0] = n19 % 1200 / 20;
                    String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
                    long cfr_ignored_4 = 0x65BBCF66AEE3E863L ^ l13;
                    Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
                    String string3 = n20 + ":" + string2;
                    float f10 = ReflectionUtil61.D(l10).e(l11, string3) + 22.0f;
                    try {
                        try {
                            if (callSite != null) break;
                            if (callSite != null) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        if (vector4d == null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    float f11 = (float)(vector4d.x + (double)((float)(vector4d.z - vector4d.x) / WatermarkWidget.0f) - (double)(f10 / (float)WatermarkWidget));
                    float f12 = (float)vector4d.y;
                    Matrix3x2fStack matrix3x2fStack = render2DEvent.getContext().getMatrices();
                    long cfr_ignored_5 = 0x9FCD964ADF7047DL ^ l13;
                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                    long cfr_ignored_6 = 0x56AC51CBC7C76238L ^ l13;
                    ReflectionUtil02.M(matrix3x2fStack, f11, f12, f10, 16.0f, 3.0f, n15, 1.5f, 0.0f, (char)n14, 1.0f, ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)n13, 0.0f, 14336, null);
                    render2DEvent.getContext().getMatrices().pushMatrix();
                    render2DEvent.getContext().getMatrices().translate(f11 + WatermarkWidget.0f, f12 + WatermarkWidget.0f);
                    render2DEvent.getContext().getMatrices().scale(0.7f);
                    render2DEvent.getContext().drawItem(bz2.i().getDefaultStack(), 0, 0);
                    render2DEvent.getContext().getMatrices().popMatrix();
                    Matrix3x2fStack matrix3x2fStack2 = render2DEvent.getContext().getMatrices();
                    long cfr_ignored_7 = 0x3EE2EDE40C5B386FL ^ l13;
                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, "pose(...)");
                    long cfr_ignored_8 = 0x7171C44BBA2F78F0L ^ l13;
                    Color[] colorArray = new Color[1];
                    long cfr_ignored_9 = 0x249910DD4CA388ADL ^ l13;
                    colorArray[0] = new Color(0x44FFFFFF, true);
                    RenderUtil.E.r(matrix3x2fStack2, (short)n12, f11 + (float)14, f12 + 4.0f, n11, 0.5f, n10, 9.0f, colorArray);
                    ReflectionUtil61.D(l10).o(l12, render2DEvent.getContext(), string3, f11 + 18.0f, f12 + 3.0f, ColorPalette.I.M());
                }
                if (callSite == null) continue;
                break;
            }
        }
    }

    @Flow
    private final void W(PlayerUpdateEvent playerUpdateEvent) {
        block44: {
            boolean bl2;
            CallSite callSite;
            block36: {
                block37: {
                    int n10;
                    int n11;
                    ItemStack itemStack;
                    Iterator iterator2;
                    int n12;
                    Map map;
                    GenericContainerScreenHandler genericContainerScreenHandler;
                    long l10;
                    long l11;
                    long l12;
                    block40: {
                        block38: {
                            long l13 = l12 = b ^ 0x312BD170F63BL;
                            l11 = l13 ^ 0x6B11523088DBL;
                            long l14 = l13 ^ 0x2E9795D7E97EL;
                            long l15 = l13 ^ 0xC051F2A99ADL;
                            int n13 = (int)(l15 >>> 48);
                            int n14 = (int)(l15 << 16 >>> 48);
                            int n15 = (int)(l15 << 32 >>> 32);
                            long l16 = l13 ^ 0x3C6075419EFCL;
                            l10 = l13 ^ 0x4BAE4FF06581L;
                            callSite = ReflectionInterop.a("A", (long)-1524222574362722335L, (long)l12);
                            try {
                                try {
                                    try {
                                        bl2 = Mc.f((long)l14).currentScreenHandler instanceof GenericContainerScreenHandler;
                                        if (callSite != null) break block36;
                                        if (!bl2) break block37;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    bl2 = this.V(l16);
                                    if (callSite != null) break block36;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                if (!bl2) break block37;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            ScreenHandler screenHandler = Mc.f((long)l14).currentScreenHandler;
                            long cfr_ignored_0 = 0x6E98E1519616B9CBL ^ l12;
                            Intrinsics.checkNotNull(screenHandler, "null cannot be cast AutoArmor non-null type net.minecraft.world.inventory.ChestMenu");
                            genericContainerScreenHandler = (GenericContainerScreenHandler)screenHandler;
                            Screen screen = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).currentScreen;
                            Intrinsics.checkNotNull(screen);
                            String string = screen.getTitle().getString();
                            long cfr_ignoredFixall = 0x23A10985BBAEB754L ^ l12;
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = string;
                            try {
                                block39: {
                                    try {
                                        try {
                                            try {
                                                if (callSite != null) break block38;
                                                long cfr_ignored_2 = 0x302C6873655D4159L ^ l12;
                                                if (StringsKt.contains$default((CharSequence)string2, "\u0410\u0443\u043a\u0446\u0438\u043e\u043d", false, WatermarkWidget, null)) break block39;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            long cfr_ignored_3 = 0x7EC48E1953B87B30L ^ l12;
                                            bl2 = StringsKt.contains$default((CharSequence)string2, "\u041f\u043e\u0438\u0441\u043a", false, WatermarkWidget, null);
                                            if (callSite != null) break block36;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        if (!bl2) break block37;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                }
                                J.clear();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                        }
                        map = new LinkedHashMap();
                        n12 = 0;
                        Iterator iterator3 = genericContainerScreenHandler.getStacks().iterator();
                        long cfr_ignored_4 = 0x198BB860F2AC6C23L ^ l12;
                        Intrinsics.checkNotNullExpressionValue(iterator3, "iterator(...)");
                        iterator2 = iterator3;
                        while (iterator2.hasNext()) {
                            block42: {
                                Object object;
                                block43: {
                                    int n16;
                                    block41: {
                                        itemStack = (ItemStack)iterator2.next();
                                        try {
                                            try {
                                                n11 = n12;
                                                if (callSite != null) break block40;
                                                if (callSite != null) break block41;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            long cfr_ignored_5 = 0x4D1FE20757875DDDL ^ l12;
                                            if (n11 > 44) continue;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        Intrinsics.checkNotNull(itemStack);
                                        n16 = this.p(itemStack, l10);
                                    }
                                    n10 = n16;
                                    try {
                                        object = itemStack;
                                        if (callSite != null) break block42;
                                        if (object.getCount() <= 1) break block43;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    n10 /= itemStack.getCount();
                                }
                                long cfr_ignored_6 = 0x1D30ECE714963DC6L ^ l12;
                                object = map.put(this.z(itemStack), Math.min(((Number)map.getOrDefault(this.z(itemStack), 999999999)).intValue(), n10));
                            }
                            ++n12;
                            if (callSite == null) continue;
                        }
                        n11 = 0;
                    }
                    n12 = n11;
                    Iterator iterator4 = genericContainerScreenHandler.getStacks().iterator();
                    long cfr_ignored_7 = 0xD33E2D9904FEFBBL ^ l12;
                    Intrinsics.checkNotNullExpressionValue(iterator4, "iterator(...)");
                    iterator2 = iterator4;
                    while (iterator2.hasNext()) {
                        block45: {
                            block46: {
                                int n17;
                                int n18;
                                Item item;
                                ReflectionUtil48 f32;
                                ReflectionUtil48 f33;
                                List list;
                                block50: {
                                    block49: {
                                        block48: {
                                            int n19;
                                            int n20;
                                            block47: {
                                                itemStack = (ItemStack)iterator2.next();
                                                try {
                                                    try {
                                                        if (callSite != null) break block44;
                                                        if (callSite != null) break block45;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                    Intrinsics.checkNotNull(itemStack);
                                                    if (map.get(this.z(itemStack)) == null) break block46;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new Exception();
                                                }
                                                n10 = this.p(itemStack, l10);
                                                try {
                                                    try {
                                                        n20 = itemStack.getCount();
                                                        n19 = 1;
                                                        if (callSite != null) break block47;
                                                        if (n20 <= n19) break block48;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                    n20 = n10;
                                                    n19 = itemStack.getCount();
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new Exception();
                                                }
                                            }
                                            n10 = n20 / n19;
                                        }
                                        try {
                                            ReflectionUtil48 f34;
                                            list = J;
                                            f33 = f34;
                                            f32 = f34;
                                            Item item2 = itemStack.getItem();
                                            item = item2;
                                            long cfr_ignored_8 = 0x6D932431E501EB05L ^ l12;
                                            Intrinsics.checkNotNullExpressionValue(item2, "getItem(...)");
                                            n18 = n10;
                                            Integer n21 = (Integer)map.get(this.z(itemStack));
                                            if (n21 == null) break block49;
                                            n17 = n21;
                                            break block50;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                    }
                                    long cfr_ignored_9 = 0x7D52031209417F21L ^ l12;
                                    n17 = 99999999;
                                }
                                f33(item, n18, n17, l11, n12);
                                list.add(f32);
                            }
                            ++n12;
                        }
                        if (callSite == null) continue;
                    }
                }
                bl2 = V;
            }
            try {
                try {
                    if (callSite != null || !bl2) break block44;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
                bl2 = R.removeIf(ServerHelper::r);
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    private final String z(ItemStack itemStack) {
        String string = itemStack.getItem().getTranslationKey();
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Flow
    private final void e(SlotRenderEvent slotRenderEvent) {
        block14: {
            int n10;
            CallSite callSite;
            DrawContext drawContext;
            Slot slot;
            long l10;
            long l11;
            block12: {
                boolean bl2;
                block11: {
                    long l12 = l11 = b ^ 0x1A80E35FC6EBL;
                    long l13 = l12 ^ 0x53CA7F8D9AEL;
                    long l14 = l12 ^ 0x27AE2D05A97DL;
                    int n11 = (int)(l14 >>> 48);
                    int n12 = (int)(l14 << 16 >>> 48);
                    int n13 = (int)(l14 << 32 >>> 32);
                    l10 = l12 ^ 0x79845B814831L;
                    slot = slotRenderEvent.getSlot();
                    drawContext = slotRenderEvent.getContext();
                    callSite = ReflectionInterop.a("A", (long)-2735668425105518799L, (long)l11);
                    if (!(Mc.f((long)l13).currentScreenHandler instanceof GenericContainerScreenHandler)) break block14;
                    Screen screen = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).currentScreen;
                    Intrinsics.checkNotNull(screen);
                    String string = screen.getTitle().getString();
                    long cfr_ignored_0 = 0x7CF492CFEEF81C40L ^ l11;
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = string;
                    n10 = 4;
                    try {
                        try {
                            long cfr_ignoredFixall = 0x2DBDC8C2E8BB0D39L ^ l11;
                            bl2 = StringsKt.contains$default((CharSequence)string2, "\u0410\u0443\u043a\u0446\u0438\u043e\u043d", false, WatermarkWidget, null);
                            if (callSite != null) break block11;
                            if (bl2) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        long cfr_ignored_2 = 0x6C67B6C04BA10DCDL ^ l11;
                        bl2 = StringsKt.contains$default((CharSequence)string2, "\u041f\u043e\u0438\u0441\u043a", false, WatermarkWidget, null);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                if (!bl2) break block14;
            }
            block6: for (ReflectionUtil48 f32 : J) {
                do {
                    int n14;
                    block13: {
                        n14 = f32.m();
                        int n15 = slot.id;
                        if (callSite == null) {
                            if (n14 != n15) continue block6;
                            try {
                                n14 = slot.id;
                                if (callSite != null) break block13;
                                long cfr_ignored_3 = 0x3F16381964C0D859L ^ l11;
                                n15 = 44;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                        }
                        if (n14 > n15) continue block6;
                        n14 = slot.getStack().isEmpty() ? 1 : 0;
                    }
                    if (n14 != 0) continue block6;
                    float f10 = (float)Math.pow(f32.t(), n10) / (float)Math.pow(f32.U(), n10);
                    int n16 = slot.x;
                    int n17 = slot.y;
                    long cfr_ignored_4 = 0x57F6E19C67CB689BL ^ l11;
                    int n18 = slot.x + 16;
                    long cfr_ignored_5 = 0x4D4D548BA7BA3DBFL ^ l11;
                    int n19 = slot.y + 16;
                    Color color = Color.GREEN;
                    long cfr_ignored_6 = 0xBD5DD473B5281B5L ^ l11;
                    Intrinsics.checkNotNullExpressionValue(color, "GREEN");
                    drawContext.fill(n16, n17, n18, n19, RenderUtil.E.e(l10, color, f10).getRGB());
                } while (callSite != null);
                return;
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final int p(ItemStack var1Fixall, long var2_2) {
        block36: {
            block30: {
                block29: {
                    var4_3 = (var2_2 = ServerHelper.b ^ var2_2) ^ 118029312138311L;
                    var6_4 = ReflectionInterop.a("A", (long)-7919867544303106257L, (long)var2_2);
                    if (var6_4 != null) break block29;
                    try {
                        if ((LoreComponent)var1Fixall.getComponents().get(DataComponentTypes.LORE) != null) break block30;
                        break block29;
                        catch (Exception EnumHolder135) {
                            throw new Exception();
                        }
                    }
                    catch (Exception Proxy) {
                        throw new Exception();
                    }
                }
                return (int)ServerHelper.c("e", (int)30657, (long)(2492752170862111980L ^ var2_2));
            }
            var7_5 = ShaderManager;
            try {
                block39: {
                    block32: {
                        block33: {
                            block31: {
                                block37: {
                                    if (var6_4 != null) break block31;
                                    Internal36 /* !! */  = Mc.Y(var4_3).getServerInfo();
                                    if (Internal36 /* !! */  == null) break block31;
                                    break block37;
                                    catch (Exception ReflectionUtil156) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    block38: {
                                        EnumHolder136 = Internal36 /* !! */ .address;
                                        EnumHolder137 /* !! */  = EnumHolder136;
                                        Internal36 /* !! */  = EnumHolder136;
                                        if (var6_4 != null) break block32;
                                        break block38;
                                        catch (Exception ReflectionUtil157) {
                                            throw new Exception();
                                        }
                                    }
                                    if (EnumHolder137 /* !! */  != null) break block33;
                                }
                                catch (Exception RenderUtil08) {
                                    throw new Exception();
                                }
                            }
                            ItemUtil10 = ServerHelper.b("o", (int)21078, (long)(182237625121174838L ^ var2_2));
                        }
                        Internal36 /* !! */  = (CharSequence)ItemUtil10;
                        EnumHolder137 /* !! */  = (CharSequence)ServerHelper.b("o", (int)6294, (long)(5094610221137117172L ^ var2_2));
                    }
                    if (!StringsKt.contains$default((CharSequence)Internal36 /* !! */ , EnumHolder137 /* !! */ , false, WatermarkWidget, null)) break block39;
                    block18: for (E v10 : var7_5.lines()) {
                        Intrinsics.checkNotNullExpressionValue(v10, (String)ServerHelper.b("o", (int)17560, (long)(1493771638382879701L ^ var2_2)));
                        var9_9 = (Text)v10;
                        try {
                            v11 = var9_9;
                            if (var6_4 == null) {
                                v12 = v11.getString();
                                Intrinsics.checkNotNullExpressionValue(v12, (String)ServerHelper.b("o", (int)29473, (long)(9003993826914096222L ^ var2_2)));
                                v13 = StringsKt.contains$default((CharSequence)v12, (CharSequence)ServerHelper.b("o", (int)8735, (long)(486813599024612719L ^ var2_2)), false, WatermarkWidget, null);
                            }
                            ** GOTO lbl75
                        }
                        catch (Exception v14) {
                            throw new Exception();
                        }
                        block19: while (v13) {
                            v11 = var9_9;
lbl75:
                            // WatermarkWidget sources

                            var10_11 = v11.getSiblings().iterator();
                            block20: while (true) {
                                v15 = var10_11.hasNext();
                                block21: while (v15 != 0) {
                                    v16 = var10_11.next();
                                    Intrinsics.checkNotNullExpressionValue(v16, (String)ServerHelper.b("o", (int)17737, (long)(8327911689805128251L ^ var2_2)));
                                    var11_12 = (Text)v16;
                                    Intrinsics.checkNotNullExpressionValue(var11_12.getString(), (String)ServerHelper.b("o", (int)29473, (long)(9003993826914096222L ^ var2_2)));
                                    var13_14 = var12_13;
                                    var14_15 = false;
                                    var15_16 = 0;
                                    v15 = 0;
                                    if (var2_2 < 0L) continue;
                                    v17 = var6_4;
lbl89:
                                    // WatermarkWidget sources

                                    while (v17 == null) lbl-1000:
                                    // WatermarkWidget sources

                                    {
                                        while (var2_2 >= 0L) {
                                            var16_17 = v15;
                                            block24: while (var16_17 < var13_14.length()) {
                                                v18 = var13_14.charAt(var16_17);
                                                do {
                                                    block34: {
                                                        block40: {
                                                            block35: {
                                                                var18_19 = var17_18 = v18;
                                                                var19_20 = false;
                                                                v19 = var6_4;
                                                                if (var2_2 < 0L) break block34;
                                                                if (v19 != null) break block40;
                                                                try {
                                                                    block41: {
                                                                        v18 = (int)Character.isDigit((char)var18_19);
                                                                        if (var6_4 != null) continue block20;
                                                                        break block41;
                                                                        catch (Exception v20) {
                                                                            throw new Exception();
                                                                        }
                                                                    }
                                                                    if (v18 == 0) break block35;
                                                                }
                                                                catch (Exception v21) {
                                                                    throw new Exception();
                                                                }
                                                                ++var15_16;
                                                            }
                                                            ++var16_17;
                                                        }
                                                        v19 = var6_4;
                                                    }
                                                    if (v19 == null) continue block24;
                                                    v18 = var15_16;
                                                } while (var2_2 < 0L);
                                            }
                                            if (v18 <= 1) continue block20;
                                        }
                                        continue block21;
                                    }
                                    continue block19;
                                }
                                continue block18;
                                break;
                            }
                            {
                                v22 = Integer.parseInt(StringsKt.replace$default(StringsKt.replace$default(var12_13, " ", "", false, 4, null), "\u00a4", "", false, 4, null));
                                v17 = var6_4;
                                if (var2_2 < 0L) ** GOTO lbl89
                                if (v17 != null) ** GOTO lbl-1000
                                return v22;
                                break;
                            }
                        }
                    }
                    break block36;
                }
                for (E v23 : var7_5.lines()) {
                    Intrinsics.checkNotNullExpressionValue(v23, (String)ServerHelper.b("o", (int)17737, (long)(8327911689805128251L ^ var2_2)));
                    var9_10 = (Text)v23;
                    v24 = var9_10.getString();
                    Intrinsics.checkNotNullExpressionValue(v24, (String)ServerHelper.b("o", (int)29473, (long)(9003993826914096222L ^ var2_2)));
                    v25 = StringsKt.contains$default((CharSequence)v24, (CharSequence)ServerHelper.b("o", (int)28324, (long)(5045121180081277407L ^ var2_2)), false, WatermarkWidget, null);
                    while (v25 != 0) {
                        v26 = var9_10.getString();
                        Intrinsics.checkNotNullExpressionValue(v26, (String)ServerHelper.b("o", (int)29473, (long)(9003993826914096222L ^ var2_2)));
                        v25 = Integer.parseInt(StringsKt.replace$default(StringsKt.replace$default(v26, (String)ServerHelper.b("o", (int)15504, (long)(1595459075717700568L ^ var2_2)), "", false, 4, null), ",", "", false, 4, null));
                        if (var2_2 < 0L || var6_4 != null) continue;
                        return v25;
                    }
                }
            }
            catch (Exception var8_8) {
                // empty catch block
            }
        }
        return (int)ServerHelper.c("e", (int)5911, (long)(7239469605121559609L ^ var2_2));
    }

    /*
     * Exception decompiling
     */
    private final List b(long var1Fixall, BlockPos var3_2, int var4_3, int var5_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [18[DOLOOP], 20[DOLOOP]], but top level block is 5[TRYBLOCK]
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

    private static final void z(ReceivePacket receivePacket) {
        long l10 = b ^ 0x5B46F8339045L;
        long l11 = l10 ^ 0x39BC4E09B083L;
        Vec3d vec3d = new Vec3d(((PlaySoundS2CPacket)receivePacket.getPacket()).getX(), ((PlaySoundS2CPacket)receivePacket.getPacket()).getY(), ((PlaySoundS2CPacket)receivePacket.getPacket()).getZ());
        long l12 = Mc.Z() + k;
        Item item = Items.NETHERITE_SCRAP;
        long cfr_ignored_0 = 0x5AD8F29CF21EE705L ^ l10;
        Intrinsics.checkNotNullExpressionValue(item, "NETHERITE_SCRAP");
        Item item2 = item;
        long l13 = l12;
        Vec3d vec3d2 = vec3d;
        n.add(new ReflectionUtil23(l11, vec3d2, l13, item2));
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void x(BlockPos blockPos) {
        Collection collection;
        CallSite callSite;
        long l10;
        long l11;
        int n10;
        int n11;
        int n12;
        long l12;
        block49: {
            Object object;
            Collection collectioPhaseWidget;
            Object object2;
            block50: {
                block51: {
                    boolean bl2;
                    block47: {
                        block48: {
                            int n13;
                            int n14;
                            Iterable iterable;
                            block43: {
                                long l14 = l12 = b ^ 0x335D96D070D8L;
                                l14 = l14 ^ 0x4CFA00F22A28L;
                                n12 = (int)(l14 >>> 48);
                                n11 = (int)(l14 << 16 >>> 32);
                                n10 = (int)(l14 << 48 >>> 48);
                                l11 = l13 ^ 0x51A720EA501EL;
                                l10 = l13 ^ 0x31062166A597L;
                                iterable = Q.b(l10, blockPos, 4, 4);
                                callSite = ReflectionInterop.a("A", (long)7799071076819597570L, (long)l12);
                                n14 = 0;
                                object2 = iterable;
                                collectioPhaseWidget = new ArrayList();
                                boolean bl3 = false;
                                Iterator iterator2 = object2.iterator();
                                while (iterator2.hasNext()) {
                                    boolean bl4;
                                    Object t10;
                                    block46: {
                                        block45: {
                                            block44: {
                                                t10 = iterator2.next();
                                                BlockPos blockPos2 = (BlockPos)t10;
                                                boolean bl5 = false;
                                                try {
                                                    try {
                                                        try {
                                                            double d10 = blockPos2.toCenterPos().distanceTo(blockPos.toCenterPos()) - WatermarkWidget.0;
                                                            n13 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                                                            if (callSite != null) break block43;
                                                            if (callSite != null) break block44;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new Exception();
                                                        }
                                                        if (n13 <= 0) break block45;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                    bl4 = Intrinsics.areEqual(Mc.i((char)n12, n11, (short)n10).getBlockState(blockPos2).getBlock(), Blocks.COBBLESTONE);
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                if (callSite != null) break block46;
                                                if (!bl4) break block45;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            bl4 = true;
                                            break block46;
                                        }
                                        bl4 = false;
                                    }
                                    if (!bl4) continue;
                                    collectioPhaseWidget.add(t10);
                                    if (callSite == null) continue;
                                    break;
                                }
                                iterable = (List)collectioPhaseWidget;
                                n13 = 0;
                            }
                            n14 = n13;
                            object2 = iterable.iterator();
                            try {
                                try {
                                    bl2 = object2.hasNext();
                                    if (callSite != null) break block47;
                                    if (bl2) break block48;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                collection = null;
                                break block49;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                        }
                        collectioPhaseWidget = object2.next();
                        try {
                            object = object2;
                            if (callSite != null) break block50;
                            bl2 = object.hasNext();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    try {
                        if (bl2) break block51;
                        collection = collectioPhaseWidget;
                        break block49;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                object = collectioPhaseWidget;
            }
            BlockPos blockPos3 = (BlockPos)object;
            boolean bl6 = false;
            double d11 = blockPos3.toCenterPos().distanceTo(blockPos.toCenterPos());
            block37: while (true) {
                Object e10 = object2.next();
                BlockPos blockPos4 = (BlockPos)e10;
                boolean bl7 = false;
                boolean bl8 = true;
                do {
                    block60: {
                        double d12;
                        block59: {
                            if (!bl8 || (bl8 = false)) break block59;
                            d12 = blockPos4.toCenterPos().distanceTo(blockPos.toCenterPos());
                            if (Double.compare(d11, d12) <= 0) break block60;
                            collectioPhaseWidget = e10;
                        }
                        d11 = d12;
                    }
                    if (object2.hasNext()) continue block37;
                } while (callSite != null);
                break;
            }
            collection = collectioPhaseWidget;
        }
        BlockPos blockPos5 = (BlockPos)collection;
        if (blockPos5 != null) {
            double d13;
            double d14;
            Vec3d vec3d;
            ReflectionUtil23 bz2;
            ReflectionUtil23 bz3;
            List list;
            int n15;
            int n16;
            block57: {
                block58: {
                    int n17;
                    block54: {
                        int n18;
                        Iterable iterable;
                        block52: {
                            block53: {
                                iterable = Q.b(l10, blockPos5, 1, 0);
                                boolean bl9 = false;
                                try {
                                    try {
                                        try {
                                            try {
                                                n18 = iterable instanceof Collection;
                                                if (callSite != null) break block52;
                                                if (n18 == 0) break block53;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            n18 = ((Collection)iterable).isEmpty();
                                            if (callSite != null) break block52;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        if (n18 == 0) break block53;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    n17 = 0;
                                    break block54;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                            }
                            n18 = 0;
                        }
                        int n19 = n18;
                        for (Object t11 : iterable) {
                            block56: {
                                int n20;
                                block55: {
                                    BlockPos blockPos6 = (BlockPos)t11;
                                    boolean bl10 = false;
                                    try {
                                        try {
                                            n17 = Intrinsics.areEqual(Mc.i((char)n12, n11, (short)n10).getBlockState(blockPos6).getBlock(), Blocks.ANDESITE) ? 1 : 0;
                                            if (callSite != null) break block54;
                                            if (callSite != null) break block55;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        if (n17 == 0) continue;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    try {
                                        ++n19;
                                        if (callSite != null) break block56;
                                        n20 = n19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                }
                                if (n20 >= 0) continue;
                                CollectionsKt.throwCountOverflow();
                            }
                            if (callSite == null) continue;
                        }
                        n17 = n19;
                    }
                    n16 = n17;
                    try {
                        try {
                            n15 = n16;
                            if (callSite != null) break block57;
                            long cfr_ignored_2 = 0x4A550665005E9FB8L ^ l12;
                            if (n15 != 8) break block58;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        long cfr_ignored_3 = 0x527DCBFE685D5633L ^ l12;
                        n15 = 60000;
                        break block57;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                long cfr_ignored_4 = 0x1309ABED9F8791CFL ^ l12;
                n15 = 20000;
            }
            int n21 = n15;
            try {
                ReflectionUtil23 bz4;
                list = n;
                ReflectionUtil23 bz2 = bz4;
                bz2 = bz4;
                vec3d = blockPos5.toCenterPos();
                d14 = 0.0;
                long cfr_ignored_5 = 0x68DAC379AB870F68L ^ l12;
                d13 = n16 == 8 ? -0.5 : 0.0;
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
            Vec3d vec3d2 = vec3d.add(d14, d13, 0.0);
            long cfr_ignored_6 = 0x12E5C2D06C9995DEL ^ l12;
            Intrinsics.checkNotNullExpressionValue(vec3d2, "add(...)");
            long l15 = 0x3E19127346BE4A7EL ^ l12;
            l15 = Mc.Z() + (long)n21 - (long)250;
            Item item = Items.DRIED_KELP;
            long cfr_ignored_8 = 0x1D2F3F7F106523F0L ^ l12;
            Intrinsics.checkNotNullExpressionValue(item, "DRIED_KELP");
            Item item2 = item;
            long l16 = l15;
            Vec3d vec3d3 = vec3d2;
            bz3(l11, vec3d3, l16, item2);
            list.add(bz2);
        }
    }

    private static final boolean h(ReflectionUtil23 bz2) {
        long l10;
        block2: {
            block3: {
                long l11 = b ^ 0x3710219C8812L;
                CallSite callSite = ReflectionInterop.a("A", (long)-7714145409776090680L, (long)l11);
                long cfr_ignoredFixall = 0xA6A40F8508E5D5CL ^ l11;
                Intrinsics.checkNotNullParameter(bz2, "it");
                CallSite callSite2 = callSite;
                try {
                    long l12 = Mc.Z() - bz2.w() - 0L;
                    l10 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                    if (callSite2 != null) break block2;
                    if (l10 < 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
                l10 = 1;
                break block2;
            }
            l10 = 0;
        }
        return (boolean)l10;
    }

    private static final boolean Y(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean r(int n10) {
        boolean bl2;
        block19: {
            block20: {
                boolean bl3;
                block18: {
                    block16: {
                        long l10 = b ^ 0x56DF084CFFEAL;
                        long l11 = l10 ^ 0x29789E6EA51AL;
                        int n11 = (int)(l11 >>> 48);
                        int n12 = (int)(l11 << 16 >>> 32);
                        int n13 = (int)(l11 << 48 >>> 48);
                        Entity entity = Mc.i((char)n11, n12, (short)n13).getEntityById(n10);
                        CallSite callSite = ReflectionInterop.a("A", (long)-2086934297880136144L, (long)l10);
                        try {
                            block17: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite != null) break block16;
                                                            if (entity == null) break block17;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new Exception();
                                                        }
                                                        bl3 = entity instanceof PlayerEntity;
                                                        if (callSite != null) break block18;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                    if (!bl3) break block17;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new Exception();
                                                }
                                                bl3 = ((PlayerEntity)entity).isAlive();
                                                if (callSite != null) break block18;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            if (!bl3) break block17;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        bl2 = Mc.i((char)n11, n12, (short)n13).isPosLoaded(((PlayerEntity)entity).getBlockPos());
                                        if (callSite != null) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    if (bl2) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                            }
                            Mc.i((char)n11, n12, (short)n13).removeEntity(n10, Entity.RemovalReason.KILLED);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    bl3 = true;
                }
                return bl3;
            }
            bl2 = false;
        }
        return bl2;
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
                            ServerHelper.b = KeyCombiner.a(1821993273376000869L, 1023470830004952965L, MethodHandles.lookup().lookupClass()).a(35371191299370L);
                            EnumHolder135 = var25 = ServerHelper.b ^ 65280105876299L;
                            var27Fixall = EnumHolder135 ^ 88330178779625L;
                            var29_2 = EnumHolder135 ^ 29528792708772L;
                            ServerHelper.e = new HashMap<K, V>(13);
                            var16_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            Proxy = SecretKeyFactory.getInstance("DES");
                            ShaderManager = new byte[8];
                            Internal36 = ShaderManager;
                            ShaderManager[0] = (byte)(var25 >>> 56);
                            for (var17_4 = 1; var17_4 < 8; ++var17_4) {
                                Internal36 = Internal36;
                                Internal36[var17_4] = (byte)(var25 << var17_4 * 8 >>> 56);
                            }
                            var16_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                            var23_5 = new String[37];
                            var21_6 = 0;
                            var20_7 = "\u00d9\u008f\u00dd\u00d6%p\u008d\u00a5Ty[o]\u00a3\u0012\u00bd\u0018\u00b6@\\\u00e6L>_\u0015;lX\u00ffK\u00d6Ze\u00e4\u00b9\u00c9\u0010nf\u00f4a\u0018n@\u00ef\u00a7\u009cI\u0015k\u00cfp\u00e1+\fAw\u00fc\u0015XB\u00d4\u00f3\u00ae\u0017V \u00f0\u00a9\u00a8\u00c8,/:\u0000\u0018g\u00dbv\u0017wt\u0002\u0000\u0010\u0012\u00e3o\u00d2\u00edA\u0083L&\u00a0\u0089=\u00d0R0CS\u00ab\u00ecI\u00bf\u00ad-5\u00d0\u0083\u00c75\u00ad\u00b9\u00ed\u00bf\u00ce\u0012\u0084\tH\u00a8\f\u00cc\u00ce\u009fI\u00f7-\u000e+>X\u00e0\u0012\u001ds\u008c\u0011\u0095\u001b\u0013\u0097\u008c\u0007.\u009d ercn\u00f7k\u0096WR\u00bf\u00b0\u00eb\u0082\u00c2\u00b8\u0002d\u00bc^)s\u00f4\u00fa\u00d7\t*\u00fc\u000b+&\u00b4$8g\u008aZ\u0011\t\u008a\u00e7\u009eA9\u000bwl\u001eR\rCt7A\u00a2Sf\u00d0\fH\u008f\u00f9\u00fc\u00e9\u0091\u00b9g\u00ee>Q\u00de\u0019\u0090><\u0091\u00fa\u0017\u0016\u00b2\u00d66\u00aaz\u0090:\u00caI\ItemScroller\u0010\u0010\u00fe\u001d\u00db#\u009b[\u00b0\u0003\u00fea\u00abU\u00da\u00ca\u0080 \u009f8r\u009eQ\u00a6\f@\u00d1\u008eFx\u008e\u0007\u00ac\u0003\u00b1\u00e04.\u00f6\u00de\u009d@_\u00e1\u00da\u00ba\u0003\u00b8\u001dZ \u00be\u00d4i\u0080\u00fe\u001e\u009b\MainhandTotem\u009f\u00a8v\u00de\u008e\u009c^\u00c3\u00a6~\u0098\u0084\n\u00f6CP\u00d1vR\u00e0Fs\u0015\u0010H\u00d1\u00db\u00c6\u00e5R\u00c4U\u0014\u00e2$=\t\u00f1\u0083\u00a1 WatermarkWidget;.\u0085V[k\u00a9ia\u00ea\u008f\u00c7\u00f6\u00a1\u0090\u00f0\u00aeN:\u00f0IG0\u008e\u0083ks\u00ea|\u00a4\u0010 \u00f2\u00d4\u00f5q\u000e\u001a\u00fer*x\u00d2\u00be\u00e6Z\u0093-\u00e9\u00fd\u0086\u0016;\u00c0\u00b1\u0086!V$u\u00c3\u00ac\u00863(\u0094\u0018\u000f\u00ef\u00a4\u00cb\u00b5\u00ef\u00af\u00efN=:\u0011\u00b7\u00c0\u009eIy\u00c4\u00b1{J\u00de\u00d0`A\u000f\u00c9\u009fvl\u00bc\u00ca\u0004\u00a1\u001c\u0092\u00a6\u00a2 \u00d4\u0097\u0080\u009fH\u00c3<\u00cdP\u00f6J\u0083n\u000e_\u00f4O\u00c6\u00c3H)\u00e21\u00af:S6'\u00c0$*\u00f8\u0018\u00e3m\u0080\u001d\u00c6\u00fb\b\u0006\u00d5\u00ce\u008cR\u0091\u00faC\u00db\u008a\u00fa\u000e\u0085\u0018Z\u00ff\u00fb \u00bb\u00d3\u008c\u00fc\u00dc*\u00a6k\u00e39r\u00b3\u008fy\u00cd\u00063\u00e8\u0083\ElytraSwap\u00b5(\u00cc\b\u00a0\u0086MU3\u00beR\u0018[\u0094\u00fai\u0018\u0097a\u0099\u00d4\u00e1x\u00ca\u00ed\u00e2\u0005\u00d6\u00f1j\u0091;\u00e9\u0081\u00da\u0006 \u00cduO\u00b6\u0081\u0007\u00c2$\u00a2\u00e7\u00bar\u00d2)\u00f8O\u0091\u00af\u00a9\u00c3\u000e$\u00a5\u00c4X9\u0001\u00d2]sc\u0004 \u0095n\u00d3\u00c5\u0018.\u001f\u00fc\u00c7\u00b6?\u00bd\u008d|~\u00e6+K\u0081\u00c2\u008d}\u0084\u00d96\u00fe7\u00a6X\u0016wW\u0018\u0002\u00c80l\u00c2\u00e85\u0092\u00c0\u0017.A\u0007\u001e\u0006\u0084&\u00fc\u00ef\u00ca?e\u00c0\u001e\u0080\u0080\u0018\u00e90\u0001\u00cd\u00102c\u0000P\u0098\u0018\u001b\u0099-\u00da\u009f;\u00c5hv'\u00a3'\u008d\u009d\r$_\u00ba\u00ea\u0018\u00f0\u0095\u00d4-S@\u00e2\u0003\u009a\u0004\u00d3]E\u00aft\u00bcD\u00c4,\u00baxW\r\u0013^{\u00f9'\u000e\u00e58\u009b\u0001\u00af\u001f\u00e6]f\u00bb\u00b7\u0092\u00db\u00e3\u00c0\n\u00a3\u009e\u00e4\u0004\u0084t\u00f0\u00ed\u0088Mm*'\fG!\u0092\u00f2\u000bJ\u00faFBa\u00c3y5\u00fe\u00ad\u0000\u0018\u00ce}?\u00cc\u00bb\u00f6<vp\u0080\u00c0\u00f2\u00f8E?\u00bf\"\u00aa\u00f1 =x\u00b211\u0090(\u0083\u00a1\u00cf\u0015\u00a3\u00e7\u00c3LY\u00c1Y\u00ed\u00ed\u00ab8\u00f8M7\u00aa&\u009d@WatermarkWidget\f\u00c9\u0010\u0086W\u008ct\u0087\u00d8\u0092\u00abz\u00b20\u001e\u00bes\u00ca~ 6\u000b\u00975BR\u00db\u0096\bR6\u0010\u00b7\u0010\u00de8\u00cd\u00bf\u00c6\u001e\u00b5\u00b6\u00ed\u0087Qg\u00d4\u00eb(\u00b8\u008d\u001f ,T\u00855b\u00adw\u000b\u00a24Th\u00a0\u008d!K\u00aefNz\u00f8\u00b2\u0007'!\u00ccgw\u0097\u00ba\u0081\u00f2 \u00dd\u0016@\u00f8\u0017\u00fb\u00e3:(\u008c\u0088\u00f9\u00d8[\u00c6\u0013\u00e54\u008a\u00c5\u00ca\u00d4\u000bT\u00d5I*\u008b8=\u00a5b\u00b8JP\"\u0019\u0007\u00c6\"\u00045\u001ay\u00b3I\u009coMa\u0091\u001b\rX\u00868l\u0087\u0098\u001cI\u00ee\b\u0005\u0091E\u00f7k\u00ff\u00bd\u00fbP\f\u0090\u00b7r\u00eb\u00ad\u00ca\u00a5z\u00b8\u0083\u00e9t\u000e \u00abT\u000b\u00a1\u000e!TR\u008e0\u00814\u0012\n\u00af&\u00f7\u00c8\u00f9\u0080\\\u00ac{+\u00af*6\u00fc\rTpM'-O\f\u008f\u008f\u008c\u00c7+:Fl\u0093\u00fe\u00b3\u00b8\u00ba\u0092\u00d7C;7*\u00c2AO!\u00ae\u0004\u001cwT,Aspect\u00fd\u0010\u0087\\8\u00eaV?L%\u0013\u00d2\u0083\u00fa\u00be#\u00c7+kA\u00bd\u001b+\u00ed\u00f9\u00c6{X\u0097\u00ee\u00b5`?\u000e5\u00cf\u00e1\u00ff)\u0017\u00f6\u00bc\u00f4\u001bv\u00f9b\u00d7o\u0088~I\u00b2eRp#\u008e\u00f36/(\u00d9(Y;\u00f5\b\u00f8tlm\u009ej\u00d2\u00bc>\u008eR0;\u00a2,}\u00e9\u0093\u00b6|6\n9\u00a4\u00a5\u00e8\u00f0,\u00b6\u00e6SG}\u00cb\u00aa\u00d0 \u00ce1jK\u00db\u0014&d# g\u00b6]\u00c265\u00ec\u008e\r.\u00ea\u00d5<\u000b\u008f\u00c14\u0002q\u008ey#\u0018\u0002(\u0017\u00e1\u00f9\u00b0F\u00adU!\n~\u00bc\u00929\u00ba\u00d8\u0019w\u00fd% \u0010n \u00b8\u0087X\u0002\u00c2\u00d0F\u000f,X\u00d0\u00ebo2\u008f\u00a3%\u00bd\u008cn\u00a0.\u008a5\u0084\u00c9\u00f9\u00a4eW\u00a9m\u00183M\u00c9h5e\u008f\u00c3\u001a\u00bf\u001b\u00b6\u00f9\u00fdJJ\u0007\u00cd\u00f8'\u00faxmy\u0018ZE\n\b\u0098q\u0082Y\u00e2\u0093UY\u0006\u0016`\u00bf\u00f8#\u00dca\u00fe\u00ccS\u0084\u00183\u0091\u0081\u00e7\u00fb\u00aeV\u00bc.\u0080M\u00ef\u00d5\u00f0\u0091\u00d6\u00cc\u00e4\u00d6\u00f3\u00c1\u0014\u00d6\u000b";
                            var22_8 = "\u00d9\u008f\u00dd\u00d6%p\u008d\u00a5Ty[o]\u00a3\u0012\u00bd\u0018\u00b6@\\\u00e6L>_\u0015;lX\u00ffK\u00d6Ze\u00e4\u00b9\u00c9\u0010nf\u00f4a\u0018n@\u00ef\u00a7\u009cI\u0015k\u00cfp\u00e1+\fAw\u00fc\u0015XB\u00d4\u00f3\u00ae\u0017V \u00f0\u00a9\u00a8\u00c8,/:\u0000\u0018g\u00dbv\u0017wt\u0002\u0000\u0010\u0012\u00e3o\u00d2\u00edA\u0083L&\u00a0\u0089=\u00d0R0CS\u00ab\u00ecI\u00bf\u00ad-5\u00d0\u0083\u00c75\u00ad\u00b9\u00ed\u00bf\u00ce\u0012\u0084\tH\u00a8\f\u00cc\u00ce\u009fI\u00f7-\u000e+>X\u00e0\u0012\u001ds\u008c\u0011\u0095\u001b\u0013\u0097\u008c\u0007.\u009d ercn\u00f7k\u0096WR\u00bf\u00b0\u00eb\u0082\u00c2\u00b8\u0002d\u00bc^)s\u00f4\u00fa\u00d7\t*\u00fc\u000b+&\u00b4$8g\u008aZ\u0011\t\u008a\u00e7\u009eA9\u000bwl\u001eR\rCt7A\u00a2Sf\u00d0\fH\u008f\u00f9\u00fc\u00e9\u0091\u00b9g\u00ee>Q\u00de\u0019\u0090><\u0091\u00fa\u0017\u0016\u00b2\u00d66\u00aaz\u0090:\u00caI\ItemScroller\u0010\u0010\u00fe\u001d\u00db#\u009b[\u00b0\u0003\u00fea\u00abU\u00da\u00ca\u0080 \u009f8r\u009eQ\u00a6\f@\u00d1\u008eFx\u008e\u0007\u00ac\u0003\u00b1\u00e04.\u00f6\u00de\u009d@_\u00e1\u00da\u00ba\u0003\u00b8\u001dZ \u00be\u00d4i\u0080\u00fe\u001e\u009b\MainhandTotem\u009f\u00a8v\u00de\u008e\u009c^\u00c3\u00a6~\u0098\u0084\n\u00f6CP\u00d1vR\u00e0Fs\u0015\u0010H\u00d1\u00db\u00c6\u00e5R\u00c4U\u0014\u00e2$=\t\u00f1\u0083\u00a1 WatermarkWidget;.\u0085V[k\u00a9ia\u00ea\u008f\u00c7\u00f6\u00a1\u0090\u00f0\u00aeN:\u00f0IG0\u008e\u0083ks\u00ea|\u00a4\u0010 \u00f2\u00d4\u00f5q\u000e\u001a\u00fer*x\u00d2\u00be\u00e6Z\u0093-\u00e9\u00fd\u0086\u0016;\u00c0\u00b1\u0086!V$u\u00c3\u00ac\u00863(\u0094\u0018\u000f\u00ef\u00a4\u00cb\u00b5\u00ef\u00af\u00efN=:\u0011\u00b7\u00c0\u009eIy\u00c4\u00b1{J\u00de\u00d0`A\u000f\u00c9\u009fvl\u00bc\u00ca\u0004\u00a1\u001c\u0092\u00a6\u00a2 \u00d4\u0097\u0080\u009fH\u00c3<\u00cdP\u00f6J\u0083n\u000e_\u00f4O\u00c6\u00c3H)\u00e21\u00af:S6'\u00c0$*\u00f8\u0018\u00e3m\u0080\u001d\u00c6\u00fb\b\u0006\u00d5\u00ce\u008cR\u0091\u00faC\u00db\u008a\u00fa\u000e\u0085\u0018Z\u00ff\u00fb \u00bb\u00d3\u008c\u00fc\u00dc*\u00a6k\u00e39r\u00b3\u008fy\u00cd\u00063\u00e8\u0083\ElytraSwap\u00b5(\u00cc\b\u00a0\u0086MU3\u00beR\u0018[\u0094\u00fai\u0018\u0097a\u0099\u00d4\u00e1x\u00ca\u00ed\u00e2\u0005\u00d6\u00f1j\u0091;\u00e9\u0081\u00da\u0006 \u00cduO\u00b6\u0081\u0007\u00c2$\u00a2\u00e7\u00bar\u00d2)\u00f8O\u0091\u00af\u00a9\u00c3\u000e$\u00a5\u00c4X9\u0001\u00d2]sc\u0004 \u0095n\u00d3\u00c5\u0018.\u001f\u00fc\u00c7\u00b6?\u00bd\u008d|~\u00e6+K\u0081\u00c2\u008d}\u0084\u00d96\u00fe7\u00a6X\u0016wW\u0018\u0002\u00c80l\u00c2\u00e85\u0092\u00c0\u0017.A\u0007\u001e\u0006\u0084&\u00fc\u00ef\u00ca?e\u00c0\u001e\u0080\u0080\u0018\u00e90\u0001\u00cd\u00102c\u0000P\u0098\u0018\u001b\u0099-\u00da\u009f;\u00c5hv'\u00a3'\u008d\u009d\r$_\u00ba\u00ea\u0018\u00f0\u0095\u00d4-S@\u00e2\u0003\u009a\u0004\u00d3]E\u00aft\u00bcD\u00c4,\u00baxW\r\u0013^{\u00f9'\u000e\u00e58\u009b\u0001\u00af\u001f\u00e6]f\u00bb\u00b7\u0092\u00db\u00e3\u00c0\n\u00a3\u009e\u00e4\u0004\u0084t\u00f0\u00ed\u0088Mm*'\fG!\u0092\u00f2\u000bJ\u00faFBa\u00c3y5\u00fe\u00ad\u0000\u0018\u00ce}?\u00cc\u00bb\u00f6<vp\u0080\u00c0\u00f2\u00f8E?\u00bf\"\u00aa\u00f1 =x\u00b211\u0090(\u0083\u00a1\u00cf\u0015\u00a3\u00e7\u00c3LY\u00c1Y\u00ed\u00ed\u00ab8\u00f8M7\u00aa&\u009d@WatermarkWidget\f\u00c9\u0010\u0086W\u008ct\u0087\u00d8\u0092\u00abz\u00b20\u001e\u00bes\u00ca~ 6\u000b\u00975BR\u00db\u0096\bR6\u0010\u00b7\u0010\u00de8\u00cd\u00bf\u00c6\u001e\u00b5\u00b6\u00ed\u0087Qg\u00d4\u00eb(\u00b8\u008d\u001f ,T\u00855b\u00adw\u000b\u00a24Th\u00a0\u008d!K\u00aefNz\u00f8\u00b2\u0007'!\u00ccgw\u0097\u00ba\u0081\u00f2 \u00dd\u0016@\u00f8\u0017\u00fb\u00e3:(\u008c\u0088\u00f9\u00d8[\u00c6\u0013\u00e54\u008a\u00c5\u00ca\u00d4\u000bT\u00d5I*\u008b8=\u00a5b\u00b8JP\"\u0019\u0007\u00c6\"\u00045\u001ay\u00b3I\u009coMa\u0091\u001b\rX\u00868l\u0087\u0098\u001cI\u00ee\b\u0005\u0091E\u00f7k\u00ff\u00bd\u00fbP\f\u0090\u00b7r\u00eb\u00ad\u00ca\u00a5z\u00b8\u0083\u00e9t\u000e \u00abT\u000b\u00a1\u000e!TR\u008e0\u00814\u0012\n\u00af&\u00f7\u00c8\u00f9\u0080\\\u00ac{+\u00af*6\u00fc\rTpM'-O\f\u008f\u008f\u008c\u00c7+:Fl\u0093\u00fe\u00b3\u00b8\u00ba\u0092\u00d7C;7*\u00c2AO!\u00ae\u0004\u001cwT,Aspect\u00fd\u0010\u0087\\8\u00eaV?L%\u0013\u00d2\u0083\u00fa\u00be#\u00c7+kA\u00bd\u001b+\u00ed\u00f9\u00c6{X\u0097\u00ee\u00b5`?\u000e5\u00cf\u00e1\u00ff)\u0017\u00f6\u00bc\u00f4\u001bv\u00f9b\u00d7o\u0088~I\u00b2eRp#\u008e\u00f36/(\u00d9(Y;\u00f5\b\u00f8tlm\u009ej\u00d2\u00bc>\u008eR0;\u00a2,}\u00e9\u0093\u00b6|6\n9\u00a4\u00a5\u00e8\u00f0,\u00b6\u00e6SG}\u00cb\u00aa\u00d0 \u00ce1jK\u00db\u0014&d# g\u00b6]\u00c265\u00ec\u008e\r.\u00ea\u00d5<\u000b\u008f\u00c14\u0002q\u008ey#\u0018\u0002(\u0017\u00e1\u00f9\u00b0F\u00adU!\n~\u00bc\u00929\u00ba\u00d8\u0019w\u00fd% \u0010n \u00b8\u0087X\u0002\u00c2\u00d0F\u000f,X\u00d0\u00ebo2\u008f\u00a3%\u00bd\u008cn\u00a0.\u008a5\u0084\u00c9\u00f9\u00a4eW\u00a9m\u00183M\u00c9h5e\u008f\u00c3\u001a\u00bf\u001b\u00b6\u00f9\u00fdJJ\u0007\u00cd\u00f8'\u00faxmy\u0018ZE\n\b\u0098q\u0082Y\u00e2\u0093UY\u0006\u0016`\u00bf\u00f8#\u00dca\u00fe\u00ccS\u0084\u00183\u0091\u0081\u00e7\u00fb\u00aeV\u00bc.\u0080M\u00ef\u00d5\u00f0\u0091\u00d6\u00cc\u00e4\u00d6\u00f3\u00c1\u0014\u00d6\u000b".length();
                            var19_9 = 16;
                            var18_10 = -1;
lbl23:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil156 = ++var18_10;
                                EnumHolder136 = var20_7.substring(ReflectionUtil156, ReflectionUtil156 + var19_9);
                                EnumHolder137 = -1;
                                break block20;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var23_5[var21_6++] = ServerHelper.b(var24_11).intern();
                                if ((var18_10 += var19_9) < var22_8) {
                                    var19_9 = var20_7.charAt(var18_10);
                                    ** continue;
                                }
                                var20_7 = ";\u00fa\u00eb\u008d\u0088\u001a\u009a\u008b\u00e5\u00bc#\u00da\u007fg\u00ce\u00f9\u00c7fK\u0088\u00e6\u0092\u008e(\u0018\u00d2\u00b2\u00a8V\u00dc\u00e7\u0005\u0014\u0007Q:/\u0013\u00e6\u00da\u0090\u0091Et\u0092\u00f1\u00025M";
                                var22_8 = ";\u00fa\u00eb\u008d\u0088\u001a\u009a\u008b\u00e5\u00bc#\u00da\u007fg\u00ce\u00f9\u00c7fK\u0088\u00e6\u0092\u008e(\u0018\u00d2\u00b2\u00a8V\u00dc\u00e7\u0005\u0014\u0007Q:/\u0013\u00e6\u00da\u0090\u0091Et\u0092\u00f1\u00025M".length();
                                var19_9 = 24;
                                var18_10 = -1;
lbl37:
                                // WatermarkWidget sources

                                while (true) {
                                    ReflectionUtil157 = ++var18_10;
                                    EnumHolder136 = var20_7.substring(ReflectionUtil157, ReflectionUtil157 + var19_9);
                                    EnumHolder137 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var23_5[var21_6++] = ServerHelper.b(var24_11).intern();
                                if ((var18_10 += var19_9) < var22_8) {
                                    var19_9 = var20_7.charAt(var18_10);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_11 = var16_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                        switch (EnumHolder137) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl54:
                            // 1 sources

                            ** continue;
                        }
                    }
                    ServerHelper.c = var23_5;
                    ServerHelper.d = new String[37];
                    ServerHelper.i = new HashMap<K, V>(13);
                    var5_12 = Cipher.getInstance("DES/CBC/NoPadding");
                    RenderUtil08 = SecretKeyFactory.getInstance("DES");
                    ItemUtil10 = new byte[8];
                    v10 = ItemUtil10;
                    ItemUtil10[0] = (byte)(var25 >>> 56);
                    for (var6_13 = 1; var6_13 < 8; ++var6_13) {
                        v10 = v10;
                        v10[var6_13] = (byte)(var25 << var6_13 * 8 >>> 56);
                    }
                    var5_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                    var11_14 = new long[23];
                    var8_15 = 0;
                    var9_16 = "\u00c9\u0014\u00d8>sH|\r[m\u00dd\u00db\u009aK\u00c1\f\u009b\u00bf(\u00830\u0088\u00b6\u00b1\u00f4`.\u00d0\u00f7\u00d3\u0098\u00db\u00c9\u00d0\u00c8\u0086\u0003\\\u00bap\u007f\u009a\u001bmb\u00f7x|\u00d03\u0010m:\u00056T\u00d2\u00cf\t\u00dd\u001a\u00d6z\u00f3Up\u00c0\u0016K\u00c1)\u00cd&\u0084\u00b3\u00b2\u0080u\u00ce\u00c34\u00e3\u0084\u009a\u00b6\u0086\u00e5\u00fe\u00e8\u00dd\u00c8K\u00fa\u00c4D\u00ada\u0011bl\u0010R/\u0012\u008f\u001b\u0087\u00d9b_\u00d1-\u00e2H\u00c9\u00b8\u00e8`wG\u009d\u00a4\u00a7\u0081\u0089\u0003^{\u00d4\u00b4\u00d0\u00c3\u0012G\u00fd\u00c1`\u0006\u00eb\u00e7\u0005)\u00e8 J\u00f7d\u00bc\u0000'P\u00f9\u009d\u00fewvf\u00cd\u00ff\u001e\u00d6\u00a4\u00d5\u00ab\u00a1\u00d5\u00d2\u0001";
                    var10_17 = "\u00c9\u0014\u00d8>sH|\r[m\u00dd\u00db\u009aK\u00c1\f\u009b\u00bf(\u00830\u0088\u00b6\u00b1\u00f4`.\u00d0\u00f7\u00d3\u0098\u00db\u00c9\u00d0\u00c8\u0086\u0003\\\u00bap\u007f\u009a\u001bmb\u00f7x|\u00d03\u0010m:\u00056T\u00d2\u00cf\t\u00dd\u001a\u00d6z\u00f3Up\u00c0\u0016K\u00c1)\u00cd&\u0084\u00b3\u00b2\u0080u\u00ce\u00c34\u00e3\u0084\u009a\u00b6\u0086\u00e5\u00fe\u00e8\u00dd\u00c8K\u00fa\u00c4D\u00ada\u0011bl\u0010R/\u0012\u008f\u001b\u0087\u00d9b_\u00d1-\u00e2H\u00c9\u00b8\u00e8`wG\u009d\u00a4\u00a7\u0081\u0089\u0003^{\u00d4\u00b4\u00d0\u00c3\u0012G\u00fd\u00c1`\u0006\u00eb\u00e7\u0005)\u00e8 J\u00f7d\u00bc\u0000'P\u00f9\u009d\u00fewvf\u00cd\u00ff\u001e\u00d6\u00a4\u00d5\u00ab\u00a1\u00d5\u00d2\u0001".length();
                    var7_18 = 0;
                    while (true) {
                        var12_19 = var9_16.substring(var7_18, var7_18 += 8).getBytes("ISO-8859-1");
                        v11 = var11_14;
                        v12 = var8_15++;
                        v13 = ((long)var12_19[0] & 255L) << 56 | ((long)var12_19[1] & 255L) << 48 | ((long)var12_19[WatermarkWidget] & 255L) << 40 | ((long)var12_19[3] & 255L) << 32 | ((long)var12_19[4] & 255L) << 24 | ((long)var12_19[5] & 255L) << 16 | ((long)var12_19[6] & 255L) << 8 | (long)var12_19[7] & 255L;
                        v14 = -1;
                        break block22;
                        break;
                    }
lbl81:
                    // 1 sources

                    while (true) {
                        v11[v12] = v15;
                        if (var7_18 < var10_17) ** continue;
                        var9_16 = "\u00c1\u00c5#W\u00ec}\u009d\u00c1\u008c\u0083\u00ee\u001b\u00f3\u0080\u0087\u00f2";
                        var10_17 = "\u00c1\u00c5#W\u00ec}\u009d\u00c1\u008c\u0083\u00ee\u001b\u00f3\u0080\u0087\u00f2".length();
                        var7_18 = 0;
                        while (true) {
                            var12_19 = var9_16.substring(var7_18, var7_18 += 8).getBytes("ISO-8859-1");
                            v11 = var11_14;
                            v12 = var8_15++;
                            v13 = ((long)var12_19[0] & 255L) << 56 | ((long)var12_19[1] & 255L) << 48 | ((long)var12_19[WatermarkWidget] & 255L) << 40 | ((long)var12_19[3] & 255L) << 32 | ((long)var12_19[4] & 255L) << 24 | ((long)var12_19[5] & 255L) << 16 | ((long)var12_19[6] & 255L) << 8 | (long)var12_19[7] & 255L;
                            v14 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl94:
                    // 1 sources

                    while (true) {
                        v11[v12] = v15;
                        if (var7_18 < var10_17) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_20 = v13;
                var15_21 = var5_12.doFinal(new byte[]{(byte)(var13_20 >>> 56), (byte)(var13_20 >>> 48), (byte)(var13_20 >>> 40), (byte)(var13_20 >>> 32), (byte)(var13_20 >>> 24), (byte)(var13_20 >>> 16), (byte)(var13_20 >>> 8), (byte)var13_20});
                v15 = ((long)var15_21[0] & 255L) << 56 | ((long)var15_21[1] & 255L) << 48 | ((long)var15_21[WatermarkWidget] & 255L) << 40 | ((long)var15_21[3] & 255L) << 32 | ((long)var15_21[4] & 255L) << 24 | ((long)var15_21[5] & 255L) << 16 | ((long)var15_21[6] & 255L) << 8 | (long)var15_21[7] & 255L;
                switch (v14) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl107:
                    // 1 sources

                    ** continue;
                }
            }
            ServerHelper.f = var11_14;
            ServerHelper.g = new Integer[23];
            var0_22 = Cipher.getInstance("DES/CBC/NoPadding");
            v16 = SecretKeyFactory.getInstance("DES");
            v17 = new byte[8];
            v18 = v17;
            v17[0] = (byte)(var25 >>> 56);
            for (var1_23 = 1; var1_23 < 8; ++var1_23) {
                v18 = v18;
                v18[var1_23] = (byte)(var25 << var1_23 * 8 >>> 56);
            }
            break block24;
lbl121:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_22.init(WatermarkWidget, (Key)v16.generateSecret(new DESKeySpec(v18)), new IvParameterSpec(new byte[8]));
        var2_24 = -2293281269825525915L;
        var4_25 = var0_22.doFinal(new byte[]{(byte)(var2_24 >>> 56), (byte)(var2_24 >>> 48), (byte)(var2_24 >>> 40), (byte)(var2_24 >>> 32), (byte)(var2_24 >>> 24), (byte)(var2_24 >>> 16), (byte)(var2_24 >>> 8), (byte)var2_24});
        ** while (true)
        ServerHelper.k = ((long)var4_25[0] & 255L) << 56 | ((long)var4_25[1] & 255L) << 48 | ((long)var4_25[WatermarkWidget] & 255L) << 40 | ((long)var4_25[3] & 255L) << 32 | ((long)var4_25[4] & 255L) << 24 | ((long)var4_25[5] & 255L) << 16 | ((long)var4_25[6] & 255L) << 8 | (long)var4_25[7] & 255L;
        var31_26 = new KProperty[WatermarkWidget];
        8014506941162487304L ^ var25;
        8474655229416684695L ^ var25;
        var31_26[0] = Reflection.property1(new PropertyReference1Impl(ServerHelper.class, "aucHelper", "getAucHelper()Z", 0));
        1829893806088199957L ^ var25;
        5298552246031838429L ^ var25;
        var31_26[1] = Reflection.property1(new PropertyReference1Impl(ServerHelper.class, "structureCooldowns", "getStructureCooldowns()Z", 0));
        ServerHelper.l = var31_26;
        ServerHelper.Q = new ServerHelper(var27Fixall);
        2322809060605532725L ^ var25;
        2607021051413523677L ^ var25;
        ServerHelper.T = SettingFactory.R(ServerHelper.Q, "auc-helper", true, null, null, 12, var29_2, null);
        485699735280889780L ^ var25;
        8538109417275199404L ^ var25;
        ServerHelper.U = SettingFactory.R(ServerHelper.Q, "structure-cooldowns", true, null, null, 12, var29_2, null);
        ServerHelper.n = new ArrayList<E>();
        ServerHelper.J = new ArrayList<E>();
        ServerHelper.R = new IntArrayList();
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x34D6;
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
                throw new RuntimeException("su/catlean/ServerHelper", exception);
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
            ServerHelper.d[n11] = ServerHelper.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ServerHelper.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ServerHelper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x89A;
        if (g[n11] == null) {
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
                throw new RuntimeException("su/catlean/ServerHelper", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ServerHelper.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ServerHelper.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ServerHelper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerHelper.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerHelper.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

