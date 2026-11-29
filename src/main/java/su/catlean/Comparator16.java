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
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.util.math.BlockPos;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Comparator16
implements Comparator {
    private static int f;
    private static final long a;

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10 = a ^ 0x6EC8084C7F92L;
        long l11 = l10 ^ 0x1E3ABC38D620L;
        BlockPos blockPos = (BlockPos)a10;
        int n11 = 60;
        boolean bl2 = false;
        Comparable comparable = Double.valueOf(Mc.f(l11).squaredDistanceTo(blockPos.toCenterPos()));
        blockPos = (BlockPos)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        try {
            n10 = ComparisonsKt.compareValues(comparable2, Mc.f(l11).squaredDistanceTo(blockPos.toCenterPos()));
            if (n11 != 0) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-3096536386403494211L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static void g(int n10) {
        f = n10;
    }

    public static int N() {
        return f;
    }

    public static int w() {
        int n10 = Comparator16.N();
        try {
            if (n10 == 0) {
                return 118;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Comparator16.a(numberFormatException);
        }
        return 0;
    }

    static {
        a = KeyCombiner.a(8431461898767476420L, 5302618509037263943L, MethodHandles.lookup().lookupClass()).a(46377864826835L);
        long l10 = a ^ 0x52C47C52BBBDL;
        if (0 != 0) {
            ReflectionInterop.a("A", (int)60, (long)1239417145548722525L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

