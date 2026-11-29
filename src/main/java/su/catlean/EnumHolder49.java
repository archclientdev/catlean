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

final class EnumHolder49
extends Enum {
    public static final EnumHolder49 VANILLA;
    public static final EnumHolder49 PEARL;
    public static final EnumHolder49 STEP;
    private static final EnumHolder49[] J;
    private static final EnumEntries Q;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder49() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder49[] values() {
        return (EnumHolder49[])J.clone();
    }

    public static EnumHolder49 valueOf(String value) {
        return Enum.valueOf(EnumHolder49.class, value);
    }

    @NotNull
    public static EnumEntries O() {
        return Q;
    }

    private static final EnumHolder49[] V() {
        EnumHolder49[] fvArray = new EnumHolder49[]{VANILLA, PEARL, STEP};
        return fvArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1203055713072966419L, 6566577902853851493L, MethodHandles.lookup().lookupClass()).a(132340066008849L) ^ 0x6DFE16D41F13L;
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
        String string = "m\u00009\u0091m\u0014{\u009d\b^\u00ad;\u0006\u00f55g\u00a3\b\u008f!\u00d6\u0006,\u0000:N";
        int n11 = "m\u00009\u0091m\u0014{\u009d\b^\u00ad;\u0006\u00f55g\u00a3\b\u008f!\u00d6\u0006,\u0000:N".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder49.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                VANILLA = new EnumHolder49(stringArray[0], 0);
                PEARL = new EnumHolder49(stringArray[1], 1);
                STEP = new EnumHolder49(stringArray[WatermarkWidget], WatermarkWidget);
                J = EnumHolder49.V();
                Q = EnumEntriesKt.enumEntries((Enum[])J);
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

