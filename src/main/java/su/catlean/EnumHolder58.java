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

public final class EnumHolder58
extends Enum {
    public static final EnumHolder58 Silent;
    public static final EnumHolder58 Normal;
    public static final EnumHolder58 Alternative;
    private static final /* synthetic */ EnumHolder58[] i;
    private static final /* synthetic */ EnumEntries p;
    private static ModuleBase[] X;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder58() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder58[] values() {
        return (EnumHolder58[])i.clone();
    }

    public static EnumHolder58 valueOf(String value) {
        return Enum.valueOf(EnumHolder58.class, value);
    }

    @NotNull
    public static EnumEntries b() {
        return p;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1835954572096708516L, 4674047392240396280L, MethodHandles.lookup().lookupClass()).a(242530813890301L) ^ 0x790A51898425L;
        if (ReflectionInterop.a("A", (long)-4730717203079707100L, (long)l10) == null) {
            ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)-4723034645975516511L, (long)l10);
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
        String string = "\u0082?\u00a3\u009b\u00a2\u008d \u00cf\u00a5\u00b1\u00b0\u00bf\u009c\u00ec\u00d8\u0080\bNG\u001d\u00df\u00db\u009d@<\b:\u00b0\u00da|\u0086+\u00e1\u0097";
        int n11 = "\u0082?\u00a3\u009b\u00a2\u008d \u00cf\u00a5\u00b1\u00b0\u00bf\u009c\u00ec\u00d8\u0080\bNG\u001d\u00df\u00db\u009d@<\b:\u00b0\u00da|\u0086+\u00e1\u0097".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder58.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Silent = new EnumHolder58(stringArray[1], 0);
                Normal = new EnumHolder58(stringArray[WatermarkWidget], 1);
                Alternative = new EnumHolder58(stringArray[0], WatermarkWidget);
                i = gtArray = new EnumHolder58[]{EnumHolder58.Silent, EnumHolder58.Normal, EnumHolder58.Alternative};
                p = EnumEntriesKt.enumEntries((Enum[])i);
                return;
            }
            n12 = string.charAt(n13);
        }
    }

    public static void H(ModuleBase[] k9Array) {
        X = k9Array;
    }

    public static ModuleBase[] Y() {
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

