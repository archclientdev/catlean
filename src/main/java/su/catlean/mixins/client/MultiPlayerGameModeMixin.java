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

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.events.player.AttackBlockEvent;
import su.catlean.api.event.events.player.BreakBlockEvent;
import su.catlean.api.event.events.player.ClickSlotEvent;
import su.catlean.api.event.events.player.InteractBlockEvent;
import su.catlean.api.event.events.player.PickUpBlockEvent;
import su.catlean.api.event.events.player.PostInteractItemEvent;
import su.catlean.api.event.events.player.PreInteractItemEvent;
import su.catlean.api.event.events.player.StopUsingItemEvent;
import su.catlean.api.event.events.world.UpdateBlockBreakingProgressEvent;

@Mixin(value={ClientPlayerInteractionManager.class})
public class MultiPlayerGameModeMixin {
    @Inject(method={"method_2902"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void updateBlockBreakingProgress(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        if (UpdateBlockBreakingProgressEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_2910"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void attackBlockHook(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
        if (AttackBlockEvent.INSTANCE.call(direction, pos)) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_2899"}, GuiLayoutManager={@At(value="RETURN")}, cancellable=true)
    public void breakBlockHook(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (BreakBlockEvent.INSTANCE.call(pos)) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_2906"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void clickSlotHook(int syncId, int slotId, int button, SlotActionType actionType, PlayerEntity player, CallbackInfo ci2) {
        if (ClickSlotEvent.INSTANCE.call(actionType, slotId, button, syncId)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_2897"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void stopUsingItemHook(PlayerEntity player, CallbackInfo ci2) {
        if (StopUsingItemEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_2896"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void interactBlockHook(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
        if (InteractBlockEvent.INSTANCE.call(hand, hitResult)) {
            cir.setReturnValue((Object)ActionResult.PASS);
        }
    }

    @Inject(method={"method_2919"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void preInteractItemHook(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        if (PreInteractItemEvent.INSTANCE.call(hand)) {
            cir.setReturnValue((Object)ActionResult.PASS);
            cir.cancel();
        }
    }

    @Inject(method={"method_2919"}, GuiLayoutManager={@At(value="RETURN")})
    private void postInteractItemHook(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        PostInteractItemEvent.INSTANCE.call();
    }

    @Inject(method={"method_65193"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void pickItemFromBlockHook(BlockPos pos, boolean includeData, CallbackInfo ci2) {
        if (PickUpBlockEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }
}

