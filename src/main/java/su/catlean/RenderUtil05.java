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

public final class RenderUtil05
implements VertexConsumer {
    @NotNull
    private final PolygonRenderPass o;
    @NotNull
    private final Color V;
    private static final long a = KeyCombiner.a(6998356961038582965L, 8745813335500554890L, MethodHandles.lookup().lookupClass()).a(218324983706900L);
    private static final String b;

    public RenderUtil05(@NotNull PolygonRenderPass polygon, long a10, @NotNull Color c10) {
        a10 = a ^ a10;
        CallSite callSite = ReflectionInterop.a("A", (long)3329601195698431884L, (long)a10);
        Intrinsics.checkNotNullParameter(polygon, b);
        CallSite callSite2 = callSite;
        Intrinsics.checkNotNullParameter(c10, "c");
        this.o = polygon;
        this.V = c10;
        if (callSite2 != null) {
            ReflectionInterop.a("A", (Object)new int[3], (long)3357110688566013229L, (long)a10);
        }
    }

    @NotNull
    public final PolygonRenderPass v() {
        return this.o;
    }

    @NotNull
    public final Color m() {
        return this.V;
    }

    @NotNull
    public VertexConsumer vertex(float x10, float y10, float z10) {
        long l10 = a ^ 0x6DB803695A83L;
        long l11 = l10 ^ 0x3C25E355A24BL;
        this.o.s(x10, l11, y10, z10);
        return this;
    }

    @NotNull
    public RenderUtil05 p(int red, int green, int blue, int alpha) {
        return this;
    }

    @NotNull
    public VertexConsumer color(int argb) {
        return this;
    }

    @NotNull
    public VertexConsumer texture(float u10, float v10) {
        VertexConsumer vertexConsumer;
        long l10;
        long l11 = l10 = a ^ 0x7C83969137D1L;
        long l12 = l11 ^ 0x5EA702BDE002L;
        long l13 = l11 ^ 0x6368A50D25A7L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)539389768534724293L, (long)l10);
        this.o.k(n10, u10, v10, (short)n11, (char)n12).N(this.V, l12);
        CallSite callSite2 = callSite;
        try {
            vertexConsumer = this;
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)555410703833429672L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return vertexConsumer;
    }

    @NotNull
    public RenderUtil05 a(int u10, int v10) {
        return this;
    }

    @NotNull
    public RenderUtil05 h(int u10, int v10) {
        return this;
    }

    @NotNull
    public RenderUtil05 H(float x10, float y10, float z10) {
        return this;
    }

    @NotNull
    public RenderUtil05 z(float width) {
        return this;
    }

    public VertexConsumer color(int i10, int j2, int k10, int l10) {
        return this.p(i10, j2, k10, l10);
    }

    public VertexConsumer overlay(int i10, int j2) {
        return this.a(i10, j2);
    }

    public VertexConsumer light(int i10, int j2) {
        return this.h(i10, j2);
    }

    public VertexConsumer normal(float f10, float g10, float h10) {
        return this.H(f10, g10, h10);
    }

    public VertexConsumer lineWidth(float f10) {
        return this.z(f10);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = a ^ 0x77A216C660A0L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00c5\u00d1\u0088m\u00f1$\u00bc\u001b".getBytes("ISO-8859-1"));
                b = RenderUtil05.a(byArray3).intern();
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

