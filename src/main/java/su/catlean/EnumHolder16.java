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

final class EnumHolder16
extends Enum {
    public static final EnumHolder16 VANILLA;
    public static final EnumHolder16 GRIM_SHULKER;
    public static final EnumHolder16 ELYTRA;
    private static final EnumHolder16[] Y;
    private static final EnumEntries o;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder16() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder16[] values() {
        return (EnumHolder16[])Y.clone();
    }

    public static EnumHolder16 valueOf(String value) {
        return Enum.valueOf(EnumHolder16.class, value);
    }

    @NotNull
    public static EnumEntries C() {
        return o;
    }

    private static final EnumHolder16[] U() {
        EnumHolder16[] blArray = new EnumHolder16[]{VANILLA, GRIM_SHULKER, ELYTRA};
        return blArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1689017368983055218L, 5070553100800537738L, MethodHandles.lookup().lookupClass()).a(197388130711077L) ^ 0x3E410AC71CC7L;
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
        String string = "\u00ff,.Y\u00809\u00bd2`\u00d0.\u0091\u0011\u009c1L\b\f\u00c2\u0096\u00ac_\u00fb\u00f6\u009b\b\u00bd\u00feJF\u00b4pw\u00cd";
        int n11 = "\u00ff,.Y\u00809\u00bd2`\u00d0.\u0091\u0011\u009c1L\b\f\u00c2\u0096\u00ac_\u00fb\u00f6\u009b\b\u00bd\u00feJF\u00b4pw\u00cd".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder16.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                VANILLA = new EnumHolder16(stringArray[1], 0);
                GRIM_SHULKER = new EnumHolder16(stringArray[0], 1);
                ELYTRA = new EnumHolder16(stringArray[WatermarkWidget], WatermarkWidget);
                Y = EnumHolder16.U();
                o = EnumEntriesKt.enumEntries((Enum[])Y);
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

