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

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.render.EquipArmEvent;
import su.catlean.api.event.events.render.HandModifyEvent;
import su.catlean.api.event.events.render.SwingArmEvent;

@Mixin(value={HeldItemRenderer.class})
public class ItemInHandRendererMixin {
    @Inject(method={"method_3228"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V")})
    private void onRenderItem(AbstractClientPlayerEntity player, float tickProgress, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, OrderedRenderCommandQueue orderedRenderCommandQueue, int light, CallbackInfo ci2) {
        HandModifyEvent.INSTANCE.call(hand, matrices, item, false);
    }

    @Inject(method={"method_3218"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void applyEatOrDrinkTransformationHook(MatrixStack matrices, float tickDelta, Arm arm, ItemStack stack, PlayerEntity player, CallbackInfo ci2) {
        Hand hand = MinecraftClient.getInstance().options.getMainArm().getValue() == Arm.RIGHT ? (arm == Arm.RIGHT ? Hand.MAIN_HAND : Hand.OFF_HAND) : (arm == Arm.RIGHT ? Hand.OFF_HAND : Hand.MAIN_HAND);
        if (HandModifyEvent.INSTANCE.call(hand, matrices, stack, true)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_65816(FLnet/minecraft/class_4587;ILnet/minecraft/class_1306;)V"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void swingArmHook(float f10, MatrixStack matrixStack, int i10, Arm arm, CallbackInfo ci2) {
        if (SwingArmEvent.INSTANCE.call(f10, matrixStack, i10, arm)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_3224"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void swingArmHook(MatrixStack matrices, Arm arm, float equipProgress, CallbackInfo ci2) {
        if (EquipArmEvent.INSTANCE.call(equipProgress, arm)) {
            ci2.cancel();
        }
    }
}

