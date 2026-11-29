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
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class CalcBlockBreakingDeltaEvent
extends Event {
    @NotNull
    public static final CalcBlockBreakingDeltaEvent INSTANCE = new CalcBlockBreakingDeltaEvent();
    public static BlockPos blockPos;
    public static BlockState state;
    private static float delta;

    private CalcBlockBreakingDeltaEvent() {
    }

    @NotNull
    public final BlockPos getBlockPos() {
        BlockPos blockPos = CalcBlockBreakingDeltaEvent.blockPos;
        if (blockPos != null) {
            return blockPos;
        }
        Intrinsics.throwUninitializedPropertyAccessException("blockPos");
        return null;
    }

    public final void setBlockPos(@NotNull BlockPos blockPos) {
        Intrinsics.checkNotNullParameter(blockPos, "<set-?>");
        CalcBlockBreakingDeltaEvent.blockPos = blockPos;
    }

    @NotNull
    public final BlockState getState() {
        BlockState blockState = state;
        if (blockState != null) {
            return blockState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("state");
        return null;
    }

    public final void setState(@NotNull BlockState blockState) {
        Intrinsics.checkNotNullParameter(blockState, "<set-?>");
        state = blockState;
    }

    public final float getDelta() {
        return delta;
    }

    public final void setDelta(float f10) {
        delta = f10;
    }

    public final boolean call(@NotNull BlockPos pos, @NotNull BlockState state) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(state, "state");
        this.setCancelled(false);
        this.setBlockPos(pos);
        INSTANCE.setState(state);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

