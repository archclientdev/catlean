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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Criticals;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;

public final class MoreKnockback
extends ModuleBase {
    @NotNull
    public static final MoreKnockback c;
    static final KProperty[] m;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final LambdaFn29 u;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private MoreKnockback(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x2FD6C115EF7EL;
        long cfr_ignored_0 = 0x566188A7FE571869L ^ l10;
        super(l11, "more-knockback", CategoryRegistry.Q(), null, 4, null);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x38E602E45F6BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, m[0], (short)n11, n12);
    }

    private final void j(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4AB5FFA147B4L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        y.P(this, n10, m[0], (short)n11, bl2, (short)n12);
    }

    private final int e(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x6E4875934436L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n12, this, m[1], (short)n13, n14)).intValue();
    }

    private final void A(int n10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x19DE79F8A3F0L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        u.P(this, n11, m[1], (short)n12, n10, (short)n13);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void X(SendPacket var1Fixall) {
        block34: {
            block39: {
                block38: {
                    block37: {
                        block36: {
                            block35: {
                                block33: {
                                    EnumHolder135 = var2_2 = MoreKnockback.b ^ 131467579418588L;
                                    Proxy = EnumHolder135 ^ 47459237318967L;
                                    var4_3 = (int)(Proxy >>> 32);
                                    var5_4 = (int)(Proxy << 32 >>> 48);
                                    var6_5 = (int)(Proxy << 48 >>> 48);
                                    var7_6 = EnumHolder135 ^ 29821702997622L;
                                    var9_7 = EnumHolder135 ^ 36609924627058L;
                                    var11_8 = EnumHolder135 ^ 45637558361068L;
                                    var13_9 = EnumHolder135 ^ 109774516066570L;
                                    ShaderManager = EnumHolder135 ^ 74289635216248L;
                                    var15_10 = (int)(ShaderManager >>> 32);
                                    var16_11 = (int)(ShaderManager << 32 >>> 48);
                                    var17_12 = (int)(ShaderManager << 48 >>> 48);
                                    var18_13 = EnumHolder135 ^ 138020947511914L;
                                    var20_14 = EnumHolder135 ^ 102823970312755L;
                                    var22_15 = EnumHolder135 ^ 41283307876246L;
                                    var25_16 = var1Fixall.getPacket();
                                    var24_17 = ReflectionInterop.a("A", (long)8752345549527114346L, (long)var2_2);
                                    try {
                                        if (!(var25_16 instanceof PlayerInteractEntityC2SPacket)) {
                                            return;
                                        }
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw new NumberFormatException();
                                    }
                                    var26_18 = Criticals.B.n((PlayerInteractEntityC2SPacket)var25_16, var13_9);
                                    try {
                                        try {
                                            ReflectionUtil156 = MovementEngine.v.Y(var15_10, (short)var16_11, (short)var17_12);
                                            if (var24_17 != null) break block33;
                                            if (ReflectionUtil156) {
                                            }
                                            ** GOTO lbl54
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil156 = this.H(var18_13);
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (!ReflectionUtil156) break block34;
lbl54:
                                                // WatermarkWidget sources

                                                if (Criticals.B.p(var7_6, (PlayerInteractEntityC2SPacket)var25_16) != PlayerInteractEntityC2SPacket.InteractType.ATTACK) break block34;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            RenderUtil08 = var26_18 instanceof EndCrystalEntity;
                                            if (var24_17 != null) break block35;
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                        if (RenderUtil08 != 0) break block34;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    RenderUtil08 = var26_18 instanceof LivingEntity;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var24_17 != null) break block36;
                                    if (RenderUtil08 == 0) break block34;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                7162257943827551177L ^ var2_2;
                                RenderUtil08 = ReflectionUtil69.R(var22_15, 0, 100, false, 4, null);
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (var24_17 != null) break block37;
                                7162257943827551177L ^ var2_2;
                                if (RenderUtil08 < 100 - this.e(var4_3, (short)var5_4, var6_5)) break block34;
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                            RenderUtil08 = (int)this.j(var20_14);
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (var24_17 != null) break block38;
                                if (RenderUtil08 != 0) break block34;
                            }
                            catch (NumberFormatException v16) {
                                throw new NumberFormatException();
                            }
                            v17 = Mc.f(var9_7);
                            if (var24_17 != null) break block39;
                        }
                        catch (NumberFormatException v18) {
                            throw new NumberFormatException();
                        }
                        RenderUtil08 = (int)v17.isSprinting();
                    }
                    catch (NumberFormatException v19) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (RenderUtil08 != 0) {
                        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var9_7), ClientCommandC2SPacket.Mode.STOP_SPRINTING), var11_8);
                    }
                }
                catch (NumberFormatException v20) {
                    throw new NumberFormatException();
                }
                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var9_7), ClientCommandC2SPacket.Mode.START_SPRINTING), var11_8);
                Mc.f(var9_7).setSprinting(true);
                v17 = Mc.f(var9_7);
            }
            v17.lastSprinting = true;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean j(long var1Fixall) {
        block44: {
            block45: {
                block48: {
                    block47: {
                        block46: {
                            block42: {
                                block43: {
                                    block39: {
                                        block41: {
                                            block40: {
                                                EnumHolder135 = var1Fixall = MoreKnockback.b ^ var1Fixall;
                                                Proxy = EnumHolder135 ^ 65790651150928L;
                                                var3_2 = (int)(Proxy >>> 48);
                                                var4_3 = (int)(Proxy << 16 >>> 32);
                                                var5_4 = (int)(Proxy << 48 >>> 48);
                                                var6_5 = EnumHolder135 ^ 100939363088357L;
                                                var8_6 = EnumHolder135 ^ 108040840739063L;
                                                var10_7 = ReflectionInterop.a("A", (long)8422269384879566845L, (long)var1Fixall);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ShaderManager = Mc.f((long)var6_5).getAbilities().flying;
                                                                                            if (var10_7 != null) break block39;
                                                                                            if (ShaderManager) break block40;
                                                                                        }
                                                                                        catch (NumberFormatException Internal36) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ShaderManager = Mc.f(var6_5).isGliding();
                                                                                        if (var10_7 != null) break block39;
                                                                                    }
                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (ShaderManager) break block40;
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                ShaderManager = Mc.f(var6_5).hasStatusEffect(StatusEffects.BLINDNESS);
                                                                                if (var10_7 != null) break block39;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!ShaderManager) {
                                                                            }
                                                                            break block40;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        ShaderManager = Intrinsics.areEqual(Mc.i((char)var3_2, var4_3, (short)var5_4).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(var8_6, (Entity)Mc.f(var6_5))))).getBlock(), Blocks.COBWEB);
                                                                        if (var10_7 != null) break block39;
                                                                    }
                                                                    catch (NumberFormatException RenderUtil08) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (ShaderManager) break block40;
                                                                }
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ShaderManager = Mc.f(var6_5).isInLava();
                                                                if (var10_7 != null) break block39;
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (ShaderManager) break block40;
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ShaderManager = Mc.f(var6_5).isSubmergedInWater();
                                                        if (var10_7 != null) break block39;
                                                    }
                                                    catch (NumberFormatException v12) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!ShaderManager) break block41;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ShaderManager = true;
                                            break block39;
                                        }
                                        ShaderManager = false;
                                    }
                                    var11_8 = ShaderManager;
                                    try {
                                        try {
                                            cfr_temp_0 = Mc.f(var6_5).getAttackCooldownProgress(0.5f) - 0.9f;
                                            v14 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                            v15 = var10_7;
                                            if (var1Fixall >= 0L) {
                                                if (v15 != null) break block42;
                                                if (v14 >= 0) break block43;
                                            }
                                            ** GOTO lbl130
                                        }
                                        catch (NumberFormatException v16) {
                                            throw new NumberFormatException();
                                        }
                                        return false;
                                    }
                                    catch (NumberFormatException v17) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v14 = (float)var11_8;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            v15 = var10_7;
lbl130:
                                            // WatermarkWidget sources

                                            if (v15 != null) break block44;
                                            if (v14 != false) break block45;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                        v19 = Mc.f(var6_5).isOnGround();
                                        v20 = var10_7;
                                        if (var1Fixall > 0L) {
                                            if (v20 != null) break block46;
                                        }
                                        ** GOTO lbl163
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                    if (v19) break block47;
                                }
                                catch (NumberFormatException v22) {
                                    throw new NumberFormatException();
                                }
                                cfr_tempFixall = Mc.f((long)var6_5).fallDistance - 0.0;
                                v19 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                            }
                            catch (NumberFormatException v23) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            v20 = var10_7;
lbl163:
                            // WatermarkWidget sources

                            if (v20 != null) break block48;
                            if (v19 <= false) break block47;
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                        v19 = true;
                        break block48;
                    }
                    v19 = false;
                }
                return v19;
            }
            v14 = (float)false;
        }
        return (boolean)v14;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MoreKnockback.b = KeyCombiner.a(-4716257348084685819L, 4182641922263523407L, MethodHandles.lookup().lookupClass()).a(119930464081008L);
                        EnumHolder135 = var20 = MoreKnockback.b ^ 64953964042503L;
                        var22Fixall = EnumHolder135 ^ 128134494398661L;
                        var24_2 = EnumHolder135 ^ 92295730177539L;
                        Proxy = EnumHolder135 ^ 72680190438661L;
                        var26_3 = (int)(Proxy >>> 32);
                        var27_4 = (int)(Proxy << 32 >>> 56);
                        var28_5 = (int)(Proxy << 40 >>> 40);
                        MoreKnockback.f = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[7];
                        var16_9 = 0;
                        var15_10 = "\u00ce\u00d6q\u00d8\u00cc}\u009a\u00c8\u00d8#\u0003\u00e5yvG\u00e4\u0010E(\u00db\u00db3'U\u00d3\u00f7\u00e5\u00c1\u00c64v\u00da4 W\u00ba\u00f4\u0086\u00df\u00d6\u00f85C\u0099\u00bfp(\u0096\u001d\u00b0\u0015q\u00f6\u009c)\u00d6\u00bf\u00a3+\u00b4\u0094\u00c2\u0089`\u00b9\u008c\u0018?\u00d9AdG%\u00c5\u00bf&\u00f0\u00b7\u00f6\u00a6CA\u001c1\u00a0O`\u00d0z\u00eb\u00aa\u0018{\u00fam\u00ab\u00a5\\,N\"\u0098r\u00a0\u0094x\u00f1\u00e4N]R\u00b5\u008d\u00f4\u0003\r";
                        var17_11 = "\u00ce\u00d6q\u00d8\u00cc}\u009a\u00c8\u00d8#\u0003\u00e5yvG\u00e4\u0010E(\u00db\u00db3'U\u00d3\u00f7\u00e5\u00c1\u00c64v\u00da4 W\u00ba\u00f4\u0086\u00df\u00d6\u00f85C\u0099\u00bfp(\u0096\u001d\u00b0\u0015q\u00f6\u009c)\u00d6\u00bf\u00a3+\u00b4\u0094\u00c2\u0089`\u00b9\u008c\u0018?\u00d9AdG%\u00c5\u00bf&\u00f0\u00b7\u00f6\u00a6CA\u001c1\u00a0O`\u00d0z\u00eb\u00aa\u0018{\u00fam\u00ab\u00a5\\,N\"\u0098r\u00a0\u0094x\u00f1\u00e4N]R\u00b5\u008d\u00f4\u0003\r".length();
                        var14_12 = 16;
                        var13_13 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_13;
                            EnumHolder137 = var15_10.substring(EnumHolder136, EnumHolder136 + var14_12);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = MoreKnockback.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "\u0011\u00db\u008a`\u00ae\u001a\u0013x\u00a5|.\u00ce\u00abdM-t>~\u00d9$\u00ec\u00c5\u009d\u00f7\u00be\u0002\u00fe\u00a73.\u00ab\u00caCzL\u00b0>#\u00eb\u0010!\u00f0\u00bb\"e0\u0099R\u00b4\u00df\u0004\u00e8\u009cC\u00f2s";
                            var17_11 = "\u0011\u00db\u008a`\u00ae\u001a\u0013x\u00a5|.\u00ce\u00abdM-t>~\u00d9$\u00ec\u00c5\u009d\u00f7\u00be\u0002\u00fe\u00a73.\u00ab\u00caCzL\u00b0>#\u00eb\u0010!\u00f0\u00bb\"e0\u0099R\u00b4\u00df\u0004\u00e8\u009cC\u00f2s".length();
                            var14_12 = 40;
                            var13_13 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_13;
                                EnumHolder137 = var15_10.substring(RenderUtil08, RenderUtil08 + var14_12);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = MoreKnockback.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                MoreKnockback.d = var18_8;
                MoreKnockback.e = new String[7];
                MoreKnockback.k = new HashMap<K, V>(13);
                var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                    v11 = v11;
                    v11[var1_16] = (byte)(var20 << var1_16 * 8 >>> 56);
                }
                var0_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_17 = new long[4];
                var3_18 = 0;
                var4_19 = "%?\u00f6\u00cb\u009e\u008f\u0088\u0080\u0096\u00a2D\u00b7)\u008f\u0094e";
                var5_20 = "%?\u00f6\u00cb\u009e\u008f\u0088\u0080\u0096\u00a2D\u00b7)\u008f\u0094e".length();
                var2_21 = 0;
                while (true) {
                    var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                    v12 = var6_17;
                    v13 = var3_18++;
                    v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "\u00f6\u00f1t\u00ff\u00aa\u00a9zA\u00ea\u0000\u0004DVS\u00b2\u00c6";
                    var5_20 = "\u00f6\u00f1t\u00ff\u00aa\u00a9zA\u00ea\u0000\u0004DVS\u00b2\u00c6".length();
                    var2_21 = 0;
                    while (true) {
                        var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                        v12 = var6_17;
                        v13 = var3_18++;
                        v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v14;
            var10_24 = var0_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v16 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        MoreKnockback.g = var6_17;
        MoreKnockback.i = new Integer[4];
        var29_25 = new KProperty[WatermarkWidget];
        5549302581907158641L ^ var20;
        825138201637403002L ^ var20;
        var29_25[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(MoreKnockback.class, "inMove", "getInMove()Z", 0));
        8909588004432064052L ^ var20;
        2625085589529326889L ^ var20;
        var29_25[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(MoreKnockback.class, "chance", "getChance()I", 0));
        MoreKnockback.m = var29_25;
        MoreKnockback.c = new MoreKnockback(var26_3, (byte)var27_4, var28_5);
        557546194917566287L ^ var20;
        7077494687582605530L ^ var20;
        MoreKnockback.y = SettingFactory.R(MoreKnockback.c, "allow-while-move", true, null, null, 12, var24_2, null);
        3399105944455001241L ^ var20;
        1088206106252567493L ^ var20;
        7162200214712184082L ^ var20;
        7374170833186905721L ^ var20;
        MoreKnockback.u = SettingFactory.o(MoreKnockback.c, "chance", 100, new IntRange(0, 100), var22Fixall, null, null, 24, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1092;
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
                throw new RuntimeException("su/catlean/MoreKnockback", exception);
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
            MoreKnockback.e[n11] = MoreKnockback.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MoreKnockback.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MoreKnockback" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2DAF;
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
                throw new RuntimeException("su/catlean/MoreKnockback", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MoreKnockback.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MoreKnockback.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MoreKnockback" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MoreKnockback.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MoreKnockback.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

