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
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.interfaces.IMouse;

@Mixin(value={Mouse.class})
public class MixinMouseHandler
implements IMouse {
    @Shadow
    private double field_1795;
    @Shadow
    private double field_1794;

    @Inject(method={"method_1601"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void onMouseButtonHook(long window, MouseInput input, int action, CallbackInfo ci2) {
        if (window == MinecraftClient.getInstance().getWindow().getHandle() && InputEvent.INSTANCE.call(input.button(), InputEvent.Device.Mouse, action == 0 ? InputEvent.Action.Release : InputEvent.Action.Press)) {
            ci2.cancel();
        }
    }

    @Override
    public void setPosition(int xp2, int yp2) {
        this.field_1795 = xp2;
        this.field_1794 = yp2;
    }
}

