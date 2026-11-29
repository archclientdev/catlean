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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.render.VertexConsumer;
import org.jetbrains.annotations.NotNull;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class RenderUtil06
implements VertexConsumer {
    @NotNull
    private final PolygonRenderPass v;
    @NotNull
    private final Color A;
    @NotNull
    private final float[] V;
    @NotNull
    private final float[] l;
    @NotNull
    private final float[] L;
    @NotNull
    private final float[] O;
    @NotNull
    private final float[] R;
    private int U;
    private static final long a = KeyCombiner.a(3543064719020634682L, 5139173970521281839L, MethodHandles.lookup().lookupClass()).a(95976266575695L);
    private static final String b;

    public RenderUtil06(long a10, short a11, @NotNull PolygonRenderPass polygon, @NotNull Color c10) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(polygon, b);
        Intrinsics.checkNotNullParameter(c10, "c");
        this.v = polygon;
        this.A = c10;
        this.V = new float[4];
        this.l = new float[4];
        this.L = new float[4];
        this.O = new float[4];
        this.R = new float[4];
    }

    @NotNull
    public final PolygonRenderPass E() {
        return this.v;
    }

    @NotNull
    public final Color A() {
        return this.A;
    }

    @NotNull
    public VertexConsumer vertex(float x10, float y10, float z10) {
        this.V[this.U] = x10;
        this.l[this.U] = y10;
        this.L[this.U] = z10;
        return this;
    }

    @NotNull
    public RenderUtil06 q(int red, int green, int blue, int alpha) {
        return this;
    }

    @NotNull
    public RenderUtil06 Q(int argb) {
        return this;
    }

    @NotNull
    public VertexConsumer texture(float u10, float v10) {
        RenderUtil06 qv2;
        block5: {
            block6: {
                long l10;
                long l11 = l10 = a ^ 0x5CBB971F7359L;
                long l12 = l11 ^ 0x37FE98D070EFL;
                long l13 = l11 ^ 0x4447ECC05FF4L;
                long l14 = l11 ^ 0x79884B709A51L;
                int n10 = (int)(l14 >>> 32);
                int n11 = (int)(l14 << 32 >>> 48);
                int n12 = (int)(l14 << 48 >>> 48);
                this.O[this.U] = u10;
                this.R[this.U] = v10;
                int n13 = this.U;
                CallSite callSite = ReflectionInterop.a("A", (long)-5044034396797117849L, (long)l10);
                try {
                    try {
                        this.U = n13 + 1;
                        qv2 = this;
                        if (callSite != null) break block5;
                        if (qv2.U == 4) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.v.s(this.V[0], l12, this.l[0], this.L[0]).k(n10, this.O[0], this.R[0], (short)n11, (char)n12).N(this.A, l13).s(this.V[1], l12, this.l[1], this.L[1]).k(n10, this.O[1], this.R[1], (short)n11, (char)n12).N(this.A, l13).s(this.V[WatermarkWidget], l12, this.l[WatermarkWidget], this.L[WatermarkWidget]).k(n10, this.O[WatermarkWidget], this.R[WatermarkWidget], (short)n11, (char)n12).N(this.A, l13).s(this.V[3], l12, this.l[3], this.L[3]).k(n10, this.O[3], this.R[3], (short)n11, (char)n12).N(this.A, l13);
                    this.U = 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            qv2 = this;
        }
        return qv2;
    }

    @NotNull
    public RenderUtil06 H(int u10, int v10) {
        return this;
    }

    @NotNull
    public RenderUtil06 V(int u10, int v10) {
        return this;
    }

    @NotNull
    public RenderUtil06 Q(float x10, float y10, float z10) {
        return this;
    }

    @NotNull
    public RenderUtil06 S(float width) {
        return this;
    }

    public VertexConsumer color(int i10, int j2, int k10, int l10) {
        return this.q(i10, j2, k10, l10);
    }

    public VertexConsumer color(int i10) {
        return this.Q(i10);
    }

    public VertexConsumer overlay(int i10, int j2) {
        return this.H(i10, j2);
    }

    public VertexConsumer light(int i10, int j2) {
        return this.V(i10, j2);
    }

    public VertexConsumer normal(float f10, float g10, float h10) {
        return this.Q(f10, g10, h10);
    }

    public VertexConsumer lineWidth(float f10) {
        return this.S(f10);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x2A3EAF207F7EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("P\u00f7\u0084kgA\u00eb:".getBytes("ISO-8859-1"));
                b = RenderUtil06.a(byArray3).intern();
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

