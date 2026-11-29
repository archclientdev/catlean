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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.ItemsValue;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;
import su.catlean.LambdaFn34;

public final class LambdaFn03
extends GuiComponent {
    @NotNull
    private final SettingBase A;
    @NotNull
    private final ClickGuiState W;
    private boolean Y;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final long l;

    public LambdaFn03(@NotNull SettingBase setting, char a10, int a11, char a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x24532B43E4E0L;
        long l13 = l11 ^ 0x61D82BD18E8BL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn03.a("s", (int)24833, (long)(0x41E654C844C616F4L ^ l10))));
        super(l12, setting);
        this.A = setting;
        this.W = new ClickGuiState(Easing.OUT_QUINT, l, (short)n10, (short)n11, n12);
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.A;
    }

    @Override
    public void v(@NotNull DrawContext context, long a10, char a11, int mouseX, int mouseY, float factor) {
        Object object;
        long l10;
        long l11;
        long l12;
        int n10;
        int n11;
        int n12;
        block8: {
            int n13;
            block6: {
                block7: {
                    float f10;
                    ClickGuiState aa2;
                    long l13;
                    long l14 = l13 = a10 << 16 | (long)a11 << 48 >>> 48;
                    long l15 = l14 ^ 0x5C3FD78D5E8DL;
                    long l16 = l14 ^ 0x660C43F2CADL;
                    n12 = (int)(l16 >>> 48);
                    n11 = (int)(l16 << 16 >>> 48);
                    n10 = (int)(l16 << 32 >>> 32);
                    long l17 = l14 ^ 0x47F2B0C9960DL;
                    int n14 = (int)(l17 >>> 32);
                    int n15 = (int)(l17 << 32 >>> 48);
                    int n16 = (int)(l17 << 48 >>> 48);
                    l12 = l14 ^ 0x58C53A0915BFL;
                    l11 = l14 ^ 0x3EA6932C4AEDL;
                    l10 = l14 ^ 0x9A8CF313447L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)l13);
                    Intrinsics.checkNotNullParameter(context, (String)((Object)LambdaFn03.a("s", (int)30729, (long)(0x3687C370767074A8L ^ l13))));
                    CallSite callSite2 = callSite;
                    try {
                        this.H(14.0f);
                        aa2 = this.W;
                        f10 = this.Y ? 1.0f : 0.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            aa2.j(f10, l15);
                            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)LambdaFn03.a("s", (int)23198, (long)(0x30ADDFC42A9AD63CL ^ l13))));
                            ReflectionUtil02.M(matrix3x2fStack, this.i(), this.R() - 1.0f, this.L() - 7.0f, this.W.a() * (this.l() - 14.0f) + 14.0f - 1.0f, 3.0f, n14, WatermarkWidget.5f, 0.0f, (char)n15, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)n16, 0.0f, (int)LambdaFn03.b("c", (int)6978, (long)(0x4755B7675BEC20BAL ^ l13)), null);
                            ReflectionUtil61.K((char)n12, (char)n11, n10).o(l12, context, this.t().m(), this.i() + WatermarkWidget.0f, this.R() - 0.5f, RenderUtil.E.e(l11, ColorPalette.I.O(), 1.0f - this.W.a()));
                            n13 = ((ItemsValue)this.t().B()).m().isEmpty();
                            if (callSite2 != null) break block6;
                            if (n13 == 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        object = LambdaFn03.a("s", (int)10580, (long)(0x19905E6E7B12A5F7L ^ l13));
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n13 = ((ItemsValue)this.t().B()).m().size();
            }
            object = String.valueOf(n13);
        }
        String string = object;
        float f11 = ReflectionUtil61.K((char)n12, (char)n11, n10).e(l10, string);
        ReflectionUtil61.K((char)n12, (char)n11, n10).o(l12, context, string, this.i() + this.L() - f11 - 11.0f, this.R() - 1.0f, RenderUtil.E.e(l11, ColorPalette.I.O(), 1.0f - this.W.a()));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block28: {
            block26: {
                block25: {
                    block27: {
                        block24: {
                            block22: {
                                block21: {
                                    block23: {
                                        block20: {
                                            EnumHolder135 = a ^ 135029557686381L;
                                            var8_5 = (int)(EnumHolder135 >>> 48);
                                            var9_6 = EnumHolder135 << 16 >>> 16;
                                            var12_7 = this.i();
                                            var11_8 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                            try {
                                                try {
                                                    cfr_temp_0 = mouseX - (double)(this.i() + this.L() - 7.0f);
                                                    Proxy = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    if (var11_8 != null) break block20;
                                                    if (Proxy > 0) break block21;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_tempFixall = (double)var12_7 - mouseX;
                                                Proxy = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var11_8 != null) break block22;
                                                if (Proxy > 0) break block23;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            Proxy = (double)true;
                                            break block22;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Proxy = (double)false;
                                    break block22;
                                }
                                Proxy = (double)false;
                            }
                            if (Proxy == false) break block28;
                            var12_7 = this.R();
                            try {
                                try {
                                    cfr_temp_2 = mouseY - (double)(this.R() + (float)LambdaFn03.b("c", (int)8262, (long)(8021884428181622424L ^ a)));
                                    EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                    ReflectionUtil157 = var11_8;
                                    if (a > 0L) {
                                        if (ReflectionUtil157 != null) break block24;
                                        if (EnumHolder137 > 0) break block25;
                                    }
                                    ** GOTO lbl75
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_3 = (double)var12_7 - mouseY;
                                EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var11_8;
lbl75:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 != null) break block26;
                                if (EnumHolder137 > 0) break block27;
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                            EnumHolder137 = (double)true;
                            break block26;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = (double)false;
                    break block26;
                }
                EnumHolder137 = (double)false;
            }
            try {
                if (EnumHolder137 != false) {
                    ClickGuiScreen.D.I(new LambdaFn34(((ItemsValue)this.t().B()).m(), (char)var8_5, (Function1<Item, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, j(su.catlean.LambdaFn03 net.minecraft.item.Item ), (Lnet/minecraft/item/Item;)Lkotlin/Unit;)((LambdaFn03)this), var9_6));
                }
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
        }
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

    private static final Unit j(LambdaFn03 a62, Item item) {
        long l10 = a ^ 0x21DE2B41AEF5L;
        long cfr_ignored_0 = 0x66A7C0CBA2D824A3L ^ l10;
        Intrinsics.checkNotNullParameter(item, "it");
        LambdaFn03 a63 = a62;
        boolean bl2 = false;
        return Unit.INSTANCE;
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
                            LambdaFn03.a = KeyCombiner.a(-6185136786841047674L, 7667914793369160860L, MethodHandles.lookup().lookupClass()).a(175953497456553L);
                            LambdaFn03.h = new HashMap<K, V>(13);
                            var16 = LambdaFn03.a ^ 113417983811654L;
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
                            var25_3 = new String[5];
                            var23_4 = 0;
                            var22_5 = "\u00a7}\u009dVU\u00b26 z\u0088\u00fe\u00b6w\u00c6G\u00ef\u0010\u00e6$\u00152+\u00f9u;88X{\u00cd\u00f6\u00ce%\u0010D\u00dcp\u0088\u009b\u00a1\u0093\u00a7\u0099A\u0091#X\t`\u007f";
                            var24_6 = "\u00a7}\u009dVU\u00b26 z\u0088\u00fe\u00b6w\u00c6G\u00ef\u0010\u00e6$\u00152+\u00f9u;88X{\u00cd\u00f6\u00ce%\u0010D\u00dcp\u0088\u009b\u00a1\u0093\u00a7\u0099A\u0091#X\t`\u007f".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = LambdaFn03.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00a93\u001d\u00ba\u00bc\u00e5\u009e+l\u001f\u00a1\u00e4L\u00856\b}\u00865'\u00d7>\u00c9lS\u0006QXu\u0014\u00e4\u00fa\u0010\u001c\u0087\u001e\u00f2\u00d3\u00c8\u009c\u001f\u0003Oi@+G\u00b5\u00d4";
                                var24_6 = "\u00a93\u001d\u00ba\u00bc\u00e5\u009e+l\u001f\u00a1\u00e4L\u00856\b}\u00865'\u00d7>\u00c9lS\u0006QXu\u0014\u00e4\u00fa\u0010\u001c\u0087\u001e\u00f2\u00d3\u00c8\u009c\u001f\u0003Oi@+G\u00b5\u00d4".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = LambdaFn03.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    LambdaFn03.c = var25_3;
                    LambdaFn03.g = new String[5];
                    LambdaFn03.k = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[WatermarkWidget];
                    var8_13 = 0;
                    var9_14 = "\b\u00cd\u00e1\u00e0\u00a9q\u00eb&\u0004\"\u0003\u0097k\u0004]3";
                    var10_15 = "\b\u00cd\u00e1\u00e0\u00a9q\u00eb&\u0004\"\u0003\u0097k\u0004]3".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl73:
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
            LambdaFn03.i = var11_12;
            LambdaFn03.j = new Integer[WatermarkWidget];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl99:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = -7055370956069452869L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LambdaFn03.l = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x55D9;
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
                throw new RuntimeException("su/catlean/LambdaFn03", exception);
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
            LambdaFn03.g[n11] = LambdaFn03.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn03.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6281;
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
                throw new RuntimeException("su/catlean/LambdaFn03", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn03.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn03.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn03.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn03.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

