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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder59;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Flight
extends ModuleBase {
    @NotNull
    public static final Flight v;
    static final KProperty[] g;
    @NotNull
    private static final LambdaFn41 K;
    @NotNull
    private static final LambdaFn33 s;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final BooleanSetting I;
    @Nullable
    private static Vec3d i;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] l;
    private static final Map m;

    private Flight(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x511C8C545DE3L;
        long cfr_ignored_0 = 0x43153DE6A4437063L ^ l10;
        super(l11, "flight", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder59 L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x628134A4CCD5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder59)((Object)K.k((short)n10, this, g[0], (short)n11, n12));
    }

    private final float T(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x22E806344043L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)s.k((short)n10, this, g[1], (short)n11, n12)).floatValue();
    }

    private final float K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5973C09AC1B7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, g[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final boolean U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7E298CC7DC18L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, g[3], (short)n11, n12);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void G(PreSyncEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 17[SWITCH]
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
    public final void v(@NotNull PlayerUpdateEvent event) {
        CallSite callSite;
        long l10;
        block21: {
            double d10;
            double d11;
            ClientPlayerEntity clientPlayerEntity;
            double[] dArray;
            block25: {
                boolean bl2;
                long l11;
                block23: {
                    int n10;
                    int n11;
                    int n12;
                    block24: {
                        MovementEngine i42;
                        long l12;
                        long l13;
                        long l14;
                        block22: {
                            EnumHolder59 gu2;
                            EnumHolder59 gu3;
                            block19: {
                                long l15;
                                block20: {
                                    long l16 = l10 = b ^ 0x149F889E3C1AL;
                                    l14 = l16 ^ 0x3F6C3A1C99EL;
                                    l15 = l16 ^ 0x44EE910C0212L;
                                    l13 = l16 ^ 0x487A39C8E84L;
                                    l11 = l16 ^ 0x7F1C65320F70L;
                                    long l17 = l16 ^ 0x2164495CB94DL;
                                    n12 = (int)(l17 >>> 48);
                                    n11 = (int)(l17 << 16 >>> 48);
                                    n10 = (int)(l17 << 32 >>> 32);
                                    l12 = l16 ^ 0x19FCD7273432L;
                                    CallSite callSite2 = ReflectionInterop.a("A", (long)-3829601204723651871L, (long)l10);
                                    long cfr_ignored_0 = 0x727EB97F54D45F99L ^ l10;
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    callSite = callSite2;
                                    try {
                                        try {
                                            gu3 = this.L(l15);
                                            gu2 = EnumHolder59.Creative;
                                            if (callSite != null) break block19;
                                            if (gu3 != gu2) break block20;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        Mc.f((long)l14).getAbilities().flying = true;
                                        Mc.f(l14).getAbilities().setFlySpeed(this.T(l13) / 10.0f);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                gu3 = this.L(l15);
                                gu2 = EnumHolder59.MATRIX_JUMP;
                            }
                            try {
                                try {
                                    try {
                                        if (gu3 != gu2) break block21;
                                        i42 = MovementEngine.v;
                                        if (callSite != null) break block22;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!(i42.s() > 0.0)) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                i42 = MovementEngine.v;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        long cfr_ignoredFixall = 0x154DBCA31AEF923CL ^ l10;
                        dArray = MovementEngine.H(i42, this.T(l13), false, 0.0f, 0.0f, 0.0f, 30, l12, null);
                        boolean bl3 = false;
                        try {
                            try {
                                clientPlayerEntity = Mc.f(l14);
                                d11 = dArray[0];
                                bl2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey.isPressed();
                                if (callSite != null) break block23;
                                if (!bl2) break block24;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            d10 = ReflectionUtil155.K(l11);
                            break block25;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.sneakKey.isPressed();
                }
                try {
                    d10 = bl2 ? -((double)ReflectionUtil155.K(l11)) : 0.0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity.setVelocity(d11, d10, dArray[1]);
        }
        try {
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-3839044506892629757L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void l(ReceivePacket receivePacket) {
        block4: {
            long l10;
            long l11 = l10 = b ^ 0x17E3845E7C76L;
            long l12 = l11 ^ 0x8ACF6189F2L;
            long l13 = l11 ^ 0x47929DCC427EL;
            try {
                try {
                    if (this.L(l13) != EnumHolder59.MATRIX_JUMP || !(receivePacket.getPacket() instanceof PlayerPositionLookS2CPacket)) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                i = Mc.f(l12).getVelocity();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void u(SendPacket sendPacket) {
        block6: {
            long l10;
            long l11 = l10 = b ^ 0x7BC26083552FL;
            long l12 = l11 ^ 0x46AF29A475EDL;
            int n10 = (int)(l12 >>> 32);
            int n11 = (int)(l12 << 32 >>> 40);
            int n12 = (int)(l12 << 56 >>> 56);
            long l13 = l11 ^ 0x6CAB2BBCA0ABL;
            long l14 = l11 ^ 0x2BB379116B27L;
            try {
                try {
                    try {
                        if (this.L(l14) != EnumHolder59.MATRIX_JUMP || !(sendPacket.getPacket() instanceof PlayerMoveC2SPacket.Full)) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    if (i == null) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                ClientPlayerEntity clientPlayerEntity = Mc.f(l13);
                Vec3d vec3d = i;
                Intrinsics.checkNotNull(vec3d);
                double d10 = vec3d.x;
                Vec3d vec3d2 = i;
                Intrinsics.checkNotNull(vec3d2);
                double d11 = vec3d2.y;
                Vec3d vec3d3 = i;
                Intrinsics.checkNotNull(vec3d3);
                clientPlayerEntity.setVelocity(d10, d11, vec3d3.z);
                this.l(n10, n11, (byte)n12);
                i = null;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    public final void Q(@NotNull MoveEvent event) {
        long l10;
        long l11 = l10 = b ^ 0x73970DAA40EBL;
        long l12 = l11 ^ 0x64FE4695B56FL;
        long l13 = l11 ^ 0x23E614387EE3L;
        long l14 = l11 ^ 0x7EF4521348C3L;
        long cfr_ignored_0 = 0x2FBFF13B90FC011DL ^ l10;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.L(l13) == EnumHolder59.GRIM_GLIDE) {
            long cfr_ignoredFixall = 0x389C491773688BFFL ^ l10;
            double[] dArray = MovementEngine.H(MovementEngine.v, 0.3f, false, 1.0f, 0.0f, 0.0f, 16, l14, null);
            event.cancel();
            event.setY(-0.03);
            event.setX(dArray[0]);
            event.setZ(dArray[1]);
            Mc.f(l12).setVelocity(event.getX(), -0.03, event.getZ());
        }
    }

    @Override
    public void a(long l10) {
        long l11 = l10 ^ 0xEF0A5DD38BAL;
        Mc.f((long)l11).getAbilities().flying = false;
        CallSite callSite = ReflectionInterop.a("A", (long)4323043295207168965L, (long)l10);
        try {
            Mc.f(l11).getAbilities().setFlySpeed(0.05f);
            if (ReflectionInterop.a("A", (long)4280538564550737421L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)4306527005685495145L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private static final boolean I() {
        EnumHolder59 gu2;
        EnumHolder59 gu3;
        block6: {
            long l10 = b ^ 0x5694B22C5819L;
            long l11 = l10 ^ 0x6E5ABBE6611L;
            CallSite callSite = ReflectionInterop.a("A", (long)-5847422783201767710L, (long)l10);
            try {
                try {
                    gu3 = v.L(l11);
                    gu2 = EnumHolder59.Creative;
                    if (callSite != null) break block6;
                    if (gu3 == gu2) return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                gu3 = v.L(l11);
                gu2 = EnumHolder59.Vanilla;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (gu3 != gu2) return false;
            return true;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Flight.b = KeyCombiner.a(-8897977156870696248L, 6377028123929172172L, MethodHandles.lookup().lookupClass()).a(221595138415729L);
                        EnumHolder135 = var20 = Flight.b ^ 75445380247488L;
                        var22Fixall = EnumHolder135 ^ 105544690925341L;
                        var24_2 = EnumHolder135 ^ 63561647817977L;
                        var26_3 = EnumHolder135 ^ 74074685286751L;
                        var28_4 = EnumHolder135 ^ 120726971005166L;
                        Flight.e = new HashMap<K, V>(13);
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
                        var18_7 = new String[15];
                        var16_8 = 0;
                        var15_9 = "\u00d8K\u0085:xtP\u0016e\u000eEP\u00d2\u009f\u00f8\u00ee\u0018\u00fd\u008e\u00f4\u00ea\u00c9\u00d7\u0088\b\u00ae\u00deg\u0094mJ\u000b\u00fc\u00eaKd\u00de\u00a8\u00f5k\u00ca\u00105\u00d3\u00aa\u00a1\u0097\u0090\b\u00fb\u0092\u00beu\u00a8\u00c0c'\u00dc0\u00cdk\u001d\u00f1\u00c5\u00c2\u00d9\u00b6\u00c3\u008eH\u00971\u00a3\u00a8??\u00d7\u0003\u00ef\u0094i\u00c6\u00dbZh=/{\u0012\u008b9\u009a1\u008b\u0000\u009eIi\u001d\u0092\u008d\u00ca/`\u0091\u00d5\u00fb\u0010N\u001d\u00eb\t\u0095I\u00a6\u00a8Ek\u00c9\u00d6\u00ce\u00d7X\u009a\u0010\u008e\u0093\u007fn@\u009c\u00ec\n\\\u0097\t|\u00a0C\u0084\u0000\u0010UV/Qj\u00c1\u001d6\u00dd\u00ea\u001f\u000e\u00d2.|\u0091\u0018\u00156\u001e\u00e03?;Zb\u00eb\u0093X\u00d5%\u00e1p\u00bf\u00a7\u00fcF\u00c0d\u00c3\u00c9\u0010\u0090\u00e8\u00e2\u00dd\u000f\u0000\u00b9{4A6w\u0081\r\u00fe0 \u00fa\u0090\u0085\u00f3\u00c0\u0006QO/\u000e[\u00db\u0011~\\\u0085\u0085\u007f\u00f3\u009d*B\u000e\u00f0a\u00bf\u0089\u00e84\u008f\u00efd\u0010S\u0096\f8\u00ea;nqu*\u0093\u0086\u0093fz\u00bd \u00e8%gId\u00128\rB\u00e9\u00a05\u00db?8F\u00c9%Z\u007f\u00f7\u00105I\u00car2nG$e\u00bd\u0018\"\u0007$\u00f6i\u00f4\u00dcw\u00fbo\u0003\u0093e\u00bf\u00ebX\u009e\u00df\u00be\b\u00e54 \u00a6";
                        var17_10 = "\u00d8K\u0085:xtP\u0016e\u000eEP\u00d2\u009f\u00f8\u00ee\u0018\u00fd\u008e\u00f4\u00ea\u00c9\u00d7\u0088\b\u00ae\u00deg\u0094mJ\u000b\u00fc\u00eaKd\u00de\u00a8\u00f5k\u00ca\u00105\u00d3\u00aa\u00a1\u0097\u0090\b\u00fb\u0092\u00beu\u00a8\u00c0c'\u00dc0\u00cdk\u001d\u00f1\u00c5\u00c2\u00d9\u00b6\u00c3\u008eH\u00971\u00a3\u00a8??\u00d7\u0003\u00ef\u0094i\u00c6\u00dbZh=/{\u0012\u008b9\u009a1\u008b\u0000\u009eIi\u001d\u0092\u008d\u00ca/`\u0091\u00d5\u00fb\u0010N\u001d\u00eb\t\u0095I\u00a6\u00a8Ek\u00c9\u00d6\u00ce\u00d7X\u009a\u0010\u008e\u0093\u007fn@\u009c\u00ec\n\\\u0097\t|\u00a0C\u0084\u0000\u0010UV/Qj\u00c1\u001d6\u00dd\u00ea\u001f\u000e\u00d2.|\u0091\u0018\u00156\u001e\u00e03?;Zb\u00eb\u0093X\u00d5%\u00e1p\u00bf\u00a7\u00fcF\u00c0d\u00c3\u00c9\u0010\u0090\u00e8\u00e2\u00dd\u000f\u0000\u00b9{4A6w\u0081\r\u00fe0 \u00fa\u0090\u0085\u00f3\u00c0\u0006QO/\u000e[\u00db\u0011~\\\u0085\u0085\u007f\u00f3\u009d*B\u000e\u00f0a\u00bf\u0089\u00e84\u008f\u00efd\u0010S\u0096\f8\u00ea;nqu*\u0093\u0086\u0093fz\u00bd \u00e8%gId\u00128\rB\u00e9\u00a05\u00db?8F\u00c9%Z\u007f\u00f7\u00105I\u00car2nG$e\u00bd\u0018\"\u0007$\u00f6i\u00f4\u00dcw\u00fbo\u0003\u0093e\u00bf\u00ebX\u009e\u00df\u00be\b\u00e54 \u00a6".length();
                        var14_11 = 16;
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
                            var18_7[var16_8++] = Flight.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "5R\u00b2\u00aeZz\u0099\u00b2.\u00b1\u00d9\u0085v\u008f\u00a8\u00825\u0000\u00f1#\u00c9\u00da\u00b1\u0011r\u0006\u0095\u00a0\u00b2\u00a6\u0007M\u0018DJ\u0018\u0098\u0001-\u00c0\u00d2\u001aI9\u00cc;\u00f0?\u009d]\n\u0094\u00ef\u00c40n\u009d";
                            var17_10 = "5R\u00b2\u00aeZz\u0099\u00b2.\u00b1\u00d9\u0085v\u008f\u00a8\u00825\u0000\u00f1#\u00c9\u00da\u00b1\u0011r\u0006\u0095\u00a0\u00b2\u00a6\u0007M\u0018DJ\u0018\u0098\u0001-\u00c0\u00d2\u001aI9\u00cc;\u00f0?\u009d]\n\u0094\u00ef\u00c40n\u009d".length();
                            var14_11 = 32;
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
                            var18_7[var16_8++] = Flight.b(var19_13).intern();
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
                Flight.c = var18_7;
                Flight.d = new String[15];
                Flight.m = new HashMap<K, V>(13);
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
                var6_16 = new long[7];
                var3_17 = 0;
                var4_18 = "\u00e3h\u00ff\u0082\u00bc\u008f\u0086:\u00df\u00e7B!\u00fd\u00a6\u00d8\u0012\u000f\u009d\r\u00df\u00c2\u00d5\u001b\u00a06\u00d8\u00f6\u00e8\u00ad\u00b0U\u0017\u00dc\u0012\u00cf\t\u00b9\u00f03\u0010";
                var5_19 = "\u00e3h\u00ff\u0082\u00bc\u008f\u0086:\u00df\u00e7B!\u00fd\u00a6\u00d8\u0012\u000f\u009d\r\u00df\u00c2\u00d5\u001b\u00a06\u00d8\u00f6\u00e8\u00ad\u00b0U\u0017\u00dc\u0012\u00cf\t\u00b9\u00f03\u0010".length();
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
                    var4_18 = "\u001f^4\u0018Y\u0005\u00d4\u0088z\u001fW\u00dc\u00af\u009e/8";
                    var5_19 = "\u001f^4\u0018Y\u0005\u00d4\u0088z\u001fW\u00dc\u00af\u009e/8".length();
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
        Flight.f = var6_16;
        Flight.l = new Integer[7];
        var30_24 = new KProperty[4];
        3843053964573274526L ^ var20;
        2060526513950487756L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(Flight.class, "mode", "getMode()Lsu/catlean/EnumHolder59;", 0));
        1142236216111128047L ^ var20;
        6886881884349448111L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(Flight.class, "hSpeed", "getHSpeed()F", 0));
        2406799561119858551L ^ var20;
        137219020886234871L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Flight.class, "vSpeed", "getVSpeed()F", 0));
        5747137379345877229L ^ var20;
        4831223782312553843L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(Flight.class, "antiKick", "getAntiKick()Z", 0));
        Flight.g = var30_24;
        Flight.v = new Flight(var26_3);
        1203527355959517347L ^ var20;
        6175529604923640884L ^ var20;
        Flight.K = SettingFactory.M((ModuleApi)Flight.v, "mode", EnumHolder59.Vanilla, null, null, 12, null, var22Fixall);
        212609120995287508L ^ var20;
        8136460082216170938L ^ var20;
        Flight.s = SettingFactory.g(Flight.v, "horizontal", 1.0f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, var24_2, null);
        6097962822325623097L ^ var20;
        6684781437866689795L ^ var20;
        Flight.k = SettingFactory.g(Flight.v, "vertical", 0.78f, RangesKt.rangeTo(0.0f, 5.0f), null, null, 24, var24_2, null);
        250368646487466450L ^ var20;
        Flight.I = SettingFactory.R(Flight.v, "anti-kick", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        Flight.i = Vec3d.ZERO;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6CF8;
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
                throw new RuntimeException("su/catlean/Flight", exception);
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
            Flight.d[n11] = Flight.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Flight.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Flight" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6F72;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/Flight", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Flight.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Flight.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Flight" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Flight.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Flight.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

