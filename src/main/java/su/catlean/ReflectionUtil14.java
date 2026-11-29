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
import java.math.BigDecimal;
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
import org.jetbrains.annotations.NotNull;
import su.catlean.GuiUtil09;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.SettingBase;

public final class ReflectionUtil14
extends GuiUtil09 {
    private static final long a = KeyCombiner.a(6939439189817797020L, 8033754898588436659L, MethodHandles.lookup().lookupClass()).a(247230728965202L);
    private static final String[] k;
    private static final String[] m;
    private static final Map n;

    public ReflectionUtil14(long a10, @NotNull SettingBase setting) {
        long l10 = (a10 = a ^ a10) ^ 0x6311869E499EL;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)ReflectionUtil14.b("t", (int)2685, (long)(0x32250B60D1120F21L ^ a10))));
        super(setting, l10);
    }

    @Override
    public void R(int a10, byte a11, int mouseX, int a12) {
        block7: {
            float f10;
            float f11;
            block8: {
                block9: {
                    int n10;
                    CallSite callSite;
                    int n11;
                    int n12;
                    int n13;
                    block6: {
                        long l10 = (long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40;
                        long l11 = l10 ^ 0x32401B452B71L;
                        n13 = (int)(l11 >>> 32);
                        n12 = (int)(l11 << 32 >>> 48);
                        n11 = (int)(l11 << 48 >>> 48);
                        callSite = ReflectionInterop.a("A", (long)6446319517039025272L, (long)l10);
                        try {
                            n10 = this.q();
                            if (callSite != null) break block6;
                            if (n10 == 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = mouseX;
                    }
                    float f12 = Math.clamp(((float)n10 - this.i()) / (this.L() - 7.0f), 0.0f, 1.0f);
                    f11 = ((Number)this.T(n13, (short)n12, (char)n11).getStart()).floatValue() + (((Number)this.T(n13, (short)n12, (char)n11).getEndInclusive()).floatValue() - ((Number)this.T(n13, (short)n12, (char)n11).getStart()).floatValue()) * f12;
                    try {
                        try {
                            f10 = ((Number)this.T(n13, (short)n12, (char)n11).getEndInclusive()).floatValue();
                            if (callSite != null) break block8;
                            if (!(f10 > 1.0f)) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f10 = 10.0f;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f10 = 100.0f;
            }
            float f13 = f10;
            this.t().v(Float.valueOf((float)MathKt.roundToInt(f11 * f13) / f13));
        }
    }

    @Override
    public float D(long l10) {
        long l11 = l10 ^ 0x6E38F04F3F80L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return Math.clamp((((Number)this.t().B()).floatValue() - ((Number)this.T(n10, (short)n11, (char)n12).getStart()).floatValue()) / (((Number)this.T(n10, (short)n11, (char)n12).getEndInclusive()).floatValue() - ((Number)this.T(n10, (short)n11, (char)n12).getStart()).floatValue()), 0.0f, 1.0f);
    }

    @NotNull
    public Float L(@NotNull String value, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(value, (String)((Object)ReflectionUtil14.b("t", (int)32052, (long)(0x64A19899C0C1002BL ^ a10))));
        return Float.valueOf(Float.parseFloat(value));
    }

    @Override
    public void e() {
        this.s(false);
    }

    @NotNull
    public Float E(float current, int step) {
        return Float.valueOf(new BigDecimal(String.valueOf((double)step * 0.1)).add(new BigDecimal(String.valueOf(((Number)this.t().B()).floatValue()))).floatValue());
    }

    @Override
    public Number z(String value, int a10, byte a11, int a12) {
        long l10 = (long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40;
        long l11 = l10 ^ 0x74634DDF47E8L;
        return this.L(value, l11);
    }

    @Override
    public Number T(long a10, Number current, int step) {
        return this.E(current.floatValue(), step);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        n = new HashMap(13);
        long l10 = a ^ 0x231B01647358L;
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
        String string = "\u0090\u0091,*\u00be\u001a\u00fc\u00af\u001d+L\u009f\u009d$\u00a4I\u0010`\u000ea\u00dc\u00ebY\u0012\u00a6\u00b6\u00b3\\N8\u00e7\u00c4\u000f";
        int n11 = "\u0090\u0091,*\u00be\u001a\u00fc\u00af\u001d+L\u009f\u009d$\u00a4I\u0010`\u000ea\u00dc\u00ebY\u0012\u00a6\u00b6\u00b3\\N8\u00e7\u00c4\u000f".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil14.c(byArray3).intern();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x75A1;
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
                throw new RuntimeException("su/catlean/ReflectionUtil14", exception);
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
            ReflectionUtil14.m[n11] = ReflectionUtil14.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil14.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil14.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

