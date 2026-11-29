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

final class EnumHolder19
extends Enum {
    public static final EnumHolder19 NONE;
    public static final EnumHolder19 WHITE_LIST;
    public static final EnumHolder19 BLACK_LIST;
    private static final EnumHolder19[] Q;
    private static final EnumEntries K;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder19() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder19[] values() {
        return (EnumHolder19[])Q.clone();
    }

    public static EnumHolder19 valueOf(String value) {
        return Enum.valueOf(EnumHolder19.class, value);
    }

    @NotNull
    public static EnumEntries R() {
        return K;
    }

    private static final EnumHolder19[] B() {
        EnumHolder19[] bxArray = new EnumHolder19[]{NONE, WHITE_LIST, BLACK_LIST};
        return bxArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1213600435266581491L, 3767062032653065390L, MethodHandles.lookup().lookupClass()).a(176191352185691L) ^ 0x5445BF4936B1L;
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
        String string = "\u008c}\u0013\u0099\u0017l\u00bb\u00fe\u0084C\u00f3\u00d9\u00e5\u0084V\u0019\u0010+\u00d2cf\u00cf\u00a6.\u00cc\u001e+\u00c0\u0019\u001b-\u00cb\u00b0\bK\u00dd\u00ac\u00ab}\u0003z\u009b";
        int n11 = "\u008c}\u0013\u0099\u0017l\u00bb\u00fe\u0084C\u00f3\u00d9\u00e5\u0084V\u0019\u0010+\u00d2cf\u00cf\u00a6.\u00cc\u001e+\u00c0\u0019\u001b-\u00cb\u00b0\bK\u00dd\u00ac\u00ab}\u0003z\u009b".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder19.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                NONE = new EnumHolder19(stringArray[WatermarkWidget], 0);
                WHITE_LIST = new EnumHolder19(stringArray[1], 1);
                BLACK_LIST = new EnumHolder19(stringArray[0], WatermarkWidget);
                Q = EnumHolder19.B();
                K = EnumEntriesKt.enumEntries((Enum[])Q);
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

