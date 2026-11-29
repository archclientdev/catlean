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

import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.network.SlowDownEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PostPlayerUpdateEvent;
import su.catlean.api.event.events.player.PostSyncEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.PushOutOfBlocksEvent;
import su.catlean.api.event.events.player.ShouldStopSprintingEvent;
import su.catlean.api.event.events.player.UsingItemEvent;

@Mixin(value={ClientPlayerEntity.class}, priority=800)
public abstract class LocalPlayerMixin
extends AbstractClientPlayerEntity {
    public LocalPlayerMixin(ClientWorld world, GameProfile profile) {
        super(world, profile);
    }

    @Inject(method={"method_5773"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void tickHook(CallbackInfo info) {
        if (PlayerUpdateEvent.INSTANCE.call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_5773"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_742;method_5773()V", shift=At.Shift.AFTER)})
    public void postTickHook(CallbackInfo info) {
        PostPlayerUpdateEvent.INSTANCE.call();
    }

    @Inject(method={"method_3136"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void sendMovementPacketsHook(CallbackInfo info) {
        if (PreSyncEvent.INSTANCE.call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_3136"}, GuiLayoutManager={@At(value="RETURN")})
    private void sendMovementPacketsPostHook(CallbackInfo info) {
        PostSyncEvent.INSTANCE.call();
    }

    @Inject(method={"method_5784"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_742;method_5784(Lnet/minecraft/class_1313;Lnet/minecraft/class_243;)V")}, cancellable=true)
    public void onMoveHook(MovementType movementType, @NotNull Vec3d movement, CallbackInfo ci2) {
        if (MoveEvent.INSTANCE.call(movement.x, movement.y, movement.z)) {
            double cacheX = this.getX();
            double cacheZ = this.getZ();
            super.move(movementType, new Vec3d(MoveEvent.INSTANCE.getX(), MoveEvent.INSTANCE.getY(), MoveEvent.INSTANCE.getZ()));
            this.distanceTraveled += MathHelper.hypot((float)((float)(this.getX() - cacheX)), (float)((float)(this.getZ() - cacheZ))) * 0.6f;
            ci2.cancel();
        }
    }

    @Inject(method={"method_20303"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void shouldSlowDownHook(CallbackInfoReturnable<Boolean> cir) {
        if (SlowDownEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_6115"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void isUsingItemHook(CallbackInfoReturnable<Boolean> cir) {
        if (UsingItemEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)true);
        }
    }

    @Inject(method={"method_30673"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void onPushOutOfBlocksHook(double x10, double d10, CallbackInfo info) {
        if (PushOutOfBlocksEvent.INSTANCE.call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_65949"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void shouldStopSprintingHook(CallbackInfoReturnable<Boolean> cir) {
        if (ShouldStopSprintingEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)false);
        }
    }
}

