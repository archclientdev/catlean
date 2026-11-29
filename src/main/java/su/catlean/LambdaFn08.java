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
import kotlin.jvm.functions.Function0;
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

public final class LambdaFn08
extends GuiUtil14 {
    @NotNull
    private Function0 v;
    private float y;
    @NotNull
    private KMutableProperty0 j;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public LambdaFn08(@NotNull Function0 clickAction, float width, long a10, @NotNull KMutableProperty0 hoverRef) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(clickAction, (String)((Object)LambdaFn08.a("n", (int)1056, (long)(0x2A637BBFA0D379A7L ^ a10))));
        Intrinsics.checkNotNullParameter(hoverRef, (String)((Object)LambdaFn08.a("n", (int)20876, (long)(0x6CC16C78BD252C08L ^ a10))));
        this.v = clickAction;
        this.y = width;
        this.j = hoverRef;
    }

    public final float m() {
        return this.y;
    }

    public final void M(float f10) {
        this.y = f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(@NotNull DrawContext context, long a, float x, float y, float mouseX, float mouseY) {
        block36: {
            block31: {
                block34: {
                    block33: {
                        block35: {
                            block32: {
                                block29: {
                                    block28: {
                                        block30: {
                                            block27: {
                                                EnumHolder135 = a;
                                                Proxy = EnumHolder135 ^ 9475175282101L;
                                                var8_7 = (int)(Proxy >>> 32);
                                                var9_8 = (int)(Proxy << 32 >>> 48);
                                                var10_9 = (int)(Proxy << 48 >>> 48);
                                                var11_10 = EnumHolder135 ^ 125113463810389L;
                                                var13_11 = EnumHolder135 ^ 89716471336024L;
                                                var15_12 = EnumHolder135 ^ 77965725810454L;
                                                ShaderManager = ReflectionInterop.a("A", (long)-4961191644404559348L, (long)a);
                                                Intrinsics.checkNotNullParameter(context, (String)LambdaFn08.a("n", (int)661, (long)(6634378965301577719L ^ a)));
                                                var27_13 = ShaderManager;
                                                try {
                                                    try {
                                                        Internal36 = x == mouseX ? 0 : (x < mouseX ? -1 : 1);
                                                        if (var27_13 == null) break block27;
                                                        if (Internal36 > 0) break block28;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                    cfr_temp_0 = mouseX - (x + (this.y - 88.0f));
                                                    Internal36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var27_13 == null) break block29;
                                                    if (Internal36 > 0) break block30;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = (float)true;
                                                break block29;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        Internal36 = (float)false;
                                        break block29;
                                    }
                                    Internal36 = (float)false;
                                }
                                try {
                                    try {
                                        try {
                                            if (a > 0L) {
                                                if (Internal36 == false) break block31;
                                                Internal36 = y == mouseY ? 0 : (y < mouseY ? -1 : 1);
                                            }
                                            RenderUtil08 = var27_13;
                                            if (a >= 0L) {
                                                if (RenderUtil08 == null) break block32;
                                            }
                                            ** GOTO lbl85
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                        if (Internal36 > 0) break block33;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    cfr_tempFixall = mouseY - (y + 13.0f);
                                    Internal36 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    RenderUtil08 = var27_13;
lbl85:
                                    // WatermarkWidget sources

                                    if (RenderUtil08 == null) break block34;
                                    if (Internal36 > 0) break block35;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                Internal36 = (float)true;
                                break block34;
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                        }
                        Internal36 = (float)false;
                        break block34;
                    }
                    Internal36 = (float)false;
                }
                try {
                    if (a < 0L) break block36;
                    if (Internal36 == false) break block31;
                    Internal36 = (float)true;
                    break block36;
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
            }
            Internal36 = (float)false;
        }
        var28_14 = Internal36;
        try {
            if (a > 0L && var28_14 != false) {
                this.j.set(this);
            }
        }
        catch (NumberFormatException v15) {
            throw new NumberFormatException();
        }
        try {
            v16 = context.getMatrices();
            v17 = v16;
            Intrinsics.checkNotNullExpressionValue(v16, (String)LambdaFn08.a("n", (int)19701, (long)(2437865284481485202L ^ a)));
            v18 = x;
            v19 = y;
            v20 = this.y - 88.0f;
            v21 = 13.0f;
            v22 = WatermarkWidget.0f;
            v23 = var28_14 != false ? WatermarkWidget.0f : 1.0f;
        }
        catch (NumberFormatException v24) {
            throw new NumberFormatException();
        }
        v25 = Color.RED;
        Intrinsics.checkNotNullExpressionValue(v25, (String)LambdaFn08.a("n", (int)3960, (long)(8291902755940026904L ^ a)));
        v26 = RenderUtil.E.e(var11_10, v25, 0.5f);
        v27 = Color.RED;
        Intrinsics.checkNotNullExpressionValue(v27, (String)LambdaFn08.a("n", (int)2249, (long)(7293944014185844141L ^ a)));
        var17_15 = null;
        var18_16 = (int)LambdaFn08.e;
        var19_17 = 0.0f;
        var20_18 = 0.0f;
        var21_19 = 0.0f;
        var22_20 = v27;
        var23_21 = v26;
        var24_22 = 1.0f;
        var25_23 = 0.1f;
        var26_24 = v23;
        ReflectionUtil02.M(v17, v18, v19, v20, v21, v22, var8_7, var26_24, var25_23, (char)var9_8, var24_22, var23_21, var22_20, var21_19, var20_18, (short)var10_9, var19_17, var18_16, var17_15);
        v28 = ReflectionUtil61.D(var15_12);
        v29 = LambdaFn08.a("n", (int)31526, (long)(284228311936581189L ^ a));
        v30 = x + (this.y - 88.0f) / WatermarkWidget.0f;
        v31 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v31, (String)LambdaFn08.a("n", (int)26584, (long)(8161262600044815033L ^ a)));
        v28.R(context, (String)v29, v30, y + 5.0f, var13_11, v31);
    }

    @Override
    public boolean y(float x10, long a10, float y10, int button) {
        this.v.invoke();
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn08.a = KeyCombiner.a(-2896643216701886018L, 4311963085688792257L, MethodHandles.lookup().lookupClass()).a(215683983291974L);
                    LambdaFn08.d = new HashMap<K, V>(13);
                    var5 = LambdaFn08.a ^ 31560960641904L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[8];
                    var12_4 = 0;
                    var11_5 = "LM\u00e0FL*\u00d4\u00e9\u0099\u0018)\u00b7\u00f4{\u009d\u00b8 \u0093\u00a6\u00c5\u00c6\u00eb\u00c5\u00e5\u00e3R\u0016\u00c9\u0091[Y\u0004\u0007+\u00b4f\u001b\u0099\u0016\u00ad\u00f1\u00ad\u00b3\u0000v@M\u00edJ \u00dfCC\u00a8O\u00d6L\u0086Gg\u00f1\u00b8\u0007!S\u00b39\u00a6j\u0011\u0097WR\u00e6t\u00169\u0091eP\u0088\u00b0\u0018!b\u00b6\u00b7\u0003\u00bc+\u0094O\u0015\u00d1\u009d\u00fc\u0095U\u008eb\u00e1\u0094\u0018\u008b\u00b6\u00bd\u00be\u0010R\u00f3\u0010R\tXp\u0082\u00f5\u00bbKC>\u00cfFb\u0010C\u008cN\u00df 0\u00f1\u00b7\u00f2\u00b1\u008ab\u008eV\u0092(";
                    var13_6 = "LM\u00e0FL*\u00d4\u00e9\u0099\u0018)\u00b7\u00f4{\u009d\u00b8 \u0093\u00a6\u00c5\u00c6\u00eb\u00c5\u00e5\u00e3R\u0016\u00c9\u0091[Y\u0004\u0007+\u00b4f\u001b\u0099\u0016\u00ad\u00f1\u00ad\u00b3\u0000v@M\u00edJ \u00dfCC\u00a8O\u00d6L\u0086Gg\u00f1\u00b8\u0007!S\u00b39\u00a6j\u0011\u0097WR\u00e6t\u00169\u0091eP\u0088\u00b0\u0018!b\u00b6\u00b7\u0003\u00bc+\u0094O\u0015\u00d1\u009d\u00fc\u0095U\u008eb\u00e1\u0094\u0018\u008b\u00b6\u00bd\u00be\u0010R\u00f3\u0010R\tXp\u0082\u00f5\u00bbKC>\u00cfFb\u0010C\u008cN\u00df 0\u00f1\u00b7\u00f2\u00b1\u008ab\u008eV\u0092(".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = LambdaFn08.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00af$c\u00f1(\u001b#\u00d0\u00ca>s\u009d\t\u0094\u00ba-\u00102\u00c4\u0011\u00c8\u001cJ=-\u00aa\u00b6\u00a0\u00f7\u008e(\b\u0003";
                        var13_6 = "\u00af$c\u00f1(\u001b#\u00d0\u00ca>s\u009d\t\u0094\u00ba-\u00102\u00c4\u0011\u00c8\u001cJ=-\u00aa\u00b6\u00a0\u00f7\u008e(\b\u0003".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = LambdaFn08.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            LambdaFn08.b = var14_3;
            LambdaFn08.c = new String[8];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = 8753719709984408940L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn08.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7FA4;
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
                throw new RuntimeException("su/catlean/LambdaFn08", exception);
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
            LambdaFn08.c[n11] = LambdaFn08.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn08.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn08.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

