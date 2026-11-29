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
import su.catlean.JsonUtil45;

@Serializable
public final class DISPATCH
extends Enum {
    @NotNull
    public static final JsonUtil45 Companion;
    @NotNull
    private static final Lazy Q;
    public static final DISPATCH DISPATCH;
    public static final DISPATCH SET_ACTIVITY;
    private static final DISPATCH[] P;
    private static final EnumEntries y;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DISPATCH() {
        void var2_-1;
        void var1_-1;
    }

    public static DISPATCH[] values() {
        return (DISPATCH[])P.clone();
    }

    public static DISPATCH valueOf(String value) {
        return Enum.valueOf(DISPATCH.class, value);
    }

    @NotNull
    public static EnumEntries D() {
        return y;
    }

    private static final KSerializer w() {
        long l10 = a ^ 0x528E28D561C8L;
        long cfr_ignored_0 = 0x5297633C12BD4299L ^ l10;
        return EnumsKt.createSimpleEnumSerializer((String)"su.catlean.DISPATCH", (Enum[])DISPATCH.values());
    }

    private static final DISPATCH[] Z() {
        DISPATCH[] hdArray = new DISPATCH[]{DISPATCH, SET_ACTIVITY};
        return hdArray;
    }

    public static final Lazy L() {
        return Q;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(9090622274100861558L, 3898273562985133944L, MethodHandles.lookup().lookupClass()).a(165964312308651L);
        long l10 = a ^ 0x3FCA55C92CDFL;
        d = new HashMap(13);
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
        String string = "\u00ae\u00a3\u009a6\u0082\u00b23/7r\u00ff\u00d2\u00dd\u00bc\u00e3w`~#\u0015v\u008dS\u0017 \u00fd\u00b0\u00f92A\u0081\u00cc\f{\u008b\u00bf\u0086e_\u0002\u00ce\n\u00c5W\u00ec\f\u0096\u0005Iz\u00d74I\u0080\u00d5\u00ac\u00a8 \u00de\u00ae\u00e8\u00f6\u00bf\u00e3g\u009a\u00f9\u00bf\u00da\u000f\u0090)%R5\u00c2\u0090\u00d4 \u00e23r\u0018\u00e5\u0014N6\u00ed\u00c0w";
        int n11 = "\u00ae\u00a3\u009a6\u0082\u00b23/7r\u00ff\u00d2\u00dd\u00bc\u00e3w`~#\u0015v\u008dS\u0017 \u00fd\u00b0\u00f92A\u0081\u00cc\f{\u008b\u00bf\u0086e_\u0002\u00ce\n\u00c5W\u00ec\f\u0096\u0005Iz\u00d74I\u0080\u00d5\u00ac\u00a8 \u00de\u00ae\u00e8\u00f6\u00bf\u00e3g\u009a\u00f9\u00bf\u00da\u000f\u0090)%R5\u00c2\u0090\u00d4 \u00e23r\u0018\u00e5\u0014N6\u00ed\u00c0w".length();
        int n12 = 24;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = DISPATCH.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                long cfr_ignored_0 = 0x741FC93A6497E33BL ^ l10;
                DISPATCH = new DISPATCH("DISPATCH", 0);
                long cfr_ignoredFixall = 0x691C55186D9BE349L ^ l10;
                SET_ACTIVITY = new DISPATCH("SET_ACTIVITY", 1);
                P = DISPATCH.Z();
                y = EnumEntriesKt.enumEntries((Enum[])P);
                Companion = new JsonUtil45(null);
                Q = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, DISPATCH::w);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5FC6;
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
                throw new RuntimeException("su/catlean/DISPATCH", exception);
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
            DISPATCH.c[n11] = DISPATCH.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DISPATCH.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DISPATCH" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DISPATCH.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

