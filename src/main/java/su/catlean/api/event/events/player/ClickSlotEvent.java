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
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class ClickSlotEvent
extends Event {
    @NotNull
    public static final ClickSlotEvent INSTANCE = new ClickSlotEvent();
    @NotNull
    private static SlotActionType action = SlotActionType.PICKUP;
    private static int RotationUtil;
    private static int button;
    private static int syncId;

    private ClickSlotEvent() {
    }

    @NotNull
    public final SlotActionType getAction() {
        return action;
    }

    public final void setAction(@NotNull SlotActionType slotActionType) {
        Intrinsics.checkNotNullParameter(slotActionType, "<set-?>");
        action = slotActionType;
    }

    public final int getId() {
        return RotationUtil;
    }

    public final void setId(int n10) {
        RotationUtil = n10;
    }

    public final int getButton() {
        return button;
    }

    public final void setButton(int n10) {
        button = n10;
    }

    public final int getSyncId() {
        return syncId;
    }

    public final void setSyncId(int n10) {
        syncId = n10;
    }

    public final boolean call(@NotNull SlotActionType action, int id2, int button, int syncId) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.setCancelled(false);
        ClickSlotEvent.action = action;
        RotationUtil = id2;
        ClickSlotEvent.button = button;
        ClickSlotEvent.syncId = syncId;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

