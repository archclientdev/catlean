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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil21;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil31;
import su.catlean.ColorPalette;

public final class ArmorWidget
extends WidgetBase {
    @NotNull
    public static final ArmorWidget U;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;

    private ArmorWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x753CC35CA337L;
        long cfr_ignored_0 = 0x1F47A57065C8DFCCL ^ l10;
        super("armor-widget", l11);
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        block11: {
            long l10 = a10;
            long l11 = l10 ^ 0x24B6F26D9E75L;
            long l12 = l10 ^ 0x2AC78C4EBF19L;
            long l13 = l10 ^ 0x4370F502E5BCL;
            long l14 = l10 ^ 0x3FC8097B7423L;
            long l15 = l10 ^ 0x37B571C09E4L;
            long l16 = l10 ^ 0x201C360C30ECL;
            long l17 = l10 ^ 0x8EF81EC011AL;
            long l18 = l10 ^ 0x746509A6BA66L;
            long l19 = l10 ^ 0x1A2B1AC28F5AL;
            CallSite callSite = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a10);
            Intrinsics.checkNotNullParameter(context, (String)((Object)ArmorWidget.b("r", (int)5884, (long)(0x2B0683E825D28107L ^ a10))));
            CallSite callSite2 = callSite;
            int n10 = WatermarkWidget;
            WidgetBase nm2 = this;
            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)ArmorWidget.b("r", (int)6219, (long)(0x265C40BEC3298FB1L ^ a10))));
            WidgetBase.x(nm2, matrix3x2fStack, this.Q(l12), l17, this.b(l11), 81.0f, 22.0f, 1.0f, false, (int)ArmorWidget.d("b", (int)4128, (long)(0x6514F45EFB3FDB41L ^ a10)), null);
            context.getMatrices().pushMatrix();
            context.getMatrices().translate(this.Q(l12), this.b(l11));
            for (ItemStack itemStack : EntityUtil31.w(l19, Mc.f(l13))) {
                int n11;
                block12: {
                    block13: {
                        try {
                            try {
                                try {
                                    if (callSite2 != null) break block11;
                                    n11 = n10;
                                    if (a10 <= 0L || callSite2 != null) break block12;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n11 >= ArmorWidget.d("b", (int)25397, (long)(0x5C43059EE74F2857L ^ a10))) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            WidgetBase nm3 = this;
                            Matrix3x2fStack matrix3x2fStack2 = context.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)ArmorWidget.b("r", (int)28416, (long)(0x3DBCFEA41CF678F8L ^ a10))));
                            WidgetBase.l(nm3, matrix3x2fStack2, (float)n10 + 18.0f, 7.0f, l18, 0.0f, (int)ArmorWidget.d("b", (int)27705, (long)(0x4A4F6262DCB02759L ^ a10)), null);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n11 = itemStack.isEmpty() ? 1 : 0;
                }
                try {
                    if (n11 == 0) {
                        context.drawItem(itemStack, n10, 0);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Color color = ColorPalette.I.Z(l15, n10);
                Color color2 = ColorPalette.I.Z(l15, n10 * WatermarkWidget);
                Color color3 = RenderUtil.E.e(l14, color, 0.4f);
                Color color4 = RenderUtil.E.e(l14, color2, 0.4f);
                float f10 = n10;
                Matrix3x2fStack matrix3x2fStack3 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack3, (String)((Object)ArmorWidget.b("r", (int)28416, (long)(0x3DBCFEA41CF678F8L ^ a10))));
                ReflectionUtil21.m(f10, 15.0f, 16.0f, 4.0f, 1.5f, l16, color3, color3, color4, color4, matrix3x2fStack3, 1.0f, color2);
                float f11 = MathHelper.clamp((float)(16.0f - (float)itemStack.getDamage() * 16.0f / (float)itemStack.getMaxDamage() + WatermarkWidget.0f), (float)0.0f, (float)16.0f);
                float f12 = n10;
                Matrix3x2fStack matrix3x2fStack4 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack4, (String)((Object)ArmorWidget.b("r", (int)28416, (long)(0x3DBCFEA41CF678F8L ^ a10))));
                ReflectionUtil21.m(f12, 15.0f, f11, 4.0f, 1.5f, l16, color, color, color2, color2, matrix3x2fStack4, 1.0f, color2);
                n10 += 20;
                if (callSite2 == null) continue;
            }
            context.getMatrices().popMatrix();
            this.Z(81.0f, 22.0f);
            if (a10 >= 0L) {
                // empty if block
            }
        }
    }

    @Override
    public void O(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x53B915B751E8L;
        long l12 = l10 ^ 0x5DC86B947084L;
        long l13 = l10 ^ 0x347F12D82A21L;
        long l14 = l10 ^ 0x48C7EEA1BBBEL;
        long l15 = l10 ^ 0x7474B0C6C679L;
        long l16 = l10 ^ 0x5713D1D6FF71L;
        long l17 = l10 ^ 0x6D24FD1840C7L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)ArmorWidget.b("r", (int)19859, (long)(0x69998524A0E815F7L ^ a10))));
        int n10 = WatermarkWidget;
        Iterator iterator2 = EntityUtil31.w(l17, Mc.f(l13)).iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)2937851112072059261L, (long)a10);
        while (iterator2.hasNext()) {
            ItemStack itemStack = (ItemStack)iterator2.next();
            Color color = ColorPalette.I.Z(l15, n10);
            Color color2 = ColorPalette.I.Z(l15, n10 * WatermarkWidget);
            Color color3 = RenderUtil.E.e(l14, color, 0.4f);
            Color color4 = RenderUtil.E.e(l14, color2, 0.4f);
            float f10 = this.Q(l12) + (float)n10;
            float f11 = this.b(l11) + 15.0f;
            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)ArmorWidget.b("r", (int)28416, (long)(0x3DBC89ABFB2CB765L ^ a10))));
            ReflectionUtil21.m(f10, f11, 16.0f, 4.0f, 1.5f, l16, color3, color3, color4, color4, matrix3x2fStack, 1.0f, color2);
            float f12 = MathHelper.clamp((float)(16.0f - (float)itemStack.getDamage() * 16.0f / (float)itemStack.getMaxDamage() + WatermarkWidget.0f), (float)0.0f, (float)16.0f);
            float f13 = this.Q(l12) + (float)n10;
            float f14 = this.b(l11) + 15.0f;
            Matrix3x2fStack matrix3x2fStack2 = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)ArmorWidget.b("r", (int)28416, (long)(0x3DBC89ABFB2CB765L ^ a10))));
            ReflectionUtil21.m(f13, f14, f12, 4.0f, 1.5f, l16, color, color, color2, color2, matrix3x2fStack2, 1.0f, color2);
            n10 += 20;
            if (callSite == null) continue;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ArmorWidget.c = KeyCombiner.a(2311129710594460228L, 6975951609418204984L, MethodHandles.lookup().lookupClass()).a(87079543681160L);
                        var20 = ArmorWidget.c ^ 57365939577015L;
                        var22Fixall = var20 ^ 73597948215212L;
                        ArmorWidget.i = new HashMap<K, V>(13);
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
                        var18_4 = new String[5];
                        var16_5 = 0;
                        var15_6 = "\u0097\u00b0\u00a9\InventoryManager\u000f8F\u0082\u008f\u0098\u00e1\u008c\u00bc\u001f\u00c1\u0014{\u00fb\u00aa\"\u001d\u0090\u00d0j'E=N\u00dd\u0090\u00f3\u0010\u00be6\u00cc\u00c8\u00a3R;\u00a1\u00ef \u00a0\u00db\u00e0\u00f5\u00a0\u00a1\u0018\u000b\u00d4\u00fcr\u00dfY)z_B\u00aa\u0001j\u008eh\u00dbAp\u009b\u009e\u0090S|\u009f";
                        var17_7 = "\u0097\u00b0\u00a9\InventoryManager\u000f8F\u0082\u008f\u0098\u00e1\u008c\u00bc\u001f\u00c1\u0014{\u00fb\u00aa\"\u001d\u0090\u00d0j'E=N\u00dd\u0090\u00f3\u0010\u00be6\u00cc\u00c8\u00a3R;\u00a1\u00ef \u00a0\u00db\u00e0\u00f5\u00a0\u00a1\u0018\u000b\u00d4\u00fcr\u00dfY)z_B\u00aa\u0001j\u008eh\u00dbAp\u009b\u009e\u0090S|\u009f".length();
                        var14_8 = 32;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = ArmorWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "m5\u00dc\u00e3\u0011[xNM{\u008c\u0013\u00f1\u00a5\u00f1' l\u009a;\u0018\u00b3\u00b0\u00a2\u00a9W\u00cb\u00cbX\u00cf\u00b3\u009a\u00fd\u00f7\u009f\u00a0\u001dV\u00c1@\u009av\u008f\u00f8\u00c7\u00ea\u00b5\u0005m";
                            var17_7 = "m5\u00dc\u00e3\u0011[xNM{\u008c\u0013\u00f1\u00a5\u00f1' l\u009a;\u0018\u00b3\u00b0\u00a2\u00a9W\u00cb\u00cbX\u00cf\u00b3\u009a\u00fd\u00f7\u009f\u00a0\u001dV\u00c1@\u009av\u008f\u00f8\u00c7\u00ea\u00b5\u0005m".length();
                            var14_8 = 16;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = ArmorWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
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
                ArmorWidget.d = var18_4;
                ArmorWidget.e = new String[5];
                ArmorWidget.n = new HashMap<K, V>(13);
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
                var6_13 = new long[3];
                var3_14 = 0;
                var4_15 = "\t\u00d1\u008e\u00d9\u0098\u00db\u0085\u00da\u0085wX\u00fe\u00e7\u0012\u00b6J\u00ab\u0081#\u00f4x\b\u00c4}";
                var5_16 = "\t\u00d1\u008e\u00d9\u0098\u00db\u0085\u00da\u0085wX\u00fe\u00e7\u0012\u00b6J\u00ab\u0081#\u00f4x\b\u00c4}".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        ArmorWidget.j = var6_13;
        ArmorWidget.m = new Integer[3];
        ArmorWidget.U = new ArmorWidget(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x704C;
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
                throw new RuntimeException("su/catlean/ArmorWidget", exception);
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
            ArmorWidget.e[n11] = ArmorWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ArmorWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ArmorWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2CD6;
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
                throw new RuntimeException("su/catlean/ArmorWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ArmorWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ArmorWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/ArmorWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ArmorWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArmorWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

