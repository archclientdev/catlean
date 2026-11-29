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
import su.catlean.ReflectionInterop;

public final class EnumHolder66
extends Enum {
    public static final EnumHolder66 VANILLA;
    public static final EnumHolder66 NCP;
    public static final EnumHolder66 GRIM;
    public static final EnumHolder66 MATRIX;
    public static final EnumHolder66 GRIM_V3;
    public static final EnumHolder66 GRIM_2;
    public static final EnumHolder66 GRIM_3;
    private static final EnumHolder66[] x;
    private static final EnumEntries T;
    private static String[] Y;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder66() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder66[] values() {
        return (EnumHolder66[])x.clone();
    }

    public static EnumHolder66 valueOf(String value) {
        return Enum.valueOf(EnumHolder66.class, value);
    }

    @NotNull
    public static EnumEntries o() {
        return T;
    }

    private static final EnumHolder66[] s(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        long cfr_ignored_0 = 0x7817BCE06E72CB39L ^ l10;
        EnumHolder66[] hgArray = new EnumHolder66[7];
        hgArray[0] = VANILLA;
        hgArray[1] = NCP;
        hgArray[WatermarkWidget] = GRIM;
        hgArray[3] = MATRIX;
        hgArray[4] = GRIM_V3;
        hgArray[5] = GRIM_2;
        long cfr_ignoredFixall = 0x4C6BF00BBF8DB531L ^ l10;
        hgArray[6] = GRIM_3;
        return hgArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        EnumHolder66.a = KeyCombiner.a(2408293433469235945L, 1228285346870731912L, MethodHandles.lookup().lookupClass()).a(50159527207881L);
                        var20 = EnumHolder66.a ^ 17761949055094L;
                        EnumHolder135 = var20 ^ 31889354340990L;
                        var22Fixall = (int)(EnumHolder135 >>> 48);
                        var23_2 = (int)(EnumHolder135 << 16 >>> 48);
                        var24_3 = (int)(EnumHolder135 << 32 >>> 32);
                        if (ReflectionInterop.a("A", (long)-1918365452494244692L, (long)var20) != null) {
                            ReflectionInterop.a("A", (Object)new String[4], (long)-1894454037722978777L, (long)var20);
                        }
                        var12_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var13_5 = 1; var13_5 < 8; ++var13_5) {
                            Internal36 = Internal36;
                            Internal36[var13_5] = (byte)(var20 << var13_5 * 8 >>> 56);
                        }
                        var12_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var11_6 = new String[7];
                        var17_7 = 0;
                        var16_8 = "\u0088\u00e4\u00f5\u00ef\u0016\u0094\u0080$\b\u001d\u008d\f\u00ed\"\u0084\u00f6\u00f7\b\u00a1P\u009a\u00fc\u00ce\u00d7c\u0088\bv\u007fw\u00c0\u00a1\u00f0\u00f0\u00c2\b\u00e5t\u00cbl\f\u007f\u009d\u00f1";
                        var18_9 = "\u0088\u00e4\u00f5\u00ef\u0016\u0094\u0080$\b\u001d\u008d\f\u00ed\"\u0084\u00f6\u00f7\b\u00a1P\u009a\u00fc\u00ce\u00d7c\u0088\bv\u007fw\u00c0\u00a1\u00f0\u00f0\u00c2\b\u00e5t\u00cbl\f\u007f\u009d\u00f1".length();
                        var15_10 = 8;
                        var14_11 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var14_11;
                            EnumHolder136 = var16_8.substring(ReflectionUtil156, ReflectionUtil156 + var15_10);
                            EnumHolder137 = -1;
                            break block14;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var11_6[var17_7++] = EnumHolder66.a(var19_12).intern();
                            if ((var14_11 += var15_10) < var18_9) {
                                var15_10 = var16_8.charAt(var14_11);
                                ** continue;
                            }
                            var16_8 = ".WB\u0096Y\u0007\u00d6*\bJ\u00b5\u00a7\u008c\u00e6o*\u00e2";
                            var18_9 = ".WB\u0096Y\u0007\u00d6*\bJ\u00b5\u00a7\u008c\u00e6o*\u00e2".length();
                            var15_10 = 8;
                            var14_11 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var14_11;
                                EnumHolder136 = var16_8.substring(ReflectionUtil157, ReflectionUtil157 + var15_10);
                                EnumHolder137 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var11_6[var17_7++] = EnumHolder66.a(var19_12).intern();
                            if ((var14_11 += var15_10) < var18_9) {
                                var15_10 = var16_8.charAt(var14_11);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var19_12 = var12_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                EnumHolder66.d = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[3];
                var3_16 = 0;
                var4_17 = "\n\u00ea\u00c41\u00a2,\u001akMl\u00ef1j\u00aa\u00a1\u00b2\u009bR\u008d`\u00ff|J\u0096";
                var5_18 = "\n\u00ea\u00c41\u00a2,\u001akMl\u00ef1j\u00aa\u00a1\u00b2\u009bR\u008d`\u00ff|J\u0096".length();
                var2_19 = 0;
                while (true) {
                    break block16;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    var6_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block17;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v11 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        EnumHolder66.b = var6_15;
        EnumHolder66.c = new Integer[3];
        EnumHolder66.VANILLA = new EnumHolder66(var11_6[4], 0);
        EnumHolder66.NCP = new EnumHolder66(var11_6[3], 1);
        EnumHolder66.GRIM = new EnumHolder66(var11_6[5], WatermarkWidget);
        EnumHolder66.MATRIX = new EnumHolder66(var11_6[6], 3);
        EnumHolder66.GRIM_V3 = new EnumHolder66(var11_6[1], 4);
        EnumHolder66.GRIM_2 = new EnumHolder66(var11_6[0], 5);
        7238157058687828289L ^ var20;
        EnumHolder66.GRIM_3 = new EnumHolder66(var11_6[WatermarkWidget], 6);
        EnumHolder66.x = EnumHolder66.s((short)var22Fixall, (short)var23_2, var24_3);
        EnumHolder66.T = EnumEntriesKt.enumEntries((Enum[])EnumHolder66.x);
    }

    public static void g(String[] stringArray) {
        Y = stringArray;
    }

    public static String[] c() {
        return Y;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x41EE;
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
                throw new RuntimeException("su/catlean/EnumHolder66", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder66.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder66.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EnumHolder66" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder66.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

