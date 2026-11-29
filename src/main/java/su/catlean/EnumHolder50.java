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

public final class EnumHolder50
extends Enum {
    public static final EnumHolder50 REMOVE;
    public static final EnumHolder50 REPLACE;
    public static final EnumHolder50 OFF;
    private static final EnumHolder50[] j;
    private static final EnumEntries T;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder50() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder50[] values() {
        return (EnumHolder50[])j.clone();
    }

    public static EnumHolder50 valueOf(String value) {
        return Enum.valueOf(EnumHolder50.class, value);
    }

    @NotNull
    public static EnumEntries Q() {
        return T;
    }

    private static final EnumHolder50[] U() {
        EnumHolder50[] fxArray = new EnumHolder50[]{REMOVE, REPLACE, OFF};
        return fxArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(2530603876626837498L, 7976171410599434826L, MethodHandles.lookup().lookupClass()).a(128603601125307L) ^ 0x47F7F04E01DL;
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
        String string = "D\u008a\u00bbQ\u00e4G|\u00ec\b~s\u00fb)\u00dd\u00b1[\u00d9\b\u0097\u00ac\u0098\u00a9\u0000x\u008a\u008f";
        int n11 = "D\u008a\u00bbQ\u00e4G|\u00ec\b~s\u00fb)\u00dd\u00b1[\u00d9\b\u0097\u00ac\u0098\u00a9\u0000x\u008a\u008f".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder50.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                REMOVE = new EnumHolder50(stringArray[1], 0);
                REPLACE = new EnumHolder50(stringArray[WatermarkWidget], 1);
                OFF = new EnumHolder50(stringArray[0], WatermarkWidget);
                j = EnumHolder50.U();
                T = EnumEntriesKt.enumEntries((Enum[])j);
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

