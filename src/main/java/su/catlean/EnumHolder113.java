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

public final class EnumHolder113
extends Enum {
    public static final EnumHolder113 DISTANCE;
    public static final EnumHolder113 FOV;
    public static final EnumHolder113 HEALTH;
    private static final EnumHolder113[] l;
    private static final EnumEntries e;
    private static String[] X;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder113() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder113[] values() {
        return (EnumHolder113[])l.clone();
    }

    public static EnumHolder113 valueOf(String value) {
        return Enum.valueOf(EnumHolder113.class, value);
    }

    @NotNull
    public static EnumEntries m() {
        return e;
    }

    private static final EnumHolder113[] x() {
        EnumHolder113[] rwArray = new EnumHolder113[]{DISTANCE, FOV, HEALTH};
        return rwArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1221359661541761237L, 5557603746869907785L, MethodHandles.lookup().lookupClass()).a(82154523806651L) ^ 0x76DA6FC24BE0L;
        if (ReflectionInterop.a("A", (long)-7514795077482068249L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)-7497665068690811589L, (long)l10);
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
        String string = "\u0093\u0007\u001f\u008a\u00cd\r\u0002\"\u00e2\u00e4\u0090\u0001\u00b3\u00e5\u0004^\bS\u0000\u008e\u00ber\u00ebl\u00ba\b\u0082J\u00c5\u00cbs\u00a8\u00e2\u00b2";
        int n11 = "\u0093\u0007\u001f\u008a\u00cd\r\u0002\"\u00e2\u00e4\u0090\u0001\u00b3\u00e5\u0004^\bS\u0000\u008e\u00ber\u00ebl\u00ba\b\u0082J\u00c5\u00cbs\u00a8\u00e2\u00b2".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder113.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                DISTANCE = new EnumHolder113(stringArray[0], 0);
                FOV = new EnumHolder113(stringArray[WatermarkWidget], 1);
                HEALTH = new EnumHolder113(stringArray[1], WatermarkWidget);
                l = EnumHolder113.x();
                e = EnumEntriesKt.enumEntries((Enum[])l);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void K(String[] stringArray) {
        X = stringArray;
    }

    public static String[] H() {
        return X;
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

