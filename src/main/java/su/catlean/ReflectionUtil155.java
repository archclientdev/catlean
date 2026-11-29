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
import su.catlean.EnumHolder60;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil155 {
    public static final int[] R;
    private static int f;

    static {
        long l10 = KeyCombiner.a(7189272306574524979L, 5066388238570573402L, MethodHandles.lookup().lookupClass()).a(222418733073841L) ^ 0x103AEE8A945FL;
        int[] nArray = new int[EnumHolder60.values().length];
        ReflectionInterop.a("A", (int)0, (long)1065947701986188102L, (long)l10);
        try {
            nArray[EnumHolder60.BREACH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder60.DENSITY.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        R = nArray;
    }

    public static void W(int n10) {
        f = n10;
    }

    public static int D() {
        return f;
    }

    public static int K() {
        int n10 = ReflectionUtil155.D();
        try {
            if (n10 == 0) {
                return 94;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil155.a(numberFormatException);
        }
        return 0;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

