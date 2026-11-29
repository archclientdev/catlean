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

import java.util.Collection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.render.CrosshairRenderEvent;
import su.catlean.api.event.events.render.HotBarRenderEventPost;
import su.catlean.api.event.events.render.HotBarRenderEventPre;
import su.catlean.api.event.events.render.ItemNameRenderEvent;
import su.catlean.api.event.events.render.NauseaRenderEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.RenderPortalOverlayEvent;
import su.catlean.api.event.events.render.RenderVignetteOverlayEvent;
import su.catlean.api.event.events.render.ScoreBoardRenderEvent;
import su.catlean.api.event.events.render.StatusEffectsRenderEvent;

@Mixin(value={InGameHud.class})
public abstract class GuiMixin {
    @Inject(GuiLayoutManager={@At(value="HEAD")}, method={"method_1753"})
    public void renderHook(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci2) {
        Render2DEvent.INSTANCE.call(context);
    }

    @Inject(GuiLayoutManager={@At(value="HEAD")}, method={"method_1749"}, cancellable=true)
    public void renderHeldItemTooltipHook(DrawContext context, CallbackInfo ci2) {
        if (ItemNameRenderEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1757(Lnet/minecraft/class_332;Lnet/minecraft/class_266;)V"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderScoreboardSidebarHook(DrawContext context, ScoreboardObjective objective, CallbackInfo ci2) {
        if (ScoreBoardRenderEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1735"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderVignetteOverlayHook(DrawContext context, Entity entity, CallbackInfo ci2) {
        if (RenderVignetteOverlayEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1746"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderPortalOverlayHook(DrawContext context, float nauseaStrength, CallbackInfo ci2) {
        if (RenderPortalOverlayEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1765"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderStatusEffectOverlayHook(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci2) {
        Collection collection = MinecraftClient.getInstance().player.getStatusEffects();
        if (!collection.isEmpty() && MinecraftClient.getInstance().currentScreen == null && StatusEffectsRenderEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_61980"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    private void renderNauseaOverlayHook(DrawContext context, float nauseaStrength, CallbackInfo ci2) {
        if (NauseaRenderEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1736"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void renderCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci2) {
        if (CrosshairRenderEvent.INSTANCE.call()) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_1759"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void renderHotbarHookPre(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci2) {
        HotBarRenderEventPre.INSTANCE.call();
    }

    @Inject(method={"method_1759"}, GuiLayoutManager={@At(value="RETURN")}, cancellable=true)
    public void renderHotbarHookPost(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci2) {
        HotBarRenderEventPost.INSTANCE.call();
    }
}

