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
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.DynamicTextures;
import su.catlean.ReflectionUtil02;
import su.catlean.EntityUtil02;
import su.catlean.ClickGuiState;
import su.catlean.GuiUtil14;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil78;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.IconRegistry;
import su.catlean.ColorPalette;

public final class GuiUtil10
extends GuiUtil14 {
    @NotNull
    private String U;
    @Nullable
    private Identifier A;
    private boolean N;
    private boolean e;
    @NotNull
    private ClickGuiState r;
    private static boolean w;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public GuiUtil10(@NotNull String name, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x549B93DEC4DBL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(name, (String)((Object)GuiUtil10.a("i", (int)30736, (long)(0x2FB718138D0A0395L ^ a10))));
        this.U = name;
        this.r = new ClickGuiState(Easing.OUT_QUINT, i, (short)n10, (short)n11, n12);
    }

    @NotNull
    public final String s() {
        return this.U;
    }

    public final void D(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)GuiUtil10.a("i", (int)25366, (long)(0x50C6CC2A99D4B76CL ^ a10))));
        this.U = string;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block58: {
            block60: {
                block59: {
                    block55: {
                        block57: {
                            block56: {
                                block54: {
                                    block53: {
                                        block48: {
                                            block51: {
                                                block50: {
                                                    block52: {
                                                        block49: {
                                                            block46: {
                                                                block45: {
                                                                    block47: {
                                                                        block44: {
                                                                            EnumHolder135 = a;
                                                                            var8_7 = EnumHolder135 ^ 21249269972277L;
                                                                            var10_8 = EnumHolder135 ^ 117470694120246L;
                                                                            Proxy = EnumHolder135 ^ 9475175282101L;
                                                                            var12_9 = (int)(Proxy >>> 32);
                                                                            var13_10 = (int)(Proxy << 32 >>> 48);
                                                                            var14_11 = (int)(Proxy << 48 >>> 48);
                                                                            ShaderManager = EnumHolder135 ^ 59781074980280L;
                                                                            var15_12 = (int)(ShaderManager >>> 32);
                                                                            var16_13 = (int)(ShaderManager << 32 >>> 48);
                                                                            var17_14 = (int)(ShaderManager << 48 >>> 48);
                                                                            var18_15 = EnumHolder135 ^ 26017145320967L;
                                                                            var20_16 = EnumHolder135 ^ 125113463810389L;
                                                                            var22_17 = EnumHolder135 ^ 77965725810454L;
                                                                            var24_18 = EnumHolder135 ^ 126456028544054L;
                                                                            Internal36 = ReflectionInterop.a("A", (long)-4909047586424252374L, (long)a);
                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiUtil10.a("i", (int)20977, (long)(4010809843864238280L ^ a)));
                                                                            var36_19 = Internal36;
                                                                            var37_20 = x + 4.0f;
                                                                            try {
                                                                                try {
                                                                                    cfr_temp_0 = mouseX - (x + 102.0f);
                                                                                    ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                    if (var36_19 != false) break block44;
                                                                                    if (ReflectionUtil156 > 0) break block45;
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                ReflectionUtil156 = var37_20 == mouseX ? 0 : (var37_20 < mouseX ? -1 : 1);
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (var36_19 != false) break block46;
                                                                                if (ReflectionUtil156 > 0) break block47;
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            ReflectionUtil156 = (float)true;
                                                                            break block46;
                                                                        }
                                                                        catch (NumberFormatException RenderUtil08) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    ReflectionUtil156 = (float)false;
                                                                    break block46;
                                                                }
                                                                ReflectionUtil156 = (float)false;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (a >= 0L) {
                                                                            if (ReflectionUtil156 == false) break block48;
                                                                            ReflectionUtil156 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                                                        }
                                                                        ItemUtil10 = var36_19;
                                                                        if (a > 0L) {
                                                                            if (ItemUtil10 != false) break block49;
                                                                        }
                                                                        ** GOTO lbl94
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (ReflectionUtil156 > 0) break block50;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_tempFixall = mouseY - (y + 25.0f);
                                                                ReflectionUtil156 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException v12) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                ItemUtil10 = var36_19;
lbl94:
                                                                // WatermarkWidget sources

                                                                if (ItemUtil10 != false) break block51;
                                                                if (ReflectionUtil156 > 0) break block52;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ReflectionUtil156 = (float)true;
                                                            break block51;
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    ReflectionUtil156 = (float)false;
                                                    break block51;
                                                }
                                                ReflectionUtil156 = (float)false;
                                            }
                                            try {
                                                if (a <= 0L) break block53;
                                                if (ReflectionUtil156 == false) break block48;
                                                ReflectionUtil156 = (float)true;
                                                break block53;
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        ReflectionUtil156 = (float)false;
                                    }
                                    try {
                                        this.e = ReflectionUtil156;
                                        v16 = this.r;
                                        v17 = this.e != false ? 1.0f : 0.0f;
                                    }
                                    catch (NumberFormatException v18) {
                                        throw new NumberFormatException();
                                    }
                                    try {
                                        v16.j(v17, var8_7);
                                        v19 = context.getMatrices();
                                        v20 = v19;
                                        Intrinsics.checkNotNullExpressionValue(v19, (String)GuiUtil10.a("i", (int)785, (long)(8539959503239686699L ^ a)));
                                        v21 = x + 4.0f;
                                        v22 = y;
                                        v23 = 102.0f;
                                        v24 = 25.0f;
                                        v25 = WatermarkWidget.0f;
                                        v26 = this.e != false ? WatermarkWidget.0f : 0.0f;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                    var26_21 = null;
                                    var27_22 = GuiUtil10.b("w", (int)20959, (long)(8627845893351939525L ^ a));
                                    var28_23 = 0.0f;
                                    var29_24 = 0.0f;
                                    var30_25 = 0.0f;
                                    var31_26 = ColorPalette.I.E();
                                    var32_27 = ColorPalette.I.r();
                                    var33_28 = 1.0f;
                                    var34_29 = 0.15f;
                                    var35_30 = v26;
                                    try {
                                        try {
                                            ReflectionUtil02.M(v20, v21, v22, v23, v24, v25, var12_9, var35_30, var34_29, (char)var13_10, var33_28, var32_27, var31_26, var30_25, var29_24, (short)var14_11, var28_23, (int)var27_22, var26_21);
                                            v28 = this;
                                            if (a <= 0L || var36_19 != false) break block54;
                                            if (v28.A == null) {
                                            }
                                            ** GOTO lbl198
                                        }
                                        catch (NumberFormatException v29) {
                                            throw new NumberFormatException();
                                        }
                                        v28 = this;
                                    }
                                    catch (NumberFormatException v30) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            v31 = v28.N;
                                            if (a <= 0L || var36_19 != false) break block55;
                                            if (v31 != 0) break block56;
                                        }
                                        catch (NumberFormatException v32) {
                                            throw new NumberFormatException();
                                        }
                                        this.N = true;
                                        this.A = DynamicTextures.P.y(var15_12, var16_13, (String)GuiUtil10.a("i", (int)19608, (long)(3104272712311203238L ^ a)) + this.U + (String)GuiUtil10.a("i", (int)26443, (long)(6726784134687084157L ^ a)), var17_14);
                                        this.N = false;
                                        if (a < 0L) break block57;
                                        if (var36_19 == false) break block56;
                                    }
                                    catch (NumberFormatException v33) {
                                        throw new NumberFormatException();
                                    }
lbl198:
                                    // WatermarkWidget sources

                                    v34 = y + (float)WatermarkWidget;
                                    v35 = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(v35, (String)GuiUtil10.a("i", (int)13872, (long)(3112405971270835983L ^ a)));
                                    v36 = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(v36, (String)GuiUtil10.a("i", (int)9664, (long)(1015320633453317371L ^ a)));
                                    v37 = context.getMatrices();
                                    v38 = this.A;
                                    Intrinsics.checkNotNull(v38);
                                    su.catlean.ReflectionUtil78.N(x + 6.0f, v34, 20.0f, var24_18, 20.0f, WatermarkWidget.0f, 0.0f, 0.0f, 1.0f, v35, v36, v37, v38);
                                }
                                catch (NumberFormatException v39) {
                                    throw new NumberFormatException();
                                }
                            }
                            v40 = ReflectionUtil61.D(var22_17);
                            v41 = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(v41, (String)GuiUtil10.a("i", (int)9664, (long)(1015320633453317371L ^ a)));
                            v40.o(var18_15, context, this.U, x + 30.0f, y + 7.0f, v41);
                        }
                        v31 = (cfr_temp_2 = this.ConfigManager.a() - 0.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                    }
                    try {
                        if (v31 > 0) {
                            v42 = IconRegistry.H.w();
                            v43 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v43, (String)GuiUtil10.a("i", (int)13942, (long)(4529893155458195265L ^ a)));
                            v44 = (Matrix3x2f)v43;
                            v45 = (double)x + (double)85.0f + (double)(10.0f - 10.0f * this.ConfigManager.a());
                            v46 = (double)y + (double)WatermarkWidget.0f;
                            v47 = Color.RED;
                            Intrinsics.checkNotNullExpressionValue(v47, (String)GuiUtil10.a("i", (int)24064, (long)(3035836829471700796L ^ a)));
                            Icon.J(v42, v44, v45, v46, 0.0f, 0.0f, RenderUtil.E.e(var20_16, v47, this.ConfigManager.a()), null, 0.0f, var10_8, (int)GuiUtil10.b("w", (int)29902, (long)(4895603732040726741L ^ a)), null);
                        }
                    }
                    catch (NumberFormatException v48) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            if (ReflectionInterop.a("A", (long)-4965354210060288387L, (long)a) != null) break block58;
                            if (var36_19 == false) break block59;
                        }
                        catch (NumberFormatException v49) {
                            throw new NumberFormatException();
                        }
                        v50 = false;
                        break block60;
                    }
                    catch (NumberFormatException v51) {
                        throw new NumberFormatException();
                    }
                }
                v50 = true;
            }
            ReflectionInterop.a("A", (boolean)v50, (long)-4955543586251128300L, (long)a);
        }
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        boolean bl2;
        block5: {
            block6: {
                long l10 = a10 ^ 0x1FFD0C25A344L;
                CallSite callSite = ReflectionInterop.a("A", (long)-5777090753899819994L, (long)a10);
                try {
                    try {
                        bl2 = this.e;
                        if (callSite != false) break block5;
                        if (bl2) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    EntityUtil02.ReflectionUtil98.s(l10, this.U);
                    return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public static void s(boolean bl2) {
        w = bl2;
    }

    public static boolean j() {
        return w;
    }

    public static boolean S() {
        boolean bl2 = GuiUtil10.j();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw GuiUtil10.a(numberFormatException);
        }
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            GuiUtil10.a = KeyCombiner.a(1249572204662211178L, 378129440670761153L, MethodHandles.lookup().lookupClass()).a(46260190574488L);
                            var25 = GuiUtil10.a ^ 1100729985357L;
                            GuiUtil10.d = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (boolean)true, (long)-4669893614971304417L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[10];
                            var21_4 = 0;
                            var20_5 = "\u00f3\u0011\u009bM\u0010\u00f3\u00a9\u0087`\u008f\u00b1l,?8\u00180\u0089\u00ea14\u0007\u0003&kR\u0099:\u0087c$EG3\u00a4\u0095\u00da\u008c{j\u00a9\u00ac\u0001\u00cd\u001e\u009fR\u0087\u0096\u0003\u00e5\n\b^4\u0091d\u009e\u00de\u00f6k\u00a2\u001c\u001f-\u0010\u008f\u00b9\u00cc\u00b9\u00c88U\\/\u00f1\u00d4jQg <\u0010\u00a1\u0081-\u00ea8*\u00a7\u008e\u00e4\u00a0\u009b\u008b\u0081\u00f3\fo\u0010#z1\u00c0\u00b1g\u00af\u00be\u00d1\u00cb;\u008a\u00f7\u0097\u00bf/ k*9\u00bd\u0015R\u00c0V\u00c6\u009e\u008e\u008f\u00cd\u00c1ET\u00f5\u00ad\u00d0&\u00ab\u000e\f\u00f0\u00a1\u000b\u0080\u00ef\u00b8\u00de\u0014\u00a8\u0010\u00a7\\\u00fa3-x\u0013\\b\u00f2\u009d2Dbg\u00f0\u0010\u00d6\u00f1\u00b4{\u00dat\u008bz\u00aa\u0096\u00ea\u0000\u0097R\u00b3\u00f8";
                            var22_6 = "\u00f3\u0011\u009bM\u0010\u00f3\u00a9\u0087`\u008f\u00b1l,?8\u00180\u0089\u00ea14\u0007\u0003&kR\u0099:\u0087c$EG3\u00a4\u0095\u00da\u008c{j\u00a9\u00ac\u0001\u00cd\u001e\u009fR\u0087\u0096\u0003\u00e5\n\b^4\u0091d\u009e\u00de\u00f6k\u00a2\u001c\u001f-\u0010\u008f\u00b9\u00cc\u00b9\u00c88U\\/\u00f1\u00d4jQg <\u0010\u00a1\u0081-\u00ea8*\u00a7\u008e\u00e4\u00a0\u009b\u008b\u0081\u00f3\fo\u0010#z1\u00c0\u00b1g\u00af\u00be\u00d1\u00cb;\u008a\u00f7\u0097\u00bf/ k*9\u00bd\u0015R\u00c0V\u00c6\u009e\u008e\u008f\u00cd\u00c1ET\u00f5\u00ad\u00d0&\u00ab\u000e\f\u00f0\u00a1\u000b\u0080\u00ef\u00b8\u00de\u0014\u00a8\u0010\u00a7\\\u00fa3-x\u0013\\b\u00f2\u009d2Dbg\u00f0\u0010\u00d6\u00f1\u00b4{\u00dat\u008bz\u00aa\u0096\u00ea\u0000\u0097R\u00b3\u00f8".length();
                            var19_7 = 16;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = GuiUtil10.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u00ffc\u00f8\u00de\u00d0\u00b6:\u00d5*\u00ab\u0006\u00fb\u0006P\u00ac\u0002%p\u0002\u00bd2\u00e2\u00a8\u008e\u0010\u00d0\u0019\u00021UG\u00e2|\u00a1\u009e*\u00b1\u009b,\u00f6v";
                                var22_6 = "\u00ffc\u00f8\u00de\u00d0\u00b6:\u00d5*\u00ab\u0006\u00fb\u0006P\u00ac\u0002%p\u0002\u00bd2\u00e2\u00a8\u008e\u0010\u00d0\u0019\u00021UG\u00e2|\u00a1\u009e*\u00b1\u009b,\u00f6v".length();
                                var19_7 = 24;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = GuiUtil10.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                        switch (EnumHolder136) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl52:
                            // 1 sources

                            ** continue;
                        }
                    }
                    GuiUtil10.b = var23_3;
                    GuiUtil10.c = new String[10];
                    GuiUtil10.h = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[WatermarkWidget];
                    var8_13 = 0;
                    var9_14 = "\u00f1cae,\u00fe\u007fJ\u00e4B\u00d2\u0011\u0080\u009d'\u00ba";
                    var10_15 = "\u00f1cae,\u00fe\u007fJ\u00e4B\u00d2\u0011\u0080\u009d'\u00ba".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl74:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            GuiUtil10.f = var11_12;
            GuiUtil10.g = new Integer[WatermarkWidget];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl100:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = -5147804119067748574L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil10.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x13FF;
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
                throw new RuntimeException("su/catlean/GuiUtil10", exception);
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
            GuiUtil10.c[n11] = GuiUtil10.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil10.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x76DB;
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
                throw new RuntimeException("su/catlean/GuiUtil10", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil10.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil10.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil10.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

