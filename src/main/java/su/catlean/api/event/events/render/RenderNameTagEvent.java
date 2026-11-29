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
import net.minecraft.client.render.entity.state.EntityRenderState;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class RenderNameTagEvent
extends Event {
    @NotNull
    public static final RenderNameTagEvent INSTANCE = new RenderNameTagEvent();
    public static EntityRenderState state;

    private RenderNameTagEvent() {
    }

    @NotNull
    public final EntityRenderState getState() {
        EntityRenderState entityRenderState = state;
        if (entityRenderState != null) {
            return entityRenderState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("state");
        return null;
    }

    public final void setState(@NotNull EntityRenderState entityRenderState) {
        Intrinsics.checkNotNullParameter(entityRenderState, "<set-?>");
        state = entityRenderState;
    }

    public final boolean call(@NotNull EntityRenderState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.setState(state);
        this.setCancelled(false);
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

