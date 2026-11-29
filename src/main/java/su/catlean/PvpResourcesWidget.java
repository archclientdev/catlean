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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.ItemUtil;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.BooleanSetting;

public final class PvpResourcesWidget
extends WidgetBase {
    @NotNull
    public static final PvpResourcesWidget G;
    static final /* synthetic */ KProperty[] V;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting U;
    private static final long c;
    private static final String[] d;
    private static final String[] i;
    private static final Map j;
    private static final long[] n;
    private static final Integer[] p;
    private static final Map t;

    private PvpResourcesWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3F8C8008FD22L;
        long cfr_ignored_0 = 0x65CC3D518F31974EL ^ l10;
        super("pvp-resources-widget", l11);
    }

    private final boolean Z(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x693F509C4ADL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, V[0], (short)n11, n12);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x439C43C7E22FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, V[1], (short)n11, n12);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x57CBE447630EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, V[WatermarkWidget], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4D2A3D00C918L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n10, this, V[3], (short)n11, n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x940349BC20AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, V[4], (short)n11, n12);
    }

    private final boolean g(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x67360A6A9BF0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, V[5], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xA93C25A43EBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, V[PvpResourcesWidget.d("q", (int)9176, (long)(0x4F16BD94429B21A1L ^ l10))], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block58: {
            block56: {
                block57: {
                    block54: {
                        block55: {
                            block52: {
                                block53: {
                                    block50: {
                                        block51: {
                                            block48: {
                                                block49: {
                                                    block46: {
                                                        block47: {
                                                            block44: {
                                                                block45: {
                                                                    EnumHolder135 = a;
                                                                    var4_3 = EnumHolder135 ^ 106512462062247L;
                                                                    var6_4 = EnumHolder135 ^ 119706814293473L;
                                                                    var8_5 = EnumHolder135 ^ 40368169918069L;
                                                                    var10_6 = EnumHolder135 ^ 47036540829465L;
                                                                    var12_7 = EnumHolder135 ^ 107650142983662L;
                                                                    var14_8 = EnumHolder135 ^ 14820141693628L;
                                                                    var16_9 = EnumHolder135 ^ 108906071630662L;
                                                                    var18_10 = EnumHolder135 ^ 9805302227552L;
                                                                    var20_11 = EnumHolder135 ^ 67652100424258L;
                                                                    var22_12 = EnumHolder135 ^ 127977302440550L;
                                                                    var24_13 = EnumHolder135 ^ 45977036292963L;
                                                                    var26_14 = EnumHolder135 ^ 9647929297545L;
                                                                    var28_15 = EnumHolder135 ^ 118244530375369L;
                                                                    var30_16 = EnumHolder135 ^ 9824769933594L;
                                                                    var32_17 = EnumHolder135 ^ 43321761048660L;
                                                                    Intrinsics.checkNotNullParameter(context, (String)PvpResourcesWidget.b("n", (int)6466, (long)(3500805420406161152L ^ a)));
                                                                    var35_18 = WatermarkWidget;
                                                                    var36_19 = new ArrayList<E>();
                                                                    var34_20 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                                                                    try {
                                                                        try {
                                                                            Proxy = this.Z(var6_4);
                                                                            if (var34_20 != null) break block44;
                                                                            if (!Proxy) break block45;
                                                                        }
                                                                        catch (NumberFormatException ShaderManager) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        Internal36 = Items.TOTEM_OF_UNDYING;
                                                                        Intrinsics.checkNotNullExpressionValue(Internal36, (String)PvpResourcesWidget.b("n", (int)26121, (long)(8160645059367256128L ^ a)));
                                                                        var36_19.add(Internal36);
                                                                    }
                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                Proxy = this.y(var24_13);
                                                            }
                                                            try {
                                                                try {
                                                                    EnumHolder136 = var34_20;
                                                                    if (a > 0L) {
                                                                        if (EnumHolder136 != null) break block46;
                                                                        if (!Proxy) break block47;
                                                                    }
                                                                    ** GOTO lbl71
                                                                }
                                                                catch (NumberFormatException EnumHolder137) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil157 = Items.END_CRYSTAL;
                                                                Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)PvpResourcesWidget.b("n", (int)13624, (long)(2919078494663611235L ^ a)));
                                                                var36_19.add(ReflectionUtil157);
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        Proxy = this.g(var14_8);
                                                    }
                                                    try {
                                                        try {
                                                            EnumHolder136 = var34_20;
lbl71:
                                                            // WatermarkWidget sources

                                                            if (a > 0L) {
                                                                if (EnumHolder136 != null) break block48;
                                                                if (!Proxy) break block49;
                                                            }
                                                            ** GOTO lbl95
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v10 = Items.EXPERIENCE_BOTTLE;
                                                        Intrinsics.checkNotNullExpressionValue(v10, (String)PvpResourcesWidget.b("n", (int)1126, (long)(8394476970662011447L ^ a)));
                                                        var36_19.add(v10);
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                Proxy = this.s(var20_11);
                                            }
                                            try {
                                                try {
                                                    EnumHolder136 = var34_20;
lbl95:
                                                    // WatermarkWidget sources

                                                    if (a > 0L) {
                                                        if (EnumHolder136 != null) break block50;
                                                        if (!Proxy) break block51;
                                                    }
                                                    ** GOTO lbl119
                                                }
                                                catch (NumberFormatException v12) {
                                                    throw new NumberFormatException();
                                                }
                                                v13 = Items.ENCHANTED_GOLDEN_APPLE;
                                                Intrinsics.checkNotNullExpressionValue(v13, (String)PvpResourcesWidget.b("n", (int)4093, (long)(5002697625015101883L ^ a)));
                                                var36_19.add(v13);
                                            }
                                            catch (NumberFormatException v14) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        Proxy = this.P(var32_17);
                                    }
                                    try {
                                        try {
                                            EnumHolder136 = var34_20;
lbl119:
                                            // WatermarkWidget sources

                                            if (a >= 0L) {
                                                if (EnumHolder136 != null) break block52;
                                                if (!Proxy) break block53;
                                            }
                                            ** GOTO lbl144
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                        v16 = Items.GOLDEN_APPLE;
                                        Intrinsics.checkNotNullExpressionValue(v16, (String)PvpResourcesWidget.b("n", (int)13142, (long)(3621824940349527319L ^ a)));
                                        var36_19.add(v16);
                                    }
                                    catch (NumberFormatException v17) {
                                        throw new NumberFormatException();
                                    }
                                }
                                Proxy = this.r(var16_9);
                            }
                            try {
                                try {
                                    if (a < 0L) break block54;
                                    EnumHolder136 = var34_20;
lbl144:
                                    // WatermarkWidget sources

                                    if (EnumHolder136 != null) break block54;
                                    if (!Proxy) break block55;
                                }
                                catch (NumberFormatException v18) {
                                    throw new NumberFormatException();
                                }
                                v19 = Items.FIREWORK_ROCKET;
                                Intrinsics.checkNotNullExpressionValue(v19, (String)PvpResourcesWidget.b("n", (int)26172, (long)(4319664564624736377L ^ a)));
                                var36_19.add(v19);
                            }
                            catch (NumberFormatException v20) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (a <= 0L) break block56;
                            v21 = this;
                            if (var34_20 != null) break block57;
                            Proxy = v21.L(var4_3);
                        }
                        catch (NumberFormatException v22) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (a > 0L) {
                            if (Proxy) {
                                v23 = Items.OBSIDIAN;
                                Intrinsics.checkNotNullExpressionValue(v23, (String)PvpResourcesWidget.b("n", (int)17011, (long)(1358810693432435756L ^ a)));
                                Proxy = var36_19.add(v23);
                            }
                        }
                    }
                    catch (NumberFormatException v24) {
                        throw new NumberFormatException();
                    }
                    v21 = this;
                }
                v25 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v25, (String)PvpResourcesWidget.b("n", (int)31580, (long)(4420099712311254296L ^ a)));
                WidgetBase.x(v21, v25, this.Q(var10_6), var30_16, this.b(var8_5), 1.0f + 20.0f * (float)var36_19.size(), 29.0f, 0.0f, false, (int)PvpResourcesWidget.d("q", (int)18487, (long)(7731518236415368396L ^ a)), null);
                context.getMatrices().pushMatrix();
                context.getMatrices().translate(this.Q(var10_6), this.b(var8_5));
            }
            for (Item var38_22 : var36_19) {
                block63: {
                    block62: {
                        block61: {
                            block59: {
                                block60: {
                                    try {
                                        try {
                                            try {
                                                if (var34_20 != null) break block58;
                                                v26 = Intrinsics.areEqual(var38_22, CollectionsKt.last(var36_19));
                                                if (var34_20 != null) break block59;
                                            }
                                            catch (NumberFormatException v27) {
                                                throw new NumberFormatException();
                                            }
                                            if (v26 != 0) break block60;
                                        }
                                        catch (NumberFormatException v28) {
                                            throw new NumberFormatException();
                                        }
                                        v29 = this;
                                        v30 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v30, (String)PvpResourcesWidget.b("n", (int)29560, (long)(4374034917590848812L ^ a)));
                                        WidgetBase.l(v29, v30, (float)var35_18 + 17.5f, 7.0f, var22_12, 0.0f, (int)PvpResourcesWidget.d("q", (int)5125, (long)(4952592847548137725L ^ a)), null);
                                    }
                                    catch (NumberFormatException v31) {
                                        throw new NumberFormatException();
                                    }
                                }
                                context.drawItem(var38_22.getDefaultStack(), var35_18, WatermarkWidget);
                                v26 = ItemUtil.v(ItemUtil.I, var38_22, false, WatermarkWidget, null, var28_15);
                            }
                            var39_23 = v26;
                            try {
                                v32 = var39_23;
                                if (var34_20 != null) break block61;
                                if (v32 <= 0) break block62;
                            }
                            catch (NumberFormatException v33) {
                                throw new NumberFormatException();
                            }
                            v32 = var39_23;
                        }
                        v34 = String.valueOf(v32);
                        break block63;
                    }
                    v34 = "-";
                }
                var40_24 = v34;
                v35 = ReflectionUtil61.D(var18_10);
                v36 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v36, (String)PvpResourcesWidget.b("n", (int)29560, (long)(4374034917590848812L ^ a)));
                v37 = (float)var35_18 + 8.0f - ReflectionUtil61.D(var18_10).e(var26_14, var40_24) / WatermarkWidget.0f;
                v38 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(v38, (String)PvpResourcesWidget.b("n", (int)28979, (long)(5429949681574598501L ^ a)));
                LambdaFn10.X(v35, v36, var40_24, v37, 18.0f, v38, false, 0, (int)PvpResourcesWidget.d("q", (int)14600, (long)(4232022232435846645L ^ a)), var12_7, null);
                var35_18 += 20;
                if (var34_20 == null) continue;
            }
            context.getMatrices().popMatrix();
            this.Z(1.0f + (float)var36_19.size() * 20.0f, 29.0f);
            if (a > 0L) {
                // empty if block
            }
        }
    }

    @Override
    public void O(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x7FE51E54ADFDL;
        long l12 = l10 ^ 0x40D6AB16CFFFL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)PvpResourcesWidget.b("n", (int)20467, (long)(0xA60EF87B234A623L ^ a10))));
        ReflectionUtil61.D(l11).d(l12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        PvpResourcesWidget.c = KeyCombiner.a(-8015084623545069465L, 8566016613829449310L, MethodHandles.lookup().lookupClass()).a(260045310368316L);
                        EnumHolder135 = var20 = PvpResourcesWidget.c ^ 43190158082947L;
                        var22Fixall = EnumHolder135 ^ 2972068026116L;
                        var24_2 = EnumHolder135 ^ 29914089636493L;
                        PvpResourcesWidget.j = new HashMap<K, V>(13);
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
                        var18_5 = new String[34];
                        var16_6 = 0;
                        var15_7 = "4]\u00d5\u0093\u00f8\u0098\u00e6C\u0087E\u00efk\u00c5\u008ae\u00b0R\u00b3X\u00b3*\u0015@Z\u008dn\u0094\u008f\u00c1\u007f\u00cc\u0015\u0010P\u000e\u00cc\u00f8\u00a8\u00f2\u00e6\u009c\u00e4\u0018\u008e8\u00c6\u00f3I\u00e6\u0018\u0083\u001b\u00a6\u00b8\u007f\u00f9\u0091\u00c0\u000f\u0096\u0097\u009d\u00a5h\u00149\u00b1\u00e5\u00af\u00aa\u00e7\u009dA9\u0018L\u00caSF\u00e8\u00a9\u00aa\u00e8\u00c3;\u0007\t\u00af\u00a5\u00b9b\u0083\u00d7\u00f6c\u00f3p|\u00e7 \u00e8\u00a9w{\u00e2i\u0016Bb\t\u00fc\u00c8\u008d\u00fa\u00f2\u009a\u00c9\u00ffa\u00f7\u001e\u00b6$\u00e7\u0015\u00e3$b\u008a\u008e\u001e\u0092(`;\u00eec\u00e0\"i\u0014\u00ec\u00del6a\u0005\u0092a\u00a9\u00df\u00f7\u00d0\u00c2RG\u00bb\u008c\b\u00f6\u00ec\u001d3G\u00a9\u00e2T\u0098&\u00b5x\u0095K p\u00f1\u00db\u0089\u00cfLa\u00e6\u00bd\u00cb\u00a6\u00c3)I\u0011\u00106\u00bd\u00fa\u00a7z\u0095\u0093\u00c8\u00ac\u0099\u00f5\u00aeuh\u00cf\u00cb\u0018y\u00eaw\u00f1m\u00ff\u0096\u008b\u00f9\r5v\u00d6\u00e3\u0085\u00d3\u00a3\u00dd\u00e5\u0084\u000b\u00d1l\u0094 \u008a\u00d9b\u00c3\u00ac\u0005\u000fa\u00f6\u00dfiY\f\u00f46\u0013|\u00c6\u00c8\f3l\u0091\u0011\u0093\u00c5*|d\u00b3\u00ce~\u0010\u0097~w\u0018\u00ac\u00bc\u00a4\u00a4\u00b3\u0084\u00b8e\u0015Z\u008e\u00f3(\u00bbW\u009f\u00ac-O\u001e\u00ee\u00b1\u000b\u00ac\u00b8\u00ce\u00b96b`h\u00e4\u0096\u00f2\u00eb \u00f5{E([\u00f4\f\u00b0\u00d0\u0084\u0082\u00fe\u000f\u0098\u0007m\u001c\u0010\u0007\u00ceMF\tE\u009f\u00a1\u008c\u00b0H\u0018\u0080\u00d9\u001c\u00f5 \u001b\f\u00a3\u001b-\u00c6\u00dc'\u00a5\u0093y\u00d6\u000bCH\u000b\u0012\u000e\u0017\u0007\u00fd\u001bo\u0018\u00f5\u008d3\u00f7\u00a8\u00ddN\u00d6\u0010\u00c4U\u0090\u001f\u00a1\u009b\u0006\u00c4\u001dm\u0082\u008f-\u00dc\u00f98\u0010\u0091\u00f0P\u00e0\u00f5\u00bdM\u00a0\u00c8\u0080\u0017]\u00f5bx\u00c2 \u00e8\u0090\u0082Ww\u00cf[\u00b9F\u00a8\u0006\u00f0\u00dex]\u00del\u00e5 Vbl\u00ect\u0015C\u00c0\u00e0\u0095z0\u00e1 @\u0080\u00e8]\u00c7\u00eayv\u00b0.\u00d1Y\u00bc\u0080\u0086\u00f0\u00d8r\u00b2p\r*e=\u0091\u00e2\u0006\u00f0_\u009ae\u00f3\u0010\u00f7[C]+\u001b\u00e0\u00bc_&\u0091<\u00d6f\u00bc\InventoryManager\u0010q[E\u00bc\u00a9\u00da1\u0017m\u0088G\u00c7\u00e7f\u00b6\u00aa\u0013H\u00b4 &\u00e4\u00a8>n\u0014w(T`\u00e7\u0086\u00d4@\u0086\u00deRx\u0082\u00f6\u00aa`m`\u009b\u0011\u00ed\u0018\u00ff\u0090l\u00fa*d\u0087\u009c\u00f6\u0015\u00b4o\u0018\u00a2{\u0007\u00e7\u00f1Y\u000f\u0091\u0085\u00e3U(\u00cf\u00b3\u00d1\u00826\u00a0\u0098.\u00d7t\u0007e\u0005I\u00b5\u00d4\u00bb\u00cee\u0096\u00ca\u0001%\u00a94\u00bcD\u00e3\u00ac\u00d7\u00fb\u00b37R\u0016\u001c\u0019\u00cfP\u00ec\u0010\u0090q\u0016\u00d2\u00ee\"\u00bd\u001c$\u0015\t\u00eb\u00cb\u0004\u00e9z\u0010R\u00d5?:\u00ad\r\u0088n\u0012\u00a4%NB\u0089_O \u0017\u00ff\u00d1|@\u00fe\u0094t\u00a5+\u00d3r\u0084JI:\b\u00b4\u00eaB[\u00b6\u00c00`\u00c4\u00d7.J\u00c5\u00cc3\u00187\u0089S\u00e1\u00034AYp\u00c1y\rh\u00dd|PearlPhaseEsp\u00ea#\u00f0\t\u0085[\u000b $w(\u00d9<(\u0095b\u00fc\u001d\u00e4\u00c7\u00b9\u0005\u0013\u00ba\u00e4\b\u00d2\u00e6\u00ce\u00f0]yR8\"e\\`\u009eb\u0010\u00f8A@C\u00f76\\\u00f5\u00a6\u00a8\u00f8Db\"\u0003\u00d3 \u0018)\u00c09\u0084\u001c\u00cdgm\u00da@\u00834\u0019V\u0004\u00c7.i\u008c)i&zw\u008a\u0097#\u00bc\u00c8\u00f9\u00cd \u00901\\e\u00ac\u00aa\u00b8\u0096\u00a6d\u00ff\u00ec\u00beD\t\f\u001b7\u00c2\u001d\u00b3,7\u00e5\u00f2Z\u00d4\u0003\u00c1\u00f7m\r \u00d8\u00eb\u00b6\u009c\u00b7\u00fe\u00e4\u0015\u00b8X\u0095L\b0U\u00e6\u00ac+1]\u00d7S\u00f7/\u00e0\u0093<\u00e5d\u001e\u00be\u00e3\u0010\u00e7\u00ca6e\u0083\u00d2\u00ba$9\u00fa\u001f\u00b6G\"\\J H)\u00df~\u00f8\u00bc\u00ffX\u00e4\u009b\u00cfv\u000f\u0087\u009d\u000b\u0018\u0018~\u00067L\\b\u00d2\u00b7\u001e\\WatermarkWidget't\u0015";
                        var17_8 = "4]\u00d5\u0093\u00f8\u0098\u00e6C\u0087E\u00efk\u00c5\u008ae\u00b0R\u00b3X\u00b3*\u0015@Z\u008dn\u0094\u008f\u00c1\u007f\u00cc\u0015\u0010P\u000e\u00cc\u00f8\u00a8\u00f2\u00e6\u009c\u00e4\u0018\u008e8\u00c6\u00f3I\u00e6\u0018\u0083\u001b\u00a6\u00b8\u007f\u00f9\u0091\u00c0\u000f\u0096\u0097\u009d\u00a5h\u00149\u00b1\u00e5\u00af\u00aa\u00e7\u009dA9\u0018L\u00caSF\u00e8\u00a9\u00aa\u00e8\u00c3;\u0007\t\u00af\u00a5\u00b9b\u0083\u00d7\u00f6c\u00f3p|\u00e7 \u00e8\u00a9w{\u00e2i\u0016Bb\t\u00fc\u00c8\u008d\u00fa\u00f2\u009a\u00c9\u00ffa\u00f7\u001e\u00b6$\u00e7\u0015\u00e3$b\u008a\u008e\u001e\u0092(`;\u00eec\u00e0\"i\u0014\u00ec\u00del6a\u0005\u0092a\u00a9\u00df\u00f7\u00d0\u00c2RG\u00bb\u008c\b\u00f6\u00ec\u001d3G\u00a9\u00e2T\u0098&\u00b5x\u0095K p\u00f1\u00db\u0089\u00cfLa\u00e6\u00bd\u00cb\u00a6\u00c3)I\u0011\u00106\u00bd\u00fa\u00a7z\u0095\u0093\u00c8\u00ac\u0099\u00f5\u00aeuh\u00cf\u00cb\u0018y\u00eaw\u00f1m\u00ff\u0096\u008b\u00f9\r5v\u00d6\u00e3\u0085\u00d3\u00a3\u00dd\u00e5\u0084\u000b\u00d1l\u0094 \u008a\u00d9b\u00c3\u00ac\u0005\u000fa\u00f6\u00dfiY\f\u00f46\u0013|\u00c6\u00c8\f3l\u0091\u0011\u0093\u00c5*|d\u00b3\u00ce~\u0010\u0097~w\u0018\u00ac\u00bc\u00a4\u00a4\u00b3\u0084\u00b8e\u0015Z\u008e\u00f3(\u00bbW\u009f\u00ac-O\u001e\u00ee\u00b1\u000b\u00ac\u00b8\u00ce\u00b96b`h\u00e4\u0096\u00f2\u00eb \u00f5{E([\u00f4\f\u00b0\u00d0\u0084\u0082\u00fe\u000f\u0098\u0007m\u001c\u0010\u0007\u00ceMF\tE\u009f\u00a1\u008c\u00b0H\u0018\u0080\u00d9\u001c\u00f5 \u001b\f\u00a3\u001b-\u00c6\u00dc'\u00a5\u0093y\u00d6\u000bCH\u000b\u0012\u000e\u0017\u0007\u00fd\u001bo\u0018\u00f5\u008d3\u00f7\u00a8\u00ddN\u00d6\u0010\u00c4U\u0090\u001f\u00a1\u009b\u0006\u00c4\u001dm\u0082\u008f-\u00dc\u00f98\u0010\u0091\u00f0P\u00e0\u00f5\u00bdM\u00a0\u00c8\u0080\u0017]\u00f5bx\u00c2 \u00e8\u0090\u0082Ww\u00cf[\u00b9F\u00a8\u0006\u00f0\u00dex]\u00del\u00e5 Vbl\u00ect\u0015C\u00c0\u00e0\u0095z0\u00e1 @\u0080\u00e8]\u00c7\u00eayv\u00b0.\u00d1Y\u00bc\u0080\u0086\u00f0\u00d8r\u00b2p\r*e=\u0091\u00e2\u0006\u00f0_\u009ae\u00f3\u0010\u00f7[C]+\u001b\u00e0\u00bc_&\u0091<\u00d6f\u00bc\InventoryManager\u0010q[E\u00bc\u00a9\u00da1\u0017m\u0088G\u00c7\u00e7f\u00b6\u00aa\u0013H\u00b4 &\u00e4\u00a8>n\u0014w(T`\u00e7\u0086\u00d4@\u0086\u00deRx\u0082\u00f6\u00aa`m`\u009b\u0011\u00ed\u0018\u00ff\u0090l\u00fa*d\u0087\u009c\u00f6\u0015\u00b4o\u0018\u00a2{\u0007\u00e7\u00f1Y\u000f\u0091\u0085\u00e3U(\u00cf\u00b3\u00d1\u00826\u00a0\u0098.\u00d7t\u0007e\u0005I\u00b5\u00d4\u00bb\u00cee\u0096\u00ca\u0001%\u00a94\u00bcD\u00e3\u00ac\u00d7\u00fb\u00b37R\u0016\u001c\u0019\u00cfP\u00ec\u0010\u0090q\u0016\u00d2\u00ee\"\u00bd\u001c$\u0015\t\u00eb\u00cb\u0004\u00e9z\u0010R\u00d5?:\u00ad\r\u0088n\u0012\u00a4%NB\u0089_O \u0017\u00ff\u00d1|@\u00fe\u0094t\u00a5+\u00d3r\u0084JI:\b\u00b4\u00eaB[\u00b6\u00c00`\u00c4\u00d7.J\u00c5\u00cc3\u00187\u0089S\u00e1\u00034AYp\u00c1y\rh\u00dd|PearlPhaseEsp\u00ea#\u00f0\t\u0085[\u000b $w(\u00d9<(\u0095b\u00fc\u001d\u00e4\u00c7\u00b9\u0005\u0013\u00ba\u00e4\b\u00d2\u00e6\u00ce\u00f0]yR8\"e\\`\u009eb\u0010\u00f8A@C\u00f76\\\u00f5\u00a6\u00a8\u00f8Db\"\u0003\u00d3 \u0018)\u00c09\u0084\u001c\u00cdgm\u00da@\u00834\u0019V\u0004\u00c7.i\u008c)i&zw\u008a\u0097#\u00bc\u00c8\u00f9\u00cd \u00901\\e\u00ac\u00aa\u00b8\u0096\u00a6d\u00ff\u00ec\u00beD\t\f\u001b7\u00c2\u001d\u00b3,7\u00e5\u00f2Z\u00d4\u0003\u00c1\u00f7m\r \u00d8\u00eb\u00b6\u009c\u00b7\u00fe\u00e4\u0015\u00b8X\u0095L\b0U\u00e6\u00ac+1]\u00d7S\u00f7/\u00e0\u0093<\u00e5d\u001e\u00be\u00e3\u0010\u00e7\u00ca6e\u0083\u00d2\u00ba$9\u00fa\u001f\u00b6G\"\\J H)\u00df~\u00f8\u00bc\u00ffX\u00e4\u009b\u00cfv\u000f\u0087\u009d\u000b\u0018\u0018~\u00067L\\b\u00d2\u00b7\u001e\\WatermarkWidget't\u0015".length();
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
                            var18_5[var16_6++] = PvpResourcesWidget.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00ff\u0002b\u00fb\u009f\u00e4\t\u00b3u\u008d\u00ef\u00d5S\u00c3\u00ea\u00edq\u00e0\u00c5\u0096\u00828 \u00e0\u0010\u0012z\u008b5\u0003vo\u0090[A\u00ce\u0013\u0011\u00f5S\u0087";
                            var17_8 = "\u00ff\u0002b\u00fb\u009f\u00e4\t\u00b3u\u008d\u00ef\u00d5S\u00c3\u00ea\u00edq\u00e0\u00c5\u0096\u00828 \u00e0\u0010\u0012z\u008b5\u0003vo\u0090[A\u00ce\u0013\u0011\u00f5S\u0087".length();
                            var14_9 = 24;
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
                            var18_5[var16_6++] = PvpResourcesWidget.b(var19_11).intern();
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
                PvpResourcesWidget.d = var18_5;
                PvpResourcesWidget.i = new String[34];
                PvpResourcesWidget.t = new HashMap<K, V>(13);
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
                var6_14 = new long[8];
                var3_15 = 0;
                var4_16 = "6hC\u00d7A\u00fc\u00b9\u00b4\u00f7@t\u00ebo\u00b97\u00f5\u00f9\u009aF\u00bb\u009a\u0014\u0084i\u008c~\u00efe\u00bc[u\u00fd\u00b4v\u00c1\r\u008bp3\u00dd\u0086\u000f)\u0097\u00a9O\u00e0\u001e";
                var5_17 = "6hC\u00d7A\u00fc\u00b9\u00b4\u00f7@t\u00ebo\u00b97\u00f5\u00f9\u009aF\u00bb\u009a\u0014\u0084i\u008c~\u00efe\u00bc[u\u00fd\u00b4v\u00c1\r\u008bp3\u00dd\u0086\u000f)\u0097\u00a9O\u00e0\u001e".length();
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
                    var4_16 = "TP\u0087A\u00c4\u00b2P\u00c4o\u0088\u00b0M4'\u00ce\u00fb";
                    var5_17 = "TP\u0087A\u00c4\u00b2P\u00c4o\u0088\u00b0M4'\u00ce\u00fb".length();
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
        PvpResourcesWidget.n = var6_14;
        PvpResourcesWidget.p = new Integer[8];
        6165228223591890133L ^ var20;
        var26_22 = new KProperty[7];
        309147373360497464L ^ var20;
        8414406096084122383L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "totems", "getTotems()Z", 0));
        667153600659096545L ^ var20;
        3977156705465961617L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "crystals", "getCrystals()Z", 0));
        1203498835453542910L ^ var20;
        8508593578987400111L ^ var20;
        var26_22[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "gapples", "getGapples()Z", 0));
        2607485139644091033L ^ var20;
        5372485561229247112L ^ var20;
        var26_22[3] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "crapples", "getCrapples()Z", 0));
        2109909659226416276L ^ var20;
        2084681945397993639L ^ var20;
        var26_22[4] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "fireworks", "getFireworks()Z", 0));
        5490625819920319625L ^ var20;
        8892736681483561358L ^ var20;
        var26_22[5] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "xp", "getXp()Z", 0));
        313213254406069812L ^ var20;
        3304552086875807096L ^ var20;
        7937548144598643820L ^ var20;
        var26_22[6] = Reflection.property1(new PropertyReference1Impl(PvpResourcesWidget.class, "obby", "getObby()Z", 0));
        PvpResourcesWidget.V = var26_22;
        PvpResourcesWidget.G = new PvpResourcesWidget(var24_2);
        2200034502365519993L ^ var20;
        405549886698470246L ^ var20;
        PvpResourcesWidget.e = SettingFactory.R(PvpResourcesWidget.G, "totems", true, null, null, 12, var22Fixall, null);
        5872021454373185188L ^ var20;
        4656836810512005844L ^ var20;
        PvpResourcesWidget.R = SettingFactory.R(PvpResourcesWidget.G, "crystals", true, null, null, 12, var22Fixall, null);
        3368325449031396923L ^ var20;
        4656836810512005844L ^ var20;
        PvpResourcesWidget.x = SettingFactory.R(PvpResourcesWidget.G, "gapples", true, null, null, 12, var22Fixall, null);
        3047014664332357274L ^ var20;
        4656836810512005844L ^ var20;
        PvpResourcesWidget.K = SettingFactory.R(PvpResourcesWidget.G, "crapples", false, null, null, 12, var22Fixall, null);
        6249311899680255761L ^ var20;
        4656836810512005844L ^ var20;
        PvpResourcesWidget.m = SettingFactory.R(PvpResourcesWidget.G, "fireworks", true, null, null, 12, var22Fixall, null);
        963270563552399997L ^ var20;
        4656836810512005844L ^ var20;
        PvpResourcesWidget.P = SettingFactory.R(PvpResourcesWidget.G, "xp", true, null, null, 12, var22Fixall, null);
        663497019030764475L ^ var20;
        4656836810512005844L ^ var20;
        PvpResourcesWidget.U = SettingFactory.R(PvpResourcesWidget.G, "obby", false, null, null, 12, var22Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x41F5;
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
                throw new RuntimeException("su/catlean/PvpResourcesWidget", exception);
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
            PvpResourcesWidget.i[n11] = PvpResourcesWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PvpResourcesWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PvpResourcesWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x334D;
        if (p[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = n[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])t.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    t.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PvpResourcesWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PvpResourcesWidget.p[n11] = n12;
        }
        return p[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PvpResourcesWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/PvpResourcesWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PvpResourcesWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PvpResourcesWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

