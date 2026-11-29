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
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.Notifications;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder137;

public final class ElytraReplace
extends ModuleBase {
    @NotNull
    public static final ElytraReplace t;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private ElytraReplace(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x55D0FAA53CACL;
        long cfr_ignored_0 = 0x685A01846D2F3B51L ^ l10;
        super(l11, "elytra-replace", CategoryRegistry.b(), null, 4, null);
    }

    @Flow
    private final void F(PlayerUpdateEvent playerUpdateEvent) {
        block10: {
            int n10;
            boolean bl2;
            int n11;
            int n12;
            int n13;
            long l10;
            int n14;
            int n15;
            int n16;
            int n17;
            long l11;
            int n18;
            int n19;
            int n20;
            long l12;
            block9: {
                long l13 = l12 = b ^ 0xD8FDD6AAB55L;
                long l14 = l13 ^ 0x6D2933547857L;
                n20 = (int)(l14 >>> 32);
                n19 = (int)(l14 << 32 >>> 48);
                n18 = (int)(l14 << 48 >>> 48);
                l11 = l13 ^ 0x7109FC6E6C49L;
                long l15 = l13 ^ 0x47E42A895957L;
                long l16 = l13 ^ 0x74961DA7DA44L;
                n17 = (int)(l16 >>> 32);
                n16 = (int)(l16 << 32 >>> 40);
                n15 = (int)(l16 << 56 >>> 56);
                long l17 = l13 ^ 0x608E98541365L;
                n14 = (int)(l17 >>> 32);
                l10 = l17 << 32 >>> 32;
                long l18 = l13 ^ 0x265DA7AC8DB1L;
                n13 = (int)(l18 >>> 32);
                n12 = (int)(l18 << 32 >>> 48);
                n11 = (int)(l18 << 48 >>> 48);
                ItemStack itemStack = Mc.f(l15).getEquippedStack(EquipmentSlot.CHEST);
                long cfr_ignored_0 = 0x306BB71AF615AF66L ^ l12;
                Intrinsics.checkNotNullExpressionValue(itemStack, "getItemBySlot(...)");
                ItemStack itemStack2 = itemStack;
                bl2 = true;
                try {
                    try {
                        n10 = itemStack2.isOf(Items.ELYTRA);
                        if (!bl2) break block9;
                        if (n10 == 0) break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = itemStack2.getMaxDamage() - itemStack2.getDamage();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (n10 <= WatermarkWidget) {
                SearchInvResult s12;
                block11: {
                    SearchInvResult s13 = ItemUtil.I.q(n20, (short)n19, (char)n18, ElytraReplace::h);
                    boolean bl3 = false;
                    try {
                        try {
                            s12 = s13;
                            if (!bl2) break block11;
                            if (!s12.y()) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        s12 = s13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                SearchInvResult s14 = s12;
                boolean bl4 = false;
                long cfr_ignoredFixall = 0x1E7E7094C7CB4B95L ^ l12;
                EntityUtil17.G(s14.I(), 0, n14, null, false, 14, l10, null);
                long cfr_ignored_2 = 0x58D8BDB329BF0556L ^ l12;
                long cfr_ignored_3 = 0x5EE8544D1C2EB1D5L ^ l12;
                EntityUtil17.G(6, 0, n14, null, false, 14, l10, null);
                long cfr_ignored_4 = 0x51DF7190BFA74A84L ^ l12;
                EntityUtil17.G(s14.I(), 0, n14, null, true, 6, l10, null);
                long cfr_ignored_5 = 0x45BE80743A193C12L ^ l12;
                long cfr_ignored_6 = 0x6C87A8DE6583055AL ^ l12;
                Notifications.m(Notifications.e, n17, t.g(), n16, ItemUtil07.r(t, "replaced", new Object[0], false, 4, l11, null), WatermarkWidget, EnumHolder137.INFO, null, 16, null, (byte)n15);
                long cfr_ignored_7 = 0x21314C33364A35DDL ^ l12;
                ItemUtil07.F(t, n13, n12, ItemUtil07.r(t, "replaced", new Object[0], false, 4, l11, null), false, WatermarkWidget, null, n11);
            }
        }
    }

    private static final boolean h(ItemStack itemStack) {
        boolean bl2;
        block8: {
            block9: {
                int n10;
                block10: {
                    block11: {
                        long l10 = b ^ 0x1C932E951D87L;
                        long cfr_ignored_0 = 0x5781FE9FBEEFEF79L ^ l10;
                        Intrinsics.checkNotNullParameter(itemStack, "it");
                        boolean bl3 = true;
                        try {
                            try {
                                try {
                                    try {
                                        bl2 = itemStack.getItem().getComponents().contains(DataComponentTypes.GLIDER);
                                        if (!bl3) break block8;
                                        if (!bl2) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = itemStack.getMaxDamage() - itemStack.getDamage();
                                    if (!bl3) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n10 <= WatermarkWidget) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = 1;
                            break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = 0;
                }
                return n10 != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ElytraReplace.b = KeyCombiner.a(8646821646036988828L, 6703156130417757940L, MethodHandles.lookup().lookupClass()).a(120276126930380L);
                        var20 = ElytraReplace.b ^ 46070721129204L;
                        var22Fixall = var20 ^ 47184483290404L;
                        ElytraReplace.e = new HashMap<K, V>(13);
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
                        var15_6 = "\u0005*\u00f9\u00c5\u00bbNA\u008f\u0007\u008c\u00aak)\u0089\u00d9\u00bdH\b\u00faW0\u00fa\u0016\u00c1p\u001ah\u00c7\u00a8\u00111`E\u0006`\u00b7\u009a}!X\u0010\u009c\u00a8D&\u00c5\u0090\u0006hN\u0098\u00cb\u0094\u00b5\u009e\t\u001b \u00ee\u00ed\u009a\u00a0I\u0089\u00e2\f\u0097\u00c0\u00c2\u00dd\u00af\u001d\u0012M|\u0081[]\u00a4A#\u00dd-\u00ee^\u0097\u000b\u00c5G\u0084";
                        var17_7 = "\u0005*\u00f9\u00c5\u00bbNA\u008f\u0007\u008c\u00aak)\u0089\u00d9\u00bdH\b\u00faW0\u00fa\u0016\u00c1p\u001ah\u00c7\u00a8\u00111`E\u0006`\u00b7\u009a}!X\u0010\u009c\u00a8D&\u00c5\u0090\u0006hN\u0098\u00cb\u0094\u00b5\u009e\t\u001b \u00ee\u00ed\u009a\u00a0I\u0089\u00e2\f\u0097\u00c0\u00c2\u00dd\u00af\u001d\u0012M|\u0081[]\u00a4A#\u00dd-\u00ee^\u0097\u000b\u00c5G\u0084".length();
                        var14_8 = 40;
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
                            var18_4[var16_5++] = ElytraReplace.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "x\u00c233,\u0002tVJT8\u00b3F/9y%O\u0017+\u0091\u00e8\u0092\u008f\u0005\u00e0'\u0081\u00d7\\\u00afC ;\u00da}\u00ae~\u0095Q\u00c6\u00abd\u00d8gX5\u00cf,\u0093\u0016l\u00bf\u0094p\u009c\u0086\u0094\u0012\u001d7r1\u0088\u008d";
                            var17_7 = "x\u00c233,\u0002tVJT8\u00b3F/9y%O\u0017+\u0091\u00e8\u0092\u008f\u0005\u00e0'\u0081\u00d7\\\u00afC ;\u00da}\u00ae~\u0095Q\u00c6\u00abd\u00d8gX5\u00cf,\u0093\u0016l\u00bf\u0094p\u009c\u0086\u0094\u0012\u001d7r1\u0088\u008d".length();
                            var14_8 = 32;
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
                            var18_4[var16_5++] = ElytraReplace.b(var19_10).intern();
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
                ElytraReplace.c = var18_4;
                ElytraReplace.d = new String[5];
                ElytraReplace.i = new HashMap<K, V>(13);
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
                var6_13 = new long[5];
                var3_14 = 0;
                var4_15 = "\u00d0\u009c\u00ddC3m\u00d2U\u0000\u001d\u00aeE\u00b5\u00bd?\u00fe\u00fd\u0002\u008cr>\u00e3O\u00d9";
                var5_16 = "\u00d0\u009c\u00ddC3m\u00d2U\u0000\u001d\u00aeE\u00b5\u00bd?\u00fe\u00fd\u0002\u008cr>\u00e3O\u00d9".length();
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
                    var4_15 = "\u0099w\u00d4\u0086\u0093\u0001\u0001\u0015\u00fb\u00ea)t\u00d7<\nE";
                    var5_16 = "\u0099w\u00d4\u0086\u0093\u0001\u0001\u0015\u00fb\u00ea)t\u00d7<\nE".length();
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
        ElytraReplace.f = var6_13;
        ElytraReplace.g = new Integer[5];
        ElytraReplace.t = new ElytraReplace(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1D94;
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
                throw new RuntimeException("su/catlean/ElytraReplace", exception);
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
            ElytraReplace.d[n11] = ElytraReplace.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraReplace.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraReplace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x12B8;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraReplace", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraReplace.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraReplace.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ElytraReplace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraReplace.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraReplace.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

