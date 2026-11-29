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

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.player.UpdateCrosshairTarget;
import su.catlean.api.event.events.render.BasicProjectionMatrixEvent;
import su.catlean.api.event.events.render.HurtTiltEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.render.RenderHandEvent;
import su.catlean.api.event.events.render.RenderScreenEvent;
import su.catlean.api.event.events.render.ShowFloatingItemEvent;

@Mixin(value={GameRenderer.class})
public abstract class GameRendererMixin {
    @Shadow
    public abstract float method_32796();

    @Inject(method={"method_3188"}, GuiLayoutManager={@At(value="INVOKE", target="Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V", shift=At.Shift.BEFORE)})
    void render3dHook(RenderTickCounter renderTickCounter, CallbackInfo ci2, @Local(ordinal=0) Matrix4f projection) {
        Camera camera = MinecraftClient.getInstance().gameRenderer.getCamera();
        MatrixStack matrixStack = new MatrixStack();
        RenderSystem.getModelViewStack().pushMatrix().mul((Matrix4fc)matrixStack.peek().getPositionMatrix());
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0f));
        Render3DEvent.INSTANCE.call(matrixStack, projection);
        RenderSystem.getModelViewStack().popMatrix();
    }

    @Inject(method={"method_3190"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_746;method_76762(FLnet/minecraft/class_1297;)Lnet/minecraft/class_239;")}, cancellable=true)
    private void onUpdateTargetedEntity(float tickDelta, CallbackInfo info) {
        if (UpdateCrosshairTarget.INSTANCE.call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_3192"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_332;method_74036(Lnet/minecraft/class_1041;)V")})
    private void render2dHook(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci2, @Local(ordinal=0) DrawContext dc2) {
        if (MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().world != null) {
            RenderScreenEvent.INSTANCE.call(dc2);
        }
    }

    @Inject(method={"method_3172"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderHand(float tickProgress, boolean sleeping, Matrix4f positionMatrix, CallbackInfo ci2) {
        if (RenderHandEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_3189"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void showFloatingItemHook(ItemStack floatingItem, CallbackInfo info) {
        if (ShowFloatingItemEvent.INSTANCE.call(floatingItem)) {
            info.cancel();
        }
    }

    @Inject(method={"method_3198"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void tiltViewWhenHurtHook(MatrixStack matrices, float tickDelta, CallbackInfo ci2) {
        if (HurtTiltEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_22973"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void getBasicProjectionMatrixHook(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        BasicProjectionMatrixEvent.INSTANCE.setFov(fovDegrees);
        if (BasicProjectionMatrixEvent.INSTANCE.call()) {
            Matrix4f matrix4f = new Matrix4f();
            float zoom = BasicProjectionMatrixEvent.INSTANCE.getZoom();
            float zoomX = BasicProjectionMatrixEvent.INSTANCE.getZoomX();
            float zoomY = BasicProjectionMatrixEvent.INSTANCE.getZoomY();
            float fov = BasicProjectionMatrixEvent.INSTANCE.getFov();
            if (zoom != 1.0f) {
                matrix4f.translate(zoomX, -zoomY, 0.0f);
                matrix4f.scale(zoom, zoom, 1.0f);
            }
            cir.setReturnValue((Object)matrix4f.perspective(fov * ((float)Math.PI / 180), BasicProjectionMatrixEvent.INSTANCE.getRatio(), 0.05f, this.method_32796()));
            cir.cancel();
        }
    }
}

