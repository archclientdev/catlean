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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.InputManager;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class BowMinecart
extends ModuleBase {
    @NotNull
    public static final BowMinecart u;
    static final KProperty[] N;
    @NotNull
    private static final LambdaFn41 J;
    @NotNull
    private static final BooleanSetting C;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private BowMinecart(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7BF03B28F006L;
        long cfr_ignored_0 = 0x5B487A5C905E7B1BL ^ l10;
        super(l11, "bow-minecart", CategoryRegistry.w(), null, 4, null);
    }

    private final EnumHolder134 I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x76F8D5524CAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)J.k((short)n10, this, N[0], (short)n11, n12));
    }

    private final void n(EnumHolder134 uw2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1588D7A2EB03L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        J.P(this, n10, N[0], (short)n11, (Object)uw2, (short)n12);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xB49370F956L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, N[1], (short)n11, n12);
    }

    private final void o(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3135EA97C49L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        C.P(this, n10, N[1], (short)n11, bl2, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void T(AfterSendPacket var1Fixall) {
        block41: {
            block51: {
                block50: {
                    block49: {
                        block48: {
                            block46: {
                                block45: {
                                    block47: {
                                        block44: {
                                            block43: {
                                                block42: {
                                                    block40: {
                                                        EnumHolder135 = var2_2 = BowMinecart.b ^ 33153194298928L;
                                                        var4_3 = EnumHolder135 ^ 48485122932034L;
                                                        var6_4 = EnumHolder135 ^ 100069455592623L;
                                                        var8_5 = EnumHolder135 ^ 42279755304174L;
                                                        var10_6 = EnumHolder135 ^ 412212394406L;
                                                        var12_7 = EnumHolder135 ^ 69801375056226L;
                                                        Proxy = EnumHolder135 ^ 46324299987304L;
                                                        var14_8 = (int)(Proxy >>> 48);
                                                        var15_9 = (int)(Proxy << 16 >>> 32);
                                                        var16_10 = (int)(Proxy << 48 >>> 48);
                                                        ShaderManager = EnumHolder135 ^ 75738418979065L;
                                                        var17_11 = (int)(ShaderManager >>> 32);
                                                        var18_12 = (int)(ShaderManager << 32 >>> 48);
                                                        var19_13 = (int)(ShaderManager << 48 >>> 48);
                                                        var20_14 = EnumHolder135 ^ 48072297895975L;
                                                        Internal36 = EnumHolder135 ^ 128792316471463L;
                                                        var22_15 = (int)(Internal36 >>> 56);
                                                        var23_16 = Internal36 << 8 >>> 8;
                                                        var26_17 = ReflectionInterop.a("A", (long)-381743252038961694L, (long)var2_2);
                                                        try {
                                                            try {
                                                                ReflectionUtil156 = var1Fixall.getPacket();
                                                                if (var26_17 == null) break block40;
                                                                if (!(ReflectionUtil156 instanceof PlayerActionC2SPacket)) break block41;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ReflectionUtil156 = var1Fixall.getPacket();
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (((PlayerActionC2SPacket)ReflectionUtil156).getAction() != PlayerActionC2SPacket.Action.RELEASE_USE_ITEM) break block41;
                                                                ReflectionUtil157 = Mc.f(var10_6).getItemUseTime();
                                                                if (var26_17 == null) break block42;
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (ReflectionUtil157 <= WatermarkWidget) break block41;
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ReflectionUtil157 = (int)Intrinsics.areEqual(Mc.f(var10_6).getMainHandStack().getItem(), Items.BOW);
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var26_17 == null) break block43;
                                                        if (ReflectionUtil157 == 0) break block41;
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v12 = Mc.f(var10_6).getMainHandStack();
                                                    5638493222071104185L ^ var2_2;
                                                    Intrinsics.checkNotNullExpressionValue(v12, "getMainHandItem(...)");
                                                    v13 = Enchantments.FLAME;
                                                    8070375311282476406L ^ var2_2;
                                                    Intrinsics.checkNotNullExpressionValue(v13, "FLAME");
                                                    ReflectionUtil157 = (int)su.catlean.ItemUtil03.Q(v12, var6_4, v13);
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            if (ReflectionUtil157 == 0 || (var27_18 = this.W((short)var14_8, var15_9, (short)var16_10)) == null) break block41;
                                            var28_19 = (float)Mc.f(var10_6).getBlockInteractionRange();
                                            var29_21 = Mc.f(var10_6).getEyePos().distanceTo(var27_18.toCenterPos());
                                            try {
                                                try {
                                                    cfr_temp_0 = WatermarkWidget.299999952316284 - var29_21;
                                                    v15 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    if (var26_17 == null) break block44;
                                                    if (v15 > 0) break block45;
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_tempFixall = var29_21 - (double)var28_19;
                                                v15 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v17) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var26_17 == null) break block46;
                                                if (v15 > 0) break block47;
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                            v15 = (double)true;
                                            break block46;
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v15 = (double)false;
                                    break block46;
                                }
                                v15 = (double)false;
                            }
                            try {
                                try {
                                    try {
                                        if (v15 == false) break block41;
                                        v20 = this.I(var20_14);
                                        v21 = EnumHolder134.SILENT;
                                        if (var26_17 == null) break block48;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    if (v20 != v21) {
                                    }
                                    ** GOTO lbl164
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                                v20 = this.I(var20_14);
                                v21 = EnumHolder134.NORMAL;
                            }
                            catch (NumberFormatException v24) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (v20 != v21) break block49;
lbl164:
                            // WatermarkWidget sources

                            v25 = true;
                            break block50;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                    }
                    v25 = var28_20 = false;
                }
                if (var28_20) {
                    var30_23 = new Item[4];
                    2163403563173773461L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.RAIL, "RAIL");
                    4362408397805618336L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.POWERED_RAIL, "POWERED_RAIL");
                    5098477364869993111L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.DETECTOR_RAIL, "DETECTOR_RAIL");
                    7072634183578583954L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.ACTIVATOR_RAIL, "ACTIVATOR_RAIL");
                    v27 = ItemUtil.I.b((Item[])var30_23, var12_7);
                } else {
                    var30_23 = new Item[4];
                    5332001538795297081L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.RAIL, "RAIL");
                    1976513964623122036L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.POWERED_RAIL, "POWERED_RAIL");
                    4974859830337022598L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.DETECTOR_RAIL, "DETECTOR_RAIL");
                    2393377411526982350L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.ACTIVATOR_RAIL, "ACTIVATOR_RAIL");
                    v27 = var29_22 = ItemUtil.I.Q(var17_11, (short)var18_12, (Item[])var30_23, var19_13);
                }
                if (var28_20) {
                    var31_24 = new Item[1];
                    482862970253819010L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.TNT_MINECART, "TNT_MINECART");
                    v28 = ItemUtil.I.b(var31_24, var12_7);
                } else {
                    var31_24 = new Item[1];
                    3417647886444113354L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(Items.TNT_MINECART, "TNT_MINECART");
                    v28 = ItemUtil.I.Q(var17_11, (short)var18_12, var31_24, var19_13);
                }
                var30_23 = v28;
                try {
                    try {
                        v29 = var29_22.y();
                        if (var26_17 == null) break block51;
                        if (!v29) break block41;
                    }
                    catch (NumberFormatException v30) {
                        throw new NumberFormatException();
                    }
                    v29 = var30_23.y();
                }
                catch (NumberFormatException v31) {
                    throw new NumberFormatException();
                }
            }
            if (v29) {
                v32 = var27_18.up().toCenterPos();
                6471024802325910866L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v32, "getCenter(...)");
                var25_25 = v32;
                8604626821659911104L ^ var2_2;
                InputManager.Z.l(var4_3, new LambdaFn25(var8_5, Rotation.g.Q((byte)var22_15, var23_16, var25_25), 100, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(su.catlean.SearchInvResult net.minecraft.util.math.BlockPos ), ()Lkotlin/Unit;)((SearchInvResult)var29_22, (BlockPos)var27_18)));
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final BlockPos W(short var1Fixall, int var2_2, short var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [30[DOLOOP]], but top level block is 5[TRYBLOCK]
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
    public final boolean G(long var1Fixall) {
        block14: {
            block12: {
                block13: {
                    block11: {
                        EnumHolder135 = var1Fixall = BowMinecart.b ^ var1Fixall;
                        var3_2 = EnumHolder135 ^ 20379901278365L;
                        var5_3 = EnumHolder135 ^ 81182756257172L;
                        var7_4 = EnumHolder135 ^ 36395137254217L;
                        var9_5 = ReflectionInterop.a("A", (long)4504038344426811856L, (long)var1Fixall);
                        try {
                            try {
                                Proxy = this.Z(var7_4);
                                if (var9_5 == null) break block11;
                                if (!Proxy) break block12;
                            }
                            catch (NumberFormatException ShaderManager) {
                                throw new NumberFormatException();
                            }
                            Proxy = Intrinsics.areEqual(Mc.f(var5_3).getMainHandStack().getItem(), Items.BOW);
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            ReflectionUtil156 = var9_5;
                            if (var1Fixall > 0L) {
                                if (ReflectionUtil156 == null) break block13;
                                if (!Proxy) break block12;
                            }
                            ** GOTO lbl50
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        EnumHolder137 = Mc.f(var5_3).getMainHandStack();
                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)BowMinecart.b("i", (int)16415, (long)(7279350921792557046L ^ var1Fixall)));
                        ReflectionUtil157 = Enchantments.FLAME;
                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)BowMinecart.b("i", (int)904, (long)(7276383477991787628L ^ var1Fixall)));
                        Proxy = su.catlean.ItemUtil03.Q(EnumHolder137, var3_2, ReflectionUtil157);
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    ReflectionUtil156 = var9_5;
lbl50:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == null) break block14;
                    if (!Proxy) break block12;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
                Proxy = true;
                break block14;
            }
            Proxy = false;
        }
        return Proxy;
    }

    private static final Unit Q(BlockPos blockPos) {
        long l10;
        long l11 = l10 = b ^ 0x4FBAEC02A7AAL;
        long l12 = l11 ^ 0x3F76E531BD9CL;
        long l13 = l11 ^ 0x51C20199D03CL;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, new BlockHitResult(new Vec3d((double)blockPos.getX() + 0.5, (double)blockPos.up().getY(), (double)blockPos.getZ() + 0.0), Direction.UP, blockPos, false));
        return Unit.INSTANCE;
    }

    private static final Unit f(BlockPos blockPos) {
        long l10;
        long l11 = l10 = b ^ 0x11204163E1C4L;
        long l12 = l11 ^ 0x61EC4850FBF2L;
        long l13 = l11 ^ 0xF58ACF89652L;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, new BlockHitResult(new Vec3d((double)blockPos.getX() + 0.5, (double)blockPos.up().getY() + 0.125, (double)blockPos.getZ() + 0.5), Direction.UP, blockPos.up(), false));
        return Unit.INSTANCE;
    }

    private static final Unit P(SearchInvResult s12, BlockPos blockPos) {
        long l10;
        long l11 = l10 = b ^ 0x151AC91A8643L;
        long l12 = l11 ^ 0x2A7AEE8C72A0L;
        long l13 = l11 ^ 0x46797F9E1B87L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 56);
        int n12 = (int)(l13 << 40 >>> 40);
        long l14 = l11 ^ 0x208569795054L;
        ItemUtil.I.X(s12.I(), n10, (byte)n11, n12, u.I(l14), () -> BowMinecart.Q(blockPos));
        Item item = Items.TNT_MINECART;
        long cfr_ignored_0 = 0x2F6DE798F399A5B9L ^ l10;
        Intrinsics.checkNotNullExpressionValue(item, "TNT_MINECART");
        ItemUtil.I.Z(item, u.I(l14), () -> BowMinecart.f(blockPos), l12);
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
                        BowMinecart.b = KeyCombiner.a(-7112779151193076484L, 8228716114417858763L, MethodHandles.lookup().lookupClass()).a(114282100629080L);
                        EnumHolder135 = var20 = BowMinecart.b ^ 50703644296912L;
                        var22Fixall = EnumHolder135 ^ 66447653475359L;
                        var24_2 = EnumHolder135 ^ 15796709348332L;
                        var26_3 = EnumHolder135 ^ 3516765760938L;
                        BowMinecart.e = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[25];
                        var16_7 = 0;
                        var15_8 = "rT\u00ba\u0087\u00e2@\u0005U%\u00c7\n#\u00e9\u0007\u009a\u00a7\u00c0\u00ee\u0081\u009bK\u00bb0K`\u008f'K\u00ce\u00e4/\u00cd0\u0081\u0091\u00c1\u0083\u0016\u00af\u00b9t?9\u008a\u00ec\u00ec\u0002D9\u00cb\u0088%\u0014s\u00d6\u00e7\u0003k2\u0096O\u00e9\u0011\u00a3\u00c1\u008c\u009a\u0005\u00f9\u0087\u00d6+\u00a9\u0096\u00d9\u00b0\u00f5\u00a9\u001c\u00a5\u0097 4\u0084\u000ei\u00e0\u00d9\u00c7\u008d\u00b3!I\u00ab\u00fd\u00cb\u009b\u001d&$\u00d7V\u0010!&8!\u0083\u00e6c\u00f1~\u0018\u00cf0\u00cb\u00b1\u00eb\r\u0004\u0097\u00f0w\u009ei\u008f\u00e5\u0087\u0001ydCi\u00ff\u00e0*\u000e\n]\u0087/\u0012\u00e6_p\u00ea\u00c7G\u0090&i\u00a5\u00e4\u00fc\nxO\u0096\u00d8\u00a3\u00dd]\u0094\u0018\u00db\u0004\u00bd\u00b7.1\u00989\u008f\u00df\u00a7\u008f\u00ed\u0011v\u00a4\u00f7\u00e0\u001a\u00160\u0080\u001d\u0091\u0010\u00f6\u0006\\\u00ba(\u00de\u00b6S\u009a\u00ca-G\u007f\u00ab\u0006\u0081\u0010\u001f0\u00f8\u0011D\u00c1\u00a4M\u00b0^\u00c7\u00f5.\u0012\\? 8\u00c4\u00a0\u00fd\u00c1\u0017S\n\u00de\u0080h\u000fk\u00b1\u00d68\u00d5\u00af\u00f6j#O\u00e58\u00f6\u00fd\u0000,,wF\u00fb(\u00ea\u00ab#\u00f3\u00b4%\u00d2q*[\u0001\u00bc#\u0012\nPpF\u00b6\u000e\u00a7\u00f6S,\u0017\u00d4\u009d8\u00e2?\u0013\u008f\u00ba\u0005\u00a2\u009c\u00f9\u00e3\u00d2\u00f6  \u00dfe|\u001dJ4\u00a9\u00d2F\u00c0C\u00b7)j\u007f\u007fi\u001a\u00860\u00fe=@\u00fbs\u00ebw\u00dcS\u00e1\u00bb\u0010\u0091\u00be\u00bc)/\u00ac\u001a~\u00f6\u0083\u0003c\u00bf\u007ff\u00a7(\u00a2\n\u00d7\u00df\f\u00d8<P\t\u00c6i\u00ba2\u0003\u00da\u0097xt\u00f3S\u0085H\u00f2|\u008e\u00a6\u0097\u00dchT;\u00fb\u00aa5\u00f9|4Y\u0082\u0097\u0010>*M\u00ef\u0085\u0085Dq\u00ae\u001ef\u00c4\u00a4\u0003a2\u0018@EP\u008e^\u00bd\u0001lkG\u001b\u00fbn\u00fesMo\b\u00d5\u008f;e!\u00db\u0018%\u00c2z\u00b0S\u00de\t\u00f7\u00a20_\u00bc\u00fb\u00cbm\u001a`y;`Ero\u00c9\u0018K\u0006o\u00a4+\u0084\u00e6%9.\u00a6\u0098\u00947tx\u00b0#(\u00dfF\u00aef\u00cf \u00c8\b$[\u00fa\u00d5N\u008d@\u00aepF0\u0081\u009b\u00dd\u0010\u001b\u00d17\u00b3\u0092\u001exL\u00f3{\u0017\u001ad\u00a9_ 0\u00b1\u0080\u0092\u0089fm\u0099\u008e\u00d2R\u0000\u0098\u001e\u00fb\u001eBk4\u00ea\u00b2\u00b2`fE\u00b4\u001d%<\u00deby\u0018\u00a6\u009dyO\u0080\u0018BT\u00d6U#([\u00c5\u009b/<\u0007H&\b\u00b0\u0015\u00c7 \u00b18\u00d8\u00d0\u009aL\u00f2\u001ef\u00cf\u00cbXV>\u001b\"\u00bf\u00aa\u00e6\u00e4,-\u00cf\u00f4\u00d4q2x\u009b)\u00de5\u0010\u008c\u00f0\u00edK\u00a0\u0013w\u0086\u00f2\u00f7na\u0016:tA \u00e2\u008e\u00d2\u00d6\u00a1^\u0093\u00d5\u00ab\u00a6m\u0082\u00d3\u00df\u0005\u00fe\u00ea\u009c\u00d3\u00f4\u0082\u00c0,\u0018\u0091\b\u001e\u00a4\u0006p\u00ac\u00e1(\u00f2\n\u00d9~\u0099\u001cU<\u00a0CJ\u00db`Tc=\u00a0\u001c\u0096H[\u00f0\u0083K0\u009e\u00efw\u00ef~k\u00a9\u008f&\u00aa\u00b3A\u000f<\u00e7";
                        var17_9 = "rT\u00ba\u0087\u00e2@\u0005U%\u00c7\n#\u00e9\u0007\u009a\u00a7\u00c0\u00ee\u0081\u009bK\u00bb0K`\u008f'K\u00ce\u00e4/\u00cd0\u0081\u0091\u00c1\u0083\u0016\u00af\u00b9t?9\u008a\u00ec\u00ec\u0002D9\u00cb\u0088%\u0014s\u00d6\u00e7\u0003k2\u0096O\u00e9\u0011\u00a3\u00c1\u008c\u009a\u0005\u00f9\u0087\u00d6+\u00a9\u0096\u00d9\u00b0\u00f5\u00a9\u001c\u00a5\u0097 4\u0084\u000ei\u00e0\u00d9\u00c7\u008d\u00b3!I\u00ab\u00fd\u00cb\u009b\u001d&$\u00d7V\u0010!&8!\u0083\u00e6c\u00f1~\u0018\u00cf0\u00cb\u00b1\u00eb\r\u0004\u0097\u00f0w\u009ei\u008f\u00e5\u0087\u0001ydCi\u00ff\u00e0*\u000e\n]\u0087/\u0012\u00e6_p\u00ea\u00c7G\u0090&i\u00a5\u00e4\u00fc\nxO\u0096\u00d8\u00a3\u00dd]\u0094\u0018\u00db\u0004\u00bd\u00b7.1\u00989\u008f\u00df\u00a7\u008f\u00ed\u0011v\u00a4\u00f7\u00e0\u001a\u00160\u0080\u001d\u0091\u0010\u00f6\u0006\\\u00ba(\u00de\u00b6S\u009a\u00ca-G\u007f\u00ab\u0006\u0081\u0010\u001f0\u00f8\u0011D\u00c1\u00a4M\u00b0^\u00c7\u00f5.\u0012\\? 8\u00c4\u00a0\u00fd\u00c1\u0017S\n\u00de\u0080h\u000fk\u00b1\u00d68\u00d5\u00af\u00f6j#O\u00e58\u00f6\u00fd\u0000,,wF\u00fb(\u00ea\u00ab#\u00f3\u00b4%\u00d2q*[\u0001\u00bc#\u0012\nPpF\u00b6\u000e\u00a7\u00f6S,\u0017\u00d4\u009d8\u00e2?\u0013\u008f\u00ba\u0005\u00a2\u009c\u00f9\u00e3\u00d2\u00f6  \u00dfe|\u001dJ4\u00a9\u00d2F\u00c0C\u00b7)j\u007f\u007fi\u001a\u00860\u00fe=@\u00fbs\u00ebw\u00dcS\u00e1\u00bb\u0010\u0091\u00be\u00bc)/\u00ac\u001a~\u00f6\u0083\u0003c\u00bf\u007ff\u00a7(\u00a2\n\u00d7\u00df\f\u00d8<P\t\u00c6i\u00ba2\u0003\u00da\u0097xt\u00f3S\u0085H\u00f2|\u008e\u00a6\u0097\u00dchT;\u00fb\u00aa5\u00f9|4Y\u0082\u0097\u0010>*M\u00ef\u0085\u0085Dq\u00ae\u001ef\u00c4\u00a4\u0003a2\u0018@EP\u008e^\u00bd\u0001lkG\u001b\u00fbn\u00fesMo\b\u00d5\u008f;e!\u00db\u0018%\u00c2z\u00b0S\u00de\t\u00f7\u00a20_\u00bc\u00fb\u00cbm\u001a`y;`Ero\u00c9\u0018K\u0006o\u00a4+\u0084\u00e6%9.\u00a6\u0098\u00947tx\u00b0#(\u00dfF\u00aef\u00cf \u00c8\b$[\u00fa\u00d5N\u008d@\u00aepF0\u0081\u009b\u00dd\u0010\u001b\u00d17\u00b3\u0092\u001exL\u00f3{\u0017\u001ad\u00a9_ 0\u00b1\u0080\u0092\u0089fm\u0099\u008e\u00d2R\u0000\u0098\u001e\u00fb\u001eBk4\u00ea\u00b2\u00b2`fE\u00b4\u001d%<\u00deby\u0018\u00a6\u009dyO\u0080\u0018BT\u00d6U#([\u00c5\u009b/<\u0007H&\b\u00b0\u0015\u00c7 \u00b18\u00d8\u00d0\u009aL\u00f2\u001ef\u00cf\u00cbXV>\u001b\"\u00bf\u00aa\u00e6\u00e4,-\u00cf\u00f4\u00d4q2x\u009b)\u00de5\u0010\u008c\u00f0\u00edK\u00a0\u0013w\u0086\u00f2\u00f7na\u0016:tA \u00e2\u008e\u00d2\u00d6\u00a1^\u0093\u00d5\u00ab\u00a6m\u0082\u00d3\u00df\u0005\u00fe\u00ea\u009c\u00d3\u00f4\u0082\u00c0,\u0018\u0091\b\u001e\u00a4\u0006p\u00ac\u00e1(\u00f2\n\u00d9~\u0099\u001cU<\u00a0CJ\u00db`Tc=\u00a0\u001c\u0096H[\u00f0\u0083K0\u009e\u00efw\u00ef~k\u00a9\u008f&\u00aa\u00b3A\u000f<\u00e7".length();
                        var14_10 = 32;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = BowMinecart.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00da\u0004\u00e4\u00ea\b\u00d3\u0093#Y\u00b3A\u0005\u008b5\u0082\u00b4Z\u007f\u00d0$PF;Nn\u0017A\u009e\u0092\u0019\u009f&\u0018\u00e5\u009c\u00ef\u000bg\u0097E\u0089j&cO!\u00d6t\u00ef\u001c\u00ff\u00a1\u00c5\u00a4R\u00bf\u00cf";
                            var17_9 = "\u00da\u0004\u00e4\u00ea\b\u00d3\u0093#Y\u00b3A\u0005\u008b5\u0082\u00b4Z\u007f\u00d0$PF;Nn\u0017A\u009e\u0092\u0019\u009f&\u0018\u00e5\u009c\u00ef\u000bg\u0097E\u0089j&cO!\u00d6t\u00ef\u001c\u00ff\u00a1\u00c5\u00a4R\u00bf\u00cf".length();
                            var14_10 = 32;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = BowMinecart.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                BowMinecart.c = var18_6;
                BowMinecart.d = new String[25];
                BowMinecart.i = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[5];
                var3_16 = 0;
                var4_17 = "\u00c7\u009c\u00b7B\u00e7\u00fa\u000eJvdZ\u00a1,\u00ad\u0011\u0084\u00e0\u00e9w\tC\u00d7\u00c8\u0090";
                var5_18 = "\u00c7\u009c\u00b7B\u00e7\u00fa\u000eJvdZ\u00a1,\u00ad\u0011\u0084\u00e0\u00e9w\tC\u00d7\u00c8\u0090".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u008a\u00fc0Kl\u009d\rU%\u00ack\u009f*\u00ba\n\r";
                    var5_18 = "\u008a\u00fc0Kl\u009d\rU%\u00ack\u009f*\u00ba\n\r".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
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
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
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
        BowMinecart.f = var6_15;
        BowMinecart.g = new Integer[5];
        var28_23 = new KProperty[WatermarkWidget];
        2750672801994452486L ^ var20;
        2374252912809602853L ^ var20;
        var28_23[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowMinecart.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        1186994748176884853L ^ var20;
        5971140051644927399L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(BowMinecart.class, "selfDamageCheck", "getSelfDamageCheck()Z", 0));
        BowMinecart.N = var28_23;
        BowMinecart.u = new BowMinecart(var26_3);
        5910780665075213730L ^ var20;
        5200353733226628694L ^ var20;
        BowMinecart.J = SettingFactory.M((ModuleApi)BowMinecart.u, "switch", EnumHolder134.SILENT_FULL, null, null, 12, null, var22Fixall);
        1060827426219163809L ^ var20;
        5585775171806384494L ^ var20;
        BowMinecart.C = SettingFactory.R(BowMinecart.u, "check-self-damage", false, null, null, 12, var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x707F;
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
                throw new RuntimeException("su/catlean/BowMinecart", exception);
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
            BowMinecart.d[n11] = BowMinecart.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BowMinecart.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BowMinecart" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7601;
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
                throw new RuntimeException("su/catlean/BowMinecart", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BowMinecart.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BowMinecart.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BowMinecart" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BowMinecart.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BowMinecart.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

