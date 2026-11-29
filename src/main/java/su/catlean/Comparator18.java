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
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import su.catlean.KeyCombiner;
import su.catlean.Mc;

public final class Comparator18
implements Comparator {
    private static final long a = KeyCombiner.a(8600851348069506845L, 6942683434878431557L, MethodHandles.lookup().lookupClass()).a(163242468662483L);

    public final int compare(Object a10, Object b10) {
        long l10 = a ^ 0xC018F2C16F5L;
        long l11 = l10 ^ 0x2B2065DB1DDEL;
        AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)a10;
        boolean bl2 = false;
        Comparable comparable = Float.valueOf(Mc.f(l11).distanceTo((Entity)abstractClientPlayerEntity));
        abstractClientPlayerEntity = (AbstractClientPlayerEntity)b10;
        Comparable comparable2 = comparable;
        bl2 = false;
        return ComparisonsKt.compareValues(comparable2, (Comparable)Float.valueOf(Mc.f(l11).distanceTo((Entity)abstractClientPlayerEntity)));
    }
}

