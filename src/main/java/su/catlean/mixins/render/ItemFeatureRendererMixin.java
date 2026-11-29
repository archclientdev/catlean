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

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.ItemCommandRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import su.catlean.api.event.events.render.ItemCommandEvent;

@Mixin(value={ItemCommandRenderer.class})
public abstract class ItemFeatureRendererMixin {
    @ModifyArg(method={"method_73010"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_918;method_62476(Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;II[ILjava/util/List;Lnet/minecraft/class_1921;Lnet/minecraft/class_10444$class_10445;)V"), index=WatermarkWidget)
    private VertexConsumerProvider renderHook(VertexConsumerProvider original) {
        if (ItemCommandEvent.INSTANCE.call()) {
            return ItemCommandEvent.INSTANCE.getProvider();
        }
        return original;
    }

    @ModifyArg(method={"method_73010"}, GuiLayoutManager=@At(value="INVOKE", target="Lnet/minecraft/class_918;method_62476(Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;II[ILjava/util/List;Lnet/minecraft/class_1921;Lnet/minecraft/class_10444$class_10445;)V"), index=8)
    private ItemRenderState.Glint renderHook(ItemRenderState.Glint original) {
        if (ItemCommandEvent.INSTANCE.call()) {
            return ItemRenderState.Glint.NONE;
        }
        return original;
    }
}

