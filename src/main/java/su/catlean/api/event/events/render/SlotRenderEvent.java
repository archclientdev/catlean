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
import net.minecraft.screen.slot.Slot;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;

public final class SlotRenderEvent
extends Event {
    @NotNull
    public static final SlotRenderEvent INSTANCE = new SlotRenderEvent();
    public static DrawContext context;
    public static Slot slot;

    private SlotRenderEvent() {
    }

    @NotNull
    public final DrawContext getContext() {
        DrawContext drawContext = context;
        if (drawContext != null) {
            return drawContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void setContext(@NotNull DrawContext drawContext) {
        Intrinsics.checkNotNullParameter(drawContext, "<set-?>");
        context = drawContext;
    }

    @NotNull
    public final Slot getSlot() {
        Slot slot = SlotRenderEvent.slot;
        if (slot != null) {
            return slot;
        }
        Intrinsics.throwUninitializedPropertyAccessException("slot");
        return null;
    }

    public final void setSlot(@NotNull Slot slot) {
        Intrinsics.checkNotNullParameter(slot, "<set-?>");
        SlotRenderEvent.slot = slot;
    }
}

