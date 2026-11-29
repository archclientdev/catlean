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

public final class EnumHolder64
extends Enum {
    public static final EnumHolder64 BEFORE_RANDOM;
    public static final EnumHolder64 AFTER_RANDOM;
    private static final EnumHolder64[] p;
    private static final EnumEntries a;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder64() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder64[] values() {
        return (EnumHolder64[])p.clone();
    }

    public static EnumHolder64 valueOf(String value) {
        return Enum.valueOf(EnumHolder64.class, value);
    }

    @NotNull
    public static EnumEntries o() {
        return a;
    }

    private static final EnumHolder64[] f() {
        EnumHolder64[] h_Array = new EnumHolder64[]{BEFORE_RANDOM, AFTER_RANDOM};
        return h_Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(7713212481355775056L, 7792973211494078189L, MethodHandles.lookup().lookupClass()).a(131600893586775L) ^ 0x61EF673EB806L;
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
        String string = "\u001d\u00dd\u0088@\u00ba\u00f3vu\u008d\u00e3]\u00fdC\u00c21W\u0010\u00f0\u008a\u00b7#(\u00e9\u0012\u00fa\u0088\u00bf:O\u0013\u00cd\u00a3\u00ff";
        int n11 = "\u001d\u00dd\u0088@\u00ba\u00f3vu\u008d\u00e3]\u00fdC\u00c21W\u0010\u00f0\u008a\u00b7#(\u00e9\u0012\u00fa\u0088\u00bf:O\u0013\u00cd\u00a3\u00ff".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder64.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                BEFORE_RANDOM = new EnumHolder64(stringArray[0], 0);
                AFTER_RANDOM = new EnumHolder64(stringArray[1], 1);
                p = EnumHolder64.f();
                a = EnumEntriesKt.enumEntries((Enum[])p);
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

