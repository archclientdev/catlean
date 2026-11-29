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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import su.catlean.KeyCombiner;
import su.catlean.Mc;
import su.catlean.AutoArmor;

public final class EntityUtil04
implements Runnable {
    final int R;
    final long J;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public EntityUtil04(int n10, long l10) {
        this.R = n10;
        this.J = l10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public final void run() {
        block17: {
            EnumHolder135 = var1Fixall = EntityUtil04.a ^ 22870309511449L;
            var3_2 = EnumHolder135 ^ 91861150842799L;
            var5_3 = EnumHolder135 ^ 67314819781135L;
            var7_4 = EnumHolder135 ^ 56666263138904L;
            var9_5 = EnumHolder135 ^ 73101033603663L;
            Thread.sleep(this.R);
            var12_6 = false;
            var11_7 = false;
            var13_8 = 5;
            do {
                block22: {
                    block20: {
                        block21: {
                            block23: {
                                block19: {
                                    block18: {
                                        4635442290029000856L ^ var1Fixall;
                                        if (var13_8 >= 45) break;
                                        try {
                                            try {
                                                try {
                                                    5586414456408712731L ^ var1Fixall;
                                                    AutoArmor.J.K().E(-5, var9_5);
                                                    if (var11_7) break block17;
                                                    Proxy = Mc.f(var3_2).getInventory();
                                                    ShaderManager = var13_8;
                                                    5941402091310049173L ^ var1Fixall;
                                                    Internal36 = 36;
                                                    if (var11_7) break block18;
                                                }
                                                catch (NumberFormatException ReflectionUtil156) {
                                                    throw new NumberFormatException();
                                                }
                                                if (ShaderManager < Internal36) break block19;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            ShaderManager = var13_8;
                                            7087729467028066919L ^ var1Fixall;
                                            Internal36 = 36;
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil157 = ShaderManager - Internal36;
                                    break block23;
                                }
                                ReflectionUtil157 = var13_8;
                            }
                            8970063517548264692L ^ var1Fixall;
                            Intrinsics.checkNotNullExpressionValue(Proxy.getStack(ReflectionUtil157), "getItem(...)");
                            try {
                                try {
                                    try {
                                        RenderUtil08 = var14_9.isEmpty();
                                        if (var11_7) break block20;
                                        if (RenderUtil08 != 0) break block21;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                    RenderUtil08 = (int)var14_9.isItemBarVisible();
                                    if (var11_7) break block20;
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                                if (RenderUtil08 == 0) {
                                }
                                ** GOTO lbl97
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                        }
                        RenderUtil08 = var13_8;
                    }
                    try {
                        8049903660047830135L ^ var1Fixall;
                        if (RenderUtil08 > 8) break block22;
lbl97:
                        // WatermarkWidget sources

                        Mc.r(var5_3).clickSlot(Mc.f((long)var3_2).currentScreenHandler.syncId, var13_8, Mc.f(var3_2).getInventory().getSelectedSlot(), SlotActionType.SWAP, (PlayerEntity)Mc.f(var3_2));
                        Thread.sleep(this.J);
                        6144074178419851813L ^ var1Fixall;
                        Mc.Y(var7_4).sendChatCommand("fix hand");
                        Thread.sleep(this.J);
                        Mc.r(var5_3).clickSlot(Mc.f((long)var3_2).currentScreenHandler.syncId, var13_8, Mc.f(var3_2).getInventory().getSelectedSlot(), SlotActionType.SWAP, (PlayerEntity)Mc.f(var3_2));
                        Thread.sleep(this.J);
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                }
                ++var13_8;
            } while (!var11_7);
            Mc.r(var5_3).clickSlot(Mc.f((long)var3_2).currentScreenHandler.syncId, 1, Mc.f(var3_2).getInventory().getSelectedSlot(), SlotActionType.SWAP, (PlayerEntity)Mc.f(var3_2));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityUtil04.a = KeyCombiner.a(6800311942756720465L, 6612245576162104982L, MethodHandles.lookup().lookupClass()).a(50638948495296L);
                    EntityUtil04.d = new HashMap<K, V>(13);
                    var11 = EntityUtil04.a ^ 19969336300547L;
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
                    var20_3 = new String[WatermarkWidget];
                    var18_4 = 0;
                    var17_5 = "\u009e\u00ec\u00d9k\u00d3~\u00c5#\u00e1\u00b1|0\u00b3\u00950\u00b2\u0082WQ\u00ecz\u00e2\u00f7\u00b3 \u00f1\u00d3\u00f6c\u001f\u000e\u00ec\u00beS\u00f4=\u00d6mxf\u0086\u0007\u0094x<?\u00ff\u00e2\u0019\u00f2\u00ef\u009c\u00fe?F,_";
                    var19_6 = "\u009e\u00ec\u00d9k\u00d3~\u00c5#\u00e1\u00b1|0\u00b3\u00950\u00b2\u0082WQ\u00ecz\u00e2\u00f7\u00b3 \u00f1\u00d3\u00f6c\u001f\u000e\u00ec\u00beS\u00f4=\u00d6mxf\u0086\u0007\u0094x<?\u00ff\u00e2\u0019\u00f2\u00ef\u009c\u00fe?F,_".length();
                    var16_7 = 24;
                    var15_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl22:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = EntityUtil04.a(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var15_8;
                    var21_9 = var13Fixall.doFinal(var17_5.substring(Internal36, Internal36 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                EntityUtil04.b = var20_3;
                EntityUtil04.c = new String[WatermarkWidget];
                EntityUtil04.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u0091\u00de2m\u00d4M\u00a4\u00ff\"\u00ef'\u00f2v\u0095\n\u00f5\u00e2\u00e7\u001e\u0088\u00f7\u0099\u0085\u00e8";
                var5_15 = "\u0091\u00de2m\u00d4M\u00a4\u00ff\"\u00ef'\u00f2v\u0095\n\u00f5\u00e2\u00e7\u001e\u0088\u00f7\u0099\u0085\u00e8".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_12;
                    RenderUtil08 = var3_13++;
                    ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl58:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "I\u00ca/\u0015To\u009bO \u0007\u00b1(\u0086\u0017\u00c2\u00c0";
                    var5_15 = "I\u00ca/\u0015To\u009bO \u0007\u00b1(\u0086\u0017\u00c2\u00c0".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_12;
                        RenderUtil08 = var3_13++;
                        ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl71:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = ItemUtil10;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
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
        EntityUtil04.e = var6_12;
        EntityUtil04.f = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2F29;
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
                throw new RuntimeException("su/catlean/EntityUtil04", exception);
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
            EntityUtil04.c[n11] = EntityUtil04.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil04.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x15DB;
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
                throw new RuntimeException("su/catlean/EntityUtil04", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil04.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil04.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil04.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil04.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

