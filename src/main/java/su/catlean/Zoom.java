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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil01;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.render.BasicProjectionMatrixEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.LambdaFn30;
import su.catlean.LambdaFn33;

public final class Zoom
extends ModuleBase {
    @NotNull
    public static final Zoom B;
    static final /* synthetic */ KProperty[] X;
    @NotNull
    private static final LambdaFn30 Y;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn30 M;
    @NotNull
    private static final LambdaFn33 o;
    @NotNull
    private static final ClickGuiState m;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private Zoom(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x48A873ABA0B7L;
        super(l11, (String)((Object)Zoom.b("r", (int)24501, (long)(0x3B4D1AD296D33B1L ^ l10))), CategoryRegistry.m(), null, 4, null);
    }

    private final Bind A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xEBD59EF29L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)Y.k((short)n10, this, X[0], (short)n11, n12);
    }

    private final float y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x79B1B5AC2DBEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, X[1], (short)n11, n12)).floatValue();
    }

    private final Bind K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x70DC9A526908L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)M.k((short)n10, this, X[WatermarkWidget], (short)n11, n12);
    }

    private final float d(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x3BA46F61B60CL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n12, this, X[3], (short)n13, n14)).floatValue();
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void H(BasicProjectionMatrixEvent var1Fixall) {
        block30: {
            block26: {
                block28: {
                    block29: {
                        block27: {
                            block25: {
                                block23: {
                                    block24: {
                                        EnumHolder135 = var2_2 = Zoom.b ^ 43929457324081L;
                                        var4_3 = EnumHolder135 ^ 29910953975453L;
                                        var6_4 = EnumHolder135 ^ 111981219965924L;
                                        var8_5 = EnumHolder135 ^ 104141860469184L;
                                        var10_6 = EnumHolder135 ^ 119526912438098L;
                                        var12_7 = EnumHolder135 ^ 23135107542469L;
                                        Proxy = EnumHolder135 ^ 43461276117937L;
                                        var14_8 = (int)(Proxy >>> 48);
                                        var15_9 = (int)(Proxy << 16 >>> 48);
                                        var16_10 = (int)(Proxy << 32 >>> 32);
                                        ShaderManager = EnumHolder135 ^ 51266304980192L;
                                        var17_11 = (int)(ShaderManager >>> 32);
                                        var18_12 = (int)(ShaderManager << 32 >>> 56);
                                        var19_13 = (int)(ShaderManager << 40 >>> 40);
                                        var20_14 = "[Lsu.catlean.ModuleBase;@5a48da4f";
                                        try {
                                            try {
                                                Internal36 = Zoom.m;
                                                ReflectionUtil156 = RenderUtil01.O(this.A(var12_7).y(), var8_5);
                                                if (var20_14 == null) break block23;
                                                if (!ReflectionUtil156) break block24;
                                            }
                                            catch (NumberFormatException EnumHolder136) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = this.y(var10_6);
                                            break block25;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        RenderUtil08 = this;
                                        if (var20_14 != null) {
                                            ReflectionUtil156 = RenderUtil01.O(RenderUtil08.K(var6_4).y(), var8_5);
                                        }
                                        ** GOTO lbl52
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                if (ReflectionUtil156) {
                                    RenderUtil08 = this;
lbl52:
                                    // WatermarkWidget sources

                                    EnumHolder137 = RenderUtil08.d(var17_11, (byte)var18_12, var19_13);
                                } else {
                                    EnumHolder137 = 1.0f;
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            Internal36.j(EnumHolder137, var4_3);
                                            if (var20_14 == null) break block26;
                                            if (!RenderUtil01.O(this.K(var6_4).y(), var8_5)) {
                                            }
                                            ** GOTO lbl106
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        v11 = RenderUtil01.O(this.A(var12_7).y(), var8_5);
                                        if (var20_14 == null) break block27;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                    if (!v11) {
                                    }
                                    ** GOTO lbl106
                                }
                                catch (NumberFormatException v13) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_0 = Zoom.m.a() - 1.0f;
                                v11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (var20_14 == null) break block28;
                            if (v11) break block29;
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                        v11 = true;
                        break block28;
                    }
                    v11 = false;
                }
                try {
                    if (v11) break block30;
lbl106:
                    // 3 sources

                    var1Fixall.setFov(var1Fixall.getFov() / Zoom.m.a());
                    var1Fixall.setRatio((float)Mc.H((short)var14_8, (short)var15_9, var16_10).getWindow().getFramebufferWidth() / (float)Mc.H((short)var14_8, (short)var15_9, var16_10).getWindow().getFramebufferHeight());
                }
                catch (NumberFormatException v16) {
                    throw new NumberFormatException();
                }
            }
            var1Fixall.cancel();
        }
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
                            Zoom.b = KeyCombiner.a(-4781614959064575599L, 474888623008029310L, MethodHandles.lookup().lookupClass()).a(64966348567205L);
                            EnumHolder135 = var27 = Zoom.b ^ 122272113978153L;
                            Proxy = EnumHolder135 ^ 12280238565453L;
                            var29Fixall = (int)(Proxy >>> 32);
                            var30_2 = (int)(Proxy << 32 >>> 48);
                            var31_3 = (int)(Proxy << 48 >>> 48);
                            ShaderManager = EnumHolder135 ^ 137546234860740L;
                            var32_4 = (int)(ShaderManager >>> 32);
                            var33_5 = (int)(ShaderManager << 32 >>> 48);
                            var34_6 = (int)(ShaderManager << 48 >>> 48);
                            var35_7 = EnumHolder135 ^ 43905639898823L;
                            var37_8 = EnumHolder135 ^ 124534360363234L;
                            Internal36 = EnumHolder135 ^ 120021383409366L;
                            var39_9 = (int)(Internal36 >>> 48);
                            var40_10 = (int)(Internal36 << 16 >>> 48);
                            var41_11 = (int)(Internal36 << 32 >>> 32);
                            Zoom.e = new HashMap<K, V>(13);
                            var18_12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                            EnumHolder136 = new byte[8];
                            EnumHolder137 = EnumHolder136;
                            EnumHolder136[0] = (byte)(var27 >>> 56);
                            for (var19_13 = 1; var19_13 < 8; ++var19_13) {
                                EnumHolder137 = EnumHolder137;
                                EnumHolder137[var19_13] = (byte)(var27 << var19_13 * 8 >>> 56);
                            }
                            var18_12.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                            var25_14 = new String[13];
                            var23_15 = 0;
                            var22_16 = "\u00c1\u00f5\u00ad\u00a0&P\u00c6\u0006Z\u00ed\u00ccH\u00c2\u0088\u00ef\u00aa\u00d5n\u00c5x\u0082\u00c7)\u008b\u008a-e\u00aa\u00e6\u00cf\u00b7&\u0010D\u0010\u00bf\u0006<D4\u0011\u0012\u0016\u00d1\u007f*\u001c~r \u00ab\u0005\u00d0by\u00c5\u00cd\u00b5\u0007I`\u0018\u00b61\u00a3\u001c\u00bdrv!)\u0083\u0016\u00ec\u00dc\u001dD\u0095\u00ad\u00c5*\u009c\u0018\u00c8\u0019\n\u0088\u00fe4\u00dd\u0080\u0001^*\u0000\u00f9v\u0094\u0018\u0005)\u0094\u00ce\u0094L\u00a1W\u0018K'/{\u000e_\u0016-D\u00c9U\u00e9\u00e5\u00a1n\u00ebm\u0002\u00804\u00b4\u00e7\u0018:\u0010\u00dfB\u00e1\u0016\u00a4\u00b7-\u00c4d\u0019Pz\u0006\u008a\u009a\u00d9\u0018\u0089<fzn\u00b2\u00141%\u008a\u00cb\u00b7=g\u00f5\u001d%x&9Y\u00f2\u0092\t m\u00ee_b[\u00b1\u00f1\u00865y)9\u0004mN\u00bd9Q\u00fc;%2l\u00a0>\u00a5\u00b9\u00cc\u00f4\u00f49\u00050Kpn\u00e9+\u00b5\u00cb\u00b1\u00dcM\u00bdg\u00c9V\u00eb\u0004\u00d2{\u00d5DZ\u00c9\u0090\u009c\u00f8W#\u00da\\^}\u008d>\u00b7\u00d9'\u00e3O1(v\u008c\u0098\u00e2:\u00f4R;\u0018w\u00beL\u0014D\u00d9\u00d5\u0003\u001dp5\u00e9\u00e7`\u00c8(\u00d4\u0087/\u00ef\u0089f*\u0092 \u00ca WF\u0099\u00d8\u00c7\u00ae\u00aan\u00b3\u00ea\u008dR\u00e9\u00d5\t\u009aV\u00b1\u008e\u00d2\u009e\u009d$\u008a\u00b1\u0000\u009e\u00d4\b\u0017";
                            var24_17 = "\u00c1\u00f5\u00ad\u00a0&P\u00c6\u0006Z\u00ed\u00ccH\u00c2\u0088\u00ef\u00aa\u00d5n\u00c5x\u0082\u00c7)\u008b\u008a-e\u00aa\u00e6\u00cf\u00b7&\u0010D\u0010\u00bf\u0006<D4\u0011\u0012\u0016\u00d1\u007f*\u001c~r \u00ab\u0005\u00d0by\u00c5\u00cd\u00b5\u0007I`\u0018\u00b61\u00a3\u001c\u00bdrv!)\u0083\u0016\u00ec\u00dc\u001dD\u0095\u00ad\u00c5*\u009c\u0018\u00c8\u0019\n\u0088\u00fe4\u00dd\u0080\u0001^*\u0000\u00f9v\u0094\u0018\u0005)\u0094\u00ce\u0094L\u00a1W\u0018K'/{\u000e_\u0016-D\u00c9U\u00e9\u00e5\u00a1n\u00ebm\u0002\u00804\u00b4\u00e7\u0018:\u0010\u00dfB\u00e1\u0016\u00a4\u00b7-\u00c4d\u0019Pz\u0006\u008a\u009a\u00d9\u0018\u0089<fzn\u00b2\u00141%\u008a\u00cb\u00b7=g\u00f5\u001d%x&9Y\u00f2\u0092\t m\u00ee_b[\u00b1\u00f1\u00865y)9\u0004mN\u00bd9Q\u00fc;%2l\u00a0>\u00a5\u00b9\u00cc\u00f4\u00f49\u00050Kpn\u00e9+\u00b5\u00cb\u00b1\u00dcM\u00bdg\u00c9V\u00eb\u0004\u00d2{\u00d5DZ\u00c9\u0090\u009c\u00f8W#\u00da\\^}\u008d>\u00b7\u00d9'\u00e3O1(v\u008c\u0098\u00e2:\u00f4R;\u0018w\u00beL\u0014D\u00d9\u00d5\u0003\u001dp5\u00e9\u00e7`\u00c8(\u00d4\u0087/\u00ef\u0089f*\u0092 \u00ca WF\u0099\u00d8\u00c7\u00ae\u00aan\u00b3\u00ea\u008dR\u00e9\u00d5\t\u009aV\u00b1\u008e\u00d2\u009e\u009d$\u008a\u00b1\u0000\u009e\u00d4\b\u0017".length();
                            var21_18 = 32;
                            var20_19 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var20_19;
                                RenderUtil08 = var22_16.substring(ReflectionUtil157, ReflectionUtil157 + var21_18);
                                ItemUtil10 = -1;
                                break block20;
                                break;
                            }
lbl43:
                            // 1 sources

                            while (true) {
                                var25_14[var23_15++] = Zoom.b(var26_20).intern();
                                if ((var20_19 += var21_18) < var24_17) {
                                    var21_18 = var22_16.charAt(var20_19);
                                    ** continue;
                                }
                                var22_16 = "\u00da~P\u0006\u008b\u00d6BY\u00a3]BG\u0015\u0006\u00f5\u0007H\u00ed\u00eff\u000b0\u00d1S8\u00f6W\u00a6\u00f8\u0018e\u00f59\u0013\u0004V\u0011-\u00bf\u0088\u001b \u0005*\u0018\u00b7\u00a1Ww5i\u00c6\u00b0\u00f1<\u00b9)\u00d13\u00c5%]_%\u00df&\u00de1\u001e\u0080\u00c0\u00bf\u00c6=\u00f9k\u0081k_\u00e0\u001a";
                                var24_17 = "\u00da~P\u0006\u008b\u00d6BY\u00a3]BG\u0015\u0006\u00f5\u0007H\u00ed\u00eff\u000b0\u00d1S8\u00f6W\u00a6\u00f8\u0018e\u00f59\u0013\u0004V\u0011-\u00bf\u0088\u001b \u0005*\u0018\u00b7\u00a1Ww5i\u00c6\u00b0\u00f1<\u00b9)\u00d13\u00c5%]_%\u00df&\u00de1\u001e\u0080\u00c0\u00bf\u00c6=\u00f9k\u0081k_\u00e0\u001a".length();
                                var21_18 = 24;
                                var20_19 = -1;
lbl52:
                                // WatermarkWidget sources

                                while (true) {
                                    v10 = ++var20_19;
                                    RenderUtil08 = var22_16.substring(v10, v10 + var21_18);
                                    ItemUtil10 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl57:
                            // 1 sources

                            while (true) {
                                var25_14[var23_15++] = Zoom.b(var26_20).intern();
                                if ((var20_19 += var21_18) < var24_17) {
                                    var21_18 = var22_16.charAt(var20_19);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_20 = var18_12.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                        switch (ItemUtil10) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl69:
                            // 1 sources

                            ** continue;
                        }
                    }
                    Zoom.c = var25_14;
                    Zoom.d = new String[13];
                    var8_21 = Cipher.getInstance("DES/CBC/NoPadding");
                    v11 = SecretKeyFactory.getInstance("DES");
                    v12 = new byte[8];
                    v13 = v12;
                    v12[0] = (byte)(var27 >>> 56);
                    for (var9_22 = 1; var9_22 < 8; ++var9_22) {
                        v13 = v13;
                        v13[var9_22] = (byte)(var27 << var9_22 * 8 >>> 56);
                    }
                    var8_21.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                    var7_23 = new long[6];
                    var11_24 = 0;
                    var12_25 = "`'g\u00b9f\u00f6\u0081<\u00d0\u0088\u0005]\u00ccsi\u00c5\u009f\u00b5\u00f4\u00aa\u00cc*:gyN\u00c3\u00dd\u00deh8\u00cf";
                    var13_26 = "`'g\u00b9f\u00f6\u0081<\u00d0\u0088\u0005]\u00ccsi\u00c5\u009f\u00b5\u00f4\u00aa\u00cc*:gyN\u00c3\u00dd\u00deh8\u00cf".length();
                    var10_27 = 0;
                    while (true) {
                        var14_28 = var12_25.substring(var10_27, var10_27 += 8).getBytes("ISO-8859-1");
                        v14 = var7_23;
                        v15 = var11_24++;
                        v16 = ((long)var14_28[0] & 255L) << 56 | ((long)var14_28[1] & 255L) << 48 | ((long)var14_28[WatermarkWidget] & 255L) << 40 | ((long)var14_28[3] & 255L) << 32 | ((long)var14_28[4] & 255L) << 24 | ((long)var14_28[5] & 255L) << 16 | ((long)var14_28[6] & 255L) << 8 | (long)var14_28[7] & 255L;
                        v17 = -1;
                        break block22;
                        break;
                    }
lbl95:
                    // 1 sources

                    while (true) {
                        v14[v15] = v18;
                        if (var10_27 < var13_26) ** continue;
                        var12_25 = "WatermarkWidget\u00d9\u009dRv\u00a9Y\u0094\u00de\u0001r\u00c0\u0004\u00d4\u0088\u00e7";
                        var13_26 = "WatermarkWidget\u00d9\u009dRv\u00a9Y\u0094\u00de\u0001r\u00c0\u0004\u00d4\u0088\u00e7".length();
                        var10_27 = 0;
                        while (true) {
                            var14_28 = var12_25.substring(var10_27, var10_27 += 8).getBytes("ISO-8859-1");
                            v14 = var7_23;
                            v15 = var11_24++;
                            v16 = ((long)var14_28[0] & 255L) << 56 | ((long)var14_28[1] & 255L) << 48 | ((long)var14_28[WatermarkWidget] & 255L) << 40 | ((long)var14_28[3] & 255L) << 32 | ((long)var14_28[4] & 255L) << 24 | ((long)var14_28[5] & 255L) << 16 | ((long)var14_28[6] & 255L) << 8 | (long)var14_28[7] & 255L;
                            v17 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl108:
                    // 1 sources

                    while (true) {
                        v14[v15] = v18;
                        if (var10_27 < var13_26) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_29 = v16;
                var17_30 = var8_21.doFinal(new byte[]{(byte)(var15_29 >>> 56), (byte)(var15_29 >>> 48), (byte)(var15_29 >>> 40), (byte)(var15_29 >>> 32), (byte)(var15_29 >>> 24), (byte)(var15_29 >>> 16), (byte)(var15_29 >>> 8), (byte)var15_29});
                v18 = ((long)var17_30[0] & 255L) << 56 | ((long)var17_30[1] & 255L) << 48 | ((long)var17_30[WatermarkWidget] & 255L) << 40 | ((long)var17_30[3] & 255L) << 32 | ((long)var17_30[4] & 255L) << 24 | ((long)var17_30[5] & 255L) << 16 | ((long)var17_30[6] & 255L) << 8 | (long)var17_30[7] & 255L;
                switch (v17) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl121:
                    // 1 sources

                    ** continue;
                }
            }
            var2_31 = Cipher.getInstance("DES/CBC/NoPadding");
            v19 = SecretKeyFactory.getInstance("DES");
            v20 = new byte[8];
            v21 = v20;
            v20[0] = (byte)(var27 >>> 56);
            for (var3_32 = 1; var3_32 < 8; ++var3_32) {
                v21 = v21;
                v21[var3_32] = (byte)(var27 << var3_32 * 8 >>> 56);
            }
            break block24;
lbl133:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_31.init(WatermarkWidget, (Key)v19.generateSecret(new DESKeySpec(v21)), new IvParameterSpec(new byte[8]));
        var4_34 = 9001684197083592924L;
        var6_35 = var2_31.doFinal(new byte[]{(byte)(var4_34 >>> 56), (byte)(var4_34 >>> 48), (byte)(var4_34 >>> 40), (byte)(var4_34 >>> 32), (byte)(var4_34 >>> 24), (byte)(var4_34 >>> 16), (byte)(var4_34 >>> 8), (byte)var4_34});
        ** while (true)
        var0_33 = ((long)var6_35[0] & 255L) << 56 | ((long)var6_35[1] & 255L) << 48 | ((long)var6_35[WatermarkWidget] & 255L) << 40 | ((long)var6_35[3] & 255L) << 32 | ((long)var6_35[4] & 255L) << 24 | ((long)var6_35[5] & 255L) << 16 | ((long)var6_35[6] & 255L) << 8 | (long)var6_35[7] & 255L;
        var49_36 = new KProperty[4];
        6932628975298796090L ^ var27;
        821300230726459215L ^ var27;
        var49_36[0] = Reflection.property1(new PropertyReference1Impl(Zoom.class, "teleBind", "getTeleBind()Lsu/catlean/Bind;", 0));
        4804020123230925969L ^ var27;
        7566760004298747072L ^ var27;
        var49_36[1] = Reflection.property1(new PropertyReference1Impl(Zoom.class, "teleScale", "getTeleScale()F", 0));
        6228120877419945397L ^ var27;
        8653930017110417886L ^ var27;
        var49_36[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Zoom.class, "wideBind", "getWideBind()Lsu/catlean/Bind;", 0));
        853787729807640210L ^ var27;
        6075416027529365830L ^ var27;
        var49_36[3] = Reflection.property1(new PropertyReference1Impl(Zoom.class, "wideScale", "getWideScale()F", 0));
        Zoom.X = var49_36;
        Zoom.B = new Zoom(var37_8);
        1602634325408720040L ^ var27;
        var42_37 = null;
        var43_38 = (int)var7_23[0];
        var44_39 = null;
        var45_40 = null;
        var46_41 = new Bind(0, var32_4, (char)var33_5, false, (char)var34_6, false, (int)var7_23[4], null);
        var47_42 = "telephoto";
        var48_43 = Zoom.B;
        Zoom.Y = SettingFactory.b(var29Fixall, var48_43, var47_42, (char)var30_2, var46_41, var45_40, var44_39, var43_38, var42_37, (short)var31_3);
        5403951162573442991L ^ var27;
        Zoom.k = SettingFactory.g(Zoom.B, "crop", 8.0f, RangesKt.rangeTo(1.0f, 25.0f), null, null, (int)var7_23[1], var35_7, null);
        5062072540068493099L ^ var27;
        var42_37 = null;
        var43_38 = (int)var7_23[5];
        var44_39 = null;
        var45_40 = null;
        var46_41 = new Bind(0, var32_4, (char)var33_5, false, (char)var34_6, false, (int)var7_23[3], null);
        var47_42 = "ultra-wide";
        var48_43 = Zoom.B;
        Zoom.M = SettingFactory.b(var29Fixall, var48_43, var47_42, (char)var30_2, var46_41, var45_40, var44_39, var43_38, var42_37, (short)var31_3);
        8909275929142290582L ^ var27;
        Zoom.o = SettingFactory.g(Zoom.B, "reversed-crop", 0.75f, RangesKt.rangeTo(0.1f, 1.0f), null, null, (int)var7_23[WatermarkWidget], var35_7, null);
        Zoom.m = new ClickGuiState(Easing.OUT_QUINT, var0_33, (short)var39_9, (short)var40_10, var41_11);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x57CE;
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
                throw new RuntimeException("su/catlean/Zoom", exception);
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
            Zoom.d[n11] = Zoom.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Zoom.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Zoom" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Zoom.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

