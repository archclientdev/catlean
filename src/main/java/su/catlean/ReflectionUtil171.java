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
import su.catlean.EnumHolder100;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil171 {
    public static final int[] R;
    private static String b;

    static {
        long l10 = KeyCombiner.a(2631764205036119900L, 3203756749741640638L, MethodHandles.lookup().lookupClass()).a(53703713589665L) ^ 0x951BC07205BL;
        int[] nArray = new int[EnumHolder100.values().length];
        ReflectionInterop.a("A", null, (long)2385326696366048070L, (long)l10);
        try {
            nArray[EnumHolder100.GHOST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder100.DEFAULT.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        R = nArray;
    }

    public static void g(String string) {
        b = string;
    }

    public static String x() {
        return b;
    }
}

