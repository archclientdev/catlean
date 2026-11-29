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
import kotlin.jvm.internal.Intrinsics;
import su.catlean.StaffDetector;
import su.catlean.KeyCombiner;
import su.catlean.LambdaFn22;

public final class ReflectionUtil55
implements Runnable {
    final int O;
    final LambdaFn22 H;
    final String[] z;
    private static final long a = KeyCombiner.a(6529269022606870099L, 2131923539179481704L, MethodHandles.lookup().lookupClass()).a(51175896007736L);

    public ReflectionUtil55(int n10, LambdaFn22 r72, String[] stringArray) {
        this.O = n10;
        this.H = r72;
        this.z = stringArray;
    }

    @Override
    public final void run() {
        block6: {
            long l10;
            long l11 = l10 = a ^ 0x3FACB1F651B1L;
            long l12 = l11 ^ 0x7C183B112268L;
            long l13 = l11 ^ 0x2E2D1749952EL;
            long l14 = l11 ^ 0x76F25ACF1F6CL;
            Thread.sleep(this.O);
            String string = "[Lsu.catlean.ModuleBase;@6c33da7a";
            boolean bl2 = false;
            try {
                try {
                    try {
                        if (string == null) break block6;
                        String string2 = this.H.f(l14);
                        Intrinsics.checkNotNull(string2);
                        if (!StaffDetector.q(StaffDetector.N, string2, l13)) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    if (!StaffDetector.p().add(this.H)) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                StaffDetector.C(StaffDetector.N, this.z, l12);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

