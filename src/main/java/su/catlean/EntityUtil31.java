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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EntityUtil31 {
    private static String[] E;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    @NotNull
    public static final List w(long a10, @NotNull ClientPlayerEntity $this$armorItems) {
        List<ItemStack> list;
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$armorItems, (String)((Object)EntityUtil31.a("f", (int)28585, (long)(0x67F23E97AF816516L ^ a10))));
        ItemStack[] itemStackArray = new ItemStack[4];
        CallSite callSite = ReflectionInterop.a("A", (long)7213339562950518505L, (long)a10);
        Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)32010, (long)(0x24AC189ECF562581L ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87DDE0545CB501L ^ a10))));
        CallSite callSite2 = callSite;
        try {
            Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)20334, (long)(0x3FBC989F63FC17E2L ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87DDE0545CB501L ^ a10))));
            Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)27322, (long)(0x15232C39565C3232L ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87DDE0545CB501L ^ a10))));
            Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)6317, (long)(0x5A2A73461B314020L ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87DDE0545CB501L ^ a10))));
            list = CollectionsKt.listOf(itemStackArray);
            if (ReflectionInterop.a("A", (long)7293194699715338332L, (long)a10) == null) {
                ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)7347338521273468591L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return list;
    }

    @NotNull
    public static final List V(@NotNull PlayerEntity $this$armorItems, long a10) {
        List<ItemStack> list;
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$armorItems, (String)((Object)EntityUtil31.a("f", (int)498, (long)(0x6792FDE7B4EA5D63L ^ a10))));
        ItemStack[] itemStackArray = new ItemStack[4];
        Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)651, (long)(0x3F27CEE59C460C2AL ^ a10))), (String)((Object)EntityUtil31.a("f", (int)11027, (long)(0x43ACC3FDAC23F781L ^ a10))));
        Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)25572, (long)(0x15093C36E9FED44L ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87F1C22E96E32EL ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)3618011452291788998L, (long)a10);
        Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)3016, (long)(0x341A420C2694856EL ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87F1C22E96E32EL ^ a10))));
        Intrinsics.checkNotNullExpressionValue($this$armorItems.getInventory().getStack((int)EntityUtil31.b("w", (int)9589, (long)(0x639D740AD8412BD0L ^ a10))), (String)((Object)EntityUtil31.a("f", (int)16317, (long)(0x7F87F1C22E96E32EL ^ a10))));
        CallSite callSite2 = callSite;
        try {
            list = CollectionsKt.mutableListOf(itemStackArray);
            if (callSite2 == null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)3738830661739737177L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return list;
    }

    @NotNull
    public static final List p(@NotNull LivingEntity $this$armorItems, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$armorItems, (String)((Object)EntityUtil31.a("f", (int)28585, (long)(0x67F2655B4900E5B3L ^ a10))));
        ItemStack[] itemStackArray = new ItemStack[4];
        Intrinsics.checkNotNullExpressionValue(Items.AIR.getDefaultStack(), (String)((Object)EntityUtil31.a("f", (int)4196, (long)(0x14AECCB5CC0F9A78L ^ a10))));
        Intrinsics.checkNotNullExpressionValue(Items.AIR.getDefaultStack(), (String)((Object)EntityUtil31.a("f", (int)31325, (long)(0x9827BC672B6F040L ^ a10))));
        Intrinsics.checkNotNullExpressionValue(Items.AIR.getDefaultStack(), (String)((Object)EntityUtil31.a("f", (int)31325, (long)(0x9827BC672B6F040L ^ a10))));
        Intrinsics.checkNotNullExpressionValue(Items.AIR.getDefaultStack(), (String)((Object)EntityUtil31.a("f", (int)31325, (long)(0x9827BC672B6F040L ^ a10))));
        return CollectionsKt.mutableListOf(itemStackArray);
    }

    public static void k(String[] stringArray) {
        E = stringArray;
    }

    public static String[] H() {
        return E;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil31.a = KeyCombiner.a(4155965028989601490L, 8378174187029469774L, MethodHandles.lookup().lookupClass()).a(226342945739969L);
                        var20 = EntityUtil31.a ^ 72198414769982L;
                        EntityUtil31.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new String[5], (long)-7916039121740009091L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[6];
                        var16_4 = 0;
                        var15_5 = "\u0001\u00a0\u0098\u00f8\u00c1\u00d5](\u001a\\\u00fe\u0018\u00ce\u009f/\u00bbK\n'\u00c6\u00f8;gv \u00b8N\u00df\u00ab\u00e7\u0017|z\u00f3c\u0085\u009f\u0014\u00cfOZ\u0094\u00ea\u0093\u00df``\u0015\u00ef\u001d\u00c3\u0081\u00de\u008a\u00d5h\u001e\u0010~\u00a1l\u00d6\u0093F%\"\u00c3\u00ab\u0013\u00b1Lh\"`\u0010$\u00dc\u00fb\u0088\u00acp\u0000\u00bf\u00b4\u000e\u00bd\u008f\u00ab=\u0095v";
                        var17_6 = "\u0001\u00a0\u0098\u00f8\u00c1\u00d5](\u001a\\\u00fe\u0018\u00ce\u009f/\u00bbK\n'\u00c6\u00f8;gv \u00b8N\u00df\u00ab\u00e7\u0017|z\u00f3c\u0085\u009f\u0014\u00cfOZ\u0094\u00ea\u0093\u00df``\u0015\u00ef\u001d\u00c3\u0081\u00de\u008a\u00d5h\u001e\u0010~\u00a1l\u00d6\u0093F%\"\u00c3\u00ab\u0013\u00b1Lh\"`\u0010$\u00dc\u00fb\u0088\u00acp\u0000\u00bf\u00b4\u000e\u00bd\u008f\u00ab=\u0095v".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = EntityUtil31.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "r\u00c5\u00a8\u00bd\u00ce2\u00ce\u0083\u00e7 5#\u00eaB\u00a8S\u00ec\OBFSTR\u007fyC\u00d3u\u0085\u00aa\u001b\u0099\u00d9\u00e8\u00f3\u00e2V\u0088'\u00e9\u0004X\u00dd\u00f9(\u00b8\u00a5\u00cf;\u001e\n\u0005\u008c\u00ca\\I\u00c0{\u00b5u!955b\u00eb>w@n\u00ac\u00db\u0089#8E\u00a4\tV:@s\u009d*`";
                            var17_6 = "r\u00c5\u00a8\u00bd\u00ce2\u00ce\u0083\u00e7 5#\u00eaB\u00a8S\u00ec\OBFSTR\u007fyC\u00d3u\u0085\u00aa\u001b\u0099\u00d9\u00e8\u00f3\u00e2V\u0088'\u00e9\u0004X\u00dd\u00f9(\u00b8\u00a5\u00cf;\u001e\n\u0005\u008c\u00ca\\I\u00c0{\u00b5u!955b\u00eb>w@n\u00ac\u00db\u0089#8E\u00a4\tV:@s\u009d*`".length();
                            var14_7 = 40;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = EntityUtil31.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                EntityUtil31.b = var18_3;
                EntityUtil31.c = new String[6];
                EntityUtil31.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "\f\u0088\u00baY\u00a3\u0013V\u001e\u00885\u0016\u00c57\u00aed\u00af\u00cb\u00dc\u0004\u00e0\u00cbs'\u00f7(\u0002r$\u00c9\u009ff\u00d9\u00ac\u00ccF\u00df\u0093\u001e\u000eoI\u00baL\u00a1\u00f3\u0006f\u00e6";
                var5_15 = "\f\u0088\u00baY\u00a3\u0013V\u001e\u00885\u0016\u00c57\u00aed\u00af\u00cb\u00dc\u0004\u00e0\u00cbs'\u00f7(\u0002r$\u00c9\u009ff\u00d9\u00ac\u00ccF\u00df\u0093\u001e\u000eoI\u00baL\u00a1\u00f3\u0006f\u00e6".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00ee\u00ef\u00a1\"9-\t\u00ab\u00a7\u00c4\u0081Iz\u009b\u00bc\u009e";
                    var5_15 = "\u00ee\u00ef\u00a1\"9-\t\u00ab\u00a7\u00c4\u0081Iz\u009b\u00bc\u009e".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil31.e = var6_12;
        EntityUtil31.f = new Integer[8];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6E5D;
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
                throw new RuntimeException("su/catlean/EntityUtil31", exception);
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
            EntityUtil31.c[n11] = EntityUtil31.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil31.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C6F;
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
                throw new RuntimeException("su/catlean/EntityUtil31", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil31.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil31.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil31.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil31.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

