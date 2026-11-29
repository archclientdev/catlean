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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

public final class EnumHolder104
extends Enum {
    public static final EnumHolder104 Fade;
    public static final EnumHolder104 Hover;
    public static final EnumHolder104 Decrease;
    public static final EnumHolder104 Static;
    public static final EnumHolder104 Flash;
    public static final EnumHolder104 Grow;
    public static final EnumHolder104 FILL;
    public static final EnumHolder104 TNT;
    public static final EnumHolder104 Pull;
    private static final /* synthetic */ EnumHolder104[] p;
    private static final /* synthetic */ EnumEntries s;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder104() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder104[] values() {
        return (EnumHolder104[])p.clone();
    }

    public static EnumHolder104 valueOf(String value) {
        return Enum.valueOf(EnumHolder104.class, value);
    }

    @NotNull
    public static EnumEntries G() {
        return s;
    }

    private static final /* synthetic */ EnumHolder104[] U(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x3D692D65C6267264L ^ l10;
        EnumHolder104[] pyArray = new EnumHolder104[9];
        pyArray[0] = Fade;
        pyArray[1] = Hover;
        pyArray[WatermarkWidget] = Decrease;
        pyArray[3] = Static;
        pyArray[4] = Flash;
        pyArray[5] = Grow;
        long cfr_ignoredFixall = 0x32FFA9C2CB09E115L ^ l10;
        pyArray[6] = FILL;
        long cfr_ignored_2 = 0x24321C99D0188B77L ^ l10;
        pyArray[7] = TNT;
        long cfr_ignored_3 = 0xFB2AC9DE9781813L ^ l10;
        pyArray[8] = Pull;
        return pyArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EnumHolder104.a = KeyCombiner.a(2939393120323404447L, 2480011950050297345L, MethodHandles.lookup().lookupClass()).a(199567736410017L);
                        var20 = EnumHolder104.a ^ 90120642665003L;
                        var22Fixall = var20 ^ 2810509341545L;
                        var12_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var13_3 = 1; var13_3 < 8; ++var13_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var13_3] = (byte)(var20 << var13_3 * 8 >>> 56);
                        }
                        var12_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var11_4 = new String[9];
                        var17_5 = 0;
                        var16_6 = "6\"\u0007\u00c5\u008e\u00cb\u009c\u00a0\u00ce\u0099\u00a1\u00fe\u0011&\u0085\u009a\b\u0007MK\u00bc\u00eb\u00da\u0094\u009b\b\u00f9n\u0012\u00ff)e\u00d2\u0091\b\u0084, #G4r\u00e3\bt\u0019=\u00e7\f\u000b\u00cc\u00d3\b\u0091\u0093X\u00d8\u0091\u00d5\u00a2\u008b\b\u00dfl\t\u0091#\u0090\u00e8\u00a4";
                        var18_7 = "6\"\u0007\u00c5\u008e\u00cb\u009c\u00a0\u00ce\u0099\u00a1\u00fe\u0011&\u0085\u009a\b\u0007MK\u00bc\u00eb\u00da\u0094\u009b\b\u00f9n\u0012\u00ff)e\u00d2\u0091\b\u0084, #G4r\u00e3\bt\u0019=\u00e7\f\u000b\u00cc\u00d3\b\u0091\u0093X\u00d8\u0091\u00d5\u00a2\u008b\b\u00dfl\t\u0091#\u0090\u00e8\u00a4".length();
                        var15_8 = 16;
                        var14_9 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_9;
                            ReflectionUtil156 = var16_6.substring(Internal36, Internal36 + var15_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder104.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "\u00ac]\u00e2\u0010\u00d7\u00e2\u0089\u0080\bJ\b\u00bf\u0016qE~\u0087";
                            var18_7 = "\u00ac]\u00e2\u0010\u00d7\u00e2\u0089\u0080\bJ\b\u00bf\u0016qE~\u0087".length();
                            var15_8 = 8;
                            var14_9 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_9;
                                ReflectionUtil156 = var16_6.substring(EnumHolder137, EnumHolder137 + var15_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder104.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var12_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                EnumHolder104.d = new HashMap<K, V>(13);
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
                var6_13 = new long[7];
                var3_14 = 0;
                var4_15 = "\u00bc\u00cber\u00a2\u0086\u009c\u00ac\u00ba\u0017\u00c2d\u008aQ\u00b9\u00a6\t\u00bbZ\u000e\u000fc \u00f6(,t\u0097\u0014\u0004.6B\u001a]\u0014\u00d3\u00c2};";
                var5_16 = "\u00bc\u00cber\u00a2\u0086\u009c\u00ac\u00ba\u0017\u00c2d\u008aQ\u00b9\u00a6\t\u00bbZ\u000e\u000fc \u00f6(,t\u0097\u0014\u0004.6B\u001a]\u0014\u00d3\u00c2};".length();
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
lbl77:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u00f2\u00d5z\u00a6\u00f2\u009d\u00f7\u00f7\u00f3\u00a3\u00db\u0097\u008d}\\\u001b";
                    var5_16 = "\u00f2\u00d5z\u00a6\u00f2\u009d\u00f7\u00f7\u00f3\u00a3\u00db\u0097\u008d}\\\u001b".length();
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
lbl90:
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
lbl103:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder104.b = var6_13;
        EnumHolder104.c = new Integer[7];
        EnumHolder104.Fade = new EnumHolder104(var11_4[4], 0);
        EnumHolder104.Hover = new EnumHolder104(var11_4[8], 1);
        EnumHolder104.Decrease = new EnumHolder104(var11_4[0], WatermarkWidget);
        EnumHolder104.Static = new EnumHolder104(var11_4[3], 3);
        EnumHolder104.Flash = new EnumHolder104(var11_4[6], 4);
        EnumHolder104.Grow = new EnumHolder104(var11_4[WatermarkWidget], 5);
        7439182485258223719L ^ var20;
        EnumHolder104.FILL = new EnumHolder104(var11_4[5], 6);
        4225900272377736900L ^ var20;
        EnumHolder104.TNT = new EnumHolder104(var11_4[7], 7);
        6530978780403270078L ^ var20;
        EnumHolder104.Pull = new EnumHolder104(var11_4[1], 8);
        EnumHolder104.p = EnumHolder104.U(var22Fixall);
        EnumHolder104.s = EnumEntriesKt.enumEntries((Enum[])EnumHolder104.p);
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x614D;
        if (c[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EnumHolder104", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder104.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder104.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EnumHolder104" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder104.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

