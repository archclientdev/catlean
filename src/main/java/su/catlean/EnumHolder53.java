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

final class EnumHolder53
extends Enum {
    public static final EnumHolder53 None;
    public static final EnumHolder53 Command;
    public static final EnumHolder53 Leave;
    private static final EnumHolder53[] y;
    private static final EnumEntries Q;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder53() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder53[] values() {
        return (EnumHolder53[])y.clone();
    }

    public static EnumHolder53 valueOf(String value) {
        return Enum.valueOf(EnumHolder53.class, value);
    }

    @NotNull
    public static EnumEntries U() {
        return Q;
    }

    private static final EnumHolder53[] z() {
        EnumHolder53[] gbArray = new EnumHolder53[]{None, Command, Leave};
        return gbArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(2391059449384168252L, 9103655561371177387L, MethodHandles.lookup().lookupClass()).a(264065185571105L) ^ 0x58E988A2B4E5L;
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
        String string = "\"w\t\u00a0;\u00d4\u00ff\u008f\bI\u0001\u00a6+,\u00a0\u00b0\u00d2\b~?\f\u00b1\u00c7x\u00c9\u009a";
        int n11 = "\"w\t\u00a0;\u00d4\u00ff\u008f\bI\u0001\u00a6+,\u00a0\u00b0\u00d2\b~?\f\u00b1\u00c7x\u00c9\u009a".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder53.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                None = new EnumHolder53(stringArray[1], 0);
                Command = new EnumHolder53(stringArray[0], 1);
                Leave = new EnumHolder53(stringArray[WatermarkWidget], WatermarkWidget);
                y = EnumHolder53.z();
                Q = EnumEntriesKt.enumEntries((Enum[])y);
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

