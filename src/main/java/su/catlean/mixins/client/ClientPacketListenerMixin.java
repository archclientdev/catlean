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

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.network.SendMessageEvent;
import su.catlean.api.event.events.player.FlagEvent;
import su.catlean.api.event.events.world.WorldUpdateEvent;

@Mixin(value={ClientPlayNetworkHandler.class})
public class ClientPacketListenerMixin {
    @Inject(method={"method_11157"}, cancellable=true, GuiLayoutManager={@At(value="RETURN")})
    private void onPlayerPositionLookHook(PlayerPositionLookS2CPacket packet, CallbackInfo ci2) {
        if (new FlagEvent().call(packet)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_45729"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void sendChatMessageHook(String message, CallbackInfo ci2) {
        if (SendMessageEvent.INSTANCE.call(message)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_11136"}, GuiLayoutManager={@At(value="TAIL")})
    private void onBlockUpdateHook(CallbackInfo ci2) {
        new WorldUpdateEvent().call();
    }

    @Inject(method={"method_11100"}, GuiLayoutManager={@At(value="TAIL")})
    private void onChunkDeltaUpdateHook(CallbackInfo ci2) {
        new WorldUpdateEvent().call();
    }
}

