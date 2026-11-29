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

public final class SXffI
extends Enum {
    public static final SXffI NONE;
    public static final SXffI SILENT;
    public static final SXffI FORCE;
    private static final /* synthetic */ SXffI[] r;
    private static final /* synthetic */ EnumEntries H;
    private static String N;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SXffI() {
        void var2_-1;
        void var1_-1;
    }

    public static SXffI[] values() {
        return (SXffI[])r.clone();
    }

    public static SXffI valueOf(String value) {
        return Enum.valueOf(SXffI.class, value);
    }

    @NotNull
    public static EnumEntries f() {
        return H;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(832106325844617022L, 791207510070687531L, MethodHandles.lookup().lookupClass()).a(218467472827867L) ^ 0x2852B82F3A6AL;
        if (ReflectionInterop.a("A", (long)-7268265954865591463L, (long)l10) != null) {
            ReflectionInterop.a("A", "SXffI", (long)-7242793407807465163L, (long)l10);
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
        String string = "`rh}\u00da\u00a0\u00b0\u00f4\b\u00f7\u0000\b\u0097\u009c\u00be\u008b\u0007\b\u00ec0\u0098\u00d1\u0000\u00e9\u00fd\u00a8";
        int n11 = "`rh}\u00da\u00a0\u00b0\u00f4\b\u00f7\u0000\b\u0097\u009c\u00be\u008b\u0007\b\u00ec0\u0098\u00d1\u0000\u00e9\u00fd\u00a8".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = SXffI.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                NONE = new SXffI(stringArray[WatermarkWidget], 0);
                SILENT = new SXffI(stringArray[0], 1);
                FORCE = new SXffI(stringArray[1], WatermarkWidget);
                r = bcArray = new SXffI[]{SXffI.NONE, SXffI.SILENT, SXffI.FORCE};
                H = EnumEntriesKt.enumEntries((Enum[])r);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void T(String string) {
        N = string;
    }

    public static String Q() {
        return N;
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

