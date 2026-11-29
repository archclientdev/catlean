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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;

public final class ClickGuiState {
    @NotNull
    private final Easing s;
    private final long j;
    private float R;
    private long r;
    private float L;
    private float g;
    private boolean c;
    private static boolean I;
    private static final long a;
    private static final String b;

    public ClickGuiState(@NotNull Easing easing, long ms2, short a10, short a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter((Object)easing, b);
        this.s = easing;
        this.j = ms2;
        this.r = Mc.Z();
    }

    public final float a() {
        return this.R;
    }

    public final void V(float f10) {
        this.R = f10;
    }

    public final boolean X() {
        return this.c;
    }

    public final void j(boolean bl2) {
        this.c = bl2;
    }

    public final void j(float to2, long a10) {
        float f10;
        block26: {
            float f11;
            double d10;
            block24: {
                block25: {
                    ClickGuiState aa2;
                    CallSite callSite;
                    block23: {
                        ClickGuiState aa3;
                        block19: {
                            block20: {
                                long l10;
                                block21: {
                                    block22: {
                                        float f12;
                                        block16: {
                                            block17: {
                                                a10 = a ^ a10;
                                                callSite = ReflectionInterop.a("A", (long)-626474063755033007L, (long)a10);
                                                try {
                                                    float f13 = this.g - to2;
                                                    f12 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                                                    if (callSite != null) break block16;
                                                    if (f12 != false) break block17;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                f12 = 1.0f;
                                                break block16;
                                            }
                                            f12 = 0.0f;
                                        }
                                        try {
                                            try {
                                                block18: {
                                                    try {
                                                        if (f12 != false) break block18;
                                                        this.g = to2;
                                                        aa3 = this;
                                                        if (a10 < 0L) break block19;
                                                        aa3.s();
                                                        if (callSite == null) break block20;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ClickGuiState aa4 = this;
                                                long l11 = Mc.Z() - this.j - this.r;
                                                l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                                                if (callSite != null) break block21;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (l10 <= 0) break block22;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        l10 = 1;
                                        break block21;
                                    }
                                    l10 = 0;
                                }
                                try {
                                    try {
                                        aa4.c = l10;
                                        aa2 = this;
                                        if (callSite != null) break block23;
                                        if (!aa2.c) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    this.R = to2;
                                    return;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            aa3 = this;
                        }
                        aa2 = aa3.s.B().invoke((double)(Mc.Z() - this.r) / (double)this.j);
                    }
                    d10 = ((Number)((Object)aa2)).doubleValue();
                    try {
                        try {
                            ClickGuiState aa5 = this;
                            f11 = this.R;
                            if (callSite != null) break block24;
                            if (!(f11 > this.g)) break block25;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f10 = (float)((double)this.L - (double)(this.L - this.g) * d10);
                        break block26;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f11 = this.L;
            }
            f10 = (float)((double)f11 + (double)(this.g - this.L) * d10);
        }
        aa5.R = f10;
    }

    public final void T(float value) {
        this.r = Mc.Z();
        this.L = value;
        this.c = false;
    }

    public final void s() {
        this.T(this.R);
    }

    public static void b(boolean bl2) {
        I = bl2;
    }

    public static boolean W() {
        return I;
    }

    public static boolean R() {
        boolean bl2 = ClickGuiState.W();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ClickGuiState.a(numberFormatException);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(3605371781118494274L, 6823958688650636620L, MethodHandles.lookup().lookupClass()).a(223287722010100L);
        long l10 = a ^ 0x635C1544A90L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00fdR2\u00f2\u00d4\u00e2\u00dc\u0006".getBytes("ISO-8859-1"));
                b = ClickGuiState.a(byArray3).intern();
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

