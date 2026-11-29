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

import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil77;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil135;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ColorPalette;

public final class TextureUtil {
    @NotNull
    public static final TextureUtil E;
    @NotNull
    private static final Identifier y;
    @NotNull
    private static final List q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private TextureUtil() {
    }

    public final void G(@NotNull MatrixStack m10, long a10, @NotNull Box box) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x48086E64AE2CL;
        long l12 = l10 ^ 0x634EF5C5DDD7L;
        long l13 = l10 ^ 0x3C1F23011637L;
        long l14 = l10 ^ 0x4FA65711392CL;
        long l15 = l10 ^ 0x583498F50DD4L;
        long l16 = l10 ^ 0x1FF609BC4C48L;
        long l17 = l10 ^ 0x41DC7F38AD04L;
        int n10 = (int)(l17 >>> 48);
        int n11 = (int)(l17 << 16 >>> 48);
        int n12 = (int)(l17 << 32 >>> 32);
        long l18 = l10 ^ 0x234557DB318FL;
        long l19 = l10 ^ 0x44E40575FE81L;
        long l20 = l10 ^ 0x7269F0A1FC89L;
        int n13 = (int)(l20 >>> 32);
        int n14 = (int)(l20 << 32 >>> 48);
        int n15 = (int)(l20 << 48 >>> 48);
        long l21 = l10 ^ 0x2471F4B0DEF2L;
        long l22 = l10 ^ 0x504275DFE316L;
        CallSite callSite = ReflectionInterop.a("A", (long)-2366651974585205569L, (long)a10);
        Intrinsics.checkNotNullParameter(m10, "m");
        CallSite callSite2 = callSite;
        Intrinsics.checkNotNullParameter(box, (String)((Object)TextureUtil.a("o", (int)31561, (long)(0x610CB0244A74A202L ^ a10))));
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)TextureUtil.a("o", (int)5999, (long)(0x184B134212E1CE20L ^ a10))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, (int)TextureUtil.b("v", (int)9158, (long)(0x71BAC74D2F9DDD0L ^ a10)), false, 4, l15, null);
        Color color = RenderUtil.E.e(l16, ColorPalette.I.Z(l18, 0), 0.1f);
        Color color2 = RenderUtil.E.e(l16, ColorPalette.I.Z(l18, (int)TextureUtil.b("v", (int)3175, (long)(0x16DE1F3338C67270L ^ a10))), 1.0f);
        try {
            if (!ProjectionUtil.A.p().isVisible(box)) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)TextureUtil.a("o", (int)23547, (long)(0x393CFDC5BF7782B3L ^ a10))));
        Vec3d vec3d2 = vec3d;
        float f10 = (float)(box.minX - vec3d2.getX());
        float f11 = (float)(box.minY - vec3d2.getY());
        float f12 = (float)(box.minZ - vec3d2.getZ());
        float f13 = (float)(box.maxX - vec3d2.getX());
        float f14 = (float)(box.maxY - vec3d2.getY());
        float f15 = (float)(box.maxZ - vec3d2.getZ());
        float f16 = RenderUtil.E.j(l22, (float)Mc.f((long)l12).age - 1.0f, Mc.f((long)l12).age) % (float)TextureUtil.b("v", (int)6803, (long)(0x4243DCEFF1F26486L ^ a10)) / 80.0f;
        ib2.s(f10, l13, f11, f12).k(n13, 0.0f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f10, l13, f14, f12).k(n13, 0.0f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f13, l13, f14, f12).k(n13, 0.32f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f13, l13, f11, f12).k(n13, 0.32f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f13, l13, f11, f12).k(n13, 0.32f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f13, l13, f14, f12).k(n13, 0.32f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f13, l13, f14, f15).k(n13, 0.64f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f13, l13, f11, f15).k(n13, 0.64f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f13, l13, f11, f15).k(n13, 0.64f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f10, l13, f11, f15).k(n13, 0.96f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f10, l13, f14, f15).k(n13, 0.96f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f13, l13, f14, f15).k(n13, 0.64f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f10, l13, f11, f15).k(n13, 0.96f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f10, l13, f11, f12).k(n13, 1.28f + f16, 1.0f, (short)n14, (char)n15).N(color, l14);
        ib2.s(f10, l13, f14, f12).k(n13, 1.28f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ib2.s(f10, l13, f14, f15).k(n13, 0.96f + f16, 0.0f, (short)n14, (char)n15).N(color2, l14);
        ProjectionUtil.A.A(l11, box, Direction.UP, RenderUtil.E.e(l16, color2, 0.4f));
        ProjectionUtil.A.y(l19, box, Direction.UP, RenderUtil.E.e(l16, color2, 0.4f));
        PolygonRenderPass.j(ib2, ShaderManager.S.t(), null, l21, null, m10.peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor(TextureUtil.a("o", (int)26478, (long)(0x24500CDC13B8BE24L ^ a10)), Mc.H((short)n10, (short)n11, n12).getTextureManager().getTexture(y).getGlTextureView())), (int)TextureUtil.b("v", (int)19780, (long)(0x3BB328C335A33350L ^ a10)), null);
        Iterable iterable = q;
        boolean bl2 = false;
        block4: for (Object t10 : iterable) {
            ReflectionUtil135 s52 = (ReflectionUtil135)t10;
            boolean bl3 = false;
            double d10 = 0.5 + (double)RangesKt.coerceIn(RenderUtil.E.j(l22, (float)s52.K() + 1.0f, s52.K()) / 8.0f, 0.0f, 0.5f);
            Intrinsics.checkNotNullExpressionValue(box.withMaxY(box.maxY - (1.0 - d10)).expand(-d10, 0.0, -d10), (String)((Object)TextureUtil.a("o", (int)2927, (long)(0x75255290275C5222L ^ a10))));
            Color color3 = RenderUtil.E.e(l16, color2, (float)d10);
            Direction direction = Direction.UP;
            try {
                Box box2;
                ProjectionUtil.A.y(l19, box2, direction, color3);
                do {
                    CallSite callSite3 = callSite2;
                    if (a10 > 0L) {
                        if (callSite3 != null) break block4;
                        callSite3 = callSite2;
                    }
                    if (callSite3 == null) continue block4;
                } while (a10 < 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public final void p(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x1F51E0F25E49L;
        q.add(new ReflectionUtil135(0, 1, l11, null));
    }

    public final void u() {
        q.removeIf(arg_0 -> TextureUtil.Y(TextureUtil::K, arg_0));
    }

    private static final boolean K(ReflectionUtil135 s52) {
        int n10;
        block2: {
            block3: {
                long l10 = a ^ 0xFC3BCBCCE76L;
                CallSite callSite = ReflectionInterop.a("A", (long)2905261751688547273L, (long)l10);
                long cfr_ignored_0 = 0x137717D128812D0EL ^ l10;
                Intrinsics.checkNotNullParameter(s52, "it");
                CallSite callSite2 = callSite;
                int n11 = s52.K();
                try {
                    s52.A(n11 + -1);
                    n10 = n11;
                    if (callSite2 != null) break block2;
                    if (n10 >= 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block2;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean Y(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        TextureUtil.a = KeyCombiner.a(5128063652209992183L, 4120882613750378602L, MethodHandles.lookup().lookupClass()).a(167744029551080L);
                        var20 = TextureUtil.a ^ 114044649109282L;
                        var22Fixall = var20 ^ 138331863462381L;
                        TextureUtil.d = new HashMap<K, V>(13);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[8];
                        var16_5 = 0;
                        var15_6 = "\u00a5\u00e0\u00fb\u00fb\u009b\u008d\u00d4\u00de\u001d.WatermarkWidget~\f\u00c0'`{$\u0094\u0098C\u0015l:\u0010\u00e2Uh\u0019l\u0010\u00f0\u00adP1s\u00e5\u009a.\u00af\u0017(m\u00f9\u00a1\u0013(\u00b9\u00c0\u00f8\u00f6\u00c0\u00e1\u00f5\u00caKG\u00b4Q\u00ddM_Q{\b;\u0019xn\u00b7\u0081k\u00a8\u008e\u00f9\u00d6H\u00e9e\u0096[\f\u0010<aQ\u00c8|\u00fd[[\u00d9\u009b\u00c8\u00a70;\u0014\u00cf8\u00d3\u0001\u0004\u0000M\u0013$H=\u00ce\u00d3W\u0004|\u0000\u008e-\u00dbr\u00ae\u0007l\u0013\u00e2\u0082\u0000X\u00c1 \u00bd\u0015\u000e\u00fb,S\u00ad\u00a3{M\u0012\u0083b\u00cb\u001bL\u00b7\u0007\u00cbS$\u00e8\u00e5\u001a\u0017$\u00f1\u0018b\u0010j[\u00d5\u0004\u00c8\u00f6\u00dd\u0094\u00a1\u0016T[I\u00ca\u00c5\u0004)4.\u0095\u0011\u00f1";
                        var17_7 = "\u00a5\u00e0\u00fb\u00fb\u009b\u008d\u00d4\u00de\u001d.WatermarkWidget~\f\u00c0'`{$\u0094\u0098C\u0015l:\u0010\u00e2Uh\u0019l\u0010\u00f0\u00adP1s\u00e5\u009a.\u00af\u0017(m\u00f9\u00a1\u0013(\u00b9\u00c0\u00f8\u00f6\u00c0\u00e1\u00f5\u00caKG\u00b4Q\u00ddM_Q{\b;\u0019xn\u00b7\u0081k\u00a8\u008e\u00f9\u00d6H\u00e9e\u0096[\f\u0010<aQ\u00c8|\u00fd[[\u00d9\u009b\u00c8\u00a70;\u0014\u00cf8\u00d3\u0001\u0004\u0000M\u0013$H=\u00ce\u00d3W\u0004|\u0000\u008e-\u00dbr\u00ae\u0007l\u0013\u00e2\u0082\u0000X\u00c1 \u00bd\u0015\u000e\u00fb,S\u00ad\u00a3{M\u0012\u0083b\u00cb\u001bL\u00b7\u0007\u00cbS$\u00e8\u00e5\u001a\u0017$\u00f1\u0018b\u0010j[\u00d5\u0004\u00c8\u00f6\u00dd\u0094\u00a1\u0016T[I\u00ca\u00c5\u0004)4.\u0095\u0011\u00f1".length();
                        var14_8 = 24;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = TextureUtil.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "'\u008a\u00d3\u00f4\u00fb\u009b\fT\u0089<E\u00d8\u00fa\u0013\u00ea\u0011\u0018\u009e\\Y\u0019\u00a1\u00a8\b\u00e0\u00ba\u0003\u0002\u001e/E\"\u0093A\u00ad\u00d3\u0012\u00b5d\u00fe\u00bf";
                            var17_7 = "'\u008a\u00d3\u00f4\u00fb\u009b\fT\u0089<E\u00d8\u00fa\u0013\u00ea\u0011\u0018\u009e\\Y\u0019\u00a1\u00a8\b\u00e0\u00ba\u0003\u0002\u001e/E\"\u0093A\u00ad\u00d3\u0012\u00b5d\u00fe\u00bf".length();
                            var14_8 = 16;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = TextureUtil.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                TextureUtil.b = var18_4;
                TextureUtil.c = new String[8];
                TextureUtil.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[4];
                var3_14 = 0;
                var4_15 = "ZiO\u00825\bu\u00fa\u00f4\u00ebW\u00ba\u00b3\u00d9c\u00f4";
                var5_16 = "ZiO\u00825\bu\u00fa\u00f4\u00ebW\u00ba\u00b3\u00d9c\u00f4".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl80:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "D\u000b\u00c1^\u000f\u0088\u00f7\u00ecs\u00e3\u0094\u008636\u0094\u00c9";
                    var5_16 = "D\u000b\u00c1^\u000f\u0088\u00f7\u00ecs\u00e3\u0094\u008636\u0094\u00c9".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl106:
                // 1 sources

                ** continue;
            }
        }
        TextureUtil.e = var6_13;
        TextureUtil.f = new Integer[4];
        TextureUtil.E = new TextureUtil();
        5223108878742433512L ^ var20;
        3370656085210570864L ^ var20;
        TextureUtil.y = ReflectionUtil77.o(var22Fixall, "catlean", "textures/exclude/block.png");
        TextureUtil.q = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x690;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TextureUtil", exception);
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
            TextureUtil.c[n11] = TextureUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TextureUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TextureUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x21CA;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TextureUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TextureUtil.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TextureUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TextureUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextureUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextureUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

