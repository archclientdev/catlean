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

import java.awt.Color;
import java.lang.invoke.CallSite;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.EntityUtil17;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.NoDelay;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn43;

public final class AirPlace
extends ModuleBase {
    @NotNull
    public static final AirPlace b;
    static final KProperty[] x;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final LambdaFn33 K;
    @NotNull
    private static final LambdaFn43 L;
    @Nullable
    private static BlockHitResult N;
    private static int A;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private AirPlace(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1F8E3A0433C3L;
        long cfr_ignored_0 = 0x52591C3F4AFED1CCL ^ l10;
        super(l11, "air-place", CategoryRegistry.e(), null, 4, null);
    }

    public final boolean A(long l10) {
        boolean bl2;
        long l11 = (l10 = c ^ l10) ^ 0x43098C0BB9FCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)5379471686440840940L, (long)l10);
        try {
            bl2 = (Boolean)y.k((short)n10, this, x[0], (short)n11, n12);
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)5336196612334717366L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private final float x(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ c;
        long l12 = l11 ^ 0x3B8DD063F8E4L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)K.k((short)n11, this, x[1], (short)n12, n13)).floatValue();
    }

    private final Color H(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x66941885BD5FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)L.k((short)n10, this, x[WatermarkWidget], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void C(PlayerUpdateEvent var1Fixall) {
        block58: {
            block68: {
                block67: {
                    block69: {
                        block66: {
                            block63: {
                                block65: {
                                    block64: {
                                        block62: {
                                            block61: {
                                                block59: {
                                                    block60: {
                                                        block57: {
                                                            block55: {
                                                                block56: {
                                                                    block54: {
                                                                        block53: {
                                                                            block52: {
                                                                                block51: {
                                                                                    EnumHolder135 = var2_2 = AirPlace.c ^ 7241670257897L;
                                                                                    Proxy = EnumHolder135 ^ 133676377062434L;
                                                                                    var4_3 = (int)(Proxy >>> 48);
                                                                                    var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                    var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                    var7_6 = EnumHolder135 ^ 88514135945527L;
                                                                                    var9_7 = EnumHolder135 ^ 28072552003991L;
                                                                                    var11_8 = EnumHolder135 ^ 131102850487351L;
                                                                                    ShaderManager = EnumHolder135 ^ 64985749260612L;
                                                                                    var13_9 = (int)(ShaderManager >>> 48);
                                                                                    var14_10 = (int)(ShaderManager << 16 >>> 48);
                                                                                    var15_11 = (int)(ShaderManager << 32 >>> 32);
                                                                                    var16_12 = EnumHolder135 ^ 131321646262216L;
                                                                                    var18_13 = EnumHolder135 ^ 124537209227082L;
                                                                                    var20_14 = EnumHolder135 ^ 18975660726281L;
                                                                                    var22_15 = EnumHolder135 ^ 6312794181207L;
                                                                                    Internal36 = EnumHolder135 ^ 17505892165328L;
                                                                                    var24_16 = (int)(Internal36 >>> 32);
                                                                                    var25_17 = Internal36 << 32 >>> 32;
                                                                                    ReflectionUtil156 = EnumHolder135 ^ 121975785137465L;
                                                                                    var27_18 = (int)(ReflectionUtil156 >>> 48);
                                                                                    var28_19 = ReflectionUtil156 << 16 >>> 16;
                                                                                    var30_20 = ReflectionInterop.a("A", (long)8798803688682806864L, (long)var2_2);
                                                                                    try {
                                                                                        EnumHolder136 = AirPlace.A;
                                                                                        if (var30_20 != null) break block51;
                                                                                        if (EnumHolder136 <= 0) break block52;
                                                                                    }
                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    EnumHolder136 = AirPlace.A;
                                                                                }
                                                                                var31_21 = EnumHolder136;
                                                                                AirPlace.A = var31_21 + -1;
                                                                            }
                                                                            ReflectionUtil157 = Mc.H((short)var13_9, (short)var14_10, var15_11).getCameraEntity();
                                                                            Intrinsics.checkNotNull(ReflectionUtil157);
                                                                            RenderUtil08 = ReflectionUtil157.raycast((double)this.x(var24_16, var25_17), 0.0f, false);
                                                                            4543807828053816057L ^ var2_2;
                                                                            Intrinsics.checkNotNullExpressionValue(RenderUtil08, "pick(...)");
                                                                            var31_22 = RenderUtil08;
                                                                            try {
                                                                                try {
                                                                                    ItemUtil10 = var31_22;
                                                                                    if (var30_20 != null) break block53;
                                                                                    if (ItemUtil10 instanceof BlockHitResult) {
                                                                                    }
                                                                                    ** GOTO lbl72
                                                                                }
                                                                                catch (NumberFormatException v10) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                ItemUtil10 = var31_22;
                                                                            }
                                                                            catch (NumberFormatException v11) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            AirPlace.N = (BlockHitResult)ItemUtil10;
                                                                            if (var30_20 == null) break block54;
lbl72:
                                                                            // WatermarkWidget sources

                                                                            return;
                                                                        }
                                                                        catch (NumberFormatException v12) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        v13 = Mc.i((char)var4_3, var5_4, (short)var6_5);
                                                                        v14 = AirPlace.N;
                                                                        Intrinsics.checkNotNull(v14);
                                                                        v15 = v13.getBlockState(v14.getBlockPos()).getBlock().equals((Object)Blocks.AIR);
                                                                        if (var30_20 != null) break block55;
                                                                        if (v15 != 0) break block56;
                                                                    }
                                                                    catch (NumberFormatException v16) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    return;
                                                                }
                                                                v15 = Mc.f(var9_7).getMainHandStack().getItem() instanceof BlockItem;
                                                            }
                                                            var32_23 = v15;
                                                            var33_24 = Mc.f(var9_7).getOffHandStack().getItem() instanceof BlockItem;
                                                            try {
                                                                v17 = Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.useKey.isPressed();
                                                                if (var30_20 != null) break block57;
                                                                if (v17 == 0) break block58;
                                                            }
                                                            catch (NumberFormatException v18) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v17 = var32_23;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var30_20 != null) break block59;
                                                                    if (v17 != 0) break block60;
                                                                }
                                                                catch (NumberFormatException v19) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v17 = var33_24;
                                                                if (var30_20 != null) break block59;
                                                            }
                                                            catch (NumberFormatException v20) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v17 == 0) break block58;
                                                        }
                                                        catch (NumberFormatException v21) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v17 = AirPlace.A;
                                                }
                                                try {
                                                    try {
                                                        if (var30_20 != null) break block61;
                                                        if (v17 > 0) break block58;
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v17 = (int)this.A(var16_12);
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (var30_20 != null) break block62;
                                                if (v17 != 0) {
                                                }
                                                ** GOTO lbl204
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            v17 = var32_23;
                                        }
                                        try {
                                            v25 = v17 != 0 ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                        }
                                        catch (NumberFormatException v26) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            5389103848230408461L ^ var2_2;
                                            EntityUtil17.f(v25, 0.0f, 0.0f, (char)var27_18, 6, var28_19, null);
                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var20_14);
                                            v27 = Mc.r(var11_8);
                                            v28 = Mc.f(var9_7);
                                            v29 = var32_23 != 0 ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                        }
                                        catch (NumberFormatException v30) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            v31 = AirPlace.N;
                                            Intrinsics.checkNotNull(v31);
                                            v27.interactBlock(v28, v29, v31);
                                            v32 = Mc.f(var9_7);
                                            v33 = var32_23 != 0 ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                        }
                                        catch (NumberFormatException v34) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            v32.swingHand(v33);
                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var20_14);
                                            v35 = Mc.f(var9_7);
                                            v36 = var32_23 != 0 ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                        }
                                        catch (NumberFormatException v37) {
                                            throw new NumberFormatException();
                                        }
                                        try {
                                            try {
                                                v35.swingHand(v36);
                                                if (var30_20 == null) break block63;
lbl204:
                                                // WatermarkWidget sources

                                                v38 = Mc.r(var11_8);
                                                v39 = Mc.f(var9_7);
                                                if (var32_23 == 0) break block64;
                                            }
                                            catch (NumberFormatException v40) {
                                                throw new NumberFormatException();
                                            }
                                            v41 = Hand.MAIN_HAND;
                                            break block65;
                                        }
                                        catch (NumberFormatException v42) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v41 = Hand.OFF_HAND;
                                }
                                try {
                                    v43 = AirPlace.N;
                                    Intrinsics.checkNotNull(v43);
                                    v38.interactBlock(v39, v41, v43);
                                    v44 = Mc.f(var9_7);
                                    v45 = var32_23 != 0 ? Hand.MAIN_HAND : Hand.OFF_HAND;
                                }
                                catch (NumberFormatException v46) {
                                    throw new NumberFormatException();
                                }
                                v44.swingHand(v45);
                            }
                            try {
                                try {
                                    v47 = NoDelay.R.Z(var18_13);
                                    if (var30_20 != null) break block66;
                                    if (v47 == 0) break block67;
                                }
                                catch (NumberFormatException v48) {
                                    throw new NumberFormatException();
                                }
                                v47 = (int)NoDelay.R.U(var7_6);
                            }
                            catch (NumberFormatException v49) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (var30_20 != null) break block68;
                                    if (v47 != 0) break block69;
                                }
                                catch (NumberFormatException v50) {
                                    throw new NumberFormatException();
                                }
                                v47 = (int)NoDelay.R.k(var22_15);
                                if (var30_20 != null) break block68;
                            }
                            catch (NumberFormatException v51) {
                                throw new NumberFormatException();
                            }
                            if (v47 == 0) break block67;
                        }
                        catch (NumberFormatException v52) {
                            throw new NumberFormatException();
                        }
                    }
                    v47 = 0;
                    break block68;
                }
                v47 = 4;
            }
            AirPlace.A = v47;
        }
    }

    @Flow
    private final void C(Render3DEvent render3DEvent) {
        block10: {
            boolean bl2;
            Box box;
            long l10;
            long l11;
            long l12;
            long l13;
            block13: {
                block12: {
                    boolean bl3;
                    CallSite callSite;
                    block11: {
                        BlockHitResult blockHitResult;
                        long l14;
                        long l15 = l14 = c ^ 0x377A72C9FA36L;
                        long l16 = l15 ^ 0x487F931F2AFDL;
                        int n10 = (int)(l16 >>> 48);
                        int n11 = (int)(l16 << 16 >>> 32);
                        int n12 = (int)(l16 << 48 >>> 48);
                        long l17 = l15 ^ 0x2864419A6F48L;
                        l13 = l15 ^ 0x631E477AB5B4L;
                        l12 = l15 ^ 0x54DCBDE3FED7L;
                        l11 = l15 ^ 0x10531E0D299CL;
                        l10 = l15 ^ 0x70757CDA5953L;
                        callSite = ReflectionInterop.a("A", (long)7837548381675374735L, (long)l14);
                        try {
                            if (callSite != null) break block10;
                            blockHitResult = N;
                            if (blockHitResult == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        BlockHitResult blockHitResult2 = blockHitResult;
                        boolean bl4 = false;
                        boolean bl5 = Mc.f(l17).getMainHandStack().getItem() instanceof BlockItem;
                        bl3 = Mc.f(l17).getOffHandStack().getItem() instanceof BlockItem;
                        box = new Box(blockHitResult2.getBlockPos());
                        try {
                            bl2 = Mc.i((char)n10, n11, (short)n12).getBlockState(blockHitResult2.getBlockPos()).getBlock().equals((Object)Blocks.AIR);
                            if (callSite != null) break block11;
                            if (!bl2) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = bl5;
                    }
                    try {
                        try {
                            try {
                                if (callSite != null) break block10;
                                if (bl2) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = bl3;
                            if (callSite != null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (bl2) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                return;
            }
            ProjectionUtil.Y(ProjectionUtil.A, box, b.H(l13), null, 4, null, l11);
            bl2 = ProjectionUtil.B(ProjectionUtil.A, box, RenderUtil.E.e(l12, b.H(l13), 1.0f), null, 4, null, l10);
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
                        AirPlace.c = KeyCombiner.a(4864142659304017251L, 6248584568025495851L, MethodHandles.lookup().lookupClass()).a(26673120744696L);
                        EnumHolder135 = var20 = AirPlace.c ^ 47751432089522L;
                        var22Fixall = EnumHolder135 ^ 108011669325581L;
                        var24_2 = EnumHolder135 ^ 103664961168497L;
                        var26_3 = EnumHolder135 ^ 11319527315558L;
                        var28_4 = EnumHolder135 ^ 66000114443588L;
                        AirPlace.f = new HashMap<K, V>(13);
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
                        var18_7 = new String[11];
                        var16_8 = 0;
                        var15_9 = "\u0097\u0006\u00f2/G\u0097\u0014\u00cc\u00a12\u009d\u0017]\u00eb\u00cd\u00aaH\u009a\u00a8I\u00ee\u00a1\u00f5Y\u0010\u00fc\u0003\u00fe\u00b1l\u008en\u0094u\u00f7\u00ba\u00bbQ\u0016\u00a6E\u0018\u00adn\u00f5W-\u001eh\u00c7\u0095\u00ae\u009f\u00ecU\u00870|4\u00edtP\u00d0b\u00b8P\u0010\u00a9}H\u009f\u000f\u00c7Y\u00a5]\u00b7\u00ab\u00f7_\u00ef\u0013A\u0010\u008d\u00a4\u00b3\n\u0000\u00d6\u0098q\u0097L2\u00ba\u0095$@\u00068\u00d2K\u0091<,\u0011\u00a7\u00ce\u00e9x\u00b3BIi\u000e\u00ac\u00f8\u00d6_\u00e2\u00a9\u00bf\u00de\u00e4\u0090]\u00d2T\u00af\u00e6}\u00f57\u00a9\u00b9}\u00e3\u00aa\u00e0#\u00a9\u00c1\u0089=\u00a2vX\u00ff1/\u00d7\n)Rv\u0016\u00100DD\u00bblbQ\u0012\u00a9\u00ad\u00fd\u00bc\u0083l\u008a\u00f9\u0018v\u0007C\u00bbF\u00f1\u00b0\u00e3\u00c5G\u0087\u00de5\u008bz\u0001^\u00f3\u009e\u00a3\u0082H\u00c3\\ .\u0095\u00afiVs\u00ef\u00aa\u00a4\u00a2\u00b5Q\u00f3\u00f1\u00d8\u00dd\u00f6\u00b3\u00d0M\u00b35\u0089Qe\u00f9\u001a\u00a6\u00f5>\u00f40";
                        var17_10 = "\u0097\u0006\u00f2/G\u0097\u0014\u00cc\u00a12\u009d\u0017]\u00eb\u00cd\u00aaH\u009a\u00a8I\u00ee\u00a1\u00f5Y\u0010\u00fc\u0003\u00fe\u00b1l\u008en\u0094u\u00f7\u00ba\u00bbQ\u0016\u00a6E\u0018\u00adn\u00f5W-\u001eh\u00c7\u0095\u00ae\u009f\u00ecU\u00870|4\u00edtP\u00d0b\u00b8P\u0010\u00a9}H\u009f\u000f\u00c7Y\u00a5]\u00b7\u00ab\u00f7_\u00ef\u0013A\u0010\u008d\u00a4\u00b3\n\u0000\u00d6\u0098q\u0097L2\u00ba\u0095$@\u00068\u00d2K\u0091<,\u0011\u00a7\u00ce\u00e9x\u00b3BIi\u000e\u00ac\u00f8\u00d6_\u00e2\u00a9\u00bf\u00de\u00e4\u0090]\u00d2T\u00af\u00e6}\u00f57\u00a9\u00b9}\u00e3\u00aa\u00e0#\u00a9\u00c1\u0089=\u00a2vX\u00ff1/\u00d7\n)Rv\u0016\u00100DD\u00bblbQ\u0012\u00a9\u00ad\u00fd\u00bc\u0083l\u008a\u00f9\u0018v\u0007C\u00bbF\u00f1\u00b0\u00e3\u00c5G\u0087\u00de5\u008bz\u0001^\u00f3\u009e\u00a3\u0082H\u00c3\\ .\u0095\u00afiVs\u00ef\u00aa\u00a4\u00a2\u00b5Q\u00f3\u00f1\u00d8\u00dd\u00f6\u00b3\u00d0M\u00b35\u0089Qe\u00f9\u001a\u00a6\u00f5>\u00f40".length();
                        var14_11 = 24;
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
                            var18_7[var16_8++] = AirPlace.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00a0\u0004\u0080y\u008a\u00c2\u0086m\u0098\u008c\u0019\\\u0093:|\u008f\u008aP\u00bf\u008f'\u00eb\u00c3\u0013\u0010n\u000f\u00b2\u00c2\u00d1j\u00f6\u00fe\u00fc\u00b7\u00a4\u00baf?\u00eb\u0004";
                            var17_10 = "\u00a0\u0004\u0080y\u008a\u00c2\u0086m\u0098\u008c\u0019\\\u0093:|\u008f\u008aP\u00bf\u008f'\u00eb\u00c3\u0013\u0010n\u000f\u00b2\u00c2\u00d1j\u00f6\u00fe\u00fc\u00b7\u00a4\u00baf?\u00eb\u0004".length();
                            var14_11 = 24;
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
                            var18_7[var16_8++] = AirPlace.b(var19_13).intern();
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
                AirPlace.d = var18_7;
                AirPlace.e = new String[11];
                AirPlace.k = new HashMap<K, V>(13);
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
                var6_16 = new long[8];
                var3_17 = 0;
                var4_18 = "C\u0012_\u00dd\u00fb\u009a\u0085#\u00eey[\u00ac\u00a7\u00fa\u0019\u0094\u00eb\u0080\u00fa\u00bd1\u007f)\u00bfi\u0081V\u00d3\u00eb\u00fa\u00af\u00f5\u00d6`\u00ba\u00c2\u00f7]OBFSTR\u00ac\u00f4n\u00a8q\u00d3\u00ce\u00d0";
                var5_19 = "C\u0012_\u00dd\u00fb\u009a\u0085#\u00eey[\u00ac\u00a7\u00fa\u0019\u0094\u00eb\u0080\u00fa\u00bd1\u007f)\u00bfi\u0081V\u00d3\u00eb\u00fa\u00af\u00f5\u00d6`\u00ba\u00c2\u00f7]OBFSTR\u00ac\u00f4n\u00a8q\u00d3\u00ce\u00d0".length();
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
                    var4_18 = "\u000f M\u0085\u00a2\u00bd\u00f2c\u00b8*i\u0016\u0080s\u00b4\u001d";
                    var5_19 = "\u000f M\u0085\u00a2\u00bd\u00f2c\u00b8*i\u0016\u0080s\u00b4\u001d".length();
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
        AirPlace.g = var6_16;
        AirPlace.i = new Integer[8];
        var30_24 = new KProperty[3];
        7039974243378631352L ^ var20;
        4528969267366298307L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(AirPlace.class, "bypass", "getBypass()Z", 0));
        5790094044109215688L ^ var20;
        5484413184186445799L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(AirPlace.class, "range", "getRange()F", 0));
        1922378453294864304L ^ var20;
        6976051403029564341L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AirPlace.class, "color", "getColor()Ljava/awt/Color;", 0));
        AirPlace.x = var30_24;
        AirPlace.b = new AirPlace(var22Fixall);
        6121842158168634509L ^ var20;
        481244043274135839L ^ var20;
        AirPlace.y = SettingFactory.R(AirPlace.b, "2b2t", true, null, null, 12, var26_3, null);
        2369477083576157095L ^ var20;
        6131850104923461476L ^ var20;
        AirPlace.K = SettingFactory.g(AirPlace.b, "range", 5.0f, RangesKt.rangeTo(0.0f, 6.0f), null, null, 24, var24_2, null);
        5990567948227185460L ^ var20;
        9206344773543179283L ^ var20;
        3169550790111443713L ^ var20;
        1070359342523725980L ^ var20;
        8215033802406814290L ^ var20;
        4314715682711861242L ^ var20;
        AirPlace.L = SettingFactory.F(AirPlace.b, "fill--color", new Color(100, 50, 255, 50), null, null, 12, var28_4, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6D45;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/AirPlace", exception);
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
            AirPlace.e[n11] = AirPlace.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AirPlace.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AirPlace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x62A4;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AirPlace", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AirPlace.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AirPlace.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AirPlace" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AirPlace.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AirPlace.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

