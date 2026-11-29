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
import su.catlean.EnumHolder20;
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder101;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil26 {
    public static final int[] a;
    public static final int[] f;
    private static int R;

    static {
        long l10 = KeyCombiner.a(2794587540947827298L, 2121438797747952449L, MethodHandles.lookup().lookupClass()).a(77727927158130L) ^ 0x3B945D63BCF0L;
        int[] nArray = new int[EnumHolder101.values().length];
        ReflectionInterop.a("A", (int)74, (long)-6035583992680999630L, (long)l10);
        try {
            nArray[EnumHolder101.SEQUENTIAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder101.VANILLA.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder101.GRIM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        a = nArray;
        nArray = new int[EnumHolder20.values().length];
        try {
            nArray[c.Inventory.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[c.Normal.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[c.Silent.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        f = nArray;
    }

    public static void t(int n10) {
        R = n10;
    }

    public static int R() {
        return R;
    }

    public static int k() {
        int n10 = ReflectionUtil26.R();
        try {
            if (n10 == 0) {
                return 111;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil26.a(numberFormatException);
        }
        return 0;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

