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

public final class EnumHolder142
extends Enum {
    public static final EnumHolder142 ONLY_SELF;
    public static final EnumHolder142 FRIENDS;
    public static final EnumHolder142 ALL;
    private static final EnumHolder142[] o;
    private static final EnumEntries g;
    private static String[] U;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder142() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder142[] values() {
        return (EnumHolder142[])o.clone();
    }

    public static EnumHolder142 valueOf(String value) {
        return Enum.valueOf(EnumHolder142.class, value);
    }

    @NotNull
    public static EnumEntries N() {
        return g;
    }

    private static final EnumHolder142[] H() {
        EnumHolder142[] vqArray = new EnumHolder142[]{ONLY_SELF, FRIENDS, ALL};
        return vqArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(3570122085769681025L, 3148406117120270669L, MethodHandles.lookup().lookupClass()).a(186747792299518L) ^ 0xA67DBEAD82DL;
        if (ReflectionInterop.a("A", (long)-4108581627963268106L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new String[5], (long)-4109287267213787279L, (long)l10);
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
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "t\u00eb\u00c0\u0080\u00d8\u000b\u00de\"\b\u00f9lQ\\\u0094#x\u00d4\u0010\u00a8C\u0000\u00ea\\\u0091?\u0019\u00de\u0083\u008e|(}(\u00ce";
        int n11 = "t\u00eb\u00c0\u0080\u00d8\u000b\u00de\"\b\u00f9lQ\\\u0094#x\u00d4\u0010\u00a8C\u0000\u00ea\\\u0091?\u0019\u00de\u0083\u008e|(}(\u00ce".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder142.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                ONLY_SELF = new EnumHolder142(stringArray[WatermarkWidget], 0);
                FRIENDS = new EnumHolder142(stringArray[0], 1);
                ALL = new EnumHolder142(stringArray[1], WatermarkWidget);
                o = EnumHolder142.H();
                g = EnumEntriesKt.enumEntries((Enum[])o);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void i(String[] stringArray) {
        U = stringArray;
    }

    public static String[] m() {
        return U;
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

