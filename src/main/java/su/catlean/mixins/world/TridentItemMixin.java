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
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.player.TridentUseEvent;
import su.catlean.api.event.events.player.TridentWeatherEvent;

@Mixin(value={TridentItem.class})
public abstract class TridentItemMixin {
    @Inject(method={"method_7840"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void onStoppedUsingHook(ItemStack stack, World world, LivingEntity user, int remainingUseTicks, CallbackInfoReturnable<Boolean> ci2) {
        if (user == MinecraftClient.getInstance().player && EnchantmentHelper.getTridentSpinAttackStrength((ItemStack)stack, (LivingEntity)MinecraftClient.getInstance().player) > 0.0f && TridentUseEvent.INSTANCE.call()) {
            ci2.cancel();
            ci2.setReturnValue((Object)true);
        }
    }

    @Inject(method={"method_7836"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void useHook(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (EnchantmentHelper.getTridentSpinAttackStrength((ItemStack)itemStack, (LivingEntity)user) > 0.0f && !user.isTouchingWaterOrRain() && TridentWeatherEvent.INSTANCE.call()) {
            user.setCurrentHand(hand);
            cir.setReturnValue((Object)ActionResult.CONSUME);
        }
    }
}

