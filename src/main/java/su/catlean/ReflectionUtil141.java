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
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder89;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil141 {
    public static final int[] P;
    private static int y;

    static {
        long l10 = KeyCombiner.a(5524547192722206694L, 5717332869085337229L, MethodHandles.lookup().lookupClass()).a(119758827892435L) ^ 0x7986A6D9BA8FL;
        int[] nArray = new int[EnumHolder89.values().length];
        ReflectionInterop.a("A", (int)0, (long)2843213452075957404L, (long)l10);
        try {
            nArray[EnumHolder89.FLAT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder89.BOX.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder89.WIRE_FRAME.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder89.CROSS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        P = nArray;
    }

    public static void V(int n10) {
        y = n10;
    }

    public static int V() {
        return y;
    }

    public static int h() {
        int n10 = ReflectionUtil141.V();
        try {
            if (n10 == 0) {
                return 16;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil141.a(numberFormatException);
        }
        return 0;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

