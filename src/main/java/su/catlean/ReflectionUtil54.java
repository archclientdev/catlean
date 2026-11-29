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
import su.catlean.EnumHolder59;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil54 {
    public static final int[] y;
    private static int[] v;

    static {
        long l10 = KeyCombiner.a(3589242374257113013L, 1529917099467453600L, MethodHandles.lookup().lookupClass()).a(147854776948141L) ^ 0x3CB01D9843B1L;
        int[] nArray = new int[EnumHolder59.values().length];
        ReflectionInterop.a("A", null, (long)-2926257618270201399L, (long)l10);
        try {
            nArray[EnumHolder59.Vanilla.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder59.GRIM_GLIDE.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        y = nArray;
    }

    public static void y(int[] nArray) {
        v = nArray;
    }

    public static int[] u() {
        return v;
    }
}

