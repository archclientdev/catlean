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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder27;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.HoleAnchor;
import su.catlean.HoleEsp;
import su.catlean.WorldUtil07;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder152;
import su.catlean.IClientService;

public final class AsyncTerrainLoader
implements IClientService {
    @NotNull
    public static final AsyncTerrainLoader f;
    @NotNull
    private static final ExecutorService X;
    @Nullable
    private static Future B;
    @NotNull
    private static final ReflectionUtil84 r;
    @NotNull
    private static final Set P;
    @NotNull
    private static final Set t;
    @NotNull
    private static List m;
    @NotNull
    private static final List T;
    @NotNull
    private static final List z;
    @NotNull
    private static final List W;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;

    private AsyncTerrainLoader() {
    }

    private final int j(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x1A4FBAC17DFL;
        long l13 = l11 ^ 0x2D477BA99E5DL;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        return Math.min((int)AsyncTerrainLoader.b("j", (int)24226, (long)(0x41E90FC16C38A447L ^ l10)), Math.max(HoleAnchor.q.V(l12), HoleEsp.m.h(n10, n11, n12)));
    }

    private final int A(short s10, short s11, int n10) {
        long l10;
        long l11 = l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        long l12 = l11 ^ 0x4D6461B904E0L;
        long l13 = l11 ^ 0x5DF0F8919020L;
        int n11 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        return Math.min((int)AsyncTerrainLoader.b("j", (int)3964, (long)(0x738AE052B92EAE2DL ^ l10)), Math.max(HoleAnchor.q.G((char)n11, l14), HoleEsp.m.k(l12)));
    }

    @Flow
    private final void C(PlayerUpdateEvent playerUpdateEvent) {
        block9: {
            block10: {
                boolean bl2;
                long l10;
                block11: {
                    block12: {
                        l10 = a ^ 0x1EB9D90D0159L;
                        long l11 = l10 ^ 0x4907CF586F9CL;
                        CallSite callSite = ReflectionInterop.a("A", (long)-2844476511278614189L, (long)l10);
                        try {
                            try {
                                try {
                                    if (callSite == null) break block9;
                                    if (!r.C((int)AsyncTerrainLoader.b("j", (int)6560, (long)(0x1A6F8DA7EF7F4063L ^ l10)), l11)) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2754722241894198445L, (long)l10);
                                }
                                bl2 = ((Collection)m).isEmpty();
                                if (callSite == null) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2754722241894198445L, (long)l10);
                            }
                            if (bl2) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2754722241894198445L, (long)l10);
                        }
                        bl2 = true;
                        break block11;
                    }
                    bl2 = false;
                }
                try {
                    if (bl2) {
                        m = CollectionsKt.emptyList();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2754722241894198445L, (long)l10);
                }
                return;
            }
            B = (Future)((Object)CompletableFuture.supplyAsync(AsyncTerrainLoader::Z, X).exceptionally(AsyncTerrainLoader::H));
        }
    }

    @NotNull
    public final List m(long l10) {
        boolean bl2;
        block12: {
            block11: {
                block13: {
                    l10 = a ^ l10;
                    CallSite callSite = ReflectionInterop.a("A", (long)5800974372352962900L, (long)l10);
                    ConfigManager.a();
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            try {
                                Future future;
                                try {
                                    if (callSite2 == null || (future = B) == null) break block11;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5891291520831773524L, (long)l10);
                                }
                                bl2 = future.isDone();
                                if (callSite2 == null) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5891291520831773524L, (long)l10);
                            }
                            if (!bl2) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5891291520831773524L, (long)l10);
                        }
                        bl2 = true;
                        break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5891291520831773524L, (long)l10);
                    }
                }
                bl2 = false;
                break block12;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                Future future = B;
                Intrinsics.checkNotNull(future);
                Object v10 = future.get();
                Intrinsics.checkNotNullExpressionValue(v10, (String)((Object)AsyncTerrainLoader.a("n", (int)26235, (long)(0x70212D60484E4B74L ^ l10))));
                m = (List)v10;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5891291520831773524L, (long)l10);
        }
        return m;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean F(char a, short a, int a, @NotNull BlockPos pos) {
        var5_5 = ((long)a << 48 | (long)a << 48 >>> 16 | (long)a << 32 >>> 32) ^ AsyncTerrainLoader.a;
        var7_6 = var5_5 ^ 93464636282079L;
        Intrinsics.checkNotNullParameter(pos, (String)AsyncTerrainLoader.a("n", (int)2346, (long)(1789514496009316828L ^ var5_5)));
        EnumHolder135 = ReflectionInterop.a("A", (long)6733777438213815462L, (long)var5_5);
        AsyncTerrainLoader.ConfigManager.a();
        var9_7 = EnumHolder135;
        block20: for (WorldUtil07 var11_9 : this.m(var7_6)) {
            block21: while (true) {
                Proxy = Intrinsics.areEqual(pos, var11_9.w());
                do {
                    block34: {
                        block31: {
                            block32: {
                                block33: {
                                    block28: {
                                        block29: {
                                            block30: {
                                                block36: {
                                                    block35: {
                                                        if (var9_7 == null) break block35;
                                                        if (!Proxy) break block36;
                                                        Proxy = true;
                                                    }
                                                    return Proxy;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            ShaderManager = var11_9.S();
                                                            Internal36 = EnumHolder152.DOUBLE_X;
                                                            ReflectionUtil156 = var9_7;
                                                            if (a >= '\u0000') {
                                                                if (ReflectionUtil156 == null) break block28;
                                                                if (ShaderManager != Internal36) break block29;
                                                            }
                                                            ** GOTO lbl51
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)6642827040293312166L, (long)var5_5);
                                                        }
                                                        EnumHolder137 = Intrinsics.areEqual(pos, var11_9.w().add(1, 0, 0));
                                                        if (var9_7 == null) break block30;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil157) {
                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)6642827040293312166L, (long)var5_5);
                                                    }
                                                    if (!EnumHolder137) break block29;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)6642827040293312166L, (long)var5_5);
                                                }
                                                EnumHolder137 = true;
                                            }
                                            return EnumHolder137;
                                        }
                                        ShaderManager = var11_9.S();
                                        Internal36 = EnumHolder152.DOUBLE_Z;
                                    }
                                    try {
                                        try {
                                            try {
                                                ReflectionUtil156 = var9_7;
lbl51:
                                                // WatermarkWidget sources

                                                if (ReflectionUtil156 == null) break block31;
                                                if (ShaderManager != Internal36) break block32;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)6642827040293312166L, (long)var5_5);
                                            }
                                            v10 = Intrinsics.areEqual(pos, var11_9.w().add(0, 0, 1));
                                            if (var9_7 == null) break block33;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw ReflectionInterop.a("A", (Object)v11, (long)6642827040293312166L, (long)var5_5);
                                        }
                                        if (!v10) break block32;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw ReflectionInterop.a("A", (Object)v12, (long)6642827040293312166L, (long)var5_5);
                                    }
                                    v10 = true;
                                }
                                return v10;
                            }
                            ShaderManager = var11_9.S();
                            Internal36 = EnumHolder152.QUAD;
                        }
                        if (ShaderManager != Internal36) continue block20;
                        try {
                            try {
                                try {
                                    try {
                                        v13 = Intrinsics.areEqual(pos, var11_9.w().add(0, 0, 1));
                                        if (var9_7 == null) break block21;
                                        if (v13) break block34;
                                    }
                                    catch (NumberFormatException v14) {
                                        throw ReflectionInterop.a("A", (Object)v14, (long)6642827040293312166L, (long)var5_5);
                                    }
                                    v13 = Intrinsics.areEqual(pos, var11_9.w().add(1, 0, 1));
                                    if (var9_7 == null) break block21;
                                }
                                catch (NumberFormatException v15) {
                                    throw ReflectionInterop.a("A", (Object)v15, (long)6642827040293312166L, (long)var5_5);
                                }
                                if (a < '\u0000') continue;
                                if (v13) break block34;
                            }
                            catch (NumberFormatException v16) {
                                throw ReflectionInterop.a("A", (Object)v16, (long)6642827040293312166L, (long)var5_5);
                            }
                            if (!Intrinsics.areEqual(pos, var11_9.w().add(1, 0, 0))) continue block20;
                            if (a < '\u0000') continue block21;
                        }
                        catch (NumberFormatException v17) {
                            throw ReflectionInterop.a("A", (Object)v17, (long)6642827040293312166L, (long)var5_5);
                        }
                    }
                    v13 = true;
                } while (var9_7 == null);
                break;
            }
            return v13;
        }
        return false;
    }

    /*
     * Loose catch block
     */
    @NotNull
    public final BlockState q(int i10, int j2, int k10, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2D8C53A274B7L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)3745316807862276655L, (long)a10);
        try {
            block13: {
                ChunkSection chunkSection;
                block15: {
                    int n13;
                    int n14;
                    WorldChunk worldChunk;
                    block14: {
                        block16: {
                            block12: {
                                WorldChunk worldChunk2 = Mc.i((char)n10, n11, (short)n12).getChunk(i10 >> 4, k10 >> 4);
                                Intrinsics.checkNotNullExpressionValue(worldChunk2, (String)((Object)AsyncTerrainLoader.a("n", (int)8347, (long)(0x1C416943B73DEEE0L ^ a10))));
                                worldChunk = worldChunk2;
                                n14 = Mc.i((char)n10, n11, (short)n12).getSectionIndex(j2);
                                try {
                                    n13 = n14;
                                    if (callSite == null) break block12;
                                    if (n13 < 0) break block13;
                                }
                                catch (Throwable throwable) {
                                    throw ReflectionInterop.a("A", (Object)throwable, (long)3654997460895578159L, (long)a10);
                                }
                                n13 = n14;
                            }
                            if (a10 < 0L || callSite == null) break block14;
                            if (n13 >= worldChunk.getSectionArray().length) break block13;
                            break block16;
                            catch (Throwable throwable) {
                                throw ReflectionInterop.a("A", (Object)throwable, (long)3654997460895578159L, (long)a10);
                            }
                        }
                        try {
                            block17: {
                                chunkSection = worldChunk.getSectionArray()[n14];
                                if (callSite == null) break block15;
                                break block17;
                                catch (Throwable throwable) {
                                    throw ReflectionInterop.a("A", (Object)throwable, (long)3654997460895578159L, (long)a10);
                                }
                            }
                            n13 = chunkSection.isEmpty() ? 1 : 0;
                        }
                        catch (Throwable throwable) {
                            throw ReflectionInterop.a("A", (Object)throwable, (long)3654997460895578159L, (long)a10);
                        }
                    }
                    try {
                        if (n13 != 0) break block13;
                        chunkSection = worldChunk.getSectionArray()[n14];
                    }
                    catch (Throwable throwable) {
                        throw ReflectionInterop.a("A", (Object)throwable, (long)3654997460895578159L, (long)a10);
                    }
                }
                BlockState blockState = chunkSection.getBlockState(i10 & AsyncTerrainLoader.b("j", (int)24282, (long)(0x787DE02D9E7DEC66L ^ a10)), j2 & AsyncTerrainLoader.b("j", (int)30107, (long)(0x3AA11D7F95864720L ^ a10)), k10 & AsyncTerrainLoader.b("j", (int)30107, (long)(0x3AA11D7F95864720L ^ a10)));
                Intrinsics.checkNotNullExpressionValue(blockState, (String)((Object)AsyncTerrainLoader.a("n", (int)12362, (long)(0x542BEE2F092CFE3FL ^ a10))));
                return blockState;
            }
            BlockState blockState = Blocks.AIR.getDefaultState();
            Intrinsics.checkNotNullExpressionValue(blockState, (String)((Object)AsyncTerrainLoader.a("n", (int)14224, (long)(0x26FF8860121B79E8L ^ a10))));
            return blockState;
        }
        catch (Throwable throwable) {
            BlockState blockState = Blocks.AIR.getDefaultState();
            Intrinsics.checkNotNullExpressionValue(blockState, (String)((Object)AsyncTerrainLoader.a("n", (int)10265, (long)(0x2A8CCB3B479CE664L ^ a10))));
            return blockState;
        }
    }

    private final BlockState w(char c10, int n10, int n11, int n12, int n13, int n14) {
        long l10 = ((long)c10 << 48 | (long)n13 << 32 >>> 16 | (long)n14 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x39D6719F3DA0L;
        return this.q(n10, n11, n12, l11);
    }

    private final boolean r(int n10, int n11, int n12, int n13, int n14) {
        long l10 = ((long)n13 << 32 | (long)n14 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x16A354D4C543L;
        int n15 = (int)(l11 >>> 48);
        int n16 = (int)(l11 << 16 >>> 32);
        int n17 = (int)(l11 << 48 >>> 48);
        return this.w((char)n15, n10, n11, n12, n16, n17).isReplaceable();
    }

    private final boolean u(Chunk chunk, int n10, int n11, int n12, long l10) {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    long l11 = (l10 = a ^ l10) ^ 0x49E83DA2F003L;
                    CallSite callSite = ReflectionInterop.a("A", (long)1933179698939263745L, (long)l10);
                    Block block = this.q(n10, n11, n12, l11).getBlock();
                    Intrinsics.checkNotNullExpressionValue(block, (String)((Object)AsyncTerrainLoader.a("n", (int)16088, (long)(0x19E2083D0211598FL ^ l10))));
                    Block block2 = block;
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            try {
                                bl2 = t.contains(block2);
                                if (callSite2 == null) break block6;
                                if (bl2) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1988103569723199745L, (long)l10);
                            }
                            bl2 = P.contains(block2);
                            if (callSite2 == null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1988103569723199745L, (long)l10);
                        }
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1988103569723199745L, (long)l10);
                    }
                }
                bl2 = true;
                break block6;
            }
            bl2 = false;
        }
        return bl2;
    }

    private final boolean d(int n10, int n11, long l10, int n12) {
        long l11 = (l10 = a ^ l10) ^ 0x23FC196F9D0AL;
        return t.contains(this.q(n10, n11, n12, l11).getBlock());
    }

    private final boolean D(int n10, int n11, long l10, int n12) {
        long l11 = (l10 = a ^ l10) ^ 0x6491AA07058CL;
        return P.contains(this.q(n10, n11, n12, l11).getBlock());
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final WorldUtil07 n(int var1Fixall, long var2_2, int var4_3, int var5_4) {
        block191: {
            block192: {
                block190: {
                    block189: {
                        block188: {
                            block186: {
                                block185: {
                                    block184: {
                                        block183: {
                                            block175: {
                                                block176: {
                                                    block181: {
                                                        block182: {
                                                            block180: {
                                                                block177: {
                                                                    block167: {
                                                                        block168: {
                                                                            block173: {
                                                                                block174: {
                                                                                    block172: {
                                                                                        block169: {
                                                                                            block158: {
                                                                                                block159: {
                                                                                                    block165: {
                                                                                                        block166: {
                                                                                                            block164: {
                                                                                                                block161: {
                                                                                                                    block160: {
                                                                                                                        block156: {
                                                                                                                            block157: {
                                                                                                                                block155: {
                                                                                                                                    block154: {
                                                                                                                                        block153: {
                                                                                                                                            block152: {
                                                                                                                                                block151: {
                                                                                                                                                    block149: {
                                                                                                                                                        EnumHolder135 = var2_2 = AsyncTerrainLoader.a ^ var2_2;
                                                                                                                                                        Proxy = EnumHolder135 ^ 9626143503631L;
                                                                                                                                                        var6_5 = (int)(Proxy >>> 32);
                                                                                                                                                        var7_6 = (int)(Proxy << 32 >>> 32);
                                                                                                                                                        var8_7 = EnumHolder135 ^ 43655785532908L;
                                                                                                                                                        ShaderManager = EnumHolder135 ^ 59634290496422L;
                                                                                                                                                        var10_8 = (int)(ShaderManager >>> 48);
                                                                                                                                                        var11_9 = (int)(ShaderManager << 16 >>> 32);
                                                                                                                                                        var12_10 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                        var13_11 = EnumHolder135 ^ 84502792669643L;
                                                                                                                                                        var15_12 = EnumHolder135 ^ 12882311385421L;
                                                                                                                                                        var21_13 = 0;
                                                                                                                                                        var20_14 = ReflectionInterop.a("A", (long)2826966362427049710L, (long)var2_2);
                                                                                                                                                        var22_15 = 0;
                                                                                                                                                        try {
                                                                                                                                                            block150: {
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        Internal36 = this.D(var1Fixall - 1, var4_3, var15_12, var5_4);
                                                                                                                                                                        if (var20_14 == null) break block149;
                                                                                                                                                                        if (Internal36 == 0) break block150;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                                                    }
                                                                                                                                                                    ++var21_13;
                                                                                                                                                                    if (var20_14 != null) break block151;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            Internal36 = this.d(var1Fixall - 1, var4_3, var13_11, var5_4);
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException EnumHolder137) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        ReflectionUtil157 = var20_14;
                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                            if (ReflectionUtil157 == null) break block152;
                                                                                                                                                            if (Internal36 == 0) break block151;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl56
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                    ++var22_15;
                                                                                                                                                }
                                                                                                                                                Internal36 = this.D(var1Fixall, var4_3, var15_12, var5_4 - 1);
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        ReflectionUtil157 = var20_14;
lbl56:
                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                                            if (ReflectionUtil157 == null) break block153;
                                                                                                                                                            if (Internal36 == 0) ** GOTO lbl69
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl76
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                    ++var21_13;
                                                                                                                                                    if (var20_14 == null) {
                                                                                                                                                    }
                                                                                                                                                    break block154;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v10) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v10, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                                }
lbl69:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                Internal36 = (int)this.d(var1Fixall, var4_3, var13_11, var5_4 - 1);
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v11) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v11, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            ReflectionUtil157 = var20_14;
lbl76:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            if (var2_2 >= 0L) {
                                                                                                                                                if (ReflectionUtil157 == null) break block155;
                                                                                                                                                if (Internal36 == 0) break block154;
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl90
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v12) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v12, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        ++var22_15;
                                                                                                                                    }
                                                                                                                                    Internal36 = var21_13 + var22_15;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        ReflectionUtil157 = var20_14;
lbl90:
                                                                                                                                        // WatermarkWidget sources

                                                                                                                                        if (ReflectionUtil157 == null) break block156;
                                                                                                                                        if (Internal36 >= WatermarkWidget) break block157;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v13) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v13, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    return null;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v14) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v14, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Internal36 = (int)this.q(var1Fixall, var4_3, var5_4 + 1, var8_7).isAir();
                                                                                                                        }
                                                                                                                        var23_16 = Internal36;
                                                                                                                        var24_17 = this.q(var1Fixall + 1, var4_3, var5_4, var8_7).isAir();
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v15 = var23_16;
                                                                                                                                            if (var20_14 == null) break block158;
                                                                                                                                            if (v15 == 0) break block159;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v16) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v16, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        v15 = (int)var24_17;
                                                                                                                                        v17 = var20_14;
                                                                                                                                        if (var2_2 > 0L) {
                                                                                                                                            if (v17 == null) break block158;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl231
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v18) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v18, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    if (v15 == 0) break block159;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v19) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v19, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                }
                                                                                                                                if (this.q(var1Fixall + 1, var4_3, var5_4 + 1, var8_7).isAir()) break block160;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v20) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v20, (long)2772044690659060974L, (long)var2_2);
                                                                                                                            }
                                                                                                                            return null;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v21) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v21, (long)2772044690659060974L, (long)var2_2);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var25_18 = AsyncTerrainLoader.T.iterator();
                                                                                                                    block124: while (true) {
                                                                                                                        v22 = var25_18.hasNext();
                                                                                                                        while (v22) {
                                                                                                                            block162: {
                                                                                                                                block163: {
                                                                                                                                    var26_21 = (Vec3i)var25_18.next();
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v23 = (int)this.D(var1Fixall + var26_21.getX(), var4_3 + var26_21.getY(), var15_12, var5_4 + var26_21.getZ());
                                                                                                                                                if (var2_2 <= 0L || var20_14 == null) break block161;
                                                                                                                                                v24 = var20_14;
                                                                                                                                                if (var2_2 <= 0L) break block162;
                                                                                                                                                if (v24 == null) break block163;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v25) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v25, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            if (v23 == 0) ** GOTO lbl160
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v26) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v26, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        ++var21_13;
                                                                                                                                        if (var20_14 != null) continue block124;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v27) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v27, (long)2772044690659060974L, (long)var2_2);
                                                                                                                                    }
lbl160:
                                                                                                                                    // WatermarkWidget sources

                                                                                                                                    v22 = this.d(var1Fixall + var26_21.getX(), var4_3 + var26_21.getY(), var13_11, var5_4 + var26_21.getZ());
                                                                                                                                }
                                                                                                                                v24 = var20_14;
                                                                                                                            }
                                                                                                                            if (v24 == null) continue;
                                                                                                                            if (!v22) continue block124;
                                                                                                                            ++var22_15;
                                                                                                                            if (var20_14 == null) break block124;
                                                                                                                            continue block124;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    if (var2_2 < 0L) break block165;
                                                                                                                    v23 = var21_13;
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v28 = AsyncTerrainLoader.b("j", (int)13859, (long)(454159368137150554L ^ var2_2));
                                                                                                                        v29 = var20_14;
                                                                                                                        if (var2_2 >= 0L) {
                                                                                                                            if (v29 == null) break block164;
                                                                                                                            if (v23 == v28) break block165;
                                                                                                                        }
                                                                                                                        ** GOTO lbl194
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v30) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v30, (long)2772044690659060974L, (long)var2_2);
                                                                                                                    }
                                                                                                                    v23 = var22_15;
                                                                                                                    v28 = AsyncTerrainLoader.b("j", (int)13861, (long)(4443598096973074521L ^ var2_2));
                                                                                                                }
                                                                                                                catch (NumberFormatException v31) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v31, (long)2772044690659060974L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (var2_2 <= 0L) break block166;
                                                                                                                    v29 = var20_14;
lbl194:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (v29 == null) break block166;
                                                                                                                    if (v23 == v28) break block165;
                                                                                                                }
                                                                                                                catch (NumberFormatException v32) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v32, (long)2772044690659060974L, (long)var2_2);
                                                                                                                }
                                                                                                                v23 = var21_13 + var22_15;
                                                                                                                v28 = AsyncTerrainLoader.b("j", (int)13861, (long)(4443598096973074521L ^ var2_2));
                                                                                                            }
                                                                                                            catch (NumberFormatException v33) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v33, (long)2772044690659060974L, (long)var2_2);
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            if (v23 != v28) {
                                                                                                                return null;
                                                                                                            }
                                                                                                        }
                                                                                                        catch (NumberFormatException v34) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v34, (long)2772044690659060974L, (long)var2_2);
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        v35 = v36;
                                                                                                        v37 = v36;
                                                                                                        v38 = new BlockPos(var1Fixall, var4_3, var5_4);
                                                                                                        v39 = var22_15 == AsyncTerrainLoader.b("j", (int)13861, (long)(4443598096973074521L ^ var2_2)) ? EnumHolder27.SAFE : EnumHolder27.UNSAFE;
                                                                                                    }
                                                                                                    catch (NumberFormatException v40) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v40, (long)2772044690659060974L, (long)var2_2);
                                                                                                    }
                                                                                                    var17_24 = EnumHolder152.QUAD;
                                                                                                    var18_28 = v39;
                                                                                                    var19_32 = v38;
                                                                                                    v35((short)var10_8, var19_32, var11_9, var18_28, var17_24, var12_10);
                                                                                                    return v37;
                                                                                                }
                                                                                                v15 = var23_16;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        v17 = var20_14;
lbl231:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (v17 == null) break block167;
                                                                                                        if (v15 == 0) break block168;
                                                                                                    }
                                                                                                    catch (NumberFormatException v41) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v41, (long)2772044690659060974L, (long)var2_2);
                                                                                                    }
                                                                                                    v15 = (int)this.r(var1Fixall, var4_3, var5_4 + 1, var6_5, var7_6);
                                                                                                    v42 = var20_14;
                                                                                                    if (var2_2 >= 0L) {
                                                                                                        if (v42 == null) break block167;
                                                                                                    }
                                                                                                    ** GOTO lbl345
                                                                                                }
                                                                                                catch (NumberFormatException v43) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v43, (long)2772044690659060974L, (long)var2_2);
                                                                                                }
                                                                                                if (v15 == 0) break block168;
                                                                                            }
                                                                                            catch (NumberFormatException v44) {
                                                                                                throw ReflectionInterop.a("A", (Object)v44, (long)2772044690659060974L, (long)var2_2);
                                                                                            }
                                                                                            var25_19 = AsyncTerrainLoader.z.iterator();
                                                                                            block126: while (true) {
                                                                                                v45 = var25_19.hasNext();
                                                                                                while (v45) {
                                                                                                    block170: {
                                                                                                        block171: {
                                                                                                            var26_22 = (Vec3i)var25_19.next();
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v46 = (int)this.D(var1Fixall + var26_22.getX(), var4_3 + var26_22.getY(), var15_12, var5_4 + var26_22.getZ());
                                                                                                                        if (var2_2 <= 0L || var20_14 == null) break block169;
                                                                                                                        v47 = var20_14;
                                                                                                                        if (var2_2 < 0L) break block170;
                                                                                                                        if (v47 == null) break block171;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v48) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v48, (long)2772044690659060974L, (long)var2_2);
                                                                                                                    }
                                                                                                                    if (v46 == 0) ** GOTO lbl274
                                                                                                                }
                                                                                                                catch (NumberFormatException v49) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v49, (long)2772044690659060974L, (long)var2_2);
                                                                                                                }
                                                                                                                ++var21_13;
                                                                                                                if (var20_14 != null) continue block126;
                                                                                                            }
                                                                                                            catch (NumberFormatException v50) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v50, (long)2772044690659060974L, (long)var2_2);
                                                                                                            }
lbl274:
                                                                                                            // WatermarkWidget sources

                                                                                                            v45 = this.d(var1Fixall + var26_22.getX(), var4_3 + var26_22.getY(), var13_11, var5_4 + var26_22.getZ());
                                                                                                        }
                                                                                                        v47 = var20_14;
                                                                                                    }
                                                                                                    if (v47 == null) continue;
                                                                                                    if (!v45) continue block126;
                                                                                                    ++var22_15;
                                                                                                    if (var20_14 == null) break block126;
                                                                                                    continue block126;
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            if (var2_2 < 0L) break block173;
                                                                                            v46 = var21_13;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v51 = AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2));
                                                                                                v52 = var20_14;
                                                                                                if (var2_2 >= 0L) {
                                                                                                    if (v52 == null) break block172;
                                                                                                    if (v46 == v51) break block173;
                                                                                                }
                                                                                                ** GOTO lbl308
                                                                                            }
                                                                                            catch (NumberFormatException v53) {
                                                                                                throw ReflectionInterop.a("A", (Object)v53, (long)2772044690659060974L, (long)var2_2);
                                                                                            }
                                                                                            v46 = var22_15;
                                                                                            v51 = AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2));
                                                                                        }
                                                                                        catch (NumberFormatException v54) {
                                                                                            throw ReflectionInterop.a("A", (Object)v54, (long)2772044690659060974L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (var2_2 < 0L) break block174;
                                                                                            v52 = var20_14;
lbl308:
                                                                                            // WatermarkWidget sources

                                                                                            if (v52 == null) break block174;
                                                                                            if (v46 == v51) break block173;
                                                                                        }
                                                                                        catch (NumberFormatException v55) {
                                                                                            throw ReflectionInterop.a("A", (Object)v55, (long)2772044690659060974L, (long)var2_2);
                                                                                        }
                                                                                        v46 = var21_13 + var22_15;
                                                                                        v51 = AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2));
                                                                                    }
                                                                                    catch (NumberFormatException v56) {
                                                                                        throw ReflectionInterop.a("A", (Object)v56, (long)2772044690659060974L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    if (v46 != v51) {
                                                                                        return null;
                                                                                    }
                                                                                }
                                                                                catch (NumberFormatException v57) {
                                                                                    throw ReflectionInterop.a("A", (Object)v57, (long)2772044690659060974L, (long)var2_2);
                                                                                }
                                                                            }
                                                                            try {
                                                                                v58 = v59;
                                                                                v60 = v59;
                                                                                v61 = new BlockPos(var1Fixall, var4_3, var5_4);
                                                                                v62 = var22_15 == AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2)) ? EnumHolder27.SAFE : EnumHolder27.UNSAFE;
                                                                            }
                                                                            catch (NumberFormatException v63) {
                                                                                throw ReflectionInterop.a("A", (Object)v63, (long)2772044690659060974L, (long)var2_2);
                                                                            }
                                                                            var17_25 = EnumHolder152.DOUBLE_Z;
                                                                            var18_29 = v62;
                                                                            var19_33 = v61;
                                                                            v58((short)var10_8, var19_33, var11_9, var18_29, var17_25, var12_10);
                                                                            return v60;
                                                                        }
                                                                        v15 = (int)var24_17;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v42 = var20_14;
lbl345:
                                                                                // WatermarkWidget sources

                                                                                if (v42 == null) break block175;
                                                                                if (v15 == 0) break block176;
                                                                            }
                                                                            catch (NumberFormatException v64) {
                                                                                throw ReflectionInterop.a("A", (Object)v64, (long)2772044690659060974L, (long)var2_2);
                                                                            }
                                                                            v15 = (int)this.r(var1Fixall + 1, var4_3, var5_4, var6_5, var7_6);
                                                                            v65 = var20_14;
                                                                            if (var2_2 >= 0L) {
                                                                                if (v65 == null) break block175;
                                                                            }
                                                                            ** GOTO lbl459
                                                                        }
                                                                        catch (NumberFormatException v66) {
                                                                            throw ReflectionInterop.a("A", (Object)v66, (long)2772044690659060974L, (long)var2_2);
                                                                        }
                                                                        if (v15 == 0) break block176;
                                                                    }
                                                                    catch (NumberFormatException v67) {
                                                                        throw ReflectionInterop.a("A", (Object)v67, (long)2772044690659060974L, (long)var2_2);
                                                                    }
                                                                    var25_20 = AsyncTerrainLoader.W.iterator();
                                                                    block128: while (true) {
                                                                        v68 = var25_20.hasNext();
                                                                        while (v68) {
                                                                            block178: {
                                                                                block179: {
                                                                                    var26_23 = (Vec3i)var25_20.next();
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v69 = (int)this.D(var1Fixall + var26_23.getX(), var4_3 + var26_23.getY(), var15_12, var5_4 + var26_23.getZ());
                                                                                                if (var2_2 < 0L || var20_14 == null) break block177;
                                                                                                v70 = var20_14;
                                                                                                if (var2_2 <= 0L) break block178;
                                                                                                if (v70 == null) break block179;
                                                                                            }
                                                                                            catch (NumberFormatException v71) {
                                                                                                throw ReflectionInterop.a("A", (Object)v71, (long)2772044690659060974L, (long)var2_2);
                                                                                            }
                                                                                            if (v69 == 0) ** GOTO lbl388
                                                                                        }
                                                                                        catch (NumberFormatException v72) {
                                                                                            throw ReflectionInterop.a("A", (Object)v72, (long)2772044690659060974L, (long)var2_2);
                                                                                        }
                                                                                        ++var21_13;
                                                                                        if (var20_14 != null) continue block128;
                                                                                    }
                                                                                    catch (NumberFormatException v73) {
                                                                                        throw ReflectionInterop.a("A", (Object)v73, (long)2772044690659060974L, (long)var2_2);
                                                                                    }
lbl388:
                                                                                    // WatermarkWidget sources

                                                                                    v68 = this.d(var1Fixall + var26_23.getX(), var4_3 + var26_23.getY(), var13_11, var5_4 + var26_23.getZ());
                                                                                }
                                                                                v70 = var20_14;
                                                                            }
                                                                            if (v70 == null) continue;
                                                                            if (!v68) continue block128;
                                                                            ++var22_15;
                                                                            if (var20_14 == null) break block128;
                                                                            continue block128;
                                                                        }
                                                                        break;
                                                                    }
                                                                    if (var2_2 < 0L) break block181;
                                                                    v69 = var21_13;
                                                                }
                                                                try {
                                                                    try {
                                                                        v74 = AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2));
                                                                        v75 = var20_14;
                                                                        if (var2_2 >= 0L) {
                                                                            if (v75 == null) break block180;
                                                                            if (v69 == v74) break block181;
                                                                        }
                                                                        ** GOTO lbl422
                                                                    }
                                                                    catch (NumberFormatException v76) {
                                                                        throw ReflectionInterop.a("A", (Object)v76, (long)2772044690659060974L, (long)var2_2);
                                                                    }
                                                                    v69 = var22_15;
                                                                    v74 = AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2));
                                                                }
                                                                catch (NumberFormatException v77) {
                                                                    throw ReflectionInterop.a("A", (Object)v77, (long)2772044690659060974L, (long)var2_2);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (var2_2 < 0L) break block182;
                                                                    v75 = var20_14;
lbl422:
                                                                    // WatermarkWidget sources

                                                                    if (v75 == null) break block182;
                                                                    if (v69 == v74) break block181;
                                                                }
                                                                catch (NumberFormatException v78) {
                                                                    throw ReflectionInterop.a("A", (Object)v78, (long)2772044690659060974L, (long)var2_2);
                                                                }
                                                                v69 = var21_13 + var22_15;
                                                                v74 = AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2));
                                                            }
                                                            catch (NumberFormatException v79) {
                                                                throw ReflectionInterop.a("A", (Object)v79, (long)2772044690659060974L, (long)var2_2);
                                                            }
                                                        }
                                                        try {
                                                            if (v69 != v74) {
                                                                return null;
                                                            }
                                                        }
                                                        catch (NumberFormatException v80) {
                                                            throw ReflectionInterop.a("A", (Object)v80, (long)2772044690659060974L, (long)var2_2);
                                                        }
                                                    }
                                                    try {
                                                        v81 = v82;
                                                        v83 = v82;
                                                        v84 = new BlockPos(var1Fixall, var4_3, var5_4);
                                                        v85 = var22_15 == AsyncTerrainLoader.b("j", (int)8401, (long)(8343421117853042346L ^ var2_2)) ? EnumHolder27.SAFE : EnumHolder27.UNSAFE;
                                                    }
                                                    catch (NumberFormatException v86) {
                                                        throw ReflectionInterop.a("A", (Object)v86, (long)2772044690659060974L, (long)var2_2);
                                                    }
                                                    var17_26 = EnumHolder152.DOUBLE_X;
                                                    var18_30 = v85;
                                                    var19_34 = v84;
                                                    v81((short)var10_8, var19_34, var11_9, var18_30, var17_26, var12_10);
                                                    return v83;
                                                }
                                                v15 = (int)this.D(var1Fixall, var4_3, var15_12, var5_4 + 1);
                                            }
                                            try {
                                                try {
                                                    try {
                                                        v65 = var20_14;
lbl459:
                                                        // WatermarkWidget sources

                                                        if (var2_2 > 0L) {
                                                            if (v65 == null) break block183;
                                                            if (v15 == 0) ** GOTO lbl472
                                                        }
                                                        ** GOTO lbl479
                                                    }
                                                    catch (NumberFormatException v87) {
                                                        throw ReflectionInterop.a("A", (Object)v87, (long)2772044690659060974L, (long)var2_2);
                                                    }
                                                    ++var21_13;
                                                    if (var20_14 == null) {
                                                    }
                                                    break block184;
                                                }
                                                catch (NumberFormatException v88) {
                                                    throw ReflectionInterop.a("A", (Object)v88, (long)2772044690659060974L, (long)var2_2);
                                                }
lbl472:
                                                // WatermarkWidget sources

                                                v15 = (int)this.d(var1Fixall, var4_3, var13_11, var5_4 + 1);
                                            }
                                            catch (NumberFormatException v89) {
                                                throw ReflectionInterop.a("A", (Object)v89, (long)2772044690659060974L, (long)var2_2);
                                            }
                                        }
                                        try {
                                            v65 = var20_14;
lbl479:
                                            // WatermarkWidget sources

                                            if (var2_2 >= 0L) {
                                                if (v65 == null) break block185;
                                                if (v15 == 0) break block184;
                                            }
                                            ** GOTO lbl494
                                        }
                                        catch (NumberFormatException v90) {
                                            throw ReflectionInterop.a("A", (Object)v90, (long)2772044690659060974L, (long)var2_2);
                                        }
                                        ++var22_15;
                                    }
                                    v15 = (int)this.D(var1Fixall + 1, var4_3, var15_12, var5_4);
                                }
                                try {
                                    block187: {
                                        try {
                                            try {
                                                v65 = var20_14;
lbl494:
                                                // WatermarkWidget sources

                                                if (var2_2 >= 0L) {
                                                    if (v65 == null) break block186;
                                                    if (v15 == 0) break block187;
                                                }
                                                ** GOTO lbl515
                                            }
                                            catch (NumberFormatException v91) {
                                                throw ReflectionInterop.a("A", (Object)v91, (long)2772044690659060974L, (long)var2_2);
                                            }
                                            ++var21_13;
                                            if (var20_14 != null) break block188;
                                        }
                                        catch (NumberFormatException v92) {
                                            throw ReflectionInterop.a("A", (Object)v92, (long)2772044690659060974L, (long)var2_2);
                                        }
                                    }
                                    v15 = (int)this.d(var1Fixall + 1, var4_3, var13_11, var5_4);
                                }
                                catch (NumberFormatException v93) {
                                    throw ReflectionInterop.a("A", (Object)v93, (long)2772044690659060974L, (long)var2_2);
                                }
                            }
                            try {
                                if (var2_2 <= 0L) break block189;
                                v65 = var20_14;
lbl515:
                                // WatermarkWidget sources

                                if (v65 == null) break block189;
                                if (v15 == 0) break block188;
                            }
                            catch (NumberFormatException v94) {
                                throw ReflectionInterop.a("A", (Object)v94, (long)2772044690659060974L, (long)var2_2);
                            }
                            ++var22_15;
                        }
                        v15 = var21_13;
                    }
                    try {
                        try {
                            v95 = 4;
                            v96 = var20_14;
                            if (var2_2 >= 0L) {
                                if (v96 == null) break block190;
                                if (v15 == v95) break block191;
                            }
                            ** GOTO lbl545
                        }
                        catch (NumberFormatException v97) {
                            throw ReflectionInterop.a("A", (Object)v97, (long)2772044690659060974L, (long)var2_2);
                        }
                        v15 = var22_15;
                        v95 = 4;
                    }
                    catch (NumberFormatException v98) {
                        throw ReflectionInterop.a("A", (Object)v98, (long)2772044690659060974L, (long)var2_2);
                    }
                }
                try {
                    try {
                        if (var2_2 < 0L) break block192;
                        v96 = var20_14;
lbl545:
                        // WatermarkWidget sources

                        if (v96 == null) break block192;
                        if (v15 == v95) break block191;
                    }
                    catch (NumberFormatException v99) {
                        throw ReflectionInterop.a("A", (Object)v99, (long)2772044690659060974L, (long)var2_2);
                    }
                    v15 = var21_13 + var22_15;
                    v95 = 4;
                }
                catch (NumberFormatException v100) {
                    throw ReflectionInterop.a("A", (Object)v100, (long)2772044690659060974L, (long)var2_2);
                }
            }
            try {
                if (v15 != v95) {
                    return null;
                }
            }
            catch (NumberFormatException v101) {
                throw ReflectionInterop.a("A", (Object)v101, (long)2772044690659060974L, (long)var2_2);
            }
        }
        try {
            v102 = v103;
            v104 = v103;
            v105 = new BlockPos(var1Fixall, var4_3, var5_4);
            v106 = var22_15 == 4 ? EnumHolder27.SAFE : EnumHolder27.UNSAFE;
        }
        catch (NumberFormatException v107) {
            throw ReflectionInterop.a("A", (Object)v107, (long)2772044690659060974L, (long)var2_2);
        }
        var17_27 = EnumHolder152.SINGLE;
        var18_31 = v106;
        var19_35 = v105;
        v102((short)var10_8, var19_35, var11_9, var18_31, var17_27, var12_10);
        return v104;
    }

    /*
     * Exception decompiling
     */
    private final List s(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [39[DOLOOP]], but top level block is 13[TRYBLOCK]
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

    private static final List Z() {
        long l10 = a ^ 0x7403BE537361L;
        long l11 = l10 ^ 0x350428221FB9L;
        return f.s(l11);
    }

    private static final List H(Throwable throwable) {
        return CollectionsKt.emptyList();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AsyncTerrainLoader.a = KeyCombiner.a(3478834771944077495L, 6360946530039320374L, MethodHandles.lookup().lookupClass()).a(47565613442017L);
                        var20 = AsyncTerrainLoader.a ^ 11834353816848L;
                        AsyncTerrainLoader.d = new HashMap<K, V>(13);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "e\u00deM\u0084<'\n0\u0017L\u00cc\u00f4\u0007\u00c8\u00fc\b}\u00c5\u00a1\u00f2!\u00fd\u00e6(x\u009e\u008fq\u00c1@+\u00cb\u00e2\u00a1k%\u0084\u0086\u00f6|\u0018\u0097\u00b9\u00d3\u00fd\u00cd=\u009d\u00d0\u001b^JH\u00fcIJ\u0003\u00f1!\u0017\u00d2v\u00b7\u008bl\u0010|B\u0002,\u00875\u009c\u00eb\u00eaM\u0086XIg\u00e8\u00b0\u0018\u00c5\u00a2\u00c7\u00a0B9/\u0092\u00cc\u00c6Uq;\u00cc\u00ac1\u0015\u0087\u00de\u00c6\u00bc\u0092\u009e\u00e1\u0018m\u0090\u00b0\u00b0\u0081\u00c8u\u0089]\u001a\u00d2\u007fR\u00e5\u001bS3\u00f6F\u0012\u00b0\u00f2Y\u008f(\u001f\u00a6\u0003\u00fa\u0098\u0006\u0011\u00c3\u008dn\u00a3\u001a\u00c2J\u00ad\u00cc\u00d3\u00d2\u0092\u00ad\u008f\u0088(\u0018\u0000\u0095\u00a6\u00e3\u00ee\u00cd\u00f7n\u001d\u00ca\u0007H\u00ca\u00fa\u001d\u00a8\u0018\u00c7\u00e2\u0016>\u00b67\u001b\u0003\u00bb(J|\u00d7;\u0005j\u00c1%\u0086\u00e4\u0095!n\u001c@c\u00aaz\f\u008f\u009f\u00e5o\u00b5\u00e1\u00d6F\u00cd\u00eaB\u001eL\u00a8@\u0003U^\u00b1T\u00c3\u00c23.s\u0089\u00ca\u0001\u0013\u00a7\u00daO\u0006\u00a8\u009d\u001c\u009b\InventoryManager\u0088\u00c6/d\u009e\u0019\u00c9|E\u0017\u00da\u0002\u00d4Z\u00e8\f\u00ba\u0092p\u00a0\u00bb";
                        var17_6 = "e\u00deM\u0084<'\n0\u0017L\u00cc\u00f4\u0007\u00c8\u00fc\b}\u00c5\u00a1\u00f2!\u00fd\u00e6(x\u009e\u008fq\u00c1@+\u00cb\u00e2\u00a1k%\u0084\u0086\u00f6|\u0018\u0097\u00b9\u00d3\u00fd\u00cd=\u009d\u00d0\u001b^JH\u00fcIJ\u0003\u00f1!\u0017\u00d2v\u00b7\u008bl\u0010|B\u0002,\u00875\u009c\u00eb\u00eaM\u0086XIg\u00e8\u00b0\u0018\u00c5\u00a2\u00c7\u00a0B9/\u0092\u00cc\u00c6Uq;\u00cc\u00ac1\u0015\u0087\u00de\u00c6\u00bc\u0092\u009e\u00e1\u0018m\u0090\u00b0\u00b0\u0081\u00c8u\u0089]\u001a\u00d2\u007fR\u00e5\u001bS3\u00f6F\u0012\u00b0\u00f2Y\u008f(\u001f\u00a6\u0003\u00fa\u0098\u0006\u0011\u00c3\u008dn\u00a3\u001a\u00c2J\u00ad\u00cc\u00d3\u00d2\u0092\u00ad\u008f\u0088(\u0018\u0000\u0095\u00a6\u00e3\u00ee\u00cd\u00f7n\u001d\u00ca\u0007H\u00ca\u00fa\u001d\u00a8\u0018\u00c7\u00e2\u0016>\u00b67\u001b\u0003\u00bb(J|\u00d7;\u0005j\u00c1%\u0086\u00e4\u0095!n\u001c@c\u00aaz\f\u008f\u009f\u00e5o\u00b5\u00e1\u00d6F\u00cd\u00eaB\u001eL\u00a8@\u0003U^\u00b1T\u00c3\u00c23.s\u0089\u00ca\u0001\u0013\u00a7\u00daO\u0006\u00a8\u009d\u001c\u009b\InventoryManager\u0088\u00c6/d\u009e\u0019\u00c9|E\u0017\u00da\u0002\u00d4Z\u00e8\f\u00ba\u0092p\u00a0\u00bb".length();
                        var14_7 = 40;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AsyncTerrainLoader.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0000\u0090+\u008a\u00e3w\u009a\u00ccr\u0001\u00d0W\u00e9\"\u00f6\u0097U\u00dc\u00da\u00e5\u0092\u00b5j5W\u00f0\u00d8.\u00a4d\u00e5\u00f1\u00b9B\u00a5h\u0006\u0081~Y\u0018\u0083\u001a\u00c9\u00a6\u0013\u00dbM-\u0007\u00bb;B\u0011c\u0014n\u00e680J\u00cf\u00d0\u00acL";
                            var17_6 = "\u0000\u0090+\u008a\u00e3w\u009a\u00ccr\u0001\u00d0W\u00e9\"\u00f6\u0097U\u00dc\u00da\u00e5\u0092\u00b5j5W\u00f0\u00d8.\u00a4d\u00e5\u00f1\u00b9B\u00a5h\u0006\u0081~Y\u0018\u0083\u001a\u00c9\u00a6\u0013\u00dbM-\u0007\u00bb;B\u0011c\u0014n\u00e680J\u00cf\u00d0\u00acL".length();
                            var14_7 = 40;
                            var13_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AsyncTerrainLoader.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                AsyncTerrainLoader.b = var18_3;
                AsyncTerrainLoader.c = new String[10];
                AsyncTerrainLoader.h = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "Z2z\u00be\u0086[\u0010\u001b=\u009a!\u00e1\u00e7\u00ddi\u0000\u00a4\u0089\u00c0L\u00c6\u00cb\u001c-\u0098\u001a!\u0084\u00d6p\u008c\u00c5t\r7\u009f#\u00d4\u00cf\u00bb`\u00c5\u00c8\u00e0\u00e4~F\u00e7UBU\u00c5/\u00fd)-";
                var5_15 = "Z2z\u00be\u0086[\u0010\u001b=\u009a!\u00e1\u00e7\u00ddi\u0000\u00a4\u0089\u00c0L\u00c6\u00cb\u001c-\u0098\u001a!\u0084\u00d6p\u008c\u00c5t\r7\u009f#\u00d4\u00cf\u00bb`\u00c5\u00c8\u00e0\u00e4~F\u00e7UBU\u00c5/\u00fd)-".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "{\u001c\u0014\u0011\u0095\u0000qx\u001a\u0017:V\u00ba\u00eeE\u00ab";
                    var5_15 = "{\u001c\u0014\u0011\u0095\u0000qx\u001a\u0017:V\u00ba\u00eeE\u00ab".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        AsyncTerrainLoader.e = var6_12;
        AsyncTerrainLoader.g = new Integer[9];
        AsyncTerrainLoader.f = new AsyncTerrainLoader();
        v15 = Executors.newVirtualThreadPerTaskExecutor();
        6219525893936508134L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v15, "newVirtualThreadPerTaskExecutor(...)");
        AsyncTerrainLoader.X = v15;
        AsyncTerrainLoader.r = new ReflectionUtil84();
        var22_20 = new Block[]{Blocks.OBSIDIAN, Blocks.ENDER_CHEST, Blocks.ANCIENT_DEBRIS, Blocks.NETHERITE_BLOCK};
        AsyncTerrainLoader.P = SetsKt.setOf(var22_20);
        var22_20 = new Block[]{Blocks.BEDROCK, Blocks.BARRIER};
        AsyncTerrainLoader.t = SetsKt.setOf(var22_20);
        AsyncTerrainLoader.m = CollectionsKt.emptyList();
        var22_20 = new Vec3i[AsyncTerrainLoader.b("j", (int)4026, (long)(6340641781828403766L ^ var20))];
        var22_20[0] = new Vec3i(-1, 0, 1);
        var22_20[1] = new Vec3i(0, 0, WatermarkWidget);
        var22_20[WatermarkWidget] = new Vec3i(1, 0, WatermarkWidget);
        var22_20[3] = new Vec3i(WatermarkWidget, 0, 1);
        var22_20[4] = new Vec3i(WatermarkWidget, 0, 0);
        var22_20[5] = new Vec3i(1, 0, -1);
        AsyncTerrainLoader.T = CollectionsKt.listOf(var22_20);
        var22_20 = new Vec3i[]{new Vec3i(-1, 0, 1), new Vec3i(0, 0, WatermarkWidget), new Vec3i(1, 0, 1), new Vec3i(1, 0, 0)};
        AsyncTerrainLoader.z = CollectionsKt.listOf(var22_20);
        var22_20 = new Vec3i[]{new Vec3i(0, 0, 1), new Vec3i(1, 0, 1), new Vec3i(WatermarkWidget, 0, 0), new Vec3i(1, 0, -1)};
        AsyncTerrainLoader.W = CollectionsKt.mutableListOf(var22_20);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7D75;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AsyncTerrainLoader", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            AsyncTerrainLoader.c[n11] = AsyncTerrainLoader.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AsyncTerrainLoader.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AsyncTerrainLoader" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B6;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/AsyncTerrainLoader", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AsyncTerrainLoader.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AsyncTerrainLoader.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AsyncTerrainLoader" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AsyncTerrainLoader.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AsyncTerrainLoader.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

