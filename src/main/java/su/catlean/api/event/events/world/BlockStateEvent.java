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
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class BlockStateEvent
extends Event {
    @NotNull
    public static final BlockStateEvent INSTANCE = new BlockStateEvent();
    private static BlockPos pos;
    @Nullable
    private static BlockState prevState;
    @Nullable
    private static BlockState state;

    private BlockStateEvent() {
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

    @Nullable
    public final BlockState getPrevState() {
        return prevState;
    }

    public final void setPrevState(@Nullable BlockState blockState) {
        prevState = blockState;
    }

    @Nullable
    public final BlockState getState() {
        return state;
    }

    public final boolean call(@NotNull BlockPos pos, @Nullable BlockState prevState, @Nullable BlockState state) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.setCancelled(false);
        BlockStateEvent.pos = pos;
        BlockStateEvent.state = state;
        BlockStateEvent.prevState = prevState;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

