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

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class HandModifyEvent
extends Event {
    @NotNull
    public static final HandModifyEvent INSTANCE = new HandModifyEvent();
    @NotNull
    private static Hand hand = Hand.MAIN_HAND;
    @NotNull
    private static MatrixStack stack = new MatrixStack();
    @NotNull
    private static ItemStack item;
    private static boolean eating;

    private HandModifyEvent() {
    }

    @NotNull
    public final Hand getHand() {
        return hand;
    }

    public final void setHand(@NotNull Hand hand) {
        Intrinsics.checkNotNullParameter(hand, "<set-?>");
        HandModifyEvent.hand = hand;
    }

    @NotNull
    public final MatrixStack getStack() {
        return stack;
    }

    public final void setStack(@NotNull MatrixStack matrixStack) {
        Intrinsics.checkNotNullParameter(matrixStack, "<set-?>");
        stack = matrixStack;
    }

    @NotNull
    public final ItemStack getItem() {
        return item;
    }

    public final void setItem(@NotNull ItemStack itemStack) {
        Intrinsics.checkNotNullParameter(itemStack, "<set-?>");
        item = itemStack;
    }

    public final boolean getEating() {
        return eating;
    }

    public final void setEating(boolean bl2) {
        eating = bl2;
    }

    public final boolean call(@NotNull Hand hand, @NotNull MatrixStack stack, @NotNull ItemStack item, boolean eating) {
        Intrinsics.checkNotNullParameter(hand, "hand");
        Intrinsics.checkNotNullParameter(stack, "stack");
        Intrinsics.checkNotNullParameter(item, "item");
        this.setCancelled(false);
        HandModifyEvent.stack = stack;
        HandModifyEvent.hand = hand;
        HandModifyEvent.item = item;
        HandModifyEvent.eating = eating;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }

    static {
        ItemStack itemStack = Items.AIR.getDefaultStack();
        Intrinsics.checkNotNullExpressionValue(itemStack, "getDefaultInstance(...)");
        item = itemStack;
    }
}

