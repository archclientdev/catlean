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

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.network.AfterReceivePacket;

@Mixin(targets={"net/minecraft/class_11980$class_11981"})
public class MixinNetworkThreadUtils<T extends PacketListener> {
    @Final
    @Shadow
    private Packet<T> comp_4822;

    @Inject(method={"method_74450"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_2596;method_65081(Lnet/minecraft/class_2547;)V", shift=At.Shift.AFTER)})
    private void afterPacketApply(CallbackInfo ci2) {
        if (MinecraftClient.getInstance().player == null) {
            return;
        }
        Packet<T> packet = this.comp_4822;
        if (packet instanceof BundleS2CPacket) {
            BundleS2CPacket packs = (BundleS2CPacket)packet;
            packs.getPackets().forEach(p10 -> new AfterReceivePacket((Packet<?>)p10).call());
        } else {
            new AfterReceivePacket(this.comp_4822).call();
        }
    }
}

