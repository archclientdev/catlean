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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.minecraft.client.util.Window;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.Mc;

public final class ReflectionUtil74 {
    @NotNull
    public static final ReflectionUtil74 Y;
    @NotNull
    private static final ArrayDeque p;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private ReflectionUtil74() {
    }

    public final void V(@NotNull Rectangle scissor, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2B32AF00CE4BL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(scissor, (String)((Object)ReflectionUtil74.a("q", (int)1718, (long)(0x2D4A9773654FA5C3L ^ a10))));
        Window window = Mc.H((short)n10, (short)n11, n12).getWindow();
        Intrinsics.checkNotNullExpressionValue(window, (String)((Object)ReflectionUtil74.a("q", (int)6697, (long)(0x539040B13DE9395DL ^ a10))));
        Window window2 = window;
        int n13 = window2.getScaleFactor();
        int n14 = window2.getFramebufferHeight();
        float f10 = (float)MathKt.roundToInt(scissor.J() * (float)n13) - 1.0f;
        float f11 = (float)MathKt.roundToInt((float)n14 - scissor.o() * (float)n13) - 1.0f;
        float f12 = (float)MathKt.roundToInt((scissor.x() - scissor.J()) * (float)n13) + 1.0f;
        float f13 = (float)MathKt.roundToInt((scissor.o() - scissor.V()) * (float)n13) + 1.0f;
        p.addLast(new Rectangle(f10, f11, f12, f13));
    }

    @NotNull
    public final Rectangle N(long l10) {
        l10 = a ^ l10;
        Object e10 = p.removeLast();
        Intrinsics.checkNotNullExpressionValue(e10, (String)((Object)ReflectionUtil74.a("q", (int)10391, (long)(0x385F35E3CA8618D1L ^ l10))));
        return (Rectangle)e10;
    }

    @Nullable
    public final Rectangle s() {
        return (Rectangle)p.peekLast();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7812038631318028034L, 2436341118347976855L, MethodHandles.lookup().lookupClass()).a(109392190526830L);
        d = new HashMap(13);
        long l10 = a ^ 0x44E371763A6AL;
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
        String string = "t\u00b5i\u00e9\u00c2\u00bb8\u00a0\u00d3(t\u00a1\u008d\u0081\u00e6\u00eb\u0018D\u00b9Ql\u0082 ,\u00a7\u001b\u00a2\u00cd\u00bc\u0019[I\u00a3\u00e6-\u00a1\u00db\u00e1\u00db\u00c8\t \u00cf5y!\u00fabK\u0083$\u00b2\u00d8\u00ab\u00a9\u0082=\u00ec\bQ\u00bap!\u00eaQ\u000f\u00ca\u00a5\u00e1\u0094\u00aa\u00a7|y";
        int n11 = "t\u00b5i\u00e9\u00c2\u00bb8\u00a0\u00d3(t\u00a1\u008d\u0081\u00e6\u00eb\u0018D\u00b9Ql\u0082 ,\u00a7\u001b\u00a2\u00cd\u00bc\u0019[I\u00a3\u00e6-\u00a1\u00db\u00e1\u00db\u00c8\t \u00cf5y!\u00fabK\u0083$\u00b2\u00d8\u00ab\u00a9\u0082=\u00ec\bQ\u00bap!\u00eaQ\u000f\u00ca\u00a5\u00e1\u0094\u00aa\u00a7|y".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil74.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                Y = new ReflectionUtil74();
                p = new ArrayDeque();
                return;
            }
            n12 = string.charAt(n13);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1FE7;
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
                throw new RuntimeException("su/catlean/ReflectionUtil74", exception);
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
            ReflectionUtil74.c[n11] = ReflectionUtil74.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil74.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil74" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil74.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

