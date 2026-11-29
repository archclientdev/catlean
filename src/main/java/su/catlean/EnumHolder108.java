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

public final class EnumHolder108
extends Enum {
    public static final EnumHolder108 DEFAULT;
    public static final EnumHolder108 ALWAYS;
    public static final EnumHolder108 BOOLS;
    private static final /* synthetic */ EnumHolder108[] H;
    private static final /* synthetic */ EnumEntries i;
    private static ModuleBase[] s;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder108() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder108[] values() {
        return (EnumHolder108[])H.clone();
    }

    public static EnumHolder108 valueOf(String value) {
        return Enum.valueOf(EnumHolder108.class, value);
    }

    @NotNull
    public static EnumEntries s() {
        return i;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(802087041276901426L, 4635896392113159690L, MethodHandles.lookup().lookupClass()).a(184483586583906L) ^ 0x7AE636BF916L;
        if (ReflectionInterop.a("A", (long)-5910812690320423358L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-6012920254160086693L, (long)l10);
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
        String string = "x\u00a0&\u0099\u009f\u00a2\u0000\u0099\b\u00d1\u001f\u00a6\u001fI-NoFall\bf\u00e2\u0007\u00a7\rG\u00e8z";
        int n11 = "x\u00a0&\u0099\u009f\u00a2\u0000\u0099\b\u00d1\u001f\u00a6\u001fI-NoFall\bf\u00e2\u0007\u00a7\rG\u00e8z".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder108.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                DEFAULT = new EnumHolder108(stringArray[1], 0);
                ALWAYS = new EnumHolder108(stringArray[0], 1);
                BOOLS = new EnumHolder108(stringArray[WatermarkWidget], WatermarkWidget);
                H = r6Array = new EnumHolder108[]{EnumHolder108.DEFAULT, EnumHolder108.ALWAYS, EnumHolder108.BOOLS};
                i = EnumEntriesKt.enumEntries((Enum[])H);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void S(ModuleBase[] k9Array) {
        s = k9Array;
    }

    public static ModuleBase[] O() {
        return s;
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

