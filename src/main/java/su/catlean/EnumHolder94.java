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
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class EnumHolder94
extends Enum {
    public static final EnumHolder94 CLIENT;
    public static final EnumHolder94 SERVER;
    public static final EnumHolder94 PREDICT;
    private static final EnumHolder94[] a;
    private static final EnumEntries f;
    private static ModuleBase[] z;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder94() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder94[] values() {
        return (EnumHolder94[])a.clone();
    }

    public static EnumHolder94 valueOf(String value) {
        return Enum.valueOf(EnumHolder94.class, value);
    }

    @NotNull
    public static EnumEntries c() {
        return f;
    }

    private static final EnumHolder94[] n() {
        EnumHolder94[] nqArray = new EnumHolder94[]{CLIENT, SERVER, PREDICT};
        return nqArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(7386173466006730100L, 104987636992066764L, MethodHandles.lookup().lookupClass()).a(23540606542813L) ^ 0x1DE6F717D6L;
        if (ReflectionInterop.a("A", (long)-2084485884764537035L, (long)l10) == null) {
            ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-2076048795826294673L, (long)l10);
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
        String string = "\u00eeS\u00bd\u00c3\u00ff\u0017\u009a\u0088\b\u00da\u00aaHY\u00a3;\u00bf\u009b\b\u00ce\u0014\u001c\u00d3\u00e5\u001e\u00a6\u009e";
        int n11 = "\u00eeS\u00bd\u00c3\u00ff\u0017\u009a\u0088\b\u00da\u00aaHY\u00a3;\u00bf\u009b\b\u00ce\u0014\u001c\u00d3\u00e5\u001e\u00a6\u009e".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder94.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                CLIENT = new EnumHolder94(stringArray[0], 0);
                SERVER = new EnumHolder94(stringArray[1], 1);
                PREDICT = new EnumHolder94(stringArray[WatermarkWidget], WatermarkWidget);
                a = EnumHolder94.n();
                f = EnumEntriesKt.enumEntries((Enum[])a);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void q(ModuleBase[] k9Array) {
        z = k9Array;
    }

    public static ModuleBase[] z() {
        return z;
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

