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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.EntityUtil27;
import su.catlean.EntityUtil28;

public final class PlayerHolder {
    @NotNull
    private final PlayerEntity P;
    @NotNull
    private final ClickGuiState a;
    private boolean j;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long i;

    public PlayerHolder(@NotNull PlayerEntity entity, long a10, @NotNull ClickGuiState animation, boolean removing) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(entity, (String)((Object)PlayerHolder.a("i", (int)22451, (long)(0x7988BEA100DD5F31L ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)PlayerHolder.a("i", (int)30274, (long)(0x13961EA41A897ECAL ^ a10))));
        this.P = entity;
        this.a = animation;
        this.j = removing;
    }

    public /* synthetic */ d1(PlayerEntity playerEntity, ClickGuiState aa2, boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker, long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x5A1F8DE3BBB6L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x720FF6E2D173L;
        if ((n10 & WatermarkWidget) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_QUINT, i, (short)n11, (short)n12, n13);
        }
        if ((n10 & 4) != 0) {
            bl2 = false;
        }
        this(playerEntity, l13, aa2, bl2);
    }

    @NotNull
    public final PlayerEntity Q() {
        return this.P;
    }

    @NotNull
    public final ClickGuiState k() {
        return this.a;
    }

    public final boolean b() {
        return this.j;
    }

    public final void f(boolean bl2) {
        this.j = bl2;
    }

    @NotNull
    public final String N(int n10, long l10) {
        Formatting formatting;
        long l11;
        long l12 = l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ b;
        long l13 = l12 ^ 0x7A8759BC1714L;
        long l14 = l12 ^ 0x69094D29482FL;
        long l15 = l12 ^ 0x4B335DAA8039L;
        int n11 = (int)(l15 >>> 32);
        int n12 = (int)(l15 << 32 >>> 48);
        int n13 = (int)(l15 << 48 >>> 48);
        try {
            formatting = EntityUtil27.F(n11, (short)n12, this.P, n13) ? Formatting.GREEN : Formatting.WHITE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        int n14 = EntityUtil28.o.X(this.P, l14);
        int n15 = MathKt.roundToInt(Mc.f(l13).distanceTo((Entity)this.P));
        int n16 = MathKt.roundToInt(this.P.getHealth() + this.P.getAbsorptionAmount());
        Formatting formatting2 = Formatting.RESET;
        String string = this.P.getGameProfile().name();
        return formatting + string + formatting2 + (String)((Object)PlayerHolder.a("i", (int)12997, (long)(0x68194F9CDF1DF415L ^ l11))) + n16 + (String)((Object)PlayerHolder.a("i", (int)3348, (long)(0x24622BABD50B4BC1L ^ l11))) + n15 + (String)((Object)PlayerHolder.a("i", (int)29353, (long)(0x6B7055AB478DB474L ^ l11))) + n14 + (String)((Object)PlayerHolder.a("i", (int)16742, (long)(0x4A0EE761E9F107B5L ^ l11)));
    }

    @NotNull
    public final PlayerEntity l() {
        return this.P;
    }

    @NotNull
    public final ClickGuiState i() {
        return this.a;
    }

    public final boolean L() {
        return this.j;
    }

    @NotNull
    public final PlayerHolder b(long a10, @NotNull PlayerEntity entity, @NotNull ClickGuiState animation, boolean removing) {
        long l10 = (a10 = b ^ a10) ^ 0x43721230FCB3L;
        Intrinsics.checkNotNullParameter(entity, (String)((Object)PlayerHolder.a("i", (int)19727, (long)(0x50F545B483B5A41EL ^ a10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)PlayerHolder.a("i", (int)26502, (long)(0x2C31A0E1739A0E9AL ^ a10))));
        return new PlayerHolder(entity, l10, animation, removing);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ PlayerHolder r(PlayerHolder var0, PlayerEntity var1Fixall, ClickGuiState var2_2, boolean var3_3, int var4_4, long var5_5, Object var7_6) {
        block14: {
            block13: {
                block11: {
                    block12: {
                        block9: {
                            block10: {
                                var8_7 = (var5_5 = PlayerHolder.b ^ var5_5) ^ 122055888967958L;
                                var10_8 = ReflectionInterop.a("A", (long)4468426064057438139L, (long)var5_5);
                                try {
                                    EnumHolder135 = var4_4 & 1;
                                    if (var10_8 != null) break block9;
                                    if (EnumHolder135 == 0) break block10;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = var0.P;
                            }
                            EnumHolder135 = var4_4 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var10_8;
                            if (var5_5 > 0L) {
                                if (ShaderManager != null) break block11;
                                if (EnumHolder135 == 0) break block12;
                            }
                            ** GOTO lbl35
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 = var0.a;
                    }
                    EnumHolder135 = var4_4 & 4;
                }
                try {
                    try {
                        ShaderManager = var10_8;
lbl35:
                        // WatermarkWidget sources

                        if (ShaderManager != null) break block13;
                        if (EnumHolder135 == 0) break block14;
                    }
                    catch (NumberFormatException ReflectionUtil156) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = (int)var0.j;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            var3_3 = EnumHolder135;
        }
        return var0.b(var8_7, var1Fixall, var2_2, var3_3);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x407E3B72CE6AL;
        boolean bl2 = this.j;
        ClickGuiState aa2 = this.a;
        PlayerEntity playerEntity = this.P;
        long cfr_ignored_0 = 0x32DB43FB801EA75EL ^ l10;
        long cfr_ignoredFixall = 0x61A4C786BDCB1CEL ^ l10;
        long cfr_ignored_2 = 0x1DB9FC9784EC1C53L ^ l10;
        return "PlayerHolder(entity=" + playerEntity + ", animation=" + aa2 + ", removing=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x66D4A0634B79L;
        int n10 = this.P.hashCode();
        long cfr_ignored_0 = 0x566238AA4C3255EDL ^ l10;
        n10 = n10 * 31 + this.a.hashCode();
        long cfr_ignoredFixall = 0x33577F1267280463L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.j);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block28: {
            block29: {
                PlayerHolder d12;
                CallSite callSite;
                block26: {
                    block27: {
                        block24: {
                            block25: {
                                Object object;
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                long l10 = b ^ 0x2329353544F0L;
                                                callSite = ReflectionInterop.a("A", (long)6428184475636394125L, (long)l10);
                                                try {
                                                    try {
                                                        object = this;
                                                        if (callSite != null) break block20;
                                                        if (object != other) break block21;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    return true;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            object = other;
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block22;
                                                if (object instanceof PlayerHolder) break block23;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return false;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    object = other;
                                }
                                d12 = (PlayerHolder)object;
                                try {
                                    try {
                                        bl2 = Intrinsics.areEqual(this.P, d12.P);
                                        if (callSite != null) break block24;
                                        if (bl2) break block25;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl2 = Intrinsics.areEqual(this.a, d12.a);
                        }
                        try {
                            try {
                                if (callSite != null) break block26;
                                if (bl2) break block27;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = this.j;
                }
                try {
                    try {
                        if (callSite != null) break block28;
                        if (bl2 == d12.j) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            PlayerHolder.b = KeyCombiner.a(4573243428787491907L, 7359242991246735017L, MethodHandles.lookup().lookupClass()).a(3489862514662L);
                            PlayerHolder.e = new HashMap<K, V>(13);
                            var16 = PlayerHolder.b ^ 108611118649429L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[11];
                            var23_4 = 0;
                            var22_5 = "\u0095\u0097d\u00bce\u0097\u00b8+T\u0003Y5\u00e6\u001aK\u0086\u00fcR\u00c2\u00c4w>\".G\u00b6\u00a2\u00d0\u00e2\u00be\u00a6\u009bn\u0080I_s'\u0012Z gu;\u00db\u00df\u00a3\u001d[\u0098\u009d\u00f8B\u00f0\u00bcQ\u00c0wN\u00b2#\u00c7+\u00e9'\u009b\u00a1\u00cb\u00fa\u00e5\u00b1\u009ey\u0010V\u00dfo\u0099T\u009b\u00ba\u0088\u0000\u00f2\u00db\u00d9=\u00c5c\b\u0010\u00f6\u001d\u00cf\u00fb/\u00db\u00a8\u00c1\u00d3a@9hM\u00eav\u0010\u00b7\u00edl\u00f2\u00f2\u00a6\n\u00b5K\u00eb\u00f4\u00f6\u008c\u0002\u0014\u00bd\u0018\u00fc \u00a4_}\u00057\u0019\u00da\u00f2\u0084x\u0002\u00f3\u001d\u00fa2\u00a04>\u0011\u008fz\u00ba \u00c6\u0097\u00cd\u00e1Z<\u00a8F\u00d4\u0010\u00e7#\u00dd\u0083&gJ\u00d2#\u00eeq\u00b2\u00ec\u00dc\u00cc+A2\u00d2\u0090\u00a5-\u0010M\u008eI`\u00f5\u00fb\u00d2\b\u00dd\u00bb\u007f\u008e\u009b\u00e4\u00cc\u0012\u0010l\r\u00fcyh\u00ee:U\u009c\u00a5\u00efZR\u00df,\u0084";
                            var24_6 = "\u0095\u0097d\u00bce\u0097\u00b8+T\u0003Y5\u00e6\u001aK\u0086\u00fcR\u00c2\u00c4w>\".G\u00b6\u00a2\u00d0\u00e2\u00be\u00a6\u009bn\u0080I_s'\u0012Z gu;\u00db\u00df\u00a3\u001d[\u0098\u009d\u00f8B\u00f0\u00bcQ\u00c0wN\u00b2#\u00c7+\u00e9'\u009b\u00a1\u00cb\u00fa\u00e5\u00b1\u009ey\u0010V\u00dfo\u0099T\u009b\u00ba\u0088\u0000\u00f2\u00db\u00d9=\u00c5c\b\u0010\u00f6\u001d\u00cf\u00fb/\u00db\u00a8\u00c1\u00d3a@9hM\u00eav\u0010\u00b7\u00edl\u00f2\u00f2\u00a6\n\u00b5K\u00eb\u00f4\u00f6\u008c\u0002\u0014\u00bd\u0018\u00fc \u00a4_}\u00057\u0019\u00da\u00f2\u0084x\u0002\u00f3\u001d\u00fa2\u00a04>\u0011\u008fz\u00ba \u00c6\u0097\u00cd\u00e1Z<\u00a8F\u00d4\u0010\u00e7#\u00dd\u0083&gJ\u00d2#\u00eeq\u00b2\u00ec\u00dc\u00cc+A2\u00d2\u0090\u00a5-\u0010M\u008eI`\u00f5\u00fb\u00d2\b\u00dd\u00bb\u007f\u008e\u009b\u00e4\u00cc\u0012\u0010l\r\u00fcyh\u00ee:U\u009c\u00a5\u00efZR\u00df,\u0084".length();
                            var21_7 = 40;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block15;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = PlayerHolder.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u0090\u00c6\u00f6}\u0096\u00d1\u00d0;\u00f3k}!\u0096X\u00a3\u00df\u001e\f\u0018\u00af\u00ae\ro\u00b7\u0010\u0089\u000b\u0014\u00f3\u00b3\u00aa{\u00e8\u00dc\u0080\u0088\n[\u00c1\u00daz";
                                var24_6 = "\u0090\u00c6\u00f6}\u0096\u00d1\u00d0;\u00f3k}!\u0096X\u00a3\u00df\u001e\f\u0018\u00af\u00ae\ro\u00b7\u0010\u0089\u000b\u0014\u00f3\u00b3\u00aa{\u00e8\u00dc\u0080\u0088\n[\u00c1\u00daz".length();
                                var21_7 = 24;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = PlayerHolder.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                        switch (EnumHolder136) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl51:
                            // 1 sources

                            ** continue;
                        }
                    }
                    PlayerHolder.c = var25_3;
                    PlayerHolder.d = new String[11];
                    PlayerHolder.h = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[WatermarkWidget];
                    var8_13 = 0;
                    var9_14 = "I\u00c1\u00efr8\u00f8\u00e5\u0012Q+\u00c0c\u00cc\u0085\u009d\u00e6";
                    var10_15 = "I\u00c1\u00efr8\u00f8\u00e5\u0012Q+\u00c0c\u00cc\u0085\u009d\u00e6".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl73:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            PlayerHolder.f = var11_12;
            PlayerHolder.g = new Integer[WatermarkWidget];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl99:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = 542205851570089987L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        PlayerHolder.i = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x53C9;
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
                throw new RuntimeException("su/catlean/PlayerHolder", exception);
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
            PlayerHolder.d[n11] = PlayerHolder.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PlayerHolder.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PlayerHolder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E48;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PlayerHolder", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PlayerHolder.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PlayerHolder.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/PlayerHolder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerHolder.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerHolder.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

