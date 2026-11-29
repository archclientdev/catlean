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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil57 {
    @NotNull
    public static final ReflectionUtil57 x;
    private static final long a;

    private ReflectionUtil57() {
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final float B(long a, float endPoint, float current, float speed) {
        block16: {
            block15: {
                block14: {
                    block12: {
                        block13: {
                            a = ReflectionUtil57.a ^ a;
                            var7_5 = speed;
                            var6_6 = ReflectionInterop.a("A", (long)-3170729189658336544L, (long)a);
                            try {
                                EnumHolder135 = endPoint == current ? 0 : (endPoint > current ? 1 : -1);
                                if (var6_6 != null) break block12;
                                if (EnumHolder135 <= 0) break block13;
                            }
                            catch (NumberFormatException Proxy) {
                                throw new NumberFormatException();
                            }
                            EnumHolder135 = (float)true;
                            break block12;
                        }
                        EnumHolder135 = (float)false;
                    }
                    var8_7 = EnumHolder135;
                    try {
                        cfr_temp_0 = var7_5 - 0.0f;
                        ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        if (var6_6 != null) break block14;
                        if (ShaderManager < 0) {
                        }
                        ** GOTO lbl36
                    }
                    catch (NumberFormatException Internal36) {
                        throw new NumberFormatException();
                    }
                    ReflectionUtil156 = 0.0f;
                    if (a <= 0L) break block16;
                    var7_5 = ReflectionUtil156;
                    try {
                        try {
                            if (var6_6 == null) break block15;
lbl36:
                            // WatermarkWidget sources

                            ReflectionUtil156 = var7_5;
                            if (var6_6 != null) break block16;
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        cfr_tempFixall = ReflectionUtil156 - 1.0f;
                        ShaderManager = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                }
                if (ShaderManager > 0) {
                    var7_5 = 1.0f;
                }
            }
            ReflectionUtil156 = (float)(Math.max((double)endPoint, (double)current) - Math.min((double)endPoint, (double)current));
        }
        var9_8 = ReflectionUtil156;
        var10_9 = var9_8 * var7_5;
        try {
            ReflectionUtil157 = current;
            RenderUtil08 = var8_7 != false ? var10_9 : -var10_9;
        }
        catch (NumberFormatException ItemUtil10) {
            throw new NumberFormatException();
        }
        return ReflectionUtil157 + RenderUtil08;
    }

    public final double S(@NotNull Number a10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        return Math.sqrt(1.0 - (a10.doubleValue() - 1.0) * (a10.doubleValue() - 1.0));
    }

    public final double Z(@NotNull Number x10) {
        Intrinsics.checkNotNullParameter(x10, "x");
        return 1.0 - (0.5 * Math.sin(Math.PI * x10.doubleValue() + 1.5707963267948966) + 0.5);
    }

    static {
        a = KeyCombiner.a(8316433405311434121L, 2478639187842753096L, MethodHandles.lookup().lookupClass()).a(272009980179524L);
        x = new ReflectionUtil57();
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

