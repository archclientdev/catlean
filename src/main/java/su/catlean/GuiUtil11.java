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

public final class GuiUtil11
extends GuiUtil14 {
    private final float Y;
    @NotNull
    private String K;
    @NotNull
    private String r;
    @NotNull
    private KMutableProperty0 j;
    @NotNull
    private KMutableProperty0 a;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    public GuiUtil11(float width, long a10, @NotNull String first, @NotNull String second, @NotNull KMutableProperty0 ref, @NotNull KMutableProperty0 hoverRef) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(first, (String)((Object)GuiUtil11.a("u", (int)25128, (long)(0x31E7BDACF1E57235L ^ a10))));
        Intrinsics.checkNotNullParameter(second, (String)((Object)GuiUtil11.a("u", (int)29629, (long)(0xAB41D48408663AFL ^ a10))));
        Intrinsics.checkNotNullParameter(ref, (String)((Object)GuiUtil11.a("u", (int)20849, (long)(0x665CB772DCA04162L ^ a10))));
        Intrinsics.checkNotNullParameter(hoverRef, (String)((Object)GuiUtil11.a("u", (int)31991, (long)(0x3906169EC278ECE0L ^ a10))));
        this.Y = width;
        this.K = first;
        this.r = second;
        this.j = ref;
        this.a = hoverRef;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block52: {
            block50: {
                block51: {
                    block49: {
                        block48: {
                            block47: {
                                block42: {
                                    block45: {
                                        block44: {
                                            block46: {
                                                block43: {
                                                    block40: {
                                                        block39: {
                                                            block41: {
                                                                block38: {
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
                                                                    Internal36 = ReflectionInterop.a("A", (long)-4961191644404559348L, (long)a);
                                                                    Intrinsics.checkNotNullParameter(context, (String)GuiUtil11.a("u", (int)6947, (long)(1449364443097225523L ^ a)));
                                                                    var30_16 = Internal36;
                                                                    try {
                                                                        try {
                                                                            ReflectionUtil156 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                                            if (var30_16 == null) break block38;
                                                                            if (ReflectionUtil156 > 0) break block39;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder136) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        cfr_temp_0 = mouseX - (x + (this.Y - 88.0f));
                                                                        ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException EnumHolder137) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (var30_16 == null) break block40;
                                                                        if (ReflectionUtil156 > 0) break block41;
                                                                    }
                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ReflectionUtil156 = (float)true;
                                                                    break block40;
                                                                }
                                                                catch (NumberFormatException RenderUtil08) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ReflectionUtil156 = (float)false;
                                                            break block40;
                                                        }
                                                        ReflectionUtil156 = (float)false;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (a > 0L) {
                                                                    if (ReflectionUtil156 == false) break block42;
                                                                    ReflectionUtil156 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                                                }
                                                                ItemUtil10 = var30_16;
                                                                if (a >= 0L) {
                                                                    if (ItemUtil10 == null) break block43;
                                                                }
                                                                ** GOTO lbl90
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (ReflectionUtil156 > 0) break block44;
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

                                                        if (ItemUtil10 == null) break block45;
                                                        if (ReflectionUtil156 > 0) break block46;
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil156 = (float)true;
                                                    break block45;
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ReflectionUtil156 = (float)false;
                                            break block45;
                                        }
                                        ReflectionUtil156 = (float)false;
                                    }
                                    try {
                                        if (a < 0L) break block47;
                                        if (ReflectionUtil156 == false) break block42;
                                        ReflectionUtil156 = (float)true;
                                        break block47;
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ReflectionUtil156 = (float)false;
                            }
                            var31_17 = ReflectionUtil156;
                            try {
                                if (a >= 0L && var31_17 != false) {
                                    this.a.set(this);
                                }
                            }
                            catch (NumberFormatException v16) {
                                throw new NumberFormatException();
                            }
                            try {
                                v17 = context.getMatrices();
                                v18 = v17;
                                Intrinsics.checkNotNullExpressionValue(v17, (String)GuiUtil11.a("u", (int)25678, (long)(1861673343080605270L ^ a)));
                                v19 = x;
                                v20 = y;
                                v21 = this.Y - 88.0f;
                                v22 = 13.0f;
                                v23 = WatermarkWidget.0f;
                                v24 = var31_17 != false ? WatermarkWidget.0f : 0.0f;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            v26 = ColorPalette.I.r().darker();
                            Intrinsics.checkNotNullExpressionValue(v26, (String)GuiUtil11.a("u", (int)9302, (long)(8373656296146724428L ^ a)));
                            var20_18 = null;
                            var21_19 = GuiUtil11.b("o", (int)23979, (long)(3420310762259342168L ^ a));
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
                            Intrinsics.checkNotNullExpressionValue(v27, (String)GuiUtil11.a("u", (int)2040, (long)(3968737653276231141L ^ a)));
                            var32_28 /* !! */  = new Color[1];
                            try {
                                var32_28 /* !! */ [0] = new Color((int)GuiUtil11.b("o", (int)10786, (long)(8343358382894519504L ^ a)), true);
                                RenderUtil.E.r(v27, (short)var17_13, x + (this.Y - 88.0f) / WatermarkWidget.0f, y + WatermarkWidget.0f, var18_14, 0.5f, var19_15, 9.0f, var32_28 /* !! */ );
                                v28 = ReflectionUtil61.D(var15_12);
                                v29 = context;
                                v30 = this.K;
                                v31 = x + (this.Y - 88.0f) * 0.25f;
                                v32 = y + 5.0f;
                                if (!((Boolean)this.j.get()).booleanValue()) break block48;
                                v33 = Color.WHITE;
                                Intrinsics.checkNotNullExpressionValue(v33, (String)GuiUtil11.a("u", (int)13164, (long)(4090899064846741877L ^ a)));
                                v34 = RenderUtil.E.e(var11_10, v33, 0.5f);
                                break block49;
                            }
                            catch (NumberFormatException v35) {
                                throw new NumberFormatException();
                            }
                        }
                        v34 = Color.WHITE;
                    }
                    var32_28 /* !! */  = v34;
                    try {
                        try {
                            Intrinsics.checkNotNull(var32_28 /* !! */ );
                            v36 /* !! */  = var32_28 /* !! */ ;
                            if (a > 0L) {
                                if (var30_16 == null) break block50;
                                v28.R(v29, v30, v31, v32, var13_11, (Color)v36 /* !! */ );
                                v28 = ReflectionUtil61.D(var15_12);
                                v29 = context;
                                v30 = this.r;
                                v31 = x + (this.Y - 88.0f) * 0.75f;
                                v32 = y + 5.0f;
                                v36 /* !! */  = this.j.get();
                            }
                            if (((Boolean)v36 /* !! */ ).booleanValue()) break block51;
                        }
                        catch (NumberFormatException v37) {
                            throw new NumberFormatException();
                        }
                        v38 = Color.WHITE;
                        Intrinsics.checkNotNullExpressionValue(v38, (String)GuiUtil11.a("u", (int)10545, (long)(7733447928239975213L ^ a)));
                        v39 = RenderUtil.E.e(var11_10, v38, 0.5f);
                        break block50;
                    }
                    catch (NumberFormatException v40) {
                        throw new NumberFormatException();
                    }
                }
                v39 = Color.WHITE;
            }
            var32_28 /* !! */  = v39;
            try {
                Intrinsics.checkNotNull(var32_28 /* !! */ );
                v28.R(v29, v30, v31, v32, var13_11, (Color)var32_28 /* !! */ );
                v41 = ReflectionInterop.a("A", (long)-4965354210060288387L, (long)a);
                if (a > 0L) {
                    if (v41 != null) break block52;
                    v41 = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)v41, (long)-4962569587910628141L, (long)a);
            }
            catch (NumberFormatException v42) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        boolean bl2;
        KMutableProperty0 kMutableProperty0;
        block2: {
            block3: {
                CallSite callSite = ReflectionInterop.a("A", (long)-5824728991452674560L, (long)a10);
                try {
                    kMutableProperty0 = this.j;
                    bl2 = (Boolean)this.j.get();
                    if (callSite == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        kMutableProperty0.set(bl2);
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
                        GuiUtil11.b = KeyCombiner.a(-4132430499161777027L, 2356852502496304642L, MethodHandles.lookup().lookupClass()).a(100144548754789L);
                        GuiUtil11.e = new HashMap<K, V>(13);
                        var11 = GuiUtil11.b ^ 88325167145740L;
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
                        var20_3 = new String[10];
                        var18_4 = 0;
                        var17_5 = "\u001b\u000b$\u00e6\u0083\f\u00b9\u00f1*=&\u00f3R[\u00b1V \u00f5\u009f\u00e9\u00f0\u0097\u00fd\u00c50\u0083B`m\u0081\u00b3b\u00c4\u0083l}\u00bd\u0006s*\u00e9\u0091\u00af\u00fa\u00e4\u00af\u0010-\u00ab \u00cc\u00ef\u0007\u009b\u00ab3\u00a3\u0001\u0089\u00a2\u00abm\bs\u00a2_\u0094n\u00d7\u00f79j\u00939(\u0082^?\u00c1y\u009d\r \u00ab;\u0016*\u00e42C\u00e8 \u00d6\u0081\u00dd\u00ded\f8.O\u0000\u0016s5\u00b6\u008e\u00cbT:Gb\u00fa\u00b5\u0080 >\u00cb\u0019]\u00af6\u00a1\u00e3\u0006\u00b3\u00edi\u00b8*Z\u00c6\u00a2*f\u0082[\u009b\u00d7a\u009c\u0088-\u0005\u00d5K@A\u0010z\u0091fz\u00db\u001d\u00cf\u00d7L>\u00b0=8`\u0082Z\u0010\u0005\u0081Zx\u00c4\u0006\u00feA\u0083\u001b\u008a\u0013yv\u00b2\u008a\u0010\u00e2s\u00de\u00e5\u0004)(\u00bb\u00fa\u009b\u00a2\u0012R\u0014\u009c\u001a";
                        var19_6 = "\u001b\u000b$\u00e6\u0083\f\u00b9\u00f1*=&\u00f3R[\u00b1V \u00f5\u009f\u00e9\u00f0\u0097\u00fd\u00c50\u0083B`m\u0081\u00b3b\u00c4\u0083l}\u00bd\u0006s*\u00e9\u0091\u00af\u00fa\u00e4\u00af\u0010-\u00ab \u00cc\u00ef\u0007\u009b\u00ab3\u00a3\u0001\u0089\u00a2\u00abm\bs\u00a2_\u0094n\u00d7\u00f79j\u00939(\u0082^?\u00c1y\u009d\r \u00ab;\u0016*\u00e42C\u00e8 \u00d6\u0081\u00dd\u00ded\f8.O\u0000\u0016s5\u00b6\u008e\u00cbT:Gb\u00fa\u00b5\u0080 >\u00cb\u0019]\u00af6\u00a1\u00e3\u0006\u00b3\u00edi\u00b8*Z\u00c6\u00a2*f\u0082[\u009b\u00d7a\u009c\u0088-\u0005\u00d5K@A\u0010z\u0091fz\u00db\u001d\u00cf\u00d7L>\u00b0=8`\u0082Z\u0010\u0005\u0081Zx\u00c4\u0006\u00feA\u0083\u001b\u008a\u0013yv\u00b2\u008a\u0010\u00e2s\u00de\u00e5\u0004)(\u00bb\u00fa\u009b\u00a2\u0012R\u0014\u009c\u001a".length();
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
                            var20_3[var18_4++] = GuiUtil11.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d8\u001f\u001d#\u008a1]\u00dcP\u00f7\u00c3\u0098\u00acUc\u00ac\u0010/\u00f45\u00dd\u00cf\u00b8y\u00c6\u0003\r@\u0091\u00b8\u00b3\u0000\u008b";
                            var19_6 = "\u00d8\u001f\u001d#\u008a1]\u00dcP\u00f7\u00c3\u0098\u00acUc\u00ac\u0010/\u00f45\u00dd\u00cf\u00b8y\u00c6\u0003\r@\u0091\u00b8\u00b3\u0000\u008b".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = GuiUtil11.a(var21_9).intern();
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
                GuiUtil11.c = var20_3;
                GuiUtil11.d = new String[10];
                GuiUtil11.h = new HashMap<K, V>(13);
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
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\\\u00d2B\u00c7\u00e9\u00cc\u00b8\u00be\u009eo\u0007!\u00c2FO\u00f4";
                var5_15 = "\\\u00d2B\u00c7\u00e9\u00cc\u00b8\u00be\u009eo\u0007!\u00c2FO\u00f4".length();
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
        GuiUtil11.f = var6_12;
        GuiUtil11.g = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x78D9;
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
                throw new RuntimeException("su/catlean/GuiUtil11", exception);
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
            GuiUtil11.d[n11] = GuiUtil11.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil11.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x433;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil11", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil11.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil11.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil11.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil11.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

