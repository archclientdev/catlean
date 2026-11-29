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

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.render.RenderEntityEvent;
import su.catlean.api.event.events.render.RenderFireOnEntityEvent;

@Mixin(value={EntityRenderManager.class})
public class EntityRenderDispatcherMixin {
    @Inject(method={"method_72976"}, GuiLayoutManager={@At(value="HEAD")})
    private <S extends EntityRenderState> void onRenderHead(S renderState, CameraRenderState cameraRenderState, double d10, double e10, double f10, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CallbackInfo ci2) {
        if (RenderFireOnEntityEvent.INSTANCE.call()) {
            renderState.onFire = false;
        }
    }

    @Inject(method={"method_3950"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public <E extends Entity, S extends EntityRenderState> void onRenderEntity(E entity, Frustum frustum, double x10, double y10, double z10, CallbackInfoReturnable<Boolean> cir) {
        if (RenderEntityEvent.INSTANCE.call(entity)) {
            cir.setReturnValue((Object)false);
        }
    }
}

