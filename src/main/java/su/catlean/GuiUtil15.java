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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiUtil14;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ColorPalette;

public final class GuiUtil15
extends GuiUtil14 {
    private final float H;
    @NotNull
    private KMutableProperty0 i;
    @NotNull
    private KMutableProperty0 S;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public GuiUtil15(long a10, float width, @NotNull KMutableProperty0 ref, @NotNull KMutableProperty0 hoverRef) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(ref, (String)((Object)GuiUtil15.a("u", (int)29675, (long)(0x1609E8DC803F6E7DL ^ a10))));
        Intrinsics.checkNotNullParameter(hoverRef, (String)((Object)GuiUtil15.a("u", (int)21908, (long)(0x10C2AF9920624807L ^ a10))));
        this.H = width;
        this.i = ref;
        this.S = hoverRef;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block53: {
            block54: {
                block51: {
                    block52: {
                        block50: {
                            block49: {
                                block48: {
                                    block43: {
                                        block46: {
                                            block45: {
                                                block47: {
                                                    block44: {
                                                        block41: {
                                                            block40: {
                                                                block42: {
                                                                    block39: {
                                                                        EnumHolder135 = a;
                                                                        Proxy = EnumHolder135 ^ 9475175282101L;
                                                                        var8_7 = (int)(Proxy >>> 32);
                                                                        var9_8 = (int)(Proxy << 32 >>> 48);
                                                                        var10_9 = (int)(Proxy << 48 >>> 48);
                                                                        var11_10 = EnumHolder135 ^ 125113463810389L;
                                                                        var13_11 = EnumHolder135 ^ 89716471336024L;
                                                                        var15_12 = EnumHolder135 ^ 77965725810454L;
                                                                        ShaderManager = EnumHolder135 ^ 58266764505686L;
                                                                        var17_13 = (int)(ShaderManager >>> 48);
                                                                        var18_14 = (int)(ShaderManager << 16 >>> 32);
                                                                        var19_15 = (int)(ShaderManager << 48 >>> 48);
                                                                        Internal36 = ReflectionInterop.a("A", (long)-4954277123998866294L, (long)a);
                                                                        Intrinsics.checkNotNullParameter(context, (String)GuiUtil15.a("u", (int)8815, (long)(7775793691372667871L ^ a)));
                                                                        var30_16 = Internal36;
                                                                        try {
                                                                            try {
                                                                                ReflectionUtil156 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                                                if (var30_16 != null) break block39;
                                                                                if (ReflectionUtil156 > 0) break block40;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            cfr_temp_0 = mouseX - (x + (this.H - 88.0f));
                                                                            ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                        }
                                                                        catch (NumberFormatException EnumHolder137) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (var30_16 != null) break block41;
                                                                            if (ReflectionUtil156 > 0) break block42;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        ReflectionUtil156 = (float)true;
                                                                        break block41;
                                                                    }
                                                                    catch (NumberFormatException RenderUtil08) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                ReflectionUtil156 = (float)false;
                                                                break block41;
                                                            }
                                                            ReflectionUtil156 = (float)false;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (a >= 0L) {
                                                                        if (ReflectionUtil156 == false) break block43;
                                                                        ReflectionUtil156 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                                                    }
                                                                    ItemUtil10 = var30_16;
                                                                    if (a > 0L) {
                                                                        if (ItemUtil10 != null) break block44;
                                                                    }
                                                                    ** GOTO lbl90
                                                                }
                                                                catch (NumberFormatException v10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (ReflectionUtil156 > 0) break block45;
                                                            }
                                                            catch (NumberFormatException v11) {
                                                                throw new NumberFormatException();
                                                            }
                                                            cfr_tempFixall = mouseY - (y + 13.0f);
                                                            ReflectionUtil156 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            ItemUtil10 = var30_16;
lbl90:
                                                            // WatermarkWidget sources

                                                            if (ItemUtil10 != null) break block46;
                                                            if (ReflectionUtil156 > 0) break block47;
                                                        }
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ReflectionUtil156 = (float)true;
                                                        break block46;
                                                    }
                                                    catch (NumberFormatException v14) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ReflectionUtil156 = (float)false;
                                                break block46;
                                            }
                                            ReflectionUtil156 = (float)false;
                                        }
                                        try {
                                            if (a <= 0L) break block48;
                                            if (ReflectionUtil156 == false) break block43;
                                            ReflectionUtil156 = (float)true;
                                            break block48;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil156 = (float)false;
                                }
                                var31_17 = ReflectionUtil156;
                                try {
                                    if (a > 0L && var31_17 != false) {
                                        this.S.set(this);
                                    }
                                }
                                catch (NumberFormatException v16) {
                                    throw new NumberFormatException();
                                }
                                try {
                                    v17 = context.getMatrices();
                                    v18 = v17;
                                    Intrinsics.checkNotNullExpressionValue(v17, (String)GuiUtil15.a("u", (int)7324, (long)(5551865918682922287L ^ a)));
                                    v19 = x;
                                    v20 = y;
                                    v21 = this.H - 88.0f;
                                    v22 = 13.0f;
                                    v23 = WatermarkWidget.0f;
                                    v24 = var31_17 != false ? WatermarkWidget.0f : 0.0f;
                                }
                                catch (NumberFormatException v25) {
                                    throw new NumberFormatException();
                                }
                                v26 = ColorPalette.I.r().darker();
                                Intrinsics.checkNotNullExpressionValue(v26, (String)GuiUtil15.a("u", (int)29736, (long)(4267381978532877716L ^ a)));
                                var20_18 = null;
                                var21_19 = GuiUtil15.b("w", (int)17479, (long)(4760318647387353178L ^ a));
                                var22_20 = 0.0f;
                                var23_21 = 0.0f;
                                var24_22 = 0.0f;
                                var25_23 = ColorPalette.I.E();
                                var26_24 = v26;
                                var27_25 = 1.0f;
                                var28_26 = 0.0f;
                                var29_27 = v24;
                                ReflectionUtil02.M(v18, v19, v20, v21, v22, v23, var8_7, var29_27, var28_26, (char)var9_8, var27_25, var26_24, var25_23, var24_22, var23_21, (short)var10_9, var22_20, (int)var21_19, var20_18);
                                v27 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v27, (String)GuiUtil15.a("u", (int)28249, (long)(1915251758294536167L ^ a)));
                                var32_28 /* !! */  = new Color[]{new Color((int)GuiUtil15.b("w", (int)12475, (long)(6241392911947629733L ^ a)), true)};
                                RenderUtil.E.r(v27, (short)var17_13, x + (this.H - 88.0f) * 0.33f, y + WatermarkWidget.0f, var18_14, 0.5f, var19_15, 9.0f, var32_28 /* !! */ );
                                v28 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v28, (String)GuiUtil15.a("u", (int)28249, (long)(1915251758294536167L ^ a)));
                                var32_28 /* !! */  = new Color[1];
                                try {
                                    var32_28 /* !! */ [0] = new Color((int)GuiUtil15.b("w", (int)26265, (long)(7241698887189156486L ^ a)), true);
                                    RenderUtil.E.r(v28, (short)var17_13, x + (this.H - 88.0f) * 0.66f, y + WatermarkWidget.0f, var18_14, 0.5f, var19_15, 9.0f, var32_28 /* !! */ );
                                    v29 = ReflectionUtil61.D(var15_12);
                                    v30 = context;
                                    v31 = GuiUtil15.a("u", (int)26157, (long)(9084727648305973140L ^ a));
                                    v32 = x + (this.H - 88.0f) * 0.16f;
                                    v33 = y + 5.0f;
                                    if (((Number)this.i.get()).intValue() == 0) break block49;
                                    v34 = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(v34, (String)GuiUtil15.a("u", (int)19962, (long)(6007901956434439232L ^ a)));
                                    v35 = RenderUtil.E.e(var11_10, v34, 0.5f);
                                    break block50;
                                }
                                catch (NumberFormatException v36) {
                                    throw new NumberFormatException();
                                }
                            }
                            v35 = Color.WHITE;
                        }
                        var32_28 /* !! */  = v35;
                        try {
                            try {
                                Intrinsics.checkNotNull(var32_28 /* !! */ );
                                v37 /* !! */  = var32_28 /* !! */ ;
                                if (a >= 0L) {
                                    if (var30_16 != null) break block51;
                                    v29.R(v30, (String)v31, v32, v33, var13_11, (Color)v37 /* !! */ );
                                    v29 = ReflectionUtil61.D(var15_12);
                                    v30 = context;
                                    v31 = GuiUtil15.a("u", (int)20106, (long)(1967268206553214773L ^ a));
                                    v32 = x + (this.H - 88.0f) * 0.49f;
                                    v33 = y + 5.0f;
                                    v37 /* !! */  = this.i.get();
                                }
                                if (((Number)v37 /* !! */ ).intValue() == 1) break block52;
                            }
                            catch (NumberFormatException v38) {
                                throw new NumberFormatException();
                            }
                            v39 = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(v39, (String)GuiUtil15.a("u", (int)4514, (long)(5160850948961464345L ^ a)));
                            v40 = RenderUtil.E.e(var11_10, v39, 0.5f);
                            break block51;
                        }
                        catch (NumberFormatException v41) {
                            throw new NumberFormatException();
                        }
                    }
                    v40 = Color.WHITE;
                }
                var32_28 /* !! */  = v40;
                try {
                    try {
                        Intrinsics.checkNotNull(var32_28 /* !! */ );
                        v42 /* !! */  = var32_28 /* !! */ ;
                        if (a > 0L) {
                            if (var30_16 != null) break block53;
                            v29.R(v30, (String)v31, v32, v33, var13_11, (Color)v42 /* !! */ );
                            v29 = ReflectionUtil61.D(var15_12);
                            v30 = context;
                            v31 = GuiUtil15.a("u", (int)20072, (long)(2179142190018473946L ^ a));
                            v32 = x + (this.H - 88.0f) * 0.81f;
                            v33 = y + 5.0f;
                            v42 /* !! */  = this.i.get();
                        }
                        if (((Number)v42 /* !! */ ).intValue() == WatermarkWidget) break block54;
                    }
                    catch (NumberFormatException v43) {
                        throw new NumberFormatException();
                    }
                    v44 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(v44, (String)GuiUtil15.a("u", (int)4514, (long)(5160850948961464345L ^ a)));
                    v45 = RenderUtil.E.e(var11_10, v44, 0.5f);
                    break block53;
                }
                catch (NumberFormatException v46) {
                    throw new NumberFormatException();
                }
            }
            v45 = Color.WHITE;
        }
        var32_28 /* !! */  = v45;
        Intrinsics.checkNotNull(var32_28 /* !! */ );
        v29.R(v30, (String)v31, v32, v33, var13_11, (Color)var32_28 /* !! */ );
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        this.i.set((((Number)this.i.get()).intValue() + 1) % 3);
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        GuiUtil15.a = KeyCombiner.a(-458690307249717690L, 3538049932840310293L, MethodHandles.lookup().lookupClass()).a(14435337443381L);
                        GuiUtil15.d = new HashMap<K, V>(13);
                        var11 = GuiUtil15.a ^ 67528233230842L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[11];
                        var18_4 = 0;
                        var17_5 = "q4\u0088\u00e8\u00a0\u001bS\u00b2\u00b49\u00c4\u0013\u00ab\u00fd\\\u001d\u0010\u0096\u0089\u008b\u001a\u00b0\u00dd\\\u00db\u000fU*\u00b5\u00bc}\u00e1i\u0010\u00e8xM\u00e6\u009a\u0095\tF\u00a9\u00dd\u00cb7\u0017UK\u00bc\u0010\u00d3\u0091\u00d5\u001f\u00b7\u0096|\u00dc\u008f\t\u00e2Ss\u00bf\u0016\u00ce\u0018\u0003`\u00ff\u00afK\u0000x{#4\u0088\u0091\u00edx\u00f1\u00d4\u0015\u00e3\u00b9\u008b\b\u0086\u007f\u0098\u0010]^d\u00a3\u0083;\u009fP\u0082\u008d\u00de\u00cb\u009eBJ\u0019 \u00ff:\u00c3\u00ea\u00ecdc\u00fa\u0002\u00ff\u00f6o\u009b\rc\u00d4a\u00f7V\u0019'\n\u008aa\u0099o\u00f0\u0091\u0088k\u00e5\u00ec\u0018\u00d6J\u0083&\u00e4fy\u00fa+\u00bf\u000ei!\u0019\u00ae\u00c8J\u00f1\u0011\u00d2\u00cb\u00c4;\b\u0010l\u00d6\u00be\u00f4\u00d0\u008c\u0003s\u009c\u00d8\u009984\u00be\u0095\u00fb";
                        var19_6 = "q4\u0088\u00e8\u00a0\u001bS\u00b2\u00b49\u00c4\u0013\u00ab\u00fd\\\u001d\u0010\u0096\u0089\u008b\u001a\u00b0\u00dd\\\u00db\u000fU*\u00b5\u00bc}\u00e1i\u0010\u00e8xM\u00e6\u009a\u0095\tF\u00a9\u00dd\u00cb7\u0017UK\u00bc\u0010\u00d3\u0091\u00d5\u001f\u00b7\u0096|\u00dc\u008f\t\u00e2Ss\u00bf\u0016\u00ce\u0018\u0003`\u00ff\u00afK\u0000x{#4\u0088\u0091\u00edx\u00f1\u00d4\u0015\u00e3\u00b9\u008b\b\u0086\u007f\u0098\u0010]^d\u00a3\u0083;\u009fP\u0082\u008d\u00de\u00cb\u009eBJ\u0019 \u00ff:\u00c3\u00ea\u00ecdc\u00fa\u0002\u00ff\u00f6o\u009b\rc\u00d4a\u00f7V\u0019'\n\u008aa\u0099o\u00f0\u0091\u0088k\u00e5\u00ec\u0018\u00d6J\u0083&\u00e4fy\u00fa+\u00bf\u000ei!\u0019\u00ae\u00c8J\u00f1\u0011\u00d2\u00cb\u00c4;\b\u0010l\u00d6\u00be\u00f4\u00d0\u008c\u0003s\u009c\u00d8\u009984\u00be\u0095\u00fb".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiUtil15.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "X\u00dd|Jf\u00f1\u00f3HJA.,\u0018\u009c\u00d8\u00f1&\u00dd\u0084S\u0002W?\u0084\u00c6\u001a\u00f1*\u00bao\\%\u0010i6No\u00f4\u00b7\u0091\u0085\u00d3\u00dc\u00e6\u000e\u009b\u001f\u00cf\u00aa";
                            var19_6 = "X\u00dd|Jf\u00f1\u00f3HJA.,\u0018\u009c\u00d8\u00f1&\u00dd\u0084S\u0002W?\u0084\u00c6\u001a\u00f1*\u00bao\\%\u0010i6No\u00f4\u00b7\u0091\u0085\u00d3\u00dc\u00e6\u000e\u009b\u001f\u00cf\u00aa".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiUtil15.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                GuiUtil15.b = var20_3;
                GuiUtil15.c = new String[11];
                GuiUtil15.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "#=\u0014D\u00be\u0017\u00d9_\u0081%\u00cf\u0011\u0098\u00df\\:\u00c4P\u000es\u00d4s\u0011\u0087";
                var5_15 = "#=\u0014D\u00be\u0017\u00d9_\u0081%\u00cf\u0011\u0098\u00df\\:\u00c4P\u000es\u00d4s\u0011\u0087".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        GuiUtil15.e = var6_12;
        GuiUtil15.f = new Integer[3];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5B7A;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil15", exception);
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
            GuiUtil15.c[n11] = GuiUtil15.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil15.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xEDF;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil15", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil15.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil15.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil15.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil15.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

