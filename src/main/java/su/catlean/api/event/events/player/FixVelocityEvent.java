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

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class FixVelocityEvent
extends Event {
    @NotNull
    public static final FixVelocityEvent INSTANCE = new FixVelocityEvent();
    @NotNull
    private static Vec3d movementInput = new Vec3d(0.0, 0.0, 0.0);
    private static float speed;
    private static float yaw;
    @NotNull
    private static Vec3d velocity;

    private FixVelocityEvent() {
    }

    @NotNull
    public final Vec3d getMovementInput() {
        return movementInput;
    }

    public final void setMovementInput(@NotNull Vec3d vec3d) {
        Intrinsics.checkNotNullParameter(vec3d, "<set-?>");
        movementInput = vec3d;
    }

    public final float getSpeed() {
        return speed;
    }

    public final void setSpeed(float f10) {
        speed = f10;
    }

    public final float getYaw() {
        return yaw;
    }

    public final void setYaw(float f10) {
        yaw = f10;
    }

    @NotNull
    public final Vec3d getVelocity() {
        return velocity;
    }

    public final void setVelocity(@NotNull Vec3d vec3d) {
        Intrinsics.checkNotNullParameter(vec3d, "<set-?>");
        velocity = vec3d;
    }

    public final boolean call(@NotNull Vec3d movementInput, float speed, float yaw) {
        Intrinsics.checkNotNullParameter(movementInput, "movementInput");
        this.setCancelled(false);
        FixVelocityEvent.movementInput = movementInput;
        FixVelocityEvent.speed = speed;
        FixVelocityEvent.yaw = yaw;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        velocity = new Vec3d(0.0, 0.0, 0.0);
    }
}

