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

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil103 {
    @NotNull
    private final List U;
    private static final long a = KeyCombiner.a(7486788720000270763L, 157762055899316703L, MethodHandles.lookup().lookupClass()).a(239673501231612L);
    private static final String b;

    public ReflectionUtil103(@NotNull List suggestions, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(suggestions, b);
        this.U = suggestions;
    }

    @Nullable
    public final String c(@NotNull String s10, long a10) {
        Object v02;
        block3: {
            a10 = a ^ a10;
            Intrinsics.checkNotNullParameter(s10, "s");
            Iterable iterable = this.U;
            boolean bl2 = false;
            Iterator iterator2 = iterable.iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)-681885053757284445L, (long)a10);
            block0: while (iterator2.hasNext()) {
                v02 = iterator2.next();
                block1: while (true) {
                    Object var8_7;
                    Object v12 = var8_7 = v02;
                    do {
                        String string = v12;
                        boolean bl3 = false;
                        if (!StringsKt.startsWith$default(string, s10, false, WatermarkWidget, null)) continue block0;
                        v02 = var8_7;
                        if (a10 < 0L) continue block1;
                    } while (callSite == null);
                    break;
                }
                break block3;
            }
            v02 = null;
        }
        return v02;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x121AE0062C6BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00a8\u0014U\u00bap\u00b6\u00a8\u00b0[\u00b4\u00bb\u008aM\u00ecF>".getBytes("ISO-8859-1"));
                b = ReflectionUtil103.a(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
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

