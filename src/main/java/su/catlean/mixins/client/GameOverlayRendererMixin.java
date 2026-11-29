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
package su.catlean.mixins.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.render.RenderFireOverlayEvent;
import su.catlean.api.event.events.render.RenderFloatingItemEvent;
import su.catlean.api.event.events.render.RenderInWallOverlayEvent;
import su.catlean.api.event.events.render.RenderUnderwaterOverlayEvent;

@Mixin(value={InGameOverlayRenderer.class})
public class GameOverlayRendererMixin {
    @Inject(method={"method_23070"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private static void renderFireOverlayHook(MatrixStack matrices, VertexConsumerProvider vertexConsumers, Sprite sprite, CallbackInfo ci2) {
        if (RenderFireOverlayEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_70939"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderFloatingItemHook(MatrixStack matrices, float tickProgress, OrderedRenderCommandQueue queue, CallbackInfo ci2) {
        if (RenderFloatingItemEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_23069"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private static void renderUnderwaterOverlayHook(MinecraftClient client, MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci2) {
        if (RenderUnderwaterOverlayEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_23068"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private static void renderInWallOverlayHook(Sprite sprite, MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci2) {
        if (RenderInWallOverlayEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }
}

