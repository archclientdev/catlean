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

public final class FiDF6
extends Enum {
    public static final FiDF6 AUTO;
    public static final FiDF6 ALL;
    private static final FiDF6[] Q;
    private static final EnumEntries m;
    private static String Y;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FiDF6() {
        void var2_-1;
        void var1_-1;
    }

    public static FiDF6[] values() {
        return (FiDF6[])Q.clone();
    }

    public static FiDF6 valueOf(String value) {
        return Enum.valueOf(FiDF6.class, value);
    }

    @NotNull
    public static EnumEntries y() {
        return m;
    }

    private static final FiDF6[] P() {
        FiDF6[] b3Array = new FiDF6[]{AUTO, ALL};
        return b3Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(109676169327678331L, 8330568389208275741L, MethodHandles.lookup().lookupClass()).a(178011713036817L) ^ 0x171FCF507007L;
        if (ReflectionInterop.a("A", (long)-2284055702670990892L, (long)l10) != null) {
            ReflectionInterop.a("A", "FiDF6", (long)-2258981761990490319L, (long)l10);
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
        String[] stringArray = new String[WatermarkWidget];
        int n10 = 0;
        String string = "\u00d7\u00a8Ng\u00eb\u00a5\u00ef\u0083\b9\u00aa\u0014\u00b34eJ\u00cd";
        int n11 = "\u00d7\u00a8Ng\u00eb\u00a5\u00ef\u0083\b9\u00aa\u0014\u00b34eJ\u00cd".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = FiDF6.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                AUTO = new FiDF6(stringArray[0], 0);
                ALL = new FiDF6(stringArray[1], 1);
                Q = FiDF6.P();
                m = EnumEntriesKt.enumEntries((Enum[])Q);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void b(String string) {
        Y = string;
    }

    public static String H() {
        return Y;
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

