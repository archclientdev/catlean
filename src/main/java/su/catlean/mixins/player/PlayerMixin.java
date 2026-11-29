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
package su.catlean.mixins.player;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.player.EventPlayerTravel;
import su.catlean.api.event.events.player.EventPostPlayerTravel;
import su.catlean.api.event.events.player.PostAttackEvent;
import su.catlean.api.event.events.player.ReachStateEvent;
import su.catlean.api.event.events.player.ShouldDismountEvent;

@Mixin(value={PlayerEntity.class})
public class PlayerMixin {
    @Inject(method={"method_55754"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void getBlockInteractionRangeHook(CallbackInfoReturnable<Double> cir) {
        if (ReachStateEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)ReachStateEvent.INSTANCE.getBlockRange());
        }
    }

    @Inject(method={"method_55755"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void getEntityInteractionRangeHook(CallbackInfoReturnable<Double> cir) {
        if (ReachStateEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)ReachStateEvent.INSTANCE.getEntityRange());
        }
    }

    @Inject(method={"method_7324"}, GuiLayoutManager={@At(value="RETURN")})
    public void attackAHook(CallbackInfo callbackInfo) {
        PostAttackEvent.INSTANCE.call();
    }

    @Inject(method={"method_6091"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void onTravelhookPre(Vec3d movementInput, CallbackInfo ci2) {
        if (MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().world != null && EventPlayerTravel.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_6091"}, GuiLayoutManager={@At(value="RETURN")})
    private void onTravelhookPost(Vec3d movementInput, CallbackInfo ci2) {
        EventPostPlayerTravel.INSTANCE.call();
    }

    @Inject(method={"method_21824"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    protected void shouldDismountHook(CallbackInfoReturnable<Boolean> cir) {
        if (ShouldDismountEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)false);
        }
    }
}

