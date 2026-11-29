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
import su.catlean.KeyCombiner;
import su.catlean.NameTags;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder125;
import su.catlean.ApiClient;

public final class ReflectionUtil62
implements Runnable {
    final int r;
    private static final long a = KeyCombiner.a(2103139651236568213L, 1277174013594183236L, MethodHandles.lookup().lookupClass()).a(97933208221107L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil62(int $delay) {
        this.r = $delay;
    }

    @Override
    public final void run() {
        block6: {
            Object object;
            ApiClient xx2;
            long l10;
            block8: {
                long l11;
                block7: {
                    long l12 = l11 = a ^ 0x79D9F05BF1D4L;
                    long l13 = l12 ^ 0x583C310BE28CL;
                    int n10 = (int)(l13 >>> 48);
                    int n11 = (int)(l13 << 16 >>> 32);
                    int n12 = (int)(l13 << 48 >>> 48);
                    long l14 = l12 ^ 0x1BB867396F78L;
                    int n13 = (int)(l14 >>> 48);
                    int n14 = (int)(l14 << 16 >>> 48);
                    int n15 = (int)(l14 << 32 >>> 32);
                    l10 = l12 ^ 0x2B91A6234B71L;
                    long l15 = l12 ^ 0x6782D1DF404L;
                    int n16 = (int)(l15 >>> 48);
                    int n17 = (int)(l15 << 16 >>> 32);
                    int n18 = (int)(l15 << 48 >>> 48);
                    CallSite callSite = ReflectionInterop.a("A", (long)2039475589397394872L, (long)l11);
                    Thread.sleep(this.r);
                    CallSite callSite2 = callSite;
                    boolean bl2 = false;
                    try {
                        try {
                            try {
                                if (callSite2 != null || NameTags.t.J((short)n10, n11, (char)n12) == EnumHolder125.OFF) break block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            xx2 = ApiClient.l;
                            if (NameTags.t.J((short)n10, n11, (char)n12) != EnumHolder125.ON) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignored_0 = 0x68039535C7AC3E5L ^ l11;
                        object = ApiClient.q((char)n16, ApiClient.l, n17, n18, Mc.H((short)n13, (short)n14, n15).getSession().getUsername() + "1f");
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                long cfr_ignoredFixall = 0x3BEEF3DDA027EC1AL ^ l11;
                object = "anonim_" + ApiClient.V();
            }
            xx2.F(l10, (String)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new HashMap(13);
        long l10 = a ^ 0x65305874CC24L;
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
        String string = "t\u00dd\u00f3\u00a9-T\u00a0\u0080\u00982\u00dcqJt\u00a2G\u0010o\u00c5\u0013\u00d6\u00eb\r/\u0082\u00fe\u008a\u00e3\u00ff\u00f6~\u00e8\u00e7";
        int n11 = "t\u00dd\u00f3\u00a9-T\u00a0\u0080\u00982\u00dcqJt\u00a2G\u0010o\u00c5\u0013\u00d6\u00eb\r/\u0082\u00fe\u008a\u00e3\u00ff\u00f6~\u00e8\u00e7".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil62.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[WatermarkWidget];
                return;
            }
            n12 = string.charAt(n13);
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x76D;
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
                throw new RuntimeException("su/catlean/ReflectionUtil62", exception);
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
            ReflectionUtil62.c[n11] = ReflectionUtil62.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil62.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil62" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil62.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

