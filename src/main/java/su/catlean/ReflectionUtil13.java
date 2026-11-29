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
import su.catlean.EnumHolder19;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil13 {
    public static final int[] Y;
    private static int G;

    static {
        long l10 = KeyCombiner.a(6409825276344124041L, 5879231978013409601L, MethodHandles.lookup().lookupClass()).a(145228134951268L) ^ 0xD2FF5C9E0E2L;
        int[] nArray = new int[EnumHolder19.values().length];
        ReflectionInterop.a("A", (int)66, (long)-4032699096886956622L, (long)l10);
        try {
            nArray[EnumHolder19.NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder19.WHITE_LIST.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        Y = nArray;
    }

    public static void x(int n10) {
        G = n10;
    }

    public static int U() {
        return G;
    }

    public static int v() {
        int n10 = ReflectionUtil13.U();
        try {
            if (n10 == 0) {
                return 38;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil13.a(numberFormatException);
        }
        return 0;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

