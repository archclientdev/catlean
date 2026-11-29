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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class Comparator04
implements Comparator {
    final PlayerEntity k;
    private static boolean F;
    private static final long a;

    public Comparator04(PlayerEntity playerEntity) {
        this.k = playerEntity;
    }

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10 = a ^ 0x5C58FEFDA50FL;
        BlockPos blockPos = (BlockPos)a10;
        boolean bl2 = false;
        Comparable comparable = Double.valueOf(this.k.getEyePos().distanceTo(blockPos.toCenterPos()));
        blockPos = (BlockPos)b10;
        Comparable comparable2 = comparable;
        boolean bl3 = false;
        bl2 = false;
        try {
            n10 = ComparisonsKt.compareValues(comparable2, this.k.getEyePos().distanceTo(blockPos.toCenterPos()));
            if (bl3) {
                ReflectionInterop.a("A", (Object)new int[3], (long)5595063374916521502L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static void n(boolean bl2) {
        F = bl2;
    }

    public static boolean L() {
        return F;
    }

    public static boolean X() {
        boolean bl2 = Comparator04.L();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Comparator04.a(numberFormatException);
        }
        return false;
    }

    static {
        a = KeyCombiner.a(3581913497079539846L, 7384688629722354694L, MethodHandles.lookup().lookupClass()).a(166961700393957L);
        long l10 = a ^ 0x3BA1F61871B0L;
        if (!true) {
            ReflectionInterop.a("A", (boolean)true, (long)-7394020212507339468L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

