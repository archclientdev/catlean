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

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.awt.Color;
import java.awt.image.BufferedImage;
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
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.DynamicTextures;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.ReflectionUtil21;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil77;
import su.catlean.ReflectionUtil78;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class MediaPlayerWidget
extends WidgetBase {
    @NotNull
    public static final MediaPlayerWidget R;
    @Nullable
    private static MediaInfo W;
    @NotNull
    private static Identifier I;
    @NotNull
    private static Vec2f T;
    private static boolean x;
    @NotNull
    private static String i;
    @NotNull
    private static final ClickGuiState p;
    @NotNull
    private static final ClickGuiState B;
    private static boolean n;
    private static int G;
    @NotNull
    private static ReflectionUtil84 S;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map j;
    private static final long[] m;
    private static final Integer[] t;
    private static final Map u;

    private MediaPlayerWidget(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0xA204AEFDEE6L;
        long cfr_ignored_0 = 0x13B84947B72FDAB9L ^ l10;
        super("media-player-widget", l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block81: {
            block82: {
                block78: {
                    block80: {
                        block79: {
                            block77: {
                                block76: {
                                    block74: {
                                        block75: {
                                            block73: {
                                                block72: {
                                                    block71: {
                                                        block70: {
                                                            block69: {
                                                                block68: {
                                                                    block66: {
                                                                        block67: {
                                                                            block63: {
                                                                                block64: {
                                                                                    block65: {
                                                                                        block62: {
                                                                                            block60: {
                                                                                                block61: {
                                                                                                    block59: {
                                                                                                        EnumHolder135 = a;
                                                                                                        var4_3 = EnumHolder135 ^ 92287974840683L;
                                                                                                        var6_4 = EnumHolder135 ^ 40368169918069L;
                                                                                                        var8_5 = EnumHolder135 ^ 47036540829465L;
                                                                                                        var10_6 = EnumHolder135 ^ 14345023566241L;
                                                                                                        var12_7 = EnumHolder135 ^ 74152426005948L;
                                                                                                        var14_8 = EnumHolder135 ^ 91718737446221L;
                                                                                                        var16_9 = EnumHolder135 ^ 98593664805745L;
                                                                                                        Proxy = EnumHolder135 ^ 107625437959535L;
                                                                                                        var18_10 = (int)(Proxy >>> 48);
                                                                                                        var19_11 = (int)(Proxy << 16 >>> 48);
                                                                                                        var20_12 = (int)(Proxy << 32 >>> 32);
                                                                                                        var21_13 = EnumHolder135 ^ 34748576420142L;
                                                                                                        var23_14 = EnumHolder135 ^ 56502229294519L;
                                                                                                        var25_15 = EnumHolder135 ^ 35305537941740L;
                                                                                                        var27_16 = EnumHolder135 ^ 67073971806528L;
                                                                                                        var29_17 = EnumHolder135 ^ 102603779891267L;
                                                                                                        var31_18 = EnumHolder135 ^ 122234684722582L;
                                                                                                        var33_19 = EnumHolder135 ^ 70128385094691L;
                                                                                                        var35_20 = EnumHolder135 ^ 9647929297545L;
                                                                                                        var37_21 = EnumHolder135 ^ 9824769933594L;
                                                                                                        var39_22 = EnumHolder135 ^ 13315936160300L;
                                                                                                        ShaderManager = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                                                                                        Intrinsics.checkNotNullParameter(context, (String)MediaPlayerWidget.b("l", (int)4279, (long)(7305839549437243896L ^ a)));
                                                                                                        var50_23 = ShaderManager;
                                                                                                        try {
                                                                                                            try {
                                                                                                                Internal36 = MediaPlayerWidget.B;
                                                                                                                ReflectionUtil156 = MediaPlayerWidget.n;
                                                                                                                if (var50_23 != null) break block59;
                                                                                                                if (ReflectionUtil156) break block60;
                                                                                                            }
                                                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            ReflectionUtil156 = Mc.H((short)((short)var18_10), (short)((short)var19_11), (int)var20_12).currentScreen instanceof ChatScreen;
                                                                                                        }
                                                                                                        catch (NumberFormatException EnumHolder137) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (a < 0L || var50_23 != null) break block61;
                                                                                                            if (ReflectionUtil156) break block60;
                                                                                                        }
                                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        ReflectionUtil156 = Mc.H((short)((short)var18_10), (short)((short)var19_11), (int)var20_12).currentScreen instanceof WidgetEditorScreen;
                                                                                                    }
                                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    if (ReflectionUtil156) break block60;
                                                                                                    ItemUtil10 = 0.0f;
                                                                                                    break block62;
                                                                                                }
                                                                                                catch (NumberFormatException v10) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            ItemUtil10 = 1.0f;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        Internal36.j(ItemUtil10, var29_17);
                                                                                                        this.Z(120.0f, 43.0f);
                                                                                                        context.getMatrices().pushMatrix();
                                                                                                        context.getMatrices().translate(this.Q(var8_5) + 60.0f, this.b(var6_4) + 21.5f);
                                                                                                        context.getMatrices().scale(((Number)RangesKt.coerceIn((Comparable)Float.valueOf(MediaPlayerWidget.B.a()), RangesKt.rangeTo(0.0f, WatermarkWidget.0f))).floatValue(), ((Number)RangesKt.coerceIn((Comparable)Float.valueOf(MediaPlayerWidget.B.a()), RangesKt.rangeTo(0.0f, WatermarkWidget.0f))).floatValue());
                                                                                                        context.getMatrices().translate(-(this.Q(var8_5) + 60.0f), -(this.b(var6_4) + 21.5f));
                                                                                                        v11 = MediaPlayerWidget.W;
                                                                                                        v12 = var50_23;
                                                                                                        if (a > 0L) {
                                                                                                            if (v12 != null) break block63;
                                                                                                            if (v11 != null) break block64;
                                                                                                        }
                                                                                                        ** GOTO lbl139
                                                                                                    }
                                                                                                    catch (NumberFormatException v13) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v14 = Mc.H((short)((short)var18_10), (short)((short)var19_11), (int)var20_12).currentScreen instanceof WidgetEditorScreen;
                                                                                                    if (a < 0L || var50_23 != null) break block65;
                                                                                                }
                                                                                                catch (NumberFormatException v15) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                if (!v14) {
                                                                                                }
                                                                                                ** GOTO lbl121
                                                                                            }
                                                                                            catch (NumberFormatException v16) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v14 = Mc.H((short)((short)var18_10), (short)((short)var19_11), (int)var20_12).currentScreen instanceof ChatScreen;
                                                                                        }
                                                                                        catch (NumberFormatException v17) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (!v14) break block64;
lbl121:
                                                                                        // WatermarkWidget sources

                                                                                        v18 = this;
                                                                                        v19 = context.getMatrices();
                                                                                        Intrinsics.checkNotNullExpressionValue(v19, (String)MediaPlayerWidget.b("l", (int)28299, (long)(5414704515895791559L ^ a)));
                                                                                        WidgetBase.x(v18, v19, this.Q(var8_5), var37_21, this.b(var6_4), 120.0f, 43.0f, 0.0f, false, (int)MediaPlayerWidget.d("k", (int)18147, (long)(1187863216396840038L ^ a)), null);
                                                                                        ReflectionUtil61.R(var23_14).R(context, this.W(), this.Q(var8_5) + 60.0f, this.b(var6_4) + 21.0f, var21_13, ColorPalette.I.M());
                                                                                    }
                                                                                    catch (NumberFormatException v20) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v11 = MediaPlayerWidget.W;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v12 = var50_23;
lbl139:
                                                                                    // WatermarkWidget sources

                                                                                    if (v12 != null) break block66;
                                                                                    if (v11 != null) break block67;
                                                                                }
                                                                                catch (NumberFormatException v21) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                context.getMatrices().popMatrix();
                                                                                return;
                                                                            }
                                                                            catch (NumberFormatException v22) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        v23 = MediaPlayerWidget.W;
                                                                        v11 = v23;
                                                                        Intrinsics.checkNotNull(v23);
                                                                    }
                                                                    v24 = v11.getPosition();
                                                                    v25 = MediaPlayerWidget.W;
                                                                    Intrinsics.checkNotNull(v25);
                                                                    var51_24 = RangesKt.coerceIn(v24 / (float)v25.getDuration(), 0.0f, 1.0f);
                                                                    try {
                                                                        try {
                                                                            v26 = MediaPlayerWidget.W;
                                                                            Intrinsics.checkNotNull(v26);
                                                                            cfr_temp_0 = v26.getPosition() - 1L;
                                                                            v27 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                                                            v28 = var50_23;
                                                                            if (a >= 0L) {
                                                                                if (v28 != null) break block68;
                                                                                if (v27 <= 0) break block69;
                                                                            }
                                                                            ** GOTO lbl193
                                                                        }
                                                                        catch (NumberFormatException v29) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v30 = MediaPlayerWidget.W;
                                                                        Intrinsics.checkNotNull(v30);
                                                                        v31 = v30.getDuration();
                                                                        v32 = MediaPlayerWidget.W;
                                                                        Intrinsics.checkNotNull(v32);
                                                                        cfr_tempFixall = v31 - v32.getPosition() - 1L;
                                                                        v27 = cfr_tempFixall == 0L ? 0 : (cfr_tempFixall < 0L ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException v33) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    v28 = var50_23;
lbl193:
                                                                    // WatermarkWidget sources

                                                                    if (v28 != null) break block70;
                                                                    if (v27 <= 0) break block69;
                                                                }
                                                                catch (NumberFormatException v34) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v27 = 1;
                                                                break block70;
                                                            }
                                                            v27 = 0;
                                                        }
                                                        var52_25 = v27;
                                                        try {
                                                            v35 = MediaPlayerWidget.p;
                                                            v36 = MediaPlayerWidget.W;
                                                            Intrinsics.checkNotNull(v36);
                                                            v37 = v36.getPlaying();
                                                            if (a < 0L || var50_23 != null) break block71;
                                                            if (!v37) break block72;
                                                        }
                                                        catch (NumberFormatException v38) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v37 = var52_25;
                                                    }
                                                    try {
                                                        if (!v37) break block72;
                                                        v39 = 1.0f;
                                                        break block73;
                                                    }
                                                    catch (NumberFormatException v40) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v39 = 0.0f;
                                            }
                                            try {
                                                v35.j(v39, var29_17);
                                                v41 = this;
                                                v42 = context.getMatrices();
                                                Intrinsics.checkNotNullExpressionValue(v42, (String)MediaPlayerWidget.b("l", (int)7534, (long)(4551550163546307630L ^ a)));
                                                WidgetBase.x(v41, v42, this.Q(var8_5), var37_21, this.b(var6_4), 120.0f, 43.0f, 0.0f, false, (int)MediaPlayerWidget.d("k", (int)29650, (long)(7815470289523579217L ^ a)), null);
                                                v43 = this.Q(var8_5) + 4.0f;
                                                v44 = this.b(var6_4) + 4.0f;
                                                v45 = 35.0f;
                                                v46 = 35.0f;
                                                v47 = 3.0f;
                                                v48 = WatermarkWidget.0f;
                                                v49 = 0.0f;
                                                v50 = var52_25 == false ? MediaPlayerWidget.EnumHolder96.a() : RangesKt.coerceIn(MediaPlayerWidget.EnumHolder96.a() + 0.5f, 0.0f, 1.0f);
                                            }
                                            catch (NumberFormatException v51) {
                                                throw new NumberFormatException();
                                            }
                                            v52 = Color.WHITE;
                                            Intrinsics.checkNotNullExpressionValue(v52, (String)MediaPlayerWidget.b("l", (int)26637, (long)(8068833693384313159L ^ a)));
                                            v53 = Color.WHITE;
                                            Intrinsics.checkNotNullExpressionValue(v53, (String)MediaPlayerWidget.b("l", (int)17375, (long)(5413995870920254103L ^ a)));
                                            var41_26 /* !! */  = MediaPlayerWidget.I;
                                            var42_27 = context.getMatrices();
                                            var43_29 = v53;
                                            var44_31 = v52;
                                            var45_32 = v50;
                                            var46_34 = v49;
                                            var47_35 = v48;
                                            var48_36 = v47;
                                            var49_37 = v46;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            su.catlean.ReflectionUtil78.N(v43, v44, v45, var27_16, var49_37, var48_36, var47_35, var46_34, var45_32, (Color)var44_31, var43_29, var42_27, var41_26 /* !! */ );
                                                            v54 = this.Q(var8_5);
                                                            v55 = 4.0f;
                                                            if (a >= 0L) {
                                                                v54 = v54 + v55;
                                                                if (var50_23 != null) break block74;
                                                                v55 = this.b(var6_4) + 4.0f;
                                                            }
                                                            v56 = Color.WHITE;
                                                            Intrinsics.checkNotNullExpressionValue(v56, (String)MediaPlayerWidget.b("l", (int)17375, (long)(5413995870920254103L ^ a)));
                                                            v57 = Color.WHITE;
                                                            Intrinsics.checkNotNullExpressionValue(v57, (String)MediaPlayerWidget.b("l", (int)17375, (long)(5413995870920254103L ^ a)));
                                                            su.catlean.ReflectionUtil78.N(v54, v55, 35.0f, var27_16, 35.0f, 3.0f, WatermarkWidget.0f, 0.0f, 1.0f, v56, v57, context.getMatrices(), MediaPlayerWidget.I);
                                                            v58 = MediaPlayerWidget.W;
                                                            Intrinsics.checkNotNull(v58);
                                                            if (v58.getPlaying()) break block75;
                                                        }
                                                        catch (NumberFormatException v59) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v54 = MediaPlayerWidget.EnumHolder96.a();
                                                        if (var50_23 != null) break block74;
                                                    }
                                                    catch (NumberFormatException v60) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!(v54 < 1.0f)) break block75;
                                                }
                                                catch (NumberFormatException v61) {
                                                    throw new NumberFormatException();
                                                }
                                                v62 = context.getMatrices();
                                                Intrinsics.checkNotNullExpressionValue(v62, (String)MediaPlayerWidget.b("l", (int)7534, (long)(4551550163546307630L ^ a)));
                                                this.r(v62, this.Q(var8_5) + 13.0f, var4_3, this.b(var6_4) + 10.0f, 6.0f, 22.0f, 1.0f - MediaPlayerWidget.EnumHolder96.a(), false);
                                                v63 = context.getMatrices();
                                                Intrinsics.checkNotNullExpressionValue(v63, (String)MediaPlayerWidget.b("l", (int)7534, (long)(4551550163546307630L ^ a)));
                                                this.r(v63, this.Q(var8_5) + 23.0f, var4_3, this.b(var6_4) + 10.0f, 6.0f, 22.0f, 1.0f - MediaPlayerWidget.EnumHolder96.a(), false);
                                            }
                                            catch (NumberFormatException v64) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v65 = ReflectionUtil61.R(var23_14);
                                        v66 = MediaPlayerWidget.W;
                                        Intrinsics.checkNotNull(v66);
                                        v54 = v65.e(var35_20, v66.getTitle());
                                    }
                                    var53_38 = v54;
                                    var54_39 = 74.0f;
                                    var55_40 = RenderUtil.E.i((float)Mc.f((long)var12_7).age - 1.0f, Mc.f((long)var12_7).age, RenderUtil.E.h(var39_22)) % (float)MediaPlayerWidget.d("k", (int)13857, (long)(2376564035287047333L ^ a)) / 120.0f;
                                    v67 = MediaPlayerWidget.W;
                                    Intrinsics.checkNotNull(v67);
                                    var56_41 = String.valueOf(v67.getPosition() % (long)MediaPlayerWidget.d("k", (int)14152, (long)(9186837145736502735L ^ a)));
                                    try {
                                        RenderUtil.E.h(context, var10_6, new Rectangle(this.Q(var8_5) + 43.0f, this.b(var6_4), this.Q(var8_5) + 116.0f, this.b(var6_4) + 30.0f));
                                        v68 = ReflectionUtil61.R(var23_14);
                                        v69 = context;
                                        v70 = MediaPlayerWidget.W;
                                        Intrinsics.checkNotNull(v70);
                                        v71 = v70.getTitle();
                                        if (!(var53_38 > var54_39)) break block76;
                                        v72 = MediaPlayerWidget.W;
                                        Intrinsics.checkNotNull(v72);
                                        v73 = v72.getTitle();
                                        break block77;
                                    }
                                    catch (NumberFormatException v74) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v73 = "";
                            }
                            try {
                                try {
                                    v75 = v71 + v73;
                                    v76 = this.Q(var8_5) + 42.0f;
                                    v77 = var53_38;
                                    if (a <= 0L) break block78;
                                    v78 = var54_39;
                                    if (var50_23 != null) break block79;
                                    if (!(v77 > v78)) break block80;
                                }
                                catch (NumberFormatException v79) {
                                    throw new NumberFormatException();
                                }
                                v80 = var55_40;
                                v78 = var53_38;
                            }
                            catch (NumberFormatException v81) {
                                throw new NumberFormatException();
                            }
                        }
                        v77 = v80 * v78;
                        break block78;
                    }
                    v77 = 0.0f;
                }
                var41_26 /* !! */  = ColorPalette.I.M();
                var42_28 = this.b(var6_4) + 3.0f;
                var43_30 = v76 - v77;
                var44_31 = v75;
                var45_33 = v69;
                try {
                    try {
                        v68.o(var16_9, var45_33, (String)var44_31, var43_30, var42_28, (Color)var41_26 /* !! */ );
                        v82 = ReflectionUtil61.X(var31_18);
                        v83 = MediaPlayerWidget.W;
                        Intrinsics.checkNotNull(v83);
                        v82.o(var16_9, context, v83.getArtist(), this.Q(var8_5) + 42.0f, this.b(var6_4) + 13.0f, ColorPalette.I.M());
                        RenderUtil.E.a(var14_8, context);
                        v84 = ReflectionUtil61.X(var31_18);
                        v85 = context;
                        v86 = MediaPlayerWidget.W;
                        Intrinsics.checkNotNull(v86);
                        v87 = (int)((float)v86.getPosition() / 60.0f);
                        v88 = var56_41;
                        if (var50_23 != null) break block81;
                        if (v88.length() != 1) break block82;
                    }
                    catch (NumberFormatException v89) {
                        throw new NumberFormatException();
                    }
                    v88 = MediaPlayerWidget.b("l", (int)31518, (long)(4146013951536536151L ^ a));
                    break block81;
                }
                catch (NumberFormatException v90) {
                    throw new NumberFormatException();
                }
            }
            v88 = ":";
        }
        var41_26 /* !! */  = ColorPalette.I.M();
        var42_28 = this.b(var6_4) + 29.0f;
        var43_30 = this.Q(var8_5) + 42.0f;
        var44_31 = v87 + (String)v88 + var56_41;
        var45_33 = v85;
        v84.o(var16_9, var45_33, (String)var44_31, var43_30, var42_28, (Color)var41_26 /* !! */ );
        var57_42 = ReflectionUtil61.X(var31_18).e(var35_20, MediaPlayerWidget.i);
        ReflectionUtil61.X(var31_18).o(var16_9, context, MediaPlayerWidget.i, this.Q(var8_5) + 116.0f - var57_42, this.b(var6_4) + 29.0f, ColorPalette.I.M());
        v91 = this.Q(var8_5) + 42.0f;
        v92 = this.b(var6_4) + 23.0f;
        v93 = RenderUtil.E.e(var33_19, ColorPalette.I.U(), 0.7f);
        v94 = RenderUtil.E.e(var33_19, ColorPalette.I.U(), 0.7f);
        v95 = RenderUtil.E.e(var33_19, ColorPalette.I.U(), 0.7f);
        v96 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v96, (String)MediaPlayerWidget.b("l", (int)7534, (long)(4551550163546307630L ^ a)));
        ReflectionUtil21.m(v91, v92, 74.0f, 4.0f, WatermarkWidget.0f, var25_15, RenderUtil.E.e(var33_19, ColorPalette.I.U(), 0.7f), v93, v94, v95, v96, WatermarkWidget.0f, ColorPalette.I.V());
        v97 = this.Q(var8_5) + 42.0f;
        v98 = this.b(var6_4) + 23.0f;
        v99 = ColorPalette.I.h();
        v100 = ColorPalette.I.h();
        v101 = ColorPalette.I.h();
        v102 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v102, (String)MediaPlayerWidget.b("l", (int)7534, (long)(4551550163546307630L ^ a)));
        ReflectionUtil21.m(v97, v98, 74.0f * var51_24, 4.0f, WatermarkWidget.0f, var25_15, ColorPalette.I.h(), v99, v100, v101, v102, 1.0f, ColorPalette.I.V());
        v103 = this.Q(var8_5) - (float)WatermarkWidget + 70.0f * var51_24 + 42.0f;
        v104 = this.b(var6_4) + 23.0f - 1.5f;
        v105 = ColorPalette.I.h();
        v106 = ColorPalette.I.h();
        v107 = ColorPalette.I.h();
        v108 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v108, (String)MediaPlayerWidget.b("l", (int)7534, (long)(4551550163546307630L ^ a)));
        ReflectionUtil21.m(v103, v104, 7.0f, 7.0f, WatermarkWidget.5f, var25_15, ColorPalette.I.h(), v105, v106, v107, v108, 1.0f, ColorPalette.I.V());
        context.getMatrices().popMatrix();
    }

    @Override
    public void Y(long l10, char c10) {
        block13: {
            Object object;
            int n10;
            long l11;
            block14: {
                block15: {
                    int n11;
                    CallSite callSite;
                    block12: {
                        block10: {
                            block11: {
                                l11 = l10 << 16 | (long)c10 << 48 >>> 48;
                                long l12 = l11 ^ 0x41AD4271C610L;
                                callSite = ReflectionInterop.a("A", (long)8148774395364098222L, (long)l11);
                                try {
                                    n11 = S.C((int)MediaPlayerWidget.d("k", (int)32298, (long)(0x25F166D9648C02E4L ^ l11)), l12);
                                    if (callSite != null) break block10;
                                    if (n11 != 0) break block11;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                return;
                            }
                            n11 = x;
                        }
                        try {
                            try {
                                if (callSite != null) break block12;
                                if (n11 == 0) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            x = false;
                            n11 = G;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    int n12 = n11;
                    try {
                        try {
                            G = n12 + 1;
                            n10 = n12;
                            object = MediaPlayerWidget.d("k", (int)9525, (long)(0x6C71217EA660D9FAL ^ l11));
                            if (callSite != null) break block14;
                            if (n10 <= object) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n = false;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = 0;
                object = false;
            }
            ThreadsKt.thread$default(n10 != 0, (boolean)object, null, null, 0, MediaPlayerWidget::k, (int)MediaPlayerWidget.d("k", (int)21250, (long)(0x54074456C5FAFCAL ^ l11)), null);
        }
    }

    private static final Unit k() {
        block5: {
            long l10;
            long l11 = l10 = c ^ 0x47976E636742L;
            long l12 = l11 ^ 0x710E1A70CD97L;
            int n10 = (int)(l12 >>> 48);
            int n11 = (int)(l12 << 16 >>> 32);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x53D97FDA9738L;
            Iterable iterable = MediaPlayerInfo.Instance.getMediaSessions();
            CallSite callSite = ReflectionInterop.a("A", (long)-2611116762203592069L, (long)l10);
            boolean bl2 = false;
            for (Object t10 : iterable) {
                block6: {
                    BufferedImage bufferedImage;
                    IMediaSession iMediaSession = (IMediaSession)t10;
                    boolean bl3 = false;
                    try {
                        try {
                            W = iMediaSession.getMedia();
                            i = iMediaSession.getOwner();
                            if (callSite != null) break block5;
                            if (callSite != null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bufferedImage = iMediaSession.getMedia().getArtwork();
                        if (bufferedImage == null) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    BufferedImage bufferedImage2 = bufferedImage;
                    boolean bl4 = false;
                    RenderUtil.E.c(I, DynamicTextures.P.A((char)n10, n11, bufferedImage2, n12), l13);
                    T = new Vec2f((float)bufferedImage2.getWidth(), (float)bufferedImage2.getHeight());
                }
                n = true;
                G = 0;
                if (callSite == null) continue;
                break;
            }
            x = true;
            S.a();
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                MediaPlayerWidget.c = KeyCombiner.a(2875778444603757565L, 7195735835466911866L, MethodHandles.lookup().lookupClass()).a(68346457217915L);
                                EnumHolder135 = var31 = MediaPlayerWidget.c ^ 53645478332868L;
                                Proxy = EnumHolder135 ^ 62764804549390L;
                                var33Fixall = (int)(Proxy >>> 32);
                                var34_2 = (int)(Proxy << 32 >>> 48);
                                var35_3 = (int)(Proxy << 48 >>> 48);
                                var36_4 = EnumHolder135 ^ 132240462124473L;
                                ShaderManager = EnumHolder135 ^ 80235734407437L;
                                var38_5 = (int)(ShaderManager >>> 48);
                                var39_6 = (int)(ShaderManager << 16 >>> 48);
                                var40_7 = (int)(ShaderManager << 32 >>> 32);
                                MediaPlayerWidget.j = new HashMap<K, V>(13);
                                var22_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_9 = 1; var23_9 < 8; ++var23_9) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_9] = (byte)(var31 << var23_9 * 8 >>> 56);
                                }
                                var22_8.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_10 = new String[9];
                                var27_11 = 0;
                                var26_12 = "\u00deZVXv\u00ef\u000f=L5P\u00c8\u00e4\t9a\u0010\u00d0\u0010+\u0080\u00f2\u00ac\u0091\u0082\u0000\u00d7\u0096\u00bc\u001d\u00bf\u001b\u00dc\u0010d\u008d\u00e3k=\u00bd\u009bE\u00d4\u0092\u00fb\u00a8\u00ff\u00ec\u00af\u00a8 (o p\u00fcD\u0002\u001aQb\u00be\u0007\u0084\u00c0\u007f\u00f0X\u001e\u0096\u0001\MediaPlayerWidget\u00a0z\u0011\u00f3[\u001bZ\u00bdJ\u00dc\u0018\u00d5\u00ecm\u0000\u00ba\u001d\u00e7Fv\u00ffL\u0000Z\u0091-&\u00ac\u00f0\u00d9h\u009b\u00c1\u00a1\u0011\u0010*$\u00a2E\u0080\u0097\u00a8+\u00f7S]\n\u00a8\u00a0\u00f6b(hF\u00de`\u00fb\u0019S\u00c8\u0010i\bFq\u008c9\u00fe\u00a57\u009e\u00af\u008b/\u00e0\u0014\u00c8\u0012s\u00f6\u00c4\u00a6\u0094+KD\u00a4Y\u000b\u0083\u0087\u008d";
                                var28_13 = "\u00deZVXv\u00ef\u000f=L5P\u00c8\u00e4\t9a\u0010\u00d0\u0010+\u0080\u00f2\u00ac\u0091\u0082\u0000\u00d7\u0096\u00bc\u001d\u00bf\u001b\u00dc\u0010d\u008d\u00e3k=\u00bd\u009bE\u00d4\u0092\u00fb\u00a8\u00ff\u00ec\u00af\u00a8 (o p\u00fcD\u0002\u001aQb\u00be\u0007\u0084\u00c0\u007f\u00f0X\u001e\u0096\u0001\MediaPlayerWidget\u00a0z\u0011\u00f3[\u001bZ\u00bdJ\u00dc\u0018\u00d5\u00ecm\u0000\u00ba\u001d\u00e7Fv\u00ffL\u0000Z\u0091-&\u00ac\u00f0\u00d9h\u009b\u00c1\u00a1\u0011\u0010*$\u00a2E\u0080\u0097\u00a8+\u00f7S]\n\u00a8\u00a0\u00f6b(hF\u00de`\u00fb\u0019S\u00c8\u0010i\bFq\u008c9\u00fe\u00a57\u009e\u00af\u008b/\u00e0\u0014\u00c8\u0012s\u00f6\u00c4\u00a6\u0094+KD\u00a4Y\u000b\u0083\u0087\u008d".length();
                                var25_14 = 16;
                                var24_15 = -1;
lbl32:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_15;
                                    ReflectionUtil157 = var26_12.substring(EnumHolder137, EnumHolder137 + var25_14);
                                    RenderUtil08 = -1;
                                    break block21;
                                    break;
                                }
lbl37:
                                // 1 sources

                                while (true) {
                                    var29_10[var27_11++] = MediaPlayerWidget.b(var30_16).intern();
                                    if ((var24_15 += var25_14) < var28_13) {
                                        var25_14 = var26_12.charAt(var24_15);
                                        ** continue;
                                    }
                                    var26_12 = "\b\b^\u00fe\u00e4\u00b4\u0010-=\u00b6o\u00ba\u00e1#!W \u009fa\u00e4\u0095\u0089?\u00cd\u0006\u0086+\u00a2XF\u00ad\u0089\u00a8\u00d9\u00fc\u00c4\u00ca\u00e6\u00da(\u001e\u009d\u00b5OU\"k\u001e\u00f7";
                                    var28_13 = "\b\b^\u00fe\u00e4\u00b4\u0010-=\u00b6o\u00ba\u00e1#!W \u009fa\u00e4\u0095\u0089?\u00cd\u0006\u0086+\u00a2XF\u00ad\u0089\u00a8\u00d9\u00fc\u00c4\u00ca\u00e6\u00da(\u001e\u009d\u00b5OU\"k\u001e\u00f7".length();
                                    var25_14 = 16;
                                    var24_15 = -1;
lbl46:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_15;
                                        ReflectionUtil157 = var26_12.substring(ItemUtil10, ItemUtil10 + var25_14);
                                        RenderUtil08 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl51:
                                // 1 sources

                                while (true) {
                                    var29_10[var27_11++] = MediaPlayerWidget.b(var30_16).intern();
                                    if ((var24_15 += var25_14) < var28_13) {
                                        var25_14 = var26_12.charAt(var24_15);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_16 = var22_8.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl63:
                                // 1 sources

                                ** continue;
                            }
                        }
                        MediaPlayerWidget.d = var29_10;
                        MediaPlayerWidget.e = new String[9];
                        MediaPlayerWidget.u = new HashMap<K, V>(13);
                        var11_17 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_18 = 1; var12_18 < 8; ++var12_18) {
                            v12 = v12;
                            v12[var12_18] = (byte)(var31 << var12_18 * 8 >>> 56);
                        }
                        var11_17.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_19 = new long[7];
                        var14_20 = 0;
                        var15_21 = "+\u00d5\u00b9\u0007%5\u00c7\u00b7E\u00e7\u0083\u0090\u008b\u00b9\f\u0019\u00c3\u0016\u008d?/\u0099\u00d3K\u00d4|\u009f\u00e4\u009f\u0012\u00b1!\u00dcp\u00d7=L\u00abjp";
                        var16_22 = "+\u00d5\u00b9\u0007%5\u00c7\u00b7E\u00e7\u0083\u0090\u008b\u00b9\f\u0019\u00c3\u0016\u008d?/\u0099\u00d3K\u00d4|\u009f\u00e4\u009f\u0012\u00b1!\u00dcp\u00d7=L\u00abjp".length();
                        var13_23 = 0;
                        while (true) {
                            var18_24 = var15_21.substring(var13_23, var13_23 += 8).getBytes("ISO-8859-1");
                            v13 = var17_19;
                            v14 = var14_20++;
                            v15 = ((long)var18_24[0] & 255L) << 56 | ((long)var18_24[1] & 255L) << 48 | ((long)var18_24[WatermarkWidget] & 255L) << 40 | ((long)var18_24[3] & 255L) << 32 | ((long)var18_24[4] & 255L) << 24 | ((long)var18_24[5] & 255L) << 16 | ((long)var18_24[6] & 255L) << 8 | (long)var18_24[7] & 255L;
                            v16 = -1;
                            break block23;
                            break;
                        }
lbl90:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_23 < var16_22) ** continue;
                            var15_21 = "\u00c8V\u00a6\u00a0\u00a5\u00e9gC\u00e3\u008ai\u00f3:z\u0085\\";
                            var16_22 = "\u00c8V\u00a6\u00a0\u00a5\u00e9gC\u00e3\u008ai\u00f3:z\u0085\\".length();
                            var13_23 = 0;
                            while (true) {
                                var18_24 = var15_21.substring(var13_23, var13_23 += 8).getBytes("ISO-8859-1");
                                v13 = var17_19;
                                v14 = var14_20++;
                                v15 = ((long)var18_24[0] & 255L) << 56 | ((long)var18_24[1] & 255L) << 48 | ((long)var18_24[WatermarkWidget] & 255L) << 40 | ((long)var18_24[3] & 255L) << 32 | ((long)var18_24[4] & 255L) << 24 | ((long)var18_24[5] & 255L) << 16 | ((long)var18_24[6] & 255L) << 8 | (long)var18_24[7] & 255L;
                                v16 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl103:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_23 < var16_22) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_25 = v15;
                    var21_26 = var11_17.doFinal(new byte[]{(byte)(var19_25 >>> 56), (byte)(var19_25 >>> 48), (byte)(var19_25 >>> 40), (byte)(var19_25 >>> 32), (byte)(var19_25 >>> 24), (byte)(var19_25 >>> 16), (byte)(var19_25 >>> 8), (byte)var19_25});
                    v17 = ((long)var21_26[0] & 255L) << 56 | ((long)var21_26[1] & 255L) << 48 | ((long)var21_26[WatermarkWidget] & 255L) << 40 | ((long)var21_26[3] & 255L) << 32 | ((long)var21_26[4] & 255L) << 24 | ((long)var21_26[5] & 255L) << 16 | ((long)var21_26[6] & 255L) << 8 | (long)var21_26[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl116:
                        // 1 sources

                        ** continue;
                    }
                }
                MediaPlayerWidget.m = var17_19;
                MediaPlayerWidget.t = new Integer[7];
                var1_27 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var2_28 = 1; var2_28 < 8; ++var2_28) {
                    v20 = v20;
                    v20[var2_28] = (byte)(var31 << var2_28 * 8 >>> 56);
                }
                var1_27.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var0_29 = new long[WatermarkWidget];
                var4_30 = 0;
                var5_31 = "e\u0099_\u00a7\u0085K\u0090\u00d7Q8\u0098nT/\u00c6\u0080";
                var6_32 = "e\u0099_\u00a7\u0085K\u0090\u00d7Q8\u0098nT/\u00c6\u0080".length();
                var3_33 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl137:
                // 1 sources

                while (true) {
                    var0_29[v21] = ((long)var10_36[0] & 255L) << 56 | ((long)var10_36[1] & 255L) << 48 | ((long)var10_36[WatermarkWidget] & 255L) << 40 | ((long)var10_36[3] & 255L) << 32 | ((long)var10_36[4] & 255L) << 24 | ((long)var10_36[5] & 255L) << 16 | ((long)var10_36[6] & 255L) << 8 | (long)var10_36[7] & 255L;
                    if (var3_33 < var6_32) ** continue;
                    break block26;
                    break;
                }
            }
            var7_34 = var5_31.substring(var3_33, var3_33 += 8).getBytes("ISO-8859-1");
            v21 = var4_30++;
            var8_35 = ((long)var7_34[0] & 255L) << 56 | ((long)var7_34[1] & 255L) << 48 | ((long)var7_34[WatermarkWidget] & 255L) << 40 | ((long)var7_34[3] & 255L) << 32 | ((long)var7_34[4] & 255L) << 24 | ((long)var7_34[5] & 255L) << 16 | ((long)var7_34[6] & 255L) << 8 | (long)var7_34[7] & 255L;
            var10_36 = var1_27.doFinal(new byte[]{(byte)(var8_35 >>> 56), (byte)(var8_35 >>> 48), (byte)(var8_35 >>> 40), (byte)(var8_35 >>> 32), (byte)(var8_35 >>> 24), (byte)(var8_35 >>> 16), (byte)(var8_35 >>> 8), (byte)var8_35});
            ** while (true)
        }
        MediaPlayerWidget.R = new MediaPlayerWidget(var33Fixall, var34_2, var35_3);
        8487045062579909241L ^ var31;
        1745430407704175371L ^ var31;
        MediaPlayerWidget.I = ReflectionUtil77.o(var36_4, "catlean", "temp/cover");
        MediaPlayerWidget.T = new Vec2f(1.0f, 1.0f);
        MediaPlayerWidget.x = true;
        MediaPlayerWidget.i = "";
        MediaPlayerWidget.p = new ClickGuiState(Easing.OUT_QUINT, var0_29[0], (short)var38_5, (short)var39_6, var40_7);
        MediaPlayerWidget.B = new ClickGuiState(Easing.OUT_BACK, var0_29[1], (short)var38_5, (short)var39_6, var40_7);
        MediaPlayerWidget.S = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6FE;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MediaPlayerWidget", exception);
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
            MediaPlayerWidget.e[n11] = MediaPlayerWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MediaPlayerWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MediaPlayerWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD33;
        if (t[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])u.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    u.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MediaPlayerWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MediaPlayerWidget.t[n11] = n12;
        }
        return t[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MediaPlayerWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/MediaPlayerWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MediaPlayerWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MediaPlayerWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

