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
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ReflectionUtil84 {
    private long D;
    private static String[] n;
    private static final long a;

    public ReflectionUtil84() {
        this.a();
    }

    public final boolean C(int ms2, long a10) {
        long l10;
        block2: {
            block3: {
                a10 = a ^ a10;
                CallSite callSite = ReflectionInterop.a("A", (long)8904435293360094035L, (long)a10);
                try {
                    long l11 = Mc.Z() - this.D - (long)ms2;
                    l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                    if (callSite == null) break block2;
                    if (l10 < 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                l10 = 1;
                break block2;
            }
            l10 = 0;
        }
        return (boolean)l10;
    }

    public final boolean a(long a10, int ms2) {
        long l10;
        block8: {
            long l11;
            block9: {
                long l12;
                CallSite callSite;
                block6: {
                    block7: {
                        a10 = a ^ a10;
                        callSite = ReflectionInterop.a("A", (long)8065620068435423023L, (long)a10);
                        try {
                            long l13 = Mc.Z() - this.D - (long)ms2;
                            l12 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                            if (callSite == null) break block6;
                            if (l12 < 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        l12 = 1;
                        break block6;
                    }
                    l12 = 0;
                }
                l11 = l12;
                try {
                    try {
                        l10 = l11;
                        if (callSite == null) break block8;
                        if (l10 == false) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.a();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            l10 = l11;
        }
        return (boolean)l10;
    }

    public final void H(int ms2) {
        this.D = System.currentTimeMillis() - (long)ms2;
    }

    public final long D() {
        return Mc.Z() - this.D;
    }

    public final void a() {
        this.D = Mc.Z();
    }

    public static void F(String[] stringArray) {
        n = stringArray;
    }

    public static String[] A() {
        return n;
    }

    static {
        a = KeyCombiner.a(2306408701680638261L, 7162253051968424335L, MethodHandles.lookup().lookupClass()).a(43851856044808L);
        long l10 = a ^ 0x439D9C116BBAL;
        if ("[Ljava.lang.String;@2fdf7da2" == null) {
            ReflectionInterop.a("A", (Object)new String[1], (long)-6412129515879314970L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

