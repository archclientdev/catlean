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

import JsonUtil24.netty.channel.ChannelHandlerContext;
import JsonUtil24.netty.channel.ChannelPipeline;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.handler.PacketSizeLogger;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.network.AddHandlersEvent;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;

@Mixin(value={ClientConnection.class})
public class ConnectionMixin {
    @Inject(method={"method_10770(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/class_2596;)V"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void channelRead0(ChannelHandlerContext channelHandlerContext, Packet<?> packet, CallbackInfo info) {
        if (MinecraftClient.getInstance().player == null || packet == null) {
            return;
        }
        if (packet instanceof BundleS2CPacket) {
            BundleS2CPacket packs = (BundleS2CPacket)packet;
            packs.getPackets().forEach(p10 -> {
                if (new ReceivePacket((Packet<?>)p10).call()) {
                    info.cancel();
                }
            });
        } else if (new ReceivePacket(packet).call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_10743(Lnet/minecraft/class_2596;)V"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void onSendPacketPre(Packet<?> packet, CallbackInfo info) {
        if (MinecraftClient.getInstance().player == null) {
            return;
        }
        if (new SendPacket(packet).call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_10743(Lnet/minecraft/class_2596;)V"}, GuiLayoutManager={@At(value="RETURN")}, cancellable=true)
    private void onSendPacketPost(Packet<?> packet, CallbackInfo info) {
        if (MinecraftClient.getInstance().player == null) {
            return;
        }
        if (new AfterSendPacket(packet).call()) {
            info.cancel();
        }
    }

    @Inject(method={"method_48311"}, GuiLayoutManager={@At(value="RETURN")})
    private static void addHandlersHook(ChannelPipeline pipeline, NetworkSide side, boolean local, PacketSizeLogger packetSizeLogger, CallbackInfo ci2) {
        AddHandlersEvent.INSTANCE.call(new AtomicReference<ChannelPipeline>(pipeline), side, local);
    }
}

