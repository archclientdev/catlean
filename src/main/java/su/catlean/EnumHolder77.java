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

public final class EnumHolder77
extends Enum {
    public static final EnumHolder77 FILL;
    public static final EnumHolder77 OUTLINE;
    public static final EnumHolder77 BOTH;
    private static final /* synthetic */ EnumHolder77[] o;
    private static final /* synthetic */ EnumEntries w;
    private static boolean t;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder77() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder77[] values() {
        return (EnumHolder77[])o.clone();
    }

    public static EnumHolder77 valueOf(String value) {
        return Enum.valueOf(EnumHolder77.class, value);
    }

    @NotNull
    public static EnumEntries N() {
        return w;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(8831066388034652641L, 4086380747734255626L, MethodHandles.lookup().lookupClass()).a(106514623115303L) ^ 0x5EEE1C9319E8L;
        if (ReflectionInterop.a("A", (long)6858227373668259552L, (long)l10) != false) {
            ReflectionInterop.a("A", (boolean)true, (long)6836036886538195224L, (long)l10);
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
        String string = "s`\u008f\u00c1zV\u008at\by\u008e-\u00187\u009e\n\u0081\b\u0019p\u0000?}\u0015\u0083P";
        int n11 = "s`\u008f\u00c1zV\u008at\by\u008e-\u00187\u009e\n\u0081\b\u0019p\u0000?}\u0015\u0083P".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder77.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                FILL = new EnumHolder77(stringArray[0], 0);
                OUTLINE = new EnumHolder77(stringArray[WatermarkWidget], 1);
                BOTH = new EnumHolder77(stringArray[1], WatermarkWidget);
                o = icArray = new EnumHolder77[]{EnumHolder77.FILL, EnumHolder77.OUTLINE, EnumHolder77.BOTH};
                w = EnumEntriesKt.enumEntries((Enum[])o);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void s(boolean bl2) {
        t = bl2;
    }

    public static boolean i() {
        return t;
    }

    public static boolean H() {
        boolean bl2 = EnumHolder77.i();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder77.a(numberFormatException);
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

