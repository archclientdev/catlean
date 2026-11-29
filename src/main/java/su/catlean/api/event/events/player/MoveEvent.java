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
package su.catlean.api.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class MoveEvent
extends Event {
    @NotNull
    public static final MoveEvent INSTANCE = new MoveEvent();
    private static double x;
    private static double y;
    private static double z;

    private MoveEvent() {
    }

    public final double getX() {
        return x;
    }

    public final void setX(double d10) {
        x = d10;
    }

    public final double getY() {
        return y;
    }

    public final void setY(double d10) {
        y = d10;
    }

    public final double getZ() {
        return z;
    }

    public final void setZ(double d10) {
        z = d10;
    }

    public final boolean call(double x10, double y10, double z10) {
        this.setCancelled(false);
        x = x10;
        y = y10;
        z = z10;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

