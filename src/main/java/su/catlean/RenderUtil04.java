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
import su.catlean.EnumHolder77;
import su.catlean.KeyCombiner;

public final class RenderUtil04
implements VertexConsumer {
    @NotNull
    private final PolygonRenderPass u;
    @NotNull
    private final EnumHolder77 V;
    @NotNull
    private final Color k;
    @NotNull
    private final float[] W;
    @NotNull
    private final float[] z;
    @NotNull
    private final float[] q;
    private int U;
    private static final long a = KeyCombiner.a(424226076671123189L, 5971856816528407243L, MethodHandles.lookup().lookupClass()).a(119711757245431L);
    private static final String b;

    public RenderUtil04(int a10, @NotNull PolygonRenderPass polygon, short a11, @NotNull EnumHolder77 m10, short a12, @NotNull Color c10) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(polygon, b);
        Intrinsics.checkNotNullParameter((Object)m10, "m");
        Intrinsics.checkNotNullParameter(c10, "c");
        this.u = polygon;
        this.V = m10;
        this.k = c10;
        this.W = new float[4];
        this.z = new float[4];
        this.q = new float[4];
    }

    @NotNull
    public final PolygonRenderPass l() {
        return this.u;
    }

    @NotNull
    public final EnumHolder77 N() {
        return this.V;
    }

    @NotNull
    public final Color z() {
        return this.k;
    }

    @NotNull
    public VertexConsumer vertex(float x10, float y10, float z10) {
        RenderUtil04 mr2;
        block14: {
            block15: {
                block18: {
                    RenderUtil04 mr3;
                    EnumHolder77 ic2;
                    EnumHolder77 ic3;
                    long l10;
                    long l11;
                    block16: {
                        String string;
                        block17: {
                            long l12;
                            long l13 = l12 = a ^ 0x6F96A5BCB107L;
                            l11 = l13 ^ 0x76BC9F4A440BL;
                            l10 = l13 ^ 0x505EB5A6B10L;
                            this.W[this.U] = x10;
                            this.z[this.U] = y10;
                            this.q[this.U] = z10;
                            int n10 = this.U;
                            string = "wWwHub";
                            try {
                                try {
                                    try {
                                        try {
                                            this.U = n10 + 1;
                                            mr2 = this;
                                            if (string == null) break block14;
                                            if (mr2.U != 4) break block15;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        ic3 = this.V;
                                        ic2 = EnumHolder77.FILL;
                                        if (string == null) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (ic3 == ic2) {
                                    }
                                    break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                this.u.s(this.W[0], l11, this.z[0], this.q[0]).N(this.k, l10).s(this.W[1], l11, this.z[1], this.q[1]).N(this.k, l10).s(this.W[WatermarkWidget], l11, this.z[WatermarkWidget], this.q[WatermarkWidget]).N(this.k, l10).s(this.W[3], l11, this.z[3], this.q[3]).N(this.k, l10);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            mr3 = this;
                            if (string == null) break block18;
                            ic3 = mr3.V;
                            ic2 = EnumHolder77.OUTLINE;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (ic3 == ic2) {
                            this.u.s(this.W[0], l11, this.z[0], this.q[0]).N(this.k, l10).s(this.W[1], l11, this.z[1], this.q[1]).N(this.k, l10).s(this.W[1], l11, this.z[1], this.q[1]).N(this.k, l10).s(this.W[WatermarkWidget], l11, this.z[WatermarkWidget], this.q[WatermarkWidget]).N(this.k, l10).s(this.W[WatermarkWidget], l11, this.z[WatermarkWidget], this.q[WatermarkWidget]).N(this.k, l10).s(this.W[3], l11, this.z[3], this.q[3]).N(this.k, l10).s(this.W[0], l11, this.z[0], this.q[0]).N(this.k, l10).s(this.W[0], l11, this.z[0], this.q[0]).N(this.k, l10);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    mr3 = this;
                }
                mr3.U = 0;
            }
            mr2 = this;
        }
        return mr2;
    }

    @NotNull
    public RenderUtil04 j(int red, int green, int blue, int alpha) {
        return this;
    }

    @NotNull
    public RenderUtil04 y(int argb) {
        return this;
    }

    @NotNull
    public RenderUtil04 d(float u10, float v10) {
        return this;
    }

    @NotNull
    public RenderUtil04 v(int u10, int v10) {
        return this;
    }

    @NotNull
    public RenderUtil04 s(int u10, int v10) {
        return this;
    }

    @NotNull
    public RenderUtil04 S(float x10, float y10, float z10) {
        return this;
    }

    @NotNull
    public RenderUtil04 L(float width) {
        return this;
    }

    public VertexConsumer color(int i10, int j2, int k10, int l10) {
        return this.j(i10, j2, k10, l10);
    }

    public VertexConsumer color(int i10) {
        return this.y(i10);
    }

    public VertexConsumer texture(float f10, float g10) {
        return this.d(f10, g10);
    }

    public VertexConsumer overlay(int i10, int j2) {
        return this.v(i10, j2);
    }

    public VertexConsumer light(int i10, int j2) {
        return this.s(i10, j2);
    }

    public VertexConsumer normal(float f10, float g10, float h10) {
        return this.S(f10, g10, h10);
    }

    public VertexConsumer lineWidth(float f10) {
        return this.L(f10);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x7DAC62D77482L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\\KX}@\u00ad\u0090j".getBytes("ISO-8859-1"));
                b = RenderUtil04.a(byArray3).intern();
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

