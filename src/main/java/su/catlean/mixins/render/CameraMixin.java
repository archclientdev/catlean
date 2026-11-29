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

import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.api.event.events.player.FreecamStateEvent;
import su.catlean.api.event.events.render.CameraOffsetEvent;
import su.catlean.api.event.events.render.SetupTerrainEvent;

@Mixin(value={Camera.class})
public abstract class CameraMixin {
    @Shadow
    private boolean field_18719;

    @Shadow
    protected abstract float method_19318(float var1);

    @ModifyArgs(method={"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19324(FFF)V", ordinal=0))
    private void modifyCameraDistance(Args args) {
        if (CameraOffsetEvent.INSTANCE.call()) {
            args.set(0, (Object)Float.valueOf(-this.method_19318(CameraOffsetEvent.INSTANCE.getOffset())));
        }
    }

    @Inject(method={"method_19318"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void onClipToSpace(float f10, CallbackInfoReturnable<Float> cir) {
        if (CameraOffsetEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)Float.valueOf(CameraOffsetEvent.INSTANCE.getOffset()));
        }
    }

    @Inject(method={"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"}, GuiLayoutManager={@At(value="RETURN")})
    private void updateHook(World area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci2) {
        if (SetupTerrainEvent.INSTANCE.call()) {
            this.field_18719 = true;
        }
    }

    @ModifyArgs(method={"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19325(FF)V"))
    private void setRotationHook(Args args) {
        if (FreecamStateEvent.INSTANCE.call()) {
            args.setAll(new Object[]{Float.valueOf(FreecamStateEvent.INSTANCE.getYaw()), Float.valueOf(FreecamStateEvent.INSTANCE.getPitch())});
        }
    }

    @ModifyArgs(method={"method_19321(Lnet/minecraft/class_1937;Lnet/minecraft/class_1297;ZZF)V"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_4184;method_19327(DDD)V"))
    private void setPosHook(Args args) {
        if (FreecamStateEvent.INSTANCE.call()) {
            args.setAll(new Object[]{FreecamStateEvent.INSTANCE.getX(), FreecamStateEvent.INSTANCE.getY(), FreecamStateEvent.INSTANCE.getZ()});
        }
    }
}

