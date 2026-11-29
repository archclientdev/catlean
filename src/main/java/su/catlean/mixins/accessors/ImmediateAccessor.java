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
package su.catlean.mixins.accessors;

import java.util.Map;
import java.util.SequencedMap;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.BufferAllocator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={VertexConsumerProvider.Immediate.class})
public interface ImmediateAccessor {
    @Accessor(value="field_20953")
    public SequencedMap<RenderLayer, BufferAllocator> getLayers();

    @Accessor(value="field_52158")
    public RenderLayer getLastSharedType();

    @Accessor(value="field_52158")
    public void setLastSharedType(RenderLayer var1);

    @Accessor(value="field_52156")
    public BufferAllocator getSharedBuffer();

    @Accessor(value="field_52157")
    public Map<RenderLayer, BufferBuilder> getStartedBuilders();
}

