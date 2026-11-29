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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.MinecraftAccessor;
import su.catlean.ReflectionUtil98;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn30;
import su.catlean.BooleanSetting;

public final class AnchorBind
extends ModuleBase {
    @NotNull
    public static final AnchorBind N;
    static final KProperty[] z;
    @NotNull
    private static final LambdaFn29 O;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final LambdaFn30 Y;
    @NotNull
    private static n U;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private AnchorBind(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3DBCC59017DDL;
        super(l11, (String)((Object)AnchorBind.b("b", (int)14391, (long)(0x507B5B1D75031AF5L ^ l10))), CategoryRegistry.w(), null, 4, null);
    }

    private final int W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x239D1119DA18L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, z[0], (short)n11, n12)).intValue();
    }

    private final boolean G(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x1CB592AF5617L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n12, this, z[1], (short)n13, n14);
    }

    private final Bind m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x67A5D1F92728L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)Y.k((short)n10, this, z[WatermarkWidget], (short)n11, n12);
    }

    @Flow
    private final void X(PlayerUpdateEvent playerUpdateEvent) {
        block22: {
            int n10;
            int[] nArray;
            long l10;
            int n11;
            block31: {
                int n12;
                block32: {
                    int n13;
                    int n14;
                    int n15;
                    CallSite callSite;
                    long l11;
                    block34: {
                        int n16;
                        block30: {
                            int n17;
                            block33: {
                                block29: {
                                    int n18;
                                    block28: {
                                        int n19;
                                        block27: {
                                            block26: {
                                                block25: {
                                                    int n20;
                                                    n n21;
                                                    long l12;
                                                    int n22;
                                                    int n23;
                                                    int n24;
                                                    long l13;
                                                    long l14;
                                                    int n25;
                                                    int n26;
                                                    int n27;
                                                    block23: {
                                                        block24: {
                                                            long l15 = l11 = b ^ 0x30520DFFBD53L;
                                                            long l16 = l15 ^ 0x526ACDA1E9C6L;
                                                            n27 = (int)(l16 >>> 48);
                                                            n26 = (int)(l16 << 16 >>> 32);
                                                            n25 = (int)(l16 << 48 >>> 48);
                                                            long l17 = l15 ^ 0x69D3E2AC0ED1L;
                                                            l14 = l15 ^ 0xD5500CB14B7L;
                                                            l13 = l15 ^ 0x32711F24AC73L;
                                                            long l18 = l15 ^ 0x10E395D9DCA0L;
                                                            n24 = (int)(l18 >>> 48);
                                                            n23 = (int)(l18 << 16 >>> 48);
                                                            n22 = (int)(l18 << 32 >>> 32);
                                                            long l19 = l15 ^ 0x6507F13068A6L;
                                                            l12 = l15 ^ 0x2CD59F7DB1AEL;
                                                            long l20 = l15 ^ 0x213F31D09596L;
                                                            long l21 = l15 ^ 0x5F50B1BCEE14L;
                                                            n11 = (int)(l21 >>> 48);
                                                            l10 = l21 << 16 >>> 16;
                                                            callSite = ReflectionInterop.a("A", (long)-5865965767059868079L, (long)l11);
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (!RenderUtil01.O(this.m(l19).y(), l17)) break block22;
                                                                        n21 = U;
                                                                        n20 = this.W(l20);
                                                                        if (callSite != null) break block23;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                                    }
                                                                    if (n20 <= 0) break block24;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                                }
                                                                n20 = this.W(l20) * 5 + AnchorBind.c("g", (int)28650, (long)(0x75FB89D32AFAE0C3L ^ l11));
                                                                break block23;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                            }
                                                        }
                                                        n20 = WatermarkWidget;
                                                    }
                                                    if (!n21.z(n20, l12)) break block22;
                                                    Item[] itemArray = new Item[1];
                                                    Intrinsics.checkNotNullExpressionValue(Items.GLOWSTONE, (String)((Object)AnchorBind.b("b", (int)6927, (long)(0x5EDE84E338539B1FL ^ l11))));
                                                    n15 = ItemUtil.I.b(itemArray, l14).I();
                                                    n14 = Intrinsics.areEqual(Mc.f(l13).getInventory().getStack(Mc.f(l13).getInventory().getSelectedSlot()).getItem(), Items.GLOWSTONE);
                                                    Item[] itemArray2 = new Item[1];
                                                    Intrinsics.checkNotNullExpressionValue(Items.RESPAWN_ANCHOR, (String)((Object)AnchorBind.b("b", (int)1060, (long)(0x1FBF1445737A0431L ^ l11))));
                                                    n13 = ItemUtil.I.b(itemArray2, l14).I();
                                                    n12 = Mc.f(l13).getInventory().getSelectedSlot();
                                                    try {
                                                        try {
                                                            n19 = Mc.H((short)((short)n24), (short)((short)n23), (int)n22).crosshairTarget instanceof BlockHitResult;
                                                            if (callSite != null) break block25;
                                                            if (n19 == 0) break block26;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                        }
                                                        ClientWorld clientWorld = Mc.i((char)n27, n26, (short)n25);
                                                        HitResult hitResult = Mc.H((short)((short)n24), (short)((short)n23), (int)n22).crosshairTarget;
                                                        Intrinsics.checkNotNull(hitResult, (String)((Object)AnchorBind.b("b", (int)27048, (long)(0x5F99151482669B6L ^ l11))));
                                                        n19 = Intrinsics.areEqual(clientWorld.getBlockState(((BlockHitResult)hitResult).getBlockPos()).getBlock(), Blocks.RESPAWN_ANCHOR) ? 1 : 0;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                    }
                                                }
                                                try {
                                                    if (callSite != null) break block27;
                                                    if (n19 == 0) break block26;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                }
                                                n19 = 1;
                                                break block27;
                                            }
                                            n19 = 0;
                                        }
                                        n17 = n19;
                                        try {
                                            try {
                                                try {
                                                    n16 = n15;
                                                    n18 = -1;
                                                    if (callSite != null) break block28;
                                                    if (n16 == n18) break block29;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                                }
                                                n16 = n13;
                                                if (callSite != null) break block30;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                            }
                                            n18 = -1;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                                        }
                                    }
                                    if (n16 != n18) break block33;
                                }
                                return;
                            }
                            n16 = n17;
                        }
                        if (n16 == 0) break block34;
                        nArray = new int[]{n15, n12};
                        this.e((char)n11, nArray, l10);
                        if (callSite == null) break block22;
                    }
                    nArray = new int[3];
                    try {
                        nArray[0] = n13;
                        nArray[1] = n15;
                        int[] nArray2 = nArray;
                        int n28 = WatermarkWidget;
                        n10 = n14;
                        if (callSite != null) break block31;
                        if (n10 == 0) break block32;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5773209677838400807L, (long)l11);
                    }
                    n10 = n13;
                    break block31;
                }
                n10 = n12;
            }
            nArray2[n28] = n10;
            this.e((char)n11, nArray, l10);
        }
    }

    private final void e(char c10, int[] nArray, long l10) {
        block6: {
            long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
            Function0<Unit> function0 = null;
            function0 = AnchorBind::V;
            CallSite callSite = ReflectionInterop.a("A", (long)6028573453868239727L, (long)l11);
            Iterable iterable = ArraysKt.reversed(nArray);
            boolean bl2 = false;
            block2: for (Object t10 : iterable) {
                int n10 = ((Number)t10).intValue();
                boolean bl3 = false;
                Function0<Unit> function02 = function0;
                function0 = () -> AnchorBind.d(n10, function02);
                try {
                    do {
                        CallSite callSite2 = callSite;
                        if (c10 >= '\u0000') {
                            if (callSite2 != null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 == null) continue block2;
                    } while (l10 < 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5971593651883196391L, (long)l11);
                }
            }
            function0.invoke();
        }
    }

    private static final Unit V() {
        return Unit.INSTANCE;
    }

    private static final void o(Function0 function0) {
        function0.invoke();
    }

    private static final void B(Function0 function0) {
        boolean bl2;
        CallSite callSite;
        int n10;
        LambdaFn01 _72;
        long l10;
        block8: {
            block9: {
                int n11;
                int n12;
                CallSite callSite2;
                long l11;
                long l12;
                block6: {
                    block7: {
                        long l14 = l12 = b ^ 0xDA3892554D5L;
                        l14 = l14 ^ 0x23E636BCF01FL;
                        int n13 = (int)(l14 >>> 32);
                        int n14 = (int)(l14 << 32 >>> 32);
                        long l15 = l13 ^ 0x65A3403BC30FL;
                        long l16 = l13 ^ 0x2D1211033526L;
                        int n15 = (int)(l16 >>> 48);
                        int n16 = (int)(l16 << 16 >>> 48);
                        int n17 = (int)(l16 << 32 >>> 32);
                        l10 = l13 ^ 0x2EA82A21F2C4L;
                        l11 = l13 ^ 0x1CCEB50A7C10L;
                        CallSite callSite3 = ReflectionInterop.a("A", (long)5121114800756203479L, (long)l12);
                        MinecraftClient minecraftClient = Mc.H((short)n15, (short)n16, n17);
                        Intrinsics.checkNotNull(minecraftClient, (String)((Object)AnchorBind.b("b", (int)8068, (long)(0x5125ECE07BDCF61FL ^ l12))));
                        ((MinecraftAccessor)minecraftClient).idoItemUse();
                        callSite2 = callSite3;
                        try {
                            try {
                                _72 = LambdaFn01.V;
                                int n11 = N.W(l11) - WatermarkWidget;
                                n11 = N.G(n13, n14);
                                if (callSite2 != null) break block6;
                                if (n11 == 0) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5073108800190458719L, (long)l12);
                            }
                            n11 = ReflectionUtil69.l(new IntRange(-1, 1), false, WatermarkWidget, null, l15);
                            break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5073108800190458719L, (long)l12);
                        }
                    }
                    n11 = 0;
                }
                try {
                    n10 = n12 + n11;
                    callSite = AnchorBind.c("g", (int)21696, (long)(0xDB728CA6CE7326EL ^ l12));
                    bl2 = N.W(l11);
                    if (callSite2 != null) break block8;
                    if (bl2 <= false) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5073108800190458719L, (long)l12);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        _72.v(n10, (byte)callSite, l10, bl2, () -> AnchorBind.o(function0));
    }

    private static final Unit d(int n10, Function0 function0) {
        boolean bl2;
        CallSite callSite;
        int n11;
        LambdaFn01 _72;
        long l10;
        block8: {
            block9: {
                int n12;
                int n13;
                CallSite callSite2;
                long l11;
                long l12;
                block6: {
                    block7: {
                        long l14 = l12 = b ^ 0x3358F4A484CDL;
                        l14 = l14 ^ 0x1D1D4B3D2007L;
                        int n14 = (int)(l14 >>> 32);
                        int n15 = (int)(l14 << 32 >>> 32);
                        long l15 = l13 ^ 0x5B583DBA1317L;
                        l10 = l13 ^ 0x105357A022DCL;
                        l11 = l13 ^ 0x2235C88BAC08L;
                        long l16 = l13 ^ 0x6B83AE06134BL;
                        int n16 = (int)(l16 >>> 56);
                        int n17 = (int)(l16 << 8 >>> 32);
                        int n18 = (int)(l16 << 40 >>> 40);
                        CallSite callSite3 = ReflectionInterop.a("A", (long)-7563263151960993841L, (long)l12);
                        ItemUtil.I.W((byte)n16, n10, n17, n18);
                        callSite2 = callSite3;
                        try {
                            try {
                                _72 = LambdaFn01.V;
                                int n12 = N.W(l11) - WatermarkWidget;
                                n12 = N.G(n14, n15);
                                if (callSite2 != null) break block6;
                                if (n12 == 0) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7602230754461648057L, (long)l12);
                            }
                            n12 = ReflectionUtil69.l(new IntRange(-1, 1), false, WatermarkWidget, null, l15);
                            break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7602230754461648057L, (long)l12);
                        }
                    }
                    n12 = 0;
                }
                try {
                    n11 = n13 + n12;
                    callSite = AnchorBind.c("g", (int)14613, (long)(0x78B4425FDF0B0FA1L ^ l12));
                    bl2 = N.W(l11);
                    if (callSite2 != null) break block8;
                    if (bl2 <= false) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7602230754461648057L, (long)l12);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        _72.v(n11, (byte)callSite, l10, bl2, () -> AnchorBind.B(function0));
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
                        AnchorBind.b = KeyCombiner.a(36539132280339425L, 7278453603403588133L, MethodHandles.lookup().lookupClass()).a(14979313445721L);
                        EnumHolder135 = var20 = AnchorBind.b ^ 97393177305109L;
                        var22Fixall = EnumHolder135 ^ 57137831324852L;
                        var24_2 = EnumHolder135 ^ 74731059780953L;
                        Proxy = EnumHolder135 ^ 31099882182914L;
                        var26_3 = (int)(Proxy >>> 32);
                        var27_4 = (int)(Proxy << 32 >>> 48);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 117075646866827L;
                        var29_6 = (int)(ShaderManager >>> 32);
                        var30_7 = (int)(ShaderManager << 32 >>> 48);
                        var31_8 = (int)(ShaderManager << 48 >>> 48);
                        Internal36 = EnumHolder135 ^ 134097381179995L;
                        var32_9 = (int)(Internal36 >>> 48);
                        var33_10 = (int)(Internal36 << 16 >>> 32);
                        var34_11 = (int)(Internal36 << 48 >>> 48);
                        var35_12 = EnumHolder135 ^ 110566609130399L;
                        AnchorBind.f = new HashMap<K, V>(13);
                        var11_13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_14 = 1; var12_14 < 8; ++var12_14) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_14] = (byte)(var20 << var12_14 * 8 >>> 56);
                        }
                        var11_13.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_15 = new String[14];
                        var16_16 = 0;
                        var15_17 = "\u0085\u00e4U\u009f\u00c0\f\u000e\u008d\u001c\u00bef,G\u00c6\u00da\u00c1\u00a2\u00be\u00e8p\u00f5Ks\u0012y\u00c8\u0011!\u001e\u008br\u0010 \nK,X\u00e8\u00e7g\u00fe\u0090X\u0097>\u00b5*\u0081\u009a\u00a0\u00ab\u008f\u00bf\u00f4\b`m\u001fo\u009a\u00fb\u0080HO\u00be\u0018\u00e6\u00a5\u00f7+G\u00b3D\u00fc\u0082\u0016{\u009b6mt\u00ef\u00b9\u00a4P\u00f5<\u00fd\u00d4\u0086\u0010\u00c8u\u00d7S\u008b\u00a0\u008d\u00cd\u00f2\u00e5.\u0093\n-c\r \u008a\u00836D|\u00f1\u00d6\u00b6d\u00c7N\u009d9+_J\u00d5\u00d4\u00ef\u00f3\u0083\u00f2\nh\u00e3\u00b0\u00b3\u00f7\u00c9\u00dfz{\u0088\u00f9\u00c6jY\u0084r\u00a1\u00e0\u0017\u00d5m\u00fd!\u00f5{\u00fa<\u00b4\u00fch\u00d1\u0007\\A\u0087\u00e5R\u00938\u00fe\u0011\u00d1u\u007fZ\u00d4w\u00afQ\u0003\u00df\u008ec\u00a3\u00f1\u001d\u0002\u00d1!H\u00c8~)B0\u00e3\u00e46\u009f\u00e4JYA\u00dc\t\u00a1\u00913p\u0099\u0017\u00d3\u00baS\u00edYh\u0007\u00a2ITb\u00a3\u008e\u00beB\u00c1\u00f5>\u00a3s\u00e4\u00c8#<WatermarkWidget\u00ff\u00edn\u0000\u00a2&\u00d5=\u0018y\u0099J\u00b3O4\u008e\u00a1\t\u0088\u00e7\u00acgf\u00a8\u00cfW}9C\u00b4g{\u00174\u00902\u00f9\u00113\u00f9x\u00d7\u00de\u0013\u000f7\u00d1\b0\u00f6\u00b3\u001f\u007f\u00fc\u00aa\u001d9r{!S\u00eell0K\u009fvf\u0019M\u0016\u00c3\u00b2\u00be\u00e6\u00a6m\u0000dd\u0095[F\u00e2\u00d1\u0084\u00fesG\u00b8\u008c\u00ec2\u0014\u00c9'\u00dd@A-!\u001f\u00b0\u001bRu\u00b9\u00e4\u00e8I\u00a2\u0090\u00b61\u00d7}{$\u00f0p6.|\u0018\u000e\u001db7\u00b2\u0010X\u001f\u00ed\u001f.\u00c2\u00e2T\u00c0]\u0080\u0096@e\u00c8\u00f1|O\u00f5\u00d0\u00f5k\u008e\u008a\u007f\u008d5\u007f#\u0011\u0018\u0001\u00fd\u00c1\u008f\rG@\u00daw:\u00e8]0m<\u0092m\u000f\u000f\u0018\u00d2\u0001\u00f2c >\u008c\u00db\u00cd\u00fd\u0085\u0097\u00ae1\u00bb\u001el\u00b0\u00a2\u00d3\u0016\r\u0001z`\u0015\u00be\u00b3\b\u0085\u001a\u00fc\u00fc\u00c2\u00dc\u00e7\u00e0 \u00d7&\u0085\u0017\u001b\u00dcb\u00f0M\u0092\u00b5Z2\u0016NG(4~\u00ad\u00ea\u00f32\u0096\u00a8\u00c4\u00e6\u00b3\u00d4\u00c5\u00e4\u00fd(\u00b7\u008eOs0\u00dc\u0011\u00c8\u00bb\u00a9\u00cfD\u0099\u00d5f\r\u00c8\u00d1Jm\u00f0\u008a\u001c[s\u00e0y\u00c5\u008d>\\\u0012\u0014B\u00e8w&[(9(LegitStrafe\u009b\u0084D1\u0093\u00e4\u00a5}\u00a6T\u00dd\u00a9XE\u0097\u0002E!l(\u00d8\u00d0y2f\u00d9\u0094#v\u0089\u0019\u00b0\u001b\u00ef\u00e2\u008f\u00cb\u0082";
                        var17_18 = "\u0085\u00e4U\u009f\u00c0\f\u000e\u008d\u001c\u00bef,G\u00c6\u00da\u00c1\u00a2\u00be\u00e8p\u00f5Ks\u0012y\u00c8\u0011!\u001e\u008br\u0010 \nK,X\u00e8\u00e7g\u00fe\u0090X\u0097>\u00b5*\u0081\u009a\u00a0\u00ab\u008f\u00bf\u00f4\b`m\u001fo\u009a\u00fb\u0080HO\u00be\u0018\u00e6\u00a5\u00f7+G\u00b3D\u00fc\u0082\u0016{\u009b6mt\u00ef\u00b9\u00a4P\u00f5<\u00fd\u00d4\u0086\u0010\u00c8u\u00d7S\u008b\u00a0\u008d\u00cd\u00f2\u00e5.\u0093\n-c\r \u008a\u00836D|\u00f1\u00d6\u00b6d\u00c7N\u009d9+_J\u00d5\u00d4\u00ef\u00f3\u0083\u00f2\nh\u00e3\u00b0\u00b3\u00f7\u00c9\u00dfz{\u0088\u00f9\u00c6jY\u0084r\u00a1\u00e0\u0017\u00d5m\u00fd!\u00f5{\u00fa<\u00b4\u00fch\u00d1\u0007\\A\u0087\u00e5R\u00938\u00fe\u0011\u00d1u\u007fZ\u00d4w\u00afQ\u0003\u00df\u008ec\u00a3\u00f1\u001d\u0002\u00d1!H\u00c8~)B0\u00e3\u00e46\u009f\u00e4JYA\u00dc\t\u00a1\u00913p\u0099\u0017\u00d3\u00baS\u00edYh\u0007\u00a2ITb\u00a3\u008e\u00beB\u00c1\u00f5>\u00a3s\u00e4\u00c8#<WatermarkWidget\u00ff\u00edn\u0000\u00a2&\u00d5=\u0018y\u0099J\u00b3O4\u008e\u00a1\t\u0088\u00e7\u00acgf\u00a8\u00cfW}9C\u00b4g{\u00174\u00902\u00f9\u00113\u00f9x\u00d7\u00de\u0013\u000f7\u00d1\b0\u00f6\u00b3\u001f\u007f\u00fc\u00aa\u001d9r{!S\u00eell0K\u009fvf\u0019M\u0016\u00c3\u00b2\u00be\u00e6\u00a6m\u0000dd\u0095[F\u00e2\u00d1\u0084\u00fesG\u00b8\u008c\u00ec2\u0014\u00c9'\u00dd@A-!\u001f\u00b0\u001bRu\u00b9\u00e4\u00e8I\u00a2\u0090\u00b61\u00d7}{$\u00f0p6.|\u0018\u000e\u001db7\u00b2\u0010X\u001f\u00ed\u001f.\u00c2\u00e2T\u00c0]\u0080\u0096@e\u00c8\u00f1|O\u00f5\u00d0\u00f5k\u008e\u008a\u007f\u008d5\u007f#\u0011\u0018\u0001\u00fd\u00c1\u008f\rG@\u00daw:\u00e8]0m<\u0092m\u000f\u000f\u0018\u00d2\u0001\u00f2c >\u008c\u00db\u00cd\u00fd\u0085\u0097\u00ae1\u00bb\u001el\u00b0\u00a2\u00d3\u0016\r\u0001z`\u0015\u00be\u00b3\b\u0085\u001a\u00fc\u00fc\u00c2\u00dc\u00e7\u00e0 \u00d7&\u0085\u0017\u001b\u00dcb\u00f0M\u0092\u00b5Z2\u0016NG(4~\u00ad\u00ea\u00f32\u0096\u00a8\u00c4\u00e6\u00b3\u00d4\u00c5\u00e4\u00fd(\u00b7\u008eOs0\u00dc\u0011\u00c8\u00bb\u00a9\u00cfD\u0099\u00d5f\r\u00c8\u00d1Jm\u00f0\u008a\u001c[s\u00e0y\u00c5\u008d>\\\u0012\u0014B\u00e8w&[(9(LegitStrafe\u009b\u0084D1\u0093\u00e4\u00a5}\u00a6T\u00dd\u00a9XE\u0097\u0002E!l(\u00d8\u00d0y2f\u00d9\u0094#v\u0089\u0019\u00b0\u001b\u00ef\u00e2\u008f\u00cb\u0082".length();
                        var14_19 = 32;
                        var13_20 = -1;
lbl39:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_20;
                            RenderUtil08 = var15_17.substring(ReflectionUtil157, ReflectionUtil157 + var14_19);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_15[var16_16++] = AnchorBind.b(var19_21).intern();
                            if ((var13_20 += var14_19) < var17_18) {
                                var14_19 = var15_17.charAt(var13_20);
                                ** continue;
                            }
                            var15_17 = "\u00abt\u0019i\u00b8\u00c8\u00ab\u0080\u00cdE\u00f8\u00f00P\t\u00dbk\u00a0\r\u0013\u00f3\u00ad\u00ef/K\\\u00c1|\u00e2\u00a6S\r\u00a0\u001f\u00823\u00e3\u009f\u0007\u0006$\u0019&w\u001a\u0000d,}h#\u00a35\u009d\u00b2\u00ac\u0018\u008c\u0016\u00cc\u00d4\u0096\u00d8\u00ce\u00cf\u0005n\u00b0\u00e2\"\u00928\u00d2\u00ffe\u00af\u008e\u00f1K}\u00bf";
                            var17_18 = "\u00abt\u0019i\u00b8\u00c8\u00ab\u0080\u00cdE\u00f8\u00f00P\t\u00dbk\u00a0\r\u0013\u00f3\u00ad\u00ef/K\\\u00c1|\u00e2\u00a6S\r\u00a0\u001f\u00823\u00e3\u009f\u0007\u0006$\u0019&w\u001a\u0000d,}h#\u00a35\u009d\u00b2\u00ac\u0018\u008c\u0016\u00cc\u00d4\u0096\u00d8\u00ce\u00cf\u0005n\u00b0\u00e2\"\u00928\u00d2\u00ffe\u00af\u008e\u00f1K}\u00bf".length();
                            var14_19 = 56;
                            var13_20 = -1;
lbl53:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_20;
                                RenderUtil08 = var15_17.substring(v10, v10 + var14_19);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl58:
                        // 1 sources

                        while (true) {
                            var18_15[var16_16++] = AnchorBind.b(var19_21).intern();
                            if ((var13_20 += var14_19) < var17_18) {
                                var14_19 = var15_17.charAt(var13_20);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_21 = var11_13.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl70:
                        // 1 sources

                        ** continue;
                    }
                }
                AnchorBind.d = var18_15;
                AnchorBind.e = new String[14];
                AnchorBind.k = new HashMap<K, V>(13);
                var0_22 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_23 = 1; var1_23 < 8; ++var1_23) {
                    v13 = v13;
                    v13[var1_23] = (byte)(var20 << var1_23 * 8 >>> 56);
                }
                var0_22.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_24 = new long[7];
                var3_25 = 0;
                var4_26 = "\u0085\u00b8N\u0011\u0090N\u0017\u0098\u00127c\u00d3sb\u00f3\u00ca\u001dr\u0017\u0099\u00fc\u00a7\u00f1P\u0014\u00b4;j\u00b3\u00d0\u00ef\u00bc\u00b9\u0015\u00fcn\u00c7\u009d\u008c\u00b7";
                var5_27 = "\u0085\u00b8N\u0011\u0090N\u0017\u0098\u00127c\u00d3sb\u00f3\u00ca\u001dr\u0017\u0099\u00fc\u00a7\u00f1P\u0014\u00b4;j\u00b3\u00d0\u00ef\u00bc\u00b9\u0015\u00fcn\u00c7\u009d\u008c\u00b7".length();
                var2_28 = 0;
                while (true) {
                    var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
                    v14 = var6_24;
                    v15 = var3_25++;
                    v16 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[WatermarkWidget] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_28 < var5_27) ** continue;
                    var4_26 = "^\u00f8\u0097\u00b2\u00d1\u00ce\u00b9\u00d9u\u008aeX\u001d\n\u00df\u009a";
                    var5_27 = "^\u00f8\u0097\u00b2\u00d1\u00ce\u00b9\u00d9u\u008aeX\u001d\n\u00df\u009a".length();
                    var2_28 = 0;
                    while (true) {
                        var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
                        v14 = var6_24;
                        v15 = var3_25++;
                        v16 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[WatermarkWidget] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl110:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_28 < var5_27) ** continue;
                    break block21;
                    break;
                }
            }
            var8_30 = v16;
            var10_31 = var0_22.doFinal(new byte[]{(byte)(var8_30 >>> 56), (byte)(var8_30 >>> 48), (byte)(var8_30 >>> 40), (byte)(var8_30 >>> 32), (byte)(var8_30 >>> 24), (byte)(var8_30 >>> 16), (byte)(var8_30 >>> 8), (byte)var8_30});
            v18 = ((long)var10_31[0] & 255L) << 56 | ((long)var10_31[1] & 255L) << 48 | ((long)var10_31[WatermarkWidget] & 255L) << 40 | ((long)var10_31[3] & 255L) << 32 | ((long)var10_31[4] & 255L) << 24 | ((long)var10_31[5] & 255L) << 16 | ((long)var10_31[6] & 255L) << 8 | (long)var10_31[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl123:
                // 1 sources

                ** continue;
            }
        }
        AnchorBind.g = var6_24;
        AnchorBind.i = new Integer[7];
        var44_32 = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AnchorBind.class, (String)AnchorBind.b("b", (int)10669, (long)(6743716104661972218L ^ var20)), (String)AnchorBind.b("b", (int)6452, (long)(3478864510201168992L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(AnchorBind.class, (String)AnchorBind.b("b", (int)19380, (long)(9064315660908877549L ^ var20)), (String)AnchorBind.b("b", (int)11519, (long)(5271628815478370730L ^ var20)), 0)), Reflection.property1(new PropertyReference1Impl(AnchorBind.class, (String)AnchorBind.b("b", (int)31428, (long)(9079099526978103198L ^ var20)), (String)AnchorBind.b("b", (int)23431, (long)(8498640954502072021L ^ var20)), 0))};
        AnchorBind.z = var44_32;
        AnchorBind.N = new AnchorBind(var22Fixall);
        AnchorBind.O = SettingFactory.o(AnchorBind.N, (String)AnchorBind.b("b", (int)16462, (long)(768120804527824147L ^ var20)), 1, new IntRange(0, 5), var24_2, null, null, (int)AnchorBind.c("g", (int)4512, (long)(1334423561083651017L ^ var20)), null);
        AnchorBind.c = SettingFactory.R(AnchorBind.N, (String)AnchorBind.b("b", (int)12360, (long)(7382834021084081430L ^ var20)), false, null, null, (int)AnchorBind.c("g", (int)7256, (long)(4422529482301574706L ^ var20)), var35_12, null);
        var37_33 = null;
        var38_34 = AnchorBind.c("g", (int)735, (long)(2107512589614158002L ^ var20));
        var39_35 = null;
        var40_36 = null;
        var41_37 = new Bind(0, var29_6, (char)var30_7, false, (char)var31_8, false, (int)AnchorBind.c("g", (int)21460, (long)(7377012848869065151L ^ var20)), null);
        var42_38 = AnchorBind.b("b", (int)20967, (long)(8315010831960984760L ^ var20));
        var43_39 = AnchorBind.N;
        AnchorBind.Y = SettingFactory.b(var26_3, var43_39, (String)var42_38, (char)var27_4, var41_37, var40_36, var39_35, (int)var38_34, var37_33, (short)var28_5);
        AnchorBind.U = new ReflectionUtil98((char)var32_9, var33_10, (char)var34_11);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E61;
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
                throw new RuntimeException("su/catlean/AnchorBind", exception);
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
            AnchorBind.e[n11] = AnchorBind.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AnchorBind.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AnchorBind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2150;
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
                throw new RuntimeException("su/catlean/AnchorBind", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AnchorBind.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AnchorBind.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AnchorBind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AnchorBind.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AnchorBind.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

