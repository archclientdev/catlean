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
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil27;
import su.catlean.KeyCombiner;
import su.catlean.LambdaFn20;
import su.catlean.ReflectionUtil119;
import su.catlean.ReflectionInterop;

public final class ZseI1b {
    @NotNull
    public static final ZseI1b e;
    @NotNull
    private static final List r;
    private static boolean j;
    private static int X;
    private static String Z;
    private static final long a;

    private ZseI1b() {
    }

    @NotNull
    public final List y() {
        return r;
    }

    public final boolean A() {
        return j;
    }

    public final void y(boolean bl2) {
        j = bl2;
    }

    public final int m() {
        return X;
    }

    public final void V(int n10) {
        X = n10;
    }

    public final void s(long l10) {
        block5: {
            int n10;
            block4: {
                long l11 = (l10 = a ^ l10) ^ 0x4F855320D704L;
                CallSite callSite = ReflectionInterop.a("A", (long)-4909411025546051008L, (long)l10);
                try {
                    try {
                        n10 = j;
                        if (callSite == null) break block4;
                        if (n10 == 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    LambdaFn20.l(l11, ReflectionUtil27.P, ((ReflectionUtil119)r.get(X)).b());
                    n10 = (X + 1) % r.size();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            X = n10;
        }
    }

    static {
        a = KeyCombiner.a(3314588397579148494L, 4295940771979797833L, MethodHandles.lookup().lookupClass()).a(160745874461216L);
        long l10 = a ^ 0x498D10A65FA5L;
        e = new ZseI1b();
        ReflectionInterop.a("A", "ZseI1b", (long)1226186926501074059L, (long)l10);
        r = new ArrayList();
    }

    public static void A(String string) {
        Z = string;
    }

    public static String v() {
        return Z;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

