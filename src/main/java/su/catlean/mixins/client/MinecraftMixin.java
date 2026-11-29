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

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.RunArgs;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.client.CloseEvent;
import su.catlean.api.event.events.client.InitEvent;
import su.catlean.api.event.events.client.PostTickEvent;
import su.catlean.api.event.events.client.ScreenEvent;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.network.DisconnectEvent;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.player.AttackEvent;
import su.catlean.api.event.events.player.ItemUseEvent;

@Mixin(value={MinecraftClient.class})
public class MinecraftMixin {
    @Inject(method={"<init>"}, GuiLayoutManager={@At(value="TAIL")})
    void postWindowInit(RunArgs args, CallbackInfo ci2) {
        InitEvent.INSTANCE.call();
    }

    @Inject(method={"method_1507"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void setScreenHook(Screen screen, CallbackInfo ci2) {
        if (ScreenEvent.INSTANCE.call(screen)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1574"}, GuiLayoutManager={@At(value="HEAD")})
    void preTickHook(CallbackInfo ci2) {
        TickEvent.INSTANCE.call();
    }

    @Inject(method={"method_1574"}, GuiLayoutManager={@At(value="RETURN")})
    void postTickHook(CallbackInfo ci2) {
        PostTickEvent.INSTANCE.call();
    }

    @Inject(method={"method_1536"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void doAttackHook(CallbackInfoReturnable<Boolean> cir) {
        if (AttackEvent.INSTANCE.call()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"close"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void closeHook(CallbackInfo ci2) {
        if (CloseEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1588"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private static void isAmbientOcclusionEnabledHook(CallbackInfoReturnable<Boolean> cir) {
        if (GofraState.INSTANCE.getXray()) {
            cir.setReturnValue((Object)false);
        }
    }

    @Inject(method={"method_18096(Lnet/minecraft/class_437;ZZ)V"}, GuiLayoutManager={@At(value="HEAD")})
    public void disconnect(Screen screen, boolean bl2, boolean bl22, CallbackInfo ci2) {
        DisconnectEvent.INSTANCE.call();
    }

    @Inject(method={"method_1523"}, GuiLayoutManager={@At(value="INVOKE", target="Lnet/minecraft/class_310;method_5383()V", shift=At.Shift.AFTER)})
    private void render(boolean tick, CallbackInfo ci2, @Local int n10) {
        PostTasksProcessEvent.INSTANCE.call();
    }

    @Inject(method={"method_1583"}, GuiLayoutManager={@At(value="HEAD")})
    private void doItemUse(CallbackInfo callbackInfo) {
        ItemUseEvent.INSTANCE.call();
    }
}

