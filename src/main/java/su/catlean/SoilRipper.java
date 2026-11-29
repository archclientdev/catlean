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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Comparator09;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;

public final class SoilRipper
extends ModuleBase {
    @NotNull
    public static final SoilRipper s;
    static final KProperty[] x;
    @NotNull
    private static final LambdaFn41 B;
    @NotNull
    private static final LambdaFn29 O;
    @NotNull
    private static final n R;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private SoilRipper(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x316FDB1D9FEFL;
        super(l11, (String)((Object)SoilRipper.b("v", (int)30772, (long)(0x691113041A12D56L ^ l10))), CategoryRegistry.m(), null, 4, null);
    }

    private final EnumHolder134 M(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x705B264F68FBL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)B.k((short)n11, this, x[0], (short)n12, n13));
    }

    private final void V(long l10, EnumHolder134 uw2) {
        long l11 = (l10 = b ^ l10) ^ 0x882B36F1C12L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        B.P(this, n10, x[0], (short)n11, (Object)uw2, (short)n12);
    }

    private final int v(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2F0D21AFC6CBL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n11, this, x[1], (short)n12, n13)).intValue();
    }

    private final void m(long l10, int n10) {
        long l11 = (l10 = b ^ l10) ^ 0x484641EA1937L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        O.P(this, n11, x[1], (short)n12, n10, (short)n13);
    }

    @Flow
    private final void M(PlayerUpdateEvent playerUpdateEvent) {
        block48: {
            Object object;
            Object object2;
            long l10;
            long l11;
            int n10;
            long l12;
            long l13;
            block47: {
                List list;
                block49: {
                    block46: {
                        boolean bl2;
                        block45: {
                            CallSite callSite;
                            int n11;
                            int n12;
                            int n13;
                            long l14;
                            block44: {
                                boolean bl3;
                                boolean bl4;
                                BlockPos blockPos;
                                boolean bl5;
                                Collection collection;
                                Iterable iterable;
                                boolean bl6;
                                block37: {
                                    long l15 = l13 = b ^ 0x3E0A83724B90L;
                                    l14 = l15 ^ 0x488C152EFBB0L;
                                    l12 = l15 ^ 0x5D1596F9CD14L;
                                    long l16 = l15 ^ 0x11496F3E0C45L;
                                    int n14 = (int)(l16 >>> 48);
                                    int n15 = (int)(l16 << 16 >>> 32);
                                    int n16 = (int)(l16 << 48 >>> 48);
                                    long l17 = l15 ^ 0xABFF4B5C1A4L;
                                    long l18 = l15 ^ 0x7CA1880BD1B6L;
                                    n13 = (int)(l18 >>> 48);
                                    n12 = (int)(l18 << 16 >>> 32);
                                    n11 = (int)(l18 << 48 >>> 48);
                                    long l19 = l15 ^ 0x7152BDBB49F0L;
                                    long l20 = l15 ^ 0x23F78FEB7F86L;
                                    int n17 = (int)(l20 >>> 48);
                                    int n18 = (int)(l20 << 16 >>> 32);
                                    int n19 = (int)(l20 << 48 >>> 48);
                                    long l21 = l15 ^ 0x6FF63DE2542DL;
                                    long l22 = l15 ^ 0x42F883B58F1L;
                                    n10 = (int)(l22 >>> 56);
                                    l11 = l22 << 8 >>> 8;
                                    l10 = l15 ^ 0x3CF56E551F8CL;
                                    callSite = ReflectionInterop.a("A", (long)5379158394709551700L, (long)l13);
                                    if (!R.z(this.v((short)n17, n18, (short)n19), l21)) break block48;
                                    object2 = InteractUtil.j.e(l17);
                                    bl6 = false;
                                    iterable = object2;
                                    collection = new ArrayList();
                                    bl5 = false;
                                    for (Object t10 : iterable) {
                                        block43: {
                                            int n20;
                                            block42: {
                                                block40: {
                                                    block41: {
                                                        block38: {
                                                            blockPos = (BlockPos)t10;
                                                            bl4 = false;
                                                            long cfr_ignoredFixall = 0x60072BA8822806D2L ^ l13;
                                                            Intrinsics.checkNotNullExpressionValue(Mc.i((char)n14, n15, (short)n16).getBlockState(blockPos).getBlock(), "getBlock(...)");
                                                            long cfr_ignored_2 = 0x5411A7DC23D89C10L ^ l13;
                                                            Intrinsics.checkNotNullExpressionValue(Mc.i((char)n14, n15, (short)n16).getBlockState(blockPos.up()).getBlock(), "getBlock(...)");
                                                            try {
                                                                Block block;
                                                                block39: {
                                                                    try {
                                                                        try {
                                                                            Block block2;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            bl3 = Intrinsics.areEqual(block2, Blocks.GRASS_BLOCK);
                                                                                            if (callSite == null) break block37;
                                                                                            if (callSite == null) break block38;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                                                        }
                                                                                        if (bl3) break block39;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                                                    }
                                                                                    n20 = Intrinsics.areEqual(block2, Blocks.DIRT);
                                                                                    if (callSite == null) break block38;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                                                }
                                                                                if (n20 != 0) break block39;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                                            }
                                                                            n20 = Intrinsics.areEqual(block2, Blocks.DIRT_PATH) ? 1 : 0;
                                                                            if (callSite == null) break block38;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                                        }
                                                                        if (n20 == 0) break block40;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                                    }
                                                                }
                                                                n20 = Intrinsics.areEqual(block, Blocks.AIR);
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite == null) break block41;
                                                                if (n20 == 0) break block40;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                            }
                                                            double d10 = Mc.f(l19).getEyePos().distanceTo(blockPos.toCenterPos().add(0.0, 0.5, 0.0)) - Mc.f(l19).getBlockInteractionRange();
                                                            n20 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                        }
                                                    }
                                                    try {
                                                        if (callSite == null) break block42;
                                                        if (n20 >= 0) break block40;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                                    }
                                                    n20 = 1;
                                                    break block42;
                                                }
                                                n20 = 0;
                                            }
                                            try {
                                                if (callSite == null) break block43;
                                                if (n20 == 0) continue;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                            }
                                            n20 = collection.add(t10) ? 1 : 0;
                                        }
                                        if (callSite != null) continue;
                                        break;
                                    }
                                    object2 = (List)collection;
                                    bl6 = false;
                                    iterable = object2;
                                    collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(object2, (int)SoilRipper.c("v", (int)27373, (long)(0xCD2F1256B2433B0L ^ l13))));
                                    bl3 = false;
                                }
                                bl5 = bl3;
                                for (Object t10 : iterable) {
                                    blockPos = (BlockPos)t10;
                                    Collection collectioPhaseWidget = collection;
                                    bl4 = false;
                                    try {
                                        collectioPhaseWidget.add(new BlockHitResult(blockPos.toCenterPos().add(0.0, 0.5, 0.0), Direction.UP, blockPos, false));
                                        if (callSite != null) {
                                            if (callSite != null) continue;
                                            break;
                                        }
                                        break block44;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                    }
                                }
                                object2 = (List)collection;
                                bl6 = false;
                            }
                            list = CollectionsKt.sortedWith(object2, new Comparator09());
                            object2 = ItemUtil.I.M(SoilRipper::R, l14, this.M((short)n13, n12, (char)n11));
                            try {
                                try {
                                    try {
                                        bl2 = list.isEmpty();
                                        if (callSite == null) break block45;
                                        if (bl2) break block46;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                    }
                                    object = object2;
                                    if (callSite == null) break block47;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                                }
                                bl2 = ((SearchInvResult)object).y();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5375315698199471043L, (long)l13);
                            }
                        }
                        if (bl2) break block49;
                    }
                    return;
                }
                object = CollectionsKt.first(list);
            }
            BlockHitResult blockHitResult = (BlockHitResult)object;
            Vec3d vec3d = blockHitResult.getPos();
            long cfr_ignored_3 = 0x6EC6F0E7BC8724FDL ^ l13;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getLocation(...)");
            Vec3d vec3d2 = vec3d;
            InputManager.Z.l(l12, new LambdaFn23(Rotation.g.Q((byte)n10, l11, vec3d2), l10, 0, () -> SoilRipper.W((SearchInvResult)object2, blockHitResult), WatermarkWidget, null));
        }
    }

    private static final boolean R(ItemStack itemStack) {
        long l10 = b ^ 0x4FC4E6390E8BL;
        long cfr_ignored_0 = 0x3634B6265E400AF8L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return itemStack.getItem() instanceof HoeItem;
    }

    private static final Unit G(BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = b ^ 0x2E09B2A3DAB1L;
        long l12 = l11 ^ 0xFE568C2B571L;
        long l13 = l11 ^ 0x61518C6AD8D1L;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        return Unit.INSTANCE;
    }

    private static final Unit W(SearchInvResult s12, BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = b ^ 0x4297A8069CFFL;
        long l12 = l11 ^ 0x3CA37F06D9L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x40D4CDD074CDL;
        int n13 = (int)(l13 >>> 32);
        int n14 = (int)(l13 << 32 >>> 56);
        int n15 = (int)(l13 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n13, (byte)n14, n15, s.M((short)n10, n11, (char)n12), () -> SoilRipper.G(blockHitResult));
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
                        SoilRipper.b = KeyCombiner.a(-5097163780637326651L, 7035073730781456022L, MethodHandles.lookup().lookupClass()).a(152903151232792L);
                        EnumHolder135 = var20 = SoilRipper.b ^ 132566505669743L;
                        var22Fixall = EnumHolder135 ^ 51166290504291L;
                        var24_2 = EnumHolder135 ^ 65708844491606L;
                        Proxy = EnumHolder135 ^ 22588307879265L;
                        var26_3 = (int)(Proxy >>> 48);
                        var27_4 = (int)(Proxy << 16 >>> 32);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 34230761963772L;
                        SoilRipper.e = new HashMap<K, V>(13);
                        var11_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_8 = 1; var12_8 < 8; ++var12_8) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_8] = (byte)(var20 << var12_8 * 8 >>> 56);
                        }
                        var11_7.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_9 = new String[11];
                        var16_10 = 0;
                        var15_11 = "\u00aar\u00c0\u00b4\u0095\u009e\u00f8c\u00eb\u00d0\u00c4\u00f0xj\u00d9\u0004y7\u00a7a\u0082\u0094\u00e2pt\u00e4sD\u008c\u0087 \u00fc(\u0004\u009d\u00b7\u00ae\u00fe\u009e\u008f\u0002\u00bct\u00df\u00b3\u00e9\u00959\u00d5g\u00b3\u00b6.M\u0083\u00e4Rj\u000f\u00c4C\u0082i\u0095\u00f2\u00e3?\u000bh\u00ec\u00c3\u000fv0s\u00dc\u00c6S\\>B\b\u00b2\u0081\u00e0]o^tX_\u00d8\u0014i\r\u00ff\u0090\u00a68\u00d0\u00ca\f\u00a6\u00be\b;\u008b\u00cd\u00b7-\u00e5(\u00b5\u00fb\u0092H\u00c7\u0091\u00a0\u009c\u0082p\u0010!\u008aZ\u00c7\u00ccHnb~)\u0012\u00b6c:&z {\u00a5\u0085S\u00a0\u00bcF\u0015j\tyTi\u00cbw\u0017\u00ed\u00aeL\\\u00bc\u0013\u0093\u0006\u00b4\u00f4r\u00e2W\u00c5\u00d9x\u0010R\u00ad\u00e8\u000efBT\r\b\u00bc\u00b0\u00e6\u00ce\u00ed\u00dd%\u0018\u00d7\u0010)ZH\u00c0\u008dw\n\u00c1\f\u00e6\u0013\u00d3\n}f\u00d25\u00dc\u0084\u00d9\u0019\u00aa 4\u00dfZ\u00d6\u00a7\u0098\u00ab\u00e7\u00ad^]\u00f1!\u0089\u00ea\u0082*)\u00a5\u0084\u0082?\u0091OKJ:&\u0006\u00fe\u001a\n\u0010\u000b\u00b8:\u001d\u0017\u009a-\u0007\u00e7\u007f\u00ca\u009785\u00e1\u007f";
                        var17_12 = "\u00aar\u00c0\u00b4\u0095\u009e\u00f8c\u00eb\u00d0\u00c4\u00f0xj\u00d9\u0004y7\u00a7a\u0082\u0094\u00e2pt\u00e4sD\u008c\u0087 \u00fc(\u0004\u009d\u00b7\u00ae\u00fe\u009e\u008f\u0002\u00bct\u00df\u00b3\u00e9\u00959\u00d5g\u00b3\u00b6.M\u0083\u00e4Rj\u000f\u00c4C\u0082i\u0095\u00f2\u00e3?\u000bh\u00ec\u00c3\u000fv0s\u00dc\u00c6S\\>B\b\u00b2\u0081\u00e0]o^tX_\u00d8\u0014i\r\u00ff\u0090\u00a68\u00d0\u00ca\f\u00a6\u00be\b;\u008b\u00cd\u00b7-\u00e5(\u00b5\u00fb\u0092H\u00c7\u0091\u00a0\u009c\u0082p\u0010!\u008aZ\u00c7\u00ccHnb~)\u0012\u00b6c:&z {\u00a5\u0085S\u00a0\u00bcF\u0015j\tyTi\u00cbw\u0017\u00ed\u00aeL\\\u00bc\u0013\u0093\u0006\u00b4\u00f4r\u00e2W\u00c5\u00d9x\u0010R\u00ad\u00e8\u000efBT\r\b\u00bc\u00b0\u00e6\u00ce\u00ed\u00dd%\u0018\u00d7\u0010)ZH\u00c0\u008dw\n\u00c1\f\u00e6\u0013\u00d3\n}f\u00d25\u00dc\u0084\u00d9\u0019\u00aa 4\u00dfZ\u00d6\u00a7\u0098\u00ab\u00e7\u00ad^]\u00f1!\u0089\u00ea\u0082*)\u00a5\u0084\u0082?\u0091OKJ:&\u0006\u00fe\u001a\n\u0010\u000b\u00b8:\u001d\u0017\u009a-\u0007\u00e7\u007f\u00ca\u009785\u00e1\u007f".length();
                        var14_13 = 32;
                        var13_14 = -1;
lbl29:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_14;
                            EnumHolder137 = var15_11.substring(EnumHolder136, EnumHolder136 + var14_13);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl34:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = SoilRipper.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "\u00c6\u00d0\u00d6@#\u0081\u0082\u0084\u00fe\u00cbk\u00cd!\u008bP\u00fd\u00c9\u0014\u00f5[\u008fv}\u0018\u0010<\u00e8w\u00fe$\u001d\u00f9J\u00d2\u0016\u00bc\u0006hc\u0005\u00c6";
                            var17_12 = "\u00c6\u00d0\u00d6@#\u0081\u0082\u0084\u00fe\u00cbk\u00cd!\u008bP\u00fd\u00c9\u0014\u00f5[\u008fv}\u0018\u0010<\u00e8w\u00fe$\u001d\u00f9J\u00d2\u0016\u00bc\u0006hc\u0005\u00c6".length();
                            var14_13 = 24;
                            var13_14 = -1;
lbl43:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_14;
                                EnumHolder137 = var15_11.substring(RenderUtil08, RenderUtil08 + var14_13);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl48:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = SoilRipper.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_15 = var11_7.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl60:
                        // 1 sources

                        ** continue;
                    }
                }
                SoilRipper.c = var18_9;
                SoilRipper.d = new String[11];
                SoilRipper.i = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v11 = v11;
                    v11[var1_17] = (byte)(var20 << var1_17 * 8 >>> 56);
                }
                var0_16.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[4];
                var3_19 = 0;
                var4_20 = "\u00ac\u0096\u00f03\u00a3\u00c1\u00e0\u00f7\u00aa\u001b\u00b4\u0097\rP\u0012D";
                var5_21 = "\u00ac\u0096\u00f03\u00a3\u00c1\u00e0\u00f7\u00aa\u001b\u00b4\u0097\rP\u0012D".length();
                var2_22 = 0;
                while (true) {
                    var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                    v12 = var6_18;
                    v13 = var3_19++;
                    v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl87:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = "w\u0087O\u0001\u00d7\u00fbK\u00dfeN>\u0096\u0083/\u00d9*";
                    var5_21 = "w\u0087O\u0001\u00d7\u00fbK\u00dfeN>\u0096\u0083/\u00d9*".length();
                    var2_22 = 0;
                    while (true) {
                        var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                        v12 = var6_18;
                        v13 = var3_19++;
                        v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl100:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_22 < var5_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v14;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v16 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl113:
                // 1 sources

                ** continue;
            }
        }
        SoilRipper.f = var6_18;
        SoilRipper.g = new Integer[4];
        var31_26 = new KProperty[WatermarkWidget];
        7509416428375193973L ^ var20;
        8052125864908413358L ^ var20;
        var31_26[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(SoilRipper.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        7967638955590534587L ^ var20;
        1798446558469225909L ^ var20;
        var31_26[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(SoilRipper.class, "delay", "getDelay()I", 0));
        SoilRipper.x = var31_26;
        SoilRipper.s = new SoilRipper(var29_6);
        8803996221882189896L ^ var20;
        SoilRipper.B = SettingFactory.M((ModuleApi)SoilRipper.s, "switch", EnumHolder134.SILENT_FULL, null, null, (int)SoilRipper.c("v", (int)22858, (long)(1596297121852887019L ^ var20)), null, var24_2);
        SoilRipper.O = SettingFactory.o(SoilRipper.s, (String)SoilRipper.b("v", (int)5769, (long)(1687765631508284286L ^ var20)), 0, new IntRange(0, (int)SoilRipper.c("v", (int)31042, (long)(7895340665908015074L ^ var20))), var22Fixall, null, null, (int)SoilRipper.c("v", (int)8125, (long)(6899349195493984542L ^ var20)), null);
        SoilRipper.R = new ReflectionUtil98((char)var26_3, var27_4, (char)var28_5);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x51F8;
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
                throw new RuntimeException("su/catlean/SoilRipper", exception);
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
            SoilRipper.d[n11] = SoilRipper.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SoilRipper.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SoilRipper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x12A6;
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
                throw new RuntimeException("su/catlean/SoilRipper", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SoilRipper.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SoilRipper.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SoilRipper" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SoilRipper.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SoilRipper.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

