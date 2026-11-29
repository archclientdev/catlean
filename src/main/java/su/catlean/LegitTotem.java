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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.RenderShapeBatch;
import su.catlean.MovementEngine;
import su.catlean.interfaces.IMouse;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;

public final class LegitTotem
extends ModuleBase {
    @NotNull
    public static final LegitTotem d;
    private static int q;
    private static int Q;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private LegitTotem(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x719DE7202174L;
        long cfr_ignored_0 = 0x493387CFDDFE968BL ^ l10;
        super(l11, "legit-totem", CategoryRegistry.w(), null, 4, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void D(PlayerUpdateEvent var1Fixall) {
        block43: {
            block44: {
                block39: {
                    block38: {
                        block40: {
                            block42: {
                                block41: {
                                    block36: {
                                        block37: {
                                            block35: {
                                                block33: {
                                                    block34: {
                                                        block31: {
                                                            block32: {
                                                                EnumHolder135 = var2_2 = LegitTotem.b ^ 100958141455657L;
                                                                var4_3 = EnumHolder135 ^ 8473709742075L;
                                                                Proxy = EnumHolder135 ^ 40847194781480L;
                                                                var6_4 = (int)(Proxy >>> 48);
                                                                var7_5 = (int)(Proxy << 16 >>> 48);
                                                                var8_6 = (int)(Proxy << 32 >>> 32);
                                                                ShaderManager = EnumHolder135 ^ 36138973187529L;
                                                                var9_7 = (int)(ShaderManager >>> 32);
                                                                var10_8 = ShaderManager << 32 >>> 32;
                                                                var12_9 = EnumHolder135 ^ 2909168005963L;
                                                                Internal36 = EnumHolder135 ^ 119712481611882L;
                                                                var14_10 = (int)(Internal36 >>> 48);
                                                                var15_11 = (int)(Internal36 << 16 >>> 48);
                                                                var16_12 = (int)(Internal36 << 32 >>> 32);
                                                                var17_13 = EnumHolder135 ^ 52729653595936L;
                                                                var19_14 = EnumHolder135 ^ 3792944648735L;
                                                                var22_15 = Intrinsics.areEqual(Mc.f(var4_3).getOffHandStack().getItem(), Items.TOTEM_OF_UNDYING);
                                                                var21_16 = ReflectionInterop.a("A", (long)-8901737658613452852L, (long)var2_2);
                                                                var23_17 = this.j(var12_9);
                                                                try {
                                                                    ReflectionUtil156 = var23_17.y();
                                                                    if (var21_16 != null) break block31;
                                                                    if (ReflectionUtil156 != 0) break block32;
                                                                }
                                                                catch (NumberFormatException EnumHolder136) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                return;
                                                            }
                                                            ReflectionUtil156 = LegitTotem.q;
                                                        }
                                                        try {
                                                            if (var21_16 != null) break block33;
                                                            if (ReflectionUtil156 <= 0) break block34;
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var24_18 = LegitTotem.q;
                                                        LegitTotem.q = var24_18 + 1;
                                                    }
                                                    ReflectionUtil156 = var22_15;
                                                }
                                                try {
                                                    if (var21_16 != null) break block35;
                                                    if (ReflectionUtil156 != 0) break block36;
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil156 = LegitTotem.q;
                                            }
                                            try {
                                                try {
                                                    if (var21_16 != null) break block37;
                                                    if (ReflectionUtil156 != 0) break block36;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                LegitTotem.Q = ReflectionUtil69.R(var19_14, WatermarkWidget, 4, false, 4, null);
                                                ReflectionUtil156 = LegitTotem.q;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        var24_18 = ReflectionUtil156;
                                        LegitTotem.q = var24_18 + 1;
                                    }
                                    try {
                                        try {
                                            if (Mc.H((short)((short)var6_4), (short)((short)var7_5), (int)var8_6).currentScreen == null) break block38;
                                            v10 = var22_15;
                                            if (var21_16 != null) break block39;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        if (v10 != 0) break block38;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                    var24_19 = (float)Mc.H((short)var6_4, (short)var7_5, var8_6).getWindow().getScaledWidth() / WatermarkWidget.0f - 80.0f;
                                    var25_20 = (float)Mc.H((short)var6_4, (short)var7_5, var8_6).getWindow().getScaledHeight() / WatermarkWidget.0f;
                                    5649450147954795399L ^ var2_2;
                                    var26_21 = var23_17.I() % 9;
                                    var28_22 = var23_17.I();
                                    4523388793715833199L ^ var2_2;
                                    var29_24 = 9;
                                    var30_26 = var28_22 / var29_24;
                                    try {
                                        try {
                                            try {
                                                v13 = var28_22 ^ var29_24;
                                                if (var21_16 != null) break block40;
                                                if (v13 >= 0) break block41;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw new NumberFormatException();
                                            }
                                            v15 = var30_26 * var29_24;
                                            v16 = var28_22;
                                            if (var21_16 != null) break block42;
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                        if (v15 != v16) {
                                            // empty if block
                                        }
                                    }
                                    catch (NumberFormatException v18) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v15 = --var30_26;
                                v16 = 1;
                            }
                            v13 = v15 - v16;
                        }
                        var27_28 = v13;
                        7602832527267902388L ^ var2_2;
                        var28_23 = var24_19 + (float)(var26_21 * 20);
                        6864518227356628506L ^ var2_2;
                        var29_25 = var25_20 + (float)(var27_28 * 20);
                        var30_27 = (double)RenderShapeBatch.M.b() + (double)(var28_23 - RenderShapeBatch.M.b()) * 0.6;
                        var32_29 = (double)RenderShapeBatch.M.X() + (double)(var29_25 - RenderShapeBatch.M.X()) * 0.6;
                        var34_30 = Mc.H((short)var6_4, (short)var7_5, var8_6).getWindow().getScaleFactor();
                        5831980464944982509L ^ var2_2;
                        InputUtil.setCursorParameters((Window)Mc.H((short)var6_4, (short)var7_5, var8_6).getWindow(), (int)212993, (double)(var30_27 * (double)var34_30), (double)(var32_29 * (double)var34_30));
                        v19 = Mc.H((short)((short)var6_4), (short)((short)var7_5), (int)var8_6).mouse;
                        4916044549282455441L ^ var2_2;
                        Intrinsics.checkNotNull(v19, "null cannot be cast AutoArmor non-null type su.catlean.interfaces.IMouse");
                        ((IMouse)v19).setPosition((int)(var30_27 * (double)var34_30), (int)(var32_29 * (double)var34_30));
                    }
                    v10 = LegitTotem.q;
                }
                try {
                    try {
                        try {
                            if (v10 < LegitTotem.Q) break block43;
                            v20 = Mc.H((short)var6_4, (short)var7_5, var8_6);
                            if (var21_16 != null) break block44;
                        }
                        catch (NumberFormatException v21) {
                            throw new NumberFormatException();
                        }
                        if (v20.currentScreen == null) {
                        }
                        ** GOTO lbl196
                    }
                    catch (NumberFormatException v22) {
                        throw new NumberFormatException();
                    }
                    Mc.H((short)var6_4, (short)var7_5, var8_6).getTutorialManager().onInventoryOpened();
                    v20 = Mc.H((short)var6_4, (short)var7_5, var8_6);
                }
                catch (NumberFormatException v23) {
                    throw new NumberFormatException();
                }
            }
            try {
                v20.setScreen((Screen)new InventoryScreen((PlayerEntity)Mc.f(var4_3)));
                LegitTotem.Q += ReflectionUtil69.R(var19_14, WatermarkWidget, 4, false, 4, null);
                MovementEngine.v.q((char)var14_10, (short)var15_11, var16_12);
                if (var21_16 == null) break block43;
lbl196:
                // WatermarkWidget sources

                8464545586473352770L ^ var2_2;
                5698192943447456228L ^ var2_2;
                EntityUtil17.G(var23_17.I(), 40, var9_7, SlotActionType.SWAP, false, 8, var10_8, null);
                5801965592866970337L ^ var2_2;
                LambdaFn01.K(LambdaFn01.V, ReflectionUtil69.R(var19_14, WatermarkWidget, 4, false, 4, null), (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, b(), ()V)(), 6, var17_13, null);
                LegitTotem.q = 0;
            }
            catch (NumberFormatException v24) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final SearchInvResult j(long var1Fixall) {
        block29: {
            block20: {
                block27: {
                    block28: {
                        EnumHolder135 = var1Fixall = LegitTotem.b ^ var1Fixall;
                        Proxy = EnumHolder135 ^ 11257138584763L;
                        var3_2 = (int)(Proxy >>> 48);
                        var4_3 = (int)(Proxy << 16 >>> 48);
                        var5_4 = (int)(Proxy << 32 >>> 32);
                        var6_5 = EnumHolder135 ^ 138870884024454L;
                        var9_6 = new ArrayList<E>();
                        var8_8 = ReflectionInterop.a("A", (long)8062995672512021599L, (long)var1Fixall);
                        for (var10_7 = LegitTotem.c("q", (int)6282, (long)(5003660612425265076L ^ var1Fixall)); -1 < var10_7; --var10_7) {
                            block26: {
                                block25: {
                                    block24: {
                                        block23: {
                                            block22: {
                                                block21: {
                                                    try {
                                                        try {
                                                            try {
                                                                ShaderManager = (short)var3_2;
                                                                while (true) {
                                                                    Internal36 /* !! */  = Mc.H((short)ShaderManager, (short)((short)var4_3), (int)var5_4).player;
                                                                    if (var8_8 != null) break block20;
                                                                    ReflectionUtil156 = Internal36 /* !! */ ;
                                                                    if (Internal36 /* !! */  == null) break block21;
                                                                    break;
                                                                }
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if ((ReflectionUtil156 = ReflectionUtil156.getInventory()) == null) break block21;
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ReflectionUtil157 = ReflectionUtil156.getStack((int)var10_7);
                                                        break block22;
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ReflectionUtil157 = null;
                                            }
                                            var11_9 = ReflectionUtil157;
                                            try {
                                                try {
                                                    if (var8_8 != null || (ItemUtil10 = var11_9) == null) break block23;
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                                v11 = ItemUtil10.getItem();
                                                break block24;
                                            }
                                            catch (NumberFormatException v12) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v11 = null;
                                    }
                                    try {
                                        try {
                                            if (!Intrinsics.areEqual(v11, Items.TOTEM_OF_UNDYING)) continue;
                                            v13 = var9_6;
                                            v14 = v15;
                                            v16 = v15;
                                            if (var10_7 >= LegitTotem.c("q", (int)26052, (long)(4523409799712199420L ^ var1Fixall))) break block25;
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                        v18 = var10_7 + LegitTotem.c("q", (int)10800, (long)(4449721347815709965L ^ var1Fixall));
                                        break block26;
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v18 = var10_7;
                            }
                            v14((int)v18, true, var6_5, var11_9);
                            v13.add(v16);
                            if (var8_8 == null) continue;
                        }
                        try {
                            ShaderManager = ((Collection)var9_6).isEmpty();
                            if (var1Fixall <= 0L) ** continue;
                            if (var8_8 != null) break block27;
                            if (ShaderManager != 0) break block28;
                        }
                        catch (NumberFormatException v20) {
                            throw new NumberFormatException();
                        }
                        v21 = true;
                        break block27;
                    }
                    v21 = false;
                }
                try {
                    if (!v21) break block29;
                    Internal36 /* !! */  = CollectionsKt.random(var9_6, Random.Default);
                }
                catch (NumberFormatException v22) {
                    throw new NumberFormatException();
                }
            }
            return (SearchInvResult)Internal36 /* !! */ ;
        }
        return SearchInvResult.O.m();
    }

    private static final void b() {
        long l10;
        long l11 = l10 = b ^ 0x12823D57D76DL;
        long l12 = l11 ^ 0x3D5E66D2AACBL;
        long l13 = l11 ^ 0x4EE4EB0ACDBFL;
        long l14 = l11 ^ 0x6C7661F7BD6CL;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        Mc.f(l13).closeScreen();
        Mc.f(l13).closeHandledScreen();
        Mc.H((short)n10, (short)n11, n12).setScreen(null);
        MovementEngine.v.B(l12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LegitTotem.b = KeyCombiner.a(1685659045872326509L, 7429586924133587948L, MethodHandles.lookup().lookupClass()).a(230321465291124L);
                    var20 = LegitTotem.b ^ 19746145969475L;
                    var22Fixall = var20 ^ 60163049070411L;
                    LegitTotem.f = new HashMap<K, V>(13);
                    var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var20 >>> 56);
                    for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                    }
                    var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var18_4 = new String[WatermarkWidget];
                    var16_5 = 0;
                    var15_6 = "\u00c8\u00b44\u0016\u00ea8\u009a#\u009c\u00a8\u00e4\u00b8\u00c2\u0091\u00e7\u00ed\u00fc\u00a9\u00a9\u0087\u00e7A\u001d`Z\u0083\u0096}\u00f8\u00a0:\u00b2p\u00a4\u00e9\u00d3Y\u00bfQ\u00b4k\u0014:\u0000\u00dd\u0087\u00c5\u00e6}\u000b\u00b3\u00c2ya'\u008f\u00ac\u0089N\u00e4\u00ca\u00bb\u00d7g\u00f1=(\u0087d\u00d4\u00db\u0080\u0097\u00a2G\u00b9\u00be\u00daA\u00cb\u0088\u000e`\u00c5\u0099;\u00f3\u0000\u00ed\u00efJmm\"O\u00e4\u00bd\u00f7\u009a\u00e4\u00fe\u009f\u00efK\u009c\u00d0];\u00d2b\u00ce\u0085\u00ca>H\u00b2f\u00e0\u00d5\u009b\u00888\u00cd\u009bw\u00df\u00ceP\u0096\u00ca\u00c7\u00e9\u0085\u007f\u00ad<\u009ej\u00aaz\u00f6\u00ed\u00ef$/";
                    var17_7 = "\u00c8\u00b44\u0016\u00ea8\u009a#\u009c\u00a8\u00e4\u00b8\u00c2\u0091\u00e7\u00ed\u00fc\u00a9\u00a9\u0087\u00e7A\u001d`Z\u0083\u0096}\u00f8\u00a0:\u00b2p\u00a4\u00e9\u00d3Y\u00bfQ\u00b4k\u0014:\u0000\u00dd\u0087\u00c5\u00e6}\u000b\u00b3\u00c2ya'\u008f\u00ac\u0089N\u00e4\u00ca\u00bb\u00d7g\u00f1=(\u0087d\u00d4\u00db\u0080\u0097\u00a2G\u00b9\u00be\u00daA\u00cb\u0088\u000e`\u00c5\u0099;\u00f3\u0000\u00ed\u00efJmm\"O\u00e4\u00bd\u00f7\u009a\u00e4\u00fe\u009f\u00efK\u009c\u00d0];\u00d2b\u00ce\u0085\u00ca>H\u00b2f\u00e0\u00d5\u009b\u00888\u00cd\u009bw\u00df\u00ceP\u0096\u00ca\u00c7\u00e9\u0085\u007f\u00ad<\u009ej\u00aaz\u00f6\u00ed\u00ef$/".length();
                    var14_8 = 32;
                    var13_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl24:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = LegitTotem.b(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(Internal36, Internal36 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                LegitTotem.c = var18_4;
                LegitTotem.e = new String[WatermarkWidget];
                LegitTotem.k = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[10];
                var3_14 = 0;
                var4_15 = "\u0015\u00c7\u00a7\u00f7\u00ce\u00b4\u00ec\u0002u\u0088\u00db\u00f1.M\u00df3^\u00ae\u0014\u000e\u00ff\u0010\u00f9Tb\u00c7U\u00d8\u0016\u00b6$xU\u00ec\u0001>\u0083\u0092\u00a1\u00aa\u0085\\\u0016\u0015p\u0006e\u0089\u0084\u00d5q\u00a0?\u00dd\u00ce1\u00e7\u00eb\u00d0\u001c+>\u008a\u00f1";
                var5_16 = "\u0015\u00c7\u00a7\u00f7\u00ce\u00b4\u00ec\u0002u\u0088\u00db\u00f1.M\u00df3^\u00ae\u0014\u000e\u00ff\u0010\u00f9Tb\u00c7U\u00d8\u0016\u00b6$xU\u00ec\u0001>\u0083\u0092\u00a1\u00aa\u0085\\\u0016\u0015p\u0006e\u0089\u0084\u00d5q\u00a0?\u00dd\u00ce1\u00e7\u00eb\u00d0\u001c+>\u008a\u00f1".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_13;
                    RenderUtil08 = var3_14++;
                    ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl60:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "u\u00ba\u0018\u001c\u0081\u001c\u00e6\u00e2\u00a4cHl\u001fd\u00ddQ";
                    var5_16 = "u\u00ba\u0018\u001c\u0081\u001c\u00e6\u00e2\u00a4cHl\u001fd\u00ddQ".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_13;
                        RenderUtil08 = var3_14++;
                        ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_17 < var5_16) ** continue;
                    break block14;
                    break;
                }
            }
            var8_19 = ItemUtil10;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl86:
                // 1 sources

                ** continue;
            }
        }
        LegitTotem.g = var6_13;
        LegitTotem.i = new Integer[10];
        LegitTotem.d = new LegitTotem(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x699D;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LegitTotem", exception);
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
            LegitTotem.e[n11] = LegitTotem.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LegitTotem.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LegitTotem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x595D;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/LegitTotem", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LegitTotem.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LegitTotem.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LegitTotem" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LegitTotem.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LegitTotem.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

