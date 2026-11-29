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

public final class EnumHolder91
extends Enum {
    public static final EnumHolder91 Distance;
    public static final EnumHolder91 Health;
    public static final EnumHolder91 FOV;
    private static final /* synthetic */ EnumHolder91[] V;
    private static final /* synthetic */ EnumEntries i;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder91() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder91[] values() {
        return (EnumHolder91[])V.clone();
    }

    public static EnumHolder91 valueOf(String value) {
        return Enum.valueOf(EnumHolder91.class, value);
    }

    @NotNull
    public static EnumEntries E() {
        return i;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(1658645307310472946L, 1784211601292164522L, MethodHandles.lookup().lookupClass()).a(44088511998091L) ^ 0x733895516AC9L;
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
        String string = "\u00e7%Z\u000b\u0018P\u0004\u00bb\bq\u00b4\u00c0\u00f5\u00b4\u00c9\u00ca\u001a\u0010\u00e2\u001f\u00far\u007f\u00f2m\u0012\u00cdz\u00ca\u00fb\u00e8\u00db[\u0015";
        int n11 = "\u00e7%Z\u000b\u0018P\u0004\u00bb\bq\u00b4\u00c0\u00f5\u00b4\u00c9\u00ca\u001a\u0010\u00e2\u001f\u00far\u007f\u00f2m\u0012\u00cdz\u00ca\u00fb\u00e8\u00db[\u0015".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = EnumHolder91.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                Distance = new EnumHolder91(stringArray[WatermarkWidget], 0);
                Health = new EnumHolder91(stringArray[0], 1);
                FOV = new EnumHolder91(stringArray[1], WatermarkWidget);
                V = mxArray = new EnumHolder91[]{EnumHolder91.Distance, EnumHolder91.Health, EnumHolder91.FOV};
                i = EnumEntriesKt.enumEntries((Enum[])V);
                return;
            }
            n12 = string.charAt(n13);
        }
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

