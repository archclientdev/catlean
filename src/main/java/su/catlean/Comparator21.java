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
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import su.catlean.KeyCombiner;
import su.catlean.WorldUtil05;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Comparator21
implements Comparator {
    private static final long a = KeyCombiner.a(2153370339194859853L, 2209776698308319670L, MethodHandles.lookup().lookupClass()).a(281388878456478L);

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10 = a ^ 0x30602C757E2BL;
        long l11 = l10 ^ 0x2D2C18ED5E38L;
        WorldUtil05 mo2 = (WorldUtil05)a10;
        boolean bl2 = false;
        Comparable comparable = Double.valueOf(Mc.f(l11).squaredDistanceTo(mo2.W().toCenterPos()));
        mo2 = (WorldUtil05)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)6760943360315235213L, (long)l10);
        try {
            n10 = ComparisonsKt.compareValues(comparable2, Mc.f(l11).squaredDistanceTo(mo2.W().toCenterPos()));
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[5], (long)6717204520363496669L, (long)l10);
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

