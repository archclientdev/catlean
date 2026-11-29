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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.MatrixUtil;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.PolygonRenderPass;
import su.catlean.RotationUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder111;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class ThrowPetard
extends ModuleBase {
    @NotNull
    public static final ThrowPetard Q;
    private static float A;
    private static float d;
    private static float y;
    private static float t;
    private static float O;
    private static float C;
    private static float L;
    private static float c;
    private static float r;
    private static int M;
    private static final long b;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private ThrowPetard(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2768E26AEE4AL;
        long cfr_ignored_0 = 0x1A33DD31D89E8CF0L ^ l10;
        super(l11, "throw-petard", CategoryRegistry.g(), null, 4, null);
    }

    @Override
    public void n(long l10) {
        ClientPlayerEntity clientPlayerEntity;
        block2: {
            long l11;
            int n10;
            int n11;
            int n12;
            block3: {
                long l12 = l10;
                long l13 = l12 ^ 0x3D90515DE425L;
                n12 = (int)(l13 >>> 48);
                n11 = (int)(l13 << 16 >>> 32);
                n10 = (int)(l13 << 48 >>> 48);
                l11 = l12 ^ 0x5D8B83D8A190L;
                long l14 = l12 ^ 0x7F190925D143L;
                int n13 = (int)(l14 >>> 48);
                int n14 = (int)(l14 << 16 >>> 48);
                int n15 = (int)(l14 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-6717952057414120907L, (long)l10);
                try {
                    clientPlayerEntity = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).player;
                    if (callSite == null) break block2;
                    if (clientPlayerEntity != null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return;
            }
            M = 0;
            Mc.i((char)n12, n11, (short)n10).playSoundClient((double)A, (double)d + 0.5, (double)y, SoundEvents.ENTITY_TNT_PRIMED, SoundCategory.BLOCKS, 0.2f, 1.0f, false);
            A = (float)Mc.f((long)l11).getEyePos().x;
            d = (float)Mc.f((long)l11).getEyePos().y;
            y = (float)Mc.f((long)l11).getEyePos().z;
            L = (float)Mc.f((long)l11).getRotationVector().x;
            c = (float)Mc.f((long)l11).getRotationVector().y + 0.42f + (float)Mc.f((long)l11).getVelocity().y;
            clientPlayerEntity = Mc.f(l11);
        }
        r = (float)clientPlayerEntity.getRotationVector().z;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void T(PlayerUpdateEvent var1Fixall) {
        block43: {
            block42: {
                block41: {
                    block40: {
                        block38: {
                            block39: {
                                block37: {
                                    block35: {
                                        block34: {
                                            block36: {
                                                EnumHolder135 = var2_2 = ThrowPetard.b ^ 77646716441003L;
                                                Proxy = EnumHolder135 ^ 91539652125013L;
                                                var4_3 = (int)(Proxy >>> 32);
                                                var5_4 = (int)(Proxy << 32 >>> 40);
                                                var6_5 = (int)(Proxy << 56 >>> 56);
                                                ShaderManager = EnumHolder135 ^ 17957341796617L;
                                                var7_6 = (int)(ShaderManager >>> 32);
                                                var8_7 = (int)(ShaderManager << 32 >>> 48);
                                                var9_8 = (int)(ShaderManager << 48 >>> 48);
                                                Internal36 = EnumHolder135 ^ 27895492719014L;
                                                var10_9 = (int)(Internal36 >>> 48);
                                                var11_10 = (int)(Internal36 << 16 >>> 32);
                                                var12_11 = (int)(Internal36 << 48 >>> 48);
                                                var13_12 = EnumHolder135 ^ 133338306868243L;
                                                var15_13 = EnumHolder135 ^ 87696320944066L;
                                                var17_14 = EnumHolder135 ^ 125240770210265L;
                                                ThrowPetard.t = ThrowPetard.A;
                                                ThrowPetard.O = ThrowPetard.d;
                                                ThrowPetard.C = ThrowPetard.y;
                                                ThrowPetard.A += ThrowPetard.L;
                                                ThrowPetard.d += ThrowPetard.c;
                                                ThrowPetard.y += ThrowPetard.r;
                                                ThrowPetard.L *= 0.98f;
                                                ThrowPetard.c *= 0.98f;
                                                ThrowPetard.r *= 0.98f;
                                                var26_15 = "[Lsu.catlean.ModuleBase;@32fa809f";
                                                7959569683452113277L ^ var2_2;
                                                var19_16 = null;
                                                var20_17 = 28;
                                                var21_18 = false;
                                                var22_19 = null;
                                                var23_20 = false;
                                                var24_21 = new Vec3d((double)ThrowPetard.t, (double)ThrowPetard.O, (double)ThrowPetard.C);
                                                var25_22 = new Vec3d((double)ThrowPetard.A, (double)ThrowPetard.d, (double)ThrowPetard.y);
                                                var27_23 = CrystalDamageCalc.S(CrystalDamageCalc.O, var7_6, var25_22, var24_21, var23_20, var22_19, var21_18, (short)var8_7, var20_17, var9_8, var19_16);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (var26_15 == null || (ReflectionUtil156 = var27_23) == null) break block34;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder137 = ReflectionUtil156.equals((Object)HitResult.Type.MISS);
                                                            if (var26_15 == null) break block35;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (EnumHolder137) break block36;
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder137 = true;
                                                    break block35;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            EnumHolder137 = false;
                                            break block35;
                                        }
                                        EnumHolder137 = false;
                                    }
                                    try {
                                        v10 = EnumHolder137 == false;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                    var28_24 = v10;
                                    try {
                                        try {
                                            if (var26_15 == null) break block37;
                                            if (!var28_24) {
                                            }
                                            ** GOTO lbl154
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        ThrowPetard.A = ThrowPetard.t;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var26_15 == null || (v14 = var27_23) == null) break block38;
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                            v16 = v14.getBlockPos();
                                            v17 = v16;
                                            v14 = v16;
                                            if (var26_15 == null) break block39;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                        if (v17 == null) break block38;
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    v20 = v14.up();
                                    v17 = v20;
                                    v14 = v20;
                                }
                                catch (NumberFormatException v21) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (v17 == null) break block38;
                                v22 = v14.getY();
                                break block40;
                            }
                            catch (NumberFormatException v23) {
                                throw new NumberFormatException();
                            }
                        }
                        v22 = ThrowPetard.O;
                    }
                    try {
                        ThrowPetard.d = v22;
                        ThrowPetard.y = ThrowPetard.C;
                        ThrowPetard.L *= 0.81f;
                        ThrowPetard.r *= 0.81f;
                        if (var26_15 != null) break block41;
lbl154:
                        // WatermarkWidget sources

                        ThrowPetard.c -= 0.08f;
                    }
                    catch (NumberFormatException v24) {
                        throw new NumberFormatException();
                    }
                }
                var29_25 = ThrowPetard.M;
                ThrowPetard.M = var29_25 + 1;
                var29_25 = 3;
                var30_27 = 0;
                while (var30_27 < var29_25) {
                    var31_28 = var30_27++;
                    var32_29 = 0;
                    1706094119952252532L ^ var2_2;
                    RotationUtil.l.y(new MatrixUtil(EnumHolder111.STAR.A(), new Vec3d((double)ThrowPetard.A, (double)ThrowPetard.d + 0.5, (double)ThrowPetard.y), (float)(Math.random() * (double)50.0f), 0.2f, var15_13, 5, new Vec3d(Math.random() / (double)4.0f - (double)0.125f, Math.random() / (double)WatermarkWidget.0f, Math.random() / (double)4.0f - (double)0.125f), null, 0.0f, 0.0f, false, 960, null));
                    if (var26_15 != null) continue;
                }
                490448153984267408L ^ var2_2;
                1170388387154146329L ^ var2_2;
                var29_26 = (Math.toDegrees(Math.atan2((double)ThrowPetard.y - Mc.f(var13_12).getZ(), (double)ThrowPetard.A - Mc.f(var13_12).getX())) - (double)90 - (double)MovementEngine.v.V(var17_14)) % (double)360 + (double)180.0f;
                try {
                    try {
                        v25 /* !! */  = ThrowPetard.M;
                        if (var26_15 == null) break block42;
                        6419060390225592604L ^ var2_2;
                        if (v25 /* !! */  <= 100) break block43;
                    }
                    catch (NumberFormatException v26) {
                        throw new NumberFormatException();
                    }
                    this.l(var4_3, var5_4, (byte)var6_5);
                    Mc.i((char)var10_9, var11_10, (short)var12_11).playSoundClient((double)ThrowPetard.A, (double)ThrowPetard.d + 0.5, (double)ThrowPetard.y, (SoundEvent)SoundEvents.ENTITY_GENERIC_EXPLODE.value(), SoundCategory.BLOCKS, 0.2f, 1.0f, false);
                    v25 /* !! */  = (int)ThrowPetard.c("t", (int)2135, (long)(1324802550881949265L ^ var2_2));
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
            }
            var31_28 = v25 /* !! */ ;
            var32_29 = 0;
            while (var32_29 < var31_28) {
                var33_30 = var32_29++;
                var34_31 = false;
                1365766755260519155L ^ var2_2;
                6543280186575368258L ^ var2_2;
                RotationUtil.l.y(new MatrixUtil(EnumHolder111.STAR.A(), new Vec3d((double)ThrowPetard.A, (double)ThrowPetard.d + 0.5, (double)ThrowPetard.y), (float)(Math.random() * (double)50.0f), 0.5f, var15_13, 20, new Vec3d((Math.random() - 0.5) * (double)1.5f, Math.random(), (Math.random() - 0.5) * (double)1.5f), null, 0.0f, 0.0f, false, 960, null));
                8062011710000818292L ^ var2_2;
                6543280186575368258L ^ var2_2;
                RotationUtil.l.y(new MatrixUtil(EnumHolder111.FIRE_FLY.A(), new Vec3d((double)ThrowPetard.A, (double)ThrowPetard.d + 0.5, (double)ThrowPetard.y), (float)(Math.random() * (double)50.0f), 0.3f, var15_13, 20, new Vec3d((Math.random() - 0.5) * (double)1.5f, Math.random(), (Math.random() - 0.5) * (double)1.5f), null, 0.0f, 0.0f, false, 960, null));
                if (var26_15 != null) continue;
            }
        }
    }

    @Flow
    private final void W(Render3DEvent render3DEvent) {
        long l10;
        long l11 = l10 = b ^ 0x44F9AE7FA058L;
        long l12 = l11 ^ 0x59B0921B3533L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x744FAE577531L;
        long l14 = l11 ^ 0x344EB641AA70L;
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera();
        long cfr_ignored_0 = 0x6B050CCEF7696ADDL ^ l10;
        Intrinsics.checkNotNullExpressionValue(camera, "getMainCamera(...)");
        Camera camera2 = camera;
        float f10 = RenderUtil.E.i(t, A, RenderUtil.E.h(l14));
        float f11 = RenderUtil.E.i(O, d, RenderUtil.E.h(l14));
        float f12 = RenderUtil.E.i(C, y, RenderUtil.E.h(l14));
        render3DEvent.getStack().push();
        render3DEvent.getStack().translate((double)f10 - camera2.getCameraPos().x, (double)f11 - camera2.getCameraPos().y, (double)f12 - camera2.getCameraPos().z);
        this.L(render3DEvent.getStack(), l13, 0.0f, 0.0f, 0.0f);
        render3DEvent.getStack().pop();
    }

    public final void L(@NotNull MatrixStack matrices, long a10, float x10, float y10, float z10) {
        float f10;
        float f11;
        float f12;
        PolygonRenderPass ib2;
        Matrix4f matrix4f;
        long l10;
        long l11;
        int n10;
        int n11;
        int n12;
        block5: {
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            Object object;
            float f18;
            float f19;
            CallSite callSite;
            block4: {
                long l12 = a10 = b ^ a10;
                long l13 = l12 ^ 0x531C8B3604E0L;
                n12 = (int)(l13 >>> 32);
                n11 = (int)(l13 << 32 >>> 48);
                n10 = (int)(l13 << 48 >>> 48);
                l11 = l12 ^ 0x6D86587A3398L;
                long l14 = l12 ^ 0x7A14979E0760L;
                l10 = l12 ^ 0x651FBDBD446L;
                CallSite callSite2 = ReflectionInterop.a("A", (long)-3155309375870174010L, (long)a10);
                Intrinsics.checkNotNullParameter(matrices, (String)((Object)ThrowPetard.b("v", (int)16463, (long)(0x1E023670280F006FL ^ a10))));
                callSite = callSite2;
                Matrix4f matrix4f2 = matrices.peek().getPositionMatrix();
                Intrinsics.checkNotNullExpressionValue(matrix4f2, (String)((Object)ThrowPetard.b("v", (int)11666, (long)(0x34D8B7AF42AEEDB1L ^ a10))));
                matrix4f = matrix4f2;
                VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)ThrowPetard.b("v", (int)7027, (long)(0x28BC6545628EDB51L ^ a10))));
                ib2 = new PolygonRenderPass(vertexFormat, (int)ThrowPetard.c("t", (int)22959, (long)(0x4F404F5978BF64DFL ^ a10)), false, 4, l14, null);
                f19 = 0.12f;
                f12 = 0.5f;
                f18 = 0.2f;
                object = ThrowPetard.c("t", (int)20585, (long)(0x3A8340F450A1ED10L ^ a10));
                for (int i10 = 0; i10 < object; ++i10) {
                    float f20 = (float)(Math.PI * WatermarkWidget * (double)i10 / (double)object);
                    f11 = (float)(Math.PI * WatermarkWidget * (double)(i10 + 1) / (double)object);
                    f17 = x10 + (float)Math.cos(f20) * f19;
                    f16 = z10 + (float)Math.sin(f20) * f19;
                    f15 = x10 + (float)Math.cos(f11) * f19;
                    f14 = z10 + (float)Math.sin(f11) * f19;
                    if (callSite != null) {
                        f13 = f14;
                        Color color = Color.DARK_GRAY;
                        PolygonRenderPass ib3 = ib2.A(matrix4f, n12, f17, (char)n11, y10, n10, f16);
                        Intrinsics.checkNotNull(color);
                        ib3.N(color, l11);
                        ib2.A(matrix4f, n12, f17, (char)n11, y10 + f12, n10, f16).N(color, l11);
                        ib2.A(matrix4f, n12, f15, (char)n11, y10 + f12, n10, f13).N(color, l11);
                        ib2.A(matrix4f, n12, f15, (char)n11, y10, n10, f13).N(color, l11);
                        if (callSite != null) continue;
                        ReflectionInterop.a("A", (Object)new int[4], (long)-3150905912566278146L, (long)a10);
                        break;
                    }
                    break block4;
                }
                f14 = y10 + f12 / (float)WatermarkWidget - f18 / (float)WatermarkWidget;
            }
            float f21 = f14;
            for (int i11 = 0; i11 < object; ++i11) {
                f11 = (float)(Math.PI * WatermarkWidget * (double)i11 / (double)object);
                f17 = (float)(Math.PI * WatermarkWidget * (double)(i11 + 1) / (double)object);
                f16 = x10 + (float)Math.cos(f11) * (f19 + 0.01f);
                f15 = z10 + (float)Math.sin(f11) * (f19 + 0.01f);
                f13 = x10 + (float)Math.cos(f17) * (f19 + 0.01f);
                f10 = z10 + (float)Math.sin(f17) * (f19 + 0.01f);
                if (callSite != null) {
                    float f22 = f10;
                    PolygonRenderPass ib4 = ib2.A(matrix4f, n12, f16, (char)n11, f21, n10, f15);
                    Color color = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(color, (String)((Object)ThrowPetard.b("v", (int)31456, (long)(0x4C1763D16E033AC5L ^ a10))));
                    ib4.N(color, l11);
                    PolygonRenderPass ib5 = ib2.A(matrix4f, n12, f16, (char)n11, f21 + f18, n10, f15);
                    Color color2 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)ThrowPetard.b("v", (int)3872, (long)(0x518AFDBCE798CF04L ^ a10))));
                    ib5.N(color2, l11);
                    PolygonRenderPass ib6 = ib2.A(matrix4f, n12, f13, (char)n11, f21 + f18, n10, f22);
                    Color color3 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(color3, (String)((Object)ThrowPetard.b("v", (int)3872, (long)(0x518AFDBCE798CF04L ^ a10))));
                    ib6.N(color3, l11);
                    PolygonRenderPass ib7 = ib2.A(matrix4f, n12, f13, (char)n11, f21, n10, f22);
                    Color color4 = Color.WHITE;
                    Intrinsics.checkNotNullExpressionValue(color4, (String)((Object)ThrowPetard.b("v", (int)3872, (long)(0x518AFDBCE798CF04L ^ a10))));
                    ib7.N(color4, l11);
                    if (callSite != null) continue;
                }
                break block5;
            }
            f10 = 0.06f;
        }
        float f23 = f10;
        f11 = 0.03f;
        PolygonRenderPass ib8 = ib2.A(matrix4f, n12, x10 - f11, (char)n11, y10 + f12 + f23, n10, z10 - f11);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)ThrowPetard.b("v", (int)31509, (long)(0x67B879BC9C64BB32L ^ a10))));
        ib8.N(color, l11);
        PolygonRenderPass ib9 = ib2.A(matrix4f, n12, x10 - f11, (char)n11, y10 + f12, n10, z10 - f11);
        Color color5 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color5, (String)((Object)ThrowPetard.b("v", (int)3894, (long)(0x7682C7785D87CF17L ^ a10))));
        ib9.N(color5, l11);
        PolygonRenderPass ib10 = ib2.A(matrix4f, n12, x10 + f11, (char)n11, y10 + f12, n10, z10 + f11);
        Color color6 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color6, (String)((Object)ThrowPetard.b("v", (int)3894, (long)(0x7682C7785D87CF17L ^ a10))));
        ib10.N(color6, l11);
        PolygonRenderPass ib11 = ib2.A(matrix4f, n12, x10 + f11, (char)n11, y10 + f12 + f23, n10, z10 + f11);
        Color color7 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color7, (String)((Object)ThrowPetard.b("v", (int)3894, (long)(0x7682C7785D87CF17L ^ a10))));
        ib11.N(color7, l11);
        PolygonRenderPass.j(ib2, ShaderManager.S.b(), null, l10, null, matrices.peek().getPositionMatrix(), null, null, (int)ThrowPetard.c("t", (int)7262, (long)(0x6FF76E53236A124L ^ a10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ThrowPetard.b = KeyCombiner.a(4931541771084661978L, 7936840327556640799L, MethodHandles.lookup().lookupClass()).a(244311001167071L);
                        var20 = ThrowPetard.b ^ 68263001890758L;
                        var22Fixall = var20 ^ 87561458379504L;
                        ThrowPetard.g = new HashMap<K, V>(13);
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
                        var18_4 = new String[9];
                        var16_5 = 0;
                        var15_6 = "\u00d9)\b\u00e6\u0003\u00abB\u00f1x[u\u009c\u00fc?4+0\u00df\u00b6\u00e5\u00e5\u000ee\u00c9)O\u0001\u00dc\u00f1\u00c1E\u00c2\u0014\u0090\u0097*\u0086\u00ee\u0081\u00f5\u0010\u00f6\u0088{jT\u00c3\u00b0\u00e9\u008b\u0006K\u00ef\u00c2K\u00b4W\u00fc\u009e)\"\u00b0\u00cf\u001a2\u0010\u00e3\u00a3\u00e9?\u0099\u00d5\u0000O\u0097\u00a5\u0084\u00af\u00e37\u00ff\\\u0010\u0096\u0007Z\u007fL\u0085u)b\u00e8\u00c8f\f:\u00c25 \u00ae\u00f4\u00b8\u00e2\u008a\u00c9\u00f3\u0007\u00c6\u00e4F\u00a0 \u0006\u001ft\u0003\u00a1]\u00c8+\u00da\u008a\u00b4\u00a5\u00ffD2\u00ec\u0018g\u0019 \u0081\u009e\u00c2E\u00e4\u0098\u00c8D\u00b4\u00ae\u00fb\u0017?\u00d1\u00ac\u0084\u00e7\u0017l\\\u00e59+\u00f6P\u00c3\u00e5\u00d4\u00cd\u00fct\u00d9\u0010e\u001bflh.e{*\u0019v\u0097>\u00e6B\u00df";
                        var17_7 = "\u00d9)\b\u00e6\u0003\u00abB\u00f1x[u\u009c\u00fc?4+0\u00df\u00b6\u00e5\u00e5\u000ee\u00c9)O\u0001\u00dc\u00f1\u00c1E\u00c2\u0014\u0090\u0097*\u0086\u00ee\u0081\u00f5\u0010\u00f6\u0088{jT\u00c3\u00b0\u00e9\u008b\u0006K\u00ef\u00c2K\u00b4W\u00fc\u009e)\"\u00b0\u00cf\u001a2\u0010\u00e3\u00a3\u00e9?\u0099\u00d5\u0000O\u0097\u00a5\u0084\u00af\u00e37\u00ff\\\u0010\u0096\u0007Z\u007fL\u0085u)b\u00e8\u00c8f\f:\u00c25 \u00ae\u00f4\u00b8\u00e2\u008a\u00c9\u00f3\u0007\u00c6\u00e4F\u00a0 \u0006\u001ft\u0003\u00a1]\u00c8+\u00da\u008a\u00b4\u00a5\u00ffD2\u00ec\u0018g\u0019 \u0081\u009e\u00c2E\u00e4\u0098\u00c8D\u00b4\u00ae\u00fb\u0017?\u00d1\u00ac\u0084\u00e7\u0017l\\\u00e59+\u00f6P\u00c3\u00e5\u00d4\u00cd\u00fct\u00d9\u0010e\u001bflh.e{*\u0019v\u0097>\u00e6B\u00df".length();
                        var14_8 = 16;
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
                            var18_4[var16_5++] = ThrowPetard.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u00cdC(\u00ae\u00ed\u008a9\u0084\u00abM'\u00fcQ\u00fbb\u007f\u0006\u0016\u000e\u0087\u00df\u00d15\u00c3+\u00cf\u008b\u00db\u00f6\u00b1\u00b5i \u00e0\u00a2\u00f1\u00a2\u00feZI\u00d4\u00d0\u00fb\u00f7\u001c\u001b\u00e3\u00f3\u00e5\u00d8\u00bc<\u00bb\u00fa\u00deB\u0002\u00c0\u00bbN\u00df\u001f\u00f8\t\u000e";
                            var17_7 = "\u00cdC(\u00ae\u00ed\u008a9\u0084\u00abM'\u00fcQ\u00fbb\u007f\u0006\u0016\u000e\u0087\u00df\u00d15\u00c3+\u00cf\u008b\u00db\u00f6\u00b1\u00b5i \u00e0\u00a2\u00f1\u00a2\u00feZI\u00d4\u00d0\u00fb\u00f7\u001c\u001b\u00e3\u00f3\u00e5\u00d8\u00bc<\u00bb\u00fa\u00deB\u0002\u00c0\u00bbN\u00df\u001f\u00f8\t\u000e".length();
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
                            var18_4[var16_5++] = ThrowPetard.b(var19_10).intern();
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
                ThrowPetard.e = var18_4;
                ThrowPetard.f = new String[9];
                ThrowPetard.l = new HashMap<K, V>(13);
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
                var6_13 = new long[12];
                var3_14 = 0;
                var4_15 = "\u0091\u008b\u00fa\u00a7\u0089\u00d2C\u00a8\u00e0\u008f\u0087x\u00ffB\u00cc\u00f3\u000f\u00ab\u0002\u00c10\u00ad&\u00a9R\u00ba\u0097zn\u0084,\u009a\u0082\u00d3pH \u00c6\u00b9\u001e\u00ce\u009a:a\u00be\u0012\u008a=\u001b\u00d5l1\u00ad\u001b\u00b9N\u00032\"\u00f0\u00b8f\u00cbM.\u00e3\u00ae\u008a\u00b8\u00edz\u0084X6\u00de\u0017&-L\u00f1";
                var5_16 = "\u0091\u008b\u00fa\u00a7\u0089\u00d2C\u00a8\u00e0\u008f\u0087x\u00ffB\u00cc\u00f3\u000f\u00ab\u0002\u00c10\u00ad&\u00a9R\u00ba\u0097zn\u0084,\u009a\u0082\u00d3pH \u00c6\u00b9\u001e\u00ce\u009a:a\u00be\u0012\u008a=\u001b\u00d5l1\u00ad\u001b\u00b9N\u00032\"\u00f0\u00b8f\u00cbM.\u00e3\u00ae\u008a\u00b8\u00edz\u0084X6\u00de\u0017&-L\u00f1".length();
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
                    var4_15 = "a\u00ff\u0012\u00c9\u0080s1\u0087\u00e7\u00ee4N\u00b1\u0000\u00c1n";
                    var5_16 = "a\u00ff\u0012\u00c9\u0080s1\u0087\u00e7\u00ee4N\u00b1\u0000\u00c1n".length();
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
        ThrowPetard.i = var6_13;
        ThrowPetard.k = new Integer[12];
        ThrowPetard.Q = new ThrowPetard(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x154E;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ThrowPetard", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            ThrowPetard.f[n11] = ThrowPetard.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ThrowPetard.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ThrowPetard" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x681A;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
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
                throw new RuntimeException("su/catlean/ThrowPetard", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ThrowPetard.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ThrowPetard.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ThrowPetard" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ThrowPetard.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ThrowPetard.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

