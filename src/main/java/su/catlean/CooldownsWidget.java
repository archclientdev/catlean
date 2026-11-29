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
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil67;
import su.catlean.KeyCombiner;
import su.catlean.mixins.accessors.CooldownInstanceAccessor;
import su.catlean.mixins.accessors.ItemCooldownsAccessor;
import su.catlean.ReflectionUtil99;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class CooldownsWidget
extends WidgetBase {
    @NotNull
    public static final CooldownsWidget G;
    @NotNull
    private static final List i;
    @NotNull
    private static final ClickGuiState W;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map j;
    private static final long[] m;
    private static final Integer[] n;
    private static final Map p;

    private CooldownsWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x710428474365L;
        long cfr_ignored_0 = 0x1D7B4186FD952697L ^ l10;
        super("cooldowns-widget", l11);
    }

    /*
     * Could not resolve type clashes
     * Unable AutoArmor fully structure code
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block69: {
            block66: {
                block64: {
                    block65: {
                        block63: {
                            block61: {
                                block62: {
                                    block59: {
                                        block60: {
                                            block53: {
                                                EnumHolder135 = a;
                                                Proxy = EnumHolder135 ^ 84653731035517L;
                                                var4_3 = (int)(Proxy >>> 32);
                                                var5_4 = (int)(Proxy << 32 >>> 40);
                                                var6_5 = (int)(Proxy << 56 >>> 56);
                                                var7_6 = EnumHolder135 ^ 40368169918069L;
                                                var9_7 = EnumHolder135 ^ 47036540829465L;
                                                var11_8 = EnumHolder135 ^ 74152426005948L;
                                                var13_9 = EnumHolder135 ^ 133314128811855L;
                                                ShaderManager = EnumHolder135 ^ 107625437959535L;
                                                var15_10 = (int)(ShaderManager >>> 48);
                                                var16_11 = (int)(ShaderManager << 16 >>> 48);
                                                var17_12 = (int)(ShaderManager << 32 >>> 32);
                                                var18_13 = EnumHolder135 ^ 70852536598551L;
                                                var20_14 = EnumHolder135 ^ 9805302227552L;
                                                var22_15 = EnumHolder135 ^ 43387762313831L;
                                                Internal36 = EnumHolder135 ^ 27461709823315L;
                                                var24_16 = (int)(Internal36 >>> 32);
                                                var25_17 = (int)(Internal36 << 32 >>> 32);
                                                ReflectionUtil156 = EnumHolder135 ^ 66654444820799L;
                                                var26_18 = (int)(ReflectionUtil156 >>> 56);
                                                var27_19 = ReflectionUtil156 << 8 >>> 8;
                                                var29_20 = EnumHolder135 ^ 102603779891267L;
                                                var31_21 = EnumHolder135 ^ 70128385094691L;
                                                var33_22 = EnumHolder135 ^ 9647929297545L;
                                                var35_23 = EnumHolder135 ^ 9824769933594L;
                                                EnumHolder136 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                                Intrinsics.checkNotNullParameter(context, (String)CooldownsWidget.b("f", (int)18350, (long)(4393972617370806233L ^ a)));
                                                var37_24 = EnumHolder136;
                                                try {
                                                    EnumHolder137 = Mc.f(var11_8).getItemCooldownManager();
                                                    Intrinsics.checkNotNull(EnumHolder137, (String)CooldownsWidget.b("f", (int)26541, (long)(7405449581721618398L ^ a)));
                                                    ReflectionUtil157 = ((ItemCooldownsAccessor)EnumHolder137).getCooldowns();
                                                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)CooldownsWidget.b("f", (int)23335, (long)(8942453456537828190L ^ a)));
                                                    for (Map.Entry var39_27 : ReflectionUtil157.entrySet()) {
                                                        block56: {
                                                            block54: {
                                                                block55: {
                                                                    block76: {
                                                                        block75: {
                                                                            block74: {
                                                                                RenderUtil08 = Registries.ITEM.get((Identifier)var39_27.getKey());
                                                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)CooldownsWidget.b("f", (int)25140, (long)(7033044868888101450L ^ a)));
                                                                                var40_29 = (Item)RenderUtil08;
                                                                                var41_31 = CooldownsWidget.i;
                                                                                var42_33 = false;
                                                                                ItemUtil10 = var41_31;
                                                                                if (a < 0L) break block53;
                                                                                v10 = var37_24;
                                                                                if (a <= 0L) ** GOTO lbl55
                                                                                if (v10 != null) break block53;
                                                                                v10 = var37_24;
lbl55:
                                                                                // WatermarkWidget sources

                                                                                if (v10 != null) break block54;
                                                                                break block74;
                                                                                catch (Throwable v11) {
                                                                                    throw ReflectionInterop.a("A", (Object)v11, (long)-1834078791356397995L, (long)a);
                                                                                }
                                                                            }
                                                                            if (!(ItemUtil10 instanceof Collection)) break block55;
                                                                            break block75;
                                                                            catch (Throwable v12) {
                                                                                throw ReflectionInterop.a("A", (Object)v12, (long)-1834078791356397995L, (long)a);
                                                                            }
                                                                        }
                                                                        ItemUtil10 = (Collection)var41_31;
                                                                        if (var37_24 != null) break block54;
                                                                        break block76;
                                                                        catch (Throwable v13) {
                                                                            throw ReflectionInterop.a("A", (Object)v13, (long)-1834078791356397995L, (long)a);
                                                                        }
                                                                    }
                                                                    try {
                                                                        block77: {
                                                                            if (!ItemUtil10.isEmpty()) break block55;
                                                                            break block77;
                                                                            catch (Throwable v14) {
                                                                                throw ReflectionInterop.a("A", (Object)v14, (long)-1834078791356397995L, (long)a);
                                                                            }
                                                                        }
                                                                        v15 = true;
                                                                        break block56;
                                                                    }
                                                                    catch (Throwable v16) {
                                                                        throw ReflectionInterop.a("A", (Object)v16, (long)-1834078791356397995L, (long)a);
                                                                    }
                                                                }
                                                                ItemUtil10 = var41_31;
                                                            }
                                                            for (T var44_40 : ItemUtil10) {
                                                                var45_41 = (ReflectionUtil67)var44_40 /* !! */ ;
                                                                var46_42 = false;
                                                                v17 = Intrinsics.areEqual(var45_41.P(), var40_29);
                                                                while (v17) {
                                                                    v17 = false;
                                                                    if (a < 0L || var37_24 != null) continue;
                                                                    break block56;
                                                                }
                                                            }
                                                            v15 = true;
                                                        }
                                                        if (!v15) continue;
                                                        v18 = var39_27.getValue();
                                                        Intrinsics.checkNotNull(v18, (String)CooldownsWidget.b("f", (int)30579, (long)(7410994069028771596L ^ a)));
                                                        CooldownsWidget.i.add(new ReflectionUtil67(var40_29, ((CooldownInstanceAccessor)v18).getEndTime(), var18_13, null, false, (int)CooldownsWidget.d("j", (int)4396, (long)(4262848264802542075L ^ a)), null));
                                                    }
                                                }
                                                catch (Throwable var38_26) {
                                                    var38_26.printStackTrace();
                                                }
                                                ItemUtil10 = CooldownsWidget.i;
                                            }
                                            var38_25 = ItemUtil10;
                                            var39_28 = false;
                                            var40_29 = var38_25.iterator();
                                            block45: while (var40_29.hasNext()) {
                                                v19 = var40_29.next();
lbl113:
                                                // WatermarkWidget sources

                                                while (true) {
                                                    block57: {
                                                        block58: {
                                                            var41_31 = v19;
                                                            var42_34 = (ReflectionUtil67)var41_31;
                                                            var43_37 = false;
                                                            try {
                                                                try {
                                                                    try {
                                                                        v20 = var37_24;
                                                                        if (a <= 0L) break block57;
                                                                        if (v20 != null) break block58;
                                                                        v21 = (int)Mc.f(var11_8).getItemCooldownManager().isCoolingDown(var42_34.P().getDefaultStack());
                                                                        if (a <= 0L) break block59;
                                                                        if (var37_24 != null) break block60;
                                                                    }
                                                                    catch (Throwable v22) {
                                                                        throw ReflectionInterop.a("A", (Object)v22, (long)-1834078791356397995L, (long)a);
                                                                    }
                                                                    if (v21 != 0) break block58;
                                                                }
                                                                catch (Throwable v23) {
                                                                    throw ReflectionInterop.a("A", (Object)v23, (long)-1834078791356397995L, (long)a);
                                                                }
                                                                var42_34.d(true);
                                                            }
                                                            catch (Throwable v24) {
                                                                throw ReflectionInterop.a("A", (Object)v24, (long)-1834078791356397995L, (long)a);
                                                            }
                                                        }
                                                        v20 = var37_24;
                                                    }
                                                    if (v20 == null) continue block45;
                                                    break;
                                                }
                                                break;
                                            }
                                            v19 = CooldownsWidget.i;
                                            ** while (a < 0L)
lbl145:
                                            // 1 sources

                                            v19.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, w(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<ReflectionUtil67, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, S(su.catlean.ReflectionUtil67 ), (Lsu/catlean/ReflectionUtil67;)Ljava/lang/Boolean;)()));
                                        }
                                        v21 = 11149;
                                    }
                                    var38_25 = CooldownsWidget.b("f", (int)v21, (long)(6941695951015037945L ^ a));
                                    try {
                                        cfr_temp_0 = this.Q(var9_7) - (float)this.d((byte)var26_18, var27_19) / WatermarkWidget.0f;
                                        v25 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                        if (var37_24 != null) break block61;
                                        if (v25 <= 0) break block62;
                                    }
                                    catch (Throwable v26) {
                                        throw ReflectionInterop.a("A", (Object)v26, (long)-1834078791356397995L, (long)a);
                                    }
                                    v25 = (float)true;
                                    break block61;
                                }
                                v25 = (float)false;
                            }
                            var39_28 = v25;
                            try {
                                try {
                                    v27 = CooldownsWidget.W;
                                    v28 = CooldownsWidget.i.isEmpty();
                                    v29 = var37_24;
                                    if (a > 0L) {
                                        if (v29 != null) break block63;
                                        if (!v28) break block64;
                                    }
                                    ** GOTO lbl186
                                }
                                catch (Throwable v30) {
                                    throw ReflectionInterop.a("A", (Object)v30, (long)-1834078791356397995L, (long)a);
                                }
                                v28 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).currentScreen instanceof ChatScreen;
                            }
                            catch (Throwable v31) {
                                throw ReflectionInterop.a("A", (Object)v31, (long)-1834078791356397995L, (long)a);
                            }
                        }
                        try {
                            try {
                                if (a < 0L) break block65;
                                v29 = var37_24;
lbl186:
                                // WatermarkWidget sources

                                if (v29 != null) break block65;
                                if (v28) break block64;
                            }
                            catch (Throwable v32) {
                                throw ReflectionInterop.a("A", (Object)v32, (long)-1834078791356397995L, (long)a);
                            }
                            v28 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).currentScreen instanceof WidgetEditorScreen;
                        }
                        catch (Throwable v33) {
                            throw ReflectionInterop.a("A", (Object)v33, (long)-1834078791356397995L, (long)a);
                        }
                    }
                    try {
                        if (v28) break block64;
                        v34 = 0.0f;
                        break block66;
                    }
                    catch (Throwable v35) {
                        throw ReflectionInterop.a("A", (Object)v35, (long)-1834078791356397995L, (long)a);
                    }
                }
                v34 = 1.0f;
            }
            v27.j(v34, var29_20);
            this.G(context, (String)var38_25, var24_16, var25_17, CooldownsWidget.W.a(), var39_28);
            var40_30 = 17.0f;
            var41_32 = ReflectionUtil61.D(var20_14).e(var33_22, (String)var38_25) + 24.0f;
            var42_35 = CooldownsWidget.i.iterator();
            block47: while (var42_35.hasNext()) {
                v36 /* !! */  = var42_35.next();
                do {
                    block67: {
                        block68: {
                            var43_38 = (ReflectionUtil67)v36 /* !! */ ;
                            v37 = var43_38.i();
                            v38 = Mc.f(var11_8).getItemCooldownManager();
                            Intrinsics.checkNotNull(v38, (String)CooldownsWidget.b("f", (int)13494, (long)(2212920300022551751L ^ a)));
                            var44_40 /* !! */  = this.k(v37 - ((ItemCooldownsAccessor)v38).getTickCount(), var13_9);
                            v39 = var43_38.P().getTranslationKey();
                            Intrinsics.checkNotNullExpressionValue(v39, (String)CooldownsWidget.b("f", (int)26752, (long)(2952625892798335216L ^ a)));
                            var45_41 = ReflectionUtil99.s.G(v39, var22_15, new Object[0]);
                            var46_43 = ReflectionUtil61.D(var20_14).e(var33_22, (String)var45_41);
                            var47_45 = ReflectionUtil61.D(var20_14).e(var33_22, (String)var44_40 /* !! */ );
                            try {
                                try {
                                    v40 = var46_43 + var47_45 + 27.0f;
                                    if (a < 0L) break block67;
                                    v41 = var41_32;
                                    if (var37_24 != null) break block68;
                                    cfr_tempFixall = v40 - v41;
                                    v42 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                    if (var37_24 == null) {
                                    }
                                    ** GOTO lbl252
                                }
                                catch (Throwable v43) {
                                    throw ReflectionInterop.a("A", (Object)v43, (long)-1834078791356397995L, (long)a);
                                }
                                if (v42 <= 0) continue block47;
                            }
                            catch (Throwable v44) {
                                throw ReflectionInterop.a("A", (Object)v44, (long)-1834078791356397995L, (long)a);
                            }
                            v45 = var46_43 + var47_45;
                            v41 = 27.0f;
                        }
                        v40 = var41_32 = v45 + v41;
                    }
                    if (var37_24 == null) continue block47;
                    v36 /* !! */  = CooldownsWidget.i.iterator();
                } while (a < 0L);
            }
            var42_35 = v36 /* !! */ ;
            do {
                block72: {
                    block73: {
                        block71: {
                            block70: {
                                v42 = var42_35.hasNext();
lbl252:
                                // WatermarkWidget sources

                                if (v42 == 0) break;
                                var43_39 = (ReflectionUtil67)var42_35.next();
                                v46 = var43_39.i();
                                v47 = Mc.f(var11_8).getItemCooldownManager();
                                Intrinsics.checkNotNull(v47, (String)CooldownsWidget.b("f", (int)13494, (long)(2212920300022551751L ^ a)));
                                var44_40 /* !! */  = this.k(v46 - ((ItemCooldownsAccessor)v47).getTickCount(), var13_9);
                                v48 = var43_39.P().getTranslationKey();
                                Intrinsics.checkNotNullExpressionValue(v48, (String)CooldownsWidget.b("f", (int)19250, (long)(1039510289205308231L ^ a)));
                                var45_41 = ReflectionUtil99.s.G(v48, var22_15, new Object[0]);
                                var46_44 = ReflectionUtil61.D(var20_14).e(var33_22, (String)var45_41);
                                var47_45 = ReflectionUtil61.D(var20_14).e(var33_22, (String)var44_40 /* !! */ );
                                try {
                                    try {
                                        if (var37_24 != null) break block69;
                                        if (!var39_28) break block70;
                                    }
                                    catch (Throwable v49) {
                                        throw ReflectionInterop.a("A", (Object)v49, (long)-1834078791356397995L, (long)a);
                                    }
                                    v50 = this.Q(var9_7) - (1.0f - var43_39.a().a()) * (float)CooldownsWidget.d("j", (int)31485, (long)(7326024258390608429L ^ a)) - (var46_44 + var47_45 + 27.0f - var41_32);
                                    break block71;
                                }
                                catch (Throwable v51) {
                                    throw ReflectionInterop.a("A", (Object)v51, (long)-1834078791356397995L, (long)a);
                                }
                            }
                            v50 = this.Q(var9_7) - (1.0f - var43_39.a().a()) * (float)CooldownsWidget.d("j", (int)13969, (long)(6801778953702671941L ^ a));
                        }
                        var48_46 = v50;
                        try {
                            try {
                                v52 = this;
                                v53 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v53, (String)CooldownsWidget.b("f", (int)12536, (long)(5020331061315817603L ^ a)));
                                WidgetBase.x(v52, v53, var48_46, var35_23, this.b(var7_6) + var40_30, 13.0f, 13.0f, var43_39.a().a(), false, (int)CooldownsWidget.d("j", (int)21791, (long)(2363793342887519693L ^ a)), null);
                                v54 = this;
                                v55 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v55, (String)CooldownsWidget.b("f", (int)15141, (long)(5879855385584851795L ^ a)));
                                WidgetBase.x(v54, v55, var48_46 + 14.0f, var35_23, this.b(var7_6) + var40_30, var46_44 + 6.0f, 13.0f, var43_39.a().a(), false, (int)CooldownsWidget.d("j", (int)29159, (long)(4543361687926718770L ^ a)), null);
                                v56 = this;
                                v57 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v57, (String)CooldownsWidget.b("f", (int)15141, (long)(5879855385584851795L ^ a)));
                                WidgetBase.x(v56, v57, var48_46 + (var46_44 + 21.0f) * var43_39.a().a(), var35_23, this.b(var7_6) + var40_30, var47_45 + 6.0f, 13.0f, var43_39.a().a(), false, (int)CooldownsWidget.d("j", (int)29159, (long)(4543361687926718770L ^ a)), null);
                                this.Y(context, (String)var45_41, var4_3, var5_4, var48_46 + 17.0f, this.b(var7_6) + var40_30 + 1.0f, RenderUtil.E.e(var31_21, ColorPalette.I.M(), var43_39.a().a()), (byte)var6_5);
                                this.Y(context, (String)var44_40 /* !! */ , var4_3, var5_4, var48_46 + (var46_44 + 24.0f) * var43_39.a().a(), this.b(var7_6) + var40_30 + 1.0f, RenderUtil.E.e(var31_21, ColorPalette.I.M(), var43_39.a().a()), (byte)var6_5);
                                context.getMatrices().pushMatrix();
                                context.getMatrices().translate(var48_46 + (float)WatermarkWidget, this.b(var7_6) + var40_30 + (float)WatermarkWidget);
                                context.getMatrices().scale(0.55f);
                                v58 = var43_39.a().a();
                                if (a <= 0L) continue;
                                v59 = 0.8f;
                                if (var37_24 != null) break block72;
                                if (!(v58 > v59)) break block73;
                            }
                            catch (Throwable v60) {
                                throw ReflectionInterop.a("A", (Object)v60, (long)-1834078791356397995L, (long)a);
                            }
                            context.drawItem(var43_39.P().getDefaultStack(), 0, 0);
                        }
                        catch (Throwable v61) {
                            throw ReflectionInterop.a("A", (Object)v61, (long)-1834078791356397995L, (long)a);
                        }
                    }
                    context.getMatrices().popMatrix();
                    v62 = var40_30;
                    v59 = 14.0f * var43_39.a().a();
                }
                v58 = var40_30 = v62 + v59;
            } while (var37_24 == null);
            this.Z(var41_32, var40_30 - WatermarkWidget.0f);
            if (a > 0L) {
                // empty if block
            }
        }
    }

    @NotNull
    public final String k(int ticks, long a10) {
        a10 = c ^ a10;
        int n10 = ticks / CooldownsWidget.d("j", (int)18601, (long)(0x259458EC4A948303L ^ a10));
        CallSite callSite = CooldownsWidget.b("f", (int)18464, (long)(0x857871CDF8A5325L ^ a10));
        Object[] objectArray = new Object[]{ticks % CooldownsWidget.d("j", (int)8386, (long)(0x1A797AD95C22EB6AL ^ a10)) / CooldownsWidget.d("j", (int)15071, (long)(0x74925AAE6757F170L ^ a10))};
        String string = String.format((String)((Object)callSite), Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)CooldownsWidget.b("f", (int)17668, (long)(0xCD6B69F9E6B5E05L ^ a10))));
        return n10 + ":" + string;
    }

    private static final boolean S(ReflectionUtil67 gp2) {
        int n10;
        block10: {
            block9: {
                CallSite callSite;
                long l10;
                block8: {
                    float f10;
                    ClickGuiState aa2;
                    l10 = c ^ 0x223264BE3488L;
                    long l11 = l10 ^ 0x2A56F498DF4BL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)6363683087348591080L, (long)l10);
                    long cfr_ignoredFixall = 0x5C23E87670B59852L ^ l10;
                    Intrinsics.checkNotNullParameter(gp2, "it");
                    callSite = callSite2;
                    try {
                        aa2 = gp2.a();
                        f10 = gp2.S() ? 0.0f : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6450416947725957469L, (long)l10);
                    }
                    try {
                        try {
                            aa2.j(f10, l11);
                            n10 = gp2.S();
                            if (callSite != null) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6450416947725957469L, (long)l10);
                        }
                        float f11 = gp2.a().a() - 0.0f;
                        n10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6450416947725957469L, (long)l10);
                    }
                }
                try {
                    if (callSite != null) break block10;
                    if (n10 > 0) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6450416947725957469L, (long)l10);
                }
                n10 = 1;
                break block10;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean w(Function1 function1, Object object) {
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
                            CooldownsWidget.c = KeyCombiner.a(-5632845586749402234L, 6536747016745194945L, MethodHandles.lookup().lookupClass()).a(242831378908576L);
                            EnumHolder135 = var27 = CooldownsWidget.c ^ 24777065854491L;
                            var29Fixall = EnumHolder135 ^ 110446708443474L;
                            Proxy = EnumHolder135 ^ 35392316192395L;
                            var31_2 = (int)(Proxy >>> 48);
                            var32_3 = (int)(Proxy << 16 >>> 48);
                            var33_4 = (int)(Proxy << 32 >>> 32);
                            CooldownsWidget.j = new HashMap<K, V>(13);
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
                            var22_9 = "\u00a8\u00a7'\u0001&\u0017rbp\u0011E\t\u0089\u00e9h\u00fc0\u00ae\u0081<\u00c8\u00cb\u00d0e\u00ce\u00a0\u0082g\t\u00a6\u00c9\u00b3}\u00a2G\u0017\u009c\u008b;i\u0088\u00af\u00af\u0081'b\u00fb_4$.\u00b8,V\u0088\u008fs\u001f\u00c5\u0089*h\u00dbJ\u009fh6\u00cc\u00dc\u008a\u00f7x\u00e2\u009cypS9\u00a85\u00f0a\u001e\u00c7\u00e1F\u00b7\u00d8\u0015T\u0007\u0099OS\u00f9\u00ec\u0012\u00d4\u00e9\u00e4\u00eeb\u00a1\u00b0p\u00e5\u0092\u00e1\u00adg\u00d3J\u000e\u00c3p\u0089\u0087\u0001\u00e7\u00ee?S\u00f5;\u00f0\brn\u00ba:\u00a1#2S\u0018z\u00c3\u00f4L\u00a1\u00c1W'd/\f[\u00d3\u001bf\u0003\u00b7%\u00d5\u001f\u0018`\u00fe\u007f\u00d9\u00cb<\u0002\u009b\u008cJ\u00ef\u0016|\u0012\u00f2)\u008b\u0001\u00f0\u00e9\u00a60\u00e3\u00e5\u00f6\u0002\u00d2\u0006\u00c34\u00ce.\u00bcBl\u00c2\u000e\u0088hN\t10R\u00a7~\u00c0\u0088\u009fo\u00b0<'\u00d4sk\u00abRou\u0015\u0005\u0095\u00fa*j\u00b938\u008b\u0090f\u00c925K\u00f7#\u00c3\u00a7\"\u00fe)xQ\u008dY\u0011\u00b0\u0088\u00e6\u008c\u00dey^<\u009a\u00d6\u00c8\u00b2\u00a4\u009e\u000f\u00f1n\u00de\\\u00d4\u00d5\u00d3\u00ea\u007fX$\u0088'oqB\u00ef\u00be:\u0082\u0082\u00be\u009b\u00d7\u0011\u0006\u00b5:c]\u00ca\u00fe\u00fa\u00fal\u0017\u00f1$\u00deQ\u00ae\u00d6c\u00dd\u00d31W\u000f\u00dc\u00ed\u008cfiI\u001f\u00e6j(\u00df\u00bd\u00f2,\u00c2\u00dc\u00b6Z\u00ee\u007f\u0087\u00cf\u0098\u00f1\u0004WGL2\u00a1v\b\u0016\u00cc\u0005GH}\u009f\u0080\u00a0\u000b|],$p\u008a\u00b2~N9\u0011[V\u009b\u00d1\u00c7R.\u00c5g\u00f9h JD1}a\f\u00ed\u00f8\u00c3\u00ee}\u00b9\u00c1\u00c72\u0092\u0014\f\u008a\u00fc\r\u00c1!Z\u00b2\u000e\u0001\u008fT\u001f\u00c3\u0087\u0010\u009fc\u0006\u00b6\u00e5\u0018\u00cf\u001do\f\u00eb\u009aG\u00e98\u00ab\u0018\u00c0\u00a9\u00b0\u001d\u0094#\u00ab\u00bei\u0096\u0098\u00afI.8\u00b2\u00fe,\u000e\u00d0\u00af\u0003\u00deL(\u0085\u00b6(\u0010\u00bf\u00b8\"\u0086\u00bf\u00953\u00eevl\u00a0p\u00b3lR\u00fa{w&\u00f4\u00f75\u00da\u00c7@id\u00a1\u00e0\u00f3\u00b2\u00e0r|\u009a*\u0010M\u00d2\u00ad\u00d7\u001f@\u008aJ\u0002\u00e0Xj\n\u00b5Ff\u0018\u001b2 \u00ef\u008f\\\u00e5i\u00ac\u00b6\u00dcpY\u00fd\u00e8\u00cd*%\u009f\u0086t\u00b47% \u00caVH\u00bfj\u00dd\u00e8T\u00e2\u0088\u00b1\u001dg\u00b9.\u009d\u000eij\n\u000fb}\u0002E\u00df\u00a3YXgs\u00cb(\u009e4\u00a0\u00bd\u00e8\u00bfF=\u00a8\u00f9\u00ff\u00b2\u00f5\u00e8r\u009dX\u00cc\u00ec\u00ac\u00ec\u0010|\u0087v)\u00f4c\u00b4\u0017\u00ce\u00d5\u0086~\u00f3\u00aa\u001d!\u0097\u0089 \u0087\u008eY\u0086\u008d\u00a6\u00d6N\u00d1E\u0006\u00cd|\u00ad\u00e6\u00e3\u0080\u00b4M\u00ec\u00f5\u00fc\u00ad\u00a8\u00fb\u0002\u00cc2\u00ae\u00dc*Q";
                            var24_10 = "\u00a8\u00a7'\u0001&\u0017rbp\u0011E\t\u0089\u00e9h\u00fc0\u00ae\u0081<\u00c8\u00cb\u00d0e\u00ce\u00a0\u0082g\t\u00a6\u00c9\u00b3}\u00a2G\u0017\u009c\u008b;i\u0088\u00af\u00af\u0081'b\u00fb_4$.\u00b8,V\u0088\u008fs\u001f\u00c5\u0089*h\u00dbJ\u009fh6\u00cc\u00dc\u008a\u00f7x\u00e2\u009cypS9\u00a85\u00f0a\u001e\u00c7\u00e1F\u00b7\u00d8\u0015T\u0007\u0099OS\u00f9\u00ec\u0012\u00d4\u00e9\u00e4\u00eeb\u00a1\u00b0p\u00e5\u0092\u00e1\u00adg\u00d3J\u000e\u00c3p\u0089\u0087\u0001\u00e7\u00ee?S\u00f5;\u00f0\brn\u00ba:\u00a1#2S\u0018z\u00c3\u00f4L\u00a1\u00c1W'd/\f[\u00d3\u001bf\u0003\u00b7%\u00d5\u001f\u0018`\u00fe\u007f\u00d9\u00cb<\u0002\u009b\u008cJ\u00ef\u0016|\u0012\u00f2)\u008b\u0001\u00f0\u00e9\u00a60\u00e3\u00e5\u00f6\u0002\u00d2\u0006\u00c34\u00ce.\u00bcBl\u00c2\u000e\u0088hN\t10R\u00a7~\u00c0\u0088\u009fo\u00b0<'\u00d4sk\u00abRou\u0015\u0005\u0095\u00fa*j\u00b938\u008b\u0090f\u00c925K\u00f7#\u00c3\u00a7\"\u00fe)xQ\u008dY\u0011\u00b0\u0088\u00e6\u008c\u00dey^<\u009a\u00d6\u00c8\u00b2\u00a4\u009e\u000f\u00f1n\u00de\\\u00d4\u00d5\u00d3\u00ea\u007fX$\u0088'oqB\u00ef\u00be:\u0082\u0082\u00be\u009b\u00d7\u0011\u0006\u00b5:c]\u00ca\u00fe\u00fa\u00fal\u0017\u00f1$\u00deQ\u00ae\u00d6c\u00dd\u00d31W\u000f\u00dc\u00ed\u008cfiI\u001f\u00e6j(\u00df\u00bd\u00f2,\u00c2\u00dc\u00b6Z\u00ee\u007f\u0087\u00cf\u0098\u00f1\u0004WGL2\u00a1v\b\u0016\u00cc\u0005GH}\u009f\u0080\u00a0\u000b|],$p\u008a\u00b2~N9\u0011[V\u009b\u00d1\u00c7R.\u00c5g\u00f9h JD1}a\f\u00ed\u00f8\u00c3\u00ee}\u00b9\u00c1\u00c72\u0092\u0014\f\u008a\u00fc\r\u00c1!Z\u00b2\u000e\u0001\u008fT\u001f\u00c3\u0087\u0010\u009fc\u0006\u00b6\u00e5\u0018\u00cf\u001do\f\u00eb\u009aG\u00e98\u00ab\u0018\u00c0\u00a9\u00b0\u001d\u0094#\u00ab\u00bei\u0096\u0098\u00afI.8\u00b2\u00fe,\u000e\u00d0\u00af\u0003\u00deL(\u0085\u00b6(\u0010\u00bf\u00b8\"\u0086\u00bf\u00953\u00eevl\u00a0p\u00b3lR\u00fa{w&\u00f4\u00f75\u00da\u00c7@id\u00a1\u00e0\u00f3\u00b2\u00e0r|\u009a*\u0010M\u00d2\u00ad\u00d7\u001f@\u008aJ\u0002\u00e0Xj\n\u00b5Ff\u0018\u001b2 \u00ef\u008f\\\u00e5i\u00ac\u00b6\u00dcpY\u00fd\u00e8\u00cd*%\u009f\u0086t\u00b47% \u00caVH\u00bfj\u00dd\u00e8T\u00e2\u0088\u00b1\u001dg\u00b9.\u009d\u000eij\n\u000fb}\u0002E\u00df\u00a3YXgs\u00cb(\u009e4\u00a0\u00bd\u00e8\u00bfF=\u00a8\u00f9\u00ff\u00b2\u00f5\u00e8r\u009dX\u00cc\u00ec\u00ac\u00ec\u0010|\u0087v)\u00f4c\u00b4\u0017\u00ce\u00d5\u0086~\u00f3\u00aa\u001d!\u0097\u0089 \u0087\u008eY\u0086\u008d\u00a6\u00d6N\u00d1E\u0006\u00cd|\u00ad\u00e6\u00e3\u0080\u00b4M\u00ec\u00f5\u00fc\u00ad\u00a8\u00fb\u0002\u00cc2\u00ae\u00dc*Q".length();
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
                                var25_7[var23_8++] = CooldownsWidget.b(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                var22_9 = "\u0013\u00cfjv\b?Y\u00fd\u00f4\u00e1\u00c3\u001d\u00df\u0011\u00f4Lhwrv3<\u0088?\u00d8\u00f4\u0098o\u00e5\u00f9\u007f\u00cc\u00f4\u00a9h\u00b1\u00fd#\u00b4x*g\u00b4i;\u009c@\u00ad\u001e9\"\u00e9i \u00c3\u009b\u001e\u0091D\u000e\u00a8\b\u00ca\u00d2\u0015\u0019\u00c4\u00c3!\u00b7\u00c8\u00d9h\u00d3/\u00cbQ\u00c1\u00ae\u0080\u00b4p\u0010\u008a\u00a402St\u00cf\u0091v|\u00f4\u00a2[J\u00c0*\u001b*\u00f3\u0091*\t\u00de\u00bc#K\u00ebu\u00f5{\u00b2\u009b\u0002\u00e1\u00ca\u001dW\u0011\u00e7]\u00a3\u0081\u00e4)d\u001c{.I?\u00f3m\u00ee82\u00bb*\u00b1\u009fp}\u0085X\u00ff\u0091\u009fGr\u00e4\u0010C\u00ea\u00a7\u00dd\u001b\u001cRN\u00e6 ?\n\u00deh=\u00fc";
                                var24_10 = "\u0013\u00cfjv\b?Y\u00fd\u00f4\u00e1\u00c3\u001d\u00df\u0011\u00f4Lhwrv3<\u0088?\u00d8\u00f4\u0098o\u00e5\u00f9\u007f\u00cc\u00f4\u00a9h\u00b1\u00fd#\u00b4x*g\u00b4i;\u009c@\u00ad\u001e9\"\u00e9i \u00c3\u009b\u001e\u0091D\u000e\u00a8\b\u00ca\u00d2\u0015\u0019\u00c4\u00c3!\u00b7\u00c8\u00d9h\u00d3/\u00cbQ\u00c1\u00ae\u0080\u00b4p\u0010\u008a\u00a402St\u00cf\u0091v|\u00f4\u00a2[J\u00c0*\u001b*\u00f3\u0091*\t\u00de\u00bc#K\u00ebu\u00f5{\u00b2\u009b\u0002\u00e1\u00ca\u001dW\u0011\u00e7]\u00a3\u0081\u00e4)d\u001c{.I?\u00f3m\u00ee82\u00bb*\u00b1\u009fp}\u0085X\u00ff\u0091\u009fGr\u00e4\u0010C\u00ea\u00a7\u00dd\u001b\u001cRN\u00e6 ?\n\u00deh=\u00fc".length();
                                var21_11 = 152;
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
                                var25_7[var23_8++] = CooldownsWidget.b(var26_13).intern();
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
                    CooldownsWidget.d = var25_7;
                    CooldownsWidget.e = new String[15];
                    CooldownsWidget.p = new HashMap<K, V>(13);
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
                    var11_18 = "\u00d8\u00e5\u0084\u00b3\u00a3\u00a1\u00fd\u0087\u00d8ux\u00cd\u00bd\u00f8\u00be\u008c\u001e\u00dc\u00d3\u00d7j\u009a\u009d\u00af\u0089\u00cc\u00eb\u00bc\u00a8\u0098\u00f5\u00d9\u009d*\u00eb\u00cd\u00cb\u000e\u00af\u001b\u0096U\u00f5ib\u00eax\u0010";
                    var12_19 = "\u00d8\u00e5\u0084\u00b3\u00a3\u00a1\u00fd\u0087\u00d8ux\u00cd\u00bd\u00f8\u00be\u008c\u001e\u00dc\u00d3\u00d7j\u009a\u009d\u00af\u0089\u00cc\u00eb\u00bc\u00a8\u0098\u00f5\u00d9\u009d*\u00eb\u00cd\u00cb\u000e\u00af\u001b\u0096U\u00f5ib\u00eax\u0010".length();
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
                        var11_18 = "\u00a78a\u00d1b\u00a3M\u00c3)=e\bJL\u00f4\u00e8";
                        var12_19 = "\u00a78a\u00d1b\u00a3M\u00c3)=e\bJL\u00f4\u00e8".length();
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
            CooldownsWidget.m = var13_16;
            CooldownsWidget.n = new Integer[8];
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
        var4_27 = 6601990091098599429L;
        var6_28 = var2_24.doFinal(new byte[]{(byte)(var4_27 >>> 56), (byte)(var4_27 >>> 48), (byte)(var4_27 >>> 40), (byte)(var4_27 >>> 32), (byte)(var4_27 >>> 24), (byte)(var4_27 >>> 16), (byte)(var4_27 >>> 8), (byte)var4_27});
        ** while (true)
        var0_26 = ((long)var6_28[0] & 255L) << 56 | ((long)var6_28[1] & 255L) << 48 | ((long)var6_28[WatermarkWidget] & 255L) << 40 | ((long)var6_28[3] & 255L) << 32 | ((long)var6_28[4] & 255L) << 24 | ((long)var6_28[5] & 255L) << 16 | ((long)var6_28[6] & 255L) << 8 | (long)var6_28[7] & 255L;
        CooldownsWidget.G = new CooldownsWidget(var29Fixall);
        CooldownsWidget.i = new ArrayList<E>();
        CooldownsWidget.W = new ClickGuiState(Easing.OUT_BACK, var0_26, (short)var31_2, (short)var32_3, var33_4);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7C4;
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
                throw new RuntimeException("su/catlean/CooldownsWidget", exception);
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
            CooldownsWidget.e[n11] = CooldownsWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CooldownsWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CooldownsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5764;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CooldownsWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CooldownsWidget.n[n11] = n12;
        }
        return n[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CooldownsWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/CooldownsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CooldownsWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CooldownsWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

