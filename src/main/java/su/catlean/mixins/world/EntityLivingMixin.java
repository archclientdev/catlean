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
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.FallFlyingEvent;
import su.catlean.api.event.events.player.HealthEvent;
import su.catlean.api.event.events.player.JumpEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.SprintEvent;
import su.catlean.api.event.events.render.SwingDurationEvent;

@Mixin(value={LivingEntity.class})
public abstract class EntityLivingMixin {
    @Shadow
    protected abstract float method_6106();

    @Inject(method={"method_6091"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void travelHook(Vec3d movementInput, CallbackInfo ci2) {
        if ((LivingEntity)this != MinecraftClient.getInstance().player) {
            return;
        }
        if (PreElytraEvent.INSTANCE.call(MinecraftClient.getInstance().player.getVelocity())) {
            MinecraftClient.getInstance().player.move(MovementType.SELF, PreElytraEvent.INSTANCE.getVec());
            ci2.cancel();
        }
    }

    @Inject(method={"method_6091"}, GuiLayoutManager={@At(value="RETURN")}, cancellable=true)
    public void travelPostHook(Vec3d movementInput, CallbackInfo ci2) {
        if ((LivingEntity)this != MinecraftClient.getInstance().player) {
            return;
        }
        if (AfterElytraEvent.INSTANCE.call(MinecraftClient.getInstance().player.getVelocity())) {
            MinecraftClient.getInstance().player.move(MovementType.SELF, AfterElytraEvent.INSTANCE.getVec());
            ci2.cancel();
        }
    }

    @Inject(method={"method_6128"}, GuiLayoutManager={@At(value="TAIL")}, cancellable=true)
    public void isGlidingHook(CallbackInfoReturnable<Boolean> cir) {
        if ((LivingEntity)this != MinecraftClient.getInstance().player) {
            return;
        }
        if (FallFlyingEvent.INSTANCE.call((Boolean)cir.getReturnValue())) {
            cir.setReturnValue((Object)FallFlyingEvent.INSTANCE.getValue());
        }
    }

    @Inject(method={"method_6043"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void jumpHook(CallbackInfo info) {
        if ((LivingEntity)this != MinecraftClient.getInstance().player) {
            return;
        }
        LivingEntity pl2 = (LivingEntity)this;
        if (JumpEvent.INSTANCE.call(pl2.getYaw(), this.method_6106(), 0.2f)) {
            info.cancel();
            if (JumpEvent.INSTANCE.getY() > 1.0E-5f) {
                Vec3d vec3d = pl2.getVelocity();
                pl2.setVelocity(vec3d.x, Math.max((double)JumpEvent.INSTANCE.getY(), vec3d.y), vec3d.z);
                if (pl2.isSprinting()) {
                    float g10 = JumpEvent.INSTANCE.getYaw() * ((float)Math.PI / 180);
                    pl2.addVelocityInternal(new Vec3d(-Math.sin(g10) * (double)JumpEvent.INSTANCE.getXz(), 0.0, Math.cos(g10) * (double)JumpEvent.INSTANCE.getXz()));
                }
                pl2.velocityDirty = true;
            }
        }
    }

    @ModifyVariable(method={"method_5728"}, GuiLayoutManager=@At(value="HEAD"), ordinal=0, argsOnly=true)
    private boolean setSprintingHook(boolean sprinting) {
        SprintEvent.INSTANCE.setSprinting(sprinting);
        SprintEvent.INSTANCE.call();
        return SprintEvent.INSTANCE.getSprinting();
    }

    @Inject(method={"method_6033"}, GuiLayoutManager={@At(value="HEAD")})
    private void setHealth(float health, CallbackInfo ci2) {
        if (this == MinecraftClient.getInstance().player) {
            HealthEvent.INSTANCE.call(health);
        }
    }

    @Inject(method={"method_6028"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void getArmSwingAnimationEnd(CallbackInfoReturnable<Integer> info) {
        if (SwingDurationEvent.INSTANCE.call()) {
            info.setReturnValue((Object)SwingDurationEvent.INSTANCE.getValue());
        }
    }
}

