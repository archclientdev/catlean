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

public final class EnumHolder33
extends Enum {
    public static final EnumHolder33 OFF;
    public static final EnumHolder33 GRIM;
    public static final EnumHolder33 NCP_AIR;
    private static final EnumHolder33[] M;
    private static final EnumEntries Z;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder33() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder33[] values() {
        return (EnumHolder33[])M.clone();
    }

    public static EnumHolder33 valueOf(String value) {
        return Enum.valueOf(EnumHolder33.class, value);
    }

    @NotNull
    public static EnumEntries Y() {
        return Z;
    }

    private static final EnumHolder33[] c() {
        EnumHolder33[] e2Array = new EnumHolder33[]{OFF, GRIM, NCP_AIR};
        return e2Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(937850593170229964L, 3565398557920016191L, MethodHandles.lookup().lookupClass()).a(2256136030890L) ^ 0x17B5EC02AEECL;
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
        String string = "\u0084\u00a2\u0016\\\u00a6#\u0018@\b\u001a\u00f7Z\u00d8j\u00ca0T\b4\u009c\u008d\u001e\u009e\u00c7D\u000e";
        int n11 = "\u0084\u00a2\u0016\\\u00a6#\u0018@\b\u001a\u00f7Z\u00d8j\u00ca0T\b4\u009c\u008d\u001e\u009e\u00c7D\u000e".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder33.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                OFF = new EnumHolder33(stringArray[0], 0);
                GRIM = new EnumHolder33(stringArray[WatermarkWidget], 1);
                NCP_AIR = new EnumHolder33(stringArray[1], WatermarkWidget);
                M = EnumHolder33.c();
                Z = EnumEntriesKt.enumEntries((Enum[])M);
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

