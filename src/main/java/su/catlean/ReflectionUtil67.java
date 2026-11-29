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
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class ReflectionUtil67 {
    @NotNull
    private final Item h;
    private final int w;
    @NotNull
    private final ClickGuiState W;
    private boolean g;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map i;
    private static final long j;

    public ReflectionUtil67(@NotNull Item instance, int endTick, int a10, int a11, short a12, @NotNull ClickGuiState animation, boolean removing) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(instance, (String)((Object)ReflectionUtil67.a("o", (int)26446, (long)(0x72D63AC2CD874301L ^ l10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil67.a("o", (int)4256, (long)(0x2BB11E3DC189B4EEL ^ l10))));
        this.h = instance;
        this.w = endTick;
        this.W = animation;
        this.g = removing;
    }

    public /* synthetic */ gp(Item item, int n10, long l10, ClickGuiState aa2, boolean bl2, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x51AE53CEF37CL;
        int n12 = (int)(l12 >>> 32);
        int n13 = (int)(l12 << 32 >>> 48);
        int n14 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x13509A608790L;
        int n15 = (int)(l13 >>> 48);
        int n16 = (int)(l13 << 16 >>> 48);
        int n17 = (int)(l13 << 32 >>> 32);
        if ((n11 & 4) != 0) {
            aa2 = new ClickGuiState(Easing.OUT_QUINT, j, (short)n15, (short)n16, n17);
        }
        if ((n11 & ReflectionUtil67.b("n", (int)12505, (long)(0x62EA83C0B249C651L ^ l10))) != 0) {
            bl2 = false;
        }
        this(item, n10, n12, n13, (short)n14, aa2, bl2);
    }

    @NotNull
    public final Item P() {
        return this.h;
    }

    public final int i() {
        return this.w;
    }

    @NotNull
    public final ClickGuiState a() {
        return this.W;
    }

    public final boolean S() {
        return this.g;
    }

    public final void d(boolean bl2) {
        this.g = bl2;
    }

    @NotNull
    public final Item G() {
        return this.h;
    }

    public final int x() {
        return this.w;
    }

    @NotNull
    public final ClickGuiState q() {
        return this.W;
    }

    public final boolean s() {
        return this.g;
    }

    @NotNull
    public final ReflectionUtil67 S(@NotNull Item instance, int endTick, @NotNull ClickGuiState animation, long a10, short a11, boolean removing) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x34A6AD830908L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(instance, (String)((Object)ReflectionUtil67.a("o", (int)15247, (long)(0x6514FCC5BB675A5BL ^ l10))));
        Intrinsics.checkNotNullParameter(animation, (String)((Object)ReflectionUtil67.a("o", (int)7624, (long)(0x448F28A66FB3FC1BL ^ l10))));
        return new ReflectionUtil67(instance, endTick, n10, n11, (short)n12, animation, removing);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ ReflectionUtil67 v(ReflectionUtil67 var0, long var1Fixall, Item var3_2, int var4_3, ClickGuiState var5_4, boolean var6_5, int var7_6, Object var8_7) {
        block19: {
            block18: {
                block16: {
                    block17: {
                        block14: {
                            block15: {
                                block12: {
                                    block13: {
                                        EnumHolder135 = (var1Fixall = ReflectionUtil67.a ^ var1Fixall) ^ 22805544505688L;
                                        var9_8 = EnumHolder135 >>> 16;
                                        var11_9 = (int)(EnumHolder135 << 48 >>> 48);
                                        var12_10 = ReflectionInterop.a("A", (long)-8330781011101467173L, (long)var1Fixall);
                                        try {
                                            Proxy = var7_6 & 1;
                                            if (var12_10 != null) break block12;
                                            if (Proxy == 0) break block13;
                                        }
                                        catch (NumberFormatException ShaderManager) {
                                            throw new NumberFormatException();
                                        }
                                        var3_2 = var0.h;
                                    }
                                    Proxy = var7_6 & WatermarkWidget;
                                }
                                try {
                                    Internal36 = var12_10;
                                    if (var1Fixall >= 0L) {
                                        if (Internal36 != null) break block14;
                                        if (Proxy == 0) break block15;
                                    }
                                    ** GOTO lbl37
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                var4_3 = var0.w;
                            }
                            Proxy = var7_6 & 4;
                        }
                        try {
                            Internal36 = var12_10;
lbl37:
                            // WatermarkWidget sources

                            if (var1Fixall >= 0L) {
                                if (Internal36 != null) break block16;
                                if (Proxy == 0) break block17;
                            }
                            ** GOTO lbl53
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var5_4 = var0.W;
                    }
                    Proxy = var7_6 & ReflectionUtil67.b("n", (int)7154, (long)(3423782135169206979L ^ var1Fixall));
                }
                try {
                    try {
                        Internal36 = var12_10;
lbl53:
                        // WatermarkWidget sources

                        if (Internal36 != null) break block18;
                        if (Proxy == 0) break block19;
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    Proxy = (int)var0.g;
                }
                catch (NumberFormatException ReflectionUtil157) {
                    throw new NumberFormatException();
                }
            }
            var6_5 = Proxy;
        }
        return var0.S(var3_2, var4_3, var5_4, var9_8, (short)var11_9, var6_5);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x6C6C79CFA8A9L;
        boolean bl2 = this.g;
        ClickGuiState aa2 = this.W;
        int n10 = this.w;
        Item item = this.h;
        long cfr_ignored_0 = 0x6868095140B99086L ^ l10;
        long cfr_ignoredFixall = 0x1B15D61C0AAF395FL ^ l10;
        long cfr_ignored_2 = 0x1B6E410B9A3CD169L ^ l10;
        long cfr_ignored_3 = 0x1F38CBDA9BF94D65L ^ l10;
        return "CooldownHolder(instance=" + item + ", endTick=" + n10 + ", animation=" + aa2 + ", removing=" + bl2 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x603F0FD3761BL;
        int n10 = this.h.hashCode();
        long cfr_ignored_0 = 0xDFCA6D382642903L ^ l10;
        n10 = n10 * 31 + Integer.hashCode(this.w);
        long cfr_ignoredFixall = 0x685ED277574A96F5L ^ l10;
        n10 = n10 * 31 + this.W.hashCode();
        long cfr_ignored_2 = 0x685ED277574A96F5L ^ l10;
        n10 = n10 * 31 + Boolean.hashCode(this.g);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block34: {
            block35: {
                ReflectionUtil67 gp2;
                CallSite callSite;
                block32: {
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = a ^ 0x60C6635A0339L;
                                                        callSite = ReflectionInterop.a("A", (long)-3512722180501766408L, (long)l10);
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (callSite != null) break block24;
                                                                if (object != other) break block25;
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
                                                        if (callSite != null) break block26;
                                                        if (object instanceof ReflectionUtil67) break block27;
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
                                        gp2 = (ReflectionUtil67)object;
                                        try {
                                            try {
                                                n10 = Intrinsics.areEqual(this.h, gp2.h);
                                                if (callSite != null) break block28;
                                                if (n10 != 0) break block29;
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
                                    n10 = this.w;
                                }
                                try {
                                    try {
                                        if (callSite != null) break block30;
                                        if (n10 == gp2.w) break block31;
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
                            n10 = Intrinsics.areEqual(this.W, gp2.W) ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite != null) break block32;
                                if (n10 != 0) break block33;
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
                    n10 = this.g ? 1 : 0;
                }
                try {
                    try {
                        if (callSite != null) break block34;
                        if (n10 == gp2.g) break block35;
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
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            ReflectionUtil67.a = KeyCombiner.a(2160705723998091016L, 1228279308299526095L, MethodHandles.lookup().lookupClass()).a(119461053642718L);
                            ReflectionUtil67.d = new HashMap<K, V>(13);
                            var16 = ReflectionUtil67.a ^ 33679181708387L;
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
                            var25_3 = new String[8];
                            var23_4 = 0;
                            var22_5 = "\n!\u00f7qU\u00e5\u00e5\u00c1tR\u00b1\u00a9[]\u00f8\u00b9\u0007\u00cfq\u00e4\u00b0l6\u0091#)?\u0003\u008b\u00f4\u00ef\u001a\u0018)\u00a7~\u00e7\u00df\u00c9\u00d2\u00ea\u00a2&\u00ccN\t}\u00ff\u00fe\u00c4\u0095\u00b3\u00d7\u00fb\u00f3\u00a1\u00fd\u0018\u00ef!\u00abn\u0001\u000f\u00a0\u0019\u0004\u00d0\u00f8\u00cb`\u0000D\u00a3\u00eea\u0081\u0016C\u0019$\u008e\u0018\u00cb\u00a8/\u001cP\u00d0\u00c4\u00ac\u00dfW\n/n\u00b8<\u001a-;J\u001c\u00d5&\t\u009a \u0086_\u0081(n\u00db0\u00a8\u009f\u00ee$I\u00f1\u00d2\u00adA\u0005\u008c<\u00f5\u009f\u000fn\u00b4\u009d\u00a4\u0006\u00f6\u001b\u00d2x\u009c\u0018\u00fc\"\u00a2\u00d7C4\u00f0\u00b4\u00bb\u001cM\u00abN\u0002:\u0012?\u0086\u008a3:VV\u00be";
                            var24_6 = "\n!\u00f7qU\u00e5\u00e5\u00c1tR\u00b1\u00a9[]\u00f8\u00b9\u0007\u00cfq\u00e4\u00b0l6\u0091#)?\u0003\u008b\u00f4\u00ef\u001a\u0018)\u00a7~\u00e7\u00df\u00c9\u00d2\u00ea\u00a2&\u00ccN\t}\u00ff\u00fe\u00c4\u0095\u00b3\u00d7\u00fb\u00f3\u00a1\u00fd\u0018\u00ef!\u00abn\u0001\u000f\u00a0\u0019\u0004\u00d0\u00f8\u00cb`\u0000D\u00a3\u00eea\u0081\u0016C\u0019$\u008e\u0018\u00cb\u00a8/\u001cP\u00d0\u00c4\u00ac\u00dfW\n/n\u00b8<\u001a-;J\u001c\u00d5&\t\u009a \u0086_\u0081(n\u00db0\u00a8\u009f\u00ee$I\u00f1\u00d2\u00adA\u0005\u008c<\u00f5\u009f\u000fn\u00b4\u009d\u00a4\u0006\u00f6\u001b\u00d2x\u009c\u0018\u00fc\"\u00a2\u00d7C4\u00f0\u00b4\u00bb\u001cM\u00abN\u0002:\u0012?\u0086\u008a3:VV\u00be".length();
                            var21_7 = 32;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ReflectionUtil67.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00fa\u00a7\u00d2\t\u0015\u0017\u001f\u00bf\u00d2\u00f7\u007f7A\u0005_\u0095\u00de\u009c\u00dd\u00908t!\u009e(\u0082\u00a8\u00bdQ\u00cf\u00e86\u000f\u0097\u00bd\u009e\u00c3]\u00e2\u00b2\\wm\u00fdS\u00e4z\u0099\u00db\u00d1lj+_\u00b2\u0082 %\OBFSTR\u00c9\u00c6\u00eb\u009e\u00c7\u00a0\u00e5\u00c4W7*Q\u00a7\u0007\u00e2H\u00a0\u0000@4\u00dfW@\u00c1\u001a\u00907\u00c0\u00f9";
                                var24_6 = "\u00fa\u00a7\u00d2\t\u0015\u0017\u001f\u00bf\u00d2\u00f7\u007f7A\u0005_\u0095\u00de\u009c\u00dd\u00908t!\u009e(\u0082\u00a8\u00bdQ\u00cf\u00e86\u000f\u0097\u00bd\u009e\u00c3]\u00e2\u00b2\\wm\u00fdS\u00e4z\u0099\u00db\u00d1lj+_\u00b2\u0082 %\OBFSTR\u00c9\u00c6\u00eb\u009e\u00c7\u00a0\u00e5\u00c4W7*Q\u00a7\u0007\u00e2H\u00a0\u0000@4\u00dfW@\u00c1\u001a\u00907\u00c0\u00f9".length();
                                var21_7 = 56;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ReflectionUtil67.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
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
                    ReflectionUtil67.b = var25_3;
                    ReflectionUtil67.c = new String[8];
                    ReflectionUtil67.i = new HashMap<K, V>(13);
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
                    var11_12 = new long[4];
                    var8_13 = 0;
                    var9_14 = "\u0097x'5F3\u00f6\u00aa$r2-\u00beA\u008a]";
                    var10_15 = "\u0097x'5F3\u00f6\u00aa$r2-\u00beA\u008a]".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl78:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u00eb\u00e4\u008aP\u0005N\u0004C\u00e0\u00a4A\u00d6E\u008b\u00a5\u00dc";
                        var10_15 = "\u00eb\u00e4\u008aP\u0005N\u0004C\u00e0\u00a4A\u00d6E\u008b\u00a5\u00dc".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl91:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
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
            ReflectionUtil67.e = var11_12;
            ReflectionUtil67.f = new Integer[4];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl118:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -246743422145483606L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ReflectionUtil67.j = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3093;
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
                throw new RuntimeException("su/catlean/ReflectionUtil67", exception);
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
            ReflectionUtil67.c[n11] = ReflectionUtil67.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil67.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil67" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5DBD;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/ReflectionUtil67", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil67.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil67.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil67" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil67.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil67.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

