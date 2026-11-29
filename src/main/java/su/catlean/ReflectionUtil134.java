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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil42;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil134 {
    @NotNull
    public static final ReflectionUtil134 T;
    @NotNull
    private static final List q;
    private static boolean S;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private ReflectionUtil134() {
    }

    @NotNull
    public final List W() {
        return q;
    }

    @NotNull
    public final String e(@NotNull String id2, @NotNull Number minValue, long a10, @NotNull String orElse) {
        Object object;
        block21: {
            CallSite callSite;
            block20: {
                Object v122;
                block18: {
                    a10 = a ^ a10;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-6229171815460555895L, (long)a10);
                    Intrinsics.checkNotNullParameter(id2, (String)((Object)ReflectionUtil134.a("k", (int)29600, (long)(0x596B073124504C45L ^ a10))));
                    Intrinsics.checkNotNullParameter(minValue, (String)((Object)ReflectionUtil134.a("k", (int)20004, (long)(0x7F5BAADF8128F1C3L ^ a10))));
                    Intrinsics.checkNotNullParameter(orElse, (String)((Object)ReflectionUtil134.a("k", (int)1392, (long)(0x3674C34B2496BA96L ^ a10))));
                    Iterable iterable = q;
                    boolean bl2 = false;
                    callSite = callSite2;
                    block10: for (Object v122 : iterable) {
                        block11: while (true) {
                            Object var10_9;
                            Object v22 = var10_9 = v122;
                            do {
                                boolean bl3;
                                block17: {
                                    block16: {
                                        ReflectionUtil42 em2 = v22;
                                        boolean bl4 = false;
                                        bl3 = Intrinsics.areEqual(em2.y(), id2);
                                        if (callSite != false) {
                                            try {
                                                if (!bl3) break block16;
                                                bl3 = Intrinsics.areEqual(minValue, em2.b());
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (callSite == false) break block17;
                                            if (!bl3) break block16;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl3 = true;
                                        break block17;
                                    }
                                    bl3 = false;
                                }
                                if (!bl3) continue block10;
                                v122 = var10_9;
                                if (a10 <= 0L) continue block11;
                            } while (callSite == false);
                            break;
                        }
                        break block18;
                    }
                    v122 = null;
                }
                try {
                    block19: {
                        try {
                            object = v122;
                            if (object == null) break block19;
                            object = ((ReflectionUtil42)object).B();
                            if (a10 < 0L) break block20;
                            object = object;
                            if (object != null) break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    object = orElse;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                Object object2 = callSite;
                if (a10 >= 0L) {
                    if (object2 != false) break block21;
                    object2 = 4;
                }
                ReflectionInterop.a("A", (Object)new int[object2], (long)-6319412898297713673L, (long)a10);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7610583302486214885L, 1268607624270639182L, MethodHandles.lookup().lookupClass()).a(87461535126197L);
        long l10 = a ^ 0x6C73A43EEC6CL;
        d = new HashMap(13);
        ReflectionInterop.a("A", (boolean)true, (long)-6338424258574504336L, (long)l10);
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
        String string = "\u0090\u00c1\u00ae\u00c2\u00d2\u0084\u0013\u00ba^\u00bbE\u00c6\u00d8k\u00f3L\u00c4'\u00e1\u00c1\u0012\u001b}\u009a\u0010+\u0090\u00ddQy*-vk\u00dbe\u008e\u0081\u00afm\u00f2\u0010H\u00a2\u0092\u00a0\u0011\u001f\u0002d\u00d1. \u00eb\u00c0n\u00f0\u00e5";
        int n11 = "\u0090\u00c1\u00ae\u00c2\u00d2\u0084\u0013\u00ba^\u00bbE\u00c6\u00d8k\u00f3L\u00c4'\u00e1\u00c1\u0012\u001b}\u009a\u0010+\u0090\u00ddQy*-vk\u00dbe\u008e\u0081\u00afm\u00f2\u0010H\u00a2\u0092\u00a0\u0011\u001f\u0002d\u00d1. \u00eb\u00c0n\u00f0\u00e5".length();
        int n12 = 24;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil134.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                b = stringArray;
                c = new String[3];
                T = new ReflectionUtil134();
                q = new ArrayList();
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void x(boolean bl2) {
        S = bl2;
    }

    public static boolean o() {
        return S;
    }

    public static boolean N() {
        boolean bl2 = ReflectionUtil134.o();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil134.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1687;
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
                throw new RuntimeException("su/catlean/ReflectionUtil134", exception);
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
            ReflectionUtil134.c[n11] = ReflectionUtil134.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil134.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil134" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil134.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

