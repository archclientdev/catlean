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
package su.catlean.api.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class ScreenMouseCoordsEvent
extends Event {
    @NotNull
    public static final ScreenMouseCoordsEvent INSTANCE = new ScreenMouseCoordsEvent();
    private static int x;
    private static int y;

    private ScreenMouseCoordsEvent() {
    }

    public final int getX() {
        return x;
    }

    public final void setX(int n10) {
        x = n10;
    }

    public final int getY() {
        return y;
    }

    public final void setY(int n10) {
        y = n10;
    }

    public final boolean call(int x10, int y10) {
        this.setCancelled(false);
        Gofra.INSTANCE.drain(this);
        x = x10;
        y = y10;
        return this.getCancelled();
    }
}

