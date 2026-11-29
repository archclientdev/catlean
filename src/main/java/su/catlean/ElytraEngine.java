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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.EntityUtil03;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.VN0csc;
import su.catlean.Internal14;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil99;
import su.catlean.FlightEngine;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder112;
import su.catlean.Mc;

public final class ElytraEngine
implements Internal14 {
    @NotNull
    public static final ElytraEngine A;
    private static boolean g;
    private static boolean C;
    private static float a;
    @Nullable
    private static ItemStack E;
    @Nullable
    private static ItemStack K;
    @NotNull
    private static Item Z;
    @NotNull
    private static Item s;
    private static int W;
    private static int k;
    private static long n;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;

    private ElytraEngine() {
    }

    public final boolean T() {
        return g;
    }

    public final void g(boolean bl2) {
        g = bl2;
    }

    public final boolean G() {
        return C;
    }

    public final void T(boolean bl2) {
        C = bl2;
    }

    public final float B() {
        return a;
    }

    public final void m(float f10) {
        a = f10;
    }

    @Nullable
    public final ItemStack n() {
        return E;
    }

    public final void A(@Nullable ItemStack itemStack) {
        E = itemStack;
    }

    @Nullable
    public final ItemStack x() {
        return K;
    }

    public final void h(@Nullable ItemStack itemStack) {
        K = itemStack;
    }

    @NotNull
    public final Item A() {
        return Z;
    }

    public final void d(@NotNull Item item, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)ElytraEngine.a("b", (int)20738, (long)(0x230CAB16F8177663L ^ a10))));
        Z = item;
    }

    @NotNull
    public final Item f() {
        return s;
    }

    public final void H(long a10, @NotNull Item item) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(item, (String)((Object)ElytraEngine.a("b", (int)23144, (long)(0x2E28018967E44B73L ^ a10))));
        s = item;
    }

    public final int w() {
        return W;
    }

    public final void E(int n10) {
        W = n10;
    }

    public final int t() {
        return k;
    }

    public final void a(int n10) {
        k = n10;
    }

    public final long V() {
        return n;
    }

    public final void w(long l10) {
        n = l10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void m(char a, @NotNull PreSyncEvent e, long a) {
        block64: {
            block65: {
                block63: {
                    block61: {
                        block62: {
                            block53: {
                                block54: {
                                    block60: {
                                        block59: {
                                            block58: {
                                                block55: {
                                                    block56: {
                                                        block57: {
                                                            EnumHolder135 = var5_4 = (long)a << 48 | a << 16 >>> 16;
                                                            var7_5 = EnumHolder135 ^ 33924611847019L;
                                                            Proxy = EnumHolder135 ^ 66280917648312L;
                                                            var9_6 = (int)(Proxy >>> 48);
                                                            var10_7 = (int)(Proxy << 16 >>> 48);
                                                            var11_8 = (int)(Proxy << 32 >>> 32);
                                                            ShaderManager = EnumHolder135 ^ 118336164714806L;
                                                            var12_9 = (int)(ShaderManager >>> 48);
                                                            var13_10 = (int)(ShaderManager << 16 >>> 32);
                                                            var14_11 = (int)(ShaderManager << 48 >>> 48);
                                                            Internal36 = EnumHolder135 ^ 136346935755361L;
                                                            var15_12 = (int)(Internal36 >>> 32);
                                                            var16_13 = (int)(Internal36 << 32 >>> 48);
                                                            var17_14 = (int)(Internal36 << 48 >>> 48);
                                                            var18_15 = EnumHolder135 ^ 66413016616126L;
                                                            ReflectionUtil156 = ReflectionInterop.a("A", (long)3474368429188696727L, (long)var5_4);
                                                            Intrinsics.checkNotNullParameter(e, "e");
                                                            var20_16 = ReflectionUtil156;
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            EnumHolder136 = FlightEngine.k.Nx(var18_15);
                                                                                            if (var20_16 == null) break block53;
                                                                                            if (EnumHolder136 == 0) break block54;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)3474204885809978977L, (long)var5_4);
                                                                                        }
                                                                                        ReflectionUtil157 = Mc.H((short)((short)var9_6), (short)((short)var10_7), (int)var11_8).options.jumpKey.isPressed();
                                                                                        if (var20_16 == null) break block55;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)3474204885809978977L, (long)var5_4);
                                                                                    }
                                                                                    if (a < '\u0000') break block56;
                                                                                    if (!ReflectionUtil157) break block57;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)3474204885809978977L, (long)var5_4);
                                                                                }
                                                                                ReflectionUtil157 = Mc.f(var7_5).isGliding();
                                                                                if (var20_16 == null) break block55;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v10) {
                                                                                throw ReflectionInterop.a("A", (Object)v10, (long)3474204885809978977L, (long)var5_4);
                                                                            }
                                                                            if (a <= 0L) break block56;
                                                                            if (!ReflectionUtil157) break block57;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v11) {
                                                                            throw ReflectionInterop.a("A", (Object)v11, (long)3474204885809978977L, (long)var5_4);
                                                                        }
                                                                        ReflectionUtil157 = ElytraEngine.g;
                                                                        v12 = var20_16;
                                                                        if (a >= '\u0000') {
                                                                            if (v12 == null) break block55;
                                                                        }
                                                                        ** GOTO lbl84
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v13) {
                                                                        throw ReflectionInterop.a("A", (Object)v13, (long)3474204885809978977L, (long)var5_4);
                                                                    }
                                                                    if (a < '\u0000') break block56;
                                                                    if (!ReflectionUtil157) break block57;
                                                                }
                                                                catch (NoWhenBranchMatchedException v14) {
                                                                    throw ReflectionInterop.a("A", (Object)v14, (long)3474204885809978977L, (long)var5_4);
                                                                }
                                                                Mc.f(var7_5).setPitch(-45.0f);
                                                            }
                                                            catch (NoWhenBranchMatchedException v15) {
                                                                throw ReflectionInterop.a("A", (Object)v15, (long)3474204885809978977L, (long)var5_4);
                                                            }
                                                        }
                                                        v16 = (short)var9_6;
                                                    }
                                                    ReflectionUtil157 = Mc.H((short)v16, (short)((short)var10_7), (int)var11_8).options.sneakKey.isPressed();
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            if (a <= 0L) break block58;
                                                            v12 = var20_16;
lbl84:
                                                            // WatermarkWidget sources

                                                            if (v12 == null) break block58;
                                                            if (!ReflectionUtil157) break block59;
                                                        }
                                                        catch (NoWhenBranchMatchedException v17) {
                                                            throw ReflectionInterop.a("A", (Object)v17, (long)3474204885809978977L, (long)var5_4);
                                                        }
                                                        v18 = Mc.f(var7_5);
                                                        if (var20_16 == null) break block60;
                                                    }
                                                    catch (NoWhenBranchMatchedException v19) {
                                                        throw ReflectionInterop.a("A", (Object)v19, (long)3474204885809978977L, (long)var5_4);
                                                    }
                                                    ReflectionUtil157 = v18.isGliding();
                                                }
                                                catch (NoWhenBranchMatchedException v20) {
                                                    throw ReflectionInterop.a("A", (Object)v20, (long)3474204885809978977L, (long)var5_4);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (a >= '\u0000') {
                                                        if (!ReflectionUtil157) break block59;
                                                        ReflectionUtil157 = ElytraEngine.g;
                                                    }
                                                    if (!ReflectionUtil157) break block59;
                                                }
                                                catch (NoWhenBranchMatchedException v21) {
                                                    throw ReflectionInterop.a("A", (Object)v21, (long)3474204885809978977L, (long)var5_4);
                                                }
                                                Mc.f(var7_5).setPitch(45.0f);
                                            }
                                            catch (NoWhenBranchMatchedException v22) {
                                                throw ReflectionInterop.a("A", (Object)v22, (long)3474204885809978977L, (long)var5_4);
                                            }
                                        }
                                        v18 = Mc.f(var7_5);
                                    }
                                    v18.setYaw(MovementEngine.ReflectionUtil155.W((char)var12_9, var13_10, var14_11));
                                }
                                EnumHolder136 = MovementEngine.v.Y(var15_12, (short)var16_13, (short)var17_14);
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var20_16 == null) break block61;
                                                            if (EnumHolder136 != 0) break block62;
                                                        }
                                                        catch (NoWhenBranchMatchedException v23) {
                                                            throw ReflectionInterop.a("A", (Object)v23, (long)3474204885809978977L, (long)var5_4);
                                                        }
                                                        EnumHolder136 = (int)Mc.H((short)((short)var9_6), (short)((short)var10_7), (int)var11_8).options.jumpKey.isPressed();
                                                        if (var20_16 == null) break block61;
                                                    }
                                                    catch (NoWhenBranchMatchedException v24) {
                                                        throw ReflectionInterop.a("A", (Object)v24, (long)3474204885809978977L, (long)var5_4);
                                                    }
                                                    if (EnumHolder136 == 0) break block62;
                                                }
                                                catch (NoWhenBranchMatchedException v25) {
                                                    throw ReflectionInterop.a("A", (Object)v25, (long)3474204885809978977L, (long)var5_4);
                                                }
                                                EnumHolder136 = (int)Mc.f(var7_5).isGliding();
                                                if (var20_16 == null) break block61;
                                            }
                                            catch (NoWhenBranchMatchedException v26) {
                                                throw ReflectionInterop.a("A", (Object)v26, (long)3474204885809978977L, (long)var5_4);
                                            }
                                            if (EnumHolder136 == 0) break block62;
                                        }
                                        catch (NoWhenBranchMatchedException v27) {
                                            throw ReflectionInterop.a("A", (Object)v27, (long)3474204885809978977L, (long)var5_4);
                                        }
                                        EnumHolder136 = (int)ElytraEngine.g;
                                        v28 = var20_16;
                                        if (a >= 0L) {
                                            if (v28 == null) break block61;
                                        }
                                        ** GOTO lbl174
                                    }
                                    catch (NoWhenBranchMatchedException v29) {
                                        throw ReflectionInterop.a("A", (Object)v29, (long)3474204885809978977L, (long)var5_4);
                                    }
                                    if (EnumHolder136 == 0) break block62;
                                }
                                catch (NoWhenBranchMatchedException v30) {
                                    throw ReflectionInterop.a("A", (Object)v30, (long)3474204885809978977L, (long)var5_4);
                                }
                                Mc.f(var7_5).setPitch(-90.0f);
                            }
                            catch (NoWhenBranchMatchedException v31) {
                                throw ReflectionInterop.a("A", (Object)v31, (long)3474204885809978977L, (long)var5_4);
                            }
                        }
                        EnumHolder136 = MovementEngine.v.e();
                    }
                    try {
                        try {
                            try {
                                if (a < 0L) break block63;
                                v28 = var20_16;
lbl174:
                                // WatermarkWidget sources

                                if (v28 == null) break block63;
                                if (EnumHolder136 >= 5) break block64;
                            }
                            catch (NoWhenBranchMatchedException v32) {
                                throw ReflectionInterop.a("A", (Object)v32, (long)3474204885809978977L, (long)var5_4);
                            }
                            v33 = Mc.f(var7_5);
                            if (var20_16 == null) break block65;
                        }
                        catch (NoWhenBranchMatchedException v34) {
                            throw ReflectionInterop.a("A", (Object)v34, (long)3474204885809978977L, (long)var5_4);
                        }
                        EnumHolder136 = (int)v33.isOnGround();
                    }
                    catch (NoWhenBranchMatchedException v35) {
                        throw ReflectionInterop.a("A", (Object)v35, (long)3474204885809978977L, (long)var5_4);
                    }
                }
                try {
                    if (EnumHolder136 != 0) break block64;
                    v33 = Mc.f(var7_5);
                }
                catch (NoWhenBranchMatchedException v36) {
                    throw ReflectionInterop.a("A", (Object)v36, (long)3474204885809978977L, (long)var5_4);
                }
            }
            v33.setPitch(-45.0f);
        }
    }

    @Override
    public void i(long a10, @NotNull PreElytraEvent e10) {
        block5: {
            long l10;
            block4: {
                l10 = a10 ^ 0x474E4AE917F7L;
                CallSite callSite = ReflectionInterop.a("A", (long)1489343721593302539L, (long)a10);
                Intrinsics.checkNotNullParameter(e10, "e");
                CallSite callSite2 = callSite;
                try {
                    try {
                        if (callSite2 == null) break block4;
                        if (MovementEngine.v.e() >= 4) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1489147192264915709L, (long)a10);
                    }
                    FlightEngine.k.A(Mc.f(l10).getPitch());
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1489147192264915709L, (long)a10);
                }
            }
            Mc.f(l10).setPitch(-45.0f);
        }
    }

    @Override
    public void p(@NotNull AfterElytraEvent e10, long a10) {
        long l10 = a10 ^ 0x6156F66202A8L;
        try {
            Intrinsics.checkNotNullParameter(e10, "e");
            if (MovementEngine.v.e() < 4) {
                Mc.f(l10).setPitch(FlightEngine.k.Na());
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)141200812141670306L, (long)a10);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void T(@NotNull MoveEvent e, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [14[TRYBLOCK]], but top level block is 30[SWITCH]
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
    public void y(long a10, @NotNull AfterSendPacket event) {
        block6: {
            long l10 = a10;
            long l11 = l10 ^ 0x556265286CC4L;
            long l12 = l10 ^ 0x6211F1357ED3L;
            try {
                try {
                    try {
                        Intrinsics.checkNotNullParameter(event, (String)((Object)ElytraEngine.a("b", (int)28539, (long)(0x46FD83309BD5EA6AL ^ a10))));
                        if (!(event.getPacket() instanceof ClientCommandC2SPacket) || FlightEngine.k.jJ(l11) != EnumHolder112.FIRE_WORK) break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8255871606611516613L, (long)a10);
                    }
                    if (((ClientCommandC2SPacket)event.getPacket()).getMode() != ClientCommandC2SPacket.Mode.START_FALL_FLYING) break block6;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8255871606611516613L, (long)a10);
                }
                this.a(false, l12);
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8255871606611516613L, (long)a10);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void a(boolean var1Fixall, long var2_2) {
        block56: {
            block54: {
                block55: {
                    block52: {
                        block53: {
                            block50: {
                                block51: {
                                    block48: {
                                        block49: {
                                            block46: {
                                                block47: {
                                                    block44: {
                                                        block45: {
                                                            EnumHolder135 = var2_2 = ElytraEngine.b ^ var2_2;
                                                            var4_3 = EnumHolder135 ^ 122342556435406L;
                                                            Proxy = EnumHolder135 ^ 78153781101104L;
                                                            var6_4 = (int)(Proxy >>> 48);
                                                            var7_5 = (int)(Proxy << 16 >>> 48);
                                                            var8_6 = (int)(Proxy << 32 >>> 32);
                                                            var9_7 = EnumHolder135 ^ 102659323116829L;
                                                            ShaderManager = EnumHolder135 ^ 59087222441320L;
                                                            var11_8 = (int)(ShaderManager >>> 56);
                                                            var12_9 = (int)(ShaderManager << 8 >>> 32);
                                                            var13_10 = (int)(ShaderManager << 40 >>> 40);
                                                            Internal36 = EnumHolder135 ^ 26536685821792L;
                                                            var14_11 = (int)(Internal36 >>> 48);
                                                            var15_12 = Internal36 << 16 >>> 16;
                                                            var17_13 = ReflectionInterop.a("A", (long)41128546704423474L, (long)var2_2);
                                                            try {
                                                                try {
                                                                    try {
                                                                        ReflectionUtil156 = var1Fixall;
                                                                        if (var17_13 == null) break block44;
                                                                        if (ReflectionUtil156 == 0) break block45;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)41565319492234948L, (long)var2_2);
                                                                    }
                                                                    cfr_temp_0 = (float)(System.currentTimeMillis() - ElytraEngine.n) - FlightEngine.k.m((char)var6_4, (short)var7_5, var8_6) * 1000.0f;
                                                                    ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                    EnumHolder137 = var17_13;
                                                                    if (var2_2 >= 0L) {
                                                                        if (EnumHolder137 == null) break block44;
                                                                    }
                                                                    ** GOTO lbl50
                                                                }
                                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)41565319492234948L, (long)var2_2);
                                                                }
                                                                if (ReflectionUtil156 >= 0) break block45;
                                                            }
                                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)41565319492234948L, (long)var2_2);
                                                            }
                                                            return;
                                                        }
                                                        ReflectionUtil156 = var1Fixall;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                EnumHolder137 = var17_13;
lbl50:
                                                                // WatermarkWidget sources

                                                                if (EnumHolder137 == null) break block46;
                                                                if (ReflectionUtil156 == 0) break block47;
                                                            }
                                                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)41565319492234948L, (long)var2_2);
                                                            }
                                                            ReflectionUtil156 = Mc.f(var4_3).isGliding();
                                                            v10 = var17_13;
                                                            if (var2_2 > 0L) {
                                                                if (v10 == null) break block46;
                                                            }
                                                            ** GOTO lbl76
                                                        }
                                                        catch (NoWhenBranchMatchedException v11) {
                                                            throw ReflectionInterop.a("A", (Object)v11, (long)41565319492234948L, (long)var2_2);
                                                        }
                                                        if (ReflectionUtil156 != 0) break block47;
                                                    }
                                                    catch (NoWhenBranchMatchedException v12) {
                                                        throw ReflectionInterop.a("A", (Object)v12, (long)41565319492234948L, (long)var2_2);
                                                    }
                                                    return;
                                                }
                                                ReflectionUtil156 = var1Fixall;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v10 = var17_13;
lbl76:
                                                            // WatermarkWidget sources

                                                            if (v10 == null) break block48;
                                                            if (ReflectionUtil156 != 0) break block49;
                                                        }
                                                        catch (NoWhenBranchMatchedException v13) {
                                                            throw ReflectionInterop.a("A", (Object)v13, (long)41565319492234948L, (long)var2_2);
                                                        }
                                                        ReflectionUtil156 = MovementEngine.v.e();
                                                        if (var17_13 == null) break block48;
                                                    }
                                                    catch (NoWhenBranchMatchedException v14) {
                                                        throw ReflectionInterop.a("A", (Object)v14, (long)41565319492234948L, (long)var2_2);
                                                    }
                                                    if (ReflectionUtil156 <= 1) break block49;
                                                }
                                                catch (NoWhenBranchMatchedException v15) {
                                                    throw ReflectionInterop.a("A", (Object)v15, (long)41565319492234948L, (long)var2_2);
                                                }
                                                return;
                                            }
                                            catch (NoWhenBranchMatchedException v16) {
                                                throw ReflectionInterop.a("A", (Object)v16, (long)41565319492234948L, (long)var2_2);
                                            }
                                        }
                                        ReflectionUtil156 = this.L(var9_7);
                                    }
                                    var18_14 = ReflectionUtil156;
                                    try {
                                        try {
                                            v17 = var18_14;
                                            if (var17_13 == null) break block50;
                                            if (v17 != -1) break block51;
                                        }
                                        catch (NoWhenBranchMatchedException v18) {
                                            throw ReflectionInterop.a("A", (Object)v18, (long)41565319492234948L, (long)var2_2);
                                        }
                                        ElytraEngine.k = -1;
                                        return;
                                    }
                                    catch (NoWhenBranchMatchedException v19) {
                                        throw ReflectionInterop.a("A", (Object)v19, (long)41565319492234948L, (long)var2_2);
                                    }
                                }
                                ElytraEngine.k = var18_14;
                                v17 = (int)Intrinsics.areEqual(Mc.f(var4_3).getOffHandStack().getItem(), Items.FIREWORK_ROCKET);
                            }
                            var19_15 = v17;
                            var20_16 = Mc.f(var4_3).getInventory().getSelectedSlot();
                            try {
                                try {
                                    try {
                                        try {
                                            v20 = var19_15;
                                            if (var17_13 == null) break block52;
                                            if (v20 != 0) break block53;
                                        }
                                        catch (NoWhenBranchMatchedException v21) {
                                            throw ReflectionInterop.a("A", (Object)v21, (long)41565319492234948L, (long)var2_2);
                                        }
                                        v20 = var20_16;
                                        if (var2_2 <= 0L || var17_13 == null) break block52;
                                    }
                                    catch (NoWhenBranchMatchedException v22) {
                                        throw ReflectionInterop.a("A", (Object)v22, (long)41565319492234948L, (long)var2_2);
                                    }
                                    if (v20 == var18_14) break block53;
                                }
                                catch (NoWhenBranchMatchedException v23) {
                                    throw ReflectionInterop.a("A", (Object)v23, (long)41565319492234948L, (long)var2_2);
                                }
                                ItemUtil.I.W((byte)var11_8, var18_14, var12_9, var13_10);
                            }
                            catch (NoWhenBranchMatchedException v24) {
                                throw ReflectionInterop.a("A", (Object)v24, (long)41565319492234948L, (long)var2_2);
                            }
                        }
                        v20 = var19_15;
                    }
                    try {
                        v25 = v20 != 0 ? Hand.OFF_HAND : Hand.MAIN_HAND;
                    }
                    catch (NoWhenBranchMatchedException v26) {
                        throw ReflectionInterop.a("A", (Object)v26, (long)41565319492234948L, (long)var2_2);
                    }
                    try {
                        try {
                            try {
                                try {
                                    EntityUtil17.f(v25, 0.0f, 0.0f, (char)var14_11, (int)ElytraEngine.b("u", (int)13633, (long)(4666548609665082943L ^ var2_2)), var15_12, null);
                                    v27 = var19_15;
                                    if (var17_13 == null) break block54;
                                    if (v27 != 0) break block55;
                                }
                                catch (NoWhenBranchMatchedException v28) {
                                    throw ReflectionInterop.a("A", (Object)v28, (long)41565319492234948L, (long)var2_2);
                                }
                                if (var2_2 < 0L) break block56;
                                v27 = var20_16;
                                if (var17_13 == null) break block54;
                            }
                            catch (NoWhenBranchMatchedException v29) {
                                throw ReflectionInterop.a("A", (Object)v29, (long)41565319492234948L, (long)var2_2);
                            }
                            if (v27 == var18_14) break block55;
                        }
                        catch (NoWhenBranchMatchedException v30) {
                            throw ReflectionInterop.a("A", (Object)v30, (long)41565319492234948L, (long)var2_2);
                        }
                        ItemUtil.I.W((byte)var11_8, var20_16, var12_9, var13_10);
                    }
                    catch (NoWhenBranchMatchedException v31) {
                        throw ReflectionInterop.a("A", (Object)v31, (long)41565319492234948L, (long)var2_2);
                    }
                }
                v27 = 1;
            }
            ElytraEngine.g = v27;
            ElytraEngine.n = System.currentTimeMillis();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(long a, @NotNull ReceivePacket e) {
        block15: {
            block16: {
                block14: {
                    EnumHolder135 = a;
                    Proxy = EnumHolder135 ^ 62259879576843L;
                    var4_3 = (int)(Proxy >>> 48);
                    var5_4 = (int)(Proxy << 16 >>> 32);
                    var6_5 = (int)(Proxy << 48 >>> 48);
                    var7_6 = EnumHolder135 ^ 7625466847288L;
                    var9_7 = EnumHolder135 ^ 70305248323070L;
                    var11_8 = EnumHolder135 ^ 129590971914030L;
                    ShaderManager = ReflectionInterop.a("A", (long)4299073616825073929L, (long)a);
                    Intrinsics.checkNotNullParameter(e, "e");
                    var13_9 = ShaderManager;
                    try {
                        try {
                            try {
                                Internal36 = e.getPacket() instanceof PlayerPositionLookS2CPacket;
                                if (var13_9 == null) break block14;
                                if (!Internal36) break block15;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)4298921067958916607L, (long)a);
                            }
                            FlightEngine.k.Y(0.0f);
                            ElytraEngine.a = 0.0f;
                            EnumHolder136 = FlightEngine.k;
                            EnumHolder137 = var13_9;
                            if (a > 0L) {
                                if (EnumHolder137 == null) break block16;
                            }
                            ** GOTO lbl44
                        }
                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)4298921067958916607L, (long)a);
                        }
                        Internal36 = EnumHolder136.NT(var7_6);
                    }
                    catch (NoWhenBranchMatchedException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)4298921067958916607L, (long)a);
                    }
                }
                if (!Internal36) break block15;
                EnumHolder136 = FlightEngine.k;
            }
            try {
                try {
                    EnumHolder137 = var13_9;
lbl44:
                    // WatermarkWidget sources

                    if (EnumHolder137 == null) ** GOTO lbl53
                    if (EnumHolder136.jJ(var9_7) != EnumHolder112.FIRE_WORK) break block15;
                }
                catch (NoWhenBranchMatchedException ItemUtil10) {
                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)4298921067958916607L, (long)a);
                }
                EnumHolder136 = FlightEngine.k;
            }
            catch (NoWhenBranchMatchedException v10) {
                throw ReflectionInterop.a("A", (Object)v10, (long)4298921067958916607L, (long)a);
            }
lbl53:
            // WatermarkWidget sources

            EnumHolder136.G((char)var4_3, var5_4, ReflectionUtil99.s.G((String)ElytraEngine.a("b", (int)18248, (long)(6482010409329658721L ^ a)), var11_8, new Object[0]), (char)var6_5);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void n(int a, @NotNull PlayerUpdateEvent e, char a, int a) {
        block69: {
            block67: {
                block68: {
                    block65: {
                        block66: {
                            block63: {
                                block64: {
                                    block62: {
                                        block61: {
                                            block59: {
                                                block57: {
                                                    block58: {
                                                        block56: {
                                                            block54: {
                                                                block55: {
                                                                    block53: {
                                                                        EnumHolder135 = var5_5 = (long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48;
                                                                        Proxy = EnumHolder135 ^ 72334510818128L;
                                                                        var7_6 = (int)(Proxy >>> 48);
                                                                        var8_7 = (int)(Proxy << 16 >>> 32);
                                                                        var9_8 = (int)(Proxy << 48 >>> 48);
                                                                        var10_9 = EnumHolder135 ^ 74641743890301L;
                                                                        var12_10 = EnumHolder135 ^ 62167703603705L;
                                                                        var14_11 = EnumHolder135 ^ 37187476768485L;
                                                                        var16_12 = EnumHolder135 ^ 127504883731038L;
                                                                        ShaderManager = EnumHolder135 ^ 3577316292150L;
                                                                        var18_13 = (int)(ShaderManager >>> 48);
                                                                        var19_14 = (int)(ShaderManager << 16 >>> 48);
                                                                        var20_15 = (int)(ShaderManager << 32 >>> 32);
                                                                        var21_16 = EnumHolder135 ^ 45184560588667L;
                                                                        Internal36 = EnumHolder135 ^ 73707754878959L;
                                                                        var23_17 = (int)(Internal36 >>> 32);
                                                                        var24_18 = (int)(Internal36 << 32 >>> 48);
                                                                        var25_19 = (int)(Internal36 << 48 >>> 48);
                                                                        var26_20 = EnumHolder135 ^ 81886868188834L;
                                                                        ReflectionUtil156 = EnumHolder135 ^ 7799274999130L;
                                                                        var28_21 = (int)(ReflectionUtil156 >>> 32);
                                                                        var29_22 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                        var30_23 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                        Intrinsics.checkNotNullParameter(e, "e");
                                                                        var32_24 = Mc.i((char)var7_6, var8_7, (short)var9_8).isAir(BlockPos.ofFloored((Position)((Position)EntityUtil03.R(var26_20, (Entity)Mc.f(var14_11)))));
                                                                        var31_25 = ReflectionInterop.a("A", (long)-4199236505887555815L, (long)var5_5);
                                                                        try {
                                                                            EnumHolder136 = this.C(var28_21, (short)var29_22, (short)var30_23);
                                                                            if (var31_25 == null) break block53;
                                                                            if (EnumHolder136 == 0) break block54;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-4199353870385239057L, (long)var5_5);
                                                                        }
                                                                        EnumHolder136 = var32_24;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            ReflectionUtil157 = var31_25;
                                                                            if (a > 0) {
                                                                                if (ReflectionUtil157 == null) break block55;
                                                                                if (EnumHolder136 == 0) break block54;
                                                                            }
                                                                            ** GOTO lbl60
                                                                        }
                                                                        catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-4199353870385239057L, (long)var5_5);
                                                                        }
                                                                        cfr_temp_0 = Mc.f(var14_11).getVelocity().getY() - 0.0;
                                                                        EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                    }
                                                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-4199353870385239057L, (long)var5_5);
                                                                    }
                                                                }
                                                                try {
                                                                    ReflectionUtil157 = var31_25;
lbl60:
                                                                    // WatermarkWidget sources

                                                                    if (ReflectionUtil157 == null) break block56;
                                                                    if (EnumHolder136 >= 0) break block54;
                                                                }
                                                                catch (NoWhenBranchMatchedException v10) {
                                                                    throw ReflectionInterop.a("A", (Object)v10, (long)-4199353870385239057L, (long)var5_5);
                                                                }
                                                                EnumHolder136 = 1;
                                                                break block56;
                                                            }
                                                            EnumHolder136 = 0;
                                                        }
                                                        var33_26 = EnumHolder136;
                                                        try {
                                                            try {
                                                                try {
                                                                    cfr_tempFixall = MovementEngine.v.s() - 0.0;
                                                                    v11 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                                                    if (var31_25 == null) break block57;
                                                                    if (v11 <= 0) break block58;
                                                                }
                                                                catch (NoWhenBranchMatchedException v12) {
                                                                    throw ReflectionInterop.a("A", (Object)v12, (long)-4199353870385239057L, (long)var5_5);
                                                                }
                                                                v11 = (short)var32_24;
                                                                v13 = var31_25;
                                                                if (a >= '\u0000') {
                                                                    if (v13 == null) break block57;
                                                                }
                                                                ** GOTO lbl101
                                                            }
                                                            catch (NoWhenBranchMatchedException v14) {
                                                                throw ReflectionInterop.a("A", (Object)v14, (long)-4199353870385239057L, (long)var5_5);
                                                            }
                                                            if (v11 == 0) {
                                                            }
                                                            ** GOTO lbl108
                                                        }
                                                        catch (NoWhenBranchMatchedException v15) {
                                                            throw ReflectionInterop.a("A", (Object)v15, (long)-4199353870385239057L, (long)var5_5);
                                                        }
                                                    }
                                                    v11 = (short)var33_26;
                                                }
                                                try {
                                                    block60: {
                                                        try {
                                                            try {
                                                                v13 = var31_25;
lbl101:
                                                                // WatermarkWidget sources

                                                                if (a > '\u0000') {
                                                                    if (v13 == null) break block59;
                                                                    if (v11 == false) break block60;
                                                                }
                                                                ** GOTO lbl122
                                                            }
                                                            catch (NoWhenBranchMatchedException v16) {
                                                                throw ReflectionInterop.a("A", (Object)v16, (long)-4199353870385239057L, (long)var5_5);
                                                            }
lbl108:
                                                            // WatermarkWidget sources

                                                            this.H(var16_12);
                                                            if (var31_25 != null) break block61;
                                                        }
                                                        catch (NoWhenBranchMatchedException v17) {
                                                            throw ReflectionInterop.a("A", (Object)v17, (long)-4199353870385239057L, (long)var5_5);
                                                        }
                                                    }
                                                    v11 = (short)Mc.f(var14_11).isOnGround();
                                                }
                                                catch (NoWhenBranchMatchedException v18) {
                                                    throw ReflectionInterop.a("A", (Object)v18, (long)-4199353870385239057L, (long)var5_5);
                                                }
                                            }
                                            try {
                                                try {
                                                    v13 = var31_25;
lbl122:
                                                    // WatermarkWidget sources

                                                    if (a > 0) {
                                                        if (v13 == null) break block62;
                                                        if (v11 == false) break block61;
                                                    }
                                                    ** GOTO lbl139
                                                }
                                                catch (NoWhenBranchMatchedException v19) {
                                                    throw ReflectionInterop.a("A", (Object)v19, (long)-4199353870385239057L, (long)var5_5);
                                                }
                                                ElytraEngine.C = false;
                                                return;
                                            }
                                            catch (NoWhenBranchMatchedException v20) {
                                                throw ReflectionInterop.a("A", (Object)v20, (long)-4199353870385239057L, (long)var5_5);
                                            }
                                        }
                                        v11 = (short)MovementEngine.v.Y(var23_17, (short)var24_18, (short)var25_19);
                                    }
                                    try {
                                        try {
                                            v13 = var31_25;
lbl139:
                                            // WatermarkWidget sources

                                            if (a >= '\u0000') {
                                                if (v13 == null) break block63;
                                                if (v11 != false) break block64;
                                            }
                                            ** GOTO lbl155
                                        }
                                        catch (NoWhenBranchMatchedException v21) {
                                            throw ReflectionInterop.a("A", (Object)v21, (long)-4199353870385239057L, (long)var5_5);
                                        }
                                        FlightEngine.k.Y(0.0f);
                                    }
                                    catch (NoWhenBranchMatchedException v22) {
                                        throw ReflectionInterop.a("A", (Object)v22, (long)-4199353870385239057L, (long)var5_5);
                                    }
                                }
                                v11 = (short)this.e(var10_9);
                            }
                            try {
                                v13 = var31_25;
lbl155:
                                // WatermarkWidget sources

                                if (a >= '\u0000') {
                                    if (v13 == null) break block65;
                                    if (v11 != false) break block66;
                                }
                                ** GOTO lbl173
                            }
                            catch (NoWhenBranchMatchedException v23) {
                                throw ReflectionInterop.a("A", (Object)v23, (long)-4199353870385239057L, (long)var5_5);
                            }
                            return;
                        }
                        v11 = (short)Mc.f(var14_11).isGliding();
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            v13 = var31_25;
lbl173:
                                            // WatermarkWidget sources

                                            if (v13 == null) break block67;
                                            if (v11 != false) break block68;
                                        }
                                        catch (NoWhenBranchMatchedException v24) {
                                            throw ReflectionInterop.a("A", (Object)v24, (long)-4199353870385239057L, (long)var5_5);
                                        }
                                        v11 = (short)ElytraEngine.C;
                                        if (var31_25 == null) break block67;
                                    }
                                    catch (NoWhenBranchMatchedException v25) {
                                        throw ReflectionInterop.a("A", (Object)v25, (long)-4199353870385239057L, (long)var5_5);
                                    }
                                    if (v11 != false) break block68;
                                }
                                catch (NoWhenBranchMatchedException v26) {
                                    throw ReflectionInterop.a("A", (Object)v26, (long)-4199353870385239057L, (long)var5_5);
                                }
                                cfr_temp_2 = Mc.f(var14_11).getVelocity().getY() - 0.0;
                                v11 = (short)(cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1));
                                if (a < 0 || var31_25 == null) break block67;
                            }
                            catch (NoWhenBranchMatchedException v27) {
                                throw ReflectionInterop.a("A", (Object)v27, (long)-4199353870385239057L, (long)var5_5);
                            }
                            if (v11 >= 0) break block68;
                        }
                        catch (NoWhenBranchMatchedException v28) {
                            throw ReflectionInterop.a("A", (Object)v28, (long)-4199353870385239057L, (long)var5_5);
                        }
                        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var14_11), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var21_16);
                        ElytraEngine.C = true;
                    }
                    catch (NoWhenBranchMatchedException v29) {
                        throw ReflectionInterop.a("A", (Object)v29, (long)-4199353870385239057L, (long)var5_5);
                    }
                }
                v11 = (short)MovementEngine.v.e();
            }
            try {
                v30 = 4;
                if (a > '\u0000') {
                    if (v11 >= v30) break block69;
                    v11 = (short)var18_13;
                    v30 = (short)var19_14;
                }
                Mc.H((short)v11, (short)v30, (int)var20_15).options.jumpKey.setPressed(false);
            }
            catch (NoWhenBranchMatchedException v31) {
                throw ReflectionInterop.a("A", (Object)v31, (long)-4199353870385239057L, (long)var5_5);
            }
        }
        this.a(true, var12_10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void l(long var1Fixall) {
        block24: {
            block25: {
                block23: {
                    block21: {
                        block22: {
                            EnumHolder135 = var1Fixall;
                            var3_2 = EnumHolder135 ^ 94231639232124L;
                            var5_3 = EnumHolder135 ^ 134087680244548L;
                            var7_4 = EnumHolder135 ^ 101384218192627L;
                            var9_5 = EnumHolder135 ^ 96475008404788L;
                            var11_6 = EnumHolder135 ^ 65536202583108L;
                            var13_7 = EnumHolder135 ^ 108117447528785L;
                            ElytraEngine.a = 0.0f;
                            ElytraEngine.k = -1;
                            var15_8 = ReflectionInterop.a("A", (long)-5181382005570190664L, (long)var1Fixall);
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    Proxy = Items.AIR;
                                                    Intrinsics.checkNotNullExpressionValue(Proxy, (String)ElytraEngine.a("b", (int)25542, (long)(198293299468741713L ^ var1Fixall)));
                                                    ElytraEngine.s = Proxy;
                                                    ElytraEngine.K = null;
                                                    ElytraEngine.g = false;
                                                    ShaderManager = Intrinsics.areEqual(Mc.f(var5_3).getEquippedStack(EquipmentSlot.CHEST).getItem(), Items.ELYTRA);
                                                    if (var15_8 == null) break block21;
                                                    if (ShaderManager != 0) break block22;
                                                }
                                                catch (NoWhenBranchMatchedException Internal36) {
                                                    throw ReflectionInterop.a("A", (Object)Internal36, (long)-5180901235135490482L, (long)var1Fixall);
                                                }
                                                ShaderManager = (int)Intrinsics.areEqual(Mc.f((long)var5_3).currentScreenHandler.getCursorStack().getItem(), Items.ELYTRA);
                                                if (var15_8 == null) break block21;
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-5180901235135490482L, (long)var1Fixall);
                                            }
                                            if (ShaderManager != 0) break block22;
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5180901235135490482L, (long)var1Fixall);
                                        }
                                        ShaderManager = ItemUtil.I.p(var3_2);
                                        EnumHolder137 = -1;
                                        ReflectionUtil157 = var15_8;
                                        if (var1Fixall >= 0L) {
                                            if (ReflectionUtil157 == null) break block23;
                                        }
                                        ** GOTO lbl63
                                    }
                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-5180901235135490482L, (long)var1Fixall);
                                    }
                                    if (ShaderManager != EnumHolder137) break block22;
                                }
                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-5180901235135490482L, (long)var1Fixall);
                                }
                                this.h(var7_4);
                                return;
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw ReflectionInterop.a("A", (Object)v10, (long)-5180901235135490482L, (long)var1Fixall);
                            }
                        }
                        ShaderManager = this.t(false, var9_5);
                    }
                    EnumHolder137 = -1;
                }
                try {
                    try {
                        ReflectionUtil157 = var15_8;
lbl63:
                        // WatermarkWidget sources

                        if (ReflectionUtil157 == null) break block24;
                        if (ShaderManager != EnumHolder137) break block25;
                    }
                    catch (NoWhenBranchMatchedException v11) {
                        throw ReflectionInterop.a("A", (Object)v11, (long)-5180901235135490482L, (long)var1Fixall);
                    }
                    this.d(var11_6);
                    return;
                }
                catch (NoWhenBranchMatchedException v12) {
                    throw ReflectionInterop.a("A", (Object)v12, (long)-5180901235135490482L, (long)var1Fixall);
                }
            }
            ShaderManager = this.t(true, var9_5);
            EnumHolder137 = -1;
        }
        if (ShaderManager != EnumHolder137) {
            return;
        }
        try {
            ElytraEngine.K = Mc.f(var5_3).getInventory().getStack(FlightEngine.k.s(var13_7) - 1).copy();
            v13 = Mc.f(var5_3).getInventory().getStack(FlightEngine.k.s(var13_7) - 1).getItem();
            Intrinsics.checkNotNullExpressionValue(v13, (String)ElytraEngine.a("b", (int)13100, (long)(2067823110823181500L ^ var1Fixall)));
            ElytraEngine.s = v13;
            if (var1Fixall >= 0L && ReflectionInterop.a("A", (long)-5144817052384903693L, (long)var1Fixall) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-5124174199940118669L, (long)var1Fixall);
            }
        }
        catch (NoWhenBranchMatchedException v14) {
            throw ReflectionInterop.a("A", (Object)v14, (long)-5180901235135490482L, (long)var1Fixall);
        }
    }

    @Override
    public void y(long l10) {
        block4: {
            long l11;
            block5: {
                long l12 = l10;
                l11 = l12 ^ 0x5F9862FF06DFL;
                long l13 = l12 ^ 0x7CD8D0DBFE20L;
                C = false;
                CallSite callSite = ReflectionInterop.a("A", (long)397212798218731299L, (long)l10);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (!FlightEngine.k.j0(l13)) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)397050886325431253L, (long)l10);
                    }
                    return;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)397050886325431253L, (long)l10);
                }
            }
            Mc.f(l11).setVelocity(0.0, Mc.f(l11).getVelocity().getY(), 0.0);
            new Thread(ElytraEngine::p).start();
        }
    }

    @Override
    public void B(long a10, @NotNull FireWorkVelocityEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void o(@NotNull SetPoseEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void n(@NotNull ReceivePacket e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    private final int t(boolean bl2, long l10) {
        int n10;
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x677400D20266L;
        long l13 = l11 ^ 0x1CEDDF7763FDL;
        int n11 = (int)(l13 >>> 32);
        int n12 = (int)(l13 << 32 >>> 48);
        int n13 = (int)(l13 << 48 >>> 48);
        if (bl2) {
            Item[] itemArray = new Item[1];
            Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)((Object)ElytraEngine.a("b", (int)12229, (long)(0x18491782A32061BCL ^ l10))));
            n10 = ItemUtil.I.b(itemArray, l12).I();
        } else {
            Item[] itemArray = new Item[1];
            Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)((Object)ElytraEngine.a("b", (int)7883, (long)(0x5BAF33B2B04350B9L ^ l10))));
            n10 = ItemUtil.I.Q(n11, (short)n12, itemArray, n13).I();
        }
        return n10;
    }

    private final void d(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x1D0ED747262CL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x50726A9E7409L;
        FlightEngine.k.G((char)n10, n11, ReflectionUtil99.s.G((String)((Object)ElytraEngine.a("b", (int)26221, (long)(0x66B2C1A01A4F8967L ^ l10))), l13, new Object[0]), (char)n12);
        g = false;
    }

    private final void h(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x7AA15B1BA09BL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x37DDE6C2F2BEL;
        FlightEngine.k.G((char)n10, n11, ReflectionUtil99.s.G((String)((Object)ElytraEngine.a("b", (int)26124, (long)(0x637AACAC5FB8FB4L ^ l10))), l13, new Object[0]), (char)n12);
        g = false;
    }

    private final void V(int n10, int n11, byte by2, int n12) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x17CE464EEA41L;
        int n13 = (int)(l12 >>> 32);
        long l13 = l12 << 32 >>> 32;
        long l14 = l11 ^ 0x2B024212CA66L;
        EntityUtil17.G(n12, 0, n13, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(0xCE644C0B5EA8CBAL ^ l10)), l13, null);
        EntityUtil17.G(FlightEngine.k.s(l14) - 1 + ElytraEngine.b("u", (int)16179, (long)(0xE34A1577EB50FF2L ^ l10)), 0, n13, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(0xCE644C0B5EA8CBAL ^ l10)), l13, null);
        EntityUtil17.G(n12, 0, n13, null, true, (int)ElytraEngine.b("u", (int)26077, (long)(0x7A1A982F3D0CD517L ^ l10)), l13, null);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void Y(long var1Fixall) {
        block27: {
            block25: {
                block26: {
                    block24: {
                        block22: {
                            block23: {
                                block20: {
                                    block21: {
                                        EnumHolder135 = var1Fixall = ElytraEngine.b ^ var1Fixall;
                                        var3_2 = EnumHolder135 ^ 16290139664782L;
                                        Proxy = EnumHolder135 ^ 25526593834781L;
                                        var5_3 = (int)(Proxy >>> 32);
                                        var6_4 = Proxy << 32 >>> 32;
                                        var8_5 = EnumHolder135 ^ 48358577336122L;
                                        var10_6 = ReflectionInterop.a("A", (long)-8758585197538280237L, (long)var1Fixall);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (ElytraEngine.k == -1 || ElytraEngine.K == null) break block20;
                                                    }
                                                    catch (NoWhenBranchMatchedException ShaderManager) {
                                                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-8758669593968187355L, (long)var1Fixall);
                                                    }
                                                    Internal36 = Intrinsics.areEqual(ElytraEngine.s, Items.FIREWORK_ROCKET);
                                                    ReflectionUtil156 = var10_6;
                                                    if (var1Fixall > 0L) {
                                                        if (ReflectionUtil156 == null) break block21;
                                                    }
                                                    ** GOTO lbl37
                                                }
                                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-8758669593968187355L, (long)var1Fixall);
                                                }
                                                if (Internal36 != 0) break block20;
                                            }
                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-8758669593968187355L, (long)var1Fixall);
                                            }
                                            Internal36 = Intrinsics.areEqual(ElytraEngine.s, Items.AIR);
                                        }
                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-8758669593968187355L, (long)var1Fixall);
                                        }
                                    }
                                    try {
                                        ReflectionUtil156 = var10_6;
lbl37:
                                        // WatermarkWidget sources

                                        if (ReflectionUtil156 == null) break block22;
                                        if (Internal36 == 0) break block23;
                                    }
                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-8758669593968187355L, (long)var1Fixall);
                                    }
                                }
                                return;
                            }
                            Internal36 = this.X(ElytraEngine.K, var3_2, ElytraEngine.s);
                        }
                        var11_7 = Internal36;
                        try {
                            try {
                                ItemUtil10 = var11_7;
                                v10 /* !! */  = ElytraEngine.b("u", (int)19466, (long)(8189120235489712542L ^ var1Fixall));
                                v11 = var10_6;
                                if (var1Fixall >= 0L) {
                                    if (v11 == null) break block24;
                                    if (ItemUtil10 >= v10 /* !! */ ) break block25;
                                }
                                ** GOTO lbl69
                            }
                            catch (NoWhenBranchMatchedException v12) {
                                throw ReflectionInterop.a("A", (Object)v12, (long)-8758669593968187355L, (long)var1Fixall);
                            }
                            ItemUtil10 = var11_7;
                            v10 /* !! */  = (CallSite)-1;
                        }
                        catch (NoWhenBranchMatchedException v13) {
                            throw ReflectionInterop.a("A", (Object)v13, (long)-8758669593968187355L, (long)var1Fixall);
                        }
                    }
                    try {
                        try {
                            v11 = var10_6;
lbl69:
                            // WatermarkWidget sources

                            if (v11 == null) break block26;
                            if (ItemUtil10 == v10 /* !! */ ) break block25;
                        }
                        catch (NoWhenBranchMatchedException v14) {
                            throw ReflectionInterop.a("A", (Object)v14, (long)-8758669593968187355L, (long)var1Fixall);
                        }
                        ItemUtil10 = var11_7;
                        v10 /* !! */  = ElytraEngine.b("u", (int)7664, (long)(5505791245811353701L ^ var1Fixall));
                    }
                    catch (NoWhenBranchMatchedException v15) {
                        throw ReflectionInterop.a("A", (Object)v15, (long)-8758669593968187355L, (long)var1Fixall);
                    }
                }
                v16 = ItemUtil10 + v10 /* !! */ ;
                break block27;
            }
            v16 = var11_7;
        }
        var11_7 = v16;
        EntityUtil17.G(var11_7, 0, var5_3, null, false, (int)ElytraEngine.b("u", (int)5217, (long)(2207786698839917049L ^ var1Fixall)), var6_4, null);
        EntityUtil17.G(FlightEngine.k.s(var8_5) - 1 + ElytraEngine.b("u", (int)16179, (long)(1023620785752058542L ^ var1Fixall)), 0, var5_3, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929505387590887910L ^ var1Fixall)), var6_4, null);
        EntityUtil17.G(var11_7, 0, var5_3, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929505387590887910L ^ var1Fixall)), var6_4, null);
    }

    private final void F(long l10) {
        l10 = b ^ l10;
        W = -1;
        Item item = Items.AIR;
        long cfr_ignored_0 = 0x2C005CF099B3004L ^ l10;
        Intrinsics.checkNotNullExpressionValue(item, "AIR");
        Z = item;
        E = null;
    }

    private final int X(ItemStack itemStack, long l10, Item item) {
        int n10;
        block18: {
            long l11 = (l10 = b ^ l10) ^ 0x4890CB857873L;
            CallSite callSite = ReflectionInterop.a("A", (long)8876377058417738127L, (long)l10);
            try {
                if (itemStack == null) {
                    return -1;
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8876186559185163641L, (long)l10);
            }
            int n11 = 0;
            while (n11 < ElytraEngine.b("u", (int)15288, (long)(0x1E728DED2C04D378L ^ l10))) {
                CallSite callSite2;
                block16: {
                    block17: {
                        block19: {
                            int n12;
                            block20: {
                                block21: {
                                    Intrinsics.checkNotNullExpressionValue(Mc.f(l11).getInventory().getStack(n11), (String)((Object)ElytraEngine.a("b", (int)27088, (long)(0x4DC98CD9FEBB6572L ^ l10))));
                                    try {
                                        try {
                                            ItemStack itemStack2;
                                            try {
                                                try {
                                                    callSite2 = callSite;
                                                    if (l10 < 0L) break block16;
                                                    if (callSite2 == null) break block17;
                                                    n10 = ItemStack.areItemsEqual((ItemStack)itemStack2, (ItemStack)itemStack) ? 1 : 0;
                                                    if (callSite == null) break block18;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8876186559185163641L, (long)l10);
                                                }
                                                if (n10 == 0) break block19;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8876186559185163641L, (long)l10);
                                            }
                                            n12 = Intrinsics.areEqual(itemStack2.getItem(), item);
                                            if (callSite == null) break block20;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8876186559185163641L, (long)l10);
                                        }
                                        if (n12 != 0) break block21;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8876186559185163641L, (long)l10);
                                    }
                                    if (l10 >= 0L) break block19;
                                }
                                n12 = n11;
                            }
                            return n12;
                        }
                        ++n11;
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != null) continue;
            }
            n10 = -1;
        }
        return n10;
    }

    private final int L(long l10) {
        int n10;
        block21: {
            int n11;
            block22: {
                int n12;
                block23: {
                    int n13;
                    block24: {
                        int n14;
                        long l11;
                        int n15;
                        int n16;
                        int n17;
                        block25: {
                            int n18;
                            CallSite callSite;
                            long l12;
                            long l13;
                            int n19;
                            int n20;
                            int n21;
                            block19: {
                                block20: {
                                    int n22;
                                    long l14;
                                    long l15;
                                    block17: {
                                        block18: {
                                            long l17 = l10 = b ^ l10;
                                            l17 = l17 ^ 0x6D7C9D3A0FFFL;
                                            n21 = (int)(l17 >>> 48);
                                            n20 = (int)(l17 << 16 >>> 32);
                                            n19 = (int)(l17 << 48 >>> 48);
                                            long l18 = l16 ^ 0x4406D5C8B201L;
                                            l15 = l16 ^ 0x6A4B3BDF0471L;
                                            l14 = l16 ^ 0x66FBB572501L;
                                            l13 = l16 ^ 0x200020E35DDAL;
                                            long l19 = l16 ^ 0x2BFD0711EA0L;
                                            n17 = (int)(l19 >>> 32);
                                            n16 = (int)(l19 << 32 >>> 40);
                                            n15 = (int)(l19 << 56 >>> 56);
                                            l11 = l16 ^ 0x5FA06349D814L;
                                            l12 = l16 ^ 0x51A58B1545E2L;
                                            callSite = ReflectionInterop.a("A", (long)-5666313993272734723L, (long)l10);
                                            try {
                                                try {
                                                    n22 = Intrinsics.areEqual(Mc.f(l18).getOffHandStack().getItem(), Items.FIREWORK_ROCKET);
                                                    if (callSite == null) break block17;
                                                    if (n22 == 0) break block18;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                                }
                                                return (int)ElytraEngine.b("u", (int)12408, (long)(0x607028F19E5512CCL ^ l10));
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                            }
                                        }
                                        n22 = this.t(true, l15);
                                    }
                                    n11 = n22;
                                    n14 = this.t(false, l15);
                                    try {
                                        try {
                                            int n18 = n14;
                                            n18 = -1;
                                            if (l10 < 0L || callSite == null) break block19;
                                            if (n10 != n18) break block20;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                        }
                                        this.d(l14);
                                        return -1;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                    }
                                }
                                try {
                                    n10 = n11;
                                    if (callSite == null) break block21;
                                    n18 = -1;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (n10 != n18) break block22;
                                        n12 = FlightEngine.k.Nz(l12);
                                        if (callSite == null) break block23;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                    }
                                    if (l10 <= 0L) break block24;
                                    if (n12 == 0) {
                                    }
                                    break block25;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                                }
                                FlightEngine.k.G((char)n21, n20, ReflectionUtil99.s.G((String)((Object)ElytraEngine.a("b", (int)11246, (long)(0x39927D54ED2BED36L ^ l10))), l13, new Object[0]), (char)n19);
                                return FlightEngine.k.s(l11) - 1;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5666513270948110581L, (long)l10);
                            }
                        }
                        this.V(n17, n16, (byte)n15, n14);
                        n13 = FlightEngine.k.s(l11);
                    }
                    n12 = n13 - true;
                }
                return n12;
            }
            n10 = n11;
        }
        return n10;
    }

    private final boolean e(long l10) {
        int n10;
        block10: {
            block11: {
                CallSite callSite;
                block8: {
                    long l11;
                    block9: {
                        long l12 = l10 = b ^ l10;
                        long l13 = l12 ^ 0x31AF74F5A01L;
                        int n11 = (int)(l13 >>> 32);
                        int n12 = (int)(l13 << 32 >>> 48);
                        int n13 = (int)(l13 << 48 >>> 48);
                        l11 = l12 ^ 0x2636553E3399L;
                        callSite = ReflectionInterop.a("A", (long)-8208261831849708362L, (long)l10);
                        try {
                            try {
                                n10 = this.j(n11, n12, (char)n13);
                                if (callSite == null) break block8;
                                if (n10 == 0) break block9;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8207862992246808512L, (long)l10);
                            }
                            return false;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8207862992246808512L, (long)l10);
                        }
                    }
                    n10 = this.L(l11);
                }
                try {
                    try {
                        if (callSite == null) break block10;
                        if (n10 == -1) break block11;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8207862992246808512L, (long)l10);
                    }
                    n10 = 1;
                    break block10;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8207862992246808512L, (long)l10);
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private final boolean j(int n10, int n11, char c10) {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    long l10;
                    long l11 = l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
                    long l12 = l11 ^ 0x612A77B9DB99L;
                    long l13 = l11 ^ 0x4B496C8BF20EL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-2826835197619199387L, (long)l10);
                    ItemStack itemStack = Mc.f(l12).getEquippedStack(EquipmentSlot.CHEST);
                    Intrinsics.checkNotNullExpressionValue(itemStack, (String)((Object)ElytraEngine.a("b", (int)11379, (long)(0xDF20463E3230324L ^ l10))));
                    ItemStack itemStack2 = itemStack;
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(itemStack2.getItem(), Items.ELYTRA);
                                if (callSite2 == null) break block6;
                                if (!bl2) break block7;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2826953111499131245L, (long)l10);
                            }
                            bl2 = FlightEngine.k.C(itemStack2, l13);
                            if (callSite2 == null) break block6;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2826953111499131245L, (long)l10);
                        }
                        if (bl2) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2826953111499131245L, (long)l10);
                    }
                }
                bl2 = true;
                break block6;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void H(long var1Fixall) {
        block25: {
            block26: {
                block23: {
                    block24: {
                        block21: {
                            block22: {
                                block19: {
                                    block20: {
                                        EnumHolder135 = var1Fixall = ElytraEngine.b ^ var1Fixall;
                                        var3_2 = EnumHolder135 ^ 9342155634001L;
                                        var5_3 = EnumHolder135 ^ 39825490083945L;
                                        Proxy = EnumHolder135 ^ 56140031547170L;
                                        var7_4 = (int)(Proxy >>> 32);
                                        var8_5 = (int)(Proxy << 32 >>> 48);
                                        var9_6 = (int)(Proxy << 48 >>> 48);
                                        ShaderManager = EnumHolder135 ^ 3651442428507L;
                                        var10_7 = (int)(ShaderManager >>> 32);
                                        var11_8 = ShaderManager << 32 >>> 32;
                                        var13_9 = EnumHolder135 ^ 2192496103902L;
                                        var16_10 = ItemUtil.I.p(var3_2);
                                        var15_11 = ReflectionInterop.a("A", (long)-8992187281022420587L, (long)var1Fixall);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        Internal36 /* !! */  = var16_10;
                                                        if (var15_11 == null) break block19;
                                                        if (Internal36 /* !! */  != -1) break block20;
                                                    }
                                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-8992316206964675229L, (long)var1Fixall);
                                                    }
                                                    Internal36 /* !! */  = (int)Intrinsics.areEqual(Mc.f((long)var5_3).currentScreenHandler.getCursorStack().getItem(), Items.ELYTRA);
                                                    EnumHolder136 = var15_11;
                                                    if (var1Fixall >= 0L) {
                                                        if (EnumHolder136 == null) break block19;
                                                    }
                                                    ** GOTO lbl49
                                                }
                                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-8992316206964675229L, (long)var1Fixall);
                                                }
                                                if (Internal36 /* !! */  != 0) break block20;
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-8992316206964675229L, (long)var1Fixall);
                                            }
                                            this.h(var13_9);
                                            return;
                                        }
                                        catch (NoWhenBranchMatchedException RenderUtil08) {
                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-8992316206964675229L, (long)var1Fixall);
                                        }
                                    }
                                    Internal36 /* !! */  = (int)this.j(var7_4, var8_5, (char)var9_6);
                                }
                                try {
                                    if (var1Fixall < 0L) break block21;
                                    EnumHolder136 = var15_11;
lbl49:
                                    // WatermarkWidget sources

                                    if (EnumHolder136 == null) break block21;
                                    if (Internal36 /* !! */  != 0) break block22;
                                }
                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-8992316206964675229L, (long)var1Fixall);
                                }
                                return;
                            }
                            Internal36 /* !! */  = ElytraEngine.W;
                        }
                        try {
                            v10 = -1;
                            if (var1Fixall <= 0L || var15_11 == null) break block23;
                            if (Internal36 /* !! */  != v10) break block24;
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw ReflectionInterop.a("A", (Object)v11, (long)-8992316206964675229L, (long)var1Fixall);
                        }
                        v12 = Mc.f(var5_3).getEquippedStack(EquipmentSlot.CHEST);
                        Intrinsics.checkNotNullExpressionValue(v12, (String)ElytraEngine.a("b", (int)26302, (long)(9028467967322427906L ^ var1Fixall)));
                        var17_12 = v12;
                        ElytraEngine.W = var16_10;
                        v13 = var17_12.getItem();
                        Intrinsics.checkNotNullExpressionValue(v13, (String)ElytraEngine.a("b", (int)27088, (long)(5605257990078635368L ^ var1Fixall)));
                        ElytraEngine.Z = v13;
                        ElytraEngine.E = var17_12.copy();
                    }
                    try {
                        EntityUtil17.G(var16_10, 0, var10_7, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929518732811283616L ^ var1Fixall)), var11_8, null);
                        Internal36 /* !! */  = (int)ElytraEngine.b("u", (int)26077, (long)(8798499523819205901L ^ var1Fixall));
                        v10 = 0;
                        if (var1Fixall < 0L) break block23;
                        EntityUtil17.G(Internal36 /* !! */ , v10, var10_7, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929518732811283616L ^ var1Fixall)), var11_8, null);
                        if (var15_11 == null) break block25;
                        Internal36 /* !! */  = ElytraEngine.W;
                        v10 = -1;
                    }
                    catch (NoWhenBranchMatchedException v14) {
                        throw ReflectionInterop.a("A", (Object)v14, (long)-8992316206964675229L, (long)var1Fixall);
                    }
                }
                try {
                    if (var1Fixall >= 0L) {
                        if (Internal36 /* !! */  == v10) break block26;
                        Internal36 /* !! */  = ElytraEngine.W;
                        v10 = 0;
                    }
                    EntityUtil17.G(Internal36 /* !! */ , v10, var10_7, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929518732811283616L ^ var1Fixall)), var11_8, null);
                }
                catch (NoWhenBranchMatchedException v15) {
                    throw ReflectionInterop.a("A", (Object)v15, (long)-8992316206964675229L, (long)var1Fixall);
                }
            }
            FlightEngine.k.b(true);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void E(long var1Fixall) {
        block45: {
            block46: {
                block61: {
                    block59: {
                        block60: {
                            block54: {
                                block55: {
                                    block58: {
                                        block56: {
                                            block57: {
                                                block63: {
                                                    block52: {
                                                        block53: {
                                                            block51: {
                                                                block50: {
                                                                    block49: {
                                                                        block48: {
                                                                            block47: {
                                                                                EnumHolder135 = var1Fixall = ElytraEngine.b ^ var1Fixall;
                                                                                var3_2 = EnumHolder135 ^ 91644206326073L;
                                                                                var5_3 = EnumHolder135 ^ 120760235611544L;
                                                                                var7_4 = EnumHolder135 ^ 31525032660048L;
                                                                                Proxy = EnumHolder135 ^ 82180377092010L;
                                                                                var9_5 = (int)(Proxy >>> 32);
                                                                                var10_6 = Proxy << 32 >>> 32;
                                                                                var12_7 = EnumHolder135 ^ 32166669155931L;
                                                                                var14_8 = ReflectionInterop.a("A", (long)6252153672157736036L, (long)var1Fixall);
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var14_8 == null) break block45;
                                                                                                if (ElytraEngine.W == -1) break block46;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException ShaderManager) {
                                                                                                throw ReflectionInterop.a("A", (Object)ShaderManager, (long)6252590444209977490L, (long)var1Fixall);
                                                                                            }
                                                                                            Internal36 = Intrinsics.areEqual(ElytraEngine.Z, Items.AIR);
                                                                                            if (var14_8 == null) break block47;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)6252590444209977490L, (long)var1Fixall);
                                                                                        }
                                                                                        if (Internal36) break block46;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)6252590444209977490L, (long)var1Fixall);
                                                                                    }
                                                                                    Internal36 = FlightEngine.k.Nr();
                                                                                }
                                                                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)6252590444209977490L, (long)var1Fixall);
                                                                                }
                                                                            }
                                                                            if (!Internal36) {
                                                                                return;
                                                                            }
                                                                            ReflectionUtil157 = Mc.f(var5_3).getInventory().getStack(ElytraEngine.W);
                                                                            Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)ElytraEngine.a("b", (int)27088, (long)(5605197705628108953L ^ var1Fixall)));
                                                                            var15_9 = ReflectionUtil157;
                                                                            try {
                                                                                try {
                                                                                    RenderUtil08 = Intrinsics.areEqual(var15_9, ItemStack.EMPTY);
                                                                                    ItemUtil10 = var14_8;
                                                                                    if (var1Fixall > 0L) {
                                                                                        if (ItemUtil10 == null) break block48;
                                                                                        if (RenderUtil08 != 0) break block49;
                                                                                    }
                                                                                    ** GOTO lbl60
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v10) {
                                                                                    throw ReflectionInterop.a("A", (Object)v10, (long)6252590444209977490L, (long)var1Fixall);
                                                                                }
                                                                                v11 = ElytraEngine.E;
                                                                                Intrinsics.checkNotNull(v11);
                                                                                RenderUtil08 = ItemStack.areItemsEqual((ItemStack)var15_9, (ItemStack)v11);
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v12) {
                                                                                throw ReflectionInterop.a("A", (Object)v12, (long)6252590444209977490L, (long)var1Fixall);
                                                                            }
                                                                        }
                                                                        try {
                                                                            ItemUtil10 = var14_8;
lbl60:
                                                                            // WatermarkWidget sources

                                                                            if (ItemUtil10 == null) break block50;
                                                                            if (RenderUtil08 != 0) break block49;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v13) {
                                                                            throw ReflectionInterop.a("A", (Object)v13, (long)6252590444209977490L, (long)var1Fixall);
                                                                        }
                                                                        RenderUtil08 = 1;
                                                                        break block50;
                                                                    }
                                                                    RenderUtil08 = 0;
                                                                }
                                                                var16_10 = RenderUtil08;
                                                                var17_11 = this.X(ElytraEngine.E, var3_2, ElytraEngine.Z);
                                                                try {
                                                                    try {
                                                                        v14 = var17_11;
                                                                        v15 /* !! */  = ElytraEngine.b("u", (int)6489, (long)(7474489773916249205L ^ var1Fixall));
                                                                        v16 = var14_8;
                                                                        if (var1Fixall >= 0L) {
                                                                            if (v16 == null) break block51;
                                                                            if (v14 >= v15 /* !! */ ) break block52;
                                                                        }
                                                                        ** GOTO lbl93
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v17) {
                                                                        throw ReflectionInterop.a("A", (Object)v17, (long)6252590444209977490L, (long)var1Fixall);
                                                                    }
                                                                    v14 = var17_11;
                                                                    v15 /* !! */  = (CallSite)-1;
                                                                }
                                                                catch (NoWhenBranchMatchedException v18) {
                                                                    throw ReflectionInterop.a("A", (Object)v18, (long)6252590444209977490L, (long)var1Fixall);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    v16 = var14_8;
lbl93:
                                                                    // WatermarkWidget sources

                                                                    if (v16 == null) break block53;
                                                                    if (v14 == v15 /* !! */ ) break block52;
                                                                }
                                                                catch (NoWhenBranchMatchedException v19) {
                                                                    throw ReflectionInterop.a("A", (Object)v19, (long)6252590444209977490L, (long)var1Fixall);
                                                                }
                                                                v14 = var17_11;
                                                                v15 /* !! */  = ElytraEngine.b("u", (int)16179, (long)(1023720260371806745L ^ var1Fixall));
                                                            }
                                                            catch (NoWhenBranchMatchedException v20) {
                                                                throw ReflectionInterop.a("A", (Object)v20, (long)6252590444209977490L, (long)var1Fixall);
                                                            }
                                                        }
                                                        v21 = v14 + v15 /* !! */ ;
                                                        break block63;
                                                    }
                                                    v21 = var17_11;
                                                }
                                                var17_11 = v21;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v22 /* !! */  = Intrinsics.areEqual(Mc.f((long)var5_3).currentScreenHandler.getCursorStack().getItem(), Items.AIR);
                                                                if (var1Fixall <= 0L || var14_8 == null) break block54;
                                                                if (v22 /* !! */  != 0) break block55;
                                                            }
                                                            catch (NoWhenBranchMatchedException v23) {
                                                                throw ReflectionInterop.a("A", (Object)v23, (long)6252590444209977490L, (long)var1Fixall);
                                                            }
                                                            v24 /* !! */  = ElytraEngine.b("u", (int)26077, (long)(8798561835569455356L ^ var1Fixall));
                                                            v25 = 0;
                                                            v26 = var9_5;
                                                            v27 = null;
                                                            v28 = false;
                                                            v29 = ElytraEngine.b("u", (int)15480, (long)(929458620822419793L ^ var1Fixall));
                                                            v30 = var10_6;
                                                            v31 = null;
                                                            if (var1Fixall <= 0L) break block56;
                                                            EntityUtil17.G((int)v24 /* !! */ , v25, v26, v27, v28, (int)v29, v30, v31);
                                                            v24 /* !! */  = (CallSite)ElytraEngine.W;
                                                            v25 = -1;
                                                            if (var14_8 == null) break block57;
                                                        }
                                                        catch (NoWhenBranchMatchedException v32) {
                                                            throw ReflectionInterop.a("A", (Object)v32, (long)6252590444209977490L, (long)var1Fixall);
                                                        }
                                                        if (v24 /* !! */  == v25) break block58;
                                                    }
                                                    catch (NoWhenBranchMatchedException v33) {
                                                        throw ReflectionInterop.a("A", (Object)v33, (long)6252590444209977490L, (long)var1Fixall);
                                                    }
                                                    v24 /* !! */  = (CallSite)ElytraEngine.W;
                                                    v25 = 0;
                                                }
                                                catch (NoWhenBranchMatchedException v34) {
                                                    throw ReflectionInterop.a("A", (Object)v34, (long)6252590444209977490L, (long)var1Fixall);
                                                }
                                            }
                                            v26 = var9_5;
                                            v27 = null;
                                            v28 = false;
                                            v29 = ElytraEngine.b("u", (int)15480, (long)(929458620822419793L ^ var1Fixall));
                                            v30 = var10_6;
                                            v31 = null;
                                        }
                                        EntityUtil17.G((int)v24 /* !! */ , v25, v26, v27, v28, (int)v29, v30, v31);
                                    }
                                    return;
                                }
                                v22 /* !! */  = var17_11;
                            }
                            try {
                                v35 = -1;
                                if (var1Fixall <= 0L || var14_8 == null) break block59;
                                if (v22 /* !! */  != v35) break block60;
                            }
                            catch (NoWhenBranchMatchedException v36) {
                                throw ReflectionInterop.a("A", (Object)v36, (long)6252590444209977490L, (long)var1Fixall);
                            }
                            return;
                        }
                        EntityUtil17.G(var17_11, 0, var9_5, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929458620822419793L ^ var1Fixall)), var10_6, null);
                        v22 /* !! */  = (int)ElytraEngine.b("u", (int)26077, (long)(8798561835569455356L ^ var1Fixall));
                        v35 = 0;
                    }
                    try {
                        block62: {
                            try {
                                try {
                                    EntityUtil17.G(v22 /* !! */ , v35, var9_5, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929458620822419793L ^ var1Fixall)), var10_6, null);
                                    v37 = var16_10;
                                    if (var14_8 == null) break block61;
                                    if (v37 != 0) break block62;
                                }
                                catch (NoWhenBranchMatchedException v38) {
                                    throw ReflectionInterop.a("A", (Object)v38, (long)6252590444209977490L, (long)var1Fixall);
                                }
                                EntityUtil17.G(var17_11, 0, var9_5, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929458620822419793L ^ var1Fixall)), var10_6, null);
                                if (var1Fixall < 0L) break block45;
                                if (var14_8 != null) break block46;
                            }
                            catch (NoWhenBranchMatchedException v39) {
                                throw ReflectionInterop.a("A", (Object)v39, (long)6252590444209977490L, (long)var1Fixall);
                            }
                        }
                        v37 = this.D(var7_4);
                    }
                    catch (NoWhenBranchMatchedException v40) {
                        throw ReflectionInterop.a("A", (Object)v40, (long)6252590444209977490L, (long)var1Fixall);
                    }
                }
                var18_12 = v37;
                try {
                    try {
                        if (var14_8 == null) break block45;
                        if (var18_12 == -1) break block46;
                    }
                    catch (NoWhenBranchMatchedException v41) {
                        throw ReflectionInterop.a("A", (Object)v41, (long)6252590444209977490L, (long)var1Fixall);
                    }
                    EntityUtil17.G(var18_12, 0, var9_5, null, false, (int)ElytraEngine.b("u", (int)15480, (long)(929458620822419793L ^ var1Fixall)), var10_6, null);
                }
                catch (NoWhenBranchMatchedException v42) {
                    throw ReflectionInterop.a("A", (Object)v42, (long)6252590444209977490L, (long)var1Fixall);
                }
            }
            this.F(var12_7);
        }
    }

    /*
     * Exception decompiling
     */
    private final int D(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    public final boolean a(long l10) {
        double d10;
        block8: {
            block9: {
                CallSite callSite;
                block6: {
                    long l11;
                    int n10;
                    int n11;
                    int n12;
                    block7: {
                        long l12 = l10 = b ^ l10;
                        long l13 = l12 ^ 0x63DA42778A60L;
                        n12 = (int)(l13 >>> 48);
                        n11 = (int)(l13 << 16 >>> 32);
                        n10 = (int)(l13 << 48 >>> 48);
                        l11 = l12 ^ 0x3C190F2CFD5L;
                        callSite = ReflectionInterop.a("A", (long)-3708306689869662679L, (long)l10);
                        try {
                            try {
                                double d11 = Mc.f(l11).getY() - 0.0;
                                d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                if (callSite == null) break block6;
                                if (d10 >= 0) break block7;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3708494439683743009L, (long)l10);
                            }
                            return false;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3708494439683743009L, (long)l10);
                        }
                    }
                    d10 = (double)Mc.i((char)n12, n11, (short)n10).getBlockCollisions((Entity)Mc.f(l11), Mc.f(l11).getBoundingBox().offset(0.0, -3.0, 0.0)).iterator().hasNext();
                }
                try {
                    if (callSite == null) break block8;
                    if (d10 != false) break block9;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3708494439683743009L, (long)l10);
                }
                d10 = 1.0;
                break block8;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    public final boolean C(int n10, short s10, short s11) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x30C3A8FC82D8L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 32);
        int n13 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x50D87A79C76DL;
        return Mc.i((char)n11, n12, (short)n13).getBlockState(BlockPos.ofFloored((double)Mc.f(l13).getX(), (double)(Mc.f(l13).getY() - 0.1), (double)Mc.f(l13).getZ())).getBlock() instanceof FluidBlock;
    }

    private static final void p() {
        long l10;
        long l11 = l10 = b ^ 0x62E775A3050EL;
        long l12 = l11 ^ 0x23626276822BL;
        long l13 = l11 ^ 0x65227E0F0BD6L;
        long l14 = l11 ^ 0x6DE845F62A48L;
        long l15 = l11 ^ 0x7EEB21D7529CL;
        long l16 = l11 ^ 0x15B7B21E2015L;
        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l13), ClientCommandC2SPacket.Mode.START_FALL_FLYING), l14);
        A.Y(l12);
        k = -1;
        Item item = Items.AIR;
        long cfr_ignored_0 = 0x68009590C6995CCEL ^ l10;
        Intrinsics.checkNotNullExpressionValue(item, "AIR");
        s = item;
        K = null;
        A.E(l15);
        A.F(l16);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ElytraEngine.b = KeyCombiner.a(1660974929693295565L, 6286623096623891022L, MethodHandles.lookup().lookupClass()).a(218250030366437L);
                        var20 = ElytraEngine.b ^ 136526380322967L;
                        ElytraEngine.e = new HashMap<K, V>(13);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[17];
                        var16_4 = 0;
                        var15_5 = "\u00b8\u00c6.#\u00dfy\u009d5\u00ec\u00ba\u00caW\u0090\u00bf^\u009d\u0010\u0098\u0080\u00f7\u000e]8O\u00d9\u00fe\u0012\u00f2\u00a3\u000f\u00ec\u00b9<8b4\u00a4U\u00ab\u008c\u00c7\u00fc\u001f\u00b6r\u00ae\u00afD{\u0087Zhv\u00c8^\u0017\u00c6=\u0002$mL\u009b\u00d9\u00fc\u00bfO\u00f9C\\\u0006Bit\u00e2@\u00b2\u001e2\u0097\u00df\u001d\u0007\u0099\u00ec\u00b8\u00d1\u00d0?68\u008a\u0097\u00c1\u00a9\u00a1\u00ddO\u0000\u00d10I\u00fb+$\n\t{P\u0084\u00f0\u0010SB\" z\u00ab\u00e8\u0005\u00b6k8\u00d8,Q\u000f\u009dv\u0005\u00e7\u0084h\u009f%\u00d9\u0018\u0080\u00c5\u0002\u0088\u00bc\u007f\u00b5j\u00a2w\u0090\u0082\u0082\u00d9\u00d1\u0087\u00f1e\u00c5c\u00ff\u00d8\u00df=\u0090;\n\u00ae\u00a6f\u00d4ZCm\u009b\u00811\u00c7v\u000baU]\u00c4\u0082S_]\u00f9\u008fj\u00027\u00c9,gm\u00c0\u00d3\u0089_\u0081\u00a9\u008a\u00e5\u00dd\u00ef\u00cf4\u00cd\u00c0\u008a\u008e\u0014Un\u0000\u00aa\u00f3rJ\u00b7?\u00e7\u000b<\u00ec\u00f4\u008a>|\u00da\u0007\u00deY=\u000bS\u00c8\u00e1\u0097\u00eb\u00a4\u0004\u00d6\t\u00cd\u001e\u00ddq\u00dfw\u00ec8\u00b2\u0000q\u00d2\u001c\u00ef$\u00a4iU8\u0086w\u00e7\u0003\u00d8\u009d\u00e8\u0083\u001d\u00bb2\u0006\u00df4\f\u00c9^\u00c2\u0088\u00c9\u00eej\u00cfcW\u00f1\u009fE\u0081\u0004\u0018O\u00d0\u009f\u00aa,\u00fap\u00b7<`[8\u00b0U\u00d9\u009c\u00a8`Ni9x\tZ0[vq\u008f\u00b2\u00eb\u00f4M\u00aeE\u009b\u00a8\u0001A(\u007f\u00ba\u00c2\u00ba\u0090\u0098\u00a4m\u00cc\u00det\u00c7\u001eAV\u00bc\u00a4\u00d8;\u0098\u00c5`\u00f8\u00e0^\u00ec7\u00f4q>\u00eb1\u00c50\u0087\u00ce\u00fe\u0001\u0013{\u00e2\u00b7\u0019\u001a\b^\u0005e\u0083\u00c2\u00c8\u00af\u00ee\u00cd\u00a8\u0081Ju\u00d2kpIn\u00b6\u00ac\u000b4/\u00aa\u009d\u00a2\u00ba\u00f2 \u00b9\u0096\u00c8\u00ca{\u00e2\u001ak\u0088Z=\u0002\u0084\u00e5\u00cc&\u00ce\u0006cOI\u00fd\u00f9\u00c0\u00e4d\u00d4F\u00d8\u0080XDr8<\u00d5#\u00fb\"\u00c1}\u00c5\u00d1\u00a3\u00ab+5,\u00d9n\u00fei\u00ff\u00caF\u00e5\u00c3\u00e97}\u00e5\u009c\u00a2\u00ea\u00dee\u00f3\u0005\u001b{\u0088c#[\u00b5\u0018\u0014\u00af\u00a9\u0001.\u00ee\u0005\u00b32\u0002`\u00ce\u00e8o\u0087\u00dao\u0096>\u001f&\u0083=\u00a0\u00c7\u009a\u0095F\u00c2!\u007f`\u0094\u0004\u00b7\b'\u00c1I\u00d5S\fz\u0012\u0091\u00a1\u00c1(\u0016\u001eQ\u00bf\u00f6\u00a5\u00c6\u00bc}\u001f\u00b2b\u0097\u0016_[\u001am\u000f\u0019_\u0010\u00f1\u00fc\u0095r\u00a0W\u00c7Mr\u00c8\u00bb\u00af\u0011Q\u008b\u00c9 \u00db\u00f7\u00bf\u0085]\u00e2g\u00ff.l\u00ca\u001d\u00c9ertY\u00ee\u00837\u00f0\u00ecd\u00fa\u0013\u00bc\u00d7\u00ad\u00ebU\u00aeb0\u0081\u00fd\u00d8\u00c9h\u009a\u0000\u00b0\u00bf\u0090\u00b0_:K\u00ab\u00aa<\u00dd:\u00cd\u00d1,\\\u00c2\u0016\u00eb\u0099A\u00c17C\u00e4\u00bf\u0004\u00b5\u00f4\u00db9$\u00f4C)\u0080\u00fb\u00d9n\u0018n\u0010:\u00f4\u0091DWg6\u00f6\u00026\u0019a\u00fc\u0015/\u00cc\u0010=\u0002\u00cdN6\u00f5\u0094kN\u0013V<\u001c\u00ff\u00e5\u00f6\u0018\u00daf\u00b4\u00deK\u00fa\u007f\u0086\u0002\u0087\u00a2Q\u0018\u00e5;g]\u0085+sM]tW";
                        var17_6 = "\u00b8\u00c6.#\u00dfy\u009d5\u00ec\u00ba\u00caW\u0090\u00bf^\u009d\u0010\u0098\u0080\u00f7\u000e]8O\u00d9\u00fe\u0012\u00f2\u00a3\u000f\u00ec\u00b9<8b4\u00a4U\u00ab\u008c\u00c7\u00fc\u001f\u00b6r\u00ae\u00afD{\u0087Zhv\u00c8^\u0017\u00c6=\u0002$mL\u009b\u00d9\u00fc\u00bfO\u00f9C\\\u0006Bit\u00e2@\u00b2\u001e2\u0097\u00df\u001d\u0007\u0099\u00ec\u00b8\u00d1\u00d0?68\u008a\u0097\u00c1\u00a9\u00a1\u00ddO\u0000\u00d10I\u00fb+$\n\t{P\u0084\u00f0\u0010SB\" z\u00ab\u00e8\u0005\u00b6k8\u00d8,Q\u000f\u009dv\u0005\u00e7\u0084h\u009f%\u00d9\u0018\u0080\u00c5\u0002\u0088\u00bc\u007f\u00b5j\u00a2w\u0090\u0082\u0082\u00d9\u00d1\u0087\u00f1e\u00c5c\u00ff\u00d8\u00df=\u0090;\n\u00ae\u00a6f\u00d4ZCm\u009b\u00811\u00c7v\u000baU]\u00c4\u0082S_]\u00f9\u008fj\u00027\u00c9,gm\u00c0\u00d3\u0089_\u0081\u00a9\u008a\u00e5\u00dd\u00ef\u00cf4\u00cd\u00c0\u008a\u008e\u0014Un\u0000\u00aa\u00f3rJ\u00b7?\u00e7\u000b<\u00ec\u00f4\u008a>|\u00da\u0007\u00deY=\u000bS\u00c8\u00e1\u0097\u00eb\u00a4\u0004\u00d6\t\u00cd\u001e\u00ddq\u00dfw\u00ec8\u00b2\u0000q\u00d2\u001c\u00ef$\u00a4iU8\u0086w\u00e7\u0003\u00d8\u009d\u00e8\u0083\u001d\u00bb2\u0006\u00df4\f\u00c9^\u00c2\u0088\u00c9\u00eej\u00cfcW\u00f1\u009fE\u0081\u0004\u0018O\u00d0\u009f\u00aa,\u00fap\u00b7<`[8\u00b0U\u00d9\u009c\u00a8`Ni9x\tZ0[vq\u008f\u00b2\u00eb\u00f4M\u00aeE\u009b\u00a8\u0001A(\u007f\u00ba\u00c2\u00ba\u0090\u0098\u00a4m\u00cc\u00det\u00c7\u001eAV\u00bc\u00a4\u00d8;\u0098\u00c5`\u00f8\u00e0^\u00ec7\u00f4q>\u00eb1\u00c50\u0087\u00ce\u00fe\u0001\u0013{\u00e2\u00b7\u0019\u001a\b^\u0005e\u0083\u00c2\u00c8\u00af\u00ee\u00cd\u00a8\u0081Ju\u00d2kpIn\u00b6\u00ac\u000b4/\u00aa\u009d\u00a2\u00ba\u00f2 \u00b9\u0096\u00c8\u00ca{\u00e2\u001ak\u0088Z=\u0002\u0084\u00e5\u00cc&\u00ce\u0006cOI\u00fd\u00f9\u00c0\u00e4d\u00d4F\u00d8\u0080XDr8<\u00d5#\u00fb\"\u00c1}\u00c5\u00d1\u00a3\u00ab+5,\u00d9n\u00fei\u00ff\u00caF\u00e5\u00c3\u00e97}\u00e5\u009c\u00a2\u00ea\u00dee\u00f3\u0005\u001b{\u0088c#[\u00b5\u0018\u0014\u00af\u00a9\u0001.\u00ee\u0005\u00b32\u0002`\u00ce\u00e8o\u0087\u00dao\u0096>\u001f&\u0083=\u00a0\u00c7\u009a\u0095F\u00c2!\u007f`\u0094\u0004\u00b7\b'\u00c1I\u00d5S\fz\u0012\u0091\u00a1\u00c1(\u0016\u001eQ\u00bf\u00f6\u00a5\u00c6\u00bc}\u001f\u00b2b\u0097\u0016_[\u001am\u000f\u0019_\u0010\u00f1\u00fc\u0095r\u00a0W\u00c7Mr\u00c8\u00bb\u00af\u0011Q\u008b\u00c9 \u00db\u00f7\u00bf\u0085]\u00e2g\u00ff.l\u00ca\u001d\u00c9ertY\u00ee\u00837\u00f0\u00ecd\u00fa\u0013\u00bc\u00d7\u00ad\u00ebU\u00aeb0\u0081\u00fd\u00d8\u00c9h\u009a\u0000\u00b0\u00bf\u0090\u00b0_:K\u00ab\u00aa<\u00dd:\u00cd\u00d1,\\\u00c2\u0016\u00eb\u0099A\u00c17C\u00e4\u00bf\u0004\u00b5\u00f4\u00db9$\u00f4C)\u0080\u00fb\u00d9n\u0018n\u0010:\u00f4\u0091DWg6\u00f6\u00026\u0019a\u00fc\u0015/\u00cc\u0010=\u0002\u00cdN6\u00f5\u0094kN\u0013V<\u001c\u00ff\u00e5\u00f6\u0018\u00daf\u00b4\u00deK\u00fa\u007f\u0086\u0002\u0087\u00a2Q\u0018\u00e5;g]\u0085+sM]tW".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ElytraEngine.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "I\u0091 \u0002\u0005]\u00f9\u00dc\u00b8\u000e\u00db\u001b4\u00ec\u00eegm\u00d5\u00a7\u00fc\u0098[\u009c\u0099(\u0005\u0013\u00ca\u008c5\u00cb,\u0093\u00d3Q\u0080i\u00cewE\u008f\u0003U<\u00a8L\u00ed\u00ef\u00cdFg\u00ab\u00bc|\u0002\u00bf\u00e6vU0\u0083\u0090l\u009f\u0094";
                            var17_6 = "I\u0091 \u0002\u0005]\u00f9\u00dc\u00b8\u000e\u00db\u001b4\u00ec\u00eegm\u00d5\u00a7\u00fc\u0098[\u009c\u0099(\u0005\u0013\u00ca\u008c5\u00cb,\u0093\u00d3Q\u0080i\u00cewE\u008f\u0003U<\u00a8L\u00ed\u00ef\u00cdFg\u00ab\u00bc|\u0002\u00bf\u00e6vU0\u0083\u0090l\u009f\u0094".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ElytraEngine.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ElytraEngine.c = var18_3;
                ElytraEngine.d = new String[17];
                ElytraEngine.i = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[12];
                var3_13 = 0;
                var4_14 = "\u0010\u00e6\"\u009dl\u0081;\u0093\u0003\u00813Z\u0096Z\u00cf\u00ec-X\u00bd\u00ca\u00ec5\u00bb),yJ\u0012\u009d\u0088\u00e4T\u00de*H\u000e/\u00b0\u00e0\u0086wc\u00c7\u00ae\u0007j\u00cb\u00fdxMx\\\u00c4\u00c9\u00b0\u001a~G\u0014IC\u00d1\u00a4\u0090g^\u0094\u00ab\u0086\u0004_\u00d5\u0083\u00cc\u00e1\u00a7T\u00a8\u00d6\u0001";
                var5_15 = "\u0010\u00e6\"\u009dl\u0081;\u0093\u0003\u00813Z\u0096Z\u00cf\u00ec-X\u00bd\u00ca\u00ec5\u00bb),yJ\u0012\u009d\u0088\u00e4T\u00de*H\u000e/\u00b0\u00e0\u0086wc\u00c7\u00ae\u0007j\u00cb\u00fdxMx\\\u00c4\u00c9\u00b0\u001a~G\u0014IC\u00d1\u00a4\u0090g^\u0094\u00ab\u0086\u0004_\u00d5\u0083\u00cc\u00e1\u00a7T\u00a8\u00d6\u0001".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00bc\u00fc\u009edl\u00e1,\u00fe5\u0010F\t\u0087\u00f0\n\u00c3";
                    var5_15 = "\u00bc\u00fc\u009edl\u00e1,\u00fe5\u0010F\t\u0087\u00f0\n\u00c3".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        ElytraEngine.f = var6_12;
        ElytraEngine.h = new Integer[12];
        ElytraEngine.A = new ElytraEngine();
        v15 = Items.AIR;
        198291053959891290L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v15, "AIR");
        ElytraEngine.Z = v15;
        v16 = Items.AIR;
        198291053959891290L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v16, "AIR");
        ElytraEngine.s = v16;
        ElytraEngine.W = -1;
        ElytraEngine.k = -1;
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x76D4;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraEngine", exception);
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
            ElytraEngine.d[n11] = ElytraEngine.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraEngine.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x12BA;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraEngine", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraEngine.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraEngine.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraEngine.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraEngine.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

