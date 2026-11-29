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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.GuiUtil09;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.SettingBase;

public final class ReflectionUtil09
extends GuiUtil09 {
    private static final long a = KeyCombiner.a(4658815135254039112L, 6486122536477160414L, MethodHandles.lookup().lookupClass()).a(227406009039685L);
    private static final String[] k;
    private static final String[] m;
    private static final Map n;

    public ReflectionUtil09(char a10, @NotNull SettingBase setting, int a11, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3DE6B0F63837L;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)ReflectionUtil09.b("l", (int)8547, (long)(0x79DB65CC3021C1DCL ^ l10))));
        super(setting, l11);
    }

    @Override
    public void R(int a10, byte a11, int mouseX, int a12) {
        block3: {
            int n10;
            long l10;
            block2: {
                long l11 = (long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40;
                l10 = l11 ^ 0x17C8AE906BAAL;
                CallSite callSite = ReflectionInterop.a("A", (long)6446319517039025272L, (long)l11);
                try {
                    n10 = this.q();
                    if (callSite != null) break block2;
                    if (n10 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = mouseX;
            }
            float f10 = Math.clamp(((float)n10 - this.i()) / (this.L() - 7.0f), 0.0f, 1.0f);
            this.t().v(MathKt.roundToInt((float)this.U(l10).getFirst() + (float)(this.U(l10).getLast() - this.U(l10).getFirst()) * f10));
        }
    }

    @Override
    public float D(long l10) {
        long l11 = l10 ^ 0x4BB0459A7F5BL;
        return Math.clamp(((float)((Number)this.t().B()).intValue() - (float)this.U(l11).getFirst()) / (float)(this.U(l11).getLast() - this.U(l11).getFirst()), 0.0f, 1.0f);
    }

    @NotNull
    public Integer u(long a10, @NotNull String value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(value, (String)((Object)ReflectionUtil09.b("l", (int)29640, (long)(0x47136E2786FAE6FFL ^ a10))));
        return Integer.parseInt(value);
    }

    @NotNull
    public Integer m(long a10, int current, int step) {
        long l10 = (a10 = a ^ a10) ^ 0x61320E19BB04L;
        return RangesKt.coerceIn(current + step, this.U(l10).getFirst(), this.U(l10).getLast());
    }

    @Override
    public void e() {
        this.s(false);
    }

    @Override
    public Number z(String value, int a10, byte a11, int a12) {
        long l10 = (long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40;
        long l11 = l10 ^ 0x6FC90B6D7041L;
        return this.u(l11, value);
    }

    @Override
    public Number T(long a10, Number current, int step) {
        long l10 = a10 ^ 0x6AB522B3CB8CL;
        return this.m(l10, current.intValue(), step);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = new HashMap(13);
        long l10 = a ^ 0x19124DD93908L;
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
        String[] stringArray = new String[WatermarkWidget];
        int n10 = 0;
        String string = "-\u0010\u00f8\u00f8F\u00aa\u001a\u00ab,D\u009d\u00f9hW^\u0082\u0010\u008a\u0094\u00f9\u0082/\u00b5U\u00ad\u0004\u00b8\u00edW\u00f4{\u00ff\u008b";
        int n11 = "-\u0010\u00f8\u00f8F\u00aa\u001a\u00ab,D\u009d\u00f9hW^\u0082\u0010\u008a\u0094\u00f9\u0082/\u00b5U\u00ad\u0004\u00b8\u00edW\u00f4{\u00ff\u008b".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil09.c(byArray3).intern();
            if ((n13 += n12) >= n11) {
                k = stringArray;
                m = new String[WatermarkWidget];
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x61EB;
        if (m[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])n.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil09", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = k[n11].getBytes("ISO-8859-1");
            ReflectionUtil09.m[n11] = ReflectionUtil09.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil09.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil09.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

