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

public final class EnumHolder107
extends Enum {
    public static final EnumHolder107 NCP;
    public static final EnumHolder107 TIMER;
    private static final EnumHolder107[] r;
    private static final EnumEntries m;
    private static ModuleBase[] B;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder107() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder107[] values() {
        return (EnumHolder107[])r.clone();
    }

    public static EnumHolder107 valueOf(String value) {
        return Enum.valueOf(EnumHolder107.class, value);
    }

    @NotNull
    public static EnumEntries t() {
        return m;
    }

    private static final EnumHolder107[] X() {
        EnumHolder107[] qfArray = new EnumHolder107[]{NCP, TIMER};
        return qfArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(167360298374085050L, 56964743609007579L, MethodHandles.lookup().lookupClass()).a(225843120603772L) ^ 0x528FCFAAB0B6L;
        if (ReflectionInterop.a("A", (long)3489921195574630131L, (long)l10) == null) {
            ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)3550866336036400148L, (long)l10);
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
        String string = "+\u00ee\u00eeM\u00e6j^y\b%+W\u00b8<\u00c7[4";
        int n11 = "+\u00ee\u00eeM\u00e6j^y\b%+W\u00b8<\u00c7[4".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder107.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                NCP = new EnumHolder107(stringArray[1], 0);
                TIMER = new EnumHolder107(stringArray[0], 1);
                r = EnumHolder107.X();
                m = EnumEntriesKt.enumEntries((Enum[])r);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void D(ModuleBase[] k9Array) {
        B = k9Array;
    }

    public static ModuleBase[] b() {
        return B;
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

