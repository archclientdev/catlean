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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.PlayerHolder;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class PlayerListWidget
extends WidgetBase {
    @NotNull
    public static final PlayerListWidget X;
    @NotNull
    private static final List t;
    @NotNull
    private static final ClickGuiState R;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;

    private PlayerListWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x53D8F60DA91EL;
        long cfr_ignored_0 = 0x288B15AB5AB38965L ^ l10;
        super("player-list-widget", l11);
    }

    @NotNull
    public final List J() {
        return t;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block80: {
            block77: {
                block75: {
                    block76: {
                        block74: {
                            block72: {
                                block73: {
                                    block70: {
                                        block71: {
                                            block66: {
                                                block67: {
                                                    block61: {
                                                        block58: {
                                                            EnumHolder135 = a;
                                                            Proxy = EnumHolder135 ^ 84653731035517L;
                                                            var4_3 = (int)(Proxy >>> 32);
                                                            var5_4 = (int)(Proxy << 32 >>> 40);
                                                            var6_5 = (int)(Proxy << 56 >>> 56);
                                                            var7_6 = EnumHolder135 ^ 40368169918069L;
                                                            ShaderManager = EnumHolder135 ^ 38943131672585L;
                                                            var9_7 = (int)(ShaderManager >>> 48);
                                                            var10_8 = (int)(ShaderManager << 16 >>> 32);
                                                            var11_9 = (int)(ShaderManager << 48 >>> 48);
                                                            var12_10 = EnumHolder135 ^ 47036540829465L;
                                                            Internal36 = EnumHolder135 ^ 107625437959535L;
                                                            var14_11 = (int)(Internal36 >>> 48);
                                                            var15_12 = (int)(Internal36 << 16 >>> 48);
                                                            var16_13 = (int)(Internal36 << 32 >>> 32);
                                                            ReflectionUtil156 = EnumHolder135 ^ 132787221032835L;
                                                            var17_14 = (int)(ReflectionUtil156 >>> 32);
                                                            var18_15 = ReflectionUtil156 << 32 >>> 32;
                                                            var20_16 = EnumHolder135 ^ 9805302227552L;
                                                            EnumHolder136 = EnumHolder135 ^ 27461709823315L;
                                                            var22_17 = (int)(EnumHolder136 >>> 32);
                                                            var23_18 = (int)(EnumHolder136 << 32 >>> 32);
                                                            EnumHolder137 = EnumHolder135 ^ 66654444820799L;
                                                            var24_19 = (int)(EnumHolder137 >>> 56);
                                                            var25_20 = EnumHolder137 << 8 >>> 8;
                                                            var27_21 = EnumHolder135 ^ 102603779891267L;
                                                            var29_22 = EnumHolder135 ^ 70128385094691L;
                                                            var31_23 = EnumHolder135 ^ 9647929297545L;
                                                            var33_24 = EnumHolder135 ^ 132635667492237L;
                                                            var35_25 = EnumHolder135 ^ 9824769933594L;
                                                            Intrinsics.checkNotNullParameter(context, (String)PlayerListWidget.b("d", (int)2967, (long)(5566312585212306773L ^ a)));
                                                            ReflectionUtil157 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                                            RenderUtil08 = Mc.i((char)var9_7, var10_8, (short)var11_9).getPlayers();
                                                            Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)PlayerListWidget.b("d", (int)8769, (long)(4553012440804756620L ^ a)));
                                                            var39_26 = RenderUtil08;
                                                            var40_28 = false;
                                                            var41_31 = var39_26;
                                                            var42_33 = new ArrayList<E>();
                                                            var43_38 = false;
                                                            var37_44 = ReflectionUtil157;
                                                            var44_45 /* !! */  = var41_31.iterator();
                                                            block40: while (var44_45 /* !! */ .hasNext()) {
                                                                ItemUtil10 = var44_45 /* !! */ ;
                                                                if (a > 0L) {
                                                                    if (var37_44 != null) break block58;
                                                                    ItemUtil10 = ItemUtil10.next();
                                                                }
                                                                do {
                                                                    block59: {
                                                                        block60: {
                                                                            var45_48 = ItemUtil10;
                                                                            var46_50 = (AbstractClientPlayerEntity)var45_48;
                                                                            var47_54 = false;
                                                                            try {
                                                                                v10 = Intrinsics.areEqual(var46_50, Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).player);
                                                                                if (var37_44 != null) break block59;
                                                                                if (v10) break block60;
                                                                            }
                                                                            catch (NumberFormatException v11) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v10 = true;
                                                                            break block59;
                                                                        }
                                                                        v10 = false;
                                                                    }
                                                                    if (!v10) continue block40;
                                                                    var42_33.add(var45_48);
                                                                    if (var37_44 == null) continue block40;
                                                                    ItemUtil10 = (List)var42_33;
                                                                } while (a < 0L);
                                                            }
                                                            v12 = var38_55 = ItemUtil10.iterator();
                                                        }
                                                        block42: while (var38_55.hasNext()) {
                                                            v13 /* !! */  = var38_55.next();
                                                            do {
                                                                block65: {
                                                                    block64: {
                                                                        block62: {
                                                                            block63: {
                                                                                var39_26 = (AbstractClientPlayerEntity)v13 /* !! */ ;
                                                                                var41_31 = PlayerListWidget.t;
                                                                                var42_34 = false;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v14 = var41_31;
                                                                                                    v15 = var37_44;
                                                                                                    if (a >= 0L) {
                                                                                                        if (v15 != null) break block61;
                                                                                                        v15 = var37_44;
                                                                                                    }
                                                                                                    if (v15 != null) break block62;
                                                                                                }
                                                                                                catch (NumberFormatException v16) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                if (!(v14 instanceof Collection)) break block63;
                                                                                            }
                                                                                            catch (NumberFormatException v17) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v18 = (Collection)var41_31;
                                                                                            if (var37_44 != null) break block62;
                                                                                        }
                                                                                        catch (NumberFormatException v19) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (!v18.isEmpty()) break block63;
                                                                                    }
                                                                                    catch (NumberFormatException v20) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v21 = true;
                                                                                    break block64;
                                                                                }
                                                                                catch (NumberFormatException v22) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v18 = var41_31;
                                                                        }
                                                                        for (Iterator<T> var44_45 : v18) {
                                                                            var45_48 = (PlayerHolder)var44_45 /* !! */ ;
                                                                            var46_51 = false;
                                                                            v23 = Intrinsics.areEqual(var45_48.Q(), var39_26);
                                                                            while (v23) {
                                                                                v23 = false;
                                                                                if (a <= 0L || var37_44 != null) continue;
                                                                                break block64;
                                                                            }
                                                                        }
                                                                        v21 = true;
                                                                    }
                                                                    var40_28 = v21;
                                                                    try {
                                                                        if (a <= 0L) break block65;
                                                                        v24 = var40_28;
                                                                        if (var37_44 != null) break block65;
                                                                        if (!v24) continue block42;
                                                                    }
                                                                    catch (NumberFormatException v25) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    Intrinsics.checkNotNull(var39_26);
                                                                    v24 = PlayerListWidget.t.add(new PlayerHolder((PlayerEntity)var39_26, null, false, (int)PlayerListWidget.d("i", (int)17522, (long)(9040432874912497242L ^ a)), null, var33_24));
                                                                }
                                                                if (var37_44 == null) continue block42;
                                                                v13 /* !! */  = PlayerListWidget.t;
                                                            } while (a <= 0L);
                                                        }
                                                        v14 = v13 /* !! */ ;
                                                    }
                                                    var38_55 = v14;
                                                    var39_27 = false;
                                                    var40_29 = var38_55;
                                                    var41_31 = new ArrayList<E>();
                                                    var42_35 = false;
                                                    var43_40 = var40_29.iterator();
                                                    block46: while (var43_40.hasNext()) {
                                                        var44_45 /* !! */  = var43_40.next();
lbl169:
                                                        // WatermarkWidget sources

                                                        while (true) {
                                                            block68: {
                                                                block69: {
                                                                    var45_48 = (PlayerHolder)var44_45 /* !! */ ;
                                                                    var46_52 = false;
                                                                    try {
                                                                        try {
                                                                            v26 = Mc.i((char)var9_7, var10_8, (short)var11_9).getPlayers();
                                                                            Intrinsics.checkNotNullExpressionValue(v26, (String)PlayerListWidget.b("d", (int)16308, (long)(6101061035685745010L ^ a)));
                                                                            v27 = v26;
                                                                            if (a < 0L) break block66;
                                                                            v28 = CollectionsKt.contains(v27, var45_48.Q());
                                                                            if (var37_44 != null) break block67;
                                                                            if (var37_44 != null) break block68;
                                                                        }
                                                                        catch (NumberFormatException v29) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (v28) break block69;
                                                                    }
                                                                    catch (NumberFormatException v30) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v31 = true;
                                                                    break block68;
                                                                }
                                                                v31 = false;
                                                            }
                                                            if (!v31) continue block46;
                                                            var41_31.add(var44_45 /* !! */ );
                                                            if (var37_44 == null) continue block46;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    var38_55 = (List)var41_31;
                                                    ** while (a < 0L)
lbl206:
                                                    // 1 sources

                                                    v28 = false;
                                                }
                                                var39_27 = v28;
                                                v27 = var38_55;
                                            }
                                            block48: for (Iterable<Object> var41_31 : v27) {
                                                var42_36 = (PlayerHolder)var41_31;
                                                v32 = 0;
                                                if (a < 0L) break block70;
                                                var43_41 = v32;
                                                try {
                                                    var42_36.f(true);
                                                    while (var37_44 == null) {
                                                        if (var37_44 == null) continue block48;
                                                        if (a < 0L) continue;
                                                        break block48;
                                                    }
                                                    break block71;
                                                }
                                                catch (NumberFormatException v33) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            PlayerListWidget.t.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, R(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<PlayerHolder, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, D(su.catlean.PlayerHolder ), (Lsu/catlean/PlayerHolder;)Ljava/lang/Boolean;)()));
                                        }
                                        v32 = 13471;
                                    }
                                    var38_55 = PlayerListWidget.b("d", (int)v32, (long)(1383162446582684251L ^ a));
                                    try {
                                        cfr_temp_0 = this.Q(var12_10) - (float)this.d((byte)var24_19, var25_20) / WatermarkWidget.0f;
                                        v34 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                        if (var37_44 != null) break block72;
                                        if (v34 <= 0) break block73;
                                    }
                                    catch (NumberFormatException v35) {
                                        throw new NumberFormatException();
                                    }
                                    v34 = (float)true;
                                    break block72;
                                }
                                v34 = (float)false;
                            }
                            var39_27 = v34;
                            try {
                                try {
                                    v36 = PlayerListWidget.R;
                                    v37 = PlayerListWidget.t.isEmpty();
                                    v38 = var37_44;
                                    if (a > 0L) {
                                        if (v38 != null) break block74;
                                        if (!v37) break block75;
                                    }
                                    ** GOTO lbl275
                                }
                                catch (NumberFormatException v39) {
                                    throw new NumberFormatException();
                                }
                                v37 = Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).currentScreen instanceof ChatScreen;
                            }
                            catch (NumberFormatException v40) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (a < 0L) break block76;
                                v38 = var37_44;
lbl275:
                                // WatermarkWidget sources

                                if (v38 != null) break block76;
                                if (v37) break block75;
                            }
                            catch (NumberFormatException v41) {
                                throw new NumberFormatException();
                            }
                            v37 = Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).currentScreen instanceof WidgetEditorScreen;
                        }
                        catch (NumberFormatException v42) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (v37) break block75;
                        v43 = 0.0f;
                        break block77;
                    }
                    catch (NumberFormatException v44) {
                        throw new NumberFormatException();
                    }
                }
                v43 = 1.0f;
            }
            v36.j(v43, var27_21);
            this.G(context, (String)var38_55, var22_17, var23_18, PlayerListWidget.R.a(), var39_27);
            var40_30 = 17.0f;
            var41_32 = ReflectionUtil61.D(var20_16).e(var31_23, (String)var38_55) + 24.0f;
            var42_37 = PlayerListWidget.t.iterator();
            block50: while (var42_37.hasNext()) {
                v45 /* !! */  = var42_37.next();
                do {
                    block78: {
                        block79: {
                            var43_42 = (PlayerHolder)v45 /* !! */ ;
                            var44_46 = ReflectionUtil61.D(var20_16).e(var31_23, var43_42.N(var17_14, var18_15));
                            try {
                                try {
                                    v46 = var44_46 + 13.0f;
                                    if (a < 0L) break block78;
                                    v47 = var41_32;
                                    if (var37_44 != null) break block79;
                                    cfr_tempFixall = v46 - v47;
                                    v48 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                    if (var37_44 == null) {
                                    }
                                    ** GOTO lbl343
                                }
                                catch (NumberFormatException v49) {
                                    throw new NumberFormatException();
                                }
                                if (v48 <= 0) continue block50;
                            }
                            catch (NumberFormatException v50) {
                                throw new NumberFormatException();
                            }
                            v51 = var44_46;
                            v47 = 13.0f;
                        }
                        v46 = var41_32 = v51 + v47;
                    }
                    if (var37_44 == null) continue block50;
                    v45 /* !! */  = PlayerListWidget.t.iterator();
                } while (a <= 0L);
            }
            var42_37 = v45 /* !! */ ;
            do {
                block82: {
                    block81: {
                        v48 = var42_37.hasNext();
lbl343:
                        // WatermarkWidget sources

                        if (v48 == 0) break;
                        var43_43 = (PlayerHolder)var42_37.next();
                        var44_47 = ReflectionUtil61.D(var20_16).e(var31_23, var43_43.N(var17_14, var18_15));
                        try {
                            try {
                                if (var37_44 != null) break block80;
                                if (!var39_27) break block81;
                            }
                            catch (NumberFormatException v52) {
                                throw new NumberFormatException();
                            }
                            v53 = this.Q(var12_10) - (1.0f - var43_43.k().a()) * (float)PlayerListWidget.d("i", (int)17562, (long)(4131414031128411824L ^ a)) - (var44_47 + (float)false + 13.0f - var41_32);
                            break block82;
                        }
                        catch (NumberFormatException v54) {
                            throw new NumberFormatException();
                        }
                    }
                    v53 = this.Q(var12_10) - (1.0f - var43_43.k().a()) * (float)PlayerListWidget.d("i", (int)22918, (long)(9213627258497508265L ^ a));
                }
                var45_49 = v53;
                v55 = this;
                v56 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v56, (String)PlayerListWidget.b("d", (int)6402, (long)(7761257193463789515L ^ a)));
                WidgetBase.x(v55, v56, var45_49, var35_25, this.b(var7_6) + var40_30, var44_47 + 21.0f, 13.0f, var43_43.k().a(), false, (int)PlayerListWidget.d("i", (int)28495, (long)(2069458899052598628L ^ a)), null);
                var46_53 = var40_30;
                this.Y(context, var43_43.N(var17_14, var18_15), var4_3, var5_4, var45_49 + 3.0f, this.b(var7_6) + var46_53 + 1.0f, RenderUtil.E.e(var29_22, ColorPalette.I.M(), var43_43.k().a()), (byte)var6_5);
                v57 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v57, (String)PlayerListWidget.b("d", (int)6402, (long)(7761257193463789515L ^ a)));
                this.k(v57, var45_49 + var44_47 + 6.0f, this.b(var7_6) + WatermarkWidget.0f + var46_53, var43_43.k().a() * 0.27f);
                var40_30 += 14.0f * var43_43.k().a();
            } while (var37_44 == null);
            this.Z(var41_32, var40_30 - WatermarkWidget.0f);
            if (a > 0L) {
                // empty if block
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void O(@NotNull DrawContext context, long a) {
        block12: {
            block13: {
                EnumHolder135 = a;
                var4_3 = EnumHolder135 ^ 92054398390760L;
                var6_4 = EnumHolder135 ^ 103115379732612L;
                var8_5 = EnumHolder135 ^ 80023539268542L;
                Proxy = EnumHolder135 ^ 17364703322142L;
                var10_6 = (int)(Proxy >>> 32);
                var11_7 = Proxy << 32 >>> 32;
                var13_8 = EnumHolder135 ^ 140504263869716L;
                var15_9 = EnumHolder135 ^ 140622033104381L;
                ShaderManager = EnumHolder135 ^ 83085426906786L;
                var17_10 = (int)(ShaderManager >>> 56);
                var18_11 = ShaderManager << 8 >>> 8;
                var20_12 = EnumHolder135 ^ 4636460046302L;
                Internal36 = ReflectionInterop.a("A", (long)2937851112072059261L, (long)a);
                Intrinsics.checkNotNullParameter(context, (String)PlayerListWidget.b("d", (int)1237, (long)(8455754806680020355L ^ a)));
                var22_13 = Internal36;
                var23_14 = PlayerListWidget.b("d", (int)15020, (long)(1298725011388029938L ^ a));
                try {
                    cfr_temp_0 = this.Q(var6_4) - (float)this.d((byte)var17_10, var18_11) / WatermarkWidget.0f;
                    ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    if (var22_13 != null) break block12;
                    if (ReflectionUtil156 <= 0) break block13;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
                ReflectionUtil156 = (float)true;
                break block12;
            }
            ReflectionUtil156 = (float)false;
        }
        var24_15 = ReflectionUtil156;
        var25_16 = 17.0f;
        var26_17 = ReflectionUtil61.D(var15_9).e(var13_8, (String)var23_14) + 24.0f;
        var27_18 = PlayerListWidget.t.iterator();
        block8: while (var27_18.hasNext()) {
            EnumHolder137 /* !! */  = var27_18.next();
            do {
                block14: {
                    block15: {
                        var28_19 = (PlayerHolder)EnumHolder137 /* !! */ ;
                        var29_20 = ReflectionUtil61.D(var15_9).e(var13_8, var28_19.N(var10_6, var11_7));
                        try {
                            try {
                                ReflectionUtil157 = var29_20 + 13.0f;
                                if (a < 0L) break block14;
                                RenderUtil08 = var26_17;
                                if (var22_13 != null) break block15;
                                cfr_tempFixall = ReflectionUtil157 - RenderUtil08;
                                ItemUtil10 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                if (var22_13 == null) {
                                }
                                ** GOTO lbl78
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                            if (ItemUtil10 <= 0) continue block8;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                        v12 = var29_20;
                        RenderUtil08 = 13.0f;
                    }
                    ReflectionUtil157 = var26_17 = v12 + RenderUtil08;
                }
                if (var22_13 == null) continue block8;
                EnumHolder137 /* !! */  = PlayerListWidget.t.iterator();
            } while (a <= 0L);
        }
        var27_18 = EnumHolder137 /* !! */ ;
        do {
            ItemUtil10 = var27_18.hasNext();
lbl78:
            // WatermarkWidget sources

            if (ItemUtil10 == 0) break;
            var28_19 = (PlayerHolder)var27_18.next();
            var29_20 = ReflectionUtil61.D(var15_9).e(var13_8, var28_19.N(var10_6, var11_7));
            try {
                v13 = var24_15 != false ? this.Q(var6_4) - (1.0f - var28_19.k().a()) * (float)PlayerListWidget.d("i", (int)12567, (long)(7804347638796289190L ^ a)) - (var29_20 + (float)false + 13.0f - var26_17) : this.Q(var6_4) - (1.0f - var28_19.k().a()) * (float)PlayerListWidget.d("i", (int)7525, (long)(3321488155354015957L ^ a));
            }
            catch (NumberFormatException v14) {
                throw new NumberFormatException();
            }
            var30_21 = v13;
            var31_22 = var25_16;
            v15 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v15, (String)PlayerListWidget.b("d", (int)10019, (long)(2111221587029837424L ^ a)));
            v16 = (Matrix3x2f)v15;
            v17 = var28_19.Q();
            Intrinsics.checkNotNull(v17, (String)PlayerListWidget.b("d", (int)26001, (long)(3884196272474883277L ^ a)));
            v18 = ((AbstractClientPlayerEntity)v17).getSkin().body().texturePath();
            Intrinsics.checkNotNullExpressionValue(v18, (String)PlayerListWidget.b("d", (int)31694, (long)(3171481085511080603L ^ a)));
            v19 = this.b(var4_3) + WatermarkWidget.5f + var31_22;
            v20 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v20, (String)PlayerListWidget.b("d", (int)24970, (long)(4113651470856814800L ^ a)));
            RenderUtil.M(RenderUtil.E, v16, v18, var30_21 + var29_20 + 10.0f, v19, 8.0f, 8.0f, RenderUtil.E.e(var8_5, v20, var28_19.k().a()), null, null, null, 0.125f, 0.125f, 0.25f, var20_12, 0.25f, false, (int)PlayerListWidget.d("i", (int)9197, (long)(4826386647470544473L ^ a)), null);
            v21 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v21, (String)PlayerListWidget.b("d", (int)6402, (long)(7761374807421122646L ^ a)));
            v22 = (Matrix3x2f)v21;
            v23 = ((AbstractClientPlayerEntity)var28_19.Q()).getSkin().body().texturePath();
            Intrinsics.checkNotNullExpressionValue(v23, (String)PlayerListWidget.b("d", (int)11092, (long)(8330168893958375942L ^ a)));
            v24 = this.b(var4_3) + 1.5f + var31_22;
            v25 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(v25, (String)PlayerListWidget.b("d", (int)10033, (long)(8310252775527401065L ^ a)));
            RenderUtil.M(RenderUtil.E, v22, v23, var30_21 + var29_20 + 9.0f, v24, 10.0f, 10.0f, RenderUtil.E.e(var8_5, v25, var28_19.k().a()), null, null, null, 0.625f, 0.125f, 0.75f, var20_12, 0.25f, false, (int)PlayerListWidget.d("i", (int)30800, (long)(5981800708875210211L ^ a)), null);
            var25_16 += 14.0f * var28_19.k().a();
        } while (var22_13 == null);
    }

    private static final boolean D(PlayerHolder d12) {
        int n10;
        block10: {
            block9: {
                CallSite callSite;
                block8: {
                    float f10;
                    ClickGuiState aa2;
                    long l10 = c ^ 0x658E02E2E609L;
                    long l11 = l10 ^ 0x54DFDB5DE5CL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)6433241529996798207L, (long)l10);
                    long cfr_ignoredFixall = 0x599D018F0570AC05L ^ l10;
                    Intrinsics.checkNotNullParameter(d12, "it");
                    callSite = callSite2;
                    try {
                        aa2 = d12.k();
                        f10 = d12.b() ? 0.0f : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            aa2.j(f10, l11);
                            n10 = d12.b();
                            if (callSite != null) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        float f11 = d12.k().a() - 0.0f;
                        n10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite != null) break block10;
                    if (n10 > 0) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block10;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean R(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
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
                            PlayerListWidget.c = KeyCombiner.a(7526091677389679608L, 3125062501101706339L, MethodHandles.lookup().lookupClass()).a(256070029602921L);
                            EnumHolder135 = var27 = PlayerListWidget.c ^ 36810850169325L;
                            var29Fixall = EnumHolder135 ^ 124647786456287L;
                            Proxy = EnumHolder135 ^ 140073522586347L;
                            var31_2 = (int)(Proxy >>> 48);
                            var32_3 = (int)(Proxy << 16 >>> 48);
                            var33_4 = (int)(Proxy << 32 >>> 32);
                            PlayerListWidget.i = new HashMap<K, V>(13);
                            var18_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ShaderManager = SecretKeyFactory.getInstance("DES");
                            Internal36 = new byte[8];
                            ReflectionUtil156 = Internal36;
                            Internal36[0] = (byte)(var27 >>> 56);
                            for (var19_6 = 1; var19_6 < 8; ++var19_6) {
                                ReflectionUtil156 = ReflectionUtil156;
                                ReflectionUtil156[var19_6] = (byte)(var27 << var19_6 * 8 >>> 56);
                            }
                            var18_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                            var25_7 = new String[15];
                            var23_8 = 0;
                            var22_9 = "|\u0005\u009a\u0013\u00c5\u00eb\u0011Uf8,T\u00d7\u009e7\u00bc\u0004U\u00b5\u0086\u001e2\u00e3\u00a8\u001c\u00d75\u00daw\u00e4\u00b5\u00c2tY\u0007\u00e5\u00aa\u00fc\u00ed\u0010\u0018'\u008eF4I\u00ee\u00b6\u0091\u0088a),\u0011\u008e\u00985\u001d9~wCT\u00cb^ \u0012&A`}m\u00acL\u00c4\u00b3\t`\u00ad'WatermarkWidget\u00ee\u0002\u009b\u00b0CO\u00e6\u0007t\u0095m\u007fAW\u00ae,\u00d7\u0010(\u001ea\u00da\u00d2EK\u00c5\u0016-\u0086\u0093\u001c\u00ceu<\u0010\u0091k\r\u00ff\u00cc\u00ed\u00a18A\u0084\u009f\u00f3v1\u00b3C(\u0010\u00f6\u001c\u00a8\u00e2V\u00ef\u001dS\u0001\u00a7G2\u00ab\u00d1\u00a52.f\u009a\u0094\u00e9\u0097\u00ae\u00a9\u0000v\u00acT\u00d1XJ\u000e\u0010\u00c8\u00fbW\u0003\u00ce\u00b4 \u0088\u00af\u0019m\u00bd\u00e1vD\u0000Z\u0082\u0080p\u009eB1p\u00f0\u00a4@\u00ad\u001a\\o\u00eb\u00a5F8\u00d1\u00ee\u00ab\r0D\u0081\u00ee\u008d3\u00b1\u00ab\u00f1\u00da\u0091\u00cb\u00fc\u00f1N\r\u0018\u00ce\u0080\u0094\\QJ\u009d\u00d7\u00fb\u00b6.\u00b4>wEw\u00df\u00c7\u001e\u00f4\u008fn\\\u00d5\u007fJA\u0007\u0018\u0019\u00e1<\u00102\u00e35z\u0099\PlayerListWidget!\u00e9\u00bb\u0081s\u00e6\u00ef\u00d1\u009e \u00bdC\u00ea\u00ef\u0015\u00efy\u0001e{a\u00c6\u00ef\u00b5\u00ffB\u00ac\u0010\u001a\u008f\u0085&\u00c2\u00cdi\u00a1)9\\\u00ce\u00893\u0010@\u00e4\u000f\u00a6\u0082\u00f2RO\u000b\u0087\u00ca\u00c6\u00c3J\u00f5)\u00107\u00e4?\u00fcw4\u0089\u0000\u009fTk\u00c15tD\u0081\u0010\u00adn\u00b5\u0016+\u00e4Q\u00c3_\u00be75D+\u00dd\u000e";
                            var24_10 = "|\u0005\u009a\u0013\u00c5\u00eb\u0011Uf8,T\u00d7\u009e7\u00bc\u0004U\u00b5\u0086\u001e2\u00e3\u00a8\u001c\u00d75\u00daw\u00e4\u00b5\u00c2tY\u0007\u00e5\u00aa\u00fc\u00ed\u0010\u0018'\u008eF4I\u00ee\u00b6\u0091\u0088a),\u0011\u008e\u00985\u001d9~wCT\u00cb^ \u0012&A`}m\u00acL\u00c4\u00b3\t`\u00ad'WatermarkWidget\u00ee\u0002\u009b\u00b0CO\u00e6\u0007t\u0095m\u007fAW\u00ae,\u00d7\u0010(\u001ea\u00da\u00d2EK\u00c5\u0016-\u0086\u0093\u001c\u00ceu<\u0010\u0091k\r\u00ff\u00cc\u00ed\u00a18A\u0084\u009f\u00f3v1\u00b3C(\u0010\u00f6\u001c\u00a8\u00e2V\u00ef\u001dS\u0001\u00a7G2\u00ab\u00d1\u00a52.f\u009a\u0094\u00e9\u0097\u00ae\u00a9\u0000v\u00acT\u00d1XJ\u000e\u0010\u00c8\u00fbW\u0003\u00ce\u00b4 \u0088\u00af\u0019m\u00bd\u00e1vD\u0000Z\u0082\u0080p\u009eB1p\u00f0\u00a4@\u00ad\u001a\\o\u00eb\u00a5F8\u00d1\u00ee\u00ab\r0D\u0081\u00ee\u008d3\u00b1\u00ab\u00f1\u00da\u0091\u00cb\u00fc\u00f1N\r\u0018\u00ce\u0080\u0094\\QJ\u009d\u00d7\u00fb\u00b6.\u00b4>wEw\u00df\u00c7\u001e\u00f4\u008fn\\\u00d5\u007fJA\u0007\u0018\u0019\u00e1<\u00102\u00e35z\u0099\PlayerListWidget!\u00e9\u00bb\u0081s\u00e6\u00ef\u00d1\u009e \u00bdC\u00ea\u00ef\u0015\u00efy\u0001e{a\u00c6\u00ef\u00b5\u00ffB\u00ac\u0010\u001a\u008f\u0085&\u00c2\u00cdi\u00a1)9\\\u00ce\u00893\u0010@\u00e4\u000f\u00a6\u0082\u00f2RO\u000b\u0087\u00ca\u00c6\u00c3J\u00f5)\u00107\u00e4?\u00fcw4\u0089\u0000\u009fTk\u00c15tD\u0081\u0010\u00adn\u00b5\u0016+\u00e4Q\u00c3_\u00be75D+\u00dd\u000e".length();
                            var21_11 = 40;
                            var20_12 = -1;
lbl27:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder136 = ++var20_12;
                                EnumHolder137 = var22_9.substring(EnumHolder136, EnumHolder136 + var21_11);
                                ReflectionUtil157 = -1;
                                break block20;
                                break;
                            }
lbl32:
                            // 1 sources

                            while (true) {
                                var25_7[var23_8++] = PlayerListWidget.b(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                var22_9 = "\u00f0\u0098\u00c0(\u00b6b~\u00adF\u00d4IhTg\u001d\u00ea\u0088Kp\u00e5\u00a2\u0011{\u00d7\u00a5\u00f0\u00a3\u00bd\u00cc1\u00ddl\u00ea\u00a4\u0099\u0080\u00f3|\u0091\u009e\u00b8\u00ban\u00f4\u00e7\u009a\u00dbk\u00a8B\"J\u0019\u00f74L\u00b8<\u00ae\u0094\u0095fR\u00cf\u00a4\u00e0\u00ae\u00c8\u00f9\u0014/\u00b6\u00fc\u00e2\u00e8\u0019\u00ce<\t\u0096\u00e9W\u00b0\u00bf\u0093\u00cbX\u007f*\t\u0016@\u00d9\u00ea6{\u00a2\u00b2$v7WN=7\u00a1\u0095\u00bac\u00bb\u00fb(\u001b2>\u0002\u00f4\u000b\u00fb\u0003\u0007\u001a\u00ee\u00b6*V\u00a6]\u00ff\u00ce.\u00f9/~9h\u00bb\u00a0\u000flE\u00c9\u00a9`\u008a\u0003\u00b2\u00a8^V\n\u001cP";
                                var24_10 = "\u00f0\u0098\u00c0(\u00b6b~\u00adF\u00d4IhTg\u001d\u00ea\u0088Kp\u00e5\u00a2\u0011{\u00d7\u00a5\u00f0\u00a3\u00bd\u00cc1\u00ddl\u00ea\u00a4\u0099\u0080\u00f3|\u0091\u009e\u00b8\u00ban\u00f4\u00e7\u009a\u00dbk\u00a8B\"J\u0019\u00f74L\u00b8<\u00ae\u0094\u0095fR\u00cf\u00a4\u00e0\u00ae\u00c8\u00f9\u0014/\u00b6\u00fc\u00e2\u00e8\u0019\u00ce<\t\u0096\u00e9W\u00b0\u00bf\u0093\u00cbX\u007f*\t\u0016@\u00d9\u00ea6{\u00a2\u00b2$v7WN=7\u00a1\u0095\u00bac\u00bb\u00fb(\u001b2>\u0002\u00f4\u000b\u00fb\u0003\u0007\u001a\u00ee\u00b6*V\u00a6]\u00ff\u00ce.\u00f9/~9h\u00bb\u00a0\u000flE\u00c9\u00a9`\u008a\u0003\u00b2\u00a8^V\n\u001cP".length();
                                var21_11 = 16;
                                var20_12 = -1;
lbl41:
                                // WatermarkWidget sources

                                while (true) {
                                    RenderUtil08 = ++var20_12;
                                    EnumHolder137 = var22_9.substring(RenderUtil08, RenderUtil08 + var21_11);
                                    ReflectionUtil157 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl46:
                            // 1 sources

                            while (true) {
                                var25_7[var23_8++] = PlayerListWidget.b(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_13 = var18_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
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
                    PlayerListWidget.d = var25_7;
                    PlayerListWidget.e = new String[15];
                    PlayerListWidget.n = new HashMap<K, V>(13);
                    var7_14 = Cipher.getInstance("DES/CBC/NoPadding");
                    ItemUtil10 = SecretKeyFactory.getInstance("DES");
                    v10 = new byte[8];
                    v11 = v10;
                    v10[0] = (byte)(var27 >>> 56);
                    for (var8_15 = 1; var8_15 < 8; ++var8_15) {
                        v11 = v11;
                        v11[var8_15] = (byte)(var27 << var8_15 * 8 >>> 56);
                    }
                    var7_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                    var13_16 = new long[8];
                    var10_17 = 0;
                    var11_18 = "\u00b3'WatermarkWidget\u0081\u000f\u0092e\u00b41\u00f9\u00a3\u0015\u00f7H\u00a8\u0013\u00fa\u00c0\u00c5\\Q\u00d0\u009dm\u0095\u00de-\u00f0c\u0097\u0017\u0000\u0017\u00bc\u009a\u008dXx\u00a6K\u0013\u00d7\u00e1\u008b\u0006g\u00ee\u000b";
                    var12_19 = "\u00b3'WatermarkWidget\u0081\u000f\u0092e\u00b41\u00f9\u00a3\u0015\u00f7H\u00a8\u0013\u00fa\u00c0\u00c5\\Q\u00d0\u009dm\u0095\u00de-\u00f0c\u0097\u0017\u0000\u0017\u00bc\u009a\u008dXx\u00a6K\u0013\u00d7\u00e1\u008b\u0006g\u00ee\u000b".length();
                    var9_20 = 0;
                    while (true) {
                        var14_21 = var11_18.substring(var9_20, var9_20 += 8).getBytes("ISO-8859-1");
                        v12 = var13_16;
                        v13 = var10_17++;
                        v14 = ((long)var14_21[0] & 255L) << 56 | ((long)var14_21[1] & 255L) << 48 | ((long)var14_21[WatermarkWidget] & 255L) << 40 | ((long)var14_21[3] & 255L) << 32 | ((long)var14_21[4] & 255L) << 24 | ((long)var14_21[5] & 255L) << 16 | ((long)var14_21[6] & 255L) << 8 | (long)var14_21[7] & 255L;
                        v15 = -1;
                        break block22;
                        break;
                    }
lbl85:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_20 < var12_19) ** continue;
                        var11_18 = "\u00a6\u00deO\u0014\u00cb\u00b0t\u0080o\u0000\u00cd]\u00df\u00f0vi";
                        var12_19 = "\u00a6\u00deO\u0014\u00cb\u00b0t\u0080o\u0000\u00cd]\u00df\u00f0vi".length();
                        var9_20 = 0;
                        while (true) {
                            var14_21 = var11_18.substring(var9_20, var9_20 += 8).getBytes("ISO-8859-1");
                            v12 = var13_16;
                            v13 = var10_17++;
                            v14 = ((long)var14_21[0] & 255L) << 56 | ((long)var14_21[1] & 255L) << 48 | ((long)var14_21[WatermarkWidget] & 255L) << 40 | ((long)var14_21[3] & 255L) << 32 | ((long)var14_21[4] & 255L) << 24 | ((long)var14_21[5] & 255L) << 16 | ((long)var14_21[6] & 255L) << 8 | (long)var14_21[7] & 255L;
                            v15 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl98:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var9_20 < var12_19) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_22 = v14;
                var17_23 = var7_14.doFinal(new byte[]{(byte)(var15_22 >>> 56), (byte)(var15_22 >>> 48), (byte)(var15_22 >>> 40), (byte)(var15_22 >>> 32), (byte)(var15_22 >>> 24), (byte)(var15_22 >>> 16), (byte)(var15_22 >>> 8), (byte)var15_22});
                v16 = ((long)var17_23[0] & 255L) << 56 | ((long)var17_23[1] & 255L) << 48 | ((long)var17_23[WatermarkWidget] & 255L) << 40 | ((long)var17_23[3] & 255L) << 32 | ((long)var17_23[4] & 255L) << 24 | ((long)var17_23[5] & 255L) << 16 | ((long)var17_23[6] & 255L) << 8 | (long)var17_23[7] & 255L;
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
            PlayerListWidget.j = var13_16;
            PlayerListWidget.m = new Integer[8];
            var2_24 = Cipher.getInstance("DES/CBC/NoPadding");
            v17 = SecretKeyFactory.getInstance("DES");
            v18 = new byte[8];
            v19 = v18;
            v18[0] = (byte)(var27 >>> 56);
            for (var3_25 = 1; var3_25 < 8; ++var3_25) {
                v19 = v19;
                v19[var3_25] = (byte)(var27 << var3_25 * 8 >>> 56);
            }
            break block24;
lbl125:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_24.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
        var4_27 = -3521204257977821971L;
        var6_28 = var2_24.doFinal(new byte[]{(byte)(var4_27 >>> 56), (byte)(var4_27 >>> 48), (byte)(var4_27 >>> 40), (byte)(var4_27 >>> 32), (byte)(var4_27 >>> 24), (byte)(var4_27 >>> 16), (byte)(var4_27 >>> 8), (byte)var4_27});
        ** while (true)
        var0_26 = ((long)var6_28[0] & 255L) << 56 | ((long)var6_28[1] & 255L) << 48 | ((long)var6_28[WatermarkWidget] & 255L) << 40 | ((long)var6_28[3] & 255L) << 32 | ((long)var6_28[4] & 255L) << 24 | ((long)var6_28[5] & 255L) << 16 | ((long)var6_28[6] & 255L) << 8 | (long)var6_28[7] & 255L;
        PlayerListWidget.X = new PlayerListWidget(var29Fixall);
        PlayerListWidget.t = new ArrayList<E>();
        PlayerListWidget.R = new ClickGuiState(Easing.OUT_BACK, var0_26, (short)var31_2, (short)var32_3, var33_4);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4979;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/PlayerListWidget", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            PlayerListWidget.e[n11] = PlayerListWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PlayerListWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PlayerListWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D9C;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PlayerListWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PlayerListWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PlayerListWidget.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PlayerListWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerListWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerListWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

