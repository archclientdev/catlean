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
package su.catlean.mixins.world;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.api.event.events.player.BoxContractEvent;
import su.catlean.api.event.events.player.EntityPushEvent;
import su.catlean.api.event.events.player.FixVelocityEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.interfaces.IEntity;

@Mixin(value={Entity.class})
public abstract class EntityMixin
implements IEntity {
    @Shadow
    private Vec3d field_22467;

    @Shadow
    public abstract Box method_5829();

    @Override
    public Vec3d catLean$getPosition() {
        return this.field_22467;
    }

    @Inject(method={"method_18376"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void setPoseHook(CallbackInfoReturnable<EntityPose> cir) {
        if (this == MinecraftClient.getInstance().player && SetPoseEvent.INSTANCE.call()) {
            cir.cancel();
            cir.setReturnValue((Object)SetPoseEvent.INSTANCE.getPose());
        }
    }

    @Inject(method={"method_5724"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void updateVelocityHook(float speed, Vec3d movementInput, CallbackInfo ci2) {
        if (this == MinecraftClient.getInstance().player && FixVelocityEvent.INSTANCE.call(movementInput, speed, MinecraftClient.getInstance().player.getYaw())) {
            ci2.cancel();
            MinecraftClient.getInstance().player.setVelocity(MinecraftClient.getInstance().player.getVelocity().add(FixVelocityEvent.INSTANCE.getVelocity()));
        }
    }

    @ModifyArgs(method={"method_5697"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_1297;method_5762(DDD)V"))
    public void pushAwayFromHook(Args args) {
        if ((Entity)this == MinecraftClient.getInstance().player && EntityPushEvent.INSTANCE.call()) {
            args.set(0, (Object)0.0);
            args.set(1, (Object)0.0);
            args.set(WatermarkWidget, (Object)0.0);
        }
    }

    @Inject(method={"method_5829"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void getBoundingBoxHook(CallbackInfoReturnable<Box> cir) {
        if ((Entity)this == MinecraftClient.getInstance().player && BoxContractEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)BoxContractEvent.INSTANCE.getValue());
            cir.cancel();
        }
    }
}

