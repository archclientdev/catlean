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
import su.catlean.EntityUtil10;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class DPHU6b
implements Comparator {
    private static final long a = KeyCombiner.a(6828355320232571784L, 2555990243528759003L, MethodHandles.lookup().lookupClass()).a(275005749673848L);

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10;
        long l11 = l10 = a ^ 0x14B56054C92DL;
        long l12 = l11 ^ 0x361DA90E03L;
        long l13 = l11 ^ 0x76177E085362L;
        EntityUtil10 cf2 = (EntityUtil10)b10;
        boolean bl2 = false;
        Comparable comparable = Double.valueOf(Mc.f(l12).squaredDistanceTo(cf2.G(l13)));
        cf2 = (EntityUtil10)a10;
        Comparable comparable2 = comparable;
        bl2 = false;
        String string = "ayd0bb";
        try {
            n10 = ComparisonsKt.compareValues(comparable2, Mc.f(l12).squaredDistanceTo(cf2.G(l13)));
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "DPHU6b", (long)965448103483702429L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

