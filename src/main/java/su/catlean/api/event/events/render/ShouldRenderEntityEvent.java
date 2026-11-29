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
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class ShouldRenderEntityEvent
extends Event {
    @NotNull
    public static final ShouldRenderEntityEvent INSTANCE = new ShouldRenderEntityEvent();
    public static Entity entity;

    private ShouldRenderEntityEvent() {
    }

    @NotNull
    public final Entity getEntity() {
        Entity entity = ShouldRenderEntityEvent.entity;
        if (entity != null) {
            return entity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entity");
        return null;
    }

    public final void setEntity(@NotNull Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "<set-?>");
        ShouldRenderEntityEvent.entity = entity;
    }

    public final boolean call(@NotNull Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.setCancelled(false);
        this.setEntity(entity);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

