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

import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.Event;

public final class BasicProjectionMatrixEvent
extends Event {
    @NotNull
    public static final BasicProjectionMatrixEvent INSTANCE = new BasicProjectionMatrixEvent();
    private static float ratio = 1.0f;
    private static float zoom = 1.0f;
    private static float zoomX = 1.0f;
    private static float zoomY = 1.0f;
    private static float fov = 1.0f;

    private BasicProjectionMatrixEvent() {
    }

    public final float getRatio() {
        return ratio;
    }

    public final void setRatio(float f10) {
        ratio = f10;
    }

    public final float getZoom() {
        return zoom;
    }

    public final void setZoom(float f10) {
        zoom = f10;
    }

    public final float getZoomX() {
        return zoomX;
    }

    public final void setZoomX(float f10) {
        zoomX = f10;
    }

    public final float getZoomY() {
        return zoomY;
    }

    public final void setZoomY(float f10) {
        zoomY = f10;
    }

    public final float getFov() {
        return fov;
    }

    public final void setFov(float f10) {
        fov = f10;
    }
}

