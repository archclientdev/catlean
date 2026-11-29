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

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class PolygonRenderPass {
    @NotNull
    private final VertexFormat i;
    private final boolean x;
    private ByteBuffer B;
    private final int R;
    private ByteBuffer d;
    private long y;
    private long G;
    private final ByteBuffer H;
    private long O;
    @NotNull
    private final int[] E;
    private int F;
    private int z;
    private int h;
    private final boolean l;
    private final boolean g;
    @NotNull
    private final Vector3f Y;
    private static String M;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] j;
    private static final Map k;
    private static final long[] m;
    private static final Long[] n;
    private static final Map o;

    public PolygonRenderPass(long a10, @NotNull VertexFormat format, int objectsCount, boolean lines) {
        Object object;
        block2: {
            block3: {
                a10 = a ^ a10;
                Intrinsics.checkNotNullParameter(format, (String)((Object)PolygonRenderPass.a("d", (int)18993, (long)(0x394C6E66422624ACL ^ a10))));
                CallSite callSite = ReflectionInterop.a("A", (long)7379585974346089969L, (long)a10);
                CallSite callSite2 = callSite;
                try {
                    this.i = format;
                    this.x = lines;
                    this.B = BufferUtils.createByteBuffer((int)(this.i.getVertexSize() * objectsCount * 4));
                    PolygonRenderPass ib2 = this;
                    object = this.x;
                    if (callSite2 != null) break block2;
                    if (object == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                object = WatermarkWidget;
                break block2;
            }
            object = PolygonRenderPass.b("q", (int)27748, (long)(0x231EB0C6C2B3D9C3L ^ a10));
        }
        ib2.R = object;
        this.d = BufferUtils.createByteBuffer((int)(objectsCount * this.R * 4));
        this.y = MemoryUtil.memAddress0((Buffer)this.B);
        this.G = MemoryUtil.memAddress0((Buffer)this.d);
        this.H = MemoryUtil.memAlloc((int)PolygonRenderPass.b("q", (int)28546, (long)(0x1350FFF8C729DA24L ^ a10)));
        this.O = this.y;
        this.E = new int[4];
        this.l = Intrinsics.areEqual(this.i, VertexFormats.POSITION);
        this.g = Intrinsics.areEqual(this.i, VertexFormats.POSITION_TEXTURE);
        this.Y = new Vector3f();
    }

    public PolygonRenderPass(VertexFormat vertexFormat, int n10, boolean bl2, int n11, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x20FDA570B49AL;
        if ((n11 & 1) != 0) {
            VertexFormat vertexFormat2 = VertexFormats.POSITION;
            Intrinsics.checkNotNullExpressionValue(vertexFormat2, (String)((Object)PolygonRenderPass.a("d", (int)8288, (long)(0x3A4E51413216BFDAL ^ l10))));
            vertexFormat = vertexFormat2;
        }
        if ((n11 & WatermarkWidget) != 0) {
            n10 = 1;
        }
        if ((n11 & 4) != 0) {
            bl2 = false;
        }
        this(l11, vertexFormat, n10, bl2);
    }

    public final boolean X() {
        return this.x;
    }

    @NotNull
    public final PolygonRenderPass B(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x3774AF4F3994L;
        return this.s(-1.0f, l11, -1.0f, 0.0f).s(-1.0f, l11, 1.0f, 0.0f).s(1.0f, l11, 1.0f, 0.0f).s(1.0f, l11, -1.0f, 0.0f);
    }

    @NotNull
    public final PolygonRenderPass d(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x3DD144871DBEL;
        long l13 = l11 ^ 0x4E68309732A5L;
        long l14 = l11 ^ 0x401218BEA68DL;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        long l15 = l11 ^ 0x73A79727F700L;
        int n13 = (int)(l15 >>> 32);
        int n14 = (int)(l15 << 32 >>> 48);
        int n15 = (int)(l15 << 48 >>> 48);
        float f10 = Mc.H((short)n10, (short)n11, n12).getWindow().getScaledWidth();
        float f11 = Mc.H((short)n10, (short)n11, n12).getWindow().getScaledHeight();
        PolygonRenderPass ib2 = this.s(0.0f, l12, f11, 0.0f).k(n13, 0.0f, 0.0f, (short)n14, (char)n15);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)PolygonRenderPass.a("d", (int)10181, (long)(0x2BEFA52189AF7B89L ^ l10))));
        PolygonRenderPass ib3 = ib2.N(color, l13).s(0.0f, l12, 0.0f, 0.0f).k(n13, 0.0f, 1.0f, (short)n14, (char)n15);
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)PolygonRenderPass.a("d", (int)26844, (long)(0x2AC0B34F94B8B481L ^ l10))));
        PolygonRenderPass ib4 = ib3.N(color2, l13).s(f10, l12, 0.0f, 0.0f).k(n13, 1.0f, 1.0f, (short)n14, (char)n15);
        Color color3 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color3, (String)((Object)PolygonRenderPass.a("d", (int)26844, (long)(0x2AC0B34F94B8B481L ^ l10))));
        PolygonRenderPass ib5 = ib4.N(color3, l13).s(f10, l12, f11, 0.0f).k(n13, 1.0f, 0.0f, (short)n14, (char)n15);
        Color color4 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color4, (String)((Object)PolygonRenderPass.a("d", (int)26844, (long)(0x2AC0B34F94B8B481L ^ l10))));
        return ib5.N(color4, l13);
    }

    @NotNull
    public final PolygonRenderPass D(@NotNull Matrix4f matrix, float x10, float y10, float z10, long a10, float u10, float v10, @NotNull Color color) {
        long l10 = (a10 = a ^ a10) ^ 0xEE75C94E28FL;
        long l11 = l10 >>> 16;
        int n10 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)PolygonRenderPass.a("d", (int)13313, (long)(0x6C2D3BADDDDFACE7L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)PolygonRenderPass.a("d", (int)30691, (long)(0x415D69AAECE2EF09L ^ a10))));
        matrix.transformPosition(x10, y10, z10, this.Y);
        this.n(this.Y.x, this.Y.y, this.Y.z, l11, u10, (short)n10, v10, color);
        return this;
    }

    @NotNull
    public final PolygonRenderPass n(float x10, float y10, float z10, long a10, float u10, short a11, float v10, @NotNull Color color) {
        long l10;
        long l11 = l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x578F7C77DD13L;
        long l13 = l11 ^ 0xA1B63876651L;
        Intrinsics.checkNotNullParameter(color, (String)((Object)PolygonRenderPass.a("d", (int)31260, (long)(0x728D01A1368C5DEL ^ l10))));
        this.o(l13, (int)PolygonRenderPass.b("q", (int)11261, (long)(0x3DE5BCE924EE4F0BL ^ l10)));
        this.H.putFloat(0, x10);
        this.H.putFloat(4, y10);
        this.H.putFloat((int)PolygonRenderPass.b("q", (int)18588, (long)(0x69DAE48866FF2C61L ^ l10)), z10);
        this.H.putFloat((int)PolygonRenderPass.b("q", (int)22065, (long)(0x69D0A123E42932C8L ^ l10)), u10);
        this.H.putFloat((int)PolygonRenderPass.b("q", (int)25627, (long)(0x48118D60844A00E8L ^ l10)), v10);
        this.H.put((int)PolygonRenderPass.b("q", (int)9533, (long)(0x59ABE8853B5A41C9L ^ l10)), (byte)color.getRed());
        this.H.put((int)PolygonRenderPass.b("q", (int)24523, (long)(0x11E564A3862CBB3CL ^ l10)), (byte)color.getGreen());
        this.H.put((int)PolygonRenderPass.b("q", (int)5796, (long)(0xD42C8FE3A4F7251L ^ l10)), (byte)color.getBlue());
        this.H.put((int)PolygonRenderPass.b("q", (int)29012, (long)(0x3A86E48A758095BFL ^ l10)), (byte)RangesKt.coerceIn((int)((float)color.getAlpha() * RenderUtil.E.p()), new IntRange(0, (int)PolygonRenderPass.b("q", (int)19883, (long)(0x75DA83B34D8F2953L ^ l10)))));
        MemoryUtil.memCopy((long)MemoryUtil.memAddress((ByteBuffer)this.H), (long)this.O, (long)PolygonRenderPass.c("t", (int)27565, (long)(0x43DA3050D817732L ^ l10)));
        this.O += (long)PolygonRenderPass.b("q", (int)11261, (long)(0x3DE5BCE924EE4F0BL ^ l10));
        this.o(l12);
        return this;
    }

    @NotNull
    public final PolygonRenderPass s(float x10, long a10, float y10, float z10) {
        PolygonRenderPass ib2;
        block4: {
            block5: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x188778346689L;
                long l12 = l10 ^ 0x451367C4DDCBL;
                this.o(l12, (int)PolygonRenderPass.b("q", (int)28237, (long)(0x353E263FC045B127L ^ a10)));
                CallSite callSite = ReflectionInterop.a("A", (long)-8305341149902049499L, (long)a10);
                MemoryUtil.memPutFloat((long)this.O, (float)x10);
                MemoryUtil.memPutFloat((long)(this.O + (long)4), (float)y10);
                MemoryUtil.memPutFloat((long)(this.O + (long)PolygonRenderPass.b("q", (int)18588, (long)(0x69DAAB8062BC97FBL ^ a10))), (float)z10);
                CallSite callSite2 = callSite;
                try {
                    try {
                        this.O += (long)PolygonRenderPass.b("q", (int)22065, (long)(0x69D0EE2BE06A8952L ^ a10));
                        ib2 = this;
                        if (callSite2 != null) break block4;
                        if (!ib2.l) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.o(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ib2 = this;
        }
        return ib2;
    }

    public static PolygonRenderPass P(PolygonRenderPass ib2, float f10, float f11, float f12, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x3BB9BB8E654BL;
        if ((n10 & 4) != 0) {
            f12 = 0.0f;
        }
        return ib2.s(f10, l11, f11, f12);
    }

    @NotNull
    public final PolygonRenderPass A(@NotNull Matrix4f matrix, int a10, float x10, char a11, float y10, int a12, float z10) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x797BA255DCEL;
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)PolygonRenderPass.a("d", (int)4331, (long)(0x10A862AA17CA8CDFL ^ l10))));
        matrix.transformPosition(x10, y10, z10, this.Y);
        return this.s(this.Y.x, l11, this.Y.y, this.Y.z);
    }

    @NotNull
    public final PolygonRenderPass c(@NotNull Matrix3x2f matrix, long a10, float x10, float y10, float z10) {
        long l10 = (a10 = a ^ a10) ^ 0x792D82C0B2B5L;
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)PolygonRenderPass.a("d", (int)13313, (long)(0x6C2D036F07C84747L ^ a10))));
        this.I(matrix).transformPosition(x10, y10, z10, this.Y);
        return this.s(this.Y.x, l10, this.Y.y, this.Y.z);
    }

    @NotNull
    public final PolygonRenderPass k(int a10, float u10, float v10, short a11, char a12) {
        PolygonRenderPass ib2;
        block4: {
            block5: {
                long l10;
                long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
                long l12 = l11 ^ 0x56F1AB948C37L;
                long l13 = l11 ^ 0xB65B4643775L;
                this.o(l13, (int)PolygonRenderPass.b("q", (int)18588, (long)(0x69DAE5F6B11C7D45L ^ l10)));
                CallSite callSite = ReflectionInterop.a("A", (long)7350945845262910875L, (long)l10);
                MemoryUtil.memPutFloat((long)this.O, (float)u10);
                CallSite callSite2 = callSite;
                try {
                    try {
                        MemoryUtil.memPutFloat((long)(this.O + (long)4), (float)v10);
                        this.O += (long)PolygonRenderPass.b("q", (int)18588, (long)(0x69DAE5F6B11C7D45L ^ l10));
                        ib2 = this;
                        if (callSite2 != null) break block4;
                        if (!ib2.g) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.o(l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ib2 = this;
        }
        return ib2;
    }

    @NotNull
    public final PolygonRenderPass N(@NotNull Color c10, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2742ABC1F0FCL;
        Intrinsics.checkNotNullParameter(c10, "c");
        return this.Y(c10.getRed(), c10.getGreen(), c10.getBlue(), l10, c10.getAlpha());
    }

    @NotNull
    public final PolygonRenderPass I(long a10, float r10, float g10, float b10, float a11) {
        long l10 = (a10 = a ^ a10) ^ 0x17A92B61141AL;
        return this.Y((int)(r10 * (float)PolygonRenderPass.b("q", (int)19195, (long)(0x6CF94DC45AC5E6DL ^ a10))), (int)(g10 * (float)PolygonRenderPass.b("q", (int)19883, (long)(0x75DA8FE9BD7C5934L ^ a10))), (int)(b10 * (float)PolygonRenderPass.b("q", (int)19883, (long)(0x75DA8FE9BD7C5934L ^ a10))), l10, (int)(a11 * (float)PolygonRenderPass.b("q", (int)19883, (long)(0x75DA8FE9BD7C5934L ^ a10))));
    }

    @NotNull
    public final PolygonRenderPass Y(int r10, int g10, int b10, long a10, int a11) {
        PolygonRenderPass ib2;
        block4: {
            block5: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x6C8BA9CFCC3L;
                long l12 = l10 ^ 0x5B5CA56C4781L;
                this.o(l12, 4);
                MemoryUtil.memPutByte((long)this.O, (byte)((byte)r10));
                MemoryUtil.memPutByte((long)(this.O + 1L), (byte)((byte)g10));
                CallSite callSite = ReflectionInterop.a("A", (long)1654965615830496623L, (long)a10);
                MemoryUtil.memPutByte((long)(this.O + (long)WatermarkWidget), (byte)((byte)b10));
                MemoryUtil.memPutByte((long)(this.O + (long)3), (byte)((byte)RangesKt.coerceAtMost((int)((float)a11 * RenderUtil.E.p()), (int)PolygonRenderPass.b("q", (int)19883, (long)(0x75DAD2F48B640883L ^ a10)))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        this.O += (long)4;
                        ib2 = this;
                        if (callSite2 != null) break block4;
                        if (ib2.l) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    this.o(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ib2 = this;
        }
        return ib2;
    }

    private final void o(long l10, int n10) {
        l10 = a ^ l10;
        int n11 = (int)(this.O - this.y);
        if (n11 + n10 > this.B.capacity()) {
            ByteBuffer byteBuffer = this.B;
            int n12 = Math.max(byteBuffer.capacity() * WatermarkWidget, n11 + n10);
            ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer((int)n12);
            MemoryUtil.memCopy((long)MemoryUtil.memAddress0((Buffer)byteBuffer), (long)MemoryUtil.memAddress0((Buffer)byteBuffer2), (long)n11);
            this.B = byteBuffer2;
            this.y = MemoryUtil.memAddress0((Buffer)this.B);
            this.O = this.y + (long)n11;
        }
    }

    private final void E(long l10, int n10) {
        l10 = a ^ l10;
        int n11 = this.h * 4;
        if (n11 + n10 > this.d.capacity()) {
            ByteBuffer byteBuffer = this.d;
            int n12 = Math.max(byteBuffer.capacity() * WatermarkWidget, n11 + n10);
            ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer((int)n12);
            MemoryUtil.memCopy((long)MemoryUtil.memAddress0((Buffer)byteBuffer), (long)MemoryUtil.memAddress0((Buffer)byteBuffer2), (long)n11);
            this.d = byteBuffer2;
            this.G = MemoryUtil.memAddress0((Buffer)this.d);
        }
    }

    private final PolygonRenderPass o(long l10) {
        block12: {
            block15: {
                PolygonRenderPass ib2;
                int n10;
                block16: {
                    Object object;
                    CallSite callSite;
                    long l11;
                    block13: {
                        block14: {
                            int n11;
                            int n12;
                            block10: {
                                block11: {
                                    int n13;
                                    l11 = (l10 = a ^ l10) ^ 0x6083E57AC7EEL;
                                    n10 = this.z;
                                    this.z = n10 + 1;
                                    callSite = ReflectionInterop.a("A", (long)-5793368508852450303L, (long)l10);
                                    this.E[this.F] = n13 = n10;
                                    n10 = this.F;
                                    try {
                                        n12 = this.F = n10 + 1;
                                        n11 = this.x;
                                        if (callSite != null) break block10;
                                        if (n11 == 0) break block11;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n11 = WatermarkWidget;
                                    break block10;
                                }
                                n11 = 4;
                            }
                            try {
                                try {
                                    if (n12 != n11) break block12;
                                    object = this.x;
                                    if (callSite != null) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (object == 0) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            object = WatermarkWidget;
                            break block13;
                        }
                        object = PolygonRenderPass.b("q", (int)21416, (long)(0x7A80C4C654602FEDL ^ l10));
                    }
                    n10 = object;
                    this.E(l11, n10 * 4);
                    long l12 = this.G + (long)this.h * (long)4;
                    try {
                        try {
                            MemoryUtil.memPutInt((long)l12, (int)this.E[0]);
                            MemoryUtil.memPutInt((long)(l12 + (long)4), (int)this.E[1]);
                            ib2 = this;
                            if (callSite != null) break block15;
                            if (ib2.x) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        MemoryUtil.memPutInt((long)(l12 + PolygonRenderPass.c("t", (int)22951, (long)(0x19B26A245A305D82L ^ l10))), (int)this.E[WatermarkWidget]);
                        MemoryUtil.memPutInt((long)(l12 + PolygonRenderPass.c("t", (int)30547, (long)(0x6E4DDFE5FC16F377L ^ l10))), (int)this.E[WatermarkWidget]);
                        MemoryUtil.memPutInt((long)(l12 + PolygonRenderPass.c("t", (int)27615, (long)(0x44B53FDCF06BEFF9L ^ l10))), (int)this.E[3]);
                        MemoryUtil.memPutInt((long)(l12 + PolygonRenderPass.c("t", (int)12059, (long)(0xD75E1E406292B3CL ^ l10))), (int)this.E[0]);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                this.h += n10;
                ib2 = this;
            }
            ib2.F = 0;
        }
        return this;
    }

    @NotNull
    public final Matrix4f I(@NotNull Matrix3x2f m10) {
        Matrix4f matrix4f;
        Intrinsics.checkNotNullParameter(m10, "m");
        Matrix4f matrix4f2 = matrix4f = new Matrix4f();
        boolean bl2 = false;
        matrix4f2.m00(m10.m00());
        matrix4f2.m01(m10.m01());
        matrix4f2.m10(m10.m10());
        matrix4f2.m11(m10.m11());
        matrix4f2.m30(m10.m20());
        matrix4f2.m31(m10.m21());
        return matrix4f;
    }

    public final void C(long a10, @NotNull RenderPipeline pipeline, @NotNull Framebuffer fb2, @Nullable GpuBufferSlice ubo, @Nullable Matrix4f matrix3D, @Nullable Matrix3x2f matrix2D, @NotNull Map samplers) {
        long l10 = (a10 = a ^ a10) ^ 0x3C772CA5FB5FL;
        Intrinsics.checkNotNullParameter(pipeline, (String)((Object)PolygonRenderPass.a("d", (int)17541, (long)(0x6B73B19051BE279EL ^ a10))));
        Intrinsics.checkNotNullParameter(fb2, (String)((Object)PolygonRenderPass.a("d", (int)1185, (long)(0x351F73F4854EE7B3L ^ a10))));
        Intrinsics.checkNotNullParameter(samplers, (String)((Object)PolygonRenderPass.a("d", (int)12951, (long)(0xC105911756B5199L ^ a10))));
        this.K(l10, pipeline, fb2.getColorAttachmentView(), fb2.getDepthAttachmentView(), ubo, matrix3D, matrix2D, samplers);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static void j(PolygonRenderPass var0, RenderPipeline var1Fixall, Framebuffer var2_2, long var3_3, GpuBufferSlice var5_4, Matrix4f var6_5, Matrix3x2f var7_6, Map var8_7, int var9_8, Object var10_9) {
        block17: {
            block18: {
                block15: {
                    block16: {
                        block13: {
                            block14: {
                                block11: {
                                    block12: {
                                        EnumHolder135 = var3_3 = PolygonRenderPass.a ^ var3_3;
                                        Proxy = EnumHolder135 ^ 51786953078363L;
                                        var11_10 = (int)(Proxy >>> 48);
                                        var12_11 = (int)(Proxy << 16 >>> 48);
                                        var13_12 = (int)(Proxy << 32 >>> 32);
                                        var14_13 = EnumHolder135 ^ 69232469076526L;
                                        var16_14 = ReflectionInterop.a("A", (long)4933860880914229216L, (long)var3_3);
                                        try {
                                            ShaderManager = var9_8 & WatermarkWidget;
                                            if (var16_14 != null) break block11;
                                            if (ShaderManager == 0) break block12;
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil156 = Mc.H((short)var11_10, (short)var12_11, var13_12).getFramebuffer();
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)PolygonRenderPass.a("d", (int)19410, (long)(8613042240320243544L ^ var3_3)));
                                        var2_2 = ReflectionUtil156;
                                    }
                                    ShaderManager = var9_8 & 4;
                                }
                                try {
                                    EnumHolder136 = var16_14;
                                    if (var3_3 > 0L) {
                                        if (EnumHolder136 != null) break block13;
                                        if (ShaderManager == 0) break block14;
                                    }
                                    ** GOTO lbl42
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var5_4 = null;
                            }
                            ShaderManager = var9_8 & PolygonRenderPass.b("q", (int)632, (long)(6934501618461054424L ^ var3_3));
                        }
                        try {
                            EnumHolder136 = var16_14;
lbl42:
                            // WatermarkWidget sources

                            if (var3_3 >= 0L) {
                                if (EnumHolder136 != null) break block15;
                                if (ShaderManager == 0) break block16;
                            }
                            ** GOTO lbl57
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        var6_5 = null;
                    }
                    ShaderManager = var9_8 & PolygonRenderPass.b("q", (int)7361, (long)(6420158603143416676L ^ var3_3));
                }
                try {
                    EnumHolder136 = var16_14;
lbl57:
                    // WatermarkWidget sources

                    if (EnumHolder136 != null) break block17;
                    if (ShaderManager == 0) break block18;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
                var7_6 = null;
            }
            ShaderManager = var9_8 & PolygonRenderPass.b("q", (int)15794, (long)(3416589557033544209L ^ var3_3));
        }
        if (ShaderManager != 0) {
            var8_7 = MapsKt.emptyMap();
        }
        var0.C(var14_13, var1Fixall, var2_2, var5_4, var6_5, var7_6, var8_7);
    }

    /*
     * Exception decompiling
     */
    public final void K(long a, @NotNull RenderPipeline pipeline, @Nullable GpuTextureView color, @Nullable GpuTextureView depth, @Nullable GpuBufferSlice ubo, @Nullable Matrix4f matrix3D, @Nullable Matrix3x2f matrix2D, @NotNull Map samplers) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [25[DOLOOP]], but top level block is 26[SIMPLE_IF_TAKEN]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void P(PolygonRenderPass ib2, RenderPipeline renderPipeline, short s10, int n10, GpuTextureView gpuTextureView, GpuTextureView gpuTextureView2, GpuBufferSlice gpuBufferSlice, Matrix4f matrix4f, Matrix3x2f matrix3x2f, int n11, Map map, int n12, Object object) {
        int n13;
        long l10;
        block7: {
            long l11;
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        l11 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ a;
                        l10 = l11 ^ 0x6B6D944086CEL;
                        callSite = ReflectionInterop.a("A", (long)-7608062954651290126L, (long)l11);
                        try {
                            n13 = n12 & PolygonRenderPass.b("q", (int)25627, (long)(0x4811F95F829DA1A5L ^ l11));
                            if (callSite != null) break block5;
                            if (n13 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        matrix4f = null;
                    }
                    n13 = n12 & PolygonRenderPass.b("q", (int)19829, (long)(0x23A524396B4A88C6L ^ l11));
                }
                try {
                    if (callSite != null) break block7;
                    if (n13 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                matrix3x2f = null;
            }
            n13 = n12 & PolygonRenderPass.b("q", (int)31923, (long)(0x62B7EC7F1B523914L ^ l11));
        }
        if (n13 != 0) {
            map = MapsKt.emptyMap();
        }
        ib2.K(l10, renderPipeline, gpuTextureView, gpuTextureView2, gpuBufferSlice, matrix4f, matrix3x2f, map);
    }

    private static final String F() {
        long l10 = a ^ 0x5DF5F7FB81EAL;
        long cfr_ignored_0 = 0x4CE7AFDA55ABA00FL ^ l10;
        return "ctl-polygon-renderpass";
    }

    public PolygonRenderPass(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x64DB95DD1FB5L;
        this(null, 0, false, (int)PolygonRenderPass.b("q", (int)14517, (long)(0x6873C173EC00A626L ^ l10)), l11, null);
    }

    public static void c(String string) {
        M = string;
    }

    public static String m() {
        return M;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                PolygonRenderPass.a = KeyCombiner.a(4334850080388361405L, 8403579901915692103L, MethodHandles.lookup().lookupClass()).a(228513885753416L);
                                var31 = PolygonRenderPass.a ^ 74157755909467L;
                                PolygonRenderPass.e = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", null, (long)-9079378279443159877L, (long)var31);
                                var22Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                                Proxy = new byte[8];
                                ShaderManager = Proxy;
                                Proxy[0] = (byte)(var31 >>> 56);
                                for (var23_2 = 1; var23_2 < 8; ++var23_2) {
                                    ShaderManager = ShaderManager;
                                    ShaderManager[var23_2] = (byte)(var31 << var23_2 * 8 >>> 56);
                                }
                                var22Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                                var29_3 = new String[24];
                                var27_4 = 0;
                                var26_5 = "\u008f\u00b9\u00d7\u00d5\u00ac\n\u0003:)\u00de\u0081 \u001a\u0006\b\u0014;\u00ee\u00c5\u00e0)P+B\u00a3N\u001bWl\u00ae\u00e4\u00b8\u0019\u007fR\u0017{\u00b5\u00c0\u009d\u0090}\u009c:\u008a\u0095\u009eo\u0095\u000b\u00b0:H\u00a3\u00b3\u0092\u0010\u00d9q\u00c3d-7m\u0083\u00a3\u00b4\u00b2\u00bd\u00f8\u0016\u0085[\u00d5\u0091\u0012\u009e\u008b\u0007v\u00d6\u0092\u00bd\u0001\u00a5\u0082\u0085\u00df\u00d0~>\u00cdKw,\u00e29\u00ac\u00f8\u0004\u00c1P\u0098\u008e\u0085\u00ea\u0085\u00aaUA~\u00e0e)w\u0099j\u00a4\u009c%\u00b1\u00f02C\u00f1\u0098\u009eu\u00ec*MX0\u00ec\u00c8\u00a3\u008b\u0005\u00d8\u00d7\u0014\u00a3L\u0088q\u001dV\u00cb+\u00f4\u00f3\u00e8\u00ff\u00cf\u0014#\u00f3\t,\u008f\u001f\u00a0\u00eb,\u00e2\u00f9\u008b\u00d0\u0010\u00b8i\u00dbE\u001d*GA\u0006\u009a\u009a\u0085\u00020\u00ca\u00a5\u0018\u00f9\u000f\u0080\u00e1\u00de\u00bc\u0018A\u00a8yI]V\u00b0\u00ce\u00d7\u0018\u00fd\u00a4P\u00ad%\u00a6\u00ec\u0010\u00fd\u00e9\u00e6\u001cNz\u00cc$\u00da;gF\u0097\u00d1\u00e2\u0001\u0010=&\u00b8\u00faq\u00ac\u00809\u00ceft\u00ebh\u00b97\u0095\u0010\u00bbH\u0085\u001d\u00176\n#zg\u00b7\u00cf\u00aau\u00cd\u001f\u0018\u00a9\u00a7\u0001\u00bd\u008f\f\u00cf\u0097\u0081\u00efD4_\u0092\u00e9\u001fg\u00d4\u0019e\u008f\u00ed\u00bd\u0003\u0010\u00ef\u00a4\u001a3\u0015\u00a8\u00a9\u001a\u001a\u00dd\u009b\u00b8\u0007\u00b9@\u009e0\f<J\u009b_K\u00b6C\u0087\u00e8\u00be:WA\\C!\u00f5\u00aeg\u00ed2\u0018\u00aa\u00e8\u00f25\t\u00b6\u0082p\u00d7@\u000el\f\u00e5\u00a1\u00896R/\u00ba\u0088\u00f0\u00e0V\u001f\u0010|\u0098\u0093\u007f{xx\u0091\u00864o\u00f082,[(\u00a7\t\u0010\u001b\u0010\u00bf\u00ca\u00d7\u0090\u00ee\u0002\u00fd+\u00b2\u0081\u00fc\u00f6r,.\u0003\u00c0\u0000R\u00f0\u00b62\u009df\u00ea\u0084\u00fc\u0006\u008a!\u00a7?AGx(u\u00f5\u00c0\u00e2\u00ee\u00a8\\\u009cD\u00d4\u00ea\u00c7\u00b7\u008b]\u0000\u00ee\u00cb\u0002^\u0013\n \n=:\u00b8\u00bf\u009e\u0014\u0019\u008d\u00ba\u00af\u0017\u00c7\u00cd\u001dJ\u0093\u0010\u00cfP\u00066\u0018\u001aE\u00bb\u00cf\u0081\u00a2\u001e\u00a7@S\u00df\u0098\u00ff|\u00ec\u00bb\u008cE\u00c74\u00f6\u00ae\u0018\u0087D\u00b1\u00afw\u0000Ih\u00c4?\u0088m\u00fc\u009d\u007f\u00d9\u00da\u00e39/\u00cc\u0004\u00f8\u00e5\u00c0a*\u00f2\u00a6(\u00f9\u00c9\u00b5\u00d3S\u001b\u00e9\u009f\u0084\u00cd}\u00ae\u008a\u00ee\u00a5\u0091_\u00a1u\u0001\u00ec\u00db\u0005\u00f9\u0099%\u00bf\u00900\u00b2r\u0006\u00bf\u00e0\u0001n\u00b8o\u009d\u00fb\u009c\u00efz\u001e\u00f2>\u00d8=q#\u00fc=k\u00d4\u000e\u00f1q\u00d6\u00b9\u0003v\u0092\u0004O\u00fc\u0018i@&\u009aQ\u00a5\u0083x\u0080=Ty\u0019\u00c1\u0003-^Y\u009dE\u00c3\u00e3\u0007\u0086t`\u0084\u00db\u0005\u00c9F\u00eas[\u007f^h\u00b1\u001d\u0095\u0088\u0015:S\u00028P\u00a8\u009e)\u00ed[\u00ef\u0012$\u00f5\u00f3\u00d4\u001f[)\u0010S\u00d9\u00bf\u00ad\u00a9\u00dd\u00d9\u0015\u00b4s(\u008fG\u00da\u00a9K:\u00c1a\u00c4-\u00c5\u00a5\u0011N\u00fa\u0006\u00af\u000b\f\u0096\u009aNUW;\u00ac\u00f2\u00d1\\\u0010\u00f9\\F\u00f3E\u0085\u00ce\u0080H\u00f7\n\u00f5\u00e3\u00d0\u008d\u00ae@\u001euR\u00b7\u00c9zvtuA\u009b~;UPSGI\u009eU\u00ac\u00e6,\u00acPd\u00f7\u0080?\u0088\u000b\u000b\u00b8\u00bd\u009b\u00f5\u00d8\u0098\u00ef{\"(S\u0084\u009f\u008a\u00a0\u00bc\u00c2#\u00cb\b\u0006~} \u00b0N\u00f7\u00e4\u0092^m\u00eb\u00186\u009d\u00ed\u00b5\u00f3\u00ca\u009f;\u00c0\u008f\u0002\u00dd\u00c3\u000e\u00bfp\u00cdC\u0006\u00c7\u0010m\u00fb\u00b8\u0010\u0094\u009b\u00a8\u00a5\u00cf\u0090v\u00d7\u00ea\u00cfx\u00e2\u008az<\u001b\u0018{ha>~\u00aa\u00b7\u00a3.'\u00b3\u00d8P\u00d3c\u0095J\u00c5\u0098\u0003@\u00cbj30\u00df\u0004\u0096\u001a@\u00f83\u00a0`hP\u00a5\u0098\u00e7\u00e2\u008d;CTk\u00f3\u0086\u00f5\u00e8\u0085\u00be\u00dc\u00e7\u00e5\u00f6\u0010\u00b1D\u009d\u00eb\u00cfg\u0094!k\u00b2\u0015\u00ee\u00abO\u008f\u00dd\u00b2\u0010K\u008b\b!\u00d9\u0018+\u0086\u00e2\u00c7\u0089\u0085\u00fc\u00fc9p";
                                var28_6 = "\u008f\u00b9\u00d7\u00d5\u00ac\n\u0003:)\u00de\u0081 \u001a\u0006\b\u0014;\u00ee\u00c5\u00e0)P+B\u00a3N\u001bWl\u00ae\u00e4\u00b8\u0019\u007fR\u0017{\u00b5\u00c0\u009d\u0090}\u009c:\u008a\u0095\u009eo\u0095\u000b\u00b0:H\u00a3\u00b3\u0092\u0010\u00d9q\u00c3d-7m\u0083\u00a3\u00b4\u00b2\u00bd\u00f8\u0016\u0085[\u00d5\u0091\u0012\u009e\u008b\u0007v\u00d6\u0092\u00bd\u0001\u00a5\u0082\u0085\u00df\u00d0~>\u00cdKw,\u00e29\u00ac\u00f8\u0004\u00c1P\u0098\u008e\u0085\u00ea\u0085\u00aaUA~\u00e0e)w\u0099j\u00a4\u009c%\u00b1\u00f02C\u00f1\u0098\u009eu\u00ec*MX0\u00ec\u00c8\u00a3\u008b\u0005\u00d8\u00d7\u0014\u00a3L\u0088q\u001dV\u00cb+\u00f4\u00f3\u00e8\u00ff\u00cf\u0014#\u00f3\t,\u008f\u001f\u00a0\u00eb,\u00e2\u00f9\u008b\u00d0\u0010\u00b8i\u00dbE\u001d*GA\u0006\u009a\u009a\u0085\u00020\u00ca\u00a5\u0018\u00f9\u000f\u0080\u00e1\u00de\u00bc\u0018A\u00a8yI]V\u00b0\u00ce\u00d7\u0018\u00fd\u00a4P\u00ad%\u00a6\u00ec\u0010\u00fd\u00e9\u00e6\u001cNz\u00cc$\u00da;gF\u0097\u00d1\u00e2\u0001\u0010=&\u00b8\u00faq\u00ac\u00809\u00ceft\u00ebh\u00b97\u0095\u0010\u00bbH\u0085\u001d\u00176\n#zg\u00b7\u00cf\u00aau\u00cd\u001f\u0018\u00a9\u00a7\u0001\u00bd\u008f\f\u00cf\u0097\u0081\u00efD4_\u0092\u00e9\u001fg\u00d4\u0019e\u008f\u00ed\u00bd\u0003\u0010\u00ef\u00a4\u001a3\u0015\u00a8\u00a9\u001a\u001a\u00dd\u009b\u00b8\u0007\u00b9@\u009e0\f<J\u009b_K\u00b6C\u0087\u00e8\u00be:WA\\C!\u00f5\u00aeg\u00ed2\u0018\u00aa\u00e8\u00f25\t\u00b6\u0082p\u00d7@\u000el\f\u00e5\u00a1\u00896R/\u00ba\u0088\u00f0\u00e0V\u001f\u0010|\u0098\u0093\u007f{xx\u0091\u00864o\u00f082,[(\u00a7\t\u0010\u001b\u0010\u00bf\u00ca\u00d7\u0090\u00ee\u0002\u00fd+\u00b2\u0081\u00fc\u00f6r,.\u0003\u00c0\u0000R\u00f0\u00b62\u009df\u00ea\u0084\u00fc\u0006\u008a!\u00a7?AGx(u\u00f5\u00c0\u00e2\u00ee\u00a8\\\u009cD\u00d4\u00ea\u00c7\u00b7\u008b]\u0000\u00ee\u00cb\u0002^\u0013\n \n=:\u00b8\u00bf\u009e\u0014\u0019\u008d\u00ba\u00af\u0017\u00c7\u00cd\u001dJ\u0093\u0010\u00cfP\u00066\u0018\u001aE\u00bb\u00cf\u0081\u00a2\u001e\u00a7@S\u00df\u0098\u00ff|\u00ec\u00bb\u008cE\u00c74\u00f6\u00ae\u0018\u0087D\u00b1\u00afw\u0000Ih\u00c4?\u0088m\u00fc\u009d\u007f\u00d9\u00da\u00e39/\u00cc\u0004\u00f8\u00e5\u00c0a*\u00f2\u00a6(\u00f9\u00c9\u00b5\u00d3S\u001b\u00e9\u009f\u0084\u00cd}\u00ae\u008a\u00ee\u00a5\u0091_\u00a1u\u0001\u00ec\u00db\u0005\u00f9\u0099%\u00bf\u00900\u00b2r\u0006\u00bf\u00e0\u0001n\u00b8o\u009d\u00fb\u009c\u00efz\u001e\u00f2>\u00d8=q#\u00fc=k\u00d4\u000e\u00f1q\u00d6\u00b9\u0003v\u0092\u0004O\u00fc\u0018i@&\u009aQ\u00a5\u0083x\u0080=Ty\u0019\u00c1\u0003-^Y\u009dE\u00c3\u00e3\u0007\u0086t`\u0084\u00db\u0005\u00c9F\u00eas[\u007f^h\u00b1\u001d\u0095\u0088\u0015:S\u00028P\u00a8\u009e)\u00ed[\u00ef\u0012$\u00f5\u00f3\u00d4\u001f[)\u0010S\u00d9\u00bf\u00ad\u00a9\u00dd\u00d9\u0015\u00b4s(\u008fG\u00da\u00a9K:\u00c1a\u00c4-\u00c5\u00a5\u0011N\u00fa\u0006\u00af\u000b\f\u0096\u009aNUW;\u00ac\u00f2\u00d1\\\u0010\u00f9\\F\u00f3E\u0085\u00ce\u0080H\u00f7\n\u00f5\u00e3\u00d0\u008d\u00ae@\u001euR\u00b7\u00c9zvtuA\u009b~;UPSGI\u009eU\u00ac\u00e6,\u00acPd\u00f7\u0080?\u0088\u000b\u000b\u00b8\u00bd\u009b\u00f5\u00d8\u0098\u00ef{\"(S\u0084\u009f\u008a\u00a0\u00bc\u00c2#\u00cb\b\u0006~} \u00b0N\u00f7\u00e4\u0092^m\u00eb\u00186\u009d\u00ed\u00b5\u00f3\u00ca\u009f;\u00c0\u008f\u0002\u00dd\u00c3\u000e\u00bfp\u00cdC\u0006\u00c7\u0010m\u00fb\u00b8\u0010\u0094\u009b\u00a8\u00a5\u00cf\u0090v\u00d7\u00ea\u00cfx\u00e2\u008az<\u001b\u0018{ha>~\u00aa\u00b7\u00a3.'\u00b3\u00d8P\u00d3c\u0095J\u00c5\u0098\u0003@\u00cbj30\u00df\u0004\u0096\u001a@\u00f83\u00a0`hP\u00a5\u0098\u00e7\u00e2\u008d;CTk\u00f3\u0086\u00f5\u00e8\u0085\u00be\u00dc\u00e7\u00e5\u00f6\u0010\u00b1D\u009d\u00eb\u00cfg\u0094!k\u00b2\u0015\u00ee\u00abO\u008f\u00dd\u00b2\u0010K\u008b\b!\u00d9\u0018+\u0086\u00e2\u00c7\u0089\u0085\u00fc\u00fc9p".length();
                                var25_7 = 40;
                                var24_8 = -1;
lbl21:
                                // WatermarkWidget sources

                                while (true) {
                                    Internal36 = ++var24_8;
                                    ReflectionUtil156 = var26_5.substring(Internal36, Internal36 + var25_7);
                                    EnumHolder136 = -1;
                                    break block26;
                                    break;
                                }
lbl26:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = PolygonRenderPass.a(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    var26_5 = "\u00f5\u0086\u0085\u00d9\u009c\u00c1\u00e4N\u00bc.\b\u00a0\u00f8)\u0011\u00c6L\u00fc\u00ac\u00a4'\u009c:\u00ab !7\u009a\u0097@9\u00be\u00fb\u00a4\u00b9}c\u0083;v\u00ad\u00a1X\u0090\u00d1\u00a7Y\u00cd\u00d5\u00d4&\u00f5\u00caP\u00a8K\u00ea";
                                    var28_6 = "\u00f5\u0086\u0085\u00d9\u009c\u00c1\u00e4N\u00bc.\b\u00a0\u00f8)\u0011\u00c6L\u00fc\u00ac\u00a4'\u009c:\u00ab !7\u009a\u0097@9\u00be\u00fb\u00a4\u00b9}c\u0083;v\u00ad\u00a1X\u0090\u00d1\u00a7Y\u00cd\u00d5\u00d4&\u00f5\u00caP\u00a8K\u00ea".length();
                                    var25_7 = 24;
                                    var24_8 = -1;
lbl35:
                                    // WatermarkWidget sources

                                    while (true) {
                                        EnumHolder137 = ++var24_8;
                                        ReflectionUtil156 = var26_5.substring(EnumHolder137, EnumHolder137 + var25_7);
                                        EnumHolder136 = 0;
                                        break block26;
                                        break;
                                    }
                                    break;
                                }
lbl40:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = PolygonRenderPass.a(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    break block27;
                                    break;
                                }
                            }
                            var30_9 = var22Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                            switch (EnumHolder136) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl52:
                                // 1 sources

                                ** continue;
                            }
                        }
                        PolygonRenderPass.b = var29_3;
                        PolygonRenderPass.c = new String[24];
                        PolygonRenderPass.k = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                        RenderUtil08 = new byte[8];
                        ItemUtil10 = RenderUtil08;
                        RenderUtil08[0] = (byte)(var31 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ItemUtil10 = ItemUtil10;
                            ItemUtil10[var12_11] = (byte)(var31 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[20];
                        var14_13 = 0;
                        var15_14 = "\u00ff\u00ed\u008b\u00c2<\u00bf\u00f0\u0014r\u00f1\u0004Q$\u001b\u00e32\u00b3;\u00e8\u00f5z\u0013y\u00eb\u0000\u00de\u001dgL\u00cd\\\u00d8\u00a4\u009f\u00c7\u00e4\u00a6\u00d6\u00f1o\u00a6\u00a3\u009c\u00f1\u00b8j\u00823\u00c3b\u00e8\u00b9\u009fS\u00a8QS\u00b6\u008a@\u0084l\u00edvh\u0019\u00d2\u0016\u00c7\u0091\u00c9G\u00c8\u000f\u00b9\u00ad\u0002\u00d3\u00c1\"\"\u00fa\u00c9\u00e2=>\u0006\u00cf^\u009c\u0001\u0080\u00dc\u00e0\u00c8\u0087\u00dc\fBpZ\u00cc\u001d\u00f3\u00a4c-\u0096\u00b2u\u00a2\u000fT\u00f7\u00e2\u00b2g\u00f4\u00e3\u00b8\u008f~\u00ab;\u000e\u009c\u00d3\u001bj\u008b\u00eb\u00c7\\\u009c\u00cb\u0097l\u00ff\u009a9\u00feUMN";
                        var16_15 = "\u00ff\u00ed\u008b\u00c2<\u00bf\u00f0\u0014r\u00f1\u0004Q$\u001b\u00e32\u00b3;\u00e8\u00f5z\u0013y\u00eb\u0000\u00de\u001dgL\u00cd\\\u00d8\u00a4\u009f\u00c7\u00e4\u00a6\u00d6\u00f1o\u00a6\u00a3\u009c\u00f1\u00b8j\u00823\u00c3b\u00e8\u00b9\u009fS\u00a8QS\u00b6\u008a@\u0084l\u00edvh\u0019\u00d2\u0016\u00c7\u0091\u00c9G\u00c8\u000f\u00b9\u00ad\u0002\u00d3\u00c1\"\"\u00fa\u00c9\u00e2=>\u0006\u00cf^\u009c\u0001\u0080\u00dc\u00e0\u00c8\u0087\u00dc\fBpZ\u00cc\u001d\u00f3\u00a4c-\u0096\u00b2u\u00a2\u000fT\u00f7\u00e2\u00b2g\u00f4\u00e3\u00b8\u008f~\u00ab;\u000e\u009c\u00d3\u001bj\u008b\u00eb\u00c7\\\u009c\u00cb\u0097l\u00ff\u009a9\u00feUMN".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block28;
                            break;
                        }
lbl79:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u000e\u00daW8\u0096R\b?Z\u0090\u00a8\b*\u00d6\u00a6\u0015";
                            var16_15 = "\u000e\u00daW8\u0096R\b?Z\u0090\u00a8\b*\u00d6\u00a6\u0015".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block28;
                                break;
                            }
                            break;
                        }
lbl92:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block29;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[WatermarkWidget] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl105:
                        // 1 sources

                        ** continue;
                    }
                }
                PolygonRenderPass.f = var17_12;
                PolygonRenderPass.j = new Integer[20];
                PolygonRenderPass.o = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var31 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var31 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[5];
                var3_23 = 0;
                var4_24 = "\u008e\u0086\u00c7Sn\u00b9\rDQ_W\u00f9Z\u009e\u00eb\u0081\u00dc\u001ba\u00a6\u00e8\u0081xb";
                var5_25 = "\u008e\u0086\u00c7Sn\u00b9\rDQ_W\u00f9Z\u009e\u00eb\u0081\u00dc\u001ba\u00a6\u00e8\u0081xb".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v18 = var6_22;
                    v19 = var3_23++;
                    v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v21 = -1;
                    break block30;
                    break;
                }
lbl132:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "!\u00b6\t!r\u00d5x\u001d\u00da;J1\u00f5/\u00e8\r";
                    var5_25 = "!\u00b6\t!r\u00d5x\u001d\u00da;J1\u00f5/\u00e8\r".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v18 = var6_22;
                        v19 = var3_23++;
                        v20 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v21 = 0;
                        break block30;
                        break;
                    }
                    break;
                }
lbl145:
                // 1 sources

                while (true) {
                    v18[v19] = v22;
                    if (var2_26 < var5_25) ** continue;
                    break block31;
                    break;
                }
            }
            var8_28 = v20;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v22 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v21) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl158:
                // 1 sources

                ** continue;
            }
        }
        PolygonRenderPass.m = var6_22;
        PolygonRenderPass.n = new Long[5];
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x81C;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PolygonRenderPass", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            PolygonRenderPass.c[n11] = PolygonRenderPass.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PolygonRenderPass.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PolygonRenderPass" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5324;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PolygonRenderPass", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PolygonRenderPass.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PolygonRenderPass.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PolygonRenderPass" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2B46;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PolygonRenderPass", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            PolygonRenderPass.n[n11] = l13;
        }
        return n[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = PolygonRenderPass.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PolygonRenderPass" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PolygonRenderPass.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(PolygonRenderPass.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(PolygonRenderPass.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

