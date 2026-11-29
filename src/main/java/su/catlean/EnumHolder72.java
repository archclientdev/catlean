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

public final class EnumHolder72
extends Enum {
    public static final EnumHolder72 PACKET;
    public static final EnumHolder72 ADD_TO_WORLD;
    private static final EnumHolder72[] I;
    private static final EnumEntries S;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder72() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder72[] values() {
        return (EnumHolder72[])I.clone();
    }

    public static EnumHolder72 valueOf(String value) {
        return Enum.valueOf(EnumHolder72.class, value);
    }

    @NotNull
    public static EnumEntries g() {
        return S;
    }

    private static final EnumHolder72[] M() {
        EnumHolder72[] i5Array = new EnumHolder72[]{PACKET, ADD_TO_WORLD};
        return i5Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(8673524177738264522L, 8528938956983644883L, MethodHandles.lookup().lookupClass()).a(199899453980801L) ^ 0x6D00B565F08BL;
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
        String string = "\u00bc\u0014\u0087\u007f\u00a5\t\u0082\u00f0>\u0003\f\u000e\u00b1\u00c3\u00ea\u00e5\bA\u001f\u00a5\u0017/\u009b}u";
        int n11 = "\u00bc\u0014\u0087\u007f\u00a5\t\u0082\u00f0>\u0003\f\u000e\u00b1\u00c3\u00ea\u00e5\bA\u001f\u00a5\u0017/\u009b}u".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder72.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                PACKET = new EnumHolder72(stringArray[1], 0);
                ADD_TO_WORLD = new EnumHolder72(stringArray[0], 1);
                I = EnumHolder72.M();
                S = EnumEntriesKt.enumEntries((Enum[])I);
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

