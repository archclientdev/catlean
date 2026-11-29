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
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.api.event.events.world.FireWorkVectorEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;

@Mixin(value={FireworkRocketEntity.class})
public class FireWorkEntityMixin {
    @Shadow
    private LivingEntity field_7616;

    @Redirect(method={"method_5773"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_1309;method_5720()Lnet/minecraft/class_243;"))
    private Vec3d tickHook(LivingEntity instance) {
        if (this.field_7616 == MinecraftClient.getInstance().player && FireWorkVectorEvent.INSTANCE.call(this.field_7616.getRotationVector())) {
            return FireWorkVectorEvent.INSTANCE.getVector();
        }
        return this.field_7616.getRotationVector();
    }

    @ModifyArgs(method={"method_5773"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_1309;method_18799(Lnet/minecraft/class_243;)V"))
    public void tickHook2(Args args) {
        if (this.field_7616 == MinecraftClient.getInstance().player && FireWorkVelocityEvent.INSTANCE.call()) {
            args.set(0, (Object)FireWorkVelocityEvent.INSTANCE.getVelocity());
        }
    }
}

