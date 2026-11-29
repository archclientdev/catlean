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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.FiDF6;
import su.catlean.EntityUtil19;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.AutoActionBase;
import su.catlean.AutoCrystal;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.ServerPlayers;
import su.catlean.EnumHolder135;
import su.catlean.EnumHolder140;
import su.catlean.AcGb7;
import su.catlean.LambdaFn41;

public final class AutoWeb
extends AutoActionBase {
    @NotNull
    public static final AutoWeb s;
    static final KProperty[] y;
    @NotNull
    private static final LambdaFn41 m;
    @NotNull
    private static final LambdaFn41 W;
    private static final long c;
    private static final String[] e;
    private static final String[] k;
    private static final Map q;
    private static final long[] z;
    private static final Integer[] A;
    private static final Map B;

    private AutoWeb(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4B0D6269C819L;
        long cfr_ignored_0 = 0x5FD880DB8B8BE968L ^ l10;
        long cfr_ignoredFixall = 0x31B4CC8A599D64E2L ^ l10;
        long cfr_ignored_2 = 0x32BDD34C94131A19L ^ l10;
        super("auto-web", l11, CategoryRegistry.Q(), 132, false, 8, null);
    }

    private final FiDF6 t(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x4815EDCF7F53L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (FiDF6)((Object)m.k((short)n12, this, y[0], (short)n13, n14));
    }

    private final void L(FiDF6 b32, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x5B07307959B1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        m.P(this, n10, y[0], (short)n11, (Object)b32, (short)n12);
    }

    private final EnumHolder140 T(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1D949FBAB99CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder140)((Object)W.k((short)n10, this, y[1], (short)n11, n12));
    }

    private final void m(char c10, EnumHolder140 ve2, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x134816A19DA3L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        W.P(this, n11, y[1], (short)n12, (Object)ve2, (short)n13);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void S(@NotNull PlayerUpdateEvent e) {
        block58: {
            block48: {
                block57: {
                    block56: {
                        block55: {
                            block53: {
                                block54: {
                                    block52: {
                                        block49: {
                                            block50: {
                                                block51: {
                                                    EnumHolder135 = var2_2 = AutoWeb.c ^ 31589854373707L;
                                                    Proxy = EnumHolder135 ^ 2145363020612L;
                                                    var4_3 = (int)(Proxy >>> 48);
                                                    var5_4 = (int)(Proxy << 16 >>> 32);
                                                    var6_5 = (int)(Proxy << 48 >>> 48);
                                                    var7_6 = EnumHolder135 ^ 10051859247148L;
                                                    ShaderManager = EnumHolder135 ^ 74194920537634L;
                                                    var9_7 = (int)(ShaderManager >>> 48);
                                                    var10_8 = (int)(ShaderManager << 16 >>> 48);
                                                    var11_9 = (int)(ShaderManager << 32 >>> 32);
                                                    var12_10 = EnumHolder135 ^ 57035630586890L;
                                                    var14_11 = EnumHolder135 ^ 65665560612028L;
                                                    Internal36 = EnumHolder135 ^ 112557519399621L;
                                                    var16_12 = (int)(Internal36 >>> 32);
                                                    var17_13 = (int)(Internal36 << 32 >>> 48);
                                                    var18_14 = (int)(Internal36 << 48 >>> 48);
                                                    ReflectionUtil156 = EnumHolder135 ^ 88357527493084L;
                                                    var19_15 = (int)(ReflectionUtil156 >>> 32);
                                                    var20_16 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                    var21_17 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                    EnumHolder136 = EnumHolder135 ^ 120008691264160L;
                                                    var22_18 = (int)(EnumHolder136 >>> 48);
                                                    var23_19 = (int)(EnumHolder136 << 16 >>> 32);
                                                    var24_20 = (int)(EnumHolder136 << 48 >>> 48);
                                                    var25_21 = EnumHolder135 ^ 99266970334145L;
                                                    var27_22 = EnumHolder135 ^ 54260561991959L;
                                                    EnumHolder137 = ReflectionInterop.a("A", (long)-8251691782168752923L, (long)var2_2);
                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                    5053968199804559649L ^ var2_2;
                                                    var31_23 = ServerPlayers.q(ServerPlayers.c, this.G(var27_22), EnumHolder113.FOV, false, false, 12, null, var25_21);
                                                    var30_24 = EnumHolder137;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (this.t(var16_12, var17_13, (short)var18_14) != FiDF6.AUTO) break block48;
                                                                        ReflectionUtil157 = Aura.B.Z(var7_6);
                                                                        if (var30_24 != null) break block49;
                                                                    }
                                                                    catch (NumberFormatException RenderUtil08) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (!ReflectionUtil157) break block50;
                                                                }
                                                                catch (NumberFormatException ItemUtil10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v10 = Aura.B.hL();
                                                                if (var30_24 != null) break block51;
                                                            }
                                                            catch (NumberFormatException v11) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v10 == null) break block50;
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v10 = Aura.B.hL();
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    ReflectionUtil157 = v10 instanceof PlayerEntity;
                                                    if (var30_24 != null) break block49;
                                                    if (!ReflectionUtil157) break block50;
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                                v15 = Aura.B.hL();
                                                6870028542730135128L ^ var2_2;
                                                Intrinsics.checkNotNull(v15, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                                var31_23 = (PlayerEntity)v15;
                                            }
                                            try {
                                                v16 = AutoCrystal.V;
                                                if (var30_24 != null) break block52;
                                                ReflectionUtil157 = v16.Z(var7_6);
                                            }
                                            catch (NumberFormatException v17) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        if (!ReflectionUtil157) break block54;
                                        v16 = AutoCrystal.V;
                                    }
                                    try {
                                        v18 = v16.A7();
                                        if (var30_24 != null) break block53;
                                        if (v18 == null) break block54;
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    v20 = AutoCrystal.V.A7();
                                    Intrinsics.checkNotNull(v20);
                                    var31_23 = v20;
                                }
                                v18 = var31_23;
                            }
                            try {
                                try {
                                    if (v18 != null) {
                                        v21 = AcGb7.s;
                                        v22 = var31_23;
                                        if (this.T(var12_10) == EnumHolder140.OFF) break block55;
                                    }
                                    ** GOTO lbl147
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                                v24 = true;
                                break block56;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                        }
                        v24 = false;
                    }
                    var29_25 = v24;
                    try {
                        if (!v21.u(v22, (char)var22_18, var23_19, (char)var24_20, var29_25)) break block57;
lbl147:
                        // WatermarkWidget sources

                        return;
                    }
                    catch (NumberFormatException v26) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    this.E(var14_11, var31_23);
                    if (var30_24 == null) break block58;
                    ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-8225935482815689108L, (long)var2_2);
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
            }
            for (AbstractClientPlayerEntity var33_27 : Mc.i((char)var4_3, var5_4, (short)var6_5).getPlayers()) {
                block63: {
                    block62: {
                        block61: {
                            block60: {
                                block59: {
                                    try {
                                        try {
                                            v28 = Intrinsics.areEqual(var33_27, Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).player);
                                            if (var30_24 != null) break block59;
                                            if (v28 == 0) {
                                            }
                                            ** GOTO lbl227
                                        }
                                        catch (NumberFormatException v29) {
                                            throw new NumberFormatException();
                                        }
                                        Intrinsics.checkNotNull(var33_27);
                                        v28 = (int)EntityUtil27.F(var19_15, (short)var20_16, (PlayerEntity)var33_27, var21_17);
                                    }
                                    catch (NumberFormatException v30) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        if (var30_24 != null) break block60;
                                        if (v28 == 0) {
                                        }
                                        ** GOTO lbl227
                                    }
                                    catch (NumberFormatException v31) {
                                        throw new NumberFormatException();
                                    }
                                    v32 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).player;
                                    Intrinsics.checkNotNull(v32);
                                    cfr_temp_0 = var33_27.distanceTo((Entity)v32) - this.G(var27_22);
                                    v28 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                }
                                catch (NumberFormatException v33) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (v28 <= 0) {
                                        v34 = AcGb7.s;
                                        v35 = (PlayerEntity)var33_27;
                                        if (this.T(var12_10) == EnumHolder140.OFF) break block61;
                                    }
                                    ** GOTO lbl227
                                }
                                catch (NumberFormatException v36) {
                                    throw new NumberFormatException();
                                }
                                v37 = true;
                                break block62;
                            }
                            catch (NumberFormatException v38) {
                                throw new NumberFormatException();
                            }
                        }
                        v37 = false;
                    }
                    var29_25 = v37;
                    try {
                        if (!v34.u(v35, (char)var22_18, var23_19, (char)var24_20, var29_25)) break block63;
lbl227:
                        // 4 sources

                        if (var30_24 == null) continue;
                    }
                    catch (NumberFormatException v39) {
                        throw new NumberFormatException();
                    }
                }
                this.E(var14_11, (PlayerEntity)var33_27);
                if (var30_24 == null) continue;
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void E(long var1Fixall, PlayerEntity var3_2) {
        block30: {
            block28: {
                block29: {
                    block25: {
                        block26: {
                            block27: {
                                EnumHolder135 = var1Fixall = AutoWeb.c ^ var1Fixall;
                                Proxy = EnumHolder135 ^ 60201657248840L;
                                var4_3 = (int)(Proxy >>> 48);
                                var5_4 = (int)(Proxy << 16 >>> 32);
                                var6_5 = (int)(Proxy << 48 >>> 48);
                                ShaderManager = EnumHolder135 ^ 133397045587859L;
                                var7_6 = (int)(ShaderManager >>> 56);
                                var8_7 = ShaderManager << 8 >>> 8;
                                Internal36 = EnumHolder135 ^ 127859332815150L;
                                var10_8 = (int)(Internal36 >>> 48);
                                var11_9 = (int)(Internal36 << 16 >>> 48);
                                var12_10 = (int)(Internal36 << 32 >>> 32);
                                ReflectionUtil156 = EnumHolder135 ^ 141776181785L;
                                var13_11 = (int)(ReflectionUtil156 >>> 32);
                                var14_12 = (int)(ReflectionUtil156 << 32 >>> 56);
                                var15_13 = (int)(ReflectionUtil156 << 40 >>> 40);
                                var16_14 = EnumHolder135 ^ 5415676726022L;
                                var18_15 = EnumHolder135 ^ 122414787716847L;
                                EnumHolder136 = EnumHolder135 ^ 134015478621655L;
                                var20_16 = (int)(EnumHolder136 >>> 32);
                                var21_17 = (int)(EnumHolder136 << 32 >>> 56);
                                var22_18 = (int)(EnumHolder136 << 40 >>> 40);
                                var24_19 = new ArrayList<BlockPos>();
                                var23_20 = ReflectionInterop.a("A", (long)7669679885365717993L, (long)var1Fixall);
                                EnumHolder137 = BlockPos.ofFloored((Position)((Position)EntityUtil19.Y.P(var3_2, var13_11, (byte)var14_12, AcGb7.s.d((byte)var7_6, var8_7, var3_2), var15_13)));
                                Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)AutoWeb.c("x", (int)15495, (long)(920255434685324888L ^ var1Fixall)));
                                var25_21 = EnumHolder137;
                                try {
                                    try {
                                        try {
                                            try {
                                                ReflectionUtil157 = this.T(var16_14);
                                                RenderUtil08 = EnumHolder140.ONLY;
                                                if (var23_20 != null) break block25;
                                                if (ReflectionUtil157 == RenderUtil08) break block26;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            v10 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var25_21).getBlock() instanceof FluidBlock;
                                            v11 = var23_20;
                                            if (var1Fixall > 0L) {
                                                if (v11 != null) break block27;
                                            }
                                            ** GOTO lbl76
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        if (v10) break block26;
                                    }
                                    catch (NumberFormatException v13) {
                                        throw new NumberFormatException();
                                    }
                                    v14 = Mc.H((short)((short)var10_8), (short)((short)var11_9), (int)var12_10).player;
                                    Intrinsics.checkNotNull(v14);
                                    v10 = Intrinsics.areEqual(var25_21, BlockPos.ofFloored((Position)((Position)this.W(var18_15, (Entity)v14))));
                                }
                                catch (NumberFormatException v15) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    v11 = var23_20;
lbl76:
                                    // WatermarkWidget sources

                                    if (v11 != null || v10) break block26;
                                }
                                catch (NumberFormatException v16) {
                                    throw new NumberFormatException();
                                }
                                v10 = var24_19.add(var25_21);
                            }
                            catch (NumberFormatException v17) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            v18 /* !! */  = this;
                            if (var23_20 != null) break block28;
                            ReflectionUtil157 = v18 /* !! */ .T(var16_14);
                            RenderUtil08 = EnumHolder140.OFF;
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (ReflectionUtil157 == RenderUtil08) break block29;
                                        v20 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var25_21.up()).getBlock() instanceof FluidBlock;
                                        if (var23_20 != null) break block30;
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                    if (v20) break block29;
                                }
                                catch (NumberFormatException v22) {
                                    throw new NumberFormatException();
                                }
                                if (var1Fixall < 0L) break block30;
                                v23 = var25_21.up();
                                v24 = Mc.H((short)((short)var10_8), (short)((short)var11_9), (int)var12_10).player;
                                Intrinsics.checkNotNull(v24);
                                v20 = Intrinsics.areEqual(v23, BlockPos.ofFloored((Position)((Position)v24.getEyePos())));
                                if (var23_20 != null) break block30;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            if (v20) break block29;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                        var24_19.add(var25_21.up());
                    }
                    catch (NumberFormatException v27) {
                        throw new NumberFormatException();
                    }
                }
                v18 /* !! */  = this;
            }
            v20 = AutoActionBase.X(v18 /* !! */ , var24_19, false, var20_16, (byte)var21_17, var22_18, false, null, false, (int)AutoWeb.f("b", (int)11757, (long)(6651173296371800205L ^ var1Fixall)), null);
        }
    }

    @Override
    @NotNull
    protected List W(long l10) {
        return CollectionsKt.listOf(Blocks.COBWEB);
    }

    @Override
    @NotNull
    protected EnumHolder135 c() {
        return EnumHolder135.NONE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoWeb.c = KeyCombiner.a(5316543091118300176L, 459731665215369197L, MethodHandles.lookup().lookupClass()).a(213942190039439L);
                        EnumHolder135 = var20 = AutoWeb.c ^ 122746048192530L;
                        var22Fixall = EnumHolder135 ^ 34063158029553L;
                        var24_2 = EnumHolder135 ^ 46874763291882L;
                        AutoWeb.q = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[9];
                        var16_6 = 0;
                        var15_7 = "\u009d^\u00cf5\u0012 \u00ea=\u00b3\u00c0Q\u00a1&\u00a1\u00f6\u009e\u00ad\u00a84\u00acN>\u0019\u00f4\u008d\u00bdL\u00d5k5\u0003\u00a38']Ru\u0015\u00b8\u00deQ%\u00c2\u00af\u009e\u000bn;\u001db\u00ca\u00fa,\u00d9j\u00e1\u00fc\bJ\u00c1\u009a0Q\u009d\u00f8\u0002v1\u008f\u00df\u00dd~n\u00a7&\r\u00a1\u00db12\u00cd`\u00cb\u00c5\u00f9\u00f3A\u00b1\u00ad\u0010\u0093\u001e\u00198\f\u00bb{\u00d5\u00c7TTG\u00e5FI\u00d2 \u00bb\u00f8\u00bb\u00e1\u00e1\u00bc\u00a8\u00f5{\u0012\u00aa\u008e{\u001bo\u00e3P\u00a44\u0087Fl\u00b7*\u00ad\"\u00a0\u0005=\u001aP\u00d5 \u00d8g\b~\u00f1W\u00d3\u00d6\u00ba\r:g\u0085'K\u001e$6\u0082\u00daWS8\u00ab\u00dc\u00bf\u00ae\u00bc\u00a6\u0085-< \u00e5Z\nc\u00a6\f\u000b\u008bq\u00bb\u0004\u00c5E\u0012\u00f7\u00a7\u00de\u00e1\u0002&\u00fb\u007f\u00ae\u00c1\u0003+S3I\u008c\u008a\u0010x\u007f\u0000\u00f9%[\u00bf\u00e6\u0098w\u00f5\u0016\u00e2h\u008bi/\u00dd\u0007\u00a0_\u0083\t\u00aa\u00f8\u00e7\u00b55\u00df\u00e0e=\u00cc\u001c\u009bW\u00b4\u00d5\u00d7^(l:\nyA\u00e68\n\u00b8V\u00a2\u00d8o\u00c8\u00ae\u0083\u00f7!\u00e2\u00c5\u00d7:e\u00e2\u00da\u00ce\u00cdF\u0002\u00da\u0019\u0083\u0000\n\u001c\u008c\u00eb\r\u00f5\u00dd\u009fTF(N\u00ba\u0099\u00d2\u00a4\u0006\u00d8\u001c\u0094 \u0089\u00a3\u000e4\u009eip\u00aa\u0086\u00e0\f\u001e\u00ef\u00a2\u0080\u00cdA@\u00fd\u00d4\u00e9i\"]\u001a4";
                        var17_8 = "\u009d^\u00cf5\u0012 \u00ea=\u00b3\u00c0Q\u00a1&\u00a1\u00f6\u009e\u00ad\u00a84\u00acN>\u0019\u00f4\u008d\u00bdL\u00d5k5\u0003\u00a38']Ru\u0015\u00b8\u00deQ%\u00c2\u00af\u009e\u000bn;\u001db\u00ca\u00fa,\u00d9j\u00e1\u00fc\bJ\u00c1\u009a0Q\u009d\u00f8\u0002v1\u008f\u00df\u00dd~n\u00a7&\r\u00a1\u00db12\u00cd`\u00cb\u00c5\u00f9\u00f3A\u00b1\u00ad\u0010\u0093\u001e\u00198\f\u00bb{\u00d5\u00c7TTG\u00e5FI\u00d2 \u00bb\u00f8\u00bb\u00e1\u00e1\u00bc\u00a8\u00f5{\u0012\u00aa\u008e{\u001bo\u00e3P\u00a44\u0087Fl\u00b7*\u00ad\"\u00a0\u0005=\u001aP\u00d5 \u00d8g\b~\u00f1W\u00d3\u00d6\u00ba\r:g\u0085'K\u001e$6\u0082\u00daWS8\u00ab\u00dc\u00bf\u00ae\u00bc\u00a6\u0085-< \u00e5Z\nc\u00a6\f\u000b\u008bq\u00bb\u0004\u00c5E\u0012\u00f7\u00a7\u00de\u00e1\u0002&\u00fb\u007f\u00ae\u00c1\u0003+S3I\u008c\u008a\u0010x\u007f\u0000\u00f9%[\u00bf\u00e6\u0098w\u00f5\u0016\u00e2h\u008bi/\u00dd\u0007\u00a0_\u0083\t\u00aa\u00f8\u00e7\u00b55\u00df\u00e0e=\u00cc\u001c\u009bW\u00b4\u00d5\u00d7^(l:\nyA\u00e68\n\u00b8V\u00a2\u00d8o\u00c8\u00ae\u0083\u00f7!\u00e2\u00c5\u00d7:e\u00e2\u00da\u00ce\u00cdF\u0002\u00da\u0019\u0083\u0000\n\u001c\u008c\u00eb\r\u00f5\u00dd\u009fTF(N\u00ba\u0099\u00d2\u00a4\u0006\u00d8\u001c\u0094 \u0089\u00a3\u000e4\u009eip\u00aa\u0086\u00e0\f\u001e\u00ef\u00a2\u0080\u00cdA@\u00fd\u00d4\u00e9i\"]\u001a4".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoWeb.c(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00f6-G/\u00d5\u00f9\u00e8\u00bf:\u00b8\u009eN\u001f`\u00ca5H\u0089}x\u009d\u00f8?\u0002\u00b8\u00c2c!\u00c6\u0083!\t?<NB\u00ba\u00ce\u00bc\u00f6\u00e4D\u009eA\u00bd\u0017\u00d3i\u00cd\u00a4\"f\u00da\u00cf\u00e5\u00d3\u0010\u0010\u00b1\u0017>[\u0090\u00e1hA,\u00e6\u00cd\u00f2zs\u0091";
                            var17_8 = "\u00f6-G/\u00d5\u00f9\u00e8\u00bf:\u00b8\u009eN\u001f`\u00ca5H\u0089}x\u009d\u00f8?\u0002\u00b8\u00c2c!\u00c6\u0083!\t?<NB\u00ba\u00ce\u00bc\u00f6\u00e4D\u009eA\u00bd\u0017\u00d3i\u00cd\u00a4\"f\u00da\u00cf\u00e5\u00d3\u0010\u0010\u00b1\u0017>[\u0090\u00e1hA,\u00e6\u00cd\u00f2zs\u0091".length();
                            var14_9 = 56;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoWeb.c(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoWeb.e = var18_5;
                AutoWeb.k = new String[9];
                AutoWeb.B = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[5];
                var3_15 = 0;
                var4_16 = "\u00d17}\u009e\u009d\u00d9\u00d8\u001f\u00c4\b\u00b3I\u0091\u00d8\u000e\u00d8\u009bh\u00ce\u00af\u00ed\u000f\u00b1\u001b";
                var5_17 = "\u00d17}\u009e\u009d\u00d9\u00d8\u001f\u00c4\b\u00b3I\u0091\u00d8\u000e\u00d8\u009bh\u00ce\u00af\u00ed\u000f\u00b1\u001b".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u0094\u0014\u00e7\u0019\u0098\u00db\u00af\u00aa3\u00b5to\u00df\u00e0\u008e\u000f";
                    var5_17 = "\u0094\u0014\u00e7\u0019\u0098\u00db\u00af\u00aa3\u00b5to\u00df\u00e0\u008e\u000f".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        AutoWeb.z = var6_14;
        AutoWeb.A = new Integer[5];
        var26_22 = new KProperty[WatermarkWidget];
        6293095179895803769L ^ var20;
        3746028415293256904L ^ var20;
        var26_22[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWeb.class, "targetMode", "getTargetMode()Lsu/catlean/FiDF6;", 0));
        5794378048101953431L ^ var20;
        4884272358283885879L ^ var20;
        var26_22[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWeb.class, "face", "getFace()Lsu/catlean/EnumHolder140;", 0));
        AutoWeb.y = var26_22;
        AutoWeb.s = new AutoWeb(var24_2);
        5083272280175335135L ^ var20;
        9192276078237910314L ^ var20;
        AutoWeb.m = SettingFactory.M((ModuleApi)AutoWeb.s, "target-mode", FiDF6.AUTO, null, null, 12, null, var22Fixall);
        2075648099153028745L ^ var20;
        5053951741296207480L ^ var20;
        AutoWeb.W = SettingFactory.M((ModuleApi)AutoWeb.s, "face", EnumHolder140.ON, null, null, 12, null, var22Fixall);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4928;
        if (k[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoWeb", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            AutoWeb.k[n11] = AutoWeb.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return k[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoWeb.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AutoWeb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E94;
        if (A[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = z[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])B.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    B.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoWeb", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoWeb.A[n11] = n12;
        }
        return A[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoWeb.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AutoWeb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoWeb.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoWeb.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

