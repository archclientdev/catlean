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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import su.catlean.KeyCombiner;

public final class ReflectionUtil100 {
    private final float m;
    private final float k;
    private final float U;
    private final float a;
    private final float E;
    private final float A;
    private final int K;
    private final int e;
    private final int n;
    private final int x;
    private final int X;
    private final int S;
    private final float L;
    @NotNull
    private final Matrix3x2f r;
    private static final long b = KeyCombiner.a(8589984820375964657L, 8091694933702518082L, MethodHandles.lookup().lookupClass()).a(51999351004694L);
    private static final String c;

    public ReflectionUtil100(short a10, float atX, float atY, long a11, float r10, float g10, float b10, float a12, int w2, int h10, int ow2, int oh2, int u10, int v10, float z10, @NotNull Matrix3x2f matrix) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ b;
        Intrinsics.checkNotNullParameter(matrix, c);
        this.m = atX;
        this.k = atY;
        this.U = r10;
        this.a = g10;
        this.E = b10;
        this.A = a12;
        this.K = w2;
        this.e = h10;
        this.n = ow2;
        this.x = oh2;
        this.X = u10;
        this.S = v10;
        this.L = z10;
        this.r = matrix;
    }

    public final float a() {
        return this.m;
    }

    public final float Q() {
        return this.k;
    }

    public final float k() {
        return this.U;
    }

    public final float A() {
        return this.a;
    }

    public final float M() {
        return this.E;
    }

    public final float q() {
        return this.A;
    }

    public final int e() {
        return this.K;
    }

    public final int Y() {
        return this.e;
    }

    public final int l() {
        return this.n;
    }

    public final int g() {
        return this.x;
    }

    public final int S() {
        return this.X;
    }

    public final int i() {
        return this.S;
    }

    public final float P() {
        return this.L;
    }

    @NotNull
    public final Matrix3x2f s() {
        return this.r;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = b ^ 0x2CD9BCBA12BBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\t\u000b\u00f5\u00c7\u00ff\u009az\u0016".getBytes("ISO-8859-1"));
                c = ReflectionUtil100.a(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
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

