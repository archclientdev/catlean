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
package su.catlean.mixins.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import su.catlean.api.event.GetFogBufferEvent;
import su.catlean.api.event.events.world.ApplyFogEvent;

@Mixin(value={FogRenderer.class})
public abstract class FogRendererMixin {
    @ModifyVariable(method={"method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, GuiLayoutManager=@At(value="HEAD"), argsOnly=true)
    private Vector4f applyFogHook(Vector4f original) {
        if (original.w != 0.0f && ApplyFogEvent.INSTANCE.call()) {
            return ApplyFogEvent.INSTANCE.getColorVec();
        }
        return original;
    }

    @ModifyVariable(method={"method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, GuiLayoutManager=@At(value="HEAD"), argsOnly=true, index=4)
    private float modifyEnvironmentalStart(float value) {
        if (ApplyFogEvent.INSTANCE.call()) {
            return ApplyFogEvent.INSTANCE.getEStart();
        }
        return value;
    }

    @ModifyVariable(method={"method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, GuiLayoutManager=@At(value="HEAD"), argsOnly=true, index=5)
    private float envEndHook(float value) {
        if (ApplyFogEvent.INSTANCE.call()) {
            return ApplyFogEvent.INSTANCE.getEEnd();
        }
        return value;
    }

    @ModifyVariable(method={"method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, GuiLayoutManager=@At(value="HEAD"), argsOnly=true, index=6)
    private float renderStartHook(float value) {
        if (ApplyFogEvent.INSTANCE.call()) {
            return ApplyFogEvent.INSTANCE.getRStart();
        }
        return value;
    }

    @ModifyVariable(method={"method_71110(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"}, GuiLayoutManager=@At(value="HEAD"), argsOnly=true, index=7)
    private float renderEndHook(float value) {
        if (ApplyFogEvent.INSTANCE.call()) {
            return ApplyFogEvent.INSTANCE.getREnd();
        }
        return value;
    }

    @ModifyExpressionValue(method={"method_71109"}, GuiLayoutManager={@At(value="FIELD", target="Lnet/minecraft/class_758;field_54018:Z")})
    private boolean getFogBufferHook(boolean value) {
        if (GetFogBufferEvent.INSTANCE.call()) {
            return false;
        }
        return value;
    }
}

