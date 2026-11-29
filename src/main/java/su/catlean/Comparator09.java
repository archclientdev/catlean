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
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Comparator09
implements Comparator {
    private static ModuleBase[] j;
    private static final long a;

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10 = a ^ 0x36BEE188A53FL;
        long l11 = l10 ^ 0x753A08B0478BL;
        BlockHitResult blockHitResult = (BlockHitResult)a10;
        boolean bl2 = false;
        String string = "[Lsu.catlean.ModuleBase;@38cb1606";
        Comparable comparable = Double.valueOf(Mc.f(l11).getEyePos().squaredDistanceTo(blockHitResult.getPos()));
        blockHitResult = (BlockHitResult)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        try {
            n10 = ComparisonsKt.compareValues(comparable2, Mc.f(l11).getEyePos().squaredDistanceTo(blockHitResult.getPos()));
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)4948769417322399510L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static void w(ModuleBase[] k9Array) {
        j = k9Array;
    }

    public static ModuleBase[] q() {
        return j;
    }

    static {
        a = KeyCombiner.a(8214287374555266212L, 2283519006373280953L, MethodHandles.lookup().lookupClass()).a(189432807722338L);
        long l10 = a ^ 0xC7B91FFC54AL;
        if ("[Lsu.catlean.ModuleBase;@38cb1606" == null) {
            ReflectionInterop.a("A", (Object)new ModuleBase[4], (long)2594690464933497609L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

