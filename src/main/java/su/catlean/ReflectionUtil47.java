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
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Formatting;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Translator;

public final class ReflectionUtil47
implements Runnable {
    final int l;
    final String P;
    private static final long a = KeyCombiner.a(8541387083303561464L, 8010364104486648201L, MethodHandles.lookup().lookupClass()).a(162520564358164L);
    private static final String b;

    public ReflectionUtil47(int n10, String string) {
        this.l = n10;
        this.P = string;
    }

    @Override
    public final void run() {
        long l10;
        long l11 = l10 = a ^ 0x57AABF8F7DACL;
        long l12 = l11 ^ 0x44AC995671D9L;
        long l13 = l11 ^ 0x23C94ABD86D7L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        long l14 = l11 ^ 0x26CC35D2B655L;
        Thread.sleep(this.l);
        String string = "[Ljava.lang.String;@69a2b3b6";
        boolean bl2 = false;
        try {
            ModuleBase k92 = Translator.c;
            String string2 = Translator.R(Translator.c, l14).name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string2, b);
            ItemUtil07.F(k92, n10, n11, Formatting.WHITE + Translator.T(Translator.c, l12, this.P, string2), false, WatermarkWidget, null, n12);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[4], (long)5877676831237237777L, (long)l10);
            }
        }
        catch (Exception exception) {
            throw new Exception();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x637DEE20E912L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0080\u00b4T3p+\u0084\u00ca>E\u00e3\u00aap\u0012/=\u00da\u00f3\u00f3\u0089\u0084\u00e2\u00f4\u0082".getBytes("ISO-8859-1"));
                b = ReflectionUtil47.a(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
    }

    private static Exception a(Exception exception) {
        return exception;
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

