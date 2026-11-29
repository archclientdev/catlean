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

import java.io.File;
import java.lang.invoke.MethodHandles;
import su.catlean.FileUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ConfigPanel;

public final class ReflectionUtil108
implements Runnable {
    final int s;
    private static final long a = KeyCombiner.a(8141331249364975120L, 6807579968528323001L, MethodHandles.lookup().lookupClass()).a(233804694343877L);

    public ReflectionUtil108(int $delay) {
        this.s = $delay;
    }

    @Override
    public final void run() {
        block4: {
            long l10;
            long l11 = l10 = a ^ 0x6A9F55A97857L;
            long l12 = l11 ^ 0x48C53BAE81F0L;
            long l13 = l11 ^ 0x48C53BAE81F0L;
            long l14 = l11 ^ 0x7490030676F4L;
            Thread.sleep(this.s);
            boolean bl2 = false;
            FileUtil.S.x(l14);
            File[] fileArray = ReflectionUtil87.R();
            boolean bl3 = false;
            int n10 = fileArray.length;
            int n11 = 0;
            for (int i10 = 0; i10 < n10; ++i10) {
                File file;
                File file2 = file = fileArray[i10];
                boolean bl4 = false;
                try {
                    file2.mkdirs();
                    if (n11 == 0) {
                        if (n11 == 0) continue;
                        break;
                    }
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            FileUtil.S.H().N(l13);
            FileUtil.S.A().N(l12);
            ConfigPanel.P.J();
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

