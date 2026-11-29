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

public final class EnumHolder128
extends Enum {
    public static final EnumHolder128 NO_REACTION;
    public static final EnumHolder128 ATTACK;
    public static final EnumHolder128 ACTION_X;
    private static final EnumHolder128[] k;
    private static final EnumEntries Q;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder128() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder128[] values() {
        return (EnumHolder128[])k.clone();
    }

    public static EnumHolder128 valueOf(String value) {
        return Enum.valueOf(EnumHolder128.class, value);
    }

    @NotNull
    public static EnumEntries z() {
        return Q;
    }

    private static final EnumHolder128[] u() {
        EnumHolder128[] uaArray = new EnumHolder128[]{NO_REACTION, ATTACK, ACTION_X};
        return uaArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(2637632697589169159L, 8988834369145092440L, MethodHandles.lookup().lookupClass()).a(207508090547852L) ^ 0x4E4084EC2F27L;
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
        String string = "\u0092\u00d2\u00ac\u00e5\u00ce\u00bb\u00e7d\u00f5)\u00f2\u00a0\\\u00a0\u0085\u0003\b'\u00da\u00fe\u0088\u00f7f\u0014\u00e9\u0010\u009b!+pu\u00c0\u00de\u00af#\u00a5\u00bd\u00ac\u00df\u0094\u001e\u00a4";
        int n11 = "\u0092\u00d2\u00ac\u00e5\u00ce\u00bb\u00e7d\u00f5)\u00f2\u00a0\\\u00a0\u0085\u0003\b'\u00da\u00fe\u0088\u00f7f\u0014\u00e9\u0010\u009b!+pu\u00c0\u00de\u00af#\u00a5\u00bd\u00ac\u00df\u0094\u001e\u00a4".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder128.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                NO_REACTION = new EnumHolder128(stringArray[WatermarkWidget], 0);
                ATTACK = new EnumHolder128(stringArray[1], 1);
                ACTION_X = new EnumHolder128(stringArray[0], WatermarkWidget);
                k = EnumHolder128.u();
                Q = EnumEntriesKt.enumEntries((Enum[])k);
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

