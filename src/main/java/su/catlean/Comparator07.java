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
import net.minecraft.util.math.Vec3d;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class Comparator07
implements Comparator {
    final Vec3d o;
    private static String c;
    private static final long a;

    public Comparator07(Vec3d vec3d) {
        this.o = vec3d;
    }

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10 = a ^ 0x44C15766AEF0L;
        BlockPos blockPos = (BlockPos)a10;
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)5721875097873854604L, (long)l10);
        Comparable comparable = Double.valueOf(blockPos.toCenterPos().distanceTo(this.o));
        blockPos = (BlockPos)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        try {
            n10 = ComparisonsKt.compareValues(comparable2, blockPos.toCenterPos().distanceTo(this.o));
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "y2c34b", (long)5745817732541596617L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static void u(String string) {
        c = string;
    }

    public static String w() {
        return c;
    }

    static {
        a = KeyCombiner.a(7677944814656431941L, 5381337213130833875L, MethodHandles.lookup().lookupClass()).a(136361745073028L);
        long l10 = a ^ 0x41CAC0EDEA8AL;
        if (ReflectionInterop.a("A", (long)797746394053473526L, (long)l10) != null) {
            ReflectionInterop.a("A", "ygnBQc", (long)848712765295232947L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

