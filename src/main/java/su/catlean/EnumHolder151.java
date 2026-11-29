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

public final class EnumHolder151
extends Enum {
    public static final EnumHolder151 Block;
    public static final EnumHolder151 Shrink;
    public static final EnumHolder151 Grow;
    private static final EnumHolder151[] b;
    private static final EnumEntries e;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder151() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder151[] values() {
        return (EnumHolder151[])b.clone();
    }

    public static EnumHolder151 valueOf(String value) {
        return Enum.valueOf(EnumHolder151.class, value);
    }

    @NotNull
    public static EnumEntries A() {
        return e;
    }

    private static final EnumHolder151[] L() {
        EnumHolder151[] xtArray = new EnumHolder151[]{Block, Shrink, Grow};
        return xtArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(5697685610054142164L, 2435044493288547203L, MethodHandles.lookup().lookupClass()).a(32704899857000L) ^ 0x3D8395B5BB7CL;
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
        String string = "\u001d\u008f=\u00df\u00d7\u00ba\u00cbp\b\u00e7V\u0089o\u00a2-\u00c0T\b\u0082\u0092\u00f1\u00e8\u0094\u0089\u001f\f";
        int n11 = "\u001d\u008f=\u00df\u00d7\u00ba\u00cbp\b\u00e7V\u0089o\u00a2-\u00c0T\b\u0082\u0092\u00f1\u00e8\u0094\u0089\u001f\f".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder151.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Block = new EnumHolder151(stringArray[0], 0);
                Shrink = new EnumHolder151(stringArray[1], 1);
                Grow = new EnumHolder151(stringArray[WatermarkWidget], WatermarkWidget);
                b = EnumHolder151.L();
                e = EnumEntriesKt.enumEntries((Enum[])b);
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

