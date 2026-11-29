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
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import su.catlean.ReflectionUtil27;
import su.catlean.KeyCombiner;

public final class ReflectionUtil64
extends ObservableProperty {
    final boolean W;
    private static final long a = KeyCombiner.a(8775237631386243744L, 8658412991552616303L, MethodHandles.lookup().lookupClass()).a(160692843776984L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil64(Object object, boolean bl2) {
        this.W = bl2;
        super(object);
    }

    protected void afterChange(KProperty property, Object oldValue, Object newValue) {
        block8: {
            long l10;
            long l11 = l10 = a ^ 0x60834EA01475L;
            long l12 = l11 ^ 0x7B798BB06574L;
            int n10 = (int)(l12 >>> 48);
            int n11 = (int)(l12 << 16 >>> 48);
            int n12 = (int)(l12 << 32 >>> 32);
            long l13 = l11 ^ 0x4302FCD12368L;
            long l14 = l11 ^ 0x300D1DA0F54DL;
            long cfr_ignored_0 = 0x73A015363A6BE205L ^ l10;
            Intrinsics.checkNotNullParameter(property, "property");
            Object object = newValue;
            Object object2 = oldValue;
            boolean bl2 = true;
            boolean bl3 = false;
            try {
                block9: {
                    try {
                        try {
                            try {
                                if (!bl2 || Intrinsics.areEqual(object2, object)) break block8;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!this.W) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignoredFixall = 0x29CF3E55437418CEL ^ l10;
                        Intrinsics.checkNotNull(object, "null cannot be cast AutoArmor non-null type kotlin.Long");
                        ReflectionUtil27.P.V((Long)object, l13);
                        if (bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                ReflectionUtil27.P.G(ReflectionUtil27.P.d((char)n10, (short)n11, n12), l14);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new HashMap(13);
        long l10 = a ^ 0x2FB0410E7A08L;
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
        String string = "\u00f3\u00e0@\u008er\u00de9\u00a3H\u00e7y\u00c9\u00c3c\u00e2\u0007\u00efxL\u009aBYN\u009d\u0002Z\u00f6\u00b1H\u00ae)G`\u0014\u0012Mh|3\u00ceV\u00a1\u00ba\\\u0002\u00dcl\u009a1\u009a54\u00e0\u00ce\u0097\u00f3\u0091\u00f1\u00abj\u0082\u00dd\u00f8H\u00ce\u0016\u00f0e\u00b1\u0098\u00d3\u0007\u00ac\u00b2r \u00c8\u00df}\u001aWJiJ\u0002\u001e\u0014\u00ee\u00bbq\u0096\u0011M\u00a0\u0014z\u00d3\u00c1\u00e0\u00d2\u00a0\u00d8\u00bd\u0096\u0088\u008d\u0089\u00c6\u00a3q\u001b\u0006\u00d3\u00bb.\u00e7\u00b5o\u00adR\u00ec_\u00db\u009c)\u009a\u000b\u0006\u00c8";
        int n11 = "\u00f3\u00e0@\u008er\u00de9\u00a3H\u00e7y\u00c9\u00c3c\u00e2\u0007\u00efxL\u009aBYN\u009d\u0002Z\u00f6\u00b1H\u00ae)G`\u0014\u0012Mh|3\u00ceV\u00a1\u00ba\\\u0002\u00dcl\u009a1\u009a54\u00e0\u00ce\u0097\u00f3\u0091\u00f1\u00abj\u0082\u00dd\u00f8H\u00ce\u0016\u00f0e\u00b1\u0098\u00d3\u0007\u00ac\u00b2r \u00c8\u00df}\u001aWJiJ\u0002\u001e\u0014\u00ee\u00bbq\u0096\u0011M\u00a0\u0014z\u00d3\u00c1\u00e0\u00d2\u00a0\u00d8\u00bd\u0096\u0088\u008d\u0089\u00c6\u00a3q\u001b\u0006\u00d3\u00bb.\u00e7\u00b5o\u00adR\u00ec_\u00db\u009c)\u009a\u000b\u0006\u00c8".length();
        int n12 = 32;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil64.a(byArray3).intern();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5993;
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
                throw new RuntimeException("su/catlean/ReflectionUtil64", exception);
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
            ReflectionUtil64.c[n11] = ReflectionUtil64.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil64.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil64" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil64.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

