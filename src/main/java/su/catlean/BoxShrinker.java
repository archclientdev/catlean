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
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.BoxContractEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class BoxShrinker
extends ModuleBase {
    @NotNull
    public static final BoxShrinker M;
    private static boolean L;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private BoxShrinker(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1DDD12EDD537L;
        long cfr_ignored_0 = 0x6CA5BA4F37EABD29L ^ l10;
        super(l11, "box-shrinker", CategoryRegistry.e(), null, 4, null);
    }

    public final boolean i() {
        return L;
    }

    public final void J(boolean bl2) {
        L = bl2;
    }

    @Flow
    private final void h(BoxContractEvent boxContractEvent) {
        boolean bl2;
        block2: {
            long l10;
            long l11;
            block3: {
                l11 = b ^ 0x2DA0AA599B24L;
                l10 = l11 ^ 0xB148FDF6064L;
                CallSite callSite = ReflectionInterop.a("A", (long)7146001542646914688L, (long)l11);
                try {
                    bl2 = L;
                    if (callSite != false) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return;
            }
            L = true;
            Box box = Mc.f(l10).getBoundingBox().expand(-1.0E-12, 0.0, -1.0E-12);
            long cfr_ignored_0 = 0x58E4A373A5BFFDA9L ^ l11;
            Intrinsics.checkNotNullExpressionValue(box, "inflate(...)");
            boxContractEvent.setValue(box);
            bl2 = false;
        }
        L = bl2;
        boxContractEvent.cancel();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        b = KeyCombiner.a(6676768726971172120L, 8749887021614037175L, MethodHandles.lookup().lookupClass()).a(111607795894839L);
        long l10 = b ^ 0x271F19D5149EL;
        long l11 = l10 ^ 0x6C1DA337DAD5L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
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
        String[] stringArray = new String[WatermarkWidget];
        int n13 = 0;
        String string = "\u0085z\u00d6\u00d7\u00ea\u00f3m\u0099a\u00d7t2\u00f7\u00d4/\u00bcxD\u00bb\u0015:Z\u0016\u00e6\u00c4z\u00c7N\u009d\u00e2\u00ec\u00dd\u0018\u00d4\u00e3\\D\u007f\u0082\u009b\tXN\u00cf<\u00b4J7\u00af2\u00f3\u00bc5\u00fa@\u0091g";
        int n14 = "\u0085z\u00d6\u00d7\u00ea\u00f3m\u0099a\u00d7t2\u00f7\u00d4/\u00bcxD\u00bb\u0015:Z\u0016\u00e6\u00c4z\u00c7N\u009d\u00e2\u00ec\u00dd\u0018\u00d4\u00e3\\D\u007f\u0082\u009b\tXN\u00cf<\u00b4J7\u00af2\u00f3\u00bc5\u00fa@\u0091g".length();
        int n15 = 32;
        int n16 = -1;
        while (true) {
            int n17 = ++n16;
            byte[] byArray3 = cipher.doFinal(string.substring(n17, n17 + n15).getBytes("ISO-8859-1"));
            stringArray[n13++] = BoxShrinker.b(byArray3).intern();
            if ((n16 += n15) >= n14) {
                c = stringArray;
                d = new String[WatermarkWidget];
                M = new BoxShrinker(n10, (short)n11, (char)n12);
                return;
            }
            n15 = string.charAt(n16);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2A7E;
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
                throw new RuntimeException("su/catlean/BoxShrinker", exception);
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
            BoxShrinker.d[n11] = BoxShrinker.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BoxShrinker.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BoxShrinker" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BoxShrinker.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

