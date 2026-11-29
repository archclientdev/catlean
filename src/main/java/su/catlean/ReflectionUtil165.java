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
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.TickFactorEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.IClientService;

public final class ReflectionUtil165
implements IClientService {
    @NotNull
    public static final ReflectionUtil165 E;
    private static float C;
    private static ModuleBase[] w;
    private static final long a;

    private ReflectionUtil165() {
    }

    public final float g() {
        return C;
    }

    public final void Q(float f10) {
        C = f10;
    }

    public final void a(float t10) {
        C = t10;
    }

    @Flow(priority=20)
    private final void j(PlayerUpdateEvent playerUpdateEvent) {
        this.a(1.0f);
    }

    @Flow
    private final void O(TickFactorEvent tickFactorEvent) {
        float f10;
        block3: {
            block4: {
                long l10 = a ^ 0xBA13AD8BE31L;
                String string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                try {
                    float f11 = C - 1.0f;
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (string == null) break block3;
                    if (f10 != false) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f10 = 1.0f;
                break block3;
            }
            f10 = 0.0f;
        }
        if (f10 != false) {
            return;
        }
        tickFactorEvent.setFactor(C);
        tickFactorEvent.cancel();
    }

    static {
        a = KeyCombiner.a(7998657642879881849L, 6392913708877163249L, MethodHandles.lookup().lookupClass()).a(234895209956660L);
        long l10 = a ^ 0x52B5247312FFL;
        E = new ReflectionUtil165();
        C = 1.0f;
        ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)556774230093513310L, (long)l10);
    }

    public static void x(ModuleBase[] k9Array) {
        w = k9Array;
    }

    public static ModuleBase[] V() {
        return w;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

