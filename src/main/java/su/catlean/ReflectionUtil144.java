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
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder90;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder124;

public final class ReflectionUtil144 {
    public static final int[] G;
    public static final int[] u;
    private static ModuleBase[] l;

    static {
        long l10 = KeyCombiner.a(7966739859475310494L, 446992729846172457L, MethodHandles.lookup().lookupClass()).a(202992738813599L) ^ 0x756E556ED7FBL;
        int[] nArray = new int[EnumHolder90.values().length];
        ReflectionInterop.a("A", null, (long)5335987481472118726L, (long)l10);
        try {
            nArray[EnumHolder90.OFF.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder90.CRYSTAL.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder90.GAPPLE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        G = nArray;
        nArray = new int[EnumHolder124.values().length];
        try {
            nArray[EnumHolder124.BALL_SHIELD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder124.GAPPLE_BALL.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder124.GAPPLE_SHIELD.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder124.BALL_TOTEM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            nArray[EnumHolder124.TOTEM_TOTEM.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        u = nArray;
    }

    public static void C(ModuleBase[] k9Array) {
        l = k9Array;
    }

    public static ModuleBase[] h() {
        return l;
    }
}

