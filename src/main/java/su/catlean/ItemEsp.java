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
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.render.FrameBufferEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.EnumHolder24;
import su.catlean.EntityUtil10;
import su.catlean.EnumHolder40;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil86;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder83;
import su.catlean.mixins.accessors.GameRendererAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ItemsValue;
import su.catlean.LambdaFn32;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class ItemEsp
extends ModuleBase {
    @NotNull
    public static final ItemEsp o;
    static final KProperty[] q;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final LambdaFn41 f;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final LambdaFn43 l;
    @NotNull
    private static final LambdaFn43 Y;
    @NotNull
    private static final LambdaFn43 e;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final LambdaFn32 I;
    @Nullable
    private static WindowFramebuffer c;
    private static boolean b;
    @NotNull
    private static final ReflectionUtil86 z;
    private static final long d;
    private static final String[] i;
    private static final String[] m;
    private static final Map n;
    private static final long[] r;
    private static final Integer[] s;
    private static final Map t;

    private ItemEsp(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x5B63D4EA97CL;
        long cfr_ignored_0 = 0xA5CD7CACADAF863L ^ l10;
        super(l11, "item-esp", CategoryRegistry.W(), null, 4, null);
    }

    private final EnumHolder83 G(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x325FF4941B26L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder83)((Object)W.k((short)n10, this, q[0], (short)n11, n12));
    }

    private final EnumHolder24 M(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0xF63C4A4CE81L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder24)((Object)f.k((short)n12, this, q[1], (short)n13, n14));
    }

    private final boolean L(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x23B031C617A1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, q[WatermarkWidget], (short)n11, n12);
    }

    private final boolean I(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x1C1B4E960820L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n11, this, q[3], (short)n12, n13);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x4284DB54B56DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, q[4], (short)n11, n12);
    }

    private final Color e(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x10A210B0F928L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)l.k((short)n11, this, q[5], (short)n12, n13);
    }

    private final Color v(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x178E07920486L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)Y.k((short)n10, this, q[ItemEsp.c("k", (int)9179, (long)(0x7708C5A005383A55L ^ l10))], (short)n11, n12);
    }

    private final Color S(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x73BD498950FFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3F78C5D19F9FFA96L ^ l10;
        return (Color)e.k((short)n10, this, q[7], (short)n11, n12);
    }

    private final float T(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x5672914E5349L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, q[ItemEsp.c("k", (int)31152, (long)(0x21E44EDCACECB7FEL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void s(long l10, float f10) {
        long l11 = (l10 = d ^ l10) ^ 0x380DE87FE814L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        u.P(this, n10, q[ItemEsp.c("k", (int)3947, (long)(0x2AF6DC77DE8CCA63L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final EnumHolder40 U(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ d;
        long l11 = l10 ^ 0x2AB7ED8C20F5L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x149F49DA5A4050F9L ^ l10;
        return (EnumHolder40)((Object)g.k((short)n12, this, q[9], (short)n13, n14));
    }

    private final ItemsValue y(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x531CD6694FFEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ItemsValue)I.k((short)n10, this, q[ItemEsp.c("k", (int)24121, (long)(0x9D3240578DF0CDCL ^ l10))], (short)n11, n12);
    }

    @Flow
    private final void P(FrameBufferEvent frameBufferEvent) {
        block4: {
            long l10 = d ^ 0x7CCEB2534D39L;
            try {
                try {
                    if (c == null || !b) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                frameBufferEvent.setFrameBuffer((Framebuffer)c);
                frameBufferEvent.cancel();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void o(Render3DEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [5[TRYBLOCK]], but top level block is 7[SWITCH]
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
    @Flow
    private final void h(Render2DEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [38[UNCONDITIONALDOLOOP], 40[DOLOOP], 44[DOLOOP]], but top level block is 48[SIMPLE_IF_TAKEN]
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
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final List i(long var1Fixall) {
        block19: {
            EnumHolder135 = var1Fixall = ItemEsp.d ^ var1Fixall;
            var3_2 = EnumHolder135 ^ 1009986164632L;
            var5_3 = EnumHolder135 ^ 60341679035967L;
            var7_4 = EnumHolder135 ^ 28427404140171L;
            var10_5 = new ArrayList<E>();
            var9_6 = ReflectionInterop.a("A", (long)9182908027582309686L, (long)var1Fixall);
            var11_7 = this.m(var3_2);
            var12_8 = (List<T>)new ArrayList<E>();
            block14: for (E Proxy : var11_7) {
                do {
                    block20: {
                        var14_10 = (ItemEntity)Proxy /* !! */ ;
                        try {
                            try {
                                ShaderManager = var12_8;
                                if (var9_6 == null) break block19;
                                if (!ShaderManager.contains(var14_10)) break block20;
                            }
                            catch (NumberFormatException Internal36) {
                                throw new NumberFormatException();
                            }
                            if (var9_6 != null) continue block14;
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                    }
                    var15_11 = new EntityUtil10(new ArrayList<E>(), var5_3);
                    var15_11.U().add(var14_10);
                    var16_12 = var11_7.iterator();
                    block16: while (true) {
                        EnumHolder136 = var16_12.hasNext();
                        do {
                            block24: {
                                block23: {
                                    block22: {
                                        block21: {
                                            if (!EnumHolder136) break block24;
                                            var17_13 = (ItemEntity)var16_12.next();
                                            try {
                                                try {
                                                    EnumHolder137 = var14_10;
                                                    ReflectionUtil157 = var17_13;
                                                    if (var1Fixall <= 0L || var9_6 == null) break block21;
                                                    EnumHolder136 = Intrinsics.areEqual(EnumHolder137, ReflectionUtil157);
                                                    if (var9_6 == null) break block16;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                if (EnumHolder136) continue block16;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = var14_10;
                                            ReflectionUtil157 = (Entity)var17_13;
                                        }
                                        try {
                                            v10 = EnumHolder137.squaredDistanceTo((Entity)ReflectionUtil157);
                                            v11 = this.L(var7_4) != false ? 9.0 : 0.0;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            cfr_temp_0 = v10 - v11;
                                            v13 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                            v14 = var9_6;
                                            if (var1Fixall >= 0L) {
                                                if (v14 == null) break block22;
                                                if (v13 >= 0) continue block16;
                                            }
                                            ** GOTO lbl84
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                        v13 = (double)var12_8.contains(var17_13);
                                    }
                                    try {
                                        v14 = var9_6;
lbl84:
                                        // WatermarkWidget sources

                                        if (v14 == null) break block23;
                                        if (v13 != false) continue block16;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                    var15_11.U().add(var17_13);
                                    v13 = (double)var12_8.add(var17_13);
                                }
                                if (var9_6 == null) ** break;
                                continue block16;
                            }
                            EnumHolder136 = var10_5.add(var15_11);
                        } while (var1Fixall <= 0L);
                        break;
                    }
                    if (var9_6 != null) continue block14;
                    Proxy /* !! */  = var10_5;
                } while (var1Fixall < 0L);
            }
            ShaderManager = CollectionsKt.distinct(Proxy /* !! */ );
        }
        return ShaderManager;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void S(DrawContext var1Fixall, ItemStack var2_2, float var3_3, long var4_4) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block21: {
                            block20: {
                                block19: {
                                    block18: {
                                        EnumHolder135 = (var4_4 = ItemEsp.d ^ var4_4) ^ 87709641144638L;
                                        var6_5 = (int)(EnumHolder135 >>> 48);
                                        var7_6 = (int)(EnumHolder135 << 16 >>> 48);
                                        var8_7 = (int)(EnumHolder135 << 32 >>> 32);
                                        var9_8 = ReflectionInterop.a("A", (long)-8444703724034289528L, (long)var4_4);
                                        try {
                                            try {
                                                if (var9_8 == null) break block18;
                                                Proxy = (ContainerComponent)var2_2.get(DataComponentTypes.CONTAINER);
                                                if (Proxy != null) break block19;
                                            }
                                            catch (NumberFormatException ShaderManager) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        catch (NumberFormatException Internal36) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    return;
                                }
                                var10_9 = Proxy;
                                ReflectionUtil156 = var2_2.getItem();
                                Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)ItemEsp.b("i", (int)23445, (long)(5874156826517578330L ^ var4_4)));
                                var11_10 = ReflectionUtil156;
                                try {
                                    try {
                                        EnumHolder136 = var11_10 instanceof BlockItem;
                                        EnumHolder137 = var9_8;
                                        if (var4_4 > 0L) {
                                            if (EnumHolder137 == null) break block20;
                                            if (EnumHolder136 == 0) break block21;
                                        }
                                        ** GOTO lbl51
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = ((BlockItem)var11_10).getBlock() instanceof ShulkerBoxBlock;
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                EnumHolder137 = var9_8;
lbl51:
                                // WatermarkWidget sources

                                if (var4_4 > 0L) {
                                    if (EnumHolder137 == null) break block22;
                                    if (EnumHolder136 != 0) break block23;
                                }
                                ** GOTO lbl67
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                        }
                        return;
                    }
                    EnumHolder136 = var10_9.stream().toList().isEmpty();
                }
                try {
                    EnumHolder137 = var9_8;
lbl67:
                    // WatermarkWidget sources

                    if (EnumHolder137 == null) break block24;
                    if (EnumHolder136 == 0) break block25;
                }
                catch (NumberFormatException v10) {
                    throw new NumberFormatException();
                }
                return;
            }
            v11 = var1Fixall.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v11, (String)ItemEsp.b("i", (int)30448, (long)(3864251905100353332L ^ var4_4)));
            ItemEsp.JsonUtil55.A(v11, 12.0f, -79.0f, 169.0f, 60.0f, WatermarkWidget.0f);
            EnumHolder136 = 0;
        }
        var12_11 = EnumHolder136;
        var13_12 = 0;
        var14_13 = var10_9.stream().toList().iterator();
        while (true) {
            if (var14_13.hasNext()) {
                block26: {
                    block27: {
                        var15_14 = (ItemStack)var14_13.next();
                        try {
                            var1Fixall.drawItem(var15_14, (int)(ItemEsp.c("k", (int)15261, (long)(1097238021965504445L ^ var4_4)) + var13_12 * ItemEsp.c("k", (int)20129, (long)(8000098687588674198L ^ var4_4))), (int)(ItemEsp.c("k", (int)3774, (long)(3670663596013185670L ^ var4_4)) + var12_11 * ItemEsp.c("k", (int)26469, (long)(4636691110319752027L ^ var4_4))));
                            var1Fixall.drawStackOverlay(Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).textRenderer, var15_14, (int)(ItemEsp.c("k", (int)11443, (long)(1521829090615806088L ^ var4_4)) + var13_12 * ItemEsp.c("k", (int)26469, (long)(4636691110319752027L ^ var4_4))), (int)(ItemEsp.c("k", (int)17064, (long)(1488721481119180444L ^ var4_4)) + var12_11 * ItemEsp.c("k", (int)26469, (long)(4636691110319752027L ^ var4_4))));
                            ++var13_12;
                            if (var4_4 <= 0L) break block26;
                            v12 = var13_12;
                            if (var9_8 == null) break block27;
                            if (v12 < ItemEsp.c("k", (int)25546, (long)(3097908608694454267L ^ var4_4))) continue;
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                        v12 = 0;
                    }
                    var13_12 = v12;
                    ++var12_11;
                }
                if (var9_8 != null) continue;
            }
            if (var4_4 > 0L) break;
        }
    }

    private final void t(long l10, MatrixStack matrixStack) {
        block10: {
            short s10;
            boolean bl2;
            int n10;
            int n11;
            block7: {
                boolean bl3;
                int n12;
                block8: {
                    long l11 = l10 = d ^ l10;
                    long l12 = l11 ^ 0x59246E68CA02L;
                    long l13 = l11 ^ 0x70747481AD0EL;
                    n12 = (int)(l13 >>> 48);
                    n11 = (int)(l13 << 16 >>> 48);
                    n10 = (int)(l13 << 32 >>> 32);
                    long l14 = l11 ^ 0x63DCF7F87616L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-2378361275051293512L, (long)l10);
                    Camera camera = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getCamera();
                    Intrinsics.checkNotNullExpressionValue(camera, (String)((Object)ItemEsp.b("i", (int)113, (long)(0x34E06B7BB0F72D87L ^ l10))));
                    Camera camera2 = camera;
                    double d10 = ProjectionUtil.A.s(l12);
                    Object object = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.getEntityShadows().getValue();
                    Intrinsics.checkNotNullExpressionValue(object, (String)((Object)ItemEsp.b("i", (int)3669, (long)(0x1548ADB6915BA391L ^ l10))));
                    bl2 = (Boolean)object;
                    Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.getEntityShadows().setValue((Object)false);
                    GofraState.INSTANCE.setModifyBuffer(true);
                    b = true;
                    RenderSystem.backupProjectionMatrix();
                    CallSite callSite2 = callSite;
                    GameRenderer gameRenderer = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer;
                    Intrinsics.checkNotNull(gameRenderer, (String)((Object)ItemEsp.b("i", (int)22550, (long)(0x1E5F5B709848F5E5L ^ l10))));
                    RenderSystem.setProjectionMatrix((GpuBufferSlice)((GameRendererAccessor)gameRenderer).getLevelProjectionMatrixBuffer().set(ProjectionUtil.A.V()), (ProjectionType)RenderSystem.getProjectionType());
                    for (ItemEntity itemEntity : this.m(l14)) {
                        block9: {
                            try {
                                try {
                                    s10 = Mc.H((short)n12, (short)n11, n10).getEntityRenderDispatcher().shouldRender((Entity)itemEntity, ProjectionUtil.A.p(), camera2.getCameraPos().x, camera2.getCameraPos().y, camera2.getCameraPos().z);
                                    if (l10 < 0L) break block7;
                                    if (callSite2 == null) break block8;
                                    if (s10 != 0) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (callSite2 != null) continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        double d11 = MathHelper.lerp((double)d10, (double)itemEntity.lastRenderX, (double)itemEntity.getX()) - camera2.getCameraPos().x;
                        double d12 = MathHelper.lerp((double)d10, (double)itemEntity.lastRenderY, (double)itemEntity.getY()) - camera2.getCameraPos().y;
                        double d13 = MathHelper.lerp((double)d10, (double)itemEntity.lastRenderZ, (double)itemEntity.getZ()) - camera2.getCameraPos().z;
                        EntityRenderState entityRenderState = Mc.H((short)n12, (short)n11, n10).getEntityRenderDispatcher().getRenderer((Entity)itemEntity).getAndUpdateRenderState((Entity)itemEntity, ProjectionUtil.A.s(l12));
                        Intrinsics.checkNotNull(entityRenderState, (String)((Object)ItemEsp.b("i", (int)21734, (long)(0x4D03769A8E2F792BL ^ l10))));
                        ItemEntityRenderState itemEntityRenderState = (ItemEntityRenderState)entityRenderState;
                        GameRenderer gameRenderer2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer;
                        Intrinsics.checkNotNull(gameRenderer2, (String)((Object)ItemEsp.b("i", (int)20850, (long)(0x667324CB99C57C94L ^ l10))));
                        CameraRenderState cameraRenderState = ((GameRendererAccessor)gameRenderer2).getLevelRenderState().cameraRenderState;
                        Intrinsics.checkNotNullExpressionValue(cameraRenderState, (String)((Object)ItemEsp.b("i", (int)23402, (long)(0x426E2156C3F4768AL ^ l10))));
                        entityRenderState = cameraRenderState;
                        Mc.H((short)n12, (short)n11, n10).getEntityRenderDispatcher().render((EntityRenderState)itemEntityRenderState, (CameraRenderState)entityRenderState, d11, d12, d13, matrixStack, (OrderedRenderCommandQueue)Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getEntityRenderCommandQueue());
                        if (callSite2 != null) continue;
                    }
                    Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getEntityRenderDispatcher().render();
                    Mc.H((short)n12, (short)n11, n10).getBufferBuilders().getEntityVertexConsumers().draw();
                    Mc.H((short)((short)n12), (short)((short)n11), (int)n10).gameRenderer.getEntityRenderCommandQueue().clear();
                    RenderSystem.restoreProjectionMatrix();
                    if (l10 <= 0L) break block10;
                    bl3 = false;
                }
                b = bl3;
                GofraState.INSTANCE.setModifyBuffer(false);
                s10 = (short)n12;
            }
            Mc.H((short)s10, (short)((short)n11), (int)n10).options.getEntityShadows().setValue((Object)bl2);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void s(long var1Fixall) {
        block16: {
            block18: {
                block17: {
                    block14: {
                        EnumHolder135 = (var1Fixall = ItemEsp.d ^ var1Fixall) ^ 24233797953222L;
                        var3_2 = (int)(EnumHolder135 >>> 48);
                        var4_3 = (int)(EnumHolder135 << 16 >>> 48);
                        var5_4 = (int)(EnumHolder135 << 32 >>> 32);
                        var6_5 = "ayd0bb";
                        try {
                            block15: {
                                try {
                                    try {
                                        Proxy = ItemEsp.c;
                                        if (var6_5 == null) break block14;
                                        if (Proxy != null) break block15;
                                    }
                                    catch (NumberFormatException ShaderManager) {
                                        throw new NumberFormatException();
                                    }
                                    ItemEsp.c = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                                    if (var6_5 != null) break block16;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                            }
                            Proxy = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            EnumHolder136 = Proxy.textureWidth;
                            EnumHolder137 = ItemEsp.c;
                            Intrinsics.checkNotNull(EnumHolder137);
                            ReflectionUtil157 = EnumHolder137.textureWidth;
                            if (var1Fixall < 0L || var6_5 == null) break block17;
                            if (EnumHolder136 == ReflectionUtil157) {
                            }
                            ** GOTO lbl62
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        EnumHolder136 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                        ItemUtil10 = ItemEsp.c;
                        Intrinsics.checkNotNull(ItemUtil10);
                        ReflectionUtil157 = ItemUtil10.textureHeight;
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (EnumHolder136 == ReflectionUtil157) break block18;
lbl62:
                    // WatermarkWidget sources

                    v11 = ItemEsp.c;
                    Intrinsics.checkNotNull(v11);
                    v11.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                }
                catch (NumberFormatException v12) {
                    throw new NumberFormatException();
                }
            }
            v13 = RenderSystem.getDevice().createCommandEncoder();
            v14 = ItemEsp.c;
            Intrinsics.checkNotNull(v14);
            v15 = v14.getColorAttachment();
            Intrinsics.checkNotNull(v15);
            v16 = ItemEsp.c;
            Intrinsics.checkNotNull(v16);
            v17 = v16.getDepthAttachment();
            Intrinsics.checkNotNull(v17);
            v13.clearColorAndDepthTextures(v15, 0, v17, 1.0);
        }
    }

    private final List m(long l10) {
        Object object2;
        Collection collection;
        Iterable iterable;
        String string;
        long l11;
        block11: {
            boolean bl2;
            boolean bl3;
            block12: {
                long l12 = l10 = d ^ l10;
                long l13 = l12 ^ 0x19B2D67D2BD0L;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 32);
                int n12 = (int)(l13 << 48 >>> 48);
                l11 = l12 ^ 0x621CAC5FB3D0L;
                Iterable iterable2 = Mc.i((char)n10, n11, (short)n12).getEntities();
                long cfr_ignored_0 = 0x33CA3CE2EE6184B2L ^ l10;
                Intrinsics.checkNotNullExpressionValue(iterable2, "entitiesForRendering(...)");
                Iterable iterable3 = iterable2;
                boolean bl4 = false;
                string = "ayd0bb";
                iterable = iterable3;
                collection = new ArrayList();
                bl3 = false;
                for (Object t10 : iterable) {
                    block13: {
                        try {
                            try {
                                if (l10 <= 0L) break block11;
                                bl2 = t10 instanceof ItemEntity;
                                if (string == null) break block12;
                                if (string == null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) continue;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        collection.add(t10);
                    }
                    if (string != null) continue;
                    break;
                }
                iterable3 = (List)collection;
                bl4 = false;
                iterable = iterable3;
                collection = new ArrayList();
                if (l10 <= 0L) break block11;
                bl2 = false;
            }
            bl3 = bl2;
        }
        block7: for (Object object2 : iterable) {
            do {
                block14: {
                    boolean bl5;
                    Object t10;
                    t10 = object2;
                    ItemEntity itemEntity = (ItemEntity)t10;
                    boolean bl6 = false;
                    try {
                        if (l10 < 0L) break block14;
                        ItemStack itemStack = itemEntity.getStack();
                        long cfr_ignoredFixall = 0x7F4543E5880E7065L ^ l10;
                        Intrinsics.checkNotNullExpressionValue(itemStack, "getItem(...)");
                        bl5 = o.c(itemStack, l11);
                        if (string == null) break block14;
                        if (!bl5) continue block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl5 = collection.add(t10);
                }
                if (string != null) continue block7;
                object2 = (List)collection;
            } while (l10 < 0L);
        }
        return object2;
    }

    /*
     * Exception decompiling
     */
    private final boolean c(ItemStack var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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

    private static final boolean d() {
        boolean bl2;
        long l10 = d ^ 0x18D46621CEB9L;
        long l11 = l10 ^ 0x187BBF832742L;
        try {
            bl2 = o.G(l11) == EnumHolder83.SHADER;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean j() {
        long l10 = d ^ 0x7C3A6DE5940FL;
        long l11 = l10 ^ 0x6D7A71157173L;
        return o.L(l11);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private static final boolean C() {
        ItemEsp lz2;
        long l10;
        block6: {
            long l11;
            long l12 = l11 = d ^ 0xC28AEEDB5C8L;
            l10 = l12 ^ 0xC87774F5C33L;
            long l13 = l12 ^ 0x31BB477F8994L;
            int n10 = (int)(l13 >>> 32);
            int n11 = (int)(l13 << 32 >>> 48);
            int n12 = (int)(l13 << 48 >>> 48);
            String string = "ayd0bb";
            try {
                try {
                    lz2 = o;
                    if (string == null) break block6;
                    if (lz2.M(n10, (char)n11, n12) == EnumHolder24.DEFAULT) return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                lz2 = o;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (lz2.G(l10) != EnumHolder83.SHADER) return false;
            return true;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean x() {
        boolean bl2;
        long l10 = d ^ 0x79F0A6AEEBC7L;
        long l11 = l10 ^ 0x61B7661439EFL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 32);
        try {
            bl2 = o.U(n10, n11) != EnumHolder40.NONE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemEsp.d = KeyCombiner.a(5587664356836812099L, 5478624081291749538L, MethodHandles.lookup().lookupClass()).a(55139375416133L);
                        EnumHolder135 = var20 = ItemEsp.d ^ 15035928933454L;
                        var22Fixall = EnumHolder135 ^ 84071838024226L;
                        var24_2 = EnumHolder135 ^ 62593128421043L;
                        var26_3 = EnumHolder135 ^ 104301293776215L;
                        var28_4 = EnumHolder135 ^ 136614449180299L;
                        var30_5 = EnumHolder135 ^ 104201383462478L;
                        var32_6 = EnumHolder135 ^ 11954518790464L;
                        var34_7 = EnumHolder135 ^ 66598599617634L;
                        ItemEsp.n = new HashMap<K, V>(13);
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
                        var15_12 = "\u0091jn>A\u00c60Q\u00fa\u0006) \u00f8S\u009d\\\u0018G8;\u0004\u0003!WatermarkWidget\u00be\u00b6\u00c43\u00cb\u00c3&\u0083\u0096\u00dd\u00b5{[\\G\u00d4\u00a3\u0010\u0007,\u0012G^(wN\u00e29\u0086\u00d8\u00b8ZW\u0004\u0088W)\u0095A\u00ca\u008dy\u00f4&\u00e5*E<\u00a8\u0091\u0018\u00d4\u00c3w\u0094&\u00e4/\u00d1\u00e5\u0007GX\u001a\u00fb\u0013+\u00a9\u0003\u00d1P\u0016w\u000f*X\u00ac\u0003;\u0081I\u00db\u00c9\u00fb\u00e7\u00f8cZ\u00e6?I\u00d7\u0013@\u0088/\u00c5F\u00aaV)I\u0089\u00ce\u0019>'\u009fJ\u00ac!\u00b8\b\u00e4\u00a5\u00bc\u00f4_\u00af#\u001e\u00c0H\u00c0!G\u00ce\u00bcv>&\u00bd\u000f\u007f0\u00d0\u00ae\u0012\u001b\u0098\u009f@\u00ae*\u0011\u00a4\u00b1|\u009a\u001d\u0086\u00044\u00c5\u0019\u00a7\u00baL\r0A9\u0087\u0092\u0016Db\u0096\u0012\u00fc\u001b \u00f7\u00a8N\u007f#+%l\u001d\u00d4!\u00f2V\u00cf\u00d5 \u00e9\u001f\u00de\u0003\u00e1\u0013\u00e9\u00e1\u007f\u00c7\u001f\u0019\u00c3-\u0082\u0018(>J)\\\u00b2p\u0089\u00baUZ\u00a6@\u000bA\u00d0\u008c\u0093\u00f0x\u0094\u00a26 Y(R\u00d7\u00bc\u00ea\u00c4\u00ae4\u009aT_\n\u00a0\u0096\u00dc\u00ae8\u0002\u00ac\u00f8J\u00ae\u00d0\u00de\u00c6\u00f6\u001f\u00c5\u0014\u0001@\n)\u00d2\u00b0\u00a6\u0011\u00ce\u008a=\u009e\u00a9\u00ee\u00c1\u00f8\u00f02r\u001ez=\u00bdw\u00ef\u00a8<\u00b7\u00cc\u0083c\u00cc\u0097\u0017\u00e1\u00a2\u00f0\u0087\u009bFun*\u0081\u0010U\n\u009f\u00c0g\u0085\u0002\u00c9j?\u00e2\u0017\u00b3\u0014b\u0093 g\u00c2\u00f3\u00f9\u00db\u001et\u00b5\u00d1\u001d\u00e7\u00bb\u00da\u00f6\u00f0\u00a6[:\u00cf\u00ad8Js\u0001\u00ba\u00e2y{\bn\u00d8< \u00bd\u0014+\\\u00c7w\u00de\u00b2.\u00ce\u0086\u0094\u009f\u009fc6\u009f\u009e\u00e1\u008eve\u00e9\u0012E\u008br]O\u008a\u00c3\u00950\u00cc\u0096\u009e\u009f\u0018\u00d28/\u00f8\u009a\u0019\u0012p\u00aa\u00b7xdU>\u00cc:~0\u00ed\u0087sS\u00d0\u00e3\u009c\u00feR\u00ea\u00ef\u00b4`i^\u00e3=\u00e8\u00c2r\ft\u0086><H\u00d9\u008dF|\u0098,e\u008e\u0018\u00fe\u0006\u0083|\u00863\u008d{\u00e6;5n\u00e4i\u00e1\u0010\u00ac\u0002\u00a1\u00a4\u00b1\"\u00c5@y\u0096\b\n\u0090\u008d5\u00c3\u00fc#\u00be,%\t\u00a9\u00b4>\u00f1t\u0091:\u00894\u00e8\u00f0\u00d6\u00c0\u00b5\u00ca\u00e9\u000ffr<\u00ba\u00eb!I\u00d5 \u00ac\u00fb8~:b\u00c8]\u00ec\u00ad2\u00df\u00e6\u0088\u0096\u00d2dW\u0010r\u00c1.\u0097\u00bf\u00b7N\u00f5\u0005\u00e2\u0096\u0093}\u00182 \u00ca\u008c\u0082\u00d0\u00f1b\u00ccK\u008e\u00d18\u00a3J\u00ea\u0018Q\u00ce\u00a3\u00c1\u0093\u00d2\u009f0\u00ebg\u00c9$\u00baa\u00e6\u0010\u00b4\u00a3[.F\u0005\u0084/\u00acw\u00b9\u00f3\nZ\u00a9?\"\u0088\u0012\u00fd\u00ec\u008e\u00d9\u00de\u00fd\u00ac(>\u00fa1\u00e6\u00ab\u00ad\u00cc\u00db\u007f\u00ecb\u00bc\\8y\u00a3\u00da\u00c6\u0017\u00c1\u008e\u00d0\u00b5\u009eR\u00bfj\u008c7\u0019\u00caqadz\u00a6\u00df+WatermarkWidget\u00c2\u00f4V\u00f2SVq\u0006IF\u001e\u0005\t\u00a1\u00d39\u0093\u001b\u00ed\u0098\u0011\u00e7\u00cc\u00e0{\u00bb@\u00e8\u00fa\u0003\u0005 \u00b7\u00a2\u0016\u00a0B'\u001b\u0088vpb1\u00b4c/\u0019\u00ea\u00a6s\u00eaz\u00d0\u00e0\u00ca\u008f\u00b2\u00c8\u00a6_<%\u00e5\u0018G\u0092\u00c2'\u00a3<*\u0010\u00f1\u00bb\u00c8\u00c15J\u009d>K\u008cY7\u00cd\u00a0~H\u0010\u0006@c\u00d0\u00cd\u00f5L\u0087\u00a7_\u001b24\u000b\u00e8\u00e7([\u001a6J\u00a5Q7\u00d2GT\u00e4\u008e\u00e2\u00edv\u009d\u00ce\u000e\u0019\u0090Yae\u00fc\u00b5\u00baalg\u00eb\u00a89\u001a\u00e3\u00cd\u00e3\u00a8\u00fa]O M\u0080?\u00a2\u0019l\u0084p\u0011t\u0099\u00d3\u00af\u00f4J\u00ed\u00a2E\u0084x3\u00d3\u00ad\u00a9\u00c0\u001e\u0095q\u00ccX{!\u0010\u00d3c\u000b\u00d2.\u00feg\u00b8\u00c8\u0087$\u0084|f\\\u0084\u0088\u0089\u00c6n\u00cek,\u00da\u008c\"\u00f9\u0089\n<v\u00be\u0086\u00f8\u00b9\f\u00b0~g(\u00e2\u00e7\u00ab\u0002\u0083\u009d\u00e0\"i]NoServerSlot\u00c3\u00dd\u00fa\u0014\\\u00e1\u00c6\u000eWq%\u00d4\u00e5i\u0095\u0091\u00e4\u00b0\u00a4I\u00ca\u00e1\u0095\u00d0&\u00d0\u00cc\u00a4\u00c4)|\u00deED\u00ee\u0003\u00c3B\u00d4\u00ab3\u0004~J?\r\u00f6\u00a6\u00a7\u00e5g\u00c6%k`\b\u00bf\u00c9\u00c0\u00eb\u0015C\u0080A\u00ef.\u00c3\u00f4\u00aaV\u00d2\u00a4P\u0093'\u008eM.\u00f0\u00b7(3]n\u009c[B\u0002\u0015\u000e\u00ffT\u008b\u008bIR\u00bb-\u00e4\u009d\u00bb\u0010\u00db\u000b\u00b5\u00d4\u0098z\u009f1\u00e1\u00e1\u00d0\u0016\u00ea\u00bbQ\u00b3 Osv\u00e7\u00bd*HrL\u0090\u00ef\u00a6\u00ba\u00d9\u0018\u008c\u00fe\u00c7a\u00f3\u00c3\u0090\u00a6\u00c1\u00a36\u00e7\u00ab\u00a1\u001agm(Q\u001d: \u0011l\u0094\u00e1-\u00c0\u009a\u00a0\u00b9\u0007\u00d2\u00b6\u00cf\u00a1\\\u00c2\u0090\u00f2*A\u00df\u00cf\u0013\u00dc\u00ef\u0085\u00a1B\u0006\u008f+\u00b5\u00f3\n^\u00ed e\u00c3N3s\u0014j^zc\u00a2\u008e\u00b7/\u009c\u00abS\u009fd[\u0002\u0093\u00a9\u00d3S\u00d6\u0018\u0089\u00c6\bmS\u0010u\u008c\u0019\u00c5V\u0002\u0002|b\u0082a4>T\u008d\r \u00d5\u00cb\u0019\u00dc+ \u0017\u00b9\t\u00ed\u000e\u00dd\u00cb>\u00f4\u00f5~\u0091\u00b3\u00fbF\u0003=|\u001e\u00cap\u00adOot\u00b28\u0089e\u00f5Ouy/\u00f5)\u00aba\u007f\u00b1?0\u000f\u0080\u007f\u00f3\u00f0\u0018\u00c3\u0016\u00dd\u00d8>\u00d5\u00f5yW\u00c6\u00fe\u00c5=\u00d8j\u00b3\u00a1\u0087\u00aa\u00eb\u001b\u00b8<\u00e1\u00bb\u00cb\u0088v\u00aa\u001d\u001b?m\u00c9\u00e4 \u001d\u00c9E\u00d3>\u00a6\u00a3\u008cp!SU\u00b1j\u00842\u00d6m.\u00e0&\u00a3A\u009d3\u00f7\u0098\u007f\u00acY \u00e8(k\u001f\u00cf\u009c{\u00ca\u001c\u00b0\u00fe\u0093\u00c5#w/\u009b\u0094\u0095\u00b1\u0093\u00e3\n\u0007P\u0095Jqs\u0018f\u0002\u00e9\u008c\u0081\u00c6|\u00a0Z\u00d3\u0019J\u0018Ab\u00ec\u00ca\u00b1B\u00cd1\u0082\u008a\u0082\u00c0<\u00df\u00ab^\b\u0007\u00e8eH\u0095k\u009e \u00ff;\u00ef@\u00dc\u007f\rd%\u00e6\u00ba\u00be\u0080\u00a5\u0000e~\u0014\u0005\u00c2\u00a0\u00ef\u00f9\u0007=\u00e0\u00d9\u001d\u00da\u00c8\u00e3\u009c\u0018\u00ab\u00a8Rd3[\n\u0093g\u00999\u00ba\u00ac\u009f\u00a5\u0088#\u0012\u0086\u00a1#\u0097\u00b7-\u0010\u00a7b\u00ef\u00961m\u00f5\u0097\u008a\u00c7/\u0085\u009e\u00c3\u00bbM \u00e4\u0000\u00e0\u00a0\u00e7\u008a\u00cdZ'\u00feH\u00a8\u00b0$`\u00c7\u00b4\u0012\r\u00fb\u0087\u00c2\u001a,Jea\u00b5\u00e6\u00a8\u001c\u00f1\u0010\u00efQ\u0083=\u00ec\u00b3\u00d8\u00b2$'(\u0085\u00c0\u00e5\u0015\u009f H\u00be\u00bb\u00c2\u00b1L{v\u00b4\u00d0\u00a5\u0007oH\u0097\u00d4\u00f9>\u0012\u00c9\u001dg\u00ef\u00d2\u00f7\u00e8\u0015\u00dd\u00a2\u0018\u0080\u0014p\u0000N\u00f0\u00a9\u0097\u00d2gM\u00d4\u008e\u00c4\u001dy\u00eb\u00856\u00f8\u00bc\u00cb\u0093\u00db\u00c8\u00d2\u009c\u00d2r\u0095\u00d6\u00e5\u00a4\u00b5\u00adq\u00ef\u00a6:b\u0089jB\u00f3\u00cebZ\u00f2\u00d1\u0018T\u00aa=,u\u00d4\u0003Q\u0093H]\u00d4\u0005 1\u0007\u00b93\u00e4\u0084\u001b\u008b\u00f8\u0092\u00de\u00fdz\u000f\u00e2\u00c2|\u00c7\u00bb\u0017\u00a12\u00e27\u008f\u00e6\u00a4U\u00ed\"\u00e8\u00d6\u0017:ve\u00db\u00e1\u0089E\u0089\u00fc.\u001f;\u00b1\u00b1\u00fa\u00c8\u00be\u0089\u00a0p\u00ac8r\u00c3&\u00c3\u0098\u00b8\u00f23P6s\u00c4\u00f9\u00ae\u0018\u00bf\u00f1\u00eb;\u000b1\u0007\u00e7URqT\u00df\u00b8\u0082\u0013Z7\u00abr\u00e4\u00f2\u00a8\u00bd\u001dX<\u0090l\u00adjpV\u0000@3N4\u00d3W\u00fa\u00cf\u009a\u00df\u0093\u00c8M\u001fhR\u001d\u00df\u0000\u0013\u00d2W\u00b9\u00fb4\u0091%l\u0010\u00ebM,G\u007f\u0007g>\u009f\u0092\u000b\u009a\u0018\u0083\u008a\u00e0\u009b\u00a1-\u00a4D\u00d1$\u00f21V\u00fd\u008b\u0084\u00bf\u00b71\u0094\u00eb>%Ncz\u0014\u00c3\u008f\u0084\u0097\u00c3Qy]\u00fb\u00ca\u0006\u00d4hf\u0097'(i%\u00ef\u00b1\u001b\u00ba\u00c3\u0015\u00d4\u00f0\u00fam'\u00be\u00c9F\u00bbz}\u00cd\u0018\u00ab \u0080.@e\u00b3^\u0091\u00d8\u00cb\u008cQ\u00cc\u001b\u00c1\u0087\u00f6\u00c5\u00d4\u00bbw5Zj\u0088L7g\u00ee\u00c8U\u00b0\u00e3 f\u00b4x\u00fc\u00e5\ro%J\u00beS\u00bb/\u00d1\u00c7\u0007,\u0089%\u00c0\u00b4\u00fc\u009b4\u00b4\u0085\u0010,?\u00a0\u0092\u00b1\u0010\u00cc4\u0011\u001a4v\u00f7\u00fdn\u009dY\u00c7VM\u00b8@@8\r\u00be}\nZ\u00bd\u0016o\u00e1\u00db\u0010|f7\u0010l\u00fe\u0086)V\u001al[M\u0006Di\u00a8r\u0098F\u00ff\u00be\u00f2\u0092\u00aaH:\u00f3\u007f\u00d9\u00bc\u0018f4\u009e\u001c>\u00d9\r\u00e6K\u00d3uz\u001bmkp#\u001f\u00a8\u00bf \u00c0\u00e6h\u00df8\u00be\u008bMo-\u00abX7\u00c8\u009d\u00843\u0007\u00f8L\u00a6\u00fb7\u00b0p\u0003]\u00ab7\u0095\u00e0s\u0010\u0018\u00cd\u00c5d\u00c1-'\u00ccJ\u00cdhn\u00d8\u00f2\u00db0";
                        var17_13 = "\u0091jn>A\u00c60Q\u00fa\u0006) \u00f8S\u009d\\\u0018G8;\u0004\u0003!WatermarkWidget\u00be\u00b6\u00c43\u00cb\u00c3&\u0083\u0096\u00dd\u00b5{[\\G\u00d4\u00a3\u0010\u0007,\u0012G^(wN\u00e29\u0086\u00d8\u00b8ZW\u0004\u0088W)\u0095A\u00ca\u008dy\u00f4&\u00e5*E<\u00a8\u0091\u0018\u00d4\u00c3w\u0094&\u00e4/\u00d1\u00e5\u0007GX\u001a\u00fb\u0013+\u00a9\u0003\u00d1P\u0016w\u000f*X\u00ac\u0003;\u0081I\u00db\u00c9\u00fb\u00e7\u00f8cZ\u00e6?I\u00d7\u0013@\u0088/\u00c5F\u00aaV)I\u0089\u00ce\u0019>'\u009fJ\u00ac!\u00b8\b\u00e4\u00a5\u00bc\u00f4_\u00af#\u001e\u00c0H\u00c0!G\u00ce\u00bcv>&\u00bd\u000f\u007f0\u00d0\u00ae\u0012\u001b\u0098\u009f@\u00ae*\u0011\u00a4\u00b1|\u009a\u001d\u0086\u00044\u00c5\u0019\u00a7\u00baL\r0A9\u0087\u0092\u0016Db\u0096\u0012\u00fc\u001b \u00f7\u00a8N\u007f#+%l\u001d\u00d4!\u00f2V\u00cf\u00d5 \u00e9\u001f\u00de\u0003\u00e1\u0013\u00e9\u00e1\u007f\u00c7\u001f\u0019\u00c3-\u0082\u0018(>J)\\\u00b2p\u0089\u00baUZ\u00a6@\u000bA\u00d0\u008c\u0093\u00f0x\u0094\u00a26 Y(R\u00d7\u00bc\u00ea\u00c4\u00ae4\u009aT_\n\u00a0\u0096\u00dc\u00ae8\u0002\u00ac\u00f8J\u00ae\u00d0\u00de\u00c6\u00f6\u001f\u00c5\u0014\u0001@\n)\u00d2\u00b0\u00a6\u0011\u00ce\u008a=\u009e\u00a9\u00ee\u00c1\u00f8\u00f02r\u001ez=\u00bdw\u00ef\u00a8<\u00b7\u00cc\u0083c\u00cc\u0097\u0017\u00e1\u00a2\u00f0\u0087\u009bFun*\u0081\u0010U\n\u009f\u00c0g\u0085\u0002\u00c9j?\u00e2\u0017\u00b3\u0014b\u0093 g\u00c2\u00f3\u00f9\u00db\u001et\u00b5\u00d1\u001d\u00e7\u00bb\u00da\u00f6\u00f0\u00a6[:\u00cf\u00ad8Js\u0001\u00ba\u00e2y{\bn\u00d8< \u00bd\u0014+\\\u00c7w\u00de\u00b2.\u00ce\u0086\u0094\u009f\u009fc6\u009f\u009e\u00e1\u008eve\u00e9\u0012E\u008br]O\u008a\u00c3\u00950\u00cc\u0096\u009e\u009f\u0018\u00d28/\u00f8\u009a\u0019\u0012p\u00aa\u00b7xdU>\u00cc:~0\u00ed\u0087sS\u00d0\u00e3\u009c\u00feR\u00ea\u00ef\u00b4`i^\u00e3=\u00e8\u00c2r\ft\u0086><H\u00d9\u008dF|\u0098,e\u008e\u0018\u00fe\u0006\u0083|\u00863\u008d{\u00e6;5n\u00e4i\u00e1\u0010\u00ac\u0002\u00a1\u00a4\u00b1\"\u00c5@y\u0096\b\n\u0090\u008d5\u00c3\u00fc#\u00be,%\t\u00a9\u00b4>\u00f1t\u0091:\u00894\u00e8\u00f0\u00d6\u00c0\u00b5\u00ca\u00e9\u000ffr<\u00ba\u00eb!I\u00d5 \u00ac\u00fb8~:b\u00c8]\u00ec\u00ad2\u00df\u00e6\u0088\u0096\u00d2dW\u0010r\u00c1.\u0097\u00bf\u00b7N\u00f5\u0005\u00e2\u0096\u0093}\u00182 \u00ca\u008c\u0082\u00d0\u00f1b\u00ccK\u008e\u00d18\u00a3J\u00ea\u0018Q\u00ce\u00a3\u00c1\u0093\u00d2\u009f0\u00ebg\u00c9$\u00baa\u00e6\u0010\u00b4\u00a3[.F\u0005\u0084/\u00acw\u00b9\u00f3\nZ\u00a9?\"\u0088\u0012\u00fd\u00ec\u008e\u00d9\u00de\u00fd\u00ac(>\u00fa1\u00e6\u00ab\u00ad\u00cc\u00db\u007f\u00ecb\u00bc\\8y\u00a3\u00da\u00c6\u0017\u00c1\u008e\u00d0\u00b5\u009eR\u00bfj\u008c7\u0019\u00caqadz\u00a6\u00df+WatermarkWidget\u00c2\u00f4V\u00f2SVq\u0006IF\u001e\u0005\t\u00a1\u00d39\u0093\u001b\u00ed\u0098\u0011\u00e7\u00cc\u00e0{\u00bb@\u00e8\u00fa\u0003\u0005 \u00b7\u00a2\u0016\u00a0B'\u001b\u0088vpb1\u00b4c/\u0019\u00ea\u00a6s\u00eaz\u00d0\u00e0\u00ca\u008f\u00b2\u00c8\u00a6_<%\u00e5\u0018G\u0092\u00c2'\u00a3<*\u0010\u00f1\u00bb\u00c8\u00c15J\u009d>K\u008cY7\u00cd\u00a0~H\u0010\u0006@c\u00d0\u00cd\u00f5L\u0087\u00a7_\u001b24\u000b\u00e8\u00e7([\u001a6J\u00a5Q7\u00d2GT\u00e4\u008e\u00e2\u00edv\u009d\u00ce\u000e\u0019\u0090Yae\u00fc\u00b5\u00baalg\u00eb\u00a89\u001a\u00e3\u00cd\u00e3\u00a8\u00fa]O M\u0080?\u00a2\u0019l\u0084p\u0011t\u0099\u00d3\u00af\u00f4J\u00ed\u00a2E\u0084x3\u00d3\u00ad\u00a9\u00c0\u001e\u0095q\u00ccX{!\u0010\u00d3c\u000b\u00d2.\u00feg\u00b8\u00c8\u0087$\u0084|f\\\u0084\u0088\u0089\u00c6n\u00cek,\u00da\u008c\"\u00f9\u0089\n<v\u00be\u0086\u00f8\u00b9\f\u00b0~g(\u00e2\u00e7\u00ab\u0002\u0083\u009d\u00e0\"i]NoServerSlot\u00c3\u00dd\u00fa\u0014\\\u00e1\u00c6\u000eWq%\u00d4\u00e5i\u0095\u0091\u00e4\u00b0\u00a4I\u00ca\u00e1\u0095\u00d0&\u00d0\u00cc\u00a4\u00c4)|\u00deED\u00ee\u0003\u00c3B\u00d4\u00ab3\u0004~J?\r\u00f6\u00a6\u00a7\u00e5g\u00c6%k`\b\u00bf\u00c9\u00c0\u00eb\u0015C\u0080A\u00ef.\u00c3\u00f4\u00aaV\u00d2\u00a4P\u0093'\u008eM.\u00f0\u00b7(3]n\u009c[B\u0002\u0015\u000e\u00ffT\u008b\u008bIR\u00bb-\u00e4\u009d\u00bb\u0010\u00db\u000b\u00b5\u00d4\u0098z\u009f1\u00e1\u00e1\u00d0\u0016\u00ea\u00bbQ\u00b3 Osv\u00e7\u00bd*HrL\u0090\u00ef\u00a6\u00ba\u00d9\u0018\u008c\u00fe\u00c7a\u00f3\u00c3\u0090\u00a6\u00c1\u00a36\u00e7\u00ab\u00a1\u001agm(Q\u001d: \u0011l\u0094\u00e1-\u00c0\u009a\u00a0\u00b9\u0007\u00d2\u00b6\u00cf\u00a1\\\u00c2\u0090\u00f2*A\u00df\u00cf\u0013\u00dc\u00ef\u0085\u00a1B\u0006\u008f+\u00b5\u00f3\n^\u00ed e\u00c3N3s\u0014j^zc\u00a2\u008e\u00b7/\u009c\u00abS\u009fd[\u0002\u0093\u00a9\u00d3S\u00d6\u0018\u0089\u00c6\bmS\u0010u\u008c\u0019\u00c5V\u0002\u0002|b\u0082a4>T\u008d\r \u00d5\u00cb\u0019\u00dc+ \u0017\u00b9\t\u00ed\u000e\u00dd\u00cb>\u00f4\u00f5~\u0091\u00b3\u00fbF\u0003=|\u001e\u00cap\u00adOot\u00b28\u0089e\u00f5Ouy/\u00f5)\u00aba\u007f\u00b1?0\u000f\u0080\u007f\u00f3\u00f0\u0018\u00c3\u0016\u00dd\u00d8>\u00d5\u00f5yW\u00c6\u00fe\u00c5=\u00d8j\u00b3\u00a1\u0087\u00aa\u00eb\u001b\u00b8<\u00e1\u00bb\u00cb\u0088v\u00aa\u001d\u001b?m\u00c9\u00e4 \u001d\u00c9E\u00d3>\u00a6\u00a3\u008cp!SU\u00b1j\u00842\u00d6m.\u00e0&\u00a3A\u009d3\u00f7\u0098\u007f\u00acY \u00e8(k\u001f\u00cf\u009c{\u00ca\u001c\u00b0\u00fe\u0093\u00c5#w/\u009b\u0094\u0095\u00b1\u0093\u00e3\n\u0007P\u0095Jqs\u0018f\u0002\u00e9\u008c\u0081\u00c6|\u00a0Z\u00d3\u0019J\u0018Ab\u00ec\u00ca\u00b1B\u00cd1\u0082\u008a\u0082\u00c0<\u00df\u00ab^\b\u0007\u00e8eH\u0095k\u009e \u00ff;\u00ef@\u00dc\u007f\rd%\u00e6\u00ba\u00be\u0080\u00a5\u0000e~\u0014\u0005\u00c2\u00a0\u00ef\u00f9\u0007=\u00e0\u00d9\u001d\u00da\u00c8\u00e3\u009c\u0018\u00ab\u00a8Rd3[\n\u0093g\u00999\u00ba\u00ac\u009f\u00a5\u0088#\u0012\u0086\u00a1#\u0097\u00b7-\u0010\u00a7b\u00ef\u00961m\u00f5\u0097\u008a\u00c7/\u0085\u009e\u00c3\u00bbM \u00e4\u0000\u00e0\u00a0\u00e7\u008a\u00cdZ'\u00feH\u00a8\u00b0$`\u00c7\u00b4\u0012\r\u00fb\u0087\u00c2\u001a,Jea\u00b5\u00e6\u00a8\u001c\u00f1\u0010\u00efQ\u0083=\u00ec\u00b3\u00d8\u00b2$'(\u0085\u00c0\u00e5\u0015\u009f H\u00be\u00bb\u00c2\u00b1L{v\u00b4\u00d0\u00a5\u0007oH\u0097\u00d4\u00f9>\u0012\u00c9\u001dg\u00ef\u00d2\u00f7\u00e8\u0015\u00dd\u00a2\u0018\u0080\u0014p\u0000N\u00f0\u00a9\u0097\u00d2gM\u00d4\u008e\u00c4\u001dy\u00eb\u00856\u00f8\u00bc\u00cb\u0093\u00db\u00c8\u00d2\u009c\u00d2r\u0095\u00d6\u00e5\u00a4\u00b5\u00adq\u00ef\u00a6:b\u0089jB\u00f3\u00cebZ\u00f2\u00d1\u0018T\u00aa=,u\u00d4\u0003Q\u0093H]\u00d4\u0005 1\u0007\u00b93\u00e4\u0084\u001b\u008b\u00f8\u0092\u00de\u00fdz\u000f\u00e2\u00c2|\u00c7\u00bb\u0017\u00a12\u00e27\u008f\u00e6\u00a4U\u00ed\"\u00e8\u00d6\u0017:ve\u00db\u00e1\u0089E\u0089\u00fc.\u001f;\u00b1\u00b1\u00fa\u00c8\u00be\u0089\u00a0p\u00ac8r\u00c3&\u00c3\u0098\u00b8\u00f23P6s\u00c4\u00f9\u00ae\u0018\u00bf\u00f1\u00eb;\u000b1\u0007\u00e7URqT\u00df\u00b8\u0082\u0013Z7\u00abr\u00e4\u00f2\u00a8\u00bd\u001dX<\u0090l\u00adjpV\u0000@3N4\u00d3W\u00fa\u00cf\u009a\u00df\u0093\u00c8M\u001fhR\u001d\u00df\u0000\u0013\u00d2W\u00b9\u00fb4\u0091%l\u0010\u00ebM,G\u007f\u0007g>\u009f\u0092\u000b\u009a\u0018\u0083\u008a\u00e0\u009b\u00a1-\u00a4D\u00d1$\u00f21V\u00fd\u008b\u0084\u00bf\u00b71\u0094\u00eb>%Ncz\u0014\u00c3\u008f\u0084\u0097\u00c3Qy]\u00fb\u00ca\u0006\u00d4hf\u0097'(i%\u00ef\u00b1\u001b\u00ba\u00c3\u0015\u00d4\u00f0\u00fam'\u00be\u00c9F\u00bbz}\u00cd\u0018\u00ab \u0080.@e\u00b3^\u0091\u00d8\u00cb\u008cQ\u00cc\u001b\u00c1\u0087\u00f6\u00c5\u00d4\u00bbw5Zj\u0088L7g\u00ee\u00c8U\u00b0\u00e3 f\u00b4x\u00fc\u00e5\ro%J\u00beS\u00bb/\u00d1\u00c7\u0007,\u0089%\u00c0\u00b4\u00fc\u009b4\u00b4\u0085\u0010,?\u00a0\u0092\u00b1\u0010\u00cc4\u0011\u001a4v\u00f7\u00fdn\u009dY\u00c7VM\u00b8@@8\r\u00be}\nZ\u00bd\u0016o\u00e1\u00db\u0010|f7\u0010l\u00fe\u0086)V\u001al[M\u0006Di\u00a8r\u0098F\u00ff\u00be\u00f2\u0092\u00aaH:\u00f3\u007f\u00d9\u00bc\u0018f4\u009e\u001c>\u00d9\r\u00e6K\u00d3uz\u001bmkp#\u001f\u00a8\u00bf \u00c0\u00e6h\u00df8\u00be\u008bMo-\u00abX7\u00c8\u009d\u00843\u0007\u00f8L\u00a6\u00fb7\u00b0p\u0003]\u00ab7\u0095\u00e0s\u0010\u0018\u00cd\u00c5d\u00c1-'\u00ccJ\u00cdhn\u00d8\u00f2\u00db0".length();
                        var14_14 = 16;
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
                            var18_10[var16_11++] = ItemEsp.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "m^\u0084\u0092G\u00d8\u00e9Y?V\u0092Z\u00c0Knb\u001a\u0007\u00b5\u0092>\u00eb\u00e8\u000eo\u00b8\u0017\u00b6\u00f2Q\u00a9d\u008fW\u0086\u00df\u008ao\u0000\u00b09\u00d0\u00a6\u0097p!\u00f2\u00af\u0018\u00bc\u009d\u00cc\u00b9Z6f{\u00c9\u00a0DX\u00ce\u00ce\u001d\u00d8'\u00c1\u0011\u0006#\b\u00fc\u001f";
                            var17_13 = "m^\u0084\u0092G\u00d8\u00e9Y?V\u0092Z\u00c0Knb\u001a\u0007\u00b5\u0092>\u00eb\u00e8\u000eo\u00b8\u0017\u00b6\u00f2Q\u00a9d\u008fW\u0086\u00df\u008ao\u0000\u00b09\u00d0\u00a6\u0097p!\u00f2\u00af\u0018\u00bc\u009d\u00cc\u00b9Z6f{\u00c9\u00a0DX\u00ce\u00ce\u001d\u00d8'\u00c1\u0011\u0006#\b\u00fc\u001f".length();
                            var14_14 = 48;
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
                            var18_10[var16_11++] = ItemEsp.b(var19_16).intern();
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
                ItemEsp.i = var18_10;
                ItemEsp.m = new String[49];
                ItemEsp.t = new HashMap<K, V>(13);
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
                var6_19 = new long[24];
                var3_20 = 0;
                var4_21 = "\u00dd\u00b6Q\u0080\u00b7\u00d7M\u0085\u00f5\u001c\u0011k\u009e\u00a6\u00da\"v\u00c0\u00a2\u00e7Vp\u00da\u000b\u0016\u00ed7>\u00d6\u00b3\u00a3&\u00fe\u00c5\u00f1R\u0014\u00a5\u00ce^\u00cb\u00fey3\u00f2\u0003)\u00b2B\u00d3<k\u009a\u00c7\u00b2\u00fd\u00ee\u008b\u000b\u00ef\u0083\u00c6\b\u0088N\u009cjx\u00a6\u00a7\u00b5\u00e7\u008f\u0093\u00bc_/\u000e~,L\u00b2\u0013\u0019'= \u00ae)h\t\\\u00a4%\u00c3CvZj\u000b)\u00b8\u00be\u0080lO-\u00ecV\u00e6B\u00a4\u0093u\u0095.\u00da\u008a\u0013\u00c5\u001ax\u0000O\u001e(S\u00e4\u0094k\u00e1\u0087\u00e0\b[\u00d3z\u00a8M\u00e3\u00ddN{P\u001et_\u00d0N\u00dd)\u00e5\u009f\u00d0m\u00dc&\u0092\n#E\u0095\u0092G5\u008d\u00bd\u00b1.u\u00ad\u00d3\u009c+|Q";
                var5_22 = "\u00dd\u00b6Q\u0080\u00b7\u00d7M\u0085\u00f5\u001c\u0011k\u009e\u00a6\u00da\"v\u00c0\u00a2\u00e7Vp\u00da\u000b\u0016\u00ed7>\u00d6\u00b3\u00a3&\u00fe\u00c5\u00f1R\u0014\u00a5\u00ce^\u00cb\u00fey3\u00f2\u0003)\u00b2B\u00d3<k\u009a\u00c7\u00b2\u00fd\u00ee\u008b\u000b\u00ef\u0083\u00c6\b\u0088N\u009cjx\u00a6\u00a7\u00b5\u00e7\u008f\u0093\u00bc_/\u000e~,L\u00b2\u0013\u0019'= \u00ae)h\t\\\u00a4%\u00c3CvZj\u000b)\u00b8\u00be\u0080lO-\u00ecV\u00e6B\u00a4\u0093u\u0095.\u00da\u008a\u0013\u00c5\u001ax\u0000O\u001e(S\u00e4\u0094k\u00e1\u0087\u00e0\b[\u00d3z\u00a8M\u00e3\u00ddN{P\u001et_\u00d0N\u00dd)\u00e5\u009f\u00d0m\u00dc&\u0092\n#E\u0095\u0092G5\u008d\u00bd\u00b1.u\u00ad\u00d3\u009c+|Q".length();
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
                    var4_21 = "\u00e0 \u0084hh\u00c7/\u00a6\u0090\u00c4Q\u00d0\u00fa3Q\u00d7";
                    var5_22 = "\u00e0 \u0084hh\u00c7/\u00a6\u0090\u00c4Q\u00d0\u00fa3Q\u00d7".length();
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
        ItemEsp.r = var6_19;
        ItemEsp.s = new Integer[24];
        7122588319508485157L ^ var20;
        var36_27 = new KProperty[11];
        5296905880924500337L ^ var20;
        7496469870185036710L ^ var20;
        var36_27[0] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "highlight", "getHighlight()Lsu/catlean/EnumHolder83;", 0));
        6796582892000554995L ^ var20;
        1521434253649016423L ^ var20;
        var36_27[1] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "shaderMode", "getShaderMode()Lsu/catlean/EnumHolder24;", 0));
        5875965825406609907L ^ var20;
        7339441410006447707L ^ var20;
        var36_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "merge", "getMerge()Z", 0));
        1275553322733999493L ^ var20;
        8520856892480130532L ^ var20;
        var36_27[3] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "onePlate", "getOnePlate()Z", 0));
        4141586819266694957L ^ var20;
        7517410422618779247L ^ var20;
        var36_27[4] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "shulkerLoot", "getShulkerLoot()Z", 0));
        1797923583144576385L ^ var20;
        313036202573901285L ^ var20;
        var36_27[5] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "color", "getColor()Ljava/awt/Color;", 0));
        2391408400562631671L ^ var20;
        602250307964134897L ^ var20;
        7385709495515260525L ^ var20;
        var36_27[6] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "outlineColor", "getOutlineColor()Ljava/awt/Color;", 0));
        7212457963671969242L ^ var20;
        7912104261430816350L ^ var20;
        5093327177229408370L ^ var20;
        var36_27[7] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "highLightColor", "getHighLightColor()Ljava/awt/Color;", 0));
        3095830969785209168L ^ var20;
        6612759579239802506L ^ var20;
        6734538864552822958L ^ var20;
        var36_27[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ItemEsp.class, "lineWithValue", "getLineWithValue()F", 0));
        1485929089225569073L ^ var20;
        7644811358308612107L ^ var20;
        6067365737883169357L ^ var20;
        var36_27[9] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "filter", "getFilter()Lsu/catlean/EnumHolder40;", 0));
        5339454385761648436L ^ var20;
        6397514523894207624L ^ var20;
        4536193076814765242L ^ var20;
        var36_27[10] = Reflection.property1(new PropertyReference1Impl(ItemEsp.class, "items", "getItems()Lsu/catlean/ItemsValue;", 0));
        ItemEsp.q = var36_27;
        ItemEsp.o = new ItemEsp(var30_5);
        4319768502174761134L ^ var20;
        6445210715081739345L ^ var20;
        ItemEsp.W = SettingFactory.M((ModuleApi)ItemEsp.o, "highlight", EnumHolder83.OFF, null, null, 12, null, var24_2);
        5700842547265662854L ^ var20;
        ItemEsp.f = SettingFactory.M((ModuleApi)ItemEsp.o, "shader-mode", EnumHolder24.DEFAULT, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 4, null, var24_2);
        3166277448838547163L ^ var20;
        3302414269510361683L ^ var20;
        ItemEsp.v = SettingFactory.R(ItemEsp.o, "merge", true, null, null, 12, var32_6, null);
        4863020880308877155L ^ var20;
        ItemEsp.k = SettingFactory.R(ItemEsp.o, "one-plate", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)(), 4, var32_6, null);
        1518441923073727804L ^ var20;
        3302414269510361683L ^ var20;
        ItemEsp.O = SettingFactory.R(ItemEsp.o, "shulkers", true, null, null, 12, var32_6, null);
        5431755584985204513L ^ var20;
        613577050455862069L ^ var20;
        4666093203466990216L ^ var20;
        4666093203466990216L ^ var20;
        1236717128185150227L ^ var20;
        3302414269510361683L ^ var20;
        ItemEsp.l = SettingFactory.F(ItemEsp.o, "fill", new Color(150, 150, 150, 255), null, null, 12, var34_7, null);
        4297229707687121120L ^ var20;
        3302414269510361683L ^ var20;
        ItemEsp.Y = SettingFactory.F(ItemEsp.o, "outline", new Color(-1), null, null, 12, var34_7, null);
        3675995911109851427L ^ var20;
        3302414269510361683L ^ var20;
        ItemEsp.e = SettingFactory.F(ItemEsp.o, "highlight-color", new Color(-1), null, null, 12, var34_7, null);
        9051801134857047442L ^ var20;
        3095830969785209168L ^ var20;
        ItemEsp.u = SettingFactory.g(ItemEsp.o, "line-width", 4.0f, RangesKt.rangeTo(1.0f, 4.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        3302373907582894274L ^ var20;
        3302414269510361683L ^ var20;
        ItemEsp.g = SettingFactory.M((ModuleApi)ItemEsp.o, "filter", EnumHolder40.NONE, null, null, 12, null, var24_2);
        171420543843657189L ^ var20;
        ItemEsp.I = SettingFactory.M((ModuleApi)ItemEsp.o, "items", new ItemsValue(var22Fixall, null, 1, null), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, x(), ()Ljava/lang/Boolean;)(), var28_4, 4, null);
        ItemEsp.z = new ReflectionUtil86();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7232;
        if (m[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])n.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemEsp", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = i[n11].getBytes("ISO-8859-1");
            ItemEsp.m[n11] = ItemEsp.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemEsp.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6FD4;
        if (s[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = r[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemEsp", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemEsp.s[n11] = n12;
        }
        return s[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemEsp.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemEsp.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemEsp.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

