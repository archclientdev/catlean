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
import java.util.ArrayList;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.Event;
import su.catlean.api.event.events.network.PlayerEntityDeathEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.Mc;
import su.catlean.Notifier;
import su.catlean.EntityUtil27;
import su.catlean.Comparator18;

public final class ServerPlayers {
    @NotNull
    public static final ServerPlayers c;
    @NotNull
    private static final Map e;
    @NotNull
    private static final Map S;
    private static int t;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;
    private static final long j;

    private ServerPlayers() {
    }

    @Flow(priority=10)
    private final void O(ReceivePacket receivePacket) {
        block23: {
            Notifier ts2;
            PlayerEntity playerEntity;
            int n10;
            int n11;
            int n12;
            long l10;
            block27: {
                PlayerEntity playerEntity2;
                PlayerEntity playerEntity3;
                Object object;
                String string;
                long l11;
                int n13;
                int n14;
                int n15;
                block28: {
                    block26: {
                        Entity entity;
                        block25: {
                            EntityStatusS2CPacket entityStatusS2CPacket;
                            int n16;
                            int n17;
                            int n18;
                            block24: {
                                byte by2;
                                Packet<?> packet;
                                block22: {
                                    long l12 = l10 = a ^ 0x6728420EF992L;
                                    long l13 = l12 ^ 0x3C607333235L;
                                    n18 = (int)(l13 >>> 48);
                                    n17 = (int)(l13 << 16 >>> 32);
                                    n16 = (int)(l13 << 48 >>> 48);
                                    long l14 = l12 ^ 0x414F5F4B0753L;
                                    n15 = (int)(l14 >>> 48);
                                    n14 = (int)(l14 << 16 >>> 48);
                                    n13 = (int)(l14 << 32 >>> 32);
                                    l11 = l12 ^ 0xB11E7D5095DL;
                                    long l15 = l12 ^ 0x572AA1364C46L;
                                    n12 = (int)(l15 >>> 56);
                                    n11 = (int)(l15 << 8 >>> 32);
                                    n10 = (int)(l15 << 40 >>> 40);
                                    packet = receivePacket.getPacket();
                                    string = "[Lsu.catlean.ModuleBase;@6c33da7a";
                                    try {
                                        try {
                                            try {
                                                by2 = packet instanceof EntityStatusS2CPacket;
                                                if (string == null) break block22;
                                                if (by2 == 0) break block23;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            entityStatusS2CPacket = (EntityStatusS2CPacket)packet;
                                            if (string == null) break block24;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        by2 = entityStatusS2CPacket.getStatus();
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    long cfr_ignored_0 = 0x4CE9AD19D6548E98L ^ l10;
                                    if (by2 != 35) break block23;
                                    entityStatusS2CPacket = (EntityStatusS2CPacket)packet;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            object = entityStatusS2CPacket.getEntity((World)Mc.i((char)n18, n17, (short)n16));
                            try {
                                try {
                                    entity = object;
                                    if (string == null) break block25;
                                    if (!(entity instanceof PlayerEntity)) break block26;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                entity = object;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        playerEntity3 = (PlayerEntity)entity;
                        break block28;
                    }
                    playerEntity3 = null;
                }
                try {
                    if (playerEntity3 == null) {
                        return;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                playerEntity = playerEntity2;
                try {
                    if (Intrinsics.areEqual(playerEntity, Mc.H((short)((short)n15), (short)((short)n14), (int)n13).player)) {
                        return;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                Map map = e;
                object = playerEntity.getName().getString();
                String string2 = playerEntity.getName().getString();
                long cfr_ignoredFixall = 0x123A48749E73B7E2L ^ l10;
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Integer n19 = ((Number)e.getOrDefault(string2, 0)).intValue() + 1;
                try {
                    try {
                        map.put(object, n19);
                        ts2 = Notifier.O;
                        if (string == null) break block27;
                        if (!ts2.Z(l11)) break block23;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ts2 = Notifier.O;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            String string = playerEntity.getName().getString();
            long cfr_ignored_2 = 0x3ACF82B0A3B8BDB6L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string3 = playerEntity.getName().getString();
            long cfr_ignored_3 = 0x3ACF82B0A3B8BDB6L ^ l10;
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            int n20 = ((Number)e.getOrDefault(string3, 0)).intValue();
            String string4 = string;
            ts2.x((byte)n12, n11, string4, n20, n10);
        }
    }

    @Flow(priority=10)
    private final void i(PlayerUpdateEvent playerUpdateEvent) {
        int n10;
        boolean bl2;
        Object object;
        Object object2;
        String string;
        Object object3;
        Iterator iterator222;
        int n11;
        Iterable iterable;
        long l10;
        block34: {
            long l11 = l10 = a ^ 0x471007A3C4AL;
            long l12 = l11 ^ 0x609F4547F7EDL;
            int n12 = (int)(l12 >>> 48);
            int n13 = (int)(l12 << 16 >>> 32);
            int n14 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x8497C2B258L;
            List list = Mc.i((char)n12, n13, (short)n14).getPlayers();
            long cfr_ignoredFixall = 0x28C42CD8074791D7L ^ l10;
            Intrinsics.checkNotNullExpressionValue(list, "players(...)");
            iterable = list;
            n11 = 0;
            Iterable iterable2 = iterable;
            iterator222 = new ArrayList();
            boolean bl3 = false;
            object3 = iterable2.iterator();
            string = "[Lsu.catlean.ModuleBase;@6c33da7a";
            while (object3.hasNext()) {
                boolean bl4;
                block39: {
                    block37: {
                        block38: {
                            block35: {
                                object2 = object3.next();
                                object = (AbstractClientPlayerEntity)object2;
                                bl2 = false;
                                try {
                                    block36: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                float f10 = object.getHealth() - 0.0f;
                                                                n10 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                                                                if (string == null) break block34;
                                                                if (string == null) break block35;
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (n10 <= 0) break block36;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        bl4 = object.isAlive();
                                                        if (string == null) break block35;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (!bl4) break block36;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                bl4 = object.isDead();
                                                if (string == null) break block35;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (!bl4) break block37;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    bl4 = Intrinsics.areEqual(object, Mc.f(l13));
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                try {
                                    if (string == null) break block38;
                                    if (bl4) break block37;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bl4 = S.containsKey(object.getName().getString());
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            if (string == null) break block39;
                            if (bl4) break block37;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl4 = true;
                        break block39;
                    }
                    bl4 = false;
                }
                if (!bl4) continue;
                iterator222.add(object2);
                if (string != null) continue;
                break;
            }
            iterable = (List)((Object)iterator222);
            n10 = 0;
        }
        n11 = n10;
        for (Iterator iterator222 : iterable) {
            AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)iterator222;
            boolean bl5 = false;
            object = object2 = PlayerEntityDeathEvent.INSTANCE;
            bl2 = false;
            try {
                ((PlayerEntityDeathEvent)object).setPlayer((PlayerEntity)abstractClientPlayerEntity);
                String string2 = abstractClientPlayerEntity.getName().getString();
                long cfr_ignored_2 = 0x3ACFE1E9E1CC786EL ^ l10;
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                ((PlayerEntityDeathEvent)object).setTotemsPopped(((Number)e.getOrDefault(string2, 0)).intValue());
                ((Event)object2).call();
                S.put(abstractClientPlayerEntity.getName().getString(), Mc.Z());
                e.remove(abstractClientPlayerEntity.getName().getString());
                if (string != null && string != null) continue;
                break;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        iterable = new ArrayList();
        Object object4 = S;
        boolean bl6 = false;
        for (Map.Entry entry : object4.entrySet()) {
            block40: {
                object3 = entry;
                boolean bl7 = false;
                object = (String)object3.getKey();
                long l14 = ((Number)object3.getValue()).longValue();
                try {
                    try {
                        try {
                            if (string == null) break;
                            if (string == null) break block40;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (Mc.Z() - l14 <= j) break block40;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iterable.add(object);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (string != null) continue;
            break;
        }
        object4 = iterable;
        bl6 = false;
        iterator222 = object4.iterator();
        while (iterator222.hasNext()) {
            Object t10 = iterator222.next();
            object3 = (String)t10;
            boolean bl8 = false;
            try {
                S.remove(object3);
                if (string != null && string != null) continue;
                break;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final int s(@NotNull PlayerEntity entity, long a10, short a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x51AFEA8D8260L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(entity, (String)((Object)ServerPlayers.a("e", (int)30507, (long)(0x31E0EAEBE3A134F9L ^ l10))));
        String string = entity.getName().getString();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)ServerPlayers.a("e", (int)16070, (long)(0x3ACFFBA770397D13L ^ l10))));
        String string2 = string;
        return this.J(n10, string2, (short)n11, (char)n12);
    }

    public final int J(int a10, @NotNull String name, short a11, char a12) {
        int n10;
        block5: {
            block4: {
                long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
                CallSite callSite = ReflectionInterop.a("A", (long)-4925396390885074320L, (long)l10);
                Intrinsics.checkNotNullParameter(name, (String)((Object)ServerPlayers.a("e", (int)21570, (long)(0x4E3E36E82F5319EAL ^ l10))));
                CallSite callSite2 = callSite;
                try {
                    Integer n11;
                    try {
                        if (callSite2 == null || (n11 = (Integer)e.get(name)) == null) break block4;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n10 = n11;
                    break block5;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n10 = 0;
        }
        return n10;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final PlayerEntity i(float range, long a, @NotNull EnumHolder113 targetBy, boolean ignoreNaked, boolean ignoreCreative) {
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
     * WARNING - void declaration
     */
    public static PlayerEntity q(ServerPlayers um2, float f10, EnumHolder113 rw2, boolean bl2, boolean bl3, int n10, Object object, long l10) {
        boolean bl4;
        long l11;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var5_6;
                    long l12;
                    block5: {
                        l11 = (l12 = a ^ l12) ^ 0x7FB7305EF5B4L;
                        callSite = ReflectionInterop.a("A", (long)3733495987418321413L, (long)l12);
                        try {
                            bl5 = var5_6 & 4;
                            if (callSite == null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                    }
                    bl5 = var5_6 & ServerPlayers.b("c", (int)10249, (long)(0x652095D30B12EF70L ^ l12));
                }
                try {
                    if (callSite == null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return um2.i(f10, l11, rw2, bl2, bl4);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final List c(float var1Fixall, boolean var2_2, boolean var3_3, long var4_4) {
        block38: {
            block39: {
                EnumHolder135 = var4_4 = ServerPlayers.a ^ var4_4;
                Proxy = EnumHolder135 ^ 132534128612893L;
                var6_5 = (int)(Proxy >>> 48);
                var7_6 = (int)(Proxy << 16 >>> 32);
                var8_7 = (int)(Proxy << 48 >>> 48);
                var9_8 = EnumHolder135 ^ 27014592287656L;
                ShaderManager = EnumHolder135 ^ 45242501547141L;
                var11_9 = (int)(ShaderManager >>> 32);
                var12_10 = (int)(ShaderManager << 32 >>> 48);
                var13_11 = (int)(ShaderManager << 48 >>> 48);
                Internal36 = ReflectionInterop.a("A", (long)5859285152322302085L, (long)var4_4);
                ReflectionUtil156 = Mc.i((char)var6_5, var7_6, (short)var8_7).getPlayers();
                Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)ServerPlayers.a("e", (int)16640, (long)(7549279388914640473L ^ var4_4)));
                var15_12 = ReflectionUtil156;
                var14_13 = Internal36;
                var16_14 = false;
                var17_15 = var15_12;
                var18_16 = new ArrayList<E>();
                var19_17 = false;
                for (T var21_19 : var17_15) {
                    block47: {
                        block41: {
                            block48: {
                                block45: {
                                    block46: {
                                        block44: {
                                            block43: {
                                                block42: {
                                                    block40: {
                                                        var22_20 = (AbstractClientPlayerEntity)var21_19;
                                                        var23_21 = false;
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var4_4 <= 0L) break block38;
                                                                    EnumHolder136 = var22_20.isDead();
                                                                    if (var14_13 == null) break block39;
                                                                    EnumHolder137 = var14_13;
                                                                    if (var4_4 >= 0L) {
                                                                        if (EnumHolder137 == null) break block40;
                                                                    }
                                                                    ** GOTO lbl59
                                                                }
                                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (EnumHolder136) break block41;
                                                            }
                                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            Intrinsics.checkNotNull(var22_20);
                                                            ItemUtil10 = EntityUtil27.F(var11_9, (short)var12_10, (PlayerEntity)var22_20, var13_11);
                                                        }
                                                        catch (NoWhenBranchMatchedException v10) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            EnumHolder137 = var14_13;
lbl59:
                                                            // WatermarkWidget sources

                                                            if (var4_4 >= 0L) {
                                                                if (EnumHolder137 == null) break block42;
                                                                if (ItemUtil10 != 0) break block41;
                                                            }
                                                            ** GOTO lbl78
                                                        }
                                                        catch (NoWhenBranchMatchedException v11) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        ItemUtil10 = Intrinsics.areEqual(var22_20, Mc.f(var9_8));
                                                    }
                                                    catch (NoWhenBranchMatchedException v12) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        EnumHolder137 = var14_13;
lbl78:
                                                        // WatermarkWidget sources

                                                        if (var4_4 >= 0L) {
                                                            if (EnumHolder137 == null) break block43;
                                                            if (ItemUtil10 != 0) break block41;
                                                        }
                                                        ** GOTO lbl97
                                                    }
                                                    catch (NoWhenBranchMatchedException v13) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    cfr_temp_0 = Mc.f(var9_8).distanceTo((Entity)var22_20) - var1Fixall;
                                                    ItemUtil10 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                }
                                                catch (NoWhenBranchMatchedException v14) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            try {
                                                EnumHolder137 = var14_13;
lbl97:
                                                // WatermarkWidget sources

                                                if (var4_4 > 0L) {
                                                    if (EnumHolder137 == null) break block44;
                                                    if (ItemUtil10 >= 0) break block41;
                                                }
                                                ** GOTO lbl112
                                            }
                                            catch (NoWhenBranchMatchedException v15) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            ItemUtil10 = (int)var2_2;
                                        }
                                        try {
                                            try {
                                                try {
                                                    EnumHolder137 = var14_13;
lbl112:
                                                    // WatermarkWidget sources

                                                    if (EnumHolder137 == null) break block45;
                                                    if (ItemUtil10 == 0) break block46;
                                                }
                                                catch (NoWhenBranchMatchedException v16) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                ItemUtil10 = var22_20.getArmor();
                                                v17 = var14_13;
                                                if (var4_4 >= 0L) {
                                                    if (v17 == null) break block45;
                                                }
                                                ** GOTO lbl142
                                            }
                                            catch (NoWhenBranchMatchedException v18) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (ItemUtil10 <= 0) break block41;
                                        }
                                        catch (NoWhenBranchMatchedException v19) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    ItemUtil10 = (int)var3_3;
                                }
                                try {
                                    try {
                                        try {
                                            v17 = var14_13;
lbl142:
                                            // WatermarkWidget sources

                                            if (v17 == null) break block47;
                                            if (ItemUtil10 == 0) break block48;
                                        }
                                        catch (NoWhenBranchMatchedException v20) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        ItemUtil10 = (int)var22_20.isCreative();
                                        if (var14_13 == null) break block47;
                                    }
                                    catch (NoWhenBranchMatchedException v21) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (ItemUtil10 != 0) break block41;
                                }
                                catch (NoWhenBranchMatchedException v22) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            ItemUtil10 = 1;
                            break block47;
                        }
                        ItemUtil10 = 0;
                    }
                    if (ItemUtil10 == 0) continue;
                    var18_16.add(var21_19);
                    if (var14_13 != null) continue;
                    break;
                }
                var15_12 = (List)var18_16;
                if (var4_4 <= 0L) break block38;
                EnumHolder136 = false;
            }
            var16_14 = EnumHolder136;
        }
        return CollectionsKt.sortedWith(var15_12, new Comparator18());
    }

    /*
     * WARNING - void declaration
     */
    static List S(ServerPlayers um2, float f10, boolean bl2, boolean bl3, int n10, Object object, long l10) {
        boolean bl4;
        long l11;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var4_5;
                    block5: {
                        long l12;
                        l11 = (l12 = a ^ l12) ^ 0x36F716FB0338L;
                        callSite = ReflectionInterop.a("A", (long)-2418398815613501531L, (long)l12);
                        try {
                            bl5 = var4_5 & WatermarkWidget;
                            if (callSite == null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                    }
                    bl5 = var4_5 & 4;
                }
                try {
                    if (callSite == null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return um2.c(f10, bl2, bl4, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity D(float range, int a, boolean ignoreNaked, boolean ignoreCreative, int a, byte a) {
        block13: {
            block14: {
                block15: {
                    block11: {
                        block12: {
                            EnumHolder135 = var7_7 = ((long)a << 32 | (long)a << 40 >>> 32 | (long)a << 56 >>> 56) ^ ServerPlayers.a;
                            var9_8 = EnumHolder135 ^ 129269367489700L;
                            var11_9 = EnumHolder135 ^ 26583174290196L;
                            var14_10 = this.c(range, ignoreNaked, ignoreCreative, var9_8);
                            var15_11 = false;
                            var13_12 = ReflectionInterop.a("A", (long)1867969589852272697L, (long)var7_7);
                            var16_13 = var14_10.iterator();
                            try {
                                try {
                                    Proxy = var16_13;
                                    if (var13_12 == null) break block11;
                                    if (Proxy.hasNext()) break block12;
                                }
                                catch (NoWhenBranchMatchedException ShaderManager) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Internal36 = null;
                                break block13;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        Proxy = var16_13.next();
                    }
                    var17_14 /* !! */  = Proxy;
                    try {
                        try {
                            EnumHolder136 = var16_13;
                            if (var13_12 == null) break block14;
                            if (EnumHolder136.hasNext()) break block15;
                        }
                        catch (NoWhenBranchMatchedException EnumHolder137) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Internal36 = var17_14 /* !! */ ;
                        break block13;
                    }
                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                EnumHolder136 = var17_14 /* !! */ ;
            }
            var18_15 = (PlayerEntity)EnumHolder136;
            var19_17 = false;
            var18_16 = Mc.f(var11_9).distanceTo((Entity)var18_15);
            block8: while (true) {
                var19_18 = var16_13.next();
                var20_20 = (PlayerEntity)var19_18;
                var21_21 = false;
                var20_19 = Mc.f(var11_9).distanceTo((Entity)var20_20);
                if (Float.compare(var18_16, var20_19) <= 0) ** GOTO lbl62
                RenderUtil08 /* !! */  = var19_18;
                block9: while (true) {
                    var17_14 /* !! */  = RenderUtil08 /* !! */ ;
                    do {
                        var18_16 = var20_19;
lbl62:
                        // WatermarkWidget sources

                        if (var16_13.hasNext()) continue block8;
                        RenderUtil08 /* !! */  = var13_12;
                        if (a < 0) continue block9;
                    } while (RenderUtil08 /* !! */  == null);
                    break;
                }
                break;
            }
            Internal36 = var17_14 /* !! */ ;
        }
        return (PlayerEntity)Internal36;
    }

    /*
     * WARNING - void declaration
     */
    public static PlayerEntity O(long l10, ServerPlayers um2, float f10, boolean bl2, boolean bl3, int n10, Object object) {
        boolean bl4;
        int n11;
        int n12;
        int n13;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var6_6;
                    block5: {
                        long l11 = (l10 = a ^ l10) ^ 0x711BE6FCA787L;
                        n13 = (int)(l11 >>> 32);
                        n12 = (int)(l11 << 32 >>> 40);
                        n11 = (int)(l11 << 56 >>> 56);
                        callSite = ReflectionInterop.a("A", (long)3635346387889181606L, (long)l10);
                        try {
                            bl5 = var6_6 & WatermarkWidget;
                            if (callSite == null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                    }
                    bl5 = var6_6 & 4;
                }
                try {
                    if (callSite == null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return um2.D(f10, n13, bl2, bl4, n12, (byte)n11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity f(float range, boolean ignoreNaked, boolean ignoreCreative, long a) {
        block13: {
            block14: {
                block15: {
                    block11: {
                        block12: {
                            var6_5 = (a = ServerPlayers.a ^ a) ^ 47873376895803L;
                            var9_6 = this.c(range, ignoreNaked, ignoreCreative, var6_5);
                            var10_7 = false;
                            var8_8 = ReflectionInterop.a("A", (long)2194100099146416038L, (long)a);
                            var11_9 = var9_6.iterator();
                            try {
                                try {
                                    EnumHolder135 = var11_9;
                                    if (var8_8 == null) break block11;
                                    if (EnumHolder135.hasNext()) break block12;
                                }
                                catch (NoWhenBranchMatchedException Proxy) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ShaderManager = null;
                                break block13;
                            }
                            catch (NoWhenBranchMatchedException Internal36) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        EnumHolder135 = var11_9.next();
                    }
                    var12_10 /* !! */  = EnumHolder135;
                    try {
                        try {
                            ReflectionUtil156 = var11_9;
                            if (var8_8 == null) break block14;
                            if (ReflectionUtil156.hasNext()) break block15;
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ShaderManager = var12_10 /* !! */ ;
                        break block13;
                    }
                    catch (NoWhenBranchMatchedException EnumHolder137) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ReflectionUtil156 = var12_10 /* !! */ ;
            }
            var13_11 = (PlayerEntity)ReflectionUtil156;
            var14_13 = false;
            var13_12 = var13_11.getHealth() + var13_11.getAbsorptionAmount();
            block8: while (true) {
                var14_14 = var11_9.next();
                var15_16 = (PlayerEntity)var14_14;
                var16_17 = false;
                var15_15 = var15_16.getHealth() + var15_16.getAbsorptionAmount();
                if (Float.compare(var13_12, var15_15) <= 0) ** GOTO lbl60
                ReflectionUtil157 /* !! */  = var14_14;
                block9: while (true) {
                    var12_10 /* !! */  = ReflectionUtil157 /* !! */ ;
                    do {
                        var13_12 = var15_15;
lbl60:
                        // WatermarkWidget sources

                        if (var11_9.hasNext()) continue block8;
                        ReflectionUtil157 /* !! */  = var8_8;
                        if (a < 0L) continue block9;
                    } while (ReflectionUtil157 /* !! */  == null);
                    break;
                }
                break;
            }
            ShaderManager = var12_10 /* !! */ ;
        }
        return (PlayerEntity)ShaderManager;
    }

    /*
     * WARNING - void declaration
     */
    public static PlayerEntity v(short s10, int n10, ServerPlayers um2, char c10, float f10, boolean bl2, boolean bl3, int n11, Object object) {
        boolean bl4;
        long l10;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var7_8;
                    block5: {
                        long l11 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ a;
                        l10 = l11 ^ 0x7C9179AB65BCL;
                        callSite = ReflectionInterop.a("A", (long)-587988211392801278L, (long)l11);
                        try {
                            bl5 = var7_8 & WatermarkWidget;
                            if (callSite == null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                    }
                    bl5 = var7_8 & 4;
                }
                try {
                    if (callSite == null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return um2.f(f10, bl2, bl4, l10);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity H(float range, boolean ignoreNaked, long a, boolean ignoreCreative) {
        block13: {
            block14: {
                block15: {
                    block11: {
                        block12: {
                            EnumHolder135 = a = ServerPlayers.a ^ a;
                            var6_5 = EnumHolder135 ^ 38301012627931L;
                            Proxy = EnumHolder135 ^ 96502790297430L;
                            var8_6 = (int)(Proxy >>> 32);
                            var9_7 = (int)(Proxy << 32 >>> 48);
                            var10_8 = (int)(Proxy << 48 >>> 48);
                            var12_9 = this.c(range, ignoreNaked, ignoreCreative, var6_5);
                            var11_10 = ReflectionInterop.a("A", (long)5517766293246848326L, (long)a);
                            var13_11 = false;
                            var14_12 = var12_9.iterator();
                            try {
                                try {
                                    ShaderManager = var14_12;
                                    if (var11_10 == null) break block11;
                                    if (ShaderManager.hasNext()) break block12;
                                }
                                catch (NoWhenBranchMatchedException Internal36) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ReflectionUtil156 = null;
                                break block13;
                            }
                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        ShaderManager = var14_12.next();
                    }
                    var15_13 /* !! */  = ShaderManager;
                    try {
                        try {
                            EnumHolder137 = var14_12;
                            if (var11_10 == null) break block14;
                            if (EnumHolder137.hasNext()) break block15;
                        }
                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ReflectionUtil156 = var15_13 /* !! */ ;
                        break block13;
                    }
                    catch (NoWhenBranchMatchedException RenderUtil08) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                EnumHolder137 = var15_13 /* !! */ ;
            }
            var16_14 = (PlayerEntity)EnumHolder137;
            var17_16 = false;
            var16_15 = ServerPlayers.c.O(var8_6, var9_7, var10_8, (LivingEntity)var16_14);
            block8: while (true) {
                var17_17 = var14_12.next();
                var18_19 = (PlayerEntity)var17_17;
                var19_20 = false;
                var18_18 = ServerPlayers.c.O(var8_6, var9_7, var10_8, (LivingEntity)var18_19);
                if (Float.compare(var16_15, var18_18) <= 0) ** GOTO lbl66
                ItemUtil10 /* !! */  = var17_17;
                block9: while (true) {
                    var15_13 /* !! */  = ItemUtil10 /* !! */ ;
                    do {
                        var16_15 = var18_18;
lbl66:
                        // WatermarkWidget sources

                        if (var14_12.hasNext()) continue block8;
                        ItemUtil10 /* !! */  = var11_10;
                        if (a < 0L) continue block9;
                    } while (ItemUtil10 /* !! */  == null);
                    break;
                }
                break;
            }
            ReflectionUtil156 = var15_13 /* !! */ ;
        }
        return (PlayerEntity)ReflectionUtil156;
    }

    /*
     * WARNING - void declaration
     */
    public static PlayerEntity i(ServerPlayers um2, float f10, boolean bl2, boolean bl3, long l10, int n10, Object object) {
        boolean bl4;
        long l11;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var6_6;
                    block5: {
                        long l12;
                        l11 = (l12 = a ^ l12) ^ 0x98958548024L;
                        callSite = ReflectionInterop.a("A", (long)4661075606756139386L, (long)l12);
                        try {
                            bl5 = var6_6 & WatermarkWidget;
                            if (callSite == null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                    }
                    bl5 = var6_6 & 4;
                }
                try {
                    if (callSite == null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return um2.H(f10, bl2, l11, bl4);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity a(float range, float fov, long a) {
        block24: {
            block25: {
                block26: {
                    block22: {
                        block23: {
                            block18: {
                                block19: {
                                    EnumHolder135 = a = ServerPlayers.a ^ a;
                                    var5_4 = EnumHolder135 ^ 106901530037808L;
                                    Proxy = EnumHolder135 ^ 96700663678877L;
                                    var7_5 = (int)(Proxy >>> 32);
                                    var8_6 = (int)(Proxy << 32 >>> 48);
                                    var9_7 = (int)(Proxy << 48 >>> 48);
                                    var11_8 = ServerPlayers.S(this, range, false, false, (int)ServerPlayers.b("c", (int)17101, (long)(1678901342830864957L ^ a)), null, var5_4);
                                    var12_9 = 0;
                                    var13_10 = var11_8;
                                    var14_11 /* !! */  = new ArrayList<E>();
                                    var15_12 = false;
                                    var16_15 = var13_10.iterator();
                                    var10_18 = ReflectionInterop.a("A", (long)2042394541623246221L, (long)a);
                                    while (var16_15.hasNext()) {
                                        block20: {
                                            block21: {
                                                var17_19 = var16_15.next();
                                                var18_22 = (PlayerEntity)var17_19;
                                                var19_24 = false;
                                                try {
                                                    try {
                                                        if (a < 0L) break block18;
                                                        cfr_temp_0 = ServerPlayers.c.O(var7_5, var8_6, var9_7, (LivingEntity)var18_22) - fov;
                                                        ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                        if (var10_18 == null) break block19;
                                                        if (var10_18 == null) break block20;
                                                    }
                                                    catch (NoWhenBranchMatchedException Internal36) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (ShaderManager >= 0) break block21;
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                EnumHolder136 = true;
                                                break block20;
                                            }
                                            EnumHolder136 = false;
                                        }
                                        if (!EnumHolder136) continue;
                                        var14_11 /* !! */ .add(var17_19);
                                        if (var10_18 != null) continue;
                                        break;
                                    }
                                    var11_8 = (List)var14_11 /* !! */ ;
                                    if (a <= 0L) break block18;
                                    ShaderManager = 0;
                                }
                                var12_9 = ShaderManager;
                            }
                            var13_10 = var11_8.iterator();
                            try {
                                try {
                                    EnumHolder137 = var13_10.hasNext();
                                    if (a <= 0L || var10_18 == null) break block22;
                                    if (EnumHolder137) break block23;
                                }
                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                RenderUtil08 = null;
                                break block24;
                            }
                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        var14_11 /* !! */  = var13_10.next();
                        try {
                            v10 = var13_10;
                            if (var10_18 == null) break block25;
                            EnumHolder137 = v10.hasNext();
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (EnumHolder137) break block26;
                        RenderUtil08 = var14_11 /* !! */ ;
                        break block24;
                    }
                    catch (NoWhenBranchMatchedException v12) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v10 = var14_11 /* !! */ ;
            }
            var15_13 = (PlayerEntity)v10;
            var16_16 = false;
            var15_14 = ServerPlayers.c.O(var7_5, var8_6, var9_7, (LivingEntity)var15_13);
            block13: while (true) {
                var16_17 = var13_10.next();
                var17_20 = (PlayerEntity)var16_17;
                var18_23 = false;
                var17_21 = ServerPlayers.c.O(var7_5, var8_6, var9_7, (LivingEntity)var17_20);
                if (Float.compare(var15_14, var17_21) <= 0) ** GOTO lbl111
                v13 /* !! */  = var16_17;
                block14: while (true) {
                    var14_11 /* !! */  = v13 /* !! */ ;
                    do {
                        var15_14 = var17_21;
lbl111:
                        // WatermarkWidget sources

                        if (var13_10.hasNext()) continue block13;
                        v13 /* !! */  = var10_18;
                        if (a < 0L) continue block14;
                    } while (v13 /* !! */  == null);
                    break;
                }
                break;
            }
            RenderUtil08 = var14_11 /* !! */ ;
        }
        return (PlayerEntity)RenderUtil08;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final PlayerEntity l(long a, float range, @NotNull EnumHolder113 targetBy, @NotNull Function1 predicate) {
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
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity j(float range, @NotNull Function1 predicate, long a) {
        block23: {
            block24: {
                block25: {
                    block21: {
                        block22: {
                            block18: {
                                block19: {
                                    EnumHolder135 = a = ServerPlayers.a ^ a;
                                    var5_4 = EnumHolder135 ^ 42176579871556L;
                                    var7_5 = EnumHolder135 ^ 9048520520660L;
                                    Intrinsics.checkNotNullParameter(predicate, (String)ServerPlayers.a("e", (int)27513, (long)(8472891117288680531L ^ a)));
                                    var10_6 = ServerPlayers.S(this, range, false, false, (int)ServerPlayers.b("c", (int)6043, (long)(3749833058170475037L ^ a)), null, var5_4);
                                    var11_7 = false;
                                    var12_8 = var10_6;
                                    var9_9 = ReflectionInterop.a("A", (long)-1068395009363898119L, (long)a);
                                    var13_10 /* !! */  = new ArrayList<E>();
                                    var14_11 = false;
                                    var15_14 = var12_8.iterator();
                                    while (var15_14.hasNext()) {
                                        block20: {
                                            var16_17 = var15_14.next();
                                            try {
                                                try {
                                                    if (a < 0L) break block18;
                                                    Proxy = (Boolean)predicate.invoke(var16_17);
                                                    if (var9_9 == null) break block19;
                                                    if (var9_9 == null) break block20;
                                                }
                                                catch (NoWhenBranchMatchedException ShaderManager) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (!Proxy) continue;
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            var13_10 /* !! */ .add(var16_17);
                                        }
                                        if (var9_9 != null) continue;
                                        break;
                                    }
                                    var10_6 = (List)var13_10 /* !! */ ;
                                    if (a <= 0L) break block18;
                                    Proxy = false;
                                }
                                var11_7 = Proxy;
                            }
                            var12_8 = var10_6.iterator();
                            try {
                                try {
                                    ReflectionUtil156 = var12_8.hasNext();
                                    if (a < 0L || var9_9 == null) break block21;
                                    if (ReflectionUtil156) break block22;
                                }
                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                EnumHolder137 = null;
                                break block23;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        var13_10 /* !! */  = var12_8.next();
                        try {
                            RenderUtil08 = var12_8;
                            if (var9_9 == null) break block24;
                            ReflectionUtil156 = RenderUtil08.hasNext();
                        }
                        catch (NoWhenBranchMatchedException ItemUtil10) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (ReflectionUtil156) break block25;
                        EnumHolder137 = var13_10 /* !! */ ;
                        break block23;
                    }
                    catch (NoWhenBranchMatchedException v10) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                RenderUtil08 = var13_10 /* !! */ ;
            }
            var14_12 = (PlayerEntity)RenderUtil08;
            var15_15 = false;
            var14_13 = Mc.f(var7_5).distanceTo((Entity)var14_12);
            block13: while (true) {
                var15_16 = var12_8.next();
                var16_18 = (PlayerEntity)var15_16;
                var17_20 = false;
                var16_19 = Mc.f(var7_5).distanceTo((Entity)var16_18);
                if (Float.compare(var14_13, var16_19) <= 0) ** GOTO lbl100
                v11 /* !! */  = var15_16;
                block14: while (true) {
                    var13_10 /* !! */  = v11 /* !! */ ;
                    do {
                        var14_13 = var16_19;
lbl100:
                        // WatermarkWidget sources

                        if (var12_8.hasNext()) continue block13;
                        v11 /* !! */  = var9_9;
                        if (a <= 0L) continue block14;
                    } while (v11 /* !! */  == null);
                    break;
                }
                break;
            }
            EnumHolder137 = var13_10 /* !! */ ;
        }
        return (PlayerEntity)EnumHolder137;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity R(float range, long a, @NotNull Function1 predicate) {
        block23: {
            block24: {
                block25: {
                    block21: {
                        block22: {
                            block18: {
                                block19: {
                                    var5_4 = (a = ServerPlayers.a ^ a) ^ 81501437384354L;
                                    EnumHolder135 = ReflectionInterop.a("A", (long)345123618615092511L, (long)a);
                                    Intrinsics.checkNotNullParameter(predicate, (String)ServerPlayers.a("e", (int)30722, (long)(8968542476304059074L ^ a)));
                                    var7_5 = EnumHolder135;
                                    var8_6 = ServerPlayers.S(this, range, false, false, (int)ServerPlayers.b("c", (int)17101, (long)(1678871765194650287L ^ a)), null, var5_4);
                                    var9_7 = false;
                                    var10_8 = var8_6;
                                    var11_9 /* !! */  = new ArrayList<E>();
                                    var12_10 = false;
                                    var13_13 = var10_8.iterator();
                                    while (var13_13.hasNext()) {
                                        block20: {
                                            var14_16 = var13_13.next();
                                            try {
                                                try {
                                                    if (a <= 0L) break block18;
                                                    Proxy = (Boolean)predicate.invoke(var14_16);
                                                    if (var7_5 == null) break block19;
                                                    if (var7_5 == null) break block20;
                                                }
                                                catch (NoWhenBranchMatchedException ShaderManager) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (!Proxy) continue;
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            var11_9 /* !! */ .add(var14_16);
                                        }
                                        if (var7_5 != null) continue;
                                        break;
                                    }
                                    var8_6 = (List)var11_9 /* !! */ ;
                                    if (a < 0L) break block18;
                                    Proxy = false;
                                }
                                var9_7 = Proxy;
                            }
                            var10_8 = var8_6.iterator();
                            try {
                                try {
                                    ReflectionUtil156 = var10_8.hasNext();
                                    if (a < 0L || var7_5 == null) break block21;
                                    if (ReflectionUtil156) break block22;
                                }
                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                EnumHolder137 = null;
                                break block23;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        var11_9 /* !! */  = var10_8.next();
                        try {
                            RenderUtil08 = var10_8;
                            if (var7_5 == null) break block24;
                            ReflectionUtil156 = RenderUtil08.hasNext();
                        }
                        catch (NoWhenBranchMatchedException ItemUtil10) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (ReflectionUtil156) break block25;
                        EnumHolder137 = var11_9 /* !! */ ;
                        break block23;
                    }
                    catch (NoWhenBranchMatchedException v10) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                RenderUtil08 = var11_9 /* !! */ ;
            }
            var12_11 = (PlayerEntity)RenderUtil08;
            var13_14 = false;
            var12_12 = var12_11.getHealth() + var12_11.getAbsorptionAmount();
            block13: while (true) {
                var13_15 = var10_8.next();
                var14_17 = (PlayerEntity)var13_15;
                var15_19 = false;
                var14_18 = var14_17.getHealth() + var14_17.getAbsorptionAmount();
                if (Float.compare(var12_12, var14_18) <= 0) ** GOTO lbl99
                v11 /* !! */  = var13_15;
                block14: while (true) {
                    var11_9 /* !! */  = v11 /* !! */ ;
                    do {
                        var12_12 = var14_18;
lbl99:
                        // WatermarkWidget sources

                        if (var10_8.hasNext()) continue block13;
                        v11 /* !! */  = var7_5;
                        if (a <= 0L) continue block14;
                    } while (v11 /* !! */  == null);
                    break;
                }
                break;
            }
            EnumHolder137 = var11_9 /* !! */ ;
        }
        return (PlayerEntity)EnumHolder137;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final PlayerEntity H(long a, float range, @NotNull Function1 predicate) {
        block23: {
            block24: {
                block25: {
                    block21: {
                        block22: {
                            block18: {
                                block19: {
                                    EnumHolder135 = a = ServerPlayers.a ^ a;
                                    var5_4 = EnumHolder135 ^ 108816743290441L;
                                    Proxy = EnumHolder135 ^ 92620103114724L;
                                    var7_5 = (int)(Proxy >>> 32);
                                    var8_6 = (int)(Proxy << 32 >>> 48);
                                    var9_7 = (int)(Proxy << 48 >>> 48);
                                    Intrinsics.checkNotNullParameter(predicate, (String)ServerPlayers.a("e", (int)30722, (long)(8968497590898657833L ^ a)));
                                    var11_8 = ServerPlayers.S(this, range, false, false, (int)ServerPlayers.b("c", (int)17101, (long)(1678897280267137604L ^ a)), null, var5_4);
                                    var12_9 = false;
                                    var13_10 = var11_8;
                                    var10_11 = ReflectionInterop.a("A", (long)297528729432450548L, (long)a);
                                    var14_12 /* !! */  = new ArrayList<E>();
                                    var15_13 = false;
                                    var16_16 = var13_10.iterator();
                                    while (var16_16.hasNext()) {
                                        block20: {
                                            var17_19 = var16_16.next();
                                            try {
                                                try {
                                                    if (a <= 0L) break block18;
                                                    ShaderManager = (Boolean)predicate.invoke(var17_19);
                                                    if (var10_11 == null) break block19;
                                                    if (var10_11 == null) break block20;
                                                }
                                                catch (NoWhenBranchMatchedException Internal36) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (!ShaderManager) continue;
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            var14_12 /* !! */ .add(var17_19);
                                        }
                                        if (var10_11 != null) continue;
                                        break;
                                    }
                                    var11_8 = (List)var14_12 /* !! */ ;
                                    if (a < 0L) break block18;
                                    ShaderManager = false;
                                }
                                var12_9 = ShaderManager;
                            }
                            var13_10 = var11_8.iterator();
                            try {
                                try {
                                    EnumHolder136 = var13_10.hasNext();
                                    if (a <= 0L || var10_11 == null) break block21;
                                    if (EnumHolder136) break block22;
                                }
                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ReflectionUtil157 = null;
                                break block23;
                            }
                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        var14_12 /* !! */  = var13_10.next();
                        try {
                            ItemUtil10 = var13_10;
                            if (var10_11 == null) break block24;
                            EnumHolder136 = ItemUtil10.hasNext();
                        }
                        catch (NoWhenBranchMatchedException v10) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (EnumHolder136) break block25;
                        ReflectionUtil157 = var14_12 /* !! */ ;
                        break block23;
                    }
                    catch (NoWhenBranchMatchedException v11) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ItemUtil10 = var14_12 /* !! */ ;
            }
            var15_14 = (PlayerEntity)ItemUtil10;
            var16_17 = false;
            var15_15 = ServerPlayers.c.O(var7_5, var8_6, var9_7, (LivingEntity)var15_14);
            block13: while (true) {
                var16_18 = var13_10.next();
                var17_20 = (PlayerEntity)var16_18;
                var18_22 = false;
                var17_21 = ServerPlayers.c.O(var7_5, var8_6, var9_7, (LivingEntity)var17_20);
                if (Float.compare(var15_15, var17_21) <= 0) ** GOTO lbl104
                v12 /* !! */  = var16_18;
                block14: while (true) {
                    var14_12 /* !! */  = v12 /* !! */ ;
                    do {
                        var15_15 = var17_21;
lbl104:
                        // WatermarkWidget sources

                        if (var13_10.hasNext()) continue block13;
                        v12 /* !! */  = var10_11;
                        if (a <= 0L) continue block14;
                    } while (v12 /* !! */  == null);
                    break;
                }
                break;
            }
            ReflectionUtil157 = var14_12 /* !! */ ;
        }
        return (PlayerEntity)ReflectionUtil157;
    }

    private final float O(int n10, int n11, int n12, LivingEntity livingEntity) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x6D80BBE4D525L;
        return Math.abs((float)MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(livingEntity.getZ() - Mc.f(l11).getZ(), livingEntity.getX() - Mc.f(l11).getX())) - 90.0)) - MathHelper.wrapDegrees((float)Mc.f(l11).getYaw()));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            ServerPlayers.a = KeyCombiner.a(6594362670540169901L, 6860150524703305072L, MethodHandles.lookup().lookupClass()).a(120466975180595L);
                            var25 = ServerPlayers.a ^ 22427978579630L;
                            ServerPlayers.f = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (int)63, (long)-5497348619773808082L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[10];
                            var21_4 = 0;
                            var20_5 = "\u0006\u00b4D\u00c6\u0086\u008c\u0080k]\u0081\u00b3\u00ea\u00ca\u0018\u00bfSH\u00a7\u00afS\u00c2\u00ff\u0018\u00cd/P\u00ac\u00f9\u00d6\t\u0097:\u0010\u00ab\u00fdZ\u0018W\u0094\u001e\u00e1E\u008dU\u00b7\u009c\u0000\u008a\u00c3 \u00b8H\u00b8\u0013*\u00bfG0\u000b${7\u00c1(\u00ac\u001f|I\u00d8=b\u00f9YV\u00a9\u0091\u00d8?\u00f6A\u0012\u00c3\u0018,\u0089\u00f2\u00d2~N,\u00c9_\u00a6\t\u009d\u00ec\u00a8\u0003rl\u00b6:\u00fbxf\u00bem\u0018\u008d\u00c9\u00da17&\u0015\u009eu\u00ad\u00f1\u00cb\u0019\u00ef\u008d<\u0018\u00fc\u00e5\u008c\u00b7\u0011dN\u0018$\u00d9O\u0093lu\u008e\u0080\u00d8\u001fZ\u001a\u00abY|q%*7O\u00f71D\u0089\u0018\u00f9f(\u0082\u00a4\\P\u00cb\u00fd(\u0002 B\t\u008b\u00e6\u00d1\u009c\rR>\u00ba%\u00a1 rO\u00ab\u00bc\u0003\u00d4P\u00a3\u0000>9\u00ad.\u00e6\u00a6S\u00be\u00f5*\u00bf/\b\u00a5\u00eb\u00fa\b{\u00e1\u00c6z\u00a1}";
                            var22_6 = "\u0006\u00b4D\u00c6\u0086\u008c\u0080k]\u0081\u00b3\u00ea\u00ca\u0018\u00bfSH\u00a7\u00afS\u00c2\u00ff\u0018\u00cd/P\u00ac\u00f9\u00d6\t\u0097:\u0010\u00ab\u00fdZ\u0018W\u0094\u001e\u00e1E\u008dU\u00b7\u009c\u0000\u008a\u00c3 \u00b8H\u00b8\u0013*\u00bfG0\u000b${7\u00c1(\u00ac\u001f|I\u00d8=b\u00f9YV\u00a9\u0091\u00d8?\u00f6A\u0012\u00c3\u0018,\u0089\u00f2\u00d2~N,\u00c9_\u00a6\t\u009d\u00ec\u00a8\u0003rl\u00b6:\u00fbxf\u00bem\u0018\u008d\u00c9\u00da17&\u0015\u009eu\u00ad\u00f1\u00cb\u0019\u00ef\u008d<\u0018\u00fc\u00e5\u008c\u00b7\u0011dN\u0018$\u00d9O\u0093lu\u008e\u0080\u00d8\u001fZ\u001a\u00abY|q%*7O\u00f71D\u0089\u0018\u00f9f(\u0082\u00a4\\P\u00cb\u00fd(\u0002 B\t\u008b\u00e6\u00d1\u009c\rR>\u00ba%\u00a1 rO\u00ab\u00bc\u0003\u00d4P\u00a3\u0000>9\u00ad.\u00e6\u00a6S\u00be\u00f5*\u00bf/\b\u00a5\u00eb\u00fa\b{\u00e1\u00c6z\u00a1}".length();
                            var19_7 = 32;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = ServerPlayers.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = ".\u00bf(\u00e38Yp\u00de\u00f4\nG\u00d2\u00da\u00b0\u000b\u00a1N\u00f1E\u0010\u001cm\u0006\u008d:\u00e3\u00d1\u00e3\u00fb\u0082V\u0081 \u00b7qq\u00cb3\u008e\u00c7\u00ac\r\u00ed\u0017\u0094\u00fa\u00e2Qp\u00aaIoYi\u00d6)gd\nJIq\u0013\u00a9\u001f";
                                var22_6 = ".\u00bf(\u00e38Yp\u00de\u00f4\nG\u00d2\u00da\u00b0\u000b\u00a1N\u00f1E\u0010\u001cm\u0006\u008d:\u00e3\u00d1\u00e3\u00fb\u0082V\u0081 \u00b7qq\u00cb3\u008e\u00c7\u00ac\r\u00ed\u0017\u0094\u00fa\u00e2Qp\u00aaIoYi\u00d6)gd\nJIq\u0013\u00a9\u001f".length();
                                var19_7 = 32;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = ServerPlayers.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    ServerPlayers.b = var23_3;
                    ServerPlayers.d = new String[10];
                    ServerPlayers.i = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[4];
                    var8_13 = 0;
                    var9_14 = "\u00cb\u0095\u00be\u00a1Y\u00dc\n!E\u00a3\u00047P5Sv";
                    var10_15 = "\u00cb\u0095\u00be\u00a1Y\u00dc\n!E\u00a3\u00047P5Sv".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl79:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "C\u00b2\b\u00e5\u00b4\u0000\u0090\u00f8R`\u00bf\u00a8Z\u001eu/";
                        var10_15 = "C\u00b2\b\u00e5\u00b4\u0000\u0090\u00f8R`\u00bf\u00a8Z\u001eu/".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl92:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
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
            ServerPlayers.g = var11_12;
            ServerPlayers.h = new Integer[4];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl119:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -6725646888268372521L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ServerPlayers.j = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        ServerPlayers.c = new ServerPlayers();
        ServerPlayers.e = new LinkedHashMap<K, V>();
        ServerPlayers.S = new LinkedHashMap<K, V>();
    }

    public static void l(int n10) {
        t = n10;
    }

    public static int q() {
        return t;
    }

    public static int M() {
        int n10 = ServerPlayers.q();
        try {
            if (n10 == 0) {
                return 113;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw ServerPlayers.a(noWhenBranchMatchedException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x76FC;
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
                throw new RuntimeException("su/catlean/ServerPlayers", exception);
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
            ServerPlayers.d[n11] = ServerPlayers.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ServerPlayers.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ServerPlayers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x745B;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/ServerPlayers", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ServerPlayers.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ServerPlayers.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ServerPlayers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerPlayers.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerPlayers.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

