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

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL32C;
import su.catlean.ReflectionUtil01;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.LambdaFn09;
import su.catlean.ReflectionUtil50;
import su.catlean.EnumHolder55;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil101;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionUtil120;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.UI;
import su.catlean.ShaderManager;
import su.catlean.ReflectionUtil156;

public final class RenderTargets {
    @NotNull
    public static final RenderTargets w;
    @NotNull
    private static List j;
    @NotNull
    private static List B;
    @NotNull
    private static List p;
    @NotNull
    private static List y;
    @NotNull
    private static List l;
    @NotNull
    private static List G;
    @NotNull
    private static List N;
    @Nullable
    private static WindowFramebuffer J;
    @Nullable
    private static WindowFramebuffer m;
    private static boolean C;
    private static boolean d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private RenderTargets() {
    }

    @NotNull
    public final List m() {
        return j;
    }

    public final void x(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)6167, (long)(0x101A0600861D0C1CL ^ a10))));
        j = list;
    }

    @NotNull
    public final List J() {
        return B;
    }

    public final void l(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)6167, (long)(0x101A1D3E85989043L ^ a10))));
        B = list;
    }

    @NotNull
    public final List k() {
        return p;
    }

    public final void E(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)1043, (long)(0x4D435A630C91EF0AL ^ a10))));
        p = list;
    }

    @NotNull
    public final List p() {
        return y;
    }

    public final void V(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)6167, (long)(0x101A6D99ABFCD0C7L ^ a10))));
        y = list;
    }

    @NotNull
    public final List t() {
        return l;
    }

    public final void b(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)6167, (long)(0x101A356D46BADCB8L ^ a10))));
        l = list;
    }

    @NotNull
    public final List B() {
        return G;
    }

    public final void q(short a10, char a11, int a12, @NotNull List list) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)6167, (long)(0x101A60932BC92BF4L ^ l10))));
        G = list;
    }

    @NotNull
    public final List M() {
        return N;
    }

    public final void N(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)RenderTargets.a("j", (int)6167, (long)(0x101A08D32AD21EBBL ^ a10))));
        N = list;
    }

    @Flow(priority=-10)
    private final void B(Render3DEvent render3DEvent) {
        long l10;
        long l11 = l10 = a ^ 0x6303798A8A5EL;
        long l12 = l11 ^ 0x21D13FE8319DL;
        long l13 = l11 ^ 0x3D96366548B4L;
        int n10 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        long l15 = l11 ^ 0x737961449ED7L;
        long l16 = l11 ^ 0x295C0D7445E8L;
        int n11 = (int)(l16 >>> 48);
        int n12 = (int)(l16 << 16 >>> 32);
        int n13 = (int)(l16 << 48 >>> 48);
        long l17 = l11 ^ 0x41EC474BD576L;
        LambdaFn09.A.g(l12, render3DEvent.getStack());
        this.f((short)n11, render3DEvent.getStack(), n12, n13);
        this.L(render3DEvent.getStack(), l15);
        this.W(render3DEvent.getStack(), l17);
        this.B(render3DEvent.getStack(), (short)n10, l14);
        j.clear();
        B.clear();
        p.clear();
        y.clear();
        l.clear();
        G.clear();
        N.clear();
    }

    private final void B(MatrixStack matrixStack, short s10, long l10) {
        boolean bl2;
        CallSite callSite;
        long l11;
        long l12;
        int n10;
        int n11;
        int n12;
        long l13;
        long l14;
        block7: {
            block8: {
                long l15 = l14 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ a;
                l13 = l15 ^ 0x1437D85910E3L;
                long l16 = l15 ^ 0x1BFEA2B7466CL;
                n12 = (int)(l16 >>> 48);
                n11 = (int)(l16 << 16 >>> 32);
                n10 = (int)(l16 << 48 >>> 48);
                l12 = l15 ^ 0x6872B41CC3C5L;
                l11 = l15 ^ 0x547DDD54CE05L;
                callSite = ReflectionInterop.a("A", (long)-4346448124484660923L, (long)l14);
                try {
                    bl2 = ((Collection)B).isEmpty();
                    if (callSite != null) break block7;
                    if (bl2) break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block7;
            }
            bl2 = false;
        }
        if (bl2) {
            boolean bl3;
            block9: {
                block10: {
                    this.v((char)n12, n11, (char)n10);
                    VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                    Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderTargets.a("j", (int)16609, (long)(0x2A803326822FF5A7L ^ l14))));
                    PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, B.size() * RenderTargets.b("m", (int)23579, (long)(0x31E15BF7FA5C1C25L ^ l14)), false, 4, l13, null);
                    Iterable iterable = B;
                    boolean bl4 = false;
                    block4: for (Object t10 : iterable) {
                        ReflectionUtil50 f52 = (ReflectionUtil50)t10;
                        bl3 = false;
                        if (l10 < 0L) break block9;
                        boolean bl5 = bl3;
                        try {
                            w.b(ib2, f52.j(), f52.J(), l11, f52.J());
                            while (callSite == null) {
                                if (callSite == null) continue block4;
                                if (l10 < 0L) continue;
                                break block4;
                            }
                            break block10;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    RenderPipeline renderPipeline = ShaderManager.S.z();
                    WindowFramebuffer windowFramebuffer = J;
                    Intrinsics.checkNotNull(windowFramebuffer);
                    PolygonRenderPass.j(ib2, renderPipeline, (Framebuffer)windowFramebuffer, l12, null, matrixStack.peek().getPositionMatrix(), null, null, (int)RenderTargets.b("m", (int)12679, (long)(0x490A09FB513971B1L ^ l14)), null);
                }
                bl3 = true;
            }
            C = bl3;
        }
    }

    private final void f(short s10, MatrixStack matrixStack, int n10, int n11) {
        block25: {
            boolean bl2;
            Object object;
            Object t10;
            Iterator iterator2;
            PolygonRenderPass ib2;
            CallSite callSite;
            long l10;
            long l11;
            long l12;
            block23: {
                Iterator iterator3;
                Iterable iterable;
                block24: {
                    long l13;
                    long l14;
                    block20: {
                        boolean bl3;
                        block21: {
                            block22: {
                                block18: {
                                    block19: {
                                        long l15 = l12 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ a;
                                        l14 = l15 ^ 0xFDE3481DBFL;
                                        l11 = l15 ^ 0x33A66BCE6883L;
                                        l10 = l15 ^ 0x7CB88F0DCE99L;
                                        l13 = l15 ^ 0x40B7E645C359L;
                                        callSite = ReflectionInterop.a("A", (long)-3534687167542666215L, (long)l12);
                                        try {
                                            bl3 = ((Collection)j).isEmpty();
                                            if (callSite != null) break block18;
                                            if (bl3) break block19;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        bl3 = true;
                                        break block18;
                                    }
                                    bl3 = false;
                                }
                                try {
                                    try {
                                        if (s10 >= 0) {
                                            if (bl3) break block20;
                                            bl3 = ((Collection)y).isEmpty();
                                        }
                                        if (callSite != null) break block21;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (bl3) break block22;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bl3 = true;
                                break block21;
                            }
                            bl3 = false;
                        }
                        if (!bl3) break block25;
                    }
                    VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                    Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderTargets.a("j", (int)7030, (long)(0x6A02C1848911A369L ^ l12))));
                    ib2 = new PolygonRenderPass(vertexFormat, j.size() * RenderTargets.b("m", (int)18927, (long)(0x13597AF024A8488L ^ l12)) + y.size(), false, 4, l14, null);
                    iterable = j;
                    boolean bl4 = false;
                    iterator2 = iterable.iterator();
                    block10: while (iterator2.hasNext()) {
                        iterator3 = iterator2;
                        if (n11 < 0) break block23;
                        t10 = iterator3.next();
                        object = (ReflectionUtil50)t10;
                        bl2 = false;
                        try {
                            w.b(ib2, ((ReflectionUtil50)object).j(), ((ReflectionUtil50)object).J(), l13, ((ReflectionUtil50)object).H());
                            while (callSite == null) {
                                if (callSite == null) continue block10;
                                if (s10 < 0) continue;
                                break block10;
                            }
                            break block24;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    iterable = y;
                    bl4 = false;
                }
                iterator3 = iterator2 = iterable.iterator();
            }
            block12: while (iterator2.hasNext()) {
                t10 = iterator2.next();
                object = (ReflectionUtil01)t10;
                bl2 = false;
                try {
                    w.y(((ReflectionUtil01)object).T(), l11, ib2, ((ReflectionUtil01)object).i(), ((ReflectionUtil01)object).a());
                    do {
                        CallSite callSite2 = callSite;
                        if (s10 >= 0) {
                            if (callSite2 != null) break block12;
                            callSite2 = callSite;
                        }
                        if (callSite2 == null) continue block12;
                    } while (n11 <= 0);
                    break;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            PolygonRenderPass.j(ib2, ShaderManager.S.b(), null, l10, null, matrixStack.peek().getPositionMatrix(), null, null, (int)RenderTargets.b("m", (int)21185, (long)(0x75C6CDD4F99A9FAAL ^ l12)), null);
        }
    }

    private final void W(MatrixStack matrixStack, long l10) {
        boolean bl2;
        CallSite callSite;
        long l11;
        long l12;
        int n10;
        int n11;
        int n12;
        long l13;
        block7: {
            block8: {
                long l14 = l10 = a ^ l10;
                l13 = l14 ^ 0x69D17489E5E1L;
                long l15 = l14 ^ 0x71A54EBA2DF1L;
                n12 = (int)(l15 >>> 48);
                n11 = (int)(l15 << 16 >>> 48);
                n10 = (int)(l15 << 32 >>> 32);
                l12 = l14 ^ 0x204117E7C16L;
                l11 = l14 ^ 0x1408C5325E07L;
                callSite = ReflectionInterop.a("A", (long)6803861583748615303L, (long)l10);
                try {
                    bl2 = ((Collection)N).isEmpty();
                    if (callSite != null) break block7;
                    if (bl2) break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block7;
            }
            bl2 = false;
        }
        if (bl2) {
            Object object;
            block9: {
                block10: {
                    GL32C.glEnable((int)RenderTargets.b("m", (int)13191, (long)(0x7F7D5418012B6E7AL ^ l10)));
                    GL32C.glHint((int)RenderTargets.b("m", (int)20710, (long)(0x12769A26646F8D10L ^ l10)), (int)RenderTargets.b("m", (int)25766, (long)(0x20E8E304590FB95CL ^ l10)));
                    VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                    Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderTargets.a("j", (int)7030, (long)(0x6A02A934C32E33F7L ^ l10))));
                    boolean bl3 = true;
                    int n13 = N.size();
                    VertexFormat vertexFormat2 = vertexFormat;
                    PolygonRenderPass ib2 = new PolygonRenderPass(l12, vertexFormat2, n13, bl3);
                    Iterable iterable = N;
                    boolean bl4 = false;
                    block4: for (Object t10 : iterable) {
                        ReflectionUtil156 v42 = (ReflectionUtil156)t10;
                        object = 0;
                        if (l10 < 0L) break block9;
                        int n14 = object;
                        try {
                            RenderTargets.n(w, ib2, v42.j(), v42.D(), v42.T(), l13, v42.E(), false, (int)RenderTargets.b("m", (int)6020, (long)(0x4CFC1264C2C4A68L ^ l10)), null);
                            while (callSite == null) {
                                if (callSite == null) continue block4;
                                if (l10 < 0L) continue;
                                break block4;
                            }
                            break block10;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    RenderPipeline renderPipeline = ShaderManager.S.C();
                    Framebuffer framebuffer = Mc.H((short)n12, (short)n11, n10).getFramebuffer();
                    Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)RenderTargets.a("j", (int)21723, (long)(0x36373C4C57BBFC5BL ^ l10))));
                    PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l11, null, matrixStack.peek().getPositionMatrix(), null, null, (int)RenderTargets.b("m", (int)3052, (long)(0x3BE7F9B488545614L ^ l10)), null);
                }
                object = RenderTargets.b("m", (int)13191, (long)(0x7F7D5418012B6E7AL ^ l10));
            }
            GL32C.glDisable((int)object);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void L(MatrixStack var1Fixall, long var2_2) {
        block41: {
            block50: {
                block51: {
                    block49: {
                        block48: {
                            block46: {
                                block47: {
                                    block44: {
                                        block45: {
                                            block42: {
                                                block43: {
                                                    block39: {
                                                        block40: {
                                                            block37: {
                                                                block38: {
                                                                    block35: {
                                                                        block36: {
                                                                            EnumHolder135 = var2_2 = RenderTargets.a ^ var2_2;
                                                                            var4_3 = EnumHolder135 ^ 136453992345414L;
                                                                            Proxy = EnumHolder135 ^ 1406541682690L;
                                                                            var6_4 = (int)(Proxy >>> 48);
                                                                            var7_5 = (int)(Proxy << 16 >>> 32);
                                                                            var8_6 = (int)(Proxy << 48 >>> 48);
                                                                            ShaderManager = EnumHolder135 ^ 73875194209872L;
                                                                            var9_7 = (int)(ShaderManager >>> 48);
                                                                            var10_8 = (int)(ShaderManager << 16 >>> 48);
                                                                            var11_9 = (int)(ShaderManager << 32 >>> 32);
                                                                            var12_10 = EnumHolder135 ^ 120564153343296L;
                                                                            var14_11 = EnumHolder135 ^ 53400258557879L;
                                                                            var16_12 = EnumHolder135 ^ 32619987552725L;
                                                                            var18_13 = EnumHolder135 ^ 128661414863060L;
                                                                            var20_14 = EnumHolder135 ^ 42459564152230L;
                                                                            var25_15 = ReflectionInterop.a("A", (long)1570945495122839334L, (long)var2_2);
                                                                            try {
                                                                                Internal36 = ((Collection)RenderTargets.p).isEmpty();
                                                                                if (var25_15 != null) break block35;
                                                                                if (Internal36) break block36;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            Internal36 = true;
                                                                            break block35;
                                                                        }
                                                                        Internal36 = false;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            block52: {
                                                                                if (var2_2 < 0L) break block52;
                                                                                if (Internal36) ** GOTO lbl85
                                                                                Internal36 = ((Collection)RenderTargets.l).isEmpty();
                                                                            }
                                                                            if (var25_15 != null) break block37;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        if (Internal36) break block38;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    Internal36 = true;
                                                                    break block37;
                                                                }
                                                                Internal36 = false;
                                                            }
                                                            try {
                                                                try {
                                                                    block53: {
                                                                        if (var2_2 <= 0L) break block53;
                                                                        if (Internal36) ** GOTO lbl85
                                                                        Internal36 = ((Collection)RenderTargets.G).isEmpty();
                                                                    }
                                                                    if (var25_15 != null) break block39;
                                                                }
                                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (Internal36) break block40;
                                                            }
                                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            Internal36 = true;
                                                            break block39;
                                                        }
                                                        Internal36 = false;
                                                    }
                                                    try {
                                                        try {
                                                            if (!Internal36) break block41;
lbl85:
                                                            // 3 sources

                                                            if (var2_2 <= 0L) break block42;
                                                            if (UI.e.p((short)var6_4, var7_5, (short)var8_6) != EnumHolder55.NEW) break block43;
                                                        }
                                                        catch (NoWhenBranchMatchedException ItemUtil10) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        this.F(var16_12);
                                                    }
                                                    catch (NoWhenBranchMatchedException v10) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                GL32C.glEnable((int)RenderTargets.b("m", (int)32638, (long)(7620751487834286386L ^ var2_2)));
                                                GL32C.glHint((int)RenderTargets.b("m", (int)738, (long)(4438755018539308212L ^ var2_2)), (int)RenderTargets.b("m", (int)31077, (long)(3607577755319201591L ^ var2_2)));
                                            }
                                            v11 = VertexFormats.POSITION_COLOR;
                                            Intrinsics.checkNotNullExpressionValue(v11, (String)RenderTargets.a("j", (int)7030, (long)(7638839037609998422L ^ var2_2)));
                                            var22_16 = true;
                                            var23_17 = RenderTargets.G.size() + RenderTargets.l.size() * 4 + RenderTargets.p.size() * RenderTargets.b("m", (int)5544, (long)(2096168557713753083L ^ var2_2));
                                            var24_18 = v11;
                                            var26_19 = new PolygonRenderPass(var14_11, var24_18, var23_17, var22_16);
                                            var27_20 = RenderTargets.p;
                                            var28_21 = false;
                                            var29_22 = var27_20.iterator();
                                            block26: while (var29_22.hasNext()) {
                                                v12 = var29_22;
                                                if (var2_2 <= 0L) break block44;
                                                var30_23 = v12.next();
                                                var31_24 = (ReflectionUtil50)var30_23;
                                                var32_25 = false;
                                                try {
                                                    RenderTargets.w.t(var31_24.j(), var26_19, var31_24.J(), var31_24.H(), var18_13);
                                                    while (var25_15 == null) {
                                                        if (var25_15 == null) continue block26;
                                                        if (var2_2 <= 0L) continue;
                                                        break block26;
                                                    }
                                                    break block45;
                                                }
                                                catch (NoWhenBranchMatchedException v13) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            var27_20 = RenderTargets.l;
                                            var28_21 = false;
                                        }
                                        v12 = var29_22 = var27_20.iterator();
                                    }
                                    block28: while (var29_22.hasNext()) {
                                        v14 = var29_22;
                                        if (var2_2 < 0L) break block46;
                                        var30_23 = v14.next();
                                        var31_24 = (ReflectionUtil01)var30_23;
                                        var32_25 = false;
                                        try {
                                            RenderTargets.w.A(var31_24.T(), var26_19, var31_24.i(), var31_24.a(), var4_3);
                                            while (var25_15 == null) {
                                                if (var25_15 == null) continue block28;
                                                if (var2_2 <= 0L) continue;
                                                break block28;
                                            }
                                            break block47;
                                        }
                                        catch (NoWhenBranchMatchedException v15) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    var27_20 = RenderTargets.G;
                                    var28_21 = false;
                                }
                                v14 = var29_22 = var27_20.iterator();
                            }
                            block30: while (var29_22.hasNext()) {
                                var30_23 = var29_22.next();
                                var31_24 = (ReflectionUtil156)var30_23;
                                var32_25 = false;
                                try {
                                    RenderTargets.w.A(var12_10, var26_19, var31_24.j(), var31_24.D(), var31_24.T(), var31_24.E(), var31_24.k());
                                    while (var2_2 >= 0L && var25_15 == null) {
                                        if (var25_15 == null) continue block30;
                                        if (var2_2 < 0L) continue;
                                        break block30;
                                    }
                                    break;
                                }
                                catch (NoWhenBranchMatchedException v16) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                v17 = var26_19;
                                v18 = ShaderManager.S.d();
                                if (UI.e.p((short)var6_4, var7_5, (short)var8_6) != EnumHolder55.OLD) break block48;
                                v19 = Mc.H((short)var9_7, (short)var10_8, var11_9).getFramebuffer();
                                break block49;
                            }
                            catch (NoWhenBranchMatchedException v20) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        v21 = RenderTargets.m;
                        Intrinsics.checkNotNull(v21);
                        v19 = (Framebuffer)v21;
                    }
                    var27_20 = v19;
                    try {
                        try {
                            Intrinsics.checkNotNull(var27_20);
                            PolygonRenderPass.j(v17, v18, (Framebuffer)var27_20, var20_14, null, var1Fixall.peek().getPositionMatrix(), null, null, (int)RenderTargets.b("m", (int)3052, (long)(4316642113377476021L ^ var2_2)), null);
                            if (var2_2 > 0L) {
                                v22 /* !! */  = RenderTargets.b("m", (int)13191, (long)(9186611571338782171L ^ var2_2));
                                if (var25_15 != null) break block50;
                                GL32C.glDisable((int)v22 /* !! */ );
                            }
                            if (UI.e.p((short)var6_4, var7_5, (short)var8_6) != EnumHolder55.NEW) break block51;
                        }
                        catch (NoWhenBranchMatchedException v23) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v22 /* !! */  = (CallSite)true;
                        break block50;
                    }
                    catch (NoWhenBranchMatchedException v24) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v22 /* !! */  = (CallSite)false;
            }
            RenderTargets.d = v22 /* !! */ ;
        }
    }

    @Flow
    private final void e(Render2DEvent render2DEvent) {
        block17: {
            boolean bl2;
            block18: {
                WindowFramebuffer windowFramebuffer;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                long l12;
                int n11;
                int n12;
                int n13;
                long l13;
                long l14;
                block14: {
                    block15: {
                        boolean bl3;
                        block16: {
                            long l15 = l14 = a ^ 0x13BD5CA40602L;
                            l13 = l15 ^ 0xFA126D232D7L;
                            long l16 = l15 ^ 0x1649C11F9207L;
                            n13 = (int)(l16 >>> 48);
                            n12 = (int)(l16 << 16 >>> 48);
                            n11 = (int)(l16 << 32 >>> 32);
                            l12 = l15 ^ 0x164A2F10550DL;
                            long l17 = l15 ^ 0x3562CB657D6FL;
                            l11 = l17 >>> 16;
                            n10 = (int)(l17 << 48 >>> 48);
                            l10 = l15 ^ 0x73E44A97E1F1L;
                            callSite = ReflectionInterop.a("A", (long)-2190354828555259023L, (long)l14);
                            try {
                                try {
                                    try {
                                        try {
                                            windowFramebuffer = J;
                                            if (callSite != null) break block14;
                                            if (windowFramebuffer == null) break block15;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        bl3 = C;
                                        if (callSite != null) break block16;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (!bl3) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                long cfr_ignored_0 = 0x7F0C5C5E055A2B42L ^ l14;
                                PolygonRenderPass ib2 = new PolygonRenderPass(null, 0, false, 7, l13, null).B(l12);
                                RenderPipeline renderPipeline = ShaderManager.S.B();
                                Framebuffer framebuffer = Mc.H((short)n13, (short)n12, n11).getFramebuffer();
                                long cfr_ignoredFixall = 0x2C4C77ED9F991F6EL ^ l14;
                                Intrinsics.checkNotNullExpressionValue(framebuffer, "getMainRenderTarget(...)");
                                DynamicUniformStorage dynamicUniformStorage = ReflectionUtil101.P.O();
                                WindowFramebuffer windowFramebuffer2 = J;
                                Intrinsics.checkNotNull(windowFramebuffer2);
                                float f10 = 1.0f / (float)windowFramebuffer2.textureWidth;
                                WindowFramebuffer windowFramebuffer3 = J;
                                Intrinsics.checkNotNull(windowFramebuffer3);
                                ReflectionUtil120 qw2 = new ReflectionUtil120(new Vec2f(f10, 1.0f / (float)windowFramebuffer3.textureHeight), l11, (short)n10);
                                long cfr_ignored_2 = 0xCCFDCF185C21FEDL ^ l14;
                                WindowFramebuffer windowFramebuffer4 = J;
                                Intrinsics.checkNotNull(windowFramebuffer4);
                                GpuTextureView gpuTextureView = windowFramebuffer4.getColorAttachmentView();
                                Intrinsics.checkNotNull(gpuTextureView);
                                long cfr_ignored_3 = 0x4628650ED3BFA7CEL ^ l14;
                                PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l10, dynamicUniformStorage.write((DynamicUniformStorage.Uploadable)qw2), null, null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", gpuTextureView)), 24, null);
                                bl3 = false;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        C = bl3;
                    }
                    windowFramebuffer = m;
                }
                try {
                    try {
                        try {
                            if (windowFramebuffer == null) break block17;
                            bl2 = d;
                            if (callSite != null) break block18;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!bl2) break block17;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    long cfr_ignored_4 = 0x56A2AD461676A0C5L ^ l14;
                    PolygonRenderPass ib3 = new PolygonRenderPass(null, 0, false, 7, l13, null).B(l12);
                    RenderPipeline renderPipeline = ShaderManager.S.w();
                    Framebuffer framebuffer = Mc.H((short)n13, (short)n12, n11).getFramebuffer();
                    long cfr_ignored_5 = 0x36375BA0D81E43ADL ^ l14;
                    Intrinsics.checkNotNullExpressionValue(framebuffer, "getMainRenderTarget(...)");
                    DynamicUniformStorage dynamicUniformStorage = ReflectionUtil101.P.O();
                    WindowFramebuffer windowFramebuffer5 = m;
                    Intrinsics.checkNotNull(windowFramebuffer5);
                    float f11 = 1.0f / (float)windowFramebuffer5.textureWidth;
                    WindowFramebuffer windowFramebuffer6 = m;
                    Intrinsics.checkNotNull(windowFramebuffer6);
                    ReflectionUtil120 qw3 = new ReflectionUtil120(new Vec2f(f11, 1.0f / (float)windowFramebuffer6.textureHeight), l11, (short)n10);
                    long cfr_ignored_6 = 0x1DC6FDADEEADB09DL ^ l14;
                    WindowFramebuffer windowFramebuffer7 = m;
                    Intrinsics.checkNotNull(windowFramebuffer7);
                    GpuTextureView gpuTextureView = windowFramebuffer7.getColorAttachmentView();
                    Intrinsics.checkNotNull(gpuTextureView);
                    long cfr_ignored_7 = 0x4950DDDC1975F776L ^ l14;
                    PolygonRenderPass.j(ib3, renderPipeline, framebuffer, l10, dynamicUniformStorage.write((DynamicUniformStorage.Uploadable)qw3), null, null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", gpuTextureView)), 24, null);
                    bl2 = false;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            d = bl2;
        }
    }

    private final void A(long l10, PolygonRenderPass ib2, Vec3d vec3d, Vec3d vec3d2, Color color, Color color2, boolean bl2) {
        int n10;
        int n11;
        int n12;
        long l11;
        long l12;
        block6: {
            boolean bl3;
            block5: {
                long l13 = l10 = a ^ l10;
                l12 = l13 ^ 0x5EADEC466FFL;
                l11 = l13 ^ 0x7653AAD449E4L;
                long l14 = l13 ^ 0x782982FDDDCCL;
                n12 = (int)(l14 >>> 48);
                n11 = (int)(l14 << 16 >>> 48);
                n10 = (int)(l14 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-5885881992687076166L, (long)l10);
                try {
                    try {
                        bl3 = bl2;
                        if (callSite != null) break block5;
                        if (bl3) break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl3 = ProjectionUtil.A.p().intersectPoint(vec3d2.x, vec3d2.y, vec3d2.z);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (!bl3) {
                return;
            }
        }
        Camera camera = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d3 = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)RenderTargets.a("j", (int)28138, (long)(0x1AD037D5628F3558L ^ l10))));
        Vec3d vec3d4 = vec3d3;
        float f10 = (float)(vec3d.x - vec3d4.getX());
        float f11 = (float)(vec3d.y - vec3d4.getY());
        float f12 = (float)(vec3d.z - vec3d4.getZ());
        float f13 = (float)(vec3d2.x - vec3d4.getX());
        float f14 = (float)(vec3d2.y - vec3d4.getY());
        float f15 = (float)(vec3d2.z - vec3d4.getZ());
        ib2.s(f10, l12, f11, f12).N(color, l11);
        ib2.s(f13, l12, f14, f15).N(color2, l11);
    }

    /*
     * WARNING - void declaration
     */
    static void n(RenderTargets _o2, PolygonRenderPass ib2, Vec3d vec3d, Vec3d vec3d2, Color color, long l10, Color color2, boolean bl2, int n10, Object object) {
        boolean bl3;
        long l11;
        block7: {
            boolean bl4;
            block6: {
                CallSite callSite;
                block4: {
                    void var9_9;
                    block5: {
                        l11 = (l10 = a ^ l10) ^ 0x605DB8CE15DCL;
                        callSite = ReflectionInterop.a("A", (long)6724177023709368250L, (long)l10);
                        try {
                            bl4 = var9_9 & RenderTargets.b("m", (int)31327, (long)(0x165A32E55F612492L ^ l10));
                            if (callSite != null) break block4;
                            if (!bl4) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        color2 = color;
                    }
                    bl4 = var9_9 & RenderTargets.b("m", (int)28160, (long)(0x202D635732CB30CCL ^ l10));
                }
                try {
                    if (callSite != null) break block6;
                    if (!bl4) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        _o2.A(l11, ib2, vec3d, vec3d2, color, color2, bl3);
    }

    private final void t(Box box, PolygonRenderPass ib2, Color color, Color color2, long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x1D4988A1DB6BL;
        long l13 = l11 ^ 0x6EF0FCB1F470L;
        long l14 = l11 ^ 0x608AD4986058L;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)RenderTargets.a("j", (int)28138, (long)(0x1AD02F7634EA88CCL ^ l10))));
        Vec3d vec3d2 = vec3d;
        float f10 = (float)(box.minX - vec3d2.getX());
        float f11 = (float)(box.minY - vec3d2.getY());
        float f12 = (float)(box.minZ - vec3d2.getZ());
        float f13 = (float)(box.maxX - vec3d2.getX());
        float f14 = (float)(box.maxY - vec3d2.getY());
        float f15 = (float)(box.maxZ - vec3d2.getZ());
        ib2.s(f10, l12, f11, f12).N(color, l13);
        ib2.s(f10, l12, f11, f15).N(color, l13);
        ib2.s(f10, l12, f11, f15).N(color, l13);
        ib2.s(f13, l12, f11, f15).N(color, l13);
        ib2.s(f13, l12, f11, f15).N(color, l13);
        ib2.s(f13, l12, f11, f12).N(color, l13);
        ib2.s(f13, l12, f11, f12).N(color, l13);
        ib2.s(f10, l12, f11, f12).N(color, l13);
        ib2.s(f10, l12, f14, f12).N(color2, l13);
        ib2.s(f10, l12, f14, f15).N(color2, l13);
        ib2.s(f10, l12, f14, f15).N(color2, l13);
        ib2.s(f13, l12, f14, f15).N(color2, l13);
        ib2.s(f13, l12, f14, f15).N(color2, l13);
        ib2.s(f13, l12, f14, f12).N(color2, l13);
        ib2.s(f13, l12, f14, f12).N(color2, l13);
        ib2.s(f10, l12, f14, f12).N(color2, l13);
        ib2.s(f10, l12, f11, f12).N(color, l13);
        ib2.s(f10, l12, f14, f12).N(color2, l13);
        ib2.s(f13, l12, f11, f12).N(color, l13);
        ib2.s(f13, l12, f14, f12).N(color2, l13);
        ib2.s(f13, l12, f11, f15).N(color, l13);
        ib2.s(f13, l12, f14, f15).N(color2, l13);
        ib2.s(f10, l12, f11, f15).N(color, l13);
        ib2.s(f10, l12, f14, f15).N(color2, l13);
    }

    /*
     * Exception decompiling
     */
    private final void A(Box var1Fixall, PolygonRenderPass var2_2, Color var3_3, Direction var4_4, long var5_5) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is WatermarkWidget[SWITCH]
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

    /*
     * Exception decompiling
     */
    private final void y(Box var1Fixall, long var2_2, PolygonRenderPass var4_3, Color var5_4, Direction var6_5) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is WatermarkWidget[SWITCH]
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

    public final void b(@NotNull PolygonRenderPass polygon, @NotNull Box box, @NotNull Color c10, long a10, @NotNull Color c12) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x72DF533923D9L;
        long l12 = l10 ^ 0x16627290CC2L;
        long l13 = l10 ^ 0xF1C0F0098EAL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        try {
            Intrinsics.checkNotNullParameter(polygon, (String)((Object)RenderTargets.a("j", (int)694, (long)(0x3CCAE5AF7D3A1F24L ^ a10))));
            Intrinsics.checkNotNullParameter(box, (String)((Object)RenderTargets.a("j", (int)2875, (long)(0x400C096A31F496A2L ^ a10))));
            Intrinsics.checkNotNullParameter(c10, "c");
            Intrinsics.checkNotNullParameter(c12, (String)((Object)RenderTargets.a("j", (int)24746, (long)(0x6D22E87000427D3DL ^ a10))));
            if (!ProjectionUtil.A.p().isVisible(box)) {
                return;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)RenderTargets.a("j", (int)28138, (long)(0x1AD040E0EF72707EL ^ a10))));
        Vec3d vec3d2 = vec3d;
        float f10 = (float)(box.minX - vec3d2.getX());
        float f11 = (float)(box.minY - vec3d2.getY());
        float f12 = (float)(box.minZ - vec3d2.getZ());
        float f13 = (float)(box.maxX - vec3d2.getX());
        float f14 = (float)(box.maxY - vec3d2.getY());
        float f15 = (float)(box.maxZ - vec3d2.getZ());
        polygon.s(f10, l11, f11, f12).N(c10, l12);
        polygon.s(f10, l11, f14, f12).N(c12, l12);
        polygon.s(f13, l11, f14, f12).N(c12, l12);
        polygon.s(f13, l11, f11, f12).N(c10, l12);
        polygon.s(f13, l11, f11, f12).N(c10, l12);
        polygon.s(f13, l11, f14, f12).N(c12, l12);
        polygon.s(f13, l11, f14, f15).N(c12, l12);
        polygon.s(f13, l11, f11, f15).N(c10, l12);
        polygon.s(f10, l11, f11, f15).N(c10, l12);
        polygon.s(f13, l11, f11, f15).N(c10, l12);
        polygon.s(f13, l11, f14, f15).N(c12, l12);
        polygon.s(f10, l11, f14, f15).N(c12, l12);
        polygon.s(f10, l11, f11, f12).N(c10, l12);
        polygon.s(f10, l11, f11, f15).N(c10, l12);
        polygon.s(f10, l11, f14, f15).N(c12, l12);
        polygon.s(f10, l11, f14, f12).N(c12, l12);
        polygon.s(f10, l11, f14, f12).N(c12, l12);
        polygon.s(f10, l11, f14, f15).N(c12, l12);
        polygon.s(f13, l11, f14, f15).N(c12, l12);
        polygon.s(f13, l11, f14, f12).N(c12, l12);
        polygon.s(f10, l11, f11, f12).N(c10, l12);
        polygon.s(f10, l11, f11, f15).N(c10, l12);
        polygon.s(f13, l11, f11, f15).N(c10, l12);
        polygon.s(f13, l11, f11, f12).N(c10, l12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void v(char var1Fixall, int var2_2, char var3_3) {
        block15: {
            block14: {
                block12: {
                    block13: {
                        var4_4 = ((long)var1Fixall << 48 | (long)var2_2 << 32 >>> 16 | (long)var3_3 << 48 >>> 48) ^ RenderTargets.a;
                        EnumHolder135 = var4_4 ^ 71053537906819L;
                        var6_5 = (int)(EnumHolder135 >>> 48);
                        var7_6 = (int)(EnumHolder135 << 16 >>> 48);
                        var8_7 = (int)(EnumHolder135 << 32 >>> 32);
                        var9_8 = ReflectionInterop.a("A", (long)7142178176252932597L, (long)var4_4);
                        try {
                            try {
                                Proxy = RenderTargets.J;
                                if (var9_8 != null) break block12;
                                if (Proxy != null) break block13;
                            }
                            catch (NoWhenBranchMatchedException ShaderManager) {
                                throw new NoWhenBranchMatchedException();
                            }
                            RenderTargets.J = new WindowFramebuffer(Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureWidth, Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureHeight);
                        }
                        catch (NoWhenBranchMatchedException Internal36) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    Proxy = Mc.H((short)var6_5, (short)var7_6, var8_7).getFramebuffer();
                }
                try {
                    try {
                        ReflectionUtil156 = Proxy.textureWidth;
                        EnumHolder136 = RenderTargets.J;
                        Intrinsics.checkNotNull(EnumHolder136);
                        EnumHolder137 = EnumHolder136.textureWidth;
                        if (var1Fixall < '\u0000' || var9_8 != null) break block14;
                        if (ReflectionUtil156 == EnumHolder137) {
                        }
                        ** GOTO lbl54
                    }
                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ReflectionUtil156 = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureHeight;
                    RenderUtil08 = RenderTargets.J;
                    Intrinsics.checkNotNull(RenderUtil08);
                    EnumHolder137 = RenderUtil08.textureHeight;
                }
                catch (NoWhenBranchMatchedException ItemUtil10) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (ReflectionUtil156 == EnumHolder137) break block15;
lbl54:
                // WatermarkWidget sources

                v10 = RenderTargets.J;
                Intrinsics.checkNotNull(v10);
                v10.resize(Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureWidth, Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureHeight);
            }
            catch (NoWhenBranchMatchedException v11) {
                throw new NoWhenBranchMatchedException();
            }
        }
        v12 = RenderSystem.getDevice().createCommandEncoder();
        v13 = RenderTargets.J;
        Intrinsics.checkNotNull(v13);
        v14 = v13.getColorAttachment();
        Intrinsics.checkNotNull(v14);
        v15 = RenderTargets.J;
        Intrinsics.checkNotNull(v15);
        v16 = v15.getDepthAttachment();
        Intrinsics.checkNotNull(v16);
        v12.clearColorAndDepthTextures(v14, 0, v16, 1.0);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void F(long var1Fixall) {
        block15: {
            block14: {
                block12: {
                    block13: {
                        EnumHolder135 = (var1Fixall = RenderTargets.a ^ var1Fixall) ^ 8952518592857L;
                        var3_2 = (int)(EnumHolder135 >>> 48);
                        var4_3 = (int)(EnumHolder135 << 16 >>> 48);
                        var5_4 = (int)(EnumHolder135 << 32 >>> 32);
                        var6_5 = ReflectionInterop.a("A", (long)-4988768415536011217L, (long)var1Fixall);
                        try {
                            try {
                                Proxy = RenderTargets.m;
                                if (var6_5 != null) break block12;
                                if (Proxy != null) break block13;
                            }
                            catch (NoWhenBranchMatchedException ShaderManager) {
                                throw new NoWhenBranchMatchedException();
                            }
                            RenderTargets.m = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                        }
                        catch (NoWhenBranchMatchedException Internal36) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    Proxy = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                }
                try {
                    try {
                        ReflectionUtil156 = Proxy.textureWidth;
                        EnumHolder136 = RenderTargets.m;
                        Intrinsics.checkNotNull(EnumHolder136);
                        EnumHolder137 = EnumHolder136.textureWidth;
                        if (var1Fixall <= 0L || var6_5 != null) break block14;
                        if (ReflectionUtil156 == EnumHolder137) {
                        }
                        ** GOTO lbl53
                    }
                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ReflectionUtil156 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                    RenderUtil08 = RenderTargets.m;
                    Intrinsics.checkNotNull(RenderUtil08);
                    EnumHolder137 = RenderUtil08.textureHeight;
                }
                catch (NoWhenBranchMatchedException ItemUtil10) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (ReflectionUtil156 == EnumHolder137) break block15;
lbl53:
                // WatermarkWidget sources

                v10 = RenderTargets.m;
                Intrinsics.checkNotNull(v10);
                v10.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
            }
            catch (NoWhenBranchMatchedException v11) {
                throw new NoWhenBranchMatchedException();
            }
        }
        v12 = RenderSystem.getDevice().createCommandEncoder();
        v13 = RenderTargets.m;
        Intrinsics.checkNotNull(v13);
        v14 = v13.getColorAttachment();
        Intrinsics.checkNotNull(v14);
        v15 = RenderTargets.m;
        Intrinsics.checkNotNull(v15);
        v16 = v15.getDepthAttachment();
        Intrinsics.checkNotNull(v16);
        v12.clearColorAndDepthTextures(v14, 0, v16, 1.0);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        RenderTargets.a = KeyCombiner.a(-6358606474712525254L, 8678260442136536097L, MethodHandles.lookup().lookupClass()).a(232914652916959L);
                        RenderTargets.e = new HashMap<K, V>(13);
                        var11 = RenderTargets.a ^ 90500724571411L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[13];
                        var18_4 = 0;
                        var17_5 = "\u009a P\u00af\u0099]\u00ebl\u00d9d\u0094\u00d5w\u00d9_\u001e\u00f2vg\u00e0zZ\u00c4\t\u00e3\u00d9\u00d2\u00a4A\u0003\u0006I\u0018+\u00ee\u00d0\u0088\u00c0\u0006\u00c1 \u0084\u00e5S\u00ad\u00a1\u00b6\u00b3k\u00f8\u00b5-\u00f5\u00cb@+\u00f70\u00f8\u007f\u000b\u00a5\u00e8\u00bf8\u00d2\u00c5\u00a7\u00bc\u0003q\u00c7\u0011\u00d6\u0086y\u0086~s\u0091>\u00f1\u00ff|\u0096\u00bf\u0005A\u00aa\u00b9`\u0017\u00a3w\u0011k\u0091\u001f\u00ca\u001d~\u008c\u0091\u00951\u0096 \u00d5CO\u0004\u0080\u00fa\u00edx\u00da0\u00b9\u00d9xd\u00d1\u0084\u00e4hF\\\u00c3\u00b1\u00dcE\u00d7Y^\u00c7J\u00fe\u00ca\u001f\u0018(\u00bb\u00c4\u00f8S^%\u007f\u00f0G\u00bb&\u001f\u0007\u00fa\u009b-Lt\u00ac^\u00c2\u0084k0\u00fcn\u009d\u000b\u0089Dzo\u00bb\u00fe\u00f3\u009d\u00be\u00c0y\u00fa\u0084\u00ff?\u00e9 \u00bfb\u00b3\u00d4\OBFSTR\u00ff\u00c4\u00fc\u000f\u00b5\u00ec\u00f4g\u00f38\u00a8\u0000e\u00b0U,\u00eb\u009b\u00ef\u00ab\u0081\u0010Jnf\u007f\u0097\u00a4\u0099\u00b4\u0014-\u0016\u00fc\u0004\u00cbU\u00fb\u0010I+\u007f\u00f4\u0095\u00c3D#\u00c2c\u00d0\u008c\u00c2$\u00d6\u00b5\u0010\u000b\u0010\u0094JT\u00f0\u0086\u009a\u00cf\u00c3#\t\u00d4\u0087\u00a1\u00ad\u0010\u0095M\u0081Cp\u001e\u008cC\u00c2\u0017\u00ccg]&\u007fG\u0018K\u009f=\u009c\u00b3\u0085\u00e6\u00d17\u00ff\u007f\u00b3@?e\u009d\u0083t\u00f9\u0093\u00cdw\u009c\u00a1";
                        var19_6 = "\u009a P\u00af\u0099]\u00ebl\u00d9d\u0094\u00d5w\u00d9_\u001e\u00f2vg\u00e0zZ\u00c4\t\u00e3\u00d9\u00d2\u00a4A\u0003\u0006I\u0018+\u00ee\u00d0\u0088\u00c0\u0006\u00c1 \u0084\u00e5S\u00ad\u00a1\u00b6\u00b3k\u00f8\u00b5-\u00f5\u00cb@+\u00f70\u00f8\u007f\u000b\u00a5\u00e8\u00bf8\u00d2\u00c5\u00a7\u00bc\u0003q\u00c7\u0011\u00d6\u0086y\u0086~s\u0091>\u00f1\u00ff|\u0096\u00bf\u0005A\u00aa\u00b9`\u0017\u00a3w\u0011k\u0091\u001f\u00ca\u001d~\u008c\u0091\u00951\u0096 \u00d5CO\u0004\u0080\u00fa\u00edx\u00da0\u00b9\u00d9xd\u00d1\u0084\u00e4hF\\\u00c3\u00b1\u00dcE\u00d7Y^\u00c7J\u00fe\u00ca\u001f\u0018(\u00bb\u00c4\u00f8S^%\u007f\u00f0G\u00bb&\u001f\u0007\u00fa\u009b-Lt\u00ac^\u00c2\u0084k0\u00fcn\u009d\u000b\u0089Dzo\u00bb\u00fe\u00f3\u009d\u00be\u00c0y\u00fa\u0084\u00ff?\u00e9 \u00bfb\u00b3\u00d4\OBFSTR\u00ff\u00c4\u00fc\u000f\u00b5\u00ec\u00f4g\u00f38\u00a8\u0000e\u00b0U,\u00eb\u009b\u00ef\u00ab\u0081\u0010Jnf\u007f\u0097\u00a4\u0099\u00b4\u0014-\u0016\u00fc\u0004\u00cbU\u00fb\u0010I+\u007f\u00f4\u0095\u00c3D#\u00c2c\u00d0\u008c\u00c2$\u00d6\u00b5\u0010\u000b\u0010\u0094JT\u00f0\u0086\u009a\u00cf\u00c3#\t\u00d4\u0087\u00a1\u00ad\u0010\u0095M\u0081Cp\u001e\u008cC\u00c2\u0017\u00ccg]&\u007fG\u0018K\u009f=\u009c\u00b3\u0085\u00e6\u00d17\u00ff\u007f\u00b3@?e\u009d\u0083t\u00f9\u0093\u00cdw\u009c\u00a1".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = RenderTargets.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00f5\u00c1W\u0007XGNq\u00ea\u001a\u00d6o&\u00f7I\u0098\n\u00e8\u00c1|;a\u00e0\u00eb\n9\u0087QA\u0017\u0006\u00d3\u00108\u00a8-L\u00dff\u0099\u00bb\u0089\u00ae\u00cb\u001e-\u00e4\u00c5\u00fd";
                            var19_6 = "\u00f5\u00c1W\u0007XGNq\u00ea\u001a\u00d6o&\u00f7I\u0098\n\u00e8\u00c1|;a\u00e0\u00eb\n9\u0087QA\u0017\u0006\u00d3\u00108\u00a8-L\u00dff\u0099\u00bb\u0089\u00ae\u00cb\u001e-\u00e4\u00c5\u00fd".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = RenderTargets.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                RenderTargets.b = var20_3;
                RenderTargets.c = new String[13];
                RenderTargets.h = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[19];
                var3_13 = 0;
                var4_14 = "\u00ef[\u0083\u0003C\u00ec\u00a0\u00eb pd\u00f3\u0083\u0083h\u00856,\n\u0084\u0019\u00d0\u0000\u00b5\u00de\u00f3\u0096&\u007fR\u0088i@\u00c0\u00cd\\\r\u00d8Z\u00e5R\u00ce\u00f2\u00ea\u00906\u0091\u00f6u\u00b5\u0081\u00ba\u00c9p\u00de3/\u000f}\u00c4\u0094\u00d6\u00ce\u0000NN\u00cd\u008f ,\u0004z\u00a1\u00fd\u0090G,!v!\u000b\u00e9\u00db\u00cbcP\"\u00e2G\u00d7\u00fa\u00d9\u008cs\u00aa\u00e7r\\\u00e3\u00a9H\u00d3TN^\u00af=\u001d0\r\u00b7\u00d2\u00ee`\u00a9\u00c0\u00b2\u000b\u00ee\u00b9\u0002|\u00ed\u00b57So\u00b5\u001d<.\u0091\u001b\u0019\"WatermarkWidget";
                var5_15 = "\u00ef[\u0083\u0003C\u00ec\u00a0\u00eb pd\u00f3\u0083\u0083h\u00856,\n\u0084\u0019\u00d0\u0000\u00b5\u00de\u00f3\u0096&\u007fR\u0088i@\u00c0\u00cd\\\r\u00d8Z\u00e5R\u00ce\u00f2\u00ea\u00906\u0091\u00f6u\u00b5\u0081\u00ba\u00c9p\u00de3/\u000f}\u00c4\u0094\u00d6\u00ce\u0000NN\u00cd\u008f ,\u0004z\u00a1\u00fd\u0090G,!v!\u000b\u00e9\u00db\u00cbcP\"\u00e2G\u00d7\u00fa\u00d9\u008cs\u00aa\u00e7r\\\u00e3\u00a9H\u00d3TN^\u00af=\u001d0\r\u00b7\u00d2\u00ee`\u00a9\u00c0\u00b2\u000b\u00ee\u00b9\u0002|\u00ed\u00b57So\u00b5\u001d<.\u0091\u001b\u0019\"WatermarkWidget".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "~\u00a2:\u00b7\u00ee\u00f5A\u0011\u001b*\u00ae\u0084T=\u00c1m";
                    var5_15 = "~\u00a2:\u00b7\u00ee\u00f5A\u0011\u001b*\u00ae\u0084T=\u00c1m".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        RenderTargets.f = var6_12;
        RenderTargets.g = new Integer[19];
        RenderTargets.w = new RenderTargets();
        RenderTargets.j = new ArrayList<E>();
        RenderTargets.B = new ArrayList<E>();
        RenderTargets.p = new ArrayList<E>();
        RenderTargets.y = new ArrayList<E>();
        RenderTargets.l = new ArrayList<E>();
        RenderTargets.G = new ArrayList<E>();
        RenderTargets.N = new ArrayList<E>();
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x77AD;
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
                throw new RuntimeException("su/catlean/RenderTargets", exception);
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
            RenderTargets.c[n11] = RenderTargets.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderTargets.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderTargets" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2D5;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/RenderTargets", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderTargets.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RenderTargets.b(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderTargets" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderTargets.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderTargets.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

