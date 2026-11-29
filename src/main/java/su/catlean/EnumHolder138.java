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

public final class EnumHolder138
extends Enum {
    public static final EnumHolder138 DEFAULT;
    public static final EnumHolder138 SHADER;
    public static final EnumHolder138 OFF;
    private static final EnumHolder138[] p;
    private static final EnumEntries J;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder138() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder138[] values() {
        return (EnumHolder138[])p.clone();
    }

    public static EnumHolder138 valueOf(String value) {
        return Enum.valueOf(EnumHolder138.class, value);
    }

    @NotNull
    public static EnumEntries p() {
        return J;
    }

    private static final EnumHolder138[] U() {
        EnumHolder138[] vcArray = new EnumHolder138[]{DEFAULT, SHADER, OFF};
        return vcArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(3787305888116466399L, 1870415130580915410L, MethodHandles.lookup().lookupClass()).a(59055917504623L) ^ 0x135B1E025F9CL;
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
        String string = "\u00f3\t>\u008d/{?\u00e0\b\u00ca#d\u00a5o\u00ecT\u00a9\b\u00d5\u0098\u00dc\u00b9\u00f11\u00f7\u00f0";
        int n11 = "\u00f3\t>\u008d/{?\u00e0\b\u00ca#d\u00a5o\u00ecT\u00a9\b\u00d5\u0098\u00dc\u00b9\u00f11\u00f7\u00f0".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder138.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                DEFAULT = new EnumHolder138(stringArray[0], 0);
                SHADER = new EnumHolder138(stringArray[1], 1);
                OFF = new EnumHolder138(stringArray[WatermarkWidget], WatermarkWidget);
                p = EnumHolder138.U();
                J = EnumEntriesKt.enumEntries((Enum[])p);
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

