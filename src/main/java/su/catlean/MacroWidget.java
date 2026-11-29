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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.RenderUtil01;
import su.catlean.ItemUtil;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.InteractionManager;
import su.catlean.KeyNames;
import su.catlean.ReflectionInterop;
import su.catlean.Internal34;
import su.catlean.Mc;
import su.catlean.ItemMacro;
import su.catlean.ColorPalette;

public final class MacroWidget
extends WidgetBase {
    @NotNull
    public static final MacroWidget K;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;

    private MacroWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1A3C93B39FE4L;
        long cfr_ignored_0 = 0x4DFC85D363B1E0E7L ^ l10;
        super("macro-widget", l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block33: {
            block29: {
                EnumHolder135 = a;
                Proxy = EnumHolder135 ^ 84653731035517L;
                var4_3 = (int)(Proxy >>> 32);
                var5_4 = (int)(Proxy << 32 >>> 40);
                var6_5 = (int)(Proxy << 56 >>> 56);
                var7_6 = EnumHolder135 ^ 40368169918069L;
                var9_7 = EnumHolder135 ^ 47036540829465L;
                ShaderManager = EnumHolder135 ^ 77636543883459L;
                var11_8 = (int)(ShaderManager >>> 32);
                var12_9 = (int)(ShaderManager << 32 >>> 48);
                var13_10 = (int)(ShaderManager << 48 >>> 48);
                var14_11 = EnumHolder135 ^ 74152426005948L;
                Internal36 = EnumHolder135 ^ 8577943616739L;
                var16_12 = (int)(Internal36 >>> 32);
                var17_13 = (int)(Internal36 << 32 >>> 48);
                var18_14 = (int)(Internal36 << 48 >>> 48);
                var19_15 = EnumHolder135 ^ 9805302227552L;
                var21_16 = EnumHolder135 ^ 75921818541619L;
                var23_17 = EnumHolder135 ^ 27290365478686L;
                var25_18 = EnumHolder135 ^ 112691370898557L;
                var27_19 = EnumHolder135 ^ 5790489196231L;
                var29_20 = EnumHolder135 ^ 9647929297545L;
                var31_21 = EnumHolder135 ^ 9824769933594L;
                ReflectionUtil156 = EnumHolder135 ^ 135224883588896L;
                var33_22 = (int)(ReflectionUtil156 >>> 48);
                var34_23 = (int)(ReflectionUtil156 << 16 >>> 32);
                var35_24 = (int)(ReflectionUtil156 << 48 >>> 48);
                var36_25 = EnumHolder135 ^ 13315936160300L;
                Intrinsics.checkNotNullParameter(context, (String)MacroWidget.b("i", (int)15801, (long)(4038940296101298220L ^ a)));
                var39_26 = this.Q(var9_7);
                var40_27 = this.b(var7_6);
                var41_28 = 0.0f;
                var43_29 = InteractionManager.n.i(var25_18);
                var44_30 = false;
                var38_32 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                var45_33 = var43_29;
                var46_34 = new ArrayList<E>();
                var47_36 = false;
                var48_38 = var45_33.iterator();
                block20: while (var48_38.hasNext()) {
                    EnumHolder136 = var48_38;
                    if (a >= 0L) {
                        if (var38_32 != null) break block29;
                        EnumHolder136 = EnumHolder136.next();
                    }
                    do {
                        block32: {
                            block31: {
                                block30: {
                                    var49_39 = EnumHolder136;
                                    var50_41 = (Internal34)var49_39;
                                    var51_43 = false;
                                    try {
                                        try {
                                            EnumHolder137 = var50_41.X();
                                            ReflectionUtil157 = var38_32;
                                            if (a >= 0L) {
                                                if (ReflectionUtil157 != null) break block30;
                                                if (!EnumHolder137) break block31;
                                            }
                                            ** GOTO lbl76
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder137 = var50_41 instanceof ItemMacro;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    ReflectionUtil157 = var38_32;
lbl76:
                                    // WatermarkWidget sources

                                    if (ReflectionUtil157 != null) break block32;
                                    if (!EnumHolder137) break block31;
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder137 = true;
                                break block32;
                            }
                            EnumHolder137 = false;
                        }
                        if (!EnumHolder137) continue block20;
                        var46_34.add(var49_39);
                        if (var38_32 == null) continue block20;
                        EnumHolder136 = (List)var46_34;
                    } while (a <= 0L);
                }
                v11 = var42_46 = EnumHolder136.iterator();
            }
            while (var42_46.hasNext()) {
                block39: {
                    block37: {
                        block38: {
                            block35: {
                                block36: {
                                    block34: {
                                        var43_29 = (Internal34)var42_46.next();
                                        Intrinsics.checkNotNull(var43_29, (String)MacroWidget.b("i", (int)12036, (long)(2338651858238018199L ^ a)));
                                        var44_31 = (ItemMacro)var43_29;
                                        try {
                                            try {
                                                try {
                                                    if (a < 0L) break block33;
                                                    v12 = var38_32;
                                                    if (a >= 0L) {
                                                        if (v12 != null) break block33;
                                                        v12 = var38_32;
                                                    }
                                                    if (v12 != null) continue;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                v14 = InteractionManager.n.l(var21_16, var44_31.K());
                                                if (v14 != null) break block34;
                                                continue;
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        catch (NumberFormatException v16) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var45_33 = v14;
                                    var47_37 = new Item[]{var45_33};
                                    var46_35 = ItemUtil.I.Q(var16_12, (short)var17_13, var47_37, var18_14).y();
                                    var47_36 = RenderUtil01.O(var44_31.f().y(), var23_17);
                                    var48_38 = KeyNames.K.m(var44_31.f().y(), var27_19);
                                    var49_40 = ReflectionUtil61.D(var19_15).e(var29_20, (String)var48_38) + 22.0f;
                                    var50_42 = Mc.f(var14_11).getItemCooldownManager().isCoolingDown(var45_33.getDefaultStack());
                                    try {
                                        v17 = this;
                                        v18 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v18, (String)MacroWidget.b("i", (int)21731, (long)(5114886271263336823L ^ a)));
                                        WidgetBase.x(v17, v18, var39_26, var31_21, var40_27, var49_40, 16.0f, 0.0f, false, (int)MacroWidget.d("b", (int)18725, (long)(464559189733815765L ^ a)), null);
                                        if (var38_32 != null) break block35;
                                        if (!var50_42) break block36;
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    var51_44 = Mc.f(var14_11).getItemCooldownManager().getCooldownProgress(var45_33.getDefaultStack(), RenderUtil.E.h(var36_25));
                                    v20 = context.getMatrices();
                                    Intrinsics.checkNotNullExpressionValue(v20, (String)MacroWidget.b("i", (int)9545, (long)(1589468708141504728L ^ a)));
                                    v21 = (char)var12_9;
                                    v22 = Color.RED;
                                    Intrinsics.checkNotNullExpressionValue(v22, (String)MacroWidget.b("i", (int)32117, (long)(1024229940950843621L ^ a)));
                                    ReflectionUtil02.M(v20, var39_26, var40_27 + 16.0f * (1.0f - var51_44), var49_40, 16.0f * var51_44, 3.0f, var11_8, 0.0f, 0.0f, v21, 1.0f, v22, ColorPalette.I.E(), 0.0f, 0.0f, (short)var13_10, 0.0f, (int)MacroWidget.d("b", (int)26624, (long)(6058423523373421809L ^ a)), null);
                                }
                                context.getMatrices().pushMatrix();
                                context.getMatrices().translate(var39_26 + WatermarkWidget.0f, var40_27 + WatermarkWidget.0f);
                                context.getMatrices().scale(0.7f);
                                context.drawItem(var45_33.getDefaultStack(), 0, 0);
                                context.getMatrices().popMatrix();
                            }
                            v23 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v23, (String)MacroWidget.b("i", (int)9545, (long)(1589468708141504728L ^ a)));
                            var51_45 /* !! */  = new Color[1];
                            try {
                                try {
                                    var51_45 /* !! */ [0] = new Color((int)MacroWidget.d("b", (int)20166, (long)(7266789870448194100L ^ a)), true);
                                    RenderUtil.E.r(v23, (short)var33_22, var39_26 + (float)MacroWidget.d("b", (int)29483, (long)(4014399658692480984L ^ a)), var40_27 + 4.0f, var34_23, 0.5f, var35_24, 9.0f, var51_45 /* !! */ );
                                    v24 = var47_36;
                                    if (a < 0L || var38_32 != null) break block37;
                                    if (!v24) break block38;
                                }
                                catch (NumberFormatException v25) {
                                    throw new NumberFormatException();
                                }
                                v26 = ColorPalette.I.N();
                                break block39;
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                        }
                        v24 = var46_35;
                    }
                    try {
                        v26 = v24 != false ? ColorPalette.I.M() : Color.RED;
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
                }
                var51_45 /* !! */  = v26;
                Intrinsics.checkNotNull(var51_45 /* !! */ );
                this.Y(context, (String)var48_38, var4_3, var5_4, var39_26 + 18.0f, var40_27 + 3.0f, (Color)var51_45 /* !! */ , (byte)var6_5);
                var39_26 += var49_40 + WatermarkWidget.0f;
                var41_28 += var49_40 + WatermarkWidget.0f;
                if (a >= 0L) {
                    if (var38_32 == null) continue;
                }
                break block33;
            }
            this.Z(var41_28, 16.0f);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MacroWidget.c = KeyCombiner.a(1716137054361849485L, 3089456787703959817L, MethodHandles.lookup().lookupClass()).a(12264542889147L);
                        var20 = MacroWidget.c ^ 1065883010981L;
                        var22Fixall = var20 ^ 27741940835437L;
                        MacroWidget.i = new HashMap<K, V>(13);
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
                        var18_4 = new String[6];
                        var16_5 = 0;
                        var15_6 = "\u0000b\u00ba_\u0083\u0086\u0092\u0092%\u00a0o\u0088\u00e8Q\u0006\b\u009e\u000e|X\u00f6ub\u001e\u0010\u00c8\u00af\u00a3P\u008a\u00cd\u00f6\u00e3\u0000GS\u00e7yqCE\u0088\u00d2\u00ab\u001e\u0002\u00fa\u001a\u00b8\twP|Y\u0096\u00c1\u00a0\u00e24\u00bf\f\u009b\u00cd&\u00f4\u00afok\u00e43\u0095\bI\u0093\u008dK\u00dd8\u0015\u00f4<\u0082M\u00cft\u00e0\u00a9\u001e\u0088\u00bf\u00e0\u0094\u00ac\u00de~gC\u00e3\"\b\u00bd\u0088\u0089\u0005\u00a25\u001c\u00da\u00e0\u0011\u00de\u00a4\u00f9\u00ad[Y^\u0082\u00bb\u00e7`\u00c2\u00bd\u00f1z{\u007f\u00c7\u00bds0y\u0007\u00a0\u0094\u00a3\u0014\u00cb-\u00e2!\\\u008e\u00b6*\u00d5&\u0014\u00f1cFt\u00f4\u00fa\u00c0\u0090\u00150\u000bv)F\u0081(\u00e4`\u0000\u00e6\u00e1\u0093\u009b\u0013\u00f6P-\u00ca\n; \u008c\u00d1b\u0005\u000f\u0015\u00e7\u00e0_\u00b5}\u00af\u009d\f8A\u00a3\u00daj\u00f0\u0010\u00f9I\u00fc\u00bf\u0003\u00e82,B{]";
                        var17_7 = "\u0000b\u00ba_\u0083\u0086\u0092\u0092%\u00a0o\u0088\u00e8Q\u0006\b\u009e\u000e|X\u00f6ub\u001e\u0010\u00c8\u00af\u00a3P\u008a\u00cd\u00f6\u00e3\u0000GS\u00e7yqCE\u0088\u00d2\u00ab\u001e\u0002\u00fa\u001a\u00b8\twP|Y\u0096\u00c1\u00a0\u00e24\u00bf\f\u009b\u00cd&\u00f4\u00afok\u00e43\u0095\bI\u0093\u008dK\u00dd8\u0015\u00f4<\u0082M\u00cft\u00e0\u00a9\u001e\u0088\u00bf\u00e0\u0094\u00ac\u00de~gC\u00e3\"\b\u00bd\u0088\u0089\u0005\u00a25\u001c\u00da\u00e0\u0011\u00de\u00a4\u00f9\u00ad[Y^\u0082\u00bb\u00e7`\u00c2\u00bd\u00f1z{\u007f\u00c7\u00bds0y\u0007\u00a0\u0094\u00a3\u0014\u00cb-\u00e2!\\\u008e\u00b6*\u00d5&\u0014\u00f1cFt\u00f4\u00fa\u00c0\u0090\u00150\u000bv)F\u0081(\u00e4`\u0000\u00e6\u00e1\u0093\u009b\u0013\u00f6P-\u00ca\n; \u008c\u00d1b\u0005\u000f\u0015\u00e7\u00e0_\u00b5}\u00af\u009d\f8A\u00a3\u00daj\u00f0\u0010\u00f9I\u00fc\u00bf\u0003\u00e82,B{]".length();
                        var14_8 = 24;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = MacroWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u00a7j\u0000\u00ee5\u0010\u00ec$\u0001\u00e8\u008f*_\u0016\u00a8\\\u0018@(\u00ee\u009c\u00c9+4\u00df\u009b\u00a0\u001ar\u00bd\u00ef\u00ac\u0094I\u00e9\u00d9\u00c6\u0005#m\u00cd";
                            var17_7 = "\u00a7j\u0000\u00ee5\u0010\u00ec$\u0001\u00e8\u008f*_\u0016\u00a8\\\u0018@(\u00ee\u009c\u00c9+4\u00df\u009b\u00a0\u001ar\u00bd\u00ef\u00ac\u0094I\u00e9\u00d9\u00c6\u0005#m\u00cd".length();
                            var14_8 = 16;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = MacroWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                MacroWidget.d = var18_4;
                MacroWidget.e = new String[6];
                MacroWidget.n = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[4];
                var3_14 = 0;
                var4_15 = "\u00bc\u0010\u0010\u0099\u0018\u00e5J\u009d\u0013+\u00cfz\u00a5\\\u00cf\u009b";
                var5_16 = "\u00bc\u0010\u0010\u0099\u0018\u00e5J\u009d\u0013+\u00cfz\u00a5\\\u00cf\u009b".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl80:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u00d9\u00a5'\u00f8PX1\u0013W\u00be\u00f5X\u00e5\u000eMx";
                    var5_16 = "\u00d9\u00a5'\u00f8PX1\u0013W\u00be\u00f5X\u00e5\u000eMx".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl106:
                // 1 sources

                ** continue;
            }
        }
        MacroWidget.j = var6_13;
        MacroWidget.m = new Integer[4];
        MacroWidget.K = new MacroWidget(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5A27;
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
                throw new RuntimeException("su/catlean/MacroWidget", exception);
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
            MacroWidget.e[n11] = MacroWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MacroWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MacroWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B44;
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
                throw new RuntimeException("su/catlean/MacroWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MacroWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MacroWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/MacroWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MacroWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MacroWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

