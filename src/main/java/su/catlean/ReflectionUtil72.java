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
import su.catlean.ReflectionUtil30;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ReflectionUtil72
implements Runnable {
    final int A;
    private static final long a = KeyCombiner.a(5653815776568266408L, 6007276654234634909L, MethodHandles.lookup().lookupClass()).a(251325162686659L);

    public ReflectionUtil72(int $delay) {
        this.A = $delay;
    }

    @Override
    public final void run() {
        block4: {
            boolean bl2;
            long l10;
            block6: {
                block5: {
                    l10 = a ^ 0xA8CD14F3871L;
                    long l11 = l10 ^ 0x3EAF53B95C68L;
                    int n10 = (int)(l11 >>> 48);
                    int n11 = (int)(l11 << 16 >>> 48);
                    int n12 = (int)(l11 << 32 >>> 32);
                    Thread.sleep(this.A);
                    boolean bl3 = false;
                    Mc.H((short)n10, (short)n11, n12).executeSync((Runnable)ReflectionUtil30.P);
                    boolean bl4 = true;
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block4;
                            if (!bl4) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)3396908348965557695L, (long)l10);
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

