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
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderTargets;
import su.catlean.api.IPasteable;
import su.catlean.ReflectionUtil61;
import su.catlean.gofra.Gofra;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil63 {
    private static ModuleBase[] b;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    public static final void Y(short a10, @NotNull IPasteable $this$font, int a11, char a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x5666020A7033L;
        long l13 = l11 ^ 0x2BADC99B8B03L;
        long l14 = l11 ^ 0x26629002EE38L;
        long l15 = l11 ^ 0x3E2121EEAE9L;
        long l16 = l11 ^ 0x6AC8989A5BBAL;
        long l17 = l11 ^ 0x3C6C96896C37L;
        long l18 = l11 ^ 0x5D3C8827F231L;
        long l19 = l18 >>> 32;
        int n10 = (int)(l18 << 32 >>> 32);
        long l20 = l11 ^ 0x12827387E84L;
        long l21 = l11 ^ 0x2569E8A9A12AL;
        int n11 = (int)(l21 >>> 32);
        int n12 = (int)(l21 << 32 >>> 48);
        int n13 = (int)(l21 << 48 >>> 48);
        long l22 = l11 ^ 0x1AC2A218023EL;
        long l23 = l11 ^ 0x44599EB24857L;
        int n14 = (int)(l23 >>> 56);
        int n15 = (int)(l23 << 8 >>> 32);
        int n16 = (int)(l23 << 40 >>> 40);
        Intrinsics.checkNotNullParameter($this$font, (String)((Object)ReflectionUtil63.a("l", (int)5737, (long)(0x37AD23C95B9C814EL ^ l10))));
        ReflectionUtil61.V(ReflectionUtil61.w((byte)n14, n15, 7.5f, (String)((Object)ReflectionUtil63.a("l", (int)15504, (long)(0x2628BA3AF1FAABB4L ^ l10))), n16), l15);
        ReflectionUtil61.U(ReflectionUtil61.w((byte)n14, n15, 8.0f, (String)((Object)ReflectionUtil63.a("l", (int)12219, (long)(0xFCAC5E1131E389BL ^ l10))), n16), l13);
        CallSite callSite = ReflectionInterop.a("A", (long)-3991074243561919897L, (long)l10);
        ReflectionUtil61.f(n11, n12, ReflectionUtil61.w((byte)n14, n15, 9.5f, (String)((Object)ReflectionUtil63.a("l", (int)12219, (long)(0xFCAC5E1131E389BL ^ l10))), n16), n13);
        ReflectionUtil61.C(ReflectionUtil61.w((byte)n14, n15, 6.5f, (String)((Object)ReflectionUtil63.a("l", (int)12219, (long)(0xFCAC5E1131E389BL ^ l10))), n16), l16);
        ReflectionUtil61.c(ReflectionUtil61.w((byte)n14, n15, 12.0f, (String)((Object)ReflectionUtil63.a("l", (int)18208, (long)(0x7EC5961BCEACD003L ^ l10))), n16), l22);
        CallSite callSite2 = callSite;
        try {
            ReflectionUtil61.L(l17, ReflectionUtil61.w((byte)n14, n15, 8.0f, (String)((Object)ReflectionUtil63.a("l", (int)24350, (long)(0x141F662626BB483BL ^ l10))), n16));
            ReflectionUtil61.M(ReflectionUtil61.w((byte)n14, n15, 20.0f, (String)((Object)ReflectionUtil63.a("l", (int)24350, (long)(0x141F662626BB483BL ^ l10))), n16), l12);
            ReflectionUtil61.z(l20, ReflectionUtil61.w((byte)n14, n15, 25.0f, (String)((Object)ReflectionUtil63.a("l", (int)24350, (long)(0x141F662626BB483BL ^ l10))), n16));
            ReflectionUtil61.D(ReflectionUtil61.w((byte)n14, n15, 12.0f, (String)((Object)ReflectionUtil63.a("l", (int)5248, (long)(0x2C2C9D91A69403A6L ^ l10))), n16), l19, n10);
            ReflectionUtil61.o(ReflectionUtil61.w((byte)n14, n15, 7.5f, (String)((Object)ReflectionUtil63.a("l", (int)20018, (long)(0x30D6B707168CD913L ^ l10))), n16), l14);
            Gofra.INSTANCE.plug(RenderTargets.w);
            if (ReflectionInterop.a("A", (long)-4017620890245018284L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)-4023425152290729329L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void u(ModuleBase[] k9Array) {
        b = k9Array;
    }

    public static ModuleBase[] g() {
        return b;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil63.a = KeyCombiner.a(5156841133575375509L, 545519303844815336L, MethodHandles.lookup().lookupClass()).a(267682027495172L);
                var9 = ReflectionUtil63.a ^ 116306732877189L;
                ReflectionUtil63.e = new HashMap<K, V>(13);
                ReflectionInterop.a("A", null, (long)-8694511106473746960L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[7];
                var5_4 = 0;
                var4_5 = "e\u0083\u0004\u00905\u009cKD!\u00ba\u00fd\u00bd\u00a0\u009e\u00d7\u00ce g\u00c7\u00be8_\u00a7D\u00c5\u00ca\u000b\u0016v\u0089\u00dbU\u00d9\u00b7\u00fd\u00d0a\u0092{\u0019\u00b2\u000b\u00f4\u000b\u0087\u00e3\u009b\u00bf\u001b\u0010*\u00fc\u00f4\r\u0083^\u00af\u001d\u00c8\u0088\r\u00c6\f\u0003}\u0094\u0018\u0083\u00e5\u00c4(\u0083\u00c0\u001f\u00000L\u0001\u00e4\r!\u001eJ\u0086vy\u00b1\u00033\u0084K \u00ae\u00f2\u00e9)\u001a\u00d0\u0011qL\u0013B\u00eba\u00eb:\u00fa\u00a9&\u00a94\u00c5p!c\u0019W\u00c1W\u00ed5T1";
                var6_6 = "e\u0083\u0004\u00905\u009cKD!\u00ba\u00fd\u00bd\u00a0\u009e\u00d7\u00ce g\u00c7\u00be8_\u00a7D\u00c5\u00ca\u000b\u0016v\u0089\u00dbU\u00d9\u00b7\u00fd\u00d0a\u0092{\u0019\u00b2\u000b\u00f4\u000b\u0087\u00e3\u009b\u00bf\u001b\u0010*\u00fc\u00f4\r\u0083^\u00af\u001d\u00c8\u0088\r\u00c6\f\u0003}\u0094\u0018\u0083\u00e5\u00c4(\u0083\u00c0\u001f\u00000L\u0001\u00e4\r!\u001eJ\u0086vy\u00b1\u00033\u0084K \u00ae\u00f2\u00e9)\u001a\u00d0\u0011qL\u0013B\u00eba\u00eb:\u00fa\u00a9&\u00a94\u00c5p!c\u0019W\u00c1W\u00ed5T1".length();
                var3_7 = 16;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ReflectionUtil63.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "I\u0082\u0003R\u00f7\u00c0\u00ebi{\u0007 \u008d\u00e1\u00af\u0015-\u0006d\u00a7q\u00d1P\u00f8\u009f\u00ba>i\u00e8E\u00f4\u001c\u00f7\u0010i\u0004\u0006d\u00a1\u00a0\r\u00d2v\u00c4e[/\u00bf`\u00c8";
                    var6_6 = "I\u0082\u0003R\u00f7\u00c0\u00ebi{\u0007 \u008d\u00e1\u00af\u0015-\u0006d\u00a7q\u00d1P\u00f8\u009f\u00ba>i\u00e8E\u00f4\u001c\u00f7\u0010i\u0004\u0006d\u00a1\u00a0\r\u00d2v\u00c4e[/\u00bf`\u00c8".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ReflectionUtil63.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        ReflectionUtil63.c = var7_3;
        ReflectionUtil63.d = new String[7];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5ECC;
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
                throw new RuntimeException("su/catlean/ReflectionUtil63", exception);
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
            ReflectionUtil63.d[n11] = ReflectionUtil63.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil63.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil63" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil63.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

