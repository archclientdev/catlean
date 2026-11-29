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
import net.minecraft.entity.effect.StatusEffectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil121 {
    private final int e;
    @Nullable
    private final StatusEffectInstance A;
    private static String[] s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long f;

    public ReflectionUtil121(int slot, @Nullable StatusEffectInstance effect) {
        this.e = slot;
        this.A = effect;
    }

    public final int V() {
        return this.e;
    }

    @Nullable
    public final StatusEffectInstance T() {
        return this.A;
    }

    public final int g() {
        return this.e;
    }

    @Nullable
    public final StatusEffectInstance W() {
        return this.A;
    }

    @NotNull
    public final ReflectionUtil121 j(int slot, @Nullable StatusEffectInstance effect) {
        return new ReflectionUtil121(slot, effect);
    }

    public static ReflectionUtil121 a(ReflectionUtil121 qx2, long l10, int n10, StatusEffectInstance statusEffectInstance, int n11, Object object) {
        ReflectionUtil121 qx3;
        int n12;
        block6: {
            block7: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-3053202445065992682L, (long)l10);
                try {
                    n12 = n11 & 1;
                    if (callSite != null) break block6;
                    if (n12 == 0) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = qx2.e;
            }
            n12 = n11 & WatermarkWidget;
        }
        if (n12 != 0) {
            statusEffectInstance = qx2.A;
        }
        try {
            qx3 = qx2.j(n10, statusEffectInstance);
            if (l10 > 0L && ReflectionInterop.a("A", (long)-3074846381706063815L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new String[3], (long)-3084859950761547565L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return qx3;
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x42E58DC21471L;
        long cfr_ignored_0 = 0x5116C47B6AD5DAB1L ^ l10;
        long cfr_ignoredFixall = 0x344AB3B619EF9F8BL ^ l10;
        return "ArrowData(slot=" + this.e + ", effect=" + this.A + ")";
    }

    public int hashCode() {
        int n10;
        int n11;
        int n12;
        CallSite callSite;
        int n13;
        long l10;
        block9: {
            StatusEffectInstance statusEffectInstance;
            block7: {
                block8: {
                    l10 = a ^ 0x10FBF0DF47FL;
                    n13 = Integer.hashCode(this.e);
                    callSite = ReflectionInterop.a("A", (long)-8417338918802122599L, (long)l10);
                    try {
                        try {
                            n12 = n13 * (int)f;
                            statusEffectInstance = this.A;
                            if (callSite != null) break block7;
                            if (statusEffectInstance != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n11 = 0;
                        break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                statusEffectInstance = this.A;
            }
            n11 = statusEffectInstance.hashCode();
        }
        n13 = n12 + n11;
        try {
            n10 = n13;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-8419546939194783588L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                CallSite callSite;
                block20: {
                    ReflectionUtil121 qx2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x649DD33A2F9FL;
                                        callSite = ReflectionInterop.a("A", (long)5823153544065008505L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite != null) break block16;
                                                if (object != other) break block17;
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
                                        if (callSite != null) break block18;
                                        if (object instanceof ReflectionUtil121) break block19;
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
                        qx2 = (ReflectionUtil121)object;
                        try {
                            try {
                                bl2 = this.e;
                                if (callSite != null) break block20;
                                if (bl2 == qx2.e) break block21;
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
                    bl2 = Intrinsics.areEqual(this.A, qx2.A);
                }
                try {
                    try {
                        if (callSite != null) break block22;
                        if (bl2) break block23;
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

    public static void U(String[] stringArray) {
        s = stringArray;
    }

    public static String[] q() {
        return s;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(2054216813715029157L, 6805766592116883365L, MethodHandles.lookup().lookupClass()).a(233192334723318L);
        long l10 = a ^ 0x309AE34693DL;
        d = new HashMap(13);
        ReflectionInterop.a("A", null, (long)1656515878268218142L, (long)l10);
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
        String string = "5\u0007\bx\u00b4\u00ed\u00cf!\u00b4!\u00c7\u00e7\u00ff\u008b\u00d7(\u00feQ\u0093F\u001e\u00c8H\u0094\bB\u007f\u0080N\u001f%W\u0018X\u009e\u00b2\u00f6\u00f5u^\u00bcj\u008f,o\u0081\u00f9\u009af\u00a8r\u00f4\\\u0086\fI\u0010";
        int n11 = "5\u0007\bx\u00b4\u00ed\u00cf!\u00b4!\u00c7\u00e7\u00ff\u008b\u00d7(\u00feQ\u0093F\u001e\u00c8H\u0094\bB\u007f\u0080N\u001f%W\u0018X\u009e\u00b2\u00f6\u00f5u^\u00bcj\u008f,o\u0081\u00f9\u009af\u00a8r\u00f4\\\u0086\fI\u0010".length();
        int n12 = 32;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil121.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        c = new String[WatermarkWidget];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -1682689231416566919L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2292;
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
                throw new RuntimeException("su/catlean/ReflectionUtil121", exception);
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
            ReflectionUtil121.c[n11] = ReflectionUtil121.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil121.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil121" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil121.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

