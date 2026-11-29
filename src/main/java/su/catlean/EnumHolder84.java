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

public final class EnumHolder84
extends Enum {
    public static final EnumHolder84 Silent;
    public static final EnumHolder84 Normal;
    public static final EnumHolder84 Alternative;
    private static final EnumHolder84[] T;
    private static final EnumEntries u;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder84() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder84[] values() {
        return (EnumHolder84[])T.clone();
    }

    public static EnumHolder84 valueOf(String value) {
        return Enum.valueOf(EnumHolder84.class, value);
    }

    @NotNull
    public static EnumEntries A() {
        return u;
    }

    private static final EnumHolder84[] x() {
        EnumHolder84[] l8Array = new EnumHolder84[]{Silent, Normal, Alternative};
        return l8Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1871464906684588479L, 4764870345755612061L, MethodHandles.lookup().lookupClass()).a(120063449155114L) ^ 0x352598EE3818L;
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
        String string = "\u0089h\u00fd\u00c3ye\u009e#\b\u00f8\u0004R~\u00c7\u0080#\u00d2\u0010\u00c3O\u00cdO\u001a9\u00b9\u0000\u0085\u0082k\u00ab\u0086\u007f\u00b8\u00d8";
        int n11 = "\u0089h\u00fd\u00c3ye\u009e#\b\u00f8\u0004R~\u00c7\u0080#\u00d2\u0010\u00c3O\u00cdO\u001a9\u00b9\u0000\u0085\u0082k\u00ab\u0086\u007f\u00b8\u00d8".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder84.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Silent = new EnumHolder84(stringArray[1], 0);
                Normal = new EnumHolder84(stringArray[0], 1);
                Alternative = new EnumHolder84(stringArray[WatermarkWidget], WatermarkWidget);
                T = EnumHolder84.x();
                u = EnumEntriesKt.enumEntries((Enum[])T);
                return;
            }
            n12 = string.charAt(n13);
        }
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

