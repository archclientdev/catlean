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
import net.minecraft.util.math.BlockPos;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Comparator22
implements Comparator {
    final double[] y;
    private static final long a = KeyCombiner.a(7418749683798114672L, 1434983308183541940L, MethodHandles.lookup().lookupClass()).a(226091073505275L);

    public Comparator22(double[] dArray) {
        this.y = dArray;
    }

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10 = a ^ 0xE5F3905279CL;
        long l11 = l10 ^ 0x63C0ADE58E98L;
        BlockPos blockPos = (BlockPos)a10;
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-8226022627279867341L, (long)l10);
        Comparable comparable = Double.valueOf(blockPos.toCenterPos().squaredDistanceTo(Mc.f(l11).getX() + this.y[0], Mc.f(l11).getY(), Mc.f(l11).getZ() + this.y[1]));
        blockPos = (BlockPos)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        try {
            n10 = ComparisonsKt.compareValues(comparable2, blockPos.toCenterPos().squaredDistanceTo(Mc.f(l11).getX() + this.y[0], Mc.f(l11).getY(), Mc.f(l11).getZ() + this.y[1]));
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-8232974387712340475L, (long)l10);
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

