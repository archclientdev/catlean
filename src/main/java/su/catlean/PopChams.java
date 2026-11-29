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
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.EnumHolder12;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.EnumHolder77;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.LogoutSpots;
import su.catlean.EspRenderer;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.RenderUtil06;
import su.catlean.Mc;
import su.catlean.ReflectionUtil142;
import su.catlean.ShaderManager;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn41;

public final class PopChams
extends ModuleBase {
    @NotNull
    public static final PopChams T;
    static final KProperty[] i;
    @NotNull
    private static final LambdaFn41 b;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final LambdaFn33 K;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final CopyOnWriteArrayList y;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] l;
    private static final Map m;

    private PopChams(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2CF329FE14DEL;
        long cfr_ignored_0 = 0x2AF02E39480E681AL ^ l10;
        super(l11, "pop-chams", CategoryRegistry.g(), null, 4, null);
    }

    private final EnumHolder12 p(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x33C29A6D6719L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder12)((Object)b.k((short)n10, this, i[0], (short)n11, n12));
    }

    private final int A(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x761663166890L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n11, this, i[1], (short)n12, n13)).intValue();
    }

    private final float u(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x4B41D7DD4B03L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n12, this, i[WatermarkWidget], (short)n13, n14)).floatValue();
    }

    private final float T(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xBD9D3A7CBD0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, i[3], (short)n11, n12)).floatValue();
    }

    @Flow
    private final void X(PlayerUpdateEvent playerUpdateEvent) {
        y.removeIf(arg_0 -> PopChams.t(PopChams::O, arg_0));
    }

    @Flow
    private final void c(Render3DEvent render3DEvent) {
        block24: {
            ReflectionUtil142 sy2;
            Object object;
            Object object2;
            String string;
            long l10;
            block19: {
                block23: {
                    boolean bl2;
                    ReflectionUtil142 sy3;
                    Iterable iterable;
                    long l11;
                    int n10;
                    int n11;
                    int n12;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    block22: {
                        boolean bl3;
                        long l16;
                        long l17;
                        block20: {
                            block21: {
                                long l18 = l15 = c ^ 0x7748F8E44D3L;
                                long l19 = l18 ^ 0x64638D5D117L;
                                l17 = l18 ^ 0x31B651C7F83L;
                                l14 = l18 ^ 0x44D9F4553E1FL;
                                l13 = l18 ^ 0x7718448C962L;
                                l12 = l18 ^ 0x44477BE51F53L;
                                long l20 = l18 ^ 0x54C980321A1AL;
                                n12 = (int)(l20 >>> 32);
                                n11 = (int)(l20 << 32 >>> 48);
                                n10 = (int)(l20 << 48 >>> 48);
                                l16 = l18 ^ 0x6952DD158EB4L;
                                l11 = l18 ^ 0x7F5E0959ACA5L;
                                l10 = l18 ^ 0x6E0339425291L;
                                string = "[Ljava.lang.String;@3f45dfec";
                                try {
                                    try {
                                        if (this.p(l19) != EnumHolder12.DEFAULT) break block19;
                                        bl3 = ((Collection)y).isEmpty();
                                        if (string == null) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl3) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl3 = true;
                                break block20;
                            }
                            bl3 = false;
                        }
                        if (!bl3) break block24;
                        object2 = null;
                        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                        long cfr_ignored_0 = 0x7AF6EA341C4DFD2DL ^ l15;
                        Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_COLOR");
                        long cfr_ignoredFixall = 0x29B36951A1A82AC7L ^ l15;
                        object2 = new PolygonRenderPass(vertexFormat, y.size() * 72, false, 4, l17, null);
                        iterable = y;
                        boolean bl4 = false;
                        object = iterable.iterator();
                        while (object.hasNext()) {
                            sy3 = sy2 = object.next();
                            bl2 = false;
                            try {
                                EspRenderer.B.x(render3DEvent.getStack(), sy3.i(), n12, sy3.H(), sy3.y(l13), (char)n11, RenderUtil.E.e(l14, ColorPalette.I.O(), sy3.h(l12)), EnumHolder77.FILL, (PolygonRenderPass)object2, n10);
                                if (string != null) {
                                    if (string != null) continue;
                                    break;
                                }
                                break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        long cfr_ignored_2 = 0x36F1722CAFB7D987L ^ l15;
                        PolygonRenderPass.j((PolygonRenderPass)object2, ShaderManager.S.b(), null, l11, null, render3DEvent.getStack().peek().getPositionMatrix(), null, null, 54, null);
                        VertexFormat vertexFormat2 = VertexFormats.POSITION_COLOR;
                        long cfr_ignored_3 = 0x69CF40383C66330EL ^ l15;
                        Intrinsics.checkNotNullExpressionValue(vertexFormat2, "POSITION_COLOR");
                        long cfr_ignored_4 = 0x78A7BD92AB749E48L ^ l15;
                        boolean bl5 = true;
                        int n13 = y.size() * 144;
                        VertexFormat vertexFormat3 = vertexFormat2;
                        object2 = new PolygonRenderPass(l16, vertexFormat3, n13, bl5);
                        iterable = y;
                        bl4 = false;
                    }
                    object = iterable.iterator();
                    while (object.hasNext()) {
                        sy3 = sy2 = object.next();
                        bl2 = false;
                        try {
                            EspRenderer.B.x(render3DEvent.getStack(), sy3.i(), n12, sy3.H(), sy3.y(l13), (char)n11, RenderUtil.E.e(l14, ColorPalette.I.O(), sy3.h(l12) * WatermarkWidget.0f), EnumHolder77.OUTLINE, (PolygonRenderPass)object2, n10);
                            if (string != null) {
                                if (string != null) continue;
                                break;
                            }
                            break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    long cfr_ignored_5 = 0x7D58BCF2123EB6F0L ^ l15;
                    PolygonRenderPass.j((PolygonRenderPass)object2, ShaderManager.S.d(), null, l11, null, render3DEvent.getStack().peek().getPositionMatrix(), null, null, 54, null);
                }
                if (string != null) break block24;
            }
            object2 = y;
            boolean bl6 = false;
            Iterator iterator2 = object2.iterator();
            while (iterator2.hasNext()) {
                object = iterator2.next();
                sy2 = (ReflectionUtil142)object;
                boolean bl7 = false;
                try {
                    MatrixStack matrixStack = render3DEvent.getStack();
                    Intrinsics.checkNotNull(sy2);
                    T.J(matrixStack, l10, sy2);
                    if (string != null && string != null) continue;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    public final void C(@NotNull ReceivePacket event) {
        PlayerEntity playerEntity;
        PlayerEntity playerEntity2;
        Entity entity;
        long l10;
        long l11;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        long l12;
        long l13;
        block44: {
            block43: {
                Entity entity2;
                block42: {
                    MinecraftClient minecraftClient;
                    Packet<?> packet;
                    String string;
                    int n16;
                    int n17;
                    int n18;
                    block41: {
                        byte by2;
                        block40: {
                            block39: {
                                MinecraftClient minecraftClient2;
                                long l14;
                                block38: {
                                    block37: {
                                        block36: {
                                            long l15 = l13 = c ^ 0x7DC7598A2L;
                                            long l16 = l15 ^ 0x5F0989523644L;
                                            n18 = (int)(l16 >>> 48);
                                            n17 = (int)(l16 << 16 >>> 32);
                                            n16 = (int)(l16 << 48 >>> 48);
                                            l12 = l15 ^ 0x34D0CBC3642EL;
                                            l14 = l15 ^ 0x3F125BD773F1L;
                                            long l17 = l15 ^ 0x1D80D12A0322L;
                                            n15 = (int)(l17 >>> 48);
                                            n14 = (int)(l17 << 16 >>> 48);
                                            n13 = (int)(l17 << 32 >>> 32);
                                            long l18 = l15 ^ 0x44E1925502EFL;
                                            n12 = (int)(l18 >>> 48);
                                            n11 = (int)(l18 << 16 >>> 32);
                                            n10 = (int)(l18 << 48 >>> 48);
                                            l11 = l15 ^ 0x69CAAD8FCE3L;
                                            l10 = l15 ^ 0x5F35DDA68794L;
                                            long cfr_ignored_0 = 0x5354EE3EC5F68741L ^ l13;
                                            Intrinsics.checkNotNullParameter(event, "event");
                                            string = "[Ljava.lang.String;@3f45dfec";
                                            try {
                                                try {
                                                    minecraftClient2 = Mc.H((short)n15, (short)n14, n13);
                                                    if (string == null) break block36;
                                                    if (minecraftClient2.getCameraEntity() == null) return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                minecraftClient2 = Mc.H((short)n15, (short)n14, n13);
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (string == null) break block37;
                                                if (minecraftClient2.player == null) return;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            minecraftClient2 = Mc.H((short)n15, (short)n14, n13);
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (string == null) break block38;
                                            if (minecraftClient2.gameRenderer.getCamera() == null) return;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        minecraftClient2 = Mc.H((short)n15, (short)n14, n13);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        if (minecraftClient2.world == null) return;
                                        long cfr_ignoredFixall = 0x5491C6664377F41BL ^ l13;
                                        if (Mc.f((long)l14).age >= 10) break block39;
                                        return;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            packet = event.getPacket();
                            try {
                                try {
                                    by2 = packet instanceof EntityStatusS2CPacket;
                                    if (string == null) break block40;
                                    if (by2 == 0) return;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                by2 = ((EntityStatusS2CPacket)packet).getStatus();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    long cfr_ignored_2 = 0x20C8A1DAA80B6EBFL ^ l13;
                                    if (by2 != 35) return;
                                    minecraftClient = Mc.H((short)n15, (short)n14, n13);
                                    if (string == null) break block41;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (minecraftClient.getCameraEntity() == null) return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            minecraftClient = Mc.H((short)n15, (short)n14, n13);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    if (minecraftClient.gameRenderer.getCamera() == null) return;
                    entity = ((EntityStatusS2CPacket)packet).getEntity((World)Mc.i((char)n18, n17, (short)n16));
                    try {
                        try {
                            entity2 = entity;
                            if (string == null) break block42;
                            if (!(entity2 instanceof PlayerEntity)) break block43;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        entity2 = entity;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                playerEntity2 = (PlayerEntity)entity2;
                break block44;
            }
            playerEntity2 = null;
        }
        try {
            if (playerEntity2 == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        PlayerEntity playerEntity3 = playerEntity;
        try {
            if (Intrinsics.areEqual(playerEntity3, Mc.H((short)((short)n15), (short)((short)n14), (int)n13).player)) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        EntityRenderer entityRenderer = Mc.H((short)n15, (short)n14, n13).getEntityRenderDispatcher().getRenderer((Entity)playerEntity3);
        long cfr_ignored_3 = 0x44C1778868926B31L ^ l13;
        Intrinsics.checkNotNull(entityRenderer, "null cannot be cast AutoArmor non-null type net.minecraft.client.renderer.entity.player.AvatarRenderer<in @[EnhancedNullability] net.minecraft.world.entity.player.Player>");
        EntityModel entityModel = ((PlayerEntityRenderer)entityRenderer).getModel();
        long cfr_ignored_4 = 0x55709C40BDA31C96L ^ l13;
        Intrinsics.checkNotNullExpressionValue(entityModel, "getModel(...)");
        PlayerEntityModel playerEntityModel = (PlayerEntityModel)entityModel;
        EntityRenderState entityRenderState = Mc.H((short)n15, (short)n14, n13).getEntityRenderDispatcher().getRenderer((Entity)playerEntity3).getAndUpdateRenderState((Entity)playerEntity3, ProjectionUtil.A.s(l12));
        long cfr_ignored_5 = 0x43AF1D0F6CD7BE78L ^ l13;
        Intrinsics.checkNotNull(entityRenderState, "null cannot be cast AutoArmor non-null type net.minecraft.client.renderer.entity.state.AvatarRenderState");
        entity = (PlayerEntityRenderState)entityRenderState;
        entityRenderState = new PlayerEntityRenderState();
        entityRenderState.field_53536 = entity.field_53536;
        entityRenderState.field_53537 = entity.field_53537;
        entityRenderState.field_53538 = entity.field_53538;
        entityRenderState.x = entity.x;
        entityRenderState.y = entity.y;
        entityRenderState.z = entity.z;
        entityRenderState.bodyYaw = entity.bodyYaw;
        entityRenderState.relativeHeadYaw = entity.relativeHeadYaw;
        entityRenderState.pitch = entity.pitch;
        entityRenderState.handSwingProgress = entity.handSwingProgress;
        entityRenderState.flyingRotation = entity.flyingRotation;
        entityRenderState.age = entity.age;
        entityRenderState.limbSwingAmplitude = entity.limbSwingAmplitude;
        entityRenderState.limbAmplitudeInverse = entity.limbAmplitudeInverse;
        entityRenderState.limbSwingAnimationProgress = entity.limbSwingAnimationProgress;
        playerEntityModel.setAngles((PlayerEntityRenderState)entity);
        Vec3d vec3d = this.W(l11, (Entity)playerEntity3);
        Identifier identifier = ((AbstractClientPlayerEntity)playerEntity3).getSkin().body().texturePath();
        long cfr_ignored_6 = 0x798F0EE51F4FA279L ^ l13;
        Intrinsics.checkNotNullExpressionValue(identifier, "texturePath(...)");
        Identifier identifier2 = identifier;
        y.add(new ReflectionUtil142(playerEntityModel, l10, (PlayerEntityRenderState)entityRenderState, vec3d, identifier2, this.A((char)n12, n11, (short)n10)));
    }

    private final void J(MatrixStack matrixStack, long l10, ReflectionUtil142 sy2) {
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0x200FF49C0EEFL;
        long l13 = l11 ^ 0x23D5217AC44BL;
        long l14 = l11 ^ 0x3A3DC6B7649BL;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        long l15 = l11 ^ 0x6417B03385D7L;
        long l16 = l11 ^ 0x27BFC02E72AAL;
        long l17 = l11 ^ 0x64893F83A49BL;
        long l18 = l11 ^ 0x32ECE9C76A2CL;
        long l19 = l18 >>> 16;
        int n13 = (int)(l18 << 48 >>> 48);
        long l20 = l11 ^ 0x5F904D3F176DL;
        GpuTextureView gpuTextureView = Mc.H((short)n10, (short)n11, n12).getTextureManager().getTexture(sy2.l()).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)PopChams.b("t", (int)21926, (long)(0x4A4E7002BE5A495L ^ l10))));
        GpuTextureView gpuTextureView2 = gpuTextureView;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)PopChams.b("t", (int)19253, (long)(0xB1A469289213A17L ^ l10))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, (int)PopChams.c("y", (int)5193, (long)(0x64CE84B4F3A5FC67L ^ l10)), false, 4, l13, null);
        RenderUtil06 qv2 = new RenderUtil06(l19, (short)n13, ib2, RenderUtil.E.e(l15, ColorPalette.I.O(), sy2.h(l17)));
        matrixStack.push();
        Vec3d vec3d = sy2.y(l16);
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d2 = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)PopChams.b("t", (int)3700, (long)(0x7FC768C697E77F5DL ^ l10))));
        Vec3d vec3d3 = vec3d2;
        double d10 = vec3d.x - vec3d3.getX();
        double d11 = vec3d.y - vec3d3.getY();
        double d12 = vec3d.z - vec3d3.getZ();
        matrixStack.translate((float)d10, (float)d11, (float)d12);
        matrixStack.scale(sy2.H().baseScale, sy2.H().baseScale, sy2.H().baseScale);
        LogoutSpots.l.f(sy2.H(), matrixStack, sy2.H().bodyYaw, l12);
        matrixStack.scale(-1.0f, -1.0f, 1.0f);
        matrixStack.scale(0.9375f, 0.9375f, 0.9375f);
        matrixStack.translate(0.0f, -1.501f, 0.0f);
        sy2.i().setAngles(sy2.H());
        sy2.i().render(matrixStack, (VertexConsumer)qv2, (int)PopChams.c("y", (int)6156, (long)(0x6F1FF34D336FF029L ^ l10)), 0, ColorPalette.I.O().getRGB());
        PolygonRenderPass.j(ib2, ShaderManager.S.U(), null, l20, null, new MatrixStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor(PopChams.b("t", (int)21031, (long)(0x5DB286A96384A310L ^ l10)), gpuTextureView2)), (int)PopChams.c("y", (int)32716, (long)(0x191B4491E58617E1L ^ l10)), null);
        matrixStack.pop();
    }

    private static final boolean O(ReflectionUtil142 sy2) {
        long l10;
        long l11 = l10 = c ^ 0x3248D81836C9L;
        long l12 = l11 ^ 0x4BF922F38F17L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x2764F05856A9L;
        long l14 = l11 ^ 0xB6126890FC4L;
        return sy2.W(T.T(l14), T.u(n10, n11), l13);
    }

    private static final boolean t(Function1 function1, Object object) {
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
                        PopChams.c = KeyCombiner.a(6215173300477205865L, 4195898619756284899L, MethodHandles.lookup().lookupClass()).a(198008315995094L);
                        EnumHolder135 = var20 = PopChams.c ^ 64915765113322L;
                        var22Fixall = EnumHolder135 ^ 32295060666069L;
                        var24_2 = EnumHolder135 ^ 71635238370888L;
                        var26_3 = EnumHolder135 ^ 8887819976672L;
                        var28_4 = EnumHolder135 ^ 121102171227140L;
                        PopChams.f = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[24];
                        var16_8 = 0;
                        var15_9 = "&9h\u00c6[k\u0004\u001e\u00a8\u008c\u0088\u00dd\u009fS?\u008d\u00c5&>[(8b\u00c1:\u00bft^\u0082!\u00a6\u00d0p\u00cc\u00f5\u00c5\u00f5\u00d5\u00b0\u00db||\u00e8\u00a0\u00d0\u00c5o\u00a4\u0010\r+9`\u00e5u%\u00ed\u0089\u00af\u00c8*\u00e5\u00b5\u00fc\u00cb\u0018\u00c6\u00db\u00ca\u00a5iz\u00ce\u00a6fju_\u0087P\u0084un\u00a8\u00fa\u00cb\u00f4i\u00cd}8'8\u000fj1A>0\u0003\u00benQle,BC}<\u0095\u00f2*\u00baM.\u0014#~eW\u00d7R\u0011\u009d\u00ad:P\u00c0\u00e9\u0098\u00fe\u0000\u00a19):\u00e2\u0082/\u0000\u008b\u0082)\u0005S\u0010\u0018\u00f3\u0017e(\u009e\u0012\u008c\u0096`g\u00a0t\u00ff'8/KS}\u00dc(\u00ccb\u00f3 gK\r\u00c4\u00acG-\u00f7s\u0081\u00bd3\u00fbC\u00f05i\u009d\u0099\u0095S>\u0010\b\u009e}\u0000\u001bC\u00cb\u0017\u00b5\u0010\u0005\u008c\"\u001c\u0085\u0007#d\u00ed~\u0081Hm\u009a\u0090S\u0010\u00a7J\u00bf\u0088c}\u001a\u0093\u00aa3WD\u00ab\u00829o\u0010Th\u0097\u00a9\u0013\u00ef\u0084\u00c2n\u009e\u00dd\u00d7\u00bf\u00ae=\u00e6\u0100\u0018w\u00df3\u00ab\u00af\u00a4n_Ly\u00a0\u0081\u0006\u00f68\u009c\u00d0\u00bd\u00c3/Vk\u00b7\u00ac#\u0082\u001f\u00d7\u00cb\u001a\u00a4\u00a0\u00f6\u0001\u00df\u00beK\u001b\u0092\u00e2Ay,\u0083\u00e8@\u00b29\u00a0\u00b5\u0084\u0092A\u000e\u0002_e\u001d\u0087\u008aw\u00d3\u00ab\u0099\u008b\u00c6\u00e1\u00f7($J\u00da#\u00fbx\u00b7\u0084bLj4\f\u00ee\u0016=\u00d3\u0007\u00d2T\u00a8\u00a3oz\u009f\u0018\u0091\u00c8\u009fb?\u009c\u00a1c\u00ff6\u009eAe\u00f3\u00b4\u00c1\u00b2\u00f86#\u00f6}\u009dz\u0096'B\u00a3\u00bdee ;\u00875\u00d6m4\u00c4\u0006\u00ed4e\u00cb-.\u00bbrI\u00f8\u00c6H\u00ea\u00e6\u00d5L\u0092\u0091\u0097]\u0084\u00c2\u00e2\u0012\u0016\u00e8\u0097\u00ba\u0091\u00d7\u00872!_\u00d1\u00ae\u0013\u009f\u00eb\u00bcd\u00d3gQT\u00be\u0094nJ\u0002\u00cd=\u00a3\u00de3\u0099D\u00dd\u00cf\u00c0\u000b=d\u001fo\u00fa\u00b0\u00b1QY\u00f1\u00ea`\u00ca\u00fa\u009d\u00b7\u0006\u009al\u00a1%\u009f^\u0012\u0088\u008c\u009e\u00e0\u008b\u0007\u009a\u0099\u00dc\u00d69\u00d4\u0081\u008dVG\u001a\u0097\u00d6\u0097\u00b1\u00f4\u00e5!\u00cdF'\u0093\u0089\u00d8D\u0097\u0085\u001a\u00e8(\u0084m\u00de]9\u0086\u000f\u00e3\u00e4KcjU\u00df\u009c!*,\u00e3\u00a5\u00fcI\u00d0\u00d3\u00b3\u0091\u0001\u00d1\u000f\u0097<\u00d8\u00d4\u00a9\u00ef\u00bc\u00dee\u00b9z \u0096\u00a6E\u00dd\u00ce\u0018*p\u00faQ;7\u001c\u00e7W)\u00c0h~\u00b1T\u0012\u00d3rX;\u0082\u00f1\u00f4#\u00dd\u008e\u0010O\u00fb\u00b4\u0097\u00ef\u00ff^?\u0081\u00b5\u00e5\u0084\u0014\u001a\u00ddm\u0010.\f\u008a\u00f3\u00d6\u0018\u00faR\u00e3\n\n)F\u0093\u00fdx\u0018H\u008db\u00daE_d\u00b6\u00c5%S\u008003\b^\u00cfK\u00f6\u00d8Z6\u00eb\u0090 \u0004\u00e43xu\u00ffIQ1Y]\u001c\u001dJO\n\u00afo\rP\u00c88\u00c3\u00a1\u0090\u00f5\r\u00d3d#t\u00a0\u0018\u0015\"\u00f9\u0091\u009ez\u00b1\u008f\u0000$\u00b9\u00f5\u00c0\u00b0\u00eaP%\\\u00f2\u00c7Ml\u00fd\u008a0\u00e151\u00a9\u000f\u00f1\u00805\u001fE\u00c5\u00b6\u00be\u00adMf\u0087\u00f6\u00ffP\u0093\u00ab\u001c\u00ca\u0005\u0092p\u00e0\u00fa\u0085m&Kib\u0084\u00b8\u00ac\u00e1\u00ac\u00e9\u0096\u00a7\u00db\u00e3\u008c4\u00a9\u00a0\u00a0ck>\u00dd:|=\n\u00d6\u00a6\u00cfy\u00dc[S\n\u00b7\u00bc\u00d4\u00b8\u001b\u0089\u00fb\u00b3\u0011\u00f8\u00c8`\u00b8O\u00ef\u00ea\u00b2\u008d|\u00c0u(\u00b2P\u00e9\u0098\u00cf\u0099>\u00c3\u00e9\u00d9M\u000b2 \u008ep\u00a4\u0096\u00fc\u008b*\u00ac\u00a5\u00d3\u000b\u0010\u000fW\u00b9\u00b3\u0006\u0005U\u00e3{O\u0088Z\u0080\u008fy\u00a4\u00d3\u00bd\u00ceWz\u00ae\u00c2\u00d1bT\u00cbIj\u009c\u0085\u00b9M3\u00e3\u0001\u00bf\u00a6\u0090w\u00cf\u0006\u009a\u00ef\t\u009a\u00bb\u0013\u00f5D\u00d4\u00cf\u00c3\u00c27\u008c\u0019P\u00ca\u00db1\u00a8\u00d0\u00feF\u008d\u00b4\u0004\u00f4J\n\u00bfp-\u000e\u0007O\u00ea\u001f\u00e7\u00ae\u00ea\u00cf\u00d1\u00fc\u00ea\u00b2\u0084y\u0005Gn\u00d74\u00b9\u0010%\t\u00ae\u0091#\u00dc\u00de\u00fbW)\u0098^\u00fd2\u0092\u0001 \b<\n\u00f0\u00a6\u00a0\f#\u0092\u0086\u00eb\u0098\u0084\u00bf\u00cd$\u00e7\u00c8}\u0099\u0080\u00e6~\u00fa\"\u0085\u0004U\u009a\u0007\u0098\u0014\u0018#!uG\u009a\r2.\u00ce\u00e2\u008aY@\u00f7f;NJE(\u0081jHL";
                        var17_10 = "&9h\u00c6[k\u0004\u001e\u00a8\u008c\u0088\u00dd\u009fS?\u008d\u00c5&>[(8b\u00c1:\u00bft^\u0082!\u00a6\u00d0p\u00cc\u00f5\u00c5\u00f5\u00d5\u00b0\u00db||\u00e8\u00a0\u00d0\u00c5o\u00a4\u0010\r+9`\u00e5u%\u00ed\u0089\u00af\u00c8*\u00e5\u00b5\u00fc\u00cb\u0018\u00c6\u00db\u00ca\u00a5iz\u00ce\u00a6fju_\u0087P\u0084un\u00a8\u00fa\u00cb\u00f4i\u00cd}8'8\u000fj1A>0\u0003\u00benQle,BC}<\u0095\u00f2*\u00baM.\u0014#~eW\u00d7R\u0011\u009d\u00ad:P\u00c0\u00e9\u0098\u00fe\u0000\u00a19):\u00e2\u0082/\u0000\u008b\u0082)\u0005S\u0010\u0018\u00f3\u0017e(\u009e\u0012\u008c\u0096`g\u00a0t\u00ff'8/KS}\u00dc(\u00ccb\u00f3 gK\r\u00c4\u00acG-\u00f7s\u0081\u00bd3\u00fbC\u00f05i\u009d\u0099\u0095S>\u0010\b\u009e}\u0000\u001bC\u00cb\u0017\u00b5\u0010\u0005\u008c\"\u001c\u0085\u0007#d\u00ed~\u0081Hm\u009a\u0090S\u0010\u00a7J\u00bf\u0088c}\u001a\u0093\u00aa3WD\u00ab\u00829o\u0010Th\u0097\u00a9\u0013\u00ef\u0084\u00c2n\u009e\u00dd\u00d7\u00bf\u00ae=\u00e6\u0100\u0018w\u00df3\u00ab\u00af\u00a4n_Ly\u00a0\u0081\u0006\u00f68\u009c\u00d0\u00bd\u00c3/Vk\u00b7\u00ac#\u0082\u001f\u00d7\u00cb\u001a\u00a4\u00a0\u00f6\u0001\u00df\u00beK\u001b\u0092\u00e2Ay,\u0083\u00e8@\u00b29\u00a0\u00b5\u0084\u0092A\u000e\u0002_e\u001d\u0087\u008aw\u00d3\u00ab\u0099\u008b\u00c6\u00e1\u00f7($J\u00da#\u00fbx\u00b7\u0084bLj4\f\u00ee\u0016=\u00d3\u0007\u00d2T\u00a8\u00a3oz\u009f\u0018\u0091\u00c8\u009fb?\u009c\u00a1c\u00ff6\u009eAe\u00f3\u00b4\u00c1\u00b2\u00f86#\u00f6}\u009dz\u0096'B\u00a3\u00bdee ;\u00875\u00d6m4\u00c4\u0006\u00ed4e\u00cb-.\u00bbrI\u00f8\u00c6H\u00ea\u00e6\u00d5L\u0092\u0091\u0097]\u0084\u00c2\u00e2\u0012\u0016\u00e8\u0097\u00ba\u0091\u00d7\u00872!_\u00d1\u00ae\u0013\u009f\u00eb\u00bcd\u00d3gQT\u00be\u0094nJ\u0002\u00cd=\u00a3\u00de3\u0099D\u00dd\u00cf\u00c0\u000b=d\u001fo\u00fa\u00b0\u00b1QY\u00f1\u00ea`\u00ca\u00fa\u009d\u00b7\u0006\u009al\u00a1%\u009f^\u0012\u0088\u008c\u009e\u00e0\u008b\u0007\u009a\u0099\u00dc\u00d69\u00d4\u0081\u008dVG\u001a\u0097\u00d6\u0097\u00b1\u00f4\u00e5!\u00cdF'\u0093\u0089\u00d8D\u0097\u0085\u001a\u00e8(\u0084m\u00de]9\u0086\u000f\u00e3\u00e4KcjU\u00df\u009c!*,\u00e3\u00a5\u00fcI\u00d0\u00d3\u00b3\u0091\u0001\u00d1\u000f\u0097<\u00d8\u00d4\u00a9\u00ef\u00bc\u00dee\u00b9z \u0096\u00a6E\u00dd\u00ce\u0018*p\u00faQ;7\u001c\u00e7W)\u00c0h~\u00b1T\u0012\u00d3rX;\u0082\u00f1\u00f4#\u00dd\u008e\u0010O\u00fb\u00b4\u0097\u00ef\u00ff^?\u0081\u00b5\u00e5\u0084\u0014\u001a\u00ddm\u0010.\f\u008a\u00f3\u00d6\u0018\u00faR\u00e3\n\n)F\u0093\u00fdx\u0018H\u008db\u00daE_d\u00b6\u00c5%S\u008003\b^\u00cfK\u00f6\u00d8Z6\u00eb\u0090 \u0004\u00e43xu\u00ffIQ1Y]\u001c\u001dJO\n\u00afo\rP\u00c88\u00c3\u00a1\u0090\u00f5\r\u00d3d#t\u00a0\u0018\u0015\"\u00f9\u0091\u009ez\u00b1\u008f\u0000$\u00b9\u00f5\u00c0\u00b0\u00eaP%\\\u00f2\u00c7Ml\u00fd\u008a0\u00e151\u00a9\u000f\u00f1\u00805\u001fE\u00c5\u00b6\u00be\u00adMf\u0087\u00f6\u00ffP\u0093\u00ab\u001c\u00ca\u0005\u0092p\u00e0\u00fa\u0085m&Kib\u0084\u00b8\u00ac\u00e1\u00ac\u00e9\u0096\u00a7\u00db\u00e3\u008c4\u00a9\u00a0\u00a0ck>\u00dd:|=\n\u00d6\u00a6\u00cfy\u00dc[S\n\u00b7\u00bc\u00d4\u00b8\u001b\u0089\u00fb\u00b3\u0011\u00f8\u00c8`\u00b8O\u00ef\u00ea\u00b2\u008d|\u00c0u(\u00b2P\u00e9\u0098\u00cf\u0099>\u00c3\u00e9\u00d9M\u000b2 \u008ep\u00a4\u0096\u00fc\u008b*\u00ac\u00a5\u00d3\u000b\u0010\u000fW\u00b9\u00b3\u0006\u0005U\u00e3{O\u0088Z\u0080\u008fy\u00a4\u00d3\u00bd\u00ceWz\u00ae\u00c2\u00d1bT\u00cbIj\u009c\u0085\u00b9M3\u00e3\u0001\u00bf\u00a6\u0090w\u00cf\u0006\u009a\u00ef\t\u009a\u00bb\u0013\u00f5D\u00d4\u00cf\u00c3\u00c27\u008c\u0019P\u00ca\u00db1\u00a8\u00d0\u00feF\u008d\u00b4\u0004\u00f4J\n\u00bfp-\u000e\u0007O\u00ea\u001f\u00e7\u00ae\u00ea\u00cf\u00d1\u00fc\u00ea\u00b2\u0084y\u0005Gn\u00d74\u00b9\u0010%\t\u00ae\u0091#\u00dc\u00de\u00fbW)\u0098^\u00fd2\u0092\u0001 \b<\n\u00f0\u00a6\u00a0\f#\u0092\u0086\u00eb\u0098\u0084\u00bf\u00cd$\u00e7\u00c8}\u0099\u0080\u00e6~\u00fa\"\u0085\u0004U\u009a\u0007\u0098\u0014\u0018#!uG\u009a\r2.\u00ce\u00e2\u008aY@\u00f7f;NJE(\u0081jHL".length();
                        var14_11 = 48;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = PopChams.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "V\\\u0018\u00d7\u00cax\u00a3\u00ba\u00a5\u009b\u009a\u0001\u00f8Q\u00f6IR\u00cc'\u00a5}u#\u009f\u00b6G\u00f5\u0017_$\u0006\u00d5\u0018\u00cf\u00b5:\u008f\f_Y\u00da\r\u0015X\u0096\u008b9\u00a0\u00f8}\u00efr8,\u00ea\u00a8\u00f7";
                            var17_10 = "V\\\u0018\u00d7\u00cax\u00a3\u00ba\u00a5\u009b\u009a\u0001\u00f8Q\u00f6IR\u00cc'\u00a5}u#\u009f\u00b6G\u00f5\u0017_$\u0006\u00d5\u0018\u00cf\u00b5:\u008f\f_Y\u00da\r\u0015X\u0096\u008b9\u00a0\u00f8}\u00efr8,\u00ea\u00a8\u00f7".length();
                            var14_11 = 32;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = PopChams.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                PopChams.d = var18_7;
                PopChams.e = new String[24];
                PopChams.m = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[14];
                var3_17 = 0;
                var4_18 = "\u00d3\u00da\u0007B\u009f\u00fb&u\u0099\u00ce\u0090\u0094\u00195\u00a3\u00e2\u00ae\u001d?\u008b\u000fH\u00f7\u00c8\u00d0Z4P@\u0019\u00e59{Zoom\u00e2p\u00a7\u009b\u00bfeOI\u00a0\u0087\u00b3\u00ee\u00c1&\u00fb\u00982\u0012\u00a0\u0085\r\u00b7\u00e1l*q\u00dcZ.\u00c5?\u00bf#E\u00ff\u0089\u00eb\u00a3\u00fd\u00e0\u0012\u0003\u00cd\u00dff\u008f\u00a0R\u00ca`\u0092\u0011wM\u00ff\u008f\u00cb\f-w\u0003";
                var5_19 = "\u00d3\u00da\u0007B\u009f\u00fb&u\u0099\u00ce\u0090\u0094\u00195\u00a3\u00e2\u00ae\u001d?\u008b\u000fH\u00f7\u00c8\u00d0Z4P@\u0019\u00e59{Zoom\u00e2p\u00a7\u009b\u00bfeOI\u00a0\u0087\u00b3\u00ee\u00c1&\u00fb\u00982\u0012\u00a0\u0085\r\u00b7\u00e1l*q\u00dcZ.\u00c5?\u00bf#E\u00ff\u0089\u00eb\u00a3\u00fd\u00e0\u0012\u0003\u00cd\u00dff\u008f\u00a0R\u00ca`\u0092\u0011wM\u00ff\u008f\u00cb\f-w\u0003".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u009e{\u00f1\f\u0098\u00ce\u009d\u00d9\u00f6Z\u00af\u00c3\u00f7,\u0090\u00b1";
                    var5_19 = "\u009e{\u00f1\f\u0098\u00ce\u009d\u00d9\u00f6Z\u00af\u00c3\u00f7,\u0090\u00b1".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        PopChams.g = var6_16;
        PopChams.l = new Integer[14];
        var30_24 = new KProperty[4];
        65394487841515893L ^ var20;
        720993412780780989L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(PopChams.class, "mode", "getMode()Lsu/catlean/EnumHolder12;", 0));
        8296094571173782074L ^ var20;
        2128268678605061518L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(PopChams.class, "alpha", "getAlpha()I", 0));
        199183911490028910L ^ var20;
        211578719933782262L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(PopChams.class, "ySpeed", "getYSpeed()F", 0));
        1547531664083357078L ^ var20;
        2878253916029764554L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(PopChams.class, "aSpeed", "getASpeed()F", 0));
        PopChams.i = var30_24;
        PopChams.T = new PopChams(var24_2);
        4095205928948329651L ^ var20;
        9160024039420009890L ^ var20;
        PopChams.b = SettingFactory.M((ModuleApi)PopChams.T, "mode", EnumHolder12.DEFAULT, null, null, 12, null, var26_3);
        4217102018964783245L ^ var20;
        1432019836460440153L ^ var20;
        9070185259881117207L ^ var20;
        561571202244061552L ^ var20;
        PopChams.n = SettingFactory.o(PopChams.T, "start-alpha", 255, new IntRange(0, 255), var22Fixall, null, null, 24, null);
        8704565071419953324L ^ var20;
        4898216983462743324L ^ var20;
        PopChams.K = SettingFactory.g(PopChams.T, "y-speed", 0.1f, RangesKt.rangeTo(-1.0f, 1.0f), null, null, 24, var28_4, null);
        3915519478470337217L ^ var20;
        4898216983462743324L ^ var20;
        PopChams.k = SettingFactory.g(PopChams.T, "alpha-speed", 5.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, var28_4, null);
        PopChams.y = new CopyOnWriteArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6760;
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
                throw new RuntimeException("su/catlean/PopChams", exception);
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
            PopChams.e[n11] = PopChams.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PopChams.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PopChams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E6C;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/PopChams", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PopChams.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PopChams.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PopChams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PopChams.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PopChams.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

