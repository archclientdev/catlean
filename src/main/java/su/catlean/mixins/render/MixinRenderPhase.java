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

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.OutputTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.render.FrameBufferEvent;

@Mixin(value={OutputTarget.class})
public class MixinRenderPhase {
    @Inject(method={"method_75921()Lnet/minecraft/class_276;"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void getHook(CallbackInfoReturnable<Framebuffer> cir) {
        if (GofraState.INSTANCE.getModifyBuffer() && FrameBufferEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)FrameBufferEvent.INSTANCE.getFrameBuffer());
            cir.cancel();
        }
    }
}

