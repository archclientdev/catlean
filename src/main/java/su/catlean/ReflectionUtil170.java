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
import su.catlean.RayTraceUtil;
import su.catlean.KeyCombiner;
import su.catlean.LambdaFn17;
import su.catlean.AutoCrystal;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil170
implements Runnable {
    final int e;
    final boolean X;
    private static int[] C;
    private static final long a;

    public ReflectionUtil170(int n10, boolean bl2) {
        this.e = n10;
        this.X = bl2;
    }

    @Override
    public final void run() {
        long l10;
        long l11 = l10 = a ^ 0x5286FDCC9A6BL;
        long l12 = l11 ^ 0x3A31A4FEC58CL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x59E5A3E21DDBL;
        int n13 = (int)(l13 >>> 32);
        int n14 = (int)(l13 << 32 >>> 48);
        int n15 = (int)(l13 << 48 >>> 48);
        Thread.sleep(this.e);
        String string = "[I@19ae2ee5";
        boolean bl2 = false;
        try {
            LambdaFn17.r(RayTraceUtil.t(n13, n14, AutoCrystal.V, (short)n15, LambdaFn17.X((short)n10, LambdaFn17.q, n11, n12), this.X));
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)336540838949734160L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void R(int[] nArray) {
        C = nArray;
    }

    public static int[] O() {
        return C;
    }

    static {
        a = KeyCombiner.a(435958886112885047L, 7875026119366948772L, MethodHandles.lookup().lookupClass()).a(225668756558551L);
        long l10 = a ^ 0x594693DF8F0AL;
        if ("[I@19ae2ee5" == null) {
            ReflectionInterop.a("A", (Object)new int[3], (long)1273111040752336537L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

