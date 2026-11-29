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

public final class EnumHolder125
extends Enum {
    public static final EnumHolder125 ON;
    public static final EnumHolder125 ANONYMOUSLY;
    public static final EnumHolder125 OFF;
    private static final EnumHolder125[] N;
    private static final EnumEntries O;
    private static int[] C;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder125() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder125[] values() {
        return (EnumHolder125[])N.clone();
    }

    public static EnumHolder125 valueOf(String value) {
        return Enum.valueOf(EnumHolder125.class, value);
    }

    @NotNull
    public static EnumEntries s() {
        return O;
    }

    private static final EnumHolder125[] l() {
        EnumHolder125[] u5Array = new EnumHolder125[]{ON, ANONYMOUSLY, OFF};
        return u5Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(8737570580735407212L, 7442740532296150510L, MethodHandles.lookup().lookupClass()).a(154761226255172L) ^ 0x6F5B0D73761EL;
        if (ReflectionInterop.a("A", (long)-1199574258654419283L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-1167776048716280390L, (long)l10);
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
        String string = "\u0097\u00bd\u0089\u00e7\u0012\u0016\u00d6\u0093\u008e\u00ff@Z\u0089`\u0013:\b\u00d6\u0090[\u00ac\r7Oq\bq\u00f2\u001a\u00a6\u0084\u0085M\u0004";
        int n11 = "\u0097\u00bd\u0089\u00e7\u0012\u0016\u00d6\u0093\u008e\u00ff@Z\u0089`\u0013:\b\u00d6\u0090[\u00ac\r7Oq\bq\u00f2\u001a\u00a6\u0084\u0085M\u0004".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder125.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                ON = new EnumHolder125(stringArray[WatermarkWidget], 0);
                ANONYMOUSLY = new EnumHolder125(stringArray[0], 1);
                OFF = new EnumHolder125(stringArray[1], WatermarkWidget);
                N = EnumHolder125.l();
                O = EnumEntriesKt.enumEntries((Enum[])N);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void c(int[] nArray) {
        C = nArray;
    }

    public static int[] U() {
        return C;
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

