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

public final class EnumHolder139
extends Enum {
    public static final EnumHolder139 DolphinGrace;
    public static final EnumHolder139 Vanilla;
    public static final EnumHolder139 Legit;
    private static final EnumHolder139[] E;
    private static final EnumEntries H;
    private static String[] f;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder139() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder139[] values() {
        return (EnumHolder139[])E.clone();
    }

    public static EnumHolder139 valueOf(String value) {
        return Enum.valueOf(EnumHolder139.class, value);
    }

    @NotNull
    public static EnumEntries y() {
        return H;
    }

    private static final EnumHolder139[] C() {
        EnumHolder139[] vdArray = new EnumHolder139[]{DolphinGrace, Vanilla, Legit};
        return vdArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(4416641429879860302L, 3945275536183027481L, MethodHandles.lookup().lookupClass()).a(96250025627365L) ^ 0x449EE2C8DD99L;
        if (ReflectionInterop.a("A", (long)-4562907149738408282L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new String[1], (long)-4542625875943966646L, (long)l10);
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
        String string = "~q}L\u00d1\u001c4\u00cf\u0010\u0007\u0002\u0014\u00c2\u00d0F\u0012v\u00b1J\u0004L\u00c2hR\u00d8\bk\u009b\u00c9D\u008e\u00ae\u00bd\u001e";
        int n11 = "~q}L\u00d1\u001c4\u00cf\u0010\u0007\u0002\u0014\u00c2\u00d0F\u0012v\u00b1J\u0004L\u00c2hR\u00d8\bk\u009b\u00c9D\u008e\u00ae\u00bd\u001e".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder139.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                DolphinGrace = new EnumHolder139(stringArray[1], 0);
                Vanilla = new EnumHolder139(stringArray[0], 1);
                Legit = new EnumHolder139(stringArray[WatermarkWidget], WatermarkWidget);
                E = EnumHolder139.C();
                H = EnumEntriesKt.enumEntries((Enum[])E);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void w(String[] stringArray) {
        f = stringArray;
    }

    public static String[] F() {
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

