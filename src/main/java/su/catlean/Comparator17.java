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

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import su.catlean.KeyCombiner;
import su.catlean.NameTags;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class Comparator17
implements Comparator {
    private static final long a = KeyCombiner.a(8978015916661514193L, 8859119777609947529L, MethodHandles.lookup().lookupClass()).a(37865359816680L);

    public final int compare(Object a10, Object b10) {
        int n10;
        long l10;
        long l11 = l10 = a ^ 0x19A5EC2E8857L;
        long l12 = l11 ^ 0x2543629189ADL;
        long l13 = l11 ^ 0x1CCD939E06BFL;
        AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)b10;
        CallSite callSite = ReflectionInterop.a("A", (long)-8501911238671268876L, (long)l10);
        boolean bl2 = false;
        Vec3d vec3d = NameTags.t.W(l13, (Entity)Mc.f(l12));
        Intrinsics.checkNotNull(abstractClientPlayerEntity);
        Comparable comparable = Double.valueOf(vec3d.squaredDistanceTo(NameTags.t.W(l13, (Entity)abstractClientPlayerEntity)));
        abstractClientPlayerEntity = (AbstractClientPlayerEntity)a10;
        Comparable comparable2 = comparable;
        CallSite callSite2 = callSite;
        bl2 = false;
        try {
            Vec3d vec3d2 = NameTags.t.W(l13, (Entity)Mc.f(l12));
            Intrinsics.checkNotNull(abstractClientPlayerEntity);
            n10 = ComparisonsKt.compareValues(comparable2, vec3d2.squaredDistanceTo(NameTags.t.W(l13, (Entity)abstractClientPlayerEntity)));
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-8463424879386932944L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

