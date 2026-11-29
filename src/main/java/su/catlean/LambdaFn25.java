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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;

public class LambdaFn25 {
    @NotNull
    private final Rotation T;
    private final int Z;
    @NotNull
    private Function0 d;
    private static String D;
    private static final long c;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long k;

    public LambdaFn25(long a10, @NotNull Rotation rotation, int priority, @NotNull Function0 action) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(rotation, (String)((Object)LambdaFn25.a("a", (int)13447, (long)(0x6727A885D385FED4L ^ a10))));
        Intrinsics.checkNotNullParameter(action, (String)((Object)LambdaFn25.a("a", (int)14811, (long)(0x770FED1E5DD0738BL ^ a10))));
        this.T = rotation;
        this.Z = priority;
        this.d = action;
    }

    public /* synthetic */ rx(char c10, Rotation qq2, int n10, char c11, int n11, Function0 function0, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x14ABB2B14FA0L;
        if ((n12 & WatermarkWidget) != 0) {
            n10 = (int)k;
        }
        this(l11, qq2, n10, function0);
    }

    @NotNull
    public final Rotation B() {
        return this.T;
    }

    public final int W() {
        return this.Z;
    }

    @NotNull
    public final Function0 D() {
        return this.d;
    }

    public final void L(long a10, @NotNull Function0 function0) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(function0, (String)((Object)LambdaFn25.a("a", (int)18305, (long)(0x5D4B9EE66B9B4383L ^ a10))));
        this.d = function0;
    }

    public static void l(String string) {
        D = string;
    }

    public static String A() {
        return D;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = KeyCombiner.a(2924395165591200069L, 1138364257928044596L, MethodHandles.lookup().lookupClass()).a(147416728622204L);
        long l10 = c ^ 0x5C929CE37BE4L;
        g = new HashMap(13);
        ReflectionInterop.a("A", "y8vK8", (long)6042517779552856913L, (long)l10);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "\u00b3\u00f6\u00c6\"#'x\u001b\u007f,\u00f9l\u00fc\u00a1\u00e5\u001c\u0010\u0016\u00b7\u009f\u001d\u00e2\u00f7\u00d0^\u009c\u00db\u0016\u00c7\u00c8\u00eb.\u0001\u0018%\u0086\u00d8\u00ed\u008a(\u00eb\u00010>o\u00a4Nd\u00a9\u00fag /\u0007\u008c\u00c7\f<";
        int n11 = "\u00b3\u00f6\u00c6\"#'x\u001b\u007f,\u00f9l\u00fc\u00a1\u00e5\u001c\u0010\u0016\u00b7\u009f\u001d\u00e2\u00f7\u00d0^\u009c\u00db\u0016\u00c7\u00c8\u00eb.\u0001\u0018%\u0086\u00d8\u00ed\u008a(\u00eb\u00010>o\u00a4Nd\u00a9\u00fag /\u0007\u008c\u00c7\f<".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = LambdaFn25.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        e = stringArray;
        f = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = 7687507448006516191L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                k = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x54BF;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn25", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            LambdaFn25.f[n11] = LambdaFn25.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn25.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn25" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn25.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

