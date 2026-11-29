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

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder22;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder58;
import su.catlean.EnumHolder68;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder86;
import su.catlean.mixins.accessors.ServerboundMovePlayerPacketAccessor;
import su.catlean.InteractUtil;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.EnumHolder135;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class NoFall
extends ModuleBase {
    @NotNull
    public static final NoFall S;
    static final KProperty[] f;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final LambdaFn41 M;
    @NotNull
    private static final LambdaFn29 z;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final ReflectionUtil84 Q;
    private static boolean y;
    private static int n;
    private static int q;
    private static boolean I;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map k;
    private static final long[] m;
    private static final Integer[] o;
    private static final Map r;

    private NoFall(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4D7C7387B452L;
        long cfr_ignored_0 = 0x27BAC019D1866296L ^ l10;
        super(l11, "no-fall", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder22 H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3C71AF50883EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder22)((Object)g.k((short)n10, this, f[0], (short)n11, n12));
    }

    private final EnumHolder68 h(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x529674A51D6EL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder68)((Object)M.k((short)n11, this, f[1], (short)n12, n13));
    }

    private final int P(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x4FC848E3883FL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)z.k((short)n11, this, f[WatermarkWidget], (short)n12, n13)).intValue();
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x794704F267A6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, f[3], (short)n11, n12);
    }

    private final boolean C(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x3862DA34D23AL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n12, this, f[4], (short)n13, n14);
    }

    private final boolean A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1BE9AA4C0E56L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, f[5], (short)n11, n12);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2B3B21932F6BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, f[NoFall.c("w", (int)20302, (long)(0x6CA9FA5FBA6BDEABL ^ l10))], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x279A4762D5A6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, f[NoFall.c("w", (int)24180, (long)(0x3BACFA6251A2B558L ^ l10))], (short)n11, n12);
    }

    private final boolean d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x15016186FE76L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)l.k((short)n10, this, f[NoFall.c("w", (int)24922, (long)(0x39558A93DF53A1ACL ^ l10))], (short)n11, n12);
    }

    /*
     * Exception decompiling
     */
    @Flow
    public final void k(@NotNull PlayerUpdateEvent e) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[TRYBLOCK]], but top level block is 41[SWITCH]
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

    private final void a(SearchInvResult s12, long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x41C1D07E5B2DL;
        long l13 = l11 ^ 0x6D86FB3CDFC9L;
        long l14 = l11 ^ 0x129F157D1938L;
        long l15 = l11 ^ 0xAFF67908C8DL;
        int n10 = (int)(l15 >>> 48);
        int n11 = (int)(l15 << 16 >>> 48);
        int n12 = (int)(l15 << 32 >>> 32);
        DefaultConstructorMarker defaultConstructorMarker = null;
        int n13 = WatermarkWidget;
        Function0<Unit> function0 = () -> NoFall.q(s12);
        int n14 = 0;
        Rotation qq2 = new Rotation(Mc.f(l13).getYaw(), 90.0f, l14, false, null, (int)NoFall.c("w", (int)18741, (long)(0x5BC264F35E2658B2L ^ l10)), null);
        InputManager.Z.l(l12, new LambdaFn25((char)n10, qq2, n14, (char)n11, n12, function0, n13, defaultConstructorMarker));
    }

    private final void h(long l10, SearchInvResult s12, BlockPos blockPos, int n10) {
        block4: {
            LambdaFn25 rx2;
            EnumHolder122 st2;
            int n11;
            BlockPos blockPos2;
            InteractUtil ml2;
            long l11;
            long l12 = l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ b;
            long l13 = l12 ^ 0x4AA5BEFCF2FAL;
            long l14 = l12 ^ 0x5C0F8F335055L;
            int n12 = (int)(l14 >>> 32);
            int n13 = (int)(l14 << 32 >>> 56);
            int n14 = (int)(l14 << 40 >>> 40);
            long l15 = l12 ^ 0x66E295BE761EL;
            long l16 = l12 ^ 0x28822B166073L;
            CallSite callSite = ReflectionInterop.a("A", (long)8488015101182393368L, (long)l11);
            try {
                ml2 = InteractUtil.j;
                blockPos2 = blockPos;
                n11 = s12.I();
                st2 = this.d(l16) ? EnumHolder122.GRIM : EnumHolder122.Strict;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            LambdaFn25 rx3 = InteractUtil.o(ml2, blockPos2, n11, st2, n12, EnumHolder86.Normal, EnumHolder135.ALL, (float)Mc.f(l15).getBlockInteractionRange(), 0.0f, (int)NoFall.c("w", (int)29363, (long)(0x2697407271E14AF9L ^ l11)), EnumHolder58.Silent, null, false, (int)NoFall.c("w", (int)3458, (long)(0x847531DE5D735C2L ^ l11)), (byte)n13, n14, null);
            try {
                if (callSite == false) break block4;
                rx2 = rx3;
                if (rx2 == null) break block4;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            LambdaFn25 rx4 = rx2;
            boolean bl2 = false;
            InputManager.Z.l(l13, rx3);
            Q.a();
        }
    }

    /*
     * Exception decompiling
     */
    private final boolean G(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[TRYBLOCK]], but top level block is 14[SWITCH]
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
     */
    @Flow
    public final void Z(@NotNull SendPacket e) {
        block39: {
            block41: {
                block40: {
                    block30: {
                        block38: {
                            block37: {
                                block36: {
                                    block34: {
                                        block35: {
                                            block33: {
                                                block32: {
                                                    block31: {
                                                        EnumHolder135 = var2_2 = NoFall.b ^ 132817556594514L;
                                                        var4_3 = EnumHolder135 ^ 130062299014577L;
                                                        var6_4 = EnumHolder135 ^ 19078469109140L;
                                                        Intrinsics.checkNotNullParameter(e, "e");
                                                        var8_5 = false;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (!(e.getPacket() instanceof PlayerMoveC2SPacket)) break block30;
                                                                        if (this.H(var4_3) != EnumHolder22.GRIM_NEW) break block31;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException Proxy) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    ShaderManager = NoFall.q;
                                                                    if (var8_5) break block32;
                                                                }
                                                                catch (NoWhenBranchMatchedException Internal36) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                2962815577597545731L ^ var2_2;
                                                                if (ShaderManager >= 11) break block31;
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            ShaderManager = 1;
                                                            break block32;
                                                        }
                                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    ShaderManager = 0;
                                                }
                                                var9_6 = ShaderManager;
                                                try {
                                                    EnumHolder137 = NoFall.I;
                                                    if (var8_5) break block33;
                                                    if (EnumHolder137 == 0) break block30;
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                EnumHolder137 = var9_6;
                                            }
                                            try {
                                                try {
                                                    if (EnumHolder137 != 0) {
                                                        RenderUtil08 = e.getPacket();
                                                        1776777466898266972L ^ var2_2;
                                                        Intrinsics.checkNotNull(RenderUtil08, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ServerboundMovePlayerPacketAccessor");
                                                        ItemUtil10 = (ServerboundMovePlayerPacketAccessor)RenderUtil08;
                                                        v10 = Mc.f(var6_4).isOnGround();
                                                        if (var8_5) break block34;
                                                    }
                                                    ** GOTO lbl91
                                                }
                                                catch (NoWhenBranchMatchedException v11) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (v10) break block35;
                                            }
                                            catch (NoWhenBranchMatchedException v12) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v10 = true;
                                            break block34;
                                        }
                                        v10 = false;
                                    }
                                    ItemUtil10.setGround(v10);
                                    var10_7 = NoFall.q;
                                    try {
                                        NoFall.q = var10_7 + 1;
                                        if (!var8_5) break block36;
lbl91:
                                        // WatermarkWidget sources

                                        v13 = e.getPacket();
                                        8479594405104166360L ^ var2_2;
                                        Intrinsics.checkNotNull(v13, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ServerboundMovePlayerPacketAccessor");
                                        ((ServerboundMovePlayerPacketAccessor)v13).setGround(false);
                                    }
                                    catch (NoWhenBranchMatchedException v14) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    v15 = Mc.f(var6_4).isOnGround();
                                    if (var8_5) break block37;
                                    if (v15 == 0) break block30;
                                }
                                catch (NoWhenBranchMatchedException v16) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                v15 = NoFall.n;
                            }
                            try {
                                try {
                                    try {
                                        if (v15 != 0 || this.H(var4_3) != EnumHolder22.GRIM_NEW) break block30;
                                    }
                                    catch (NoWhenBranchMatchedException v17) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    v18 = var9_6;
                                    if (var8_5) break block38;
                                }
                                catch (NoWhenBranchMatchedException v19) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (v18 != 0) break block30;
                            }
                            catch (NoWhenBranchMatchedException v20) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v18 = 1;
                        }
                        NoFall.n = v18;
                    }
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block39;
                            if (!var8_5) break block40;
                        }
                        catch (NoWhenBranchMatchedException v21) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v22 = false;
                        break block41;
                    }
                    catch (NoWhenBranchMatchedException v23) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v22 = true;
            }
            ReflectionInterop.a("A", (boolean)v22, (long)-4134700306921218259L, (long)var2_2);
        }
    }

    private final void T(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x67E322369CC4L;
        long l13 = l11 ^ 0x4571A8CBEC17L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        Mc.f(l12).setSprinting(false);
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.forwardKey.setPressed(false);
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.backKey.setPressed(false);
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.leftKey.setPressed(false);
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.rightKey.setPressed(false);
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey.setPressed(false);
    }

    @Override
    public void n(long l10) {
        I = false;
    }

    private static final boolean u() {
        boolean bl2;
        long l10 = b ^ 0x2F58637CB686L;
        long l11 = l10 ^ 0x4F3E3AEF5935L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            bl2 = S.h((short)n10, n11, (short)n12) == EnumHolder68.Custom;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean U() {
        boolean bl2;
        long l10 = b ^ 0x5F7E1C986884L;
        long l11 = l10 ^ 0x51FF9EFE1267L;
        try {
            bl2 = S.H(l11) == EnumHolder22.Items;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean w() {
        boolean bl2;
        block8: {
            block7: {
                NoFall ov2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = b ^ 0x648E1E86991DL;
                    long l13 = l12 ^ 0x6A0F9CE0E3FEL;
                    l10 = l12 ^ 0x2F3937420C66L;
                    bl3 = false;
                    try {
                        try {
                            ov2 = S;
                            if (bl3) break block6;
                            if (ov2.H(l13) != EnumHolder22.Items) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ov2 = S;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    bl2 = ov2.R(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean r() {
        boolean bl2;
        long l10 = b ^ 0x5012EEDB4FD6L;
        long l11 = l10 ^ 0x5E936CBD3535L;
        try {
            bl2 = S.H(l11) == EnumHolder22.Items;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean t() {
        boolean bl2;
        long l10 = b ^ 0x1E98629D8E87L;
        long l11 = l10 ^ 0x1019E0FBF464L;
        try {
            bl2 = S.H(l11) == EnumHolder22.Items;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean b() {
        boolean bl2;
        long l10 = b ^ 0x754BEB29A5E4L;
        long l11 = l10 ^ 0x7BCA694FDF07L;
        try {
            bl2 = S.H(l11) == EnumHolder22.Items;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean f() {
        boolean bl2;
        long l10 = b ^ 0x19486E715CDCL;
        long l11 = l10 ^ 0x17C9EC17263FL;
        try {
            bl2 = S.H(l11) == EnumHolder22.Items;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final Unit q(SearchInvResult s12) {
        block4: {
            long l10;
            long l11;
            block5: {
                long l12;
                long l13 = l12 = b ^ 0x18A81C85C6B6L;
                l11 = l13 ^ 0x7139EE9DDC70L;
                long l14 = l13 ^ 0x738911FDDCCAL;
                long l15 = l13 ^ 0x69EEAC3ECF2CL;
                long l16 = l13 ^ 0x3A8F357D3E7FL;
                int n10 = (int)(l16 >>> 32);
                int n11 = (int)(l16 << 32 >>> 40);
                int n12 = (int)(l16 << 56 >>> 56);
                l10 = l13 ^ 0x32AA1CA56B4AL;
                ItemUtil.I.f(n10, n11, (byte)n12);
                s12.t(l14);
                boolean bl2 = true;
                ActionResult actionResult = EntityUtil17.y(Hand.MAIN_HAND, l15, Mc.f(l11).getYaw(), 90.0f);
                try {
                    try {
                        if (!bl2) break block4;
                        if (Intrinsics.areEqual(actionResult, ActionResult.PASS)) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Q.a();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Mc.f(l11).swingHand(Hand.MAIN_HAND);
            ItemUtil.I.q(l10);
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        NoFall.b = KeyCombiner.a(-5430397794258887966L, 1629343015856336212L, MethodHandles.lookup().lookupClass()).a(230175712737013L);
                        EnumHolder135 = var20 = NoFall.b ^ 99338604146698L;
                        var22Fixall = EnumHolder135 ^ 46764695242400L;
                        var24_2 = EnumHolder135 ^ 70104029597589L;
                        var26_3 = EnumHolder135 ^ 15327198955622L;
                        var28_4 = EnumHolder135 ^ 72545382358820L;
                        NoFall.k = new HashMap<K, V>(13);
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
                        var18_7 = new String[38];
                        var16_8 = 0;
                        var15_9 = "9-\u00f6\u00bb\u00c3\u00a6uv\u00f7\u00b4\u00cb\u00f3$V\u00a2\u0013\u0083\u0092)Y\u00db]\u00d4\u008c\u00bc\u0084\u009d0*\u0085\u008f\u00d2\u008c7\u0083\u00c9\u00dc\u00c6h\u0089 \u00bbD\u00df\u00d2\u00c2=;/\u00e1K\u0016\u00b7:\u00ccC\u0010g\u00a2m!\u00f4\u00ed\u00d9\u00fa\u008f\u0083\u00b1\u00b4\u00a3[\u00d1\u000e\u0018d\u00fc\u0085n\u00df\u00d2@,v\u00f9\u00a59?M\u001dY>\u00e8\u00c7#\u0087z\u0000* w\u00e0\u0012\u0091\u00f7\u00f4\u0089\u00fe+%\u008b\u009f\u0093\u0007pW\u009f\u008d%=\u00aa\t\u0005v\u00d0\u0091\u00dc\u00e3)J\u000f<\u0010\u00d5\u00db\u00f7\f)\u00bd\u00f5\u00d8\u00b9!\u0017\u001c\u00e2D\u00f2\u00c5(j\t\u00f4\u0084\u00c8\u00baB\u00f7\u0097\u0001X\u00d3;\u00da\"\u00f7k\u00f7-\u00d2LEv\u00a5\u00af\u00bb\u001eTC\u00f4\f}\u00b7\u00d3\u00a8\u00f5\u00a8I\u00cc\u00c5\u0018\u00c2\u001eapu9[\u00cda\u0010\u00cc\u001c\u0094W\u00e9\u00fe\u00a8rP\u00ee\u00f9\u009b\u009d6\u0010\u00db\u00b1.\u00cb\u00ce\u00ba\u00e3\u009e)\u009d\u00ee\u00c1\u009f;i\u00bf\u0010%\u00d2\u009fWt9\u00d4U]o\u000e\u00cf\u00d5\u00a3\u001b%\u0018\u00f4\u00a4\u00ad\u0097`\u00a5\u0097\u00ee\rD\u00f7\u0094\u00c9\u00fc'K\u0089\u00e8\u000b\u00b4N\u00ab\u00f1\u0018\u0018\u008a\u0092G\u00e71\u0002\u00bd\u000b\u009e\u00efW=\u00cd3\u0080\u00b9!s\u00a9[\u00c5\u00b3^\u00ad\u0010Y\u0000\\\u00c4o\u00fa\u00a1s\u0007tx\u0087\u00a7\u00f3\u00da\u00fd@\r\u00ab\u000b\u0090\u00c6\u00c8\n ]\u00db\u00aa\u00c6u>N91F\u0019\u00c8\u009e\u00d9\u0085;\u00efW\u0084\u0016\u0013'N\u00da\u00feJ\u0014\u00e3!L\u00fa\u0018dz\u00f3a`\u00ef\u00a3\u00c1D\u0007\u008c\u008a\u008f\u009e\u0016E\u0017\u00a7I-\u0004(B\u0083\u0010\u00ac\u0018oA]\u00e6\u00aa\u00b9\u0018\tR\u0089l\u00e4}\u00bc } \u0017=\u001e\u00df%\u00ed\u00acB\u001d,\"\u0096r\u00cd.\u0015\u001d\u00be\u001d\u00cd\u00d1i\u0095\u00d6\u0093\u00d7\u00d0\u0098n\u00fa \u0000\"3\u00da\u0089/\rgb\u00ba\\\u009a\u00afF\u00a2\u00ca\u000e\u00b2\u0093\\A(\u000e\u0096\u00df.\u00f13e\u00ce\u009a) \u00d2=\u00d5\u00e3\u00b6\u00b9\u00b1\u00f3o\u0010m\u00e9\u00f7\u00ca\u0013\u00cf\u0097b/\u00fd\t\u00fb\u00be\u0094$\u0001\u00ccW\u00baC\f\\ \u00ab\u00b5\\o\t\u0019\u00b5\u00d3\u00f7\t0I\u00d2Y\u001c\u0086\u00c0!f\u00b4f\u00c1,|\u00fc\r\u0090\u0014\u00d7\u0019\u00cb\f\u0018\u0002\u00d3Wk\u0086\u00c0\n\u00e8\u00f4\u00a2\u0081q\u00d8\\\u001b\u0093>\u00db\u00c5Em\u00e6\u00af\u00a4\u00182C\u0013(\u0096l\u00d6\u00cf%HandChams\u00a2\u00a9\u00f7\u00f9\u00ad\u00a1\u00a5\u00f4T\u00c0\u0088-\u009b \u00af\u001dg\u009f\u00eaC\u00e6\u001cK\u00a7\u00a8(D\u009a\u00f64E\u009d\u00beL\u00cbS\u00ab\u00b0I\u0018\u009c\u009dh\u00f1\u00a81\u0010f\u00db-\u00d3\u0003\u00b6\u0006\u009d\u00fby\u00e4/\u00f6\u0094\u00d4\u00a1\u0010\u0014]|\u00fe\u00e6\u0016\u0082\u00fc\u00ce\u001dA\t\u0011a\u001aX\u0018A\u00db\u001d\u0011\t\u0000z\u009a\u0018\u00806\u00cb\u008f9\u007fIH\u00f23\u00fd\r\u00b8\u009a\b\u0018\u00a5\u0013(=\u00b7\u00b2\u009d\u00df\u001bc\u00f4\u00c5\u00beN\t\u001c\u0099#\u00841VM\u0080Z\u0018\u00fc\u0098<P\u00d6\u00c7\u0087\u00db\u001d\u0087\u00a6\u0016\u008cd\u0014\u00f0\u00fe\u0012\u0087\u00f0W\u0017\u00ee\u00d0\u00a0\u008f\u0082P\u0002\u00faVV\u00dcu\u009a\u00c2B\u00e9\u00bd\u0091i]\u0010\u00c0\u001fEW[\u00ff\u00d2aQjR[\u00f8G\u0002x\u00d8B\u008b'\u000bk\u00c2nh d\u00ee\u007f1\u00c0\u001dp\u0085\u0080\u00feK\rxT\u00fd\u00a2=\u00fdt\u0097\u00e6@\u0080\u00c6[\u00cd\u00da}\u0089&\u0002\u00e1\u000f\u008f\u00cf\u0091\u0099S\u009e\u00a0\u00b1\n[\u0097\u0092\u00cfg\u008e\u00a0\u00d9\u00ef\u009a\u00c5\u00b8D\u00cd\u00ec\u00ca\u009b\u00c8\u00ba{M]\u00edI\u00ee\u008d\u0002\u00ba\u00f9y\u00f8\u00d4\u00fa}\u001e\u00cb\u00a5\u0082\u000e\u000f~\u00fd4\u0098Kq\u00ff\u00f4\u00b1-\u0090\u001a\u00fd9\u00f2n\u007f*\u00d2<\u00e1\u0096\u00b7\u00be\u00bc\n\u00a4\u00c8\u008f\u00a5\u00dd\"\u00fb\u00cd(\u00a5!V\"GU\u00a6\u00ad,\u00048\u0095\u00ca\u0018\u00d6\u00a0\u00b7uS\u00aa\u00c0 \u00f7\u00ec@\u00df,\u001c$\u001eE8\u00a0\u0013I\u009d\u0011\u00a5\u0082\u0000\u00188\u00d94\u00f5\u00e3\u00f2\u0092\u00de5\u0096\u00e0 ~\u0013\u00c6\u00fe\u00be,q\u00b8\u00b5\u00fb\u0096\u00f5\u0010\u00cae\u00c2\u00db-3X\u00cc\u00fdp\u009b\u00d9r\u00ae\u0089\u00a9 \u00b3\u00ce\u00cc\r\u00d3\u0017WN\u00cdEv\u0000\u00c8\u001f\u00e2X&\u00d5;\u00af\u00a5\u00e471w\u00c6\u00c8\u00b6\u00f4\u00c3\u0002\u00dc \u0093~\u00a4\u001e\u00c9\u00db\u0003\u00e6\u00ab5\u00c8\u00d0\u00aa\MainhandTotem\u008b\u00b1\u0015\u0004\u0003\f\u008dTD>~$\u00e2\u00a7\u0087Q\u00a1 )3\u0004\u009am\u00e5x\u00ef\u00b0\u00b1n\u00cc_\"4\u00f2\u009f\u00b6\u0092\u009a\u00fb\u0082\u0005?\u00ea\u00bd\u00df\u00cd\u00ea|K=\u00a0\u00dc\u00e34\u00be\u00b3\u00f6\u00d27\u00b0\u00d8uS\u00ceRa\u008b\u00f8\u0004\u0099\u001c\u00c9\f\u0091@\u00c1\u00ff~LQ\u0005\u00b2\u001fX1[\u009f\u0082\u00e7\u00eb#mY>\u0093V\u00df\r\u0080\u00d0\u00baTC\u00c1s\u00bd\u0002\u00d1\u00cb\u00a2#s\u00fc\u00f1\u00bf\u00e2FyL\u00a4\"\u00c9T\u0019.7\u0089\u00de\u00e2q2++\u0016l\u00ba \f\u0091\u0086\u0091\u00b6!\u0000\u00e6\u0007\u001c@\u00c8t\u00abQ\u0002\u00b3\u009d\u00c4\u00b5W\u00c7\u00a5\u00fd\u000f\u00c0\u0097\u0012\u0083\u0017\u00e4\u00bc\u00cdB\u00cd\u00d0A\t\u00e7\u00e8\u00c9*\u001b%g\u00bcm\u0001\u00de'=([%1\u0084\u0099\u0002\u0005\u00ce!\u00ac.[C9\u0085z\u00b2Q)\u00e1\u00bf\u0011 \u00faSw-7\u00e2\u0086\u0019a_\t\u009b\u00ab$\u00d5\u00e6R\u0096z\u00c3\u00b0\u00cb|?;\u00ad\u00c3\u00cb3o\u0093b\u0010gO\u00e9\u00ab\u00ae\u00c0=\u00f1\u00f5\u0018~\"\u00ad\u00c3#\u00ea";
                        var17_10 = "9-\u00f6\u00bb\u00c3\u00a6uv\u00f7\u00b4\u00cb\u00f3$V\u00a2\u0013\u0083\u0092)Y\u00db]\u00d4\u008c\u00bc\u0084\u009d0*\u0085\u008f\u00d2\u008c7\u0083\u00c9\u00dc\u00c6h\u0089 \u00bbD\u00df\u00d2\u00c2=;/\u00e1K\u0016\u00b7:\u00ccC\u0010g\u00a2m!\u00f4\u00ed\u00d9\u00fa\u008f\u0083\u00b1\u00b4\u00a3[\u00d1\u000e\u0018d\u00fc\u0085n\u00df\u00d2@,v\u00f9\u00a59?M\u001dY>\u00e8\u00c7#\u0087z\u0000* w\u00e0\u0012\u0091\u00f7\u00f4\u0089\u00fe+%\u008b\u009f\u0093\u0007pW\u009f\u008d%=\u00aa\t\u0005v\u00d0\u0091\u00dc\u00e3)J\u000f<\u0010\u00d5\u00db\u00f7\f)\u00bd\u00f5\u00d8\u00b9!\u0017\u001c\u00e2D\u00f2\u00c5(j\t\u00f4\u0084\u00c8\u00baB\u00f7\u0097\u0001X\u00d3;\u00da\"\u00f7k\u00f7-\u00d2LEv\u00a5\u00af\u00bb\u001eTC\u00f4\f}\u00b7\u00d3\u00a8\u00f5\u00a8I\u00cc\u00c5\u0018\u00c2\u001eapu9[\u00cda\u0010\u00cc\u001c\u0094W\u00e9\u00fe\u00a8rP\u00ee\u00f9\u009b\u009d6\u0010\u00db\u00b1.\u00cb\u00ce\u00ba\u00e3\u009e)\u009d\u00ee\u00c1\u009f;i\u00bf\u0010%\u00d2\u009fWt9\u00d4U]o\u000e\u00cf\u00d5\u00a3\u001b%\u0018\u00f4\u00a4\u00ad\u0097`\u00a5\u0097\u00ee\rD\u00f7\u0094\u00c9\u00fc'K\u0089\u00e8\u000b\u00b4N\u00ab\u00f1\u0018\u0018\u008a\u0092G\u00e71\u0002\u00bd\u000b\u009e\u00efW=\u00cd3\u0080\u00b9!s\u00a9[\u00c5\u00b3^\u00ad\u0010Y\u0000\\\u00c4o\u00fa\u00a1s\u0007tx\u0087\u00a7\u00f3\u00da\u00fd@\r\u00ab\u000b\u0090\u00c6\u00c8\n ]\u00db\u00aa\u00c6u>N91F\u0019\u00c8\u009e\u00d9\u0085;\u00efW\u0084\u0016\u0013'N\u00da\u00feJ\u0014\u00e3!L\u00fa\u0018dz\u00f3a`\u00ef\u00a3\u00c1D\u0007\u008c\u008a\u008f\u009e\u0016E\u0017\u00a7I-\u0004(B\u0083\u0010\u00ac\u0018oA]\u00e6\u00aa\u00b9\u0018\tR\u0089l\u00e4}\u00bc } \u0017=\u001e\u00df%\u00ed\u00acB\u001d,\"\u0096r\u00cd.\u0015\u001d\u00be\u001d\u00cd\u00d1i\u0095\u00d6\u0093\u00d7\u00d0\u0098n\u00fa \u0000\"3\u00da\u0089/\rgb\u00ba\\\u009a\u00afF\u00a2\u00ca\u000e\u00b2\u0093\\A(\u000e\u0096\u00df.\u00f13e\u00ce\u009a) \u00d2=\u00d5\u00e3\u00b6\u00b9\u00b1\u00f3o\u0010m\u00e9\u00f7\u00ca\u0013\u00cf\u0097b/\u00fd\t\u00fb\u00be\u0094$\u0001\u00ccW\u00baC\f\\ \u00ab\u00b5\\o\t\u0019\u00b5\u00d3\u00f7\t0I\u00d2Y\u001c\u0086\u00c0!f\u00b4f\u00c1,|\u00fc\r\u0090\u0014\u00d7\u0019\u00cb\f\u0018\u0002\u00d3Wk\u0086\u00c0\n\u00e8\u00f4\u00a2\u0081q\u00d8\\\u001b\u0093>\u00db\u00c5Em\u00e6\u00af\u00a4\u00182C\u0013(\u0096l\u00d6\u00cf%HandChams\u00a2\u00a9\u00f7\u00f9\u00ad\u00a1\u00a5\u00f4T\u00c0\u0088-\u009b \u00af\u001dg\u009f\u00eaC\u00e6\u001cK\u00a7\u00a8(D\u009a\u00f64E\u009d\u00beL\u00cbS\u00ab\u00b0I\u0018\u009c\u009dh\u00f1\u00a81\u0010f\u00db-\u00d3\u0003\u00b6\u0006\u009d\u00fby\u00e4/\u00f6\u0094\u00d4\u00a1\u0010\u0014]|\u00fe\u00e6\u0016\u0082\u00fc\u00ce\u001dA\t\u0011a\u001aX\u0018A\u00db\u001d\u0011\t\u0000z\u009a\u0018\u00806\u00cb\u008f9\u007fIH\u00f23\u00fd\r\u00b8\u009a\b\u0018\u00a5\u0013(=\u00b7\u00b2\u009d\u00df\u001bc\u00f4\u00c5\u00beN\t\u001c\u0099#\u00841VM\u0080Z\u0018\u00fc\u0098<P\u00d6\u00c7\u0087\u00db\u001d\u0087\u00a6\u0016\u008cd\u0014\u00f0\u00fe\u0012\u0087\u00f0W\u0017\u00ee\u00d0\u00a0\u008f\u0082P\u0002\u00faVV\u00dcu\u009a\u00c2B\u00e9\u00bd\u0091i]\u0010\u00c0\u001fEW[\u00ff\u00d2aQjR[\u00f8G\u0002x\u00d8B\u008b'\u000bk\u00c2nh d\u00ee\u007f1\u00c0\u001dp\u0085\u0080\u00feK\rxT\u00fd\u00a2=\u00fdt\u0097\u00e6@\u0080\u00c6[\u00cd\u00da}\u0089&\u0002\u00e1\u000f\u008f\u00cf\u0091\u0099S\u009e\u00a0\u00b1\n[\u0097\u0092\u00cfg\u008e\u00a0\u00d9\u00ef\u009a\u00c5\u00b8D\u00cd\u00ec\u00ca\u009b\u00c8\u00ba{M]\u00edI\u00ee\u008d\u0002\u00ba\u00f9y\u00f8\u00d4\u00fa}\u001e\u00cb\u00a5\u0082\u000e\u000f~\u00fd4\u0098Kq\u00ff\u00f4\u00b1-\u0090\u001a\u00fd9\u00f2n\u007f*\u00d2<\u00e1\u0096\u00b7\u00be\u00bc\n\u00a4\u00c8\u008f\u00a5\u00dd\"\u00fb\u00cd(\u00a5!V\"GU\u00a6\u00ad,\u00048\u0095\u00ca\u0018\u00d6\u00a0\u00b7uS\u00aa\u00c0 \u00f7\u00ec@\u00df,\u001c$\u001eE8\u00a0\u0013I\u009d\u0011\u00a5\u0082\u0000\u00188\u00d94\u00f5\u00e3\u00f2\u0092\u00de5\u0096\u00e0 ~\u0013\u00c6\u00fe\u00be,q\u00b8\u00b5\u00fb\u0096\u00f5\u0010\u00cae\u00c2\u00db-3X\u00cc\u00fdp\u009b\u00d9r\u00ae\u0089\u00a9 \u00b3\u00ce\u00cc\r\u00d3\u0017WN\u00cdEv\u0000\u00c8\u001f\u00e2X&\u00d5;\u00af\u00a5\u00e471w\u00c6\u00c8\u00b6\u00f4\u00c3\u0002\u00dc \u0093~\u00a4\u001e\u00c9\u00db\u0003\u00e6\u00ab5\u00c8\u00d0\u00aa\MainhandTotem\u008b\u00b1\u0015\u0004\u0003\f\u008dTD>~$\u00e2\u00a7\u0087Q\u00a1 )3\u0004\u009am\u00e5x\u00ef\u00b0\u00b1n\u00cc_\"4\u00f2\u009f\u00b6\u0092\u009a\u00fb\u0082\u0005?\u00ea\u00bd\u00df\u00cd\u00ea|K=\u00a0\u00dc\u00e34\u00be\u00b3\u00f6\u00d27\u00b0\u00d8uS\u00ceRa\u008b\u00f8\u0004\u0099\u001c\u00c9\f\u0091@\u00c1\u00ff~LQ\u0005\u00b2\u001fX1[\u009f\u0082\u00e7\u00eb#mY>\u0093V\u00df\r\u0080\u00d0\u00baTC\u00c1s\u00bd\u0002\u00d1\u00cb\u00a2#s\u00fc\u00f1\u00bf\u00e2FyL\u00a4\"\u00c9T\u0019.7\u0089\u00de\u00e2q2++\u0016l\u00ba \f\u0091\u0086\u0091\u00b6!\u0000\u00e6\u0007\u001c@\u00c8t\u00abQ\u0002\u00b3\u009d\u00c4\u00b5W\u00c7\u00a5\u00fd\u000f\u00c0\u0097\u0012\u0083\u0017\u00e4\u00bc\u00cdB\u00cd\u00d0A\t\u00e7\u00e8\u00c9*\u001b%g\u00bcm\u0001\u00de'=([%1\u0084\u0099\u0002\u0005\u00ce!\u00ac.[C9\u0085z\u00b2Q)\u00e1\u00bf\u0011 \u00faSw-7\u00e2\u0086\u0019a_\t\u009b\u00ab$\u00d5\u00e6R\u0096z\u00c3\u00b0\u00cb|?;\u00ad\u00c3\u00cb3o\u0093b\u0010gO\u00e9\u00ab\u00ae\u00c0=\u00f1\u00f5\u0018~\"\u00ad\u00c3#\u00ea".length();
                        var14_11 = 40;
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
                            var18_7[var16_8++] = NoFall.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00de\u001bY\u00e0{\u001b\u00f2\u00c6s\u00e6\nf\u00d0\u00a2!\\\u0000Z;<\u009a\u00eb\u00c1\u0010*\u00b3%$\u00b5z\u0093iG^\u0006\u00ad5\u00ea\u00da\u008f\tC kX>M\u00f2(t~\u00e04\u0095\u00b5\u00b5\u00e37\u00b3\u00cb\u00ad\u00b1\u00ca\u00c6\u0085\u00ef\u00e5\u00e6\u00ca\u0016\u00c1\u00f1\u00f2\u00cc\u00a2\u00a8\u00c2\u0099\u00c2\u00d6&\u00c89\u009c\u0010\u00d2\u0014\u00d7\u00fb";
                            var17_10 = "\u00de\u001bY\u00e0{\u001b\u00f2\u00c6s\u00e6\nf\u00d0\u00a2!\\\u0000Z;<\u009a\u00eb\u00c1\u0010*\u00b3%$\u00b5z\u0093iG^\u0006\u00ad5\u00ea\u00da\u008f\tC kX>M\u00f2(t~\u00e04\u0095\u00b5\u00b5\u00e37\u00b3\u00cb\u00ad\u00b1\u00ca\u00c6\u0085\u00ef\u00e5\u00e6\u00ca\u0016\u00c1\u00f1\u00f2\u00cc\u00a2\u00a8\u00c2\u0099\u00c2\u00d6&\u00c89\u009c\u0010\u00d2\u0014\u00d7\u00fb".length();
                            var14_11 = 48;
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
                            var18_7[var16_8++] = NoFall.b(var19_13).intern();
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
                NoFall.d = var18_7;
                NoFall.e = new String[38];
                NoFall.r = new HashMap<K, V>(13);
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
                var6_16 = new long[18];
                var3_17 = 0;
                var4_18 = "*\u00e4\u00d6k\u00b4\u0085\u0012|\u00fe\u001a\u0097\u00bb\u008b\u00d7\u0002\u00d5\u0087\u00ed\u00c9\u00e31\u00cbn\u00f5\u00cc\u00fcu\u007f\u00c1\u00eb\u0011I\u00d6\u0017\u00d0\u00d4\u00c8\u0006\u00bf\u00fb\u00f0\b\u00f1\u0012\u0099\u00ce\u00f0\u0015d\u0087\u00c3\u00c2&W3?\u00b7\u001e\u00c0]\u00e1+\u00ad\u00e2\u00fdv\u0013df\u00a4^\u0090;'\u00f1\u0010\u00bb\u00dc\u0085\u00f7\u001b\u001c\u0012b\u00cd\u00f7nz\u0012+\u0089\u00f7\u00da]\u008a\u00d3\u001c\u000bN\u0082\u0097\t\t\u00b0\u0089\u0018\u0095H\u00fe\u00f7\u00e50+9\u00a8\u0019gI;\u0018\u00be\u0012\u001b\u00d9D\u001a\u00fc\u00b5";
                var5_19 = "*\u00e4\u00d6k\u00b4\u0085\u0012|\u00fe\u001a\u0097\u00bb\u008b\u00d7\u0002\u00d5\u0087\u00ed\u00c9\u00e31\u00cbn\u00f5\u00cc\u00fcu\u007f\u00c1\u00eb\u0011I\u00d6\u0017\u00d0\u00d4\u00c8\u0006\u00bf\u00fb\u00f0\b\u00f1\u0012\u0099\u00ce\u00f0\u0015d\u0087\u00c3\u00c2&W3?\u00b7\u001e\u00c0]\u00e1+\u00ad\u00e2\u00fdv\u0013df\u00a4^\u0090;'\u00f1\u0010\u00bb\u00dc\u0085\u00f7\u001b\u001c\u0012b\u00cd\u00f7nz\u0012+\u0089\u00f7\u00da]\u008a\u00d3\u001c\u000bN\u0082\u0097\t\t\u00b0\u0089\u0018\u0095H\u00fe\u00f7\u00e50+9\u00a8\u0019gI;\u0018\u00be\u0012\u001b\u00d9D\u001a\u00fc\u00b5".length();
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
                    var4_18 = "u>\u00c7\u0001\u00dc\u00c1V\u00b6`\u00e9Y6\u00de\u00bf\u00a9\u00bf";
                    var5_19 = "u>\u00c7\u0001\u00dc\u00c1V\u00b6`\u00e9Y6\u00de\u00bf\u00a9\u00bf".length();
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
        NoFall.m = var6_16;
        NoFall.o = new Integer[18];
        3215230877918739939L ^ var20;
        var30_24 = new KProperty[9];
        4044058750017187791L ^ var20;
        5815809809039623672L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "mode", "getMode()Lsu/catlean/EnumHolder22;", 0));
        2407373222014114585L ^ var20;
        51823312289597392L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "fallDistance", "getFallDistance()Lsu/catlean/EnumHolder68;", 0));
        3925160099633303537L ^ var20;
        1484144499767099296L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "fallDistanceValue", "getFallDistanceValue()I", 0));
        8185263496935797570L ^ var20;
        6749146527244314495L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "waterBucket", "getWaterBucket()Z", 0));
        1975355351968363074L ^ var20;
        7757827213588505482L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "retrieve", "getRetrieve()Z", 0));
        9034915488850347945L ^ var20;
        5559644646056937247L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "enderPearl", "getEnderPearl()Z", 0));
        8955660474031264485L ^ var20;
        834272866151988615L ^ var20;
        5897649401639857518L ^ var20;
        var30_24[6] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "cobweb", "getCobweb()Z", 0));
        5753378683247508859L ^ var20;
        5857410004146312032L ^ var20;
        8009222885720740020L ^ var20;
        var30_24[7] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "twistingVines", "getTwistingVines()Z", 0));
        1058146468674876870L ^ var20;
        8974568735027533550L ^ var20;
        3295631452722362352L ^ var20;
        var30_24[8] = Reflection.property1(new PropertyReference1Impl(NoFall.class, "grim", "getGrim()Z", 0));
        NoFall.f = var30_24;
        NoFall.S = new NoFall(var28_4);
        5063782482559526371L ^ var20;
        7921257299311885596L ^ var20;
        NoFall.g = SettingFactory.M((ModuleApi)NoFall.S, "mode", EnumHolder22.Rubberband, null, null, 12, null, var24_2);
        8811094081904746947L ^ var20;
        6611911787517636023L ^ var20;
        NoFall.M = SettingFactory.M((ModuleApi)NoFall.S, "fall-distance", EnumHolder68.Calc, null, null, 12, null, var24_2);
        3092282660249596048L ^ var20;
        1024663042348975669L ^ var20;
        5493959666908657099L ^ var20;
        1058146468674876870L ^ var20;
        NoFall.z = SettingFactory.o(NoFall.S, "fall-distance-val", 10, new IntRange(WatermarkWidget, 100), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Ljava/lang/Boolean;)(), 8, null);
        6801456707889036379L ^ var20;
        NoFall.X = SettingFactory.R(NoFall.S, "water-bucket", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        5472494850339362692L ^ var20;
        NoFall.x = SettingFactory.R(NoFall.S, "retrieve", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        1608103047031021024L ^ var20;
        NoFall.c = SettingFactory.R(NoFall.S, "ender-pearl", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        818385673108133180L ^ var20;
        NoFall.R = SettingFactory.R(NoFall.S, "cobweb", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        6509271239363063591L ^ var20;
        NoFall.i = SettingFactory.R(NoFall.S, "twisting-vines", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        835610520742260952L ^ var20;
        NoFall.l = SettingFactory.R(NoFall.S, "grim", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        NoFall.Q = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x30AD;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/NoFall", exception);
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
            NoFall.e[n11] = NoFall.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoFall.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoFall" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4C55;
        if (o[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])r.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoFall", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NoFall.o[n11] = n12;
        }
        return o[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = NoFall.b(n10, l10);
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
            throw new RuntimeException("su/catlean/NoFall" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoFall.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoFall.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

