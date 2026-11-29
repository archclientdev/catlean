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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil56;

@Serializable
public final class ERROR
extends Enum {
    @NotNull
    public static final JsonUtil56 Companion;
    @NotNull
    private static final Lazy J;
    public static final ERROR ERROR;
    public static final ERROR READY;
    private static final ERROR[] b;
    private static final EnumEntries G;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ERROR() {
        void var2_-1;
        void var1_-1;
    }

    public static ERROR[] values() {
        return (ERROR[])b.clone();
    }

    public static ERROR valueOf(String value) {
        return Enum.valueOf(ERROR.class, value);
    }

    @NotNull
    public static EnumEntries R() {
        return G;
    }

    private static final KSerializer c() {
        long l10 = a ^ 0x440538CC856CL;
        long cfr_ignored_0 = 0x14D5D2E1B1A530D1L ^ l10;
        return EnumsKt.createSimpleEnumSerializer((String)"su.catlean.ERROR", (Enum[])ERROR.values());
    }

    private static final ERROR[] S() {
        ERROR[] fqArray = new ERROR[]{ERROR, READY};
        return fqArray;
    }

    public static final Lazy s() {
        return J;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(4001443230023687359L, 6679082232882373393L, MethodHandles.lookup().lookupClass()).a(89810954541755L);
        long l10 = a ^ 0x15F409A4FF7CL;
        e = new HashMap(13);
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
        String string = "\u00c1O\u00fc\u00b0\u000e\u0002p\u00e5y5\u00f1\u00dd\u0081\u0093\u00c5$ \u008b\u00a2\u00e3)\u00d9*\u0084m%\u00db\u00fcL\u00aa\u00d8\u00cfE\u00d6\u001dD=\u0095\u00a5\u00b3\u0086\u00f9\u00d1\u00fe\u00e6\u00b4T\u00d9o\u0010\u0081\u00dbs\u00c6\u00e7KAXbN\u00a8\u008d\u00ba!\u00b5\u00c3";
        int n11 = "\u00c1O\u00fc\u00b0\u000e\u0002p\u00e5y5\u00f1\u00dd\u0081\u0093\u00c5$ \u008b\u00a2\u00e3)\u00d9*\u0084m%\u00db\u00fcL\u00aa\u00d8\u00cfE\u00d6\u001dD=\u0095\u00a5\u00b3\u0086\u00f9\u00d1\u00fe\u00e6\u00b4T\u00d9o\u0010\u0081\u00dbs\u00c6\u00e7KAXbN\u00a8\u008d\u00ba!\u00b5\u00c3".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ERROR.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                c = stringArray;
                d = new String[3];
                long cfr_ignored_0 = 0x4B16A783D672901FL ^ l10;
                ERROR = new ERROR("ERROR", 0);
                long cfr_ignoredFixall = 0x2B219755F1C066C5L ^ l10;
                READY = new ERROR("READY", 1);
                b = ERROR.S();
                G = EnumEntriesKt.enumEntries((Enum[])b);
                Companion = new JsonUtil56(null);
                J = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ERROR::c);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x78EC;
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
                throw new RuntimeException("su/catlean/ERROR", exception);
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
            ERROR.d[n11] = ERROR.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ERROR.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ERROR" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ERROR.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

