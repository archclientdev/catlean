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

import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil;
import su.catlean.BodyParts;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.Dismemberment;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class MatrixUtil02 {
    @NotNull
    private Identifier W;
    @NotNull
    private PlayerEntityModel t;
    @NotNull
    private BodyParts O;
    private double l;
    private double X;
    private double k;
    private double v;
    private double Q;
    private double y;
    private double s;
    private double Y;
    private double z;
    private double I;
    private double a;
    private double f;
    private double j;
    private double q;
    private double A;
    private int G;
    private double o;
    private double D;
    private double g;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map m;

    public MatrixUtil02(@NotNull Identifier texture, @NotNull PlayerEntityModel model, @NotNull BodyParts part, double x10, double y10, double z10, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(texture, (String)((Object)MatrixUtil02.a("o", (int)25563, (long)(0x6B535456E52E48BBL ^ a10))));
        Intrinsics.checkNotNullParameter(model, (String)((Object)MatrixUtil02.a("o", (int)6333, (long)(0x71385C74DB65B3DFL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)part, (String)((Object)MatrixUtil02.a("o", (int)32355, (long)(0x45C946A7A6EC5509L ^ a10))));
        this.W = texture;
        this.t = model;
        this.O = part;
        this.l = x10;
        this.X = y10;
        this.k = z10;
        this.v = this.I();
        this.Q = this.I();
        this.y = this.I();
        this.s = this.r() * 5.0;
        this.Y = this.r() * 5.0;
        this.z = this.r() * 5.0;
        this.I = this.s;
        this.a = this.Y;
        this.f = this.z;
        this.j = this.r();
        this.q = this.r();
        this.A = this.r();
        this.o = this.l;
        this.D = this.X;
        this.g = this.k;
    }

    @NotNull
    public final Identifier b() {
        return this.W;
    }

    public final void u(long a10, @NotNull Identifier identifier) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(identifier, (String)((Object)MatrixUtil02.a("o", (int)22349, (long)(0x276F58E0476CEC2BL ^ a10))));
        this.W = identifier;
    }

    @NotNull
    public final PlayerEntityModel q() {
        return this.t;
    }

    public final void g(@NotNull PlayerEntityModel playerEntityModel, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(playerEntityModel, (String)((Object)MatrixUtil02.a("o", (int)22349, (long)(0x276F58E09E7BF767L ^ a10))));
        this.t = playerEntityModel;
    }

    @NotNull
    public final BodyParts T() {
        return this.O;
    }

    public final void X(@NotNull BodyParts ht2, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter((Object)ht2, (String)((Object)MatrixUtil02.a("o", (int)26878, (long)(0x71CF077BF5B61481L ^ a10))));
        this.O = ht2;
    }

    public final double G() {
        return this.l;
    }

    public final void C(double d10) {
        this.l = d10;
    }

    public final double w() {
        return this.X;
    }

    public final void a(double d10) {
        this.X = d10;
    }

    public final double x() {
        return this.k;
    }

    public final void Z(double d10) {
        this.k = d10;
    }

    public final double I() {
        return Math.random() * 0.3 - 0.15;
    }

    public final double r() {
        return Math.random() * 5.0 - WatermarkWidget.5;
    }

    public final double z() {
        return this.v;
    }

    public final void B(double d10) {
        this.v = d10;
    }

    public final double P() {
        return this.Q;
    }

    public final void X(double d10) {
        this.Q = d10;
    }

    public final double K() {
        return this.y;
    }

    public final void e(double d10) {
        this.y = d10;
    }

    public final double D() {
        return this.s;
    }

    public final void E(double d10) {
        this.s = d10;
    }

    public final double e() {
        return this.Y;
    }

    public final void p(double d10) {
        this.Y = d10;
    }

    public final double t() {
        return this.z;
    }

    public final void K(double d10) {
        this.z = d10;
    }

    public final double y() {
        return this.I;
    }

    public final void q(double d10) {
        this.I = d10;
    }

    public final double h() {
        return this.a;
    }

    public final void v(double d10) {
        this.a = d10;
    }

    public final double m() {
        return this.f;
    }

    public final void R(double d10) {
        this.f = d10;
    }

    public final double Z() {
        return this.j;
    }

    public final void M(double d10) {
        this.j = d10;
    }

    public final double k() {
        return this.q;
    }

    public final void c(double d10) {
        this.q = d10;
    }

    public final double Q() {
        return this.A;
    }

    public final void N(double d10) {
        this.A = d10;
    }

    public final int R() {
        return this.G;
    }

    public final void K(int n10) {
        this.G = n10;
    }

    public final double Y() {
        return this.o;
    }

    public final void o(double d10) {
        this.o = d10;
    }

    public final double A() {
        return this.D;
    }

    public final void y(double d10) {
        this.D = d10;
    }

    public final double M() {
        return this.g;
    }

    public final void Q(double d10) {
        this.g = d10;
    }

    /*
     * Exception decompiling
     */
    public final boolean s(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [19[DOLOOP]], but top level block is 20[SIMPLE_IF_TAKEN]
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

    public final void F(long a10, @NotNull MatrixStack stack) {
        block10: {
            boolean bl2;
            block12: {
                block11: {
                    double d10;
                    double d11;
                    double d12;
                    PolygonRenderPass ib2;
                    PlayerEntityModel playerEntityModel;
                    MatrixStack matrixStack;
                    Dismemberment lq2;
                    double d13;
                    Camera camera;
                    CallSite callSite;
                    long l10;
                    long l11;
                    int n10;
                    int n11;
                    int n12;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    block8: {
                        block9: {
                            long l16 = a10 = b ^ a10;
                            l15 = l16 ^ 0x1BE6FDB4DF1CL;
                            l14 = l16 ^ 0x5251D9638A14L;
                            l13 = l16 ^ 0x19695E9B6386L;
                            l12 = l16 ^ 0x4F53541E10E6L;
                            long l17 = l16 ^ 0x56BBB3D3B036L;
                            n12 = (int)(l17 >>> 48);
                            n11 = (int)(l17 << 16 >>> 48);
                            n10 = (int)(l17 << 32 >>> 32);
                            l11 = l16 ^ 0x891C557517AL;
                            l10 = l16 ^ 0x3316385BC3C0L;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-4378238398757984642L, (long)a10);
                            Intrinsics.checkNotNullParameter(stack, (String)((Object)MatrixUtil02.a("o", (int)2954, (long)(0x4F7E1E9BE3E3FBE8L ^ a10))));
                            callSite = callSite2;
                            Camera camera2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getCamera();
                            Intrinsics.checkNotNullExpressionValue(camera2, (String)((Object)MatrixUtil02.a("o", (int)20956, (long)(0xB4D4CDDFE90A1BFL ^ a10))));
                            camera = camera2;
                            try {
                                double d14 = this.Q - 0.0;
                                d13 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
                                if (callSite == false) break block8;
                                if (d13 != false) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            d13 = 1.0;
                            break block8;
                        }
                        d13 = 0.0;
                    }
                    double d15 = d13;
                    GpuTextureView gpuTextureView = Mc.H((short)n12, (short)n11, n10).getTextureManager().getTexture(this.W).getGlTextureView();
                    Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)MatrixUtil02.a("o", (int)16424, (long)(0x1957A48510A13042L ^ a10))));
                    GpuTextureView gpuTextureView2 = gpuTextureView;
                    VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
                    Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)MatrixUtil02.a("o", (int)16532, (long)(0x31A0722FF7FE30F1L ^ a10))));
                    PolygonRenderPass ib3 = new PolygonRenderPass(vertexFormat, (int)MatrixUtil02.b("k", (int)18179, (long)(0x5DBE20F1323E0260L ^ a10)), false, 4, l12, null);
                    try {
                        lq2 = Dismemberment.N;
                        matrixStack = stack;
                        playerEntityModel = this.t;
                        ib2 = ib3;
                        d12 = RenderUtil.E.w(this.o, l15, this.l) - (double)((float)camera.getCameraPos().x);
                        d11 = RenderUtil.E.w(this.D, l15, this.X);
                        d10 = d15 != false ? this.O.I() : this.O.Q();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            double d16 = d11 + d10 - (double)((float)camera.getCameraPos().y);
                            double d17 = RenderUtil.E.w(this.g, l15, this.k) - (double)((float)camera.getCameraPos().z);
                            double d18 = RenderUtil.E.w(this.I, l15, this.s) + 180.0;
                            double d19 = RenderUtil.E.w(this.a, l15, this.Y);
                            Color color = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(color, (String)((Object)MatrixUtil02.a("o", (int)20669, (long)(0x4443F2F428F020D0L ^ a10))));
                            lq2.u(matrixStack, playerEntityModel, ib2, d12, d16, d17, d18, d19, l14, RenderUtil.E.w(this.f, l15, this.z), this.O, RenderUtil.E.e(l11, color, (float)RangesKt.coerceIn(Dismemberment.N.t(l13) * MatrixUtil02.b("k", (int)25405, (long)(0x77150EC7F2FEA65CL ^ a10)) - this.G, 0, 3) / 3.0f));
                            PolygonRenderPass.j(ib3, ShaderManager.S.s(), null, l10, null, new MatrixStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor(MatrixUtil02.a("o", (int)4251, (long)(0x78F1E455414FE0F3L ^ a10)), gpuTextureView2)), (int)MatrixUtil02.b("k", (int)22483, (long)(0x7005B734B31192B3L ^ a10)), null);
                            if (ReflectionInterop.a("A", (long)-4379471375763782062L, (long)a10) != null) break block10;
                            if (callSite == false) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-4355863697433815671L, (long)a10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MatrixUtil02.b = KeyCombiner.a(165098434877933448L, 7152636577219273932L, MethodHandles.lookup().lookupClass()).a(224653431305426L);
                        MatrixUtil02.e = new HashMap<K, V>(13);
                        var11 = MatrixUtil02.b ^ 118632086829807L;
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
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = "\u0013~\u00ac\u00fc\u00f7\u00fd,\u0011WC\u00c1\u00c0\u00a2\u00c1\u0010A(\u00de\u00a1\u009b\u0081:\u0096cX\u00d8\u00ee\u0001\u0012\u00dds\u009c\u00ed/\u00e4Sw\u0018\u00e2\u008d\u00f7IDO8\u0001\u0085\u00d1\u00df\u0093\u00b4\u00a9\u00b6\u00c6\u009c\u0003\u000f\u0010v\u0013FO<:4K\u008e\u00ce\u0085]|\u00e8m\u00ce\u0010M\u0016\u0080j\u0095\"0\u0094B\u00ee\u00cb\u0099\u00a6\u00f6\u00cb\u00e68\u0086(\u008ah\u00f0\u0093U\u008anx\u00e5\u0019qB\u0015o\u0083\u001c\u00f6\u00db\u00e3\u00e4b\u0082B\u00b8\u00b2\u00b2\u00bf\u00f8\u00db8nD\u0007\u0014\u001e\u00cc\u00c3'\u00c56\u0005NG\u00edSU\\\u00cc\u00a2\u00cdF\u00e3Q\u00cb(\u0096\u001be3\fp\u009a0g9j\u00ca\u007f\u00f4\u000f\u009a`W\u00c0\u00d3\t\u008e21>Q6\u0004~\u00bd\u001b\u001c\u009f\u00b6\u0012J\\\u00f4\u00d8~\u0018l\u009a\u00f1f\u00f7,\u00fd\nMN\u009d\u0090U\u00eb\u0094{/4\u0011V5x\u0003\u00fc\u0018\u00ae\u00d4\u00a8~:\u00dc\u0082\u0012\u00de\u00a4\u007fx3KH\u0081@.\u0096\u00be\u0018\u0083\u00ae! \u00cb,\u00c7\u00d5\u00b6\u00f3\u00e9\u0090\u001a\u009d\u00da\u00f6Pm\u00b3I\u00cc\u0095\u00f9e\u00c3\u00a3\u0097\u00a1M#I{\u0001\u00d7\u00f2\u00e7\u0010?\u00a1\u0001\u00c4e\u00d1\u0080\u009f_\u00a9\u0013\u0006\u00d6x\\\u0019(6\u00da.vgj\u009d\u00bd\u00f6\u00b1c\u00ba\u0095\u008clK\u00a9R?\u0005\u00aaE\"K\u00f9\u00107\u00c3O\u00b5h\u00be\u00b5\u0083\u009d\u00fd\u0098\u00dd\u001c!\u0010\u00b2\u00af\u00f2\u00deAD\u008a^\u00fcI\u00c3\u00e8\u00e1\u00f8\u008c,(\t\u000e\u00c1\u00cd \u008dj\u00ba\u000b>\u0096>\u0015t\u00a6P\u0004\u00fcWQ*CR\u0089\u00b6\u0094\u009c\u000f]\u00f3m\u00c8\u000eQ\u00ab\u00c2\u00fd\u0090\u0004\u00a0";
                        var19_6 = "\u0013~\u00ac\u00fc\u00f7\u00fd,\u0011WC\u00c1\u00c0\u00a2\u00c1\u0010A(\u00de\u00a1\u009b\u0081:\u0096cX\u00d8\u00ee\u0001\u0012\u00dds\u009c\u00ed/\u00e4Sw\u0018\u00e2\u008d\u00f7IDO8\u0001\u0085\u00d1\u00df\u0093\u00b4\u00a9\u00b6\u00c6\u009c\u0003\u000f\u0010v\u0013FO<:4K\u008e\u00ce\u0085]|\u00e8m\u00ce\u0010M\u0016\u0080j\u0095\"0\u0094B\u00ee\u00cb\u0099\u00a6\u00f6\u00cb\u00e68\u0086(\u008ah\u00f0\u0093U\u008anx\u00e5\u0019qB\u0015o\u0083\u001c\u00f6\u00db\u00e3\u00e4b\u0082B\u00b8\u00b2\u00b2\u00bf\u00f8\u00db8nD\u0007\u0014\u001e\u00cc\u00c3'\u00c56\u0005NG\u00edSU\\\u00cc\u00a2\u00cdF\u00e3Q\u00cb(\u0096\u001be3\fp\u009a0g9j\u00ca\u007f\u00f4\u000f\u009a`W\u00c0\u00d3\t\u008e21>Q6\u0004~\u00bd\u001b\u001c\u009f\u00b6\u0012J\\\u00f4\u00d8~\u0018l\u009a\u00f1f\u00f7,\u00fd\nMN\u009d\u0090U\u00eb\u0094{/4\u0011V5x\u0003\u00fc\u0018\u00ae\u00d4\u00a8~:\u00dc\u0082\u0012\u00de\u00a4\u007fx3KH\u0081@.\u0096\u00be\u0018\u0083\u00ae! \u00cb,\u00c7\u00d5\u00b6\u00f3\u00e9\u0090\u001a\u009d\u00da\u00f6Pm\u00b3I\u00cc\u0095\u00f9e\u00c3\u00a3\u0097\u00a1M#I{\u0001\u00d7\u00f2\u00e7\u0010?\u00a1\u0001\u00c4e\u00d1\u0080\u009f_\u00a9\u0013\u0006\u00d6x\\\u0019(6\u00da.vgj\u009d\u00bd\u00f6\u00b1c\u00ba\u0095\u008clK\u00a9R?\u0005\u00aaE\"K\u00f9\u00107\u00c3O\u00b5h\u00be\u00b5\u0083\u009d\u00fd\u0098\u00dd\u001c!\u0010\u00b2\u00af\u00f2\u00deAD\u008a^\u00fcI\u00c3\u00e8\u00e1\u00f8\u008c,(\t\u000e\u00c1\u00cd \u008dj\u00ba\u000b>\u0096>\u0015t\u00a6P\u0004\u00fcWQ*CR\u0089\u00b6\u0094\u009c\u000f]\u00f3m\u00c8\u000eQ\u00ab\u00c2\u00fd\u0090\u0004\u00a0".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = MatrixUtil02.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "-\u00e3o\u00f7\"\u00a2\u00c1\u00cd+\u00f4Z\u00bc\u00ed0\u00d2\u00d6\u00104\u00feVr\u00f8\u00b0I\u00fc\u0081#\u00cd\u008dY0;\f";
                            var19_6 = "-\u00e3o\u00f7\"\u00a2\u00c1\u00cd+\u00f4Z\u00bc\u00ed0\u00d2\u00d6\u00104\u00feVr\u00f8\u00b0I\u00fc\u0081#\u00cd\u008dY0;\f".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = MatrixUtil02.a(var21_9).intern();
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
                MatrixUtil02.c = var20_3;
                MatrixUtil02.d = new String[15];
                MatrixUtil02.m = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "JM\\|D\u0088\u00b6\u001a\u00c1\u0097\u00a2\u00d8\u001b\u00a2s\u00a6";
                var5_15 = "JM\\|D\u0088\u00b6\u001a\u00c1\u0097\u00a2\u00d8\u001b\u00a2s\u00a6".length();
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
                    var4_14 = "/\u00ef,\u0000El8e\u0001 \u0080\u00c1|\u00a7\u00ed\u00b7";
                    var5_15 = "/\u00ef,\u0000El8e\u0001 \u0080\u00c1|\u00a7\u00ed\u00b7".length();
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
        MatrixUtil02.h = var6_12;
        MatrixUtil02.i = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3280;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/MatrixUtil02", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            MatrixUtil02.d[n11] = MatrixUtil02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MatrixUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MatrixUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x78E;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MatrixUtil02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MatrixUtil02.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MatrixUtil02.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MatrixUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MatrixUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MatrixUtil02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

