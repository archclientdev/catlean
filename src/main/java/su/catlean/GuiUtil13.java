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
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil02;
import su.catlean.WayPoint;
import su.catlean.ClickGuiState;
import su.catlean.GuiUtil14;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.WaypointPanel;
import su.catlean.ColorPalette;

public final class GuiUtil13
extends GuiUtil14 {
    @NotNull
    private WayPoint B;
    @NotNull
    private final ClickGuiState l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long f;

    public GuiUtil13(long a10, @NotNull WayPoint point) {
        long l10 = (a10 = a ^ a10) ^ 0x18FFEED687B6L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(point, (String)((Object)GuiUtil13.a("l", (int)31030, (long)(0x49264BC4C4541A47L ^ a10))));
        this.B = point;
        this.l = new ClickGuiState(Easing.OUT_QUINT, f, (short)n10, (short)n11, n12);
    }

    @NotNull
    public final WayPoint o() {
        return this.B;
    }

    public final void Q(@NotNull WayPoint _k2, int a10, byte a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        Intrinsics.checkNotNullParameter(_k2, (String)((Object)GuiUtil13.a("l", (int)12183, (long)(0x6C59DB0BE0DF59EL ^ l10))));
        this.B = _k2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block40: {
            block35: {
                block38: {
                    block37: {
                        block39: {
                            block36: {
                                block33: {
                                    block32: {
                                        block34: {
                                            block31: {
                                                EnumHolder135 = a;
                                                var8_7 = EnumHolder135 ^ 21249269972277L;
                                                var10_8 = EnumHolder135 ^ 104055604369292L;
                                                Proxy = EnumHolder135 ^ 9475175282101L;
                                                var12_9 = (int)(Proxy >>> 32);
                                                var13_10 = (int)(Proxy << 32 >>> 48);
                                                var14_11 = (int)(Proxy << 48 >>> 48);
                                                var15_12 = EnumHolder135 ^ 26017145320967L;
                                                var17_13 = EnumHolder135 ^ 125113463810389L;
                                                var19_14 = EnumHolder135 ^ 77965725810454L;
                                                ShaderManager = ReflectionInterop.a("A", (long)-4954277123998866294L, (long)a);
                                                Intrinsics.checkNotNullParameter(context, (String)GuiUtil13.a("l", (int)11387, (long)(4064194308131282653L ^ a)));
                                                var24_15 = ShaderManager;
                                                try {
                                                    try {
                                                        Internal36 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                        if (var24_15 != null) break block31;
                                                        if (Internal36 > 0) break block32;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                    cfr_temp_0 = mouseX - (x + 70.0f);
                                                    Internal36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var24_15 != null) break block33;
                                                    if (Internal36 > 0) break block34;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = (float)true;
                                                break block33;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        Internal36 = (float)false;
                                        break block33;
                                    }
                                    Internal36 = (float)false;
                                }
                                try {
                                    try {
                                        try {
                                            if (a > 0L) {
                                                if (Internal36 == false) break block35;
                                                Internal36 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                            }
                                            RenderUtil08 = var24_15;
                                            if (a >= 0L) {
                                                if (RenderUtil08 != null) break block36;
                                            }
                                            ** GOTO lbl87
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                        if (Internal36 > 0) break block37;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    cfr_tempFixall = mouseY - (y + 25.0f);
                                    Internal36 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    RenderUtil08 = var24_15;
lbl87:
                                    // WatermarkWidget sources

                                    if (RenderUtil08 != null) break block38;
                                    if (Internal36 > 0) break block39;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                Internal36 = (float)true;
                                break block38;
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                        }
                        Internal36 = (float)false;
                        break block38;
                    }
                    Internal36 = (float)false;
                }
                try {
                    if (a < 0L) break block40;
                    if (Internal36 == false) break block35;
                    Internal36 = (float)true;
                    break block40;
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
            }
            Internal36 = (float)false;
        }
        var25_16 = Internal36;
        try {
            v15 = this.l;
            v16 = var25_16 != false ? 1.0f : 0.0f;
        }
        catch (NumberFormatException v17) {
            throw new NumberFormatException();
        }
        try {
            v15.j(v16, var8_7);
            if (a > 0L && var25_16 != false) {
                WaypointPanel.a.U(this);
            }
        }
        catch (NumberFormatException v18) {
            throw new NumberFormatException();
        }
        try {
            v19 = RenderUtil.E;
            v20 = ColorPalette.I.a();
            v21 = ColorPalette.I.U();
            v22 = this.B.C() != false ? 1.0f : 0.0f;
        }
        catch (NumberFormatException v23) {
            throw new NumberFormatException();
        }
        var21_17 = v22;
        var22_18 = v21;
        var23_19 = v20;
        var26_20 = v19.c(var10_8, var23_19, var22_18, var21_17);
        try {
            v24 = RenderUtil.E;
            v25 = ColorPalette.I.p();
            v26 = ColorPalette.I.V();
            v27 = this.B.C() != false ? 1.0f : 0.0f;
        }
        catch (NumberFormatException v28) {
            throw new NumberFormatException();
        }
        var21_17 = v27;
        var22_18 = v26;
        var23_19 = v25;
        var27_21 = v24.c(var10_8, var23_19, var22_18, var21_17);
        v29 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v29, (String)GuiUtil13.a("l", (int)11615, (long)(5328949285607366648L ^ a)));
        ReflectionUtil02.M(v29, x + 4.0f, y, 70.0f, 25.0f, WatermarkWidget.0f, var12_9, WatermarkWidget.5f + this.ReflectionUtil90.a(), 1.0f, (char)var13_10, 1.0f, var26_20, var27_21, 0.0f, 0.0f, (short)var14_11, 0.0f, (int)GuiUtil13.e, null);
        v30 = ReflectionUtil61.D(var19_14);
        v31 = this.B.s();
        v32 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v32, (String)GuiUtil13.a("l", (int)12239, (long)(5037176945744993645L ^ a)));
        v30.o(var15_12, context, v31, x + 6.0f, y, v32);
        v33 = ReflectionUtil61.D(var19_14);
        v34 = this.B.w();
        v35 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v35, (String)GuiUtil13.a("l", (int)12514, (long)(8759771606340649538L ^ a)));
        v33.o(var15_12, context, v34, x + 6.0f, y + 11.0f, RenderUtil.E.e(var17_13, v35, 0.7f));
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        return false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        GuiUtil13.a = KeyCombiner.a(6101475563671513782L, 5837118043521593354L, MethodHandles.lookup().lookupClass()).a(165383900426181L);
                        GuiUtil13.d = new HashMap<K, V>(13);
                        var10 = GuiUtil13.a ^ 89278385516343L;
                        var12Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var10 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var13_2] = (byte)(var10 << var13_2 * 8 >>> 56);
                        }
                        var12Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var19_3 = new String[6];
                        var17_4 = 0;
                        var16_5 = "\u00d5O\ff\u00068\u0016\u0098]\u0005\u00a6\u00ceD\u00e2\u0019P\u00102c\u00e7.\u00db\u0000\u0096z\u0016#6T\u001e\u00df\u00f6\u00a1\u00106\u00d0\u001ba\u009c\u00fc\u0010\u00dc1\"\u00fdi\u00b3\u00d1[\u00ae\u0010]\u00c6^\nq\u00cfDj\u00ae\u00fdW\u00ea\u00a2\u00cd\u00fdF";
                        var18_6 = "\u00d5O\ff\u00068\u0016\u0098]\u0005\u00a6\u00ceD\u00e2\u0019P\u00102c\u00e7.\u00db\u0000\u0096z\u0016#6T\u001e\u00df\u00f6\u00a1\u00106\u00d0\u001ba\u009c\u00fc\u0010\u00dc1\"\u00fdi\u00b3\u00d1[\u00ae\u0010]\u00c6^\nq\u00cfDj\u00ae\u00fdW\u00ea\u00a2\u00cd\u00fdF".length();
                        var15_7 = 16;
                        var14_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_8;
                            ReflectionUtil156 = var16_5.substring(Internal36, Internal36 + var15_7);
                            EnumHolder136 = -1;
                            break block14;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = GuiUtil13.a(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "\u00b2\u0002P\u0085\u009a\u0080\u0015\u00ae\u00da\u00b4\u0091\u001co\u00e8\u000e\u0007o-\\\u00ab\u0001\u00ed)w\r&>\u00d1&\u0004\u00f1\u00f4\u0010;\u00ce\u000bkZ\u00b8\u00d0\u0018?s\u00b4\u0081]\u00ce\u0090\u00b2";
                            var18_6 = "\u00b2\u0002P\u0085\u009a\u0080\u0015\u00ae\u00da\u00b4\u0091\u001co\u00e8\u000e\u0007o-\\\u00ab\u0001\u00ed)w\r&>\u00d1&\u0004\u00f1\u00f4\u0010;\u00ce\u000bkZ\u00b8\u00d0\u0018?s\u00b4\u0081]\u00ce\u0090\u00b2".length();
                            var15_7 = 32;
                            var14_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_8;
                                ReflectionUtil156 = var16_5.substring(EnumHolder137, EnumHolder137 + var15_7);
                                EnumHolder136 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = GuiUtil13.a(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var20_9 = var12Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                GuiUtil13.b = var19_3;
                GuiUtil13.c = new String[6];
                var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var10 >>> 56);
                for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var6_11] = (byte)(var10 << var6_11 * 8 >>> 56);
                }
                break block16;
lbl65:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
            var7_12 = -1494482628501842284L;
            var9_13 = var5_10.doFinal(new byte[]{(byte)(var7_12 >>> 56), (byte)(var7_12 >>> 48), (byte)(var7_12 >>> 40), (byte)(var7_12 >>> 32), (byte)(var7_12 >>> 24), (byte)(var7_12 >>> 16), (byte)(var7_12 >>> 8), (byte)var7_12});
            ** while (true)
            GuiUtil13.e = ((long)var9_13[0] & 255L) << 56 | ((long)var9_13[1] & 255L) << 48 | ((long)var9_13[WatermarkWidget] & 255L) << 40 | ((long)var9_13[3] & 255L) << 32 | ((long)var9_13[4] & 255L) << 24 | ((long)var9_13[5] & 255L) << 16 | ((long)var9_13[6] & 255L) << 8 | (long)var9_13[7] & 255L;
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var10 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v12 = v12;
                v12[var1_15] = (byte)(var10 << var1_15 * 8 >>> 56);
            }
            break block17;
lbl86:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var2_16 = -8484692888840121595L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        GuiUtil13.f = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[WatermarkWidget] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4863;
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
                throw new RuntimeException("su/catlean/GuiUtil13", exception);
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
            GuiUtil13.c[n11] = GuiUtil13.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil13.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil13.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

