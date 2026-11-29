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

import java.lang.invoke.MethodHandles;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public abstract class GuiUtil14 {
    private static int[] D;

    public abstract void D(@NotNull DrawContext var1, long var2, float var4, float var5, float var6, float var7);

    public abstract boolean y(float var1, long var2, float var4, int var5);

    public static void m(int[] nArray) {
        D = nArray;
    }

    public static int[] U() {
        return D;
    }

    static {
        long l10 = KeyCombiner.a(8278474504805459348L, 9204636955133217876L, MethodHandles.lookup().lookupClass()).a(119362622516247L) ^ 0x6E52456EC655L;
        if (ReflectionInterop.a("A", (long)4444912014131451013L, (long)l10) == null) {
            ReflectionInterop.a("A", (Object)new int[1], (long)4442898690090510938L, (long)l10);
        }
    }
}

