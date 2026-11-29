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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;

public final class ReflectionUtil158 {
    @NotNull
    private final List i;
    private static final long a = KeyCombiner.a(8425325274003766434L, 8847834985509261115L, MethodHandles.lookup().lookupClass()).a(183446801869490L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil158(@NotNull List entities, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(entities, (String)((Object)ReflectionUtil158.a("t", (int)12282, (long)(0x50CECC3965E95621L ^ a10))));
        this.i = entities;
    }

    public /* synthetic */ vh(List list, int n10, DefaultConstructorMarker defaultConstructorMarker, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x1955CE0658B2L;
        if ((n10 & 1) != 0) {
            list = new ArrayList();
        }
        this(list, l11);
    }

    @NotNull
    public final List L() {
        return this.i;
    }

    @NotNull
    public final List v() {
        return this.i;
    }

    @NotNull
    public final ReflectionUtil158 t(long a10, @NotNull List entities) {
        long l10 = (a10 = a ^ a10) ^ 0x43187F1DBFEL;
        Intrinsics.checkNotNullParameter(entities, (String)((Object)ReflectionUtil158.a("t", (int)1511, (long)(0x3EDBCA83979DACC9L ^ a10))));
        return new ReflectionUtil158(entities, l10);
    }

    public static /* synthetic */ ReflectionUtil158 Q(ReflectionUtil158 vh2, List list, int n10, Object object, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x3CCBC012186DL;
        if ((n10 & 1) != 0) {
            list = vh2.i;
        }
        return vh2.t(l11, list);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x734938F21F44L;
        long cfr_ignored_0 = 0x2B5000455FDE466EL ^ l10;
        return "EntitiesValue(entities=" + this.i + ")";
    }

    public int hashCode() {
        return ((Object)this.i).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block16: {
            block17: {
                Object object;
                String string;
                block14: {
                    block15: {
                        block12: {
                            block13: {
                                long l10 = a ^ 0x3133C7E7A8C0L;
                                string = "[Lsu.catlean.ModuleBase;@2d23faef";
                                try {
                                    try {
                                        object = this;
                                        if (string == null) break block12;
                                        if (object != other) break block13;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return true;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            object = other;
                        }
                        try {
                            try {
                                if (string == null) break block14;
                                if (object instanceof ReflectionUtil158) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    object = other;
                }
                ReflectionUtil158 vh2 = (ReflectionUtil158)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.i, vh2.i);
                        if (string == null) break block16;
                        if (bl2) break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    public ReflectionUtil158(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x156E6C360AD1L;
        this(null, 1, null, l11);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new HashMap(13);
        long l10 = a ^ 0x6275E0227BB3L;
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
        String string = "\u00c9\u007f\u00942J\u00fc\u00c0\u00d6\u00dd\u00b8\u00ff\u00fevL\u00f3bGb\u00ffc.vp\u00bc({XK\f\u001d\u00df\u0096\u009e\u0087\u001eD?\u0015\u00b1\u001e\u00b9\u0012\u00b6\u00f0^9\u00d3\u00c2\u0095\u0080W\u00a2\u00d9$'\u008b\u00d0\u001d\u00be\u0087\t\u00bf,P\u00de\u0018=\u00c2\u00ca@\u00b7\u00fcw_\u009a\u0094\u001d\u0012\u00c9\u00bb\u00ebQ\u00bf\u00c98\u0007?\u00055g";
        int n11 = "\u00c9\u007f\u00942J\u00fc\u00c0\u00d6\u00dd\u00b8\u00ff\u00fevL\u00f3bGb\u00ffc.vp\u00bc({XK\f\u001d\u00df\u0096\u009e\u0087\u001eD?\u0015\u00b1\u001e\u00b9\u0012\u00b6\u00f0^9\u00d3\u00c2\u0095\u0080W\u00a2\u00d9$'\u008b\u00d0\u001d\u00be\u0087\t\u00bf,P\u00de\u0018=\u00c2\u00ca@\u00b7\u00fcw_\u009a\u0094\u001d\u0012\u00c9\u00bb\u00ebQ\u00bf\u00c98\u0007?\u00055g".length();
        int n12 = 24;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil158.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x67A8;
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
                throw new RuntimeException("su/catlean/ReflectionUtil158", exception);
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
            ReflectionUtil158.c[n11] = ReflectionUtil158.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil158.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil158" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil158.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

