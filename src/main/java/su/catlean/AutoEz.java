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

import java.io.File;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Util;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.ReflectionUtil59;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil87;
import su.catlean.AutoCrystal;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder131;
import su.catlean.LambdaFn37;
import su.catlean.LambdaFn38;
import su.catlean.LambdaFn39;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn42;

public final class AutoEz
extends ModuleBase {
    @NotNull
    public static final AutoEz C;
    static final KProperty[] y;
    @NotNull
    private static final File I;
    @NotNull
    private static final File n;
    @NotNull
    private static final LambdaFn38 R;
    @NotNull
    private static final LambdaFn39 k;
    @NotNull
    private static final LambdaFn39 e;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final LambdaFn37 J;
    @NotNull
    private static final ReflectionUtil84 q;
    private static long T;
    private static long P;
    @NotNull
    private static List g;
    @NotNull
    private static List Y;
    private static final long b;
    private static final String[] c;
    private static final String[] f;
    private static final Map i;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map o;

    private AutoEz(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x529B58E9291BL;
        long cfr_ignored_0 = 0x309839746213EF3BL ^ l10;
        super(l11, "auto-ez", CategoryRegistry.V(), null, 4, null);
    }

    private final ReflectionUtil59 f(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x612A79653B9FL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (ReflectionUtil59)R.k((short)n10, this, y[0], (short)n11, n12);
    }

    private final void Z(long l10, ReflectionUtil59 g02) {
        long l11 = (l10 = b ^ l10) ^ 0x60DA88E88FA4L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        R.P(this, n10, y[0], (short)n11, g02, (short)n12);
    }

    private final LambdaFn42 K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xB0128D4AEC1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)k.k((short)n10, this, y[1], (short)n11, n12);
    }

    private final void x(long l10, LambdaFn42 zu2) {
        long l11 = (l10 = b ^ l10) ^ 0x78300434D6F2L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        k.P(this, n10, y[1], (short)n11, zu2, (short)n12);
    }

    private final LambdaFn42 A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x32DE4EB38714L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)e.k((short)n10, this, y[WatermarkWidget], (short)n11, n12);
    }

    private final void K(LambdaFn42 zu2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x14F38CA4CF6BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e.P(this, n10, y[WatermarkWidget], (short)n11, zu2, (short)n12);
    }

    private final EnumHolder131 i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2550AC3BC4B8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder131)((Object)d.k((short)n10, this, y[3], (short)n11, n12));
    }

    private final void B(EnumHolder131 up2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6060C0BB51B9L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        d.P(this, n10, y[3], (short)n11, (Object)up2, (short)n12);
    }

    private final String J(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x32E04273ACB3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)J.k((short)n10, this, y[4], (short)n11, n12);
    }

    private final void T(String string, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3E3361A58E26L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        J.P(this, n10, y[4], (short)n11, string, (short)n12);
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x7C6FFCFD7420L;
        Y = this.W(l11, I);
        g = this.W(l11, n);
        CallSite callSite = ReflectionInterop.a("A", (long)-6736904475681974452L, (long)l10);
        try {
            if (callSite == null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-6722001632793894643L, (long)l10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Flow
    private final void a(TickEvent tickEvent) {
        String string;
        long l10;
        int n10;
        int n11;
        int n12;
        long l11;
        block43: {
            long l12;
            block45: {
                int n13;
                long l13;
                block44: {
                    block42: {
                        block40: {
                            long l14;
                            block41: {
                                block38: {
                                    block39: {
                                        long l16 = l11 = b ^ 0x3F174F852295L;
                                        l16 = l16 ^ 0x324A70A70A46L;
                                        n12 = (int)(l16 >>> 48);
                                        n11 = (int)(l16 << 16 >>> 32);
                                        n10 = (int)(l16 << 48 >>> 48);
                                        l14 = l15 ^ 0x5251A2224FF3L;
                                        long l17 = l15 ^ 0x223993E3C6D4L;
                                        l13 = l15 ^ 0x73B5DD079A43L;
                                        l10 = l15 ^ 0x663E4F163039L;
                                        string = "[I@7ab1127c";
                                        try {
                                            n13 = this.O(l17);
                                            if (string == null) break block38;
                                            if (n13 != 0) break block39;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        return;
                                    }
                                    long cfr_ignored_3 = 0x10285E6CD4CE229CL ^ l11;
                                    n13 = Mc.f((long)l14).age % 60;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (string == null) break block40;
                                                        if (n13 != 0) break block41;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    n13 = I.exists() ? 1 : 0;
                                                    if (string == null) break block40;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (n13 == 0) break block41;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            long l17 = I.lastModified() - T;
                                            n13 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
                                            if (string == null) break block40;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (n13 <= 0) break block41;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Y = this.W(l13, I);
                                    T = I.lastModified();
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            long cfr_ignored_4 = 0x294BE1145ACA9E65L ^ l11;
                            n13 = Mc.f((long)l14).age % 60;
                        }
                        try {
                            try {
                                if (string == null) break block42;
                                if (n13 != 0) break block43;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            n13 = n.exists() ? 1 : 0;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (string == null) break block44;
                                if (n13 == 0) break block43;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            l12 = n.lastModified();
                            if (string == null) break block45;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        long l18 = l12 - P;
                        n13 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (n13 <= 0) break block43;
                    g = this.W(l13, n);
                    l12 = n.lastModified();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            P = l12;
        }
        Iterator iterator2 = Mc.i((char)n12, n11, (short)n10).getPlayers().iterator();
        block36: while (true) {
            int n14 = iterator2.hasNext();
            while (n14 != 0) {
                AbstractClientPlayerEntity abstractClientPlayerEntity;
                block49: {
                    block48: {
                        block46: {
                            block47: {
                                abstractClientPlayerEntity = (AbstractClientPlayerEntity)iterator2.next();
                                try {
                                    try {
                                        try {
                                            n14 = Intrinsics.areEqual(abstractClientPlayerEntity, AutoCrystal.V.A7());
                                            if (string == null) break block46;
                                            if (n14 != 0) break block47;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        n14 = Intrinsics.areEqual(abstractClientPlayerEntity, Aura.B.hL());
                                        if (string == null) break block46;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (n14 == 0) continue block36;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            n14 = abstractClientPlayerEntity.isDead();
                        }
                        try {
                            try {
                                if (string == null) break block48;
                                if (n14 != 0) break block49;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            float f10 = abstractClientPlayerEntity.getHealth() - 0.0f;
                            n14 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (string == null) continue;
                    if (n14 > 0) continue block36;
                }
                String string2 = abstractClientPlayerEntity.getGameProfile().name();
                long cfr_ignored_5 = 0x2D66482A3897D533L ^ l11;
                Intrinsics.checkNotNullExpressionValue(string2, "name(...)");
                this.O(l10, string2, Y);
                if (string == null) break block36;
                continue block36;
            }
            break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void A(ReceivePacket var1Fixall) {
        block39: {
            block48: {
                block47: {
                    block43: {
                        block44: {
                            block41: {
                                block40: {
                                    block38: {
                                        EnumHolder135 = var2_2 = AutoEz.b ^ 73930014985757L;
                                        Proxy = EnumHolder135 ^ 86174549550798L;
                                        var4_3 = (int)(Proxy >>> 48);
                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                        var7_6 = EnumHolder135 ^ 103439726996060L;
                                        var9_7 = EnumHolder135 ^ 28673954225329L;
                                        var11_8 = "[I@7ab1127c";
                                        try {
                                            try {
                                                ShaderManager = var1Fixall.getPacket() instanceof EntityStatusS2CPacket;
                                                if (var11_8 == null) break block38;
                                                if (ShaderManager == 0) break block39;
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            ShaderManager = this.O(var7_6);
                                        }
                                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (var11_8 == null) break block40;
                                                if (ShaderManager == 0) break block39;
                                            }
                                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            EnumHolder137 = (EntityStatusS2CPacket)var1Fixall.getPacket();
                                            if (var11_8 == null) break block41;
                                        }
                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        ShaderManager = EnumHolder137.getStatus();
                                    }
                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    block42: {
                                        try {
                                            try {
                                                if (ShaderManager == 3) break block42;
                                                ItemUtil10 = ((EntityStatusS2CPacket)var1Fixall.getPacket()).getStatus();
                                                2975644869378683629L ^ var2_2;
                                                v10 = 60;
                                                if (var11_8 == null) break block43;
                                            }
                                            catch (NoWhenBranchMatchedException v11) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (ItemUtil10 != v10) break block44;
                                        }
                                        catch (NoWhenBranchMatchedException v12) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    EnumHolder137 = (EntityStatusS2CPacket)var1Fixall.getPacket();
                                }
                                catch (NoWhenBranchMatchedException v13) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            v14 = EnumHolder137.getEntity((World)Mc.i((char)var4_3, var5_4, (short)var6_5));
                            if (v14 != null) {
                                block45: {
                                    var12_9 = v14;
                                    var13_10 = false;
                                    try {
                                        block46: {
                                            try {
                                                try {
                                                    try {
                                                        v15 = Intrinsics.areEqual(var12_9, AutoCrystal.V.A7());
                                                        if (var11_8 == null) break block45;
                                                        if (v15) break block46;
                                                    }
                                                    catch (NoWhenBranchMatchedException v16) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v15 = Intrinsics.areEqual(var12_9, Aura.B.hL());
                                                    if (var11_8 == null) break block45;
                                                }
                                                catch (NoWhenBranchMatchedException v17) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (!v15) break block44;
                                            }
                                            catch (NoWhenBranchMatchedException v18) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        v15 = var12_9 instanceof PlayerEntity;
                                    }
                                    catch (NoWhenBranchMatchedException v19) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    if (!v15) ** GOTO lbl129
                                    AutoEz.C.O(var9_7, String.valueOf(((PlayerEntity)var12_9).getName().getLiteralString()), AutoEz.Y);
                                }
                                catch (NoWhenBranchMatchedException v20) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                        }
                        try {
                            v21 = (EntityStatusS2CPacket)var1Fixall.getPacket();
                            if (var11_8 == null) break block47;
                            ItemUtil10 = v21.getStatus();
                            1778446578203996497L ^ var2_2;
                            v10 = 35;
                        }
                        catch (NoWhenBranchMatchedException v22) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (ItemUtil10 != v10) break block39;
                        v21 = (EntityStatusS2CPacket)var1Fixall.getPacket();
                    }
                    catch (NoWhenBranchMatchedException v23) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v24 = v21.getEntity((World)Mc.i((char)var4_3, var5_4, (short)var6_5));
                if (v24 == null) break block39;
                var12_9 = v24;
                var13_10 = false;
                try {
                    try {
                        v25 = Intrinsics.areEqual(var12_9, AutoCrystal.V.A7());
                        if (var11_8 == null) break block48;
                        if (!v25) {
                        }
                        ** GOTO lbl178
                    }
                    catch (NoWhenBranchMatchedException v26) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v25 = Intrinsics.areEqual(var12_9, Aura.B.hL());
                }
                catch (NoWhenBranchMatchedException v27) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (!v25) ** GOTO lbl184
lbl178:
                // WatermarkWidget sources

                AutoEz.C.O(var9_7, String.valueOf(var12_9.getName().getLiteralString()), AutoEz.g);
            }
            catch (NoWhenBranchMatchedException v28) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final void O(long var1Fixall, String var3_2, List var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[TRYBLOCK]], but top level block is 12[SWITCH]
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

    private final List W(long l10, File file) {
        Object object;
        boolean bl2;
        String string;
        Object object2;
        Object t10;
        Iterator iterator2;
        Collection collection;
        CallSite callSite;
        block22: {
            Object object3;
            block23: {
                File file2;
                Object object4;
                block20: {
                    block21: {
                        File file3;
                        block18: {
                            block19: {
                                l10 = b ^ l10;
                                callSite = ReflectionInterop.a("A", (long)-5058151634008241152L, (long)l10);
                                try {
                                    try {
                                        file3 = file;
                                        if (callSite == null) break block18;
                                        if (!file3.createNewFile()) break block19;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return CollectionsKt.emptyList();
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            file3 = file;
                        }
                        object4 = file3;
                        File file4 = object4;
                        boolean bl3 = false;
                        try {
                            try {
                                file2 = file4;
                                if (callSite == null) break block20;
                                if (file2.exists()) break block21;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            file4.createNewFile();
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    file2 = object4;
                }
                object4 = FilesKt.readLines$default(file2, null, 1, null);
                boolean bl4 = false;
                object3 = object4;
                collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(object4, (int)AutoEz.c("p", (int)32533, (long)(0x630E87EF6F5A945AL ^ l10))));
                boolean bl5 = false;
                iterator2 = object3.iterator();
                block14: while (iterator2.hasNext()) {
                    t10 = iterator2.next();
                    object2 = collection;
                    string = (String)t10;
                    if (l10 < 0L) break block22;
                    Collection collectioPhaseWidget = object2;
                    bl2 = false;
                    try {
                        collectioPhaseWidget.add(((Object)StringsKt.trim((CharSequence)string)).toString());
                        while (callSite != null) {
                            if (callSite != null) continue block14;
                            if (l10 < 0L) continue;
                            break block14;
                        }
                        break block23;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                object4 = (List)collection;
                bl4 = false;
                object3 = object4;
                collection = new ArrayList();
                bl5 = false;
            }
            object2 = object3;
        }
        iterator2 = object2.iterator();
        block16: while (iterator2.hasNext()) {
            object = iterator2.next();
            do {
                block26: {
                    boolean bl6;
                    block24: {
                        block25: {
                            t10 = object;
                            string = (String)t10;
                            bl2 = false;
                            try {
                                bl6 = StringsKt.isBlank(string);
                                if (callSite == null) break block24;
                                if (bl6) break block25;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bl6 = true;
                            break block24;
                        }
                        bl6 = false;
                    }
                    try {
                        if (callSite == null) break block26;
                        if (!bl6) continue block16;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl6 = collection.add(t10);
                }
                if (callSite != null) continue block16;
                object = (List)collection;
            } while (l10 <= 0L);
        }
        return object;
    }

    private static final Unit u() {
        block4: {
            Util.OperatingSystem operatingSystem;
            File file;
            block5: {
                long l10 = b ^ 0x7E23404352B9L;
                File file2 = file = I;
                operatingSystem = Util.getOperatingSystem();
                String string = "[I@7ab1127c";
                boolean bl2 = false;
                try {
                    try {
                        if (string == null) break block4;
                        if (file2.exists()) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    file2.createNewFile();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            operatingSystem.open(file);
        }
        return Unit.INSTANCE;
    }

    private static final Unit G() {
        block4: {
            Util.OperatingSystem operatingSystem;
            File file;
            block5: {
                long l10 = b ^ 0xB7ECCA4E16DL;
                File file2 = file = n;
                operatingSystem = Util.getOperatingSystem();
                boolean bl2 = false;
                String string = "[I@7ab1127c";
                try {
                    try {
                        if (string == null) break block4;
                        if (file2.exists()) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    file2.createNewFile();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            operatingSystem.open(file);
        }
        return Unit.INSTANCE;
    }

    private static final boolean H() {
        boolean bl2;
        long l10 = b ^ 0x4FF219FDBA66L;
        long l11 = l10 ^ 0x585298F08C03L;
        try {
            bl2 = C.i(l11) == EnumHolder131.WHISPERS;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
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
                        AutoEz.b = KeyCombiner.a(6107136696232476581L, 3901828995008321721L, MethodHandles.lookup().lookupClass()).a(91964694382271L);
                        EnumHolder135 = var20 = AutoEz.b ^ 109301611192476L;
                        var22Fixall = EnumHolder135 ^ 30824300119017L;
                        var24_2 = EnumHolder135 ^ 113439537320699L;
                        var26_3 = EnumHolder135 ^ 2356124346531L;
                        var28_4 = EnumHolder135 ^ 35995502449722L;
                        var30_5 = EnumHolder135 ^ 92362696210785L;
                        Proxy = EnumHolder135 ^ 103626966228814L;
                        var32_6 = (int)(Proxy >>> 56);
                        var33_7 = (int)(Proxy << 8 >>> 32);
                        var34_8 = (int)(Proxy << 40 >>> 40);
                        AutoEz.i = new HashMap<K, V>(13);
                        var11_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_10 = 1; var12_10 < 8; ++var12_10) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_10] = (byte)(var20 << var12_10 * 8 >>> 56);
                        }
                        var11_9.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_11 = new String[24];
                        var16_12 = 0;
                        var15_13 = "\u00f9\u00e5\u000b\u00c6\u000b\u00f5N\u00f5l\b\u0096\u00ca\u00a7y\b\u00c9\nT!\u00d1\u0094\u00f0\u00e5\u00df\u008b\u00a8:\u00ce\u00a58_\u0002<\u00d6\u0014\u00e4\u00df\u00b4\u00fa\f\u009aQ#\u00d2\u00e9\u00db\u00fd\u008fp\u00f4;\u00c6yW\u00b4\u00f4\u0010\u0003\u00a7.a\u00b8\u00d1\u008b\u00f756\u0011\u0084e\u00a4\u00cb\u0005H\u008e\u00b6\u00e3.\u00cdb=\u00e9\u00af\u00c9R\u001a\u0093\u00ee^\u0011\u0094\u00c8M\u00abI!\u00edF\u00ef=\u00ee\u00e9!8\u00ae[h*W\b\u00b6\u00d2\u009a\u0011c\u00f5\u0096\u00c5\u00f0\u009f\u00f2#\u001c\u0004\u00e5S\u00c7\u00f6\u00b2\u0000f\u0098B\u0081\"\u00f9\u00dc{S\u00d0\u008c\u00ba'\u00a00k\u0010ra\u00ff\u00d9\u00e4\u00b1\u00e6\u00cf\u00a7\u00e0\u00e3\u00ce@H\u00c68 \"\bkm\u00c0X\u00a7\u0087\u00a9\u0088\u00b3-0\u009c4\u00d8!\u00a9N\u0090\u0086\u00f7\u00a0\u00ab\u007f\u0005\u00fc)Ik{4 \u00d2F\u00ba-\u00fa\u0099*\u0093\u00bd\u00bf\u00f4|\u00e6\u00d9\u0083H\u000em\u00a6\u00ee,\u00c3\u00bd\u00bc\u00a0\u008aS/\u00cf\u00f1@\u0001 f\u00b9\u00ae\u00d3]\u00a6\u0085\u00e4\u00c1\u009ePG\u0002/\u00ce\u00e5\u00a4\u000e\u00a9\u00e5\u0012\u00c9i<\u00a3\u0016\u00adb\u00e2\u00a4j\u00b4\u0010\u00df5\u0016V\u0097KCa\u00ac_\u0090\u00bfn\u00ee\u00cb\u00b8\u0010\u00a5\u00d9\u008f\u00c6\u0081\u00b6\u00ad\u00few\u00e1\u00d7\u0095\u00b6|M\u00c38M\u00f3\u00dcn\bfvM\u00b4f\u001a`\u00c2\u00b9v\u00e56z\u00f5-O\u00be\u00bfw\u0012#\u0090\u008a\u00f7\u00df K\u00aej\u009a}/\u00d4K\u00cb\u00be'f\u00c0\u00d8\u00db\u00d6\u0011e\u00ab\u00db_\u00cfy\u00ab= \u00f7\u009a\u0088{\u00ad\u00cb\u00ae\u0018b:\u00ac5\u00e8\u009c\u0017\u0001\u00ed\u008f\u009eJ\u0096\u00dd*\u00c44p\u00bcS\u0014\u00d2\u00846\u0010\u00e0\u00d8\u00c6\u00b8\u00ab\u00d7\u00d9\u00ce\u0001\u0098\u00d9:\u008b$\u00fd` \u00da\u00e0\u0011\u00cd\u0015t\u008e\u001a\u00ff$\u00ff\u000e\u0000\u00ccS\u0099\u00b5\u00f6\u009bd\u00de]\u00f2\u00cb\u00b9l\u000f\u00e0`\u00b6@\u00b9 \u000fi\u00e4\u00aaw\u0003\u0091\u00c6&@\u0087q)\u00ca\u008c\u00be\OBFSTR\u00d6\u00a9\u00e53\u00b1[\u00f3\u000b\u00e7\u00e3\u00d33i\u00e2(h\u0091\u0001\u0002:\u00cb\u009b\u00a3\u00a4W?\u0010\u0019\u0005\u0097B\u00b7\u001f\u00deQ\u00f7\u00f9\u00e4\u00b6\u0011\u00c0W\u00d5Gg\u00c4\u00aaf{W\u00ebW\u00a1c\u00e4\u0010\u00f7\u00e6\u0017u\u00f6v7\u00ec\u00b2-)>\u00a5J\u00ff\u0007 \u000fN\u009c\u000f\u009c6U\u00dftS\u0095\"\u00cbz#\u0093\u00ba\u00b6\u00f6\u00cfb\u0094\u00fd\u00c2^\u00e5M\u00ff\u00afsS\u00060\u0099Fo\u00f9\u008aE\u0018g\u009f\u00d5lm\u00d0\u00f9f\u00b9\u009d\u00ab\u00ca\u00a3h\u0085\u00d35<\u00e45\u00e0\u00a8\u00c9\u00cc+\u0087\u000f~\u00c2\u00dd\u00fem\u00fc\u00d3P\u0087S\u00dc\u00fe\u00f1\u0019 #w-\u009d\u0088\u00a6&\u00c7\u009f\u00c2\u00ab\u0081Q`1\u00cc\u00bf\u008f\u009a\u00d9\n:\u001en\f\u00a6\u0007[\u008b\u00a9_\b\u0010N16\u0083F\u00b2\u00b1p\u00e0\u00e8\u0086f\u0019\u00b7`\u00b9@a\u009aI\u00ba\u0091\u00a8\u00c2\u00b6C\u00f9\u0087-\u00c0_eY\u00eb\u00ca\u001as\u00c2V\u0001\u00df\u00f0\u00cb?{)\u0013\u00b14tr\u008b\u00fd\u0087gu#%\u0018g5\\\u00a0vs\u009f\u001b\u00f1\r\u00c9.\u000e\u0004\u00a9\u00ed\u00c7JD\u00aa2\u0010 \u00c8\u001bBR\u00df\u00f1\u00989\u00a2h\u00a8\u0093Q\u00a8b6\u0001\u008f\u00d0\u0005<\u00f6)\u00b3Y\u00ba\u000e\u0099\u00962\\\u009a";
                        var17_14 = "\u00f9\u00e5\u000b\u00c6\u000b\u00f5N\u00f5l\b\u0096\u00ca\u00a7y\b\u00c9\nT!\u00d1\u0094\u00f0\u00e5\u00df\u008b\u00a8:\u00ce\u00a58_\u0002<\u00d6\u0014\u00e4\u00df\u00b4\u00fa\f\u009aQ#\u00d2\u00e9\u00db\u00fd\u008fp\u00f4;\u00c6yW\u00b4\u00f4\u0010\u0003\u00a7.a\u00b8\u00d1\u008b\u00f756\u0011\u0084e\u00a4\u00cb\u0005H\u008e\u00b6\u00e3.\u00cdb=\u00e9\u00af\u00c9R\u001a\u0093\u00ee^\u0011\u0094\u00c8M\u00abI!\u00edF\u00ef=\u00ee\u00e9!8\u00ae[h*W\b\u00b6\u00d2\u009a\u0011c\u00f5\u0096\u00c5\u00f0\u009f\u00f2#\u001c\u0004\u00e5S\u00c7\u00f6\u00b2\u0000f\u0098B\u0081\"\u00f9\u00dc{S\u00d0\u008c\u00ba'\u00a00k\u0010ra\u00ff\u00d9\u00e4\u00b1\u00e6\u00cf\u00a7\u00e0\u00e3\u00ce@H\u00c68 \"\bkm\u00c0X\u00a7\u0087\u00a9\u0088\u00b3-0\u009c4\u00d8!\u00a9N\u0090\u0086\u00f7\u00a0\u00ab\u007f\u0005\u00fc)Ik{4 \u00d2F\u00ba-\u00fa\u0099*\u0093\u00bd\u00bf\u00f4|\u00e6\u00d9\u0083H\u000em\u00a6\u00ee,\u00c3\u00bd\u00bc\u00a0\u008aS/\u00cf\u00f1@\u0001 f\u00b9\u00ae\u00d3]\u00a6\u0085\u00e4\u00c1\u009ePG\u0002/\u00ce\u00e5\u00a4\u000e\u00a9\u00e5\u0012\u00c9i<\u00a3\u0016\u00adb\u00e2\u00a4j\u00b4\u0010\u00df5\u0016V\u0097KCa\u00ac_\u0090\u00bfn\u00ee\u00cb\u00b8\u0010\u00a5\u00d9\u008f\u00c6\u0081\u00b6\u00ad\u00few\u00e1\u00d7\u0095\u00b6|M\u00c38M\u00f3\u00dcn\bfvM\u00b4f\u001a`\u00c2\u00b9v\u00e56z\u00f5-O\u00be\u00bfw\u0012#\u0090\u008a\u00f7\u00df K\u00aej\u009a}/\u00d4K\u00cb\u00be'f\u00c0\u00d8\u00db\u00d6\u0011e\u00ab\u00db_\u00cfy\u00ab= \u00f7\u009a\u0088{\u00ad\u00cb\u00ae\u0018b:\u00ac5\u00e8\u009c\u0017\u0001\u00ed\u008f\u009eJ\u0096\u00dd*\u00c44p\u00bcS\u0014\u00d2\u00846\u0010\u00e0\u00d8\u00c6\u00b8\u00ab\u00d7\u00d9\u00ce\u0001\u0098\u00d9:\u008b$\u00fd` \u00da\u00e0\u0011\u00cd\u0015t\u008e\u001a\u00ff$\u00ff\u000e\u0000\u00ccS\u0099\u00b5\u00f6\u009bd\u00de]\u00f2\u00cb\u00b9l\u000f\u00e0`\u00b6@\u00b9 \u000fi\u00e4\u00aaw\u0003\u0091\u00c6&@\u0087q)\u00ca\u008c\u00be\OBFSTR\u00d6\u00a9\u00e53\u00b1[\u00f3\u000b\u00e7\u00e3\u00d33i\u00e2(h\u0091\u0001\u0002:\u00cb\u009b\u00a3\u00a4W?\u0010\u0019\u0005\u0097B\u00b7\u001f\u00deQ\u00f7\u00f9\u00e4\u00b6\u0011\u00c0W\u00d5Gg\u00c4\u00aaf{W\u00ebW\u00a1c\u00e4\u0010\u00f7\u00e6\u0017u\u00f6v7\u00ec\u00b2-)>\u00a5J\u00ff\u0007 \u000fN\u009c\u000f\u009c6U\u00dftS\u0095\"\u00cbz#\u0093\u00ba\u00b6\u00f6\u00cfb\u0094\u00fd\u00c2^\u00e5M\u00ff\u00afsS\u00060\u0099Fo\u00f9\u008aE\u0018g\u009f\u00d5lm\u00d0\u00f9f\u00b9\u009d\u00ab\u00ca\u00a3h\u0085\u00d35<\u00e45\u00e0\u00a8\u00c9\u00cc+\u0087\u000f~\u00c2\u00dd\u00fem\u00fc\u00d3P\u0087S\u00dc\u00fe\u00f1\u0019 #w-\u009d\u0088\u00a6&\u00c7\u009f\u00c2\u00ab\u0081Q`1\u00cc\u00bf\u008f\u009a\u00d9\n:\u001en\f\u00a6\u0007[\u008b\u00a9_\b\u0010N16\u0083F\u00b2\u00b1p\u00e0\u00e8\u0086f\u0019\u00b7`\u00b9@a\u009aI\u00ba\u0091\u00a8\u00c2\u00b6C\u00f9\u0087-\u00c0_eY\u00eb\u00ca\u001as\u00c2V\u0001\u00df\u00f0\u00cb?{)\u0013\u00b14tr\u008b\u00fd\u0087gu#%\u0018g5\\\u00a0vs\u009f\u001b\u00f1\r\u00c9.\u000e\u0004\u00a9\u00ed\u00c7JD\u00aa2\u0010 \u00c8\u001bBR\u00df\u00f1\u00989\u00a2h\u00a8\u0093Q\u00a8b6\u0001\u008f\u00d0\u0005<\u00f6)\u00b3Y\u00ba\u000e\u0099\u00962\\\u009a".length();
                        var14_15 = 56;
                        var13_16 = -1;
lbl31:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_16;
                            EnumHolder137 = var15_13.substring(EnumHolder136, EnumHolder136 + var14_15);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl36:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = AutoEz.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            var15_13 = "Y\u00aeh\u0018\u00e8\u00b2\u00d5\u009dW\u0090\u00b1\u00d5'\f\u00af8\u00e850\u0005\u007f\u00b2\u00d7\u00b1\u00f2\u0006Qe\u00fbM\u00e4\u00bd\u00e5\\@?B\u00c0\u00f6\u008ep~\u00ee\u008e\u000bl5\u00c5?\u001a%\u00f1j\u0005\u00ad\u0018\u00d7\u00f3\b>\u00b2\u0095f\u0090J,\u00c7\u0013\u00ee\u00a4Y\u001b\u0005\u009f\u00f0\u00bb#Y\u001b\u00f5\u0010\u0088\u00d7u{B\u00e4\u00c8\u00db\u009a'\u00e8\u00a3\u00d8)\u00c0\u00bc";
                            var17_14 = "Y\u00aeh\u0018\u00e8\u00b2\u00d5\u009dW\u0090\u00b1\u00d5'\f\u00af8\u00e850\u0005\u007f\u00b2\u00d7\u00b1\u00f2\u0006Qe\u00fbM\u00e4\u00bd\u00e5\\@?B\u00c0\u00f6\u008ep~\u00ee\u008e\u000bl5\u00c5?\u001a%\u00f1j\u0005\u00ad\u0018\u00d7\u00f3\b>\u00b2\u0095f\u0090J,\u00c7\u0013\u00ee\u00a4Y\u001b\u0005\u009f\u00f0\u00bb#Y\u001b\u00f5\u0010\u0088\u00d7u{B\u00e4\u00c8\u00db\u009a'\u00e8\u00a3\u00d8)\u00c0\u00bc".length();
                            var14_15 = 80;
                            var13_16 = -1;
lbl45:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_16;
                                EnumHolder137 = var15_13.substring(RenderUtil08, RenderUtil08 + var14_15);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl50:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = AutoEz.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_17 = var11_9.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl62:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoEz.c = var18_11;
                AutoEz.f = new String[24];
                AutoEz.o = new HashMap<K, V>(13);
                var0_18 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_19 = 1; var1_19 < 8; ++var1_19) {
                    v11 = v11;
                    v11[var1_19] = (byte)(var20 << var1_19 * 8 >>> 56);
                }
                var0_18.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_20 = new long[7];
                var3_21 = 0;
                var4_22 = "%1H\u00e1\"5\u000fbJ5\u00a6\u00bb2}\u0000\u0084k\u0002\u00e7\u0081\u009b\u00c5\u0087Tqu\u0083\u0092\u0084+\u0011I%d7I8\\\u00f1\u00dd";
                var5_23 = "%1H\u00e1\"5\u000fbJ5\u00a6\u00bb2}\u0000\u0084k\u0002\u00e7\u0081\u009b\u00c5\u0087Tqu\u0083\u0092\u0084+\u0011I%d7I8\\\u00f1\u00dd".length();
                var2_24 = 0;
                while (true) {
                    var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                    v12 = var6_20;
                    v13 = var3_21++;
                    v14 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl89:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_24 < var5_23) ** continue;
                    var4_22 = "\u00fa\u00c3\u00ae|\u0017\u00a8\u00b8\u00d07\u0002\u008b\u00daW\u00ad=9";
                    var5_23 = "\u00fa\u00c3\u00ae|\u0017\u00a8\u00b8\u00d07\u0002\u008b\u00daW\u00ad=9".length();
                    var2_24 = 0;
                    while (true) {
                        var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                        v12 = var6_20;
                        v13 = var3_21++;
                        v14 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl102:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_24 < var5_23) ** continue;
                    break block21;
                    break;
                }
            }
            var8_26 = v14;
            var10_27 = var0_18.doFinal(new byte[]{(byte)(var8_26 >>> 56), (byte)(var8_26 >>> 48), (byte)(var8_26 >>> 40), (byte)(var8_26 >>> 32), (byte)(var8_26 >>> 24), (byte)(var8_26 >>> 16), (byte)(var8_26 >>> 8), (byte)var8_26});
            v16 = ((long)var10_27[0] & 255L) << 56 | ((long)var10_27[1] & 255L) << 48 | ((long)var10_27[WatermarkWidget] & 255L) << 40 | ((long)var10_27[3] & 255L) << 32 | ((long)var10_27[4] & 255L) << 24 | ((long)var10_27[5] & 255L) << 16 | ((long)var10_27[6] & 255L) << 8 | (long)var10_27[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl115:
                // 1 sources

                ** continue;
            }
        }
        AutoEz.l = var6_20;
        AutoEz.m = new Integer[7];
        var40_28 = new KProperty[5];
        2755884846099278768L ^ var20;
        7523462975193373628L ^ var20;
        var40_28[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoEz.class, "notation", "getNotation()Lsu/catlean/ReflectionUtil59;", 0));
        3547873106858594169L ^ var20;
        8494361506739822444L ^ var20;
        var40_28[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoEz.class, "openFile", "getOpenFile()Lsu/catlean/LambdaFn42;", 0));
        2194488407029333221L ^ var20;
        7113264370967437876L ^ var20;
        var40_28[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoEz.class, "openFileTotem", "getOpenFileTotem()Lsu/catlean/LambdaFn42;", 0));
        3786898849510793464L ^ var20;
        7427664119889619192L ^ var20;
        var40_28[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoEz.class, "mode", "getMode()Lsu/catlean/EnumHolder131;", 0));
        6569690710014733905L ^ var20;
        1198680944978461881L ^ var20;
        var40_28[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoEz.class, "whisperPrefix", "getWhisperPrefix()Ljava/lang/String;", 0));
        AutoEz.y = var40_28;
        AutoEz.C = new AutoEz(var24_2);
        944985105640776990L ^ var20;
        AutoEz.I = new File(ReflectionUtil87.e(), "autoez.txt");
        7368728707433971909L ^ var20;
        AutoEz.n = new File(ReflectionUtil87.e(), "autoez_totem.txt");
        5764868533495089469L ^ var20;
        504359495455997916L ^ var20;
        7401643966153587940L ^ var20;
        var35_29 = null;
        var36_30 = 12;
        var37_31 = null;
        var38_32 = null;
        var39_33 = new ReflectionUtil59(var22Fixall, "%name% will be replaced with player name");
        AutoEz.R = SettingFactory.v(AutoEz.C, "notation", var30_5, var39_33, var38_32, var37_31, var36_30, var35_29);
        2224126046391731665L ^ var20;
        6763287683587953270L ^ var20;
        AutoEz.k = SettingFactory.w(AutoEz.C, "open-death", (byte)var32_6, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Lkotlin/Unit;)(), null, var33_7, null, 12, var34_8, null);
        5139314462463435337L ^ var20;
        6763287683587953270L ^ var20;
        AutoEz.e = SettingFactory.w(AutoEz.C, "open-totem-pop", (byte)var32_6, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Lkotlin/Unit;)(), null, var33_7, null, 12, var34_8, null);
        7892018223130485487L ^ var20;
        6763287683587953270L ^ var20;
        AutoEz.d = SettingFactory.M((ModuleApi)AutoEz.C, "mode", EnumHolder131.GLOBAL, null, null, 12, null, var26_3);
        6802069480508774521L ^ var20;
        2434413886380434669L ^ var20;
        AutoEz.J = SettingFactory.P(AutoEz.C, "prefix", var28_4, "msg", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 4, null);
        AutoEz.q = new ReflectionUtil84();
        AutoEz.g = CollectionsKt.emptyList();
        AutoEz.Y = CollectionsKt.emptyList();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xA3D;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoEz", exception);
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
            AutoEz.f[n11] = AutoEz.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoEz.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoEz" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x539F;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoEz", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoEz.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoEz.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoEz" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoEz.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoEz.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

