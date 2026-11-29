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

import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EnumHolder153
extends Enum {
    public static final EnumHolder153 Timer;
    public static final EnumHolder153 Motion;
    private static final EnumHolder153[] A;
    private static final EnumEntries e;
    private static boolean G;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder153() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder153[] values() {
        return (EnumHolder153[])A.clone();
    }

    public static EnumHolder153 valueOf(String value) {
        return Enum.valueOf(EnumHolder153.class, value);
    }

    @NotNull
    public static EnumEntries d() {
        return e;
    }

    private static final EnumHolder153[] a() {
        EnumHolder153[] xvArray = new EnumHolder153[]{Timer, Motion};
        return xvArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(8892344888017924147L, 1252031736996825587L, MethodHandles.lookup().lookupClass()).a(196872766502827L) ^ 0x73151F65DCF5L;
        if (ReflectionInterop.a("A", (long)-949454978303584442L, (long)l10) != false) {
            ReflectionInterop.a("A", (boolean)true, (long)-961200101085307200L, (long)l10);
        }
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
        String string = "=b?\u00c3\u00d0\u00eb\u0081\u00eb\b{b\u00d1\u008a\u0098s\u00eb\u001d";
        int n11 = "=b?\u00c3\u00d0\u00eb\u0081\u00eb\b{b\u00d1\u008a\u0098s\u00eb\u001d".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder153.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Timer = new EnumHolder153(stringArray[1], 0);
                Motion = new EnumHolder153(stringArray[0], 1);
                A = EnumHolder153.a();
                e = EnumEntriesKt.enumEntries((Enum[])A);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void V(boolean bl2) {
        G = bl2;
    }

    public static boolean W() {
        return G;
    }

    public static boolean j() {
        boolean bl2 = EnumHolder153.W();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder153.a(numberFormatException);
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
}

