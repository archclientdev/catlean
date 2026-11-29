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

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.ReflectionUtil02;
import su.catlean.ReflectionUtil03;
import su.catlean.ReflectionUtil04;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.ReflectionUtil21;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.NameTags;
import su.catlean.WidgetBase;
import su.catlean.AutoCrystal;
import su.catlean.Aura;
import su.catlean.ProjectionUtil;
import su.catlean.EnumHolder105;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ServerPlayers;
import su.catlean.ShaderManager;
import su.catlean.EntityUtil31;
import su.catlean.ColorPalette;

public final class TargetInfoWidget
extends WidgetBase {
    @NotNull
    public static final TargetInfoWidget t;
    @NotNull
    private static final List Z;
    @Nullable
    private static LivingEntity n;
    @NotNull
    private static final ClickGuiState u;
    @NotNull
    private static final ClickGuiState R;
    private static int d;
    private static final long c;
    private static final String[] e;
    private static final String[] i;
    private static final Map j;
    private static final long[] m;
    private static final Integer[] p;
    private static final Map x;

    private TargetInfoWidget(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ c;
        long l12 = l11 ^ 0x25B4D7A46E1CL;
        long cfr_ignored_0 = 0xE20E9C6F80101ACL ^ l11;
        super("target-info", l12);
    }

    @Nullable
    public final LivingEntity p() {
        return n;
    }

    public final void J(@Nullable LivingEntity livingEntity) {
        n = livingEntity;
    }

    @NotNull
    public final ClickGuiState I() {
        return u;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void Y(long var1Fixall, char var3_2) {
        block75: {
            block76: {
                block79: {
                    block78: {
                        block80: {
                            block77: {
                                block73: {
                                    block74: {
                                        block71: {
                                            block72: {
                                                block70: {
                                                    block67: {
                                                        block81: {
                                                            block69: {
                                                                block68: {
                                                                    block66: {
                                                                        block65: {
                                                                            block64: {
                                                                                EnumHolder135 = var4_3 = var1Fixall << 16 | (long)var3_2 << 48 >>> 48;
                                                                                var6_4 = EnumHolder135 ^ 79847766624315L;
                                                                                var8_5 = EnumHolder135 ^ 77990162016599L;
                                                                                var10_6 = EnumHolder135 ^ 52059410494450L;
                                                                                var12_7 = EnumHolder135 ^ 78706161225007L;
                                                                                var14_8 = EnumHolder135 ^ 54684645109392L;
                                                                                var16_9 = ReflectionInterop.a("A", (long)8148774395364098222L, (long)var4_3);
                                                                                try {
                                                                                    try {
                                                                                        Proxy = TargetInfoWidget.n;
                                                                                        if (var16_9 != null) break block64;
                                                                                        if (Proxy != null) {
                                                                                        }
                                                                                        ** GOTO lbl77
                                                                                    }
                                                                                    catch (NumberFormatException ShaderManager) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    Internal36 = TargetInfoWidget.n;
                                                                                    Proxy = Internal36;
                                                                                    Intrinsics.checkNotNull(Internal36);
                                                                                }
                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                EnumHolder136 = (int)Proxy.isDead();
                                                                                                if (var16_9 != null) break block65;
                                                                                                if (EnumHolder136 != 0) {
                                                                                                }
                                                                                                ** GOTO lbl77
                                                                                            }
                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            EnumHolder136 = TargetInfoWidget.n instanceof PlayerEntity;
                                                                                            if (var16_9 != null) break block65;
                                                                                        }
                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (var3_2 < '\u0000') break block65;
                                                                                        if (EnumHolder136 != 0) {
                                                                                        }
                                                                                        ** GOTO lbl77
                                                                                    }
                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    EnumHolder136 = (int)Intrinsics.areEqual(TargetInfoWidget.n, Mc.f(var10_6));
                                                                                    if (var16_9 != null) break block65;
                                                                                }
                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (EnumHolder136 == 0) {
                                                                                }
                                                                                ** GOTO lbl77
                                                                            }
                                                                            catch (NumberFormatException v10) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            var17_10 = TargetInfoWidget.d;
                                                                            try {
                                                                                TargetInfoWidget.d = var17_10 + 1;
                                                                                if (var1Fixall < 0L || var16_9 == null) break block66;
lbl77:
                                                                                // 5 sources

                                                                                EnumHolder136 = 0;
                                                                            }
                                                                            catch (NumberFormatException v11) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        TargetInfoWidget.d = EnumHolder136;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (var3_2 >= '\u0000' && (v12 = Aura.B.hL()) != null) break block67;
                                                                                v13 = AutoCrystal.V;
                                                                                if (var16_9 != null) break block68;
                                                                            }
                                                                            catch (NumberFormatException v14) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!v13.Z(var12_7)) break block69;
                                                                        }
                                                                        catch (NumberFormatException v15) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v13 = AutoCrystal.V;
                                                                    }
                                                                    catch (NumberFormatException v16) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v17 = v13.A7();
                                                                break block81;
                                                            }
                                                            v17 = null;
                                                        }
                                                        v12 = (Entity)v17;
                                                    }
                                                    var17_11 = v12;
                                                    try {
                                                        v18 = var17_11;
                                                        if (var1Fixall <= 0L || var16_9 != null) break block70;
                                                        if (v18 == null) break block71;
                                                    }
                                                    catch (NumberFormatException v19) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v18 = var17_11;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v20 = v18 instanceof PlayerEntity;
                                                            if (var1Fixall < 0L || var16_9 != null) break block72;
                                                            if (v20 == 0) break block71;
                                                        }
                                                        catch (NumberFormatException v21) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v22 = ((PlayerEntity)var17_11).getHealth();
                                                        if (var3_2 < '\u0000') break block73;
                                                        v23 = 10.0f;
                                                        if (var16_9 != null) break block74;
                                                    }
                                                    catch (NumberFormatException v24) {
                                                        throw new NumberFormatException();
                                                    }
                                                    cfr_temp_0 = v22 - v23;
                                                    v20 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                }
                                                catch (NumberFormatException v25) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (var3_2 > '\u0000') {
                                                            if (v20 >= 0) break block71;
                                                            v20 = ((PlayerEntity)var17_11).age % TargetInfoWidget.d("k", (int)15091, (long)(2629777537887760992L ^ var4_3));
                                                        }
                                                        if (var16_9 != null) break block71;
                                                    }
                                                    catch (NumberFormatException v26) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (v20 == 0) {
                                                    }
                                                    break block71;
                                                }
                                                catch (NumberFormatException v27) {
                                                    throw new NumberFormatException();
                                                }
                                                v20 = (int)TargetInfoWidget.Z.add(new ReflectionUtil03(this.Q(var8_5) + (float)TargetInfoWidget.d("k", (int)5410, (long)(5664001862439460258L ^ var4_3)) + (float)TargetInfoWidget.d("k", (int)28411, (long)(7620412108937176694L ^ var4_3)) * (float)Math.random(), var14_8, this.b(var6_4) + 5.0f, (float)Math.random() * WatermarkWidget.0f - 1.0f, (float)Math.random() * (float)WatermarkWidget, 0, 0.0f, 0.0f, false, (int)TargetInfoWidget.d("k", (int)24621, (long)(866419374036297889L ^ var4_3)), null));
                                            }
                                            catch (NumberFormatException v28) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v29 = TargetInfoWidget.R.a();
                                        v23 = 20.0f;
                                    }
                                    v22 = v29 / v23;
                                }
                                var18_12 = v22;
                                var19_13 = Math.clamp(var18_12, 0.0f, 1.0f);
                                try {
                                    try {
                                        try {
                                            if (var16_9 != null) break block75;
                                            if (var17_11 == null) break block76;
                                        }
                                        catch (NumberFormatException v30) {
                                            throw new NumberFormatException();
                                        }
                                        if (var1Fixall <= 0L) break block75;
                                        v31 = var17_11 instanceof LivingEntity;
                                        if (var16_9 != null) break block75;
                                    }
                                    catch (NumberFormatException v32) {
                                        throw new NumberFormatException();
                                    }
                                    if (!v31) break block76;
                                }
                                catch (NumberFormatException v33) {
                                    throw new NumberFormatException();
                                }
                                var20_14 /* !! */  = ((LivingEntity)var17_11).hurtTime;
                                try {
                                    try {
                                        try {
                                            v34 = 5;
                                            v35 /* !! */  = var20_14 /* !! */ ;
                                            if (var1Fixall < 0L || var16_9 != null) break block77;
                                            if (v34 > v35 /* !! */ ) break block78;
                                        }
                                        catch (NumberFormatException v36) {
                                            throw new NumberFormatException();
                                        }
                                        v34 = var20_14 /* !! */ ;
                                        if (var16_9 != null) break block79;
                                    }
                                    catch (NumberFormatException v37) {
                                        throw new NumberFormatException();
                                    }
                                    v35 /* !! */  = (int)TargetInfoWidget.d("k", (int)22109, (long)(13420451512721091L ^ var4_3));
                                }
                                catch (NumberFormatException v38) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (v34 >= v35 /* !! */ ) break block80;
                                v34 = 1;
                                break block79;
                            }
                            catch (NumberFormatException v39) {
                                throw new NumberFormatException();
                            }
                        }
                        v34 = 0;
                        break block79;
                    }
                    v34 = 0;
                }
                if (v34 != 0) {
                    var20_14 /* !! */  = (int)TargetInfoWidget.d("k", (int)4436, (long)(5423117797092874715L ^ var4_3));
                    var21_15 = 0;
                    block52: while (var21_15 < var20_14 /* !! */ ) {
                        var22_16 = var21_15++;
                        var23_17 = false;
                        try {
                            TargetInfoWidget.Z.add(new ReflectionUtil03(TargetInfoWidget.t.Q(var8_5) - WatermarkWidget.0f + 114.0f * var19_13, var14_8, TargetInfoWidget.CatleanPacket.b(var6_4) + 44.5f + (float)Math.random() * (float)WatermarkWidget - 1.0f, (float)Math.random() * WatermarkWidget.0f, (float)Math.random() * 1.0f - 0.5f, 0, 0.0f, 0.0f, true, (int)TargetInfoWidget.d("k", (int)7814, (long)(6036550796556064258L ^ var4_3)), null));
                            do {
                                v40 = var16_9;
                                if (var1Fixall > 0L) {
                                    if (v40 != null) break block75;
                                    v40 = var16_9;
                                }
                                if (v40 == null) continue block52;
                            } while (var1Fixall < 0L);
                            break;
                        }
                        catch (NumberFormatException v41) {
                            throw new NumberFormatException();
                        }
                    }
                }
            }
            v31 = TargetInfoWidget.Z.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, Z(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<ReflectionUtil03, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, q(su.catlean.ReflectionUtil03 ), (Lsu/catlean/ReflectionUtil03;)Ljava/lang/Boolean;)()));
        }
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        long l10 = a10 ^ 0xF08A59C429DL;
        int n10 = (int)(l10 >>> 56);
        long l11 = l10 << 8 >>> 8;
        Intrinsics.checkNotNullParameter(context, (String)((Object)TargetInfoWidget.b("j", (int)1992, (long)(0x7E4EA15F31BC6E90L ^ a10))));
        this.l((byte)n10, l11, context, false);
    }

    @Override
    public void O(@NotNull DrawContext context, long a10) {
        long l10 = a10 ^ 0x780742468D00L;
        int n10 = (int)(l10 >>> 56);
        long l11 = l10 << 8 >>> 8;
        Intrinsics.checkNotNullParameter(context, (String)((Object)TargetInfoWidget.b("j", (int)4986, (long)(0x4591F82EC82035BBL ^ a10))));
        this.l((byte)n10, l11, context, true);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void l(byte var1Fixall, long var2_2, DrawContext var4_3, boolean var5_4) {
        block84: {
            block85: {
                block89: {
                    block86: {
                        block87: {
                            block88: {
                                block65: {
                                    block66: {
                                        block83: {
                                            block82: {
                                                block80: {
                                                    block79: {
                                                        block81: {
                                                            block78: {
                                                                block77: {
                                                                    block76: {
                                                                        block75: {
                                                                            block73: {
                                                                                block74: {
                                                                                    block72: {
                                                                                        block69: {
                                                                                            block90: {
                                                                                                block71: {
                                                                                                    block70: {
                                                                                                        block68: {
                                                                                                            block67: {
                                                                                                                EnumHolder135 = var6_5 = ((long)var1Fixall << 56 | var2_2 << 8 >>> 8) ^ TargetInfoWidget.c;
                                                                                                                var8_6 = EnumHolder135 ^ 78361051810839L;
                                                                                                                var10_7 = EnumHolder135 ^ 882618485418L;
                                                                                                                var12_8 = EnumHolder135 ^ 80494742695291L;
                                                                                                                var14_9 = EnumHolder135 ^ 35746438658014L;
                                                                                                                Proxy = EnumHolder135 ^ 72762598979202L;
                                                                                                                var16_10 = (int)(Proxy >>> 32);
                                                                                                                var17_11 = (int)(Proxy << 32 >>> 48);
                                                                                                                var18_12 = (int)(Proxy << 48 >>> 48);
                                                                                                                ShaderManager = EnumHolder135 ^ 2269206169357L;
                                                                                                                var19_13 = (int)(ShaderManager >>> 48);
                                                                                                                var20_14 = (int)(ShaderManager << 16 >>> 48);
                                                                                                                var21_15 = (int)(ShaderManager << 32 >>> 32);
                                                                                                                var22_16 = EnumHolder135 ^ 79503865170179L;
                                                                                                                Internal36 = EnumHolder135 ^ 82782421537620L;
                                                                                                                var24_17 = (int)(Internal36 >>> 32);
                                                                                                                var25_18 = (int)(Internal36 << 32 >>> 48);
                                                                                                                var26_19 = (int)(Internal36 << 48 >>> 48);
                                                                                                                var27_20 = EnumHolder135 ^ 68871497167393L;
                                                                                                                ReflectionUtil156 = EnumHolder135 ^ 73871184783676L;
                                                                                                                var29_21 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                var30_22 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                var31_23 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                var32_24 = EnumHolder135 ^ 53610322620976L;
                                                                                                                var34_25 = EnumHolder135 ^ 47555183583233L;
                                                                                                                var36_26 = EnumHolder135 ^ 17240615189853L;
                                                                                                                var38_27 = EnumHolder135 ^ 94537746549527L;
                                                                                                                var40_28 = EnumHolder135 ^ 117775136314232L;
                                                                                                                var42_29 = EnumHolder135 ^ 38627276525064L;
                                                                                                                var45_30 = ReflectionInterop.a("A", (long)3835462663598867586L, (long)var6_5);
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (var45_30 != null) break block65;
                                                                                                                                if (var5_4) break block66;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            EnumHolder137 = Mc.H((short)((short)var19_13), (short)((short)var20_14), (int)var21_15).currentScreen instanceof ChatScreen;
                                                                                                                            if (var1Fixall < 0 || var45_30 != null) break block67;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        if (!EnumHolder137) {
                                                                                                                        }
                                                                                                                        ** GOTO lbl70
                                                                                                                    }
                                                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    EnumHolder137 = Mc.H((short)((short)var19_13), (short)((short)var20_14), (int)var21_15).currentScreen instanceof WidgetEditorScreen;
                                                                                                                }
                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                if (!EnumHolder137) break block68;
lbl70:
                                                                                                                // WatermarkWidget sources

                                                                                                                v10 = (Entity)Mc.f(var14_9);
                                                                                                                break block69;
                                                                                                            }
                                                                                                            catch (NumberFormatException v11) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (var2_2 >= 0L && (v10 = Aura.B.hL()) != null) break block69;
                                                                                                                    v12 = AutoCrystal.V;
                                                                                                                    if (var45_30 != null) break block70;
                                                                                                                }
                                                                                                                catch (NumberFormatException v13) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                if (!v12.Z(var22_16)) break block71;
                                                                                                            }
                                                                                                            catch (NumberFormatException v14) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v12 = AutoCrystal.V;
                                                                                                        }
                                                                                                        catch (NumberFormatException v15) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    v16 = v12.A7();
                                                                                                    break block90;
                                                                                                }
                                                                                                v16 = null;
                                                                                            }
                                                                                            v10 = (Entity)v16;
                                                                                        }
                                                                                        var46_31 = v10;
                                                                                        try {
                                                                                            v17 = var46_31;
                                                                                            v18 = var45_30;
                                                                                            if (var1Fixall >= 0) {
                                                                                                if (v18 != null) break block72;
                                                                                                if (v17 == null) break block73;
                                                                                            }
                                                                                            ** GOTO lbl126
                                                                                        }
                                                                                        catch (NumberFormatException v19) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v17 = var46_31;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v18 = var45_30;
lbl126:
                                                                                            // WatermarkWidget sources

                                                                                            if (v18 != null) break block74;
                                                                                            if (!(v17 instanceof LivingEntity)) break block73;
                                                                                        }
                                                                                        catch (NumberFormatException v20) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v17 = var46_31;
                                                                                    }
                                                                                    catch (NumberFormatException v21) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                TargetInfoWidget.n = (LivingEntity)v17;
                                                                            }
                                                                            try {
                                                                                v22 = TargetInfoWidget.u;
                                                                                v23 = var46_31;
                                                                                if (var1Fixall < 0 || var45_30 != null) break block75;
                                                                                if (v23 == null) break block76;
                                                                            }
                                                                            catch (NumberFormatException v24) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v23 = var46_31;
                                                                        }
                                                                        try {
                                                                            v25 = v23.isAlive();
                                                                            if (var45_30 != null) break block77;
                                                                            if (v25 == 0) {
                                                                            }
                                                                            ** GOTO lbl210
                                                                        }
                                                                        catch (NumberFormatException v26) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v25 = TargetInfoWidget.d;
                                                                }
                                                                var47_32 = v25;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v27 = 1;
                                                                            v28 /* !! */  = var47_32;
                                                                            if (var2_2 < 0L || var45_30 != null) break block78;
                                                                            if (v27 > v28 /* !! */ ) break block79;
                                                                        }
                                                                        catch (NumberFormatException v29) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v27 = var47_32;
                                                                        if (var45_30 != null) break block80;
                                                                    }
                                                                    catch (NumberFormatException v30) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v28 /* !! */  = (int)TargetInfoWidget.d("k", (int)19306, (long)(8407383332013950956L ^ var6_5));
                                                                }
                                                                catch (NumberFormatException v31) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                if (v27 >= v28 /* !! */ ) break block81;
                                                                v27 = 1;
                                                                break block80;
                                                            }
                                                            catch (NumberFormatException v32) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v27 = 0;
                                                        break block80;
                                                    }
                                                    v27 = 0;
                                                }
                                                try {
                                                    if (v27 == 0) break block82;
lbl210:
                                                    // WatermarkWidget sources

                                                    v33 = 1.0f;
                                                    break block83;
                                                }
                                                catch (NumberFormatException v34) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v33 = 0.0f;
                                        }
                                        try {
                                            try {
                                                v22.j(v33, var27_20);
                                                v35 = var45_30;
                                                if (var1Fixall >= 0) {
                                                    if (v35 != null) break block65;
                                                    if (!(TargetInfoWidget.u.a() <= 0.0f)) break block66;
                                                }
                                                ** GOTO lbl255
                                            }
                                            catch (NumberFormatException v36) {
                                                throw new NumberFormatException();
                                            }
                                            TargetInfoWidget.n = null;
                                        }
                                        catch (NumberFormatException v37) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var4_3.getMatrices().pushMatrix();
                                    var4_3.getMatrices().translate(this.Q(var12_8) + 60.0f, this.b(var8_6) + 28.5f);
                                    var4_3.getMatrices().scale(Math.clamp(TargetInfoWidget.u.a(), 0.0f, WatermarkWidget.0f), Math.clamp(TargetInfoWidget.u.a(), 0.0f, WatermarkWidget.0f));
                                    var4_3.getMatrices().translate(-(this.Q(var12_8) + 60.0f), -(this.b(var8_6) + 28.5f));
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v35 = var45_30;
lbl255:
                                                        // WatermarkWidget sources

                                                        if (v35 != null) break block84;
                                                        if (TargetInfoWidget.n == null) break block85;
                                                    }
                                                    catch (NumberFormatException v38) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v39 = var5_4;
                                                    if (var1Fixall < 0 || var45_30 != null) break block86;
                                                }
                                                catch (NumberFormatException v40) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!v39) {
                                                }
                                                ** GOTO lbl336
                                            }
                                            catch (NumberFormatException v41) {
                                                throw new NumberFormatException();
                                            }
                                            v42 = this;
                                            v43 = var4_3.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v43, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312647189672440314L ^ var6_5)));
                                            WidgetBase.x(v42, v43, this.Q(var12_8), var40_28, this.b(var8_6), 120.0f, 57.0f, 0.0f, false, (int)TargetInfoWidget.d("k", (int)18581, (long)(8981391773315580979L ^ var6_5)), null);
                                            v44 = this;
                                            v45 = var4_3.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v45, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312647189672440314L ^ var6_5)));
                                            WidgetBase.x(v44, v45, this.Q(var12_8) + (float)TargetInfoWidget.d("k", (int)19516, (long)(2302834703294939287L ^ var6_5)), var40_28, this.b(var8_6) + (float)WatermarkWidget, 36.0f, 36.0f, 1.0f, false, (int)TargetInfoWidget.d("k", (int)1514, (long)(2170418107301431633L ^ var6_5)), null);
                                            v46 = this;
                                            v47 = var4_3.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v47, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312647189672440314L ^ var6_5)));
                                            WidgetBase.x(v46, v47, this.Q(var12_8) + (float)TargetInfoWidget.d("k", (int)11801, (long)(932797178670785181L ^ var6_5)), var40_28, this.b(var8_6) + (float)WatermarkWidget, 36.0f, 17.0f, 1.0f, false, (int)TargetInfoWidget.d("k", (int)8932, (long)(98420380770152010L ^ var6_5)), null);
                                            v48 = this;
                                            v49 = var4_3.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v49, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312647189672440314L ^ var6_5)));
                                            WidgetBase.x(v48, v49, this.Q(var12_8) + (float)TargetInfoWidget.d("k", (int)11036, (long)(7725992885090035638L ^ var6_5)), var40_28, this.b(var8_6) + (float)TargetInfoWidget.d("k", (int)28231, (long)(2741903276104409851L ^ var6_5)), 36.0f, 17.0f, 1.0f, false, (int)TargetInfoWidget.d("k", (int)8932, (long)(98420380770152010L ^ var6_5)), null);
                                            v50 = TargetInfoWidget.n instanceof PlayerEntity;
                                            if (var1Fixall < 0 || var45_30 != null) break block87;
                                        }
                                        catch (NumberFormatException v51) {
                                            throw new NumberFormatException();
                                        }
                                        if (v50 == 0) break block88;
                                    }
                                    catch (NumberFormatException v52) {
                                        throw new NumberFormatException();
                                    }
                                    v53 = TargetInfoWidget.n;
                                    Intrinsics.checkNotNull(v53, (String)TargetInfoWidget.b("j", (int)20056, (long)(7918291263362856310L ^ var6_5)));
                                    this.z(var42_29, var4_3, EntityUtil31.V((PlayerEntity)v53, var38_27), var5_4);
                                }
                                catch (NumberFormatException v54) {
                                    throw new NumberFormatException();
                                }
                            }
                            v50 = TargetInfoWidget.d;
                        }
                        try {
                            if (v50 > 0) {
                                v55 = this;
                                v56 = var4_3.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v56, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312647189672440314L ^ var6_5)));
                                WidgetBase.x(v55, v56, this.Q(var12_8), var40_28, this.b(var8_6), 120.0f, 55.0f, Math.clamp(((float)TargetInfoWidget.d + 5.0f + ProjectionUtil.A.s(var34_25)) / 20.0f, 0.0f, 1.0f), false, (int)TargetInfoWidget.d("k", (int)8932, (long)(98420380770152010L ^ var6_5)), null);
                            }
                        }
                        catch (NumberFormatException v57) {
                            throw new NumberFormatException();
                        }
                        try {
                            this.Z(120.0f, 55.0f);
                            if (var2_2 <= 0L) break block84;
                            if (var45_30 == null) break block85;
lbl336:
                            // WatermarkWidget sources

                            this.F(var24_17, var25_18, var4_3, (char)var26_19);
                            v58 = this;
                            v59 = var4_3;
                            v60 = TargetInfoWidget.n;
                            v61 = v60;
                            Intrinsics.checkNotNull(v60);
                            if (var45_30 != null) break block89;
                        }
                        catch (NumberFormatException v62) {
                            throw new NumberFormatException();
                        }
                        var44_33 = v61;
                        v58.S(v59, var16_10, (short)var17_11, (char)var18_12, var44_33);
                        v39 = TargetInfoWidget.n instanceof PlayerEntity;
                    }
                    try {
                        if (v39) {
                            v63 = TargetInfoWidget.n;
                            Intrinsics.checkNotNull(v63, (String)TargetInfoWidget.b("j", (int)6739, (long)(8399632191859794282L ^ var6_5)));
                            this.z(var42_29, var4_3, EntityUtil31.V((PlayerEntity)v63, var38_27), true);
                            v64 = TargetInfoWidget.n;
                            Intrinsics.checkNotNull(v64, (String)TargetInfoWidget.b("j", (int)6739, (long)(8399632191859794282L ^ var6_5)));
                            this.i(var4_3, var36_26, (PlayerEntity)v64);
                        }
                    }
                    catch (NumberFormatException v65) {
                        throw new NumberFormatException();
                    }
                    v58 = this;
                    v59 = var4_3;
                    v66 = TargetInfoWidget.n;
                    v61 = v66;
                    Intrinsics.checkNotNull(v66);
                }
                v58.a(var10_7, v59, v61);
            }
            ReflectionUtil61.H(var29_21, var30_22, (char)var31_23).x(var4_3, StringsKt.dropLast((String)TargetInfoWidget.b("j", (int)24752, (long)(6813054987649342349L ^ var6_5)), (int)(TargetInfoWidget.d("k", (int)5084, (long)(3558776802112741217L ^ var6_5)) - Math.clamp((long)TargetInfoWidget.d, 0, (int)TargetInfoWidget.d("k", (int)22109, (long)(13407511466498799L ^ var6_5))))), this.Q(var12_8) + 59.0f, this.b(var8_6) + 19.0f, (int)TargetInfoWidget.d("k", (int)13777, (long)(7059718036029389156L ^ var6_5)), var32_24);
            var4_3.getMatrices().popMatrix();
        }
    }

    private final void i(DrawContext drawContext, long l10, PlayerEntity playerEntity) {
        Object object;
        DrawContext drawContext2;
        LambdaFn10 fc2;
        long l11;
        long l12;
        long l13;
        block10: {
            int n10;
            block8: {
                int n11;
                block9: {
                    int n12;
                    CallSite callSite;
                    int n13;
                    int n14;
                    int n15;
                    block6: {
                        int n16;
                        long l14;
                        int n17;
                        int n18;
                        int n19;
                        block7: {
                            long l15 = l10 = c ^ l10;
                            long l16 = l15 ^ 0x207BD05D849EL;
                            n15 = (int)(l16 >>> 32);
                            n14 = (int)(l16 << 32 >>> 48);
                            n13 = (int)(l16 << 48 >>> 48);
                            l13 = l15 ^ 0x2410734FA1B5L;
                            l12 = l15 ^ 0x2A610D6C80D9L;
                            long l17 = l15 ^ 0x6144FEDDAAAFL;
                            n19 = (int)(l17 >>> 48);
                            n18 = (int)(l17 << 16 >>> 48);
                            n17 = (int)(l17 << 32 >>> 32);
                            long l18 = l15 ^ 0x2C311F29E141L;
                            l14 = l18 >>> 16;
                            n16 = (int)(l18 << 48 >>> 48);
                            l11 = l15 ^ 0x1F3C09AFEEEEL;
                            callSite = ReflectionInterop.a("A", (long)-2839467149193221856L, (long)l10);
                            try {
                                n12 = d;
                                if (callSite != null) break block6;
                                if (n12 <= 0) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return;
                        }
                        drawContext.getMatrices().pushMatrix();
                        drawContext.getMatrices().translate(this.Q(l12) + 83.0f, this.b(l13) + 3.5f);
                        drawContext.getMatrices().scale(0.8f, 0.8f);
                        drawContext.drawItem(playerEntity.getMainHandStack(), 0, 0);
                        drawContext.drawStackOverlay(Mc.H((short)((short)n19), (short)((short)n18), (int)n17).textRenderer, playerEntity.getMainHandStack(), 0, 0);
                        drawContext.drawItem(playerEntity.getOffHandStack(), (int)TargetInfoWidget.d("k", (int)20880, (long)(0x331E9F61E59F309DL ^ l10)), 0);
                        drawContext.drawStackOverlay(Mc.H((short)((short)n19), (short)((short)n18), (int)n17).textRenderer, playerEntity.getOffHandStack(), (int)TargetInfoWidget.d("k", (int)20880, (long)(0x331E9F61E59F309DL ^ l10)), 0);
                        drawContext.drawItem(Items.TOTEM_OF_UNDYING.getDefaultStack(), 0, (int)TargetInfoWidget.d("k", (int)6547, (long)(0x720AA143CAECF896L ^ l10)));
                        drawContext.getMatrices().popMatrix();
                        n12 = ServerPlayers.c.s(playerEntity, l14, (short)n16);
                    }
                    n11 = n12;
                    try {
                        try {
                            fc2 = ReflectionUtil61.H(n15, n14, (char)n13);
                            drawContext2 = drawContext;
                            n10 = n11;
                            if (callSite != null) break block8;
                            if (n10 != 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = "-";
                        break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = n11;
            }
            object = "-" + n10;
        }
        float f10 = this.Q(l12) + 105.0f;
        float f11 = this.b(l13) + 28.5f;
        Color color = Color.white;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)TargetInfoWidget.b("j", (int)3142, (long)(0x41DCB319D7525ACFL ^ l10))));
        fc2.R(drawContext2, (String)object, f10, f11, l11, color);
    }

    private final void S(DrawContext drawContext, int n10, short s10, char c10, LivingEntity livingEntity) {
        long l10;
        int n11;
        int n12;
        int n13;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        block4: {
            block5: {
                long l17 = l16 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
                l15 = l17 ^ 0x69930B2CAA6AL;
                l14 = l17 ^ 0x5979C57C67CL;
                l13 = l17 ^ 0x67E2750F8B06L;
                l12 = l17 ^ 0x6DCEA8D388F6L;
                l11 = l17 ^ 0x352F617301A0L;
                long l18 = l17 ^ 0x2CC786BEA170L;
                n13 = (int)(l18 >>> 48);
                n12 = (int)(l18 << 16 >>> 48);
                n11 = (int)(l18 << 32 >>> 32);
                l10 = l17 ^ 0x496A0D36D286L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3222499052267412737L, (long)l16);
                try {
                    try {
                        if (callSite != null) break block4;
                        if (livingEntity instanceof PlayerEntity) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            drawContext.getMatrices().pushMatrix();
        }
        float f10 = (10.0f - Math.clamp(R.a(), 0.0f, 10.0f)) / WatermarkWidget.0f;
        float f11 = f10 * (float)Math.sin((float)livingEntity.age + ProjectionUtil.A.s(l14));
        float f12 = f10 * (float)Math.cos((float)livingEntity.age + ProjectionUtil.A.s(l14));
        float f13 = f10 * f11;
        drawContext.getMatrices().translate(this.Q(l13) + 46.0f + 14.0f + f13, this.b(l15) + 7.0f + 14.0f - f12);
        drawContext.getMatrices().rotate((float)Math.toRadians(f11));
        drawContext.getMatrices().scale(1.0f - (float)livingEntity.hurtTime / 100.0f, 1.0f - (float)livingEntity.hurtTime / 100.0f);
        drawContext.getMatrices().translate(-(this.Q(l13) + 46.0f + 14.0f + f13), -(this.b(l15) + 7.0f + 14.0f - f12));
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)TargetInfoWidget.b("j", (int)27863, (long)(0x3415D4CF6025319AL ^ l16))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, WatermarkWidget, false, 4, l11, null);
        GpuTextureView gpuTextureView = Mc.H((short)n13, (short)n12, n11).getTextureManager().getTexture(((AbstractClientPlayerEntity)livingEntity).getSkin().body().texturePath()).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)TargetInfoWidget.b("j", (int)14374, (long)(0xDEB7452775A6574L ^ l16))));
        GpuTextureView gpuTextureView2 = gpuTextureView;
        float f14 = this.Q(l13) + 46.0f;
        float f15 = this.b(l15) + 7.0f;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)TargetInfoWidget.b("j", (int)5047, (long)(0x60D430348CADCEFCL ^ l16))));
        RenderUtil.w(RenderUtil.E, ib2, f14, f15, 28.0f, 28.0f, color, null, null, null, l12, 0.125f, 0.125f, 0.25f, 0.25f, (int)TargetInfoWidget.d("k", (int)26009, (long)(0x7A4F9B8DB3358F5EL ^ l16)), null);
        float f16 = this.Q(l13) + 44.0f;
        float f17 = this.b(l15) + 5.0f;
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)TargetInfoWidget.b("j", (int)5047, (long)(0x60D430348CADCEFCL ^ l16))));
        RenderUtil.w(RenderUtil.E, ib2, f16, f17, 32.0f, 32.0f, color2, null, null, null, l12, 0.625f, 0.125f, 0.75f, 0.25f, (int)TargetInfoWidget.d("k", (int)26009, (long)(0x7A4F9B8DB3358F5EL ^ l16)), null);
        RenderPipeline renderPipeline = ShaderManager.S.W();
        Framebuffer framebuffer = Mc.H((short)n13, (short)n12, n11).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)TargetInfoWidget.b("j", (int)26730, (long)(0x4DF420A44DA5352BL ^ l16))));
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l10, null, null, (Matrix3x2f)drawContext.getMatrices(), MapsKt.mapOf(TuplesKt.AutoArmor(TargetInfoWidget.b("j", (int)17823, (long)(0x58984A4E0F1E98D3L ^ l16)), gpuTextureView2)), (int)TargetInfoWidget.d("k", (int)14750, (long)(0x3561C1F70F1FD353L ^ l16)), null);
        drawContext.getMatrices().scale(1.0f, 1.0f);
        drawContext.getMatrices().popMatrix();
    }

    private final void F(int n10, int n11, DrawContext drawContext, char c10) {
        block38: {
            CallSite callSite;
            Iterable iterable;
            GpuTextureView gpuTextureView;
            PolygonRenderPass ib2;
            long l10;
            long l11;
            int n12;
            int n13;
            int n14;
            long l12;
            long l13;
            long l14;
            block34: {
                boolean bl2;
                boolean bl3;
                block35: {
                    boolean bl4;
                    ReflectionUtil03 _d2;
                    Object object;
                    Iterator iterator2;
                    boolean bl5;
                    Collection<Object> collectioPhaseWidget;
                    Iterator iterator3;
                    block33: {
                        block30: {
                            boolean bl6;
                            block31: {
                                long l15 = l14 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
                                l13 = l15 ^ 0xCF0885EE3AAL;
                                l12 = l15 ^ 0x64A9BCDAAD20L;
                                long l16 = l15 ^ 0x3C48757A2476L;
                                long l17 = l15 ^ 0x25A092B784A6L;
                                n14 = (int)(l17 >>> 48);
                                n13 = (int)(l17 << 16 >>> 48);
                                n12 = (int)(l17 << 32 >>> 32);
                                l11 = l15 ^ 0x7B8AE43365EAL;
                                l10 = l15 ^ 0x400D193FF750L;
                                VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
                                Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)TargetInfoWidget.b("j", (int)30918, (long)(0x7B6AB5DBA5790044L ^ l14))));
                                ib2 = new PolygonRenderPass(vertexFormat, Z.size(), false, 4, l16, null);
                                CallSite callSite2 = ReflectionInterop.a("A", (long)-679644110019606743L, (long)l14);
                                GpuTextureView gpuTextureView2 = Mc.H((short)n14, (short)n13, n12).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView();
                                Intrinsics.checkNotNullExpressionValue(gpuTextureView2, (String)((Object)TargetInfoWidget.b("j", (int)6203, (long)(0x960B3E7AD0560A7L ^ l14))));
                                gpuTextureView = gpuTextureView2;
                                iterable = Z;
                                bl3 = false;
                                iterator3 = iterable;
                                collectioPhaseWidget = new ArrayList();
                                callSite = callSite2;
                                bl5 = false;
                                iterator2 = iterator3.iterator();
                                while (iterator2.hasNext()) {
                                    block32: {
                                        object = iterator2.next();
                                        _d2 = (ReflectionUtil03)object;
                                        bl4 = false;
                                        try {
                                            try {
                                                if (n11 < 0) break block30;
                                                bl6 = _d2.r();
                                                if (callSite != null) break block31;
                                                if (callSite != null) break block32;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (!bl6) continue;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        collectioPhaseWidget.add(object);
                                    }
                                    if (callSite == null) continue;
                                    break;
                                }
                                iterable = (List)collectioPhaseWidget;
                                if (c10 <= '\u0000') break block30;
                                bl6 = false;
                            }
                            bl3 = bl6;
                        }
                        block13: for (Collection<Object> collectioPhaseWidget : iterable) {
                            ReflectionUtil03 _d3 = (ReflectionUtil03)((Object)collectioPhaseWidget);
                            boolean bl7 = false;
                            object = RenderUtil.E.e(l11, ColorPalette.I.O(), (1.0f - ((float)_d3.G() + ProjectionUtil.A.s(l13)) / 10.0f) * 0.8f);
                            try {
                                RenderUtil.w(RenderUtil.E, ib2, RenderUtil.E.i(_d3.z(), _d3.Q(), ProjectionUtil.A.s(l13)), RenderUtil.E.i(_d3.X(), _d3.U(), ProjectionUtil.A.s(l13)), 10.0f, 10.0f, object, null, null, null, l12, EnumHolder105.FIREFLY_ALT.Z(), EnumHolder105.FIREFLY_ALT.q(), EnumHolder105.FIREFLY_ALT.n(), EnumHolder105.FIREFLY_ALT.k(), (int)TargetInfoWidget.d("k", (int)30729, (long)(0x669B5BA947C23715L ^ l14)), null);
                                do {
                                    CallSite callSite3 = callSite;
                                    if (n11 >= 0) {
                                        if (callSite3 != null) break block33;
                                        callSite3 = callSite;
                                    }
                                    if (callSite3 == null) continue block13;
                                } while (n11 < 0);
                                break;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        iterable = Z;
                        bl3 = false;
                    }
                    iterator3 = iterable;
                    collectioPhaseWidget = new ArrayList();
                    bl5 = false;
                    iterator2 = iterator3.iterator();
                    while (iterator2.hasNext()) {
                        boolean bl8;
                        block36: {
                            block37: {
                                object = iterator2.next();
                                _d2 = (ReflectionUtil03)object;
                                bl4 = false;
                                try {
                                    try {
                                        if (n10 <= 0) break block34;
                                        bl2 = _d2.r();
                                        if (callSite != null) break block35;
                                        if (callSite != null) break block36;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block37;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl8 = true;
                                break block36;
                            }
                            bl8 = false;
                        }
                        if (!bl8) continue;
                        collectioPhaseWidget.add(object);
                        if (callSite == null) continue;
                        break;
                    }
                    iterable = (List)collectioPhaseWidget;
                    if (n10 < 0) break block34;
                    bl2 = false;
                }
                bl3 = bl2;
            }
            block16: for (Collection<Object> collectioPhaseWidget : iterable) {
                ReflectionUtil03 _d4 = (ReflectionUtil03)((Object)collectioPhaseWidget);
                boolean bl9 = false;
                try {
                    float f10 = RenderUtil.E.i(_d4.z(), _d4.Q(), ProjectionUtil.A.s(l13));
                    float f11 = RenderUtil.E.i(_d4.X(), _d4.U(), ProjectionUtil.A.s(l13));
                    Color color = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(color, (String)((Object)TargetInfoWidget.b("j", (int)18262, (long)(0x40A664EB53D0BFCFL ^ l14))));
                    RenderUtil.w(RenderUtil.E, ib2, f10, f11, 6.0f, 6.0f, RenderUtil.E.e(l11, color, 1.0f - ((float)_d4.G() + ProjectionUtil.A.s(l13)) / 60.0f), null, null, null, l12, EnumHolder105.DROP.Z(), EnumHolder105.DROP.q(), EnumHolder105.DROP.n(), EnumHolder105.DROP.k(), (int)TargetInfoWidget.d("k", (int)26009, (long)(0x7A4F92EAA73CAA88L ^ l14)), null);
                    do {
                        CallSite callSite4 = callSite;
                        if (n11 > 0) {
                            if (callSite4 != null) break block38;
                            callSite4 = callSite;
                        }
                        if (callSite4 == null) continue block16;
                    } while (n10 < 0);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            RenderPipeline renderPipeline = ShaderManager.S.t();
            Framebuffer framebuffer = Mc.H((short)n14, (short)n13, n12).getFramebuffer();
            Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)TargetInfoWidget.b("j", (int)31528, (long)(0x5A9A3501645203B8L ^ l14))));
            PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l10, null, null, (Matrix3x2f)drawContext.getMatrices(), MapsKt.mapOf(TuplesKt.AutoArmor(TargetInfoWidget.b("j", (int)12853, (long)(0x7287C64750B44AA6L ^ l14)), gpuTextureView)), (int)TargetInfoWidget.d("k", (int)12935, (long)(0x30FCEF565C7EFD95L ^ l14)), null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void a(long var1Fixall, DrawContext var3_2, LivingEntity var4_3) {
        block15: {
            block14: {
                block13: {
                    EnumHolder135 = var1Fixall = TargetInfoWidget.c ^ var1Fixall;
                    var5_4 = EnumHolder135 ^ 90797360769140L;
                    var7_5 = EnumHolder135 ^ 47776542529090L;
                    var9_6 = EnumHolder135 ^ 40693372008238L;
                    Proxy = EnumHolder135 ^ 80646855434484L;
                    var11_7 = (int)(Proxy >>> 32);
                    var12_8 = (int)(Proxy << 32 >>> 48);
                    var13_9 = (int)(Proxy << 48 >>> 48);
                    var14_10 = EnumHolder135 ^ 52833144437780L;
                    var16_11 = EnumHolder135 ^ 48840678325833L;
                    var18_12 = EnumHolder135 ^ 57670374310186L;
                    var20_13 = EnumHolder135 ^ 85911592634312L;
                    var22_14 = EnumHolder135 ^ 18003114121497L;
                    var24_15 = EnumHolder135 ^ 7902139738711L;
                    var27_16 = RenderUtil.E.e(var14_10, ColorPalette.I.O(), 0.8f);
                    var28_17 = RenderUtil.E.e(var14_10, ColorPalette.I.O(), 0.3f);
                    var26_18 = ReflectionInterop.a("A", (long)-1193699300108575017L, (long)var1Fixall);
                    try {
                        try {
                            if (var26_18 != null) break block13;
                            if (var4_3 instanceof PlayerEntity) {
                            }
                            ** GOTO lbl41
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw new NumberFormatException();
                        }
                        TargetInfoWidget.R.j(NameTags.CatleanPacket.D((PlayerEntity)var4_3, NameTags.t.R(var16_11), var18_12), var5_4);
                    }
                    catch (NumberFormatException Internal36) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (var1Fixall <= 0L || var26_18 == null) break block14;
lbl41:
                    // WatermarkWidget sources

                    TargetInfoWidget.R.j(var4_3.getHealth() + var4_3.getAbsorptionAmount(), var5_4);
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
            }
            var29_19 = 0.0f;
            var30_20 = EntityUtil31.p(var4_3, var20_13);
            var31_22 = false;
            block8: for (T var33_26 : var30_20) {
                var34_27 = (ItemStack)var33_26;
                var35_28 = false;
                EnumHolder136 = var29_19 + (float)(var34_27.getMaxDamage() - var34_27.getDamage());
                if (var1Fixall > 0L) {
                    var29_19 = EnumHolder136;
                    try {
                        while (var26_18 == null) {
                            if (var26_18 == null) continue block8;
                            if (var1Fixall < 0L) continue;
                            break block8;
                        }
                        break;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                }
                break block15;
            }
            EnumHolder136 = RangesKt.coerceIn(var29_19 / 2035.0f, 0.0f, 1.0f);
        }
        var30_21 = EnumHolder136;
        var31_23 = TargetInfoWidget.R.a() / 20.0f;
        var32_25 = Math.clamp(var31_23, 0.0f, 1.0f);
        ReflectionUtil157 = var3_2.getMatrices();
        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)TargetInfoWidget.b("j", (int)2790, (long)(8029775203408866176L ^ var1Fixall)));
        ReflectionUtil02.M(ReflectionUtil157, this.Q(var9_6) + (float)3, this.b(var7_5) + (float)TargetInfoWidget.d("k", (int)30630, (long)(6242531670936756555L ^ var1Fixall)), 114.0f, 4.0f, 1.0f, var11_7, 1.0f, 1.0f, (char)var12_8, 1.0f, var28_17, var28_17, 0.0f, 0.0f, (short)var13_9, 0.0f, (int)TargetInfoWidget.d("k", (int)21696, (long)(8309672957874242108L ^ var1Fixall)), null);
        RenderUtil08 = var3_2.getMatrices();
        Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312554920710761391L ^ var1Fixall)));
        ReflectionUtil02.M(RenderUtil08, this.Q(var9_6) + (float)3, this.b(var7_5) + (float)TargetInfoWidget.d("k", (int)29895, (long)(9071564243014361648L ^ var1Fixall)), 114.0f * var30_21, 4.0f, WatermarkWidget.0f, var11_7, 1.0f, 1.0f, (char)var12_8, 1.0f, var27_16, var27_16, 0.0f, 0.0f, (short)var13_9, 0.0f, (int)TargetInfoWidget.d("k", (int)20706, (long)(3607069474773009926L ^ var1Fixall)), null);
        ItemUtil10 = var3_2.getMatrices();
        Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312554920710761391L ^ var1Fixall)));
        ReflectionUtil02.M(ItemUtil10, this.Q(var9_6) + (float)3, this.b(var7_5) + (float)TargetInfoWidget.d("k", (int)4934, (long)(1924023145203254701L ^ var1Fixall)), 114.0f, 9.0f, WatermarkWidget.0f, var11_7, 1.0f, 1.0f, (char)var12_8, 1.0f, var28_17, var28_17, 0.0f, 0.0f, (short)var13_9, 0.0f, (int)TargetInfoWidget.d("k", (int)20706, (long)(3607069474773009926L ^ var1Fixall)), null);
        v10 = var3_2.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v10, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312554920710761391L ^ var1Fixall)));
        ReflectionUtil02.M(v10, this.Q(var9_6) + (float)3, this.b(var7_5) + (float)TargetInfoWidget.d("k", (int)24181, (long)(2756764810898180246L ^ var1Fixall)), 114.0f * var32_25, 9.0f, WatermarkWidget.0f, var11_7, 1.0f, 1.0f, (char)var12_8, 1.0f, var27_16, var27_16, 0.0f, 0.0f, (short)var13_9, 0.0f, (int)TargetInfoWidget.d("k", (int)20706, (long)(3607069474773009926L ^ var1Fixall)), null);
        v11 = ReflectionUtil61.D(var24_15);
        v12 = String.valueOf((double)MathKt.roundToInt((double)TargetInfoWidget.R.a() * 10.0) / 10.0);
        v13 = this.Q(var9_6) + 59.5f;
        v14 = this.b(var7_5) + 48.5f;
        v15 = Color.black;
        Intrinsics.checkNotNullExpressionValue(v15, (String)TargetInfoWidget.b("j", (int)2595, (long)(3784995133287361370L ^ var1Fixall)));
        v11.R(var3_2, v12, v13, v14, var22_14, v15);
        v16 = ReflectionUtil61.D(var24_15);
        v17 = String.valueOf((double)MathKt.roundToInt((double)TargetInfoWidget.R.a() * 10.0) / 10.0);
        v18 = this.Q(var9_6) + 59.0f;
        v19 = this.b(var7_5) + 48.0f;
        v20 = Color.white;
        Intrinsics.checkNotNullExpressionValue(v20, (String)TargetInfoWidget.b("j", (int)13723, (long)(423162454135854330L ^ var1Fixall)));
        v16.R(var3_2, v17, v18, v19, var22_14, v20);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void z(long var1Fixall, DrawContext var3_2, List var4_3, boolean var5_4) {
        block19: {
            block17: {
                block18: {
                    EnumHolder135 = var1Fixall = TargetInfoWidget.c ^ var1Fixall;
                    var6_5 = EnumHolder135 ^ 31751712984421L;
                    var8_6 = EnumHolder135 ^ 9482397111008L;
                    var10_7 = EnumHolder135 ^ 7622305149836L;
                    var12_8 = EnumHolder135 ^ 66556343830127L;
                    var14_9 = EnumHolder135 ^ 21857927411894L;
                    var16_10 = EnumHolder135 ^ 40435932777871L;
                    var21_11 = ReflectionInterop.a("A", (long)3156182365891762805L, (long)var1Fixall);
                    try {
                        Proxy = TargetInfoWidget.d;
                        if (var21_11 != null) break block17;
                        if (Proxy <= 0) break block18;
                    }
                    catch (NumberFormatException ShaderManager) {
                        throw new NumberFormatException();
                    }
                    return;
                }
                Proxy = 4;
            }
            var23_12 = new Pair[Proxy];
            var23_12[0] = new Pair<Float, Float>(Float.valueOf(this.Q(var10_7) + (float)3), Float.valueOf(this.b(var8_6) + (float)WatermarkWidget));
            var23_12[1] = new Pair<Float, Float>(Float.valueOf(this.Q(var10_7) + (float)TargetInfoWidget.d("k", (int)15527, (long)(4069137317683212029L ^ var1Fixall))), Float.valueOf(this.b(var8_6) + (float)WatermarkWidget));
            var23_12[WatermarkWidget] = new Pair<Float, Float>(Float.valueOf(this.Q(var10_7) + (float)TargetInfoWidget.d("k", (int)20880, (long)(3683579381566522312L ^ var1Fixall))), Float.valueOf(this.b(var8_6) + (float)TargetInfoWidget.d("k", (int)17862, (long)(3442664795571246997L ^ var1Fixall))));
            var23_12[3] = new Pair<Float, Float>(Float.valueOf(this.Q(var10_7) + (float)3), Float.valueOf(this.b(var8_6) + (float)TargetInfoWidget.d("k", (int)17862, (long)(3442664795571246997L ^ var1Fixall))));
            var22_13 = CollectionsKt.listOf(var23_12);
            var23_12 = var22_13;
            var24_14 = false;
            var25_15 = 0;
            var26_16 = var23_12.iterator();
            while (var26_16.hasNext()) {
                block24: {
                    block25: {
                        block23: {
                            block20: {
                                block21: {
                                    block22: {
                                        var27_20 = var26_16.next();
                                        var28_21 = var25_15++;
                                        try {
                                            try {
                                                if (var21_11 != null) break block19;
                                                Internal36 = var28_21;
                                                ReflectionUtil156 /* !! */  = var21_11;
                                                if (var1Fixall <= 0L) break block20;
                                                if (ReflectionUtil156 /* !! */  != null) break block21;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            if (Internal36 >= 0) break block22;
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Internal36 = var28_21;
                                }
                                ReflectionUtil156 /* !! */  = var27_20;
                            }
                            var29_22 = (Pair)ReflectionUtil156 /* !! */ ;
                            var30_23 = Internal36;
                            var31_24 = false;
                            var32_25 = ((Number)var29_22.component1()).floatValue();
                            var33_26 = ((Number)var29_22.component2()).floatValue();
                            var34_27 = Color.BLACK;
                            var35_28 = (float)((ItemStack)var4_3.get(3 - var30_23)).getDamage() / (float)((ItemStack)var4_3.get(3 - var30_23)).getMaxDamage();
                            if (!Float.isNaN(var35_28)) {
                                Intrinsics.checkNotNullExpressionValue(Color.WHITE, (String)TargetInfoWidget.b("j", (int)5047, (long)(6977291024962434678L ^ var1Fixall)));
                                Intrinsics.checkNotNullExpressionValue(Color.RED, (String)TargetInfoWidget.b("j", (int)14346, (long)(5977114915594444245L ^ var1Fixall)));
                                var18_17 = (float)((ItemStack)var4_3.get(3 - var30_23)).getDamage() / (float)((ItemStack)var4_3.get(3 - var30_23)).getMaxDamage();
                                var34_27 = RenderUtil.E.c(var12_8, var20_19, var19_18, var18_17);
                            }
                            var36_29 = var34_27;
                            Intrinsics.checkNotNull(var36_29);
                            var34_27 = RenderUtil.E.e(var14_9, var36_29, 0.2f);
                            try {
                                try {
                                    ReflectionUtil157 = var21_11;
                                    if (var1Fixall < 0L) ** GOTO lbl99
                                    if (ReflectionUtil157 != null) break block23;
                                    if (!var5_4) {
                                    }
                                    ** GOTO lbl101
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                ItemUtil10 = TargetInfoWidget.t;
                                v10 = var3_2.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v10, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312587510837554957L ^ var1Fixall)));
                                WidgetBase.x(ItemUtil10, v10, var32_25, var16_10, var33_26, 17.0f, 17.0f, 0.0f, false, (int)TargetInfoWidget.d("k", (int)7814, (long)(6036621166259342553L ^ var1Fixall)), null);
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            ReflectionUtil157 = var21_11;
lbl99:
                            // WatermarkWidget sources

                            if (var1Fixall < 0L) break block24;
                            if (ReflectionUtil157 == null) break block25;
lbl101:
                            // WatermarkWidget sources

                            v12 = var33_26 + (float)TargetInfoWidget.d("k", (int)9319, (long)(476133376874067492L ^ var1Fixall)) * var35_28;
                            v13 = var3_2.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v13, (String)TargetInfoWidget.b("j", (int)2757, (long)(3312587510837554957L ^ var1Fixall)));
                            ReflectionUtil21.f(var32_25, v12, 17.0f, 17.0f * (1.0f - var35_28), WatermarkWidget.0f, var34_27, var34_27, var34_27, var34_27, v13, var6_5, 0.0f, null, (int)TargetInfoWidget.d("k", (int)12500, (long)(7434024506397926032L ^ var1Fixall)), null);
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    var3_2.getMatrices().pushMatrix();
                    var3_2.getMatrices().translate(var32_25 + 0.5f, var33_26);
                    var3_2.drawItem((ItemStack)var4_3.get(3 - var30_23), 0, 0);
                    var3_2.getMatrices().popMatrix();
                    ReflectionUtil157 = var21_11;
                }
                if (ReflectionUtil157 == null) continue;
                break;
            }
            if (var1Fixall > 0L) {
                // empty if block
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private static final boolean q(ReflectionUtil03 var0) {
        block36: {
            block37: {
                block35: {
                    block34: {
                        block32: {
                            block31: {
                                block33: {
                                    block30: {
                                        block28: {
                                            block27: {
                                                block29: {
                                                    block26: {
                                                        EnumHolder135 = var1Fixall = TargetInfoWidget.c ^ 130608412815099L;
                                                        var3_2 = EnumHolder135 ^ 13390982154183L;
                                                        var5_3 = EnumHolder135 ^ 2597022803627L;
                                                        Proxy = ReflectionInterop.a("A", (long)9145130315415670610L, (long)var1Fixall);
                                                        5857302159951592725L ^ var1Fixall;
                                                        Intrinsics.checkNotNullParameter(var0, "it");
                                                        var0.d(var0.Q());
                                                        var0.j(var0.U());
                                                        var0.F(var0.Q() + var0.W());
                                                        var7_4 = Proxy;
                                                        var0.e(var0.U() + var0.w());
                                                        var0.Y(var0.W() * 0.95f);
                                                        var0.v(var0.w() * 0.95f);
                                                        var8_5 = (double)TargetInfoWidget.t.Q(var5_3) + 46.0;
                                                        var10_7 = (double)TargetInfoWidget.t.Q(var5_3) + 74.0;
                                                        var12_8 = var0.Q() + (float)4;
                                                        try {
                                                            try {
                                                                ShaderManager = var8_5 == var12_8 ? 0 : (var8_5 < var12_8 ? -1 : 1);
                                                                if (var7_4 != null) break block26;
                                                                if (ShaderManager > 0) break block27;
                                                            }
                                                            catch (NumberFormatException Internal36) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ShaderManager = var12_8 == var10_7 ? 0 : (var12_8 < var10_7 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (var7_4 != null) break block28;
                                                            if (ShaderManager > 0) break block29;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ShaderManager = (double)true;
                                                        break block28;
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ShaderManager = (double)false;
                                                break block28;
                                            }
                                            ShaderManager = (double)false;
                                        }
                                        if (ShaderManager == false) ** GOTO lbl104
                                        var8_5 = (double)TargetInfoWidget.CatleanPacket.b(var3_2) + 5.0;
                                        var10_7 = (double)TargetInfoWidget.CatleanPacket.b(var3_2) + 33.0;
                                        var12_8 = var0.U() + (float)4;
                                        try {
                                            try {
                                                ReflectionUtil157 = var8_5 == var12_8 ? 0 : (var8_5 < var12_8 ? -1 : 1);
                                                if (var7_4 != null) break block30;
                                                if (ReflectionUtil157 > 0) break block31;
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil157 = var12_8 == var10_7 ? 0 : (var12_8 < var10_7 ? -1 : 1);
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (var7_4 != null) break block32;
                                            if (ReflectionUtil157 > 0) break block33;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil157 = (double)true;
                                        break block32;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ReflectionUtil157 = (double)false;
                                break block32;
                            }
                            ReflectionUtil157 = (double)false;
                        }
                        try {
                            try {
                                try {
                                    if (ReflectionUtil157 != false) break block34;
lbl104:
                                    // WatermarkWidget sources

                                    v12 = var0.r();
                                    if (var7_4 != null) break block35;
                                }
                                catch (NumberFormatException v13) {
                                    throw new NumberFormatException();
                                }
                                if (v12 != 0) break block34;
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                            var0.v(var0.w() + 0.2f);
                            var0.Y(var0.W() * 0.95f);
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                    }
                    v12 = var0.G();
                }
                var8_6 = v12;
                try {
                    var0.r(var8_6 + 1);
                    v16 = var8_6;
                    v17 = var0.r();
                    if (var7_4 != null) break block36;
                    if (v17 == 0) break block37;
                }
                catch (NumberFormatException v18) {
                    throw new NumberFormatException();
                }
                1073651623193770999L ^ var1Fixall;
                v17 = 10;
                break block36;
            }
            9110944310294340273L ^ var1Fixall;
            v17 = 60;
        }
        try {
            v19 = v16 > v17;
        }
        catch (NumberFormatException v20) {
            throw new NumberFormatException();
        }
        return v19;
    }

    private static final boolean Z(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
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
                                TargetInfoWidget.c = KeyCombiner.a(4804202135847416424L, 6994608326968796258L, MethodHandles.lookup().lookupClass()).a(43658201931961L);
                                EnumHolder135 = var31 = TargetInfoWidget.c ^ 113247798346945L;
                                Proxy = EnumHolder135 ^ 71145291142897L;
                                var33Fixall = Proxy >>> 16;
                                var35_2 = (int)(Proxy << 48 >>> 48);
                                ShaderManager = EnumHolder135 ^ 100194736765080L;
                                var36_3 = (int)(ShaderManager >>> 48);
                                var37_4 = (int)(ShaderManager << 16 >>> 48);
                                var38_5 = (int)(ShaderManager << 32 >>> 32);
                                TargetInfoWidget.j = new HashMap<K, V>(13);
                                var22_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_7 = 1; var23_7 < 8; ++var23_7) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_7] = (byte)(var31 << var23_7 * 8 >>> 56);
                                }
                                var22_6.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_8 = new String[23];
                                var27_9 = 0;
                                var26_10 = "\u00bb\u0019\u00a6\u009c\u001b\f\u00cd\u00b8\u00d8*\u00c6\u0001Tq\u00c7\u001f8\u00f3\r\u00e0S\u009c)\u0013U\u00ee;\u00ae\u0019\u00f3\u00bc\u00e4\u00d33\bL\u00a6@}\u00b7#s^\u00ae\u00d0\"W\u0097\u008e\u00cf>\u008c\u00b6\u00c2B\u0006\u00ae\u001f\u007f\u00c3\u00ca4\u00f8\u00fc\u00aaCG\u00bd\u00ea\u00b6\u00cb\u00c8\u0090\u0018(\u0087VJ\u00ba\u00a5N\u009d\u007f\u00fc!\u00b8\u00d7A\u00ea\u0013h\u0082\n\u00eb\u009b\u00edY\u008ex\u0011\u00bc\u0016\u00c7\"\u0083\u00f0|S\u00baHh.f\u0093\u0080kZf\u0095\u00d5\u00a8\u00b2g\u00d5(8\u0015\u001f\u0001\u00af\u00fc\u00f9\u00c9gK@\u0003\u0084\u00aa\t\u0000\u0085r\u00c8\u0013dm\u00fb\u00dd\u00e1Y.^\u0001\u0088l\u00b6\u00f6nU_\u0011AY\u00a8\u001aM+\u00c6\u00ca> \u00d9\u00a6\u00e79\"'XM\u00a0\u00a3\u0005\u00c2\u0001\u0014\u00f2\u00e5\u00a7\u00d3\u00f4\u008e\u00a0\u00fcyq\u0015=\u00abM\u00b5\u0085\u00e4\u00dff(A\u0017D\u00d4\u0015\\\u0007$\u0017\u00d9w\u00a40\u0010(\u00afC\u00a3\u00ccf\u00ad$\u00d8\u00054{l\u00e3e\u00f1\u00180\u00fa\u00d1I\u00a7\u00b7]@G\u00f27\u001f\u0080\u00c4\t\u00cb[\u00ac\u00a4\u00dc\u00bb\u00fd\u0010 8\u0018\u009b\u0081}\u00f5\u0086\u00fb\u0092\u009aq7_(Ca\u0090k\u00eaz\u00a5&S\u00d6\u00f7\u00d0~3\u00a3\u00de\\s.\u00d7\u00fd\u00f4\u00a1\u0010d\u00a0\u008c\u00c9[;o\u00eb6\u00c1\u008b\u00c1\u00b7\u00d4\u00e1\u00d4\u00ce\u008f\u0014 \u0010\u00a4\u00a0a\u008ck\u00bfg\u0098\u009a\u00dd}\u00f3\u0090x\u001d\u00ebX\u0094g\u008ey\u009cT\u0093\u0097\u00ce/jv\u00eb\u00ec\u0010W\u00a8\u00ec\TargetInfoWidget\u00c1\u00b0\u00c6\u0004\u00f5\u001e!\u0086\u00ea\u0002\u00d9 \u00a5\u0093\u00c4@hB\u0098\u00cd}\u00cb9\u00b0\u00af\u00964zRka\u009b9\u00ba\u0012\u001c\u001c\u00b21?,'q\u00f6(M\u00d7_\u0084Y\u009ca\u001d;K\u00f43\"\u0016\u0016\u0099\u00e6\u00e8V\u0011\u00e9\u00a1\u009b\u0082.\u00ad\u00e9\u0092\u00d9\u0090uD\u0097<+\u00fa\u00fbk\u0086U \u0010\u00a9\u009b\u0080\u0003\u00e9FW\u00d4\u001dRU\u00ban\u0015\u00d7\u00c5\u00adk\u00d5D\u00b3\u00efGWO\u0098&\u009d33\u0099\u00103\u001dP\u00ee\u00e0i7\u00ac\u0000\u0099\u00a4(\u0096A!\u00a4(o\u0088f  \u00c9d\u0083\u00a5\u0016;\u00e4\u000f\u00aab\u008d\u009c\u00a5\u00d9\u00f6\u0094T\u00bf\u00b8>\u00a5\u0087S\u00d2\u00fa\u00aa\t\u00cd\u0085\u00b0\b[j{)\u0010\u00a2\u0013R\u00d6:~\u0097\u0017\u00ceaZA>\u00ad\u00ff\u00c2\u0010\u0091WSF\u00bc\u00de'\u00f5\u00ed\u00f1 \u001c\u00a8\u001a-\u0015 l\u00fe\u00c2\\X\u0013\u001b\u00fd)C\u0091\u00c8\u007f'\u008a\u00de\u00c0\u00c0@\u0014\u000f5\u0012\u00fc\u0094\u00f4\u0007,\u00d5\u00f2DG\u0010W\u000e\u00ebo\u00eb\u008b(\u00e1\u00fd\rMU\u00bb\u00ae\u00c1\u00c5\u0010X\u0093#Q\u00bewwI`D$\u00dd\u00cf\u00b7\u00ef\u009e0*\u008e\u00da\f\u0012\u00f0\u00ec\u00ce\b\u0095J\u0017QF;\u0001\u00c5G\u00a5v}G\u0006M\u00b0\u00f9\u00bbF\u00fdy[+\u00c2\u00d5q\u00e4\u008f@\u00a9\u00a4c\u0080\u00d5\u0001*\u0018\u0089Y\u0088\b\u0083.D`\u00ffR\u00aa\u0093\u0000\u000e\u009d\u00af\u00f2\u000f`\u00ac\u008e\u00118\u00d2E\u00dc\u009c\u0099\u00beo3\"\u009c\u00a7\u00d4\u00dc\u00c8\u0089Qsk\u0013{\b:\u00ae!\u00a8\u00f1\NoServerSlot\u00f2a\u00d4\u0017\u00e6\u0095\u00df^Em\u00b1\u0091\u00d9\u000e\u00b9\u00a2\u008c\u00e9}\u00da@JD\u009c{T\u00fbyW\u00f3\u0005R\u00e0\u00b6[\u00aa\u0003\u0097V\u00d4\r_\nSO\u0088\u0018Z\u00c6\u00e7\u00d5t\u00bb9\u00cf\u000e\u00af^&\u00d3\u009dH\u00d6\b\u0083\u00dd_\u0014:rV\u00c5\u00a5\u00b4\\\u00b76\u009a\u00cc\u009f\u00cb\u0091\u00ac&\u0017r\u00f4a";
                                var28_11 = "\u00bb\u0019\u00a6\u009c\u001b\f\u00cd\u00b8\u00d8*\u00c6\u0001Tq\u00c7\u001f8\u00f3\r\u00e0S\u009c)\u0013U\u00ee;\u00ae\u0019\u00f3\u00bc\u00e4\u00d33\bL\u00a6@}\u00b7#s^\u00ae\u00d0\"W\u0097\u008e\u00cf>\u008c\u00b6\u00c2B\u0006\u00ae\u001f\u007f\u00c3\u00ca4\u00f8\u00fc\u00aaCG\u00bd\u00ea\u00b6\u00cb\u00c8\u0090\u0018(\u0087VJ\u00ba\u00a5N\u009d\u007f\u00fc!\u00b8\u00d7A\u00ea\u0013h\u0082\n\u00eb\u009b\u00edY\u008ex\u0011\u00bc\u0016\u00c7\"\u0083\u00f0|S\u00baHh.f\u0093\u0080kZf\u0095\u00d5\u00a8\u00b2g\u00d5(8\u0015\u001f\u0001\u00af\u00fc\u00f9\u00c9gK@\u0003\u0084\u00aa\t\u0000\u0085r\u00c8\u0013dm\u00fb\u00dd\u00e1Y.^\u0001\u0088l\u00b6\u00f6nU_\u0011AY\u00a8\u001aM+\u00c6\u00ca> \u00d9\u00a6\u00e79\"'XM\u00a0\u00a3\u0005\u00c2\u0001\u0014\u00f2\u00e5\u00a7\u00d3\u00f4\u008e\u00a0\u00fcyq\u0015=\u00abM\u00b5\u0085\u00e4\u00dff(A\u0017D\u00d4\u0015\\\u0007$\u0017\u00d9w\u00a40\u0010(\u00afC\u00a3\u00ccf\u00ad$\u00d8\u00054{l\u00e3e\u00f1\u00180\u00fa\u00d1I\u00a7\u00b7]@G\u00f27\u001f\u0080\u00c4\t\u00cb[\u00ac\u00a4\u00dc\u00bb\u00fd\u0010 8\u0018\u009b\u0081}\u00f5\u0086\u00fb\u0092\u009aq7_(Ca\u0090k\u00eaz\u00a5&S\u00d6\u00f7\u00d0~3\u00a3\u00de\\s.\u00d7\u00fd\u00f4\u00a1\u0010d\u00a0\u008c\u00c9[;o\u00eb6\u00c1\u008b\u00c1\u00b7\u00d4\u00e1\u00d4\u00ce\u008f\u0014 \u0010\u00a4\u00a0a\u008ck\u00bfg\u0098\u009a\u00dd}\u00f3\u0090x\u001d\u00ebX\u0094g\u008ey\u009cT\u0093\u0097\u00ce/jv\u00eb\u00ec\u0010W\u00a8\u00ec\TargetInfoWidget\u00c1\u00b0\u00c6\u0004\u00f5\u001e!\u0086\u00ea\u0002\u00d9 \u00a5\u0093\u00c4@hB\u0098\u00cd}\u00cb9\u00b0\u00af\u00964zRka\u009b9\u00ba\u0012\u001c\u001c\u00b21?,'q\u00f6(M\u00d7_\u0084Y\u009ca\u001d;K\u00f43\"\u0016\u0016\u0099\u00e6\u00e8V\u0011\u00e9\u00a1\u009b\u0082.\u00ad\u00e9\u0092\u00d9\u0090uD\u0097<+\u00fa\u00fbk\u0086U \u0010\u00a9\u009b\u0080\u0003\u00e9FW\u00d4\u001dRU\u00ban\u0015\u00d7\u00c5\u00adk\u00d5D\u00b3\u00efGWO\u0098&\u009d33\u0099\u00103\u001dP\u00ee\u00e0i7\u00ac\u0000\u0099\u00a4(\u0096A!\u00a4(o\u0088f  \u00c9d\u0083\u00a5\u0016;\u00e4\u000f\u00aab\u008d\u009c\u00a5\u00d9\u00f6\u0094T\u00bf\u00b8>\u00a5\u0087S\u00d2\u00fa\u00aa\t\u00cd\u0085\u00b0\b[j{)\u0010\u00a2\u0013R\u00d6:~\u0097\u0017\u00ceaZA>\u00ad\u00ff\u00c2\u0010\u0091WSF\u00bc\u00de'\u00f5\u00ed\u00f1 \u001c\u00a8\u001a-\u0015 l\u00fe\u00c2\\X\u0013\u001b\u00fd)C\u0091\u00c8\u007f'\u008a\u00de\u00c0\u00c0@\u0014\u000f5\u0012\u00fc\u0094\u00f4\u0007,\u00d5\u00f2DG\u0010W\u000e\u00ebo\u00eb\u008b(\u00e1\u00fd\rMU\u00bb\u00ae\u00c1\u00c5\u0010X\u0093#Q\u00bewwI`D$\u00dd\u00cf\u00b7\u00ef\u009e0*\u008e\u00da\f\u0012\u00f0\u00ec\u00ce\b\u0095J\u0017QF;\u0001\u00c5G\u00a5v}G\u0006M\u00b0\u00f9\u00bbF\u00fdy[+\u00c2\u00d5q\u00e4\u008f@\u00a9\u00a4c\u0080\u00d5\u0001*\u0018\u0089Y\u0088\b\u0083.D`\u00ffR\u00aa\u0093\u0000\u000e\u009d\u00af\u00f2\u000f`\u00ac\u008e\u00118\u00d2E\u00dc\u009c\u0099\u00beo3\"\u009c\u00a7\u00d4\u00dc\u00c8\u0089Qsk\u0013{\b:\u00ae!\u00a8\u00f1\NoServerSlot\u00f2a\u00d4\u0017\u00e6\u0095\u00df^Em\u00b1\u0091\u00d9\u000e\u00b9\u00a2\u008c\u00e9}\u00da@JD\u009c{T\u00fbyW\u00f3\u0005R\u00e0\u00b6[\u00aa\u0003\u0097V\u00d4\r_\nSO\u0088\u0018Z\u00c6\u00e7\u00d5t\u00bb9\u00cf\u000e\u00af^&\u00d3\u009dH\u00d6\b\u0083\u00dd_\u0014:rV\u00c5\u00a5\u00b4\\\u00b76\u009a\u00cc\u009f\u00cb\u0091\u00ac&\u0017r\u00f4a".length();
                                var25_12 = 16;
                                var24_13 = -1;
lbl30:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_13;
                                    ReflectionUtil157 = var26_10.substring(EnumHolder137, EnumHolder137 + var25_12);
                                    RenderUtil08 = -1;
                                    break block21;
                                    break;
                                }
lbl35:
                                // 1 sources

                                while (true) {
                                    var29_8[var27_9++] = TargetInfoWidget.b(var30_14).intern();
                                    if ((var24_13 += var25_12) < var28_11) {
                                        var25_12 = var26_10.charAt(var24_13);
                                        ** continue;
                                    }
                                    var26_10 = "\u0017\u00d0\u0087@H\u00fc\u00e9\u00ff\u0081\u00f7Wg\u00f2\u00bbn\u00a7#gE2\u00ee\u009a\u00d2\u009a\u00a7\b\u009d\u00c9\u00d8\u000b\u00d0\u00b9z\u008a@\u00e3\u00bf\u00e2\u00b4sp\u00a6\u00fc\u00e7u[\u00af\u00bc\u0010\u0015\u00ecmI!WatermarkWidget\u0099-\u00b9\u00c2\u00e6\u0081p\"GT";
                                    var28_11 = "\u0017\u00d0\u0087@H\u00fc\u00e9\u00ff\u0081\u00f7Wg\u00f2\u00bbn\u00a7#gE2\u00ee\u009a\u00d2\u009a\u00a7\b\u009d\u00c9\u00d8\u000b\u00d0\u00b9z\u008a@\u00e3\u00bf\u00e2\u00b4sp\u00a6\u00fc\u00e7u[\u00af\u00bc\u0010\u0015\u00ecmI!WatermarkWidget\u0099-\u00b9\u00c2\u00e6\u0081p\"GT".length();
                                    var25_12 = 48;
                                    var24_13 = -1;
lbl44:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_13;
                                        ReflectionUtil157 = var26_10.substring(ItemUtil10, ItemUtil10 + var25_12);
                                        RenderUtil08 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl49:
                                // 1 sources

                                while (true) {
                                    var29_8[var27_9++] = TargetInfoWidget.b(var30_14).intern();
                                    if ((var24_13 += var25_12) < var28_11) {
                                        var25_12 = var26_10.charAt(var24_13);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_14 = var22_6.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl61:
                                // 1 sources

                                ** continue;
                            }
                        }
                        TargetInfoWidget.e = var29_8;
                        TargetInfoWidget.i = new String[23];
                        TargetInfoWidget.x = new HashMap<K, V>(13);
                        var11_15 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_16 = 1; var12_16 < 8; ++var12_16) {
                            v12 = v12;
                            v12[var12_16] = (byte)(var31 << var12_16 * 8 >>> 56);
                        }
                        var11_15.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_17 = new long[35];
                        var14_18 = 0;
                        var15_19 = "\u00a0\u00c8\u00c0\u00efz}c\u001cvOh\u00ef\u00b1;\u00b3\TargetInfoWidget\u00d6(\\\u0001\u00a4\u0098\u00d5\u00af\u0013\u00c9\u00949\u00e94\u001d\u00d0\u00c9;\u000bW\u00b7\u008e\u00f5\u00b0*\u00f58\u00bb\t\u00ad\u00cc\u0000Q\u00b3\u00a1\u008c\u00bch\u0016\u000b\u0080\u0003\u00c1\"e\u0097\u0002\u0085\u0018\u00d8`\u008c\u0084\u00a2\u00eb\u00db{jK5\u001d\u0084\u00db\u00f0$\u00b5\u0002j\u00c5M\u00a2\u00f8\u000fk\u0089/\u00ee\u0004G\u00b8\u0098\u0017o\u0012\u00e8\u00e8\u0001y\u00c1\u00dd\u0090\u008e\u00e9,{\u00b3.\u008eL$\r\u00c1_\u00f6\u00f9\u00eae\u00a4@_F\u00d8\u00f8M\u00b7\u00171.[\u00f3\u00f5\u00fcR\u007fP\u00c3\u00c3{P\u0097\u00c5\u00af\u00cf\u0016\u000b;\u00a1l-o\u00f1\u009cDDK\u0081\u0017\u00a5&\u00ae(7\u00e2\u00ba\u00ed*!mT\u00d8\u00c2;\u008dS\u001c\u00db\u00a1\u00ec\u00e2\u00fc\u0085\u00ab\u008d\u00ca\u00c9\u00d9s\u00cc\u0003y\u00c5\u00a2\u0095\u00e9X6Q\u0004\u00ca\u00a7\u00a5\u0084\u00bf(\u0010\u00f5\u009c\u0010\u001afw\u00a5\u0081\u00d9\u001a\u008e\u001cO\u00ae\u00ae\u00cev\u00bd\\\u00f9\u00d5\u0091F\u0014\u0083\u009c\t\u00e4\u00d8\u008b\u00d2\u00a9@\u009cPp^\u00f4x\u001e\u00f8\u00f0^|V\u00a5\u00a2\u00c9\u00ac}7\u0005";
                        var16_20 = "\u00a0\u00c8\u00c0\u00efz}c\u001cvOh\u00ef\u00b1;\u00b3\TargetInfoWidget\u00d6(\\\u0001\u00a4\u0098\u00d5\u00af\u0013\u00c9\u00949\u00e94\u001d\u00d0\u00c9;\u000bW\u00b7\u008e\u00f5\u00b0*\u00f58\u00bb\t\u00ad\u00cc\u0000Q\u00b3\u00a1\u008c\u00bch\u0016\u000b\u0080\u0003\u00c1\"e\u0097\u0002\u0085\u0018\u00d8`\u008c\u0084\u00a2\u00eb\u00db{jK5\u001d\u0084\u00db\u00f0$\u00b5\u0002j\u00c5M\u00a2\u00f8\u000fk\u0089/\u00ee\u0004G\u00b8\u0098\u0017o\u0012\u00e8\u00e8\u0001y\u00c1\u00dd\u0090\u008e\u00e9,{\u00b3.\u008eL$\r\u00c1_\u00f6\u00f9\u00eae\u00a4@_F\u00d8\u00f8M\u00b7\u00171.[\u00f3\u00f5\u00fcR\u007fP\u00c3\u00c3{P\u0097\u00c5\u00af\u00cf\u0016\u000b;\u00a1l-o\u00f1\u009cDDK\u0081\u0017\u00a5&\u00ae(7\u00e2\u00ba\u00ed*!mT\u00d8\u00c2;\u008dS\u001c\u00db\u00a1\u00ec\u00e2\u00fc\u0085\u00ab\u008d\u00ca\u00c9\u00d9s\u00cc\u0003y\u00c5\u00a2\u0095\u00e9X6Q\u0004\u00ca\u00a7\u00a5\u0084\u00bf(\u0010\u00f5\u009c\u0010\u001afw\u00a5\u0081\u00d9\u001a\u008e\u001cO\u00ae\u00ae\u00cev\u00bd\\\u00f9\u00d5\u0091F\u0014\u0083\u009c\t\u00e4\u00d8\u008b\u00d2\u00a9@\u009cPp^\u00f4x\u001e\u00f8\u00f0^|V\u00a5\u00a2\u00c9\u00ac}7\u0005".length();
                        var13_21 = 0;
                        while (true) {
                            var18_22 = var15_19.substring(var13_21, var13_21 += 8).getBytes("ISO-8859-1");
                            v13 = var17_17;
                            v14 = var14_18++;
                            v15 = ((long)var18_22[0] & 255L) << 56 | ((long)var18_22[1] & 255L) << 48 | ((long)var18_22[WatermarkWidget] & 255L) << 40 | ((long)var18_22[3] & 255L) << 32 | ((long)var18_22[4] & 255L) << 24 | ((long)var18_22[5] & 255L) << 16 | ((long)var18_22[6] & 255L) << 8 | (long)var18_22[7] & 255L;
                            v16 = -1;
                            break block23;
                            break;
                        }
lbl88:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_21 < var16_20) ** continue;
                            var15_19 = "lSg\u00f2\u008f\u00f2\u00ab\u0096\u00b5F\u00e7\u00e1\u00dc\u00e7\u00a8\u001f";
                            var16_20 = "lSg\u00f2\u008f\u00f2\u00ab\u0096\u00b5F\u00e7\u00e1\u00dc\u00e7\u00a8\u001f".length();
                            var13_21 = 0;
                            while (true) {
                                var18_22 = var15_19.substring(var13_21, var13_21 += 8).getBytes("ISO-8859-1");
                                v13 = var17_17;
                                v14 = var14_18++;
                                v15 = ((long)var18_22[0] & 255L) << 56 | ((long)var18_22[1] & 255L) << 48 | ((long)var18_22[WatermarkWidget] & 255L) << 40 | ((long)var18_22[3] & 255L) << 32 | ((long)var18_22[4] & 255L) << 24 | ((long)var18_22[5] & 255L) << 16 | ((long)var18_22[6] & 255L) << 8 | (long)var18_22[7] & 255L;
                                v16 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl101:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_21 < var16_20) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_23 = v15;
                    var21_24 = var11_15.doFinal(new byte[]{(byte)(var19_23 >>> 56), (byte)(var19_23 >>> 48), (byte)(var19_23 >>> 40), (byte)(var19_23 >>> 32), (byte)(var19_23 >>> 24), (byte)(var19_23 >>> 16), (byte)(var19_23 >>> 8), (byte)var19_23});
                    v17 = ((long)var21_24[0] & 255L) << 56 | ((long)var21_24[1] & 255L) << 48 | ((long)var21_24[WatermarkWidget] & 255L) << 40 | ((long)var21_24[3] & 255L) << 32 | ((long)var21_24[4] & 255L) << 24 | ((long)var21_24[5] & 255L) << 16 | ((long)var21_24[6] & 255L) << 8 | (long)var21_24[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl114:
                        // 1 sources

                        ** continue;
                    }
                }
                TargetInfoWidget.m = var17_17;
                TargetInfoWidget.p = new Integer[35];
                var1_25 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var2_26 = 1; var2_26 < 8; ++var2_26) {
                    v20 = v20;
                    v20[var2_26] = (byte)(var31 << var2_26 * 8 >>> 56);
                }
                var1_25.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var0_27 = new long[WatermarkWidget];
                var4_28 = 0;
                var5_29 = "F\u009b\u00a9\u001d\u00ae<\u008c\u00e9F\u009b\u00a9\u001d\u00ae<\u008c\u00e9";
                var6_30 = "F\u009b\u00a9\u001d\u00ae<\u008c\u00e9F\u009b\u00a9\u001d\u00ae<\u008c\u00e9".length();
                var3_31 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl135:
                // 1 sources

                while (true) {
                    var0_27[v21] = ((long)var10_34[0] & 255L) << 56 | ((long)var10_34[1] & 255L) << 48 | ((long)var10_34[WatermarkWidget] & 255L) << 40 | ((long)var10_34[3] & 255L) << 32 | ((long)var10_34[4] & 255L) << 24 | ((long)var10_34[5] & 255L) << 16 | ((long)var10_34[6] & 255L) << 8 | (long)var10_34[7] & 255L;
                    if (var3_31 < var6_30) ** continue;
                    break block26;
                    break;
                }
            }
            var7_32 = var5_29.substring(var3_31, var3_31 += 8).getBytes("ISO-8859-1");
            v21 = var4_28++;
            var8_33 = ((long)var7_32[0] & 255L) << 56 | ((long)var7_32[1] & 255L) << 48 | ((long)var7_32[WatermarkWidget] & 255L) << 40 | ((long)var7_32[3] & 255L) << 32 | ((long)var7_32[4] & 255L) << 24 | ((long)var7_32[5] & 255L) << 16 | ((long)var7_32[6] & 255L) << 8 | (long)var7_32[7] & 255L;
            var10_34 = var1_25.doFinal(new byte[]{(byte)(var8_33 >>> 56), (byte)(var8_33 >>> 48), (byte)(var8_33 >>> 40), (byte)(var8_33 >>> 32), (byte)(var8_33 >>> 24), (byte)(var8_33 >>> 16), (byte)(var8_33 >>> 8), (byte)var8_33});
            ** while (true)
        }
        TargetInfoWidget.t = new TargetInfoWidget(var33Fixall, (char)var35_2);
        TargetInfoWidget.Z = new ArrayList<E>();
        TargetInfoWidget.u = new ClickGuiState(Easing.OUT_BACK, var0_27[1], (short)var36_3, (short)var37_4, var38_5);
        TargetInfoWidget.R = new ClickGuiState(Easing.OUT_QUINT, var0_27[0], (short)var36_3, (short)var37_4, var38_5);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xEEE;
        if (i[n11] == null) {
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
                throw new RuntimeException("su/catlean/TargetInfoWidget", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            TargetInfoWidget.i[n11] = TargetInfoWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TargetInfoWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TargetInfoWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3970;
        if (p[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])x.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    x.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TargetInfoWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TargetInfoWidget.p[n11] = n12;
        }
        return p[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TargetInfoWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/TargetInfoWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TargetInfoWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TargetInfoWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

