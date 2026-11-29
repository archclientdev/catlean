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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import su.catlean.MatrixUtil01;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil69;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ProjectionUtil;
import su.catlean.EnumHolder105;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;

public final class MatrixUtil {
    @NotNull
    private EnumHolder105 T;
    @NotNull
    private Vec3d Y;
    private float E;
    private float x;
    private int e;
    @NotNull
    private Vec3d O;
    @NotNull
    private Color a;
    private float H;
    private float s;
    private boolean N;
    private final int t;
    @NotNull
    private Vec3d n;
    private float b;
    private float f;
    private int i;
    private static String[] D;
    private static final long c;
    private static final String[] d;
    private static final String[] g;
    private static final Map h;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;

    public MatrixUtil(@NotNull EnumHolder105 tex, @NotNull Vec3d pos, float rotationSpeed, float scale, int lifetime, @NotNull Vec3d velocity, @NotNull Color color, long a10, float gravity, float drag, boolean useAgeFactor) {
        long l10 = (a10 = c ^ a10) ^ 0x7D5E44A04C2DL;
        Intrinsics.checkNotNullParameter((Object)tex, (String)((Object)MatrixUtil.a("e", (int)4880, (long)(0x51B61C895E90C78FL ^ a10))));
        Intrinsics.checkNotNullParameter(pos, (String)((Object)MatrixUtil.a("e", (int)6948, (long)(0x6A34898625C44FA5L ^ a10))));
        Intrinsics.checkNotNullParameter(velocity, (String)((Object)MatrixUtil.a("e", (int)21529, (long)(0x27358B26ECDE009EL ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)MatrixUtil.a("e", (int)12004, (long)(0x471CD90A814DFA61L ^ a10))));
        this.T = tex;
        this.Y = pos;
        this.E = rotationSpeed;
        this.x = scale;
        this.e = lifetime;
        this.O = velocity;
        this.a = color;
        this.H = gravity;
        this.s = drag;
        this.N = useAgeFactor;
        this.t = this.e;
        this.n = this.Y;
        this.i = ReflectionUtil69.l(new IntRange(0, 3), false, WatermarkWidget, null, l10);
    }

    public MatrixUtil(EnumHolder105 q72, Vec3d vec3d, float f10, float f11, long l10, int n10, Vec3d vec3d2, Color color, float f12, float f13, boolean bl2, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = c ^ l10) ^ 0x21FAC5016906L;
        if ((n11 & MatrixUtil.b("x", (int)23105, (long)(0x2620336291DE6D93L ^ l10))) != 0) {
            Color color2 = Color.BLACK;
            Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)MatrixUtil.a("e", (int)17256, (long)(0x14863C3AFC417D6L ^ l10))));
            color = color2;
        }
        if ((n11 & MatrixUtil.b("x", (int)6184, (long)(0x416336B22E9F2FF8L ^ l10))) != 0) {
            f12 = 0.03f;
        }
        if ((n11 & MatrixUtil.b("x", (int)25062, (long)(0x4C0958DA7A88D637L ^ l10))) != 0) {
            f13 = 0.99f;
        }
        if ((n11 & MatrixUtil.b("x", (int)12121, (long)(0x2F95F70E281C988AL ^ l10))) != 0) {
            bl2 = true;
        }
        this(q72, vec3d, f10, f11, n10, vec3d2, color, l11, f12, f13, bl2);
    }

    @NotNull
    public final EnumHolder105 l() {
        return this.T;
    }

    public final void b(@NotNull EnumHolder105 q72, long a10) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter((Object)q72, (String)((Object)MatrixUtil.a("e", (int)9984, (long)(0x1404A16B91111D2CL ^ a10))));
        this.T = q72;
    }

    @NotNull
    public final Vec3d H() {
        return this.Y;
    }

    public final void g(long a10, @NotNull Vec3d vec3d) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)MatrixUtil.a("e", (int)31224, (long)(0x78FB4A01A0D4E8DAL ^ a10))));
        this.Y = vec3d;
    }

    public final float T() {
        return this.x;
    }

    public final void b(float f10) {
        this.x = f10;
    }

    @NotNull
    public final Vec3d M() {
        return this.O;
    }

    public final void t(long a10, @NotNull Vec3d vec3d) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)MatrixUtil.a("e", (int)31224, (long)(0x78FB59CEA440CB3EL ^ a10))));
        this.O = vec3d;
    }

    @NotNull
    public final Color D() {
        return this.a;
    }

    public final void W(long a10, @NotNull Color color) {
        a10 = c ^ a10;
        Intrinsics.checkNotNullParameter(color, (String)((Object)MatrixUtil.a("e", (int)31224, (long)(0x78FB0A74DBBCE24FL ^ a10))));
        this.a = color;
    }

    public final boolean a(long l10) {
        boolean bl2;
        block4: {
            block5: {
                l10 = c ^ l10;
                int n10 = this.e;
                CallSite callSite = ReflectionInterop.a("A", (long)8818865969890302458L, (long)l10);
                try {
                    try {
                        this.e = n10 + -1;
                        bl2 = this.e;
                        if (callSite != null) break block4;
                        if (bl2 >= false) break block5;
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
            this.n = this.Y;
            Vec3d vec3d = this.Y.add(this.O);
            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)MatrixUtil.a("e", (int)5457, (long)(0x14D25A954F3D7394L ^ l10))));
            this.Y = vec3d;
            Vec3d vec3d2 = this.O.multiply((double)this.s);
            Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)MatrixUtil.a("e", (int)659, (long)(0x7B01E58B44B8E455L ^ l10))));
            this.O = vec3d2;
            Vec3d vec3d3 = this.O.add(0.0, -((double)this.H), 0.0);
            Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)MatrixUtil.a("e", (int)27563, (long)(0x18D1EDA864B60D61L ^ l10))));
            this.O = vec3d3;
            this.f = this.b;
            this.b += this.E;
            bl2 = false;
        }
        return bl2;
    }

    public final void a(@NotNull MatrixStack matrices, @NotNull Quaternionfc base, @NotNull PolygonRenderPass polygon, long a10) {
        Color color;
        Color color2;
        float f10;
        float f11;
        int n10;
        int n11;
        int n12;
        long l10;
        long l11;
        int n13;
        int n14;
        int n15;
        block27: {
            float f12;
            long l12;
            long l13;
            block28: {
                block29: {
                    CallSite callSite;
                    block25: {
                        block26: {
                            Color color3;
                            Camera camera;
                            long l14;
                            block24: {
                                MatrixUtil ft2;
                                block22: {
                                    block23: {
                                        float f13;
                                        long l15 = a10 = c ^ a10;
                                        long l16 = l15 ^ 0x10F87FBEBA99L;
                                        n15 = (int)(l16 >>> 32);
                                        n14 = (int)(l16 << 32 >>> 48);
                                        n13 = (int)(l16 << 48 >>> 48);
                                        l11 = l15 ^ 0x2E62ACF28DE1L;
                                        l13 = l15 ^ 0x72342319A1C6L;
                                        long l17 = l15 ^ 0x201884DB19C9L;
                                        int n16 = (int)(l17 >>> 48);
                                        int n17 = (int)(l17 << 16 >>> 48);
                                        int n18 = (int)(l17 << 32 >>> 32);
                                        l10 = l15 ^ 0x7E32F25FF885L;
                                        long l18 = l15 ^ 0x4281AC388542L;
                                        l14 = l15 ^ 0x34DC3AD10E96L;
                                        long l19 = l15 ^ 0x13AD0B424844L;
                                        n12 = (int)(l19 >>> 32);
                                        n11 = (int)(l19 << 32 >>> 48);
                                        n10 = (int)(l19 << 48 >>> 48);
                                        l12 = l15 ^ 0x31868E3C57DBL;
                                        CallSite callSite2 = ReflectionInterop.a("A", (long)7776194100222265458L, (long)a10);
                                        Intrinsics.checkNotNullParameter(matrices, (String)((Object)MatrixUtil.a("e", (int)20872, (long)(0x75A64B5A09D8A6CFL ^ a10))));
                                        Intrinsics.checkNotNullParameter(base, (String)((Object)MatrixUtil.a("e", (int)11559, (long)(0x1B4D2EFE45B2DA61L ^ a10))));
                                        Intrinsics.checkNotNullParameter(polygon, (String)((Object)MatrixUtil.a("e", (int)21992, (long)(0x10E2F4036C3AA2ACL ^ a10))));
                                        matrices.push();
                                        callSite = callSite2;
                                        float f14 = RenderUtil.E.j(l12, (float)this.e + 1.0f, this.e);
                                        try {
                                            f13 = this.N ? f14 / (float)this.t : 1.0f;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        f11 = f13;
                                        f10 = this.x * f11;
                                        Camera camera2 = Mc.H((short)((short)n16), (short)((short)n17), (int)n18).gameRenderer.getCamera();
                                        Intrinsics.checkNotNullExpressionValue(camera2, (String)((Object)MatrixUtil.a("e", (int)29214, (long)(0x3030221C674C0557L ^ a10))));
                                        camera = camera2;
                                        try {
                                            try {
                                                ft2 = this;
                                                if (callSite != null) break block22;
                                                if (Intrinsics.areEqual(ft2.a, Color.BLACK)) {
                                                }
                                                break block23;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            color3 = ColorPalette.I.Z(l18, this.e * WatermarkWidget);
                                            break block24;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ft2 = this;
                                }
                                color3 = ft2.a;
                            }
                            color2 = color3;
                            Vec3d vec3d = ProjectionUtil.Z(ProjectionUtil.A, this.n, l14, this.Y, 0.0f, 4, null).subtract(camera.getCameraPos());
                            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)MatrixUtil.a("e", (int)12836, (long)(0x36FAC66EC10FC564L ^ a10))));
                            Vec3d vec3d2 = vec3d;
                            try {
                                matrices.translate(vec3d2.x, vec3d2.y, vec3d2.z);
                                MatrixUtil01.A(matrices, base, l13);
                                float f15 = this.b - 0.0f;
                                f12 = f15 == 0.0f ? 0 : (f15 < 0.0f ? -1 : 1);
                                if (callSite != null) break block25;
                                if (f12 != false) break block26;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f12 = 1.0f;
                            break block25;
                        }
                        f12 = 0.0f;
                    }
                    try {
                        try {
                            if (a10 > 0L) {
                                if (f12 != false) break block27;
                                float f16 = this.f - 0.0f;
                                f12 = f16 == 0.0f ? 0 : (f16 < 0.0f ? -1 : 1);
                            }
                            if (callSite != null) break block28;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (f12 != false) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f12 = 1.0f;
                    break block28;
                }
                f12 = 0.0f;
            }
            try {
                if (f12 == false) {
                    Quaternionf quaternionf = RotationAxis.POSITIVE_Z.rotationDegrees(RenderUtil.E.j(l12, this.f, this.b));
                    Intrinsics.checkNotNullExpressionValue(quaternionf, (String)((Object)MatrixUtil.a("e", (int)12145, (long)(0x1C70C33D8F475834L ^ a10))));
                    MatrixUtil01.A(matrices, (Quaternionfc)quaternionf, l13);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        Matrix4f matrix4f = matrices.peek().getPositionMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix4f, (String)((Object)MatrixUtil.a("e", (int)30221, (long)(0xEB616610C538146L ^ a10))));
        Matrix4f matrix4f2 = matrix4f;
        try {
            color = !this.N ? color2 : RenderUtil.E.e(l10, color2, f11);
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Color color4 = color;
        float f17 = this.T.Z();
        float f18 = this.T.n();
        float f19 = this.T.q();
        float f20 = this.T.k();
        try {
            matrices.translate((double)(-f10) / WatermarkWidget.0, (double)(-f10) / WatermarkWidget.0, -0.01);
            polygon.A(matrix4f2, n15, 0.0f, (char)n14, f10, n13, 0.0f).k(n12, f18, f19, (short)n11, (char)n10).N(color4, l11);
            polygon.A(matrix4f2, n15, f10, (char)n14, f10, n13, 0.0f).k(n12, f17, f19, (short)n11, (char)n10).N(color4, l11);
            polygon.A(matrix4f2, n15, f10, (char)n14, 0.0f, n13, 0.0f).k(n12, f17, f20, (short)n11, (char)n10).N(color4, l11);
            polygon.A(matrix4f2, n15, 0.0f, (char)n14, 0.0f, n13, 0.0f).k(n12, f18, f20, (short)n11, (char)n10).N(color4, l11);
            matrices.pop();
            if (a10 > 0L && ReflectionInterop.a("A", (long)7694271730681081773L, (long)a10) == null) {
                ReflectionInterop.a("A", "VjLsOb", (long)7687081831723336272L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void J(String[] stringArray) {
        D = stringArray;
    }

    public static String[] k() {
        return D;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MatrixUtil.c = KeyCombiner.a(3609208642962002715L, 3004121521464646846L, MethodHandles.lookup().lookupClass()).a(114909331145602L);
                        var20 = MatrixUtil.c ^ 22207177162173L;
                        MatrixUtil.h = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new String[3], (long)1580126305544821358L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[17];
                        var16_4 = 0;
                        var15_5 = "]\u0016\u00ee\u00d3\u0087q\u0081\u00c5\u00c2\u00b4\u00c1Ut\u009c\u00e1|\u00ee\u0005\u00e1\u00fc\u0005J\u0098&\u0010\u00d9\u00c1\u00d7N\u00b8\bv\u00a7\u0081\u0015=\u00f5\u0091\u0098\u0086f\u0018\u0019\u00f9\u0084\u00f8\u00a4\u00b4\u00d4 ze\u00ec\u00f6\u001b\\\u00f7\u0002\u00ff\u00ea\u008e\u00f5B\u001e\u0018:\u0010\u0090\u001d$\u0013\u00b9\u0092t\u009e\u00d3\u0000\u000f\u00c0\u00e3\u00af>\u008c\u0010'\u0019\u00caVj\u00e9\u00cc\u001d\u0096\u00182t\t~(\u00d6\u0018\u001f\u00d1os\u0015\u009b\u008dQ \u00e6\u00a6\u00c4\u00edS\u00b2\u009e\u00fbc\u0012at\u00c4\u0019\u00fd\u0010\u00dc\u00ae\u00e8\u00d2q\u0004\u00d8:~^Y\u00d6\u008d,\u00b9\u00f40\u0081a^\t]\u0002P\u00f8\u009d\u00caR=\u0012\u009e-\u00a3\u009f\u00e6\u00e8\u000e\u00e6V\u0000\u0003\u00cev\u00c19\u00ed\u0085\u00ad\u00fc\u0084\u0017\u00aeY\u00c5\u00d4\u000e\u00edOM_\u00f9o\u00b4\u00e7! \u0092\u00f9\u00e1\u00d5\u00d1\u008cc\u0006\u0081\u00e8\u00d4MB\u0018\u0007\u007f\n\u009b\u00f7\u00da: \u00fcM\u00ba\u00aaU\u00d3\u0013\u00a9\u009d\u00a7\u0018\u00eaT9aCS\u00f7+WatermarkWidget\u00d1\u00c0\u00fc\u00fc\u00d0\u00c7\u00bf\u0087\u00a7D\u00cf\u00ca\u00d3\u00b5\u000b\u0010\u00a2&\u009a\u0014@\u0092\u00fb*b\u001a$\u00b9\u009d|z}0\u00e4\u0015\u008b\b\u00f7\u00ddE\u0093\u0007\u00eb\u000b\u00cb\u009a\u00e5[\u00d1e\u00e6\u00ea\u00eb\u00ce\u00d9\u001f\u00be\u00fdDL4\u0003\u000f\u00c4i\u00db\u00fc\u0094\u00c48\u00d8\u00892X'\u00862i0\u0094G j\u00ff\ba\u00ccd}\u00bd\u00a0{\u0002\u0010]\u000e\u00c2\u0002\u001b\u009d\u0093\u0018\u00e2M\u00abB\u0012\u00d4Uo\u00e0g*\u00f2\u0010\u00e5\u0084\u00c4\u0016\u00d4\u0004-Nm\u00bbM\u00da\u00aaG\u00e4\n\u00108^\u00e9\u00a7 \u0096\u0010+\u0095`\u00c5;\\f\u00e8\u00e2";
                        var17_6 = "]\u0016\u00ee\u00d3\u0087q\u0081\u00c5\u00c2\u00b4\u00c1Ut\u009c\u00e1|\u00ee\u0005\u00e1\u00fc\u0005J\u0098&\u0010\u00d9\u00c1\u00d7N\u00b8\bv\u00a7\u0081\u0015=\u00f5\u0091\u0098\u0086f\u0018\u0019\u00f9\u0084\u00f8\u00a4\u00b4\u00d4 ze\u00ec\u00f6\u001b\\\u00f7\u0002\u00ff\u00ea\u008e\u00f5B\u001e\u0018:\u0010\u0090\u001d$\u0013\u00b9\u0092t\u009e\u00d3\u0000\u000f\u00c0\u00e3\u00af>\u008c\u0010'\u0019\u00caVj\u00e9\u00cc\u001d\u0096\u00182t\t~(\u00d6\u0018\u001f\u00d1os\u0015\u009b\u008dQ \u00e6\u00a6\u00c4\u00edS\u00b2\u009e\u00fbc\u0012at\u00c4\u0019\u00fd\u0010\u00dc\u00ae\u00e8\u00d2q\u0004\u00d8:~^Y\u00d6\u008d,\u00b9\u00f40\u0081a^\t]\u0002P\u00f8\u009d\u00caR=\u0012\u009e-\u00a3\u009f\u00e6\u00e8\u000e\u00e6V\u0000\u0003\u00cev\u00c19\u00ed\u0085\u00ad\u00fc\u0084\u0017\u00aeY\u00c5\u00d4\u000e\u00edOM_\u00f9o\u00b4\u00e7! \u0092\u00f9\u00e1\u00d5\u00d1\u008cc\u0006\u0081\u00e8\u00d4MB\u0018\u0007\u007f\n\u009b\u00f7\u00da: \u00fcM\u00ba\u00aaU\u00d3\u0013\u00a9\u009d\u00a7\u0018\u00eaT9aCS\u00f7+WatermarkWidget\u00d1\u00c0\u00fc\u00fc\u00d0\u00c7\u00bf\u0087\u00a7D\u00cf\u00ca\u00d3\u00b5\u000b\u0010\u00a2&\u009a\u0014@\u0092\u00fb*b\u001a$\u00b9\u009d|z}0\u00e4\u0015\u008b\b\u00f7\u00ddE\u0093\u0007\u00eb\u000b\u00cb\u009a\u00e5[\u00d1e\u00e6\u00ea\u00eb\u00ce\u00d9\u001f\u00be\u00fdDL4\u0003\u000f\u00c4i\u00db\u00fc\u0094\u00c48\u00d8\u00892X'\u00862i0\u0094G j\u00ff\ba\u00ccd}\u00bd\u00a0{\u0002\u0010]\u000e\u00c2\u0002\u001b\u009d\u0093\u0018\u00e2M\u00abB\u0012\u00d4Uo\u00e0g*\u00f2\u0010\u00e5\u0084\u00c4\u0016\u00d4\u0004-Nm\u00bbM\u00da\u00aaG\u00e4\n\u00108^\u00e9\u00a7 \u0096\u0010+\u0095`\u00c5;\\f\u00e8\u00e2".length();
                        var14_7 = 24;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = MatrixUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "B*\u00e0[vu\u0016\u008d\u00e4\u0015\u00ef\u00f3mp$\u00af\u00cf;s\u00a0!N\u00dc-\u0082\f\u00e4\u0098\u00be\u00c33\u00a8\u0010\u00e0\u00c2\u00d0cw\u00b9\u00d6\u00f6\u00af\u00df\u00c8r\u00cfz\u00db\u0018";
                            var17_6 = "B*\u00e0[vu\u0016\u008d\u00e4\u0015\u00ef\u00f3mp$\u00af\u00cf;s\u00a0!N\u00dc-\u0082\f\u00e4\u0098\u00be\u00c33\u00a8\u0010\u00e0\u00c2\u00d0cw\u00b9\u00d6\u00f6\u00af\u00df\u00c8r\u00cfz\u00db\u0018".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = MatrixUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                MatrixUtil.d = var18_3;
                MatrixUtil.g = new String[17];
                MatrixUtil.l = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u0087+\u009f\u00d9mH\u00a9\u00b4\u00bc\u0004\u00a4F\u00d5\u0016D\u0016";
                var5_15 = "\u0087+\u009f\u00d9mH\u00a9\u00b4\u00bc\u0004\u00a4F\u00d5\u0016D\u0016".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "d\u0007\u009b\u0005\u00eb\u00c9z\u00fc]\u0096S\u000bi:\u009a\u00c8";
                    var5_15 = "d\u0007\u009b\u0005\u00eb\u00c9z\u00fc]\u0096S\u000bi:\u009a\u00c8".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        MatrixUtil.j = var6_12;
        MatrixUtil.k = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C52;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MatrixUtil", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            MatrixUtil.g[n11] = MatrixUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MatrixUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MatrixUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F32;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MatrixUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MatrixUtil.k[n11] = n12;
        }
        return k[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MatrixUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MatrixUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MatrixUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MatrixUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

