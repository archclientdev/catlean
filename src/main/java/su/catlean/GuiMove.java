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
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.ClickSlotEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder23;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn41;

public final class GuiMove
extends ModuleBase {
    @NotNull
    public static final GuiMove t;
    static final KProperty[] K;
    @NotNull
    private static final LambdaFn41 k;
    @NotNull
    private static List J;
    @NotNull
    private static final LinkedList R;
    @NotNull
    private static final AtomicBoolean q;
    private static boolean i;
    private static boolean W;
    private static int S;
    private static boolean U;
    private static boolean T;
    @NotNull
    private static final Map s;
    @NotNull
    private static final Map y;
    private static boolean e;
    private static int o;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] l;
    private static final Map m;

    private GuiMove(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3CAA07AA5FEL;
        long cfr_ignored_0 = 0x4CF27CA7BF2F7772L ^ l10;
        super(l11, "gui-move", CategoryRegistry.E(), null, 4, null);
    }

    @NotNull
    public final EnumHolder23 A(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x35D15341A104L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder23)((Object)k.k((short)n12, this, K[0], (short)n13, n14));
    }

    @NotNull
    public final Map w() {
        return s;
    }

    @NotNull
    public final Map C() {
        return y;
    }

    public final boolean x() {
        return e;
    }

    public final void A(boolean bl2) {
        e = bl2;
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void j(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [13[TRYBLOCK]], but top level block is 19[SWITCH]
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
    private final void f(ClickSlotEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[TRYBLOCK]], but top level block is 24[SWITCH]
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
    private final void p(ReceivePacket receivePacket) {
        block32: {
            boolean bl2;
            block31: {
                String string;
                block25: {
                    block26: {
                        boolean bl3;
                        block29: {
                            block30: {
                                EnumHolder23 cd2;
                                EnumHolder23 cd3;
                                block27: {
                                    int n10;
                                    int n11;
                                    int n12;
                                    block28: {
                                        block23: {
                                            block24: {
                                                long l10 = b ^ 0x393B5036E0B4L;
                                                long l11 = l10 ^ 0x3E1A2E41B36DL;
                                                n12 = (int)(l11 >>> 48);
                                                n11 = (int)(l11 << 16 >>> 32);
                                                n10 = (int)(l11 << 48 >>> 48);
                                                string = "[Ljava.lang.String;@195580ba";
                                                try {
                                                    bl2 = e;
                                                    if (string == null) break block23;
                                                    if (!bl2) break block24;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                return;
                                            }
                                            bl2 = receivePacket.getPacket() instanceof CloseScreenS2CPacket;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (string == null) break block25;
                                                        if (!bl2) break block26;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    T = false;
                                                    cd3 = this.A((char)n12, n11, n10);
                                                    cd2 = EnumHolder23.DISABLE_CLICKS;
                                                    if (string == null) break block27;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (cd3 != cd2) break block28;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            receivePacket.cancel();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    cd3 = this.A((char)n12, n11, n10);
                                    cd2 = EnumHolder23.LEGIT;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (cd3 != cd2) break block26;
                                                bl2 = q.get();
                                                if (string == null) break block25;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (bl2) break block26;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl3 = ((Collection)R).isEmpty();
                                        if (string == null) break block29;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl3) break block30;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl3 = true;
                                break block29;
                            }
                            bl3 = false;
                        }
                        try {
                            if (bl3) {
                                receivePacket.cancel();
                                i = true;
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = receivePacket.getPacket() instanceof OpenScreenS2CPacket;
                }
                try {
                    if (string == null) break block31;
                    if (!bl2) break block32;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
            }
            T = bl2;
        }
    }

    @Flow
    private final void e(SendPacket sendPacket) {
        block22: {
            boolean bl2;
            block26: {
                block27: {
                    String string;
                    block25: {
                        EnumHolder23 cd2;
                        EnumHolder23 cd3;
                        block23: {
                            int n10;
                            int n11;
                            int n12;
                            block24: {
                                boolean bl3;
                                block21: {
                                    block19: {
                                        block20: {
                                            long l10 = b ^ 0x23F585F870EDL;
                                            long l11 = l10 ^ 0x24D4FB8F2334L;
                                            n12 = (int)(l11 >>> 48);
                                            n11 = (int)(l11 << 16 >>> 32);
                                            n10 = (int)(l11 << 48 >>> 48);
                                            string = "[Ljava.lang.String;@195580ba";
                                            try {
                                                bl3 = e;
                                                if (string == null) break block19;
                                                if (!bl3) break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return;
                                        }
                                        bl3 = sendPacket.getPacket() instanceof CloseHandledScreenC2SPacket;
                                    }
                                    try {
                                        if (string == null) break block21;
                                        if (!bl3) break block22;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = false;
                                }
                                try {
                                    try {
                                        T = bl3;
                                        cd3 = this.A((char)n12, n11, n10);
                                        cd2 = EnumHolder23.DISABLE_CLICKS;
                                        if (string == null) break block23;
                                        if (cd3 != cd2) break block24;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    sendPacket.cancel();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            cd3 = this.A((char)n12, n11, n10);
                            cd2 = EnumHolder23.LEGIT;
                        }
                        try {
                            try {
                                try {
                                    if (cd3 != cd2) break block22;
                                    bl2 = q.get();
                                    if (string == null) break block25;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (bl2) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = ((Collection)R).isEmpty();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (string == null) break block26;
                        if (bl2) break block27;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = true;
                    break block26;
                }
                bl2 = false;
            }
            try {
                if (bl2) {
                    i = true;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            sendPacket.cancel();
        }
    }

    @Flow
    private final void Y(AfterSendPacket afterSendPacket) {
        block11: {
            boolean bl2;
            long l10;
            long l11;
            int n10;
            int n11;
            int n12;
            block10: {
                String string;
                block8: {
                    block9: {
                        long l12;
                        long l13 = l12 = b ^ 0x2AA58770C7BL;
                        long l14 = l13 ^ 0x58B26005FA2L;
                        n12 = (int)(l14 >>> 48);
                        n11 = (int)(l14 << 16 >>> 32);
                        n10 = (int)(l14 << 48 >>> 48);
                        l11 = l13 ^ 0x86AE522E91L;
                        l10 = l13 ^ 0x84C95AB0F0FL;
                        string = "[Ljava.lang.String;@195580ba";
                        try {
                            bl2 = e;
                            if (string == null) break block8;
                            if (!bl2) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    bl2 = afterSendPacket.getPacket() instanceof ClickSlotC2SPacket;
                }
                try {
                    if (string == null) break block10;
                    if (!bl2) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = W;
            }
            try {
                try {
                    if (!bl2 || this.A((char)n12, n11, n10) != EnumHolder23.STRICT_NCP) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l11), ClientCommandC2SPacket.Mode.START_SPRINTING), l10);
                W = false;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private final void J(int n10, int n11, int n12, long l10, SlotActionType slotActionType, PlayerEntity playerEntity) {
        l10 = b ^ l10;
        try {
            if (n10 == playerEntity.currentScreenHandler.syncId) {
                playerEntity.currentScreenHandler.onSlotClick(n11, n12, slotActionType, playerEntity);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void R(long var1Fixall, Map var3_2) {
        var4_3 = (var1Fixall = GuiMove.b ^ var1Fixall) ^ 137132713884535L;
        var7_4 = 0;
        var6_5 = ReflectionInterop.a("A", (long)-5164877727139481938L, (long)var1Fixall);
        while (var7_4 < GuiMove.c("i", (int)11518, (long)(1998152436206965404L ^ var1Fixall))) {
            var3_2.put(var7_4, Mc.f((long)var4_3).currentScreenHandler.getSlot(var7_4).getStack().copy());
            ++var7_4;
lbl9:
            // WatermarkWidget sources

            ** while (var6_5 == null)
lbl10:
            // 1 sources

        }
lbl11:
        // WatermarkWidget sources

        if (var1Fixall <= 0L) ** GOTO lbl9
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void W(short var1Fixall, int var2_2, Map var3_3, int var4_4) {
        var5_5 = ((long)var1Fixall << 48 | (long)var2_2 << 32 >>> 16 | (long)var4_4 << 48 >>> 48) ^ GuiMove.b;
        var7_6 = var5_5 ^ 51906369421114L;
        var10_7 = 0;
        var9_8 = ReflectionInterop.a("A", (long)-279231287078587677L, (long)var5_5);
        while (var10_7 < GuiMove.c("i", (int)2933, (long)(3726693672204169560L ^ var5_5))) {
            EnumHolder135 = Mc.f((long)var7_6).currentScreenHandler;
            Proxy = Mc.f((long)var7_6).currentScreenHandler.getRevision();
            ShaderManager = var3_3.get(var10_7);
            Intrinsics.checkNotNull(ShaderManager);
            EnumHolder135.setStackInSlot(var10_7, Proxy, (ItemStack)ShaderManager);
            ++var10_7;
lbl13:
            // WatermarkWidget sources

            ** while (var9_8 == null)
lbl14:
            // 1 sources

        }
lbl15:
        // WatermarkWidget sources

        if (var4_4 <= 0) ** GOTO lbl13
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GuiMove.b = KeyCombiner.a(3522867602927746670L, 1487739103979617013L, MethodHandles.lookup().lookupClass()).a(18958629299568L);
                        EnumHolder135 = var20 = GuiMove.b ^ 34061409623533L;
                        var22Fixall = EnumHolder135 ^ 18540333357662L;
                        var24_2 = EnumHolder135 ^ 83492055360367L;
                        GuiMove.f = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)-4872311729600812843L, (long)var20);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[11];
                        var16_6 = 0;
                        var15_7 = "\u00d5\u00c2\u00dcqO;\u001a\u00ffv\u00f0\u00d2\u00beSW\u00cf\u0015\u000f\u00ed\u008c\u00f9\u0097\u0095\u0016|\u0094\u0003\AutoTool\\h\u001e\u0007\u0010\u0092\u00a0\u000bB+\u00a2\u00c6\u00f9Go\u00a3\u00ad\u009f]\u00d1\u00c5\u0010=\u0081\u00eb\u00a8\u00d4e\u0080[\u00bc[\u0085>B\u001f\u00ff\u00c1\u0088\u0092s\u0010\u008d\u00af \u00e4\u00f6[\u00c3\u00cbs\u0006\u0007Q\u00a0j\u00f1\u00a7n\u00eb#UKx]TT\u0080\u00b7Q\u00a7M#\u001d\u00c5\u00cf\u0016\u00a2\u009c1\u0007\u00fd\b:\u000b\u00ba\u00fc\u00de?\u009a3\u00b6\u00a6\u0007\u0007\u000e\u00e4p\u00a1d@\u00f7;Sd\u000bi\"\u00bf\u000bA0\u00ea\u00a9}Q\u00e4\u00f1\u00dc\u009f~\u0012\u00f1\u00d4h}O\Notifier\u00a0\u00cf\u00ce\fX\u00ac\u0093\u00c2\u00e1\u0015\u0004\u0010\u00e4\u00a42A\u00bc4\u0003\u00c8N\u0003\u00b1\u0084\u00fd\u0011\u00b2(\u00bf\u00c9\u00a1\u00ad\u00d0]\u00fd\u00b3\u00c6\u0098\u00bd\u00819_\u008b\u0018z\u0098 \u00a3\u00d2\u0094[\f\u0091*\u00f0\u00af\n\u0085\u0005\u009f\u000e\u001a\u008a\u00e275Z\u001e%\u00e8\u00c3\u00ad+\u000fj\u0001B\u0098\u00f8\u0010\u00f3g~\u00a6\u007fh}\u00f8\u000f4Z\u00831\u00b1\u00c9\u00cb\u0010\u009f\u00d0\u0098\u0090\u00b6YFu]\u00e8\u00c7\u0081\u00f8e\u001d\u00f7 \u0015\u00c0\u00cb\u00f6\u00d1\u00ea2\u0099\u00a3\u00a0\u008c\u00c0V\u001ar\u0011R\u00f5D\u00ef\u00f6\f\u00d6:;\u00f2\u00c3!\u00f1\u00e8\u00b5N8\u0005}cK#As\u00e1\u0086)#\u00a4\u00c5\u0010\u00b8\u00c2uJR\u0018\u00a4\u00f1b\u0081j\u008c,\u00bc\u00ae\u00e6\u0093\u00d8E9\u00a7)\u00e2N\u00fa\u008b\u0094Ke\u00fb\u0012\u001e\u001f[\u008d\u0010\u00fc\u001ck\u00e7\u00c77";
                        var17_8 = "\u00d5\u00c2\u00dcqO;\u001a\u00ffv\u00f0\u00d2\u00beSW\u00cf\u0015\u000f\u00ed\u008c\u00f9\u0097\u0095\u0016|\u0094\u0003\AutoTool\\h\u001e\u0007\u0010\u0092\u00a0\u000bB+\u00a2\u00c6\u00f9Go\u00a3\u00ad\u009f]\u00d1\u00c5\u0010=\u0081\u00eb\u00a8\u00d4e\u0080[\u00bc[\u0085>B\u001f\u00ff\u00c1\u0088\u0092s\u0010\u008d\u00af \u00e4\u00f6[\u00c3\u00cbs\u0006\u0007Q\u00a0j\u00f1\u00a7n\u00eb#UKx]TT\u0080\u00b7Q\u00a7M#\u001d\u00c5\u00cf\u0016\u00a2\u009c1\u0007\u00fd\b:\u000b\u00ba\u00fc\u00de?\u009a3\u00b6\u00a6\u0007\u0007\u000e\u00e4p\u00a1d@\u00f7;Sd\u000bi\"\u00bf\u000bA0\u00ea\u00a9}Q\u00e4\u00f1\u00dc\u009f~\u0012\u00f1\u00d4h}O\Notifier\u00a0\u00cf\u00ce\fX\u00ac\u0093\u00c2\u00e1\u0015\u0004\u0010\u00e4\u00a42A\u00bc4\u0003\u00c8N\u0003\u00b1\u0084\u00fd\u0011\u00b2(\u00bf\u00c9\u00a1\u00ad\u00d0]\u00fd\u00b3\u00c6\u0098\u00bd\u00819_\u008b\u0018z\u0098 \u00a3\u00d2\u0094[\f\u0091*\u00f0\u00af\n\u0085\u0005\u009f\u000e\u001a\u008a\u00e275Z\u001e%\u00e8\u00c3\u00ad+\u000fj\u0001B\u0098\u00f8\u0010\u00f3g~\u00a6\u007fh}\u00f8\u000f4Z\u00831\u00b1\u00c9\u00cb\u0010\u009f\u00d0\u0098\u0090\u00b6YFu]\u00e8\u00c7\u0081\u00f8e\u001d\u00f7 \u0015\u00c0\u00cb\u00f6\u00d1\u00ea2\u0099\u00a3\u00a0\u008c\u00c0V\u001ar\u0011R\u00f5D\u00ef\u00f6\f\u00d6:;\u00f2\u00c3!\u00f1\u00e8\u00b5N8\u0005}cK#As\u00e1\u0086)#\u00a4\u00c5\u0010\u00b8\u00c2uJR\u0018\u00a4\u00f1b\u0081j\u008c,\u00bc\u00ae\u00e6\u0093\u00d8E9\u00a7)\u00e2N\u00fa\u008b\u0094Ke\u00fb\u0012\u001e\u001f[\u008d\u0010\u00fc\u001ck\u00e7\u00c77".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = GuiMove.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00da\u00ff\u00db\u00b1\u00c9\u00b6\u0007\u00ed\u00e2\u00acJk\u0097}\u00c9R\u0080z\u00a6\u00d2\u000f\u00bfs\u00a25\u00ad\u00d5rQ-%i\u0010\u0099\\0eP{B\u00f7\u00e7\u0086]s<!7\u0095";
                            var17_8 = "\u00da\u00ff\u00db\u00b1\u00c9\u00b6\u0007\u00ed\u00e2\u00acJk\u0097}\u00c9R\u0080z\u00a6\u00d2\u000f\u00bfs\u00a25\u00ad\u00d5rQ-%i\u0010\u0099\\0eP{B\u00f7\u00e7\u0086]s<!7\u0095".length();
                            var14_9 = 32;
                            var13_10 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = GuiMove.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                GuiMove.c = var18_5;
                GuiMove.d = new String[11];
                GuiMove.m = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[4];
                var3_15 = 0;
                var4_16 = "\u00b7\u008ba!R \u00cf\u00c9\u00de\u0082\u00ed\u00ed_]\u00fb$";
                var5_17 = "\u00b7\u008ba!R \u00cf\u00c9\u00de\u0082\u00ed\u00ed_]\u00fb$".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u00f3\u0091\u00ba\u0093\u00c9,6\fB\u00c6K\u0081\u00ae\u008a3\u00a8";
                    var5_17 = "\u00f3\u0091\u00ba\u0093\u00c9,6\fB\u00c6K\u0081\u00ae\u008a3\u00a8".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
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
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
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
        GuiMove.g = var6_14;
        GuiMove.l = new Integer[4];
        var26_22 = new KProperty[1];
        8230860292047391919L ^ var20;
        5578988777722336168L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(GuiMove.class, "clickBypass", "getClickBypass()Lsu/catlean/EnumHolder23;", 0));
        GuiMove.K = var26_22;
        GuiMove.t = new GuiMove(var24_2);
        5335501902383411768L ^ var20;
        2787042968162584271L ^ var20;
        GuiMove.k = SettingFactory.M((ModuleApi)GuiMove.t, "bypass", EnumHolder23.NONE, null, null, 12, null, var22Fixall);
        GuiMove.J = CollectionsKt.emptyList();
        GuiMove.R = new LinkedList<E>();
        GuiMove.q = new AtomicBoolean();
        GuiMove.s = new LinkedHashMap<K, V>();
        GuiMove.y = new LinkedHashMap<K, V>();
    }

    public static void g(int n10) {
        o = n10;
    }

    public static int I() {
        return o;
    }

    public static int d() {
        int n10 = GuiMove.I();
        try {
            if (n10 == 0) {
                return 123;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw GuiMove.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5FE3;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/GuiMove", exception);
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
            GuiMove.d[n11] = GuiMove.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiMove.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiMove" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x71F;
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
                throw new RuntimeException("su/catlean/GuiMove", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiMove.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiMove.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiMove" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiMove.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiMove.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

