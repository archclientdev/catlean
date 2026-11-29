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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ReflectionUtil22;
import su.catlean.gofra.Flow;
import su.catlean.BodyParts;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.MatrixUtil02;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;

public final class Dismemberment
extends ModuleBase {
    @NotNull
    public static final Dismemberment N;
    static final KProperty[] d;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn29 c;
    @NotNull
    private static final List W;
    @NotNull
    private static final List s;
    private static final long b;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private Dismemberment(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x378371E2E33CL;
        long cfr_ignored_0 = 0x582B1FB180055F77L ^ l10;
        super(l11, "dismemberment", CategoryRegistry.g(), null, 4, null);
    }

    public final boolean M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x53199EF7D952L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, d[0], (short)n11, n12);
    }

    public final int t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x526D1722D340L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, d[1], (short)n11, n12)).intValue();
    }

    @NotNull
    public final List x() {
        return W;
    }

    @NotNull
    public final List H() {
        return s;
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x7F190925D143L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void H(Render3DEvent render3DEvent) {
        Iterable iterable;
        boolean bl2;
        long l10;
        block7: {
            block8: {
                long l11 = b ^ 0x58B1D2AD66EDL;
                l10 = l11 ^ 0x46A74BFCD1A1L;
                bl2 = false;
                try {
                    try {
                        iterable = W;
                        if (bl2) break block7;
                        if (!iterable.isEmpty()) break block8;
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
            iterable = W;
        }
        List list = iterable;
        boolean bl3 = false;
        for (Object t10 : list) {
            MatrixUtil02 vy2 = (MatrixUtil02)t10;
            boolean bl4 = false;
            try {
                vy2.F(l10, render3DEvent.getStack());
                if (!bl2 && !bl2) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void U(PlayerUpdateEvent playerUpdateEvent) {
        block9: {
            boolean bl2;
            long l10 = b ^ 0x64A12B9EA111L;
            long l11 = l10 ^ 0x967A4BA665AL;
            int n10 = (int)(l11 >>> 48);
            int n11 = (int)(l11 << 16 >>> 32);
            int n12 = (int)(l11 << 48 >>> 48);
            List list = Mc.i((char)n10, n11, (short)n12).getPlayers();
            long cfr_ignored_0 = 0x12D16539BACEC5F3L ^ l10;
            Intrinsics.checkNotNullExpressionValue(list, "players(...)");
            Iterable iterable = list;
            boolean bl3 = false;
            Iterator iterator2 = iterable.iterator();
            boolean bl4 = true;
            while (iterator2.hasNext()) {
                block8: {
                    Object t10 = iterator2.next();
                    AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)t10;
                    boolean bl5 = false;
                    try {
                        try {
                            try {
                                if (!bl4) break block8;
                                bl2 = s.contains(abstractClientPlayerEntity);
                                if (!bl4) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) {
                            }
                            break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Intrinsics.checkNotNull(abstractClientPlayerEntity);
                        s.add(abstractClientPlayerEntity);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (bl4) continue;
                break;
            }
            s.removeIf(arg_0 -> Dismemberment.b(Dismemberment::y, arg_0));
            bl2 = W.removeIf(arg_0 -> Dismemberment.z(Dismemberment::u, arg_0));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private final void d(long l10, PlayerEntity playerEntity) {
        int n10;
        double d10;
        double d11;
        double d12;
        long l11;
        block31: {
            boolean bl2;
            PlayerEntityModel playerEntityModel;
            Identifier identifier;
            CallSite callSite;
            long l12;
            long l13;
            long l14;
            block30: {
                Iterable iterable;
                block28: {
                    Iterable iterable2;
                    block29: {
                        ClientPlayerEntity clientPlayerEntity;
                        int n11;
                        int n12;
                        int n13;
                        block27: {
                            int n14;
                            block26: {
                                long l15 = l10 = b ^ l10;
                                l14 = l15 ^ 0x46D901D49ED4L;
                                l13 = l15 ^ 0x2AEDEFB437A5L;
                                l12 = l15 ^ 0x4C1173CF5911L;
                                l11 = l15 ^ 0x7E74BF6B1A50L;
                                long l16 = l15 ^ 0x87F65494776L;
                                n13 = (int)(l16 >>> 48);
                                n12 = (int)(l16 << 16 >>> 48);
                                n11 = (int)(l16 << 32 >>> 32);
                                callSite = ReflectionInterop.a("A", (long)3772601178655776483L, (long)l10);
                                try {
                                    try {
                                        try {
                                            n14 = playerEntity instanceof ClientPlayerEntity;
                                            if (callSite != false) break block26;
                                            if (n14 != 0) return;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        clientPlayerEntity = Mc.f(l13);
                                        if (callSite != false) break block27;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n14 = clientPlayerEntity.age;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (n14 < Dismemberment.c("z", (int)2717, (long)(0x4EFF65D2F224E377L ^ l10))) {
                                    return;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Intrinsics.checkNotNull(playerEntity, (String)((Object)Dismemberment.b("o", (int)32309, (long)(0x26C06084E469170L ^ l10))));
                            clientPlayerEntity = (AbstractClientPlayerEntity)playerEntity;
                        }
                        Identifier identifier2 = clientPlayerEntity.getSkin().body().texturePath();
                        Intrinsics.checkNotNullExpressionValue(identifier2, (String)((Object)Dismemberment.b("o", (int)27041, (long)(0x16CDC6E62BF086F4L ^ l10))));
                        identifier = identifier2;
                        d12 = ((AbstractClientPlayerEntity)playerEntity).getX();
                        d11 = ((AbstractClientPlayerEntity)playerEntity).getY() + (double)1.45f;
                        d10 = ((AbstractClientPlayerEntity)playerEntity).getZ();
                        EntityRenderer entityRenderer = Mc.H((short)n13, (short)n12, n11).getEntityRenderDispatcher().getRenderer((Entity)Mc.f(l13));
                        Intrinsics.checkNotNull(entityRenderer, (String)((Object)Dismemberment.b("o", (int)8624, (long)(0x5E34E2145571CEEBL ^ l10))));
                        PlayerEntityRenderer playerEntityRenderer = (PlayerEntityRenderer)entityRenderer;
                        EntityModel entityModel = playerEntityRenderer.getModel();
                        Intrinsics.checkNotNullExpressionValue(entityModel, (String)((Object)Dismemberment.b("o", (int)12983, (long)(0x6EE69B83DFE55DF8L ^ l10))));
                        playerEntityModel = (PlayerEntityModel)entityModel;
                        iterable2 = W;
                        boolean bl3 = false;
                        try {
                            try {
                                try {
                                    try {
                                        iterable = iterable2;
                                        if (callSite != false) break block28;
                                        if (!(iterable instanceof Collection)) break block29;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    iterable = (Collection)iterable2;
                                    if (callSite != false) break block28;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!iterable.isEmpty()) break block29;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = false;
                            break block30;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    iterable = iterable2;
                }
                for (Object t10 : iterable) {
                    MatrixUtil02 vy2 = (MatrixUtil02)t10;
                    boolean bl4 = false;
                    boolean bl5 = Intrinsics.areEqual(vy2.b(), identifier);
                    while (bl5) {
                        bl5 = true;
                        if (l10 <= 0L || callSite != false) continue;
                        break block30;
                    }
                }
                bl2 = false;
            }
            if (bl2) {
                return;
            }
            try {
                try {
                    W.add(new MatrixUtil02(identifier, playerEntityModel, BodyParts.HEAD, d12, d11, d10, l12));
                    W.add(new MatrixUtil02(identifier, playerEntityModel, BodyParts.BODY, d12, d11, d10, l12));
                    W.add(new MatrixUtil02(identifier, playerEntityModel, BodyParts.RIGHT_ARM, d12 + (double)0.35f, d11 - (double)0.15f, d10, l12));
                    W.add(new MatrixUtil02(identifier, playerEntityModel, BodyParts.LEFT_ARM, d12 - (double)0.35f, d11 - (double)0.15f, d10, l12));
                    W.add(new MatrixUtil02(identifier, playerEntityModel, BodyParts.RIGHT_LEG, d12 + (double)0.1f, d11 - (double)0.7f, d10, l12));
                    W.add(new MatrixUtil02(identifier, playerEntityModel, BodyParts.LEFT_LEG, d12 - (double)0.1f, d11 - (double)0.7f, d10, l12));
                    n10 = this.M(l14);
                    if (l10 <= 0L || callSite != false) break block31;
                    if (n10 == 0) return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                double d13 = Mc.f(l13).squaredDistanceTo(d12, d11, d10) - 49.0;
                n10 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (n10 >= 0) return;
            ReflectionUtil22.x.z().A(d12, d11, l11, d10);
            return;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public final void u(@NotNull MatrixStack stack, @NotNull PlayerEntityModel model, @NotNull PolygonRenderPass polygon, double posX, double posY, double posZ, double rotX, double rotY, long a10, double rotZ, @NotNull BodyParts part, @NotNull Color color) {
        long l10 = (a10 = b ^ a10) ^ 0x781693281C8FL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(stack, (String)((Object)Dismemberment.b("o", (int)175, (long)(0x6AC516AFFB89124DL ^ a10))));
        Intrinsics.checkNotNullParameter(model, (String)((Object)Dismemberment.b("o", (int)2718, (long)(0x4AC5A7A5576E1864L ^ a10))));
        Intrinsics.checkNotNullParameter(polygon, (String)((Object)Dismemberment.b("o", (int)26394, (long)(0x3C011CC1F161F5E8L ^ a10))));
        Intrinsics.checkNotNullParameter((Object)part, (String)((Object)Dismemberment.b("o", (int)5926, (long)(0x46B70BF44C7605D7L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)Dismemberment.b("o", (int)24634, (long)(0x1D52A32C9022F2D1L ^ a10))));
        stack.push();
        stack.translate(posX, posY, posZ);
        stack.scale(0.0555f, 0.0555f, 0.0555f);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees((float)rotX));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)rotY));
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)rotZ));
        Matrix4f matrix4f = stack.peek().getPositionMatrix();
        boolean bl2 = false;
        ModelPart modelPart = (ModelPart)part.t().invoke(model);
        Intrinsics.checkNotNull(matrix4f);
        N.s(n10, n11, modelPart, polygon, color, (short)n12, matrix4f);
        N.s(n10, n11, (ModelPart)part.p().invoke(model), polygon, color, (short)n12, matrix4f);
        stack.pop();
    }

    /*
     * Exception decompiling
     */
    public final void s(int a, int a, @NotNull ModelPart part, @NotNull PolygonRenderPass polygon, @NotNull Color color, short a, @NotNull Matrix4f mat) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [4[DOLOOP]], but top level block is 6[SIMPLE_IF_TAKEN]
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

    private static final boolean y(PlayerEntity playerEntity) {
        boolean bl2;
        block4: {
            block5: {
                long l10;
                long l11 = l10 = b ^ 0x1A95C3D7FF47L;
                long l12 = l11 ^ 0x77534CF3380CL;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 32);
                int n12 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0x41A0D6E5CAE8L;
                long cfr_ignored_0 = 0x148B211F896D5A9DL ^ l10;
                Intrinsics.checkNotNullParameter(playerEntity, "it");
                boolean bl3 = true;
                try {
                    try {
                        List list = Mc.i((char)n10, n11, (short)n12).getPlayers();
                        long cfr_ignoredFixall = 0x22D00DC45281F24BL ^ l10;
                        Intrinsics.checkNotNullExpressionValue(list, "players(...)");
                        bl2 = CollectionsKt.contains(list, playerEntity);
                        if (!bl3) break block4;
                        if (bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    N.d(l13, playerEntity);
                    bl2 = true;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean b(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean u(MatrixUtil02 vy2) {
        long l10 = b ^ 0x4697E9FEE8E4L;
        long l11 = l10 ^ 0x7D3109CCB0CFL;
        long cfr_ignored_0 = 0x73BD7F6BF02DD869L ^ l10;
        Intrinsics.checkNotNullParameter(vy2, "it");
        return vy2.s(l11);
    }

    private static final boolean z(Function1 function1, Object object) {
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
                        Dismemberment.b = KeyCombiner.a(8740761594415506349L, 8787050879816575149L, MethodHandles.lookup().lookupClass()).a(23434672467764L);
                        EnumHolder135 = var20 = Dismemberment.b ^ 43124646925496L;
                        var22Fixall = EnumHolder135 ^ 56784865819178L;
                        var24_2 = EnumHolder135 ^ 77396999875832L;
                        var26_3 = EnumHolder135 ^ 22942187713772L;
                        Dismemberment.g = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[26];
                        var16_7 = 0;
                        var15_8 = "\u0099\u00e2\u0091\u00aa\u00ea\u0019\u00db\u009fw\u0099<l\u00161\u0093`\u0010\u00be\u00d4\u00b1\u00b8hM\u00b1\u00d6\u00e0*\u0015\u008c\u00c0e\u0092\u00a8\u0018\u0010\u00fa\rd.\u0018:\r\u00e5U[\u00daW\u00c0\u00c1\u00b6W3f\u00c2\u00absG\u00ca \u00bd$\u00b3\u00dc\u0088I\u00d2\u00f2\u00bf\u00a6\u00dd\u0004\u001cZr9\u00ee\tNi\u00d8\u00a3P\u00935\u0002x\u0084\u008a\u00ab.\u00aa\u0010\u00c5D\u00f0\u00df1,\u00fcN2\u0012 \u00aeW;Z\u00a4\u0010\u00d1\u00bf\u001f\u0001\u00c0\u00c9CS,\u00bf-\u00bb\u00a4\u00c3&\u000f\u0088s\u0091\r\u00a3\u00be\u00ee\u0091\u009f\u001b \u00d8mg\u00ffI\u0081\u007f\u00c42\u00e0\u0094\u00c1\u00c8,\u0087^\"\u0001\u00ebV\u00d90\u00e1_.:V|\u00c6\u008e\u0013\u00b3\u00f8\u00fdT\u00d5\u0086\u00a6`\u00e6XL\u0004\u00c0m\u009d\u00e1r\u00c2\u00b9\u009cH\u00e5B\u008f\u00f2p\u00ced1\u00c8|q\u00e4:,\u00f2(u\"\u0081\u001dA\u009a%\u000f\u00c7\b\u0080\u00af\u00e6\u00af= \u00a3\rM\u009a\u009d0\u00a8/Nuker\u001dD9\n\u00b3\u001fSa\u000f\u00dd5}\u00de\u0096\u00b6\u00e95vN\u0092\tF\u0084|\u008c\u009f\u0013d\u0095j\u00e6\u00e6\u0018^\u00ba(in\u0080\u00eb,\u0014n\u0093\u0018\u00bcth\u00aa\u00e5\u00b5\u00c0\u0017\u009e\u0094K\u00fb\u0010\bKF\u0085\u00b0\u0082\u00e5\u00c8\u001fMf\u008d\u000fX)\u00a6\u00104\u00b2\u00f3\u00a7\u00a8\u001d^\u00916\u0007\u0092@\u001b\u00c2\u0095Z \u0090\u00d2F\u00ad\u00d0\u0003\u001e\u00a7e\u001e\u009e\u00e0_\u0089\"\u00a4\u008c-\u00c5 ?\u00e4\u00f2\u0011e\u0090?&\u0000\u00c8\u0013 \u0010Ra,\u00e2rY|\u00ecv\u00bd\u00c1d\u00ef\u0091\u00db\u00c1\u0018\u0085\u00a2\u00fd\u00c1\u009b\u00d0\u00d5\u00da\u00d6\u00ad\u00b0\u00ae\u0013\u00b4\u009eK\u00a4,\u0094\u009cK`\u0005\u00a7 p\u0085\u0014\u00de\u008e\u00c5-p\u007fC\u00d6E5\u00c6\u00ea\r\u00e6g\u0090\u00d5\u00ea=(\u00e2\t'(!\u00c9\u0093m\u0094\u0010\u00e9\u0099\u00ed\u00f4J\"\u0017G\u00eb\u0093\u00dc\u0093\u009d\u0081\"\n \u0013\u008c\u00be\u00b0\u00aeN!\u00f4R&(\u00fe\u00e75\u00f9R\u009aG\u00ab{\u00da\u00af\u00c0u\u001b2\f\u00f9\u00c3\u00ffaF =\u0087\u00bdlw\u00997o>H\u001ea\u00f95^LI\u00b1[\u00af\u00cbV\u0087>\u001a\u009b\b%#AutoMine[\u0010-\u00d1\u0086\u0002.\u000e\u00dc\u001b\u00f5K\u0098\u0091\u001b\u00e0\u00848\u0010[\u001d\u00ba\u0096j\u0087\u00b9\u0005\u00aa\u00a0\u00bc\u0004O\u00c4\u000b\u00fd\u0010\u0097\u0013\u00d4W\u0015\u0094\u008b\u00d6\u009a\u00b0\u00b8\u007fqc\u00be\f0o;\u00c3\u00cbix*\u0083\u00ae9Pl!\u00d4lPc-\u0018\u00fc\u000fB\u0082\u008e\u0010/\u00cd\fr>?\u00fb\u00c1\u001f\u00ee\u0010\u00f6\u00d9\u001fhS\u0094\u0086:\u00d8\u00a8B\u00e9 \u009cY\u00d7\u00c4\u00c1\u0000\u0001\u00d0D:\u009c\u0017\u00b0\u00ed\u00a2\u00feX\u00aeW\u0014\u00b9\u00b5\u008c\u00f4\u0082\u00b9\u00f1|I\u00bb\u009dd(,S\u0018\u0013\u00e2~\u000fp|\u008ff\u00f1o\u00e7\u00a2\u00ee\u00a1\u00b2\u001a\u00b2(\u00b6\u00d5V\u00e7G\u00e3\u00ea\u00e5CV\u0001\u00ab35s3\u00f9\u0094\u00f2\u0010\u0092\u00f6\"U\u00b2\u00c7\u008d6\u00076\\t:eJw";
                        var17_9 = "\u0099\u00e2\u0091\u00aa\u00ea\u0019\u00db\u009fw\u0099<l\u00161\u0093`\u0010\u00be\u00d4\u00b1\u00b8hM\u00b1\u00d6\u00e0*\u0015\u008c\u00c0e\u0092\u00a8\u0018\u0010\u00fa\rd.\u0018:\r\u00e5U[\u00daW\u00c0\u00c1\u00b6W3f\u00c2\u00absG\u00ca \u00bd$\u00b3\u00dc\u0088I\u00d2\u00f2\u00bf\u00a6\u00dd\u0004\u001cZr9\u00ee\tNi\u00d8\u00a3P\u00935\u0002x\u0084\u008a\u00ab.\u00aa\u0010\u00c5D\u00f0\u00df1,\u00fcN2\u0012 \u00aeW;Z\u00a4\u0010\u00d1\u00bf\u001f\u0001\u00c0\u00c9CS,\u00bf-\u00bb\u00a4\u00c3&\u000f\u0088s\u0091\r\u00a3\u00be\u00ee\u0091\u009f\u001b \u00d8mg\u00ffI\u0081\u007f\u00c42\u00e0\u0094\u00c1\u00c8,\u0087^\"\u0001\u00ebV\u00d90\u00e1_.:V|\u00c6\u008e\u0013\u00b3\u00f8\u00fdT\u00d5\u0086\u00a6`\u00e6XL\u0004\u00c0m\u009d\u00e1r\u00c2\u00b9\u009cH\u00e5B\u008f\u00f2p\u00ced1\u00c8|q\u00e4:,\u00f2(u\"\u0081\u001dA\u009a%\u000f\u00c7\b\u0080\u00af\u00e6\u00af= \u00a3\rM\u009a\u009d0\u00a8/Nuker\u001dD9\n\u00b3\u001fSa\u000f\u00dd5}\u00de\u0096\u00b6\u00e95vN\u0092\tF\u0084|\u008c\u009f\u0013d\u0095j\u00e6\u00e6\u0018^\u00ba(in\u0080\u00eb,\u0014n\u0093\u0018\u00bcth\u00aa\u00e5\u00b5\u00c0\u0017\u009e\u0094K\u00fb\u0010\bKF\u0085\u00b0\u0082\u00e5\u00c8\u001fMf\u008d\u000fX)\u00a6\u00104\u00b2\u00f3\u00a7\u00a8\u001d^\u00916\u0007\u0092@\u001b\u00c2\u0095Z \u0090\u00d2F\u00ad\u00d0\u0003\u001e\u00a7e\u001e\u009e\u00e0_\u0089\"\u00a4\u008c-\u00c5 ?\u00e4\u00f2\u0011e\u0090?&\u0000\u00c8\u0013 \u0010Ra,\u00e2rY|\u00ecv\u00bd\u00c1d\u00ef\u0091\u00db\u00c1\u0018\u0085\u00a2\u00fd\u00c1\u009b\u00d0\u00d5\u00da\u00d6\u00ad\u00b0\u00ae\u0013\u00b4\u009eK\u00a4,\u0094\u009cK`\u0005\u00a7 p\u0085\u0014\u00de\u008e\u00c5-p\u007fC\u00d6E5\u00c6\u00ea\r\u00e6g\u0090\u00d5\u00ea=(\u00e2\t'(!\u00c9\u0093m\u0094\u0010\u00e9\u0099\u00ed\u00f4J\"\u0017G\u00eb\u0093\u00dc\u0093\u009d\u0081\"\n \u0013\u008c\u00be\u00b0\u00aeN!\u00f4R&(\u00fe\u00e75\u00f9R\u009aG\u00ab{\u00da\u00af\u00c0u\u001b2\f\u00f9\u00c3\u00ffaF =\u0087\u00bdlw\u00997o>H\u001ea\u00f95^LI\u00b1[\u00af\u00cbV\u0087>\u001a\u009b\b%#AutoMine[\u0010-\u00d1\u0086\u0002.\u000e\u00dc\u001b\u00f5K\u0098\u0091\u001b\u00e0\u00848\u0010[\u001d\u00ba\u0096j\u0087\u00b9\u0005\u00aa\u00a0\u00bc\u0004O\u00c4\u000b\u00fd\u0010\u0097\u0013\u00d4W\u0015\u0094\u008b\u00d6\u009a\u00b0\u00b8\u007fqc\u00be\f0o;\u00c3\u00cbix*\u0083\u00ae9Pl!\u00d4lPc-\u0018\u00fc\u000fB\u0082\u008e\u0010/\u00cd\fr>?\u00fb\u00c1\u001f\u00ee\u0010\u00f6\u00d9\u001fhS\u0094\u0086:\u00d8\u00a8B\u00e9 \u009cY\u00d7\u00c4\u00c1\u0000\u0001\u00d0D:\u009c\u0017\u00b0\u00ed\u00a2\u00feX\u00aeW\u0014\u00b9\u00b5\u008c\u00f4\u0082\u00b9\u00f1|I\u00bb\u009dd(,S\u0018\u0013\u00e2~\u000fp|\u008ff\u00f1o\u00e7\u00a2\u00ee\u00a1\u00b2\u001a\u00b2(\u00b6\u00d5V\u00e7G\u00e3\u00ea\u00e5CV\u0001\u00ab35s3\u00f9\u0094\u00f2\u0010\u0092\u00f6\"U\u00b2\u00c7\u008d6\u00076\\t:eJw".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Dismemberment.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "$.\u00cf\u00ddy\u00fe\u008533\u001a\u008f\u00d8\u008a\u00fcQR:\u00a4\u00a5\u00d2\u0016\u001c7\u0097\u00e2f\u00b3T\u000bw\u00ea\u00fd\u008dm-\u001bM1}\u00e9O\u00a2\u00c5\u00e2\u00d9c\u00d5\u00e7K\u009e\f`\u00f1\u0091\t_W\u0080\u00d4\u00fb\u00f7\u0000h\u00e0\u00d5\u000f\u00b2\u00f3\u0092p\u00a3d\u0012\\\u00e3!\u0092\u009d\u00aa\u009a\u0094\t\u0012-x\u00f5\u0005\u00ed\u00b7\u000f\u00bb\u009dK\u0005\u0016\u00cd&\u001d1\u001dB\u0016\u00d4\u00d3\u00d0\u00f4\u00f9\u0096\u000e\u00f6\u00a8\u00b3\u00c8\u00ce\u00be\u00ccd\u0089x\u0018\u00dcU\u0097m\u007f\nQZ\u0004\u0091\u0015\u00f3\u0017\u0091t\u0098\u00f3q\u00e0\u00b4Vu\u0089\u00ea\u00bc\u00d9\u0015\u001d\u00aa$Z\u009d\u00e9-\u0015\u00b6\u00033\u00a5\u00b0_T\u00da.\u00fdl\u0080\u00f7\u00df\u008d1e\u00a9\u00a19\u00e8\u00a1\u00b7\n\u00ea\u00de\u0095~\u00db\u00f5Y\u0018,%#\u00bc\u000e>R\u00deP\u00b1\b^\u001c\u00ed&>\u00fa}+w\u00b4\u00de\OBFSTR\u00b9e\u00f2\u00a7\u001d\u0080\u00fd\u009c\u0093\u00d0 _\u00f9=\u00f8}\u00fbPl\u00d0\u0005Z\u000b\u00a8xS\u00ac\u00b6/\u0083\u00d13\u00b9\u00f1D*B\u0010\u000b!\u00cb\u00aff\u00b8\u00abe\u00c3\u00eb\u0005\u008db\u008bro";
                            var17_9 = "$.\u00cf\u00ddy\u00fe\u008533\u001a\u008f\u00d8\u008a\u00fcQR:\u00a4\u00a5\u00d2\u0016\u001c7\u0097\u00e2f\u00b3T\u000bw\u00ea\u00fd\u008dm-\u001bM1}\u00e9O\u00a2\u00c5\u00e2\u00d9c\u00d5\u00e7K\u009e\f`\u00f1\u0091\t_W\u0080\u00d4\u00fb\u00f7\u0000h\u00e0\u00d5\u000f\u00b2\u00f3\u0092p\u00a3d\u0012\\\u00e3!\u0092\u009d\u00aa\u009a\u0094\t\u0012-x\u00f5\u0005\u00ed\u00b7\u000f\u00bb\u009dK\u0005\u0016\u00cd&\u001d1\u001dB\u0016\u00d4\u00d3\u00d0\u00f4\u00f9\u0096\u000e\u00f6\u00a8\u00b3\u00c8\u00ce\u00be\u00ccd\u0089x\u0018\u00dcU\u0097m\u007f\nQZ\u0004\u0091\u0015\u00f3\u0017\u0091t\u0098\u00f3q\u00e0\u00b4Vu\u0089\u00ea\u00bc\u00d9\u0015\u001d\u00aa$Z\u009d\u00e9-\u0015\u00b6\u00033\u00a5\u00b0_T\u00da.\u00fdl\u0080\u00f7\u00df\u008d1e\u00a9\u00a19\u00e8\u00a1\u00b7\n\u00ea\u00de\u0095~\u00db\u00f5Y\u0018,%#\u00bc\u000e>R\u00deP\u00b1\b^\u001c\u00ed&>\u00fa}+w\u00b4\u00de\OBFSTR\u00b9e\u00f2\u00a7\u001d\u0080\u00fd\u009c\u0093\u00d0 _\u00f9=\u00f8}\u00fbPl\u00d0\u0005Z\u000b\u00a8xS\u00ac\u00b6/\u0083\u00d13\u00b9\u00f1D*B\u0010\u000b!\u00cb\u00aff\u00b8\u00abe\u00c3\u00eb\u0005\u008db\u008bro".length();
                            var14_10 = 248;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Dismemberment.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                Dismemberment.e = var18_6;
                Dismemberment.f = new String[26];
                Dismemberment.l = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[5];
                var3_16 = 0;
                var4_17 = "\u00ebd\u00c5X\u00a6q4Z\u00f7W\u0088r[\u00de@\u00da\u00d8\u0099\u00b8\u00d6\u009c5\u00a3\u001d";
                var5_18 = "\u00ebd\u00c5X\u00a6q4Z\u00f7W\u0088r[\u00de@\u00da\u00d8\u0099\u00b8\u00d6\u009c5\u00a3\u001d".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "#\u00c9\u0081[(\u00a1u\u00f2\u0006c\u00873\u008d\u00adX\u0091";
                    var5_18 = "#\u00c9\u0081[(\u00a1u\u00f2\u0006c\u00873\u008d\u00adX\u0091".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        Dismemberment.i = var6_15;
        Dismemberment.k = new Integer[5];
        var28_23 = new KProperty[WatermarkWidget];
        8937362522743624786L ^ var20;
        834788419400910393L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(Dismemberment.class, "sound", "getSound()Z", 0));
        7195741922926638702L ^ var20;
        3790745642774254653L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(Dismemberment.class, "lifeTime", "getLifeTime()I", 0));
        Dismemberment.d = var28_23;
        Dismemberment.N = new Dismemberment(var24_2);
        2081635194446759711L ^ var20;
        957086672106543657L ^ var20;
        Dismemberment.T = SettingFactory.R(Dismemberment.N, "sound", true, null, null, 12, var26_3, null);
        7524886531637597299L ^ var20;
        9197246154221248952L ^ var20;
        3104892598202370149L ^ var20;
        4576820417898857188L ^ var20;
        Dismemberment.c = SettingFactory.o(Dismemberment.N, "life-time", 10, new IntRange(3, 100), var22Fixall, null, null, 24, null);
        Dismemberment.W = new ArrayList<E>();
        Dismemberment.s = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AEC;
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
                throw new RuntimeException("su/catlean/Dismemberment", exception);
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
            Dismemberment.f[n11] = Dismemberment.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Dismemberment.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Dismemberment" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5C46;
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
                throw new RuntimeException("su/catlean/Dismemberment", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Dismemberment.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Dismemberment.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Dismemberment" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Dismemberment.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Dismemberment.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

