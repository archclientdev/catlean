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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

final class WorldUtil09 {
    @NotNull
    private final BlockPos p;
    private float w;
    private float I;
    private static final long a = KeyCombiner.a(9068765998346740268L, 5449084275279480559L, MethodHandles.lookup().lookupClass()).a(117423255724906L);
    private static final String b;

    public WorldUtil09(@NotNull BlockPos pos, float progress, long a10, float prevProgress) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(pos, b);
        this.p = pos;
        this.w = progress;
        this.I = prevProgress;
    }

    public WorldUtil09(long l10, BlockPos blockPos, float f10, float f11, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x1A51130EC492L;
        if ((n10 & WatermarkWidget) != 0) {
            f10 = 0.0f;
        }
        if ((n10 & 4) != 0) {
            f11 = 0.0f;
        }
        this(blockPos, f10, l11, f11);
    }

    @NotNull
    public final BlockPos f() {
        return this.p;
    }

    public final float q() {
        return this.w;
    }

    public final void a(float f10) {
        this.w = f10;
    }

    public final float b() {
        return this.I;
    }

    public final void T(float f10) {
        this.I = f10;
    }

    public final boolean w(long l10) {
        boolean bl2;
        block11: {
            block12: {
                CallSite callSite;
                block9: {
                    block10: {
                        long l11 = (l10 = a ^ l10) ^ 0x64E7DBD6FB6AL;
                        int n10 = (int)(l11 >>> 48);
                        int n11 = (int)(l11 << 16 >>> 32);
                        int n12 = (int)(l11 << 48 >>> 48);
                        this.I = this.w;
                        this.w += 0.025f;
                        callSite = ReflectionInterop.a("A", (long)-4760961800436878115L, (long)l10);
                        try {
                            try {
                                bl2 = Mc.i((char)n10, n11, (short)n12).isAir(this.p);
                                if (callSite == null) break block9;
                                if (!bl2) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return true;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    float f10 = this.w - WatermarkWidget.0f;
                    bl2 = (f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1)) != 0;
                }
                try {
                    if (callSite == null) break block11;
                    if (bl2 <= false) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block11;
            }
            bl2 = false;
        }
        try {
            if (l10 > 0L && ReflectionInterop.a("A", (long)-4827140641074530200L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new String[5], (long)-4791623941095231036L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x7FDAEC74F67BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("F\u0082\u00bb\u0094\u0085\u0085\u00b2\u00b3".getBytes("ISO-8859-1"));
                b = WorldUtil09.a(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n10 = 0;
        int n11 = byArray.length;
        char[] cArray = new char[n11];
        for (int i10 = 0; i10 < n11; ++i10) {
            char c10;
            int n12 = 0xFF & byArray[i10];
            if (n12 < 192) {
                cArray[n10++] = (char)n12;
                continue;
            }
            if (n12 < 224) {
                c10 = (char)((char)(n12 & 0x1F) << 6);
                n12 = byArray[++i10];
                c10 = (char)(c10 | (char)(n12 & 0x3F));
                cArray[n10++] = c10;
                continue;
            }
            if (i10 >= n11 - WatermarkWidget) continue;
            c10 = (char)((char)(n12 & 0xF) << 12);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F) << 6);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F));
            cArray[n10++] = c10;
        }
        return new String(cArray, 0, n10);
    }
}

