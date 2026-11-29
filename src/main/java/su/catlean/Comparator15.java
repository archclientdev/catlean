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
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.AutoShear;

public final class Comparator15
implements Comparator {
    private static int C;
    private static final long a;

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10;
        long l11 = l10 = a ^ 0x32E39B34724EL;
        long l12 = l11 ^ 0x1797143A2299L;
        long l13 = l11 ^ 0x2E19E535AD8BL;
        Entity entity = (Entity)a10;
        boolean bl2 = false;
        int n11 = 35;
        Vec3d vec3d = Mc.f(l12).getEyePos();
        Intrinsics.checkNotNull(entity);
        Comparable comparable = Double.valueOf(vec3d.squaredDistanceTo(AutoShear.s.W(l13, entity)));
        entity = (Entity)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        try {
            Vec3d vec3d2 = Mc.f(l12).getEyePos();
            Intrinsics.checkNotNull(entity);
            n10 = ComparisonsKt.compareValues(comparable2, vec3d2.squaredDistanceTo(AutoShear.s.W(l13, entity)));
            if (n11 == 0) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)2431923172843184644L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static void i(int n10) {
        C = n10;
    }

    public static int P() {
        return C;
    }

    public static int F() {
        int n10 = Comparator15.P();
        try {
            if (n10 == 0) {
                return 35;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Comparator15.a(numberFormatException);
        }
        return 0;
    }

    static {
        a = KeyCombiner.a(4269656107029991229L, 6274688453943471652L, MethodHandles.lookup().lookupClass()).a(141833730622029L);
        long l10 = a ^ 0x71AC9F132016L;
        if (35 == 0) {
            ReflectionInterop.a("A", (int)35, (long)8303342484577689378L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

