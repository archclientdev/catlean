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

public final class EnumHolder07
extends Enum {
    public static final EnumHolder07 FREE;
    public static final EnumHolder07 FOCUS;
    private static final EnumHolder07[] q;
    private static final EnumEntries A;
    private static String[] f;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder07() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder07[] values() {
        return (EnumHolder07[])q.clone();
    }

    public static EnumHolder07 valueOf(String value) {
        return Enum.valueOf(EnumHolder07.class, value);
    }

    @NotNull
    public static EnumEntries Y() {
        return A;
    }

    private static final EnumHolder07[] x() {
        EnumHolder07[] anArray = new EnumHolder07[]{FREE, FOCUS};
        return anArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(4139090909216534295L, 9030709225912107695L, MethodHandles.lookup().lookupClass()).a(219720171305617L) ^ 0x6D6982B98356L;
        if (ReflectionInterop.a("A", (long)7019489286934022556L, (long)l10) == null) {
            ReflectionInterop.a("A", (Object)new String[4], (long)7060234621548910178L, (long)l10);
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
        String string = "\u00a9\u0092l\u0086\u00e2\u00d0\u0085\u00a2\b\u0087lB\u00e0I\u00b1m8";
        int n11 = "\u00a9\u0092l\u0086\u00e2\u00d0\u0085\u00a2\b\u0087lB\u00e0I\u00b1m8".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder07.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                FREE = new EnumHolder07(stringArray[1], 0);
                FOCUS = new EnumHolder07(stringArray[0], 1);
                q = EnumHolder07.x();
                A = EnumEntriesKt.enumEntries((Enum[])q);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void s(String[] stringArray) {
        f = stringArray;
    }

    public static String[] R() {
        return f;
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

