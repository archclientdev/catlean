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
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.api.event.events.world.AfterEntityRemove;
import su.catlean.api.event.events.world.AfterEntitySpawn;
import su.catlean.api.event.events.world.EntityRemove;
import su.catlean.api.event.events.world.EntitySpawn;
import su.catlean.mixins.accessors.ClientLevelAccessor;

@Mixin(value={ClientWorld.class})
public class ClientLevelMixin {
    @Unique
    private final MinecraftClient JsonUtil32 = MinecraftClient.getInstance();

    @Inject(method={"method_53875"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void addEntityHook(Entity entity, CallbackInfo ci2) {
        if (EntitySpawn.INSTANCE.call(entity)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_53875"}, GuiLayoutManager={@At(value="RETURN")}, cancellable=true)
    public void addEntityHookPost(Entity entity, CallbackInfo ci2) {
        if (AfterEntitySpawn.INSTANCE.call(entity)) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_2945"}, GuiLayoutManager={@At(value="HEAD")}, cancellable=true)
    public void removeEntityHook(int entityId, Entity.RemovalReason removalReason, CallbackInfo ci2) {
        if (this.mc.world != null && this.mc.player != null && EntityRemove.INSTANCE.call((Entity)((ClientLevelAccessor)this.mc.world).iGetEntityLookup().getLookup().get(entityId))) {
            ci2.cancel();
        }
    }

    @Inject(method={"method_2945"}, GuiLayoutManager={@At(value="RETURN")}, cancellable=true)
    public void removeEntityHookPost(int entityId, Entity.RemovalReason removalReason, CallbackInfo ci2) {
        if (this.mc.world != null && this.mc.player != null && AfterEntityRemove.INSTANCE.call((Entity)((ClientLevelAccessor)this.mc.world).iGetEntityLookup().getLookup().get(entityId))) {
            ci2.cancel();
        }
    }
}

