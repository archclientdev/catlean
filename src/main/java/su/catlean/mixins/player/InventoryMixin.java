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

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.player.InsertStackEvent;
import su.catlean.api.event.events.player.UpdateSelectedSlotEvent;

@Mixin(value={PlayerInventory.class})
public class InventoryMixin {
    @Inject(method={"method_7394(Lnet/minecraft/class_1799;)Z"}, GuiLayoutManager={@At(value="HEAD")})
    private void insertStackHook(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        InsertStackEvent.INSTANCE.setStack(stack);
        InsertStackEvent.INSTANCE.call();
    }

    @Inject(method={"method_61496"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void setSelectedSlotHook(int slot, CallbackInfo ci2) {
        UpdateSelectedSlotEvent.INSTANCE.setSlot(slot);
        if (UpdateSelectedSlotEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }
}

