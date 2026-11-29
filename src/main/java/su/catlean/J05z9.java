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
import su.catlean.ReflectionInterop;

public final class J05z9 {
    @NotNull
    private final List L;
    private static String u;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    public J05z9(short a10, int a11, @NotNull List blocks, char a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(blocks, (String)((Object)J05z9.a("t", (int)30772, (long)(0xC50B8898597819L ^ l10))));
        this.L = blocks;
    }

    public /* synthetic */ kq(List list, byte by2, int n10, int n11, DefaultConstructorMarker defaultConstructorMarker, int n12) {
        long l10 = ((long)by2 << 56 | (long)n11 << 32 >>> 8 | (long)n12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x5456D216953EL;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 32);
        int n15 = (int)(l11 << 48 >>> 48);
        if ((n10 & 1) != 0) {
            list = new ArrayList();
        }
        this((short)n13, n14, list, (char)n15);
    }

    @NotNull
    public final List G() {
        return this.L;
    }

    @NotNull
    public final List Z() {
        return this.L;
    }

    @NotNull
    public final J05z9 V(long a10, @NotNull List blocks) {
        long l10 = (a10 = a ^ a10) ^ 0x2AF0C4C2D98DL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(blocks, (String)((Object)J05z9.a("t", (int)25534, (long)(0x319CC5381DAA22A0L ^ a10))));
        return new J05z9((short)n10, n11, blocks, (char)n12);
    }

    public static /* synthetic */ J05z9 y(J05z9 kq2, List list, int n10, long l10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x70D1FD2919EDL;
        if ((n10 & 1) != 0) {
            list = kq2.L;
        }
        return kq2.V(l11, list);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x10B46AFB3160L;
        long cfr_ignored_0 = 0x62F3EF6B4A67E5DDL ^ l10;
        return "BlocksValue(blocks=" + this.L + ")";
    }

    public int hashCode() {
        return ((Object)this.L).hashCode();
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
                                long l10 = a ^ 0x2EDD50C2E713L;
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
                                if (object instanceof J05z9) break block15;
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
                J05z9 kq2 = (J05z9)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.L, kq2.L);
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

    public J05z9(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x1CAD45EA1E91L;
        int n10 = (int)(l11 >>> 56);
        int n11 = (int)(l11 << 8 >>> 32);
        int n12 = (int)(l11 << 40 >>> 40);
        this(null, (byte)n10, 1, n11, null, n12);
    }

    public static void w(String string) {
        u = string;
    }

    public static String J() {
        return u;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(1927650165544605475L, 5542969336102391968L, MethodHandles.lookup().lookupClass()).a(132229697708599L);
        long l10 = a ^ 0x774084DF12A5L;
        d = new HashMap(13);
        ReflectionInterop.a("A", "J05z9", (long)824884966729019524L, (long)l10);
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
        String string = "\u0014_\u00e6\u0015\u001d\u00b0\u0091y\u000e\u00da0\u00d9\u00da\u0015\u00c0.\u0010mS\u0004@\u00e3M\u00dd\u0000\u0002*pu\u00ae:\u0015\u00bf(?\u0012\u00a1bu\u000e\u00c6\u008d\u00e6\u00e8\u0081[wDUA\u0089\u009b\u00bb\u00b6\u00db\u00bfdB\u0016\b\u00a8\u00db3\u009a\u00dc@;\u00a0B\u00ee\u00d1\u00be\u00af\u00e9";
        int n11 = "\u0014_\u00e6\u0015\u001d\u00b0\u0091y\u000e\u00da0\u00d9\u00da\u0015\u00c0.\u0010mS\u0004@\u00e3M\u00dd\u0000\u0002*pu\u00ae:\u0015\u00bf(?\u0012\u00a1bu\u000e\u00c6\u008d\u00e6\u00e8\u0081[wDUA\u0089\u009b\u00bb\u00b6\u00db\u00bfdB\u0016\b\u00a8\u00db3\u009a\u00dc@;\u00a0B\u00ee\u00d1\u00be\u00af\u00e9".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = J05z9.a(byArray3).intern();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6179;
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
                throw new RuntimeException("su/catlean/J05z9", exception);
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
            J05z9.c[n11] = J05z9.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = J05z9.a(n10, l10);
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
            throw new RuntimeException("su/catlean/J05z9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(J05z9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

