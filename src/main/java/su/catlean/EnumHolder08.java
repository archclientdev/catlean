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

public final class EnumHolder08
extends Enum {
    public static final EnumHolder08 REPEAT;
    public static final EnumHolder08 OFF;
    public static final EnumHolder08 NONE;
    private static final EnumHolder08[] I;
    private static final EnumEntries F;
    private static int K;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder08() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder08[] values() {
        return (EnumHolder08[])I.clone();
    }

    public static EnumHolder08 valueOf(String value) {
        return Enum.valueOf(EnumHolder08.class, value);
    }

    @NotNull
    public static EnumEntries A() {
        return F;
    }

    private static final EnumHolder08[] X() {
        EnumHolder08[] aoArray = new EnumHolder08[]{REPEAT, OFF, NONE};
        return aoArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(4319568046608458117L, 5104896716005415866L, MethodHandles.lookup().lookupClass()).a(46567210402017L) ^ 0x3BFD3873AF2EL;
        if (ReflectionInterop.a("A", (long)2427389325403745646L, (long)l10) != false) {
            ReflectionInterop.a("A", (int)33, (long)2398010273422678563L, (long)l10);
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
        String string = "=a'\\\u00b3\u009e|\u00ea\b\u00fd\u009a\u00fbA\u009bni\u00c5\b\u00b5\u00d1\u00b5\u00ae\u000b\u00a8\u00db\u00e2";
        int n11 = "=a'\\\u00b3\u009e|\u00ea\b\u00fd\u009a\u00fbA\u009bni\u00c5\b\u00b5\u00d1\u00b5\u00ae\u000b\u00a8\u00db\u00e2".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder08.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                REPEAT = new EnumHolder08(stringArray[WatermarkWidget], 0);
                OFF = new EnumHolder08(stringArray[0], 1);
                NONE = new EnumHolder08(stringArray[1], WatermarkWidget);
                I = EnumHolder08.X();
                F = EnumEntriesKt.enumEntries((Enum[])I);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void h(int n10) {
        K = n10;
    }

    public static int f() {
        return K;
    }

    public static int o() {
        int n10 = EnumHolder08.f();
        try {
            if (n10 == 0) {
                return 8;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder08.a(numberFormatException);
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

