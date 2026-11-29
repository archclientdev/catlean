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

public final class EnumHolder144
extends Enum {
    public static final EnumHolder144 Config;
    public static final EnumHolder144 Window;
    private static final /* synthetic */ EnumHolder144[] G;
    private static final /* synthetic */ EnumEntries w;
    private static String[] Z;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder144() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder144[] values() {
        return (EnumHolder144[])G.clone();
    }

    public static EnumHolder144 valueOf(String value) {
        return Enum.valueOf(EnumHolder144.class, value);
    }

    @NotNull
    public static EnumEntries E() {
        return w;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(3522321362450920515L, 8667079659319345086L, MethodHandles.lookup().lookupClass()).a(123128818043245L) ^ 0x49A3E1FC120BL;
        if (ReflectionInterop.a("A", (long)-4329404250377374384L, (long)l10) == null) {
            ReflectionInterop.a("A", (Object)new String[WatermarkWidget], (long)-4329657259665233483L, (long)l10);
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
        String string = "\u0010\u009e\u00e8\u0087\u00f2\u00b3\u00a2b\b\u00c3\u009b\u00d5\u0094N\u001d\u0083\u0006";
        int n11 = "\u0010\u009e\u00e8\u0087\u00f2\u00b3\u00a2b\b\u00c3\u009b\u00d5\u0094N\u001d\u0083\u0006".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder144.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Config = new EnumHolder144(stringArray[0], 0);
                Window = new EnumHolder144(stringArray[1], 1);
                G = vsArray = new EnumHolder144[]{EnumHolder144.Config, EnumHolder144.Window};
                w = EnumEntriesKt.enumEntries((Enum[])G);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void g(String[] stringArray) {
        Z = stringArray;
    }

    public static String[] V() {
        return Z;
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

