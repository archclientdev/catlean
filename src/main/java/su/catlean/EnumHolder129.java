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

public final class EnumHolder129
extends Enum {
    public static final EnumHolder129 NONE;
    public static final EnumHolder129 ONLY_LETHAL;
    public static final EnumHolder129 FULL;
    private static final EnumHolder129[] k;
    private static final EnumEntries G;
    private static int p;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder129() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder129[] values() {
        return (EnumHolder129[])k.clone();
    }

    public static EnumHolder129 valueOf(String value) {
        return Enum.valueOf(EnumHolder129.class, value);
    }

    @NotNull
    public static EnumEntries Y() {
        return G;
    }

    private static final EnumHolder129[] v() {
        EnumHolder129[] ufArray = new EnumHolder129[]{NONE, ONLY_LETHAL, FULL};
        return ufArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(8877128134668464655L, 8055576069998897400L, MethodHandles.lookup().lookupClass()).a(144413621913044L) ^ 0x67B76EAEE4B5L;
        if (ReflectionInterop.a("A", (long)-124259300587999947L, (long)l10) != false) {
            ReflectionInterop.a("A", (int)33, (long)-83717446010681549L, (long)l10);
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
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "\u00e1D\u00f9\u00fa\u00dd\u00b1.\u00d1\b\u0082\u00ad\u000e\u00b4\u008a+\u0017\u00ee\u0010\u00e0(\u00f3zW\u00e0\u00bf\u00e1a\u00fbcG\u0002\u0097p\u0001";
        int n11 = "\u00e1D\u00f9\u00fa\u00dd\u00b1.\u00d1\b\u0082\u00ad\u000e\u00b4\u008a+\u0017\u00ee\u0010\u00e0(\u00f3zW\u00e0\u00bf\u00e1a\u00fbcG\u0002\u0097p\u0001".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder129.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                NONE = new EnumHolder129(stringArray[1], 0);
                ONLY_LETHAL = new EnumHolder129(stringArray[WatermarkWidget], 1);
                FULL = new EnumHolder129(stringArray[0], WatermarkWidget);
                k = EnumHolder129.v();
                G = EnumEntriesKt.enumEntries((Enum[])k);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void A(int n10) {
        p = n10;
    }

    public static int h() {
        return p;
    }

    public static int t() {
        int n10 = EnumHolder129.h();
        try {
            if (n10 == 0) {
                return 112;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder129.a(numberFormatException);
        }
        return 0;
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

