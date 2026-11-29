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
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.GofraState;
import su.catlean.EnumHolder62;
import su.catlean.KeyCombiner;
import su.catlean.HandChams;
import su.catlean.mixins.accessors.GameRendererAccessor;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class RenderUtil09 {
    @Nullable
    private WindowFramebuffer B;
    @Nullable
    private WindowFramebuffer l;
    private boolean r;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @Nullable
    public final WindowFramebuffer G() {
        return this.B;
    }

    public final void U(@Nullable WindowFramebuffer windowFramebuffer) {
        this.B = windowFramebuffer;
    }

    @Nullable
    public final WindowFramebuffer g() {
        return this.l;
    }

    public final void Z(@Nullable WindowFramebuffer windowFramebuffer) {
        this.l = windowFramebuffer;
    }

    public final boolean z() {
        return this.r;
    }

    public final void a(boolean bl2) {
        this.r = bl2;
    }

    public final void J(@NotNull MatrixStack stack, boolean crystals, int vDistance, int hDistance, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x8EB1992AA10L;
        long l12 = l10 ^ 0x440A26A81253L;
        Intrinsics.checkNotNullParameter(stack, (String)((Object)RenderUtil09.a("c", (int)9318, (long)(0x7F54EBAD79455599L ^ a10))));
        this.r = true;
        this.H(l12);
        this.x(stack, l11, crystals, vDistance, hDistance);
        this.r = false;
    }

    public final void D(@NotNull EnumHolder62 mode, @NotNull Color color, boolean glass, boolean borders, float radiusValue, float distanceValue, float glowAlphaValue, float lineWidthValue, int colorModev, @NotNull Color color1v, @NotNull Color color2v, int glowQualityV, float glowRadiusV, float glowAlphaMultV, long a10, float fillAlphaMultV, float saturationV, float brightnessV, float alpha) {
        block10: {
            block11: {
                RenderUtil09 xh2;
                int n10;
                int n11;
                int n12;
                block12: {
                    block9: {
                        WindowFramebuffer windowFramebuffer;
                        block8: {
                            long l10 = (a10 = a ^ a10) ^ 0x721EAB9A709CL;
                            n12 = (int)(l10 >>> 32);
                            n11 = (int)(l10 << 32 >>> 48);
                            n10 = (int)(l10 << 48 >>> 48);
                            Intrinsics.checkNotNullParameter((Object)mode, (String)((Object)RenderUtil09.a("c", (int)24578, (long)(0x6FCD684157DA9B42L ^ a10))));
                            Intrinsics.checkNotNullParameter(color, (String)((Object)RenderUtil09.a("c", (int)31177, (long)(0x15DF327AFB258286L ^ a10))));
                            CallSite callSite = ReflectionInterop.a("A", (long)2243121797992505085L, (long)a10);
                            Intrinsics.checkNotNullParameter(color1v, (String)((Object)RenderUtil09.a("c", (int)27007, (long)(0x2B49DA454EFB923EL ^ a10))));
                            CallSite callSite2 = callSite;
                            try {
                                try {
                                    try {
                                        Intrinsics.checkNotNullParameter(color2v, (String)((Object)RenderUtil09.a("c", (int)15967, (long)(0x4928FFC2B9D2C518L ^ a10))));
                                        windowFramebuffer = this.B;
                                        if (callSite2 == null) break block8;
                                        if (windowFramebuffer == null) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    if (a10 <= 0L) break block10;
                                    xh2 = this;
                                    if (callSite2 == null) break block11;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                                windowFramebuffer = xh2.l;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                        }
                        if (windowFramebuffer != null) break block12;
                    }
                    return;
                }
                this.r = true;
                WindowFramebuffer windowFramebuffer = this.B;
                Intrinsics.checkNotNull(windowFramebuffer);
                WindowFramebuffer windowFramebuffer2 = this.l;
                Intrinsics.checkNotNull(windowFramebuffer2);
                float f10 = alpha;
                float f11 = brightnessV;
                float f12 = saturationV;
                float f13 = fillAlphaMultV;
                float f14 = glowAlphaMultV;
                float f15 = glowRadiusV;
                int n13 = glowQualityV;
                Color color2 = color2v;
                Color color3 = color1v;
                int n14 = colorModev;
                float f16 = lineWidthValue;
                float f17 = glowAlphaValue;
                float f18 = distanceValue;
                float f19 = radiusValue;
                boolean bl2 = borders;
                boolean bl3 = glass;
                WindowFramebuffer windowFramebuffer3 = windowFramebuffer2;
                WindowFramebuffer windowFramebuffer4 = windowFramebuffer;
                HandChams.c.G(mode, color, n12, windowFramebuffer4, n11, windowFramebuffer3, bl3, bl2, f19, f18, f17, f16, n14, (short)n10, color3, color2, n13, f15, f14, f13, f12, f11, f10);
                xh2 = this;
            }
            xh2.r = false;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void H(long var1Fixall) {
        block31: {
            block30: {
                block28: {
                    block29: {
                        block27: {
                            block26: {
                                block24: {
                                    block25: {
                                        EnumHolder135 = (var1Fixall = RenderUtil09.a ^ var1Fixall) ^ 137092578842869L;
                                        var3_2 = (int)(EnumHolder135 >>> 48);
                                        var4_3 = (int)(EnumHolder135 << 16 >>> 48);
                                        var5_4 = (int)(EnumHolder135 << 32 >>> 32);
                                        var6_5 = ReflectionInterop.a("A", (long)-1465797299301799308L, (long)var1Fixall);
                                        try {
                                            try {
                                                Proxy = this.B;
                                                if (var6_5 == null) break block24;
                                                if (Proxy != null) break block25;
                                            }
                                            catch (NumberFormatException ShaderManager) {
                                                throw new Exception();
                                            }
                                            this.B = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new Exception();
                                        }
                                    }
                                    Proxy = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                                }
                                try {
                                    try {
                                        ReflectionUtil156 = Proxy.textureWidth;
                                        EnumHolder136 = this.B;
                                        Intrinsics.checkNotNull(EnumHolder136);
                                        EnumHolder137 = EnumHolder136.textureWidth;
                                        if (var1Fixall <= 0L || var6_5 == null) break block26;
                                        if (ReflectionUtil156 == EnumHolder137) {
                                        }
                                        ** GOTO lbl53
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw new Exception();
                                    }
                                    ReflectionUtil156 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                                    RenderUtil08 = this.B;
                                    Intrinsics.checkNotNull(RenderUtil08);
                                    EnumHolder137 = RenderUtil08.textureHeight;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new Exception();
                                }
                            }
                            try {
                                if (ReflectionUtil156 == EnumHolder137) break block27;
lbl53:
                                // WatermarkWidget sources

                                v10 = this.B;
                                Intrinsics.checkNotNull(v10);
                                v10.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                            }
                            catch (NumberFormatException v11) {
                                throw new Exception();
                            }
                        }
                        try {
                            try {
                                v12 = RenderSystem.getDevice().createCommandEncoder();
                                v13 = this.B;
                                Intrinsics.checkNotNull(v13);
                                v14 = v13.getColorAttachment();
                                Intrinsics.checkNotNull(v14);
                                v15 = this.B;
                                Intrinsics.checkNotNull(v15);
                                v16 = v15.getDepthAttachment();
                                Intrinsics.checkNotNull(v16);
                                v12.clearColorAndDepthTextures(v14, 0, v16, 1.0);
                                v17 = this.l;
                                if (var1Fixall < 0L || var6_5 == null) break block28;
                                if (v17 != null) break block29;
                            }
                            catch (NumberFormatException v18) {
                                throw new Exception();
                            }
                            this.l = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                        }
                        catch (NumberFormatException v19) {
                            throw new Exception();
                        }
                    }
                    v17 = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                }
                try {
                    try {
                        v20 = v17.textureWidth;
                        v21 = this.l;
                        Intrinsics.checkNotNull(v21);
                        v22 = v21.textureWidth;
                        if (var1Fixall < 0L || var6_5 == null) break block30;
                        if (v20 == v22) {
                        }
                        ** GOTO lbl117
                    }
                    catch (NumberFormatException v23) {
                        throw new Exception();
                    }
                    v20 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                    v24 = this.l;
                    Intrinsics.checkNotNull(v24);
                    v22 = v24.textureHeight;
                }
                catch (NumberFormatException v25) {
                    throw new Exception();
                }
            }
            try {
                if (v20 == v22) break block31;
lbl117:
                // WatermarkWidget sources

                v26 = this.l;
                Intrinsics.checkNotNull(v26);
                v26.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
            }
            catch (NumberFormatException v27) {
                throw new Exception();
            }
        }
        v28 = RenderSystem.getDevice().createCommandEncoder();
        v29 = this.l;
        Intrinsics.checkNotNull(v29);
        v30 = v29.getColorAttachment();
        Intrinsics.checkNotNull(v30);
        v31 = this.l;
        Intrinsics.checkNotNull(v31);
        v32 = v31.getDepthAttachment();
        Intrinsics.checkNotNull(v32);
        v28.clearColorAndDepthTextures(v30, 0, v32, 1.0);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void x(MatrixStack var1Fixall, long var2_2, boolean var4_3, int var5_4, int var6_5) {
        block40: {
            block41: {
                block36: {
                    EnumHolder135 = var2_2 = RenderUtil09.a ^ var2_2;
                    var7_6 = EnumHolder135 ^ 27618781251514L;
                    Proxy = EnumHolder135 ^ 126200050882000L;
                    var9_7 = (int)(Proxy >>> 48);
                    var10_8 = (int)(Proxy << 16 >>> 32);
                    var11_9 = (int)(Proxy << 48 >>> 48);
                    ShaderManager = EnumHolder135 ^ 53113265070262L;
                    var12_10 = (int)(ShaderManager >>> 48);
                    var13_11 = (int)(ShaderManager << 16 >>> 48);
                    var14_12 = (int)(ShaderManager << 32 >>> 32);
                    Internal36 = Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera();
                    Intrinsics.checkNotNullExpressionValue(Internal36, (String)RenderUtil09.a("c", (int)32386, (long)(3184829908949846283L ^ var2_2)));
                    var16_13 = Internal36;
                    var17_14 = ProjectionUtil.A.s(var7_6);
                    ReflectionUtil156 = Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).options.getEntityShadows().getValue();
                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)RenderUtil09.a("c", (int)9329, (long)(7665186474772599792L ^ var2_2)));
                    var19_15 = (Boolean)ReflectionUtil156;
                    EnumHolder136 = ReflectionInterop.a("A", (long)6046995087573455415L, (long)var2_2);
                    Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).options.getEntityShadows().setValue((Object)false);
                    var15_16 = EnumHolder136;
                    GofraState.INSTANCE.setModifyBuffer(true);
                    RenderSystem.backupProjectionMatrix();
                    EnumHolder137 = Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer;
                    Intrinsics.checkNotNull(EnumHolder137, (String)RenderUtil09.a("c", (int)23564, (long)(32990350485121932L ^ var2_2)));
                    RenderSystem.setProjectionMatrix((GpuBufferSlice)((GameRendererAccessor)EnumHolder137).getLevelProjectionMatrixBuffer().set(ProjectionUtil.A.V()), (ProjectionType)RenderSystem.getProjectionType());
                    ReflectionUtil157 = Mc.i((char)var9_7, var10_8, (short)var11_9).getEntities();
                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)RenderUtil09.a("c", (int)9168, (long)(2559677037153162326L ^ var2_2)));
                    var21_17 = ReflectionUtil157;
                    var22_18 = false;
                    var23_20 = var21_17;
                    var24_21 = new ArrayList<E>();
                    var25_23 = false;
                    var26_24 = var23_20.iterator();
                    block28: while (var26_24.hasNext()) {
                        RenderUtil08 = var26_24;
                        if (var2_2 > 0L) {
                            if (var15_16 == null) break block36;
                            RenderUtil08 = RenderUtil08.next();
                        }
                        do {
                            block39: {
                                block38: {
                                    block37: {
                                        var27_26 = RenderUtil08;
                                        var28_27 = (Entity)var27_26;
                                        var29_29 = false;
                                        cfr_temp_0 = Math.hypot(var16_13.getCameraPos().x - var28_27.getX(), var16_13.getCameraPos().z - var28_27.getZ()) - (double)var6_5;
                                        ItemUtil10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        v10 = var15_16;
                                        if (var2_2 <= 0L) ** GOTO lbl71
                                        if (v10 == null) break block37;
                                        try {
                                            block51: {
                                                if (ItemUtil10 >= 0) break block38;
                                                break block51;
                                                catch (Exception v11) {
                                                    throw new Exception();
                                                }
                                            }
                                            cfr_tempFixall = Math.abs(var16_13.getCameraPos().y - var28_27.getY()) - (double)var5_4;
                                            ItemUtil10 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                        }
                                        catch (Exception v12) {
                                            throw new Exception();
                                        }
                                    }
                                    try {
                                        v10 = var15_16;
lbl71:
                                        // WatermarkWidget sources

                                        if (v10 == null) break block39;
                                        if (ItemUtil10 >= 0) break block38;
                                    }
                                    catch (Exception v13) {
                                        throw new Exception();
                                    }
                                    ItemUtil10 = (double)true;
                                    break block39;
                                }
                                ItemUtil10 = (double)false;
                            }
                            if (ItemUtil10 == false) continue block28;
                            var24_21.add(var27_26);
                            if (var15_16 != null) continue block28;
                            RenderUtil08 = (List)var24_21;
                        } while (var2_2 <= 0L);
                    }
                    v14 = RenderUtil08.iterator();
                }
                var20_30 = v14;
                block30: while (true) {
                    v15 = var20_30.hasNext();
                    while (v15) {
                        block50: {
                            block48: {
                                block49: {
                                    block46: {
                                        block47: {
                                            block56: {
                                                block44: {
                                                    block45: {
                                                        block54: {
                                                            block42: {
                                                                block43: {
                                                                    block52: {
                                                                        v16 = var20_30.next();
                                                                        Intrinsics.checkNotNullExpressionValue(v16, (String)RenderUtil09.a("c", (int)21220, (long)(8768745299118253420L ^ var2_2)));
                                                                        var21_17 = (Entity)v16;
                                                                        if (var2_2 <= 0L) break block40;
                                                                        v17 = Mc.H((short)var12_10, (short)var13_11, var14_12);
                                                                        if (var15_16 == null) break block41;
                                                                        v15 = v17.getEntityRenderDispatcher().shouldRender((Entity)var21_17, ProjectionUtil.A.p(), var16_13.getCameraPos().x, var16_13.getCameraPos().y, var16_13.getCameraPos().z);
                                                                        v18 = var15_16;
                                                                        if (var2_2 <= 0L) ** GOTO lbl133
                                                                        if (v18 == null) break block42;
                                                                        break block52;
                                                                        catch (Exception v19) {
                                                                            throw new Exception();
                                                                        }
                                                                    }
                                                                    try {
                                                                        block53: {
                                                                            if (v15) break block43;
                                                                            break block53;
                                                                            catch (Exception v20) {
                                                                                throw new Exception();
                                                                            }
                                                                        }
                                                                        if (var15_16 != null) continue block30;
                                                                    }
                                                                    catch (Exception v21) {
                                                                        throw new Exception();
                                                                    }
                                                                }
                                                                v15 = Intrinsics.areEqual(var21_17, Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).player);
                                                            }
                                                            v18 = var15_16;
lbl133:
                                                            // WatermarkWidget sources

                                                            if (v18 == null) break block44;
                                                            if (!v15) break block45;
                                                            break block54;
                                                            catch (Exception v22) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        try {
                                                            block55: {
                                                                v15 = Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).options.getPerspective().isFirstPerson();
                                                                v23 = var15_16;
                                                                if (var2_2 < 0L) ** GOTO lbl164
                                                                if (v23 == null) break block44;
                                                                break block55;
                                                                catch (Exception v24) {
                                                                    throw new Exception();
                                                                }
                                                            }
                                                            if (v15) continue block30;
                                                        }
                                                        catch (Exception v25) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    v15 = var21_17 instanceof PlayerEntity;
                                                }
                                                v23 = var15_16;
lbl164:
                                                // WatermarkWidget sources

                                                if (v23 == null) break block46;
                                                if (v15) break block47;
                                                break block56;
                                                catch (Exception v26) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block57: {
                                                    v15 = var4_3;
                                                    v27 = var15_16;
                                                    if (var2_2 < 0L) ** GOTO lbl195
                                                    if (v27 == null) break block46;
                                                    break block57;
                                                    catch (Exception v28) {
                                                        throw new Exception();
                                                    }
                                                }
                                                if (!v15) continue block30;
                                            }
                                            catch (Exception v29) {
                                                throw new Exception();
                                            }
                                        }
                                        v15 = var21_17 instanceof EndCrystalEntity;
                                    }
                                    try {
                                        v27 = var15_16;
lbl195:
                                        // WatermarkWidget sources

                                        if (var2_2 <= 0L) break block48;
                                        if (v27 == null) break block49;
                                        if (v15) break block50;
                                    }
                                    catch (Exception v30) {
                                        throw new Exception();
                                    }
                                    v15 = var4_3;
                                }
                                v27 = var15_16;
                            }
                            if (v27 == null) continue;
                            if (v15) continue block30;
                        }
                        var22_19 = MathHelper.lerp((double)var17_14, (double)var21_17.lastRenderX, (double)var21_17.getX()) - var16_13.getCameraPos().x;
                        var24_22 = MathHelper.lerp((double)var17_14, (double)var21_17.lastRenderY, (double)var21_17.getY()) - var16_13.getCameraPos().y;
                        var26_25 = MathHelper.lerp((double)var17_14, (double)var21_17.lastRenderZ, (double)var21_17.getZ()) - var16_13.getCameraPos().z;
                        var28_28 = var21_17.isInvisible();
                        var29_29 = var21_17.isGlowingLocal();
                        var21_17.setInvisible(false);
                        var21_17.setGlowing(false);
                        try {
                            Intrinsics.checkNotNullExpressionValue(Mc.H((short)var12_10, (short)var13_11, var14_12).getEntityRenderDispatcher().getRenderer((Entity)var21_17).getAndUpdateRenderState((Entity)var21_17, ProjectionUtil.A.s(var7_6)), (String)RenderUtil09.a("c", (int)13381, (long)(6611711487122015174L ^ var2_2)));
                            var30_31.outlineColor = 0;
                            v31 = Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer;
                            Intrinsics.checkNotNull(v31, (String)RenderUtil09.a("c", (int)3343, (long)(1314202313659923080L ^ var2_2)));
                            Intrinsics.checkNotNullExpressionValue(((GameRendererAccessor)v31).getLevelRenderState().cameraRenderState, (String)RenderUtil09.a("c", (int)9823, (long)(2371199976604078557L ^ var2_2)));
                            Mc.H((short)var12_10, (short)var13_11, var14_12).getEntityRenderDispatcher().render(var30_31, var31_33, var22_19, var24_22, var26_25, var1Fixall, (OrderedRenderCommandQueue)Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getEntityRenderCommandQueue());
                        }
                        catch (Exception var30_32) {
                            // empty catch block
                        }
                        var21_17.setInvisible(var28_28);
                        var21_17.setGlowing(var29_29);
                        if (var15_16 == null) break block30;
                        continue block30;
                    }
                    break;
                }
                Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getEntityRenderDispatcher().render();
                Mc.H((short)var12_10, (short)var13_11, var14_12).getBufferBuilders().getEntityVertexConsumers().draw();
                Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getEntityRenderCommandQueue().clear();
                GofraState.INSTANCE.setModifyBuffer(false);
                if (var2_2 <= 0L) break block40;
                v17 = Mc.H((short)var12_10, (short)var13_11, var14_12);
            }
            v17.options.getEntityShadows().setValue((Object)var19_15);
            RenderSystem.restoreProjectionMatrix();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                RenderUtil09.a = KeyCombiner.a(5827598964783240908L, 1573976288478786083L, MethodHandles.lookup().lookupClass()).a(216312544685103L);
                RenderUtil09.d = new HashMap<K, V>(13);
                var0 = RenderUtil09.a ^ 7995609109880L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[13];
                var7_4 = 0;
                var6_5 = "\u009eS'\u00f5V\u00a3\u00a4\u00f6\t@e/yN\u0098ePV-\u0000-!C\u00ff\u000e\u00e6\u00a7\u0099K\u00ea\u00f1l\u0098\u008c\u00a5\t6V\u008a\u008c)\u00cc2|\u00d9\u00e2u\u00e7{\u00a2u/>\u0096\u0083\u00a0\u0010X%\u00e1\u00e7\u00f87\u00d00\u00a91\t\u000e\u00d61\\F\u001e\u00ce\u001a\u00c9\u0080C\u001b>ql\u0098\u0003\u00f7\u00d5'GU#4kK\u007f\u00e1\u00e7\u00da\u00e1I\u00fa\u00ee\u0090#8\b\u00c1e\u00136\u00b0\u00830\u0019\u00fd\u00ed\u0081Ri)V\u00c0n\u00e3c\u00be\u0087\u00a0j\u00a7\u0092\u0007<\u00b6\u00ceB0k\u00c2\u000e\u00bd\u00d9\u001e\u008b\u00b6\u00cf\u00a0o_\u00e7\u00a852n\u00ec\u0088/\u008f?\u0084\u00e6Lp8\u0001\u0083\u00ad\u00ce;!\u0086XP\u0091A\u000ey\u001a\u00f2x\u00a5F\u0002\u0004\u000f(Ec\u00b6\u00b39\u00c6\u00d1>\u00bd\u0091%\u001f\u0011\u00a8E\u00f2'\u0087\u00f5\u00fc\u00ab\u009f#\u00b9\u00fc6\u00b2O\u00a3\u00f3\u00e2\u00banp\u00ec\u00c7\u00a4\u001d\u00bb)(>!\u0087\u00b4\u0081ej\u00bc\u00a6\u0003\u0083\u00b4\u00a0\u00b1\u00cc\n\u00e1V\u00e3>R\u0083\u00d2\u00d6\u00bb\u009bKhb\u00d1R\u00d9\u00a0\u00d33\u00b3\u00f2y\u00e2*\u0010$\u008d\u00c4]\u00e73\u000ft\n\u0084\u0005om\u00ca\u0099\u0014\u0010p\u00e5:\u00f4\u00b3\u00ac\u0085\u00e7\u00b8\u00ad\u0082T\u009bqc\u0080\u0088\u00b6M\u00e9\u00ac\u0017\u00ac\u008c\u0016\u00c8~e\u00aa)K2\u0084qb\u00fa\u001b\f\b\u0095\u0002\u00bc\u00ad\u00e5\u009du\u00ef\u00a4)a\u008at\u00ae0Y\u0092\u0006\u00cd\u00c5\u00a5pe\u00a8n\u0012\u00b6\u0018\u001f$\u0019\u00da\u0001\u00b0\u00d4O\u00dbc:{\u00adxa\u00a3\u00a0\u00c9v\bY\u00b7\u0001W\u00ee\u0003\u00fc\u0086\u0093\u00e1\t\u001a\u00f1\u0017|\u00f36\u000e\u0001\u001f\u000b\u00d3\u00035{\u00df\u00dc\u00c0\u00df\u00a2^\u00ab\u00e3d\u0001\u00f5\"\u00b7\u0085g\u008cx\ti4\u00b4\u00c0\u00a2\u0083\u0083\u00a6\u00b42\u00bf\u00ae\u00be\u00e1\u00a0!\u00a8\u00c7\u000b\u00f6k\u00db.0d\u00bcJ2\u008e\u00c2\u0011\u0097\u00b3\u00b8\u0081\u008dI\u009fw\u00b6\u00e9\u00b1\u00c0\u00d2\u00f1,[\u00bf\u00ce\u00bd\u00e7-\u00f9\u0097\u00d93\u0002ML5\u00d8l\u0006\u00ff^zx\u00e7\u00e9\u00e9Q\u007f(\u00ad#\u00872\u0012I\u00cf`?\b\u00d5\u00d6bhY\u00a3\u00b4\u00d1;vpv\u0095\u00c1r{\r^\u00df\u00ebp\u0016Ef\u00f4\u00bd|\u0005F\u001d \u00adG\u00a26\u000f\u000e\u00c0P\u00aab\u00ac\u00b7 \u0096\u00bey5\u00bdOK\u00eb)\u00b6(\u00df\u00f8\u00d9\u00a2\u00d5k\u00b6\u00ed\u0010R\u001c\u00e8*\u00f7t\u00b66\u00d3#M=\u00e7\u00a8\u00b3\u00ec";
                var8_6 = "\u009eS'\u00f5V\u00a3\u00a4\u00f6\t@e/yN\u0098ePV-\u0000-!C\u00ff\u000e\u00e6\u00a7\u0099K\u00ea\u00f1l\u0098\u008c\u00a5\t6V\u008a\u008c)\u00cc2|\u00d9\u00e2u\u00e7{\u00a2u/>\u0096\u0083\u00a0\u0010X%\u00e1\u00e7\u00f87\u00d00\u00a91\t\u000e\u00d61\\F\u001e\u00ce\u001a\u00c9\u0080C\u001b>ql\u0098\u0003\u00f7\u00d5'GU#4kK\u007f\u00e1\u00e7\u00da\u00e1I\u00fa\u00ee\u0090#8\b\u00c1e\u00136\u00b0\u00830\u0019\u00fd\u00ed\u0081Ri)V\u00c0n\u00e3c\u00be\u0087\u00a0j\u00a7\u0092\u0007<\u00b6\u00ceB0k\u00c2\u000e\u00bd\u00d9\u001e\u008b\u00b6\u00cf\u00a0o_\u00e7\u00a852n\u00ec\u0088/\u008f?\u0084\u00e6Lp8\u0001\u0083\u00ad\u00ce;!\u0086XP\u0091A\u000ey\u001a\u00f2x\u00a5F\u0002\u0004\u000f(Ec\u00b6\u00b39\u00c6\u00d1>\u00bd\u0091%\u001f\u0011\u00a8E\u00f2'\u0087\u00f5\u00fc\u00ab\u009f#\u00b9\u00fc6\u00b2O\u00a3\u00f3\u00e2\u00banp\u00ec\u00c7\u00a4\u001d\u00bb)(>!\u0087\u00b4\u0081ej\u00bc\u00a6\u0003\u0083\u00b4\u00a0\u00b1\u00cc\n\u00e1V\u00e3>R\u0083\u00d2\u00d6\u00bb\u009bKhb\u00d1R\u00d9\u00a0\u00d33\u00b3\u00f2y\u00e2*\u0010$\u008d\u00c4]\u00e73\u000ft\n\u0084\u0005om\u00ca\u0099\u0014\u0010p\u00e5:\u00f4\u00b3\u00ac\u0085\u00e7\u00b8\u00ad\u0082T\u009bqc\u0080\u0088\u00b6M\u00e9\u00ac\u0017\u00ac\u008c\u0016\u00c8~e\u00aa)K2\u0084qb\u00fa\u001b\f\b\u0095\u0002\u00bc\u00ad\u00e5\u009du\u00ef\u00a4)a\u008at\u00ae0Y\u0092\u0006\u00cd\u00c5\u00a5pe\u00a8n\u0012\u00b6\u0018\u001f$\u0019\u00da\u0001\u00b0\u00d4O\u00dbc:{\u00adxa\u00a3\u00a0\u00c9v\bY\u00b7\u0001W\u00ee\u0003\u00fc\u0086\u0093\u00e1\t\u001a\u00f1\u0017|\u00f36\u000e\u0001\u001f\u000b\u00d3\u00035{\u00df\u00dc\u00c0\u00df\u00a2^\u00ab\u00e3d\u0001\u00f5\"\u00b7\u0085g\u008cx\ti4\u00b4\u00c0\u00a2\u0083\u0083\u00a6\u00b42\u00bf\u00ae\u00be\u00e1\u00a0!\u00a8\u00c7\u000b\u00f6k\u00db.0d\u00bcJ2\u008e\u00c2\u0011\u0097\u00b3\u00b8\u0081\u008dI\u009fw\u00b6\u00e9\u00b1\u00c0\u00d2\u00f1,[\u00bf\u00ce\u00bd\u00e7-\u00f9\u0097\u00d93\u0002ML5\u00d8l\u0006\u00ff^zx\u00e7\u00e9\u00e9Q\u007f(\u00ad#\u00872\u0012I\u00cf`?\b\u00d5\u00d6bhY\u00a3\u00b4\u00d1;vpv\u0095\u00c1r{\r^\u00df\u00ebp\u0016Ef\u00f4\u00bd|\u0005F\u001d \u00adG\u00a26\u000f\u000e\u00c0P\u00aab\u00ac\u00b7 \u0096\u00bey5\u00bdOK\u00eb)\u00b6(\u00df\u00f8\u00d9\u00a2\u00d5k\u00b6\u00ed\u0010R\u001c\u00e8*\u00f7t\u00b66\u00d3#M=\u00e7\u00a8\u00b3\u00ec".length();
                var5_7 = 32;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = RenderUtil09.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0090W\u0098\u00ba>\u0086\n\u00ca0\u001ft\u0017D\n\u00e7\u00ac\u0018=\u0011\u0013\u00ff\u00a4\u00dc\u00d9\u000b\u00cf8\u000e\u00a0\u00few\u00a3\u009d1m\b\u00b45(?\u0014";
                    var8_6 = "\u0090W\u0098\u00ba>\u0086\n\u00ca0\u001ft\u0017D\n\u00e7\u00ac\u0018=\u0011\u0013\u00ff\u00a4\u00dc\u00d9\u000b\u00cf8\u000e\u00a0\u00few\u00a3\u009d1m\b\u00b45(?\u0014".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = RenderUtil09.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        RenderUtil09.b = var9_3;
        RenderUtil09.c = new String[13];
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x65EE;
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
                throw new RuntimeException("su/catlean/RenderUtil09", exception);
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
            RenderUtil09.c[n11] = RenderUtil09.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderUtil09.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderUtil09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

