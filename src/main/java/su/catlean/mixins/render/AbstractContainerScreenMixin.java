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

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.ScreenHandlerProvider;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.render.RenderToolTipEvent;
import su.catlean.api.event.events.render.SlotRenderEvent;

@Mixin(value={HandledScreen.class})
public abstract class AbstractContainerScreenMixin<T extends ScreenHandler>
extends Screen
implements ScreenHandlerProvider<T> {
    @Shadow
    @Nullable
    protected Slot field_2787;
    @Shadow
    protected int field_2776;
    @Shadow
    protected int field_2800;

    protected AbstractContainerScreenMixin(Text title) {
        super(title);
    }

    @Inject(method={"method_25394"}, GuiLayoutManager={@At(value="TAIL")})
    private void renderHook(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci2) {
        if (this.field_2787 != null && !this.field_2787.getStack().isEmpty() && MinecraftClient.getInstance().player.playerScreenHandler.getCursorStack().isEmpty()) {
            RenderToolTipEvent.INSTANCE.call(this.field_2787.getStack(), context, mouseX, mouseY);
        }
    }

    @Inject(method={"method_2385(Lnet/minecraft/class_332;Lnet/minecraft/class_1735;II)V"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_332;method_51428(Lnet/minecraft/class_1799;III)V", shift=At.Shift.BEFORE)})
    protected void drawSlotHook(DrawContext drawContext, Slot slot, int i10, int j2, CallbackInfo ci2) {
        SlotRenderEvent.INSTANCE.setSlot(slot);
        SlotRenderEvent.INSTANCE.setContext(drawContext);
        SlotRenderEvent.INSTANCE.call();
    }
}

