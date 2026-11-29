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
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.Event;

public final class RenderToolTipEvent
extends Event {
    @NotNull
    public static final RenderToolTipEvent INSTANCE = new RenderToolTipEvent();
    @Nullable
    private static ItemStack stack;
    @Nullable
    private static DrawContext context;
    private static int mouseX;
    private static int mouseY;

    private RenderToolTipEvent() {
    }

    @Nullable
    public final ItemStack getStack() {
        return stack;
    }

    public final void setStack(@Nullable ItemStack itemStack) {
        stack = itemStack;
    }

    @Nullable
    public final DrawContext getContext() {
        return context;
    }

    public final void setContext(@Nullable DrawContext drawContext) {
        context = drawContext;
    }

    public final int getMouseX() {
        return mouseX;
    }

    public final void setMouseX(int n10) {
        mouseX = n10;
    }

    public final int getMouseY() {
        return mouseY;
    }

    public final void setMouseY(int n10) {
        mouseY = n10;
    }

    public final void call(@NotNull ItemStack stack, @NotNull DrawContext context, int mouseX, int mouseY) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        Intrinsics.checkNotNullParameter(context, "context");
        RenderToolTipEvent.stack = stack;
        RenderToolTipEvent.context = context;
        RenderToolTipEvent.mouseX = mouseX;
        RenderToolTipEvent.mouseY = mouseY;
        this.call();
    }
}

