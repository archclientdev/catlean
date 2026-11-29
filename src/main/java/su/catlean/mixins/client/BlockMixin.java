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

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.render.XRayBlockEvent;
import su.catlean.api.event.events.world.SlipperinessEvent;
import su.catlean.api.event.events.world.VelocityMultiplierEvent;

@Mixin(value={Block.class})
public class BlockMixin {
    @Inject(method={"method_23349"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void getVelocityMultiplierHook(CallbackInfoReturnable<Float> cir) {
        if (VelocityMultiplierEvent.INSTANCE.call((Block)this)) {
            cir.setReturnValue((Object)Float.valueOf(Blocks.DIRT.getVelocityMultiplier()));
        }
    }

    @Inject(method={"method_9499"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void getSlipperinessHook(CallbackInfoReturnable<Float> cir) {
        if (SlipperinessEvent.INSTANCE.call((Block)this)) {
            cir.setReturnValue((Object)Float.valueOf(Blocks.DIRT.getSlipperiness()));
        }
    }

    @ModifyReturnValue(method={"method_9607"}, GuiLayoutManager={@At(value="RETURN")})
    private static boolean shouldDrawSideHook(boolean original, BlockState state, BlockState otherState, Direction side) {
        if (GofraState.INSTANCE.getXray()) {
            XRayBlockEvent event = new XRayBlockEvent();
            event.call(state.getBlock());
            return event.getCancelled();
        }
        return original;
    }
}

