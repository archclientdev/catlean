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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import su.catlean.EnumHolder28;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.AutoDripstope;
import su.catlean.ReflectionInterop;
import su.catlean.Nuker;

public final class Comparator11
implements Comparator {
    private static int[] q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public final int compare(Object a10, Object b10) {
        int n10;
        float f10;
        Comparable comparable;
        long l10;
        block10: {
            BlockPos blockPos;
            long l11;
            block9: {
                float f11;
                boolean bl2;
                long l12;
                long l13;
                block8: {
                    block7: {
                        long l14 = l10 = a ^ 0x7C0FCAC4617FL;
                        l11 = l14 ^ 0x524709CC8DA6L;
                        l13 = l14 ^ 0xBA20DFA55C6L;
                        l12 = l14 ^ 0x582FB989B458L;
                        blockPos = (BlockPos)a10;
                        CallSite callSite = ReflectionInterop.a("A", (long)-4375199424876088853L, (long)l10);
                        bl2 = false;
                        try {
                            if (Nuker.o(l13, Nuker.l) != EnumHolder28.FOV) break block7;
                            f11 = AutoDripstope.X.U(blockPos, l12);
                            break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    Vec3d vec3d = blockPos.toCenterPos();
                    long cfr_ignored_0 = 0x1B6150C657325E03L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
                    f11 = MovementEngine.v.z(vec3d, l11);
                }
                blockPos = (BlockPos)b10;
                comparable = Float.valueOf(f11);
                bl2 = false;
                try {
                    if (Nuker.o(l13, Nuker.l) != EnumHolder28.FOV) break block9;
                    f10 = AutoDripstope.X.U(blockPos, l12);
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Vec3d vec3d = blockPos.toCenterPos();
            long cfr_ignoredFixall = 0x6D11C59D5CCC4B47L ^ l10;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
            f10 = MovementEngine.v.z(vec3d, l11);
        }
        try {
            n10 = ComparisonsKt.compareValues(comparable, (Comparable)Float.valueOf(f10));
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-4449152642718145140L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static void e(int[] nArray) {
        q = nArray;
    }

    public static int[] S() {
        return q;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(5749998889032311535L, 6690259586754846969L, MethodHandles.lookup().lookupClass()).a(62575530437433L);
        long l10 = a ^ 0x7CAD239D3E80L;
        d = new HashMap(13);
        ReflectionInterop.a("A", null, (long)-7080098845923591565L, (long)l10);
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
        String string = "\u00d6\u009b\u00f1 \u00ac3\u0087w\u00bf\u00d0x\u00ec\u00b8@7\u0084\u00f9\u001f\u00f4M O`V (\u00fe'<\nT\u00be\u00dc\u00ab\u0098\u00e8\u00d7\u00e4q\u00ba\bO\u0088\u0019\u007fe\u008bN!\u00f9\u009f\u0014\u00e6DOG@";
        int n11 = "\u00d6\u009b\u00f1 \u00ac3\u0087w\u00bf\u00d0x\u00ec\u00b8@7\u0084\u00f9\u001f\u00f4M O`V (\u00fe'<\nT\u00be\u00dc\u00ab\u0098\u00e8\u00d7\u00e4q\u00ba\bO\u0088\u0019\u007fe\u008bN!\u00f9\u009f\u0014\u00e6DOG@".length();
        int n12 = 24;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = Comparator11.a(byArray3).intern();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2EE1;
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
                throw new RuntimeException("su/catlean/Comparator11", exception);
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
            Comparator11.c[n11] = Comparator11.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Comparator11.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Comparator11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Comparator11.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

