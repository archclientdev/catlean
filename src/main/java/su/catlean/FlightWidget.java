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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.ClickGuiState;
import su.catlean.WidgetEditorScreen;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.RenderUtil;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ElytraRecast;
import su.catlean.Tracers;
import su.catlean.WidgetBase;
import su.catlean.FlightEngine;
import su.catlean.ReflectionInterop;
import su.catlean.EntityUtil26;
import su.catlean.EnumHolder112;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class FlightWidget
extends WidgetBase {
    @NotNull
    public static final FlightWidget D;
    @NotNull
    private static final ArrayDeque p;
    @NotNull
    private static final ClickGuiState c;
    private static final long d;
    private static final String[] e;
    private static final String[] i;
    private static final Map j;
    private static final long[] m;
    private static final Integer[] n;
    private static final Map t;

    private FlightWidget(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x665358EDFAB6L;
        long cfr_ignored_0 = 0x3C4837BC9E3A16B1L ^ l10;
        super("flight-widget", l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block51: {
            block50: {
                block46: {
                    block47: {
                        block48: {
                            block49: {
                                block43: {
                                    block44: {
                                        block45: {
                                            block42: {
                                                block41: {
                                                    block40: {
                                                        block38: {
                                                            EnumHolder135 = a;
                                                            var4_3 = EnumHolder135 ^ 92287974840683L;
                                                            Proxy = EnumHolder135 ^ 84653731035517L;
                                                            var6_4 = (int)(Proxy >>> 32);
                                                            var7_5 = (int)(Proxy << 32 >>> 40);
                                                            var8_6 = (int)(Proxy << 56 >>> 56);
                                                            var9_7 = EnumHolder135 ^ 40368169918069L;
                                                            var11_8 = EnumHolder135 ^ 47036540829465L;
                                                            var13_9 = EnumHolder135 ^ 74152426005948L;
                                                            var15_10 = EnumHolder135 ^ 61756733324427L;
                                                            var17_11 = EnumHolder135 ^ 48089798908769L;
                                                            ShaderManager = EnumHolder135 ^ 107625437959535L;
                                                            var19_12 = (int)(ShaderManager >>> 48);
                                                            var20_13 = (int)(ShaderManager << 16 >>> 48);
                                                            var21_14 = (int)(ShaderManager << 32 >>> 32);
                                                            var22_15 = EnumHolder135 ^ 116121869507584L;
                                                            var24_16 = EnumHolder135 ^ 102603779891267L;
                                                            var26_17 = EnumHolder135 ^ 120239902423223L;
                                                            var28_18 = EnumHolder135 ^ 3828277316068L;
                                                            var30_19 = EnumHolder135 ^ 118244530375369L;
                                                            Internal36 = EnumHolder135 ^ 135224883588896L;
                                                            var32_20 = (int)(Internal36 >>> 48);
                                                            var33_21 = (int)(Internal36 << 16 >>> 32);
                                                            var34_22 = (int)(Internal36 << 48 >>> 48);
                                                            ReflectionUtil156 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                                            Intrinsics.checkNotNullParameter(context, (String)FlightWidget.b("u", (int)15978, (long)(5895601462131983539L ^ a)));
                                                            var35_23 = ReflectionUtil156;
                                                            try {
                                                                block39: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                EnumHolder136 = FlightWidget.c;
                                                                                EnumHolder137 = Mc.f(var13_9).isGliding();
                                                                                if (var35_23 != null) break block38;
                                                                                if (!EnumHolder137) break block39;
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            EnumHolder137 = ElytraRecast.N.Z(var17_11);
                                                                            RenderUtil08 = var35_23;
                                                                            if (a >= 0L) {
                                                                                if (RenderUtil08 != null) break block38;
                                                                            }
                                                                            ** GOTO lbl74
                                                                        }
                                                                        catch (NumberFormatException ItemUtil10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (EnumHolder137) {
                                                                        }
                                                                        ** GOTO lbl91
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                EnumHolder137 = Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).currentScreen instanceof ChatScreen;
                                                            }
                                                            catch (NumberFormatException v11) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (a < 0L) break block40;
                                                                RenderUtil08 = var35_23;
lbl74:
                                                                // WatermarkWidget sources

                                                                if (RenderUtil08 != null) break block40;
                                                                if (!EnumHolder137) {
                                                                }
                                                                ** GOTO lbl91
                                                            }
                                                            catch (NumberFormatException v12) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder137 = Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).currentScreen instanceof WidgetEditorScreen;
                                                        }
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        if (!EnumHolder137) break block41;
lbl91:
                                                        // 3 sources

                                                        v14 = 1.0f;
                                                        break block42;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v14 = 0.0f;
                                            }
                                            try {
                                                try {
                                                    EnumHolder136.j(v14, var24_16);
                                                    v16 = FlightWidget.EnumHolder20.a();
                                                    if (a < 0L) break block43;
                                                    v17 = 0.0f;
                                                    if (var35_23 != null) break block44;
                                                    if (!(v16 <= v17)) break block45;
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw new NumberFormatException();
                                                }
                                                return;
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        context.getMatrices().pushMatrix();
                                        context.getMatrices().translate(this.Q(var11_8) + 60.0f, this.b(var9_7) + 28.5f);
                                        context.getMatrices().scale(Math.clamp(FlightWidget.EnumHolder20.a(), 0.0f, WatermarkWidget.0f), Math.clamp(FlightWidget.EnumHolder20.a(), 0.0f, WatermarkWidget.0f));
                                        context.getMatrices().translate(-(this.Q(var11_8) + 60.0f), -(this.b(var9_7) + 28.5f));
                                        v20 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v20, (String)FlightWidget.b("u", (int)30150, (long)(3242283272685408016L ^ a)));
                                        this.r(v20, this.Q(var11_8), var4_3, this.b(var9_7), 135.0f, 57.0f, 1.0f, false);
                                        v21 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v21, (String)FlightWidget.b("u", (int)16463, (long)(5327599516762405523L ^ a)));
                                        this.r(v21, this.Q(var11_8) + (float)WatermarkWidget, var4_3, this.b(var9_7) + (float)WatermarkWidget, 53.0f, 53.0f, 0.6f, false);
                                        v22 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v22, (String)FlightWidget.b("u", (int)16463, (long)(5327599516762405523L ^ a)));
                                        this.r(v22, this.Q(var11_8) + (float)FlightWidget.d("m", (int)21774, (long)(8906983989368330440L ^ a)), var4_3, this.b(var9_7) + (float)WatermarkWidget, 8.0f, 53.0f, 0.6f, false);
                                        v23 = this.Q(var11_8);
                                        v17 = 27.5f;
                                    }
                                    v16 = v23 + v17;
                                }
                                var36_24 = v16;
                                var37_25 = this.b(var9_7) + 27.5f;
                                var38_26 = Mc.f(var13_9).getYaw() + 90.0f;
                                var39_27 = new MatrixStack();
                                var39_27.push();
                                var39_27.translate(this.Q(var11_8) + 60.0f, this.b(var9_7) + 28.5f, 0.0f);
                                var39_27.scale(Math.clamp(FlightWidget.EnumHolder20.a(), 0.0f, WatermarkWidget.0f), Math.clamp(FlightWidget.EnumHolder20.a(), 0.0f, WatermarkWidget.0f), 0.0f);
                                var39_27.translate(-(this.Q(var11_8) + 60.0f), -(this.b(var9_7) + 28.5f), 0.0f);
                                var39_27.translate(var36_24 + 1.0f, var37_25 + 1.0f, 0.0f);
                                var39_27.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(var38_26));
                                var39_27.translate(-var36_24 - 1.0f, -var37_25 - 1.0f, 0.0f);
                                Tracers.f.J(var15_10, var39_27, var36_24 + 1.0f, var37_25, 15.0f, ColorPalette.I.Z(var28_18, 0));
                                var39_27.pop();
                                var40_28 = Mc.f(var13_9).getPitch() / 90.0f * 26.5f + 26.5f;
                                v24 = Items.FIREWORK_ROCKET;
                                Intrinsics.checkNotNullExpressionValue(v24, (String)FlightWidget.b("u", (int)916, (long)(5787000074049763649L ^ a)));
                                var41_29 = ItemUtil.v(ItemUtil.I, v24, false, WatermarkWidget, null, var30_19);
                                v25 = Items.ELYTRA;
                                Intrinsics.checkNotNullExpressionValue(v25, (String)FlightWidget.b("u", (int)31367, (long)(3589676185415794768L ^ a)));
                                var42_30 = ItemUtil.v(ItemUtil.I, v25, false, WatermarkWidget, null, var30_19);
                                var43_31 = 0;
                                var44_32 = 0.0f;
                                var45_33 = (float)((int)(MovementEngine.v.h() * 72.0f * 10.0f)) / 10.0f;
                                var46_34 = (float)((int)((Mc.f(var13_9).getY() - Mc.f((long)var13_9).lastY) * (double)72.0f * (double)10.0f)) / 10.0f;
                                v26 = Mc.f(var13_9).getEquippedStack(EquipmentSlot.CHEST);
                                Intrinsics.checkNotNullExpressionValue(v26, (String)FlightWidget.b("u", (int)9801, (long)(8844094171135351961L ^ a)));
                                var47_35 = v26;
                                try {
                                    try {
                                        try {
                                            v27 = var47_35.isOf(Items.ELYTRA);
                                            if (var35_23 != null) break block46;
                                            if (v27 == 0) break block47;
                                        }
                                        catch (NumberFormatException v28) {
                                            throw new NumberFormatException();
                                        }
                                        v29 = ((Collection)FlightWidget.p).isEmpty();
                                        if (var35_23 != null) break block48;
                                    }
                                    catch (NumberFormatException v30) {
                                        throw new NumberFormatException();
                                    }
                                    if (v29) break block49;
                                }
                                catch (NumberFormatException v31) {
                                    throw new NumberFormatException();
                                }
                                v29 = true;
                                break block48;
                            }
                            v29 = false;
                        }
                        if (v29) {
                            v32 = Enchantments.UNBREAKING;
                            Intrinsics.checkNotNullExpressionValue(v32, (String)FlightWidget.b("u", (int)25792, (long)(2526718229149113887L ^ a)));
                            var48_36 = su.catlean.ItemUtil03.F(var47_35, var22_15, v32);
                            var43_31 = var47_35.getMaxDamage() - var47_35.getDamage();
                            var44_32 = (float)((double)var43_31 * CollectionsKt.averageOfFloat(FlightWidget.p));
                            var44_32 = (float)((int)(var44_32 * (float)FlightWidget.d("m", (int)27000, (long)(3413185594323084476L ^ a)))) / 10.0f;
                            try {
                                v27 = var48_36;
                                if (var35_23 != null) break block46;
                                if (v27 <= 0) break block47;
                            }
                            catch (NumberFormatException v33) {
                                throw new NumberFormatException();
                            }
                            var44_32 *= (float)(var48_36 - 1);
                        }
                    }
                    try {
                        this.Y(context, "X", var6_4, var7_5, this.Q(var11_8) + 25.5f, this.b(var9_7) + 1.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, "z", var6_4, var7_5, this.Q(var11_8) + 4.0f, this.b(var9_7) + 22.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, "x", var6_4, var7_5, this.Q(var11_8) + 25.5f, this.b(var9_7) + 44.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, "Z", var6_4, var7_5, this.Q(var11_8) + 49.0f, this.b(var9_7) + 22.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, (String)FlightWidget.b("u", (int)7017, (long)(5051777851493851576L ^ a)) + var41_29, var6_4, var7_5, this.Q(var11_8) + 67.0f, this.b(var9_7), ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, (String)FlightWidget.b("u", (int)14537, (long)(9143019880794980882L ^ a)) + var43_31, var6_4, var7_5, this.Q(var11_8) + 67.0f, this.b(var9_7) + 9.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, (String)FlightWidget.b("u", (int)19057, (long)(2484345044450177195L ^ a)) + var44_32, var6_4, var7_5, this.Q(var11_8) + 67.0f, this.b(var9_7) + 18.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, (String)FlightWidget.b("u", (int)27438, (long)(6683059249891529210L ^ a)) + var42_30, var6_4, var7_5, this.Q(var11_8) + 67.0f, this.b(var9_7) + 27.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, (String)FlightWidget.b("u", (int)29363, (long)(5115975054626310254L ^ a)) + var45_33, var6_4, var7_5, this.Q(var11_8) + 67.0f, this.b(var9_7) + 36.0f, ColorPalette.I.M(), (byte)var8_6);
                        this.Y(context, (String)FlightWidget.b("u", (int)11767, (long)(4553122297142712100L ^ a)) + var46_34, var6_4, var7_5, this.Q(var11_8) + 67.0f, this.b(var9_7) + 45.0f, ColorPalette.I.M(), (byte)var8_6);
                        v34 = FlightEngine.k;
                        if (var35_23 != null) break block50;
                        v27 = (int)v34.Z(var17_11);
                    }
                    catch (NumberFormatException v35) {
                        throw new NumberFormatException();
                    }
                }
                if (v27 == 0) break block51;
                v34 = FlightEngine.k;
            }
            if (v34.jJ(var26_17) == EnumHolder112.INFINITE) {
                var48_37 = EntityUtil26.Z.b();
                var49_39 = var48_37 / 90.0f * 26.5f + 26.5f;
                v36 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v36, (String)FlightWidget.b("u", (int)16463, (long)(5327599516762405523L ^ a)));
                v37 = this.b(var9_7) + var49_39;
                var50_40 = new Color[1];
                Intrinsics.checkNotNullExpressionValue(Color.RED, (String)FlightWidget.b("u", (int)5558, (long)(5307868683826442084L ^ a)));
                RenderUtil.E.r(v36, (short)var32_20, this.Q(var11_8) + 57.0f, v37, var33_21, 8.0f, var34_22, 1.0f, var50_40);
            }
        }
        v38 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v38, (String)FlightWidget.b("u", (int)16463, (long)(5327599516762405523L ^ a)));
        var48_38 = new Color[]{new Color((int)FlightWidget.d("m", (int)31167, (long)(3345260443776201850L ^ a)), true)};
        RenderUtil.E.r(v38, (short)var32_20, this.Q(var11_8) + 57.0f, this.b(var9_7) + var40_28, var33_21, 8.0f, var34_22, 1.0f, var48_38);
        context.getMatrices().popMatrix();
        this.Z(120.0f, 55.0f);
    }

    @Override
    public void Y(long l10, char c10) {
        block4: {
            int n10;
            block5: {
                long l11 = l10 << 16 | (long)c10 << 48 >>> 48;
                CallSite callSite = ReflectionInterop.a("A", (long)8148774395364098222L, (long)l11);
                try {
                    try {
                        n10 = p.size();
                        if (callSite != null) break block4;
                        if (n10 < FlightWidget.d("m", (int)14061, (long)(0x7976213E1E336D60L ^ l11))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    p.removeFirst();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = p.add(Float.valueOf(MovementEngine.v.h() * 20.0f)) ? 1 : 0;
        }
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
                            FlightWidget.d = KeyCombiner.a(-2849940897312057740L, 1050550284863168245L, MethodHandles.lookup().lookupClass()).a(219027074557674L);
                            EnumHolder135 = var27 = FlightWidget.d ^ 97333988537307L;
                            var29Fixall = EnumHolder135 ^ 67253173400897L;
                            Proxy = EnumHolder135 ^ 105834341315449L;
                            var31_2 = (int)(Proxy >>> 48);
                            var32_3 = (int)(Proxy << 16 >>> 48);
                            var33_4 = (int)(Proxy << 32 >>> 32);
                            FlightWidget.j = new HashMap<K, V>(13);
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
                            var22_9 = "\u00ff\u0095\u00c2vg\u008a\u00a4\u0085\u00cce\u00173,\u00f7\u0080\u00e0 @!\u00dd\u0086O\u0087\u00da\u00ef\u00f0\u00f3\u0001\u00dc*M\u00bb\u00e2#\u00d1\u0084\u00e05R\u0003\u001a\r\u0015\u00f4\u0085\u00a08\u00c8k GG\u0087\u00a9\u00cd\u00a7\u00df\u0094\u00ca,o/0Z\u00d8\u008b\u00db\u00e2\u00fa\u00a7l\u00bc%\u009f\u00d2\u00feE0zh/i \u00d1w\u0085tX-mk\u00c2\u001d\u00d8O\u00f3\u00e8~\u0099N\u00a2n\u0092\u00c7\u00b2-\u00c9\u001eR\u009c\u0090l\u000f\u00e5M \u0092qH\u00de`1\u00dd\u00bd\u00c7qF\b\u00e4h\u00fd\u00eaJ\u00e7\u00efi\u007f\u0010\u001e\u00d1.\u0091\u009c\u00fd/\u00ce7Y\u0010\u00baN\u0018\f\u00a2/';9\u00cc\u0099\u00edA\u0012\u00e0u \u008a&(\u00b1\u00fc\u0091\u007f\u00c1Q,\u0007\u0097\u00e6A!\u001d\u008ey\u0095/\u001b\u00f2im{\u00a3\u00d5\u0016] e\b(\u0016r\u00feC\u00f1\u00e8\u00dd$e&\u0019\u00can!u\u00c0w0s\u0094\u00bd\u00ff\u008d6\u0007i\u00d7\b\u00f4\u00b4\u0095\u00f1;[\u00d9\u00d0q\u0010\u00f9\u00dc\u0018\".C\u00c9\u0013\u00978\u00b3\u00b2\u00c7\u00e1#j\u00acV\u00e8\u00bb\u0096!\u00ff3#\u00d2| \u0095\u0092\u00c0\u00dc\u00e9I\u00f6[\u00c2\u008f\u009b\u00c9\u0003\u001a\u0013\u00d7_o\u00df\u00c4+d\u0010\u008b\u00a6y\u00dd\u00bdc\u00b7\u00b0\u00e7 %\u0087N\u00f9\u00f8\u00ec\u00fa\u0086\u0087e\u00c9|\u008d\b\u00a6\u00c5\u000bM\u007f\r\u0019\u0019 \u00ec\u0003\u001d0B\u00a8 \u009b\u000b \u00ee\u00c8\u0016\u0094^I\u00a4\u00ef3\u00e9EI\u00a6\u00b22\u00f7\u0092r\u00a6\u00e2Ok0n\u0092D\u00f5\u0091{\u00d2:\u00f2\u0018%Y\u0012Y!1x\u0080e/\u00be\u00ed\u00d7\u00ad\u00fc-D\u00ae3\u00d7\u0013>k\u00c3";
                            var24_10 = "\u00ff\u0095\u00c2vg\u008a\u00a4\u0085\u00cce\u00173,\u00f7\u0080\u00e0 @!\u00dd\u0086O\u0087\u00da\u00ef\u00f0\u00f3\u0001\u00dc*M\u00bb\u00e2#\u00d1\u0084\u00e05R\u0003\u001a\r\u0015\u00f4\u0085\u00a08\u00c8k GG\u0087\u00a9\u00cd\u00a7\u00df\u0094\u00ca,o/0Z\u00d8\u008b\u00db\u00e2\u00fa\u00a7l\u00bc%\u009f\u00d2\u00feE0zh/i \u00d1w\u0085tX-mk\u00c2\u001d\u00d8O\u00f3\u00e8~\u0099N\u00a2n\u0092\u00c7\u00b2-\u00c9\u001eR\u009c\u0090l\u000f\u00e5M \u0092qH\u00de`1\u00dd\u00bd\u00c7qF\b\u00e4h\u00fd\u00eaJ\u00e7\u00efi\u007f\u0010\u001e\u00d1.\u0091\u009c\u00fd/\u00ce7Y\u0010\u00baN\u0018\f\u00a2/';9\u00cc\u0099\u00edA\u0012\u00e0u \u008a&(\u00b1\u00fc\u0091\u007f\u00c1Q,\u0007\u0097\u00e6A!\u001d\u008ey\u0095/\u001b\u00f2im{\u00a3\u00d5\u0016] e\b(\u0016r\u00feC\u00f1\u00e8\u00dd$e&\u0019\u00can!u\u00c0w0s\u0094\u00bd\u00ff\u008d6\u0007i\u00d7\b\u00f4\u00b4\u0095\u00f1;[\u00d9\u00d0q\u0010\u00f9\u00dc\u0018\".C\u00c9\u0013\u00978\u00b3\u00b2\u00c7\u00e1#j\u00acV\u00e8\u00bb\u0096!\u00ff3#\u00d2| \u0095\u0092\u00c0\u00dc\u00e9I\u00f6[\u00c2\u008f\u009b\u00c9\u0003\u001a\u0013\u00d7_o\u00df\u00c4+d\u0010\u008b\u00a6y\u00dd\u00bdc\u00b7\u00b0\u00e7 %\u0087N\u00f9\u00f8\u00ec\u00fa\u0086\u0087e\u00c9|\u008d\b\u00a6\u00c5\u000bM\u007f\r\u0019\u0019 \u00ec\u0003\u001d0B\u00a8 \u009b\u000b \u00ee\u00c8\u0016\u0094^I\u00a4\u00ef3\u00e9EI\u00a6\u00b22\u00f7\u0092r\u00a6\u00e2Ok0n\u0092D\u00f5\u0091{\u00d2:\u00f2\u0018%Y\u0012Y!1x\u0080e/\u00be\u00ed\u00d7\u00ad\u00fc-D\u00ae3\u00d7\u0013>k\u00c3".length();
                            var21_11 = 16;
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
                                var25_7[var23_8++] = FlightWidget.b(var26_13).intern();
                                if ((var20_12 += var21_11) < var24_10) {
                                    var21_11 = var22_9.charAt(var20_12);
                                    ** continue;
                                }
                                var22_9 = "d\u00cb\u008b\u00b7p\u00b4I\u00d8\u0003-\u0084\u00a7p\u00dc\u00f3\u00aej\"\u0098\u0084\u0083\u00a1\u00b1U\u0010\u008eu\u00b7\u00c0\u00d8M\u00c6\u00ed\u00fct`VE\u0099\u00b2\u00b5";
                                var24_10 = "d\u00cb\u008b\u00b7p\u00b4I\u00d8\u0003-\u0084\u00a7p\u00dc\u00f3\u00aej\"\u0098\u0084\u0083\u00a1\u00b1U\u0010\u008eu\u00b7\u00c0\u00d8M\u00c6\u00ed\u00fct`VE\u0099\u00b2\u00b5".length();
                                var21_11 = 24;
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
                                var25_7[var23_8++] = FlightWidget.b(var26_13).intern();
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
                    FlightWidget.e = var25_7;
                    FlightWidget.i = new String[15];
                    FlightWidget.t = new HashMap<K, V>(13);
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
                    var13_16 = new long[5];
                    var10_17 = 0;
                    var11_18 = "\n\u008e\u00b5\u00f4\u00c0\u00bf\u009f)\u0006\u00efQ\u00b6\u00eco\u00b3\n\u0091\u00c1\u00bd\u007f\u00d6\u0000a\u0017";
                    var12_19 = "\n\u008e\u00b5\u00f4\u00c0\u00bf\u009f)\u0006\u00efQ\u00b6\u00eco\u00b3\n\u0091\u00c1\u00bd\u007f\u00d6\u0000a\u0017".length();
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
                        var11_18 = "&\u00c6\u0087@\u0087\u00ec\u0014*\u00e7\u008b\u00a1\r\u00e5\u00be\u00b7\u00bd";
                        var12_19 = "&\u00c6\u0087@\u0087\u00ec\u0014*\u00e7\u008b\u00a1\r\u00e5\u00be\u00b7\u00bd".length();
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
            FlightWidget.m = var13_16;
            FlightWidget.n = new Integer[5];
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
        var4_27 = 1466647352317678384L;
        var6_28 = var2_24.doFinal(new byte[]{(byte)(var4_27 >>> 56), (byte)(var4_27 >>> 48), (byte)(var4_27 >>> 40), (byte)(var4_27 >>> 32), (byte)(var4_27 >>> 24), (byte)(var4_27 >>> 16), (byte)(var4_27 >>> 8), (byte)var4_27});
        ** while (true)
        var0_26 = ((long)var6_28[0] & 255L) << 56 | ((long)var6_28[1] & 255L) << 48 | ((long)var6_28[WatermarkWidget] & 255L) << 40 | ((long)var6_28[3] & 255L) << 32 | ((long)var6_28[4] & 255L) << 24 | ((long)var6_28[5] & 255L) << 16 | ((long)var6_28[6] & 255L) << 8 | (long)var6_28[7] & 255L;
        FlightWidget.D = new FlightWidget(var29Fixall);
        1716920882291086617L ^ var27;
        FlightWidget.p = new ArrayDeque<E>(400);
        FlightWidget.c = new ClickGuiState(Easing.OUT_BACK, var0_26, (short)var31_2, (short)var32_3, var33_4);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5D61;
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
                throw new RuntimeException("su/catlean/FlightWidget", exception);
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
            FlightWidget.i[n11] = FlightWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FlightWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FlightWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2A71;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/FlightWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FlightWidget.n[n11] = n12;
        }
        return n[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = FlightWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/FlightWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FlightWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FlightWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

