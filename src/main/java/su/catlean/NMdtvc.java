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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.ClickGuiState;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.ColorPalette;

public final class NMdtvc {
    private float o;
    private float h;
    private float l;
    private float Y;
    @NotNull
    private String K;
    @NotNull
    private Function0 F;
    private final int c;
    @NotNull
    private final Color z;
    @NotNull
    private final Color D;
    private final float S;
    private final float i;
    @NotNull
    private final ClickGuiState O;
    private static String p;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map j;
    private static final long k;

    public NMdtvc(float x10, long a10, float y10, float width, float height, @NotNull String label, @NotNull Function0 clickActionX, int id2, @NotNull Color fill, @NotNull Color outline, float outlineWidth, float radius) {
        long l10 = (a10 = a ^ a10) ^ 0xED8F0DCA17AL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(label, (String)((Object)NMdtvc.a("u", (int)17533, (long)(0x472B3CA924598B03L ^ a10))));
        Intrinsics.checkNotNullParameter(clickActionX, (String)((Object)NMdtvc.a("u", (int)3900, (long)(0x1CF1323FE054C041L ^ a10))));
        Intrinsics.checkNotNullParameter(fill, (String)((Object)NMdtvc.a("u", (int)1990, (long)(0x513C13B92C1CC8BCL ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)-8349990232661588566L, (long)a10);
        Intrinsics.checkNotNullParameter(outline, (String)((Object)NMdtvc.a("u", (int)9329, (long)(0x59C5F3972A7B6B00L ^ a10))));
        CallSite callSite2 = callSite;
        this.o = x10;
        this.h = y10;
        this.l = width;
        this.Y = height;
        this.K = label;
        this.F = clickActionX;
        this.c = id2;
        this.z = fill;
        this.D = outline;
        this.S = outlineWidth;
        this.i = radius;
        this.O = new ClickGuiState(Easing.OUT_QUINT, k, (short)n10, (short)n11, n12);
        if (ReflectionInterop.a("A", (long)-8355400030650267295L, (long)a10) == null) {
            ReflectionInterop.a("A", "NMdtvc", (long)-8323134002488461763L, (long)a10);
        }
    }

    public /* synthetic */ f9(float f10, float f11, float f12, long l10, float f13, String string, Function0 function0, int n10, Color color, Color color2, float f14, float f15, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x375EE19A6A34L;
        if ((n11 & NMdtvc.b("v", (int)23198, (long)(0x3226F744D719CF12L ^ l10))) != 0) {
            n10 = 0;
        }
        if ((n11 & NMdtvc.b("v", (int)32567, (long)(0x6A520B191FE8EABEL ^ l10))) != 0) {
            color = ColorPalette.I.F();
        }
        if ((n11 & NMdtvc.b("v", (int)27159, (long)(0x7EF0C1BE9BF17F9AL ^ l10))) != 0) {
            Color color3 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color3, (String)((Object)NMdtvc.a("u", (int)2295, (long)(0x2CB9CA272E73884BL ^ l10))));
            color2 = color3;
        }
        if ((n11 & NMdtvc.b("v", (int)25137, (long)(0x261ACABF19BBF7B9L ^ l10))) != 0) {
            f14 = WatermarkWidget.0f;
        }
        if ((n11 & NMdtvc.b("v", (int)9765, (long)(0x3E6D56331DD0B3AAL ^ l10))) != 0) {
            f15 = 3.0f;
        }
        this(f10, l11, f11, f12, f13, string, function0, n10, color, color2, f14, f15);
    }

    public final float a() {
        return this.o;
    }

    public final void H(float f10) {
        this.o = f10;
    }

    public final float R() {
        return this.h;
    }

    public final void I(float f10) {
        this.h = f10;
    }

    public final float z() {
        return this.l;
    }

    public final void B(float f10) {
        this.l = f10;
    }

    public final float O() {
        return this.Y;
    }

    public final void P(float f10) {
        this.Y = f10;
    }

    @NotNull
    public final Function0 E() {
        return this.F;
    }

    public final void j(long a10, @NotNull Function0 function0) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(function0, (String)((Object)NMdtvc.a("u", (int)25146, (long)(0x2293E7C1C1356248L ^ a10))));
        this.F = function0;
    }

    public final int D() {
        return this.c;
    }

    @NotNull
    public final Color G() {
        return this.z;
    }

    @NotNull
    public final Color k() {
        return this.D;
    }

    public final float q() {
        return this.i;
    }

    public final void l(float posX, int a10, float posY, float mouseX, long a11, float mouseY, @NotNull DrawContext context) {
        float f10;
        ClickGuiState aa2;
        CallSite callSite;
        long l10;
        long l11;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        long l12;
        long l13;
        block17: {
            float f11;
            block18: {
                block19: {
                    block15: {
                        block16: {
                            long l14 = l13 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
                            l12 = l14 ^ 0x7A0F252CFC6AL;
                            long l15 = l14 ^ 0x78339892777L;
                            n15 = (int)(l15 >>> 32);
                            n14 = (int)(l15 << 32 >>> 48);
                            n13 = (int)(l15 << 48 >>> 48);
                            long l16 = l14 ^ 0x61C2426834EAL;
                            n12 = (int)(l16 >>> 32);
                            n11 = (int)(l16 << 32 >>> 48);
                            n10 = (int)(l16 << 48 >>> 48);
                            l11 = l14 ^ 0x38C4E07B4D07L;
                            l10 = l14 ^ 0x509999D564CL;
                            CallSite callSite2 = ReflectionInterop.a("A", (long)8817390649741767657L, (long)l13);
                            Intrinsics.checkNotNullParameter(context, (String)((Object)NMdtvc.a("u", (int)19530, (long)(0x696467CC07DA7571L ^ l13))));
                            callSite = callSite2;
                            try {
                                float f12 = posX - -1.0f;
                                f11 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                                if (callSite != null) break block15;
                                if (f11 != false) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f11 = 1.0f;
                            break block15;
                        }
                        f11 = 0.0f;
                    }
                    try {
                        try {
                            if (a10 >= 0) {
                                if (f11 != false) break block17;
                                float f13 = posY - -1.0f;
                                f11 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                            }
                            if (callSite != null) break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (f11 != false) break block19;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f11 = 1.0f;
                    break block18;
                }
                f11 = 0.0f;
            }
            try {
                if (f11 == false) {
                    this.o = posX;
                    this.h = posY;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            aa2 = this.O;
            f10 = this.f(l10, mouseX, mouseY) ? 1.0f : 0.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            aa2.j(f10, l12);
            Matrix3x2fStack matrix3x2fStack = context.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)NMdtvc.a("u", (int)7387, (long)(0x27410927975325E3L ^ l13))));
            ReflectionUtil02.M(matrix3x2fStack, this.o, this.h, this.l, this.Y, this.i, n12, this.S, 0.25f + this.O.a() / 3.0f, (char)n11, 1.0f, this.z, this.D, 0.0f, 0.0f, (short)n10, 0.0f, (int)NMdtvc.b("v", (int)27748, (long)(0x7FA2B54A5CF2C06AL ^ l13)), null);
            LambdaFn10 fc2 = ReflectionUtil61.H(n15, n14, (char)n13);
            float f14 = this.o + this.l / WatermarkWidget.0f;
            float f15 = this.h + this.Y / WatermarkWidget.0f;
            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color, (String)((Object)NMdtvc.a("u", (int)19765, (long)(0x598B970A1E4D740AL ^ l13))));
            fc2.R(context, this.K, f14, f15, l11, color);
            if (a11 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)8841584784029628680L, (long)l13);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public final void k(float mouseX, float mouseY, long a10) {
        block4: {
            long l10 = (a10 = a ^ a10) ^ 0x584771E59265L;
            CallSite callSite = ReflectionInterop.a("A", (long)-4722878140134869056L, (long)a10);
            try {
                NMdtvc f92;
                try {
                    f92 = this;
                    if (callSite != null || !f92.f(l10, mouseX, mouseY)) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f92 = this.F.invoke();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean f(long var1Fixall, float var3_2, float var4_3) {
        block27: {
            block28: {
                block25: {
                    block24: {
                        block26: {
                            block23: {
                                block21: {
                                    block20: {
                                        block22: {
                                            block19: {
                                                var1Fixall = NMdtvc.a ^ var1Fixall;
                                                var6_4 = this.o;
                                                var5_5 = ReflectionInterop.a("A", (long)-8509883149995114414L, (long)var1Fixall);
                                                try {
                                                    try {
                                                        cfr_temp_0 = var3_2 - (this.o + this.l);
                                                        EnumHolder135 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                        if (var5_5 != null) break block19;
                                                        if (EnumHolder135 > 0) break block20;
                                                    }
                                                    catch (NumberFormatException Proxy) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder135 = var6_4 == var3_2 ? 0 : (var6_4 < var3_2 ? -1 : 1);
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var5_5 != null) break block21;
                                                    if (EnumHolder135 > 0) break block22;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder135 = (float)true;
                                                break block21;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        EnumHolder135 = (float)false;
                                        break block21;
                                    }
                                    EnumHolder135 = (float)false;
                                }
                                if (EnumHolder135 == false) break block28;
                                var6_4 = this.h;
                                try {
                                    try {
                                        cfr_tempFixall = var4_3 - (this.h + this.Y);
                                        EnumHolder136 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                        EnumHolder137 = var5_5;
                                        if (var1Fixall >= 0L) {
                                            if (EnumHolder137 != null) break block23;
                                            if (EnumHolder136 > 0) break block24;
                                        }
                                        ** GOTO lbl69
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = var6_4 == var4_3 ? 0 : (var6_4 < var4_3 ? -1 : 1);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var5_5;
lbl69:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 != null) break block25;
                                    if (EnumHolder136 > 0) break block26;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder136 = 1;
                                break block25;
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                        }
                        EnumHolder136 = 0;
                        break block25;
                    }
                    EnumHolder136 = 0;
                }
                try {
                    if (var1Fixall < 0L) break block27;
                    if (EnumHolder136 == 0) break block28;
                    EnumHolder136 = 1;
                    break block27;
                }
                catch (NumberFormatException v11) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder136 = 0;
        }
        return (boolean)EnumHolder136;
    }

    public static void H(String string) {
        p = string;
    }

    public static String f() {
        return p;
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
                            NMdtvc.a = KeyCombiner.a(8991084296695999351L, 5867912193592138625L, MethodHandles.lookup().lookupClass()).a(613005284954L);
                            var25 = NMdtvc.a ^ 96355001881729L;
                            NMdtvc.e = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)8130189911052044951L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[9];
                            var21_4 = 0;
                            var20_5 = "\u00d1n\u00a7AX\u00ce5\u00073\u00aa\u00de\u00ea1{\u00e5-\u0010V]9\u00fe\u00b1*\u009e\n\u0015C\u0015\u00b0\u00ef)=\u00cd #\u000b\u00ca9\u00ad\u00d4\u001f\u00c0IG\u0019\u00c8\u00cf\u00ec\u0089\u0096\u00be\u0099\t\u0094\u001c@\u0096\u0088\u009e\u00bd\u00a0\u00d0\u00d6Q\u00c5\u00a7\u0010:\u00ef\u0005\u0091\u000ej\u00e5K\u00dd\u00cc\u00cf1\u0081\\\u00d9,\u0018\u00df\u001c\u00c9\u00eb\u000f\u00e8j\u0087E\u0017n\u009e\u00d7\u00fd\u0098\u00a6i\u00caU\u0096\u0011.\u0017\u00aa\u0010\u00f2;\u0081a\u0018h\u00b7\t\u0017\u00db+\u0001\u00b0\u00cfM\u0092\u001010\u00ae\u00db\u00a3\u00ee\u00a7\u0003\u008b\u00a0\u000ekiO\u0014\u00f2";
                            var22_6 = "\u00d1n\u00a7AX\u00ce5\u00073\u00aa\u00de\u00ea1{\u00e5-\u0010V]9\u00fe\u00b1*\u009e\n\u0015C\u0015\u00b0\u00ef)=\u00cd #\u000b\u00ca9\u00ad\u00d4\u001f\u00c0IG\u0019\u00c8\u00cf\u00ec\u0089\u0096\u00be\u0099\t\u0094\u001c@\u0096\u0088\u009e\u00bd\u00a0\u00d0\u00d6Q\u00c5\u00a7\u0010:\u00ef\u0005\u0091\u000ej\u00e5K\u00dd\u00cc\u00cf1\u0081\\\u00d9,\u0018\u00df\u001c\u00c9\u00eb\u000f\u00e8j\u0087E\u0017n\u009e\u00d7\u00fd\u0098\u00a6i\u00caU\u0096\u0011.\u0017\u00aa\u0010\u00f2;\u0081a\u0018h\u00b7\t\u0017\u00db+\u0001\u00b0\u00cfM\u0092\u001010\u00ae\u00db\u00a3\u00ee\u00a7\u0003\u008b\u00a0\u000ekiO\u0014\u00f2".length();
                            var19_7 = 16;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = NMdtvc.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u001c\u00cb]a\u00c2q2\u0001O\u00dd\u0084\u00f0\u0005\u001e\u00c0\u00ce\u0010\u008f=\u001a}\u0091/\u00f6\u0088:\u00b2I\u00c5\u0011\u00afj3";
                                var22_6 = "\u001c\u00cb]a\u00c2q2\u0001O\u00dd\u0084\u00f0\u0005\u001e\u00c0\u00ce\u0010\u008f=\u001a}\u0091/\u00f6\u0088:\u00b2I\u00c5\u0011\u00afj3".length();
                                var19_7 = 16;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = NMdtvc.a(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                        switch (EnumHolder136) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl52:
                            // 1 sources

                            ** continue;
                        }
                    }
                    NMdtvc.b = var23_3;
                    NMdtvc.d = new String[9];
                    NMdtvc.j = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[6];
                    var8_13 = 0;
                    var9_14 = "\u00b1k\u00b1\u00cbw\u00ba\u00f6S\u00c9n\u00f3\u00e6F\u001c^\u00a6x\u0018\u0092\u0096\u0081\u00b9\u0090\u0014!\u0094ho!\u00a3\u00f0\u00ec";
                    var10_15 = "\u00b1k\u00b1\u00cbw\u00ba\u00f6S\u00c9n\u00f3\u00e6F\u001c^\u00a6x\u0018\u0092\u0096\u0081\u00b9\u0090\u0014!\u0094ho!\u00a3\u00f0\u00ec".length();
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
lbl79:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "F\u00c6,\u00e4m\u0004\u00f4\u00f0\u00dc\u00d5\u0015#N\u009f{$";
                        var10_15 = "F\u00c6,\u00e4m\u0004\u00f4\u00f0\u00dc\u00d5\u0015#N\u009f{$".length();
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
lbl92:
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
lbl105:
                    // 1 sources

                    ** continue;
                }
            }
            NMdtvc.f = var11_12;
            NMdtvc.g = new Integer[6];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl119:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 4544734132870677486L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        NMdtvc.k = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x42A5;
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
                throw new RuntimeException("su/catlean/NMdtvc", exception);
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
            NMdtvc.d[n11] = NMdtvc.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NMdtvc.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NMdtvc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5793;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NMdtvc", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NMdtvc.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = NMdtvc.b(n10, l10);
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
            throw new RuntimeException("su/catlean/NMdtvc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NMdtvc.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NMdtvc.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

