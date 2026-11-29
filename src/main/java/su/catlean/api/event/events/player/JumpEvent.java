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

public final class JumpEvent
extends Event {
    @NotNull
    public static final JumpEvent INSTANCE = new JumpEvent();
    private static float yaw;
    private static float y;
    private static float EnumHolder155;

    private JumpEvent() {
    }

    public final float getYaw() {
        return yaw;
    }

    public final void setYaw(float f10) {
        yaw = f10;
    }

    public final float getY() {
        return y;
    }

    public final void setY(float f10) {
        y = f10;
    }

    public final float getXz() {
        return EnumHolder155;
    }

    public final void setXz(float f10) {
        EnumHolder155 = f10;
    }

    public final boolean call(float yaw, float y10, float xz2) {
        this.setCancelled(false);
        JumpEvent.yaw = yaw;
        y = y10;
        EnumHolder155 = xz2;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

