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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Block;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShovelItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.ItemUtil04;
import su.catlean.ItemUtil05;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.GuiMove;
import su.catlean.mixins.accessors.InteractionManagerAccessor;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.ReflectionUtil143;
import su.catlean.EnumHolder134;
import su.catlean.EntityUtil31;
import su.catlean.IClientService;

public final class ItemUtil
implements IClientService {
    @NotNull
    public static final ItemUtil I;
    private static int G;
    private static int v;
    private static int[] e;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private ItemUtil() {
    }

    @Flow
    private final void W(SendPacket sendPacket) {
        block5: {
            int n10;
            block4: {
                long l10 = a ^ 0x7252DC664A5L;
                int n11 = 37;
                try {
                    try {
                        n10 = sendPacket.getPacket() instanceof UpdateSelectedSlotC2SPacket;
                        if (n11 == 0) break block4;
                        if (n10 == 0) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n10 = ((UpdateSelectedSlotC2SPacket)sendPacket.getPacket()).getSelectedSlot();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            G = n10;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final int N(@NotNull Item item, boolean offHand, long a) {
        block23: {
            block24: {
                block21: {
                    block22: {
                        block19: {
                            EnumHolder135 = a = ItemUtil.a ^ a;
                            var5_4 = EnumHolder135 ^ 13177556093048L;
                            Proxy = EnumHolder135 ^ 45555265943723L;
                            var7_5 = (int)(Proxy >>> 48);
                            var8_6 = (int)(Proxy << 16 >>> 48);
                            var9_7 = (int)(Proxy << 32 >>> 32);
                            Intrinsics.checkNotNullParameter(item, (String)ItemUtil.a("a", (int)10743, (long)(6115730338857793022L ^ a)));
                            var11_8 = 0;
                            var10_9 = ReflectionInterop.a("A", (long)-3811861169298966467L, (long)a);
                            var12_10 = 0;
                            while (var12_10 < ItemUtil.b("o", (int)16859, (long)(2047541265433223155L ^ a))) {
                                block17: {
                                    block18: {
                                        block20: {
                                            ShaderManager = Mc.H((short)((short)var7_5), (short)((short)var8_6), (int)var9_7).player;
                                            Intrinsics.checkNotNull(ShaderManager);
                                            Intrinsics.checkNotNullExpressionValue(ShaderManager.getInventory().getStack(var12_10), (String)ItemUtil.a("a", (int)14043, (long)(6364158196107979481L ^ a)));
                                            try {
                                                try {
                                                    Internal36 = var10_9;
                                                    if (a < 0L) break block17;
                                                    if (Internal36 != false) break block18;
                                                    ReflectionUtil156 = (int)Intrinsics.areEqual(var13_11.getItem(), item);
                                                    EnumHolder136 = var10_9;
                                                    if (a >= 0L) {
                                                        if (EnumHolder136 != false) break block19;
                                                    }
                                                    ** GOTO lbl53
                                                }
                                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (ReflectionUtil156 == 0) break block20;
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            var11_8 += var13_11.getCount();
                                        }
                                        ++var12_10;
                                    }
                                    Internal36 = var10_9;
                                }
                                if (Internal36 == false) continue;
                            }
                            RenderUtil08 = Mc.f((long)var5_4).currentScreenHandler.getCursorStack().getItem();
                            ItemUtil10 = item;
                            if (a < 0L) ** GOTO lbl84
                            ReflectionUtil156 = Intrinsics.areEqual(RenderUtil08, ItemUtil10);
                        }
                        try {
                            try {
                                EnumHolder136 = var10_9;
lbl53:
                                // WatermarkWidget sources

                                if (a > 0L) {
                                    if (EnumHolder136 != false) break block21;
                                    if (ReflectionUtil156 == 0) break block22;
                                }
                                ** GOTO lbl75
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ++ItemUtil.v;
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    ReflectionUtil156 = (int)offHand;
                }
                try {
                    try {
                        try {
                            EnumHolder136 = var10_9;
lbl75:
                            // WatermarkWidget sources

                            if (EnumHolder136 != false) break block23;
                            if (ReflectionUtil156 == 0) break block24;
                        }
                        catch (NoWhenBranchMatchedException v12) {
                            throw new NoWhenBranchMatchedException();
                        }
                        RenderUtil08 = Mc.f(var5_4).getOffHandStack().getItem();
                        ItemUtil10 = item;
lbl84:
                        // WatermarkWidget sources

                        ReflectionUtil156 = Intrinsics.areEqual(RenderUtil08, ItemUtil10);
                        if (var10_9 != false) break block23;
                    }
                    catch (NoWhenBranchMatchedException v13) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (ReflectionUtil156 == 0) break block24;
                }
                catch (NoWhenBranchMatchedException v14) {
                    throw new NoWhenBranchMatchedException();
                }
                var11_8 += Mc.f(var5_4).getOffHandStack().getCount();
            }
            ReflectionUtil156 = var11_8;
        }
        return ReflectionUtil156;
    }

    public static int v(ItemUtil dk2, Item item, boolean bl2, int n10, Object object, long l10) {
        int n11;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x230625B4E70DL;
                CallSite callSite = ReflectionInterop.a("A", (long)-5725848461471755833L, (long)l10);
                try {
                    n11 = n10 & WatermarkWidget;
                    if (callSite == false) break block2;
                    if (n11 == 0) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = false;
            }
            n11 = dk2.N(item, bl2, l11);
        }
        return n11;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final int P(long a, @NotNull Item item) {
        block14: {
            block12: {
                var4_3 = (a = ItemUtil.a ^ a) ^ 110540200103965L;
                Intrinsics.checkNotNullParameter(item, (String)ItemUtil.a("a", (int)6367, (long)(7186664134177758389L ^ a)));
                var7_4 = 0;
                var8_5 = 0;
                var9_6 = Mc.f((long)var4_3).currentScreenHandler.slots.size();
                var6_7 = ReflectionInterop.a("A", (long)6025510979250729680L, (long)a);
                block6: while (var8_5 < var9_6) {
                    EnumHolder135 = Mc.f((long)var4_3).currentScreenHandler.getSlot(var8_5).getStack();
                    Proxy = EnumHolder135;
                    Intrinsics.checkNotNullExpressionValue(EnumHolder135, (String)ItemUtil.a("a", (int)14043, (long)(6364262868727673532L ^ a)));
                    do {
                        block10: {
                            block11: {
                                block13: {
                                    var10_8 = Proxy;
                                    try {
                                        try {
                                            ShaderManager = var6_7;
                                            if (a < 0L) break block10;
                                            if (ShaderManager == false) break block11;
                                            Internal36 = (int)Intrinsics.areEqual(var10_8.getItem(), item);
                                            ReflectionUtil156 = var6_7;
                                            if (a > 0L) {
                                                if (ReflectionUtil156 == false) break block12;
                                            }
                                            ** GOTO lbl48
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (Internal36 == 0) break block13;
                                    }
                                    catch (NoWhenBranchMatchedException EnumHolder137) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ++var7_4;
                                }
                                ++var8_5;
                            }
                            ShaderManager = var6_7;
                        }
                        if (ShaderManager != false) continue block6;
                        Proxy = Mc.f((long)var4_3).currentScreenHandler.getCursorStack();
                    } while (a <= 0L);
                }
                Internal36 = Intrinsics.areEqual(Proxy.getItem(), item);
            }
            try {
                ReflectionUtil156 = var6_7;
lbl48:
                // WatermarkWidget sources

                if (ReflectionUtil156 == false) break block14;
                if (Internal36 != 0) {
                    // empty if block
                }
            }
            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                throw new NoWhenBranchMatchedException();
            }
            Internal36 = ++var7_4;
        }
        return Internal36;
    }

    public final int G(long a10, @NotNull ItemUtil04 searcher) {
        int n10;
        block7: {
            long l10 = (a10 = a ^ a10) ^ 0x5F6B295495C3L;
            CallSite callSite = ReflectionInterop.a("A", (long)-7619860025724602610L, (long)a10);
            Intrinsics.checkNotNullParameter(searcher, (String)((Object)ItemUtil.a("a", (int)18233, (long)(0x49A8F882D7FA8681L ^ a10))));
            int n11 = 0;
            CallSite callSite2 = callSite;
            int n12 = 0;
            while (n12 < ItemUtil.b("o", (int)20774, (long)(0x3187F2D8DE8092BAL ^ a10))) {
                CallSite callSite3;
                block5: {
                    block6: {
                        block8: {
                            ItemStack itemStack;
                            Intrinsics.checkNotNullExpressionValue(Mc.f(l10).getInventory().getStack(n12), (String)((Object)ItemUtil.a("a", (int)14043, (long)(0x58525CBE17B07762L ^ a10))));
                            try {
                                try {
                                    callSite3 = callSite2;
                                    if (a10 <= 0L) break block5;
                                    if (callSite3 == false) break block6;
                                    n10 = searcher.a(itemStack) ? 1 : 0;
                                    if (callSite2 == false) break block7;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (n10 == 0) break block8;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            n11 += itemStack.getCount();
                        }
                        ++n12;
                    }
                    callSite3 = callSite2;
                }
                if (callSite3 != false) continue;
            }
            n10 = n11;
        }
        return n10;
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final SearchInvResult J(long a, @NotNull ItemUtil04 searcher) {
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

    /*
     * Exception decompiling
     */
    @NotNull
    public final SearchInvResult q(int a, short a, char a, @NotNull ItemUtil04 searcher) {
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

    @NotNull
    public final SearchInvResult o(long a10, @NotNull List items) {
        long l10 = (a10 = a ^ a10) ^ 0x5CBB68798075L;
        Intrinsics.checkNotNullParameter(items, (String)((Object)ItemUtil.a("a", (int)4834, (long)(0x60795377F5E965E5L ^ a10))));
        return this.J(l10, arg_0 -> ItemUtil.b(items, arg_0));
    }

    @NotNull
    public final SearchInvResult b(@NotNull Item[] items, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x4ADAF4F907BDL;
        Intrinsics.checkNotNullParameter(items, (String)((Object)ItemUtil.a("a", (int)4834, (long)(0x607945166969E22DL ^ a10))));
        return this.J(l10, arg_0 -> ItemUtil.s(items, arg_0));
    }

    @NotNull
    public final SearchInvResult e(long a10, @NotNull List items) {
        long l10 = (a10 = a ^ a10) ^ 0x1409C7E5F413L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(items, (String)((Object)ItemUtil.a("a", (int)12576, (long)(0x27CDED1C65D1B04AL ^ a10))));
        return this.q(n10, (short)n11, (char)n12, arg_0 -> ItemUtil.a(items, arg_0));
    }

    @NotNull
    public final SearchInvResult Q(int a10, short a11, @NotNull Item[] items, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x7B651EC56420L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(items, (String)((Object)ItemUtil.a("a", (int)4834, (long)(0x60793E8FB6CC83B6L ^ l10))));
        return this.q(n10, (short)n11, (char)n12, arg_0 -> ItemUtil.W(items, arg_0));
    }

    @NotNull
    public final SearchInvResult d(long a10, @NotNull List blocks) {
        Collection<Object> collection3;
        ItemUtil dk2;
        long l10;
        block3: {
            l10 = (a10 = a ^ a10) ^ 0xEAD67CF17BDL;
            CallSite callSite = ReflectionInterop.a("A", (long)3157199684405598452L, (long)a10);
            Intrinsics.checkNotNullParameter(blocks, (String)((Object)ItemUtil.a("a", (int)11849, (long)(0x462A3F41D21DD286L ^ a10))));
            Iterable iterable = blocks;
            dk2 = this;
            boolean bl2 = false;
            CallSite callSite2 = callSite;
            Iterable iterable2 = iterable;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, (int)ItemUtil.b("o", (int)12631, (long)(0x1FF185F6B334CFB4L ^ a10))));
            boolean bl3 = false;
            block0: for (Collection<Object> collection3 : iterable2) {
                do {
                    Collection<Object> collection4 = collection3;
                    collection3 = collectioPhaseWidget;
                    Block block = (Block)collection4;
                    if (callSite2 == false) {
                        Collection<Object> collection5 = collection3;
                        boolean bl4 = false;
                        collection5.add(block.asItem());
                        if (callSite2 == false) continue block0;
                    }
                    break block3;
                    collection3 = collectioPhaseWidget;
                } while (a10 <= 0L);
            }
        }
        return dk2.o(l10, (List)collection3);
    }

    @NotNull
    public final SearchInvResult d(@NotNull Block[] blocks, char a10, long a11) {
        Collection collection;
        ItemUtil dk2;
        long l10;
        block3: {
            long l11 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
            l10 = l11 ^ 0x5A3E8EFA18D1L;
            Intrinsics.checkNotNullParameter(blocks, (String)((Object)ItemUtil.a("a", (int)11849, (long)(0x462A6BD23B28DDEAL ^ l11))));
            Block[] blockArray = blocks;
            dk2 = this;
            boolean bl2 = false;
            Block[] blockArray2 = blockArray;
            Collection collectioPhaseWidget = new ArrayList(blockArray.length);
            CallSite callSite = ReflectionInterop.a("A", (long)2620811023728100624L, (long)l11);
            boolean bl3 = false;
            for (Block block : blockArray2) {
                collection = collectioPhaseWidget;
                Block block2 = block;
                if (callSite != false) {
                    Collection collection3 = collection;
                    boolean bl4 = false;
                    collection3.add(block2.asItem());
                    if (callSite != false) continue;
                }
                break block3;
            }
            collection = collectioPhaseWidget;
            if (a10 >= '\u0000') {
            }
        }
        return dk2.o(l10, (List)collection);
    }

    @NotNull
    public final SearchInvResult r(long a10, @NotNull List blocks) {
        Collection<Object> collection3;
        ItemUtil dk2;
        long l10;
        block3: {
            l10 = (a10 = a ^ a10) ^ 0x6C91318EE511L;
            CallSite callSite = ReflectionInterop.a("A", (long)-5828571842201510856L, (long)a10);
            Intrinsics.checkNotNullParameter(blocks, (String)((Object)ItemUtil.a("a", (int)11849, (long)(0x462A5FE91E59564AL ^ a10))));
            CallSite callSite2 = callSite;
            Iterable iterable = blocks;
            dk2 = this;
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, (int)ItemUtil.b("o", (int)25702, (long)(0x15910742DACA1E4AL ^ a10))));
            boolean bl3 = false;
            block0: for (Collection<Object> collection3 : iterable2) {
                do {
                    Collection<Object> collection4 = collection3;
                    collection3 = collectioPhaseWidget;
                    Block block = (Block)collection4;
                    if (callSite2 == false) {
                        Collection<Object> collection5 = collection3;
                        boolean bl4 = false;
                        collection5.add(block.asItem());
                        if (callSite2 == false) continue block0;
                    }
                    break block3;
                    collection3 = collectioPhaseWidget;
                } while (a10 <= 0L);
            }
        }
        return dk2.e(l10, (List)collection3);
    }

    @NotNull
    public final SearchInvResult A(long a10, @NotNull Block[] blocks) {
        Collection collection;
        ItemUtil dk2;
        long l10;
        block3: {
            l10 = (a10 = a ^ a10) ^ 0x4A4B583468EBL;
            Intrinsics.checkNotNullParameter(blocks, (String)((Object)ItemUtil.a("a", (int)19136, (long)(0x64E6746AB89F3F32L ^ a10))));
            Block[] blockArray = blocks;
            dk2 = this;
            CallSite callSite = ReflectionInterop.a("A", (long)2451347278841430858L, (long)a10);
            boolean bl2 = false;
            Block[] blockArray2 = blockArray;
            Collection collectioPhaseWidget = new ArrayList(blockArray.length);
            boolean bl3 = false;
            for (Block block : blockArray2) {
                collection = collectioPhaseWidget;
                Block block2 = block;
                if (callSite != false) {
                    Collection collection3 = collection;
                    boolean bl4 = false;
                    collection3.add(block2.asItem());
                    if (callSite != false) continue;
                }
                break block3;
            }
            collection = collectioPhaseWidget;
            if (a10 >= 0L) {
            }
        }
        return dk2.e(l10, (List)collection);
    }

    public final void f(int n10, int n11, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ a;
        long l11 = l10 ^ 0x5EA31CB27E70L;
        v = Mc.f(l11).getInventory().getSelectedSlot();
    }

    public final void q(long l10) {
        int n10;
        block4: {
            block5: {
                long l11 = (l10 = a ^ l10) ^ 0xC7E7D13ADE3L;
                int n11 = (int)(l11 >>> 56);
                int n12 = (int)(l11 << 8 >>> 32);
                int n13 = (int)(l11 << 40 >>> 40);
                CallSite callSite = ReflectionInterop.a("A", (long)2938273579319609736L, (long)l10);
                try {
                    try {
                        n10 = v;
                        if (callSite == false) break block4;
                        if (n10 == -1) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.W((byte)n11, v, n12, n13);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n10 = -1;
        }
        v = n10;
    }

    public final void T(long a10, int slot) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x4CC7244E7568L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 40);
        int n12 = (int)(l11 << 56 >>> 56);
        long l12 = l10 ^ 0x5D89B7D711C1L;
        int n13 = (int)(l12 >>> 56);
        int n14 = (int)(l12 << 8 >>> 32);
        int n15 = (int)(l12 << 40 >>> 40);
        this.f(n10, n11, (byte)n12);
        this.W((byte)n13, slot, n14, n15);
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final SearchInvResult M(@NotNull ItemUtil04 searcher, long a, @NotNull EnumHolder134 mode) {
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

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    public final boolean c(@NotNull ItemUtil04 searcher, long a10, @NotNull EnumHolder134 mode, byte a11, @NotNull Function0 action) {
        SearchInvResult s12;
        int n10;
        int n11;
        int n12;
        block24: {
            SearchInvResult s13;
            CallSite callSite;
            block22: {
                int n13;
                int n14;
                int n15;
                block23: {
                    long l10;
                    long l11 = l10 = (a10 << 8 | (long)a11 << 56 >>> 56) ^ a;
                    long l12 = l11 ^ 0x17BD82D8C077L;
                    long l13 = l11 ^ 0x5D9BB741C271L;
                    n15 = (int)(l13 >>> 32);
                    n14 = (int)(l13 << 32 >>> 48);
                    n13 = (int)(l13 << 48 >>> 48);
                    long l14 = l11 ^ 0x3A4DF5830923L;
                    n12 = (int)(l14 >>> 32);
                    n11 = (int)(l14 << 32 >>> 56);
                    n10 = (int)(l14 << 40 >>> 40);
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-2237451667178782276L, (long)l10);
                    Intrinsics.checkNotNullParameter(searcher, (String)((Object)ItemUtil.a("a", (int)9882, (long)(0x7EAA59BB05B0918CL ^ l10))));
                    callSite = callSite2;
                    Intrinsics.checkNotNullParameter((Object)mode, (String)((Object)ItemUtil.a("a", (int)29320, (long)(0x2D8D185A4EB7459FL ^ l10))));
                    Intrinsics.checkNotNullParameter(action, (String)((Object)ItemUtil.a("a", (int)28543, (long)(0x7F6F1647F724D87DL ^ l10))));
                    switch (ReflectionUtil143.h[mode.ordinal()]) {
                        case 1: 
                        case WatermarkWidget: {
                            SearchInvResult s14 = this.J(l12, searcher);
                            try {
                                try {
                                    boolean bl2 = s14.y();
                                    if (callSite == false) return bl2;
                                    if (!bl2) {
                                        return false;
                                    }
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.X(s14.I(), n12, (byte)n11, n10, mode, action);
                            return true;
                        }
                        case 3: 
                        case 4: {
                            SearchInvResult s15 = this.q(n15, (short)n14, (char)n13, searcher);
                            try {
                                try {
                                    boolean bl3 = s15.y();
                                    if (callSite == false) return bl3;
                                    if (!bl3) {
                                        return false;
                                    }
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.X(s15.I(), n12, (byte)n11, n10, mode, action);
                            return true;
                        }
                    }
                    SearchInvResult s16 = this.J(l12, searcher);
                    try {
                        try {
                            s13 = s16;
                            if (callSite == false) break block22;
                            if (!s13.y()) break block23;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.X(s16.I(), n12, (byte)n11, n10, mode, action);
                        return true;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                s13 = this.q(n15, (short)n14, (char)n13, searcher);
            }
            s12 = s13;
            try {
                try {
                    boolean bl4 = s12.y();
                    if (callSite == false) return bl4;
                    if (bl4) break block24;
                    return false;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.X(s12.I(), n12, (byte)n11, n10, mode, action);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    public final boolean Z(@NotNull Item item, @NotNull EnumHolder134 mode, @NotNull Function0 action, long a10) {
        Object object;
        int n10;
        int n11;
        int n12;
        block23: {
            CallSite callSite;
            int n13;
            int n14;
            int n15;
            block22: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0xB2912B0A7CEL;
                long l12 = l10 ^ 0x79165640F558L;
                n12 = (int)(l12 >>> 32);
                n11 = (int)(l12 << 32 >>> 56);
                n10 = (int)(l12 << 40 >>> 40);
                long l13 = l10 ^ 0x70B0CD15C655L;
                n15 = (int)(l13 >>> 32);
                n14 = (int)(l13 << 32 >>> 48);
                n13 = (int)(l13 << 48 >>> 48);
                CallSite callSite2 = ReflectionInterop.a("A", (long)2047927849046224719L, (long)a10);
                Intrinsics.checkNotNullParameter(item, (String)((Object)ItemUtil.a("a", (int)6367, (long)(0x63BC78703DB7D3A2L ^ a10))));
                callSite = callSite2;
                Intrinsics.checkNotNullParameter((Object)mode, (String)((Object)ItemUtil.a("a", (int)30204, (long)(0x11B255BCC45EBE86L ^ a10))));
                Intrinsics.checkNotNullParameter(action, (String)((Object)ItemUtil.a("a", (int)2536, (long)(0x3695DAEACBF94283L ^ a10))));
                switch (ReflectionUtil143.h[mode.ordinal()]) {
                    case 1: 
                    case WatermarkWidget: {
                        Item[] itemArray = new Item[]{item};
                        SearchInvResult s12 = this.b(itemArray, l11);
                        try {
                            try {
                                boolean bl2 = s12.y();
                                if (callSite != false) return bl2;
                                if (!bl2) {
                                    return false;
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.X(s12.I(), n12, (byte)n11, n10, mode, action);
                        return true;
                    }
                    case 3: 
                    case 4: {
                        Item[] itemArray = new Item[]{item};
                        SearchInvResult s13 = this.Q(n15, (short)n14, itemArray, n13);
                        try {
                            try {
                                boolean bl3 = s13.y();
                                if (callSite != false) return bl3;
                                if (!bl3) {
                                    return false;
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.X(s13.I(), n12, (byte)n11, n10, mode, action);
                        return true;
                    }
                }
                object = new Item[]{item};
                SearchInvResult s14 = this.b((Item[])object, l11);
                try {
                    try {
                        boolean bl4 = s14.y();
                        if (callSite != false) return bl4;
                        if (!bl4) break block22;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.X(s14.I(), n12, (byte)n11, n10, mode, action);
                    return true;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Item[] itemArray = new Item[]{item};
            object = this.Q(n15, (short)n14, itemArray, n13);
            try {
                try {
                    boolean bl5 = ((SearchInvResult)object).y();
                    if (callSite != false) return bl5;
                    if (bl5) break block23;
                    return false;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.X(((SearchInvResult)object).I(), n12, (byte)n11, n10, mode, action);
        return true;
    }

    /*
     * Exception decompiling
     */
    public final void X(int slot, int a, byte a, int a, @NotNull EnumHolder134 mode, @NotNull Function0 action) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [1[TRYBLOCK]], but top level block is 15[SWITCH]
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

    public final void N(int slot, char a10, int a11, int a12) {
        int n10;
        int n11;
        ClientPlayerInteractionManager clientPlayerInteractionManager;
        long l10;
        block6: {
            block5: {
                CallSite callSite;
                int n12;
                block4: {
                    long l11;
                    long l12 = l11 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                    long l13 = l12 ^ 0x781670133F8EL;
                    l10 = l12 ^ 0x16A294BB522EL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)5859061244872614507L, (long)l11);
                    try {
                        try {
                            clientPlayerInteractionManager = Mc.r(l13);
                            n11 = Mc.f((long)l10).currentScreenHandler.syncId;
                            n12 = slot;
                            callSite = ItemUtil.b("o", (int)16928, (long)(0x57E96C4E8A98C659L ^ l11));
                            if (callSite2 != false) break block4;
                            if (n12 >= callSite) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        n12 = slot;
                        callSite = ItemUtil.b("o", (int)19768, (long)(0x5A3F7A13C9E94948L ^ l11));
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                n10 = n12 + callSite;
                break block6;
            }
            n10 = slot;
        }
        clientPlayerInteractionManager.clickSlot(n11, n10, Mc.f(l10).getInventory().getSelectedSlot(), SlotActionType.SWAP, (PlayerEntity)Mc.f(l10));
    }

    public final void W(byte a10, int slot, int a11, int a12) {
        block18: {
            Object object;
            PlayerInventory playerInventory;
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            long l10;
            block19: {
                block20: {
                    int n15;
                    CallSite callSite;
                    long l11;
                    block16: {
                        block15: {
                            block17: {
                                Object object2;
                                block14: {
                                    long l12 = l10 = ((long)a10 << 56 | (long)a11 << 32 >>> 8 | (long)a12 << 40 >>> 40) ^ a;
                                    l11 = l12 ^ 0x4FED8F2B1AD9L;
                                    long l13 = l12 ^ 0x6D7F05D66A0AL;
                                    n14 = (int)(l13 >>> 48);
                                    n13 = (int)(l13 << 16 >>> 48);
                                    n12 = (int)(l13 << 32 >>> 32);
                                    long l14 = l12 ^ 0x548CEE8C11E8L;
                                    n11 = (int)(l14 >>> 32);
                                    n10 = (int)(l14 << 32 >>> 32);
                                    callSite = ReflectionInterop.a("A", (long)1853451594632506012L, (long)l10);
                                    try {
                                        try {
                                            try {
                                                n15 = 0;
                                                object2 = slot;
                                                if (callSite != false) break block14;
                                                if (n15 > object2) break block15;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            n15 = slot;
                                            if (callSite != false) break block16;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        object2 = ItemUtil.b("o", (int)16928, (long)(0x57E9350191088EAEL ^ l10));
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    if (n15 >= object2) break block17;
                                    n15 = 1;
                                    break block16;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            n15 = 0;
                            break block16;
                        }
                        n15 = 0;
                    }
                    try {
                        try {
                            try {
                                if (n15 == 0) break block18;
                                playerInventory = Mc.f(l11).getInventory();
                                object = callSite;
                                if (a10 < 0) break block19;
                                if (object != false) break block20;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (playerInventory.getSelectedSlot() == slot) break block18;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        playerInventory = Mc.f(l11).getInventory();
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                object = slot;
            }
            playerInventory.setSelectedSlot((int)object);
            ClientPlayerInteractionManager clientPlayerInteractionManager = Mc.H((short)((short)n14), (short)((short)n13), (int)n12).interactionManager;
            Intrinsics.checkNotNull(clientPlayerInteractionManager, (String)((Object)ItemUtil.a("a", (int)18655, (long)(0x6AC9BC0CAAFF0670L ^ l10))));
            ((InteractionManagerAccessor)clientPlayerInteractionManager).setCarriedIndex(slot);
            this.f(slot, n11, n10);
        }
    }

    public final void f(int slot, int a10, int a11) {
        block4: {
            long l10 = ((long)a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
            long l11 = l10 ^ 0x2CE62C08E79DL;
            int n10 = (int)(l11 >>> 48);
            int n11 = (int)(l11 << 16 >>> 48);
            int n12 = (int)(l11 << 32 >>> 32);
            try {
                ClientPlayNetworkHandler clientPlayNetworkHandler;
                try {
                    if (G == slot || (clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler()) == null) break block4;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                clientPlayNetworkHandler.sendPacket((Packet)new UpdateSelectedSlotC2SPacket(slot));
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final int p(long var1Fixall) {
        block38: {
            block39: {
                block36: {
                    EnumHolder135 = var1Fixall = ItemUtil.a ^ var1Fixall;
                    var3_2 = EnumHolder135 ^ 63026442807623L;
                    var5_3 = EnumHolder135 ^ 105594245366689L;
                    var8_4 = EntityUtil31.w(var5_3, Mc.f(var3_2)).iterator();
                    var7_6 = ReflectionInterop.a("A", (long)3081789895565691786L, (long)var1Fixall);
                    block20: while (var8_4.hasNext()) {
                        var9_7 = (ItemStack)var8_4.next();
                        Proxy = Intrinsics.areEqual(var9_7.getItem(), Items.ELYTRA);
                        do {
                            ShaderManager = var7_6;
                            do {
                                if (ShaderManager != false) {
                                    if (Proxy == 0) continue block20;
                                    Proxy = var9_7.getDamage();
                                }
                                if (Proxy >= ItemUtil.b("o", (int)8550, (long)(6207087381847498354L ^ var1Fixall))) continue block20;
                                Internal36 = ItemUtil.b("o", (int)23983, (long)(4749041169004733107L ^ var1Fixall));
                                ShaderManager = var7_6;
                            } while (var1Fixall < 0L);
                        } while (ShaderManager == false);
                        return (int)Internal36;
                    }
                    var8_5 = -1;
                    var9_8 = 0;
                    while (var9_8 < ItemUtil.b("o", (int)19768, (long)(6503010820961481249L ^ var1Fixall))) {
                        block34: {
                            block35: {
                                block37: {
                                    Intrinsics.checkNotNullExpressionValue(Mc.f(var3_2).getInventory().getStack(var9_8), (String)ItemUtil.a("a", (int)14043, (long)(6364213576036043750L ^ var1Fixall)));
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        ReflectionUtil156 = var7_6;
                                                        if (var1Fixall <= 0L) break block34;
                                                        if (ReflectionUtil156 == false) break block35;
                                                        EnumHolder136 = (int)Intrinsics.areEqual(var10_9.getItem(), Items.ELYTRA);
                                                        EnumHolder137 = var7_6;
                                                        if (var1Fixall >= 0L) {
                                                            if (EnumHolder137 == false) break block36;
                                                        }
                                                        ** GOTO lbl98
                                                    }
                                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (EnumHolder136 != 0) {
                                                    }
                                                    ** GOTO lbl80
                                                }
                                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                ItemUtil10 /* !! */  = var10_9.getDamage();
                                                if (var1Fixall >= 0L) {
                                                    if (var7_6 == false) break block37;
                                                }
                                                ** GOTO lbl79
                                            }
                                            catch (NoWhenBranchMatchedException v10) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (ItemUtil10 /* !! */  < ItemUtil.b("o", (int)28670, (long)(3399057942591443181L ^ var1Fixall))) {
                                            }
                                            ** GOTO lbl80
                                        }
                                        catch (NoWhenBranchMatchedException v11) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        v12 = var9_8;
                                    }
                                    catch (NoWhenBranchMatchedException v13) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                var8_5 = v12;
                                try {
                                    if (var1Fixall < 0L) break block35;
                                    ItemUtil10 /* !! */  = (int)var7_6;
lbl79:
                                    // WatermarkWidget sources

                                    if (ItemUtil10 /* !! */  != 0) break;
lbl80:
                                    // 3 sources

                                    ++var9_8;
                                }
                                catch (NoWhenBranchMatchedException v14) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            ReflectionUtil156 = var7_6;
                        }
                        if (ReflectionUtil156 != false) continue;
                    }
                    if (var1Fixall <= 0L) break block39;
                    EnumHolder136 = var8_5;
                }
                try {
                    try {
                        try {
                            try {
                                EnumHolder137 = var7_6;
lbl98:
                                // WatermarkWidget sources

                                if (var1Fixall > 0L) {
                                    if (EnumHolder137 == false) break block38;
                                    EnumHolder137 = ItemUtil.b("o", (int)16928, (long)(6334668835850796336L ^ var1Fixall));
                                }
                                if (EnumHolder136 >= EnumHolder137) break block39;
                            }
                            catch (NoWhenBranchMatchedException v15) {
                                throw new NoWhenBranchMatchedException();
                            }
                            EnumHolder136 = var8_5;
                            if (var7_6 == false) break block38;
                        }
                        catch (NoWhenBranchMatchedException v16) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (EnumHolder136 == -1) break block39;
                    }
                    catch (NoWhenBranchMatchedException v17) {
                        throw new NoWhenBranchMatchedException();
                    }
                    var8_5 += 36;
                }
                catch (NoWhenBranchMatchedException v18) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            EnumHolder136 = var8_5;
        }
        return EnumHolder136;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final SearchInvResult L(long var1Fixall) {
        block25: {
            EnumHolder135 = var1Fixall = ItemUtil.a ^ var1Fixall;
            Proxy = EnumHolder135 ^ 106441723400586L;
            var3_2 = (int)(Proxy >>> 48);
            var4_3 = (int)(Proxy << 16 >>> 32);
            var5_4 = (int)(Proxy << 48 >>> 48);
            var6_5 = EnumHolder135 ^ 10702919813360L;
            var8_6 = EnumHolder135 ^ 915760845887L;
            ShaderManager = EnumHolder135 ^ 37691515528428L;
            var10_7 = (int)(ShaderManager >>> 48);
            var11_8 = (int)(ShaderManager << 16 >>> 48);
            var12_9 = (int)(ShaderManager << 32 >>> 32);
            var13_10 = EnumHolder135 ^ 94797871036625L;
            var15_11 = ReflectionInterop.a("A", (long)-7512973863040223502L, (long)var1Fixall);
            try {
                if (Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).player == null) {
                    return SearchInvResult.O.m();
                }
            }
            catch (NoWhenBranchMatchedException Internal36) {
                throw new NoWhenBranchMatchedException();
            }
            var16_12 = -1;
            var17_13 = 1.0f;
            var18_14 = 0;
            while (var18_14 < ItemUtil.b("o", (int)16928, (long)(6334728736805093448L ^ var1Fixall))) {
                block31: {
                    block28: {
                        block29: {
                            block30: {
                                block27: {
                                    block26: {
                                        try {
                                            try {
                                                try {
                                                    ReflectionUtil156 = (short)var15_11;
                                                    if (var1Fixall > 0L) {
                                                        if (ReflectionUtil156 == 0) break block25;
                                                        ReflectionUtil156 = (short)var10_7;
                                                    }
                                                    EnumHolder136 = (short)var11_8;
                                                    while (true) {
                                                        EnumHolder137 = Mc.H((short)ReflectionUtil156, (short)EnumHolder136, (int)var12_9).player;
                                                        if (EnumHolder137 == null) break block26;
                                                        break;
                                                    }
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if ((EnumHolder137 = EnumHolder137.getInventory()) == null) break block26;
                                            }
                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            ItemUtil10 = EnumHolder137.getStack(var18_14);
                                            break block27;
                                        }
                                        catch (NoWhenBranchMatchedException v10) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    ItemUtil10 = null;
                                }
                                var19_15 = ItemUtil10;
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var15_11 == false) break block28;
                                                if (var19_15 == null) break block29;
                                            }
                                            catch (NoWhenBranchMatchedException v11) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v12 = ItemUtil05.P(var6_5, var19_15);
                                            if (var15_11 == false) break block30;
                                        }
                                        catch (NoWhenBranchMatchedException v13) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (v12 == 0) break block29;
                                    }
                                    catch (NoWhenBranchMatchedException v14) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    v15 = var19_15.getItem().getComponents().get(DataComponentTypes.MAX_DAMAGE);
                                    Intrinsics.checkNotNull(v15);
                                    v12 = ((Number)v15).intValue();
                                }
                                catch (NoWhenBranchMatchedException v16) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            var20_16 = v12;
                            var20_16 += (float)EnchantmentHelper.getLevel((RegistryEntry)((RegistryEntry)((Registry)Mc.i((char)var3_2, var4_3, (short)var5_4).getRegistryManager().getOptional(Enchantments.SHARPNESS.getRegistryRef()).get()).getEntry(Enchantments.SHARPNESS.getValue()).get()), (ItemStack)var19_15);
                            try {
                                v17 = var15_11;
                                if (var1Fixall < 0L) break block31;
                                if (v17 == false) break block28;
                                if (!(var20_16 > var17_13)) break block29;
                            }
                            catch (NoWhenBranchMatchedException v18) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var17_13 = var20_16;
                            var16_12 = var18_14;
                        }
                        ++var18_14;
                    }
                    v17 = var15_11;
                }
                if (v17 != false) continue;
            }
            try {
                ReflectionUtil156 = var16_12;
                EnumHolder136 = -1;
                if (var1Fixall <= 0L) ** continue;
                if (ReflectionUtil156 == EnumHolder136) {
                    return SearchInvResult.O.m();
                }
            }
            catch (NoWhenBranchMatchedException v19) {
                throw new NoWhenBranchMatchedException();
            }
        }
        v20 = Mc.f(var8_6).getInventory().getStack(var16_12);
        Intrinsics.checkNotNullExpressionValue(v20, (String)ItemUtil.a("a", (int)14043, (long)(6364152522122032798L ^ var1Fixall)));
        return new SearchInvResult(var16_12, true, var13_10, v20);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final SearchInvResult o(long var1Fixall) {
        block27: {
            block26: {
                block25: {
                    block24: {
                        block22: {
                            block23: {
                                EnumHolder135 = var1Fixall = ItemUtil.a ^ var1Fixall;
                                var3_2 = EnumHolder135 ^ 67825120105563L;
                                var5_3 = EnumHolder135 ^ 92540042128274L;
                                Proxy = EnumHolder135 ^ 140558752909198L;
                                var7_4 = (int)(Proxy >>> 48);
                                var8_5 = (int)(Proxy << 16 >>> 48);
                                var9_6 = (int)(Proxy << 32 >>> 32);
                                ShaderManager = EnumHolder135 ^ 1003375427357L;
                                var10_7 = (int)(ShaderManager >>> 32);
                                var11_8 = (int)(ShaderManager << 32 >>> 40);
                                var12_9 = (int)(ShaderManager << 56 >>> 56);
                                var13_10 = EnumHolder135 ^ 12807701584819L;
                                var15_11 = ReflectionInterop.a("A", (long)-801971126558517872L, (long)var1Fixall);
                                try {
                                    try {
                                        Internal36 = Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).player;
                                        if (var15_11 == false) break block22;
                                        if (Internal36 != null) break block23;
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return SearchInvResult.O.m();
                                }
                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            EnumHolder137 = Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).player;
                            Internal36 = EnumHolder137;
                            Intrinsics.checkNotNull(EnumHolder137);
                        }
                        ReflectionUtil157 = Internal36.getMainHandStack();
                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)ItemUtil.a("a", (int)32465, (long)(1593266696712969713L ^ var1Fixall)));
                        var16_12 = ReflectionUtil157;
                        try {
                            try {
                                RenderUtil08 = ItemUtil05.P(var5_3, var16_12);
                                ItemUtil10 = var15_11;
                                if (var1Fixall <= 0L) ** GOTO lbl63
                                if (ItemUtil10 == false) break block24;
                                if (!RenderUtil08) {
                                }
                                ** GOTO lbl100
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw new NoWhenBranchMatchedException();
                            }
                            RenderUtil08 = ItemUtil05.U(var10_7, var16_12, var11_8, (byte)var12_9);
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            ItemUtil10 = var15_11;
lbl63:
                            // WatermarkWidget sources

                            if (var1Fixall <= 0L) ** GOTO lbl83
                            if (ItemUtil10 == false) break block25;
                            if (!RenderUtil08) {
                            }
                            ** GOTO lbl100
                        }
                        catch (NoWhenBranchMatchedException v12) {
                            throw new NoWhenBranchMatchedException();
                        }
                        RenderUtil08 = var16_12.getItem() instanceof AxeItem;
                    }
                    catch (NoWhenBranchMatchedException v13) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (var1Fixall < 0L) break block26;
                        ItemUtil10 = var15_11;
lbl83:
                        // WatermarkWidget sources

                        if (ItemUtil10 == false) break block26;
                        if (!RenderUtil08) {
                        }
                        ** GOTO lbl100
                    }
                    catch (NoWhenBranchMatchedException v14) {
                        throw new NoWhenBranchMatchedException();
                    }
                    RenderUtil08 = var16_12.getItem() instanceof ShovelItem;
                }
                catch (NoWhenBranchMatchedException v15) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (!RenderUtil08) break block27;
lbl100:
                // 4 sources

                v16 = Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).player;
                Intrinsics.checkNotNull(v16);
                v17 = v16.getInventory().getSelectedSlot();
                v18 = Mc.H((short)((short)var7_4), (short)((short)var8_5), (int)var9_6).player;
                Intrinsics.checkNotNull(v18);
                v19 = v18.getMainHandStack();
                Intrinsics.checkNotNullExpressionValue(v19, (String)ItemUtil.a("a", (int)8486, (long)(7769428168975778311L ^ var1Fixall)));
                return new SearchInvResult(v17, true, var13_10, v19);
            }
            catch (NoWhenBranchMatchedException v20) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return this.J(var3_2, (ItemUtil04)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/item/ItemStack;)Z, S(net.minecraft.item.ItemStack ), (Lnet/minecraft/item/ItemStack;)Z)());
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final SearchInvResult W(long var1Fixall) {
        block29: {
            EnumHolder135 = var1Fixall = ItemUtil.a ^ var1Fixall;
            Proxy = EnumHolder135 ^ 90751122091870L;
            var3_2 = (int)(Proxy >>> 48);
            var4_3 = (int)(Proxy << 16 >>> 32);
            var5_4 = (int)(Proxy << 48 >>> 48);
            ShaderManager = EnumHolder135 ^ 17596415810104L;
            var6_5 = (int)(ShaderManager >>> 48);
            var7_6 = (int)(ShaderManager << 16 >>> 48);
            var8_7 = (int)(ShaderManager << 32 >>> 32);
            var9_8 = EnumHolder135 ^ 110434750580229L;
            var11_9 = ReflectionInterop.a("A", (long)7605090036454316718L, (long)var1Fixall);
            try {
                if (Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).player == null) {
                    return SearchInvResult.O.m();
                }
            }
            catch (NoWhenBranchMatchedException Internal36) {
                throw new NoWhenBranchMatchedException();
            }
            var12_10 = -1;
            var13_11 = 1.0f;
            var14_12 = 0;
            while (var14_12 < ItemUtil.b("o", (int)30337, (long)(5423383461064886844L ^ var1Fixall))) {
                block37: {
                    block32: {
                        block33: {
                            block36: {
                                block35: {
                                    block34: {
                                        block31: {
                                            block30: {
                                                try {
                                                    try {
                                                        try {
                                                            ReflectionUtil156 = (short)var11_9;
                                                            if (var1Fixall >= 0L) {
                                                                if (ReflectionUtil156 != 0) break block29;
                                                                ReflectionUtil156 = (short)var6_5;
                                                            }
                                                            EnumHolder136 = (short)var7_6;
                                                            while (true) {
                                                                EnumHolder137 = Mc.H((short)ReflectionUtil156, (short)EnumHolder136, (int)var8_7).player;
                                                                if (EnumHolder137 == null) break block30;
                                                                break;
                                                            }
                                                        }
                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if ((EnumHolder137 = EnumHolder137.getInventory()) == null) break block30;
                                                    }
                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    ItemUtil10 = EnumHolder137.getStack(var14_12);
                                                    break block31;
                                                }
                                                catch (NoWhenBranchMatchedException v10) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            ItemUtil10 = null;
                                        }
                                        var15_13 = ItemUtil10;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (var11_9 != false) break block32;
                                                        if (var15_13 == null) break block33;
                                                    }
                                                    catch (NoWhenBranchMatchedException v11) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v12 = var15_13.getItem();
                                                    if (var11_9 != false) break block34;
                                                }
                                                catch (NoWhenBranchMatchedException v13) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (!(v12 instanceof AxeItem)) break block33;
                                            }
                                            catch (NoWhenBranchMatchedException v14) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v15 = var15_13.getItem();
                                            v12 = v15;
                                            Intrinsics.checkNotNull(v15, (String)ItemUtil.a("a", (int)28290, (long)(8773059729983787020L ^ var1Fixall)));
                                        }
                                        catch (NoWhenBranchMatchedException v16) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    var16_14 = (AxeItem)v12;
                                    try {
                                        try {
                                            if (var11_9 != false || (v17 = (Integer)var16_14.getComponents().get(DataComponentTypes.MAX_DAMAGE)) == null) break block35;
                                        }
                                        catch (NoWhenBranchMatchedException v18) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        v19 = v17;
                                        break block36;
                                    }
                                    catch (NoWhenBranchMatchedException v20) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                v19 = 0;
                            }
                            var17_15 = (float)v19 + (float)EnchantmentHelper.getLevel((RegistryEntry)((RegistryEntry)Mc.i((char)var3_2, var4_3, (short)var5_4).getRegistryManager().getOptionalEntry(Enchantments.SHARPNESS).get()), (ItemStack)var15_13);
                            try {
                                v21 = var11_9;
                                if (var1Fixall < 0L) break block37;
                                if (v21 != false) break block32;
                                if (!(var17_15 > var13_11)) break block33;
                            }
                            catch (NoWhenBranchMatchedException v22) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var13_11 = var17_15;
                            var12_10 = var14_12;
                        }
                        ++var14_12;
                    }
                    v21 = var11_9;
                }
                if (v21 == false) continue;
            }
            try {
                ReflectionUtil156 = var12_10;
                EnumHolder136 = -1;
                if (var1Fixall <= 0L) ** continue;
                if (ReflectionUtil156 == EnumHolder136) {
                    return SearchInvResult.O.m();
                }
            }
            catch (NoWhenBranchMatchedException v23) {
                throw new NoWhenBranchMatchedException();
            }
        }
        v24 = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).player;
        Intrinsics.checkNotNull(v24);
        v25 = v24.getInventory().getStack(var12_10);
        Intrinsics.checkNotNullExpressionValue(v25, (String)ItemUtil.a("a", (int)24097, (long)(5214499444257874094L ^ var1Fixall)));
        return new SearchInvResult(var12_10, true, var9_8, v25);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void G(int a, char a, int slot, int factor, char a) {
        block17: {
            block20: {
                block21: {
                    block19: {
                        block18: {
                            block16: {
                                EnumHolder135 = var6_6 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ ItemUtil.a;
                                var8_7 = EnumHolder135 ^ 129412962608970L;
                                var10_8 = EnumHolder135 ^ 137960629683924L;
                                Proxy = EnumHolder135 ^ 51999266824684L;
                                var12_9 = (int)(Proxy >>> 56);
                                var13_10 = (int)(Proxy << 8 >>> 32);
                                var14_11 = (int)(Proxy << 40 >>> 40);
                                ShaderManager = EnumHolder135 ^ 3113189587940L;
                                var15_12 = (int)(ShaderManager >>> 48);
                                var16_13 = ShaderManager << 16 >>> 16;
                                var19_14 = Mc.f(var8_7).getInventory().getSelectedSlot();
                                var18_15 = ReflectionInterop.a("A", (long)7262612357472486791L, (long)var6_6);
                                try {
                                    try {
                                        Internal36 = slot;
                                        if (var18_15 == false) break block16;
                                        if (Internal36 == -1) break block17;
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    this.W((byte)var12_9, slot, var13_10, var14_11);
                                    Internal36 = (int)Intrinsics.areEqual(Mc.f(var8_7).getInventory().getStack(slot).getItem(), Items.EXPERIENCE_BOTTLE);
                                }
                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                if (var18_15 == false) break block18;
                                if (Internal36 == 0) break block19;
                            }
                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Internal36 = 1;
                        }
                        var20_16 = Internal36;
                        try {
                            try {
                                ReflectionUtil157 /* !! */  = var18_15;
                                if (a > 0) {
                                    if (ReflectionUtil157 /* !! */  == false) break block20;
                                    ReflectionUtil157 /* !! */  = (CallSite)var20_16;
                                }
                                if (ReflectionUtil157 /* !! */  > factor) break block21;
                            }
                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                throw new NoWhenBranchMatchedException();
                            }
                            while (true) {
                                EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var15_12, (int)ItemUtil.b("o", (int)32656, (long)(4225510270900260480L ^ var6_6)), var16_13, null);
                                if (var20_16 == factor) break block21;
                                break;
                            }
                        }
                        catch (NoWhenBranchMatchedException ItemUtil10) {
                            throw new NoWhenBranchMatchedException();
                        }
                        try {
                            ++var20_16;
                            do {
                                v10 = var18_15;
                                if (a >= 0) {
                                    if (v10 == false) break block20;
                                    v10 = var18_15;
                                }
                                if (v10 != false) ** continue;
                            } while (a <= '\u0000');
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var15_12, (int)ItemUtil.b("o", (int)12049, (long)(2507005703286857219L ^ var6_6)), var16_13, null);
                }
                VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var10_8);
            }
            this.W((byte)var12_9, var19_14, var13_10, var14_11);
        }
    }

    public static void I(ItemUtil dk2, int n10, int n11, int n12, long l10, Object object) {
        int n13;
        int n14;
        int n15;
        block3: {
            int n16;
            block2: {
                long l11 = (l10 = a ^ l10) ^ 0x116861D756EL;
                n15 = (int)(l11 >>> 32);
                n14 = (int)(l11 << 32 >>> 48);
                n13 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-8270044627827081698L, (long)l10);
                try {
                    n16 = n12 & WatermarkWidget;
                    if (callSite != false) break block2;
                    if (n16 == 0) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                n16 = 1;
            }
            n11 = n16;
        }
        dk2.G(n15, (char)n14, n10, n11, (char)n13);
    }

    public final void n(int a10, short a11, int slot, short a12) {
        block4: {
            block5: {
                long l10;
                long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
                long l12 = l11 ^ 0x58472C87F918L;
                long l13 = l11 ^ 0x7F2D9E5AB32AL;
                int n10 = (int)(l13 >>> 32);
                long l14 = l13 << 32 >>> 32;
                long l15 = l11 ^ 0x508D177ED886L;
                long l16 = l11 ^ 0x2F20B9A2A5B6L;
                int n11 = (int)(l16 >>> 48);
                long l17 = l16 << 16 >>> 16;
                CallSite callSite = ReflectionInterop.a("A", (long)-388481090384356395L, (long)l10);
                GuiMove.t.A(true);
                CallSite callSite2 = callSite;
                try {
                    try {
                        if (callSite2 == false) break block4;
                        if (slot == -1) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    EntityUtil17.G(slot, Mc.f(l12).getInventory().getSelectedSlot(), n10, SlotActionType.SWAP, false, (int)ItemUtil.b("o", (int)9259, (long)(0x65289B0172B40B6FL ^ l10)), l14, null);
                    EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n11, (int)ItemUtil.b("o", (int)12049, (long)(0x22CA8193EB670051L ^ l10)), l17, null);
                    VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l15);
                    EntityUtil17.G(slot, Mc.f(l12).getInventory().getSelectedSlot(), n10, SlotActionType.SWAP, false, (int)ItemUtil.b("o", (int)9259, (long)(0x65289B0172B40B6FL ^ l10)), l14, null);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            GuiMove.t.A(false);
        }
    }

    public final void x(int from, long a10, int to2) {
        boolean bl2;
        SlotActionType slotActionType;
        int n10;
        int n11;
        long l10;
        int n12;
        block11: {
            block12: {
                boolean bl3;
                CallSite callSite;
                int n13;
                long l11;
                int n14;
                block8: {
                    block10: {
                        block9: {
                            long l12 = a10 = a ^ a10;
                            long l13 = l12 ^ 0x5839061DCE73L;
                            long l14 = l12 ^ 0x7AAB8CE0BEA0L;
                            int n15 = (int)(l14 >>> 48);
                            int n16 = (int)(l14 << 16 >>> 48);
                            int n17 = (int)(l14 << 32 >>> 32);
                            long l15 = l12 ^ 0x7F53B4C08441L;
                            n14 = (int)(l15 >>> 32);
                            l11 = l15 << 32 >>> 32;
                            long l16 = l12 ^ 0x2A00AEC627F1L;
                            n12 = (int)(l16 >>> 32);
                            l10 = l16 << 32 >>> 32;
                            n13 = Mc.f(l13).getInventory().getSelectedSlot() % ItemUtil.b("o", (int)20904, (long)(0x74E7902D817C982L ^ a10)) + 1;
                            callSite = ReflectionInterop.a("A", (long)-3669624785198547402L, (long)a10);
                            try {
                                try {
                                    try {
                                        bl3 = Mc.H((short)((short)n15), (short)((short)n16), (int)n17).currentScreen instanceof ShulkerBoxScreen;
                                        if (callSite != false) break block8;
                                        if (bl3) break block9;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl3 = Mc.H((short)((short)n15), (short)((short)n16), (int)n17).currentScreen instanceof GenericContainerScreen;
                                    if (callSite != false) break block8;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!bl3) break block10;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        bl3 = true;
                        break block8;
                    }
                    bl3 = false;
                }
                boolean bl4 = bl3;
                try {
                    EntityUtil17.G(from, n13, n14, SlotActionType.SWAP, false, (int)ItemUtil.b("o", (int)9259, (long)(0x65289B7F582E3C04L ^ a10)), l11, null);
                    EntityUtil17.G(to2, n13, n14, SlotActionType.SWAP, false, (int)ItemUtil.b("o", (int)9259, (long)(0x65289B7F582E3C04L ^ a10)), l11, null);
                    n11 = from;
                    n10 = n13;
                    slotActionType = SlotActionType.SWAP;
                    bl2 = bl4;
                    if (callSite != false) break block11;
                    if (bl2) break block12;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block11;
            }
            bl2 = false;
        }
        EntityUtil17.K(n11, n10, slotActionType, bl2, n12, l10);
    }

    private static final boolean b(List list, ItemStack itemStack) {
        long l10 = a ^ 0x14C4EB00FDECL;
        long cfr_ignored_0 = 0x2D80A3D54CA4B460L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return list.contains(itemStack.getItem());
    }

    private static final boolean s(Item[] itemArray, ItemStack itemStack) {
        long l10 = a ^ 0x41F4ECCAA91DL;
        long cfr_ignored_0 = 0x2D454E5B9148EEAAL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return ArraysKt.contains(itemArray, itemStack.getItem());
    }

    private static final boolean a(List list, ItemStack itemStack) {
        long l10 = a ^ 0x34E2C51AF304L;
        long cfr_ignored_0 = 0x2D8083F362BEBA88L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return list.contains(itemStack.getItem());
    }

    private static final boolean W(Item[] itemArray, ItemStack itemStack) {
        long l10 = a ^ 0x675B6C86A71FL;
        long cfr_ignored_0 = 0x2D80D04ACB22EE93L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return ArraysKt.contains(itemArray, itemStack.getItem());
    }

    private static final boolean S(ItemStack itemStack) {
        boolean bl2;
        block14: {
            block16: {
                block15: {
                    long l10;
                    long l11 = l10 = a ^ 0x61AEB1C46AFL;
                    long l12 = l11 ^ 0x6BB916EA8415L;
                    long l13 = l11 ^ 0x3F7AA369D09AL;
                    int n10 = (int)(l13 >>> 32);
                    int n11 = (int)(l13 << 32 >>> 40);
                    int n12 = (int)(l13 << 56 >>> 56);
                    long cfr_ignored_0 = 0x58BEEE0FA6D05602L ^ l10;
                    Intrinsics.checkNotNullParameter(itemStack, "itemStack");
                    int n13 = 0;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                bl2 = ItemUtil05.P(l12, itemStack);
                                                if (n13 != 0) break block14;
                                                if (bl2) break block15;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bl2 = ItemUtil05.U(n10, itemStack, n11, (byte)n12);
                                            if (n13 != 0) break block14;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (bl2) break block15;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl2 = itemStack.getItem() instanceof AxeItem;
                                    if (n13 != 0) break block14;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (bl2) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bl2 = itemStack.getItem() instanceof ShovelItem;
                            if (n13 != 0) break block14;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!bl2) break block16;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                bl2 = true;
                break block14;
            }
            bl2 = false;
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
                        ItemUtil.a = KeyCombiner.a(6402695362170216997L, 304706642751586112L, MethodHandles.lookup().lookupClass()).a(187381957829568L);
                        var20 = ItemUtil.a ^ 92995278582219L;
                        ItemUtil.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)3225555436841398534L, (long)var20);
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
                        var18_3 = new String[21];
                        var16_4 = 0;
                        var15_5 = "\u000fzr\u0012(\u00cc\u00ba\u00a0W\u0087}\u00cd\u0004\u009e\u00f4\u00c6\u0010\u00b0\u00e4>X\u00ee\u0088\u008c\u00e4\u00efzM\u00e8\u00ab\u00b7\u00d6\\\u0010\u00b6\u009f\u00c8\u008a7\u0017~\u00f8\u00c1\u00bc\u00a8\u001f\u00e1,p\u008e\u0088\u00d2\u00db\u000e4\u0002C\u0007\u000f\u00fdoZ\u00af\u00e7\u00c4\u007ff\u00b6\u00a7|\u00e9\u001a\u001a\u00ef\u00deR\u00de\u00bb\u00db~\u00e7\u0088\f\u00bf\r\u0090\u00bey\u0082h\u00e3\u00db\u00d0V\u001bvU\u001e=\u0087\u00c5\u00bb\u00dar\u00d2\u00f0\u00b5So\u00f3\u0087\u0015{\u00b0\u00d6\u00fb\u0092Ro\u001f\u00a8s\u00f6+53W\u0082BR\u00d0\u00a8\u0086\u00a2\u00d46\u00b1c|_\u0084U\u00c0\u0085q_\u0098\u00c7h\u0084\u00a5\u00a1\u00b8]B\u00f1<\u00f1\u00cb7\u00dcIU\u00b2j\u00c8\u001f\u00d7\u00852\u00bb\u00afJ\u0005LGep\u009d\u0090\u00bc\u00a2\u0012f\u0019\u00c9\u001b\u0010\u0087\u00c9;\u00a4\u00b7{i#\u0092\u00c0\u0093\u00fbmw\u009a\u0088\u0010\u00e2A\u00ac\u0083_-D\u0086\u0081\u00af0\u00fb\u009a,Y\u001b\u00103\u00c0\u001an\u0086\u0089\n\u00f5\u0099\u00a1\u00eaU\u00de\u0098C\u00a6\u0010\b\u00ea}\\\u00a5\u0006\"\u00da7h\u0006\u00be\u00a3M]5(S\u00c0\u00f2\u0080F\r1\u00e1\u00df\u00cb\f\u00d7@\u0004\u00a9\u007f}]m\u0091\u00a5\u00bc*(1\u0005=\u00ce\u0090\b!\u0095\u00cc\u00c0\u0016\u00baV#\u00d4?(\u0089]\u00e4(\u0004\u00a7Y\u0096D\u00aa\u009dQ\u00f7\u00c0VEY\u00b2h\u00aaa\u0019X\u00e45\u009a\u00b5\u0017\u0016\u00b5\u00d73^\u00ac\u00c8;9|\u00f9\u00a0\u0010K-\u00e7\u00f9\u008a*\u00cei\u009d!\u00a5\u00cb\u00c3\u0085\u0000\u00ce\u0010\u00bf\u00d4\u0005\u00f6}ExtraTab|\u0005\u00cf\u00e44>\u00fe\u00ce\u00fd\u0010\tdT\u0094\u00adBp\u00d7\u00a2\u00b8\u00b9\u0015\u00fd_P\u00e1\u0018FAB\u00d5\u0089\u0088:\u00c7ENPf\u0099LC\u00bd\\\u0004\u0097R\u00fb?(\u0005 \u00e0\u00e4}\u00d9u^\u009c\u008b\u000e\u00c8\u00e8%\u00cb\u008d\u00a4Wp\u0019\t\u008c\u00f3l\u00ff\u008d\b>\u00be\u008a\u00df\u0017\u0083@ *\u00a2F\u001cs\u001b\u00e8\u00acg7\u0011GuE\u00a8!\u0006\u001fu8F\u008d\u008f\u00de\u00b5\u00d88\u0082\u00f4\u00e7\u0083\u00fep\fZ\u00bf\u0016\u00c8Z\u00cf\u0004\u00aeP\u0015B\u00e8\u0082Q\u00fc)HIo\u0095\u00192\u00e5\u009a\u00f7\u00a6\u0006m.\u00b7\u00f1H[cZ\u0015\u00ec]=\u00ddv\u00a8\u0019\u0014}\u00e7E\u008aj\u00ee\u00f3(\u001bi#\u0004O\u00a7r\u00d9\u00c3L0}Q\u00da\u00ac\u0081\u00c2\u00a8rB\u00b1\u00b3[g\u00c1I@\u00ba\u00bfD\u00f1\u0018X\u0096\u009b\u0097\u00b211\u00a3/\u001c/\u00c5\u00d3 \u00c00Hd\u009c\u008e\u0019\u00bc\u0098\u00ed\u0011SB\u0018qV\u00ca@\u0015\u0014\u0002r\u00d5!\u0096\u0012\u008b\u00c2\u00f8!Q8\u00ec\u00cb\u00a9\u00cbt\u00bc \u00b7\u0089\u009f}\u00e0J\u0099\u0096\u00e3c\u0092\u00feL%\u0085\u00b7\u0081Im\u00a7\u0004\u00b7\f\u0085\u00fe\u00b6Q\u00ea\u0082\u00db\u008d\u00e4";
                        var17_6 = "\u000fzr\u0012(\u00cc\u00ba\u00a0W\u0087}\u00cd\u0004\u009e\u00f4\u00c6\u0010\u00b0\u00e4>X\u00ee\u0088\u008c\u00e4\u00efzM\u00e8\u00ab\u00b7\u00d6\\\u0010\u00b6\u009f\u00c8\u008a7\u0017~\u00f8\u00c1\u00bc\u00a8\u001f\u00e1,p\u008e\u0088\u00d2\u00db\u000e4\u0002C\u0007\u000f\u00fdoZ\u00af\u00e7\u00c4\u007ff\u00b6\u00a7|\u00e9\u001a\u001a\u00ef\u00deR\u00de\u00bb\u00db~\u00e7\u0088\f\u00bf\r\u0090\u00bey\u0082h\u00e3\u00db\u00d0V\u001bvU\u001e=\u0087\u00c5\u00bb\u00dar\u00d2\u00f0\u00b5So\u00f3\u0087\u0015{\u00b0\u00d6\u00fb\u0092Ro\u001f\u00a8s\u00f6+53W\u0082BR\u00d0\u00a8\u0086\u00a2\u00d46\u00b1c|_\u0084U\u00c0\u0085q_\u0098\u00c7h\u0084\u00a5\u00a1\u00b8]B\u00f1<\u00f1\u00cb7\u00dcIU\u00b2j\u00c8\u001f\u00d7\u00852\u00bb\u00afJ\u0005LGep\u009d\u0090\u00bc\u00a2\u0012f\u0019\u00c9\u001b\u0010\u0087\u00c9;\u00a4\u00b7{i#\u0092\u00c0\u0093\u00fbmw\u009a\u0088\u0010\u00e2A\u00ac\u0083_-D\u0086\u0081\u00af0\u00fb\u009a,Y\u001b\u00103\u00c0\u001an\u0086\u0089\n\u00f5\u0099\u00a1\u00eaU\u00de\u0098C\u00a6\u0010\b\u00ea}\\\u00a5\u0006\"\u00da7h\u0006\u00be\u00a3M]5(S\u00c0\u00f2\u0080F\r1\u00e1\u00df\u00cb\f\u00d7@\u0004\u00a9\u007f}]m\u0091\u00a5\u00bc*(1\u0005=\u00ce\u0090\b!\u0095\u00cc\u00c0\u0016\u00baV#\u00d4?(\u0089]\u00e4(\u0004\u00a7Y\u0096D\u00aa\u009dQ\u00f7\u00c0VEY\u00b2h\u00aaa\u0019X\u00e45\u009a\u00b5\u0017\u0016\u00b5\u00d73^\u00ac\u00c8;9|\u00f9\u00a0\u0010K-\u00e7\u00f9\u008a*\u00cei\u009d!\u00a5\u00cb\u00c3\u0085\u0000\u00ce\u0010\u00bf\u00d4\u0005\u00f6}ExtraTab|\u0005\u00cf\u00e44>\u00fe\u00ce\u00fd\u0010\tdT\u0094\u00adBp\u00d7\u00a2\u00b8\u00b9\u0015\u00fd_P\u00e1\u0018FAB\u00d5\u0089\u0088:\u00c7ENPf\u0099LC\u00bd\\\u0004\u0097R\u00fb?(\u0005 \u00e0\u00e4}\u00d9u^\u009c\u008b\u000e\u00c8\u00e8%\u00cb\u008d\u00a4Wp\u0019\t\u008c\u00f3l\u00ff\u008d\b>\u00be\u008a\u00df\u0017\u0083@ *\u00a2F\u001cs\u001b\u00e8\u00acg7\u0011GuE\u00a8!\u0006\u001fu8F\u008d\u008f\u00de\u00b5\u00d88\u0082\u00f4\u00e7\u0083\u00fep\fZ\u00bf\u0016\u00c8Z\u00cf\u0004\u00aeP\u0015B\u00e8\u0082Q\u00fc)HIo\u0095\u00192\u00e5\u009a\u00f7\u00a6\u0006m.\u00b7\u00f1H[cZ\u0015\u00ec]=\u00ddv\u00a8\u0019\u0014}\u00e7E\u008aj\u00ee\u00f3(\u001bi#\u0004O\u00a7r\u00d9\u00c3L0}Q\u00da\u00ac\u0081\u00c2\u00a8rB\u00b1\u00b3[g\u00c1I@\u00ba\u00bfD\u00f1\u0018X\u0096\u009b\u0097\u00b211\u00a3/\u001c/\u00c5\u00d3 \u00c00Hd\u009c\u008e\u0019\u00bc\u0098\u00ed\u0011SB\u0018qV\u00ca@\u0015\u0014\u0002r\u00d5!\u0096\u0012\u008b\u00c2\u00f8!Q8\u00ec\u00cb\u00a9\u00cbt\u00bc \u00b7\u0089\u009f}\u00e0J\u0099\u0096\u00e3c\u0092\u00feL%\u0085\u00b7\u0081Im\u00a7\u0004\u00b7\f\u0085\u00fe\u00b6Q\u00ea\u0082\u00db\u008d\u00e4".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ItemUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00bdt\u0016\u0014E\n\u00f0lx\u0015\u00de\u001f\u0004\u00a8 \u00c1\u0010aK6q5\u00feA\u0084\u0093\u00a7\u008c\u00b7\u00d2e\u0080\u00c4";
                            var17_6 = "\u00bdt\u0016\u0014E\n\u00f0lx\u0015\u00de\u001f\u0004\u00a8 \u00c1\u0010aK6q5\u00feA\u0084\u0093\u00a7\u008c\u00b7\u00d2e\u0080\u00c4".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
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
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ItemUtil.a(var19_9).intern();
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
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                ItemUtil.b = var18_3;
                ItemUtil.c = new String[21];
                ItemUtil.h = new HashMap<K, V>(13);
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
                var6_12 = new long[15];
                var3_13 = 0;
                var4_14 = "#\u00f1i\u00d1\u0088*\u00ba\u000b\u009dn\u00dc\u00ef\u00b9\u00e3\u0081\u008d\u0094\u00b5B~\u0017\u0089\f\u00e5\u001f\u0093\u00b3\u00d3LXl\u00d2-\u00b5\u0017P\u0093\u00c1A\u00ba2\u000e\u00b9\u00d1\u00ab\n\u00b7n\u00b7\b\u00ae'||\u00cd\u0012\u00ac]D\u008a\u0099\u0005\u00b3\u00be\u0010\u0017\u0012\u00ca\u009fF\u0019\u00b6\u00ac\u0091\u00ee3\u00f9\u00e5\u00f4\u00c1\u00b8IF\u0092N\u008e\u00d3m\u00cb\u00a9\u00e1\u00f1\u009c\u00b8J\u00c2\u00dawA+\u00cf\u001d{\u0097";
                var5_15 = "#\u00f1i\u00d1\u0088*\u00ba\u000b\u009dn\u00dc\u00ef\u00b9\u00e3\u0081\u008d\u0094\u00b5B~\u0017\u0089\f\u00e5\u001f\u0093\u00b3\u00d3LXl\u00d2-\u00b5\u0017P\u0093\u00c1A\u00ba2\u000e\u00b9\u00d1\u00ab\n\u00b7n\u00b7\b\u00ae'||\u00cd\u0012\u00ac]D\u008a\u0099\u0005\u00b3\u00be\u0010\u0017\u0012\u00ca\u009fF\u0019\u00b6\u00ac\u0091\u00ee3\u00f9\u00e5\u00f4\u00c1\u00b8IF\u0092N\u008e\u00d3m\u00cb\u00a9\u00e1\u00f1\u009c\u00b8J\u00c2\u00dawA+\u00cf\u001d{\u0097".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00066\u00efG*x%\u00d3r\u00e8l<?\"_\u008c";
                    var5_15 = "\u00066\u00efG*x%\u00d3r\u00e8l<?\"_\u008c".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        ItemUtil.f = var6_12;
        ItemUtil.g = new Integer[15];
        ItemUtil.I = new ItemUtil();
        ItemUtil.G = -1;
        ItemUtil.v = -1;
    }

    public static void F(int[] nArray) {
        e = nArray;
    }

    public static int[] I() {
        return e;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x567F;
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
                throw new RuntimeException("su/catlean/ItemUtil", exception);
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
            ItemUtil.c[n11] = ItemUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5458;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ItemUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemUtil.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

