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
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.SplashPotionEntity;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import su.catlean.ReflectionUtil04;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.EntityRemove;
import su.catlean.ReflectionUtil56;
import su.catlean.MatrixUtil;
import su.catlean.MatrixUtil01;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.PolygonRenderPass;
import su.catlean.RotationUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder105;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class BuffEffect
extends ModuleBase {
    @NotNull
    public static final BuffEffect d;
    @NotNull
    private static final List S;
    private static int u;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private BuffEffect(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x88555C7CECAL;
        long cfr_ignored_0 = 0x5BCF2FB7DC457BD6L ^ l10;
        super(l11, "buff-effect", CategoryRegistry.g(), null, 4, null);
    }

    @Flow
    private final void w(Render3DEvent render3DEvent) {
        block9: {
            long l10;
            long l11 = l10 = b ^ 0x5482E03466C3L;
            long l12 = l11 ^ 0x291D3E4471CCL;
            int n10 = (int)(l12 >>> 32);
            int n11 = (int)(l12 << 32 >>> 48);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x1787ED0846B4L;
            long l14 = l11 ^ 0x4BD162E36A93L;
            long l15 = l11 ^ 0x1522EC724CL;
            long l16 = l11 ^ 0x19FDC521D29CL;
            int n13 = (int)(l16 >>> 48);
            int n14 = (int)(l16 << 16 >>> 48);
            int n15 = (int)(l16 << 32 >>> 32);
            long l17 = l11 ^ 0x47D7B3A533D0L;
            long l18 = l11 ^ 0x2A484AB88311L;
            int n16 = (int)(l18 >>> 32);
            int n17 = (int)(l18 << 32 >>> 48);
            int n18 = (int)(l18 << 48 >>> 48);
            long l19 = l11 ^ 0x7C504EA9A16AL;
            long l20 = l11 ^ 0x863CFC69C8EL;
            Camera camera = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).gameRenderer.getCamera();
            long cfr_ignored_0 = 0x46F99726F06DA7CCL ^ l10;
            Intrinsics.checkNotNullExpressionValue(camera, "getMainCamera(...)");
            Camera camera2 = camera;
            render3DEvent.getStack().push();
            MatrixStack matrixStack = render3DEvent.getStack();
            Quaternionf quaternionf = RotationAxis.POSITIVE_Y.rotationDegrees(-camera2.getYaw() + 180.0f);
            long cfr_ignoredFixall = 0x1C871EEB042F9855L ^ l10;
            Intrinsics.checkNotNullExpressionValue(quaternionf, "rotationDegrees(...)");
            MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf, l14);
            int n19 = 31;
            MatrixStack matrixStack2 = render3DEvent.getStack();
            Quaternionf quaternionf2 = RotationAxis.POSITIVE_X.rotationDegrees(-camera2.getPitch());
            long cfr_ignored_2 = 0x8B76531E025D3A6L ^ l10;
            Intrinsics.checkNotNullExpressionValue(quaternionf2, "rotationDegrees(...)");
            MatrixUtil01.A(matrixStack2, (Quaternionfc)quaternionf2, l14);
            VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
            long cfr_ignored_3 = 0xD6B2B3796B19AD8L ^ l10;
            Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_TEX_COLOR");
            PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, S.size() * WatermarkWidget, false, 4, l15, null);
            for (ReflectionUtil56 fr2 : S) {
                Matrix4f matrix4f;
                float f10;
                float f11;
                float f12;
                block12: {
                    int n20;
                    int n21;
                    float f13;
                    block10: {
                        block11: {
                            f12 = 0.0f;
                            f11 = 90.0f;
                            f13 = RenderUtil.E.j(l20, Math.max(1, fr2.u() - 1), fr2.u());
                            try {
                                try {
                                    try {
                                        if (n19 == 0) break block9;
                                        n21 = fr2.u();
                                        n20 = 3;
                                        if (n19 == 0) break block10;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n21 >= n20) break block11;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                f10 = f13 / 3.0f;
                                break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n21 = fr2.u();
                        long cfr_ignored_4 = 0x290C3109E8BBBFA2L ^ l10;
                        n20 = 25;
                    }
                    try {
                        f10 = n21 > n20 ? 1.0f - (f13 - 25.0f) / 5.0f : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                float f14 = f10;
                float f15 = 8.0f * f14;
                Color color = RenderUtil.E.e(l17, new Color(fr2.h()), f14);
                Color color2 = RenderUtil.E.e(l17, new Color(fr2.h()), f14 * 0.3f);
                MatrixStack matrixStack3 = new MatrixStack();
                matrixStack3.push();
                Quaternionf quaternionf3 = RotationAxis.POSITIVE_X.rotationDegrees(camera2.getPitch());
                long cfr_ignored_5 = 0x8B76531E025D3A6L ^ l10;
                Intrinsics.checkNotNullExpressionValue(quaternionf3, "rotationDegrees(...)");
                MatrixUtil01.A(matrixStack3, (Quaternionfc)quaternionf3, l14);
                Quaternionf quaternionf4 = RotationAxis.POSITIVE_Y.rotationDegrees(camera2.getYaw() + 180.0f);
                long cfr_ignored_6 = 0x8B76531E025D3A6L ^ l10;
                Intrinsics.checkNotNullExpressionValue(quaternionf4, "rotationDegrees(...)");
                MatrixUtil01.A(matrixStack3, (Quaternionfc)quaternionf4, l14);
                matrixStack3.translate(fr2.W().x - camera2.getCameraPos().x, fr2.W().y + (double)0.05f - camera2.getCameraPos().y, fr2.W().z - camera2.getCameraPos().z);
                Quaternionf quaternionf5 = RotationAxis.POSITIVE_Y.rotationDegrees(f12);
                long cfr_ignored_7 = 0x8B76531E025D3A6L ^ l10;
                Intrinsics.checkNotNullExpressionValue(quaternionf5, "rotationDegrees(...)");
                MatrixUtil01.A(matrixStack3, (Quaternionfc)quaternionf5, l14);
                Quaternionf quaternionf6 = RotationAxis.POSITIVE_X.rotationDegrees(-f11);
                long cfr_ignored_8 = 0x8B76531E025D3A6L ^ l10;
                Intrinsics.checkNotNullExpressionValue(quaternionf6, "rotationDegrees(...)");
                MatrixUtil01.A(matrixStack3, (Quaternionfc)quaternionf6, l14);
                matrixStack3.translate(-4.0, -4.0, 0.0);
                long cfr_ignored_9 = 0x3F17FA3F996E9B95L ^ l10;
                Intrinsics.checkNotNullExpressionValue(matrixStack3.peek().getPositionMatrix(), "pose(...)");
                EnumHolder105 q72 = EnumHolder105.CRACK;
                ib2.A(matrix4f, n10, 0.0f, (char)n11, 8.0f, n12, 0.0f).k(n16, q72.n(), q72.q(), (short)n17, (char)n18).N(color2, l13);
                ib2.A(matrix4f, n10, 8.0f, (char)n11, 8.0f, n12, 0.0f).k(n16, q72.Z(), q72.q(), (short)n17, (char)n18).N(color2, l13);
                ib2.A(matrix4f, n10, 8.0f, (char)n11, 0.0f, n12, 0.0f).k(n16, q72.Z(), q72.k(), (short)n17, (char)n18).N(color2, l13);
                ib2.A(matrix4f, n10, 0.0f, (char)n11, 0.0f, n12, 0.0f).k(n16, q72.n(), q72.k(), (short)n17, (char)n18).N(color2, l13);
                matrixStack3.translate(4.0, 4.0, 0.0);
                EnumHolder105 q73 = EnumHolder105.CIRCLE;
                matrixStack3.translate((double)(-f15) / WatermarkWidget.0, (double)(-f15) / WatermarkWidget.0, 0.0);
                ib2.A(matrix4f, n10, 0.0f, (char)n11, f15, n12, 0.0f).k(n16, q73.n(), q73.q(), (short)n17, (char)n18).N(color, l13);
                ib2.A(matrix4f, n10, f15, (char)n11, f15, n12, 0.0f).k(n16, q73.Z(), q73.q(), (short)n17, (char)n18).N(color, l13);
                ib2.A(matrix4f, n10, f15, (char)n11, 0.0f, n12, 0.0f).k(n16, q73.Z(), q73.k(), (short)n17, (char)n18).N(color, l13);
                ib2.A(matrix4f, n10, 0.0f, (char)n11, 0.0f, n12, 0.0f).k(n16, q73.n(), q73.k(), (short)n17, (char)n18).N(color, l13);
                matrixStack3.pop();
                if (n19 != 0) continue;
            }
            long cfr_ignored_10 = 0xAD82075C75438ABL ^ l10;
            long cfr_ignored_11 = 0x1A91962921F77D8EL ^ l10;
            PolygonRenderPass.j(ib2, ShaderManager.S.H(), null, l19, null, render3DEvent.getStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", Mc.H((short)n13, (short)n14, n15).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView())), 22, null);
            render3DEvent.getStack().pop();
        }
    }

    @Flow
    private final void W(TickEvent tickEvent) {
        S.removeIf(arg_0 -> BuffEffect.B(BuffEffect::Y, arg_0));
    }

    @Flow
    private final void V(ReceivePacket receivePacket) {
        block17: {
            int n10;
            block20: {
                Color color;
                block21: {
                    int n11;
                    int n12;
                    long l10;
                    block18: {
                        block16: {
                            l10 = b ^ 0x5BE4B09EF71DL;
                            n12 = 0;
                            try {
                                try {
                                    n11 = receivePacket.getPacket() instanceof WorldEventS2CPacket;
                                    if (n12 != 0) break block16;
                                    if (n11 == 0) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n11 = ((WorldEventS2CPacket)receivePacket.getPacket()).getEventId();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            block19: {
                                try {
                                    try {
                                        try {
                                            if (n12 != 0) break block18;
                                            long cfr_ignored_0 = 0x11F6DE49199059AFL ^ l10;
                                            if (n11 == 2007) break block19;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n11 = ((WorldEventS2CPacket)receivePacket.getPacket()).getEventId();
                                        if (n12 != 0) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    long cfr_ignoredFixall = 0x4023BCA4F0278DE0L ^ l10;
                                    if (n11 != 2002) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n11 = ((WorldEventS2CPacket)receivePacket.getPacket()).getData();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    int n13 = n11;
                    long cfr_ignored_2 = 0x62098D25F4F56B42L ^ l10;
                    long cfr_ignored_3 = 0x76C398B9AA35717CL ^ l10;
                    float f10 = (float)(n13 >> 16 & 0xFF) / 255.0f;
                    long cfr_ignored_4 = 0x1F156221C4F40348L ^ l10;
                    long cfr_ignored_5 = 0x7C386B2102E43CA5L ^ l10;
                    float f11 = (float)(n13 >> 8 & 0xFF) / 255.0f;
                    long cfr_ignored_6 = 0x7C386B2102E43CA5L ^ l10;
                    float f12 = (float)(n13 >> 0 & 0xFF) / 255.0f;
                    color = new Color(f10, f11, f12);
                    try {
                        try {
                            n10 = color.getRGB();
                            if (n12 != 0) break block20;
                            long cfr_ignored_7 = 0x58C2EBC438F130DCL ^ l10;
                            if (n10 != -13083194) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = color.getRGB();
            }
            u = n10;
        }
    }

    @Flow
    private final void Q(EntityRemove entityRemove) {
        block5: {
            Entity entity;
            long l10;
            long l11;
            long l12;
            block4: {
                long l13 = l12 = b ^ 0x498AFCAE45FCL;
                l11 = l13 ^ 0x1FE9A2490E62L;
                l10 = l13 ^ 0x1A689551B34CL;
                int n10 = 0;
                try {
                    try {
                        entity = entityRemove.getEntity();
                        if (n10 != 0) break block4;
                        if (!(entity instanceof SplashPotionEntity)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Entity entity2 = entityRemove.getEntity();
                    entity = entity2;
                    long cfr_ignored_0 = 0x8990611E381EF86L ^ l12;
                    Intrinsics.checkNotNull(entity2, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion");
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            SplashPotionEntity splashPotionEntity = (SplashPotionEntity)entity;
            BlockPos blockPos = BlockPos.ofFloored((Position)((Position)this.W(l11, (Entity)splashPotionEntity)));
            long cfr_ignoredFixall = 0x1062AB304949D24L ^ l12;
            Intrinsics.checkNotNullExpressionValue(blockPos, "containing(...)");
            BlockPos blockPos2 = blockPos;
            Vec3d vec3d = blockPos2.toCenterPos().add(0.0, -0.5, 0.0);
            long cfr_ignored_2 = 0x2E3047BA4DB0F23EL ^ l12;
            Intrinsics.checkNotNullExpressionValue(vec3d, "add(...)");
            S.add(new ReflectionUtil56(vec3d, u, 0, l10, 4, null));
        }
    }

    private static final boolean Y(ReflectionUtil56 fr2) {
        int n10;
        block18: {
            block19: {
                int n11;
                int n12;
                long l10;
                block17: {
                    int n13;
                    block14: {
                        block15: {
                            boolean bl2;
                            int n14;
                            int n15;
                            long l11;
                            long l12;
                            block16: {
                                long l13 = l10 = b ^ 0x207B3C330DAEL;
                                l12 = l13 ^ 0x332E6FA258BDL;
                                l11 = l13 ^ 0x7911C9BF6AF3L;
                                long l14 = l13 ^ 0x78803961CD93L;
                                long cfr_ignored_0 = 0x36F222AC842BDF9CL ^ l10;
                                Intrinsics.checkNotNullParameter(fr2, "effect");
                                n12 = 0;
                                try {
                                    n13 = fr2.u();
                                    if (n12 != 0) break block14;
                                    if (n13 != 3) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                long cfr_ignoredFixall = 0x3E5167BAF2BF3522L ^ l10;
                                n11 = 25;
                                n15 = 0;
                                while (n15 < n11) {
                                    n14 = n15++;
                                    bl2 = false;
                                    try {
                                        Vec3d vec3d = fr2.W().add(ReflectionUtil69.H(-3.0, 3.0, false, l14, 4, null), 0.0, ReflectionUtil69.H(-3.0, 3.0, false, l14, 4, null));
                                        long cfr_ignored_2 = 0x513DD5FFADE1912L ^ l10;
                                        Intrinsics.checkNotNullExpressionValue(vec3d, "add(...)");
                                        long cfr_ignored_3 = 0x7D6DC1799EA059C2L ^ l10;
                                        long cfr_ignored_4 = 0x54E283BDD4148EA5L ^ l10;
                                        RotationUtil.l.y(new MatrixUtil(EnumHolder105.FIREFLY, vec3d, 0.0f, 0.25f, l11, 12, new Vec3d(Math.random() / (double)WatermarkWidget.0f - (double)0.25f, Math.random() / (double)4.0f, Math.random() / (double)WatermarkWidget.0f - (double)0.25f), new Color(fr2.h()), 0.0f, 0.0f, false, 896, null));
                                        if (n12 == 0) {
                                            if (n12 == 0) continue;
                                            break;
                                        }
                                        break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                n11 = 5;
                            }
                            n15 = 0;
                            while (n15 < n11) {
                                n14 = n15++;
                                bl2 = false;
                                try {
                                    Vec3d vec3d = fr2.W().add(0.0, -0.3, 0.0);
                                    long cfr_ignored_5 = 0x2E302E4B8D2DBA6CL ^ l10;
                                    Intrinsics.checkNotNullExpressionValue(vec3d, "add(...)");
                                    long cfr_ignored_6 = 0x4A1E87375DB6D29FL ^ l10;
                                    RotationUtil.l.y(new MatrixUtil(EnumHolder105.FIREFLY, vec3d, 0.0f, 6.0f, l11, 4, new Vec3d(0.0, (double)n14 * 0.15, 0.0), RenderUtil.E.e(l12, new Color(fr2.h()), 0.5f), 0.0f, 0.0f, false, 896, null));
                                    if (n12 == 0) {
                                        if (n12 == 0) continue;
                                        break;
                                    }
                                    break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                        }
                        n13 = fr2.u();
                    }
                    n11 = n13;
                    fr2.B(n11 + 1);
                }
                try {
                    try {
                        n10 = n11;
                        if (n12 != 0) break block18;
                        long cfr_ignored_7 = 0x476C14D1A0DAFBF3L ^ l10;
                        if (n10 <= 30) break block19;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block18;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean B(Function1 function1, Object object) {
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
                        BuffEffect.b = KeyCombiner.a(-1201110712304569268L, 2429244842002300474L, MethodHandles.lookup().lookupClass()).a(52549261286638L);
                        var20 = BuffEffect.b ^ 133953773638575L;
                        var22Fixall = var20 ^ 43492832232985L;
                        BuffEffect.f = new HashMap<K, V>(13);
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
                        var18_4 = new String[12];
                        var16_5 = 0;
                        var15_6 = "]MoveFix\u0084\u00a8\u0083~\u00a9\u00be\u00d0gi\u008b|\u00df\u00ca\\\u00f8+P\u008fvvh4Q\u00b7\u00eaF\u00a7\u0007\u00a7\u00d0\u001e\u0092\u0097Z\u0096\u00a3\u00b0\u0010\n\u00d5K\u0002M\u00f1~\u000b\u00ca\u007f\u00a8\u00bd\u00e7(=W \u00b7+H\u0096\u00e5d\u00da\u00e8\u00e6Q`\u00f2_%\u0096\u00888#E@d`\u00bf\u0087\u0096\u0013z\u00e7\u00da\u00a3kF(mQ-\u008b\u00ae\u00b7a}&(\u0085\u00b6\u00b7\u008421\u00ff\u0090v^\u00ee\u00e0\u0098\u00c3\u00c2\u00b3!'\u0001D\u00c6\u00df\u00f3\u0007\u00f7\u00f3\u0088CI\u0087 x\u00f6\u009d\u00e82\u00a4\u0015 \u008e\u0005L\u0003Cu\u001e{\u00e9\u009f\u0088fW\u00db\u0092L\u00c7K]\u00f3\u00ca#\u00caj  \u00d6\u00c2\u0080\u0087\u008aA\u0010\u00f8\u00d9\u008e\u00be!\u00fc\u0094\u009fm\u00fc\u001b\u00a7@\u00c65\u00c1H\u009f\u00d7\u000e\u0081<\u0015c Z\u0080\u0003\u0091\u00fe\u001c\u00d3\u00ee\u00df\u00e0A6m2\u0098D\u0090H\u000bJ]\u00ae\u009c<\u00daH\u00ae\u00d2\u00f6\u00d0\u008b\u0099(\u00f3\u00d7\u00d08\u0003\u00ae\u009es6/89\n\t\u00f0\u00f5\u0006@\u0086\u00c0\u001cBx\u0004[s\u0006\u007f<\u00a6\u00ccK4v\u00ed\u008aa\u00cb\u0087X \u00d1\u008cik\u009b\u00cc\u000e\u009d\u0097\u0096\u00d7sF\u00107!\u0006\u00cdPf-,_\u00b5\u0010a\u0012\u00c70\u00c2B\u00ed(`\u0092\u00048x\u000f\u009fq\u001a\u0094\u00ccf\u0091I8~\u00e0*k\u00d2]\u008e\u00be\u00d9\u0001\u00b5\bI\u0085\u00c5\u009bQ\u00a3\u0094I\u0017\u0013*\u000f\u007f";
                        var17_7 = "]MoveFix\u0084\u00a8\u0083~\u00a9\u00be\u00d0gi\u008b|\u00df\u00ca\\\u00f8+P\u008fvvh4Q\u00b7\u00eaF\u00a7\u0007\u00a7\u00d0\u001e\u0092\u0097Z\u0096\u00a3\u00b0\u0010\n\u00d5K\u0002M\u00f1~\u000b\u00ca\u007f\u00a8\u00bd\u00e7(=W \u00b7+H\u0096\u00e5d\u00da\u00e8\u00e6Q`\u00f2_%\u0096\u00888#E@d`\u00bf\u0087\u0096\u0013z\u00e7\u00da\u00a3kF(mQ-\u008b\u00ae\u00b7a}&(\u0085\u00b6\u00b7\u008421\u00ff\u0090v^\u00ee\u00e0\u0098\u00c3\u00c2\u00b3!'\u0001D\u00c6\u00df\u00f3\u0007\u00f7\u00f3\u0088CI\u0087 x\u00f6\u009d\u00e82\u00a4\u0015 \u008e\u0005L\u0003Cu\u001e{\u00e9\u009f\u0088fW\u00db\u0092L\u00c7K]\u00f3\u00ca#\u00caj  \u00d6\u00c2\u0080\u0087\u008aA\u0010\u00f8\u00d9\u008e\u00be!\u00fc\u0094\u009fm\u00fc\u001b\u00a7@\u00c65\u00c1H\u009f\u00d7\u000e\u0081<\u0015c Z\u0080\u0003\u0091\u00fe\u001c\u00d3\u00ee\u00df\u00e0A6m2\u0098D\u0090H\u000bJ]\u00ae\u009c<\u00daH\u00ae\u00d2\u00f6\u00d0\u008b\u0099(\u00f3\u00d7\u00d08\u0003\u00ae\u009es6/89\n\t\u00f0\u00f5\u0006@\u0086\u00c0\u001cBx\u0004[s\u0006\u007f<\u00a6\u00ccK4v\u00ed\u008aa\u00cb\u0087X \u00d1\u008cik\u009b\u00cc\u000e\u009d\u0097\u0096\u00d7sF\u00107!\u0006\u00cdPf-,_\u00b5\u0010a\u0012\u00c70\u00c2B\u00ed(`\u0092\u00048x\u000f\u009fq\u001a\u0094\u00ccf\u0091I8~\u00e0*k\u00d2]\u008e\u00be\u00d9\u0001\u00b5\bI\u0085\u00c5\u009bQ\u00a3\u0094I\u0017\u0013*\u000f\u007f".length();
                        var14_8 = 40;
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
                            var18_4[var16_5++] = BuffEffect.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "0\u0091P\u00b4\u00ad\u000f\u0083.&\u00cb\u0080l\u001b\u000bB6\u00a2<%\u0000!RuJn\u00ef\u00f7\u00a6\u00f6\u00fe+\u00c5\u00b8j>\u00d1~\u0091&\u0003\u009c\u009f\u00f7.\u00d4\u0014\u00fd\u009e\u00c3\u00a2`W\f\u000f\u00d6)o\u00b1\u00b4>!\"\u0012s\u00ef\u0003+7\u0080Q\u009c\u00bb~Z\u001a(\u00e1=\u0006\u00be\u00c0\u00db3\u00aa>\u00e5\u00a6~\u00da\u00f3p$=\u00bc\u00c1\u00e4:m\u00a7\u00e9K\u00d2h\u00b8!=\u00d7\u0080\u0099,\u0000\u00e6\u0096C\u00d3\u00cci\ElytraReplace\u009d\u00dc\u00cc[u\u00c3\u00b5\u0005\u00ea\u0093~\u00dd\u00c2\u00f9\u0096\u00f7@\u00b7\u00f4\b\u0094\u0096\u0083iX\u00a5\u00db>\u00d3.\u00a5_\u00dc<\u00e9\\\u00c9_\u001e4u\u0081\u00c8\u00c4\u0005\u00b0\u00c1\u0002Rl$\"\u00b2\u0085\u00b3#\u00cd\u00b5\u00c5\u00fc\u00d1\u0087 j3\u0013\t\\\u00e1\u00c5\u00b6\u00f0\u0015\u00f2\u00b4h]P\u00df\\\u001e\u00f7m\u00a5\u00ad\u00f5\u009f3\u0016\u0011\u00a0\u00ad\u0081K9\u001d\u00b63";
                            var17_7 = "0\u0091P\u00b4\u00ad\u000f\u0083.&\u00cb\u0080l\u001b\u000bB6\u00a2<%\u0000!RuJn\u00ef\u00f7\u00a6\u00f6\u00fe+\u00c5\u00b8j>\u00d1~\u0091&\u0003\u009c\u009f\u00f7.\u00d4\u0014\u00fd\u009e\u00c3\u00a2`W\f\u000f\u00d6)o\u00b1\u00b4>!\"\u0012s\u00ef\u0003+7\u0080Q\u009c\u00bb~Z\u001a(\u00e1=\u0006\u00be\u00c0\u00db3\u00aa>\u00e5\u00a6~\u00da\u00f3p$=\u00bc\u00c1\u00e4:m\u00a7\u00e9K\u00d2h\u00b8!=\u00d7\u0080\u0099,\u0000\u00e6\u0096C\u00d3\u00cci\ElytraReplace\u009d\u00dc\u00cc[u\u00c3\u00b5\u0005\u00ea\u0093~\u00dd\u00c2\u00f9\u0096\u00f7@\u00b7\u00f4\b\u0094\u0096\u0083iX\u00a5\u00db>\u00d3.\u00a5_\u00dc<\u00e9\\\u00c9_\u001e4u\u0081\u00c8\u00c4\u0005\u00b0\u00c1\u0002Rl$\"\u00b2\u0085\u00b3#\u00cd\u00b5\u00c5\u00fc\u00d1\u0087 j3\u0013\t\\\u00e1\u00c5\u00b6\u00f0\u0015\u00f2\u00b4h]P\u00df\\\u001e\u00f7m\u00a5\u00ad\u00f5\u009f3\u0016\u0011\u00a0\u00ad\u0081K9\u001d\u00b63".length();
                            var14_8 = 32;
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
                            var18_4[var16_5++] = BuffEffect.b(var19_10).intern();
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
                BuffEffect.c = var18_4;
                BuffEffect.e = new String[12];
                BuffEffect.k = new HashMap<K, V>(13);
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
                var6_13 = new long[14];
                var3_14 = 0;
                var4_15 = "\u00db\u00b2\u001d\u0010\u00be,\u001fT\u001f\u00b4\u0095\u00a9X39\u0016GYH\u009b\u00c3/\u00e6\u009b\u0011W\u00f5\u0098G\u0006\u00b9\u00d2\u00e1o\u0084\u0082\u001f0W\u008a\u00d4\u0006Y\u0093\u00bc(Rx\u0004\u00c3\u001a\u00d5*\u0017\u00c3\u00fd\u009d\u00bb\u00ba\u00c5<\u00b6\u00cd\u00b3\u00bf\u00d4\u008f\u00ba\u0099\u0093,\u00d4\u00dd&\u00c3\u0007\u00a1\u0004s1q\u00fe#\u00a0\u00c8\u00dd\u0011|\u00da$\u00f0\u00b4\u0093\u00a1\u00d8\u00ef";
                var5_16 = "\u00db\u00b2\u001d\u0010\u00be,\u001fT\u001f\u00b4\u0095\u00a9X39\u0016GYH\u009b\u00c3/\u00e6\u009b\u0011W\u00f5\u0098G\u0006\u00b9\u00d2\u00e1o\u0084\u0082\u001f0W\u008a\u00d4\u0006Y\u0093\u00bc(Rx\u0004\u00c3\u001a\u00d5*\u0017\u00c3\u00fd\u009d\u00bb\u00ba\u00c5<\u00b6\u00cd\u00b3\u00bf\u00d4\u008f\u00ba\u0099\u0093,\u00d4\u00dd&\u00c3\u0007\u00a1\u0004s1q\u00fe#\u00a0\u00c8\u00dd\u0011|\u00da$\u00f0\u00b4\u0093\u00a1\u00d8\u00ef".length();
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
                    var4_15 = "\u0092F\u0095)\u00a9\u00b1\u00d1\u0087]\u00e1c\u0006\u00f6\u001bJ\u00a7";
                    var5_16 = "\u0092F\u0095)\u00a9\u00b1\u00d1\u0087]\u00e1c\u0006\u00f6\u001bJ\u00a7".length();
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
        BuffEffect.g = var6_13;
        BuffEffect.i = new Integer[14];
        BuffEffect.d = new BuffEffect(var22Fixall);
        BuffEffect.S = new ArrayList<E>();
        BuffEffect.u = -1;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x123B;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BuffEffect", exception);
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
            BuffEffect.e[n11] = BuffEffect.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BuffEffect.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/BuffEffect" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1578;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/BuffEffect", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BuffEffect.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BuffEffect.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/BuffEffect" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BuffEffect.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BuffEffect.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

