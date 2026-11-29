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

public final class EnumHolder119
extends Enum {
    public static final EnumHolder119 Packet;
    public static final EnumHolder119 Motion;
    private static final EnumHolder119[] b;
    private static final EnumEntries x;
    private static ModuleBase[] e;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder119() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder119[] values() {
        return (EnumHolder119[])b.clone();
    }

    public static EnumHolder119 valueOf(String value) {
        return Enum.valueOf(EnumHolder119.class, value);
    }

    @NotNull
    public static EnumEntries F() {
        return x;
    }

    private static final EnumHolder119[] g() {
        EnumHolder119[] siArray = new EnumHolder119[]{Packet, Motion};
        return siArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(4124525922963916448L, 3717412898181008445L, MethodHandles.lookup().lookupClass()).a(247765677671479L) ^ 0x114166B9BFCAL;
        if (ReflectionInterop.a("A", (long)-7180714263442962793L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new ModuleBase[4], (long)-7176192572233285953L, (long)l10);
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
        String string = "%&\u00d0O\u0000\u00d0K\u00dd\bj\u009a\u00bcVj\u000f=\u0097";
        int n11 = "%&\u00d0O\u0000\u00d0K\u00dd\bj\u009a\u00bcVj\u000f=\u0097".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder119.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Packet = new EnumHolder119(stringArray[1], 0);
                Motion = new EnumHolder119(stringArray[0], 1);
                b = EnumHolder119.g();
                x = EnumEntriesKt.enumEntries((Enum[])b);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void j(ModuleBase[] k9Array) {
        e = k9Array;
    }

    public static ModuleBase[] P() {
        return e;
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

