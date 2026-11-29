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
package su.catlean.api.event;

import su.catlean.gofra.Gofra;

public abstract class Event {
    private boolean cancelled;

    public final boolean getCancelled() {
        return this.cancelled;
    }

    public final void setCancelled(boolean bl2) {
        this.cancelled = bl2;
    }

    public final void cancel() {
        this.cancelled = true;
    }

    public boolean call() {
        this.cancelled = false;
        Gofra.INSTANCE.drain(this);
        return this.cancelled;
    }
}

