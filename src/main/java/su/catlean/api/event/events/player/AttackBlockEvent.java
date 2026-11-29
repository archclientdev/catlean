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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class AttackBlockEvent
extends Event {
    @NotNull
    public static final AttackBlockEvent INSTANCE = new AttackBlockEvent();
    @NotNull
    private static Direction direction = Direction.UP;
    @NotNull
    private static BlockPos pos;

    private AttackBlockEvent() {
    }

    @NotNull
    public final Direction getDirection() {
        return direction;
    }

    public final void setDirection(@NotNull Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "<set-?>");
        AttackBlockEvent.direction = direction;
    }

    @NotNull
    public final BlockPos getPos() {
        return pos;
    }

    public final void setPos(@NotNull BlockPos blockPos) {
        Intrinsics.checkNotNullParameter(blockPos, "<set-?>");
        pos = blockPos;
    }

    public final boolean call(@NotNull Direction direction, @NotNull BlockPos pos) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(pos, "pos");
        this.setCancelled(false);
        AttackBlockEvent.pos = pos;
        AttackBlockEvent.direction = direction;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        BlockPos blockPos = BlockPos.ORIGIN;
        Intrinsics.checkNotNullExpressionValue(blockPos, "ZERO");
        pos = blockPos;
    }
}

