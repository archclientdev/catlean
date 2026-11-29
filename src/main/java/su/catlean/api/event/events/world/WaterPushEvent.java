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
package su.catlean.api.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class WaterPushEvent
extends Event {
    @NotNull
    public static final WaterPushEvent INSTANCE = new WaterPushEvent();
    private static BlockPos pos;
    private static FluidState state;
    private static Fluid fluid;
    public static Vec3d vec;

    private WaterPushEvent() {
    }

    @NotNull
    public final BlockPos getPos() {
        BlockPos blockPos = pos;
        if (blockPos != null) {
            return blockPos;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pos");
        return null;
    }

    @NotNull
    public final FluidState getState() {
        FluidState fluidState = state;
        if (fluidState != null) {
            return fluidState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("state");
        return null;
    }

    @NotNull
    public final Fluid getFluid() {
        Fluid fluid = WaterPushEvent.fluid;
        if (fluid != null) {
            return fluid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fluid");
        return null;
    }

    @NotNull
    public final Vec3d getVec() {
        Vec3d vec3d = vec;
        if (vec3d != null) {
            return vec3d;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vec");
        return null;
    }

    public final void setVec(@NotNull Vec3d vec3d) {
        Intrinsics.checkNotNullParameter(vec3d, "<set-?>");
        vec = vec3d;
    }

    public final boolean call(@NotNull BlockPos pos, @NotNull Fluid fluid, @NotNull FluidState state, @NotNull Vec3d vec) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(fluid, "fluid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(vec, "vec");
        this.setCancelled(false);
        WaterPushEvent.pos = pos;
        this.setVec(vec);
        WaterPushEvent.fluid = fluid;
        WaterPushEvent.state = state;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

