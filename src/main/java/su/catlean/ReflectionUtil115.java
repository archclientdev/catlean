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
import java.util.List;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ApiClient;

public final class ReflectionUtil115
implements Runnable {
    final int q;
    private static final long a = KeyCombiner.a(8788001938540053143L, 1013600714851803332L, MethodHandles.lookup().lookupClass()).a(117812164931134L);

    public ReflectionUtil115(int $delay) {
        this.q = $delay;
    }

    @Override
    public final void run() {
        long l10 = a ^ 0x7CCE67116C6DL;
        long l11 = l10 ^ 0x16FF40F3F3BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)4945711097694645591L, (long)l10);
        Thread.sleep(this.q);
        boolean bl2 = false;
        List list = ApiClient.ReflectionUtil90.l((char)n10, n11, n12);
        ApiClient.S().clear();
        ApiClient.S().addAll(list);
        CallSite callSite2 = callSite;
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[5], (long)4967925186617803404L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

