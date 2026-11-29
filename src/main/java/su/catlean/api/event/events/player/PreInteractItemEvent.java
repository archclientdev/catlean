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
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class PreInteractItemEvent
extends Event {
    @NotNull
    public static final PreInteractItemEvent INSTANCE = new PreInteractItemEvent();
    @NotNull
    private static Hand hand = Hand.MAIN_HAND;

    private PreInteractItemEvent() {
    }

    @NotNull
    public final Hand getHand() {
        return hand;
    }

    public final void setHand(@NotNull Hand hand) {
        Intrinsics.checkNotNullParameter(hand, "<set-?>");
        PreInteractItemEvent.hand = hand;
    }

    public final boolean call(@NotNull Hand hand) {
        Intrinsics.checkNotNullParameter(hand, "hand");
        PreInteractItemEvent.hand = hand;
        this.setCancelled(false);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

