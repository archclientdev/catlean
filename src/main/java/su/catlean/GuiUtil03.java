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
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.ReflectionUtil59;
import su.catlean.ReflectionUtil61;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiUtil03
extends GuiComponent {
    @NotNull
    private final SettingBase t;
    @NotNull
    private final ClickGuiState R;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final long l;

    public GuiUtil03(@NotNull SettingBase setting, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x57BDFCA54A4EL;
        long l12 = l10 ^ 0x1236FC372025L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil03.a("d", (int)27118, (long)(0x353567ED6722A702L ^ a10))));
        super(l11, setting);
        this.t = setting;
        this.R = new ClickGuiState(Easing.OUT_QUINT, l, (short)n10, (short)n11, n12);
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.t;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block82: {
            block80: {
                block81: {
                    block78: {
                        block77: {
                            block79: {
                                block76: {
                                    block74: {
                                        block73: {
                                            block75: {
                                                block72: {
                                                    block71: {
                                                        block70: {
                                                            block68: {
                                                                block67: {
                                                                    block69: {
                                                                        block66: {
                                                                            block64: {
                                                                                block63: {
                                                                                    block65: {
                                                                                        block62: {
                                                                                            EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                                                                            Proxy = EnumHolder135 ^ 7012679101613L;
                                                                                            var10_8 = (int)(Proxy >>> 48);
                                                                                            var11_9 = (int)(Proxy << 16 >>> 48);
                                                                                            var12_10 = (int)(Proxy << 32 >>> 32);
                                                                                            var13_11 = EnumHolder135 ^ 101429269061261L;
                                                                                            ShaderManager = EnumHolder135 ^ 79107673658893L;
                                                                                            var15_12 = (int)(ShaderManager >>> 32);
                                                                                            var16_13 = (int)(ShaderManager << 32 >>> 48);
                                                                                            var17_14 = (int)(ShaderManager << 48 >>> 48);
                                                                                            var18_15 = EnumHolder135 ^ 97604105475519L;
                                                                                            Internal36 = EnumHolder135 ^ 106158264724385L;
                                                                                            var20_16 = (int)(Internal36 >>> 48);
                                                                                            var21_17 = (int)(Internal36 << 16 >>> 48);
                                                                                            var22_18 = (int)(Internal36 << 32 >>> 32);
                                                                                            var23_19 = EnumHolder135 ^ 10620635264071L;
                                                                                            ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                                                                            Intrinsics.checkNotNullParameter(context, (String)GuiUtil03.a("d", (int)30438, (long)(8897809537736994288L ^ var8_7)));
                                                                                            this.H(14.0f);
                                                                                            var26_20 = "";
                                                                                            var27_21 = 0.0f;
                                                                                            var28_22 = ((ReflectionUtil59)this.t().B()).O();
                                                                                            var25_24 = ReflectionUtil156;
                                                                                            var29_25 = 0;
                                                                                            var30_27 = var28_22.length();
                                                                                            while (var29_25 < var30_27) {
                                                                                                block60: {
                                                                                                    block61: {
                                                                                                        block59: {
                                                                                                            block58: {
                                                                                                                block57: {
                                                                                                                    block55: {
                                                                                                                        block56: {
                                                                                                                            var31_29 = var28_22.charAt(var29_25);
                                                                                                                            try {
                                                                                                                                cfr_temp_0 = var27_21 - 0.0f;
                                                                                                                                EnumHolder136 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                if (var25_24 != null) break block55;
                                                                                                                                if (EnumHolder136 != false) break block56;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            EnumHolder136 = (float)true;
                                                                                                                            break block55;
                                                                                                                        }
                                                                                                                        EnumHolder136 = (float)false;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (a >= '\u0000') {
                                                                                                                                    if (EnumHolder136 == false) break block57;
                                                                                                                                    EnumHolder136 = var31_29;
                                                                                                                                }
                                                                                                                                if (var25_24 != null) break block58;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            if (EnumHolder136 != GuiUtil03.b("d", (int)7054, (long)(3124244326508184821L ^ var8_7))) break block57;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        if (var25_24 == null) break block59;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                var26_20 = (String)var26_20 + var31_29;
                                                                                                                var27_21 += ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10).e(var23_19, String.valueOf(var31_29));
                                                                                                                try {
                                                                                                                    v10 = var25_24;
                                                                                                                    if (a < '\u0000') break block60;
                                                                                                                    if (v10 != null) break block61;
                                                                                                                    cfr_tempFixall = var27_21 - (this.L() - 16.0f);
                                                                                                                    EnumHolder136 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                                                                                                }
                                                                                                                catch (NumberFormatException v11) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            if (EnumHolder136 >= 0) {
                                                                                                                var26_20 = (String)var26_20 + "\n";
                                                                                                                var27_21 = 0.0f;
                                                                                                                this.H(this.l() + (float)GuiUtil03.b("d", (int)24893, (long)(24317083129757248L ^ var8_7)));
                                                                                                            }
                                                                                                        }
                                                                                                        ++var29_25;
                                                                                                    }
                                                                                                    v10 = var25_24;
                                                                                                }
                                                                                                if (v10 == null) continue;
                                                                                            }
                                                                                            var28_23 = this.i();
                                                                                            var29_26 = this.i() + this.L() - 7.0f;
                                                                                            var30_28 = mouseX;
                                                                                            try {
                                                                                                try {
                                                                                                    v12 = var28_23 == var30_28 ? 0 : (var28_23 < var30_28 ? -1 : 1);
                                                                                                    v13 = var25_24;
                                                                                                    if (a >= '\u0000') {
                                                                                                        if (v13 != null) break block62;
                                                                                                        if (v12 > 0) break block63;
                                                                                                    }
                                                                                                    ** GOTO lbl123
                                                                                                }
                                                                                                catch (NumberFormatException v14) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v12 = var30_28 == var29_26 ? 0 : (var30_28 < var29_26 ? -1 : 1);
                                                                                            }
                                                                                            catch (NumberFormatException v15) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v13 = var25_24;
lbl123:
                                                                                                // WatermarkWidget sources

                                                                                                if (v13 != null) break block64;
                                                                                                if (v12 > 0) break block65;
                                                                                            }
                                                                                            catch (NumberFormatException v16) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v12 = (float)true;
                                                                                            break block64;
                                                                                        }
                                                                                        catch (NumberFormatException v17) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    v12 = (float)false;
                                                                                    break block64;
                                                                                }
                                                                                v12 = (float)false;
                                                                            }
                                                                            if (v12 == false) break block70;
                                                                            var28_23 = this.R();
                                                                            var29_26 = this.R() + this.l() - WatermarkWidget.0f;
                                                                            var30_28 = mouseY;
                                                                            try {
                                                                                try {
                                                                                    v18 = var28_23 == var30_28 ? 0 : (var28_23 < var30_28 ? -1 : 1);
                                                                                    v19 = var25_24;
                                                                                    if (a > 0L) {
                                                                                        if (v19 != null) break block66;
                                                                                        if (v18 > 0) break block67;
                                                                                    }
                                                                                    ** GOTO lbl169
                                                                                }
                                                                                catch (NumberFormatException v20) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v18 = var30_28 == var29_26 ? 0 : (var30_28 < var29_26 ? -1 : 1);
                                                                            }
                                                                            catch (NumberFormatException v21) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v19 = var25_24;
lbl169:
                                                                                // WatermarkWidget sources

                                                                                if (v19 != null) break block68;
                                                                                if (v18 > 0) break block69;
                                                                            }
                                                                            catch (NumberFormatException v22) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v18 = (float)true;
                                                                            break block68;
                                                                        }
                                                                        catch (NumberFormatException v23) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v18 = (float)false;
                                                                    break block68;
                                                                }
                                                                v18 = (float)false;
                                                            }
                                                            try {
                                                                if (v18 == false) break block70;
                                                                v24 = 1.0f;
                                                                break block71;
                                                            }
                                                            catch (NumberFormatException v25) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v24 = 0.0f;
                                                    }
                                                    this.R.j(v24, var13_11);
                                                    var28_23 = this.i();
                                                    var29_26 = this.i() + this.L() - 7.0f;
                                                    var30_28 = mouseX;
                                                    try {
                                                        try {
                                                            v26 = var28_23 == var30_28 ? 0 : (var28_23 < var30_28 ? -1 : 1);
                                                            v27 = var25_24;
                                                            if (a >= 0L) {
                                                                if (v27 != null) break block72;
                                                                if (v26 > 0) break block73;
                                                            }
                                                            ** GOTO lbl226
                                                        }
                                                        catch (NumberFormatException v28) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v26 = var30_28 == var29_26 ? 0 : (var30_28 < var29_26 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v29) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v27 = var25_24;
lbl226:
                                                        // WatermarkWidget sources

                                                        if (v27 != null) break block74;
                                                        if (v26 > 0) break block75;
                                                    }
                                                    catch (NumberFormatException v30) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v26 = (float)true;
                                                    break block74;
                                                }
                                                catch (NumberFormatException v31) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v26 = (float)false;
                                            break block74;
                                        }
                                        v26 = (float)false;
                                    }
                                    if (v26 == false) break block81;
                                    var28_23 = this.R();
                                    var29_26 = this.R() + this.l() - WatermarkWidget.0f;
                                    var30_28 = mouseY;
                                    try {
                                        try {
                                            v32 = var28_23 == var30_28 ? 0 : (var28_23 < var30_28 ? -1 : 1);
                                            v33 = var25_24;
                                            if (a >= '\u0000') {
                                                if (v33 != null) break block76;
                                                if (v32 > 0) break block77;
                                            }
                                            ** GOTO lbl272
                                        }
                                        catch (NumberFormatException v34) {
                                            throw new NumberFormatException();
                                        }
                                        v32 = var30_28 == var29_26 ? 0 : (var30_28 < var29_26 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v35) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v33 = var25_24;
lbl272:
                                        // WatermarkWidget sources

                                        if (v33 != null) break block78;
                                        if (v32 > 0) break block79;
                                    }
                                    catch (NumberFormatException v36) {
                                        throw new NumberFormatException();
                                    }
                                    v32 = (char)true;
                                    break block78;
                                }
                                catch (NumberFormatException v37) {
                                    throw new NumberFormatException();
                                }
                            }
                            v32 = (char)false;
                            break block78;
                        }
                        v32 = (char)false;
                    }
                    try {
                        try {
                            if (a <= 0L) break block80;
                            if (v32 == false) break block81;
                            v32 = (char)GLFW.glfwGetPlatform();
                            v38 /* !! */  = (char)GuiUtil03.b("d", (int)16179, (long)(3270656387192741962L ^ var8_7));
                            if (a < 0L) break block82;
                            if (v32 == v38 /* !! */ ) break block81;
                        }
                        catch (NumberFormatException v39) {
                            throw new NumberFormatException();
                        }
                        GLFW.glfwSetCursor((long)Mc.H((short)var20_16, (short)var21_17, var22_18).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil03.b("d", (int)23908, (long)(50979822398145054L ^ var8_7))));
                        ClickGuiScreen.D.k(false);
                    }
                    catch (NumberFormatException v40) {
                        throw new NumberFormatException();
                    }
                }
                v41 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v41, (String)GuiUtil03.a("d", (int)22657, (long)(2358613888523551637L ^ var8_7)));
                ReflectionUtil02.M(v41, this.i(), this.R() - 1.0f, this.L() - 7.0f, this.l() - 1.0f, 3.0f, var15_12, WatermarkWidget.5f, this.R.a() / WatermarkWidget.0f, (char)var16_13, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var17_14, 0.0f, (int)GuiUtil03.b("d", (int)6154, (long)(5196230920742881138L ^ var8_7)), null);
                v32 = (char)var10_8;
            }
            v38 /* !! */  = (char)var11_9;
        }
        ReflectionUtil61.K(v32, v38 /* !! */ , var12_10).o(var18_15, context, (String)var26_20, this.i() + 3.0f, this.R(), ColorPalette.I.N());
    }

    @Override
    public void d(double mouseX, double mouseY, long a10, int button) {
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
    }

    @Override
    public void Z(long a10, int key) {
    }

    @Override
    public void G(long a10, char c10) {
    }

    @Override
    public boolean i(int a10, int a11, int a12, double mouseX, double mouseY, double verticalAmount) {
        return false;
    }

    @Override
    public void e() {
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        GuiUtil03.a = KeyCombiner.a(-7177483669274656398L, 1598934677752783360L, MethodHandles.lookup().lookupClass()).a(54043906474830L);
                        GuiUtil03.h = new HashMap<K, V>(13);
                        var16 = GuiUtil03.a ^ 92760080729342L;
                        var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var16 >>> 56);
                        for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                        }
                        var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var25_3 = new String[3];
                        var23_4 = 0;
                        var22_5 = "_.\b\u00ad\u00fef\u0093\u0004\u0006\u0089KoSZB\u00e8\u001061N\u00be|\u009e\u00d25\u00cf\u00dfCR\u00baZ;\u00d1 }j5\u0014\u0000\u00d4\u00e0\u0013G\u00c6\u00b9\u00e7[#\t\u0014V'\u00bd\\\u00a5,Eh\u00cb\u0005\u00af\u00c8\u00d2\u00f0E\u001c";
                        var24_6 = "_.\b\u00ad\u00fef\u0093\u0004\u0006\u0089KoSZB\u00e8\u001061N\u00be|\u009e\u00d25\u00cf\u00dfCR\u00baZ;\u00d1 }j5\u0014\u0000\u00d4\u00e0\u0013G\u00c6\u00b9\u00e7[#\t\u0014V'\u00bd\\\u00a5,Eh\u00cb\u0005\u00af\u00c8\u00d2\u00f0E\u001c".length();
                        var21_7 = 16;
                        var20_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            continue;
                            break;
                        }
lbl22:
                        // 1 sources

                        while (true) {
                            var25_3[var23_4++] = GuiUtil03.b(var26_9).intern();
                            if ((var20_8 += var21_7) < var24_6) {
                                var21_7 = var22_5.charAt(var20_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                        Internal36 = ++var20_8;
                        var26_9 = var18Fixall.doFinal(var22_5.substring(Internal36, Internal36 + var21_7).getBytes("ISO-8859-1"));
                        ** while (true)
                    }
                    GuiUtil03.c = var25_3;
                    GuiUtil03.g = new String[3];
                    GuiUtil03.k = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                    EnumHolder136 = new byte[8];
                    EnumHolder137 = EnumHolder136;
                    EnumHolder136[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        EnumHolder137 = EnumHolder137;
                        EnumHolder137[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[5];
                    var8_13 = 0;
                    var9_14 = "s\u00ffIFE\u00acRP\u00d9k\u001e#\u00cc<\u0004\u0017\u001c\u00e7F`a\u000f\u0010.";
                    var10_15 = "s\u00ffIFE\u00acRP\u00d9k\u001e#\u00cc<\u0004\u0017\u001c\u00e7F`a\u000f\u0010.".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var11_12;
                        RenderUtil08 = var8_13++;
                        ItemUtil10 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v10 = -1;
                        break block15;
                        break;
                    }
lbl58:
                    // 1 sources

                    while (true) {
                        ReflectionUtil157[RenderUtil08] = v11;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u00e1k\u008cE\u00df\u00ff+?\u0000\u00b2+\u00e2\u00bc\u001b#t";
                        var10_15 = "\u00e1k\u008cE\u00df\u00ff+?\u0000\u00b2+\u00e2\u00bc\u001b#t".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            ReflectionUtil157 = var11_12;
                            RenderUtil08 = var8_13++;
                            ItemUtil10 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v10 = 0;
                            break block15;
                            break;
                        }
                        break;
                    }
lbl71:
                    // 1 sources

                    while (true) {
                        ReflectionUtil157[RenderUtil08] = v11;
                        if (var7_16 < var10_15) ** continue;
                        break block16;
                        break;
                    }
                }
                var13_18 = ItemUtil10;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v11 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                switch (v10) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl84:
                    // 1 sources

                    ** continue;
                }
            }
            GuiUtil03.i = var11_12;
            GuiUtil03.j = new Integer[5];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v12 = SecretKeyFactory.getInstance("DES");
            v13 = new byte[8];
            v14 = v13;
            v13[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v14 = v14;
                v14[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block17;
lbl98:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
        var2_22 = -7810854899047513059L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil03.l = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x426E;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil03", exception);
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
            GuiUtil03.g[n11] = GuiUtil03.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil03.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x601;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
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
                throw new RuntimeException("su/catlean/GuiUtil03", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil03.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil03.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil03.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil03.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

