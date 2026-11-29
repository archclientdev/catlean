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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import su.catlean.CatLeanKt;
import su.catlean.DynamicTextures;
import su.catlean.ReflectionUtil27;
import su.catlean.IPCUser;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil78;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;

public final class WatermarkWidget
extends WidgetBase {
    @NotNull
    public static final WatermarkWidget B;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;

    private WatermarkWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7A54C48B3CB8L;
        long cfr_ignored_0 = 0x6CF8DF18BB405A41L ^ l10;
        super("watermark-widget", l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block21: {
            block19: {
                block18: {
                    block17: {
                        EnumHolder135 = a;
                        Proxy = EnumHolder135 ^ 84653731035517L;
                        var4_3 = (int)(Proxy >>> 32);
                        var5_4 = (int)(Proxy << 32 >>> 40);
                        var6_5 = (int)(Proxy << 56 >>> 56);
                        var7_6 = EnumHolder135 ^ 40368169918069L;
                        var9_7 = EnumHolder135 ^ 47036540829465L;
                        var11_8 = EnumHolder135 ^ 31522819795236L;
                        var13_9 = EnumHolder135 ^ 74152426005948L;
                        var15_10 = EnumHolder135 ^ 38986596575307L;
                        var17_11 = EnumHolder135 ^ 9805302227552L;
                        var19_12 = EnumHolder135 ^ 56502229294519L;
                        var21_13 = EnumHolder135 ^ 67073971806528L;
                        ShaderManager = EnumHolder135 ^ 132340480692430L;
                        var23_14 = (int)(ShaderManager >>> 32);
                        var24_15 = (int)(ShaderManager << 32 >>> 48);
                        var25_16 = (int)(ShaderManager << 48 >>> 48);
                        var26_17 = EnumHolder135 ^ 62211172041656L;
                        var28_18 = EnumHolder135 ^ 9647929297545L;
                        var30_19 = EnumHolder135 ^ 9824769933594L;
                        Internal36 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                        Intrinsics.checkNotNullParameter(context, (String)WatermarkWidget.b("m", (int)7633, (long)(7753302517460009289L ^ a)));
                        var33_20 = " " + Formatting.GRAY + "v" + CatLeanKt.I().getMetadata().getVersion();
                        var34_21 = Mc.f(var13_9).getGameProfile().name();
                        var32_22 = Internal36;
                        try {
                            try {
                                try {
                                    if (var32_22 != null) break block17;
                                    ReflectionUtil156 /* !! */  = Mc.Y(var15_10).getServerInfo();
                                    if (ReflectionUtil156 /* !! */  == null) break block17;
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil156 /* !! */  = ReflectionUtil156 /* !! */ .address;
                                if (ReflectionUtil156 /* !! */  != null) break block18;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                    }
                    ReflectionUtil156 /* !! */  = WatermarkWidget.b("m", (int)30965, (long)(3286005391076615265L ^ a));
                }
                var35_23 /* !! */  = ReflectionUtil156 /* !! */ ;
                var36_24 = ReflectionUtil61.D(var17_11).e(var28_18, (String)WatermarkWidget.b("m", (int)8091, (long)(9087337708845335308L ^ a)) + var33_20);
                RenderUtil08 = ReflectionUtil61.D(var17_11);
                Intrinsics.checkNotNull(var34_21);
                var37_25 = RenderUtil08.e(var28_18, var34_21);
                var38_26 = ReflectionUtil61.D(var17_11).e(var28_18, (String)var35_23 /* !! */ );
                var39_27 = this.Q(var9_7);
                try {
                    block20: {
                        try {
                            try {
                                ItemUtil10 = this;
                                v10 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v10, (String)WatermarkWidget.b("m", (int)24306, (long)(7454412979086541412L ^ a)));
                                WidgetBase.x(ItemUtil10, v10, var39_27 + 30.0f, var30_19, this.b(var7_6), var36_24 + 10.0f, 13.0f, 0.0f, false, (int)WatermarkWidget.d("j", (int)30688, (long)(7109340652089966517L ^ a)), null);
                                v11 = this;
                                v12 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v12, (String)WatermarkWidget.b("m", (int)24306, (long)(7454412979086541412L ^ a)));
                                WidgetBase.x(v11, v12, var39_27 + 30.0f, var30_19, this.b(var7_6) + 14.0f, var37_25 + 6.0f, 13.0f, 0.0f, false, (int)WatermarkWidget.d("j", (int)1223, (long)(3700052388217785489L ^ a)), null);
                                v13 = this;
                                v14 = context.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(v14, (String)WatermarkWidget.b("m", (int)24306, (long)(7454412979086541412L ^ a)));
                                WidgetBase.x(v13, v14, var39_27 + 31.0f + var37_25 + 6.0f, var30_19, this.b(var7_6) + 14.0f, var38_26 + 7.0f, 13.0f, 0.0f, false, (int)WatermarkWidget.d("j", (int)1223, (long)(3700052388217785489L ^ a)), null);
                                this.Y(context, var33_20, var4_3, var5_4, var39_27 + 33.0f + ReflectionUtil61.R(var19_12).e(var28_18, (String)WatermarkWidget.b("m", (int)15472, (long)(905789279339880684L ^ a))), this.b(var7_6) + 1.0f, ColorPalette.I.M(), (byte)var6_5);
                                this.Y(context, var34_21, var4_3, var5_4, var39_27 + 33.0f, this.b(var7_6) + 15.0f, ColorPalette.I.M(), (byte)var6_5);
                                if (a > 0L) {
                                    v15 = this;
                                    v16 = context;
                                    if (var32_22 != null) break block19;
                                    v15.Y(v16, (String)var35_23 /* !! */ , var4_3, var5_4, var39_27 + 40.5f + var37_25, this.b(var7_6) + 15.0f, ColorPalette.I.M(), (byte)var6_5);
                                }
                                if (Intrinsics.areEqual(ReflectionUtil27.P.A(), ReflectionUtil27.P.C())) break block20;
                            }
                            catch (NumberFormatException v17) {
                                throw new NumberFormatException();
                            }
                            v18 = this.b(var7_6) - 1.0f;
                            v19 = Color.WHITE;
                            Intrinsics.checkNotNullExpressionValue(v19, (String)WatermarkWidget.b("m", (int)4650, (long)(1501475018355740344L ^ a)));
                            su.catlean.ReflectionUtil78.N(var39_27 + 1.0f, v18, 27.0f, var21_13, 27.0f, 3.0f, WatermarkWidget.0f, 0.0f, 1.0f, v19, ColorPalette.I.r(), context.getMatrices(), DynamicTextures.P.y(var23_14, var24_15, IPCUser.N(ReflectionUtil27.P.A(), 0, true, 1, null, var26_17), var25_16));
                            if (a >= 0L) {
                                if (var32_22 == null) break block21;
                            }
                            ** GOTO lbl118
                        }
                        catch (NumberFormatException v20) {
                            throw new NumberFormatException();
                        }
                    }
                    v15 = this;
                    v16 = context;
                }
                catch (NumberFormatException v21) {
                    throw new NumberFormatException();
                }
            }
            v15.x(v16, var39_27, var11_8);
        }
        try {
            this.Z(var36_24 + 40.0f, 28.0f);
lbl118:
            // WatermarkWidget sources

            if (a > 0L && ReflectionInterop.a("A", (long)-1845971560151129333L, (long)a) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-1864037847978951266L, (long)a);
            }
        }
        catch (NumberFormatException v22) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void O(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x53B915B751E8L;
        long l12 = l10 ^ 0x5DC86B947084L;
        long l13 = l10 ^ 0x446C9494922AL;
        long l14 = l10 ^ 0x1EF684FE56F9L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)WatermarkWidget.b("m", (int)21196, (long)(0x17FCE04251F901CEL ^ a10))));
        ReflectionUtil61.R(l13).J(context, (String)((Object)WatermarkWidget.b("m", (int)0, (long)(0x6FFADBE0FBEC5306L ^ a10))), this.Q(l12) + 33.0f, this.b(l11) + 0.5f, (int)WatermarkWidget.d("j", (int)27263, (long)(0x6F58CC0FB21E2DB2L ^ a10)), l14);
    }

    private final void x(DrawContext drawContext, float f10, long l10) {
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0x7B542060EBF4L;
        long l13 = l11 ^ 0x1C92270F903DL;
        long l14 = l11 ^ 0x2CDAB75A6DC2L;
        drawContext.getMatrices().pushMatrix();
        Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)WatermarkWidget.b("m", (int)18175, (long)(0xDD029CF4F822FEDL ^ l10))));
        Matrix3x2f matrix3x2f = (Matrix3x2f)matrix3x2fStack;
        ClientPlayerEntity clientPlayerEntity = Mc.f(l13);
        Intrinsics.checkNotNull(clientPlayerEntity, (String)((Object)WatermarkWidget.b("m", (int)4189, (long)(0x5F36D9AD3E9BF945L ^ l10))));
        Identifier identifier = ((AbstractClientPlayerEntity)clientPlayerEntity).getSkin().body().texturePath();
        Intrinsics.checkNotNullExpressionValue(identifier, (String)((Object)WatermarkWidget.b("m", (int)20699, (long)(0x44DFD371DA2B9C4L ^ l10))));
        float f11 = this.b(l12) + 1.0f;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)WatermarkWidget.b("m", (int)4507, (long)(0x34B861375F74788AL ^ l10))));
        RenderUtil.M(RenderUtil.E, matrix3x2f, identifier, f10 + 3.0f, f11, 24.0f, 24.0f, color, null, null, null, 0.125f, 0.125f, 0.25f, l14, 0.25f, false, (int)WatermarkWidget.d("j", (int)22653, (long)(0x14D6447CFEC2A5ABL ^ l10)), null);
        Matrix3x2fStack matrix3x2fStack2 = drawContext.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)WatermarkWidget.b("m", (int)24306, (long)(0x67733AF9298EB7E5L ^ l10))));
        Matrix3x2f matrix3x2f2 = (Matrix3x2f)matrix3x2fStack2;
        ClientPlayerEntity clientPlayerEntity2 = Mc.f(l13);
        Intrinsics.checkNotNull(clientPlayerEntity2, (String)((Object)WatermarkWidget.b("m", (int)13229, (long)(0x43137E1700495AB1L ^ l10))));
        Identifier identifier2 = ((AbstractClientPlayerEntity)clientPlayerEntity2).getSkin().body().texturePath();
        Intrinsics.checkNotNullExpressionValue(identifier2, (String)((Object)WatermarkWidget.b("m", (int)25399, (long)(0x12BAE8B1FADA8A2CL ^ l10))));
        float f12 = this.b(l12) - 1.0f;
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)WatermarkWidget.b("m", (int)4650, (long)(0x14D61070263AFB39L ^ l10))));
        RenderUtil.M(RenderUtil.E, matrix3x2f2, identifier2, f10 + 1.0f, f12, 28.0f, 28.0f, color2, null, null, null, 0.625f, 0.125f, 0.75f, l14, 0.25f, false, (int)WatermarkWidget.d("j", (int)20646, (long)(0xE616A1D0004AD73L ^ l10)), null);
        drawContext.getMatrices().popMatrix();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WatermarkWidget.c = KeyCombiner.a(6971865196291739211L, 1968847121863035196L, MethodHandles.lookup().lookupClass()).a(101157216307756L);
                        var20 = WatermarkWidget.c ^ 30774632896755L;
                        var22Fixall = var20 ^ 108121894951015L;
                        WatermarkWidget.i = new HashMap<K, V>(13);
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
                        var18_4 = new String[15];
                        var16_5 = 0;
                        var15_6 = "\u00bdD\u00b4\u00c4\u00a3\u00bf9\u0088\u00f2\u0082h:\u00e30\u00de\u00f2Q\u00b5\u0014\u001bZ%\u00a5PGw\u00b5\u001a\u00df\u0096X\u00f1*\u00e8\u00fd{Ac8/\u0010\u00cc\u0084\u00a4\u00b0\u00df\u00b3\u00e9\u00a2\u0019D\u00c3\u00a1\u00bb\u00f1\u00e7\u0007\u0010wFV\u00a2\u0090vv\u00d1\u00dd\u0018g\u0016W\u00caT\u00c8\u0088\u0087\u0095/\u00cd\u0005\u00ab\u00e6Zx\u0099\u00c7W\u00c7H\u00ebL\u00aeD\u00d5\u00eb\u0002\u0015%\u00d4\n(\u0016T\u00dc\u00c2\u00e3\u00ad\u00aau\u00d3\u00dc\u009f\u0093<$\u0085\u00d6G\u0013+\u00ea\u00ba%\u00aa\u00efE\u00bf\u0019\b\u0001$\u001c\u001a\u00dfy\u00bc\u00dc\u00d9!*\u00ec\u00de\u00d9,\u001b\r\u00edS\u0000'a_2\u00c9\u009eF\u00bb\u0095o!\u0088r\u00b8Es\u0018m\u0090\u0082\u00a4cYIK\u0018<4\u00dd\u001a\u00a2\u0095\u00a9\u00a8\u00e0 \u00f9#\u00e1m\u00fc\u001a\u00dc\u0007\u00cb\u00cf\u00f4\f!\u00e5Y^\u00b5\u00a6\u0012\u00f2\u00a6\u0097\u00d5\u00f8t\u00c1(\u0090\u0093\u00ad\u0005\u00b55\u009f@~\u001e\u00a4\u00bc\u0095\u00dc0\u00a9lb\u00f4\u00bc\u00d1_\u00a8kJ\u00f2\u00bbHYI\u00e7h\u00b7z\u0092\u00e0\u00f5f\u0092\u0000\u0010\u00bd\u00e9\u00d4\u009e\u0019\u00ee\u00c6\u00c8[?\u007f\b#G\u00c9\u00aa\u0010? P6\u0093r\u0091\u0099sK?*\u001eh\u00f4\u00fb\u0080\u0091\t\u0093\u00f7Z\u00b8\u0088@\u0014{q\u00dd\u00e9:\u00d1\u00af\u008e\u0090|\u00df?|\u00020k\u0010\u00c6\u008bk\u00a3\u00a4\u00e2+\u00bb\u0087W_\u009c`\u00c3O\u00d7\u00fdi\u008b\u00041\u00f9\u008c\u00fc\u00fe\u00e2\u00e5=\u00e1\u0015\u0007\u009dm\u00d9\u0018\u00b1\u00bc\u00fcA\u00acx?\u0010\u00c8\u00ce`\u00ee\u00b7Pd\u00ac\u00c1n\u00c1\u009c\u00cd,\u001az\u0097\u00bd%S0\u00e9\u00f2\u00c58\u001d\u0019\u00a6\u0092_S\u00c5\u0007\u009b-\u0001\u0007\u0096s\u00b20\u00bd\u00e2K\u0096x\u00ddT\u00c7\u0003Z\u0082H\u008d\u001erNK\u00dc\u0018\u00a0\u00f2>\u00fc]\u00b7F\u00d6Z\u00c9F\u009e!m.\u00cbh\u00e7\u00a3k\u00f8\u0081\u0099\u0003 vT\u0096\u0093\u0082qK\u00ad\u00ad\u008f\u0080\u0002\u0085\u0093rn%\u00ce\u00a0\u00be\u009f\u00d7\u0012]}\u00be\u00c2p\u00b19\u008e( \u00e5\u00d7\u00aeu2\u00ce\u0011[\u00f2`\u00cb\u00e0\u00f45\u008f\u0015\u008b\u00db\u00cb\u00c9.p\u00b6XK\u00a0\u0094\u0083\t\u00a47\u00b1(\u00c3\u00bb\u00e5_\u00f6\u00e3\u009d\u00c2\u0092(/\u00b7\u001a\u0016\u000ex\u00dd\u009e[\u00f0\u000fi\u00eb\u00e6M\u0018Rb\u00cf\u00a5\u00a2(>\u00f5\u00fe&\u00b3\u00e2\u00e7\u00be\u0010<\u0003y\u0088\u00be\u0016\u0094\u00966\u00beQH\u00d7\u0083\u0000\u00fa";
                        var17_7 = "\u00bdD\u00b4\u00c4\u00a3\u00bf9\u0088\u00f2\u0082h:\u00e30\u00de\u00f2Q\u00b5\u0014\u001bZ%\u00a5PGw\u00b5\u001a\u00df\u0096X\u00f1*\u00e8\u00fd{Ac8/\u0010\u00cc\u0084\u00a4\u00b0\u00df\u00b3\u00e9\u00a2\u0019D\u00c3\u00a1\u00bb\u00f1\u00e7\u0007\u0010wFV\u00a2\u0090vv\u00d1\u00dd\u0018g\u0016W\u00caT\u00c8\u0088\u0087\u0095/\u00cd\u0005\u00ab\u00e6Zx\u0099\u00c7W\u00c7H\u00ebL\u00aeD\u00d5\u00eb\u0002\u0015%\u00d4\n(\u0016T\u00dc\u00c2\u00e3\u00ad\u00aau\u00d3\u00dc\u009f\u0093<$\u0085\u00d6G\u0013+\u00ea\u00ba%\u00aa\u00efE\u00bf\u0019\b\u0001$\u001c\u001a\u00dfy\u00bc\u00dc\u00d9!*\u00ec\u00de\u00d9,\u001b\r\u00edS\u0000'a_2\u00c9\u009eF\u00bb\u0095o!\u0088r\u00b8Es\u0018m\u0090\u0082\u00a4cYIK\u0018<4\u00dd\u001a\u00a2\u0095\u00a9\u00a8\u00e0 \u00f9#\u00e1m\u00fc\u001a\u00dc\u0007\u00cb\u00cf\u00f4\f!\u00e5Y^\u00b5\u00a6\u0012\u00f2\u00a6\u0097\u00d5\u00f8t\u00c1(\u0090\u0093\u00ad\u0005\u00b55\u009f@~\u001e\u00a4\u00bc\u0095\u00dc0\u00a9lb\u00f4\u00bc\u00d1_\u00a8kJ\u00f2\u00bbHYI\u00e7h\u00b7z\u0092\u00e0\u00f5f\u0092\u0000\u0010\u00bd\u00e9\u00d4\u009e\u0019\u00ee\u00c6\u00c8[?\u007f\b#G\u00c9\u00aa\u0010? P6\u0093r\u0091\u0099sK?*\u001eh\u00f4\u00fb\u0080\u0091\t\u0093\u00f7Z\u00b8\u0088@\u0014{q\u00dd\u00e9:\u00d1\u00af\u008e\u0090|\u00df?|\u00020k\u0010\u00c6\u008bk\u00a3\u00a4\u00e2+\u00bb\u0087W_\u009c`\u00c3O\u00d7\u00fdi\u008b\u00041\u00f9\u008c\u00fc\u00fe\u00e2\u00e5=\u00e1\u0015\u0007\u009dm\u00d9\u0018\u00b1\u00bc\u00fcA\u00acx?\u0010\u00c8\u00ce`\u00ee\u00b7Pd\u00ac\u00c1n\u00c1\u009c\u00cd,\u001az\u0097\u00bd%S0\u00e9\u00f2\u00c58\u001d\u0019\u00a6\u0092_S\u00c5\u0007\u009b-\u0001\u0007\u0096s\u00b20\u00bd\u00e2K\u0096x\u00ddT\u00c7\u0003Z\u0082H\u008d\u001erNK\u00dc\u0018\u00a0\u00f2>\u00fc]\u00b7F\u00d6Z\u00c9F\u009e!m.\u00cbh\u00e7\u00a3k\u00f8\u0081\u0099\u0003 vT\u0096\u0093\u0082qK\u00ad\u00ad\u008f\u0080\u0002\u0085\u0093rn%\u00ce\u00a0\u00be\u009f\u00d7\u0012]}\u00be\u00c2p\u00b19\u008e( \u00e5\u00d7\u00aeu2\u00ce\u0011[\u00f2`\u00cb\u00e0\u00f45\u008f\u0015\u008b\u00db\u00cb\u00c9.p\u00b6XK\u00a0\u0094\u0083\t\u00a47\u00b1(\u00c3\u00bb\u00e5_\u00f6\u00e3\u009d\u00c2\u0092(/\u00b7\u001a\u0016\u000ex\u00dd\u009e[\u00f0\u000fi\u00eb\u00e6M\u0018Rb\u00cf\u00a5\u00a2(>\u00f5\u00fe&\u00b3\u00e2\u00e7\u00be\u0010<\u0003y\u0088\u00be\u0016\u0094\u00966\u00beQH\u00d7\u0083\u0000\u00fa".length();
                        var14_8 = 40;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = WatermarkWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = ",\u0013\u00e7\u00c44YJ\u00ae\u0086\u0014\u00d9_t\u00c9\t~$8\u0089\u001c\\\u00d5AF\u0010\u00c9m\u0090\u0015t~r\u001b\u0012BTx_\ReFiller\u0086";
                            var17_7 = ",\u0013\u00e7\u00c44YJ\u00ae\u0086\u0014\u00d9_t\u00c9\t~$8\u0089\u001c\\\u00d5AF\u0010\u00c9m\u0090\u0015t~r\u001b\u0012BTx_\ReFiller\u0086".length();
                            var14_8 = 24;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = WatermarkWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                WatermarkWidget.d = var18_4;
                WatermarkWidget.e = new String[15];
                WatermarkWidget.n = new HashMap<K, V>(13);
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
                var6_13 = new long[5];
                var3_14 = 0;
                var4_15 = "\u00c6di\u00ee\u0098\u00d2\u0090\u00cbT\u00a6\u007f\u00ebl\u00f3\u0085\u00d94\u00b3\u00b67\u00c6\u00eb\u00b9\u00c9";
                var5_16 = "\u00c6di\u00ee\u0098\u00d2\u0090\u00cbT\u00a6\u007f\u00ebl\u00f3\u0085\u00d94\u00b3\u00b67\u00c6\u00eb\u00b9\u00c9".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl80:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "S{\u00f0H\u0086~v\u00f1\u00c6|\u0096\u00d5\n\u00a7\u000f\u00aa";
                    var5_16 = "S{\u00f0H\u0086~v\u00f1\u00c6|\u0096\u00d5\n\u00a7\u000f\u00aa".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl106:
                // 1 sources

                ** continue;
            }
        }
        WatermarkWidget.j = var6_13;
        WatermarkWidget.m = new Integer[5];
        WatermarkWidget.B = new WatermarkWidget(var22Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7B28;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WatermarkWidget", exception);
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
            WatermarkWidget.e[n11] = WatermarkWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WatermarkWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WatermarkWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6FE2;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/WatermarkWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WatermarkWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WatermarkWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/WatermarkWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WatermarkWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WatermarkWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

