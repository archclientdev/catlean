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
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class InteractBlockEvent
extends Event {
    @NotNull
    public static final InteractBlockEvent INSTANCE = new InteractBlockEvent();
    public static Hand hand;
    public static BlockHitResult hitResult;

    private InteractBlockEvent() {
    }

    @NotNull
    public final Hand getHand() {
        Hand hand = InteractBlockEvent.hand;
        if (hand != null) {
            return hand;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hand");
        return null;
    }

    public final void setHand(@NotNull Hand hand) {
        Intrinsics.checkNotNullParameter(hand, "<set-?>");
        InteractBlockEvent.hand = hand;
    }

    @NotNull
    public final BlockHitResult getHitResult() {
        BlockHitResult blockHitResult = hitResult;
        if (blockHitResult != null) {
            return blockHitResult;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hitResult");
        return null;
    }

    public final void setHitResult(@NotNull BlockHitResult blockHitResult) {
        Intrinsics.checkNotNullParameter(blockHitResult, "<set-?>");
        hitResult = blockHitResult;
    }

    public final boolean call(@NotNull Hand hand, @NotNull BlockHitResult hitResult) {
        Intrinsics.checkNotNullParameter(hand, "hand");
        Intrinsics.checkNotNullParameter(hitResult, "hitResult");
        this.setHand(hand);
        this.setHitResult(hitResult);
        this.setCancelled(false);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

