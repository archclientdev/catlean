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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ItemUtil;
import su.catlean.KeyCombiner;
import su.catlean.ItemUtil08;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class SearchInvResult {
    @NotNull
    public static final ItemUtil08 O;
    private final int X;
    private final boolean q;
    @NotNull
    private final ItemStack Z;
    @NotNull
    private static final SearchInvResult x;
    private static int[] Q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public SearchInvResult(int slot, boolean found, long a10, @NotNull ItemStack stack) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(stack, (String)((Object)SearchInvResult.a("z", (int)9897, (long)(0x5106F5F53AD75205L ^ a10))));
        this.X = slot;
        this.q = found;
        this.Z = stack;
    }

    public final int I() {
        return this.X;
    }

    public final boolean y() {
        return this.q;
    }

    @NotNull
    public final ItemStack f() {
        return this.Z;
    }

    public final boolean V(short s10, long l10) {
        int n10;
        block11: {
            block12: {
                ClientPlayerEntity clientPlayerEntity;
                CallSite callSite;
                long l11;
                block9: {
                    long l12;
                    block10: {
                        long l13 = l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ a;
                        l12 = l13 ^ 0x57B8CE49281L;
                        long l14 = l13 ^ 0x27E90619E252L;
                        int n11 = (int)(l14 >>> 48);
                        int n12 = (int)(l14 << 16 >>> 48);
                        int n13 = (int)(l14 << 32 >>> 32);
                        callSite = ReflectionInterop.a("A", (long)-7997676344159997876L, (long)l11);
                        try {
                            try {
                                clientPlayerEntity = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).player;
                                if (callSite == false) break block9;
                                if (clientPlayerEntity != null) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7993721379290102624L, (long)l11);
                            }
                            n10 = 0;
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7993721379290102624L, (long)l11);
                        }
                    }
                    clientPlayerEntity = Mc.f(l12);
                }
                try {
                    try {
                        n10 = clientPlayerEntity.getInventory().getSelectedSlot();
                        Object object = callSite;
                        if (l10 > 0L) {
                            if (object == false) break block11;
                            object = this.X;
                        }
                        if (n10 != object) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7993721379290102624L, (long)l11);
                    }
                    n10 = 1;
                    break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7993721379290102624L, (long)l11);
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private final boolean B(long l10) {
        boolean bl2;
        block4: {
            block5: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)1965968616040605804L, (long)l10);
                try {
                    try {
                        bl2 = this.X;
                        if (callSite != false) break block4;
                        if (bl2 >= SearchInvResult.b("i", (int)12479, (long)(0x78B4BBCF5DECB1CBL ^ l10))) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1997518205897231880L, (long)l10);
                    }
                    bl2 = true;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1997518205897231880L, (long)l10);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public final void t(long l10) {
        block8: {
            boolean bl2;
            int n10;
            int n11;
            int n12;
            block7: {
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x330F4921893L;
                long l13 = l11 ^ 0x454914C666ECL;
                n12 = (int)(l13 >>> 56);
                n11 = (int)(l13 << 8 >>> 32);
                n10 = (int)(l13 << 40 >>> 40);
                CallSite callSite = ReflectionInterop.a("A", (long)-2032933812776271225L, (long)l10);
                try {
                    try {
                        bl2 = this.q;
                        if (callSite == false) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2027884233079605653L, (long)l10);
                    }
                    bl2 = this.B(l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2027884233079605653L, (long)l10);
                }
            }
            try {
                if (bl2) {
                    ItemUtil.I.W((byte)n12, this.X, n11, n10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-2027884233079605653L, (long)l10);
            }
        }
    }

    public final void a(@NotNull Function1 action, long a10) {
        block4: {
            a10 = a ^ a10;
            CallSite callSite = ReflectionInterop.a("A", (long)-225850873132868205L, (long)a10);
            Intrinsics.checkNotNullParameter(action, (String)((Object)SearchInvResult.a("z", (int)11567, (long)(0x3DA968F41B5BEAC1L ^ a10))));
            CallSite callSite2 = callSite;
            boolean bl2 = false;
            try {
                SearchInvResult s12;
                try {
                    s12 = this;
                    if (callSite2 == false || !s12.y()) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-229808183188674177L, (long)a10);
                }
                s12 = action.invoke(this);
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-229808183188674177L, (long)a10);
            }
        }
    }

    public final int w() {
        return this.X;
    }

    public final boolean l() {
        return this.q;
    }

    @NotNull
    public final ItemStack L() {
        return this.Z;
    }

    @NotNull
    public final SearchInvResult Y(int slot, char a10, int a11, short a12, boolean found, @NotNull ItemStack stack) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x5F60E43ECD76L;
        Intrinsics.checkNotNullParameter(stack, (String)((Object)SearchInvResult.a("z", (int)23596, (long)(0x46BBD01F29530505L ^ l10))));
        return new SearchInvResult(slot, found, l11, stack);
    }

    public static SearchInvResult U(short s10, SearchInvResult s12, int n10, int n11, boolean bl2, ItemStack itemStack, char c10, int n12, Object object) {
        int n13;
        int n14;
        int n15;
        int n16;
        block7: {
            block8: {
                CallSite callSite;
                long l10;
                block5: {
                    block6: {
                        l10 = ((long)s10 << 48 | (long)n11 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ a;
                        long l11 = l10 ^ 0x431DB764936AL;
                        n16 = (int)(l11 >>> 48);
                        n15 = (int)(l11 << 16 >>> 32);
                        n14 = (int)(l11 << 48 >>> 48);
                        callSite = ReflectionInterop.a("A", (long)-7970298129802517945L, (long)l10);
                        try {
                            n13 = n12 & 1;
                            if (callSite != false) break block5;
                            if (n13 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7956793845576711133L, (long)l10);
                        }
                        n10 = s12.X;
                    }
                    n13 = n12 & WatermarkWidget;
                }
                try {
                    if (callSite != false) break block7;
                    if (n13 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7956793845576711133L, (long)l10);
                }
                bl2 = s12.q;
            }
            n13 = n12 & 4;
        }
        if (n13 != 0) {
            itemStack = s12.Z;
        }
        return s12.Y(n10, (char)n16, n15, (short)n14, bl2, itemStack);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x7D9A72924F99L;
        ItemStack itemStack = this.Z;
        boolean bl2 = this.q;
        int n10 = this.X;
        long cfr_ignored_0 = 0x31CC7C199E9C15FDL ^ l10;
        long cfr_ignoredFixall = 0xEADCB52C02D3AB6L ^ l10;
        return "SearchInvResult(slot=" + n10 + (String)((Object)SearchInvResult.a("z", (int)19778, (long)(0x2EDDBF956132D897L ^ l10))) + bl2 + ", stack=" + itemStack + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x474D4216698CL;
        int n10 = Integer.hashCode(this.X);
        n10 = n10 * SearchInvResult.b("i", (int)16480, (long)(0x2EE0C8235B35524AL ^ l10)) + Boolean.hashCode(this.q);
        n10 = n10 * SearchInvResult.b("i", (int)19606, (long)(0x129A642C5EE95EBFL ^ l10)) + this.Z.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block28: {
            block29: {
                CallSite callSite;
                long l10;
                block27: {
                    int n11;
                    SearchInvResult s12;
                    block25: {
                        block26: {
                            Object object;
                            block23: {
                                block24: {
                                    block21: {
                                        block22: {
                                            l10 = a ^ 0x295C32B21DD3L;
                                            callSite = ReflectionInterop.a("A", (long)-240156137548997148L, (long)l10);
                                            try {
                                                try {
                                                    object = this;
                                                    if (callSite == false) break block21;
                                                    if (object != other) break block22;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                                                }
                                                return true;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                                            }
                                        }
                                        object = other;
                                    }
                                    try {
                                        try {
                                            if (callSite == false) break block23;
                                            if (object instanceof SearchInvResult) break block24;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                                        }
                                        return false;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                                    }
                                }
                                object = other;
                            }
                            s12 = (SearchInvResult)object;
                            try {
                                try {
                                    n10 = this.X;
                                    n11 = s12.X;
                                    if (callSite == false) break block25;
                                    if (n10 == n11) break block26;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                                }
                                return false;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                            }
                        }
                        try {
                            n10 = this.q ? 1 : 0;
                            if (callSite == false) break block27;
                            n11 = s12.q ? 1 : 0;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                        }
                    }
                    try {
                        if (n10 != n11) {
                            return false;
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                    }
                    n10 = Intrinsics.areEqual(this.Z, s12.Z) ? 1 : 0;
                }
                try {
                    try {
                        if (callSite == false) break block28;
                        if (n10) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-236201224083822328L, (long)l10);
                }
            }
            n10 = 1;
        }
        return n10;
    }

    public static final SearchInvResult A() {
        return x;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        SearchInvResult.a = KeyCombiner.a(8620662290239713275L, 2199365212479563356L, MethodHandles.lookup().lookupClass()).a(240776438231437L);
                        var20 = SearchInvResult.a ^ 21319867980160L;
                        var22Fixall = var20 ^ 45459486119828L;
                        SearchInvResult.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-5161278128202974544L, (long)var20);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[7];
                        var16_5 = 0;
                        var15_6 = "\u00a3\u00fe\u00a9\u00a26\u00a7\u00cd\u0018\u009en\u00f7j04\u009cyVq\u0096\u00c3-\u000f\u00c4\u00f1\u00cbj%\u0010\u00ed\u00a1-\u00bd\u00b7y9J>\u00b6\PingSpoof\u009f\u00e7\u00d7\u00e4\u00ednV\u0010\u0010I\t\u00f0\u008cU\u00f8:\u00d6\u00f9Wx\u00c4I\u009c\u0083F\u0010\u008a\u0004\u008f\u00cb\u00d5\u00b7\u00c8\u001a\u00b7\u00c2\u0018e\u0088.d\u00ce\u0010=\u0003\u00b5|QP\u00a4\u0096\u00cf\u00b7M\u0000\u00c3F\u0086p\u0018\u0002^\u0083\\\u00b9t\u0092\n\u0005\u00b3\u00cf\u0080\u00e4\u001e\u00d9\u00b9\u00ca\u00b4\f<M\u00d9i\u009e";
                        var17_7 = "\u00a3\u00fe\u00a9\u00a26\u00a7\u00cd\u0018\u009en\u00f7j04\u009cyVq\u0096\u00c3-\u000f\u00c4\u00f1\u00cbj%\u0010\u00ed\u00a1-\u00bd\u00b7y9J>\u00b6\PingSpoof\u009f\u00e7\u00d7\u00e4\u00ednV\u0010\u0010I\t\u00f0\u008cU\u00f8:\u00d6\u00f9Wx\u00c4I\u009c\u0083F\u0010\u008a\u0004\u008f\u00cb\u00d5\u00b7\u00c8\u001a\u00b7\u00c2\u0018e\u0088.d\u00ce\u0010=\u0003\u00b5|QP\u00a4\u0096\u00cf\u00b7M\u0000\u00c3F\u0086p\u0018\u0002^\u0083\\\u00b9t\u0092\n\u0005\u00b3\u00cf\u0080\u00e4\u001e\u00d9\u00b9\u00ca\u00b4\f<M\u00d9i\u009e".length();
                        var14_8 = 48;
                        var13_9 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = SearchInvResult.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u0080G&\u00ab\u00fev\u00f05\u008dR\u0089\n\u00a7\u00e0:\u0012\u0091\u00c0\u00e0$\u00aa\u00dct\u009c\u00cb`gbi\u00f6\u00c2\n\u0010\u00c0\u0017\u00e6\u0004\u00b17}@\u00f0y\u009a$,e\u00b0\u00a4";
                            var17_7 = "\u0080G&\u00ab\u00fev\u00f05\u008dR\u0089\n\u00a7\u00e0:\u0012\u0091\u00c0\u00e0$\u00aa\u00dct\u009c\u00cb`gbi\u00f6\u00c2\n\u0010\u00c0\u0017\u00e6\u0004\u00b17}@\u00f0y\u009a$,e\u00b0\u00a4".length();
                            var14_8 = 32;
                            var13_9 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = SearchInvResult.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                SearchInvResult.b = var18_4;
                SearchInvResult.c = new String[7];
                SearchInvResult.g = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[3];
                var3_14 = 0;
                var4_15 = "\u00abS\u009c\u00c6:67\u001e\u00ff\u00ae\u00a88rt\u008d\u0006\u000b.\u00daDY l\u0085";
                var5_16 = "\u00abS\u009c\u00c6:67\u001e\u00ff\u00ae\u00a88rt\u008d\u0006\u000b.\u00daDY l\u0085".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        SearchInvResult.e = var6_13;
        SearchInvResult.f = new Integer[3];
        SearchInvResult.O = new ItemUtil08(null);
        v11 = ItemStack.EMPTY;
        Intrinsics.checkNotNullExpressionValue(v11, (String)SearchInvResult.a("z", (int)17075, (long)(6929592441186369916L ^ var20)));
        SearchInvResult.x = new SearchInvResult(-1, false, var22Fixall, v11);
    }

    public static void g(int[] nArray) {
        Q = nArray;
    }

    public static int[] C() {
        return Q;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3AB9;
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
                throw new RuntimeException("su/catlean/SearchInvResult", exception);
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
            SearchInvResult.c[n11] = SearchInvResult.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SearchInvResult.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SearchInvResult" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B57;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SearchInvResult", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SearchInvResult.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SearchInvResult.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SearchInvResult" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SearchInvResult.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SearchInvResult.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

