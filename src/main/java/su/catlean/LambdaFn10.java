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

import ReflectionUtil82.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import ReflectionUtil82.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import ReflectionUtil82.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.IndyBootstrap;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorUtil;

public final class LambdaFn10
implements Closeable {
    @NotNull
    private Font d;
    @NotNull
    private Font T;
    private final float z;
    @NotNull
    private final Object2ObjectOpenHashMap y;
    @NotNull
    private final Object2ObjectOpenHashMap o;
    @NotNull
    private final ObjectArrayList V;
    @NotNull
    private final Char2ObjectArrayMap X;
    private int W;
    private float b;
    private static ModuleBase[] g;
    private static final long a;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map j;

    public LambdaFn10(@NotNull Font font, @NotNull Font fallBack, long a10, float size) {
        long l10 = (a10 = a ^ a10) ^ 0x245A7486B6BCL;
        Intrinsics.checkNotNullParameter(font, (String)((Object)LambdaFn10.a("x", (int)11677, (long)(0xF20A467494795DAL ^ a10))));
        Intrinsics.checkNotNullParameter(fallBack, (String)((Object)LambdaFn10.a("x", (int)10593, (long)(0x4632AC25ED1F1123L ^ a10))));
        this.d = font;
        this.T = fallBack;
        this.z = size;
        this.y = new Object2ObjectOpenHashMap();
        this.o = new Object2ObjectOpenHashMap();
        this.V = new ObjectArrayList();
        this.X = new Char2ObjectArrayMap();
        this.i(l10);
    }

    public final float Z() {
        return this.b;
    }

    public final void j(float f10) {
        this.b = f10;
    }

    public final void i(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x341901A732ECL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        this.W = Mc.H((short)n10, (short)n11, n12).getWindow().getScaleFactor();
        Font font = this.d.deriveFont(this.z * (float)this.W);
        Intrinsics.checkNotNullExpressionValue(font, (String)((Object)LambdaFn10.a("x", (int)27371, (long)(0x69534965B86F9310L ^ l10))));
        this.d = font;
        Font font2 = this.T.deriveFont(this.z * (float)this.W);
        Intrinsics.checkNotNullExpressionValue(font2, (String)((Object)LambdaFn10.a("x", (int)17508, (long)(0x591666C8537FBD9EL ^ l10))));
        this.T = font2;
    }

    public final void o(long a10, @NotNull DrawContext context, @NotNull String s10, float x10, float y10, @NotNull Color color) {
        long l10 = (a10 = a ^ a10) ^ 0x6EB2D903EA61L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)LambdaFn10.a("x", (int)12802, (long)(0x7FF59993FF073003L ^ a10))));
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(color, (String)((Object)LambdaFn10.a("x", (int)4492, (long)(0xBF1FB14179387L ^ a10))));
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)LambdaFn10.a("x", (int)16220, (long)(0x2BF3C9652FD73D52L ^ a10))));
        LambdaFn10.U(this, matrix3x2fStack, s10, x10, y10, l10, color, false, 0, (int)LambdaFn10.b("z", (int)3295, (long)(0x3ED1A539850C5503L ^ a10)), null);
    }

    public final void F(long a10, @NotNull Matrix3x2fStack m10, @NotNull String s10, float x10, float y10, @NotNull Color color, boolean gradient, int offset) {
        float f10;
        long l10 = (a10 = a ^ a10) ^ 0x372CDDA4B57CL;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(m10, "m");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(color, (String)((Object)LambdaFn10.a("x", (int)24943, (long)(0x67E658628389438FL ^ a10))));
        float f11 = f10 = this.b;
        Font font = this.T;
        Font font2 = this.d;
        ObjectArrayList objectArrayList = this.V;
        Char2ObjectArrayMap char2ObjectArrayMap = this.X;
        float f12 = this.W;
        int n13 = offset;
        boolean bl2 = gradient;
        Color color2 = color;
        float f13 = y10;
        float f14 = x10;
        String string = s10;
        Matrix3x2fStack matrix3x2fStack = m10;
        ColorUtil vl2 = ColorUtil.n;
        boolean bl3 = false;
        this.b += 0.1f;
        Unit unit = Unit.INSTANCE;
        vl2.G(matrix3x2fStack, string, f14, (short)n10, (short)n11, f13, color2, bl2, n13, f12, char2ObjectArrayMap, n12, objectArrayList, font2, font, f10, this.o);
    }

    public static /* synthetic */ void X(LambdaFn10 fc2, Matrix3x2fStack matrix3x2fStack, String string, float f10, float f11, Color color, boolean bl2, int n10, int n11, long l10, Object object) {
        long l11;
        block7: {
            int n12;
            block6: {
                CallSite callSite;
                block4: {
                    block5: {
                        l11 = (l10 = a ^ l10) ^ 0x13D43D1BA979L;
                        callSite = ReflectionInterop.a("A", (long)4924994080925844195L, (long)l10);
                        try {
                            n12 = n11 & LambdaFn10.b("z", (int)17613, (long)(0x1A504FE3248D6388L ^ l10));
                            if (callSite == null) break block4;
                            if (n12 == 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                    }
                    n12 = n11 & LambdaFn10.b("z", (int)27703, (long)(0x75ECB93F46874B77L ^ l10));
                }
                try {
                    if (callSite == null) break block6;
                    if (n12 == 0) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n12 = 0;
            }
            n10 = n12;
        }
        fc2.F(l11, matrix3x2fStack, string, f10, f11, color, bl2, n10);
    }

    public final void E(@NotNull Matrix3x2fStack m10, int a10, @NotNull String s10, int a11, float x10, char a12, float y10, @NotNull Color color, boolean gradient, int offset) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x302BF9B54A28L;
        Intrinsics.checkNotNullParameter(m10, "m");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(color, (String)((Object)LambdaFn10.a("x", (int)24943, (long)(0x67E645258B903FA3L ^ l10))));
        ColorUtil.ReflectionUtil98.S(m10, l11, s10, x10, y10, color, gradient, offset, this.W, this.X, this.V, this.d, this.T, this.y);
    }

    public static /* synthetic */ void U(LambdaFn10 fc2, Matrix3x2fStack matrix3x2fStack, String string, float f10, float f11, long l10, Color color, boolean bl2, int n10, int n11, Object object) {
        int n12;
        int n13;
        int n14;
        block7: {
            int n15;
            block6: {
                CallSite callSite;
                block4: {
                    block5: {
                        long l11 = (l10 = a ^ l10) ^ 0x5EF0C0CBB6A0L;
                        n14 = (int)(l11 >>> 32);
                        n13 = (int)(l11 << 32 >>> 48);
                        n12 = (int)(l11 << 48 >>> 48);
                        callSite = ReflectionInterop.a("A", (long)2858739467197735190L, (long)l10);
                        try {
                            n15 = n11 & LambdaFn10.b("z", (int)5873, (long)(0x4A75CCF1830D240L ^ l10));
                            if (callSite == null) break block4;
                            if (n15 == 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                    }
                    n15 = n11 & LambdaFn10.b("z", (int)10464, (long)(0x3B9CE82FAA9AEC54L ^ l10));
                }
                try {
                    if (callSite == null) break block6;
                    if (n15 == 0) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n15 = 0;
            }
            n10 = n15;
        }
        fc2.E(matrix3x2fStack, n14, string, n13, f10, (char)n12, f11, color, bl2, n10);
    }

    public final void q(@NotNull Matrix3x2fStack m10, long a10, @NotNull String s10, float x10, float y10, @NotNull Color color) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x157840C27BB0L;
        long l12 = l10 ^ 0x5B3344F83041L;
        long l13 = l10 ^ 0x627EA4DF0CD3L;
        Intrinsics.checkNotNullParameter(m10, "m");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(color, (String)((Object)LambdaFn10.a("x", (int)24943, (long)(0x67E679ABEF8485D0L ^ a10))));
        LambdaFn10.U(this, m10, s10, x10 - this.e(l12, s10) / WatermarkWidget.0f, y10 - ColorUtil.n.A(l11, s10, this.X, this.V, this.d, this.T, this.W) / WatermarkWidget.0f, l13, color, false, 0, (int)LambdaFn10.b("z", (int)17793, (long)(0x5B0DC249BD907AEEL ^ a10)), null);
    }

    public final void R(@NotNull DrawContext context, @NotNull String s10, float x10, float y10, long a10, @NotNull Color color) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x5F8515CD675DL;
        long l12 = l10 ^ 0x11CE11F72CACL;
        long l13 = l10 ^ 0x2883F1D0103EL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)LambdaFn10.a("x", (int)16953, (long)(0x1ECBB1BDC6DBBA6CL ^ a10))));
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(color, (String)((Object)LambdaFn10.a("x", (int)24943, (long)(0x67E63356BA8B993DL ^ a10))));
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)LambdaFn10.a("x", (int)5311, (long)(0x61E319461F7EECEFL ^ a10))));
        LambdaFn10.U(this, matrix3x2fStack, s10, x10 - this.e(l12, s10) / WatermarkWidget.0f, y10 - ColorUtil.n.A(l11, s10, this.X, this.V, this.d, this.T, this.W) / WatermarkWidget.0f, l13, color, false, 0, (int)LambdaFn10.b("z", (int)17793, (long)(0x5B0D88B4E89F6603L ^ a10)), null);
    }

    public final void d(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x14B2E38CF1DEL;
        ColorUtil.n.f(l11, this.o);
        this.b = 0.0f;
    }

    public final float e(long a10, @NotNull String s10) {
        long l10 = (a10 = a ^ a10) ^ 0x559BDEF004C0L;
        Intrinsics.checkNotNullParameter(s10, "s");
        return ColorUtil.n.Z(s10, this.X, l10, this.V, this.d, this.T, this.W);
    }

    @Override
    public void close() {
        LambdaFn10 fc2 = this;
        try {
            Object object = fc2;
            boolean bl2 = false;
            ((LambdaFn10)object).V.removeIf(arg_0 -> LambdaFn10.r(LambdaFn10::m, arg_0));
            ((LambdaFn10)object).X.clear();
            object = Result.constructor-impl(Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
    }

    public final void J(@NotNull DrawContext context, @NotNull String s10, float x10, float y10, int offset, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x68216AE19DFL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(context, (String)((Object)LambdaFn10.a("x", (int)16953, (long)(0x1ECBC7DE2D72F226L ^ a10))));
        Intrinsics.checkNotNullParameter(s10, "s");
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)LambdaFn10.a("x", (int)5311, (long)(0x61E36F25F4D7A4A5L ^ a10))));
        char c10 = (char)n12;
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)LambdaFn10.a("x", (int)11313, (long)(0x22AA3CCB6B0C9C2CL ^ a10))));
        this.E(matrix3x2fStack, n10, s10, n11, x10, c10, y10, color, true, offset);
    }

    public final void x(@NotNull DrawContext context, @NotNull String s10, float x10, float y10, int i10, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x5D6491835DD0L;
        long l12 = l10 ^ 0x3C5BA7C1CE3DL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)LambdaFn10.a("x", (int)16953, (long)(0x1ECBFD1746AFCB10L ^ a10))));
        Intrinsics.checkNotNullParameter(s10, "s");
        this.J(context, s10, x10 - this.e(l11, s10) / WatermarkWidget.0f, y10, i10, l12);
    }

    private static final boolean m(a a10) {
        long l10 = a ^ 0x3B1ACD2FE19FL;
        long l11 = l10 ^ 0x281001134D9L;
        a10.H(l11);
        return true;
    }

    private static final boolean r(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    public static void p(ModuleBase[] k9Array) {
        g = k9Array;
    }

    public static ModuleBase[] L() {
        return g;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LambdaFn10.a = KeyCombiner.a(7698060638023551586L, 5026271428635412109L, MethodHandles.lookup().lookupClass()).a(15889993763302L);
                        var20 = LambdaFn10.a ^ 49259574886490L;
                        LambdaFn10.f = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)8564954262675691242L, (long)var20);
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
                        var18_3 = new String[11];
                        var16_4 = 0;
                        var15_5 = "\u0018\u00c8<\u00e2\u009bKD~L\"|J\u00ab\u00cd\u0016$\u0010+M?nXu\u00f7\u009d\u00af\u009d\u00c1\u00dc\u0089\u001e\u008d\u008c\u0010\u00dc\u00b4\u00db6\u00cbdl\u00a6\u0014@lL\u00b6\u00ec,\u00d8\u0010\u00c4\u00ff\u00f4\u000f\u00e7\u001d\u0004\u0083\u00b7I\u0007\u00f6\u00c5K%g \u009aU}\u00fcU\u00b6\u00bd\u00fe\\N\u009b\u00b9\u00bd*Si\u0096\u0003=\u00c6d\u00c7^\u0016P\u009dm\u0081\u00df\u0017-g \u00d8\u0007\u008c\u00af\u00c5tS\u00e2\u00c1zv\u00ff`\u008d\u00a5\u0085J\f\u001f#y\u00ce\u009b\u007f\u00c0\u0088\u008f\u00d8\u00e3\u00eb\u00e9\u00cf\u0010h\u00afl\u00d7B\u00f13\u0087Nq\u00a14\u0007\u00ba\u0018\u00fd\u0018\\\u00d1\u0001LA\u00c7\u0098\u00ff\u0017\u00b2\u00c0r\u0090W\u00ad:~a\u009b\u00cb\u00d9\u0019\u001fT \u001e(\u00b7\u00ab\u0096$\u0083i\u0089V\u00df\u0099\u001b\u008f:\u00ea\u00a1\u00ddMH\u0019!\u008d*Dw\u00a6w\u0006\u00ff\t\u00ea";
                        var17_6 = "\u0018\u00c8<\u00e2\u009bKD~L\"|J\u00ab\u00cd\u0016$\u0010+M?nXu\u00f7\u009d\u00af\u009d\u00c1\u00dc\u0089\u001e\u008d\u008c\u0010\u00dc\u00b4\u00db6\u00cbdl\u00a6\u0014@lL\u00b6\u00ec,\u00d8\u0010\u00c4\u00ff\u00f4\u000f\u00e7\u001d\u0004\u0083\u00b7I\u0007\u00f6\u00c5K%g \u009aU}\u00fcU\u00b6\u00bd\u00fe\\N\u009b\u00b9\u00bd*Si\u0096\u0003=\u00c6d\u00c7^\u0016P\u009dm\u0081\u00df\u0017-g \u00d8\u0007\u008c\u00af\u00c5tS\u00e2\u00c1zv\u00ff`\u008d\u00a5\u0085J\f\u001f#y\u00ce\u009b\u007f\u00c0\u0088\u008f\u00d8\u00e3\u00eb\u00e9\u00cf\u0010h\u00afl\u00d7B\u00f13\u0087Nq\u00a14\u0007\u00ba\u0018\u00fd\u0018\\\u00d1\u0001LA\u00c7\u0098\u00ff\u0017\u00b2\u00c0r\u0090W\u00ad:~a\u009b\u00cb\u00d9\u0019\u001fT \u001e(\u00b7\u00ab\u0096$\u0083i\u0089V\u00df\u0099\u001b\u008f:\u00ea\u00a1\u00ddMH\u0019!\u008d*Dw\u00a6w\u0006\u00ff\t\u00ea".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = LambdaFn10.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00fe\u00e5\u00c1nL\u00f2\u00a6\u00eb\u00d5\u00f4B\u00e2\u00ee\u00c1\u00e8nU\u00a3\u00d8%\u00de\u00ca\t\u00e9\u00a7\u00c1=\u0004~\u0012\u00e0\u0007\u0010X\u00fc \u00b0\u001c\u00a2\u00bc\u00b7\u00f0C\u00aa\u00bd\u00dc\t\u00da[";
                            var17_6 = "\u00fe\u00e5\u00c1nL\u00f2\u00a6\u00eb\u00d5\u00f4B\u00e2\u00ee\u00c1\u00e8nU\u00a3\u00d8%\u00de\u00ca\t\u00e9\u00a7\u00c1=\u0004~\u0012\u00e0\u0007\u0010X\u00fc \u00b0\u001c\u00a2\u00bc\u00b7\u00f0C\u00aa\u00bd\u00dc\t\u00da[".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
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
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = LambdaFn10.a(var19_9).intern();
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
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                LambdaFn10.c = var18_3;
                LambdaFn10.e = new String[11];
                LambdaFn10.j = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "=\u00cd\u00bbz\u00c7\u00a9\u00d9\u009eJ\u00b8\u00f4t\u00bdeG0\u0096b\u0090\u00835&;dH^\u00b4\u00ed{;\u00da\u00cb";
                var5_15 = "=\u00cd\u00bbz\u00c7\u00a9\u00d9\u009eJ\u00b8\u00f4t\u00bdeG0\u0096b\u0090\u00835&;dH^\u00b4\u00ed{;\u00da\u00cb".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00c0\u008fnx\u001ax\u0001\u00d2\u00bba\u00f4\u00bf\u00ca\u00f1\u00e8\u00f0";
                    var5_15 = "\u00c0\u008fnx\u001ax\u0001\u00d2\u00bba\u00f4\u00bf\u00ca\u00f1\u00e8\u00f0".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        LambdaFn10.h = var6_12;
        LambdaFn10.i = new Integer[6];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x39C7;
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
                throw new RuntimeException("su/catlean/LambdaFn10", exception);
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
            LambdaFn10.e[n11] = LambdaFn10.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn10.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6213;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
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
                throw new RuntimeException("su/catlean/LambdaFn10", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn10.i[n11] = n12;
        }
        return i[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn10.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn10.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

