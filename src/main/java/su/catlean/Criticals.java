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

import JsonUtil24.netty.buffer.Unpooled;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder06;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.LocalPlayerAccessor;
import su.catlean.EnumHolder88;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Criticals
extends ModuleBase {
    @NotNull
    public static final Criticals B;
    static final KProperty[] S;
    @NotNull
    private static final LambdaFn41 s;
    @NotNull
    private static final LambdaFn41 w;
    @NotNull
    private static final LambdaFn36 v;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final LambdaFn36 f;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final LambdaFn33 i;
    @NotNull
    private static final LambdaFn36 q;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final LambdaFn33 O;
    @NotNull
    private static final LambdaFn36 z;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final LambdaFn36 g;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final LambdaFn33 C;
    private static ModuleBase[] Y;
    private static final long e;
    private static final String[] l;
    private static final String[] n;
    private static final Map o;
    private static final long[] J;
    private static final Integer[] K;
    private static final Map L;

    private Criticals(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x3743E17C41B2L;
        super(l11, (String)((Object)Criticals.b("d", (int)22608, (long)(0x2BAB602B608F220CL ^ l10))), CategoryRegistry.Q(), null, 4, null);
    }

    @NotNull
    public final EnumHolder88 h(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ e;
        long l12 = l11 ^ 0x5038D1DBC44AL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder88)((Object)s.k((short)n10, this, S[0], (short)n11, n12));
    }

    private final EnumHolder06 IW(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0xA8A2468E6FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder06)((Object)w.k((short)n10, this, S[1], (short)n11, n12));
    }

    private final SettingGroup r(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x540C538A0310L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)v.k((short)n10, this, S[WatermarkWidget], (short)n11, n12);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x3AF64F4D9ED9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, S[3], (short)n11, n12);
    }

    private final boolean IK(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x1256C723523BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, S[4], (short)n11, n12);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x3F417760A733L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, S[5], (short)n11, n12);
    }

    private final float x(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x370E12670B2FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, S[Criticals.c("k", (int)9462, (long)(0x2A982C2B5BE086AEL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final SettingGroup M(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x21694A3C40F3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)f.k((short)n10, this, S[Criticals.c("k", (int)13910, (long)(0x5865853DF65F5FE3L ^ l10))], (short)n11, n12);
    }

    private final boolean W(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x5680B18C24D1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, S[Criticals.c("k", (int)30962, (long)(0x6FE7E397067F7552L ^ l10))], (short)n11, n12);
    }

    private final boolean Ia(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x6850D759D714L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, S[Criticals.c("k", (int)24500, (long)(0x5A192E0A1C0A21E3L ^ l10))], (short)n11, n12);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x66A9DE10D146L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)d.k((short)n10, this, S[Criticals.c("k", (int)23361, (long)(0x78F840D6AB53A356L ^ l10))], (short)n11, n12);
    }

    private final float y(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x477EEF88F06L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n10, this, S[Criticals.c("k", (int)15890, (long)(0x554667703B109853L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final SettingGroup IQ(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x60202B351946L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)q.k((short)n10, this, S[Criticals.c("k", (int)14527, (long)(0x30BAC5CEA8AC88B6L ^ l10))], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x124BF5FDDA81L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, S[Criticals.c("k", (int)20409, (long)(0x33BDCB77ECADBC6BL ^ l10))], (short)n11, n12);
    }

    private final boolean m(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ e;
        long l12 = l11 ^ 0x14C10A51106EL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)t.k((short)n11, this, S[Criticals.c("k", (int)9219, (long)(0x56C72905AA3E1D31L ^ l11))], (short)n12, n13);
    }

    private final boolean A(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0xCE046A27F98L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, S[Criticals.c("k", (int)16810, (long)(0x37FA6415D2F71769L ^ l10))], (short)n11, n12);
    }

    private final float IH(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ e;
        long l12 = l11 ^ 0x3E73F8B2C78CL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, S[Criticals.c("k", (int)32424, (long)(0x361973090A4F1052L ^ l11))], (short)n11, n12)).floatValue();
    }

    private final SettingGroup V(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x5D415901B94BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)z.k((short)n10, this, S[Criticals.c("k", (int)19741, (long)(0x70B492B749895D06L ^ l10))], (short)n11, n12);
    }

    private final boolean c(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x67C5B982774CL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n12, this, S[Criticals.c("k", (int)6648, (long)(0x5000798C3F95C7C0L ^ l10))], (short)n13, n14);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x2F9385351AE5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x433422211C26BBDEL ^ l10;
        return (Boolean)r.k((short)n10, this, S[19], (short)n11, n12);
    }

    private final boolean Iw(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x2D69D8A0E8EEL;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x511BF2DEA7AA609CL ^ l10;
        return (Boolean)k.k((short)n13, this, S[20], (short)n14, n15);
    }

    private final float I4(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x4BA80C0EF70EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n10, this, S[Criticals.c("k", (int)19000, (long)(0x2B01FAA9E3F11477L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final SettingGroup u(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x4467FBFEAB30L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)g.k((short)n10, this, S[Criticals.c("k", (int)3538, (long)(0x1D1488A537418FAAL ^ l10))], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x31A859CCB3D6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, S[Criticals.c("k", (int)8477, (long)(0x2224D8D39B92BB92L ^ l10))], (short)n11, n12);
    }

    private final boolean J(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x787CC50681CEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, S[Criticals.c("k", (int)17322, (long)(0x260AA81283DBEB3BL ^ l10))], (short)n11, n12);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x4EC8D0708C06L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, S[Criticals.c("k", (int)137, (long)(0x3C6CE48984EA25C1L ^ l10))], (short)n11, n12);
    }

    private final float S(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x2B32F8EB33FEL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)C.k((short)n11, this, S[Criticals.c("k", (int)19543, (long)(0x703055C2D53D6FCL ^ l10))], (short)n12, n13)).floatValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void h(SendPacket sendPacket) {
        Entity entity;
        int n10;
        int n11;
        int n12;
        block16: {
            PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket;
            Criticals o12;
            CallSite callSite;
            long l10;
            block15: {
                boolean bl2;
                block14: {
                    long l11;
                    long l12 = l11 = e ^ 0x1E9015B9060DL;
                    long l13 = l12 ^ 0x547FCE8F4DD0L;
                    n12 = (int)(l13 >>> 48);
                    n11 = (int)(l13 << 16 >>> 48);
                    n10 = (int)(l13 << 32 >>> 32);
                    long l14 = l12 ^ 0xE928879C7B9L;
                    l10 = l12 ^ 0x5F8ED98339E4L;
                    callSite = ReflectionInterop.a("A", (long)6439910162544545264L, (long)l11);
                    try {
                        try {
                            try {
                                bl2 = sendPacket.getPacket() instanceof PlayerInteractEntityC2SPacket;
                                if (callSite != null) break block14;
                                if (!bl2) return;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            o12 = this;
                            playerInteractEntityC2SPacket = (PlayerInteractEntityC2SPacket)sendPacket.getPacket();
                            if (callSite == null) {
                            }
                            break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = o12.o(l14, playerInteractEntityC2SPacket);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (!bl2) return;
                    o12 = this;
                    playerInteractEntityC2SPacket = (PlayerInteractEntityC2SPacket)sendPacket.getPacket();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Entity entity2 = o12.n(playerInteractEntityC2SPacket, l10);
            try {
                entity = entity2;
                if (callSite != null) break block16;
                if (entity == null) return;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            entity = entity2;
        }
        try {
            if (entity instanceof EndCrystalEntity) {
                return;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        this.IO((char)n12, (char)n11, n10);
    }

    /*
     * Exception decompiling
     */
    private final void IO(char var1Fixall, char var2_2, int var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [12[CASE]], but top level block is 10[TRYBLOCK]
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
    private final void If(char var1Fixall, int var2_2, char var3_3) {
        block33: {
            block32: {
                block30: {
                    block31: {
                        block28: {
                            block29: {
                                block26: {
                                    block27: {
                                        block24: {
                                            block25: {
                                                EnumHolder135 = var4_4 = ((long)var1Fixall << 48 | (long)var2_2 << 32 >>> 16 | (long)var3_3 << 48 >>> 48) ^ Criticals.e;
                                                var6_5 = EnumHolder135 ^ 112818740501823L;
                                                var8_6 = EnumHolder135 ^ 100463225984481L;
                                                Proxy = EnumHolder135 ^ 98563987089386L;
                                                var10_7 = (int)(Proxy >>> 32);
                                                var11_8 = (int)(Proxy << 32 >>> 48);
                                                var12_9 = (int)(Proxy << 48 >>> 48);
                                                var13_10 = EnumHolder135 ^ 37717838457813L;
                                                var15_11 = EnumHolder135 ^ 74506906879019L;
                                                var17_12 = EnumHolder135 ^ 112728298296709L;
                                                var19_13 = EnumHolder135 ^ 132135364243612L;
                                                var21_14 = EnumHolder135 ^ 123946333126658L;
                                                var23_15 = EnumHolder135 ^ 69704699754506L;
                                                var25_16 = EnumHolder135 ^ 31463731435536L;
                                                ShaderManager = EnumHolder135 ^ 105551358590202L;
                                                var27_17 = (int)(ShaderManager >>> 48);
                                                var28_18 = (int)(ShaderManager << 16 >>> 32);
                                                var29_19 = (int)(ShaderManager << 48 >>> 48);
                                                Internal36 = EnumHolder135 ^ 82182444025992L;
                                                var30_20 = Internal36 >>> 8;
                                                var32_21 = (int)(Internal36 << 56 >>> 56);
                                                ReflectionUtil156 = EnumHolder135 ^ 105606358884202L;
                                                var33_22 = ReflectionUtil156 >>> 32;
                                                var35_23 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                EnumHolder136 = EnumHolder135 ^ 20928676411464L;
                                                var36_24 = (int)(EnumHolder136 >>> 32);
                                                var37_25 = (int)(EnumHolder136 << 32 >>> 48);
                                                var38_26 = (int)(EnumHolder136 << 48 >>> 48);
                                                var39_27 = EnumHolder135 ^ 86015857218013L;
                                                var41_28 = EnumHolder135 ^ 76301001850066L;
                                                var43_29 = EnumHolder135 ^ 13957214916298L;
                                                var45_30 = EnumHolder135 ^ 67445134209127L;
                                                var47_31 = EnumHolder135 ^ 63796364198658L;
                                                var49_32 = EnumHolder135 ^ 83065081718839L;
                                                var51_33 = EnumHolder135 ^ 20223688187458L;
                                                var53_34 = ReflectionInterop.a("A", (long)7100892938455643684L, (long)var4_4);
                                                try {
                                                    try {
                                                        EnumHolder137 = this.w(var39_27);
                                                        if (var53_34 != null) break block24;
                                                        if (!EnumHolder137) break block25;
                                                    }
                                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    this.r(this.x(var15_11), this.Y(var49_32), this.IK(var6_5), var45_30);
                                                }
                                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            EnumHolder137 = this.W(var13_10);
                                        }
                                        try {
                                            try {
                                                ItemUtil10 = var53_34;
                                                if (var2_2 > 0) {
                                                    if (ItemUtil10 != null) break block26;
                                                    if (!EnumHolder137) break block27;
                                                }
                                                ** GOTO lbl86
                                            }
                                            catch (NoWhenBranchMatchedException v10) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            this.r(this.y(var21_14), this.H(var51_33), this.Ia(var25_16), var45_30);
                                        }
                                        catch (NoWhenBranchMatchedException v11) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    EnumHolder137 = this.L(var17_12);
                                }
                                try {
                                    try {
                                        ItemUtil10 = var53_34;
lbl86:
                                        // WatermarkWidget sources

                                        if (var1Fixall >= '\u0000') {
                                            if (ItemUtil10 != null) break block28;
                                            if (!EnumHolder137) break block29;
                                        }
                                        ** GOTO lbl107
                                    }
                                    catch (NoWhenBranchMatchedException v12) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    this.r(this.IH(var30_20, (byte)var32_21), this.A(var19_13), this.m(var33_22, var35_23), var45_30);
                                }
                                catch (NoWhenBranchMatchedException v13) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            EnumHolder137 = this.c(var36_24, var37_25, (short)var38_26);
                        }
                        try {
                            try {
                                ItemUtil10 = var53_34;
lbl107:
                                // WatermarkWidget sources

                                if (ItemUtil10 != null) break block30;
                                if (!EnumHolder137) break block31;
                            }
                            catch (NoWhenBranchMatchedException v14) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.r(this.I4(var23_15), this.Iw(var10_7, var11_8, var12_9), this.I(var8_6), var45_30);
                        }
                        catch (NoWhenBranchMatchedException v15) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        v16 = this;
                        if (var53_34 != null) break block32;
                        EnumHolder137 = v16.P(var41_28);
                    }
                    catch (NoWhenBranchMatchedException v17) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if (!EnumHolder137) break block33;
                v16 = this;
            }
            v16.r(this.S((short)var27_17, var28_18, (char)var29_19), this.U(var47_31), this.J(var43_29), var45_30);
        }
    }

    /*
     * Exception decompiling
     */
    private final void e(long var1Fixall) {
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
     * Unable AutoArmor fully structure code
     */
    private final void r(double var1Fixall, boolean var3_2, boolean var4_3, long var5_4) {
        block9: {
            block8: {
                EnumHolder135 = var5_4 = Criticals.e ^ var5_4;
                var7_5 = EnumHolder135 ^ 11763699683252L;
                Proxy = EnumHolder135 ^ 44119948361575L;
                var9_6 = (int)(Proxy >>> 48);
                var10_7 = (int)(Proxy << 16 >>> 48);
                var11_8 = (int)(Proxy << 32 >>> 32);
                var12_9 = EnumHolder135 ^ 2717789269546L;
                var15_10 = Mc.f(var7_5);
                var16_11 = false;
                var14_12 = ReflectionInterop.a("A", (long)898256526241044696L, (long)var5_4);
                try {
                    try {
                        if (var14_12 != null) break block8;
                        if (!var3_2) {
                        }
                        ** GOTO lbl32
                    }
                    catch (NoWhenBranchMatchedException ShaderManager) {
                        throw new NoWhenBranchMatchedException();
                    }
                    VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(var15_10.getX(), var15_10.getY() + var1Fixall, var15_10.getZ(), var4_3, var15_10.horizontalCollision), var12_9);
                }
                catch (NoWhenBranchMatchedException Internal36) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (var5_4 < 0L || var14_12 == null) break block9;
lbl32:
                // WatermarkWidget sources

                ReflectionUtil156 = var15_10.getX();
                EnumHolder136 = var15_10.getY() + var1Fixall;
                EnumHolder137 = var15_10.getZ();
                ReflectionUtil157 = Mc.H((short)((short)var9_6), (short)((short)var10_7), (int)var11_8).player;
                Intrinsics.checkNotNull(ReflectionUtil157, (String)Criticals.b("d", (int)4129, (long)(1075554678891560280L ^ var5_4)));
                RenderUtil08 = ((LocalPlayerAccessor)ReflectionUtil157).getLastYaw();
                ItemUtil10 = Mc.H((short)((short)var9_6), (short)((short)var10_7), (int)var11_8).player;
                Intrinsics.checkNotNull(ItemUtil10, (String)Criticals.b("d", (int)6694, (long)(4352666374538606341L ^ var5_4)));
                VN0csc.G((Packet)new PlayerMoveC2SPacket.Full(ReflectionUtil156, EnumHolder136, EnumHolder137, RenderUtil08, ((LocalPlayerAccessor)ItemUtil10).getLastPitch(), var4_3, var15_10.horizontalCollision), var12_9);
            }
            catch (NoWhenBranchMatchedException v10) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    static void a(int n10, Criticals o12, char c10, double d10, boolean bl2, boolean bl3, short s10, int n11, Object object) {
        boolean bl4;
        long l10;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var8_8;
                    block5: {
                        void var7_7;
                        long l11 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)var7_7 << 48 >>> 48) ^ e;
                        l10 = l11 ^ 0x55F3E0C4A3CCL;
                        callSite = ReflectionInterop.a("A", (long)-1071830160711686769L, (long)l11);
                        try {
                            bl5 = var8_8 & WatermarkWidget;
                            if (callSite != null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                    }
                    bl5 = var8_8 & 4;
                }
                try {
                    if (callSite != null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        o12.r(d10, bl2, bl4, l10);
    }

    @Nullable
    public final Entity n(@NotNull PlayerInteractEntityC2SPacket packet, long a10) {
        Entity entity;
        long l10 = (a10 = e ^ a10) ^ 0x50DDE4397856L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(packet, (String)((Object)Criticals.b("d", (int)2556, (long)(0xF6CBCC4FDD196C5L ^ a10))));
        PacketByteBuf packetByteBuf = new PacketByteBuf(Unpooled.buffer());
        CallSite callSite = ReflectionInterop.a("A", (long)4476584600610417295L, (long)a10);
        try {
            packet.write(packetByteBuf);
            entity = Mc.i((char)n10, n11, (short)n12).getEntityById(packetByteBuf.readVarInt());
            if (ReflectionInterop.a("A", (long)4485225773250722644L, (long)a10) == null) {
                ReflectionInterop.a("A", "WyjK9b", (long)4475542989459612780L, (long)a10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return entity;
    }

    @NotNull
    public final PlayerInteractEntityC2SPacket.InteractType p(long a10, @NotNull PlayerInteractEntityC2SPacket packet) {
        PlayerInteractEntityC2SPacket.InteractType interactType;
        a10 = e ^ a10;
        Intrinsics.checkNotNullParameter(packet, (String)((Object)Criticals.b("d", (int)13642, (long)(0x1F81DF905BD4B568L ^ a10))));
        PacketByteBuf packetByteBuf = new PacketByteBuf(Unpooled.buffer());
        CallSite callSite = ReflectionInterop.a("A", (long)-6819438089135147533L, (long)a10);
        try {
            packet.write(packetByteBuf);
            packetByteBuf.readVarInt();
            Enum enum_ = packetByteBuf.readEnumConstant(PlayerInteractEntityC2SPacket.InteractType.class);
            Intrinsics.checkNotNullExpressionValue(enum_, (String)((Object)Criticals.b("d", (int)30249, (long)(0x5637639A89557668L ^ a10))));
            interactType = (PlayerInteractEntityC2SPacket.InteractType)enum_;
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-6793202140302581246L, (long)a10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return interactType;
    }

    public final boolean o(long a10, @NotNull PlayerInteractEntityC2SPacket $this$isAttack) {
        boolean bl2;
        long l10 = (a10 = e ^ a10) ^ 0x5B8EE6C83FBAL;
        try {
            Intrinsics.checkNotNullParameter($this$isAttack, (String)((Object)Criticals.b("d", (int)12079, (long)(0x6B889DF1231CE46L ^ a10))));
            bl2 = this.p(l10, $this$isAttack) == PlayerInteractEntityC2SPacket.InteractType.ATTACK;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Ie() {
        boolean bl2;
        long l10 = e ^ 0xC0FF5C4393AL;
        long l11 = l10 ^ 0x6EC709290FADL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.NCP;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean s() {
        boolean bl2;
        long l10 = e ^ 0x207E62CF2FD3L;
        long l11 = l10 ^ 0x42B69E221944L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean G() {
        boolean bl2;
        long l10 = e ^ 0xFEF9EA18ED8L;
        long l11 = l10 ^ 0x6D27624CB84FL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        long l10 = e ^ 0x762C7FB4C23EL;
        long l11 = l10 ^ 0x14E48359F4A9L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Q() {
        boolean bl2;
        long l10 = e ^ 0x393231255F68L;
        long l11 = l10 ^ 0x5BFACDC869FFL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean ID() {
        boolean bl2;
        long l10 = e ^ 0x5CA0BAC3281FL;
        long l11 = l10 ^ 0x3E68462E1E88L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean II() {
        boolean bl2;
        long l10 = e ^ 0x3A35BB11F26CL;
        long l11 = l10 ^ 0x58FD47FCC4FBL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean K() {
        boolean bl2;
        long l10 = e ^ 0x4C87EFCDE7F8L;
        long l11 = l10 ^ 0x2E4F1320D16FL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean T() {
        boolean bl2;
        long l10 = e ^ 0x17A08B23FA7DL;
        long l11 = l10 ^ 0x756877CECCEAL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Iu() {
        boolean bl2;
        long l10 = e ^ 0x35DBF586728L;
        long l11 = l10 ^ 0x619543B551BFL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean f() {
        boolean bl2;
        long l10 = e ^ 0x3BD997701E88L;
        long l11 = l10 ^ 0x59116B9D281FL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean IA() {
        boolean bl2;
        long l10 = e ^ 0x69C311D575F0L;
        long l11 = l10 ^ 0xB0BED384367L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean IJ() {
        boolean bl2;
        long l10 = e ^ 0x4E2E9B24EB9FL;
        long l11 = l10 ^ 0x2CE667C9DD08L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean i() {
        boolean bl2;
        long l10 = e ^ 0x465FD78060B3L;
        long l11 = l10 ^ 0x24972B6D5624L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean I3() {
        boolean bl2;
        long l10 = e ^ 0xD5E93470CE4L;
        long l11 = l10 ^ 0x6F966FAA3A73L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean R() {
        boolean bl2;
        long l10 = e ^ 0x6FE82DB8F7DFL;
        long l11 = l10 ^ 0xD20D155C148L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean It() {
        boolean bl2;
        long l10 = e ^ 0x2B4175661983L;
        long l11 = l10 ^ 0x4989898B2F14L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean b() {
        boolean bl2;
        long l10 = e ^ 0x2B29A25B27A6L;
        long l11 = l10 ^ 0x49E15EB61131L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean j() {
        boolean bl2;
        long l10 = e ^ 0x43B25C5C9D7BL;
        long l11 = l10 ^ 0x217AA0B1ABECL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean IN() {
        boolean bl2;
        long l10 = e ^ 0xC3A1396AAFEL;
        long l11 = l10 ^ 0x6EF2EF7B9C69L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean t() {
        boolean bl2;
        long l10 = e ^ 0x4BBD6B5C14A6L;
        long l11 = l10 ^ 0x297597B12231L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean IS() {
        boolean bl2;
        long l10 = e ^ 0x2DE3A750A9B3L;
        long l11 = l10 ^ 0x4F2B5BBD9F24L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Ij() {
        boolean bl2;
        long l10 = e ^ 0x30C976AEDD52L;
        long l11 = l10 ^ 0x52018A43EBC5L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean v() {
        boolean bl2;
        long l10 = e ^ 0x319B88891064L;
        long l11 = l10 ^ 0x5353746426F3L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean p() {
        boolean bl2;
        long l10 = e ^ 0x19B1FA08894AL;
        long l11 = l10 ^ 0x7B7906E5BFDDL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean d() {
        boolean bl2;
        long l10 = e ^ 0x1B7451EA2F29L;
        long l11 = l10 ^ 0x79BCAD0719BEL;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        try {
            bl2 = B.h(l12, (byte)n10) == EnumHolder88.CUSTOM;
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
                        Criticals.e = KeyCombiner.a(1678300820483789526L, 6272674611259613897L, MethodHandles.lookup().lookupClass()).a(61229757551973L);
                        EnumHolder135 = var20 = Criticals.e ^ 59577391679737L;
                        Proxy = EnumHolder135 ^ 36888723844149L;
                        var22Fixall = (int)(Proxy >>> 32);
                        var23_2 = (int)(Proxy << 32 >>> 48);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 96427253944887L;
                        var27_5 = EnumHolder135 ^ 34953237212423L;
                        var29_6 = EnumHolder135 ^ 111048380605282L;
                        var31_7 = EnumHolder135 ^ 63386035204401L;
                        var33_8 = EnumHolder135 ^ 88867436263732L;
                        var35_9 = EnumHolder135 ^ 41463988501207L;
                        var37_10 = EnumHolder135 ^ 98535231177583L;
                        ShaderManager = EnumHolder135 ^ 36778164938532L;
                        var39_11 = ShaderManager >>> 16;
                        var41_12 = (int)(ShaderManager << 48 >>> 48);
                        var42_13 = EnumHolder135 ^ 71161829183764L;
                        Criticals.o = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)-2931870297965345263L, (long)var20);
                        var11_14 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_15 = 1; var12_15 < 8; ++var12_15) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_15] = (byte)(var20 << var12_15 * 8 >>> 56);
                        }
                        var11_14.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_16 = new String[88];
                        var16_17 = 0;
                        var15_18 = "\u00a7p\u000b\u00af\u00a3)(\u00c6%N\u0094\u00e6qG\"P\u0018\u00d2u\u008a\u0087\u0013Wk\u00efT\u00f5\u00c1w\u00c4S\u0005\u0006\u000f\u009c\u0007\u0081\u0018!'\u007f \u00a3P\u00e5\u00f2,\u0087\u00de\u00195\u00fb\u00dbg\u00be\u00f4e\u00aa6\u00f8\u000b\u00e2\u00c6\u0004\u00021R\u00f6p\u0080{\u00e7\t? \u00c39s\u00b7\u00e7\u00c6\u009b\u009a|\u00d9\u00e9b\u0080\u00c9\u008fB\u001a\u00de\u00b6\u000b\u0093\u00f3(\u00b2\u0087zB\u000e\u00d3\u00d4\u0015\"\u0010qQ\u00e7\u00a1\u0088\u0017\u00b7\u00acId(\u0092\u00e9\u00d2\u0097\u0005\u0010\u008cE\"\u001a\u0090\u00d1A\u008f\u008b\u00bc\u00deH[\u00af\u008c\u00a18\u00a9T\u00d7;Q]\u009ap\u00bf\u00d7J9\u001c\u0082\u00d5\u00dax\n\u008d\u00ad\u008c\u00e4\u0099h\u001d\u0099s\u00b4~\u00fb\u00b1F\u009e\u0098\u00aa\u0094\u0097%\u00ff9\b\u0010\u00d3\u001d]3\u00d3\u00ae~I/\u00ce\u00db=\u00a1\u0016\u0010\u008d\u00bax\u00cdE\u00dc\u0000\u00d04\u0080I\u00ff\u00c3\u001fW\u00c4 \u00e7\u008a2\u0017\u0094\u0007lG\u00edA\u00db\u001aM\u000b5\u0096M\u00a3i\u00f7\u0015N\u0000\u00ee\u0019\u00f9s7%)\t\u00d9\u0018\u0082\u00b2\u00f7r\u0094\u0083\u0083\u00ca@\u00de\u00b4\u00a7\u00d8\u00b2_\u00dc~\u001e&\u00d3G8\u008c\u0000 \u00ce\u0002\u00a0\u00d1\u009f\u009c\u009e)\u0084\u00d9\u00e2\t\u0004\u0002|&a\u0099\u00ef\u00c8\u0019\u009a\\\u00e3\u00ad1\u008d\u000b^v@\u00ad \u0096iT\u0013\u0090\u0002\u00f7\u00aa\u00b1\u00b0\u00fea\u00f4\u0089\u0016\u00c1\u00d4l{fS\u00d1ud\u0080\u0013\u0099\u0094\u008f\u0084\u0002\u00f1\u0088`\u00deXU/\u00be\u00e3{g\u00b3y\u00f7Z\u0091\u00ca\u00f0.\u00b8\u00bc\u00b3\u00d4eD\u00f4\u00c8S\u0007\u0081\u00db$\u00f16SB9\u00be+\u0013;\u00d9\u001f`\u00b7?D\u0085\u0095\u0007\u0081\u0089g\u00cf\b\u00e1K\u0093gk\u00d6Y\u0096\u00a1+\u00e3\u0091@\u009b/\u00b6\u00d0\u00cf7\u00ae\u0019\u00df\u008f8\u00b6\u0097\u00c3\u000f*\u0094\u00a1\u00e0\u00cc\u0099\u009a\u0012\u00d7on\u0082\u00b1@\u008a\u001b\u00d5\u00b7E)\u00ef\u00fej\rqos\"\u001c\u0007\u00bc\u00a5\u00b6\u0016\u00b7\u007fD\u0097kg\u009f\u00d9\u00b7\u00b2\u00d1n\u00c2<FEg\u00d8pd\u00ad\u0010\u009a\u00a4z\u00cb<x'a\u00d5\u00f0\u00b8\u00cf\u001a\u008e\u0003\u00b1\u0010\u0098\u00b0\u00fb\u0085X`\u00d0\u0088\u00f2'J\u00a7\u00cb\u00cdt\u00bb\u0010\u0018\u00f9\u0081Oi\u0004\u00d0\u009a\u0089\u00a3\u00c0J\u00d3\u00ff\u0080Q(\u00b096u\u0002R\u009e\u00edg3(\u00e2\\;!^i\u00d7\u001a\u00d4j\u009dF\u00cb&G\u00fc;}3\u00ec2\u00e1\u00fd\u00c05\u00f9D\u00cb) \u00e8\u0099\u000fh\u00bf\u00bav'J\u00ef\u009e\u00df@\u00fc<v\u000f\u00eeu\u00ce8t\u00ea\u000b-\u00cd\u0091\u0094,\u00ceV\u001a8\u008f\u0007\u00eb\u0081\u0006t2\u00d4\u00fb\u001e\u00efN\u00d3\u0095\u00e7\u0085>\u00b5\u00d3\u0087\u0081\"\u0087\u00e2\u00fez\u0018\u0088\u00e7+\u00e2PX\u00e0U\u00a2:\u00bc?\u00f4\u00bd\u00daro\u0000\u00f7\u00ee\u00bb\u0000\u0098\u00c8M\u0096N\u00cd\u001d\u0018S\u0014\u0095`~7f\u00b3\u000f\u0099\u00df\u0004q5GeF!/\u008e2\u0081L$ \u00f9*x\u00f5L\u008d\u00f0h\u001c\u00c0\u00e0F\u0012y1^\u0093J\u00f7\u0089\u009a\u00f0KyS\u00e6\u00af\u00b2\u00a5\u0093\u0012\u0098\u0010P\u0086M\t\u00ee\u00c4]\u00d2\u0097\u00a6\u00fd^\u00bf\u00c5\u00f2\u00818SM``, r\u00e47,J8\u0094\u00ed\u008d\u0019\u00b5\tN\u00f9g\u00e5Lp\u0084\u00cf\u001e}a\u00d6\u0007\u0082\u0003Y_4\u00e3Hgz\u00f7\u000eV\u0012coh\u00c8M\u00e3\u00a7\u00fa6\u0089P\u00e5 \u00f0\u00da\u0096\u0096\u00d0\u008c:^UJ\u00e0K\u00ba\u00b8\u00cd\u009bw.7R:\u00d3>WatermarkWidget\u00ef\u00d5\u00907\u00b7\u00c1\u00d9y\u0010o\u00b3\u00b1U\u00efZ\u00ea\u00a2F\u00ebu\u0090\u00ed\nWu \u00c8\u00a6\u00fd\u0082\u00b8\u0089O\u00afO\u0013\u00b2x\u00cd\u008f\u00c8\u00e9\u00cd*+\u0096\u008b]5\u00ca\u009f\u0082E\u00de\u0003\u009c|\u00d0\u0018\u00d9B\u00e9\u00f2\u00ee]\u0085\u0019.\u0096~W\u00df\u00ae\u00d1\u00ab\u00fd\u000f\u0019P\u0003\u00bf\u00c7F(\u0013\u00ec\u00e7\u008c\u0087u\u0086\u00075\u0006\f.]J\u008d+\u0080\u00f5\u001d\u0012\u009f\u00e3\u00e8\u009fv\u00a18\u00a0[\u00c0\u00a2\u00bc\u00f1\u00adBX\u00d1\u00b2\u00dfD\u0010\u00e4\u0094).\u00f3\u0098\u0094\u001b\u00d6/\u001f\u00d8\u001a\u008d=\"8@\u0010\u0012\u0013^\u00c1\u00d23\u00e9\u00b7\u00b4)\u0083\u0087\u0005\u0010\u00ecB77\u00c6\u00c1\u00d9fX\u00f2\u00df\u0099E\u00ae\u00cc\u0000\u0016*\u00b10\u00ba\b\u00a9\u001c\u009bPP\u00ff\u008a\u00b5\u00be8_\u0082bP\u00bfX\u00b4\u00ee \"\u00beC\u00bbr\u00ed\u00de\u00a8\u00df\u0096{{J\u009d\u00f7\u000b\u00e3\u0016\u0002\u00d8\u00e6\u000e\u00c4P\u00a6-#PQ\t\u00e3\\ \u00a4\u00d9v\u00f07@\f\u00c5\u0000\r{(G\u0013\u00b8\u0083\u00e9\u008c\tJ\u0097\u00f0f\u00c0\u00ae\u0016\u00bd\u00f1\u0086\u00d0\u000b\u00ad0\u00f8\u0019\u001b\u00f2Q\u00a1\u009c\u00ec\u00b2\u000f\u00a4\u00c7\u0084\u00bb\u00cb\u001b\u00ea\u008bU\u008e^y\u0085\u0083\u0007\u001b\u0094R\u00edfm\u00ef\u00caA\u001c\u0081@\u00e0e\u00a7\u0094\u00f6U9\u0001lb\u001c0\u001fB\u00fa\u00b9\u00a5\u00c5U\u009e\u00ce\u00aa\u009f:\u00e6n\u00e0\u0002\u00c6'\u00a9\u00b9x\u00ba\u00eaY\u00950\u00d0R\u008b<\u00d8o\u00ab\u00ca\u00e9|\u00af\u009d_\u0088f\u00c7Q=\u00d2\u0090Tx(\u00a6 p\u0003\u009aCIU\u00d5\\\u00e2F\u00df\u00c7R\u00ab\u00bb(\u0011\u00ea\u00e5\u0015:\u0006\u00d8&-\u00e6\u00fb+\u00eb-\u00f4*\u001c\u008d\u00ee\u00df\u009a/ \u00f5\u00bc,\u00af\u00aa\u00e8\u00bb #\u00cd;\u0017\u00e1Ua\u0018\u00c1\u00db*u\u00cf\u00dc\u009d\u00ba1M\u00bc&E\u00ba\u00a3\u00e6 \u009ah\u00c5h*!\u0093\u000fl\u00a5\u00d9\u009f\u0093\u00bf\u0012\u0000\u00d3\u009d^\n\u00fb\u00f7\u00c9\u00ea\u001b\u00cc\u00d6+\u00fb\u00bbFZ8\u00cep\u0016\u00b0\u00e0F%y\u00f5\u00a8\u008f\u0016O\u007f%wX\u007f\u0080\u0019J\u00f2\u00a2\u008d\u00e4W\u0017\u00d5G\u0002K\u008a\u0098\u00ceq\u009c\u00eaI\u00dc\u00eb\u00e5\u00e1s\u008a\u0001*\n\u0090o\u00f4\u00dc\u0089\u00d5r\u00fa>\u00108\u0003\u0096\u00b3\u0084\u0089\u00fe\u00d7O\u0087#\u001b\u00ec7w\r\u0010=\u00bb\u00acE2\u0000\u00df\u0092\u00e6\u0005\u00db\u00ed[E\u00c4\u00e6 \u00abKV\u00e0\u00eez}\u00a5\u00c7\u0091\u001e\u00f4\u00da\u00bc\u00e6m\u00ad\t\u00b5\u0092E\u0084\u0010w\u00d8V\u00f6/\u0014!Nf\u00183&\u00b91'\u0016uqF\u00f0\u00e0j\u00ff\u0084\u009b\u0083\u00ca\u0082\u00a9t\u0091\u00b6\u0018s0\u00ba\u0017<\u00d1\u00d8\u00d4\u00c7n\u008c9s\u001b5\u00f3\u0093\u00ae\u0093?\u00f6+\u0091\u00ae\"\u001a3y\u00dd\u009d\u00cbd\u00d6\u0005\u00dc\u00f9yK=\u0003i\u0016\u00ect\u00c0\u00bd\u00e2\u008d\u00c0\u00c2 C\u00c2+\u00ae\u0080\u00fe\u0019\u00b0<\u0092\u00dd\u001bG\u00c0\u009a\u00e2\u00df\u00b2\u0004\u0086\u00af\u001c\u0010\u00e0\u0094\u00962<\u0000f\u00f3\u001b\u0010_\u00b2\u00f8\u0087X^\u0095\u00cc\u00bd\u001blX\u009fk\u00b0\u00d8\u0018\u000eP&\u0000uyM\u008d\u00c2:\u0093L~\u00bb\u0081\u00bb1\u0080[&\u00c6+\u0011\u0016\u0010fU\u00d2\u00b5\u00acA]c\u00b5\u00bf\u008a\u008f\n\u001c?> )\u001dY\u00f4,\u0018>\u0017V\u0001\u000b\u001b\u00db\u00cb\r\u00f7T\u00e8\u00c1\u00d1\u00c9\u0007\u00ea\u0099\u0004\u00ad\u00bb\u00a7\u00cau\u00fa\u00aa }\u0090`\u00cc\u00ce\u00de/]\u00b9\u0004(#\u00f6\u0015\u00b7\u00bal\u00b1~\u00a6\u001d\u00ac \u00b5J\u00b5\u00938k\u00ee\u0080\u00df\u0010\u0002\u00e2\u00d3\u0094\u001f\u00d8i\u0089\u00f8-\u00b1P\u0006\u00fa\u00afv\u0018\u00d6\u00c8\u00b0\u00c3\u001e&\u00bf\u0085\u0090\u00dd\u00de\u00d7\u00e3\u00cd\u00ee\u00a6\u00b1\u00c0\u0089I\u0081\u00b2c\u0001\u0010\u00c0\u00ca\u00b1x\u00fc\u00e6*N$NoCameraClip\u00fb\u0018\u00b9]4\u0018\u00ee\u00bd!l\f0\u00db\u0012\u00f1z\u0013\\x\u008e\u00e0\u00cf\u0096w\u00a92Z\u00e9\u009da\u0010\u00cc\u0091R\u00ca\u00fb\"`}\u00a9\u00dd\u00e6\u00c1#\u009bD\u0000\u0010.-\u00c8\u0080\u00058\u0018\u0002X\u00ac\u00bc\u00c7YO\u00b3\u0005 \u00c7\u00ae\u0004[zg#\u0006z\r\u001d]B\u00ca\u00c20\u0019A\u00ebo\u00b1\u0097R\u0002\u00f2ha\u00d1;-{\u00a8\u00103g\u00d2\u00ad\u00e7\u00e9.\u00895\u009d_\u00ec\u00d1\u00b5\u001c\u00a7\u0010\u001c\u00a2\u00a4\u0001\u00ec\u00e7\u000b\u00c0\u00f0Z\u0006\u00895\u001d\u007f\u00b0 \u00bf\u001b\u0015\u00ff6vl\u00d8\u00a4\u00be\u0087\u0005\u00c7_\u00d9\u00bd\u000f\u008f\u0090&\u00b5\u001c\u00ff\u00fa\u0097\u00aa\"\u0081\u00c2\u0015\u00e7\u00c9\u0010w\u008a\u007fF\u0004\u0095\u0014\u00feY\u00df\u00f7\u00f0\u00de\u00fd\u001c\u008c\u0010\u00e3\u00f0\u001b\u001d6+\u0085;Fa\u00e3\u00b62\u0006\u00bd\u00ab BowAimbot\u0080\u00a7)f\u008fU\u00df\u0086\u00cb\u00a7\u00bb\u001fIU\u00da\u00de\u00d5\u0016\u00f2[f;\u00c66\u00fa:5\u00b0 . x\u0003\u0087e\u008bl<\u008d\u00aa\u00cc\u00a7\u0014(\u009e\u0016\u0006\u009d\u00ad\u0084q\u00be\u0089\u00e9\u00f9l\u0093F*\u00d2\u00aa&\n \u0092\u0003>m\u0081\u009fS\u008b\u009cs~\u0095\u0004\u00ca\u00ec\u0006AE\u0018\u00cf(#h<\u00e1\u00e2T\u00ff\u0005\u00ffd\u008c\u0018E \u00b2}6=IZgB,\u00e5\u00e3\u0001\u00fd\u00a8\u00ac\u00f0u\u0017\u00be\u0083\u00f4\u0085\u0010\u00f2\u00abj\u00f3\u00f6*\u0096\u00ac\u001a\u0082\u0082\u00a2/\u00d2\u008fY\u0018\u0011\u00a1\u00fc\u0096\u00b1T\u00b0M\u00c5\u00d1\u009chpj8\u001e\u00f3\u00fe5\u00abu\u0018h\u00c2 \u00fa\u00b5\u0012Kw\u00e0\u00a8\u00ddr\u0090\u00a5OWf\u00d6`\f2\u00a4\u00e7\u001a4<{\u00f7\u00d7\"\u0010\u00fa\u00bb\u0093\u00b3 \u00bb[\u00a8\u00d9\u00a1\u00a9y\u00ca\u00b9\u00b2\u0089\u008f\u00b7*\u0081\u009f\u00cb\u00f1\u00c4\u0088\u009a\u00fd\u00d3\u00d2\u00a4\u00ab?\u00c6\u001aV\u00a5\u00a4 \u000e2xk\u0093~\u00a5_\u00d7\u0003Rb\u0084H\u0097K\u0082c\n&\u00cc\u0018\u00fc\u00e0Dl\u0000\"\u00a9\u009fP\u00cc\u0010Z\u0090\\\u00db-\u001f\u00d0\u00e6\u00a4\u00c7\u00da\u00adW[7\u00e8 \u0003R\u008bf\u00b9\u00b2\u00efxl_\u00a1\u001f\u00feR\u00b7\u0014>\u00ca\u00b7QT\u00a8/\u00bfy\u0006\u00f9h\u001f\u009b6X\u0010\u00f9Vf39\u00b2\be\u0083uoz\u0080Z\u0085\u00b1(\u00a1\u0095;\u0003\u00f9\u00c3{\u0087\fi\u000b\u00f6Q\u0094\u0083\u00db\u00d0\u00ae\u00ea^\u00b9Z\u00e2,\u00bd\u0013\u0084\u00c52r\u0003\u00d2\u00ab\u00f7\u00e7\u0015d\u0013m\u00ab\u0010\u00c1SY\u00d6\u000e\u00f0\u0095\u00be\u00f4\u00eb\bW\u0080\u00bf\u00c55 \u00f3\u00fa'\u00f6\u00bf\u001a\u00f0/@\u00c8IU;\u00cfdy\u00955\u00d1\u000e\u00ab~Xy\u0002\u00c9\u00fb\u00d5\"\tRU\u0010O\u007f\u0090\u0082i\u00d2\u008b\u000e\u00f0\u00ca\u009c\u009b\u00935p\u00fa \u00f7\u00f8\u001b\u00a9\u00f6\u00ebi\r8<\u00f0\u00c0&\u0082\u009a=,y\u00065?_\u00af@w\u00d4^p\u00a45\u00d4t\u0010\r\u00fakH\u008a\u001b\u0093\u00f8\u0091pV\u00e82\u0080\u008aZ\u0010!\u001f\u00f22\u00e6X\u00abg\u001cQz\u00bdy`\u00c4\u0097 8\u0084\u00a87\u008a\u00d2\u00cf\u00c2`\u00f8\u00a0\u00ea\u00e7\"*[\u00e3\u00ae\u0096B\u00a1\u009f\u0018\u0015\u00f1\t\u00c2\u00b8\u0082\u00f2\u0083}\u0018\u0094\u0000W\u00c8\u00fd\u0094n\u0092\u00d5&\u0019\u009eqx\u0011\u0090\u0095\u0088\u00ce,\u00b2\u009a\u00a9\u00bc\u0010\u001dx'F\u00a7\u00cb\f\u00b0\u00c6\u00c8\u000fDm\u00ec\t\u00df i\u0083\u00eex(\u00e7\u0007bF\u00ef|z\u0081@S\u0000\u00b1!_\u0015\u00b4\u0097\u00ec\u00fb\b\u0019\u0003)\u00976\u0099K ti7}\u00d64\u001a\u0006\u001c\u00e9\t\u00bdM61It\u0001\u0019{\u00c6\u0095\u008e\u00dd\u00d8\u0017\\\u00db\u008a\u00b6\u00ca& P\u0086\u00d1\u00b3\u00ec9Q\u0001y\u00ee\u001ey}\u008e\u00c2P\u00fb6\u00b8K.\u00b1~\u00ab\u00bf\u009e\u00f9l\u008ct\u0081\u00a5";
                        var17_19 = "\u00a7p\u000b\u00af\u00a3)(\u00c6%N\u0094\u00e6qG\"P\u0018\u00d2u\u008a\u0087\u0013Wk\u00efT\u00f5\u00c1w\u00c4S\u0005\u0006\u000f\u009c\u0007\u0081\u0018!'\u007f \u00a3P\u00e5\u00f2,\u0087\u00de\u00195\u00fb\u00dbg\u00be\u00f4e\u00aa6\u00f8\u000b\u00e2\u00c6\u0004\u00021R\u00f6p\u0080{\u00e7\t? \u00c39s\u00b7\u00e7\u00c6\u009b\u009a|\u00d9\u00e9b\u0080\u00c9\u008fB\u001a\u00de\u00b6\u000b\u0093\u00f3(\u00b2\u0087zB\u000e\u00d3\u00d4\u0015\"\u0010qQ\u00e7\u00a1\u0088\u0017\u00b7\u00acId(\u0092\u00e9\u00d2\u0097\u0005\u0010\u008cE\"\u001a\u0090\u00d1A\u008f\u008b\u00bc\u00deH[\u00af\u008c\u00a18\u00a9T\u00d7;Q]\u009ap\u00bf\u00d7J9\u001c\u0082\u00d5\u00dax\n\u008d\u00ad\u008c\u00e4\u0099h\u001d\u0099s\u00b4~\u00fb\u00b1F\u009e\u0098\u00aa\u0094\u0097%\u00ff9\b\u0010\u00d3\u001d]3\u00d3\u00ae~I/\u00ce\u00db=\u00a1\u0016\u0010\u008d\u00bax\u00cdE\u00dc\u0000\u00d04\u0080I\u00ff\u00c3\u001fW\u00c4 \u00e7\u008a2\u0017\u0094\u0007lG\u00edA\u00db\u001aM\u000b5\u0096M\u00a3i\u00f7\u0015N\u0000\u00ee\u0019\u00f9s7%)\t\u00d9\u0018\u0082\u00b2\u00f7r\u0094\u0083\u0083\u00ca@\u00de\u00b4\u00a7\u00d8\u00b2_\u00dc~\u001e&\u00d3G8\u008c\u0000 \u00ce\u0002\u00a0\u00d1\u009f\u009c\u009e)\u0084\u00d9\u00e2\t\u0004\u0002|&a\u0099\u00ef\u00c8\u0019\u009a\\\u00e3\u00ad1\u008d\u000b^v@\u00ad \u0096iT\u0013\u0090\u0002\u00f7\u00aa\u00b1\u00b0\u00fea\u00f4\u0089\u0016\u00c1\u00d4l{fS\u00d1ud\u0080\u0013\u0099\u0094\u008f\u0084\u0002\u00f1\u0088`\u00deXU/\u00be\u00e3{g\u00b3y\u00f7Z\u0091\u00ca\u00f0.\u00b8\u00bc\u00b3\u00d4eD\u00f4\u00c8S\u0007\u0081\u00db$\u00f16SB9\u00be+\u0013;\u00d9\u001f`\u00b7?D\u0085\u0095\u0007\u0081\u0089g\u00cf\b\u00e1K\u0093gk\u00d6Y\u0096\u00a1+\u00e3\u0091@\u009b/\u00b6\u00d0\u00cf7\u00ae\u0019\u00df\u008f8\u00b6\u0097\u00c3\u000f*\u0094\u00a1\u00e0\u00cc\u0099\u009a\u0012\u00d7on\u0082\u00b1@\u008a\u001b\u00d5\u00b7E)\u00ef\u00fej\rqos\"\u001c\u0007\u00bc\u00a5\u00b6\u0016\u00b7\u007fD\u0097kg\u009f\u00d9\u00b7\u00b2\u00d1n\u00c2<FEg\u00d8pd\u00ad\u0010\u009a\u00a4z\u00cb<x'a\u00d5\u00f0\u00b8\u00cf\u001a\u008e\u0003\u00b1\u0010\u0098\u00b0\u00fb\u0085X`\u00d0\u0088\u00f2'J\u00a7\u00cb\u00cdt\u00bb\u0010\u0018\u00f9\u0081Oi\u0004\u00d0\u009a\u0089\u00a3\u00c0J\u00d3\u00ff\u0080Q(\u00b096u\u0002R\u009e\u00edg3(\u00e2\\;!^i\u00d7\u001a\u00d4j\u009dF\u00cb&G\u00fc;}3\u00ec2\u00e1\u00fd\u00c05\u00f9D\u00cb) \u00e8\u0099\u000fh\u00bf\u00bav'J\u00ef\u009e\u00df@\u00fc<v\u000f\u00eeu\u00ce8t\u00ea\u000b-\u00cd\u0091\u0094,\u00ceV\u001a8\u008f\u0007\u00eb\u0081\u0006t2\u00d4\u00fb\u001e\u00efN\u00d3\u0095\u00e7\u0085>\u00b5\u00d3\u0087\u0081\"\u0087\u00e2\u00fez\u0018\u0088\u00e7+\u00e2PX\u00e0U\u00a2:\u00bc?\u00f4\u00bd\u00daro\u0000\u00f7\u00ee\u00bb\u0000\u0098\u00c8M\u0096N\u00cd\u001d\u0018S\u0014\u0095`~7f\u00b3\u000f\u0099\u00df\u0004q5GeF!/\u008e2\u0081L$ \u00f9*x\u00f5L\u008d\u00f0h\u001c\u00c0\u00e0F\u0012y1^\u0093J\u00f7\u0089\u009a\u00f0KyS\u00e6\u00af\u00b2\u00a5\u0093\u0012\u0098\u0010P\u0086M\t\u00ee\u00c4]\u00d2\u0097\u00a6\u00fd^\u00bf\u00c5\u00f2\u00818SM``, r\u00e47,J8\u0094\u00ed\u008d\u0019\u00b5\tN\u00f9g\u00e5Lp\u0084\u00cf\u001e}a\u00d6\u0007\u0082\u0003Y_4\u00e3Hgz\u00f7\u000eV\u0012coh\u00c8M\u00e3\u00a7\u00fa6\u0089P\u00e5 \u00f0\u00da\u0096\u0096\u00d0\u008c:^UJ\u00e0K\u00ba\u00b8\u00cd\u009bw.7R:\u00d3>WatermarkWidget\u00ef\u00d5\u00907\u00b7\u00c1\u00d9y\u0010o\u00b3\u00b1U\u00efZ\u00ea\u00a2F\u00ebu\u0090\u00ed\nWu \u00c8\u00a6\u00fd\u0082\u00b8\u0089O\u00afO\u0013\u00b2x\u00cd\u008f\u00c8\u00e9\u00cd*+\u0096\u008b]5\u00ca\u009f\u0082E\u00de\u0003\u009c|\u00d0\u0018\u00d9B\u00e9\u00f2\u00ee]\u0085\u0019.\u0096~W\u00df\u00ae\u00d1\u00ab\u00fd\u000f\u0019P\u0003\u00bf\u00c7F(\u0013\u00ec\u00e7\u008c\u0087u\u0086\u00075\u0006\f.]J\u008d+\u0080\u00f5\u001d\u0012\u009f\u00e3\u00e8\u009fv\u00a18\u00a0[\u00c0\u00a2\u00bc\u00f1\u00adBX\u00d1\u00b2\u00dfD\u0010\u00e4\u0094).\u00f3\u0098\u0094\u001b\u00d6/\u001f\u00d8\u001a\u008d=\"8@\u0010\u0012\u0013^\u00c1\u00d23\u00e9\u00b7\u00b4)\u0083\u0087\u0005\u0010\u00ecB77\u00c6\u00c1\u00d9fX\u00f2\u00df\u0099E\u00ae\u00cc\u0000\u0016*\u00b10\u00ba\b\u00a9\u001c\u009bPP\u00ff\u008a\u00b5\u00be8_\u0082bP\u00bfX\u00b4\u00ee \"\u00beC\u00bbr\u00ed\u00de\u00a8\u00df\u0096{{J\u009d\u00f7\u000b\u00e3\u0016\u0002\u00d8\u00e6\u000e\u00c4P\u00a6-#PQ\t\u00e3\\ \u00a4\u00d9v\u00f07@\f\u00c5\u0000\r{(G\u0013\u00b8\u0083\u00e9\u008c\tJ\u0097\u00f0f\u00c0\u00ae\u0016\u00bd\u00f1\u0086\u00d0\u000b\u00ad0\u00f8\u0019\u001b\u00f2Q\u00a1\u009c\u00ec\u00b2\u000f\u00a4\u00c7\u0084\u00bb\u00cb\u001b\u00ea\u008bU\u008e^y\u0085\u0083\u0007\u001b\u0094R\u00edfm\u00ef\u00caA\u001c\u0081@\u00e0e\u00a7\u0094\u00f6U9\u0001lb\u001c0\u001fB\u00fa\u00b9\u00a5\u00c5U\u009e\u00ce\u00aa\u009f:\u00e6n\u00e0\u0002\u00c6'\u00a9\u00b9x\u00ba\u00eaY\u00950\u00d0R\u008b<\u00d8o\u00ab\u00ca\u00e9|\u00af\u009d_\u0088f\u00c7Q=\u00d2\u0090Tx(\u00a6 p\u0003\u009aCIU\u00d5\\\u00e2F\u00df\u00c7R\u00ab\u00bb(\u0011\u00ea\u00e5\u0015:\u0006\u00d8&-\u00e6\u00fb+\u00eb-\u00f4*\u001c\u008d\u00ee\u00df\u009a/ \u00f5\u00bc,\u00af\u00aa\u00e8\u00bb #\u00cd;\u0017\u00e1Ua\u0018\u00c1\u00db*u\u00cf\u00dc\u009d\u00ba1M\u00bc&E\u00ba\u00a3\u00e6 \u009ah\u00c5h*!\u0093\u000fl\u00a5\u00d9\u009f\u0093\u00bf\u0012\u0000\u00d3\u009d^\n\u00fb\u00f7\u00c9\u00ea\u001b\u00cc\u00d6+\u00fb\u00bbFZ8\u00cep\u0016\u00b0\u00e0F%y\u00f5\u00a8\u008f\u0016O\u007f%wX\u007f\u0080\u0019J\u00f2\u00a2\u008d\u00e4W\u0017\u00d5G\u0002K\u008a\u0098\u00ceq\u009c\u00eaI\u00dc\u00eb\u00e5\u00e1s\u008a\u0001*\n\u0090o\u00f4\u00dc\u0089\u00d5r\u00fa>\u00108\u0003\u0096\u00b3\u0084\u0089\u00fe\u00d7O\u0087#\u001b\u00ec7w\r\u0010=\u00bb\u00acE2\u0000\u00df\u0092\u00e6\u0005\u00db\u00ed[E\u00c4\u00e6 \u00abKV\u00e0\u00eez}\u00a5\u00c7\u0091\u001e\u00f4\u00da\u00bc\u00e6m\u00ad\t\u00b5\u0092E\u0084\u0010w\u00d8V\u00f6/\u0014!Nf\u00183&\u00b91'\u0016uqF\u00f0\u00e0j\u00ff\u0084\u009b\u0083\u00ca\u0082\u00a9t\u0091\u00b6\u0018s0\u00ba\u0017<\u00d1\u00d8\u00d4\u00c7n\u008c9s\u001b5\u00f3\u0093\u00ae\u0093?\u00f6+\u0091\u00ae\"\u001a3y\u00dd\u009d\u00cbd\u00d6\u0005\u00dc\u00f9yK=\u0003i\u0016\u00ect\u00c0\u00bd\u00e2\u008d\u00c0\u00c2 C\u00c2+\u00ae\u0080\u00fe\u0019\u00b0<\u0092\u00dd\u001bG\u00c0\u009a\u00e2\u00df\u00b2\u0004\u0086\u00af\u001c\u0010\u00e0\u0094\u00962<\u0000f\u00f3\u001b\u0010_\u00b2\u00f8\u0087X^\u0095\u00cc\u00bd\u001blX\u009fk\u00b0\u00d8\u0018\u000eP&\u0000uyM\u008d\u00c2:\u0093L~\u00bb\u0081\u00bb1\u0080[&\u00c6+\u0011\u0016\u0010fU\u00d2\u00b5\u00acA]c\u00b5\u00bf\u008a\u008f\n\u001c?> )\u001dY\u00f4,\u0018>\u0017V\u0001\u000b\u001b\u00db\u00cb\r\u00f7T\u00e8\u00c1\u00d1\u00c9\u0007\u00ea\u0099\u0004\u00ad\u00bb\u00a7\u00cau\u00fa\u00aa }\u0090`\u00cc\u00ce\u00de/]\u00b9\u0004(#\u00f6\u0015\u00b7\u00bal\u00b1~\u00a6\u001d\u00ac \u00b5J\u00b5\u00938k\u00ee\u0080\u00df\u0010\u0002\u00e2\u00d3\u0094\u001f\u00d8i\u0089\u00f8-\u00b1P\u0006\u00fa\u00afv\u0018\u00d6\u00c8\u00b0\u00c3\u001e&\u00bf\u0085\u0090\u00dd\u00de\u00d7\u00e3\u00cd\u00ee\u00a6\u00b1\u00c0\u0089I\u0081\u00b2c\u0001\u0010\u00c0\u00ca\u00b1x\u00fc\u00e6*N$NoCameraClip\u00fb\u0018\u00b9]4\u0018\u00ee\u00bd!l\f0\u00db\u0012\u00f1z\u0013\\x\u008e\u00e0\u00cf\u0096w\u00a92Z\u00e9\u009da\u0010\u00cc\u0091R\u00ca\u00fb\"`}\u00a9\u00dd\u00e6\u00c1#\u009bD\u0000\u0010.-\u00c8\u0080\u00058\u0018\u0002X\u00ac\u00bc\u00c7YO\u00b3\u0005 \u00c7\u00ae\u0004[zg#\u0006z\r\u001d]B\u00ca\u00c20\u0019A\u00ebo\u00b1\u0097R\u0002\u00f2ha\u00d1;-{\u00a8\u00103g\u00d2\u00ad\u00e7\u00e9.\u00895\u009d_\u00ec\u00d1\u00b5\u001c\u00a7\u0010\u001c\u00a2\u00a4\u0001\u00ec\u00e7\u000b\u00c0\u00f0Z\u0006\u00895\u001d\u007f\u00b0 \u00bf\u001b\u0015\u00ff6vl\u00d8\u00a4\u00be\u0087\u0005\u00c7_\u00d9\u00bd\u000f\u008f\u0090&\u00b5\u001c\u00ff\u00fa\u0097\u00aa\"\u0081\u00c2\u0015\u00e7\u00c9\u0010w\u008a\u007fF\u0004\u0095\u0014\u00feY\u00df\u00f7\u00f0\u00de\u00fd\u001c\u008c\u0010\u00e3\u00f0\u001b\u001d6+\u0085;Fa\u00e3\u00b62\u0006\u00bd\u00ab BowAimbot\u0080\u00a7)f\u008fU\u00df\u0086\u00cb\u00a7\u00bb\u001fIU\u00da\u00de\u00d5\u0016\u00f2[f;\u00c66\u00fa:5\u00b0 . x\u0003\u0087e\u008bl<\u008d\u00aa\u00cc\u00a7\u0014(\u009e\u0016\u0006\u009d\u00ad\u0084q\u00be\u0089\u00e9\u00f9l\u0093F*\u00d2\u00aa&\n \u0092\u0003>m\u0081\u009fS\u008b\u009cs~\u0095\u0004\u00ca\u00ec\u0006AE\u0018\u00cf(#h<\u00e1\u00e2T\u00ff\u0005\u00ffd\u008c\u0018E \u00b2}6=IZgB,\u00e5\u00e3\u0001\u00fd\u00a8\u00ac\u00f0u\u0017\u00be\u0083\u00f4\u0085\u0010\u00f2\u00abj\u00f3\u00f6*\u0096\u00ac\u001a\u0082\u0082\u00a2/\u00d2\u008fY\u0018\u0011\u00a1\u00fc\u0096\u00b1T\u00b0M\u00c5\u00d1\u009chpj8\u001e\u00f3\u00fe5\u00abu\u0018h\u00c2 \u00fa\u00b5\u0012Kw\u00e0\u00a8\u00ddr\u0090\u00a5OWf\u00d6`\f2\u00a4\u00e7\u001a4<{\u00f7\u00d7\"\u0010\u00fa\u00bb\u0093\u00b3 \u00bb[\u00a8\u00d9\u00a1\u00a9y\u00ca\u00b9\u00b2\u0089\u008f\u00b7*\u0081\u009f\u00cb\u00f1\u00c4\u0088\u009a\u00fd\u00d3\u00d2\u00a4\u00ab?\u00c6\u001aV\u00a5\u00a4 \u000e2xk\u0093~\u00a5_\u00d7\u0003Rb\u0084H\u0097K\u0082c\n&\u00cc\u0018\u00fc\u00e0Dl\u0000\"\u00a9\u009fP\u00cc\u0010Z\u0090\\\u00db-\u001f\u00d0\u00e6\u00a4\u00c7\u00da\u00adW[7\u00e8 \u0003R\u008bf\u00b9\u00b2\u00efxl_\u00a1\u001f\u00feR\u00b7\u0014>\u00ca\u00b7QT\u00a8/\u00bfy\u0006\u00f9h\u001f\u009b6X\u0010\u00f9Vf39\u00b2\be\u0083uoz\u0080Z\u0085\u00b1(\u00a1\u0095;\u0003\u00f9\u00c3{\u0087\fi\u000b\u00f6Q\u0094\u0083\u00db\u00d0\u00ae\u00ea^\u00b9Z\u00e2,\u00bd\u0013\u0084\u00c52r\u0003\u00d2\u00ab\u00f7\u00e7\u0015d\u0013m\u00ab\u0010\u00c1SY\u00d6\u000e\u00f0\u0095\u00be\u00f4\u00eb\bW\u0080\u00bf\u00c55 \u00f3\u00fa'\u00f6\u00bf\u001a\u00f0/@\u00c8IU;\u00cfdy\u00955\u00d1\u000e\u00ab~Xy\u0002\u00c9\u00fb\u00d5\"\tRU\u0010O\u007f\u0090\u0082i\u00d2\u008b\u000e\u00f0\u00ca\u009c\u009b\u00935p\u00fa \u00f7\u00f8\u001b\u00a9\u00f6\u00ebi\r8<\u00f0\u00c0&\u0082\u009a=,y\u00065?_\u00af@w\u00d4^p\u00a45\u00d4t\u0010\r\u00fakH\u008a\u001b\u0093\u00f8\u0091pV\u00e82\u0080\u008aZ\u0010!\u001f\u00f22\u00e6X\u00abg\u001cQz\u00bdy`\u00c4\u0097 8\u0084\u00a87\u008a\u00d2\u00cf\u00c2`\u00f8\u00a0\u00ea\u00e7\"*[\u00e3\u00ae\u0096B\u00a1\u009f\u0018\u0015\u00f1\t\u00c2\u00b8\u0082\u00f2\u0083}\u0018\u0094\u0000W\u00c8\u00fd\u0094n\u0092\u00d5&\u0019\u009eqx\u0011\u0090\u0095\u0088\u00ce,\u00b2\u009a\u00a9\u00bc\u0010\u001dx'F\u00a7\u00cb\f\u00b0\u00c6\u00c8\u000fDm\u00ec\t\u00df i\u0083\u00eex(\u00e7\u0007bF\u00ef|z\u0081@S\u0000\u00b1!_\u0015\u00b4\u0097\u00ec\u00fb\b\u0019\u0003)\u00976\u0099K ti7}\u00d64\u001a\u0006\u001c\u00e9\t\u00bdM61It\u0001\u0019{\u00c6\u0095\u008e\u00dd\u00d8\u0017\\\u00db\u008a\u00b6\u00ca& P\u0086\u00d1\u00b3\u00ec9Q\u0001y\u00ee\u001ey}\u008e\u00c2P\u00fb6\u00b8K.\u00b1~\u00ab\u00bf\u009e\u00f9l\u008ct\u0081\u00a5".length();
                        var14_20 = 16;
                        var13_21 = -1;
lbl39:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_21;
                            ReflectionUtil157 = var15_18.substring(EnumHolder137, EnumHolder137 + var14_20);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_16[var16_17++] = Criticals.b(var19_22).intern();
                            if ((var13_21 += var14_20) < var17_19) {
                                var14_20 = var15_18.charAt(var13_21);
                                ** continue;
                            }
                            var15_18 = "\u0091w&\u00a4\u0088\u00e4\u00e7t\u009c9\u0088\u00d2\u00a8\u000bq\u00f9\u00c9\u0088}\u00d3\u00ff\u00f4\u00b4\u0013\u0003\u00bd\u00aa\u0018\u00d16E\u008bF\u0019\u0006\u0097\u0083\u0003\u00e9JR\u00ea`\u0086I6|\u0003\u0081aEM\u00c1\u00f1\u00a6}o\u009aOM\u00ef\u00151|\u0019\u001d$\u00d1\u00e3\u0011\u00a47w\u0013|\u008e\u000f\u008f\u00a3\u0096Js\u0003\u00dd\u0017\u0019hO\u00da\u001bl\u00a6\u00abh$b\u00ca\u0005\u008b6n\u00f5E\u00ddFM\u00f0\u008f)\u00d0k\u00e8)3\u00fd~\u00e8x\u00b7B\u0084\u0006\u00ea\u0081\u00cf^\u00f2\u0085%\u00a6$uj\u00fa}\u0080\u0010\u00ecY\u001f\u00b2\u00eb\u00d0\u00aa-@\\\u00f8&\u00b9^\u001b\u00f9";
                            var17_19 = "\u0091w&\u00a4\u0088\u00e4\u00e7t\u009c9\u0088\u00d2\u00a8\u000bq\u00f9\u00c9\u0088}\u00d3\u00ff\u00f4\u00b4\u0013\u0003\u00bd\u00aa\u0018\u00d16E\u008bF\u0019\u0006\u0097\u0083\u0003\u00e9JR\u00ea`\u0086I6|\u0003\u0081aEM\u00c1\u00f1\u00a6}o\u009aOM\u00ef\u00151|\u0019\u001d$\u00d1\u00e3\u0011\u00a47w\u0013|\u008e\u000f\u008f\u00a3\u0096Js\u0003\u00dd\u0017\u0019hO\u00da\u001bl\u00a6\u00abh$b\u00ca\u0005\u008b6n\u00f5E\u00ddFM\u00f0\u008f)\u00d0k\u00e8)3\u00fd~\u00e8x\u00b7B\u0084\u0006\u00ea\u0081\u00cf^\u00f2\u0085%\u00a6$uj\u00fa}\u0080\u0010\u00ecY\u001f\u00b2\u00eb\u00d0\u00aa-@\\\u00f8&\u00b9^\u001b\u00f9".length();
                            var14_20 = 136;
                            var13_21 = -1;
lbl53:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_21;
                                ReflectionUtil157 = var15_18.substring(ItemUtil10, ItemUtil10 + var14_20);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl58:
                        // 1 sources

                        while (true) {
                            var18_16[var16_17++] = Criticals.b(var19_22).intern();
                            if ((var13_21 += var14_20) < var17_19) {
                                var14_20 = var15_18.charAt(var13_21);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_22 = var11_14.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl70:
                        // 1 sources

                        ** continue;
                    }
                }
                Criticals.l = var18_16;
                Criticals.n = new String[88];
                Criticals.L = new HashMap<K, V>(13);
                var0_23 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_24 = 1; var1_24 < 8; ++var1_24) {
                    v12 = v12;
                    v12[var1_24] = (byte)(var20 << var1_24 * 8 >>> 56);
                }
                var0_23.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_25 = new long[43];
                var3_26 = 0;
                var4_27 = "\u0005v\u0092n\u009f\u00c4\u00e0\u00ddob_f\n\u00eaQy\u00a3\u0006\u0014\u00be\u00a6\u008c\u00b2\u007fo^zt\u0097\u0010\u00d9\u00dfo/!\u00fa^\u00e0\u00db\u0015\u001c\u00dfM\u0093X{\u00c3\u00a1QTO\u00c6\u00d8:t\u00d6\u0011N\u00da-=\u00af\u00bbf-\"u\u000e\u008b\u0082\u00fc\u0003\u0089IX\u00ae\u00e48\u00aft\u0097\u0088)&`\u00ba\u000b\u00b2\u00c2\u00ae\u00b61\u00af\u00e8\u001e\"\u00f8\u000eI\u00d3\u00fe\u0092\u00d7\u00e4Jn\u0007=V>\u00c3C \u00beW\u00e48\f\u00ceX\b_N\u0090\u00cdt\f>.\u001f\u0080\u0097\u0014\u00c3,+\u0016f)\u008e\f\u00ed3G\u0013hUg\u00c8z\u00ecj\u00cb\u008cT\n\u00bfFI\u00dc7\u00c0\u008bI_\u0088^\u0005U\u007fu\u0016\u00c9d;\u007f[Q\u00d8rqEyt|_\u009dK\u00d8:\u00df\r@\u00ccU\u00d6\u00ec\u00b8\u00a1k ,\u00fd\u00f6g\u009b\u00f6\u00c0UH\u00df\u008e\u0096\u009d\u00c9z\u00f8\u00d8\u00dbdK\u00f8W\u0017q\u000e\u00f2\u0001\u00e9k\u00a3\u001d\u00b0Rb{p`\u0088\u0081\u0083+\u00eanQ\u00d5\u009d\u00eb\u001d\u00d5\u00bdV]\u00a5\u00b9]\u00ae\u00d2\u00a06\u00ce\u00d7iYD\u00d8\u001bj\u0006\u0098\u00cd\u00b1\u0094s\u00a6\u00c9\u007fKmz\u0094\u00ff\u000bL\u00bf\u001dKJ\u000f\u008f\u00b5\u00e7\u00f2`\u00e8w0=\u00d9\u0011 \u001a\u009asVA\u00fe\u009e\u000b\u0002\u00e92\u00c69\u009f\u00f8=\u009dH\u00bc\u00f9\u0094\u009f\u0093\u00f8 N\u00db";
                var5_28 = "\u0005v\u0092n\u009f\u00c4\u00e0\u00ddob_f\n\u00eaQy\u00a3\u0006\u0014\u00be\u00a6\u008c\u00b2\u007fo^zt\u0097\u0010\u00d9\u00dfo/!\u00fa^\u00e0\u00db\u0015\u001c\u00dfM\u0093X{\u00c3\u00a1QTO\u00c6\u00d8:t\u00d6\u0011N\u00da-=\u00af\u00bbf-\"u\u000e\u008b\u0082\u00fc\u0003\u0089IX\u00ae\u00e48\u00aft\u0097\u0088)&`\u00ba\u000b\u00b2\u00c2\u00ae\u00b61\u00af\u00e8\u001e\"\u00f8\u000eI\u00d3\u00fe\u0092\u00d7\u00e4Jn\u0007=V>\u00c3C \u00beW\u00e48\f\u00ceX\b_N\u0090\u00cdt\f>.\u001f\u0080\u0097\u0014\u00c3,+\u0016f)\u008e\f\u00ed3G\u0013hUg\u00c8z\u00ecj\u00cb\u008cT\n\u00bfFI\u00dc7\u00c0\u008bI_\u0088^\u0005U\u007fu\u0016\u00c9d;\u007f[Q\u00d8rqEyt|_\u009dK\u00d8:\u00df\r@\u00ccU\u00d6\u00ec\u00b8\u00a1k ,\u00fd\u00f6g\u009b\u00f6\u00c0UH\u00df\u008e\u0096\u009d\u00c9z\u00f8\u00d8\u00dbdK\u00f8W\u0017q\u000e\u00f2\u0001\u00e9k\u00a3\u001d\u00b0Rb{p`\u0088\u0081\u0083+\u00eanQ\u00d5\u009d\u00eb\u001d\u00d5\u00bdV]\u00a5\u00b9]\u00ae\u00d2\u00a06\u00ce\u00d7iYD\u00d8\u001bj\u0006\u0098\u00cd\u00b1\u0094s\u00a6\u00c9\u007fKmz\u0094\u00ff\u000bL\u00bf\u001dKJ\u000f\u008f\u00b5\u00e7\u00f2`\u00e8w0=\u00d9\u0011 \u001a\u009asVA\u00fe\u009e\u000b\u0002\u00e92\u00c69\u009f\u00f8=\u009dH\u00bc\u00f9\u0094\u009f\u0093\u00f8 N\u00db".length();
                var2_29 = 0;
                while (true) {
                    var7_30 = var4_27.substring(var2_29, var2_29 += 8).getBytes("ISO-8859-1");
                    v13 = var6_25;
                    v14 = var3_26++;
                    v15 = ((long)var7_30[0] & 255L) << 56 | ((long)var7_30[1] & 255L) << 48 | ((long)var7_30[WatermarkWidget] & 255L) << 40 | ((long)var7_30[3] & 255L) << 32 | ((long)var7_30[4] & 255L) << 24 | ((long)var7_30[5] & 255L) << 16 | ((long)var7_30[6] & 255L) << 8 | (long)var7_30[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_29 < var5_28) ** continue;
                    var4_27 = "X+(\u0096\u00ef;i=\u00f6\u00b4K\u00e7\u00d7\u0011i\u00b1";
                    var5_28 = "X+(\u0096\u00ef;i=\u00f6\u00b4K\u00e7\u00d7\u0011i\u00b1".length();
                    var2_29 = 0;
                    while (true) {
                        var7_30 = var4_27.substring(var2_29, var2_29 += 8).getBytes("ISO-8859-1");
                        v13 = var6_25;
                        v14 = var3_26++;
                        v15 = ((long)var7_30[0] & 255L) << 56 | ((long)var7_30[1] & 255L) << 48 | ((long)var7_30[WatermarkWidget] & 255L) << 40 | ((long)var7_30[3] & 255L) << 32 | ((long)var7_30[4] & 255L) << 24 | ((long)var7_30[5] & 255L) << 16 | ((long)var7_30[6] & 255L) << 8 | (long)var7_30[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl110:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_29 < var5_28) ** continue;
                    break block21;
                    break;
                }
            }
            var8_31 = v15;
            var10_32 = var0_23.doFinal(new byte[]{(byte)(var8_31 >>> 56), (byte)(var8_31 >>> 48), (byte)(var8_31 >>> 40), (byte)(var8_31 >>> 32), (byte)(var8_31 >>> 24), (byte)(var8_31 >>> 16), (byte)(var8_31 >>> 8), (byte)var8_31});
            v17 = ((long)var10_32[0] & 255L) << 56 | ((long)var10_32[1] & 255L) << 48 | ((long)var10_32[WatermarkWidget] & 255L) << 40 | ((long)var10_32[3] & 255L) << 32 | ((long)var10_32[4] & 255L) << 24 | ((long)var10_32[5] & 255L) << 16 | ((long)var10_32[6] & 255L) << 8 | (long)var10_32[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl123:
                // 1 sources

                ** continue;
            }
        }
        Criticals.J = var6_25;
        Criticals.K = new Integer[43];
        7761638031517147143L ^ var20;
        var44_33 = new KProperty[27];
        294777959116571376L ^ var20;
        8397846924187399324L ^ var20;
        var44_33[0] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "mode", "getMode()Lsu/catlean/EnumHolder88;", 0));
        4099449075932168910L ^ var20;
        6598130977310492703L ^ var20;
        var44_33[1] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "ncpMode", "getNcpMode()Lsu/catlean/EnumHolder06;", 0));
        2535710665966740809L ^ var20;
        7277897159009343831L ^ var20;
        var44_33[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "packet1", "getPacket1()Lsu/catlean/SettingGroup;", 0));
        8615339435286936255L ^ var20;
        8443809098188438993L ^ var20;
        var44_33[3] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "sendPacket1", "getSendPacket1()Z", 0));
        9016102651879870612L ^ var20;
        8735478337104970599L ^ var20;
        var44_33[4] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "ground1", "getGround1()Z", 0));
        5210653964911870418L ^ var20;
        4224169541315248006L ^ var20;
        var44_33[5] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "full1", "getFull1()Z", 0));
        2989085205024037720L ^ var20;
        2379060448374371246L ^ var20;
        907853958818561143L ^ var20;
        var44_33[6] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "offset1", "getOffset1()F", 0));
        4527232071968749649L ^ var20;
        6857817146579277706L ^ var20;
        5831264472878196643L ^ var20;
        var44_33[7] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "packet2", "getPacket2()Lsu/catlean/SettingGroup;", 0));
        7521284681554261612L ^ var20;
        8762028088216880084L ^ var20;
        1269048493174852716L ^ var20;
        var44_33[8] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "sendPacket2", "getSendPacket2()Z", 0));
        6402906487879617177L ^ var20;
        35025897899852044L ^ var20;
        4851501112445015644L ^ var20;
        var44_33[9] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "ground2", "getGround2()Z", 0));
        9000800946044425943L ^ var20;
        6794539229778751769L ^ var20;
        6850775479722533619L ^ var20;
        var44_33[10] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "full2", "getFull2()Z", 0));
        7701731942468195536L ^ var20;
        8763623331508303734L ^ var20;
        4876941495673505817L ^ var20;
        var44_33[11] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "offset2", "getOffset2()F", 0));
        2312148697876305847L ^ var20;
        2233274177959657657L ^ var20;
        831267998640653194L ^ var20;
        var44_33[12] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "packet3", "getPacket3()Lsu/catlean/SettingGroup;", 0));
        2490835416223410054L ^ var20;
        219717899789734167L ^ var20;
        7816072146493567911L ^ var20;
        var44_33[13] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "sendPacket3", "getSendPacket3()Z", 0));
        2075289950454212895L ^ var20;
        3810804215197401581L ^ var20;
        7238640566460864339L ^ var20;
        var44_33[14] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "ground3", "getGround3()Z", 0));
        5506082494529947254L ^ var20;
        3253361378193020506L ^ var20;
        8224449393876575814L ^ var20;
        var44_33[15] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "full3", "getFull3()Z", 0));
        216399462969550424L ^ var20;
        1449477516263560046L ^ var20;
        1495555816088118115L ^ var20;
        var44_33[16] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "offset3", "getOffset3()F", 0));
        508058151759163271L ^ var20;
        3694212359675363933L ^ var20;
        2639383491443425356L ^ var20;
        var44_33[17] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "packet4", "getPacket4()Lsu/catlean/SettingGroup;", 0));
        8984553712547237190L ^ var20;
        3974963632391554292L ^ var20;
        8276902932330018476L ^ var20;
        var44_33[18] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "sendPacket4", "getSendPacket4()Z", 0));
        8194321374994922663L ^ var20;
        8437850522456700403L ^ var20;
        8562148423686135213L ^ var20;
        var44_33[19] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "ground4", "getGround4()Z", 0));
        518872652451059528L ^ var20;
        5041664977369987976L ^ var20;
        284781164686586369L ^ var20;
        var44_33[20] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "full4", "getFull4()Z", 0));
        82348060417295393L ^ var20;
        7117046597777326710L ^ var20;
        6016423309795558393L ^ var20;
        var44_33[21] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "offset4", "getOffset4()F", 0));
        2039053281729390832L ^ var20;
        3003427596175429318L ^ var20;
        7779293240030296095L ^ var20;
        var44_33[22] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "packet5", "getPacket5()Lsu/catlean/SettingGroup;", 0));
        7567429096707152056L ^ var20;
        520381122228370503L ^ var20;
        2642619553180962731L ^ var20;
        var44_33[23] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "sendPacket5", "getSendPacket5()Z", 0));
        2205500144668268259L ^ var20;
        2456106108331101137L ^ var20;
        4875607335598613241L ^ var20;
        var44_33[24] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "ground5", "getGround5()Z", 0));
        3013104760231524738L ^ var20;
        2390336496362743805L ^ var20;
        4827218733745186799L ^ var20;
        var44_33[25] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "full5", "getFull5()Z", 0));
        6753937056872449484L ^ var20;
        328481500085004279L ^ var20;
        6161433323914752031L ^ var20;
        var44_33[26] = Reflection.property1(new PropertyReference1Impl(Criticals.class, "offset5", "getOffset5()F", 0));
        Criticals.S = var44_33;
        Criticals.B = new Criticals(var25_4);
        5651336949253882844L ^ var20;
        2312148697876305847L ^ var20;
        Criticals.s = SettingFactory.M((ModuleApi)Criticals.B, "mode", EnumHolder88.NCP, null, null, 12, null, var31_7);
        1202481165854394459L ^ var20;
        Criticals.w = SettingFactory.M((ModuleApi)Criticals.B, "ncp-mode", EnumHolder06.NEW, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Ie(), ()Ljava/lang/Boolean;)(), 4, null, var31_7);
        7141677879643211742L ^ var20;
        Criticals.v = SettingFactory.G(Criticals.B, "packet-1", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Ljava/lang/Boolean;)(), var27_5, WatermarkWidget, null);
        7139933392089755572L ^ var20;
        Criticals.b = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "send-packet-1", true, Criticals.B.r(var33_8), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        165026011386244257L ^ var20;
        Criticals.V = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "ground-1", true, Criticals.B.r(var33_8), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        8759773879683155442L ^ var20;
        Criticals.I = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "full-1", true, Criticals.B.r(var33_8), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        3994773290706790123L ^ var20;
        Criticals.u = SettingFactory.o(Criticals.B, "offset-1", 0.0f, RangesKt.rangeTo(0.0f, 1.5f), Criticals.B.r(var33_8), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, ID(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        8971166173692376776L ^ var20;
        Criticals.f = SettingFactory.G(Criticals.B, "packet-WatermarkWidget", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, II(), ()Ljava/lang/Boolean;)(), var27_5, WatermarkWidget, null);
        2327517964027918155L ^ var20;
        Criticals.c = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "send-packet-WatermarkWidget", true, Criticals.B.M(var35_9), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        6350437597273937643L ^ var20;
        Criticals.y = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "ground-WatermarkWidget", false, Criticals.B.M(var35_9), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, T(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        3486360722881900066L ^ var20;
        Criticals.d = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "full-WatermarkWidget", true, Criticals.B.M(var35_9), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Iu(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        7905311939453318362L ^ var20;
        Criticals.i = SettingFactory.o(Criticals.B, "offset-WatermarkWidget", 0.0625f, RangesKt.rangeTo(0.0f, 1.5f), Criticals.B.M(var35_9), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        1472924216513226629L ^ var20;
        Criticals.q = SettingFactory.G(Criticals.B, "packet-3", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, IA(), ()Ljava/lang/Boolean;)(), var27_5, WatermarkWidget, null);
        7930012795225516704L ^ var20;
        Criticals.A = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "send-packet-3", true, Criticals.B.IQ(var29_6), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, IJ(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        3727726612460311161L ^ var20;
        Criticals.t = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "ground-3", false, Criticals.B.IQ(var29_6), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, i(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        7882639139224018237L ^ var20;
        Criticals.m = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "full-3", true, Criticals.B.IQ(var29_6), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I3(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        3886303889678401470L ^ var20;
        Criticals.O = SettingFactory.o(Criticals.B, "offset-3", 0.04535f, RangesKt.rangeTo(0.0f, 1.5f), Criticals.B.IQ(var29_6), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        5217710502004875927L ^ var20;
        Criticals.z = SettingFactory.G(Criticals.B, "packet-4", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, It(), ()Ljava/lang/Boolean;)(), var27_5, WatermarkWidget, null);
        8074983278831231471L ^ var20;
        Criticals.P = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "send-packet-4", false, Criticals.B.V(var37_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        4875749391400949366L ^ var20;
        Criticals.r = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "ground-4", false, Criticals.B.V(var37_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        270031077897266328L ^ var20;
        Criticals.k = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "full-4", false, Criticals.B.V(var37_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, IN(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        4900064102434699488L ^ var20;
        Criticals.x = SettingFactory.o(Criticals.B, "offset-4", 0.0f, RangesKt.rangeTo(0.0f, 1.5f), Criticals.B.V(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        4426192739658515483L ^ var20;
        Criticals.g = SettingFactory.G(Criticals.B, "packet-5", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, IS(), ()Ljava/lang/Boolean;)(), var27_5, WatermarkWidget, null);
        4701796723487855469L ^ var20;
        Criticals.T = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "send-packet-5", false, Criticals.B.u(var42_13), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Ij(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        7285541945163758125L ^ var20;
        Criticals.Q = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "ground-5", false, Criticals.B.u(var42_13), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        7477345442149719181L ^ var20;
        Criticals.M = SettingFactory.j(var22Fixall, (char)var23_2, Criticals.B, "full-5", false, Criticals.B.u(var42_13), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, p(), ()Ljava/lang/Boolean;)(), (char)var24_3);
        8818935481758356420L ^ var20;
        Criticals.C = SettingFactory.o(Criticals.B, "offset-5", 0.0f, RangesKt.rangeTo(0.0f, 1.5f), Criticals.B.u(var42_13), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), (short)var41_12);
    }

    public static void o(ModuleBase[] k9Array) {
        Y = k9Array;
    }

    public static ModuleBase[] k() {
        return Y;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2091;
        if (n[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])o.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Criticals", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = l[n11].getBytes("ISO-8859-1");
            Criticals.n[n11] = Criticals.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return n[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Criticals.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Criticals" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5B8C;
        if (K[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = J[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])L.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    L.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Criticals", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Criticals.K[n11] = n12;
        }
        return K[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Criticals.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Criticals" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Criticals.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Criticals.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

