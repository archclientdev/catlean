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

import com.google.common.collect.Lists;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.ItemUtil01;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.NotificationsWidget;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder137;
import su.catlean.ColorPalette;
import su.catlean.IClientService;

public final class Notifications
implements IClientService {
    @NotNull
    public static final Notifications e;
    @NotNull
    private static final List z;
    @NotNull
    private static final Icon v;
    @NotNull
    private static final Icon p;
    @NotNull
    private static final Icon Q;
    @NotNull
    private static final Icon g;
    @NotNull
    private static final Icon T;
    @NotNull
    private static final Icon n;
    private static boolean O;
    private static int J;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] h;
    private static final Map i;

    private Notifications() {
    }

    @NotNull
    public final Icon j() {
        return v;
    }

    @NotNull
    public final Icon s() {
        return p;
    }

    @NotNull
    public final Icon x() {
        return Q;
    }

    @NotNull
    public final Icon Q() {
        return g;
    }

    @NotNull
    public final Icon e() {
        return T;
    }

    @NotNull
    public final Icon d() {
        return n;
    }

    public final boolean T() {
        return O;
    }

    public final void v(boolean bl2) {
        O = bl2;
    }

    public final void R(@NotNull String title, long a10, @NotNull String content, int second, @NotNull EnumHolder137 type, @Nullable ItemStack item) {
        block11: {
            MinecraftClient minecraftClient;
            block10: {
                CallSite callSite;
                int n10;
                int n11;
                int n12;
                block12: {
                    block9: {
                        boolean bl2;
                        block8: {
                            long l10 = a10 = a ^ a10;
                            long l11 = l10 ^ 0x14384714C097L;
                            n12 = (int)(l11 >>> 48);
                            n11 = (int)(l11 << 16 >>> 48);
                            n10 = (int)(l11 << 32 >>> 32);
                            long l12 = l10 ^ 0x22BB4F17F9B8L;
                            Intrinsics.checkNotNullParameter(title, (String)((Object)Notifications.a("g", (int)10349, (long)(0x58A6646517881262L ^ a10))));
                            Intrinsics.checkNotNullParameter(content, (String)((Object)Notifications.a("g", (int)17365, (long)(0x12F6A82406ABF9D5L ^ a10))));
                            CallSite callSite2 = ReflectionInterop.a("A", (long)-5536023647935737271L, (long)a10);
                            Intrinsics.checkNotNullParameter((Object)type, (String)((Object)Notifications.a("g", (int)7833, (long)(0x7503A4DCB5582493L ^ a10))));
                            callSite = callSite2;
                            try {
                                bl2 = NotificationsWidget.I.O(l12);
                                if (callSite == false) break block8;
                                if (!bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = O;
                        }
                        if (!bl2) break block12;
                    }
                    return;
                }
                try {
                    try {
                        minecraftClient = Mc.H((short)n12, (short)n11, n10);
                        if (callSite == false) break block10;
                        if (minecraftClient.player == null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    minecraftClient = Mc.H((short)n12, (short)n11, n10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            minecraftClient.execute(() -> Notifications.A(title, content, type, second, item));
        }
    }

    public static void m(Notifications _x2, int n10, String string, int n11, String string2, int n12, EnumHolder137 v62, ItemStack itemStack, int n13, Object object, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ a;
        long l11 = l10 ^ 0x5D8FAC73357L;
        if ((n13 & Notifications.b("a", (int)2202, (long)(0x467C83887F7F8840L ^ l10))) != 0) {
            itemStack = null;
        }
        _x2.R(string, l11, string2, n12, v62, itemStack);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Flow
    public final void i(@NotNull Render2DEvent e10) {
        Object object;
        Iterable iterable;
        int n10;
        float f10;
        long l10;
        long l11;
        block8: {
            block9: {
                long l12 = l11 = a ^ 0xD6D63BFD96EL;
                long l13 = l12 ^ 0x32AF432D14D4L;
                int n11 = (int)(l13 >>> 48);
                int n12 = (int)(l13 << 16 >>> 48);
                int n13 = (int)(l13 << 32 >>> 32);
                l10 = l12 ^ 0x7F01860E6437L;
                Intrinsics.checkNotNullParameter(e10, "e");
                long cfr_ignored_0 = 0x20313F58F71342E8L ^ l11;
                f10 = (float)Mc.H((short)n11, (short)n12, n13).getWindow().getScaledHeight() / WatermarkWidget.0f + (float)25;
                n10 = 11;
                iterable = z;
                if (n10 == 0) break block8;
                try {
                    block10: {
                        long cfr_ignoredFixall = 0x234A19807AD6DA5L ^ l11;
                        if (iterable.size() <= 8) break block9;
                        break block10;
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    z.removeFirst();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            iterable = z;
        }
        Iterator iterator2 = Lists.newArrayList((Iterable)iterable).iterator();
        long cfr_ignored_2 = 0x159B942B746B518CL ^ l11;
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Object e11 = iterator3.next();
            long cfr_ignored_3 = 0x45ABBF7F12087315L ^ l11;
            Intrinsics.checkNotNullExpressionValue(e11, "next(...)");
            object = (ItemUtil01)e11;
            long cfr_ignored_4 = 0x764ACC339C60586BL ^ l11;
            this.y((ItemUtil01)object, l10, e10.getContext(), f10 + (float)(z.size() * 16));
            f10 -= 16.0f;
            if (n10 != 0) continue;
        }
        object = z;
        synchronized (object) {
            boolean bl2 = false;
            bl2 = z.removeIf(arg_0 -> Notifications.L(Notifications::b, arg_0));
        }
    }

    private final void y(ItemUtil01 a52, long l10, DrawContext drawContext, float f10) {
        block22: {
            Matrix3x2fStack matrix3x2fStack;
            block23: {
                float f11;
                block20: {
                    Object object;
                    DrawContext drawContext2;
                    LambdaFn10 fc2;
                    CallSite callSite;
                    long l11;
                    long l12;
                    long l13;
                    block19: {
                        ItemUtil01 a53;
                        block17: {
                            block18: {
                                float f12;
                                int n10;
                                int n11;
                                int n12;
                                long l14;
                                int n13;
                                int n14;
                                int n15;
                                block14: {
                                    double d10;
                                    block15: {
                                        int n16;
                                        int n17;
                                        int n18;
                                        block16: {
                                            float f13;
                                            ClickGuiState aa2;
                                            long l15 = l10 = a ^ l10;
                                            long l16 = l15 ^ 0x1D95A7EF3AACL;
                                            l13 = l15 ^ 0x64101A219CAFL;
                                            long l17 = l15 ^ 0x658C0ABF22CL;
                                            n15 = (int)(l17 >>> 32);
                                            n14 = (int)(l17 << 32 >>> 48);
                                            n13 = (int)(l17 << 48 >>> 48);
                                            l12 = l15 ^ 0x196F4A6B719EL;
                                            long l18 = l15 ^ 0x212695CACF80L;
                                            n18 = (int)(l18 >>> 48);
                                            n17 = (int)(l18 << 16 >>> 48);
                                            n16 = (int)(l18 << 32 >>> 32);
                                            l11 = l15 ^ 0x7F0CE34E2ECCL;
                                            l14 = l15 ^ 0x482E13BB388FL;
                                            long l19 = l15 ^ 0x6D405BED0AB1L;
                                            long l20 = l15 ^ 0x3A389513F5CFL;
                                            n12 = (int)(l20 >>> 48);
                                            n11 = (int)(l20 << 16 >>> 32);
                                            n10 = (int)(l20 << 48 >>> 48);
                                            callSite = ReflectionInterop.a("A", (long)-4883271111007085218L, (long)l10);
                                            try {
                                                aa2 = a52.R();
                                                f13 = a52.C().C(a52.l() - Notifications.b("a", (int)23360, (long)(0x55D271C9034658BCL ^ l10)), l19) ? 0.0f : 1.0f;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            try {
                                                aa2.j(f13, l16);
                                                f12 = a52.R().a();
                                                if (l10 <= 0L) break block14;
                                                double d11 = (double)f12 - 0.01;
                                                d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                                if (callSite == false) break block15;
                                                if (d10 >= 0) break block16;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return;
                                        }
                                        a52.b(this.A(a52.y(), f10));
                                        d10 = Mc.H((short)n18, (short)n17, n16).getWindow().getScaledWidth();
                                    }
                                    f12 = (float)d10 / WatermarkWidget.0f - a52.n() / WatermarkWidget.0f;
                                }
                                f11 = f12;
                                Matrix3x2fStack matrix3x2fStack2 = drawContext.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)Notifications.a("g", (int)8572, (long)(0x40D04C33E800946AL ^ l10))));
                                matrix3x2fStack = matrix3x2fStack2;
                                matrix3x2fStack.pushMatrix();
                                matrix3x2fStack.translate(f11 + a52.n() / WatermarkWidget.0f, a52.y() + 6.5f);
                                matrix3x2fStack.scale(a52.R().a(), a52.R().a());
                                matrix3x2fStack.translate(-(f11 + a52.n() / WatermarkWidget.0f), -(a52.y() + 6.5f));
                                ReflectionUtil02.M(matrix3x2fStack, f11, a52.y(), a52.n(), 13.0f, 3.0f, n15, 1.5f, 0.0f, (char)n14, a52.R().a(), ColorPalette.I.r(), ColorPalette.I.E(), 0.0f, 0.0f, (short)n13, 0.0f, (int)Notifications.b("a", (int)21817, (long)(0x639915A12C1FD6C2L ^ l10)), null);
                                Color[] colorArray = new Color[1];
                                try {
                                    try {
                                        colorArray[0] = RenderUtil.E.e(l11, new Color((int)Notifications.b("a", (int)30713, (long)(0x7A5BFC46B783F406L ^ l10)), true), a52.R().a() * 0.1f);
                                        RenderUtil.E.r(matrix3x2fStack, (short)n12, f11 + (float)Notifications.b("a", (int)2732, (long)(0x7B9F0CEC9DB5895BL ^ l10)), a52.y() + (float)WatermarkWidget, n11, 0.5f, n10, 9.0f, colorArray);
                                        fc2 = ReflectionUtil61.D(l14);
                                        drawContext2 = drawContext;
                                        a53 = a52;
                                        if (callSite == false) break block17;
                                        if (a53.L() != null) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    object = a52.j() + a52.T();
                                    break block19;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            a53 = a52;
                        }
                        object = a53.T();
                    }
                    Color color = RenderUtil.E.e(l11, ColorPalette.I.M(), a52.R().a());
                    float f14 = a52.y() + 1.0f;
                    float f15 = f11 + 16.0f;
                    Object object2 = object;
                    DrawContext drawContext3 = drawContext2;
                    try {
                        block21: {
                            try {
                                try {
                                    fc2.o(l12, drawContext3, (String)object2, f15, f14, color);
                                    if (callSite == false) break block20;
                                    if (a52.L() != null) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                Icon.J(a52.F(), (Matrix3x2f)matrix3x2fStack, (double)f11 + WatermarkWidget.0, (double)a52.y() + 0.5, 0.0f, 0.0f, null, null, 0.0f, l13, (int)Notifications.b("a", (int)29491, (long)(0x6D7AC7EA5C4D70CBL ^ l10)), null);
                                if (l10 <= 0L) break block22;
                                if (callSite != false) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        drawContext.getMatrices().translate(f11 + WatermarkWidget.0f, a52.y() + 1.0f);
                        drawContext.getMatrices().scale(0.65f, 0.65f);
                        drawContext.drawItem(a52.L(), 0, 0);
                        drawContext.getMatrices().scale(1.0f, 1.0f);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                drawContext.getMatrices().translate(-(f11 + WatermarkWidget.0f), -(a52.y() + 1.0f));
            }
            matrix3x2fStack.popMatrix();
        }
    }

    private final float A(float f10, float f11) {
        return f10 + (f11 - f10) / 8.0f;
    }

    /*
     * Exception decompiling
     */
    private static final void A(String var0, String var1Fixall, EnumHolder137 var2_2, int var3_3, ItemStack var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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

    private static final boolean b(ItemUtil01 a52) {
        long l10 = a ^ 0x6256A805DBD5L;
        long l11 = l10 ^ 0x528383712091L;
        long cfr_ignored_0 = 0x1108D5619A8F8135L ^ l10;
        Intrinsics.checkNotNullParameter(a52, "it");
        return a52.s(l11);
    }

    private static final boolean L(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Notifications.a = KeyCombiner.a(4444425970227211313L, 1939358673235508785L, MethodHandles.lookup().lookupClass()).a(154661751966990L);
                        var20 = Notifications.a ^ 70653274847578L;
                        var22Fixall = var20 ^ 12274141524989L;
                        Notifications.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)-4307378470715721953L, (long)var20);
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
                        var18_4 = new String[13];
                        var16_5 = 0;
                        var15_6 = "L\u001e\u00f6\u0000j\u00c2\u000bD{\u000eR\u0082\u008d?\u0018\n\u0010v\u00fc&\u00e0^\u00fcUf\u00ff\u00a3\u000b\u0007\u0017\u0013\u00a9\u00c9\u0010\u00e6c-\u00b6\u0010fp\u00e2$\u009d3#\u0014\u00c7\u00b2\u00a6\u0010\u00c7\u00cb\u0090{\u0018\u00a5\u00f1i\u0082;\u00b3Br\u00b7(?\u0010\u0012\u00f3'\u009e\u00e1\u0011\u00a9p\u00db\u008a\u001a=\u00ca\u001c\u0097\u00d1 \"\u00df\u0004\u00f51\u0001\u0088\u00c9\u00e3\u0094\u00fbn\u0090\u00c5\u008a\u00a6\u00eb\u000b\u00dc\u0004h\u0005\u00bd\u0087LT\u00ab\u0017\u00e8\u00cb\u00bc\u009c\u0010\u00a8:s\u00dd3\u00e7[\u0082\u00f1`e\u00e0\u0090\u00b5\u0088\u0018 \u00cf\u00b2MM\u00f0\u00de\u000f\u00af\u000b\u0094p\u00ea\u00f0\u00e3\u00d2\u00b5>v\u00e0\u00a1XE\u0010\u009a\u00eb\u00ac\u00f2\u00ef\u001b\u009bQ;\u0010\u00feN\u00fa\u001a2\u00b7\u00c5\u00a2b\u0093\u00ed\u0099\u00ffG\u00e2q\u0010\u00c3%\u00eb\u00a8\u00db=U\b\u00eb\u0087\u0085\u00b9\u008fZ>\u00f6\u0010\u00e7\u001e\u008cia\n\u00d8\u00f9S \u00e0}{wv:";
                        var17_7 = "L\u001e\u00f6\u0000j\u00c2\u000bD{\u000eR\u0082\u008d?\u0018\n\u0010v\u00fc&\u00e0^\u00fcUf\u00ff\u00a3\u000b\u0007\u0017\u0013\u00a9\u00c9\u0010\u00e6c-\u00b6\u0010fp\u00e2$\u009d3#\u0014\u00c7\u00b2\u00a6\u0010\u00c7\u00cb\u0090{\u0018\u00a5\u00f1i\u0082;\u00b3Br\u00b7(?\u0010\u0012\u00f3'\u009e\u00e1\u0011\u00a9p\u00db\u008a\u001a=\u00ca\u001c\u0097\u00d1 \"\u00df\u0004\u00f51\u0001\u0088\u00c9\u00e3\u0094\u00fbn\u0090\u00c5\u008a\u00a6\u00eb\u000b\u00dc\u0004h\u0005\u00bd\u0087LT\u00ab\u0017\u00e8\u00cb\u00bc\u009c\u0010\u00a8:s\u00dd3\u00e7[\u0082\u00f1`e\u00e0\u0090\u00b5\u0088\u0018 \u00cf\u00b2MM\u00f0\u00de\u000f\u00af\u000b\u0094p\u00ea\u00f0\u00e3\u00d2\u00b5>v\u00e0\u00a1XE\u0010\u009a\u00eb\u00ac\u00f2\u00ef\u001b\u009bQ;\u0010\u00feN\u00fa\u001a2\u00b7\u00c5\u00a2b\u0093\u00ed\u0099\u00ffG\u00e2q\u0010\u00c3%\u00eb\u00a8\u00db=U\b\u00eb\u0087\u0085\u00b9\u008fZ>\u00f6\u0010\u00e7\u001e\u008cia\n\u00d8\u00f9S \u00e0}{wv:".length();
                        var14_8 = 16;
                        var13_9 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = Notifications.a(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "atv;\u001c\u00f0\u00a3g|i\u009b`\u0016t\u0098\u00a5\u00c7\u0010\u00dcL 9\u00cb\u00cf\u0010'\u009b\u008d3T\u00b1\u008b\u00b5\u0088(\u00be\u0003f\u00ec\u009a\u0087";
                            var17_7 = "atv;\u001c\u00f0\u00a3g|i\u009b`\u0016t\u0098\u00a5\u00c7\u0010\u00dcL 9\u00cb\u00cf\u0010'\u009b\u008d3T\u00b1\u008b\u00b5\u0088(\u00be\u0003f\u00ec\u009a\u0087".length();
                            var14_8 = 24;
                            var13_9 = -1;
lbl37:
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
lbl42:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = Notifications.a(var19_10).intern();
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
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                Notifications.b = var18_4;
                Notifications.c = new String[13];
                Notifications.i = new HashMap<K, V>(13);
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
                var6_13 = new long[12];
                var3_14 = 0;
                var4_15 = "\u00dd\u00d0\u0088\u0099('\u00a5\\\u0089\u00dcw\u0016Ve\u00e6E\u00b7\u00e9\u00ab>4\u0095/\u00d18\u001e\u00f3\u0082\u00bb_\u00e76\u00d7@)\u00a4uk\"\u008f\u00a8\u009d(\u0001\u00da\u00d4+\u00fbbg\u00947\u00af>\u00f4\r`8\u0014\u00a3\u00e0\u0017l+\u00b3P\u00fa\u007fd\u00a8]\u0006y\u00d6p\u001e\u00c0\u00e8\u0081\u009b";
                var5_16 = "\u00dd\u00d0\u0088\u0099('\u00a5\\\u0089\u00dcw\u0016Ve\u00e6E\u00b7\u00e9\u00ab>4\u0095/\u00d18\u001e\u00f3\u0082\u00bb_\u00e76\u00d7@)\u00a4uk\"\u008f\u00a8\u009d(\u0001\u00da\u00d4+\u00fbbg\u00947\u00af>\u00f4\r`8\u0014\u00a3\u00e0\u0017l+\u00b3P\u00fa\u007fd\u00a8]\u0006y\u00d6p\u001e\u00c0\u00e8\u0081\u009b".length();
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
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u00b9\u0003sIJ\u0012{\u0081+;\u00b5\u00c1\u00f8\u00b7\u00ed%";
                    var5_16 = "\u00b9\u0003sIJ\u0012{\u0081+;\u00b5\u00c1\u00f8\u00b7\u00ed%".length();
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
lbl94:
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
lbl107:
                // 1 sources

                ** continue;
            }
        }
        Notifications.f = var6_13;
        Notifications.h = new Integer[12];
        Notifications.e = new Notifications();
        Notifications.z = new ArrayList<E>();
        3188713064012381889L ^ var20;
        7063812185796291191L ^ var20;
        2718934932220567674L ^ var20;
        Notifications.v = new Icon("HighJump", var22Fixall, 9, 9);
        330289220197592098L ^ var20;
        2718934932220567674L ^ var20;
        2718934932220567674L ^ var20;
        Notifications.p = new Icon("off", var22Fixall, 9, 9);
        315622809076862994L ^ var20;
        2718934932220567674L ^ var20;
        2718934932220567674L ^ var20;
        Notifications.Q = new Icon("warning", var22Fixall, 9, 9);
        2477870456841445144L ^ var20;
        2718934932220567674L ^ var20;
        2718934932220567674L ^ var20;
        Notifications.g = new Icon("info", var22Fixall, 9, 9);
        2964049677863709824L ^ var20;
        2718934932220567674L ^ var20;
        2718934932220567674L ^ var20;
        Notifications.T = new Icon("success", var22Fixall, 9, 9);
        5995869894141110514L ^ var20;
        2718934932220567674L ^ var20;
        2718934932220567674L ^ var20;
        Notifications.n = new Icon("error", var22Fixall, 9, 9);
    }

    public static void k(int n10) {
        J = n10;
    }

    public static int C() {
        return J;
    }

    public static int U() {
        int n10 = Notifications.C();
        try {
            if (n10 == 0) {
                return 112;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Notifications.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x848;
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
                throw new RuntimeException("su/catlean/Notifications", exception);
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
            Notifications.c[n11] = Notifications.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Notifications.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Notifications" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3EA6;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/Notifications", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Notifications.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Notifications.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Notifications" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Notifications.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Notifications.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

