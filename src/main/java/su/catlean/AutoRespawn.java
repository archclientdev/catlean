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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder51;
import su.catlean.EnumHolder52;
import su.catlean.Dm2EBc;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.HDhNpc;
import su.catlean.LambdaFn37;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoRespawn
extends ModuleBase {
    @NotNull
    public static final AutoRespawn v;
    static final KProperty[] T;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final LambdaFn41 t;
    @NotNull
    private static final LambdaFn37 X;
    @NotNull
    private static final LambdaFn37 f;
    @NotNull
    private static final LambdaFn41 g;
    private static boolean c;
    private static int B;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map m;

    private AutoRespawn(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1F3F8B85FF0AL;
        long cfr_ignored_0 = 0x723D6795F98ABF17L ^ l10;
        super(l11, "auto-respawn", CategoryRegistry.e(), null, 4, null);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x24E8949199F5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, T[0], (short)n11, n12);
    }

    private final EnumHolder52 t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4B4CE6CCDB2DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder52)((Object)t.k((short)n10, this, T[1], (short)n11, n12));
    }

    private final String J(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x47C737872E1BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)X.k((short)n10, this, T[WatermarkWidget], (short)n11, n12);
    }

    private final String P(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x5F06202B8EA7L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (String)f.k((short)n12, this, T[3], (short)n13, n14);
    }

    private final EnumHolder51 V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x24C4E5A9721BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder51)((Object)g.k((short)n10, this, T[4], (short)n11, n12));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void D(PlayerUpdateEvent var1Fixall) {
        block21: {
            block19: {
                block23: {
                    block22: {
                        block20: {
                            EnumHolder135 = var2_2 = AutoRespawn.b ^ 97490894487348L;
                            var4_3 = EnumHolder135 ^ 53877374371996L;
                            var6_4 = EnumHolder135 ^ 8717091601794L;
                            Proxy = EnumHolder135 ^ 41227690478929L;
                            var8_5 = (int)(Proxy >>> 48);
                            var9_6 = (int)(Proxy << 16 >>> 48);
                            var10_7 = (int)(Proxy << 32 >>> 32);
                            ShaderManager = EnumHolder135 ^ 112511332395364L;
                            var11_8 = (int)(ShaderManager >>> 32);
                            var12_9 = (int)(ShaderManager << 32 >>> 48);
                            var13_10 = (int)(ShaderManager << 48 >>> 48);
                            var14_11 = EnumHolder135 ^ 86440893349874L;
                            var16_12 = EnumHolder135 ^ 86528147919900L;
                            var18_13 = ReflectionInterop.a("A", (long)-77519735255909986L, (long)var2_2);
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                Internal36 = Mc.H((short)((short)var8_5), (short)((short)var9_6), (int)var10_7).currentScreen instanceof DeathScreen;
                                                if (var18_13 != null) break block19;
                                                if (Internal36) {
                                                }
                                                ** GOTO lbl102
                                            }
                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            EnumHolder136 = AutoRespawn.c;
                                            if (var18_13 != null) break block20;
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (!EnumHolder136) break block21;
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ++AutoRespawn.B;
                                    RenderUtil08 = this;
                                    if (var18_13 != null) break block22;
                                }
                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                EnumHolder136 = RenderUtil08.Y(var16_12);
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            if (EnumHolder136) {
                                7917095225385205703L ^ var2_2;
                                2484464344835504154L ^ var2_2;
                                8762803760703796404L ^ var2_2;
                                ItemUtil07.F(this, var11_8, var12_9, ItemUtil07.r(this, "respawn-message", new Object[0], false, 4, var4_3, null) + " X: " + (int)Mc.f(var6_4).getX() + " Z: " + (int)Mc.f(var6_4).getZ(), false, WatermarkWidget, null, var13_10);
                            }
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                        try {
                            Mc.f(var6_4).requestRespawn();
                            Mc.H((short)var8_5, (short)var9_6, var10_7).setScreen(null);
                            if (var18_13 != null) break block23;
                            RenderUtil08 = this;
                        }
                        catch (NoWhenBranchMatchedException v12) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (RenderUtil08.V(var14_11) == EnumHolder51.DELAYED) {
                        var19_14 = HDhNpc.Z;
                        8860257157637322322L ^ var2_2;
                        var20_15 = 1000;
                        var21_16 = false;
                        var19_14.d().execute(new Dm2EBc(var20_15));
                    }
                    AutoRespawn.c = false;
                }
                try {
                    if (var18_13 == null) break block21;
lbl102:
                    // WatermarkWidget sources

                    Internal36 = true;
                }
                catch (NoWhenBranchMatchedException v13) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            AutoRespawn.c = Internal36;
        }
    }

    @Flow
    private final void Q(ReceivePacket receivePacket) {
        block21: {
            MinecraftClient minecraftClient;
            CallSite callSite;
            long l10;
            long l11;
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            int n15;
            long l12;
            block22: {
                long l13 = l12 = b ^ 0x7374E160FE1L;
                long l14 = l13 ^ 0x386BD994C8E2L;
                n15 = (int)(l14 >>> 48);
                n14 = (int)(l14 << 16 >>> 32);
                n13 = (int)(l14 << 48 >>> 48);
                long l15 = l13 ^ 0x732FE15AC21FL;
                n12 = (int)(l15 >>> 48);
                n11 = (int)(l15 << 16 >>> 32);
                n10 = (int)(l15 << 48 >>> 48);
                l11 = l13 ^ 0x58700B118D57L;
                long l16 = l13 ^ 0x7AE281ECFD84L;
                int n16 = (int)(l16 >>> 48);
                int n17 = (int)(l16 << 16 >>> 48);
                int n18 = (int)(l16 << 32 >>> 32);
                l10 = l13 ^ 0x110386898F27L;
                callSite = ReflectionInterop.a("A", (long)-8198302106364851893L, (long)l12);
                try {
                    try {
                        try {
                            if (!(receivePacket.getPacket() instanceof EntityStatusS2CPacket)) break block21;
                            minecraftClient = Mc.H((short)n16, (short)n17, n18);
                            if (callSite != null) break block22;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (minecraftClient.player == null) break block21;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    minecraftClient = Mc.H((short)n16, (short)n17, n18);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (minecraftClient.world != null) {
                AutoRespawn yr2;
                block25: {
                    byte by2;
                    block23: {
                        Packet<?> packet = receivePacket.getPacket();
                        long cfr_ignored_0 = 0x15075C50A6440D16L ^ l12;
                        Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ClientboundEntityEventPacket");
                        EntityStatusS2CPacket entityStatusS2CPacket = (EntityStatusS2CPacket)packet;
                        try {
                            block24: {
                                try {
                                    try {
                                        try {
                                            by2 = entityStatusS2CPacket.getStatus();
                                            if (callSite != null) break block23;
                                            if (by2 == 3) break block24;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        by2 = entityStatusS2CPacket.getStatus();
                                        if (callSite != null) break block23;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    long cfr_ignoredFixall = 0x11F6DC71BF4DAC82L ^ l12;
                                    if (by2 != 60) break block21;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            by2 = (byte)(Intrinsics.areEqual(entityStatusS2CPacket.getEntity((World)Mc.i((char)n15, n14, (short)n13)), Mc.f(l11)) ? 1 : 0);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (by2 == 0) break block21;
                                yr2 = this;
                                if (callSite != null) break block25;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (yr2.V(l10) != EnumHolder51.INSTANT) break block21;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        yr2 = this;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                yr2.f((char)n12, n11, (char)n10);
            }
        }
    }

    /*
     * Exception decompiling
     */
    public final void f(char var1Fixall, int var2_2, char var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 7[SWITCH]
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

    private static final boolean r() {
        boolean bl2;
        long l10 = b ^ 0x77267D42E59FL;
        long l11 = l10 ^ 0xE9AB6B8CC6FL;
        try {
            bl2 = v.t(l11) == EnumHolder52.KIT;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean M() {
        boolean bl2;
        long l10 = b ^ 0x578E4EADBE94L;
        long l11 = l10 ^ 0x2E3285579764L;
        try {
            bl2 = v.t(l11) == EnumHolder52.CUSTOM;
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
                        AutoRespawn.b = KeyCombiner.a(-6005061779639789836L, 7331793704593831478L, MethodHandles.lookup().lookupClass()).a(108212953859072L);
                        EnumHolder135 = var20 = AutoRespawn.b ^ 14935434032505L;
                        var22Fixall = EnumHolder135 ^ 75270622515471L;
                        var24_2 = EnumHolder135 ^ 104284320207510L;
                        var26_3 = EnumHolder135 ^ 136618028297743L;
                        var28_4 = EnumHolder135 ^ 119754092926309L;
                        AutoRespawn.i = new HashMap<K, V>(13);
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
                        var18_7 = new String[25];
                        var16_8 = 0;
                        var15_9 = "\u008ej\u0080%\u00e7/\u009dK2\u00bd\u00bf\u00ec~\u001e\u0082h\u00d6[a\u001f*\u008f\u00dbq\u00f5#(_9\u00e6\u0082\u00b1\u0010\u00cc/\u00e70\u0086\u00d7a:\u00b7\u00d2\u009f\u00d2\u0094\u00b0\u00bd\u00ab8G\u00a2\u00b4-\u00a6c\u00a8\u0014Qv).%@\u00b2\u00efao\u00fcLI\u0011*G\u00b5.E\u00d9\u00f4\u0014\u00f3\u00d7\u00bf\u00a5ED\u00c4\u00e6\u00f9\u0015\u001fc\u00ee\u00ccS\u0002\u00a9\nn\u00c0*\u0082'\u00fdC\u00d3 \r`e\u00bd\u00d5\u00eb\u00bd\u00f1\u0084\u00f3\u0084\u00b8\u00a0\u00f9\u00f8\u00b6\u009c=\u00ac\u00bc\u00a3\u00be\u00ce\u001d1\u00ad\u00a7\u0012 k\n!\u0018\u0015W-\u00ac\u0091\u008d\u007f\u0096\u00d8gb\u0099\u00fb\u00f9\u000e\u00c6\u00d2Ia\u00adVj\u00d1\u00f2 r\u000bF)\u001e\u0012e\u00bd\u0016\u00e8\u00bd\u0080\u00edy\u00bfU\u00fa~\u0007\u00dfN\u00b0+\u00f9\u00d6(u\u0086A\u0014\u00d5I U\u00cf\u009e\u00f6\u00be\u00f3\u00db\u008c\u00ee\u00eb\u0010S\u00aa\u00a9\bxpiqi}\u0010m(dU\u0093\u00af\u00bf\u007fP_\u0010\u00dea\u0005\u00b50\u00fd\u00bf\u0018\u0089Y\u007f\u00dc?\u00f3\u00e4/\u0010\u00c8\u00b4MJ\u001d\u00b5u'\u000b\u000bP\u00db\u0085\u008b\u00c7c\u0010\u00cd\u0094'\u0099\u00abM\u00f8\u000fDD\u00e6\u00a9*\u00e1\u00f0\u00b0\u0010\u00bd\u00cc\u00e68\u00c4\u00b3\u0014\u00f4\u0085P\u001bVV\u001c\u00f0\u00878?R\u00df\u00d6\u0083\u00c7%\u001c\u00c2\u00e0\u00c4\u00a0\u00e7/\u00f9\u001cl\u00bc\u008b\u00e31AJ\u00c9=N\u00da\u0092[i\u0094\u00f7\u001d\u00c4\u00d5uZ\u00db|\u0012\u00d6\u00d6\u009a\u00ec\u008b\u00f6\u00a1LEP:\u00f3;\u0092\u00ca\u00ec\u00a8\u001bZ\u0094E\u0090\u00e9\u000f\u00a5b6\u00e7\u00a4h\t\f\u00d0v\u00b37\u001c\u0092\u0088@*\u0099\u00c1\u00bf\u00e3%\u0011H=\u0015UZu\u00d1\u00b7^EcExploit!p\u0099u\u0084|\u00ef\u00c4\u00a8\u009fmS\u008e\u00c2\u009e(\u009e\u00b1\u00b9\u00eeJ\u0082\u0089\u00a9@g\u00bb\u00f6\u0014\u00ef>4\u0083:\u0013^\u00ab\u0092\u00f0\u00f0\u00ec\u00ac\u00aa>\u00c6HJ\u0013\u00b2<\u000f\u0088\u00e3\u00e9\u0090\u008f\u0084\u00f1\u00ddU\u0003\u00aa\t\u008eSV\u00cd)\u00df\u00cf\u0017\u00e3\u00b2\u00a7\u00d2\u00b7\u00c8\u000b=\u0084\u00bb\u00ae\u00b0$)+>B_\u00b8\u00d9F\u008e\u00ea\u00d9\u00e5\u001d\u00ec=]\u0096\u0091\u0015\u00a7e\u0099Bef\u00caF\u00e78\u00fd\u008b\u00b7l\u00dc\u00e6\u008d\u00a3\u00a0\u00d4\u00e5\u0014\u009cP |\u00a3\u00da\u00e1x/8\u008d\u00d5\u00c9o\u00a6\u00f1O\u00ec\u00bb\u0084N\u00f6\u009d\u001d\u009ey\u00ee\u00f1\u0096\\\u0094\u00d2\u00a9\u00b7M\u0010\u00e2\u0089\u00f5`\\\u0081TB\u000f\u00e2P\u007f\u00ca`\u00dd\u00cc\u0010\u00c8}/\u0093D/\u009e8\\W\u00cc\u0004\u00e2\u00da#q\u0010\u00e3(\u00d7\u00b3\u009c\u00d5\u009d\u00d2o\u00c3\u001b_)-\u0005]\u0018MJ\u0012[\u00ea%\u00bf\\\u00e3(\u000f\u00b2\u0084Ywh\u0017\u00f4J\u00f2J\u0090N!\u0018\u009c\u00faA\u008e\u00882\u00f8S\f\u00bfu\u009a9\u008fK\u00af\u00c0\u00b6C]\u0011\u00b9\u0088\u00a8@\u0019p$s\u00ef\u00d6\u009fQb\u0085\u00bd_\u00c4\u00e1\u00f0\nnTeH\u0080B\u00b3?\u00fb\u001a\u001f;*xq<:\u00e8s\u008d\u008a\u0000\u00cf\u0011\u00b2\u00cc\u00b3>\u00e5\u00f1/l\u00b4\u00d9\u00a0\u00cbQ%\u00b8t!\u0015\u0094\u0095\u000bC\u00d8\u0098(\u00b6+\u00bf\u00ddK\u008b\u0016\u00bbE\u00e8\u00e6\u00b1\u00d0@\u00d0\u00fb\u0089\u0084\u00f6\u001e\u0017\u00b19\u00a4@=rb\u00b6\u00f9\u00eaM\u0084\u00a2\u009e\u00ca\u008f\u009b\u0002\u0084\u0010\u00ed\u00a6\u001dU\u00ab]\u00d3\u00c2\u00a8\u00c7R\u00de_N\u00b4@ \u00cch\u0099~\u0010\u001a\u00bf\u00b2`\u00a1\u0006\u00d2@6\u00b5\u00821FY\u00ccM\u00c4\u00b6\t\b\u00bb\u009f\u00c0\u00c7\u00f3\u0086J";
                        var17_10 = "\u008ej\u0080%\u00e7/\u009dK2\u00bd\u00bf\u00ec~\u001e\u0082h\u00d6[a\u001f*\u008f\u00dbq\u00f5#(_9\u00e6\u0082\u00b1\u0010\u00cc/\u00e70\u0086\u00d7a:\u00b7\u00d2\u009f\u00d2\u0094\u00b0\u00bd\u00ab8G\u00a2\u00b4-\u00a6c\u00a8\u0014Qv).%@\u00b2\u00efao\u00fcLI\u0011*G\u00b5.E\u00d9\u00f4\u0014\u00f3\u00d7\u00bf\u00a5ED\u00c4\u00e6\u00f9\u0015\u001fc\u00ee\u00ccS\u0002\u00a9\nn\u00c0*\u0082'\u00fdC\u00d3 \r`e\u00bd\u00d5\u00eb\u00bd\u00f1\u0084\u00f3\u0084\u00b8\u00a0\u00f9\u00f8\u00b6\u009c=\u00ac\u00bc\u00a3\u00be\u00ce\u001d1\u00ad\u00a7\u0012 k\n!\u0018\u0015W-\u00ac\u0091\u008d\u007f\u0096\u00d8gb\u0099\u00fb\u00f9\u000e\u00c6\u00d2Ia\u00adVj\u00d1\u00f2 r\u000bF)\u001e\u0012e\u00bd\u0016\u00e8\u00bd\u0080\u00edy\u00bfU\u00fa~\u0007\u00dfN\u00b0+\u00f9\u00d6(u\u0086A\u0014\u00d5I U\u00cf\u009e\u00f6\u00be\u00f3\u00db\u008c\u00ee\u00eb\u0010S\u00aa\u00a9\bxpiqi}\u0010m(dU\u0093\u00af\u00bf\u007fP_\u0010\u00dea\u0005\u00b50\u00fd\u00bf\u0018\u0089Y\u007f\u00dc?\u00f3\u00e4/\u0010\u00c8\u00b4MJ\u001d\u00b5u'\u000b\u000bP\u00db\u0085\u008b\u00c7c\u0010\u00cd\u0094'\u0099\u00abM\u00f8\u000fDD\u00e6\u00a9*\u00e1\u00f0\u00b0\u0010\u00bd\u00cc\u00e68\u00c4\u00b3\u0014\u00f4\u0085P\u001bVV\u001c\u00f0\u00878?R\u00df\u00d6\u0083\u00c7%\u001c\u00c2\u00e0\u00c4\u00a0\u00e7/\u00f9\u001cl\u00bc\u008b\u00e31AJ\u00c9=N\u00da\u0092[i\u0094\u00f7\u001d\u00c4\u00d5uZ\u00db|\u0012\u00d6\u00d6\u009a\u00ec\u008b\u00f6\u00a1LEP:\u00f3;\u0092\u00ca\u00ec\u00a8\u001bZ\u0094E\u0090\u00e9\u000f\u00a5b6\u00e7\u00a4h\t\f\u00d0v\u00b37\u001c\u0092\u0088@*\u0099\u00c1\u00bf\u00e3%\u0011H=\u0015UZu\u00d1\u00b7^EcExploit!p\u0099u\u0084|\u00ef\u00c4\u00a8\u009fmS\u008e\u00c2\u009e(\u009e\u00b1\u00b9\u00eeJ\u0082\u0089\u00a9@g\u00bb\u00f6\u0014\u00ef>4\u0083:\u0013^\u00ab\u0092\u00f0\u00f0\u00ec\u00ac\u00aa>\u00c6HJ\u0013\u00b2<\u000f\u0088\u00e3\u00e9\u0090\u008f\u0084\u00f1\u00ddU\u0003\u00aa\t\u008eSV\u00cd)\u00df\u00cf\u0017\u00e3\u00b2\u00a7\u00d2\u00b7\u00c8\u000b=\u0084\u00bb\u00ae\u00b0$)+>B_\u00b8\u00d9F\u008e\u00ea\u00d9\u00e5\u001d\u00ec=]\u0096\u0091\u0015\u00a7e\u0099Bef\u00caF\u00e78\u00fd\u008b\u00b7l\u00dc\u00e6\u008d\u00a3\u00a0\u00d4\u00e5\u0014\u009cP |\u00a3\u00da\u00e1x/8\u008d\u00d5\u00c9o\u00a6\u00f1O\u00ec\u00bb\u0084N\u00f6\u009d\u001d\u009ey\u00ee\u00f1\u0096\\\u0094\u00d2\u00a9\u00b7M\u0010\u00e2\u0089\u00f5`\\\u0081TB\u000f\u00e2P\u007f\u00ca`\u00dd\u00cc\u0010\u00c8}/\u0093D/\u009e8\\W\u00cc\u0004\u00e2\u00da#q\u0010\u00e3(\u00d7\u00b3\u009c\u00d5\u009d\u00d2o\u00c3\u001b_)-\u0005]\u0018MJ\u0012[\u00ea%\u00bf\\\u00e3(\u000f\u00b2\u0084Ywh\u0017\u00f4J\u00f2J\u0090N!\u0018\u009c\u00faA\u008e\u00882\u00f8S\f\u00bfu\u009a9\u008fK\u00af\u00c0\u00b6C]\u0011\u00b9\u0088\u00a8@\u0019p$s\u00ef\u00d6\u009fQb\u0085\u00bd_\u00c4\u00e1\u00f0\nnTeH\u0080B\u00b3?\u00fb\u001a\u001f;*xq<:\u00e8s\u008d\u008a\u0000\u00cf\u0011\u00b2\u00cc\u00b3>\u00e5\u00f1/l\u00b4\u00d9\u00a0\u00cbQ%\u00b8t!\u0015\u0094\u0095\u000bC\u00d8\u0098(\u00b6+\u00bf\u00ddK\u008b\u0016\u00bbE\u00e8\u00e6\u00b1\u00d0@\u00d0\u00fb\u0089\u0084\u00f6\u001e\u0017\u00b19\u00a4@=rb\u00b6\u00f9\u00eaM\u0084\u00a2\u009e\u00ca\u008f\u009b\u0002\u0084\u0010\u00ed\u00a6\u001dU\u00ab]\u00d3\u00c2\u00a8\u00c7R\u00de_N\u00b4@ \u00cch\u0099~\u0010\u001a\u00bf\u00b2`\u00a1\u0006\u00d2@6\u00b5\u00821FY\u00ccM\u00c4\u00b6\t\b\u00bb\u009f\u00c0\u00c7\u00f3\u0086J".length();
                        var14_11 = 32;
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
                            var18_7[var16_8++] = AutoRespawn.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u0011\u00abE\u00f2\u00ab\u00a5\u00bau/\u00fbmGEl\u0016\u00fd@5f;\u00e1\u0004*\u00d4P\u0088\u00bc\n!\u009b\u00b9\u00ae!\u00c2\u0010\u001f;w\u00ad\u0090\u00bd\"\u00e5\u00b6\u00fb\u00c0Z\u00c5\u0096?\u0085\u0082p\u0083\u0097G\u00cd\u00fa\u00aa\u0016\u00fa\u00fb\u00cf\u00e9\u00bb\u0097\u0005\u00cd\u008c\u00ea\u009365\t\\)\u00b4w4>t";
                            var17_10 = "\u0011\u00abE\u00f2\u00ab\u00a5\u00bau/\u00fbmGEl\u0016\u00fd@5f;\u00e1\u0004*\u00d4P\u0088\u00bc\n!\u009b\u00b9\u00ae!\u00c2\u0010\u001f;w\u00ad\u0090\u00bd\"\u00e5\u00b6\u00fb\u00c0Z\u00c5\u0096?\u0085\u0082p\u0083\u0097G\u00cd\u00fa\u00aa\u0016\u00fa\u00fb\u00cf\u00e9\u00bb\u0097\u0005\u00cd\u008c\u00ea\u009365\t\\)\u00b4w4>t".length();
                            var14_11 = 16;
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
                            var18_7[var16_8++] = AutoRespawn.b(var19_13).intern();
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
                AutoRespawn.d = var18_7;
                AutoRespawn.e = new String[25];
                AutoRespawn.m = new HashMap<K, V>(13);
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
                var6_16 = new long[4];
                var3_17 = 0;
                var4_18 = "\u00f6\u001c\u001a\"\u0017,\u00a7|\u00920\u007fp\u0091E\u00fd\u00d9";
                var5_19 = "\u00f6\u001c\u001a\"\u0017,\u00a7|\u00920\u007fp\u0091E\u00fd\u00d9".length();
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
                    var4_18 = "\u00b1iA-\u00ff\u001f\u00b2\u0088\u00e6\u00e1OU\f9\u00b8\u00db";
                    var5_19 = "\u00b1iA-\u00ff\u001f\u00b2\u0088\u00e6\u00e1OU\f9\u00b8\u00db".length();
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
        AutoRespawn.k = var6_16;
        AutoRespawn.l = new Integer[4];
        var30_24 = new KProperty[5];
        8927437671499625121L ^ var20;
        4721124465757067137L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(AutoRespawn.class, "deathCoords", "getDeathCoords()Z", 0));
        1087508240734540421L ^ var20;
        6291781545052306769L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(AutoRespawn.class, "deathCommand", "getDeathCommand()Lsu/catlean/EnumHolder52;", 0));
        4493640111712771962L ^ var20;
        6498500040693859638L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoRespawn.class, "kit", "getKit()Ljava/lang/String;", 0));
        2318624008532806709L ^ var20;
        4775799913841148423L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(AutoRespawn.class, "command", "getCommand()Ljava/lang/String;", 0));
        8280397969217624020L ^ var20;
        4587430648089905893L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(AutoRespawn.class, "commandTiming", "getCommandTiming()Lsu/catlean/EnumHolder51;", 0));
        AutoRespawn.T = var30_24;
        AutoRespawn.v = new AutoRespawn(var22Fixall);
        4205721928578063583L ^ var20;
        1688175304511523052L ^ var20;
        AutoRespawn.w = SettingFactory.R(AutoRespawn.v, "death-coords", true, null, null, 12, var28_4, null);
        7302235146733811293L ^ var20;
        6415160662952715038L ^ var20;
        AutoRespawn.t = SettingFactory.M((ModuleApi)AutoRespawn.v, "death-command", EnumHolder52.KIT, null, null, 12, null, var24_2);
        1791905807386136531L ^ var20;
        3560801704260468462L ^ var20;
        AutoRespawn.X = SettingFactory.P(AutoRespawn.v, "kit-name", var26_3, "kitname", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 4, null);
        225517622322883787L ^ var20;
        4393555356618774222L ^ var20;
        AutoRespawn.f = SettingFactory.P(AutoRespawn.v, "command", var26_3, "/ebal", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), 4, null);
        3371517599053869693L ^ var20;
        6415160662952715038L ^ var20;
        AutoRespawn.g = SettingFactory.M((ModuleApi)AutoRespawn.v, "command-timing", EnumHolder51.DELAYED, null, null, 12, null, var24_2);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E54;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/AutoRespawn", exception);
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
            AutoRespawn.e[n11] = AutoRespawn.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoRespawn.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoRespawn" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2CC6;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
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
                throw new RuntimeException("su/catlean/AutoRespawn", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoRespawn.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoRespawn.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoRespawn" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoRespawn.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoRespawn.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

