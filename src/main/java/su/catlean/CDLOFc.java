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
import su.catlean.Notifications;
import su.catlean.KeyCombiner;
import su.catlean.Blink;
import su.catlean.ElytraTarget;
import su.catlean.ReflectionInterop;

public final class CDLOFc
implements Runnable {
    final int q;
    private static String Q;
    private static final long a;

    public CDLOFc(int $delay) {
        this.q = $delay;
    }

    @Override
    public final void run() {
        long l10;
        block7: {
            block8: {
                long l11 = l10 = a ^ 0x367102E9DB4CL;
                long l12 = l11 ^ 0x40366AF6C464L;
                int n10 = (int)(l12 >>> 32);
                int n11 = (int)(l12 << 32 >>> 40);
                int n12 = (int)(l12 << 56 >>> 56);
                long l13 = l11 ^ 0x29C7E8C3DE96L;
                long l14 = l11 ^ 0x3E71F98C408AL;
                Thread.sleep(this.q);
                boolean bl2 = false;
                ElytraTarget.M(false);
                Notifications.e.v(true);
                String string = "CDLOFc";
                try {
                    try {
                        Blink.B.l(n10, n11, (byte)n12);
                        ElytraTarget.h(false);
                        if (string == null) break block7;
                        if (!ElytraTarget.K(l14, ElytraTarget.S)) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Blink.B.N(l13);
                    ElytraTarget.h(true);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Notifications.e.v(false);
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "u4fpwb", (long)1360157279718485974L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void g(String string) {
        Q = string;
    }

    public static String x() {
        return Q;
    }

    static {
        a = KeyCombiner.a(2676115134097157885L, 714672636302465212L, MethodHandles.lookup().lookupClass()).a(212086512318789L);
        long l10 = a ^ 0x1CF819F549B1L;
        if ("CDLOFc" == null) {
            ReflectionInterop.a("A", "CDLOFc", (long)-9215185760681673429L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

