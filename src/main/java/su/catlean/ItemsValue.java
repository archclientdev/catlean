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

public final class ItemsValue {
    @NotNull
    private final List l;
    private static boolean d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;

    public ItemsValue(int a10, short a11, short a12, @NotNull List items) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(items, (String)((Object)ItemsValue.a("e", (int)13724, (long)(0x1113D9E74B2DA2E1L ^ l10))));
        this.l = items;
    }

    public /* synthetic */ uj(long l10, List list, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x1CC326299CE8L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        if ((n10 & 1) != 0) {
            list = new ArrayList();
        }
        this(n11, (short)n12, (short)n13, list);
    }

    @NotNull
    public final List m() {
        return this.l;
    }

    @NotNull
    public final List c() {
        return this.l;
    }

    @NotNull
    public final ItemsValue O(long a10, @NotNull List items) {
        long l10 = (a10 = a ^ a10) ^ 0x40D166550F5FL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(items, (String)((Object)ItemsValue.a("e", (int)10843, (long)(0x4B6186F5A0B36431L ^ a10))));
        return new ItemsValue(n10, (short)n11, (short)n12, items);
    }

    public static /* synthetic */ ItemsValue m(long l10, ItemsValue uj2, List list, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x4EC215607BFDL;
        if ((n10 & 1) != 0) {
            list = uj2.l;
        }
        return uj2.O(l11, list);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x7BB66F70629EL;
        long cfr_ignored_0 = 0xA0C75BDE44186F2L ^ l10;
        return "ItemsValue(items=" + this.l + ")";
    }

    public int hashCode() {
        return ((Object)this.l).hashCode();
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
                                long l10 = a ^ 0x536BC9251ACAL;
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
                                if (object instanceof ItemsValue) break block15;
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
                ItemsValue uj2 = (ItemsValue)object;
                try {
                    try {
                        bl2 = Intrinsics.areEqual(this.l, uj2.l);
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

    public ItemsValue(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ a;
        long l12 = l11 ^ 0x2EA9E41FD78CL;
        this(l12, null, 1, null);
    }

    public static void s(boolean bl2) {
        d = bl2;
    }

    public static boolean X() {
        return d;
    }

    public static boolean D() {
        boolean bl2 = ItemsValue.X();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ItemsValue.a(numberFormatException);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(3296528465191950230L, 3179781333389938618L, MethodHandles.lookup().lookupClass()).a(150257147854540L);
        long l10 = a ^ 0x44911B602934L;
        e = new HashMap(13);
        ReflectionInterop.a("A", (boolean)true, (long)9116503130774476900L, (long)l10);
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
        String string = "[\u0088\u0087\u0015U\u00c6I7\u00155\u00f0\u00dfQ`\u0004\u00ac$w\u00cf\u00ado(\u00fboG\u00d1Vp~\u009dF\u00f9\u0086\u00da\u009a\u00e1\u0091\u00cb\u00a3\u0086\u0010i\u001b\u00ea\u00dc\u00c2h\u00aa\u00c5\u00fb\u00a0@\u0007J|\u00e2\u00ee\u0010\u00b4\r_^6`3\u00e4$M_\u0011\u0090\u008eU\u00d3";
        int n11 = "[\u0088\u0087\u0015U\u00c6I7\u00155\u00f0\u00dfQ`\u0004\u00ac$w\u00cf\u00ado(\u00fboG\u00d1Vp~\u009dF\u00f9\u0086\u00da\u009a\u00e1\u0091\u00cb\u00a3\u0086\u0010i\u001b\u00ea\u00dc\u00c2h\u00aa\u00c5\u00fb\u00a0@\u0007J|\u00e2\u00ee\u0010\u00b4\r_^6`3\u00e4$M_\u0011\u0090\u008eU\u00d3".length();
        int n12 = 40;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ItemsValue.a(byArray3).intern();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3856;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/ItemsValue", exception);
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
            ItemsValue.c[n11] = ItemsValue.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemsValue.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemsValue" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemsValue.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

