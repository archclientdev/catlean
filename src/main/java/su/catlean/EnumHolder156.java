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

public final class EnumHolder156
extends Enum {
    public static final EnumHolder156 CENTER;
    public static final EnumHolder156 LEFT;
    private static final EnumHolder156[] i;
    private static final EnumEntries M;
    private static boolean k;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder156() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder156[] values() {
        return (EnumHolder156[])i.clone();
    }

    public static EnumHolder156 valueOf(String value) {
        return Enum.valueOf(EnumHolder156.class, value);
    }

    @NotNull
    public static EnumEntries S() {
        return M;
    }

    private static final EnumHolder156[] H() {
        EnumHolder156[] z5Array = new EnumHolder156[]{CENTER, LEFT};
        return z5Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(6938707809935245631L, 1631996839140206074L, MethodHandles.lookup().lookupClass()).a(199991007760296L) ^ 0x41D32ECCB257L;
        if (ReflectionInterop.a("A", (long)3717407205427408725L, (long)l10) == false) {
            ReflectionInterop.a("A", (boolean)true, (long)3728247875437707875L, (long)l10);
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
        String string = "\u00a7\u008bM\u00da\u00d3\u00b1C\u0004\b\u00e8\u009f\u00a6\u0087\u001a\u00f2\u009bT";
        int n11 = "\u00a7\u008bM\u00da\u00d3\u00b1C\u0004\b\u00e8\u009f\u00a6\u0087\u001a\u00f2\u009bT".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder156.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                CENTER = new EnumHolder156(stringArray[0], 0);
                LEFT = new EnumHolder156(stringArray[1], 1);
                i = EnumHolder156.H();
                M = EnumEntriesKt.enumEntries((Enum[])i);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void f(boolean bl2) {
        k = bl2;
    }

    public static boolean l() {
        return k;
    }

    public static boolean L() {
        boolean bl2 = EnumHolder156.l();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder156.a(numberFormatException);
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

