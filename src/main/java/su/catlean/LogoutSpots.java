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

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionfc;
import org.joml.Vector4d;
import su.catlean.ReflectionUtil02;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.KYmOm;
import su.catlean.PolygonRenderPass;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder100;
import su.catlean.SettingFactory;
import su.catlean.RenderUtil06;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class LogoutSpots
extends ModuleBase {
    @NotNull
    public static final LogoutSpots l;
    static final KProperty[] c;
    @NotNull
    private static final LambdaFn41 y;
    @NotNull
    private static final LambdaFn43 Y;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final LambdaFn29 T;
    @NotNull
    private static final LambdaFn29 W;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final LambdaFn33 S;
    @NotNull
    private static final Map I;
    @NotNull
    private static final ArrayList e;
    @NotNull
    private static final Icon n;
    private static final long d;
    private static final String[] f;
    private static final String[] g;
    private static final Map k;
    private static final long[] m;
    private static final Integer[] o;
    private static final Map q;

    private LogoutSpots(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x228565F36C9L;
        long cfr_ignored_0 = 0x5756A8F5CB483A0L ^ l10;
        super(l11, "logout-spots", CategoryRegistry.W(), null, 4, null);
    }

    private final EnumHolder100 C(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x768ED8C29E26L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder100)((Object)y.k((short)n11, this, c[0], (short)n12, n13));
    }

    private final Color i(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0xE0CF478AF8L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)Y.k((short)n11, this, c[1], (short)n12, n13);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x98F64C2E43AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, c[WatermarkWidget], (short)n11, n12);
    }

    private final int u(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x4F6C1D575F1DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)T.k((short)n10, this, c[3], (short)n11, n12)).intValue();
    }

    private final void q(long l10, int n10) {
        long l11 = (l10 = d ^ l10) ^ 0x29C24C1C2276L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        T.P(this, n11, c[3], (short)n12, n10, (short)n13);
    }

    private final int Q(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ d;
        long l11 = l10 ^ 0x765FD0431E3BL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)W.k((short)n12, this, c[4], (short)n13, n14)).intValue();
    }

    private final void x(long l10, int n10) {
        long l11 = (l10 = d ^ l10) ^ 0x48F89EBC6D3DL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        W.P(this, n11, c[4], (short)n12, n10, (short)n13);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x122AD89C5C40L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, c[5], (short)n11, n12);
    }

    private final float Y(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0xC1882A084ADL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x7B412AD525DDE1C6L ^ l10;
        return ((Number)S.k((short)n10, this, c[6], (short)n11, n12)).floatValue();
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void b(ReceivePacket var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [26[DOLOOP]], but top level block is 6[TRYBLOCK]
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

    @Override
    public void n(long l10) {
        I.clear();
        e.clear();
    }

    @Flow
    private final void F(PlayerUpdateEvent playerUpdateEvent) {
        block17: {
            long l10;
            long l11 = l10 = d ^ 0x5A9EA36C9733L;
            long l12 = l11 ^ 0x64760CFAE143L;
            long l13 = l11 ^ 0x34E8B5829335L;
            int n10 = (int)(l13 >>> 48);
            int n11 = (int)(l13 << 16 >>> 32);
            int n12 = (int)(l13 << 48 >>> 48);
            long l14 = l11 ^ 0x54F36707D680L;
            long l15 = l11 ^ 0x5A45E211EDC3L;
            long l16 = l11 ^ 0x7A4456C639AEL;
            Object object = Mc.i((char)n10, n11, (short)n12).getPlayers().iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)-3032881372478533398L, (long)l10);
            while (object.hasNext()) {
                block20: {
                    LogoutSpots lw2;
                    boolean bl2;
                    AbstractClientPlayerEntity abstractClientPlayerEntity;
                    block19: {
                        AbstractClientPlayerEntity abstractClientPlayerEntity2;
                        block18: {
                            abstractClientPlayerEntity = (AbstractClientPlayerEntity)object.next();
                            try {
                                try {
                                    if (callSite != null) break block17;
                                    abstractClientPlayerEntity2 = abstractClientPlayerEntity;
                                    if (callSite != null) break block18;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (abstractClientPlayerEntity2 == null) continue;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            abstractClientPlayerEntity2 = abstractClientPlayerEntity;
                        }
                        try {
                            bl2 = Intrinsics.areEqual(abstractClientPlayerEntity2, Mc.f(l14));
                            if (callSite != null) break block19;
                            if (bl2) continue;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        try {
                            lw2 = this;
                            if (callSite != null) break block20;
                            bl2 = lw2.u(l15, (PlayerEntity)abstractClientPlayerEntity);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (bl2) continue;
                    lw2 = I.put(abstractClientPlayerEntity.getGameProfile().id(), abstractClientPlayerEntity);
                }
                if (callSite == null) continue;
            }
            if (this.s(l16)) {
                ArrayList arrayList = Lists.newArrayList((Iterable)e);
                long cfr_ignored_0 = 0x7909DC5C5FE7D884L ^ l10;
                Intrinsics.checkNotNullExpressionValue(arrayList, "newArrayList(...)");
                object = arrayList;
                boolean bl3 = false;
                Iterator iterator2 = object.iterator();
                while (iterator2.hasNext()) {
                    block21: {
                        Object t10 = iterator2.next();
                        KYmOm hPhaseWidget = (KYmOm)t10;
                        boolean bl4 = false;
                        try {
                            try {
                                try {
                                    if (callSite != null) break;
                                    if (callSite != null) break block21;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                long cfr_ignoredFixall = 0x2EE13695D300B88CL ^ l10;
                                if (!((float)(Mc.Z() - hPhaseWidget.J()) > l.Y(l12) * (float)1000)) break block21;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            e.remove(hPhaseWidget);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (callSite == null) continue;
                    break;
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void D(Render3DEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 4[SWITCH]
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

    @Flow
    private final void O(Render2DEvent render2DEvent) {
        long l10;
        long l11 = l10 = d ^ 0x3958F7C012FAL;
        long l12 = l11 ^ 0x7B05856648AL;
        long l13 = l11 ^ 0x509136BD70B5L;
        long l14 = l11 ^ 0x32D9EC371E36L;
        int n10 = (int)(l14 >>> 32);
        int n11 = (int)(l14 << 32 >>> 48);
        int n12 = (int)(l14 << 48 >>> 48);
        long l15 = l11 ^ 0x2DEE66F79D84L;
        long l16 = l11 ^ 0x4B8DCFD2C2D6L;
        long l17 = l11 ^ 0x1982026ABC67L;
        long l18 = l11 ^ 0x7C8393CFBC7CL;
        long l19 = l11 ^ 0xEBBC2A4DC5BL;
        long l20 = l11 ^ 0x4726B5E7EB42L;
        long l21 = l11 ^ 0x66C11FE5577AL;
        long l22 = l11 ^ 0x7A434347E900L;
        ArrayList arrayList = Lists.newArrayList((Iterable)e);
        long cfr_ignored_2 = 0x7909BF9A0B4B5D4DL ^ l10;
        Intrinsics.checkNotNullExpressionValue(arrayList, "newArrayList(...)");
        Iterable iterable = arrayList;
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)5773730943016113443L, (long)l10);
        for (Object t10 : iterable) {
            block16: {
                Vector4d vector4d;
                float f10;
                KYmOm hPhaseWidget;
                block15: {
                    double d10;
                    Vec3d vec3d;
                    block14: {
                        float f11;
                        block13: {
                            block12: {
                                hPhaseWidget = (KYmOm)t10;
                                boolean bl3 = false;
                                try {
                                    try {
                                        if (callSite != null) break;
                                        if (!l.s(l17)) break block12;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    f11 = 1.0f - (float)(Mc.Z() - hPhaseWidget.J()) / (l.Y(l12) * 1000.0f);
                                    break block13;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            f11 = 1.0f;
                        }
                        f10 = f11;
                        Vec3d vec3d2 = l.W(l19, (Entity)hPhaseWidget.W()).add(0.0, WatermarkWidget.0, 0.0);
                        long cfr_ignored_3 = 0x3CB6FF4A111AB68CL ^ l10;
                        Intrinsics.checkNotNullExpressionValue(vec3d2, "add(...)");
                        vec3d = RenderUtil.E.P(vec3d2, l22);
                        vector4d = null;
                        try {
                            try {
                                double d11 = vec3d.z - 0.0;
                                d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                if (callSite != null) break block14;
                                if (d10 <= 0) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            double d12 = vec3d.z - 1.0;
                            d10 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (d10 < 0) {
                        vector4d = new Vector4d(vec3d.x, vec3d.y, vec3d.z, 0.0);
                        vector4d.x = Math.min(vec3d.x, vector4d.x);
                        vector4d.y = Math.min(vec3d.y, vector4d.y);
                        vector4d.z = Math.max(vec3d.x, vector4d.z);
                    }
                }
                float f12 = (float)(System.currentTimeMillis() - hPhaseWidget.J()) / 500.0f;
                int n13 = (int)((double)(System.currentTimeMillis() - hPhaseWidget.J()) / 1000.0);
                long cfr_ignored_4 = 0x10FE5F9267C4A6CL ^ l10;
                long cfr_ignored_5 = 0x260BB224AE727558L ^ l10;
                Object object = hPhaseWidget.W().getName().getString() + " " + (int)(hPhaseWidget.W().getHealth() + hPhaseWidget.W().getAbsorptionAmount()) + " " + n13 / 60 + ":" + n13 % 60;
                object = StringsKt.dropLast((String)object, Math.max(0, (int)((float)((String)object).length() * (1.0f - f12))));
                try {
                    if (callSite != null || vector4d == null) break block16;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                float f13 = (float)(vector4d.z - vector4d.x) / WatermarkWidget.0f;
                float f14 = ReflectionUtil61.R(l20).e(l18, (String)object) + 18.0f;
                float f15 = (float)(vector4d.x + (double)f13 - (double)(f14 / WatermarkWidget.0f));
                Matrix3x2fStack matrix3x2fStack = render2DEvent.getContext().getMatrices();
                long cfr_ignored_6 = 0x6A9D6970A43286BEL ^ l10;
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                long cfr_ignored_7 = 0x3A88EE5ED7E0596BL ^ l10;
                ReflectionUtil02.M(matrix3x2fStack, f15 - (float)WatermarkWidget, (float)vector4d.y - 13.0f, f14, 12.0f, WatermarkWidget.0f, n10, 1.5f, 0.0f, (char)n11, 1.0f, RenderUtil.E.e(l16, ColorPalette.I.r(), f10 * RenderUtil.E.D(l21, ColorPalette.I.r())), RenderUtil.E.e(l16, ColorPalette.I.E(), f10 * RenderUtil.E.D(l21, ColorPalette.I.r())), 0.0f, 0.0f, (short)n12, 0.0f, 14336, null);
                Matrix3x2fStack matrix3x2fStack2 = render2DEvent.getContext().getMatrices();
                long cfr_ignored_8 = 0x56E2B52632A0B65L ^ l10;
                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, "pose(...)");
                long cfr_ignored_9 = 0x2A1D37F3B1919DD9L ^ l10;
                Icon.J(n, (Matrix3x2f)matrix3x2fStack2, f15, (double)((float)vector4d.y) - 13.5, 0.0f, 0.0f, RenderUtil.E.e(l16, ColorPalette.I.M(), f10 * RenderUtil.E.D(l21, ColorPalette.I.r())), null, 0.0f, l13, 216, null);
                ReflectionUtil61.R(l20).o(l15, render2DEvent.getContext(), (String)object, f15 + 12.0f, (float)vector4d.y - 13.0f, RenderUtil.E.e(l16, ColorPalette.I.M(), f10 * RenderUtil.E.D(l21, ColorPalette.I.r())));
            }
            if (callSite == null) continue;
            break;
        }
    }

    private final boolean u(long l10, PlayerEntity playerEntity) {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    l10 = d ^ l10;
                    CallSite callSite = ReflectionInterop.a("A", (long)8904513137449385616L, (long)l10);
                    try {
                        try {
                            try {
                                String string = playerEntity.getGameProfile().name();
                                Intrinsics.checkNotNullExpressionValue(string, (String)((Object)LogoutSpots.b("u", (int)32557, (long)(0x6745592659F9291EL ^ l10))));
                                bl2 = StringsKt.contains$default((CharSequence)string, "-", false, WatermarkWidget, null);
                                if (callSite != null) break block6;
                                if (bl2) break block7;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String string = playerEntity.getGameProfile().name();
                            Intrinsics.checkNotNullExpressionValue(string, (String)((Object)LogoutSpots.b("u", (int)13458, (long)(0x5382D79522262A3L ^ l10))));
                            bl2 = StringsKt.contains$default((CharSequence)string, "_", false, WatermarkWidget, null);
                            if (callSite != null) break block6;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!bl2) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                bl2 = true;
                break block6;
            }
            bl2 = false;
        }
        return bl2;
    }

    private final void k(MatrixStack matrixStack, long l10) {
        block6: {
            long l11 = l10 = d ^ l10;
            long l12 = l11 ^ 0x2032CE24A1EAL;
            long l13 = l11 ^ 0x3E0094187907L;
            long l14 = l11 ^ 0x3319ECF08C0EL;
            int n10 = (int)(l14 >>> 32);
            long l15 = l14 << 32 >>> 32;
            CallSite callSite = ReflectionInterop.a("A", (long)-7692062190494625725L, (long)l10);
            ArrayList arrayList = Lists.newArrayList((Iterable)e);
            Intrinsics.checkNotNullExpressionValue(arrayList, (String)((Object)LogoutSpots.b("u", (int)8442, (long)(0x790998189D39982DL ^ l10))));
            Iterable iterable = arrayList;
            CallSite callSite2 = callSite;
            boolean bl2 = false;
            for (Object t10 : iterable) {
                float f10;
                KYmOm hPhaseWidget;
                MatrixStack matrixStack2;
                LogoutSpots lw2;
                block8: {
                    KYmOm hn3;
                    block7: {
                        hn3 = (KYmOm)t10;
                        boolean bl3 = false;
                        try {
                            try {
                                if (callSite2 != null) break block6;
                                lw2 = l;
                                matrixStack2 = matrixStack;
                                Intrinsics.checkNotNull(hn3);
                                hPhaseWidget = hn3;
                                if (!l.s(l13)) break block7;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f10 = 1.0f - (float)(Mc.Z() - hn3.J()) / (l.Y(l12) * 1000.0f);
                            break block8;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    f10 = Math.max(0.4f, 1.0f - (float)(Mc.Z() - hn3.J()) / 800.0f);
                }
                float f11 = f10;
                lw2.s(matrixStack2, hPhaseWidget, n10, l15, f11);
                if (callSite2 == null) continue;
                break;
            }
            if (l10 > 0L) {
                // empty if block
            }
        }
    }

    private final void s(MatrixStack matrixStack, KYmOm hPhaseWidget, int n10, long l10, float f10) {
        long l11;
        long l12 = l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ d;
        long l13 = l12 ^ 0x64BBCF124339L;
        long l14 = l12 ^ 0x67611AF4899DL;
        long l15 = l12 ^ 0x7E89FD39294DL;
        int n11 = (int)(l15 >>> 48);
        int n12 = (int)(l15 << 16 >>> 48);
        int n13 = (int)(l15 << 32 >>> 32);
        long l16 = l12 ^ 0x20A38BBDC801L;
        long l17 = l12 ^ 0x7658D24927FAL;
        long l18 = l17 >>> 16;
        int n14 = (int)(l17 << 48 >>> 48);
        long l19 = l12 ^ 0x659586CBD68CL;
        long l20 = l12 ^ 0x1B2476B15ABBL;
        PlayerEntity playerEntity = hPhaseWidget.W();
        EntityRenderer entityRenderer = Mc.H((short)n11, (short)n12, n13).getEntityRenderDispatcher().getRenderer((Entity)playerEntity);
        Intrinsics.checkNotNull(entityRenderer, (String)((Object)LogoutSpots.b("u", (int)15469, (long)(0x71EC9B699E7F4B28L ^ l11))));
        EntityModel entityModel = ((PlayerEntityRenderer)entityRenderer).getModel();
        Intrinsics.checkNotNullExpressionValue(entityModel, (String)((Object)LogoutSpots.b("u", (int)2957, (long)(0x5D9E2D7F049F7CEAL ^ l11))));
        PlayerEntityModel playerEntityModel = (PlayerEntityModel)entityModel;
        EntityRenderState entityRenderState = Mc.H((short)n11, (short)n12, n13).getEntityRenderDispatcher().getRenderer((Entity)playerEntity).getAndUpdateRenderState((Entity)playerEntity, 1.0f);
        Intrinsics.checkNotNull(entityRenderState, (String)((Object)LogoutSpots.b("u", (int)3818, (long)(0x5C9A6FF7B2B979B4L ^ l11))));
        PlayerEntityRenderState playerEntityRenderState = (PlayerEntityRenderState)entityRenderState;
        TextureManager textureManager = Mc.H((short)n11, (short)n12, n13).getTextureManager();
        Intrinsics.checkNotNull(playerEntity, (String)((Object)LogoutSpots.b("u", (int)32103, (long)(0x613B99EED0D68A12L ^ l11))));
        GpuTextureView gpuTextureView = textureManager.getTexture(((OtherClientPlayerEntity)playerEntity).getSkin().body().texturePath()).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)LogoutSpots.b("u", (int)1569, (long)(0x1CB5C6F617437179L ^ l11))));
        entityRenderState = gpuTextureView;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)LogoutSpots.b("u", (int)15013, (long)(0x478D16055ED14DF8L ^ l11))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, (int)LogoutSpots.c("s", (int)24399, (long)(0x402036340A0E06A7L ^ l11)), false, 4, l14, null);
        RenderUtil06 qv2 = new RenderUtil06(l18, (short)n14, ib2, RenderUtil.E.e(l16, ColorPalette.I.O(), f10));
        matrixStack.push();
        Vec3d vec3d = this.W(l19, (Entity)playerEntity);
        double d10 = vec3d.x;
        Camera camera = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        double d11 = d10 - camera.getCameraPos().getX();
        double d12 = vec3d.y;
        Camera camera2 = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera2);
        double d13 = d12 - camera2.getCameraPos().getY();
        double d14 = vec3d.z;
        Camera camera3 = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera3);
        double d15 = d14 - camera3.getCameraPos().getZ();
        matrixStack.translate((float)d11, (float)d13, (float)d15);
        matrixStack.scale(playerEntityRenderState.baseScale, playerEntityRenderState.baseScale, playerEntityRenderState.baseScale);
        this.f(playerEntityRenderState, matrixStack, playerEntityRenderState.bodyYaw, l13);
        matrixStack.scale(-1.0f, -1.0f, 1.0f);
        matrixStack.scale(0.9375f, 0.9375f, 0.9375f);
        matrixStack.translate(0.0f, -1.501f, 0.0f);
        playerEntityModel.setAngles(playerEntityRenderState);
        playerEntityModel.render(matrixStack, (VertexConsumer)qv2, (int)LogoutSpots.c("s", (int)15716, (long)(0xD3267887F0FE489L ^ l11)), 0, ColorPalette.I.O().getRGB());
        PolygonRenderPass.j(ib2, ShaderManager.S.U(), null, l20, null, new MatrixStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor(LogoutSpots.b("u", (int)22516, (long)(0x6CA2DDCDB3A8A086L ^ l11)), entityRenderState)), (int)LogoutSpots.c("s", (int)980, (long)(0x4857086E238DDA37L ^ l11)), null);
        matrixStack.pop();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void f(@NotNull PlayerEntityRenderState state, @NotNull MatrixStack stack, float bodyYaw, long a) {
        block29: {
            block32: {
                block31: {
                    block30: {
                        block25: {
                            block26: {
                                block27: {
                                    block28: {
                                        a = LogoutSpots.d ^ a;
                                        EnumHolder135 = ReflectionInterop.a("A", (long)6518707104972808052L, (long)a);
                                        Intrinsics.checkNotNullParameter(state, (String)LogoutSpots.b("u", (int)30326, (long)(2874557380208361872L ^ a)));
                                        var6_5 = EnumHolder135;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        Intrinsics.checkNotNullParameter(stack, (String)LogoutSpots.b("u", (int)1859, (long)(1481459322607661201L ^ a)));
                                                        Proxy = state.isGliding;
                                                        if (var6_5 != null) break block25;
                                                        if (Proxy == 0) break block26;
                                                    }
                                                    catch (NoWhenBranchMatchedException ShaderManager) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - bodyYaw));
                                                    Internal36 = state.usingRiptide;
                                                    if (a <= 0L || var6_5 != null) break block27;
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (Internal36) break block28;
                                            }
                                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(state.getGlidingProgress() * (-90.0f - state.pitch)));
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    Internal36 = state.applyFlyingRotation;
                                }
                                try {
                                    try {
                                        if (!Internal36) break block29;
                                        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotation(state.flyingRotation));
                                        if (var6_5 == null) break block29;
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ReflectionInterop.a("A", (Object)new int[5], (long)6501154691024066947L, (long)a);
                                }
                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            Proxy = (cfr_temp_0 = state.leaningPitch - 0.0f) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                        }
                        try {
                            try {
                                if (Proxy > 0) {
                                    stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - bodyYaw));
                                    ItemUtil10 = stack;
                                    v10 = RotationAxis.POSITIVE_X;
                                    v11 = state.leaningPitch;
                                    v12 = 0.0f;
                                    if (!state.touchingWater) break block30;
                                }
                                ** GOTO lbl108
                            }
                            catch (NoWhenBranchMatchedException v13) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v14 = -90.0f - state.pitch;
                            break block31;
                        }
                        catch (NoWhenBranchMatchedException v15) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    v14 = -90.0f;
                }
                try {
                    try {
                        ItemUtil10.multiply((Quaternionfc)v10.rotationDegrees(MathHelper.lerp((float)v11, (float)v12, (float)v14)));
                        v16 = var6_5;
                        if (a > 0L) {
                            if (v16 != null) break block32;
                            if (!state.isSwimming) break block29;
                        }
                        ** GOTO lbl107
                    }
                    catch (NoWhenBranchMatchedException v17) {
                        throw new NoWhenBranchMatchedException();
                    }
                    stack.translate(0.0f, -1.0f, 0.3f);
                }
                catch (NoWhenBranchMatchedException v18) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (a <= 0L) break block29;
                v16 = var6_5;
lbl107:
                // WatermarkWidget sources

                if (v16 == null) break block29;
lbl108:
                // WatermarkWidget sources

                stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - bodyYaw));
            }
            catch (NoWhenBranchMatchedException v19) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private static final boolean y(PlayerListS2CPacket.Entry entry, KYmOm hPhaseWidget) {
        boolean bl2;
        UUID uUID;
        UUID uUID2;
        int n10;
        int n11;
        int n12;
        long l10;
        long l11;
        block7: {
            block6: {
                long l12 = l11 = d ^ 0x3AF228A828EL;
                l10 = l12 ^ 0x3B2F3006F623L;
                long l13 = l12 ^ 0x6C7B6BC417DBL;
                n12 = (int)(l13 >>> 32);
                n11 = (int)(l13 << 32 >>> 48);
                n10 = (int)(l13 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-4587950567075969705L, (long)l11);
                long cfr_ignored_0 = 0x1CBF1F605FC25FD5L ^ l11;
                Intrinsics.checkNotNullParameter(hPhaseWidget, "it");
                CallSite callSite2 = callSite;
                try {
                    GameProfile gameProfile;
                    try {
                        uUID2 = hPhaseWidget.u();
                        if (callSite2 != null || (gameProfile = entry.profile()) == null) break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uUID = gameProfile.id();
                    break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            uUID = null;
        }
        if (Intrinsics.areEqual(uUID2, uUID)) {
            ModuleBase k92 = l;
            ModuleBase k93 = l;
            long cfr_ignoredFixall = 0x56B86B6E710567D5L ^ l11;
            Object[] objectArray = new Object[4];
            long cfr_ignored_2 = 0x70524D568B6FA169L ^ l11;
            Intrinsics.checkNotNullExpressionValue(hPhaseWidget.W().getName().getString(), "getString(...)");
            objectArray[1] = (int)hPhaseWidget.W().getX();
            objectArray[WatermarkWidget] = (int)hPhaseWidget.W().getY();
            objectArray[3] = (int)hPhaseWidget.W().getZ();
            ItemUtil07.F(k92, n12, n11, ItemUtil07.r(k93, "login", objectArray, false, 4, l10, null), false, WatermarkWidget, null, n10);
            bl2 = true;
        } else {
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Z(Function1 function1, Object object) {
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
                        LogoutSpots.d = KeyCombiner.a(-8318457877009184751L, 4430830729123914691L, MethodHandles.lookup().lookupClass()).a(117948600841885L);
                        EnumHolder135 = var20 = LogoutSpots.d ^ 118875243462361L;
                        var22Fixall = EnumHolder135 ^ 135448938795782L;
                        var24_2 = EnumHolder135 ^ 57498172999844L;
                        var26_3 = EnumHolder135 ^ 121473304205875L;
                        var28_4 = EnumHolder135 ^ 9120993927639L;
                        var30_5 = EnumHolder135 ^ 101465596255680L;
                        var32_6 = EnumHolder135 ^ 62578528654188L;
                        var34_7 = EnumHolder135 ^ 116570207920354L;
                        LogoutSpots.k = new HashMap<K, V>(13);
                        var11_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_9 = 1; var12_9 < 8; ++var12_9) {
                            Internal36 = Internal36;
                            Internal36[var12_9] = (byte)(var20 << var12_9 * 8 >>> 56);
                        }
                        var11_8.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_10 = new String[49];
                        var16_11 = 0;
                        var15_12 = "\u00e02\u00cb\u00c8\u00b5\u000e3\u00aa]U\u00d1M\\\u00a0B\u0003\u00ee\u00b2\u00ca\u008d[\u00ce\u009e\u00dc-\u00d7\u00a6\u00fd\u00eao$\u00c8\u0081^\u00a3^\u001e\u00c5M\u00f8\u00ae\u00f6o2x\u0098\u00aer\u00b5\u00f9V\u00eb\u00d8\u009f\u0086B\u00caC$F^:\u00e1\u00ef\r\u00fc\u0082\u00f1\u00cc\u00c7@\u00d7\u00bc1\"\u0084\n\u00ba\u00ad\u0005K@\u000f\u0093\"\u0012P\u0010!!h\u00bb\u0084\u0002\u009b\u00ca\u00c8\u0090\u001c\u00c4\u00aa\u00ac\n\u00f5+\u0086\u001c\u00b6\u00b6n\u0085\u009f\u00c2\u00ff\u00f6\u00c7\u00f7&\u00ec^ \u0098qW\u0098\u0019\u0094\u008cg=\u00c1I^\u00eeA\u00b8\u00c7T\u00d1=qdz\u00d8\u0019$\u00cb\f\u00e6&Bh\u00d2\u0010\u00f3V/\u00a1a-\u0006\u0082\u00c3\u0098?\u00ef\u00dd\u0081\u0092\u00d3 \u00cd\u008b\u00aa\u00ec@w\u0013\u00ab:\u00fc\u00ba\u009c\u009a\n\u00c1Vl\u00ad\u00e1\u00e1\u00e0~\bN<Particles\u00ea\u0081\u0087\u00a1- \r\u00cc\u0091\u001f\u0006\u0005di\u00dc^\u00e0z\u0004l!\u0016\u00be\u00fax\u00d5X\u00d1\u00d6\u00b4\u00d0\u00f9I\u00a5\u00de\u00ea\u00e2Q\u0018\u009a\u0088\u00bd\u0092\u00ea\u0091\u0088\u00b9\u00d3\u00a9\u009a\u0005\u0082\u00da\u00cc\u001c\u008f\u000b\u00f3\u00c5l\u00c8\u0019\u0094 \u009b\u00ed\u0005,\u000b\u00a3\u0090.\u008a^\u00fe.\u0097\u0001V2\u00d5\u0088\u00c8\u00fc\u00c6;\u0099\u00dar1\u0096 \"\u0099\u00bd\u0018 \u00c2\u000b\u00af\u00c1\u00f7\u00e7\u00b3\u0098\u00f1\u00db\u00d1\u0090\u0080S\u00daj\u0087\u0095\u00de\u0010jX\u00f1\u00a5\u00b3\u00b9\u008d2\u00ba\u008b\u00c1\u0098 \u00aa\u00b0&\u0007\u00e4\u00f2\u00c24\u000fW\u00a6\u00dc\u0007yn \u0014}\u00a4\u00e53\u00f0f'\u00e65Uii\u0080s\u00b0(\u00bf'\u0092\u001c\u0004\r\u00ef\u00c4<\u00b0$o>\u00c9#\u0005\u00ed\u00a6\u00fe\u0083d\u001f\u0095\u00f1:\u00ae)T\u0092'Se\u00e1\u00f1\u0093B\u00a0\u00b8&\u0017 \u00ber\u00f2\n\u00bca4\u0094\u00dd\u007fc\u00d9T-\u001a\u00e9%y\u00ca\u0089\u0093!\u00c2\u00aa\u009dY\u00a8R\u00ed\u0003\u00a5\u00a0 M9\u0012\u00b1O\u00da(\u0014N\u00c3\u00e9\u00b1\u00a1\u00bd\u00f2G\u00d8\u00ac] \u00a0\u0087\u00cc\u00e5\u0087\u001eC$S\u00a1\u00a7\u00fe\u0010\u00af\u0005\u00adH\u0092$#\u00e4\u00bd\u00dcsd\u00bc\u0085\u00e2s s)\u009c\u0015\u0014Y\u008bq\u001cJV/\\P\u0097[\u001e'A\u00f1,\u00bav_\u0088\u000e\u008c\u001bs\u00ae\u00d8\u00cc(\u00c6\u00f7P|\u00f5\u0013N`$\u009f\u00e3;\u00ce\u00c3\u0091\u00d6jX/\u00f8y\u0018\u00b3\u00f1y_\u00ac@\u00b6\u00cd`\u00ceq\u00af\u00c3z\u0099\u0097\u00f5\u00d3\u0010\u0091\u0094\u00a1\u00f90\u00d6>\u00ecC\u00e4\u00d2;E\u00cc*O \u008a\u000b\u00f1\"\u0013v\\\u00c9]4~\u0011y\b\u008f\u0080R\u00b3\u001c\u001bSR\u009e.\\`\u00ca\u0006\u0098\u00fc\u00e6\u00c90\u0003#)\u0087\u00b0\u001c\u00dc\u0014;\u0006\u0095\u001f\u00a3\u00a4\u00e8\u0006|\u00e5b\u00ee\u00dd\u00f7\u0019j\u0014\u00b9\u00ab\u0097+\u00ed\u000b\n\u00cd\u0095gx\u008bo\u00d8\u00f4o\u00ea\u00a3\u0098-MWk\u0018%|\u0085\u0093\u001cx\u0092\u00b0H#\u0096E\u0004\u00ae\u00cc\u00f6\u00d3\u0092\u001e\r\u0015\r\r\u0007\u0010D\u008d6\u00d4\u00afn$y+.\u00d3\u008aD\u007f\u00e5\u00cd\u00a8\u000f\u00dd\u00da\u00b2^\u0015\u00a5\u00a3\u00bd\u0095\u00bd0\u00b4\u00af\u00d4%X#\u00c2P\u00bf\u00b5XV\u00b5T\u00de\u00a3\u008f\u00b0\u00e1\u009f\u0019d\u009f\u00e4\u0082bv\u00de\u00dc\u009fWL\u001b\u0007\u00d0\u00d1\u00b4\u00a9\u0089\u008cGZ\u00df\u00d8\u00c6C \u00ef\u00af\\\u000b\u00b4Z\u00afj\u001d\u00a9k\u00c5u5\u007f>\u0093\u008e\u00bf8\u0019\u00e4\u00f0\u0097g\u00b42\u00b1r^\u00bby\u0082\u00a3\u00e6\u00f5\u0011\u00a4\u0088\u00a6\f\u00b0\u00ee\u00b4R}\u00ffI%\u00c2\u00fe\u00fe\u00d6\u00ee\u00eb^\u009b\u007f\u00eb\u009c\u00e9.\u00dfW\u00b9\u009e\u0090\u00aa\u007f\u001d\u00b5\u00caFQ\u00bcy\u0091 \u00cf\u0096\u008d\u00bc\"\u0088\u00d2\u00f9\u00ae\u0083\u00e8\u0012]\u00ea`[\u00c7W\u0099\u00aal\u00c3\ElytraSwap\u00bdO1\u0007`8\u00190\u00b4\u0092\u00ac\u008e/\u008f\u0096\u00a5\u00c1\u008c\u00ccY\u00d2\u00cf\u00f0\u0085\u00ad\u0019\u00c1\u00a2k\u00b63\u0013\u00a1\u00de\u00d78\u0096\u00e0\u00f7\u00d2a\u00a1b?D\u00a4\u00a6)\u0005\u00b3\u00d6\u00fb\u008fm]Q\u0018[=\u008f\u0010=\u000b\u00af\u00e8\u00fef7\u00996\u008d\u008b\u0015\u00b136\u00aaZ'\u00aa\u00c3(u\u00d6\u00b7\u00aae;\u00e0F\u00e0VU\u00c8\u00d0&\u00b4\u00e2\u00973\u00b7\u00cbE\u00f6\u00c7b\u00c2h\u00b6y\u00be\u00e1\u00d9-\u008d\u009cUFR\u0082\u0091\u00be\u0018q:`\b\u00a2\u00b8\u00d4}\u0095a\u00d8\u0089G\u00f2\u001e\u0097\u00efn\u00c9\u00e6\u00fb\u00ba\u00ad\u00a1\u0018y\u00f6\u00e56\u00b1\u00edpV\u00ec\u00a3\nI\u009e\u0089\u00f2S\u0016\u00ba\u00dd\u00c9\u00cc\u001b%\u00bf0\u00d7\u00b3\">|=\u009e\u00e9c\u007f\u00c3-&3\u007f*\u0018\u0017\u001a\u00a6\u00cf\u00db\u009a\u0093\u00b0\u000e\u00a1\u00af*E\u00d4\\\u00c7\u00c7qcOyJw\u0082ikI\b\u0017f\u0005\u0010?\u00b9\u00e8\u0082\u0015\u00daD\u00ce\u00fe\u0082\u000b\u00ce\u00b9\u00bc}\u00ce \u001a\u009b\u00b6R@~\u00b6j\u00c7A\u00d1\u00d3\u0096_Q\u00bb\u00f0\u000e5\u00dd\u0005\u0000\u0091\u00db\u00cf\u00d3\u00b8I\u00b2\rL\u00db\u0010\u00fd\u00fcQ\u00f8]T\u00f7\u0097Fd\u00a9\u00e8\u001a\\\u00bb\u0092(w\u000e\u0082\u00eb\u00aa\"\u00ab\u00dd\u00f3Xf\u0080/\u009frd$\u0092\u0007\u008c\u001cuQ\u00faI\u0092\u00e7\u001fz\u00a1\u00baot\u00d8\u00e4\u0012\u00b6f<$\u0010\u0018\u0005\u00d0\u00cba\u0000\r*\u00b0 \u00fc\u00ea\u00bd5\u0092\u00d8\u0018\u00c0\u00b0\u00c0\u009f\u00c5\u00c3\u00ef\u001c,\u00afA\u00e0>\u00da\u00f1\u0092Ek\u00ae\u00e8\u0082\u00d0+\u00a4\u0010\u00fby\u00e8~\u00f1\u00ec\u0094dt\u00daV\u00bdW\u00ed\u0087\u00b3 w\u00f69q\u0006\u0093O~\u001e\u0012\u000f\u0017-\u00fa>\u00d3\u00d9mX\u00ce \u007ft \u0013W\u00f0`;\u0085\u0095\u00e1\u0010I\u0088\u00f7?\u0084\u00aan=%\u009b9\u0090\u00fc\u009d\u0083\u0096\u0018\u00a2qo\u00e8\u0094I/\u00bbH\u00c6\u007fV\u00fb\u00ea\u0085\u00a4+l,\u00cd=\u000b\u00f3\u0099 \u009a\u00ac\u00abz\u00cb\u00f0\u00ac?\u0089\u00d0\u00832\u00a3A\u00bf\u00a8\u00853\u00b8\u00a5Q\"\u0098 \n\u00df\u00e5\u00ac\u00e0{\u008du x@\u00b1\u0001\nbu\u00f8\u007fp\u0007]\u0094\u00b9\u009f\u008b[\u0017=f\u001bm\u00a2\u00f7f\u00ef\u00be\u008bh\u000bG'\u0010\u0002\u00c4R\u008a{\u00b0\u009f\u00e4z\u00e3\u00ee\u008c\u00c1\u00f4\u000e\u00a6(\u00a3v\u009a\u00b8\u00ae\u00b4\u0099X$\u00fc\u0085\u00c3\u0000\u00e2z/=+TJ@\u00f0'k{\u0005}z\u00dd\u00bf\u00a3\u0080\u0018\u00a5\u00fb\u009e\u00c4\u008a\u00d1\u00e4 \u0089A\u00f2@\u00e9\u0087:\u00b7\u001dZ\u0015\u00f2\u00bb\u00a9\u00d5\u00f7\u00ea\u00d2B\u00b0\u00f71\u00be*'\u00e0\"K\u001cy\u00ef7\u0010\u008f\u0095K\u00de?\u00d104\u000e\\\n\u0087\u00f0\u0005\u0092\u00c1\u00a0y\u00b6\u00e9?\u0003C\u00e1\u00a2;\u00eam-Z\u0094\u0016\u00f6IH\u00aeZ\u0002\u00af\u0000l\u00a3\u0006;\u00e6\u00ed\u0093\u00a8\u00b0_\u00b0\u00ab -\u00dd.\u0012\u0019\u00bc\u008d\u00d4\u00a68\u00b3e\u00f4\u008b\u0001\u00c5\u00f6\"E\u0081\u0004:\u00d3\u00b3K\u0098\u001f\bSk\u00d3c\u00ab3\u00c5\u0092\u00a0\u00f2^(*\u00e4=L\u0001i\u00ce\u00cc\u008a\u0097\u0012\")&U\u00a4R\u0099Xu\u00b4\u0010\u00e5\u00b5u\u0006M\u00ea\u0093\u00b2\u0098\u0099\u0000\u00cc\u00b77:<\u0090\\I\u00ca\u00f5J\u00b9\u00ec\u0094\u00d3\u00af\u00dd\u0098\u00a8\t'y\"p\u0085\u00af\u00a6\u001c\u000eC\u0011\u0004w\u0010\u001a\u00c6\u00d5[\u000e\u00cb\u00f67w\u00c6\u0083\u000b\u0016\u008d`\u008a< \u0080s\u00b5\u0080J)w\u0095C\u00e2O9\u0099\u00b1%\u0086y^\u009d\u00eeo\u00b7\u0006\u00dft4\u00c0\u001c\u00bb6\u00bf\u009b(\u0095|\u0092%i\u00a8G\AutoTool\u00a3\u00a5\u00f8\u0095[\u009a\u0011\u0017,\u00ee\u00e4$\u00bb\u00af\u007fp\u0017bHE\u00b9\u0096\u00dci\r\u00ee\u00a2\u00f2h2\u00be\u0018o\u00e0\u00d7\u00b3\u009ev\u009da\u000fk\u00c4`\u008c\u0006>\t\u009c\u0013G|s\u00ed1\u00fe";
                        var17_13 = "\u00e02\u00cb\u00c8\u00b5\u000e3\u00aa]U\u00d1M\\\u00a0B\u0003\u00ee\u00b2\u00ca\u008d[\u00ce\u009e\u00dc-\u00d7\u00a6\u00fd\u00eao$\u00c8\u0081^\u00a3^\u001e\u00c5M\u00f8\u00ae\u00f6o2x\u0098\u00aer\u00b5\u00f9V\u00eb\u00d8\u009f\u0086B\u00caC$F^:\u00e1\u00ef\r\u00fc\u0082\u00f1\u00cc\u00c7@\u00d7\u00bc1\"\u0084\n\u00ba\u00ad\u0005K@\u000f\u0093\"\u0012P\u0010!!h\u00bb\u0084\u0002\u009b\u00ca\u00c8\u0090\u001c\u00c4\u00aa\u00ac\n\u00f5+\u0086\u001c\u00b6\u00b6n\u0085\u009f\u00c2\u00ff\u00f6\u00c7\u00f7&\u00ec^ \u0098qW\u0098\u0019\u0094\u008cg=\u00c1I^\u00eeA\u00b8\u00c7T\u00d1=qdz\u00d8\u0019$\u00cb\f\u00e6&Bh\u00d2\u0010\u00f3V/\u00a1a-\u0006\u0082\u00c3\u0098?\u00ef\u00dd\u0081\u0092\u00d3 \u00cd\u008b\u00aa\u00ec@w\u0013\u00ab:\u00fc\u00ba\u009c\u009a\n\u00c1Vl\u00ad\u00e1\u00e1\u00e0~\bN<Particles\u00ea\u0081\u0087\u00a1- \r\u00cc\u0091\u001f\u0006\u0005di\u00dc^\u00e0z\u0004l!\u0016\u00be\u00fax\u00d5X\u00d1\u00d6\u00b4\u00d0\u00f9I\u00a5\u00de\u00ea\u00e2Q\u0018\u009a\u0088\u00bd\u0092\u00ea\u0091\u0088\u00b9\u00d3\u00a9\u009a\u0005\u0082\u00da\u00cc\u001c\u008f\u000b\u00f3\u00c5l\u00c8\u0019\u0094 \u009b\u00ed\u0005,\u000b\u00a3\u0090.\u008a^\u00fe.\u0097\u0001V2\u00d5\u0088\u00c8\u00fc\u00c6;\u0099\u00dar1\u0096 \"\u0099\u00bd\u0018 \u00c2\u000b\u00af\u00c1\u00f7\u00e7\u00b3\u0098\u00f1\u00db\u00d1\u0090\u0080S\u00daj\u0087\u0095\u00de\u0010jX\u00f1\u00a5\u00b3\u00b9\u008d2\u00ba\u008b\u00c1\u0098 \u00aa\u00b0&\u0007\u00e4\u00f2\u00c24\u000fW\u00a6\u00dc\u0007yn \u0014}\u00a4\u00e53\u00f0f'\u00e65Uii\u0080s\u00b0(\u00bf'\u0092\u001c\u0004\r\u00ef\u00c4<\u00b0$o>\u00c9#\u0005\u00ed\u00a6\u00fe\u0083d\u001f\u0095\u00f1:\u00ae)T\u0092'Se\u00e1\u00f1\u0093B\u00a0\u00b8&\u0017 \u00ber\u00f2\n\u00bca4\u0094\u00dd\u007fc\u00d9T-\u001a\u00e9%y\u00ca\u0089\u0093!\u00c2\u00aa\u009dY\u00a8R\u00ed\u0003\u00a5\u00a0 M9\u0012\u00b1O\u00da(\u0014N\u00c3\u00e9\u00b1\u00a1\u00bd\u00f2G\u00d8\u00ac] \u00a0\u0087\u00cc\u00e5\u0087\u001eC$S\u00a1\u00a7\u00fe\u0010\u00af\u0005\u00adH\u0092$#\u00e4\u00bd\u00dcsd\u00bc\u0085\u00e2s s)\u009c\u0015\u0014Y\u008bq\u001cJV/\\P\u0097[\u001e'A\u00f1,\u00bav_\u0088\u000e\u008c\u001bs\u00ae\u00d8\u00cc(\u00c6\u00f7P|\u00f5\u0013N`$\u009f\u00e3;\u00ce\u00c3\u0091\u00d6jX/\u00f8y\u0018\u00b3\u00f1y_\u00ac@\u00b6\u00cd`\u00ceq\u00af\u00c3z\u0099\u0097\u00f5\u00d3\u0010\u0091\u0094\u00a1\u00f90\u00d6>\u00ecC\u00e4\u00d2;E\u00cc*O \u008a\u000b\u00f1\"\u0013v\\\u00c9]4~\u0011y\b\u008f\u0080R\u00b3\u001c\u001bSR\u009e.\\`\u00ca\u0006\u0098\u00fc\u00e6\u00c90\u0003#)\u0087\u00b0\u001c\u00dc\u0014;\u0006\u0095\u001f\u00a3\u00a4\u00e8\u0006|\u00e5b\u00ee\u00dd\u00f7\u0019j\u0014\u00b9\u00ab\u0097+\u00ed\u000b\n\u00cd\u0095gx\u008bo\u00d8\u00f4o\u00ea\u00a3\u0098-MWk\u0018%|\u0085\u0093\u001cx\u0092\u00b0H#\u0096E\u0004\u00ae\u00cc\u00f6\u00d3\u0092\u001e\r\u0015\r\r\u0007\u0010D\u008d6\u00d4\u00afn$y+.\u00d3\u008aD\u007f\u00e5\u00cd\u00a8\u000f\u00dd\u00da\u00b2^\u0015\u00a5\u00a3\u00bd\u0095\u00bd0\u00b4\u00af\u00d4%X#\u00c2P\u00bf\u00b5XV\u00b5T\u00de\u00a3\u008f\u00b0\u00e1\u009f\u0019d\u009f\u00e4\u0082bv\u00de\u00dc\u009fWL\u001b\u0007\u00d0\u00d1\u00b4\u00a9\u0089\u008cGZ\u00df\u00d8\u00c6C \u00ef\u00af\\\u000b\u00b4Z\u00afj\u001d\u00a9k\u00c5u5\u007f>\u0093\u008e\u00bf8\u0019\u00e4\u00f0\u0097g\u00b42\u00b1r^\u00bby\u0082\u00a3\u00e6\u00f5\u0011\u00a4\u0088\u00a6\f\u00b0\u00ee\u00b4R}\u00ffI%\u00c2\u00fe\u00fe\u00d6\u00ee\u00eb^\u009b\u007f\u00eb\u009c\u00e9.\u00dfW\u00b9\u009e\u0090\u00aa\u007f\u001d\u00b5\u00caFQ\u00bcy\u0091 \u00cf\u0096\u008d\u00bc\"\u0088\u00d2\u00f9\u00ae\u0083\u00e8\u0012]\u00ea`[\u00c7W\u0099\u00aal\u00c3\ElytraSwap\u00bdO1\u0007`8\u00190\u00b4\u0092\u00ac\u008e/\u008f\u0096\u00a5\u00c1\u008c\u00ccY\u00d2\u00cf\u00f0\u0085\u00ad\u0019\u00c1\u00a2k\u00b63\u0013\u00a1\u00de\u00d78\u0096\u00e0\u00f7\u00d2a\u00a1b?D\u00a4\u00a6)\u0005\u00b3\u00d6\u00fb\u008fm]Q\u0018[=\u008f\u0010=\u000b\u00af\u00e8\u00fef7\u00996\u008d\u008b\u0015\u00b136\u00aaZ'\u00aa\u00c3(u\u00d6\u00b7\u00aae;\u00e0F\u00e0VU\u00c8\u00d0&\u00b4\u00e2\u00973\u00b7\u00cbE\u00f6\u00c7b\u00c2h\u00b6y\u00be\u00e1\u00d9-\u008d\u009cUFR\u0082\u0091\u00be\u0018q:`\b\u00a2\u00b8\u00d4}\u0095a\u00d8\u0089G\u00f2\u001e\u0097\u00efn\u00c9\u00e6\u00fb\u00ba\u00ad\u00a1\u0018y\u00f6\u00e56\u00b1\u00edpV\u00ec\u00a3\nI\u009e\u0089\u00f2S\u0016\u00ba\u00dd\u00c9\u00cc\u001b%\u00bf0\u00d7\u00b3\">|=\u009e\u00e9c\u007f\u00c3-&3\u007f*\u0018\u0017\u001a\u00a6\u00cf\u00db\u009a\u0093\u00b0\u000e\u00a1\u00af*E\u00d4\\\u00c7\u00c7qcOyJw\u0082ikI\b\u0017f\u0005\u0010?\u00b9\u00e8\u0082\u0015\u00daD\u00ce\u00fe\u0082\u000b\u00ce\u00b9\u00bc}\u00ce \u001a\u009b\u00b6R@~\u00b6j\u00c7A\u00d1\u00d3\u0096_Q\u00bb\u00f0\u000e5\u00dd\u0005\u0000\u0091\u00db\u00cf\u00d3\u00b8I\u00b2\rL\u00db\u0010\u00fd\u00fcQ\u00f8]T\u00f7\u0097Fd\u00a9\u00e8\u001a\\\u00bb\u0092(w\u000e\u0082\u00eb\u00aa\"\u00ab\u00dd\u00f3Xf\u0080/\u009frd$\u0092\u0007\u008c\u001cuQ\u00faI\u0092\u00e7\u001fz\u00a1\u00baot\u00d8\u00e4\u0012\u00b6f<$\u0010\u0018\u0005\u00d0\u00cba\u0000\r*\u00b0 \u00fc\u00ea\u00bd5\u0092\u00d8\u0018\u00c0\u00b0\u00c0\u009f\u00c5\u00c3\u00ef\u001c,\u00afA\u00e0>\u00da\u00f1\u0092Ek\u00ae\u00e8\u0082\u00d0+\u00a4\u0010\u00fby\u00e8~\u00f1\u00ec\u0094dt\u00daV\u00bdW\u00ed\u0087\u00b3 w\u00f69q\u0006\u0093O~\u001e\u0012\u000f\u0017-\u00fa>\u00d3\u00d9mX\u00ce \u007ft \u0013W\u00f0`;\u0085\u0095\u00e1\u0010I\u0088\u00f7?\u0084\u00aan=%\u009b9\u0090\u00fc\u009d\u0083\u0096\u0018\u00a2qo\u00e8\u0094I/\u00bbH\u00c6\u007fV\u00fb\u00ea\u0085\u00a4+l,\u00cd=\u000b\u00f3\u0099 \u009a\u00ac\u00abz\u00cb\u00f0\u00ac?\u0089\u00d0\u00832\u00a3A\u00bf\u00a8\u00853\u00b8\u00a5Q\"\u0098 \n\u00df\u00e5\u00ac\u00e0{\u008du x@\u00b1\u0001\nbu\u00f8\u007fp\u0007]\u0094\u00b9\u009f\u008b[\u0017=f\u001bm\u00a2\u00f7f\u00ef\u00be\u008bh\u000bG'\u0010\u0002\u00c4R\u008a{\u00b0\u009f\u00e4z\u00e3\u00ee\u008c\u00c1\u00f4\u000e\u00a6(\u00a3v\u009a\u00b8\u00ae\u00b4\u0099X$\u00fc\u0085\u00c3\u0000\u00e2z/=+TJ@\u00f0'k{\u0005}z\u00dd\u00bf\u00a3\u0080\u0018\u00a5\u00fb\u009e\u00c4\u008a\u00d1\u00e4 \u0089A\u00f2@\u00e9\u0087:\u00b7\u001dZ\u0015\u00f2\u00bb\u00a9\u00d5\u00f7\u00ea\u00d2B\u00b0\u00f71\u00be*'\u00e0\"K\u001cy\u00ef7\u0010\u008f\u0095K\u00de?\u00d104\u000e\\\n\u0087\u00f0\u0005\u0092\u00c1\u00a0y\u00b6\u00e9?\u0003C\u00e1\u00a2;\u00eam-Z\u0094\u0016\u00f6IH\u00aeZ\u0002\u00af\u0000l\u00a3\u0006;\u00e6\u00ed\u0093\u00a8\u00b0_\u00b0\u00ab -\u00dd.\u0012\u0019\u00bc\u008d\u00d4\u00a68\u00b3e\u00f4\u008b\u0001\u00c5\u00f6\"E\u0081\u0004:\u00d3\u00b3K\u0098\u001f\bSk\u00d3c\u00ab3\u00c5\u0092\u00a0\u00f2^(*\u00e4=L\u0001i\u00ce\u00cc\u008a\u0097\u0012\")&U\u00a4R\u0099Xu\u00b4\u0010\u00e5\u00b5u\u0006M\u00ea\u0093\u00b2\u0098\u0099\u0000\u00cc\u00b77:<\u0090\\I\u00ca\u00f5J\u00b9\u00ec\u0094\u00d3\u00af\u00dd\u0098\u00a8\t'y\"p\u0085\u00af\u00a6\u001c\u000eC\u0011\u0004w\u0010\u001a\u00c6\u00d5[\u000e\u00cb\u00f67w\u00c6\u0083\u000b\u0016\u008d`\u008a< \u0080s\u00b5\u0080J)w\u0095C\u00e2O9\u0099\u00b1%\u0086y^\u009d\u00eeo\u00b7\u0006\u00dft4\u00c0\u001c\u00bb6\u00bf\u009b(\u0095|\u0092%i\u00a8G\AutoTool\u00a3\u00a5\u00f8\u0095[\u009a\u0011\u0017,\u00ee\u00e4$\u00bb\u00af\u007fp\u0017bHE\u00b9\u0096\u00dci\r\u00ee\u00a2\u00f2h2\u00be\u0018o\u00e0\u00d7\u00b3\u009ev\u009da\u000fk\u00c4`\u008c\u0006>\t\u009c\u0013G|s\u00ed1\u00fe".length();
                        var14_14 = 120;
                        var13_15 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_15;
                            EnumHolder136 = var15_12.substring(ReflectionUtil156, ReflectionUtil156 + var14_14);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = LogoutSpots.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "\u009bJ\u00de\u00d8\u00f3*u\u00c7\u00b1\u00a8eF\u0093\u0004p,\u0010t\u007fS\u00b7\u00af\u00c1(V\u0092\u009au2\u00fd\u009f\u0088\u0006\u00c5f\u00e7\u00c2\u009dq\u00c0\u00ce \u00d5\u00cbX=\f\u00c3^gVp,\u00b65U\u00f8\\a\u0082H1^\u00cbP\r(=\u00c3\u00b2\u00e6\u0013F\u00d6\u00d0\b\u00eb\u0091\u00b1ekj\u0097\u00c9\u00b5\u00e6\u00d4*\u00a4]\u000e\u00f2\u00e76h\u00bf=\u0092\u00e5\u001f\u00c5{DI\u0083\u00ac(&S\u0082\u009e\u00b6p\u00e0P\u00a68\u0010\u0005d\u00ae\u00ac\u0089\u00b7\u00ab0\u008ax\u00da\u000f`\u00fd&Z\u0085\u001a\u00bex\u00fdW\u00f4\u00ea3\u00aa\u00d6\u0081~,Tz\u0086=\u008c\u00c4\u00d2\u00af\u009e;\u0004b\u008a\u00bb\u00f4l=\u0093\u00f5\u00d0\u00f1)\u00c0tmy\u00ce\u00b8\u00c9l\u00ac\u00d9j\u0086J\u00dc\u0002=\u00f6\u00a0B\u008a\u009a\u0006\u0011\u00b9y\u00ed\\V\u00de@\u00d13\u000f/IT\u00e4\u00e4\"J\u00f4\u0098M\u00d9vF\u00bd\u00e4lmr\u0085\u00c15\u0086\u001c)K\u00e7\u008f\u0015\u00d3\u00f3\u00e2\u00cd\u00d41r\u00fe4MYum\u0085\u0091w\u00d1\u0090vf\u00dfgX\u00a0\u009b\u009e\u00ae\u0080\bB\u00da\u0099,\u0001\u0016\u000b\u00d575\r~\u00c7$\u0088@\u0004d\u00d2`\u008b\u008b\u00e6\u00d7\u00a0\u00e4\u008a\u00d7\bGn\u00aa\u0081\u00fd)\u009cFL\u001aX\u00f9$\u008d\u00b2\u009b";
                            var17_13 = "\u009bJ\u00de\u00d8\u00f3*u\u00c7\u00b1\u00a8eF\u0093\u0004p,\u0010t\u007fS\u00b7\u00af\u00c1(V\u0092\u009au2\u00fd\u009f\u0088\u0006\u00c5f\u00e7\u00c2\u009dq\u00c0\u00ce \u00d5\u00cbX=\f\u00c3^gVp,\u00b65U\u00f8\\a\u0082H1^\u00cbP\r(=\u00c3\u00b2\u00e6\u0013F\u00d6\u00d0\b\u00eb\u0091\u00b1ekj\u0097\u00c9\u00b5\u00e6\u00d4*\u00a4]\u000e\u00f2\u00e76h\u00bf=\u0092\u00e5\u001f\u00c5{DI\u0083\u00ac(&S\u0082\u009e\u00b6p\u00e0P\u00a68\u0010\u0005d\u00ae\u00ac\u0089\u00b7\u00ab0\u008ax\u00da\u000f`\u00fd&Z\u0085\u001a\u00bex\u00fdW\u00f4\u00ea3\u00aa\u00d6\u0081~,Tz\u0086=\u008c\u00c4\u00d2\u00af\u009e;\u0004b\u008a\u00bb\u00f4l=\u0093\u00f5\u00d0\u00f1)\u00c0tmy\u00ce\u00b8\u00c9l\u00ac\u00d9j\u0086J\u00dc\u0002=\u00f6\u00a0B\u008a\u009a\u0006\u0011\u00b9y\u00ed\\V\u00de@\u00d13\u000f/IT\u00e4\u00e4\"J\u00f4\u0098M\u00d9vF\u00bd\u00e4lmr\u0085\u00c15\u0086\u001c)K\u00e7\u008f\u0015\u00d3\u00f3\u00e2\u00cd\u00d41r\u00fe4MYum\u0085\u0091w\u00d1\u0090vf\u00dfgX\u00a0\u009b\u009e\u00ae\u0080\bB\u00da\u0099,\u0001\u0016\u000b\u00d575\r~\u00c7$\u0088@\u0004d\u00d2`\u008b\u008b\u00e6\u00d7\u00a0\u00e4\u008a\u00d7\bGn\u00aa\u0081\u00fd)\u009cFL\u001aX\u00f9$\u008d\u00b2\u009b".length();
                            var14_14 = 56;
                            var13_15 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_15;
                                EnumHolder136 = var15_12.substring(ReflectionUtil157, ReflectionUtil157 + var14_14);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = LogoutSpots.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_16 = var11_8.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                LogoutSpots.f = var18_10;
                LogoutSpots.g = new String[49];
                LogoutSpots.q = new HashMap<K, V>(13);
                var0_17 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_18 = 1; var1_18 < 8; ++var1_18) {
                    v10 = v10;
                    v10[var1_18] = (byte)(var20 << var1_18 * 8 >>> 56);
                }
                var0_17.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_19 = new long[20];
                var3_20 = 0;
                var4_21 = "\b\rX?\u00feo4l^\u0082\u008c\u0088\u0090\u00b9\rP\u00b4\f\u008a\u00a2V;\u00c5\u00f6\u00dc\u00daz\u00d3\u00af\u008d\u001f73\n\u0097\u0098\u00aeKN\u00ac\u008d\t\u0001gi\u00ba\u00d0V\u00ae\u00dd\u0013\u00e2\u00b1\u00813f\u00cd\u00cdO\u00f9;\u00c6\u0006\u008f\u00a4\\gKR)\u0094\u00c9e\u00d2\u00a1\u00d0\u00f96#\u0096\u009b5\u008f\u0001\u00cda\u0012\u0017:P\u000f\u00f8\u0007<\n\f<*\u001bJ\u00c8\u009aiLj\u00ea&o\u000f\u0092cm\u00f9^!\u0097\u009d\u001f\u00ef\u000e\u00b8\u00ff\u00b1-`\u001c\u00b8\u00ed\u00c3T\u00df~\u00cb\u00ee(b\u0083\u00e17\u00f1\u00c2\u0088b\u00a4";
                var5_22 = "\b\rX?\u00feo4l^\u0082\u008c\u0088\u0090\u00b9\rP\u00b4\f\u008a\u00a2V;\u00c5\u00f6\u00dc\u00daz\u00d3\u00af\u008d\u001f73\n\u0097\u0098\u00aeKN\u00ac\u008d\t\u0001gi\u00ba\u00d0V\u00ae\u00dd\u0013\u00e2\u00b1\u00813f\u00cd\u00cdO\u00f9;\u00c6\u0006\u008f\u00a4\\gKR)\u0094\u00c9e\u00d2\u00a1\u00d0\u00f96#\u0096\u009b5\u008f\u0001\u00cda\u0012\u0017:P\u000f\u00f8\u0007<\n\f<*\u001bJ\u00c8\u009aiLj\u00ea&o\u000f\u0092cm\u00f9^!\u0097\u009d\u001f\u00ef\u000e\u00b8\u00ff\u00b1-`\u001c\u00b8\u00ed\u00c3T\u00df~\u00cb\u00ee(b\u0083\u00e17\u00f1\u00c2\u0088b\u00a4".length();
                var2_23 = 0;
                while (true) {
                    var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                    v11 = var6_19;
                    v12 = var3_20++;
                    v13 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "\u0080.\u00a0\r\u0082u\u0084,\u00b1\u00c1\u0011\u00d0\u0015V\u001b\u00d4";
                    var5_22 = "\u0080.\u00a0\r\u0082u\u0084,\u00b1\u00c1\u0011\u00d0\u0015V\u001b\u00d4".length();
                    var2_23 = 0;
                    while (true) {
                        var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                        v11 = var6_19;
                        v12 = var3_20++;
                        v13 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_23 < var5_22) ** continue;
                    break block21;
                    break;
                }
            }
            var8_25 = v13;
            var10_26 = var0_17.doFinal(new byte[]{(byte)(var8_25 >>> 56), (byte)(var8_25 >>> 48), (byte)(var8_25 >>> 40), (byte)(var8_25 >>> 32), (byte)(var8_25 >>> 24), (byte)(var8_25 >>> 16), (byte)(var8_25 >>> 8), (byte)var8_25});
            v15 = ((long)var10_26[0] & 255L) << 56 | ((long)var10_26[1] & 255L) << 48 | ((long)var10_26[WatermarkWidget] & 255L) << 40 | ((long)var10_26[3] & 255L) << 32 | ((long)var10_26[4] & 255L) << 24 | ((long)var10_26[5] & 255L) << 16 | ((long)var10_26[6] & 255L) << 8 | (long)var10_26[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        LogoutSpots.m = var6_19;
        LogoutSpots.o = new Integer[20];
        5049520827057389551L ^ var20;
        var36_27 = new KProperty[7];
        4627886163955603117L ^ var20;
        3711528891034544677L ^ var20;
        var36_27[0] = Reflection.property1(new PropertyReference1Impl(LogoutSpots.class, "renderMode", "getRenderMode()Lsu/catlean/EnumHolder100;", 0));
        275506545051204368L ^ var20;
        1521373098968226773L ^ var20;
        var36_27[1] = Reflection.property1(new PropertyReference1Impl(LogoutSpots.class, "color", "getColor()Ljava/awt/Color;", 0));
        728771861864694479L ^ var20;
        257578377813922197L ^ var20;
        var36_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(LogoutSpots.class, "friends", "getFriends()Z", 0));
        8171809352883382577L ^ var20;
        5154021017276804661L ^ var20;
        var36_27[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(LogoutSpots.class, "hDistance", "getHDistance()I", 0));
        9137320947447171572L ^ var20;
        6116285074842485701L ^ var20;
        var36_27[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(LogoutSpots.class, "vDistance", "getVDistance()I", 0));
        2559176478782981118L ^ var20;
        2377624256507741696L ^ var20;
        var36_27[5] = Reflection.property1(new PropertyReference1Impl(LogoutSpots.class, "timeOut", "getTimeOut()Z", 0));
        4618883531398203062L ^ var20;
        15590595175845328L ^ var20;
        5053637378918231423L ^ var20;
        var36_27[6] = Reflection.property1(new PropertyReference1Impl(LogoutSpots.class, "timeOutValue", "getTimeOutValue()F", 0));
        LogoutSpots.c = var36_27;
        LogoutSpots.l = new LogoutSpots(var32_6);
        9167483710068835240L ^ var20;
        8230990499310449450L ^ var20;
        LogoutSpots.y = SettingFactory.M((ModuleApi)LogoutSpots.l, "render-mode", EnumHolder100.GHOST, null, null, 12, null, var26_3);
        v16 = LogoutSpots.l;
        2256226019029136141L ^ var20;
        v17 = Color.WHITE;
        1234571348061463248L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "WHITE");
        452534934287921076L ^ var20;
        LogoutSpots.Y = SettingFactory.F(v16, "color", v17, null, null, 12, var34_7, null);
        1958269430488715851L ^ var20;
        452534934287921076L ^ var20;
        LogoutSpots.b = SettingFactory.R(LogoutSpots.l, "friends", false, null, null, 12, var30_5, null);
        177932574609203300L ^ var20;
        152622134121815689L ^ var20;
        1434746495879316982L ^ var20;
        4635279580093898751L ^ var20;
        LogoutSpots.T = SettingFactory.o(LogoutSpots.l, "max-horizontal-distance", 64, new IntRange(1, 256), var22Fixall, null, null, 24, null);
        5746183651417618204L ^ var20;
        229688307208512281L ^ var20;
        4620702423760609363L ^ var20;
        1902261390264915263L ^ var20;
        LogoutSpots.W = SettingFactory.o(LogoutSpots.l, "max-vertical-distance", 32, new IntRange(1, 256), var22Fixall, null, null, 24, null);
        1844055760564374986L ^ var20;
        452534934287921076L ^ var20;
        LogoutSpots.i = SettingFactory.R(LogoutSpots.l, "time-out", false, null, null, 12, var30_5, null);
        6418715517517604665L ^ var20;
        1902261390264915263L ^ var20;
        LogoutSpots.S = SettingFactory.g(LogoutSpots.l, "time-out-value", 1.0f, RangesKt.rangeTo(0.0f, 3600.0f), null, null, 24, var28_4, null);
        v18 = Maps.newConcurrentMap();
        648124537219415419L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v18, "newConcurrentMap(...)");
        LogoutSpots.I = v18;
        LogoutSpots.e = new ArrayList<E>();
        2155653280176773097L ^ var20;
        7012458881317326213L ^ var20;
        7012458881317326213L ^ var20;
        LogoutSpots.n = new Icon("no-connection", var24_2, 10, 10);
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2CE1;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LogoutSpots", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = f[n11].getBytes("ISO-8859-1");
            LogoutSpots.g[n11] = LogoutSpots.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LogoutSpots.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LogoutSpots" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x273;
        if (o[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LogoutSpots", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LogoutSpots.o[n11] = n12;
        }
        return o[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LogoutSpots.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LogoutSpots" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

