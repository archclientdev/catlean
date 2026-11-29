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

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ClientPlayerEntity.class})
public interface LocalPlayerAccessor {
    @Invoker(value="method_3136")
    public void iSendMovementPackets();

    @Accessor(value="field_3941")
    public float getLastYaw();

    @Accessor(value="field_3925")
    public float getLastPitch();

    @Accessor(value="field_3941")
    public void setLastYaw(float var1);

    @Accessor(value="field_3925")
    public void setLastPitch(float var1);

    @Accessor(value="field_3926")
    public double getLastX();

    @Accessor(value="field_3940")
    public double getLastBaseY();

    @Accessor(value="field_3924")
    public double getLastZ();

    @Accessor(value="field_3922")
    public void setJumpRidingScale(float var1);
}

