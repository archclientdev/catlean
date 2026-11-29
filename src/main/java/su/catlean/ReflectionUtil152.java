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
import org.jetbrains.annotations.NotNull;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.render.SplashOverlayEvent;
import su.catlean.Icon;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.Easing;

public final class ReflectionUtil152 {
    @NotNull
    public static final ReflectionUtil152 F;
    @NotNull
    private static final Icon H;
    @NotNull
    private static final ClickGuiState e;

    private ReflectionUtil152() {
    }

    @Flow
    private final void R(SplashOverlayEvent splashOverlayEvent) {
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10;
        long l11 = l10 = KeyCombiner.a(9143945666992862686L, 2422238716388891554L, MethodHandles.lookup().lookupClass()).a(190030711104420L) ^ 0x2150F88C8B9AL;
        long l12 = l11 ^ 0x1EFF279C7A28L;
        long l13 = l11 ^ 0x6839E7D6E34AL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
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
        byte[] byArray3 = cipher.doFinal("\u008f~\u00ca\f\u00111\u0005\u00d5".getBytes("ISO-8859-1"));
        String string = ReflectionUtil152.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        for (int i11 = 1; i11 < 8; ++i11) {
            byArray5 = byArray5;
            byArray5[i11] = (byte)(l10 << i11 * 8 >>> 56);
        }
        cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[WatermarkWidget];
        int n13 = 0;
        String string2 = "\u001a\u00b6D\u00e9\u00ee\u00b6\u00c5i\u0097\u00f3\u00ea\u00a9^f\u0097\u00e4";
        int n14 = "\u001a\u00b6D\u00e9\u00ee\u00b6\u00c5i\u0097\u00f3\u00ea\u00a9^f\u0097\u00e4".length();
        int n15 = 0;
        do {
            byte[] byArray6 = string2.substring(n15, n15 += 8).getBytes("ISO-8859-1");
            int n16 = n13++;
            long l14 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l14 >>> 56), (byte)(l14 >>> 48), (byte)(l14 >>> 40), (byte)(l14 >>> 32), (byte)(l14 >>> 24), (byte)(l14 >>> 16), (byte)(l14 >>> 8), (byte)l14});
            lArray[n16] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n15 < n14);
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l10 >>> 56);
        int n17 = 1;
        while (true) {
            if (n17 >= 8) {
                cipher3.init(WatermarkWidget, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
                long l15 = 4203707537171831756L;
                byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l15 >>> 56), (byte)(l15 >>> 48), (byte)(l15 >>> 40), (byte)(l15 >>> 32), (byte)(l15 >>> 24), (byte)(l15 >>> 16), (byte)(l15 >>> 8), (byte)l15});
                long l16 = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
                F = new ReflectionUtil152();
                H = new Icon(string, l12, (int)lArray[0], (int)lArray[1]);
                e = new ClickGuiState(Easing.OUT_QUINT, l16, (short)n10, (short)n11, n12);
                return;
            }
            byArray9 = byArray9;
            byArray9[n17] = (byte)(l10 << n17 * 8 >>> 56);
            ++n17;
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

