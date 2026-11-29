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
package su.catlean.api.event;

import org.jetbrains.annotations.NotNull;

public final class GofraState {
    @NotNull
    public static final GofraState INSTANCE = new GofraState();
    private static boolean modifyBuffer;
    private static boolean modifyCollisions;
    private static boolean shouldRender;
    private static boolean stopSwapBuffers;
    private static boolean xray;

    private GofraState() {
    }

    public final boolean getModifyBuffer() {
        return modifyBuffer;
    }

    public final void setModifyBuffer(boolean bl2) {
        modifyBuffer = bl2;
    }

    public final boolean getModifyCollisions() {
        return modifyCollisions;
    }

    public final void setModifyCollisions(boolean bl2) {
        modifyCollisions = bl2;
    }

    public final boolean getShouldRender() {
        return shouldRender;
    }

    public final void setShouldRender(boolean bl2) {
        shouldRender = bl2;
    }

    public final boolean getStopSwapBuffers() {
        return stopSwapBuffers;
    }

    public final void setStopSwapBuffers(boolean bl2) {
        stopSwapBuffers = bl2;
    }

    public final boolean getXray() {
        return xray;
    }

    public final void setXray(boolean bl2) {
        xray = bl2;
    }
}

