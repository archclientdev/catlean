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
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import su.catlean.api.event.Event;
import su.catlean.gofra.Gofra;

public final class Render3DEventDepth
extends Event {
    @NotNull
    public static final Render3DEventDepth INSTANCE = new Render3DEventDepth();
    private static MatrixStack stack;
    private static Matrix4f projection;

    private Render3DEventDepth() {
    }

    @NotNull
    public final MatrixStack getStack() {
        MatrixStack matrixStack = stack;
        if (matrixStack != null) {
            return matrixStack;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stack");
        return null;
    }

    @NotNull
    public final Matrix4f getProjection() {
        Matrix4f matrix4f = projection;
        if (matrix4f != null) {
            return matrix4f;
        }
        Intrinsics.throwUninitializedPropertyAccessException("projection");
        return null;
    }

    public final boolean call(@NotNull MatrixStack stack, @NotNull Matrix4f projection) {
        Intrinsics.checkNotNullParameter(stack, "stack");
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.setCancelled(false);
        Render3DEventDepth.stack = stack;
        Render3DEventDepth.projection = projection;
        Gofra.INSTANCE.drain(this);
        return this.getCancelled();
    }
}

