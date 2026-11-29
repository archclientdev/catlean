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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class Burrow
extends ModuleBase {
    @NotNull
    public static final Burrow y;
    static final KProperty[] k;
    @NotNull
    private static final BooleanSetting W;
    @Nullable
    private static BlockPos l;
    @NotNull
    private static final ReflectionUtil84 B;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private Burrow(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x610F9E6CDD5FL;
        long cfr_ignored_0 = 0x3A8A96DC7EB859E3L ^ l11;
        super(l12, "burrow", CategoryRegistry.N(), null, 4, null);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1669FA9D5724L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, k[0], (short)n11, n12);
    }

    @Override
    public void n(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0x5D8B83D8A190L;
        long l13 = l11 ^ 0x640572D72E82L;
        l = BlockPos.ofFloored((Position)((Position)this.W(l13, (Entity)Mc.f(l12))));
        CallSite callSite = ReflectionInterop.a("A", (long)-6668717802799326597L, (long)l10);
        try {
            if (ReflectionInterop.a("A", (long)-6751506765941201113L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-6746068529590343803L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void T(@NotNull PlayerUpdateEvent e10) {
        String string;
        long l10;
        block37: {
            boolean bl2;
            int n10;
            BlockPos blockPos;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            long l17;
            int n11;
            int n12;
            int n13;
            block34: {
                long l18;
                block35: {
                    block32: {
                        int n14;
                        int n15;
                        int n16;
                        int n17;
                        block31: {
                            SearchInvResult s12;
                            block29: {
                                SearchInvResult s13;
                                block30: {
                                    long l19;
                                    int n18;
                                    block28: {
                                        boolean bl3;
                                        block27: {
                                            long l20 = l10 = b ^ 0x4253F9347081L;
                                            long l21 = l20 ^ 0x5BCEF67EF5BAL;
                                            n13 = (int)(l21 >>> 32);
                                            n12 = (int)(l21 << 32 >>> 40);
                                            n11 = (int)(l21 << 56 >>> 56);
                                            long l22 = l20 ^ 0x17A43EA19B5EL;
                                            n18 = (int)(l22 >>> 48);
                                            l19 = l22 << 16 >>> 16;
                                            l17 = l20 ^ 0x71CAF46620FCL;
                                            l16 = l20 ^ 0x1700C8BE184FL;
                                            long l23 = l20 ^ 0x53587E9B502FL;
                                            n17 = (int)(l23 >>> 48);
                                            n16 = (int)(l23 << 16 >>> 48);
                                            n15 = (int)(l23 << 32 >>> 32);
                                            l15 = l20 ^ 0x7900CF9F0162L;
                                            long l24 = l20 ^ 0x48440569AFEEL;
                                            l14 = l20 ^ 0x66CA2E9FD578L;
                                            l13 = l20 ^ 0x63AECC9A2BE4L;
                                            l18 = l20 ^ 0x1F3EB0BC951EL;
                                            l12 = l20 ^ 0x60927ED46022L;
                                            l11 = l20 ^ 0x3259065E97C6L;
                                            Intrinsics.checkNotNullParameter(e10, "e");
                                            string = "[Lsu.catlean.ModuleBase;@6ff0b1cc";
                                            BlockPos blockPos2 = BlockPos.ofFloored((Position)((Position)this.W(l24, (Entity)Mc.f(l17))));
                                            long cfr_ignored_0 = 0x71AAC0988D204A8FL ^ l10;
                                            Intrinsics.checkNotNullExpressionValue(blockPos2, "containing(...)");
                                            blockPos = blockPos2;
                                            try {
                                                try {
                                                    bl3 = this.Q(l14);
                                                    if (string == null) break block27;
                                                    if (bl3) break block28;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl3 = Intrinsics.areEqual(blockPos, l);
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (!bl3) {
                                                this.l(n13, n12, (byte)n11);
                                                return;
                                            }
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Object object = new Block[1];
                                    long cfr_ignoredFixall = 0x5ADF6346020C0F8BL ^ l10;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, "OBSIDIAN");
                                    s13 = ItemUtil.I.d((Block[])object, (char)n18, l19);
                                    Block[] blockArray = new Block[1];
                                    long cfr_ignored_2 = 0x5864E3FC7B3392D5L ^ l10;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.ENDER_CHEST, "ENDER_CHEST");
                                    object = ItemUtil.I.d(blockArray, (char)n18, l19);
                                    try {
                                        try {
                                            s12 = s13;
                                            if (string == null) break block29;
                                            if (s12.y()) break block30;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n14 = ((SearchInvResult)object).I();
                                        break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                s12 = s13;
                            }
                            n14 = s12.I();
                        }
                        n10 = n14;
                        try {
                            block33: {
                                try {
                                    try {
                                        try {
                                            if (string == null) break block32;
                                            if (n10 == -1) break block33;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = Mc.H((short)n17, (short)n16, n15).isInSingleplayer();
                                        if (string == null) break block34;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl2) break block35;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            this.l(n13, n12, (byte)n11);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    return;
                }
                long cfr_ignored_3 = 0x599B1B6DDCF89979L ^ l10;
                bl2 = B.C(1000, l18);
            }
            if (bl2) {
                Burrow tf2;
                block36: {
                    float f10 = Mc.f(l17).getPitch();
                    long cfr_ignored_4 = 0x7FB2297C58483479L ^ l10;
                    float f11 = (float)90 - f10;
                    try {
                        try {
                            this.Z(l12, 0.42, f10 + f11 * 0.25f);
                            this.Z(l12, 0.75, f10 + f11 * 0.5f);
                            this.Z(l12, 1.01, f10 + f11 * 0.75f);
                            this.Z(l12, 1.16, f10 + f11);
                            ItemUtil.I.T(l13, n10);
                            VN0csc.n(arg_0 -> Burrow.B(blockPos, arg_0), l16);
                            VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l15);
                            ItemUtil.I.q(l11);
                            VN0csc.G((Packet)new PlayerMoveC2SPacket.Full(Mc.f(l17).getX(), Mc.f(l17).getY() + (double)1.0f, Mc.f(l17).getZ(), Mc.f(l17).getYaw(), 90.0f, true, Mc.f((long)l17).horizontalCollision), l15);
                            B.a();
                            tf2 = this;
                            if (string == null) break block36;
                            if (!tf2.Q(l14)) break block37;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        tf2 = this;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                tf2.l(n13, n12, (byte)n11);
            }
        }
        try {
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)2583530581858443361L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final void Z(long l10, double d10, float f10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x53197D6612A9L;
        long l13 = l11 ^ 0x5BD3469F3337L;
        VN0csc.G((Packet)new PlayerMoveC2SPacket.Full(Mc.f(l12).getX(), Mc.f(l12).getY() + d10, Mc.f(l12).getZ(), Mc.f(l12).getYaw(), f10, false, Mc.f((long)l12).horizontalCollision), l13);
    }

    private static final Packet B(BlockPos blockPos, int n10) {
        return (Packet)new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(blockPos.toCenterPos().add(0.0, -0.5, 0.0), Direction.UP, blockPos.down(), false), n10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        Burrow.b = KeyCombiner.a(-4360160366892763309L, 946642832116325585L, MethodHandles.lookup().lookupClass()).a(267351399175471L);
                        EnumHolder135 = var20 = Burrow.b ^ 71826784196363L;
                        var22Fixall = EnumHolder135 ^ 84603083089372L;
                        Proxy = EnumHolder135 ^ 130306348077352L;
                        var24_2 = (int)(Proxy >>> 32);
                        var25_3 = Proxy << 32 >>> 32;
                        Burrow.e = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[7];
                        var16_7 = 0;
                        var15_8 = "\u00d6\u008b\u0096\u00eab6\u0007R\u00ee\u009b4\u00ddn \u00b18 \u00dep\u00a4\u00f87\u00c4\u00c4\u009d\u0084\u00b5\u00ae\u000f\u001a@??\u00fb\u0013\u0082=\u00f3'\u00c8tX^\u00a6\u00ac@\u000f\u0013\u00eb\u00105\u00fe\u00c7kY\u00a4\u00b3\u0011\u000e\u00eeS\u00e28\u00f7\u008b\u000e 9\u001e8\u00c3o\u00be\u00b6Wt\u00de\u00ce#n\u0010\u0001`\u00f3\u00ee\u00ee\u000b\u009d\u00b1\u0012X\u001f\u00f3\u00b9\u001b^B\b\u0095\u0018T\u00ed\t`c5\u000e\u00ae\u008e\u00c8\u001a5B0\u00bf\u00daog\u0007\u009e\u00af\u00a3F\u00f8";
                        var17_9 = "\u00d6\u008b\u0096\u00eab6\u0007R\u00ee\u009b4\u00ddn \u00b18 \u00dep\u00a4\u00f87\u00c4\u00c4\u009d\u0084\u00b5\u00ae\u000f\u001a@??\u00fb\u0013\u0082=\u00f3'\u00c8tX^\u00a6\u00ac@\u000f\u0013\u00eb\u00105\u00fe\u00c7kY\u00a4\u00b3\u0011\u000e\u00eeS\u00e28\u00f7\u008b\u000e 9\u001e8\u00c3o\u00be\u00b6Wt\u00de\u00ce#n\u0010\u0001`\u00f3\u00ee\u00ee\u000b\u009d\u00b1\u0012X\u001f\u00f3\u00b9\u001b^B\b\u0095\u0018T\u00ed\t`c5\u000e\u00ae\u008e\u00c8\u001a5B0\u00bf\u00daog\u0007\u009e\u00af\u00a3F\u00f8".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_11;
                            EnumHolder137 = var15_8.substring(EnumHolder136, EnumHolder136 + var14_10);
                            ReflectionUtil157 = -1;
                            break block13;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Burrow.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u0017R\u00a2\u0093\u00c4\u00d6~\u00df\u00aaV\u000fC\u00fa\u008d\u0019x \u0006\u00cc\u00ec\u00de\u0003\u00e0\u009e\u0085\u00c9\u0092\u0017\u00b4\u00e5[I\u0088\u00a6$as;R\u0084F\u00af\u00be08\u001e\u0088\u008f\u00fd";
                            var17_9 = "\u0017R\u00a2\u0093\u00c4\u00d6~\u00df\u00aaV\u000fC\u00fa\u008d\u0019x \u0006\u00cc\u00ec\u00de\u0003\u00e0\u009e\u0085\u00c9\u0092\u0017\u00b4\u00e5[I\u0088\u00a6$as;R\u0084F\u00af\u00be08\u001e\u0088\u008f\u00fd".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_11;
                                EnumHolder137 = var15_8.substring(RenderUtil08, RenderUtil08 + var14_10);
                                ReflectionUtil157 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Burrow.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                Burrow.c = var18_6;
                Burrow.d = new String[7];
                Burrow.i = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v11 = v11;
                    v11[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[3];
                var3_16 = 0;
                var4_17 = "\u00b8\u0090l\u00b4\u00f9\u00e1\u0013\u00aci\u0018\u0000\u0081\u00f5\u00a5\u00c5\u00b7S2\u00d3\u00eb9\u001b\u0018\u00ae";
                var5_18 = "\u00b8\u0090l\u00b4\u00f9\u00e1\u0013\u00aci\u0018\u0000\u0081\u00f5\u00a5\u00c5\u00b7S2\u00d3\u00eb9\u001b\u0018\u00ae".length();
                var2_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    var6_15[v12] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v12 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        Burrow.f = var6_15;
        Burrow.g = new Integer[3];
        var27_23 = new KProperty[1];
        101730397435359667L ^ var20;
        7231428635643788500L ^ var20;
        var27_23[0] = Reflection.property1(new PropertyReference1Impl(Burrow.class, "once", "getOnce()Z", 0));
        Burrow.k = var27_23;
        Burrow.y = new Burrow(var24_2, var25_3);
        5864859195092150271L ^ var20;
        5593982687664159996L ^ var20;
        Burrow.W = SettingFactory.R(Burrow.y, "once", true, null, null, 12, var22Fixall, null);
        Burrow.B = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x61E6;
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
                throw new RuntimeException("su/catlean/Burrow", exception);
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
            Burrow.d[n11] = Burrow.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Burrow.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Burrow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x27C7;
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
                throw new RuntimeException("su/catlean/Burrow", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Burrow.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Burrow.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Burrow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Burrow.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Burrow.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

