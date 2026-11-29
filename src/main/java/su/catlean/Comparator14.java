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
import kotlin.jvm.internal.Intrinsics;
import su.catlean.StaffDetector;
import su.catlean.KeyCombiner;
import su.catlean.LambdaFn22;

public final class Comparator14
implements Comparator {
    private static final long a = KeyCombiner.a(8801757665734541950L, 3524024994207294832L, MethodHandles.lookup().lookupClass()).a(161715230575167L);

    public final int compare(Object a10, Object b10) {
        long l10 = a ^ 0x68BB13126CE6L;
        long l11 = l10 ^ 0x30E95413623FL;
        LambdaFn22 r72 = (LambdaFn22)a10;
        boolean bl2 = false;
        Intrinsics.checkNotNull(r72);
        Comparable comparable = Integer.valueOf(StaffDetector.A(StaffDetector.N, l11, r72));
        r72 = (LambdaFn22)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        Intrinsics.checkNotNull(r72);
        return ComparisonsKt.compareValues(comparable2, StaffDetector.A(StaffDetector.N, l11, r72));
    }
}

