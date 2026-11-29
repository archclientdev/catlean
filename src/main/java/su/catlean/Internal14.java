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
package su.catlean;

import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;

public interface Internal14 {
    public void m(char var1, @NotNull PreSyncEvent var2, long var3);

    public void i(long var1, @NotNull PreElytraEvent var3);

    public void p(@NotNull AfterElytraEvent var1, long var2);

    public void T(@NotNull MoveEvent var1, long var2);

    public void y(long var1, @NotNull AfterSendPacket var3);

    public void D(long var1, @NotNull ReceivePacket var3);

    public void n(int var1, @NotNull PlayerUpdateEvent var2, char var3, int var4);

    public void l(long var1);

    public void y(long var1);

    public void B(long var1, @NotNull FireWorkVelocityEvent var3);

    public void o(@NotNull SetPoseEvent var1);

    public void n(@NotNull ReceivePacket var1, long var2);
}

