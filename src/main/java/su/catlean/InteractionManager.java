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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ShieldItem;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyBind;
import su.catlean.LambdaFn01;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.FileUtil;
import su.catlean.EnumHolder23;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.GuiMove;
import su.catlean.ChatMacro;
import su.catlean.mixins.accessors.MinecraftAccessor;
import su.catlean.SettingMacro;
import su.catlean.KeybindsWidget;
import su.catlean.KeyNames;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Internal34;
import su.catlean.Mc;
import su.catlean.ConfigParser;
import su.catlean.ItemMacro;
import su.catlean.SettingBase;
import su.catlean.IClientService;

public final class InteractionManager
implements IClientService {
    @NotNull
    public static final InteractionManager n;
    @Nullable
    private static Function0 J;
    private static int y;
    private static boolean j;
    @NotNull
    private static final Map D;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private InteractionManager() {
    }

    @NotNull
    public final List i(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x76BD5156F917L;
        return FileUtil.S.i().V(l11);
    }

    public final boolean Z(char a10, int a11, char a12, @NotNull Internal34 macro) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0xEE34594E33CL;
        Intrinsics.checkNotNullParameter(macro, (String)((Object)InteractionManager.a("u", (int)23611, (long)(0x312CB0C4B64B3C0L ^ l10))));
        return this.i(l11).add(macro);
    }

    public final boolean e(long a10, @NotNull Internal34 macro) {
        long l10 = (a10 = a ^ a10) ^ 0x6876569C3AD7L;
        Intrinsics.checkNotNullParameter(macro, (String)((Object)InteractionManager.a("u", (int)31636, (long)(0x11AF11861DD9CD8BL ^ a10))));
        return this.i(l10).remove(macro);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void m(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 6[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void P(InputEvent inputEvent) {
        int n10;
        Object object;
        int n11;
        Iterable iterable;
        boolean bl2;
        long l10;
        block31: {
            long l11;
            block30: {
                MinecraftClient minecraftClient;
                block29: {
                    int n12;
                    int n13;
                    int n14;
                    block28: {
                        long l12;
                        long l13 = l12 = a ^ 0x6ED8818FCDABL;
                        l11 = l13 ^ 0x5471BA7021C9L;
                        long l14 = l13 ^ 0x53EDC4AE00DBL;
                        n14 = (int)(l14 >>> 48);
                        n13 = (int)(l14 << 16 >>> 48);
                        n12 = (int)(l14 << 32 >>> 32);
                        l10 = l13 ^ 0x3C9AF6E0AC7EL;
                        bl2 = true;
                        try {
                            try {
                                try {
                                    if (inputEvent.getKey() == -1) return;
                                    minecraftClient = Mc.H((short)n14, (short)n13, n12);
                                    if (!bl2) break block28;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (minecraftClient.world == null) return;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            minecraftClient = Mc.H((short)n14, (short)n13, n12);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            if (!bl2) break block29;
                            if (minecraftClient.player == null) return;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        minecraftClient = Mc.H((short)n14, (short)n13, n12);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (minecraftClient.currentScreen == null && inputEvent.getAction() != InputEvent.Action.Hold) break block30;
                        return;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            iterable = this.i(l11);
            n11 = 0;
            Iterable iterable2 = iterable;
            Collection<Object> collection = new ArrayList();
            boolean bl3 = false;
            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                boolean bl4;
                block34: {
                    block33: {
                        block32: {
                            object = iterator2.next();
                            Internal34 s62 = (Internal34)object;
                            boolean bl5 = false;
                            try {
                                try {
                                    try {
                                        n10 = s62.f().y();
                                        if (!bl2) break block31;
                                        if (!bl2) break block32;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (n10 != inputEvent.getKey()) break block33;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bl4 = s62.X();
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            if (!bl2) break block34;
                            if (!bl4) break block33;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl4 = true;
                        break block34;
                    }
                    bl4 = false;
                }
                if (!bl4) continue;
                collection.add(object);
                if (bl2) continue;
                break;
            }
            iterable = (List)collection;
            n10 = 0;
        }
        n11 = n10;
        for (Collection<Object> collection : iterable) {
            boolean bl6;
            Internal34 s63;
            Object object2;
            block36: {
                block35: {
                    Internal34 s64 = (Internal34)((Object)collection);
                    boolean bl7 = false;
                    object = n;
                    boolean bl8 = false;
                    try {
                        try {
                            if (!bl2) return;
                            object2 = object;
                            s63 = s64;
                            if (inputEvent.getAction() != InputEvent.Action.Press) break block35;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl6 = true;
                        break block36;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                bl6 = false;
            }
            super.p(s63, l10, bl6);
            if (bl2) continue;
            return;
        }
    }

    private final void p(Internal34 s62, long l10, boolean bl2) {
        block23: {
            block24: {
                Object object;
                CallSite callSite;
                long l11;
                block25: {
                    Internal34 s63;
                    long l12;
                    block21: {
                        long l13 = l10 = a ^ l10;
                        long l14 = l13 ^ 0x1DF2EFF00CFCL;
                        l11 = l13 ^ 0x2DF3CA721237L;
                        l12 = l13 ^ 0xBDB69D96B04L;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)6939513252884087301L, (long)l10);
                        GuiMove.t.A(true);
                        callSite = callSite2;
                        s63 = s62;
                        try {
                            block22: {
                                try {
                                    try {
                                        try {
                                            object = s63 instanceof ChatMacro;
                                            if (callSite != false) break block21;
                                            if (!object) break block22;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (l10 < 0L) break block23;
                                        if (!bl2) break block24;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    this.G(l14, (ChatMacro)s62);
                                    if (l10 < 0L) break block23;
                                    if (callSite == false) break block24;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            object = s63 instanceof ItemMacro;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        block26: {
                            try {
                                try {
                                    try {
                                        if (l10 < 0L || callSite != false) break block25;
                                        if (!object) break block26;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (l10 <= 0L) break block23;
                                    if (!bl2) break block24;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                LambdaFn01.K(LambdaFn01.V, 0, (byte)InteractionManager.b("x", (int)10951, (long)(0x406B5CAFBC7921BCL ^ l10)), false, () -> InteractionManager.r(s62), 5, l12, null);
                                if (l10 <= 0L) break block23;
                                if (callSite == false) break block24;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        object = s63 instanceof SettingMacro;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    block27: {
                        try {
                            if (l10 > 0L) {
                                if (!object) break block27;
                                this.f((SettingMacro)s62, l11, bl2);
                                if (l10 <= 0L) break block23;
                                object = callSite;
                            }
                            if (!object) break block24;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    throw new NoWhenBranchMatchedException();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            GuiMove.t.A(false);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void G(long var1Fixall, ChatMacro var3_2) {
        block9: {
            block8: {
                var4_3 = (var1Fixall = InteractionManager.a ^ var1Fixall) ^ 88061178531978L;
                var6_4 = ReflectionInterop.a("A", (long)-3234876439103852208L, (long)var1Fixall);
                try {
                    try {
                        if (var6_4 != false) break block8;
                        if (StringsKt.startsWith$default(var3_2.k(), "/", false, WatermarkWidget, null)) {
                        }
                        ** GOTO lbl23
                    }
                    catch (NoWhenBranchMatchedException EnumHolder135) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Mc.f((long)var4_3).networkHandler.sendChatCommand(StringsKt.replaceFirst$default(var3_2.k(), "/", "", false, 4, null));
                }
                catch (NoWhenBranchMatchedException Proxy) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (var1Fixall <= 0L || var6_4 == false) break block9;
lbl23:
                // WatermarkWidget sources

                Mc.f((long)var4_3).networkHandler.sendChatMessage(var3_2.k());
            }
            catch (NoWhenBranchMatchedException ShaderManager) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void m(int var1Fixall, ItemMacro var2_2, int var3_3) {
        block61: {
            block62: {
                block60: {
                    block50: {
                        block51: {
                            block54: {
                                block56: {
                                    block59: {
                                        block58: {
                                            block57: {
                                                block55: {
                                                    block52: {
                                                        block53: {
                                                            EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var3_3 << 32 >>> 32) ^ InteractionManager.a;
                                                            Proxy = EnumHolder135 ^ 89482290897712L;
                                                            var6_5 = (int)(Proxy >>> 48);
                                                            var7_6 = (int)(Proxy << 16 >>> 32);
                                                            var8_7 = (int)(Proxy << 48 >>> 48);
                                                            var9_8 = EnumHolder135 ^ 15796709580353L;
                                                            var11_9 = EnumHolder135 ^ 105334308113189L;
                                                            var13_10 = EnumHolder135 ^ 54399698003589L;
                                                            var15_11 = EnumHolder135 ^ 56938747192895L;
                                                            ShaderManager = EnumHolder135 ^ 21901654201942L;
                                                            var17_12 = (int)(ShaderManager >>> 48);
                                                            var18_13 = (int)(ShaderManager << 16 >>> 48);
                                                            var19_14 = (int)(ShaderManager << 32 >>> 32);
                                                            var20_15 = EnumHolder135 ^ 98637561436248L;
                                                            Internal36 = EnumHolder135 ^ 129485393772506L;
                                                            var22_16 = (int)(Internal36 >>> 32);
                                                            var23_17 = (int)(Internal36 << 32 >>> 48);
                                                            var24_18 = (int)(Internal36 << 48 >>> 48);
                                                            var25_19 = EnumHolder135 ^ 38610989542813L;
                                                            var27_20 = EnumHolder135 ^ 27728554028638L;
                                                            var29_21 = EnumHolder135 ^ 126349760287167L;
                                                            var31_22 = EnumHolder135 ^ 60498685484298L;
                                                            var33_23 = EnumHolder135 ^ 100442934173823L;
                                                            ReflectionUtil156 = EnumHolder135 ^ 57674481702838L;
                                                            var35_24 = (int)(ReflectionUtil156 >>> 48);
                                                            var36_25 = (int)(ReflectionUtil156 << 16 >>> 32);
                                                            var37_26 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                            EnumHolder136 = EnumHolder135 ^ 91959082407823L;
                                                            var38_27 = (int)(EnumHolder136 >>> 32);
                                                            var39_28 = (int)(EnumHolder136 << 32 >>> 48);
                                                            var40_29 = (int)(EnumHolder136 << 48 >>> 48);
                                                            EnumHolder137 = EnumHolder135 ^ 77096802695723L;
                                                            var41_30 = (int)(EnumHolder137 >>> 48);
                                                            var42_31 = EnumHolder137 << 16 >>> 16;
                                                            var45_32 = this.l(var31_22, var2_2.K());
                                                            var44_33 = ReflectionInterop.a("A", (long)-1933696121600344560L, (long)var4_4);
                                                            if (var45_32 == null) break block61;
                                                            var47_34 = new Item[]{var45_32};
                                                            var46_35 = ItemUtil.I.b((Item[])var47_34, var9_8);
                                                            var48_36 = new Item[]{var45_32};
                                                            var47_34 = ItemUtil.I.Q(var22_16, (short)var23_17, var48_36, var24_18);
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    ReflectionUtil157 = var46_35.y();
                                                                                    RenderUtil08 = var44_33;
                                                                                    if (var1Fixall >= 0) {
                                                                                        if (RenderUtil08 == false) break block50;
                                                                                        if (!ReflectionUtil157) break block51;
                                                                                    }
                                                                                    ** GOTO lbl198
                                                                                }
                                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                v10 /* !! */  = var2_2.O();
                                                                                if (var3_3 <= 0 || var44_33 == false) break block52;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v11) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            if (var3_3 < 0) break block52;
                                                                            if (v10 /* !! */  != 0) {
                                                                            }
                                                                            ** GOTO lbl110
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v12) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        var46_35.t(var15_11);
                                                                        v10 /* !! */  = (short)var44_33;
                                                                        if (var1Fixall >= 0) {
                                                                            if (v10 /* !! */  == 0) break block53;
                                                                        }
                                                                        ** GOTO lbl107
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v13) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    if (var45_32 instanceof ShieldItem) break block54;
                                                                }
                                                                catch (NoWhenBranchMatchedException v14) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                LambdaFn01.K(LambdaFn01.V, ReflectionUtil69.l(new IntRange(1, WatermarkWidget), false, WatermarkWidget, null, var33_23), (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, K(), ()V)(), (int)InteractionManager.b("x", (int)11699, (long)(1688219437450830736L ^ var4_4)), var27_20, null);
                                                            }
                                                            catch (NoWhenBranchMatchedException v15) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        try {
                                                            v10 /* !! */  = (short)var44_33;
lbl107:
                                                            // WatermarkWidget sources

                                                            if (var3_3 <= 0) break block52;
                                                            if (v10 /* !! */  != 0) break block54;
lbl110:
                                                            // WatermarkWidget sources

                                                            ItemUtil.I.T(var25_19, var46_35.I());
                                                            v10 /* !! */  = var45_32 instanceof BlockItem;
                                                        }
                                                        catch (NoWhenBranchMatchedException v16) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        if (var3_3 > 0) {
                                                            if (v10 /* !! */  != 0) break block55;
                                                            v17 = EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var41_30, (int)InteractionManager.b("x", (int)14025, (long)(7921994072959596780L ^ var4_4)), var42_31, null);
                                                            break block56;
                                                        }
                                                        ** GOTO lbl132
                                                    }
                                                    catch (NoWhenBranchMatchedException v18) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v10 /* !! */  = (short)var17_12;
lbl132:
                                                        // WatermarkWidget sources

                                                        v19 = Mc.H((short)v10 /* !! */ , (short)((short)var18_13), (int)var19_14).crosshairTarget;
                                                        if (var3_3 < 0 || var44_33 == false) break block57;
                                                        if (v19 != null) {
                                                        }
                                                        ** GOTO lbl171
                                                    }
                                                    catch (NoWhenBranchMatchedException v20) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v19 = Mc.H((short)((short)var17_12), (short)((short)var18_13), (int)var19_14).crosshairTarget;
                                                }
                                                catch (NoWhenBranchMatchedException v21) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v22 = v19 instanceof BlockHitResult;
                                                    if (var3_3 <= 0 || var44_33 == false) break block58;
                                                    if (v22) {
                                                    }
                                                    ** GOTO lbl171
                                                }
                                                catch (NoWhenBranchMatchedException v23) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v24 = Mc.i((char)var6_5, var7_6, (short)var8_7);
                                                v25 = Mc.H((short)((short)var17_12), (short)((short)var18_13), (int)var19_14).crosshairTarget;
                                                Intrinsics.checkNotNull(v25, (String)InteractionManager.a("u", (int)19103, (long)(915242702207086865L ^ var4_4)));
                                                v22 = v24.isAir(((BlockHitResult)v25).getBlockPos());
                                            }
                                            catch (NoWhenBranchMatchedException v26) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        try {
                                            if (!v22) break block59;
lbl171:
                                            // 3 sources

                                            v17 = EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var41_30, (int)InteractionManager.b("x", (int)14025, (long)(7921994072959596780L ^ var4_4)), var42_31, null);
                                            break block56;
                                        }
                                        catch (NoWhenBranchMatchedException v27) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    v28 = Mc.r(var11_9);
                                    v29 = Mc.f(var13_10);
                                    v30 = Mc.H((short)((short)var17_12), (short)((short)var18_13), (int)var19_14).crosshairTarget;
                                    Intrinsics.checkNotNull(v30, (String)InteractionManager.a("u", (int)31097, (long)(7469428011413979901L ^ var4_4)));
                                    v31 = v28.interactBlock(v29, Hand.MAIN_HAND, (BlockHitResult)v30);
                                    v17 = v31;
                                    Intrinsics.checkNotNullExpressionValue(v31, (String)InteractionManager.a("u", (int)2211, (long)(2598523423764722475L ^ var4_4)));
                                }
                                Mc.f(var13_10).swingHand(Hand.MAIN_HAND);
                                ItemUtil.I.q(var29_21);
                            }
                            return;
                        }
                        ReflectionUtil157 = var47_34.y();
                    }
                    try {
                        try {
                            try {
                                if (var3_3 < 0) break block60;
                                RenderUtil08 = var44_33;
lbl198:
                                // WatermarkWidget sources

                                if (RenderUtil08 == false) break block60;
                                if (!ReflectionUtil157) break block61;
                            }
                            catch (NoWhenBranchMatchedException v32) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v33 /* !! */  = (Function0)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(su.catlean.ItemMacro su.catlean.SearchInvResult ), ()Lkotlin/Unit;)((ItemMacro)var2_2, (SearchInvResult)var47_34);
                            v34 = var44_33;
                            if (var1Fixall > 0) {
                                if (v34 == false) break block62;
                            }
                            ** GOTO lbl252
                        }
                        catch (NoWhenBranchMatchedException v35) {
                            throw new NoWhenBranchMatchedException();
                        }
                        InteractionManager.J = v33 /* !! */ ;
                        ReflectionUtil157 = GuiMove.t.Z(var20_15);
                    }
                    catch (NoWhenBranchMatchedException v36) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    block63: {
                        try {
                            try {
                                if (var1Fixall >= 0) {
                                    if (!ReflectionUtil157) break block63;
                                    ReflectionUtil157 = MovementEngine.v.Y(var38_27, (short)var39_28, (short)var40_29);
                                }
                                if (!ReflectionUtil157) break block63;
                            }
                            catch (NoWhenBranchMatchedException v37) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (GuiMove.t.A((char)var35_24, var36_25, var37_26) == EnumHolder23.LEGIT) break block61;
                        }
                        catch (NoWhenBranchMatchedException v38) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    v33 /* !! */  = InteractionManager.J;
                }
                catch (NoWhenBranchMatchedException v39) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                try {
                    v34 = var44_33;
lbl252:
                    // WatermarkWidget sources

                    if (v34 == false) ** GOTO lbl266
                    v40 = v33 /* !! */ ;
                    if (v33 /* !! */  == null) ** GOTO lbl266
                }
                catch (NoWhenBranchMatchedException v41) {
                    throw new NoWhenBranchMatchedException();
                }
                v33 /* !! */  = v40.invoke();
            }
            catch (NoWhenBranchMatchedException v42) {
                throw new NoWhenBranchMatchedException();
            }
lbl266:
            // 3 sources

            InteractionManager.J = null;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void f(SettingMacro var1Fixall, long var2_2, boolean var4_3) {
        block283: {
            block333: {
                block353: {
                    block354: {
                        block355: {
                            block352: {
                                block344: {
                                    block345: {
                                        block349: {
                                            block350: {
                                                block361: {
                                                    block348: {
                                                        block346: {
                                                            block347: {
                                                                block342: {
                                                                    block338: {
                                                                        block335: {
                                                                            block334: {
                                                                                block332: {
                                                                                    block315: {
                                                                                        block316: {
                                                                                            block328: {
                                                                                                block329: {
                                                                                                    block330: {
                                                                                                        block327: {
                                                                                                            block319: {
                                                                                                                block320: {
                                                                                                                    block324: {
                                                                                                                        block325: {
                                                                                                                            block360: {
                                                                                                                                block323: {
                                                                                                                                    block321: {
                                                                                                                                        block322: {
                                                                                                                                            block317: {
                                                                                                                                                block318: {
                                                                                                                                                    block297: {
                                                                                                                                                        block298: {
                                                                                                                                                            block359: {
                                                                                                                                                                block312: {
                                                                                                                                                                    block313: {
                                                                                                                                                                        block310: {
                                                                                                                                                                            block311: {
                                                                                                                                                                                block309: {
                                                                                                                                                                                    block301: {
                                                                                                                                                                                        block302: {
                                                                                                                                                                                            block306: {
                                                                                                                                                                                                block307: {
                                                                                                                                                                                                    block358: {
                                                                                                                                                                                                        block305: {
                                                                                                                                                                                                            block303: {
                                                                                                                                                                                                                block304: {
                                                                                                                                                                                                                    block299: {
                                                                                                                                                                                                                        block300: {
                                                                                                                                                                                                                            block279: {
                                                                                                                                                                                                                                block280: {
                                                                                                                                                                                                                                    block293: {
                                                                                                                                                                                                                                        block294: {
                                                                                                                                                                                                                                            block295: {
                                                                                                                                                                                                                                                block292: {
                                                                                                                                                                                                                                                    block284: {
                                                                                                                                                                                                                                                        block285: {
                                                                                                                                                                                                                                                            block289: {
                                                                                                                                                                                                                                                                block290: {
                                                                                                                                                                                                                                                                    block357: {
                                                                                                                                                                                                                                                                        block288: {
                                                                                                                                                                                                                                                                            block286: {
                                                                                                                                                                                                                                                                                block287: {
                                                                                                                                                                                                                                                                                    block281: {
                                                                                                                                                                                                                                                                                        block282: {
                                                                                                                                                                                                                                                                                            block278: {
                                                                                                                                                                                                                                                                                                block277: {
                                                                                                                                                                                                                                                                                                    EnumHolder135 = var2_2 = InteractionManager.a ^ var2_2;
                                                                                                                                                                                                                                                                                                    var5_4 = EnumHolder135 ^ 41930487373114L;
                                                                                                                                                                                                                                                                                                    Proxy = EnumHolder135 ^ 71521124643168L;
                                                                                                                                                                                                                                                                                                    var7_5 = (int)(Proxy >>> 48);
                                                                                                                                                                                                                                                                                                    var8_6 = (int)(Proxy << 16 >>> 32);
                                                                                                                                                                                                                                                                                                    var9_7 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                                                                                                                                                                    var13_8 = ConfigParser.w.r();
                                                                                                                                                                                                                                                                                                    var14_9 = false;
                                                                                                                                                                                                                                                                                                    var10_11 = ReflectionInterop.a("A", (long)-3607822071220349228L, (long)var2_2);
                                                                                                                                                                                                                                                                                                    var15_12 = var13_8.iterator();
                                                                                                                                                                                                                                                                                                    block164: while (var15_12.hasNext()) {
                                                                                                                                                                                                                                                                                                        ShaderManager = (Iterator<T>)var15_12.next();
                                                                                                                                                                                                                                                                                                        block165: while (true) {
                                                                                                                                                                                                                                                                                                            var16_21 = ShaderManager;
                                                                                                                                                                                                                                                                                                            Internal36 = var16_21;
                                                                                                                                                                                                                                                                                                            do {
                                                                                                                                                                                                                                                                                                                var17_28 = (?[])Internal36;
                                                                                                                                                                                                                                                                                                                var18_29 = false;
                                                                                                                                                                                                                                                                                                                if (!Intrinsics.areEqual(var17_28.D(), var1Fixall.m())) continue block164;
                                                                                                                                                                                                                                                                                                                ShaderManager = var16_21;
                                                                                                                                                                                                                                                                                                                if (var2_2 <= 0L) continue block165;
                                                                                                                                                                                                                                                                                                            } while (var10_11 == false);
                                                                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        break block277;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    ShaderManager = null;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                                    if ((ModuleBase)ShaderManager == null) {
                                                                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                var11_41 = EnumHolder136;
                                                                                                                                                                                                                                                                                                var14_10 = var11_41.B();
                                                                                                                                                                                                                                                                                                var15_13 = false;
                                                                                                                                                                                                                                                                                                var16_21 = var14_10.iterator();
                                                                                                                                                                                                                                                                                                block167: while (var16_21.hasNext()) {
                                                                                                                                                                                                                                                                                                    EnumHolder137 = (?[])var16_21.next();
                                                                                                                                                                                                                                                                                                    block168: while (true) {
                                                                                                                                                                                                                                                                                                        var17_28 = EnumHolder137;
                                                                                                                                                                                                                                                                                                        ReflectionUtil157 = var17_28;
                                                                                                                                                                                                                                                                                                        do {
                                                                                                                                                                                                                                                                                                            var18_30 = (SettingBase)ReflectionUtil157;
                                                                                                                                                                                                                                                                                                            var19_42 = 0;
                                                                                                                                                                                                                                                                                                            if (!Intrinsics.areEqual(var18_30.M(), var1Fixall.B())) continue block167;
                                                                                                                                                                                                                                                                                                            EnumHolder137 = var17_28;
                                                                                                                                                                                                                                                                                                            if (var2_2 <= 0L) continue block168;
                                                                                                                                                                                                                                                                                                        } while (var10_11 == false);
                                                                                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    break block278;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                EnumHolder137 = null;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                                if ((SettingBase)EnumHolder137 == null) {
                                                                                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            var12_51 = ItemUtil10;
                                                                                                                                                                                                                                                                                            var13_8 = var12_51.B();
                                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                                                            v10 = var13_8 instanceof Integer;
                                                                                                                                                                                                                                                                                                            v11 = var10_11;
                                                                                                                                                                                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                                                                                                                                                                                if (v11 == false) break block279;
                                                                                                                                                                                                                                                                                                                if (!v10) break block280;
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                            ** GOTO lbl320
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v12) {
                                                                                                                                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        v13 = var12_51;
                                                                                                                                                                                                                                                                                                        if (var10_11 == false) break block281;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v14) {
                                                                                                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    if (!(v13 instanceof SettingBase)) break block282;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v15) {
                                                                                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                v13 = var12_51;
                                                                                                                                                                                                                                                                                                break block281;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v16) {
                                                                                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        v13 = null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    var14_10 = v13;
                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                                        if (var2_2 >= 0L && var14_10 == null) break block283;
                                                                                                                                                                                                                                                                                                        v17 = var1Fixall.j();
                                                                                                                                                                                                                                                                                                        v18 /* !! */  = var10_11;
                                                                                                                                                                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                                                                                                                                                                            if (v18 /* !! */  == false) break block284;
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        ** GOTO lbl220
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v19) {
                                                                                                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    if (v17 == 0) break block285;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v20) {
                                                                                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                v21 /* !! */  = var4_3;
                                                                                                                                                                                                                                                                                                if (var2_2 < 0L) break block286;
                                                                                                                                                                                                                                                                                                if (var10_11 == false) break block287;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v22) {
                                                                                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            if (!v21 /* !! */ ) break block288;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v23) {
                                                                                                                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        var14_10.v(Integer.parseInt(var1Fixall.h()));
                                                                                                                                                                                                                                                                                        KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)2464, (long)(8420391726283266793L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4613, (long)(7214830783150240998L ^ var2_2)), null));
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v24) {
                                                                                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (var2_2 < 0L) break block357;
                                                                                                                                                                                                                                                                                v21 /* !! */  = var10_11;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            if (v21 /* !! */ ) break block283;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        var14_10.v(Integer.parseInt(var1Fixall.a()));
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    var15_14 = KeybindsWidget.R.i();
                                                                                                                                                                                                                                                                    var16_22 = false;
                                                                                                                                                                                                                                                                    var17_28 = var15_14;
                                                                                                                                                                                                                                                                    var18_31 = new ArrayList<E>();
                                                                                                                                                                                                                                                                    var19_42 = 0;
                                                                                                                                                                                                                                                                    var20_52 = var17_28.iterator();
                                                                                                                                                                                                                                                                    while (var20_52.hasNext()) {
                                                                                                                                                                                                                                                                        block291: {
                                                                                                                                                                                                                                                                            var21_67 = var20_52.next();
                                                                                                                                                                                                                                                                            var22_77 = (KeyBind)var21_67;
                                                                                                                                                                                                                                                                            var23_86 = false;
                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                    if (var2_2 <= 0L) break block289;
                                                                                                                                                                                                                                                                                    v25 = Intrinsics.areEqual(var22_77.E(), var1Fixall.L());
                                                                                                                                                                                                                                                                                    if (var10_11 == false) break block290;
                                                                                                                                                                                                                                                                                    if (var10_11 == false) break block291;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v26) {
                                                                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (!v25) continue;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v27) {
                                                                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            var18_31.add(var21_67);
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        if (var10_11 != false) continue;
                                                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    var15_14 = (List)var18_31;
                                                                                                                                                                                                                                                                    if (var2_2 <= 0L) break block289;
                                                                                                                                                                                                                                                                    v25 = false;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                var16_22 = v25;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            block171: for (Collection<T> var18_31 : var15_14) {
                                                                                                                                                                                                                                                                var19_43 = (KeyBind)var18_31;
                                                                                                                                                                                                                                                                var20_53 = false;
                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                    var19_43.t(true);
                                                                                                                                                                                                                                                                    do {
                                                                                                                                                                                                                                                                        v28 = var10_11;
                                                                                                                                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                                                                                                                                            if (v28 == false) break block283;
                                                                                                                                                                                                                                                                            v28 = var10_11;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        if (v28 != false) continue block171;
                                                                                                                                                                                                                                                                    } while (var2_2 < 0L);
                                                                                                                                                                                                                                                                    break block283;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v29) {
                                                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            break block283;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        v17 = var4_3;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                            v18 /* !! */  = var10_11;
lbl220:
                                                                                                                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                                                                                                                                if (v18 /* !! */  == false) break block292;
                                                                                                                                                                                                                                                                if (v17 == 0) break block283;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            ** GOTO lbl238
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v30) {
                                                                                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        v17 = ((Number)var14_10.B()).intValue();
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v31) {
                                                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    v18 /* !! */  = var10_11;
lbl238:
                                                                                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                                                                                    if (var2_2 >= 0L) {
                                                                                                                                                                                                                                                        if (v18 /* !! */  == false) break block283;
                                                                                                                                                                                                                                                        v18 /* !! */  = (CallSite)Integer.parseInt(var1Fixall.h());
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    if (v17 != v18 /* !! */ ) break block293;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v32) {
                                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                var14_10.v(Integer.parseInt(var1Fixall.a()));
                                                                                                                                                                                                                                                var15_15 = KeybindsWidget.R.i();
                                                                                                                                                                                                                                                var16_23 = false;
                                                                                                                                                                                                                                                var17_28 = var15_15;
                                                                                                                                                                                                                                                var18_32 = new ArrayList<E>();
                                                                                                                                                                                                                                                var19_42 = 0;
                                                                                                                                                                                                                                                var20_54 = var17_28.iterator();
                                                                                                                                                                                                                                                while (var20_54.hasNext()) {
                                                                                                                                                                                                                                                    block296: {
                                                                                                                                                                                                                                                        var21_68 = var20_54.next();
                                                                                                                                                                                                                                                        var22_78 = (KeyBind)var21_68;
                                                                                                                                                                                                                                                        var23_87 = false;
                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                if (var2_2 < 0L) break block294;
                                                                                                                                                                                                                                                                v33 = Intrinsics.areEqual(var22_78.E(), var1Fixall.L());
                                                                                                                                                                                                                                                                if (var10_11 == false) break block295;
                                                                                                                                                                                                                                                                if (var10_11 == false) break block296;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v34) {
                                                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            if (!v33) continue;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v35) {
                                                                                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        var18_32.add(var21_68);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    if (var10_11 != false) continue;
                                                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                var15_15 = (List)var18_32;
                                                                                                                                                                                                                                                if (var2_2 <= 0L) break block294;
                                                                                                                                                                                                                                                v33 = false;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            var16_23 = v33;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        block174: for (Collection<T> var18_32 : var15_15) {
                                                                                                                                                                                                                                            var19_44 = (KeyBind)var18_32;
                                                                                                                                                                                                                                            var20_55 = false;
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                var19_44.t(true);
                                                                                                                                                                                                                                                do {
                                                                                                                                                                                                                                                    v36 = var10_11;
                                                                                                                                                                                                                                                    if (var2_2 >= 0L) {
                                                                                                                                                                                                                                                        if (v36 == false) break block283;
                                                                                                                                                                                                                                                        v36 = var10_11;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    if (v36 != false) continue block174;
                                                                                                                                                                                                                                                } while (var2_2 < 0L);
                                                                                                                                                                                                                                                break block283;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v37) {
                                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        break block283;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    var14_10.v(Integer.parseInt(var1Fixall.h()));
                                                                                                                                                                                                                                    v17 = (int)KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                                                                                                                                                                                                                                    break block283;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                v10 = var13_8 instanceof Float;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            v11 = var10_11;
lbl320:
                                                                                                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                                                                                                                if (v11 == false) break block297;
                                                                                                                                                                                                                                                if (!v10) break block298;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            ** GOTO lbl575
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v38) {
                                                                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        v39 = var12_51;
                                                                                                                                                                                                                                        if (var10_11 == false) break block299;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v40) {
                                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    if (!(v39 instanceof SettingBase)) break block300;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v41) {
                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                v39 = var12_51;
                                                                                                                                                                                                                                break block299;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v42) {
                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        v39 = null;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    var14_10 = v39;
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        if (var2_2 > 0L && var14_10 == null) break block283;
                                                                                                                                                                                                                                        v43 = var1Fixall.j();
                                                                                                                                                                                                                                        v44 = var10_11;
                                                                                                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                                                                                                            if (v44 == false) break block301;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        ** GOTO lbl469
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v45) {
                                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    if (!v43) break block302;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v46) {
                                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                v47 /* !! */  = var4_3;
                                                                                                                                                                                                                                if (var2_2 <= 0L) break block303;
                                                                                                                                                                                                                                if (var10_11 == false) break block304;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v48) {
                                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            if (!v47 /* !! */ ) break block305;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v49) {
                                                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        var14_10.v(Float.valueOf(Float.parseFloat(var1Fixall.h())));
                                                                                                                                                                                                                        KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v50) {
                                                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (var2_2 < 0L) break block358;
                                                                                                                                                                                                                v47 /* !! */  = var10_11;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (v47 /* !! */ ) break block283;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        var14_10.v(Float.valueOf(Float.parseFloat(var1Fixall.a())));
                                                                                                                                                                                                    }
                                                                                                                                                                                                    var15_16 = KeybindsWidget.R.i();
                                                                                                                                                                                                    var16_24 = false;
                                                                                                                                                                                                    var17_28 = var15_16;
                                                                                                                                                                                                    var18_33 = new ArrayList<E>();
                                                                                                                                                                                                    var19_42 = 0;
                                                                                                                                                                                                    var20_56 = var17_28.iterator();
                                                                                                                                                                                                    while (var20_56.hasNext()) {
                                                                                                                                                                                                        block308: {
                                                                                                                                                                                                            var21_69 = var20_56.next();
                                                                                                                                                                                                            var22_79 = (KeyBind)var21_69;
                                                                                                                                                                                                            var23_88 = false;
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    if (var2_2 <= 0L) break block306;
                                                                                                                                                                                                                    v51 = Intrinsics.areEqual(var22_79.E(), var1Fixall.L());
                                                                                                                                                                                                                    if (var10_11 == false) break block307;
                                                                                                                                                                                                                    if (var10_11 == false) break block308;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NoWhenBranchMatchedException v52) {
                                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (!v51) continue;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v53) {
                                                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            var18_33.add(var21_69);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (var10_11 != false) continue;
                                                                                                                                                                                                        break;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    var15_16 = (List)var18_33;
                                                                                                                                                                                                    if (var2_2 < 0L) break block306;
                                                                                                                                                                                                    v51 = false;
                                                                                                                                                                                                }
                                                                                                                                                                                                var16_24 = v51;
                                                                                                                                                                                            }
                                                                                                                                                                                            block177: for (Collection<T> var18_33 : var15_16) {
                                                                                                                                                                                                var19_45 = (KeyBind)var18_33;
                                                                                                                                                                                                var20_57 = false;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    var19_45.t(true);
                                                                                                                                                                                                    do {
                                                                                                                                                                                                        v54 = var10_11;
                                                                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                                                                            if (v54 == false) break block283;
                                                                                                                                                                                                            v54 = var10_11;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (v54 != false) continue block177;
                                                                                                                                                                                                    } while (var2_2 <= 0L);
                                                                                                                                                                                                    break block283;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NoWhenBranchMatchedException v55) {
                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            break block283;
                                                                                                                                                                                        }
                                                                                                                                                                                        v43 = var4_3;
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            v44 = var10_11;
lbl469:
                                                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                                                                if (v44 == false) break block309;
                                                                                                                                                                                                if (!v43) break block283;
                                                                                                                                                                                            }
                                                                                                                                                                                            ** GOTO lbl488
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NoWhenBranchMatchedException v56) {
                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                        }
                                                                                                                                                                                        cfr_temp_0 = ((Number)var14_10.B()).floatValue() - Float.parseFloat(var1Fixall.h());
                                                                                                                                                                                        v43 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NoWhenBranchMatchedException v57) {
                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    v44 = var10_11;
lbl488:
                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                    if (v44 == false) break block310;
                                                                                                                                                                                    if (v43) break block311;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException v58) {
                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                }
                                                                                                                                                                                v43 = true;
                                                                                                                                                                                break block310;
                                                                                                                                                                            }
                                                                                                                                                                            v43 = false;
                                                                                                                                                                        }
                                                                                                                                                                        if (!v43) break block359;
                                                                                                                                                                        var14_10.v(Float.valueOf(Float.parseFloat(var1Fixall.a())));
                                                                                                                                                                        var15_17 = KeybindsWidget.R.i();
                                                                                                                                                                        var16_25 = false;
                                                                                                                                                                        var17_28 = var15_17;
                                                                                                                                                                        var18_34 = new ArrayList<E>();
                                                                                                                                                                        var19_42 = 0;
                                                                                                                                                                        var20_58 = var17_28.iterator();
                                                                                                                                                                        while (var20_58.hasNext()) {
                                                                                                                                                                            block314: {
                                                                                                                                                                                var21_70 = var20_58.next();
                                                                                                                                                                                var22_80 = (KeyBind)var21_70;
                                                                                                                                                                                var23_89 = false;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var2_2 < 0L) break block312;
                                                                                                                                                                                        v59 = Intrinsics.areEqual(var22_80.E(), var1Fixall.L());
                                                                                                                                                                                        if (var10_11 == false) break block313;
                                                                                                                                                                                        if (var10_11 == false) break block314;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NoWhenBranchMatchedException v60) {
                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!v59) continue;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException v61) {
                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                }
                                                                                                                                                                                var18_34.add(var21_70);
                                                                                                                                                                            }
                                                                                                                                                                            if (var10_11 != false) continue;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                        var15_17 = (List)var18_34;
                                                                                                                                                                        if (var2_2 <= 0L) break block312;
                                                                                                                                                                        v59 = false;
                                                                                                                                                                    }
                                                                                                                                                                    var16_25 = v59;
                                                                                                                                                                }
                                                                                                                                                                block180: for (Collection<T> var18_34 : var15_17) {
                                                                                                                                                                    var19_46 = (KeyBind)var18_34;
                                                                                                                                                                    var20_59 = false;
                                                                                                                                                                    try {
                                                                                                                                                                        var19_46.t(true);
                                                                                                                                                                        do {
                                                                                                                                                                            v62 = var10_11;
                                                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                                                if (v62 == false) break block283;
                                                                                                                                                                                v62 = var10_11;
                                                                                                                                                                            }
                                                                                                                                                                            if (v62 != false) continue block180;
                                                                                                                                                                        } while (var2_2 < 0L);
                                                                                                                                                                        break block283;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NoWhenBranchMatchedException v63) {
                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                break block283;
                                                                                                                                                            }
                                                                                                                                                            var14_10.v(Float.valueOf(Float.parseFloat(var1Fixall.h())));
                                                                                                                                                            KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                                                                                                                                                            break block283;
                                                                                                                                                        }
                                                                                                                                                        v10 = var13_8 instanceof Boolean;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v11 = var10_11;
lbl575:
                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                    if (var2_2 >= 0L) {
                                                                                                                                                                        if (v11 == false) break block315;
                                                                                                                                                                        if (!v10) break block316;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl823
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v64) {
                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                }
                                                                                                                                                                v65 = var12_51;
                                                                                                                                                                if (var10_11 == false) break block317;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v66) {
                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                            }
                                                                                                                                                            if (!(v65 instanceof SettingBase)) break block318;
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v67) {
                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                        }
                                                                                                                                                        v65 = var12_51;
                                                                                                                                                        break block317;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v68) {
                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v65 = null;
                                                                                                                                            }
                                                                                                                                            var14_10 = v65;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                if (var2_2 > 0L && var14_10 == null) break block283;
                                                                                                                                                                v69 = var1Fixall.j();
                                                                                                                                                                v70 /* !! */  = var10_11;
                                                                                                                                                                if (var2_2 >= 0L) {
                                                                                                                                                                    if (v70 /* !! */  == false) break block319;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl724
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v71) {
                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                            }
                                                                                                                                                            if (!v69) break block320;
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v72) {
                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                        }
                                                                                                                                                        v73 /* !! */  = var4_3;
                                                                                                                                                        if (var2_2 <= 0L) break block321;
                                                                                                                                                        if (var10_11 == false) break block322;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v74) {
                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                    }
                                                                                                                                                    if (!v73 /* !! */ ) break block323;
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v75) {
                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                }
                                                                                                                                                var14_10.v(Boolean.parseBoolean(var1Fixall.h()));
                                                                                                                                                KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v76) {
                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        if (var2_2 < 0L) break block360;
                                                                                                                                        v73 /* !! */  = var10_11;
                                                                                                                                    }
                                                                                                                                    if (v73 /* !! */ ) break block283;
                                                                                                                                }
                                                                                                                                var14_10.v(Boolean.parseBoolean(var1Fixall.a()));
                                                                                                                            }
                                                                                                                            var15_18 = KeybindsWidget.R.i();
                                                                                                                            var16_26 = false;
                                                                                                                            var17_28 = var15_18;
                                                                                                                            var18_35 = new ArrayList<E>();
                                                                                                                            var19_42 = 0;
                                                                                                                            var20_60 = var17_28.iterator();
                                                                                                                            while (var20_60.hasNext()) {
                                                                                                                                block326: {
                                                                                                                                    var21_71 = var20_60.next();
                                                                                                                                    var22_81 = (KeyBind)var21_71;
                                                                                                                                    var23_90 = false;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            if (var2_2 < 0L) break block324;
                                                                                                                                            v77 = Intrinsics.areEqual(var22_81.E(), var1Fixall.L());
                                                                                                                                            if (var10_11 == false) break block325;
                                                                                                                                            if (var10_11 == false) break block326;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v78) {
                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                        }
                                                                                                                                        if (!v77) continue;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v79) {
                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                    }
                                                                                                                                    var18_35.add(var21_71);
                                                                                                                                }
                                                                                                                                if (var10_11 != false) continue;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            var15_18 = (List)var18_35;
                                                                                                                            if (var2_2 < 0L) break block324;
                                                                                                                            v77 = false;
                                                                                                                        }
                                                                                                                        var16_26 = v77;
                                                                                                                    }
                                                                                                                    block183: for (Collection<T> var18_35 : var15_18) {
                                                                                                                        var19_47 = (KeyBind)var18_35;
                                                                                                                        var20_61 = false;
                                                                                                                        try {
                                                                                                                            var19_47.t(true);
                                                                                                                            do {
                                                                                                                                v80 = var10_11;
                                                                                                                                if (var2_2 > 0L) {
                                                                                                                                    if (v80 == false) break block283;
                                                                                                                                    v80 = var10_11;
                                                                                                                                }
                                                                                                                                if (v80 != false) continue block183;
                                                                                                                            } while (var2_2 <= 0L);
                                                                                                                            break block283;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v81) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    break block283;
                                                                                                                }
                                                                                                                v69 = var4_3;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v70 /* !! */  = var10_11;
lbl724:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (var2_2 >= 0L) {
                                                                                                                        if (v70 /* !! */  == false) break block327;
                                                                                                                        if (!v69) break block283;
                                                                                                                    }
                                                                                                                    ** GOTO lbl742
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v82) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                                v69 = (Boolean)var14_10.B();
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v83) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            v70 /* !! */  = var10_11;
lbl742:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (var2_2 >= 0L) {
                                                                                                                if (v70 /* !! */  == false) break block283;
                                                                                                                v70 /* !! */  = (CallSite)Boolean.parseBoolean(var1Fixall.h());
                                                                                                            }
                                                                                                            if (v69 != v70 /* !! */ ) break block328;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v84) {
                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                        }
                                                                                                        var14_10.v(Boolean.parseBoolean(var1Fixall.a()));
                                                                                                        var15_19 = KeybindsWidget.R.i();
                                                                                                        var16_27 = false;
                                                                                                        var17_28 = var15_19;
                                                                                                        var18_36 = new ArrayList<E>();
                                                                                                        var19_42 = 0;
                                                                                                        var20_62 = var17_28.iterator();
                                                                                                        while (var20_62.hasNext()) {
                                                                                                            block331: {
                                                                                                                var21_72 = var20_62.next();
                                                                                                                var22_82 = (KeyBind)var21_72;
                                                                                                                var23_91 = false;
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (var2_2 < 0L) break block329;
                                                                                                                        v85 = Intrinsics.areEqual(var22_82.E(), var1Fixall.L());
                                                                                                                        if (var10_11 == false) break block330;
                                                                                                                        if (var10_11 == false) break block331;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v86) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    if (!v85) continue;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v87) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                                var18_36.add(var21_72);
                                                                                                            }
                                                                                                            if (var10_11 != false) continue;
                                                                                                            break;
                                                                                                        }
                                                                                                        var15_19 = (List)var18_36;
                                                                                                        if (var2_2 < 0L) break block329;
                                                                                                        v85 = false;
                                                                                                    }
                                                                                                    var16_27 = v85;
                                                                                                }
                                                                                                block186: for (Collection<T> var18_36 : var15_19) {
                                                                                                    var19_48 = (KeyBind)var18_36;
                                                                                                    var20_63 = false;
                                                                                                    try {
                                                                                                        var19_48.t(true);
                                                                                                        do {
                                                                                                            v88 = var10_11;
                                                                                                            if (var2_2 > 0L) {
                                                                                                                if (v88 == false) break block283;
                                                                                                                v88 = var10_11;
                                                                                                            }
                                                                                                            if (v88 != false) continue block186;
                                                                                                        } while (var2_2 < 0L);
                                                                                                        break block283;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v89) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                }
                                                                                                break block283;
                                                                                            }
                                                                                            var14_10.v(Boolean.parseBoolean(var1Fixall.h()));
                                                                                            v69 = KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                                                                                            break block283;
                                                                                        }
                                                                                        v10 = var13_8 instanceof Enum;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v11 = var10_11;
lbl823:
                                                                                                // WatermarkWidget sources

                                                                                                if (v11 == false) break block332;
                                                                                                if (!v10) break block333;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v90) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            v91 = var12_51;
                                                                                            if (var10_11 == false) break block334;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v92) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                        v10 = v91 instanceof SettingBase;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v93) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                }
                                                                                v91 = v10 != false ? var12_51 : null;
                                                                            }
                                                                            var14_10 = v91;
                                                                            try {
                                                                                try {
                                                                                    v94 = var14_10;
                                                                                    if (var10_11 == false) break block335;
                                                                                    if (v94 == null) break block283;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v95) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                v94 = var14_10.B();
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v96) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                        }
                                                                        v97 = v94.getClass().getEnumConstants();
                                                                        Intrinsics.checkNotNullExpressionValue(v97, (String)InteractionManager.a("u", (int)647, (long)(2554471603237360074L ^ var2_2)));
                                                                        var17_28 = v97;
                                                                        var18_37 = false;
                                                                        var19_42 = 0;
                                                                        var20_64 = ((?[])var17_28).length;
                                                                        while (var19_42 < var20_64) {
                                                                            block336: {
                                                                                block337: {
                                                                                    block339: {
                                                                                        var21_73 = var17_28[var19_42];
                                                                                        var22_83 = (Enum)var21_73;
                                                                                        var23_92 = false;
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v98 = var10_11;
                                                                                                    if (var2_2 <= 0L) break block336;
                                                                                                    if (v98 == false) break block337;
                                                                                                    v99 /* !! */  = var22_83.name();
                                                                                                    if (var2_2 < 0L || var10_11 == false) break block338;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v100) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                if (!StringsKt.equals(v99 /* !! */ , StringsKt.replace$default(var1Fixall.h(), " ", "_", false, 4, null), true)) break block339;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v101) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            v99 /* !! */  = var21_73;
                                                                                            break block338;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v102) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                    }
                                                                                    ++var19_42;
                                                                                }
                                                                                v98 = var10_11;
                                                                            }
                                                                            if (v98 != false) continue;
                                                                        }
                                                                        if (var2_2 < 0L) break block283;
                                                                        v99 /* !! */  = null;
                                                                    }
                                                                    try {
                                                                        if ((Enum)v99 /* !! */  == null) {
                                                                            return;
                                                                        }
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v103) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    var15_20 = v104;
                                                                    v105 = var14_10.B().getClass().getEnumConstants();
                                                                    Intrinsics.checkNotNullExpressionValue(v105, (String)InteractionManager.a("u", (int)25507, (long)(9020356493492187365L ^ var2_2)));
                                                                    var18_38 = v105;
                                                                    var19_42 = 0;
                                                                    var20_64 = 0;
                                                                    var21_74 = var18_38.length;
                                                                    while (var20_64 < var21_74) {
                                                                        block340: {
                                                                            block341: {
                                                                                block343: {
                                                                                    var22_83 = var18_38[var20_64];
                                                                                    var23_93 = var22_83;
                                                                                    var24_96 = false;
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v106 = var10_11;
                                                                                                if (var2_2 <= 0L) break block340;
                                                                                                if (v106 == false) break block341;
                                                                                                v107 = var23_93.name();
                                                                                                if (var2_2 < 0L || var10_11 == false) break block342;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v108) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            if (!StringsKt.equals((String)v107, StringsKt.replace$default(var1Fixall.a(), " ", "_", false, 4, null), true)) break block343;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v109) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                        v107 = var22_83;
                                                                                        break block342;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v110) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                }
                                                                                ++var20_64;
                                                                            }
                                                                            v106 = var10_11;
                                                                        }
                                                                        if (v106 != false) continue;
                                                                    }
                                                                    if (var2_2 < 0L) break block283;
                                                                    v107 = null;
                                                                }
                                                                try {
                                                                    if ((Enum)v107 == null) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (NoWhenBranchMatchedException v111) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                var16_21 = v112;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v113 = var1Fixall.j();
                                                                                v114 = var10_11;
                                                                                if (var2_2 > 0L) {
                                                                                    if (v114 == false) break block344;
                                                                                    if (!v113) break block345;
                                                                                }
                                                                                ** GOTO lbl1082
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v115) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            v116 /* !! */  = var4_3;
                                                                            if (var2_2 <= 0L) break block346;
                                                                            if (var10_11 == false) break block347;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v117) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        if (!v116 /* !! */ ) break block348;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v118) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    var14_10.v(var15_20);
                                                                    KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                                                                }
                                                                catch (NoWhenBranchMatchedException v119) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            if (var2_2 <= 0L) break block361;
                                                            v116 /* !! */  = var10_11;
                                                        }
                                                        if (v116 /* !! */ ) break block283;
                                                    }
                                                    var14_10.v(var16_21);
                                                }
                                                var17_28 = KeybindsWidget.R.i();
                                                var18_39 = false;
                                                var19_49 = var17_28;
                                                var20_65 = new ArrayList<E>();
                                                var21_74 = 0;
                                                var22_83 = var19_49.iterator();
                                                while (var22_83.hasNext()) {
                                                    block351: {
                                                        var23_94 = var22_83.next();
                                                        var24_97 = (KeyBind)var23_94;
                                                        var25_99 = false;
                                                        try {
                                                            try {
                                                                if (var2_2 <= 0L) break block349;
                                                                v120 = Intrinsics.areEqual(var24_97.E(), var1Fixall.L());
                                                                if (var10_11 == false) break block350;
                                                                if (var10_11 == false) break block351;
                                                            }
                                                            catch (NoWhenBranchMatchedException v121) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (!v120) continue;
                                                        }
                                                        catch (NoWhenBranchMatchedException v122) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        var20_65.add(var23_94);
                                                    }
                                                    if (var10_11 != false) continue;
                                                    break;
                                                }
                                                var17_28 = (List)var20_65;
                                                if (var2_2 < 0L) break block349;
                                                v120 = false;
                                            }
                                            var18_39 = v120;
                                        }
                                        var19_49 = var17_28.iterator();
                                        block191: while (var19_49.hasNext()) {
                                            var20_65 = var19_49.next();
                                            var21_75 = (KeyBind)var20_65;
                                            var22_84 = false;
                                            try {
                                                var21_75.t(true);
                                                do {
                                                    v123 = var10_11;
                                                    if (var2_2 >= 0L) {
                                                        if (v123 == false) break block283;
                                                        v123 = var10_11;
                                                    }
                                                    if (v123 != false) continue block191;
                                                } while (var2_2 < 0L);
                                                break block283;
                                            }
                                            catch (NoWhenBranchMatchedException v124) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        break block283;
                                    }
                                    v113 = var4_3;
                                }
                                try {
                                    try {
                                        v114 = var10_11;
lbl1082:
                                        // WatermarkWidget sources

                                        if (var2_2 >= 0L) {
                                            if (v114 == false) break block352;
                                            if (!v113) break block283;
                                        }
                                        ** GOTO lbl1100
                                    }
                                    catch (NoWhenBranchMatchedException v125) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    v113 = Intrinsics.areEqual(var14_10.B(), var15_20);
                                }
                                catch (NoWhenBranchMatchedException v126) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                v114 = var10_11;
lbl1100:
                                // WatermarkWidget sources

                                if (v114 == false) break block283;
                                if (!v113) break block353;
                            }
                            catch (NoWhenBranchMatchedException v127) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var14_10.v(var16_21);
                            var17_28 = KeybindsWidget.R.i();
                            var18_40 = false;
                            var19_50 = var17_28;
                            var20_66 = new ArrayList<E>();
                            var21_74 = 0;
                            var22_83 = var19_50.iterator();
                            while (var22_83.hasNext()) {
                                block356: {
                                    var23_95 = var22_83.next();
                                    var24_98 = (KeyBind)var23_95;
                                    var25_100 = false;
                                    try {
                                        try {
                                            if (var2_2 <= 0L) break block354;
                                            v128 = Intrinsics.areEqual(var24_98.E(), var1Fixall.L());
                                            if (var10_11 == false) break block355;
                                            if (var10_11 == false) break block356;
                                        }
                                        catch (NoWhenBranchMatchedException v129) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (!v128) continue;
                                    }
                                    catch (NoWhenBranchMatchedException v130) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    var20_66.add(var23_95);
                                }
                                if (var10_11 != false) continue;
                                break;
                            }
                            var17_28 = (List)var20_66;
                            if (var2_2 <= 0L) break block354;
                            v128 = false;
                        }
                        var18_40 = v128;
                    }
                    var19_50 = var17_28.iterator();
                    block194: while (var19_50.hasNext()) {
                        var20_66 = var19_50.next();
                        var21_76 = (KeyBind)var20_66;
                        var22_85 = false;
                        try {
                            var21_76.t(true);
                            do {
                                v131 = var10_11;
                                if (var2_2 > 0L) {
                                    if (v131 == false) break block283;
                                    v131 = var10_11;
                                }
                                if (v131 != false) continue block194;
                            } while (var2_2 < 0L);
                            break block283;
                        }
                        catch (NoWhenBranchMatchedException v132) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    break block283;
                }
                var14_10.v(var15_20);
                v113 = KeybindsWidget.R.i().add(new KeyBind(var1Fixall.L(), (short)var7_5, var8_6, KeyNames.K.m(var1Fixall.f().y(), var5_4), StringsKt.trim((CharSequence)var11_41.g()).toString() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var12_51.m() + (String)InteractionManager.a("u", (int)26303, (long)(9131334956468205040L ^ var2_2)) + var1Fixall.h(), null, (short)var9_7, false, (int)InteractionManager.b("x", (int)4187, (long)(6619646057076995769L ^ var2_2)), null));
                break block283;
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Item l(long a, @NotNull String RotationUtil) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [5[DOLOOP]], but top level block is 6[WHILELOOP]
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

    private static final void r(Internal34 s62) {
        long l10 = a ^ 0x103CDB83E6A4L;
        long l11 = l10 ^ 0x509DCBA9022BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 32);
        n.m(n10, (ItemMacro)s62, n11);
    }

    private static final void K() {
        long l10;
        long l11 = l10 = a ^ 0x567AF66ADDF3L;
        long l12 = l11 ^ 0x49DD39B66050L;
        long l13 = l11 ^ 0x6B4FB34B1083L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        MinecraftClient minecraftClient = Mc.H((short)n10, (short)n11, n12);
        long cfr_ignored_0 = 0x692EA20B390C5EA3L ^ l10;
        Intrinsics.checkNotNull(minecraftClient, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MinecraftAccessor");
        ((MinecraftAccessor)minecraftClient).idoItemUse();
        Mc.f(l12).swingHand(Hand.MAIN_HAND);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private static final Unit t(ItemMacro var0, SearchInvResult var1Fixall) {
        block20: {
            block24: {
                block23: {
                    block22: {
                        block21: {
                            block18: {
                                EnumHolder135 = var2_2 = InteractionManager.a ^ 120898140358143L;
                                Proxy = EnumHolder135 ^ 20104069529065L;
                                var4_3 = (int)(Proxy >>> 48);
                                var5_4 = (int)(Proxy << 16 >>> 32);
                                var6_5 = (int)(Proxy << 48 >>> 48);
                                var7_6 = EnumHolder135 ^ 125700898650204L;
                                var9_7 = EnumHolder135 ^ 31782250550780L;
                                ShaderManager = EnumHolder135 ^ 93706383536750L;
                                var11_8 = (int)(ShaderManager >>> 32);
                                var12_9 = ShaderManager << 32 >>> 32;
                                Internal36 = EnumHolder135 ^ 88792267753615L;
                                var14_10 = (int)(Internal36 >>> 48);
                                var15_11 = (int)(Internal36 << 16 >>> 48);
                                var16_12 = (int)(Internal36 << 32 >>> 32);
                                ReflectionUtil156 = EnumHolder135 ^ 5723317347570L;
                                var17_13 = (int)(ReflectionUtil156 >>> 48);
                                var18_14 = ReflectionUtil156 << 16 >>> 16;
                                var20_15 = true;
                                try {
                                    block19: {
                                        try {
                                            try {
                                                EnumHolder136 = var0.O();
                                                if (!var20_15) break block18;
                                                if (EnumHolder136 == 0) break block19;
                                            }
                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            9106010681423352406L ^ var2_2;
                                            EntityUtil17.G(var1Fixall.I(), Mc.f(var7_6).getInventory().getSelectedSlot(), var11_8, SlotActionType.SWAP, false, 8, var12_9, null);
                                            if (var20_15) break block20;
                                        }
                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    EnumHolder136 = var1Fixall.I();
                                }
                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                try {
                                    2779571134943990216L ^ var2_2;
                                    EntityUtil17.G(EnumHolder136, Mc.f(var7_6).getInventory().getSelectedSlot(), var11_8, SlotActionType.SWAP, false, 8, var12_9, null);
                                    ItemUtil10 = Mc.H((short)((short)var14_10), (short)((short)var15_11), (int)var16_12).crosshairTarget;
                                    if (!var20_15) break block21;
                                    if (ItemUtil10 != null) {
                                    }
                                    ** GOTO lbl103
                                }
                                catch (NoWhenBranchMatchedException v10) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ItemUtil10 = Mc.H((short)((short)var14_10), (short)((short)var15_11), (int)var16_12).crosshairTarget;
                            }
                            catch (NoWhenBranchMatchedException v11) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            try {
                                v12 = ItemUtil10 instanceof BlockHitResult;
                                if (!var20_15) break block22;
                                if (v12) {
                                }
                                ** GOTO lbl103
                            }
                            catch (NoWhenBranchMatchedException v13) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v14 = Mc.i((char)var4_3, var5_4, (short)var6_5);
                            v15 = Mc.H((short)((short)var14_10), (short)((short)var15_11), (int)var16_12).crosshairTarget;
                            7469499367207689252L ^ var2_2;
                            Intrinsics.checkNotNull(v15, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                            v12 = v14.isAir(((BlockHitResult)v15).getBlockPos());
                        }
                        catch (NoWhenBranchMatchedException v16) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (!v12) break block23;
lbl103:
                        // 3 sources

                        7922061035270579765L ^ var2_2;
                        v17 = EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var17_13, 6, var18_14, null);
                        break block24;
                    }
                    catch (NoWhenBranchMatchedException v18) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v19 = Mc.r(var9_7);
                v20 = Mc.f(var7_6);
                v21 = Mc.H((short)((short)var14_10), (short)((short)var15_11), (int)var16_12).crosshairTarget;
                7469499367207689252L ^ var2_2;
                Intrinsics.checkNotNull(v21, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                v22 = v19.interactBlock(v20, Hand.MAIN_HAND, (BlockHitResult)v21);
                v17 = v22;
                2317962465703821921L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v22, "useItemOn(...)");
            }
            Mc.f(var7_6).swingHand(Hand.MAIN_HAND);
            2779571134943990216L ^ var2_2;
            EntityUtil17.G(var1Fixall.I(), Mc.f(var7_6).getInventory().getSelectedSlot(), var11_8, SlotActionType.SWAP, false, 8, var12_9, null);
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
                        InteractionManager.a = KeyCombiner.a(3264185589446099372L, 2921552892236279992L, MethodHandles.lookup().lookupClass()).a(140874910149289L);
                        InteractionManager.d = new HashMap<K, V>(13);
                        var11 = InteractionManager.a ^ 119612428271785L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = "\u00e2\u00a3o\u00be\u0001u\u0019y\u00d9Di\u00fa\u0085\u00f2\u00b9\u0000\u0003&>\u00b6/\u00ce\u0092\u00bb\u00c5\u00114\u00be\u0011\u00ccb2\u00f3\u00cdN\u00dd\u0092\u00c4^=\u0010\u0089\u00f7]6z\u0087#\u00dd\u008d\u00f9\u001f\u0001%r\u00c8\u0094 x\u00b3\u00be\u00fc\u00f2(\u00f2\u0098\u007f\u00e0\u00eb\u00cd\u00d5\u0098Mhg\u001e\u00f45\u00e8\u00803M\u00b4\u00b1#\u00c6\u00fc\u00bd8\u0010(\u00c2\u00ce\u00a0\u00048\u0094C\u00e4\u0017wzrh/\u00b3\u00c5Y4a\u00c9\u00b8\u00a4\u00c7\u00bc\u00e5\u00d0\u009b\r\u0011\u009f\u00bd(f0|\u00c2\u001b\u00ec\u00cb\u009d\u0080\u00f9\u00fd\u00c8\u00d5\u00e1\u00012`_\u00b0\u00b1\u001dU8\u0081\u00f7\u0098>\u00fd\u00bdS\u00feZ\u0080\u009c\u00bb\u00ac\u00b9\u008c7\u00f4L\u00d5f\u00fa(L\u00e2lGC\u0003\u00c5\u00d5.%\u00a1w\u009c\u00bb\u00c6z`E\u00e2\u0086\u00ca\u00a0R\u0096\u0003\u007f\u008b\u00ff\u00e5\u0086\u0013[z\f\u008f\u00e2E\u00e5\\SG\u00ef%\u00ee\u00a5\u00ea\u00cf\u0098\u00bf\u0019F\u0015\u00a7\u00ee\u00f6\u0006\u00b8$R\u009a\u0015\u001d\u00a5\rZ\u00c8\u00ac'Ov\u00ad(c\u00dfF\u00ff%lyr\u00ec\r\u0089\u0012\u00e8.[\u0004\u0098Mj\u00bf\u0010$\u00aek(\u00b5<km\u0000\u00ee9us\u0006R\u00d5\u0010\u00e8\u00e5\u00e6\u00ce\u00e7\u00a7\u00b4G\u00bc\u001f\u00e87\u0087\u00b5(-\u0010\u008d&\u00e0\u00da<\u00858\u00f2\u0012r0\u00c2q\u00c2\u00b79(b\u009fI\u00b0R\u0019\u00b7\u00820\u001a\u00af\u00c0\"\u0011\u008f\r\u00da\u00ca\fA\u0004G}\u00170Z\u00e9\u00cc\u00b5\u00c3#\u00f0Jb\u008a\u0006N\u00b9\u00fbN\u0010\u00ae\u0011\u0011\u001fg#C\u00b9\u0083k\u009d\u00c2\u0003|\u00b6< \u00ec\u00e0*P\u00e4:Ejo\u009e>\u001b>\u00ef\u00ba{m\u0011\u00fe\u0096\\L\u00a1r\u00d4\u00b1\u008dB\u00dc%\u0089\u00f7 \u00fd\u00f5a\u00d9\u00a1L\u00ba*\u0019\u00f8\u00c4\u00fb\u00d4h\u009f\u00eeq\u00cb\u00d8l\u0093\u0019\u00f7Z\u00ed\u00f4Yf/Q;\u00fd\u0088\u0089f\u00c8\u00d2'\u00ecA\u00d1\u0094/\u008fc\u00a3\u00e1:DJ\u00bc\u00b7\u00e7\u000e@\u00d1\u008b\u00da`\u00f1\b\u00db-?\u001cvs\u0083m\u00a2\u00e2\u00cce3 j,\u00dd\u009d\u0093\"\u001e\u00b5gj\u009c\u0004j\u0010\u00ae\u0019%\u00c5\u00e2\u0091\u0085>O\u001e\u00cf\u00f8@\u0017\u00cf\\3\u0099\u0080\u00bfT\u00ca%\u00fe\u001ena\u00c0\u00ae\u0082\u00f1\u0097\"WatermarkWidget(2X\u00d7_\u00c1\u00c8\u0005\u00e7\u00ca\u00d5S\u00dc\u0013\u0019\u00e6\u00c1\u0012\u00bd\u001ba\u00c9@\\\u00a9m\u0092\u00f2\u00c6\u00a2\u0092{\u001b\u00ef\u00f9'\u00a7\u00e9\u00be\u0003\u0095\tjL\u00a2\u0094";
                        var19_6 = "\u00e2\u00a3o\u00be\u0001u\u0019y\u00d9Di\u00fa\u0085\u00f2\u00b9\u0000\u0003&>\u00b6/\u00ce\u0092\u00bb\u00c5\u00114\u00be\u0011\u00ccb2\u00f3\u00cdN\u00dd\u0092\u00c4^=\u0010\u0089\u00f7]6z\u0087#\u00dd\u008d\u00f9\u001f\u0001%r\u00c8\u0094 x\u00b3\u00be\u00fc\u00f2(\u00f2\u0098\u007f\u00e0\u00eb\u00cd\u00d5\u0098Mhg\u001e\u00f45\u00e8\u00803M\u00b4\u00b1#\u00c6\u00fc\u00bd8\u0010(\u00c2\u00ce\u00a0\u00048\u0094C\u00e4\u0017wzrh/\u00b3\u00c5Y4a\u00c9\u00b8\u00a4\u00c7\u00bc\u00e5\u00d0\u009b\r\u0011\u009f\u00bd(f0|\u00c2\u001b\u00ec\u00cb\u009d\u0080\u00f9\u00fd\u00c8\u00d5\u00e1\u00012`_\u00b0\u00b1\u001dU8\u0081\u00f7\u0098>\u00fd\u00bdS\u00feZ\u0080\u009c\u00bb\u00ac\u00b9\u008c7\u00f4L\u00d5f\u00fa(L\u00e2lGC\u0003\u00c5\u00d5.%\u00a1w\u009c\u00bb\u00c6z`E\u00e2\u0086\u00ca\u00a0R\u0096\u0003\u007f\u008b\u00ff\u00e5\u0086\u0013[z\f\u008f\u00e2E\u00e5\\SG\u00ef%\u00ee\u00a5\u00ea\u00cf\u0098\u00bf\u0019F\u0015\u00a7\u00ee\u00f6\u0006\u00b8$R\u009a\u0015\u001d\u00a5\rZ\u00c8\u00ac'Ov\u00ad(c\u00dfF\u00ff%lyr\u00ec\r\u0089\u0012\u00e8.[\u0004\u0098Mj\u00bf\u0010$\u00aek(\u00b5<km\u0000\u00ee9us\u0006R\u00d5\u0010\u00e8\u00e5\u00e6\u00ce\u00e7\u00a7\u00b4G\u00bc\u001f\u00e87\u0087\u00b5(-\u0010\u008d&\u00e0\u00da<\u00858\u00f2\u0012r0\u00c2q\u00c2\u00b79(b\u009fI\u00b0R\u0019\u00b7\u00820\u001a\u00af\u00c0\"\u0011\u008f\r\u00da\u00ca\fA\u0004G}\u00170Z\u00e9\u00cc\u00b5\u00c3#\u00f0Jb\u008a\u0006N\u00b9\u00fbN\u0010\u00ae\u0011\u0011\u001fg#C\u00b9\u0083k\u009d\u00c2\u0003|\u00b6< \u00ec\u00e0*P\u00e4:Ejo\u009e>\u001b>\u00ef\u00ba{m\u0011\u00fe\u0096\\L\u00a1r\u00d4\u00b1\u008dB\u00dc%\u0089\u00f7 \u00fd\u00f5a\u00d9\u00a1L\u00ba*\u0019\u00f8\u00c4\u00fb\u00d4h\u009f\u00eeq\u00cb\u00d8l\u0093\u0019\u00f7Z\u00ed\u00f4Yf/Q;\u00fd\u0088\u0089f\u00c8\u00d2'\u00ecA\u00d1\u0094/\u008fc\u00a3\u00e1:DJ\u00bc\u00b7\u00e7\u000e@\u00d1\u008b\u00da`\u00f1\b\u00db-?\u001cvs\u0083m\u00a2\u00e2\u00cce3 j,\u00dd\u009d\u0093\"\u001e\u00b5gj\u009c\u0004j\u0010\u00ae\u0019%\u00c5\u00e2\u0091\u0085>O\u001e\u00cf\u00f8@\u0017\u00cf\\3\u0099\u0080\u00bfT\u00ca%\u00fe\u001ena\u00c0\u00ae\u0082\u00f1\u0097\"WatermarkWidget(2X\u00d7_\u00c1\u00c8\u0005\u00e7\u00ca\u00d5S\u00dc\u0013\u0019\u00e6\u00c1\u0012\u00bd\u001ba\u00c9@\\\u00a9m\u0092\u00f2\u00c6\u00a2\u0092{\u001b\u00ef\u00f9'\u00a7\u00e9\u00be\u0003\u0095\tjL\u00a2\u0094".length();
                        var16_7 = 40;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = InteractionManager.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00104\u00a9t\u001e\u0002|\u00a8\u00a3\u00cc=\u00b6\ToolSaver\u00b3\u0014%\u001b\u0098\u00d9\u00e1Qw\u0004\u0080g\u00ec!\u00cf\f\u00cf\u00be\u0097!\u00ddC\u0084-\u00ea\u00cc\u0083\u00de\u00c5\u00ae\u00b2f5d\u008c\u0010\u00b3\u0084\u0017\u00e1\n\u00dcFH\u008a\u00af\u00bd\u00e3\u00fbz\u00ff\u00e5)H\u00c5\u00c9/\u00eb\u00a6\u00e5\u0097X\u00b2\u0003N\u00fc\u00cb@\u0086z\u0019\u00fc\u00f7n:;\u009c\u00e1u\u0098\u00bc\u00f7/E\u00a9\u00a6A\u000b\u00a6\u00e9QT\u0002\u00db\u00a2\f\u0007u\u00a1\u00df\u0018&g\u00e6#0\u00ee\u009e\u00ceX\u0019k\u00f2&\u0014\u0004\u00cf)\u00c6a\u00ce\u0094{Q\u00d6(\u00c4!\u00e5[\u00f4\u0099=\u0090\u000b\u001e\u00e7E\u00fe";
                            var19_6 = "\u00104\u00a9t\u001e\u0002|\u00a8\u00a3\u00cc=\u00b6\ToolSaver\u00b3\u0014%\u001b\u0098\u00d9\u00e1Qw\u0004\u0080g\u00ec!\u00cf\f\u00cf\u00be\u0097!\u00ddC\u0084-\u00ea\u00cc\u0083\u00de\u00c5\u00ae\u00b2f5d\u008c\u0010\u00b3\u0084\u0017\u00e1\n\u00dcFH\u008a\u00af\u00bd\u00e3\u00fbz\u00ff\u00e5)H\u00c5\u00c9/\u00eb\u00a6\u00e5\u0097X\u00b2\u0003N\u00fc\u00cb@\u0086z\u0019\u00fc\u00f7n:;\u009c\u00e1u\u0098\u00bc\u00f7/E\u00a9\u00a6A\u000b\u00a6\u00e9QT\u0002\u00db\u00a2\f\u0007u\u00a1\u00df\u0018&g\u00e6#0\u00ee\u009e\u00ceX\u0019k\u00f2&\u0014\u0004\u00cf)\u00c6a\u00ce\u0094{Q\u00d6(\u00c4!\u00e5[\u00f4\u0099=\u0090\u000b\u001e\u00e7E\u00fe".length();
                            var16_7 = 24;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = InteractionManager.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                InteractionManager.b = var20_3;
                InteractionManager.c = new String[15];
                InteractionManager.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "fY\u0014\u00db\u00e1%\u00c5\u00e5\u00fa\\63\u001d8\u00c0[\u00fb\u00f4\u001bJY\u00aduU\u00b0=\u00b1\u00d4L\u008d\u00922\u00a3w\u00b5R\u00ad\u00d1\u00c6\u00e7";
                var5_15 = "fY\u0014\u00db\u00e1%\u00c5\u00e5\u00fa\\63\u001d8\u00c0[\u00fb\u00f4\u001bJY\u00aduU\u00b0=\u00b1\u00d4L\u008d\u00922\u00a3w\u00b5R\u00ad\u00d1\u00c6\u00e7".length();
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
                    var4_14 = "U\u001fx\u00b0\u00bf\u0007\u00c4\u00c9\u00ef\u00ebU\u00e0|\u00be\u00b7\u0017";
                    var5_15 = "U\u001fx\u00b0\u00bf\u0007\u00c4\u00c9\u00ef\u00ebU\u00e0|\u00be\u00b7\u0017".length();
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
        InteractionManager.e = var6_12;
        InteractionManager.f = new Integer[7];
        InteractionManager.n = new InteractionManager();
        InteractionManager.D = new LinkedHashMap<K, V>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5F05;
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
                throw new RuntimeException("su/catlean/InteractionManager", exception);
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
            InteractionManager.c[n11] = InteractionManager.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InteractionManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/InteractionManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6AAC;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/InteractionManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InteractionManager.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = InteractionManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/InteractionManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InteractionManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InteractionManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

