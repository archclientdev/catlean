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
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Item;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.FileUtil;
import su.catlean.ClickGuiScreen;
import su.catlean.InventorySnapshot;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ItemsValue;
import su.catlean.EnumHolder150;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn32;
import su.catlean.LambdaFn35;
import su.catlean.LambdaFn39;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn42;

public final class InventoryManager
extends ModuleBase {
    @NotNull
    public static final InventoryManager M;
    static final KProperty[] z;
    @NotNull
    private static final LambdaFn39 q;
    @NotNull
    private static final LambdaFn32 X;
    @NotNull
    private static final LambdaFn29 L;
    @NotNull
    private static final LambdaFn29 o;
    @NotNull
    private static final LambdaFn41 C;
    @NotNull
    private static final LambdaFn29 N;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final ReflectionUtil84 v;
    private static boolean s;
    private static int J;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private InventoryManager(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6BE8B4997B04L;
        long cfr_ignored_0 = 0x3E67361E6B99BBFFL ^ l10;
        super(l11, "inventory-manager", CategoryRegistry.b(), null, 4, null);
    }

    private final LambdaFn42 A(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x2845B57507BAL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)q.k((short)n11, this, z[0], (short)n12, n13);
    }

    private final void u(long l10, LambdaFn42 zu2) {
        long l11 = (l10 = b ^ l10) ^ 0x4365D25A1191L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        q.P(this, n10, z[0], (short)n11, zu2, (short)n12);
    }

    private static void H() {
    }

    private final ItemsValue u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x131B14824659L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ItemsValue)X.k((short)n10, this, z[1], (short)n11, n12);
    }

    private final void G(long l10, ItemsValue uj2) {
        long l11 = (l10 = b ^ l10) ^ 0x6D074A02C439L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        X.P(this, n10, z[1], (short)n11, uj2, (short)n12);
    }

    private final int r(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x51E3741ABF77L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)L.k((short)n10, this, z[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final void i(int n10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7BEF0534F96L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        L.P(this, n11, z[WatermarkWidget], (short)n12, n10, (short)n13);
    }

    private final int U(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x4E0A4D200845L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, z[3], (short)n11, n12)).intValue();
    }

    private final void M(long l10, int n10) {
        long l11 = (l10 = b ^ l10) ^ 0x6632E5EF5C5FL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        o.P(this, n11, z[3], (short)n12, n10, (short)n13);
    }

    private final EnumHolder150 t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6AC07DC445BDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder150)((Object)C.k((short)n10, this, z[4], (short)n11, n12));
    }

    private final int k(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x148E0298B9E3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n10, this, z[5], (short)n11, n12)).intValue();
    }

    private final boolean R(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x280C66D64442L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n12, this, z[InventoryManager.c("l", (int)18642, (long)(0x2B535AF71AD16150L ^ l10))], (short)n13, n14);
    }

    @Flow
    private final void E(PlayerUpdateEvent playerUpdateEvent) {
        int n10;
        String string;
        int n11;
        int n12;
        int n13;
        long l10;
        int n14;
        long l11;
        long l12;
        int n15;
        long l13;
        long l14;
        block8: {
            block9: {
                block6: {
                    long l15;
                    block7: {
                        long l16 = l14 = b ^ 0x2403AE2066FFL;
                        l13 = l16 ^ 0x7087217895AFL;
                        long l17 = l16 ^ 0x58F9CE369C67L;
                        n15 = (int)(l17 >>> 48);
                        l12 = l17 << 16 >>> 16;
                        l11 = l16 ^ 0x4710F70C2B55L;
                        long l18 = l16 ^ 0x57ED93A5DF9DL;
                        n14 = (int)(l18 >>> 32);
                        l10 = l18 << 32 >>> 32;
                        l15 = l16 ^ 0x2704D908D1F2L;
                        long l19 = l16 ^ 0x6F227FE7E1B4L;
                        n13 = (int)(l19 >>> 32);
                        n12 = (int)(l19 << 32 >>> 48);
                        n11 = (int)(l19 << 48 >>> 48);
                        string = "[I@21ae657b";
                        try {
                            n10 = J;
                            if (string == null) break block6;
                            if (n10 <= 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        int n16 = J;
                        J = n16 + -1;
                        return;
                    }
                    n10 = FileUtil.S.T().G(l15).X().isEmpty() ? 1 : 0;
                }
                try {
                    if (string == null) break block8;
                    if (n10 == 0) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return;
            }
            n10 = 0;
        }
        int n17 = n10;
        ScreenHandler screenHandler = Mc.f((long)l13).currentScreenHandler;
        long cfr_ignored_0 = 0x3076BE49E638443EL ^ l14;
        Intrinsics.checkNotNullExpressionValue(screenHandler, "containerMenu");
        ScreenHandler screenHandler2 = screenHandler;
        Iterator iterator2 = this.H(n13, n12, screenHandler2, (short)n11).iterator();
        long cfr_ignoredFixall = 0x51AB098DE2C3307EL ^ l14;
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Object e10 = iterator3.next();
            long cfr_ignored_2 = 0x39D4D8D5742F0064L ^ l14;
            Intrinsics.checkNotNullExpressionValue(e10, "next(...)");
            int n18 = ((Number)e10).intValue();
            long cfr_ignored_3 = 0x7EE8E3BE8DA22A9FL ^ l14;
            EntityUtil17.G(n18, 0, n14, null, false, 14, l10, null);
            ++n17;
            while (n17 >= this.U((short)n15, l12)) {
                if (string == null) continue;
            }
        }
        J = this.r(l11);
    }

    /*
     * Exception decompiling
     */
    private final int b(Item var1Fixall, long var2_2, ScreenHandler var4_3, IntRange var5_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [19[DOLOOP]], but top level block is 7[TRYBLOCK]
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
    private final IntRange R(int var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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
    private final IntRange a(long var1Fixall, int var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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
    private final ArrayList H(int var1Fixall, int var2_2, ScreenHandler var3_3, short var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [26[UNCONDITIONALDOLOOP]], but top level block is 27[WHILELOOP]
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
    private final void p(Render3DEvent render3DEvent) {
        block69: {
            boolean bl2;
            block70: {
                String string;
                long l10;
                long l11;
                block68: {
                    long l12;
                    long l13;
                    long l14;
                    block64: {
                        int n10;
                        int n11;
                        int n12;
                        int n13;
                        long l15;
                        block56: {
                            block62: {
                                EnumHolder150 xq2;
                                EnumHolder150 xq3;
                                int n14;
                                block60: {
                                    long l16;
                                    block61: {
                                        InventoryManager t02;
                                        block54: {
                                            block53: {
                                                boolean bl3;
                                                int n15;
                                                int n16;
                                                int n17;
                                                block52: {
                                                    long l17 = l14 = b ^ 0x8FFFAC467BBL;
                                                    l11 = l17 ^ 0x5C7B759C94EBL;
                                                    long l18 = l17 ^ 0x7EE9FF61E438L;
                                                    n17 = (int)(l18 >>> 48);
                                                    n16 = (int)(l18 << 16 >>> 48);
                                                    n15 = (int)(l18 << 32 >>> 32);
                                                    l15 = l17 ^ 0x2914C370D33FL;
                                                    l10 = l17 ^ 0x54B14E65B575L;
                                                    long l19 = l17 ^ 0x640B2D4D1B40L;
                                                    n13 = (int)(l19 >>> 32);
                                                    n12 = (int)(l19 << 32 >>> 48);
                                                    n11 = (int)(l19 << 48 >>> 48);
                                                    l13 = l17 ^ 0x2E81D56A2C85L;
                                                    l16 = l17 ^ 0x50CFAA36D0DBL;
                                                    l12 = l17 ^ 0x328F31462109L;
                                                    long l20 = l17 ^ 0x1203B124D124L;
                                                    int n18 = (int)(l20 >>> 32);
                                                    int n19 = (int)(l20 << 32 >>> 32);
                                                    string = "[I@21ae657b";
                                                    if (this.t(l16) == EnumHolder150.OFF) break block69;
                                                    n14 = Mc.H((short)((short)n17), (short)((short)n16), (int)n15).currentScreen instanceof InventoryScreen;
                                                    try {
                                                        try {
                                                            try {
                                                                bl3 = Mc.f((long)l11).currentScreenHandler instanceof GenericContainerScreenHandler;
                                                                if (string == null) break block52;
                                                                if (!bl3) break block53;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            t02 = this;
                                                            if (string == null) break block54;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        bl3 = t02.R(n18, n19);
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                if (bl3) {
                                                    ScreenHandler screenHandler = Mc.f((long)l11).currentScreenHandler;
                                                    long cfr_ignored_0 = 0x30F6FFF6007E5B9L ^ l14;
                                                    Intrinsics.checkNotNull(screenHandler, "null cannot be cast AutoArmor non-null type net.minecraft.world.inventory.ChestMenu");
                                                    GenericContainerScreenHandler genericContainerScreenHandler = (GenericContainerScreenHandler)screenHandler;
                                                    Screen screen = Mc.H((short)((short)n17), (short)((short)n16), (int)n15).currentScreen;
                                                    Intrinsics.checkNotNull(screen);
                                                    String string2 = screen.getTitle().getString();
                                                    long cfr_ignoredFixall = 0x1B159BFB853A7C0FL ^ l14;
                                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                                    String string3 = string2;
                                                    int n20 = 0;
                                                    int n21 = genericContainerScreenHandler.getInventory().size();
                                                    while (n20 < n21) {
                                                        block55: {
                                                            block57: {
                                                                boolean bl4;
                                                                block59: {
                                                                    block58: {
                                                                        long cfr_ignored_2 = 0x48BE4C278D37FE5L ^ l14;
                                                                        Intrinsics.checkNotNullExpressionValue(genericContainerScreenHandler.getSlot(n20), "getSlot(...)");
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    Slot slot;
                                                                                    try {
                                                                                        try {
                                                                                            if (string == null) break block55;
                                                                                            n10 = slot.hasStack() ? 1 : 0;
                                                                                            if (string == null) break block56;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (n10 == 0) break block57;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    bl4 = this.u(l15).m().contains(slot.getStack().getItem());
                                                                                    if (string == null) break block58;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (!bl4) break block57;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            long cfr_ignored_3 = 0x2B700F527222091FL ^ l14;
                                                                            bl4 = StringsKt.contains$default((CharSequence)string3, "\u0410\u0443\u043a\u0446\u0438\u043e\u043d", false, WatermarkWidget, null);
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (string == null) break block59;
                                                                            if (bl4) break block57;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        long cfr_ignored_4 = 0x3A1E49D22C166B39L ^ l14;
                                                                        bl4 = StringsKt.contains$default((CharSequence)string3, "\u043f\u043e\u043a\u0443\u043f\u043a\u0438", false, WatermarkWidget, null);
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    if (!bl4) {
                                                                        this.C(n20, n13, (short)n12, (char)n11);
                                                                    }
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ++n20;
                                                        }
                                                        if (string != null) continue;
                                                    }
                                                }
                                            }
                                            t02 = this;
                                        }
                                        try {
                                            try {
                                                try {
                                                    xq3 = t02.t(l16);
                                                    xq2 = EnumHolder150.INVENTORY;
                                                    if (string == null) break block60;
                                                    if (xq3 != xq2) break block61;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (n14 != 0) break block61;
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
                                    xq3 = this.t(l16);
                                    xq2 = EnumHolder150.NOT_IN_INVENTORY;
                                }
                                try {
                                    try {
                                        if (xq3 != xq2) break block62;
                                        n10 = n14;
                                        if (string == null) break block56;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n10 == 0) break block62;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                return;
                            }
                            n10 = 0;
                        }
                        int n22 = n10;
                        do {
                            block65: {
                                int n23;
                                InventoryManager t03;
                                block71: {
                                    block67: {
                                        int n24;
                                        int n25;
                                        block66: {
                                            block63: {
                                                long cfr_ignored_5 = 0x520CE2EAE6085D5DL ^ l14;
                                                if (n22 >= 36) break;
                                                try {
                                                    try {
                                                        t03 = this;
                                                        if (string == null) break block63;
                                                        bl2 = t03.u(l15).m().contains(Mc.f(l11).getInventory().getStack(n22).getItem());
                                                        if (string == null) break block64;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!bl2) break block65;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                t03 = this;
                                            }
                                            try {
                                                try {
                                                    n25 = n22;
                                                    long cfr_ignored_6 = 0x4BA97551F3085F80L ^ l14;
                                                    n24 = 9;
                                                    if (string == null) break block66;
                                                    if (n25 >= n24) break block67;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                n25 = n22;
                                                long cfr_ignored_7 = 0x211F3628BE842540L ^ l14;
                                                n24 = 36;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        n23 = n25 + n24;
                                        break block71;
                                    }
                                    n23 = n22;
                                }
                                t03.C(n23, n13, (short)n12, (char)n11);
                            }
                            ++n22;
                        } while (string != null);
                        bl2 = s;
                    }
                    try {
                        try {
                            if (string == null) break block68;
                            if (!bl2) break block69;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignored_8 = 0x79F24AEF3926F810L ^ l14;
                        bl2 = v.C(this.k(l13) + 100, l12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (string == null) break block70;
                        if (!bl2) break block69;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    VN0csc.G((Packet)new CloseHandledScreenC2SPacket(Mc.f((long)l11).currentScreenHandler.syncId), l10);
                    bl2 = false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            s = bl2;
        }
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final InventorySnapshot J(@NotNull String name, long a10) {
        InventorySnapshot f62;
        void var10_8;
        long l10 = a10 = b ^ a10;
        long l11 = l10 ^ 0x160C71654E57L;
        long l12 = l10 ^ 0xC3816A107A3L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)InventoryManager.b("p", (int)16205, (long)(0x312655D144CF6E4L ^ a10))));
        Map map = new LinkedHashMap();
        CallSite callSite = ReflectionInterop.a("A", (long)5582075352493723721L, (long)a10);
        CallSite callSite2 = InventoryManager.c("l", (int)30800, (long)(0x6CEC953F9C86AB0EL ^ a10));
        block0: while (var10_8 < InventoryManager.c("l", (int)12529, (long)(0x31EC2805E82563A1L ^ a10))) {
            f62 = map.put((int)(var10_8 - InventoryManager.c("l", (int)22119, (long)(0x4BA93F26F7F1853CL ^ a10))), ((Slot)Mc.f((long)l11).currentScreenHandler.slots.get((int)var10_8)).getStack().getItem());
            do {
                ++var10_8;
                if (callSite != null) continue block0;
                f62 = new InventorySnapshot(name, l12, map);
            } while (a10 <= 0L);
        }
        return f62;
    }

    private final void C(int n10, int n11, short s10, char c10) {
        block5: {
            boolean bl2;
            block4: {
                long l10;
                long l11 = l10 = ((long)n11 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
                long l12 = l11 ^ 0x3A469FD234C3L;
                int n12 = (int)(l12 >>> 32);
                long l13 = l12 << 32 >>> 32;
                long l14 = l11 ^ 0x4DD8D3A2DF6FL;
                long l15 = l11 ^ 0x6FD68DF9C69FL;
                CallSite callSite = ReflectionInterop.a("A", (long)9066177974938640623L, (long)l10);
                try {
                    try {
                        bl2 = ReflectionUtil155.a(l14, this.k(l15));
                        if (callSite == null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    EntityUtil17.G(n10, 1, n12, SlotActionType.THROW, false, (int)InventoryManager.c("l", (int)13296, (long)(0x93E443FAD62D013L ^ l10)), l13, null);
                    bl2 = true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            s = bl2;
        }
    }

    private static final Unit G() {
        long l10 = b ^ 0x64B3E4CE6EC9L;
        long l11 = l10 ^ 0x7AF276A0D192L;
        ClickGuiScreen.D.I(new LambdaFn35(l11));
        return Unit.INSTANCE;
    }

    private static final boolean Q() {
        boolean bl2;
        long l10 = b ^ 0x552A3817B0F6L;
        long l11 = l10 ^ 0xD1A68E50796L;
        try {
            bl2 = M.t(l11) != EnumHolder150.OFF;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean b() {
        boolean bl2;
        long l10 = b ^ 0x51E80548374AL;
        long l11 = l10 ^ 0x9D855BA802AL;
        try {
            bl2 = M.t(l11) != EnumHolder150.OFF;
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
                        InventoryManager.b = KeyCombiner.a(-7824567112106085177L, 2044339048045410070L, MethodHandles.lookup().lookupClass()).a(119127822354386L);
                        EnumHolder135 = var20 = InventoryManager.b ^ 125848418292271L;
                        var22Fixall = EnumHolder135 ^ 70031324892435L;
                        var24_2 = EnumHolder135 ^ 103768387473591L;
                        var26_3 = EnumHolder135 ^ 87146007556695L;
                        var28_4 = EnumHolder135 ^ 121319712865310L;
                        var30_5 = EnumHolder135 ^ 47259353482278L;
                        var32_6 = EnumHolder135 ^ 27254068200405L;
                        Proxy = EnumHolder135 ^ 130706450461643L;
                        var34_7 = (int)(Proxy >>> 56);
                        var35_8 = (int)(Proxy << 8 >>> 32);
                        var36_9 = (int)(Proxy << 40 >>> 40);
                        InventoryManager.e = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[32];
                        var16_13 = 0;
                        var15_14 = "\u00a8\u00fc\u00e9\u0098j\u00bb\u00d6\u0083\u00b9\u008e\u00df \u0091\u00aa\u00e4\u00d1f\u00f6\u00d2Dp\u00d8&\u00d5y\u00eb$\u0010w\u00b2C\u0091\u0010qa\u0081[\u0096\u00bd&\u00beh\u00c6\u00f2\u00b5\u00e3bL\u00c8\u0010xB\u00b2\u00954\u0094\u0004d\u009f\u00a0\u00f8\u00a0\u00a0\u00d69\u0005(-\u00d8\u0094\u0088\u0016\u00ba1\u001f\u00d9t\u00db\u0018\u00cet\u00bf\u00a9\u0005dq\u00bd+p\u00b9\u00f1t\n\u0017\u00a2C\t\u0015\u00fc|\u0099\u008e\u00bc\u008e\u00c0\u00f7a \u00bd\u00ed\u00b5\u00fe\u00b6\u00e1\u00eaKM\u00cb5\u001c\u00ad\u0099\u00d5\u00ae'\u00b6\u00fc~\u00fd\u00ca\u00ed\u00cb\u0001\u0015\u00da\u00e7\u00e7\u0094\u00beo\u0018\u00db]\u009c\u00f8\u00c0\u0084\u0084s\u00cf\u009eH.>\u0014M\u0010\u00ae\u00cd\u00b5\u008bv\u00da\u00ff\u00b6\u0018\u00de\u00a7\u00ff\tKq\u00bf\u00c3O\u0015D\u008by\u00a6\u00a1\u00b9\u00e1\u0002\u00fb\u00aeN8\u00ac\u0016 \u00fcLW\u00bb\u008b\u00de<\u0091\u00fe\u00d4\u0007\u00f7\u0083\u00f4s\u00d7_c\u00d0\u00b4\u0091i\u009e\u00e9\u00ba%p\u00bcL\u0015\u00ef:(0\u00fc\u008c\u00d4\u00faqYX\u00b9\u0097\u0095\u001a\u00fb0\u0004\u0014\u00b4\u00a3\u00c1;\u0092\u00fc\u00d9\u00b0\u00b4\u00e8|\u00a0Q\u00ad\u00e4\u00c0\u00a5\u00dd9Y\u009c\u0001_\u00dd 3\u00f0_\u00baZ\u00d8\u0013\u001bk\u00e8\u00bd\u00ac\u00cb\u00cb\u00b6\u00a0X\u00cf\u00d9\u0098i\u008c\u0004;\u00f8\u00b2\u00ec`\u00f2\u00d1\ItemScroller(\u00f0\u00ee+\u00c16\u001aI\u00bd\u00cf\u0094/A\u0002{6\u00b3\u00c0\u00af&\u000fB\u009d\u00c3\u00c7\u00b74\u00f2\u00e2&&\u0004ln\u00f8\u00f4Z1\u00c4\u00dd<\u0018)\u00b0\u0089\u00c1\u00ffA\u00dc\u00a4\"E\u00d4\u0016c\u008f\u0001K:8Kf{\u00ac\u00e8h \u00f2\u0014\u00b4%\u00a2\u00f3LeS\u00abN\u00d7\u0099\u0011\u00be\u00fb&\u00d2\u0083UF\u001c\u0094x\u00a9\n\u00d50\u0006\u00a3\u001f\u00a8 GGJ\u00ac\u00f7\u00ed\u009f \u0096\u00bf\u00fc\u00843\u00e0b\u00a8\u008a\u00e0\u0094Sz\u00f3\u00e2}\u00dd\u0089\u009e\u0004\u00abF\u00bb] <\u00f3mQb\u00d3\u00e40\u00e0\u00cd\u0089\u009a\u00bb\t\n\u0084\u00adk(\u0006*X\u0011\u0003%\u00e9b\r\u00f43\u001b\u00ea\u0018\u00ffD\u00c7\u00a3gU\u009d\u00c4p\u00c0\u00132\u0094\u0018TM\u00924\u00fc\u00e0\u0085E\u008d\u00a1\u0010\u00bf\u0089[\u00ba\u00f3\u00f4D\u00e8Y4E\u00fd\n\u0098\u0013\u0091 NK\u0090\u0081J\u000e\u00f6\nre\u008bw\u00d5\u00c4\u00b4\u00e1{\u00f0\u00ff\u00b8\u0081\u00eb\u00ab\u00b4\u00bd\u0015s^\u0003\u008e\u0084\u0085 \u0012\u00c6 |`\u00ef\u00ab\u00f0D@\u007f\u001d\u0096\u00b4\u0089\u0099\u00f1YN\u009f\u00a3\u0091e\u00cf8\u001d\u00ace\u00a3 \u00ad@8\u00ac\u00f7\u00b52\u00a0\u001b\u00ee\u00da\u00ba\u00d1\u00ee\u0099\u00ef\u00f6f\u0012g&\u0000sQ\u00e850~\u00d7Z\u00e5\u00c7\u00c2\u00d3\u00f1i\u00bf\u00f7\u00bc\u00a6\u00ea0\u00ef!\u00ee\u00a1\n'\u00dd`E\\B\u00cd0\u00f6y3\u008c(t\u00f4\u009f1Og\u00c6\u001c/;\u0092\u00bc\u00c2\u0080\u00aeR\u00bay\u00d4\u00e6\u00c7\u00e1\u00b0a\u00d0\u00e9\u00f6LF\u00c1v\u0006I\u0094z%\u008c\u009e\u00dc,\u0018^*\u00a8\u00f5]P\u00f3\u00fdR\u00d6/O-\u00d1\\\u00cb)z\u00e5w\u00dd\u008f\u00ff2 \u009ddji\u0004\u00dfw\u00d5\u008b\u0012\u00ba<]T\u0006\r\u008c\u0089\u00a8\u00ac\u00cbR*\u00d7\u00d3\u00cdZ0\u001a\u00dc\u009a\u009c8\u00cf\u00e6\u00c8(\u00da'\u00d7\u00c9\u0011\u00c6\u0092\u00d5Y\u00db\u0098\u00c2\u00a7\u00ad\u00f0\u007f\u008d[ZZ\u009f\u00e7\f\u00ce\u008c\u0099\u001c\u00af\u00d7\u00df\u0080\u00d9g\u00d9g\u00abu\u00d9\n\u0098\u0005\u0011\u0095#z\u0014\u008a\u008b\u00cc/\u0002Hp\u0084\u007f<wt\u00e1Og\u0015\u00be\u00d3i\u0004\u00ea|\u00c3I\u0084\u00d7L\u009c\u0082a\u001358B\u00ac$;\tS\\G\u00d9\u00fb,\u008d\u00a1\u00aa\u00a3C\u00e3\u00d2\u00b4\u00b4\u00e6j\u009dH\u00b2\u0082^\u00d0T\u0093\u0011\u0005\u00b5x\u00b0\u00e4T\u00b8\u0081\u00a2&\u00e6r\u00ff\u00af\u00c0\u008a\u00f8\u00e95\u0083M\"S\u00f22M\u0083\u00c0\u00a7\u0000\u00b1\u00f6\u008f;\u001f\u0003o\u00c1\u00ae\u00d5\u00d0\r\u00a2\u00ce\u00cb2\u0098\u00a9}\u00a1>S\u00c3\u00be* \u00f9\u00ad\u00c7\u0000\u0011doXuH\u001d\u0099\u00e1{6\u0097?\u00ac\u0005\u0088\u0091\u00d7\u00b4\u008c\u0094p\u0001\u008b\u00d7\u00b0u`(\u000b@C\u00e0\u00cf\f=\u0004\u0003&\u00cc:|\u00aa\u00f5\u0005\u008cM.>\u009923C\u00d9\u0015\u00b6\u00fbZ\u00d82\ExtraTab\u008e;[\u00f5\u008f\u0005\u00c6h\u00c9\u00d91\r\u00ec\u00bbK\u001b\u00b8{C\u0015\u00db\u00c2E\u0095\u0015\u00dc\u00f7\u00b3+i;\u00b8\u0005Q>\u0087\u00ac*\u00d8S(\u00f1v.\u00a0\u00d4\u00997\u00dd\u00f4B7\u00e8q\u0087w\u00d2O\u008c\u00f8\u00eb\u0000N^+\u00beX\u001a\u009bI\u00e8\u00f6\n\u00f8\u0005\u00ce\u00db\u00f0&=\u00de\u0017\u009f\u00ef\u0017n\u00c5\u00ccH\u00f8s\u0019\u000f\u00d1]\u001aB\u0006\u00f6\u00fb\u00a1N\u0092t|\u00c4,\u00b8x\u001a\b\u00ee\u0018\u00f7\u00a9k\u00e94\u008f2\u00bb\u0092\u00a0\u007f\u0099\u00ac\u00ba\u00e3b\u00cd\u00f4G\u00d4\u000e\u009b\u00fe\u00c5 S\u009b\u00d9\u0005)\u00b58J\u00ab4\n\u00b7\u0001\u0018\u0016\u00ae\u00dd\u0002\u00de\u008d\u00b5\u00fa\u00b6\u0090S\u00bb \u00b4\u00c1\u0096P\u0095";
                        var17_15 = "\u00a8\u00fc\u00e9\u0098j\u00bb\u00d6\u0083\u00b9\u008e\u00df \u0091\u00aa\u00e4\u00d1f\u00f6\u00d2Dp\u00d8&\u00d5y\u00eb$\u0010w\u00b2C\u0091\u0010qa\u0081[\u0096\u00bd&\u00beh\u00c6\u00f2\u00b5\u00e3bL\u00c8\u0010xB\u00b2\u00954\u0094\u0004d\u009f\u00a0\u00f8\u00a0\u00a0\u00d69\u0005(-\u00d8\u0094\u0088\u0016\u00ba1\u001f\u00d9t\u00db\u0018\u00cet\u00bf\u00a9\u0005dq\u00bd+p\u00b9\u00f1t\n\u0017\u00a2C\t\u0015\u00fc|\u0099\u008e\u00bc\u008e\u00c0\u00f7a \u00bd\u00ed\u00b5\u00fe\u00b6\u00e1\u00eaKM\u00cb5\u001c\u00ad\u0099\u00d5\u00ae'\u00b6\u00fc~\u00fd\u00ca\u00ed\u00cb\u0001\u0015\u00da\u00e7\u00e7\u0094\u00beo\u0018\u00db]\u009c\u00f8\u00c0\u0084\u0084s\u00cf\u009eH.>\u0014M\u0010\u00ae\u00cd\u00b5\u008bv\u00da\u00ff\u00b6\u0018\u00de\u00a7\u00ff\tKq\u00bf\u00c3O\u0015D\u008by\u00a6\u00a1\u00b9\u00e1\u0002\u00fb\u00aeN8\u00ac\u0016 \u00fcLW\u00bb\u008b\u00de<\u0091\u00fe\u00d4\u0007\u00f7\u0083\u00f4s\u00d7_c\u00d0\u00b4\u0091i\u009e\u00e9\u00ba%p\u00bcL\u0015\u00ef:(0\u00fc\u008c\u00d4\u00faqYX\u00b9\u0097\u0095\u001a\u00fb0\u0004\u0014\u00b4\u00a3\u00c1;\u0092\u00fc\u00d9\u00b0\u00b4\u00e8|\u00a0Q\u00ad\u00e4\u00c0\u00a5\u00dd9Y\u009c\u0001_\u00dd 3\u00f0_\u00baZ\u00d8\u0013\u001bk\u00e8\u00bd\u00ac\u00cb\u00cb\u00b6\u00a0X\u00cf\u00d9\u0098i\u008c\u0004;\u00f8\u00b2\u00ec`\u00f2\u00d1\ItemScroller(\u00f0\u00ee+\u00c16\u001aI\u00bd\u00cf\u0094/A\u0002{6\u00b3\u00c0\u00af&\u000fB\u009d\u00c3\u00c7\u00b74\u00f2\u00e2&&\u0004ln\u00f8\u00f4Z1\u00c4\u00dd<\u0018)\u00b0\u0089\u00c1\u00ffA\u00dc\u00a4\"E\u00d4\u0016c\u008f\u0001K:8Kf{\u00ac\u00e8h \u00f2\u0014\u00b4%\u00a2\u00f3LeS\u00abN\u00d7\u0099\u0011\u00be\u00fb&\u00d2\u0083UF\u001c\u0094x\u00a9\n\u00d50\u0006\u00a3\u001f\u00a8 GGJ\u00ac\u00f7\u00ed\u009f \u0096\u00bf\u00fc\u00843\u00e0b\u00a8\u008a\u00e0\u0094Sz\u00f3\u00e2}\u00dd\u0089\u009e\u0004\u00abF\u00bb] <\u00f3mQb\u00d3\u00e40\u00e0\u00cd\u0089\u009a\u00bb\t\n\u0084\u00adk(\u0006*X\u0011\u0003%\u00e9b\r\u00f43\u001b\u00ea\u0018\u00ffD\u00c7\u00a3gU\u009d\u00c4p\u00c0\u00132\u0094\u0018TM\u00924\u00fc\u00e0\u0085E\u008d\u00a1\u0010\u00bf\u0089[\u00ba\u00f3\u00f4D\u00e8Y4E\u00fd\n\u0098\u0013\u0091 NK\u0090\u0081J\u000e\u00f6\nre\u008bw\u00d5\u00c4\u00b4\u00e1{\u00f0\u00ff\u00b8\u0081\u00eb\u00ab\u00b4\u00bd\u0015s^\u0003\u008e\u0084\u0085 \u0012\u00c6 |`\u00ef\u00ab\u00f0D@\u007f\u001d\u0096\u00b4\u0089\u0099\u00f1YN\u009f\u00a3\u0091e\u00cf8\u001d\u00ace\u00a3 \u00ad@8\u00ac\u00f7\u00b52\u00a0\u001b\u00ee\u00da\u00ba\u00d1\u00ee\u0099\u00ef\u00f6f\u0012g&\u0000sQ\u00e850~\u00d7Z\u00e5\u00c7\u00c2\u00d3\u00f1i\u00bf\u00f7\u00bc\u00a6\u00ea0\u00ef!\u00ee\u00a1\n'\u00dd`E\\B\u00cd0\u00f6y3\u008c(t\u00f4\u009f1Og\u00c6\u001c/;\u0092\u00bc\u00c2\u0080\u00aeR\u00bay\u00d4\u00e6\u00c7\u00e1\u00b0a\u00d0\u00e9\u00f6LF\u00c1v\u0006I\u0094z%\u008c\u009e\u00dc,\u0018^*\u00a8\u00f5]P\u00f3\u00fdR\u00d6/O-\u00d1\\\u00cb)z\u00e5w\u00dd\u008f\u00ff2 \u009ddji\u0004\u00dfw\u00d5\u008b\u0012\u00ba<]T\u0006\r\u008c\u0089\u00a8\u00ac\u00cbR*\u00d7\u00d3\u00cdZ0\u001a\u00dc\u009a\u009c8\u00cf\u00e6\u00c8(\u00da'\u00d7\u00c9\u0011\u00c6\u0092\u00d5Y\u00db\u0098\u00c2\u00a7\u00ad\u00f0\u007f\u008d[ZZ\u009f\u00e7\f\u00ce\u008c\u0099\u001c\u00af\u00d7\u00df\u0080\u00d9g\u00d9g\u00abu\u00d9\n\u0098\u0005\u0011\u0095#z\u0014\u008a\u008b\u00cc/\u0002Hp\u0084\u007f<wt\u00e1Og\u0015\u00be\u00d3i\u0004\u00ea|\u00c3I\u0084\u00d7L\u009c\u0082a\u001358B\u00ac$;\tS\\G\u00d9\u00fb,\u008d\u00a1\u00aa\u00a3C\u00e3\u00d2\u00b4\u00b4\u00e6j\u009dH\u00b2\u0082^\u00d0T\u0093\u0011\u0005\u00b5x\u00b0\u00e4T\u00b8\u0081\u00a2&\u00e6r\u00ff\u00af\u00c0\u008a\u00f8\u00e95\u0083M\"S\u00f22M\u0083\u00c0\u00a7\u0000\u00b1\u00f6\u008f;\u001f\u0003o\u00c1\u00ae\u00d5\u00d0\r\u00a2\u00ce\u00cb2\u0098\u00a9}\u00a1>S\u00c3\u00be* \u00f9\u00ad\u00c7\u0000\u0011doXuH\u001d\u0099\u00e1{6\u0097?\u00ac\u0005\u0088\u0091\u00d7\u00b4\u008c\u0094p\u0001\u008b\u00d7\u00b0u`(\u000b@C\u00e0\u00cf\f=\u0004\u0003&\u00cc:|\u00aa\u00f5\u0005\u008cM.>\u009923C\u00d9\u0015\u00b6\u00fbZ\u00d82\ExtraTab\u008e;[\u00f5\u008f\u0005\u00c6h\u00c9\u00d91\r\u00ec\u00bbK\u001b\u00b8{C\u0015\u00db\u00c2E\u0095\u0015\u00dc\u00f7\u00b3+i;\u00b8\u0005Q>\u0087\u00ac*\u00d8S(\u00f1v.\u00a0\u00d4\u00997\u00dd\u00f4B7\u00e8q\u0087w\u00d2O\u008c\u00f8\u00eb\u0000N^+\u00beX\u001a\u009bI\u00e8\u00f6\n\u00f8\u0005\u00ce\u00db\u00f0&=\u00de\u0017\u009f\u00ef\u0017n\u00c5\u00ccH\u00f8s\u0019\u000f\u00d1]\u001aB\u0006\u00f6\u00fb\u00a1N\u0092t|\u00c4,\u00b8x\u001a\b\u00ee\u0018\u00f7\u00a9k\u00e94\u008f2\u00bb\u0092\u00a0\u007f\u0099\u00ac\u00ba\u00e3b\u00cd\u00f4G\u00d4\u000e\u009b\u00fe\u00c5 S\u009b\u00d9\u0005)\u00b58J\u00ab4\n\u00b7\u0001\u0018\u0016\u00ae\u00dd\u0002\u00de\u008d\u00b5\u00fa\u00b6\u0090S\u00bb \u00b4\u00c1\u0096P\u0095".length();
                        var14_16 = 32;
                        var13_17 = -1;
lbl32:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_17;
                            EnumHolder137 = var15_14.substring(EnumHolder136, EnumHolder136 + var14_16);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl37:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = InventoryManager.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "\u0089N\u00e2\u00c2\u00e41H\u001aZ\u00a1L\u00c0P~\u00de\u00b1\u00ac\u00ee!&\u00e9g\u008d\u00db \u00cf\u0004)\u00dbI\u0004`UG1\u00e0\u00bf\u0095\n\u0094~\u00b7\u00ff\u0094\u000b\f\bR\u00822\u0090N\u00fcbQz\u009b";
                            var17_15 = "\u0089N\u00e2\u00c2\u00e41H\u001aZ\u00a1L\u00c0P~\u00de\u00b1\u00ac\u00ee!&\u00e9g\u008d\u00db \u00cf\u0004)\u00dbI\u0004`UG1\u00e0\u00bf\u0095\n\u0094~\u00b7\u00ff\u0094\u000b\f\bR\u00822\u0090N\u00fcbQz\u009b".length();
                            var14_16 = 24;
                            var13_17 = -1;
lbl46:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_17;
                                EnumHolder137 = var15_14.substring(RenderUtil08, RenderUtil08 + var14_16);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl51:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = InventoryManager.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl63:
                        // 1 sources

                        ** continue;
                    }
                }
                InventoryManager.c = var18_12;
                InventoryManager.d = new String[32];
                InventoryManager.i = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v11 = v11;
                    v11[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[32];
                var3_22 = 0;
                var4_23 = "\u00ab\u0018\u009f\u00e5nHS\u00ec\u00e3,WatermarkWidget\u00a0\u00dd\u00b6\u00fb\u00ff\u008f\u00f3\u0019ma\u00de9\u0097z\u0090\u0099@\u00b3P\u00f19\u0097\u00ec\u0098\u00f2>t\u00c6\u00e8_\u00bd}P\u00cd\u00a5O{\u00a4\u0089\u00cc1\u00a4/\u008b\u00dc\u00b1\u001b6\u00deU\u0085j2\u00b0\u00b2\u0081\u0093\u0012W>\u00d6\u00a7\u00e0|T\u00c0(\u00e6\u009e!cZ\u0097\u00d6\u009c\u00f5(o\u0016\u00ddA\u00fc!\u00bd\u00db\u00cd:6\u009f\u00bf/l\u00f7\u00ca\u00064\u00e9\u0088\u00f4^\u001b\u00efX\u0010DW}\u0017\u0081\u0013i(Sj+\u00af \u009b\u008d\u008b\u00ab\u00e6~[a\u00d3\u00cc\u00975b@A`\u0013k_<5(0@e\u008f\u00c2\u00e9\u00bb\u00f3G;\u00a8!\u00b4z6\n\u00fa7V\u001c\u0003/\u00e2A-p\u001c\u0086\u00f1\u00cbR\u00c6}<\u00ed)\u0098h\u00d3\u0012\u00e0a\b\u0096\u0011\u00f9\u0015eg\u0016m\u00ab_;\u0013\u001eI\u00ae6/\u0007\u000f\u0010z\u00cf\u000f\u00e3\u00caM\u0083c\u00a3\u00c9\u001e:\u009a\u0006R\u00a4\u0001$Q\u00b3\u00ee\u00f2\u00de\t\u00a1\u00f7\u00b8";
                var5_24 = "\u00ab\u0018\u009f\u00e5nHS\u00ec\u00e3,WatermarkWidget\u00a0\u00dd\u00b6\u00fb\u00ff\u008f\u00f3\u0019ma\u00de9\u0097z\u0090\u0099@\u00b3P\u00f19\u0097\u00ec\u0098\u00f2>t\u00c6\u00e8_\u00bd}P\u00cd\u00a5O{\u00a4\u0089\u00cc1\u00a4/\u008b\u00dc\u00b1\u001b6\u00deU\u0085j2\u00b0\u00b2\u0081\u0093\u0012W>\u00d6\u00a7\u00e0|T\u00c0(\u00e6\u009e!cZ\u0097\u00d6\u009c\u00f5(o\u0016\u00ddA\u00fc!\u00bd\u00db\u00cd:6\u009f\u00bf/l\u00f7\u00ca\u00064\u00e9\u0088\u00f4^\u001b\u00efX\u0010DW}\u0017\u0081\u0013i(Sj+\u00af \u009b\u008d\u008b\u00ab\u00e6~[a\u00d3\u00cc\u00975b@A`\u0013k_<5(0@e\u008f\u00c2\u00e9\u00bb\u00f3G;\u00a8!\u00b4z6\n\u00fa7V\u001c\u0003/\u00e2A-p\u001c\u0086\u00f1\u00cbR\u00c6}<\u00ed)\u0098h\u00d3\u0012\u00e0a\b\u0096\u0011\u00f9\u0015eg\u0016m\u00ab_;\u0013\u001eI\u00ae6/\u0007\u000f\u0010z\u00cf\u000f\u00e3\u00caM\u0083c\u00a3\u00c9\u001e:\u009a\u0006R\u00a4\u0001$Q\u00b3\u00ee\u00f2\u00de\t\u00a1\u00f7\u00b8".length();
                var2_25 = 0;
                while (true) {
                    var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                    v12 = var6_21;
                    v13 = var3_22++;
                    v14 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl90:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_25 < var5_24) ** continue;
                    var4_23 = "d\u00e7$\u00a0\u0094%\u0001\u00b5\u00dbj\u00cafh\u00a0\u007f\u00b6";
                    var5_24 = "d\u00e7$\u00a0\u0094%\u0001\u00b5\u00dbj\u00cafh\u00a0\u007f\u00b6".length();
                    var2_25 = 0;
                    while (true) {
                        var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                        v12 = var6_21;
                        v13 = var3_22++;
                        v14 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl103:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_25 < var5_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v14;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v16 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl116:
                // 1 sources

                ** continue;
            }
        }
        InventoryManager.f = var6_21;
        InventoryManager.g = new Integer[32];
        6279781169716762054L ^ var20;
        var37_29 = new KProperty[7];
        655809692027196234L ^ var20;
        6691703099022985286L ^ var20;
        var37_29[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(InventoryManager.class, "openManager", "getOpenManager()Lsu/catlean/LambdaFn42;", 0));
        6984626030303275404L ^ var20;
        6412929046735017582L ^ var20;
        var37_29[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(InventoryManager.class, "cleanerList", "getCleanerList()Lsu/catlean/api/setting/values/ItemsValue;", 0));
        8788101573554791631L ^ var20;
        5043830458875037492L ^ var20;
        var37_29[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(InventoryManager.class, "actionDelay", "getActionDelay()I", 0));
        2306606621539802774L ^ var20;
        2870307525126555344L ^ var20;
        var37_29[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(InventoryManager.class, "clicksPerAction", "getClicksPerAction()I", 0));
        4030351483358082204L ^ var20;
        3737599948607510134L ^ var20;
        var37_29[4] = Reflection.property1(new PropertyReference1Impl(InventoryManager.class, "cleaner", "getCleaner()Lsu/catlean/EnumHolder150;", 0));
        6653679595569855984L ^ var20;
        4993596791182325306L ^ var20;
        var37_29[5] = Reflection.property1(new PropertyReference1Impl(InventoryManager.class, "cleanerDelay", "getCleanerDelay()I", 0));
        8370816056843263068L ^ var20;
        5837622844300861801L ^ var20;
        9153936497316566613L ^ var20;
        var37_29[6] = Reflection.property1(new PropertyReference1Impl(InventoryManager.class, "cleanChests", "getCleanChests()Z", 0));
        InventoryManager.z = var37_29;
        InventoryManager.M = new InventoryManager(var26_3);
        6888576279540541917L ^ var20;
        841471341940695913L ^ var20;
        InventoryManager.q = SettingFactory.w(InventoryManager.M, "open-manager", (byte)var34_7, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Lkotlin/Unit;)(), null, var35_8, null, 12, var36_9, null);
        7127602295732593907L ^ var20;
        125073652651434481L ^ var20;
        InventoryManager.X = SettingFactory.M((ModuleApi)InventoryManager.M, "cleaner-list", new ItemsValue(var24_2, null, 1, null), null, null, var28_4, 12, null);
        3949242749866685297L ^ var20;
        2843296043030998472L ^ var20;
        4308017209022336812L ^ var20;
        InventoryManager.L = SettingFactory.o(InventoryManager.M, "action-delay", 0, new IntRange(0, 10), var22Fixall, null, null, 24, null);
        5131626591880672245L ^ var20;
        1200002258818921293L ^ var20;
        InventoryManager.o = SettingFactory.o(InventoryManager.M, "click-per-action", 1, new IntRange(1, 3), var22Fixall, null, null, 24, null);
        6383813744671785215L ^ var20;
        125073652651434481L ^ var20;
        InventoryManager.C = SettingFactory.M((ModuleApi)InventoryManager.M, "cleaner", EnumHolder150.OFF, null, null, 12, null, var30_5);
        1043347216256652564L ^ var20;
        668799472263691908L ^ var20;
        4920858519999517524L ^ var20;
        3796000081652992920L ^ var20;
        InventoryManager.N = SettingFactory.o(InventoryManager.M, "cleaner-delay", 50, new IntRange(0, 500), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 8, null);
        3857294416917662702L ^ var20;
        InventoryManager.x = SettingFactory.R(InventoryManager.M, "clean-chests", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 4, var32_6, null);
        InventoryManager.v = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5F5;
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
                throw new RuntimeException("su/catlean/InventoryManager", exception);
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
            InventoryManager.d[n11] = InventoryManager.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InventoryManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/InventoryManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1F0C;
        if (g[n11] == null) {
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
                throw new RuntimeException("su/catlean/InventoryManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InventoryManager.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = InventoryManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/InventoryManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InventoryManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InventoryManager.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

