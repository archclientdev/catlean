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
import kotlin.jvm.internal.Intrinsics;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

public final class CatLeanKt {
    @NotNull
    public static final String f;
    @NotNull
    private static final ModContainer c;

    @NotNull
    public static final ModContainer I() {
        return c;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(5072311737292457092L, 1171462091312301061L, MethodHandles.lookup().lookupClass()).a(30394075994441L) ^ 0xDDA8A702F6L;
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
        String string = "\u00a1\u00f0\u00d6\u00fe\u00f5\AMBIG:CatLean,CatLeanKt,LoadingPanel,PreLaunch\u0091\b\u00a1\u00f0\u00d6\u00fe\u00f5\AMBIG:CatLean,CatLeanKt,LoadingPanel,PreLaunch\u0091\u0018\u00f2\u00c0\u00fd0\u00ba\u00dc\u0091\u001a\u0088SF*\u00bfc\u00d3\u00ad\u0011\b\u00d2\u00b701\u00b4\u000e";
        int n11 = "\u00a1\u00f0\u00d6\u00fe\u00f5\AMBIG:CatLean,CatLeanKt,LoadingPanel,PreLaunch\u0091\b\u00a1\u00f0\u00d6\u00fe\u00f5\AMBIG:CatLean,CatLeanKt,LoadingPanel,PreLaunch\u0091\u0018\u00f2\u00c0\u00fd0\u00ba\u00dc\u0091\u001a\u0088SF*\u00bfc\u00d3\u00ad\u0011\b\u00d2\u00b701\u00b4\u000e".length();
        int n12 = 8;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = CatLeanKt.a(byArray3).intern();
            if ((n13 += n12) >= n11) {
                f = stringArray[1];
                Object t10 = FabricLoader.getInstance().getModContainer(stringArray[0]).orElseThrow();
                Intrinsics.checkNotNullExpressionValue(t10, stringArray[WatermarkWidget]);
                c = (ModContainer)t10;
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

