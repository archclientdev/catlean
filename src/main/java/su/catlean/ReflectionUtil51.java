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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import su.catlean.AimModuleBase;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;

final class ReflectionUtil51 {
    private float S;
    private float P;
    private static final long a = KeyCombiner.a(429876657815689137L, 9076638801551741859L, MethodHandles.lookup().lookupClass()).a(170150580179822L);

    public ReflectionUtil51(float value, float velocity) {
        this.S = value;
        this.P = velocity;
    }

    public ReflectionUtil51(long l10, float f10, float f11, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        l10 = a ^ l10;
        if ((n10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((n10 & WatermarkWidget) != 0) {
            f11 = 0.0f;
        }
        this(f10, f11);
    }

    public final float z() {
        return this.S;
    }

    public final void O(float f10) {
        this.S = f10;
    }

    public final float Q() {
        return this.P;
    }

    public final void m(float f10) {
        this.P = f10;
    }

    public final float U(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x1E17A91C66F4L;
        long l13 = l11 ^ 0x5EE38A5BA1D6L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        this.P = ReflectionUtil69.Y(-0.1f, (short)n10, 0.1f, false, (char)n11, 4, n12, null);
        this.S += this.P;
        this.S = AimModuleBase.s.e(this.S, RangesKt.rangeTo(-1.0f, 1.0f), l12);
        return this.S;
    }

    public ReflectionUtil51(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x4F916366C95AL;
        this(l11, 0.0f, 0.0f, 3, null);
    }
}

