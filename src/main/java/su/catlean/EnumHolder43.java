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

public final class EnumHolder43
extends Enum {
    public static final EnumHolder43 NCP;
    public static final EnumHolder43 DEFAULT;
    public static final EnumHolder43 ANTI;
    private static final EnumHolder43[] w;
    private static final EnumEntries M;
    private static String f;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder43() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder43[] values() {
        return (EnumHolder43[])w.clone();
    }

    public static EnumHolder43 valueOf(String value) {
        return Enum.valueOf(EnumHolder43.class, value);
    }

    @NotNull
    public static EnumEntries Y() {
        return M;
    }

    private static final EnumHolder43[] n() {
        EnumHolder43[] eqArray = new EnumHolder43[]{NCP, DEFAULT, ANTI};
        return eqArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(8886392193284990574L, 5562789572019947903L, MethodHandles.lookup().lookupClass()).a(137768711593510L) ^ 0x4B0418FF41E9L;
        if (ReflectionInterop.a("A", (long)-1782671205788626018L, (long)l10) != null) {
            ReflectionInterop.a("A", "dePoK", (long)-1729633872536693063L, (long)l10);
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
        String string = "f\u0017\u001e\u00a9\u00fd\u00b0\t\u00ab\b^\u009b\u009e\u0083/\r[h\b\u00cf\u00e9/vB\u00e2\u00e0(";
        int n11 = "f\u0017\u001e\u00a9\u00fd\u00b0\t\u00ab\b^\u009b\u009e\u0083/\r[h\b\u00cf\u00e9/vB\u00e2\u00e0(".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder43.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                NCP = new EnumHolder43(stringArray[0], 0);
                DEFAULT = new EnumHolder43(stringArray[WatermarkWidget], 1);
                ANTI = new EnumHolder43(stringArray[1], WatermarkWidget);
                w = EnumHolder43.n();
                M = EnumEntriesKt.enumEntries((Enum[])w);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void c(String string) {
        f = string;
    }

    public static String C() {
        return f;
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

