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
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn27;

public final class ReflectionUtil168 {
    private static boolean n;

    private ReflectionUtil168() {
    }

    @NotNull
    public final x k() {
        return new LambdaFn27();
    }

    public ReflectionUtil168(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    public static void E(boolean bl2) {
        n = bl2;
    }

    public static boolean L() {
        return n;
    }

    public static boolean w() {
        boolean bl2 = ReflectionUtil168.L();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil168.a(numberFormatException);
        }
        return false;
    }

    static {
        long l10 = KeyCombiner.a(1888173729241134745L, 7660538205935996721L, MethodHandles.lookup().lookupClass()).a(91029619677259L) ^ 0x142BB16A5054L;
        if (ReflectionInterop.a("A", (long)7709264729216437985L, (long)l10) == false) {
            ReflectionInterop.a("A", (boolean)true, (long)7699506544873279364L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

