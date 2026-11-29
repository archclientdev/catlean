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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.Hand;
import su.catlean.EntityUtil17;
import su.catlean.KeyCombiner;
import su.catlean.Mc;
import su.catlean.AutoFish;

final class ReflectionUtil18
implements Runnable {
    public static final ReflectionUtil18 E;
    private static final long a;
    private static final long b;

    bn() {
    }

    @Override
    public final void run() {
        long l10;
        long l11 = l10 = a ^ 0x182E0ED4FC75L;
        long l12 = l11 ^ 0x1E1496EDD135L;
        long l13 = l11 ^ 0x697303C88D9BL;
        int n10 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n10, (int)b, l14, null);
        Mc.f(l12).swingHand(Hand.MAIN_HAND);
        AutoFish.H().a();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(3078506751475373124L, 1295085639911110433L, MethodHandles.lookup().lookupClass()).a(178867933009468L);
        long l10 = a ^ 0x28EBC3D60D45L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l11 = 5666301187153510484L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                E = new ReflectionUtil18();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
    }
}

