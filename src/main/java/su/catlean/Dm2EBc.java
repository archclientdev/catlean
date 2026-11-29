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
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.AutoRespawn;

public final class Dm2EBc
implements Runnable {
    final int N;
    private static String x;
    private static final long a;

    public Dm2EBc(int $delay) {
        this.N = $delay;
    }

    @Override
    public final void run() {
        long l10 = a ^ 0x2689142CEC56L;
        long l11 = l10 ^ 0x13038213A1D8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        Thread.sleep(this.N);
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-1297415440758199668L, (long)l10);
        AutoRespawn.v.f((char)n10, n11, (char)n12);
        CallSite callSite2 = callSite;
        try {
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-1317651475480367603L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void U(String string) {
        x = string;
    }

    public static String v() {
        return x;
    }

    static {
        a = KeyCombiner.a(5780929792202836939L, 4916170783263549135L, MethodHandles.lookup().lookupClass()).a(24621184865383L);
        long l10 = a ^ 0x237C82D3CF3AL;
        if (ReflectionInterop.a("A", (long)-3561605743687824928L, (long)l10) != null) {
            ReflectionInterop.a("A", "Dm2EBc", (long)-3584573360997568259L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

