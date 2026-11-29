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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder107;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AntiVoid
extends ModuleBase {
    @NotNull
    public static final AntiVoid s;
    static final KProperty[] e;
    @NotNull
    private static final LambdaFn41 x;
    @NotNull
    private static final BooleanSetting L;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private AntiVoid(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x510AF909E0DL;
        long cfr_ignored_0 = 0x3A52649317B3AF88L ^ l10;
        super(l11, "anti-void", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder107 Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5D07B48DEB32L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder107)((Object)x.k((short)n10, this, e[0], (short)n11, n12));
    }

    private final void r(EnumHolder107 qf2, char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x6ED785D1AFBEL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        x.P(this, n11, e[0], (short)n12, (Object)qf2, (short)n13);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x22E015C6FFFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, e[1], (short)n11, n12);
    }

    private final void I(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x2578D4C897DAL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        L.P(this, n10, e[1], (short)n11, bl2, (short)n12);
    }

    @Flow(priority=-20)
    public final void a(@NotNull MoveEvent e10) {
        block15: {
            block17: {
                String string;
                long l10;
                block18: {
                    AntiVoid ke2;
                    long l11;
                    long l12;
                    long l13;
                    block16: {
                        long l14;
                        block14: {
                            long l15 = l10 = b ^ 0xC368521B972L;
                            l13 = l15 ^ 0x1C26BDD1B450L;
                            l12 = l15 ^ 0x25138CF27FF6L;
                            l14 = l15 ^ 0x63C11C9AA09DL;
                            l11 = l15 ^ 0x2DD9B70B5E68L;
                            long l16 = l15 ^ 0x380A382117ABL;
                            int n10 = (int)(l16 >>> 32);
                            int n11 = (int)(l16 << 32 >>> 56);
                            int n12 = (int)(l16 << 40 >>> 40);
                            Intrinsics.checkNotNullParameter(e10, "e");
                            string = "[Lsu.catlean.ModuleBase;@42a05533";
                            try {
                                try {
                                    ke2 = this;
                                    if (string == null) break block14;
                                    if (!ke2.G(n10, (byte)n11, n12)) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                ke2 = this;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (string == null) break block16;
                                    if (ke2.Y(l14) != EnumHolder107.NCP) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                e10.setCancelled(true);
                                e10.setY(0.0);
                                if (string == null) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            ke2 = this;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (!ke2.w(l13)) break block15;
                        VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f(l12).getX(), Mc.f(l12).getY(), Mc.f(l12).getZ(), true, Mc.f((long)l12).horizontalCollision), l11);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (string != null) break block15;
                    ReflectionInterop.a("A", (Object)new int[5], (long)8993934442570694507L, (long)l10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ReflectionUtil165.E.a(0.2f);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean G(int var1Fixall, byte var2_2, int var3_3) {
        block19: {
            block14: {
                block15: {
                    EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 56 >>> 32 | (long)var3_3 << 40 >>> 40) ^ AntiVoid.b;
                    Proxy = EnumHolder135 ^ 41779646949734L;
                    var6_5 = (int)(Proxy >>> 48);
                    var7_6 = (int)(Proxy << 16 >>> 32);
                    var8_7 = (int)(Proxy << 48 >>> 48);
                    var9_8 = EnumHolder135 ^ 76846754868435L;
                    var11_9 = "[Lsu.catlean.ModuleBase;@42a05533";
                    try {
                        try {
                            ShaderManager = Mc.f(var9_8).isGliding();
                            if (var11_9 == null) break block14;
                            if (ShaderManager == 0) break block15;
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        return false;
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new NumberFormatException();
                    }
                }
                ShaderManager = (int)Mc.f(var9_8).getY();
            }
            var12_10 = ShaderManager;
            do {
                block18: {
                    block17: {
                        5610076673327857091L ^ var4_4;
                        if (-65 >= var12_10) break;
                        try {
                            try {
                                EnumHolder136 = (int)Mc.i((char)var6_5, var7_6, (short)var8_7).isAir(BlockPos.ofFloored((double)Mc.f(var9_8).getX(), (double)var12_10, (double)Mc.f(var9_8).getZ()));
                                EnumHolder137 = var11_9;
                                if (var1Fixall > 0) {
                                    if (EnumHolder137 == null) break block16;
                                    if (var11_9 == null) break block17;
                                }
                                ** GOTO lbl67
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                            if (EnumHolder136 != 0) break block18;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        ItemUtil10 = false;
                    }
                    return ItemUtil10;
                }
                --var12_10;
            } while (var11_9 != null);
            if (var2_2 >= 0) {
                block16: {
                    cfr_temp_0 = MovementEngine.v.s() - 0.0;
                    EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                try {
                    EnumHolder137 = var11_9;
lbl67:
                    // WatermarkWidget sources

                    if (EnumHolder137 == null) break block19;
                    if (EnumHolder136 <= 0) ** break block20
                }
                catch (NumberFormatException v10) {
                    throw new NumberFormatException();
                }
                EnumHolder136 = 1;
            } else {
                EnumHolder136 = 0;
            }
        }
        return (boolean)EnumHolder136;
    }

    private static final boolean r() {
        boolean bl2;
        long l10 = b ^ 0x12F725893EF5L;
        long l11 = l10 ^ 0x7D00BC32271AL;
        try {
            bl2 = s.Y(l11) == EnumHolder107.NCP;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AntiVoid.b = KeyCombiner.a(-3733151889651321400L, 9087597875246311334L, MethodHandles.lookup().lookupClass()).a(28566862889896L);
                        EnumHolder135 = var20 = AntiVoid.b ^ 75394207823310L;
                        var22Fixall = EnumHolder135 ^ 25688524861631L;
                        var24_2 = EnumHolder135 ^ 107467074442771L;
                        var26_3 = EnumHolder135 ^ 91875142521312L;
                        AntiVoid.f = new HashMap<K, V>(13);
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
                        var18_6 = new String[7];
                        var16_7 = 0;
                        var15_8 = "\u00ed\u00cc\u00bd\u001d\u00cc\u00b3\u00fdx\u0003\u009da@\u009a\u00c2c%\u0010@\u00cb\u0093\u00ac\u00d9\u0093]\u00c6G\u00ec\u009a8I\u001c\u00ce\u0084\u0018o\u009c 4\u008a\u0085\u00c6\u0085=\u00996\u00fd\u001e\u00e1?\u00e4\u0094\u0017\u0095\\w{SoilRipper\u0018\u00c3xPpI\u0019\u00e5\u00ed\u001a\u0091\u00ebqn\u009e\u007f\\\u00c2C4r\u00d2>\u0082\u0000(-h\u0013XG\u0000\u00fb\u00bb\u00d5]\u008b\u001a\u00a3P\u00d9\u00f8F\u00ceb(JY\u00f0\u00ba\u00e7\u008c\u00c7$s\u00a6\b\u00a6\"/\u0095i\u008e\u00ca\u00fa\u00f5";
                        var17_9 = "\u00ed\u00cc\u00bd\u001d\u00cc\u00b3\u00fdx\u0003\u009da@\u009a\u00c2c%\u0010@\u00cb\u0093\u00ac\u00d9\u0093]\u00c6G\u00ec\u009a8I\u001c\u00ce\u0084\u0018o\u009c 4\u008a\u0085\u00c6\u0085=\u00996\u00fd\u001e\u00e1?\u00e4\u0094\u0017\u0095\\w{SoilRipper\u0018\u00c3xPpI\u0019\u00e5\u00ed\u001a\u0091\u00ebqn\u009e\u007f\\\u00c2C4r\u00d2>\u0082\u0000(-h\u0013XG\u0000\u00fb\u00bb\u00d5]\u008b\u001a\u00a3P\u00d9\u00f8F\u00ceb(JY\u00f0\u00ba\u00e7\u008c\u00c7$s\u00a6\b\u00a6\"/\u0095i\u008e\u00ca\u00fa\u00f5".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AntiVoid.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00d4bWgp\\r\u001a\u00fe+\u009eQ$Dx\u0096\u00afrd\u00aa^\u009a\u00d6-\u00ec\u00b0OJDi\u0082(,P\u00c6N\u0086Tm\u0084\u00cdO\u00bb\u00de)@\u00d1\u001d\u00d5\u009b\u00f21\n\u007f[S(\u00a9\u008c\u0018\u00fd\u00fcc^l\u00c94E{F\u00c2@\u00bcO\u0083\u0096\r\u00be$/cj\u00d8\u0087\u0083\u009b>K\u0081\u0094\u00c2\u0094{+\u00a7\u0096\u00e9";
                            var17_9 = "\u00d4bWgp\\r\u001a\u00fe+\u009eQ$Dx\u0096\u00afrd\u00aa^\u009a\u00d6-\u00ec\u00b0OJDi\u0082(,P\u00c6N\u0086Tm\u0084\u00cdO\u00bb\u00de)@\u00d1\u001d\u00d5\u009b\u00f21\n\u007f[S(\u00a9\u008c\u0018\u00fd\u00fcc^l\u00c94E{F\u00c2@\u00bcO\u0083\u0096\r\u00be$/cj\u00d8\u0087\u0083\u009b>K\u0081\u0094\u00c2\u0094{+\u00a7\u0096\u00e9".length();
                            var14_10 = 56;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AntiVoid.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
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
                AntiVoid.c = var18_6;
                AntiVoid.d = new String[7];
                AntiVoid.k = new HashMap<K, V>(13);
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
                var6_15 = new long[WatermarkWidget];
                var3_16 = 0;
                var4_17 = "\u00c8\u0085\u0095\u00b2fH+\u0019\u0000\u0093\u00a4,\u000b\u00f8\u00fe?";
                var5_18 = "\u00c8\u0085\u0095\u00b2fH+\u0019\u0000\u0093\u00a4,\u000b\u00f8\u00fe?".length();
                var2_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    var6_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v11 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        AntiVoid.g = var6_15;
        AntiVoid.i = new Integer[WatermarkWidget];
        var28_23 = new KProperty[WatermarkWidget];
        6022433918838641850L ^ var20;
        5155168382395608891L ^ var20;
        var28_23[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiVoid.class, "mode", "getMode()Lsu/catlean/EnumHolder107;", 0));
        7711379995640376038L ^ var20;
        7662996881202658890L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiVoid.class, "rubberBandPacket", "getRubberBandPacket()Z", 0));
        AntiVoid.e = var28_23;
        AntiVoid.s = new AntiVoid(var22Fixall);
        3689620899598551263L ^ var20;
        7131110407750933707L ^ var20;
        AntiVoid.x = SettingFactory.M((ModuleApi)AntiVoid.s, "mode", EnumHolder107.TIMER, null, null, 12, null, var24_2);
        1719903118896710605L ^ var20;
        AntiVoid.L = SettingFactory.R(AntiVoid.s, "rubber-band", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x33F3;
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
                throw new RuntimeException("su/catlean/AntiVoid", exception);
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
            AntiVoid.d[n11] = AntiVoid.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiVoid.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiVoid" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3BBC;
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
                throw new RuntimeException("su/catlean/AntiVoid", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiVoid.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AntiVoid.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiVoid" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiVoid.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiVoid.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

