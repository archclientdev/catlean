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
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.BooleanSetting;

public final class CoordWidget
extends WidgetBase {
    @NotNull
    public static final CoordWidget D;
    static final KProperty[] S;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting c;
    private static final long d;
    private static final String[] e;
    private static final String[] i;
    private static final Map j;
    private static final long[] m;
    private static final Integer[] n;
    private static final Map p;

    private CoordWidget(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x189C2D214F8DL;
        long cfr_ignored_0 = 0x67F5895690C59D7DL ^ l10;
        super("coord-widget", l11);
    }

    private final boolean E(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x46CE170DE681L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, S[0], (short)n11, n12);
    }

    private final void D(boolean bl2, long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x19889439E1A5L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, S[0], (short)n11, bl2, (short)n12);
    }

    private final boolean X(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x36125B58ED67L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, S[1], (short)n11, n12);
    }

    private final void B(int n10, int n11, boolean bl2, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x6C17498CCEF5L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        c.P(this, n12, S[1], (short)n13, bl2, (short)n14);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block28: {
            block29: {
                block27: {
                    block25: {
                        block26: {
                            block23: {
                                block22: {
                                    block24: {
                                        block21: {
                                            EnumHolder135 = a;
                                            var4_3 = EnumHolder135 ^ 74152426005948L;
                                            var6_4 = EnumHolder135 ^ 23426997864511L;
                                            var8_5 = EnumHolder135 ^ 58527580722751L;
                                            var10_6 = EnumHolder135 ^ 136739260240513L;
                                            var12_7 = EnumHolder135 ^ 111681123894233L;
                                            Proxy = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                            Intrinsics.checkNotNullParameter(context, (String)CoordWidget.b("e", (int)3136, (long)(1866783830511159690L ^ a)));
                                            var14_8 = Proxy;
                                            var15_9 = EntityUtil28.o.X(var10_6);
                                            try {
                                                ShaderManager = var15_9 == false ? 0.125f : 8.0f;
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                            var16_10 = ShaderManager;
                                            try {
                                                try {
                                                    ReflectionUtil156 = this.E(var6_4);
                                                    EnumHolder136 = var14_8;
                                                    if (a > 0L) {
                                                        if (EnumHolder136 != null) break block21;
                                                        if (!ReflectionUtil156) break block22;
                                                    }
                                                    ** GOTO lbl43
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil156 = this.X(var12_7);
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    EnumHolder136 = var14_8;
lbl43:
                                                    // WatermarkWidget sources

                                                    if (EnumHolder136 != null) break block23;
                                                    if (!ReflectionUtil156) break block24;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil156 = var15_9;
                                                if (var14_8 != null) break block23;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            if (!ReflectionUtil156) break block22;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ReflectionUtil156 = true;
                                    break block23;
                                }
                                ReflectionUtil156 = false;
                            }
                            var17_11 = ReflectionUtil156;
                            var18_12 = null;
                            var18_12 = (int)Mc.f(var4_3).getX() + (String)CoordWidget.b("e", (int)13264, (long)(3886526889302111764L ^ a)) + (int)Mc.f(var4_3).getY() + (String)CoordWidget.b("e", (int)29958, (long)(6703817734388510912L ^ a)) + (int)Mc.f(var4_3).getZ();
                            var19_13 = null;
                            var19_13 = "[" + (int)(Mc.f(var4_3).getX() * (double)var16_10) + (String)CoordWidget.b("e", (int)29958, (long)(6703817734388510912L ^ a)) + (int)(Mc.f(var4_3).getZ() * (double)var16_10) + "]";
                            try {
                                try {
                                    v11 = Mc.f((long)var4_3).age;
                                    v12 /* !! */  = CoordWidget.d("l", (int)24180, (long)(9203542312036440435L ^ a));
                                    if (a <= 0L) break block25;
                                    if (var14_8 != null) break block26;
                                    if (v11 >= v12 /* !! */ ) break block27;
                                }
                                catch (NumberFormatException v13) {
                                    throw new NumberFormatException();
                                }
                                v14 = CoordWidget.d("l", (int)14472, (long)(4000038118130843534L ^ a)) - Mc.f((long)var4_3).age;
                                v15 = CoordWidget.d("l", (int)19132, (long)(5019318358515748280L ^ a));
                            }
                            catch (NumberFormatException v16) {
                                throw new NumberFormatException();
                            }
                        }
                        v11 = v14 / v15;
                        v12 /* !! */  = (CallSite)25334;
                    }
                    var18_12 = (String)CoordWidget.b("e", (int)v12 /* !! */ , (long)(3672972544791930686L ^ a)) + v11 + (String)CoordWidget.b("e", (int)26587, (long)(3035774909648626194L ^ a));
                    var19_13 = "";
                }
                var22_15 = var21_14 = new StringBuilder();
                var23_16 = false;
                try {
                    try {
                        v17 = var22_15.append(var18_12);
                        if (a <= 0L) break block28;
                        if (var14_8 != null || !var17_11) break block29;
                    }
                    catch (NumberFormatException v18) {
                        throw new NumberFormatException();
                    }
                    var22_15.append(" " + var19_13);
                }
                catch (NumberFormatException v19) {
                    throw new NumberFormatException();
                }
            }
            v17 = var21_14;
        }
        var20_17 = v17.toString();
        this.G(context, var8_5, var20_17);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CoordWidget.d = KeyCombiner.a(-9100148848125802335L, 7258487326997595157L, MethodHandles.lookup().lookupClass()).a(87678828230459L);
                        EnumHolder135 = var20 = CoordWidget.d ^ 81957638692608L;
                        Proxy = EnumHolder135 ^ 90063424810145L;
                        var22Fixall = (int)(Proxy >>> 48);
                        var23_2 = (int)(Proxy << 16 >>> 32);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 95323330069621L;
                        CoordWidget.j = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[12];
                        var16_8 = 0;
                        var15_9 = "CX\u00d3\u00dax\u00e1\u009dS\u000b\u00c4\u0085)L\u000b\u00b1\u00d5\u001a\u007f\u0096?n\u00a8\u00e0\u0016\u007f\u00b1\u00d3\u00b7P\u0006\u00fa\u0006 \t=w\r;\u00f8\u00ad\u00dd\u009e\u00b0\u00cf)\u000b\u00908\u0098\u0087\u00a6\u00bc\u00aerf'\u00be\u00a3\tG\u00d4\u00a6\u0091}\u00800\u0098\u00bd\u009b\u00d6\u0085\u0019\u0006\u009ePmC\u000f\u00a2\u0093\u00e7J\u00cbr\u00e6\u00be\u00f4<\u009e\u00ecb\u001c\u00ab/\u00d0\u00c8\r\u00f1\u008e\u00d3\u00a8\u00e9w\u009f\u00f6\u00c0\r\u00a7O\u0085\u0003\u00abW\u00e0 \u0091sE\u00ebF\u00a0)eY\u00cb1\n\u00a8N\u0081,\u00dc\u009bk8\u0088_\u0010\u00e1\u00c2}\u00f4\u0000\u009cIz\u00a8\u0010\u0006F\u00d14\u00df\u009a\u009b\u0087\u008b_;(\u009c\u001aUO\u0018\u00b6;!\u0013n\u001a\"\u0084\u00d8\u00c8\u00a1\u0011\u00dd\u00c1\f\u001d\u00f4\u00f0\u00cc[\u00c9\u009d\u00da\u00e8\u0010\u00ae`iI\u001e\u00b6\u009e\u00ea\u0003\u0088`\u0081\u001f\u0002\u00a3}\u0018\u00db\u00c7wWKK\u0091 6\u0084m\u0086\u00b5\u0004\u00157\u00a7nvT~\u0095\u001b\u00ae\u0010\u0080\u00ab\u00dc\u00a9\u0017:\fV_\u00a4\u00a3S,\u001f'\u00d5(\u00dc\u00d2e\u00bc\u0010\u00f32ie\u0093\r\u00de\u00c6\u009c\u00f8\u00fa\u00cb\u00e1\u00cf\u00d8\u00c1\u0007,\u00fc\u0082\u00fa\u00b1\u0015nC\u00f98\u00e4S\u0080\u0006%jA]";
                        var17_10 = "CX\u00d3\u00dax\u00e1\u009dS\u000b\u00c4\u0085)L\u000b\u00b1\u00d5\u001a\u007f\u0096?n\u00a8\u00e0\u0016\u007f\u00b1\u00d3\u00b7P\u0006\u00fa\u0006 \t=w\r;\u00f8\u00ad\u00dd\u009e\u00b0\u00cf)\u000b\u00908\u0098\u0087\u00a6\u00bc\u00aerf'\u00be\u00a3\tG\u00d4\u00a6\u0091}\u00800\u0098\u00bd\u009b\u00d6\u0085\u0019\u0006\u009ePmC\u000f\u00a2\u0093\u00e7J\u00cbr\u00e6\u00be\u00f4<\u009e\u00ecb\u001c\u00ab/\u00d0\u00c8\r\u00f1\u008e\u00d3\u00a8\u00e9w\u009f\u00f6\u00c0\r\u00a7O\u0085\u0003\u00abW\u00e0 \u0091sE\u00ebF\u00a0)eY\u00cb1\n\u00a8N\u0081,\u00dc\u009bk8\u0088_\u0010\u00e1\u00c2}\u00f4\u0000\u009cIz\u00a8\u0010\u0006F\u00d14\u00df\u009a\u009b\u0087\u008b_;(\u009c\u001aUO\u0018\u00b6;!\u0013n\u001a\"\u0084\u00d8\u00c8\u00a1\u0011\u00dd\u00c1\f\u001d\u00f4\u00f0\u00cc[\u00c9\u009d\u00da\u00e8\u0010\u00ae`iI\u001e\u00b6\u009e\u00ea\u0003\u0088`\u0081\u001f\u0002\u00a3}\u0018\u00db\u00c7wWKK\u0091 6\u0084m\u0086\u00b5\u0004\u00157\u00a7nvT~\u0095\u001b\u00ae\u0010\u0080\u00ab\u00dc\u00a9\u0017:\fV_\u00a4\u00a3S,\u001f'\u00d5(\u00dc\u00d2e\u00bc\u0010\u00f32ie\u0093\r\u00de\u00c6\u009c\u00f8\u00fa\u00cb\u00e1\u00cf\u00d8\u00c1\u0007,\u00fc\u0082\u00fa\u00b1\u0015nC\u00f98\u00e4S\u0080\u0006%jA]".length();
                        var14_11 = 32;
                        var13_12 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_12;
                            EnumHolder137 = var15_9.substring(EnumHolder136, EnumHolder136 + var14_11);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = CoordWidget.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "j\u00cdv\u00188\u0015\u0098D\u0093e\u001d!\u0092%`\u0019\u0018\u000e\u00cbBL\u00d8\u008dA\u0017\u00b0E5O\u00b7\u00ccWN\u00aaz;\b$Q\u00ad\u00ff";
                            var17_10 = "j\u00cdv\u00188\u0015\u0098D\u0093e\u001d!\u0092%`\u0019\u0018\u000e\u00cbBL\u00d8\u008dA\u0017\u00b0E5O\u00b7\u00ccWN\u00aaz;\b$Q\u00ad\u00ff".length();
                            var14_11 = 16;
                            var13_12 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_12;
                                EnumHolder137 = var15_9.substring(RenderUtil08, RenderUtil08 + var14_11);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = CoordWidget.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                CoordWidget.e = var18_7;
                CoordWidget.i = new String[12];
                CoordWidget.p = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v11 = v11;
                    v11[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[5];
                var3_17 = 0;
                var4_18 = "\u0088\u00fcw\u0084;\u00ff\u008e\u00d4\u0006L\u009e.\u0093\u00e0\u00f2\u00ccE\r\u00d4i\u00c8\u00f9\u00a46";
                var5_19 = "\u0088\u00fcw\u0084;\u00ff\u008e\u00d4\u0006L\u009e.\u0093\u00e0\u00f2\u00ccE\r\u00d4i\u00c8\u00f9\u00a46".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v12 = var6_16;
                    v13 = var3_17++;
                    v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "Si:r\u00de\u00d89\u00ce\u009f\u00b9+\u0090\u00da)p\u009a";
                    var5_19 = "Si:r\u00de\u00d89\u00ce\u009f\u00b9+\u0090\u00da)p\u009a".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v12 = var6_16;
                        v13 = var3_17++;
                        v14 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v14;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v16 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        CoordWidget.m = var6_16;
        CoordWidget.n = new Integer[5];
        var27_24 = new KProperty[WatermarkWidget];
        2218888637907582295L ^ var20;
        4876503783914036552L ^ var20;
        var27_24[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CoordWidget.class, "secondaryCoords", "getSecondaryCoords()Z", 0));
        1382007362507441536L ^ var20;
        8247228291609068269L ^ var20;
        var27_24[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CoordWidget.class, "onlyNether", "getOnlyNether()Z", 0));
        CoordWidget.S = var27_24;
        CoordWidget.D = new CoordWidget((short)var22Fixall, var23_2, var24_3);
        9061661182050339385L ^ var20;
        3589758269529926037L ^ var20;
        CoordWidget.T = SettingFactory.R(CoordWidget.D, "secondary", true, null, null, 12, var25_4, null);
        4188442372107142528L ^ var20;
        1579165859941232176L ^ var20;
        CoordWidget.c = SettingFactory.R(CoordWidget.D, "only-nether", true, null, null, 12, var25_4, null);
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6274;
        if (i[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CoordWidget", exception);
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
            CoordWidget.i[n11] = CoordWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CoordWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CoordWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x20B2;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CoordWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CoordWidget.n[n11] = n12;
        }
        return n[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CoordWidget.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/CoordWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CoordWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CoordWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

