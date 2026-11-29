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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.PacketUtil01;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.EnumHolder134;
import su.catlean.EnumHolder135;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoDripstope
extends ModuleBase {
    @NotNull
    public static final AutoDripstope X;
    static final KProperty[] U;
    @NotNull
    private static final LambdaFn29 u;
    @NotNull
    private static final LambdaFn41 f;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static n A;
    @NotNull
    private static n M;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private AutoDripstope(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x55BE010BCCB2L;
        super(l12, (String)((Object)AutoDripstope.b("o", (int)14825, (long)(0x333935711114B000L ^ l11))), CategoryRegistry.Q(), null, 4, null);
    }

    private final int y(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x28DF008BB264L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n12, this, U[0], (short)n13, n14)).intValue();
    }

    private final void a(long l10, int n10) {
        long l11 = (l10 = b ^ l10) ^ 0x1D95477BD2ACL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        u.P(this, n11, U[0], (short)n12, n10, (short)n13);
    }

    private final EnumHolder134 K(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1D55B269661DL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)f.k((short)n12, this, U[1], (short)n13, n14));
    }

    private final void N(short s10, short s11, int n10, EnumHolder134 uw2) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x1ECD56164F18L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        f.P(this, n11, U[1], (short)n12, (Object)uw2, (short)n13);
    }

    private final boolean W(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x76939E65284EL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n11, this, U[WatermarkWidget], (short)n12, n13);
    }

    private final void m(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x45775A9B6BD1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        c.P(this, n10, U[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void M(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [81[DOLOOP]], but top level block is 3[TRYBLOCK]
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

    private final boolean i(long l10, BlockPos blockPos) {
        boolean bl2;
        block3: {
            block4: {
                long l11 = l10 = b ^ l10;
                long l12 = l11 ^ 0x1EBA86201964L;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 32);
                int n12 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0x3FF944CA2869L;
                long l14 = l11 ^ 0x2A60C71D1ECDL;
                long l15 = l11 ^ 0x200C1051AF61L;
                long l16 = l11 ^ 0x627EC5F9A29L;
                long l17 = l11 ^ 0x25726ADD4157L;
                int n13 = (int)(l17 >>> 56);
                int n14 = (int)(l17 << 8 >>> 32);
                int n15 = (int)(l17 << 40 >>> 40);
                long l18 = l11 ^ 0x735AD9DF8B28L;
                int n16 = (int)(l18 >>> 56);
                long l19 = l18 << 8 >>> 8;
                SearchInvResult s12 = ItemUtil.I.M(AutoDripstope::M, l13, this.K((short)n10, n11, n12));
                CallSite callSite = ReflectionInterop.a("A", (long)-7397095390553133770L, (long)l10);
                try {
                    bl2 = s12.y();
                    if (callSite == null) break block3;
                    if (!bl2) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7356599516617708894L, (long)l10);
                }
                BlockPos blockPos2 = blockPos.down();
                Intrinsics.checkNotNullExpressionValue(blockPos2, (String)((Object)AutoDripstope.b("o", (int)26816, (long)(0x6A595AE079DAAECDL ^ l10))));
                Vec3d vec3d = null;
                CallSite callSite2 = AutoDripstope.c("u", (int)14538, (long)(0x6531486ECA720BB2L ^ l10));
                List list = null;
                float f10 = (float)Mc.f(l16).getBlockInteractionRange();
                float f11 = (float)Mc.f(l16).getBlockInteractionRange();
                EnumHolder135 v02 = EnumHolder135.ALL;
                EnumHolder122 st2 = EnumHolder122.Strict;
                int n17 = -1;
                BlockPos blockPos3 = blockPos2;
                BlockHitResult blockHitResult = InteractUtil.e(InteractUtil.j, (byte)n13, blockPos3, n17, st2, v02, f11, f10, n14, n15, list, (int)callSite2, vec3d);
                if (blockHitResult != null) {
                    Vec3d vec3d2 = blockHitResult.getPos();
                    Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)AutoDripstope.b("o", (int)18801, (long)(0x720434DC250D0F76L ^ l10))));
                    vec3d = vec3d2;
                    InputManager.Z.l(l14, new LambdaFn25(l15, Rotation.g.Q((byte)n16, l19, vec3d), (int)AutoDripstope.c("u", (int)28292, (long)(0xA789B959100DDFFL ^ l10)), () -> AutoDripstope.n(s12, blockPos, blockHitResult)));
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    private final void v(long l10, BlockPos blockPos) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x201931FAF77BL;
        long l13 = l11 ^ 0x4EADD5529ADBL;
        double d10 = Random.Default.nextDouble() / 10.0 + 0.5;
        BlockHitResult blockHitResult = new BlockHitResult(new Vec3d((double)blockPos.getX() + d10, (double)blockPos.getY(), (double)blockPos.getZ() + d10), Direction.DOWN, blockPos, false);
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
    }

    public final float U(@NotNull BlockPos pos, long a10) {
        float f10;
        long l10 = (a10 = b ^ a10) ^ 0x79380FD86165L;
        CallSite callSite = ReflectionInterop.a("A", (long)7067348417346885242L, (long)a10);
        Intrinsics.checkNotNullParameter(pos, (String)((Object)AutoDripstope.b("o", (int)2663, (long)(0x31909A14BBC63737L ^ a10))));
        CallSite callSite2 = callSite;
        try {
            f10 = (float)Math.abs(MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(pos.toCenterPos().z - Mc.f(l10).getZ(), pos.toCenterPos().x - Mc.f(l10).getX())) - 90.0)) - (double)MathHelper.wrapDegrees((float)Mc.f(l10).getYaw()));
            if (callSite2 == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)7080647705428075000L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7107916787076239854L, (long)a10);
        }
        return f10;
    }

    private static final Unit M(Map.Entry entry) {
        long l10 = b ^ 0x5B1313EA1121L;
        long l11 = l10 ^ 0x64663C3E89F0L;
        X.v(l11, (BlockPos)entry.getKey());
        return Unit.INSTANCE;
    }

    private static final boolean M(ItemStack itemStack) {
        long l10 = b ^ 0x7318642109E1L;
        Intrinsics.checkNotNullParameter(itemStack, (String)((Object)AutoDripstope.b("o", (int)27162, (long)(0x2A3AC5C415172851L ^ l10))));
        return Intrinsics.areEqual(itemStack.getItem(), Items.POINTED_DRIPSTONE);
    }

    private static final Packet W(BlockHitResult blockHitResult, int n10) {
        return (Packet)new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, n10);
    }

    private static final Unit w(BlockPos blockPos, BlockHitResult blockHitResult) {
        block4: {
            long l10;
            block5: {
                long l11;
                long l12 = l11 = b ^ 0x577B68A211C0L;
                long l13 = l12 ^ 0x689A15A3EFEL;
                long l14 = l12 ^ 0x60439D82064DL;
                long l15 = l12 ^ 0x680E47768911L;
                long l16 = l12 ^ 0x1318DBF1CB53L;
                int n10 = (int)(l16 >>> 32);
                int n11 = (int)(l16 << 32 >>> 48);
                int n12 = (int)(l16 << 48 >>> 48);
                l10 = l12 ^ 0x42EC44CAE84BL;
                long l17 = l12 ^ 0xE74FE33D092L;
                PacketUtil01.W.x(l17, true);
                VN0csc.n(arg_0 -> AutoDripstope.W(blockHitResult, arg_0), l13);
                Mc.f(l14).swingHand(Hand.MAIN_HAND);
                CallSite callSite = ReflectionInterop.a("A", (long)377276023948652882L, (long)l11);
                PacketUtil01.W.x(l17, false);
                CallSite callSite2 = callSite;
                try {
                    try {
                        X.v(l15, blockPos);
                        if (callSite2 == null) break block4;
                        if (!X.W(n10, (short)n11, (char)n12)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)399832812136265414L, (long)l11);
                    }
                    X.v(l15, blockPos);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)399832812136265414L, (long)l11);
                }
            }
            M.S(l10);
        }
        return Unit.INSTANCE;
    }

    private static final Unit n(SearchInvResult s12, BlockPos blockPos, BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = b ^ 0x5E52E97CB6D1L;
        long l12 = l11 ^ 0x71F776232211L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x247147434B0EL;
        int n13 = (int)(l13 >>> 32);
        int n14 = (int)(l13 << 32 >>> 56);
        int n15 = (int)(l13 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n13, (byte)n14, n15, X.K((short)n10, n11, n12), () -> AutoDripstope.w(blockPos, blockHitResult));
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
                        AutoDripstope.b = KeyCombiner.a(1926484482823791394L, 6817788658008494675L, MethodHandles.lookup().lookupClass()).a(228110981358501L);
                        EnumHolder135 = var20 = AutoDripstope.b ^ 25865147894005L;
                        var22Fixall = EnumHolder135 ^ 63764811608852L;
                        var24_2 = EnumHolder135 ^ 49153656076833L;
                        Proxy = EnumHolder135 ^ 4381712919574L;
                        var26_3 = (int)(Proxy >>> 48);
                        var27_4 = (int)(Proxy << 16 >>> 32);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 33563085012434L;
                        ShaderManager = EnumHolder135 ^ 22984986664763L;
                        var31_7 = ShaderManager >>> 16;
                        var33_8 = (int)(ShaderManager << 48 >>> 48);
                        AutoDripstope.g = new HashMap<K, V>(13);
                        var11_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_10 = 1; var12_10 < 8; ++var12_10) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_10] = (byte)(var20 << var12_10 * 8 >>> 56);
                        }
                        var11_9.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_11 = new String[20];
                        var16_12 = 0;
                        var15_13 = "+kX]\u001f\u0005\u00ad\u00a2\u008ceP\u00e1\u00b9IUd4\u00a5,H\u00d4\u0094\u00f5\fM\u00d8\u00c8\u00fa\u00cd\u009c\r|\u00fb'p\u00c7\u00b1\u000b8\u00be\u0095\u00a5\u00f0\u00fa\u0086\u00fe\no\u00ff57\u0093\u00ab\u00caX\u00ea\u0010\u00cb\u00ceF\u00a9+\u00e0\u0014\u0098q\u00ac\u00f1\u00c7\u00dc$%\u00b3 \u001f\u00db\u00f4y\u00e1v\u0013h\u0013Ki\u0082\u0001\u0083\u00fas\u00a9U\u00fe\u00a8\u0000m\u00e8\u00e5\u00f6\u00acw\u00f4}\u0089u\u00a6(\u00e9J\u00de\u0091&\u0002+\u009f&\u00df\u0092\u0006G\u00f2\u0015\u00c5\u00cf\u00a0{FT\u00a6c\u009c\u0088l\u00f2\u00bajx\u00b4\u00f9\\\u00ec\u00c3\u00a1\u00e5\u00bc\u00a710\u00ddi\u00f1\u00c1)\u00f8P)H\u00ff\u00b6\u00ac\u009e\u00be\u00a6\u00f6\u0084\u00b9>\u0014U\u00d5B\u00d7X\u0017?\u0003\u008f\u008a\u00fbY\u009e\u00dbOa\u0013\u00ce\u0001M\u00c2q\u00ae\u00ea\u00a5`o\u00ff ;e\"T\u0087\u0017\r\u0006\u00d3\u00b8\u001b\u00cb@!(\u00fc\u00ef\u008f`\u009f\u00c7/D\u0015\u0005#\u0005\u00e2HJ\u00e6\u0096\u0010\r\b&\u00c5\u0090,v\u0084\t\u009eQ\u00d51\u0014\u000e\u00e20\u00e9,\u00d95\u0083\u00a6\u00f9\u008c]\u00f0\u00f5\u00bagfsN\u001e\u00df\u00dc\u00a4\u009d\u00c4\u00d0H\u0097\u00b1$\u00ef\u008c\u00d3OEPc\u009bEc\u0089\u00d3j\u00c6\u00e2\u009b\u00b6\u0090\u009cM\u00bc(\u0006\u00f0\u00b0\u008e\u00d2\u0012\u00b3\u00ec\u00eaD,\u00a9q\u00d0 o(\u00c1;:\u00f3\u00a1}0\u001eR\t\"0\u00a7\u00d5\u00beo\u0002\u00dbNh\u00c2\u00ddo\u0018T}\u007fV\u0094\u0095\u0097\u0000\u00c3RA\u00e0=[\u00a18\u008b\u00ec\u00ff\u00bb<)\u0093\u00eb ~h\u00e3\u00a7\u00dc2@\t\u0096,\u0001\u0082\u008a\u009e\u0010\u009f\u00fa\u00a5A\u00d1|q\u00ba\u0093\u0081\u008847cg@\u00b7\u0018n(0\u00ac'\u00b8>#q(f\u008a\u00d8\u00d8\u00a8a\u00ec\u0091\u00f4-`\u009c??\u0010\u001f=\u00a3s\u00e7\u00b5\u00c4\u00a9\u00deAX\u00fe\u00bcEDW\u0010l\u00a8\u00e1\u00adzZ\u008e\u00a9\u0092\u000b\u0084\u00e7\u00a4aX\u00fe \u00b7\u0019V\u0097\u00b7\u00cca\u0004\u00f5\u00c3\u00a4\u008f\u0085\u00bc\u001c;DB\u000e%\u008f\u00dchi\u00ef#\u000e\u00ae \u0006-\u001b\u0018#\u0096\u00c1<_\u00b9\u00fcG1\u00bb\u00f8\u00db\u008c\u00af\"\u00b2\u008f\u001f\u0006\u00ed\u0016\u009f\u00c4\u00b0 .\u00e8:\u00ed\u00a5Z\u00c8x\u0095O\u00b2^\u00d2`z\u00b1\u00a9\n\u001e\u009eRq\u00e3\u0010\u00cb\u00e3^\u008e\u00d1\u008fET\u0018\u0013\u00d8\u00f86\u00c3\u00f3\u00e4\t@\u00dd\u001f\u00cf\u00b406\u0099!n\u0097=\u00fag\u009dI";
                        var17_14 = "+kX]\u001f\u0005\u00ad\u00a2\u008ceP\u00e1\u00b9IUd4\u00a5,H\u00d4\u0094\u00f5\fM\u00d8\u00c8\u00fa\u00cd\u009c\r|\u00fb'p\u00c7\u00b1\u000b8\u00be\u0095\u00a5\u00f0\u00fa\u0086\u00fe\no\u00ff57\u0093\u00ab\u00caX\u00ea\u0010\u00cb\u00ceF\u00a9+\u00e0\u0014\u0098q\u00ac\u00f1\u00c7\u00dc$%\u00b3 \u001f\u00db\u00f4y\u00e1v\u0013h\u0013Ki\u0082\u0001\u0083\u00fas\u00a9U\u00fe\u00a8\u0000m\u00e8\u00e5\u00f6\u00acw\u00f4}\u0089u\u00a6(\u00e9J\u00de\u0091&\u0002+\u009f&\u00df\u0092\u0006G\u00f2\u0015\u00c5\u00cf\u00a0{FT\u00a6c\u009c\u0088l\u00f2\u00bajx\u00b4\u00f9\\\u00ec\u00c3\u00a1\u00e5\u00bc\u00a710\u00ddi\u00f1\u00c1)\u00f8P)H\u00ff\u00b6\u00ac\u009e\u00be\u00a6\u00f6\u0084\u00b9>\u0014U\u00d5B\u00d7X\u0017?\u0003\u008f\u008a\u00fbY\u009e\u00dbOa\u0013\u00ce\u0001M\u00c2q\u00ae\u00ea\u00a5`o\u00ff ;e\"T\u0087\u0017\r\u0006\u00d3\u00b8\u001b\u00cb@!(\u00fc\u00ef\u008f`\u009f\u00c7/D\u0015\u0005#\u0005\u00e2HJ\u00e6\u0096\u0010\r\b&\u00c5\u0090,v\u0084\t\u009eQ\u00d51\u0014\u000e\u00e20\u00e9,\u00d95\u0083\u00a6\u00f9\u008c]\u00f0\u00f5\u00bagfsN\u001e\u00df\u00dc\u00a4\u009d\u00c4\u00d0H\u0097\u00b1$\u00ef\u008c\u00d3OEPc\u009bEc\u0089\u00d3j\u00c6\u00e2\u009b\u00b6\u0090\u009cM\u00bc(\u0006\u00f0\u00b0\u008e\u00d2\u0012\u00b3\u00ec\u00eaD,\u00a9q\u00d0 o(\u00c1;:\u00f3\u00a1}0\u001eR\t\"0\u00a7\u00d5\u00beo\u0002\u00dbNh\u00c2\u00ddo\u0018T}\u007fV\u0094\u0095\u0097\u0000\u00c3RA\u00e0=[\u00a18\u008b\u00ec\u00ff\u00bb<)\u0093\u00eb ~h\u00e3\u00a7\u00dc2@\t\u0096,\u0001\u0082\u008a\u009e\u0010\u009f\u00fa\u00a5A\u00d1|q\u00ba\u0093\u0081\u008847cg@\u00b7\u0018n(0\u00ac'\u00b8>#q(f\u008a\u00d8\u00d8\u00a8a\u00ec\u0091\u00f4-`\u009c??\u0010\u001f=\u00a3s\u00e7\u00b5\u00c4\u00a9\u00deAX\u00fe\u00bcEDW\u0010l\u00a8\u00e1\u00adzZ\u008e\u00a9\u0092\u000b\u0084\u00e7\u00a4aX\u00fe \u00b7\u0019V\u0097\u00b7\u00cca\u0004\u00f5\u00c3\u00a4\u008f\u0085\u00bc\u001c;DB\u000e%\u008f\u00dchi\u00ef#\u000e\u00ae \u0006-\u001b\u0018#\u0096\u00c1<_\u00b9\u00fcG1\u00bb\u00f8\u00db\u008c\u00af\"\u00b2\u008f\u001f\u0006\u00ed\u0016\u009f\u00c4\u00b0 .\u00e8:\u00ed\u00a5Z\u00c8x\u0095O\u00b2^\u00d2`z\u00b1\u00a9\n\u001e\u009eRq\u00e3\u0010\u00cb\u00e3^\u008e\u00d1\u008fET\u0018\u0013\u00d8\u00f86\u00c3\u00f3\u00e4\t@\u00dd\u001f\u00cf\u00b406\u0099!n\u0097=\u00fag\u009dI".length();
                        var14_15 = 56;
                        var13_16 = -1;
lbl33:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_16;
                            ReflectionUtil157 = var15_13.substring(EnumHolder137, EnumHolder137 + var14_15);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl38:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = AutoDripstope.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            var15_13 = "\u00a2\u0016\u00fd\u000e\u0019\u00c1W\u00c9\u00ef\u00a3>\u00c2\u0010\u00f3\u009a*:qzL\u00d25\u00a3\u00ff\u00970Q[\u00b0\u00f6f\u0095\u0010y\u0091c\u000f!3\u00f3z\u00c76\f\u0086n\u00ea\u00edm";
                            var17_14 = "\u00a2\u0016\u00fd\u000e\u0019\u00c1W\u00c9\u00ef\u00a3>\u00c2\u0010\u00f3\u009a*:qzL\u00d25\u00a3\u00ff\u00970Q[\u00b0\u00f6f\u0095\u0010y\u0091c\u000f!3\u00f3z\u00c76\f\u0086n\u00ea\u00edm".length();
                            var14_15 = 32;
                            var13_16 = -1;
lbl47:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_16;
                                ReflectionUtil157 = var15_13.substring(ItemUtil10, ItemUtil10 + var14_15);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl52:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = AutoDripstope.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_17 = var11_9.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl64:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoDripstope.d = var18_11;
                AutoDripstope.e = new String[20];
                AutoDripstope.l = new HashMap<K, V>(13);
                var0_18 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_19 = 1; var1_19 < 8; ++var1_19) {
                    v12 = v12;
                    v12[var1_19] = (byte)(var20 << var1_19 * 8 >>> 56);
                }
                var0_18.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_20 = new long[7];
                var3_21 = 0;
                var4_22 = "V\u00c8\u00fa\u00e3\u00ea\u00a6\u001f6x\u0083\u0015\u0091I\u00fa\u00c1-\u00e7\u0015l\u000e\u00cd0\u00b9\u00ab\u00ca3\u0017\u00a4\u0095\u00aey\u00caK67\u0093\u00dc\u0090\u00b8\u0000";
                var5_23 = "V\u00c8\u00fa\u00e3\u00ea\u00a6\u001f6x\u0083\u0015\u0091I\u00fa\u00c1-\u00e7\u0015l\u000e\u00cd0\u00b9\u00ab\u00ca3\u0017\u00a4\u0095\u00aey\u00caK67\u0093\u00dc\u0090\u00b8\u0000".length();
                var2_24 = 0;
                while (true) {
                    var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                    v13 = var6_20;
                    v14 = var3_21++;
                    v15 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_24 < var5_23) ** continue;
                    var4_22 = "\u000f\u0001\u00a2\u00818\u0001Jk\u00ae\u00fbZ{\u00b9\u0092`\u00c2";
                    var5_23 = "\u000f\u0001\u00a2\u00818\u0001Jk\u00ae\u00fbZ{\u00b9\u0092`\u00c2".length();
                    var2_24 = 0;
                    while (true) {
                        var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                        v13 = var6_20;
                        v14 = var3_21++;
                        v15 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl104:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_24 < var5_23) ** continue;
                    break block21;
                    break;
                }
            }
            var8_26 = v15;
            var10_27 = var0_18.doFinal(new byte[]{(byte)(var8_26 >>> 56), (byte)(var8_26 >>> 48), (byte)(var8_26 >>> 40), (byte)(var8_26 >>> 32), (byte)(var8_26 >>> 24), (byte)(var8_26 >>> 16), (byte)(var8_26 >>> 8), (byte)var8_26});
            v17 = ((long)var10_27[0] & 255L) << 56 | ((long)var10_27[1] & 255L) << 48 | ((long)var10_27[WatermarkWidget] & 255L) << 40 | ((long)var10_27[3] & 255L) << 32 | ((long)var10_27[4] & 255L) << 24 | ((long)var10_27[5] & 255L) << 16 | ((long)var10_27[6] & 255L) << 8 | (long)var10_27[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl117:
                // 1 sources

                ** continue;
            }
        }
        AutoDripstope.i = var6_20;
        AutoDripstope.k = new Integer[7];
        var34_28 = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoDripstope.class, (String)AutoDripstope.b("o", (int)3872, (long)(3441966291796036728L ^ var20)), (String)AutoDripstope.b("o", (int)17279, (long)(4776442991254028334L ^ var20)), 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoDripstope.class, (String)AutoDripstope.b("o", (int)17952, (long)(3435372966846121332L ^ var20)), (String)AutoDripstope.b("o", (int)29487, (long)(911498170799911025L ^ var20)), 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoDripstope.class, (String)AutoDripstope.b("o", (int)9552, (long)(3367487827894576668L ^ var20)), (String)AutoDripstope.b("o", (int)26994, (long)(3550272334369909309L ^ var20)), 0))};
        AutoDripstope.U = var34_28;
        AutoDripstope.X = new AutoDripstope(var31_7, (char)var33_8);
        AutoDripstope.u = SettingFactory.o(AutoDripstope.X, (String)AutoDripstope.b("o", (int)28878, (long)(8543328000132608925L ^ var20)), 0, new IntRange(0, (int)AutoDripstope.c("u", (int)27338, (long)(1053588080837860580L ^ var20))), var22Fixall, null, null, (int)AutoDripstope.c("u", (int)29056, (long)(3630766141871196072L ^ var20)), null);
        AutoDripstope.f = SettingFactory.M((ModuleApi)AutoDripstope.X, (String)AutoDripstope.b("o", (int)18376, (long)(4242768918559147162L ^ var20)), EnumHolder134.SILENT_FULL, null, null, (int)AutoDripstope.c("u", (int)31700, (long)(271113070016728568L ^ var20)), null, var24_2);
        AutoDripstope.c = SettingFactory.R(AutoDripstope.X, (String)AutoDripstope.b("o", (int)1, (long)(2284778153080587089L ^ var20)), true, null, null, (int)AutoDripstope.c("u", (int)31914, (long)(7545602550523071109L ^ var20)), var29_6, null);
        AutoDripstope.A = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
        AutoDripstope.M = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E2C;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoDripstope", exception);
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
            AutoDripstope.e[n11] = AutoDripstope.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoDripstope.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoDripstope" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2B5E;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoDripstope", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoDripstope.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoDripstope.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoDripstope" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoDripstope.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoDripstope.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

