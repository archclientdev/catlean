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

public final class EnumHolder54
extends Enum {
    public static final EnumHolder54 FadeOut;
    public static final EnumHolder54 Size;
    public static final EnumHolder54 Otkisuli;
    public static final EnumHolder54 Insert;
    public static final EnumHolder54 Fall;
    public static final EnumHolder54 Rocket;
    public static final EnumHolder54 Roll;
    public static final EnumHolder54 Off;
    private static final EnumHolder54[] r;
    private static final EnumEntries T;
    private static String[] d;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map e;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder54() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder54[] values() {
        return (EnumHolder54[])r.clone();
    }

    public static EnumHolder54 valueOf(String value) {
        return Enum.valueOf(EnumHolder54.class, value);
    }

    @NotNull
    public static EnumEntries A() {
        return T;
    }

    private static final EnumHolder54[] W(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x50499DD3CFD9A37L ^ l10;
        EnumHolder54[] gdArray = new EnumHolder54[8];
        gdArray[0] = FadeOut;
        gdArray[1] = Size;
        gdArray[WatermarkWidget] = Otkisuli;
        gdArray[3] = Insert;
        gdArray[4] = Fall;
        gdArray[5] = Rocket;
        long cfr_ignoredFixall = 0x741744AC662C9193L ^ l10;
        gdArray[6] = Roll;
        long cfr_ignored_2 = 0x598329B52F651B37L ^ l10;
        gdArray[7] = Off;
        return gdArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block22: {
            block21: {
                block20: {
                    block19: {
                        EnumHolder54.a = KeyCombiner.a(5590435754304314947L, 6157786148408876615L, MethodHandles.lookup().lookupClass()).a(47426807811364L);
                        var20 = EnumHolder54.a ^ 31118882260493L;
                        var22Fixall = var20 ^ 49391254640266L;
                        if (ReflectionInterop.a("A", (long)7027374208402548799L, (long)var20) != null) {
                            ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)7011898639444185170L, (long)var20);
                        }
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
                        var11_4 = new String[8];
                        var17_5 = 0;
                        var16_6 = "\u0081\u00ea\u00c6\u0096\u00ee6\u00d7\u0099\b\u00c0\u00e7\u00de>0\u00d2M&\b\u0004\u00ea\u00ff\u00ff\u00d8\u001b\u00e2y\u0010z_\u00f6\u0089\u00c3\u00ff\\y\u00ab\u00b09d&\u00b7\u00b4\u00bb\b\u00d4\u00bb\rE\u00e3\u00fe\u00d4\u0099\b\u00ca\u0092\u00c8 \u00abo\u00da\u00f7";
                        var18_7 = "\u0081\u00ea\u00c6\u0096\u00ee6\u00d7\u0099\b\u00c0\u00e7\u00de>0\u00d2M&\b\u0004\u00ea\u00ff\u00ff\u00d8\u001b\u00e2y\u0010z_\u00f6\u0089\u00c3\u00ff\\y\u00ab\u00b09d&\u00b7\u00b4\u00bb\b\u00d4\u00bb\rE\u00e3\u00fe\u00d4\u0099\b\u00ca\u0092\u00c8 \u00abo\u00da\u00f7".length();
                        var15_8 = 8;
                        var14_9 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_9;
                            ReflectionUtil156 = var16_6.substring(Internal36, Internal36 + var15_8);
                            EnumHolder136 = -1;
                            break block19;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder54.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "\u008b\u00b0\u0094\u00de=_\u00d9 \b~\u0002\u00b6\u00e19FF\u0097";
                            var18_7 = "\u008b\u00b0\u0094\u00de=_\u00d9 \b~\u0002\u00b6\u00e19FF\u0097".length();
                            var15_8 = 8;
                            var14_9 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_9;
                                ReflectionUtil156 = var16_6.substring(EnumHolder137, EnumHolder137 + var15_8);
                                EnumHolder136 = 0;
                                break block19;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder54.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            break block20;
                            break;
                        }
                    }
                    var19_10 = var12_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                EnumHolder54.e = new HashMap<K, V>(13);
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
                var4_15 = "Ei\u00b1\u00be?v\u00a8\u00af\u000b\u00bd\u0014\u00e2\u0086\u00b4\u0007\u00a1\u00cbx\u0016L\u00a7\u00da\u00fa\u0084";
                var5_16 = "Ei\u00b1\u00be?v\u00a8\u00af\u000b\u00bd\u0014\u00e2\u0086\u00b4\u0007\u00a1\u00cbx\u0016L\u00a7\u00da\u00fa\u0084".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block21;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\b\u0001\u0019\u00a6\rD\u00f6\u00d8<Vy:Y/l\u00d3";
                    var5_16 = "\b\u0001\u0019\u00a6\rD\u00f6\u00d8<Vy:Y/l\u00d3".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block21;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block22;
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder54.b = var6_13;
        EnumHolder54.c = new Integer[5];
        EnumHolder54.FadeOut = new EnumHolder54(var11_4[4], 0);
        EnumHolder54.Size = new EnumHolder54(var11_4[7], 1);
        EnumHolder54.Otkisuli = new EnumHolder54(var11_4[3], WatermarkWidget);
        EnumHolder54.Insert = new EnumHolder54(var11_4[6], 3);
        EnumHolder54.Fall = new EnumHolder54(var11_4[5], 4);
        EnumHolder54.Rocket = new EnumHolder54(var11_4[0], 5);
        414736165639842022L ^ var20;
        EnumHolder54.Roll = new EnumHolder54(var11_4[WatermarkWidget], 6);
        2615032511559811035L ^ var20;
        EnumHolder54.Off = new EnumHolder54(var11_4[1], 7);
        EnumHolder54.r = EnumHolder54.W(var22Fixall);
        EnumHolder54.T = EnumEntriesKt.enumEntries((Enum[])EnumHolder54.r);
    }

    public static void q(String[] stringArray) {
        d = stringArray;
    }

    public static String[] v() {
        return d;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x37B1;
        if (c[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EnumHolder54", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder54.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder54.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EnumHolder54" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder54.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

