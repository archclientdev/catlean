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

public final class EnumHolder39
extends Enum {
    public static final EnumHolder39 OBBY;
    public static final EnumHolder39 WEB;
    private static final EnumHolder39[] W;
    private static final EnumEntries M;
    private static String[] O;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder39() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder39[] values() {
        return (EnumHolder39[])W.clone();
    }

    public static EnumHolder39 valueOf(String value) {
        return Enum.valueOf(EnumHolder39.class, value);
    }

    @NotNull
    public static EnumEntries z() {
        return M;
    }

    private static final EnumHolder39[] v() {
        EnumHolder39[] egArray = new EnumHolder39[]{OBBY, WEB};
        return egArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(513372233976586806L, 5891287565139299328L, MethodHandles.lookup().lookupClass()).a(183423177982060L) ^ 0x3BE802A29E26L;
        if (ReflectionInterop.a("A", (long)8040586972319998617L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new String[5], (long)8046390198962297277L, (long)l10);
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
        String string = "\u00ea=\u00fc\u00b5\u00dc\u00e0V\u0081\b\u00c5F\u00ac\u00f2\u00a1\u00b7\u00b5\u00f3";
        int n11 = "\u00ea=\u00fc\u00b5\u00dc\u00e0V\u0081\b\u00c5F\u00ac\u00f2\u00a1\u00b7\u00b5\u00f3".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder39.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                OBBY = new EnumHolder39(stringArray[1], 0);
                WEB = new EnumHolder39(stringArray[0], 1);
                W = EnumHolder39.v();
                M = EnumEntriesKt.enumEntries((Enum[])W);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void z(String[] stringArray) {
        O = stringArray;
    }

    public static String[] c() {
        return O;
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

