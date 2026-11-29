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
import su.catlean.ReflectionUtil18;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ReflectionUtil07
implements Runnable {
    final int c;
    private static boolean J;
    private static final long a;

    public ReflectionUtil07(int $delay) {
        this.c = $delay;
    }

    @Override
    public final void run() {
        long l10 = a ^ 0x12037EFF6EBCL;
        long l11 = l10 ^ 0x2D65DBB0BC5CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Thread.sleep(this.c);
        boolean bl2 = false;
        boolean bl3 = true;
        try {
            Mc.H((short)n10, (short)n11, n12).executeSync((Runnable)ReflectionUtil18.E);
            if (!bl3) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-3482983053202289646L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void S(boolean bl2) {
        J = bl2;
    }

    public static boolean M() {
        return J;
    }

    public static boolean C() {
        boolean bl2 = ReflectionUtil07.M();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil07.a(numberFormatException);
        }
        return false;
    }

    static {
        a = KeyCombiner.a(4938901638994008550L, 4604968903032278862L, MethodHandles.lookup().lookupClass()).a(77539338752423L);
        long l10 = a ^ 0x779500125A62L;
        if (false) {
            ReflectionInterop.a("A", (boolean)true, (long)-302224437703196331L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

