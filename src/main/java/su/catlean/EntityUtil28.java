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
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.FastLatency;
import su.catlean.IClientService;

public final class EntityUtil28
implements IClientService {
    @NotNull
    public static final EntityUtil28 o;
    @NotNull
    private static final ArrayDeque O;
    private static long v;
    private static float J;
    private static int V;
    @NotNull
    private static List D;
    private static long x;
    private static long U;
    private static ModuleBase[] Z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EntityUtil28() {
    }

    @NotNull
    public final List G() {
        return D;
    }

    public final void O(@NotNull List list, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)EntityUtil28.a("b", (int)572, (long)(0x5A65CE3A5B7D11A3L ^ a10))));
        D = list;
    }

    public final long C() {
        return x;
    }

    public final float V() {
        return new BigDecimal(J).setScale(WatermarkWidget, RoundingMode.HALF_UP).floatValue();
    }

    public final float e(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x5D5304303B1DL;
        return new BigDecimal(20.0 * (double)this.N(l11)).setScale(WatermarkWidget, RoundingMode.HALF_UP).floatValue();
    }

    public final float N(long l10) {
        float f10;
        boolean bl2;
        block16: {
            block14: {
                block17: {
                    CharSequence charSequence;
                    Object object;
                    CallSite callSite;
                    block15: {
                        long l11 = (l10 = a ^ l10) ^ 0x65E000C96A25L;
                        callSite = ReflectionInterop.a("A", (long)-1933660826149878529L, (long)l10);
                        try {
                            try {
                                try {
                                    try {
                                        if (callSite == null || (object = Mc.Y(l11).getServerInfo()) == null) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    String string = object.address;
                                    charSequence = string;
                                    object = string;
                                    if (l10 < 0L || callSite == null) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (charSequence == null) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            object = (CharSequence)object;
                            charSequence = (CharSequence)((Object)EntityUtil28.a("b", (int)18377, (long)(0x24CDED1C439C7EBAL ^ l10)));
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            bl2 = StringsKt.contains$default((CharSequence)object, charSequence, false, WatermarkWidget, null);
                            if (callSite == null) break block16;
                            if (!bl2) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = true;
                        break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = false;
                break block16;
            }
            bl2 = false;
        }
        try {
            f10 = bl2 ? 1.0f : 1000.0f / RangesKt.coerceAtLeast((float)v, 1.0f);
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    @Flow(priority=10)
    private final void B(PlayerUpdateEvent playerUpdateEvent) {
        int n10;
        block7: {
            block6: {
                long l10;
                long l11 = l10 = a ^ 0x6D14A99EE230L;
                long l12 = l11 ^ 0x2FED1D6D493FL;
                long l13 = l11 ^ 0xD7F979039ECL;
                int n11 = (int)(l13 >>> 48);
                int n12 = (int)(l13 << 16 >>> 48);
                int n13 = (int)(l13 << 32 >>> 32);
                long l14 = l11 ^ 0x527EDA4A47ADL;
                D.clear();
                D.addAll(this.W(l14));
                String string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                try {
                    ClientPlayNetworkHandler clientPlayNetworkHandler;
                    try {
                        try {
                            if (string == null || (clientPlayNetworkHandler = Mc.H((short)n11, (short)n12, n13).getNetworkHandler()) == null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if ((clientPlayNetworkHandler = clientPlayNetworkHandler.getPlayerListEntry(Mc.f(l12).getUuid())) == null) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = clientPlayNetworkHandler.getLatency();
                    break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        V = n10;
    }

    @Flow
    private final void M(ReceivePacket receivePacket) {
        block32: {
            block33: {
                long l10;
                block34: {
                    block35: {
                        float f10;
                        block40: {
                            block41: {
                                String string;
                                long l11;
                                block39: {
                                    long l12;
                                    long l13;
                                    block38: {
                                        block36: {
                                            block37: {
                                                long l14 = l13 = a ^ 0x21EB4FAEB4E2L;
                                                long l15 = l14 ^ 0x6312FB5D1FEDL;
                                                long l16 = l14 ^ 0x418071A06F3EL;
                                                int n10 = (int)(l16 >>> 48);
                                                int n11 = (int)(l16 << 16 >>> 48);
                                                int n12 = (int)(l16 << 32 >>> 32);
                                                l11 = l14 ^ 0x55D606DE513AL;
                                                string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (string == null) break block32;
                                                                                if (!(receivePacket.getPacket() instanceof WorldTimeUpdateS2CPacket)) break block33;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            l10 = x;
                                                                            if (string == null) break block34;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (l10 == 0L) break block35;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    l10 = Mc.Z() - x;
                                                                    if (string == null) break block36;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v = l10;
                                                                if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player == null) break block37;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            l12 = Mc.f((long)l15).age;
                                                            if (string == null) break block38;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        long cfr_ignoredFixall = 0x77767389CE3D4C81L ^ l13;
                                                        if (l12 >= 20) break block37;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    O.clear();
                                                    return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            l10 = v;
                                        }
                                        try {
                                            if (string == null) break block34;
                                            long l17 = l10 - 0L;
                                            l12 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        ArrayDeque arrayDeque;
                                        try {
                                            try {
                                                if (l12 <= 0) break block35;
                                                arrayDeque = O;
                                                if (string == null) break block39;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            long cfr_ignored_2 = 0x77767389CE3D4C81L ^ l13;
                                            if (arrayDeque.size() < 20) break block39;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        arrayDeque = O.removeFirst();
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                float f11 = 20.0f * this.N(l11);
                                try {
                                    try {
                                        try {
                                            try {
                                                f10 = f11;
                                                if (string == null) break block40;
                                                if (Float.isNaN(f10)) break block41;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            f10 = f11;
                                            if (string == null) break block40;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (Float.isInfinite(f10)) break block41;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    O.add(Float.valueOf(f11));
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            f10 = (float)CollectionsKt.averageOfFloat(O);
                        }
                        J = f10;
                    }
                    l10 = Mc.Z();
                }
                x = l10;
            }
            U = Mc.Z();
        }
    }

    public final int X(@NotNull PlayerEntity pl2, long a10) {
        PlayerListEntry playerListEntry;
        block16: {
            int n10;
            int n11;
            int n12;
            block13: {
                int n13;
                block14: {
                    block15: {
                        CallSite callSite;
                        block12: {
                            long l10 = a10 = a ^ a10;
                            long l11 = l10 ^ 0x20AF5AE0F63EL;
                            long l12 = l10 ^ 0x4863688388E3L;
                            long l13 = l10 ^ 0x23DD01D86EDL;
                            n12 = (int)(l13 >>> 48);
                            n11 = (int)(l13 << 16 >>> 48);
                            n10 = (int)(l13 << 32 >>> 32);
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-808848084667099885L, (long)a10);
                            Intrinsics.checkNotNullParameter(pl2, (String)((Object)EntityUtil28.a("b", (int)27482, (long)(0x7F835A6469DC43C0L ^ a10))));
                            callSite = callSite2;
                            try {
                                try {
                                    n13 = Intrinsics.areEqual(pl2, Mc.f(l11));
                                    if (callSite == null) break block12;
                                    if (n13 == 0) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n13 = FastLatency.K.Z(l12);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (callSite == null) break block14;
                                if (n13 == 0) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n13 = FastLatency.K.A();
                            break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n13 = V;
                }
                return n13;
            }
            try {
                short s10 = (short)n12;
                if (a10 > 0L) {
                    ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H(s10, (short)n11, n10).getNetworkHandler();
                    Intrinsics.checkNotNull(clientPlayNetworkHandler);
                    if (clientPlayNetworkHandler.getPlayerListEntry(pl2.getUuid()) != null) break block16;
                    s10 = 0;
                }
                return s10;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        PlayerListEntry playerListEntry2 = playerListEntry;
        return playerListEntry2.getLatency();
    }

    public static /* synthetic */ int h(EntityUtil28 vi2, PlayerEntity playerEntity, int n10, long l10, Object object) {
        int n11;
        block2: {
            long l11;
            block3: {
                long l12 = l10 = a ^ l10;
                long l13 = l12 ^ 0x1A8C9376CEC1L;
                l11 = l12 ^ 0x90287E391FAL;
                CallSite callSite = ReflectionInterop.a("A", (long)-3730846568354435604L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == null) break block2;
                    if (n11 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                playerEntity = (PlayerEntity)Mc.f(l13);
            }
            n11 = vi2.X(playerEntity, l11);
        }
        return n11;
    }

    public final boolean X(long l10) {
        Object object;
        String string;
        block11: {
            block12: {
                block10: {
                    long l11 = (l10 = a ^ l10) ^ 0x2E9E2682AEEBL;
                    int n10 = (int)(l11 >>> 48);
                    int n11 = (int)(l11 << 16 >>> 48);
                    int n12 = (int)(l11 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)-2539950680819974891L, (long)l10);
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (callSite == null || (string = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).world) == null) break block10;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if ((string = string.getRegistryKey()) == null) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if ((string = string.getValue()) == null) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            String string2 = string.getPath();
                            object = string2;
                            string = string2;
                            if (callSite == null) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (object != null) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                string = "";
            }
            object = EntityUtil28.a("b", (int)8563, (long)(0x5B93226D286BA1E8L ^ l10));
        }
        return Intrinsics.areEqual(string, object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List W(long l10) {
        List list;
        long l11 = (l10 = a ^ l10) ^ 0x1B5555A5BDDAL;
        List list2 = new ArrayList();
        CallSite callSite = ReflectionInterop.a("A", (long)-6525985317590416198L, (long)l10);
        block2: for (WorldChunk worldChunk : this.U(l11)) {
            try {
                do {
                    if (l10 >= 0L) {
                        list = list2;
                        if (callSite == null) return list;
                        list.addAll(worldChunk.getBlockEntities().values());
                    }
                    if (callSite != null) continue block2;
                } while (l10 < 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        list = list2;
        return list;
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final List U(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [17[DOLOOP]], but top level block is 4[TRYBLOCK]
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
    @NotNull
    public final List j(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [13[DOLOOP]], but top level block is 15[SIMPLE_IF_TAKEN]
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

    public final boolean h(long l10) {
        boolean bl2;
        block4: {
            block5: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)3238378978161020196L, (long)l10);
                try {
                    try {
                        bl2 = O.size();
                        if (callSite == null) break block4;
                        if (bl2 >= EntityUtil28.b("e", (int)16628, (long)(0x77765C425AC87D65L ^ l10))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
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

    public final long v() {
        return U - x;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil28.a = KeyCombiner.a(3863533360501735101L, 3679372668237079523L, MethodHandles.lookup().lookupClass()).a(151599645041310L);
                        var20 = EntityUtil28.a ^ 76755815350739L;
                        EntityUtil28.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new ModuleBase[1], (long)7600383171444913547L, (long)var20);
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
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u00edM\u001b\u00d5-\u00b2,\u0080\u00fd\u008d\u00e37\u00f9\u00c7!\u009b(\u00d8@\u00f5u`\u00c0\u00b2\u001513\u00a0Ek\u0019W$\u00f7X<)\u00e7rP\u00f9\u00b0\u0083\u0017i\u00d6\u00f0\u00bb\u00eb\u008ej\u0019\u00c0>\u009d\u00aa\u00d8 *\u00a1\u00cf\u000eR\u00bcV\u00dd\u0082\u00b8\u00b1\u00d0T4\u00d6X\u00d5\u00ec\u00fb\u00ff:w\u00c2\u00c6SI:\u007fU\u00e5\u00ea\u00d2";
                        var17_6 = "\u00edM\u001b\u00d5-\u00b2,\u0080\u00fd\u008d\u00e37\u00f9\u00c7!\u009b(\u00d8@\u00f5u`\u00c0\u00b2\u001513\u00a0Ek\u0019W$\u00f7X<)\u00e7rP\u00f9\u00b0\u0083\u0017i\u00d6\u00f0\u00bb\u00eb\u008ej\u0019\u00c0>\u009d\u00aa\u00d8 *\u00a1\u00cf\u000eR\u00bcV\u00dd\u0082\u00b8\u00b1\u00d0T4\u00d6X\u00d5\u00ec\u00fb\u00ff:w\u00c2\u00c6SI:\u007fU\u00e5\u00ea\u00d2".length();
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
                            var18_3[var16_4++] = EntityUtil28.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d1`\u00b6\u00c3\u00b9\u00fd\u00ff\u0084\u0095\u00c2\u00fb\u00b42\u0002\u00ce\u00cfv\u00f0\u009c\u0082\u00b8p\u00d3\u00872\u00b3\u001f\u00b2r\u0087\u00ae\u0011\u0010\u008a&\u00b0d\u00bb\u0084\u00f1+\u00c2h\u00cc\u00ea\u00d0\u00af\u00b7\u00dc";
                            var17_6 = "\u00d1`\u00b6\u00c3\u00b9\u00fd\u00ff\u0084\u0095\u00c2\u00fb\u00b42\u0002\u00ce\u00cfv\u00f0\u009c\u0082\u00b8p\u00d3\u00872\u00b3\u001f\u00b2r\u0087\u00ae\u0011\u0010\u008a&\u00b0d\u00bb\u0084\u00f1+\u00c2h\u00cc\u00ea\u00d0\u00af\u00b7\u00dc".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = EntityUtil28.a(var19_9).intern();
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
                EntityUtil28.b = var18_3;
                EntityUtil28.c = new String[5];
                EntityUtil28.g = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00eb\u00c0\u009b\u00c1\u0082#*\u00fe|\u00fccOD\u00ae-\u0016";
                var5_15 = "\u00eb\u00c0\u009b\u00c1\u0082#*\u00fe|\u00fccOD\u00ae-\u0016".length();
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
                    var4_14 = "\u00a8P.8\u00b2q\u00a6\u00e8\u009a\u008d\u00a5H\u0088\u00a7\u00daB";
                    var5_15 = "\u00a8P.8\u00b2q\u00a6\u00e8\u009a\u008d\u00a5H\u0088\u00a7\u00daB".length();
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
        EntityUtil28.e = var6_12;
        EntityUtil28.f = new Integer[4];
        EntityUtil28.o = new EntityUtil28();
        1173274985126109874L ^ var20;
        EntityUtil28.O = new ArrayDeque<E>(20);
        EntityUtil28.v = 1L;
        EntityUtil28.D = new ArrayList<E>();
    }

    public static void U(ModuleBase[] k9Array) {
        Z = k9Array;
    }

    public static ModuleBase[] S() {
        return Z;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5CAA;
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
                throw new RuntimeException("su/catlean/EntityUtil28", exception);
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
            EntityUtil28.c[n11] = EntityUtil28.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EntityUtil28.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1190;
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
                throw new RuntimeException("su/catlean/EntityUtil28", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil28.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil28.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EntityUtil28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil28.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil28.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

