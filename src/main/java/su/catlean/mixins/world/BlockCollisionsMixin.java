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

import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockCollisionSpliterator;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.player.CollisionEvent;

@Mixin(value={BlockCollisionSpliterator.class}, priority=800)
public abstract class BlockCollisionsMixin {
    @Redirect(method={"computeNext"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_1922;method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"))
    private BlockState computeNextHook(BlockView instance, BlockPos blockPos) {
        if (MinecraftClient.getInstance().world == null || MinecraftClient.getInstance().player == null || !GofraState.INSTANCE.getModifyCollisions()) {
            return instance.getBlockState(blockPos);
        }
        CollisionEvent event = new CollisionEvent();
        event.call(instance.getBlockState(blockPos), blockPos);
        return event.getState();
    }
}

