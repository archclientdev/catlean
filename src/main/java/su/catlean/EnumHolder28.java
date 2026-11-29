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

final class EnumHolder28
extends Enum {
    public static final EnumHolder28 FOV;
    public static final EnumHolder28 DISTANCE;
    private static final EnumHolder28[] a;
    private static final EnumEntries T;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder28() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder28[] values() {
        return (EnumHolder28[])a.clone();
    }

    public static EnumHolder28 valueOf(String value) {
        return Enum.valueOf(EnumHolder28.class, value);
    }

    @NotNull
    public static EnumEntries W() {
        return T;
    }

    private static final EnumHolder28[] r() {
        EnumHolder28[] crArray = new EnumHolder28[]{FOV, DISTANCE};
        return crArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(5712579783469597823L, 8395127323188718025L, MethodHandles.lookup().lookupClass()).a(205982393763719L) ^ 0x2A1E605CC31EL;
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
        String string = "\u00e3\u00f2i\u0018\u00fd\u00a8\u0002\u00ae\u0010P\u00c7\u00bb\u00c7\u00dc\u0007n>}\u00e7\u0092L(c7\u00c5";
        int n11 = "\u00e3\u00f2i\u0018\u00fd\u00a8\u0002\u00ae\u0010P\u00c7\u00bb\u00c7\u00dc\u0007n>}\u00e7\u0092L(c7\u00c5".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder28.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                FOV = new EnumHolder28(stringArray[0], 0);
                DISTANCE = new EnumHolder28(stringArray[1], 1);
                a = EnumHolder28.r();
                T = EnumEntriesKt.enumEntries((Enum[])a);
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

