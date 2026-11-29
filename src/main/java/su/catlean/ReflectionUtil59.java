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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;

public final class ReflectionUtil59 {
    @NotNull
    private final String e;
    private static final long a = KeyCombiner.a(895285224571188767L, 6892870794727813095L, MethodHandles.lookup().lookupClass()).a(163356411182128L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public ReflectionUtil59(long a10, @NotNull String text) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(text, (String)((Object)ReflectionUtil59.a("l", (int)3854, (long)(0x149A651CF64B144CL ^ a10))));
        this.e = text;
    }

    @NotNull
    public final String O() {
        return this.e;
    }

    @NotNull
    public final String j() {
        return this.e;
    }

    @NotNull
    public final ReflectionUtil59 N(long a10, @NotNull String text) {
        long l10 = (a10 = a ^ a10) ^ 0x1C7C46BFADE1L;
        Intrinsics.checkNotNullParameter(text, (String)((Object)ReflectionUtil59.a("l", (int)10800, (long)(0x6B2108E09BDA970BL ^ a10))));
        return new ReflectionUtil59(l10, text);
    }

    public static /* synthetic */ ReflectionUtil59 l(ReflectionUtil59 g02, long l10, String string, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x5B1E36F57289L;
        if ((n10 & 1) != 0) {
            string = g02.e;
        }
        return g02.N(l11, string);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x25089CC84776L;
        long cfr_ignored_0 = 0x10444D96D4800CE9L ^ l10;
        return "NotationValue(text=" + this.e + ")";
    }

    public int hashCode() {
        return this.e.hashCode();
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
                                long l10 = a ^ 0x1547CB0E1423L;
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
                                if (object instanceof ReflectionUtil59) break block15;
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
                ReflectionUtil59 g02 = (ReflectionUtil59)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.e, g02.e);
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

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new HashMap(13);
        long l10 = a ^ 0x6BDF0C07C8E9L;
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
        String string = "\u008c\u00e5\u00d9w\u0013\f \u00ce\u0083N\u00e7m\u00b2U\u0014m0T\u00a3O\u00c5\u00fcn\\]\u0011g\u00f3\u00f9j?\u001f\u000e\u00b0\u009e\u00bd.\u00c7\rD\r\u001e\u00e7{M}\u00cc\u0085\u000b:\u00ce\u0083\fI\u00e9\u0099J\u0007\u00ce\u00ab\u00d9\u00ba\u00c3L\u0094\u0010\u008cA;x,T\u00d2\u0081\u00e7\u00b9\u00e5\u00e5{\u008dS\u007f";
        int n11 = "\u008c\u00e5\u00d9w\u0013\f \u00ce\u0083N\u00e7m\u00b2U\u0014m0T\u00a3O\u00c5\u00fcn\\]\u0011g\u00f3\u00f9j?\u001f\u000e\u00b0\u009e\u00bd.\u00c7\rD\r\u001e\u00e7{M}\u00cc\u0085\u000b:\u00ce\u0083\fI\u00e9\u0099J\u0007\u00ce\u00ab\u00d9\u00ba\u00c3L\u0094\u0010\u008cA;x,T\u00d2\u0081\u00e7\u00b9\u00e5\u00e5{\u008dS\u007f".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil59.a(byArray3).intern();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1CC1;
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
                throw new RuntimeException("su/catlean/ReflectionUtil59", exception);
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
            ReflectionUtil59.c[n11] = ReflectionUtil59.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil59.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil59" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil59.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

