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
import net.minecraft.util.hit.BlockHitResult;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Comparator10
implements Comparator {
    private static String l;
    private static final long a;

    public final int compare(Object a10, Object b10) {
        long l10 = a ^ 0x50A5EB00D755L;
        long l11 = l10 ^ 0x2D087370CBFCL;
        BlockHitResult blockHitResult = (BlockHitResult)a10;
        boolean bl2 = false;
        Comparable comparable = Double.valueOf(Mc.f(l11).getEyePos().squaredDistanceTo(blockHitResult.getPos()));
        blockHitResult = (BlockHitResult)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        return ComparisonsKt.compareValues(comparable2, Mc.f(l11).getEyePos().squaredDistanceTo(blockHitResult.getPos()));
    }

    public static void D(String string) {
        l = string;
    }

    public static String k() {
        return l;
    }

    static {
        a = KeyCombiner.a(3728423296149597951L, 5059592131721529824L, MethodHandles.lookup().lookupClass()).a(276518842872225L);
        long l10 = a ^ 0x847A0BBC91DL;
        if ("ODEWc" == null) {
            ReflectionInterop.a("A", "ODEWc", (long)-2991195571670117171L, (long)l10);
        }
    }
}

