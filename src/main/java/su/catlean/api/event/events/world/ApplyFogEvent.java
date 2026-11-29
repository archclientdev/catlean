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
package su.catlean.api.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector4f;
import su.catlean.api.event.Event;

public final class ApplyFogEvent
extends Event {
    @NotNull
    public static final ApplyFogEvent INSTANCE = new ApplyFogEvent();
    @NotNull
    private static Vector4f colorVec = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
    private static float eStart;
    private static float eEnd;
    private static float rStart;
    private static float rEnd;

    private ApplyFogEvent() {
    }

    @NotNull
    public final Vector4f getColorVec() {
        return colorVec;
    }

    public final void setColorVec(@NotNull Vector4f vector4f) {
        Intrinsics.checkNotNullParameter(vector4f, "<set-?>");
        colorVec = vector4f;
    }

    public final float getEStart() {
        return eStart;
    }

    public final void setEStart(float f10) {
        eStart = f10;
    }

    public final float getEEnd() {
        return eEnd;
    }

    public final void setEEnd(float f10) {
        eEnd = f10;
    }

    public final float getRStart() {
        return rStart;
    }

    public final void setRStart(float f10) {
        rStart = f10;
    }

    public final float getREnd() {
        return rEnd;
    }

    public final void setREnd(float f10) {
        rEnd = f10;
    }
}

