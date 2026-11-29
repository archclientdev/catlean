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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.DynamicTextures;
import su.catlean.ReflectionUtil27;
import su.catlean.IPCUser;
import su.catlean.NMdtvc;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.ReflectionUtil77;
import su.catlean.ReflectionUtil78;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.RPC;

public final class GuiDiscordPanel
extends Screen {
    @NotNull
    private final Identifier Y;
    @NotNull
    private final NMdtvc j;
    @NotNull
    private final NMdtvc P;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public GuiDiscordPanel(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x2CEAB954EDA3L;
        long l13 = l11 ^ 0x58AD256CA060L;
        long l14 = l11 ^ 0x25D05FA5AA59L;
        super(Text.Flight((String)((Object)GuiDiscordPanel.a("n", (int)16998, (long)(0x22E57D57BF1006C9L ^ l10)))));
        this.Y = ReflectionUtil77.o(l12, (String)((Object)GuiDiscordPanel.a("n", (int)5117, (long)(0x278BDFDE997E575CL ^ l10))), (String)((Object)GuiDiscordPanel.a("n", (int)4974, (long)(0x1229F647E0EA57C8L ^ l10))));
        this.j = new NMdtvc(0.0f, 0.0f, 100.0f, l14, 25.0f, ReflectionUtil99.s.G((String)((Object)GuiDiscordPanel.a("n", (int)4868, (long)(0x13675B728D18D7A6L ^ l10))), l13, new Object[0]), GuiDiscordPanel::F, 0, null, null, 0.0f, 0.0f, (int)GuiDiscordPanel.b("o", (int)6058, (long)(0x7F0A19BADA0CA70FL ^ l10)), null);
        this.P = new NMdtvc(0.0f, 0.0f, 100.0f, l14, 25.0f, ReflectionUtil99.s.G((String)((Object)GuiDiscordPanel.a("n", (int)28506, (long)(0x20DEA611B3ABF2L ^ l10))), l13, new Object[0]), GuiDiscordPanel::M, 0, null, null, 0.0f, 0.0f, (int)GuiDiscordPanel.b("o", (int)22583, (long)(0x7E56C87517596890L ^ l10)), null);
    }

    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        float f10;
        float f11;
        long l10;
        long l11;
        int n10;
        long l12;
        block8: {
            int n11;
            int n12;
            int n13;
            block7: {
                String string;
                block6: {
                    long l13 = l12 = a ^ 0x7D889D5E8E0EL;
                    long l14 = l13 ^ 0x1CC1C1687A8L;
                    long l15 = l13 ^ 0x203B571FFC17L;
                    n13 = (int)(l15 >>> 32);
                    n12 = (int)(l15 << 32 >>> 48);
                    n11 = (int)(l15 << 48 >>> 48);
                    long l16 = l13 ^ 0x67AFB533D8FAL;
                    long l17 = l13 ^ 0x60F316872F61L;
                    long l18 = l13 ^ 0x50A1E92EA650L;
                    long l19 = l13 ^ 0x47FD34C57DF7L;
                    long l20 = l13 ^ 0x7F11BC61A6BEL;
                    long l21 = l13 ^ 0x229BC36E03F9L;
                    int n14 = (int)(l21 >>> 48);
                    int n15 = (int)(l21 << 16 >>> 32);
                    int n16 = (int)(l21 << 48 >>> 48);
                    long l22 = l13 ^ 0x278DAE39507L;
                    n10 = (int)(l22 >>> 32);
                    l11 = l22 << 32 >>> 32;
                    long l23 = l13 ^ 0x2B2B7B5F8A2CL;
                    l10 = l13 ^ 0x65675C0BCD99L;
                    long cfr_ignored_0 = 0x2E3414EE3E2C8936L ^ l12;
                    Intrinsics.checkNotNullParameter(context, "context");
                    f11 = (float)this.width / WatermarkWidget.0f;
                    f10 = (float)this.height / WatermarkWidget.0f;
                    Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                    long cfr_ignoredFixall = 0x7605737868361A5DL ^ l12;
                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                    Color[] colorArray = new Color[1];
                    long cfr_ignored_2 = 0x38F522641788CF80L ^ l12;
                    colorArray[0] = new Color(-1072689136);
                    RenderUtil.E.r(matrix3x2fStack, (short)n14, 0.0f, 0.0f, n15, this.width, n16, this.height, colorArray);
                    long cfr_ignored_3 = 0x3BE264E4CABF8B65L ^ l12;
                    float f12 = ReflectionUtil61.Y(l23).e(l18, "...") / WatermarkWidget.0f;
                    LambdaFn10 fc2 = ReflectionUtil61.Y(l23);
                    long cfr_ignored_4 = 0x69A475F3BA659FCCL ^ l12;
                    Color color = Color.GRAY;
                    long cfr_ignored_5 = 0x590E08B597C43929L ^ l12;
                    Intrinsics.checkNotNullExpressionValue(color, "GRAY");
                    fc2.o(l14, context, "...", f11 - f12, f10 - 94.0f, color);
                    string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                    try {
                        try {
                            LambdaFn10 fc3 = ReflectionUtil61.Y(l23);
                            long cfr_ignored_6 = 0x69A475F3BA659FCCL ^ l12;
                            String string2 = StringsKt.dropLast("...", 3 - (int)((double)4 * ((double)Mc.Z() % 1200.0 / 1200.0)));
                            Color color2 = Color.WHITE;
                            long cfr_ignored_7 = 0x546DDBD86B9F0FFAL ^ l12;
                            Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
                            fc3.o(l14, context, string2, f11 - f12, f10 - 94.0f, color2);
                            LambdaFn10 fc4 = ReflectionUtil61.Y(l23);
                            long cfr_ignored_8 = 0x53E6579B4E1ABA87L ^ l12;
                            String string3 = ReflectionUtil99.s.G("gui.discord.confirm", l20, new Object[0]);
                            Color color3 = Color.WHITE;
                            long cfr_ignored_9 = 0x347BF21E1D269343L ^ l12;
                            Intrinsics.checkNotNullExpressionValue(color3, "WHITE");
                            fc4.R(context, string3, f11, f10 - 10.0f, l19, RenderUtil.E.e(l16, color3, 0.5f));
                            if (string == null) break block6;
                            if (Intrinsics.areEqual(ReflectionUtil27.P.A(), ReflectionUtil27.P.C())) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        Color color4 = Color.WHITE;
                        long cfr_ignored_10 = 0x347BF21E1D269343L ^ l12;
                        Intrinsics.checkNotNullExpressionValue(color4, "WHITE");
                        Color color5 = Color.WHITE;
                        long cfr_ignored_11 = 0x347BF21E1D269343L ^ l12;
                        Intrinsics.checkNotNullExpressionValue(color5, "WHITE");
                        ReflectionUtil78.N(f11 - 85.0f, f10 - 108.0f, 65.0f, l10, 65.0f, 32.5f, WatermarkWidget.0f, 0.0f, 1.0f, color4, color5, context.getMatrices(), DynamicTextures.P.y(n13, n12, IPCUser.N(ReflectionUtil27.P.A(), 0, true, 1, null, l17), n11));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (string != null) break block8;
                    ReflectionInterop.a("A", (Object)new int[3], (long)5351368988325284344L, (long)l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Color color = Color.WHITE;
            long cfr_ignored_12 = 0x347BF21E1D269343L ^ l12;
            Intrinsics.checkNotNullExpressionValue(color, "WHITE");
            Color color6 = Color.WHITE;
            long cfr_ignored_13 = 0x347BF21E1D269343L ^ l12;
            Intrinsics.checkNotNullExpressionValue(color6, "WHITE");
            long cfr_ignored_14 = 0xF265E9AB4E7AE9FL ^ l12;
            ReflectionUtil78.N(f11 - 85.0f, f10 - 108.0f, 65.0f, l10, 65.0f, 32.5f, WatermarkWidget.0f, 0.0f, 1.0f, color, color6, context.getMatrices(), DynamicTextures.P.y(n13, n12, "https://i.imgur.com/y5rOVPP.png", n11));
        }
        long cfr_ignored_15 = 0x4EE6445E5E449B18L ^ l12;
        float f13 = f11 + (float)20;
        long cfr_ignored_16 = 0xFE4951DE88A8741L ^ l12;
        float f14 = f10 - (float)108;
        Color color = Color.WHITE;
        long cfr_ignored_17 = 0x347BF21E1D269343L ^ l12;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        Color color7 = Color.WHITE;
        long cfr_ignored_18 = 0x347BF21E1D269343L ^ l12;
        Intrinsics.checkNotNullExpressionValue(color7, "WHITE");
        ReflectionUtil78.N(f13, f14, 65.0f, l10, 65.0f, 32.5f, WatermarkWidget.0f, 0.0f, 1.0f, color, color7, context.getMatrices(), this.Y);
        this.P.l(f11 - 110.0f, n10, f10 + 40.0f, mouseX, l11, mouseY, context);
        this.j.l(f11 + 10.0f, n10, f10 + 40.0f, mouseX, l11, mouseY, context);
    }

    public boolean mouseClicked(@NotNull Click click, boolean doubled) {
        long l10 = a ^ 0x1362FECC63AL;
        long l11 = l10 ^ 0x23888029191AL;
        long cfr_ignored_0 = 0x51BC3E7D255B5FC1L ^ l10;
        Intrinsics.checkNotNullParameter(click, "click");
        double d10 = click.x();
        double d11 = click.y();
        this.j.k((float)d10, (float)d11, l11);
        this.P.k((float)d10, (float)d11, l11);
        return super.mouseClicked(click, doubled);
    }

    protected void applyBlur(@NotNull DrawContext context) {
        long l10 = a ^ 0x6C50AFBE4969L;
        long cfr_ignored_0 = 0x5E714BFCCFFFCFFFL ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void renderBackground(@NotNull DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        long l10 = a ^ 0x197A8894D030L;
        long cfr_ignored_0 = 0x5E713ED6E8D556A6L ^ l10;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private static final Unit F() {
        long l10;
        long l11 = l10 = a ^ 0x312BDFD8DD90L;
        long l12 = l11 ^ 0xCCD5ABF734BL;
        long l13 = l11 ^ 0x752681316A28L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        RPC.x.L(l12, true);
        Mc.H((short)n10, (short)n11, n12).setScreen((Screen)new TitleScreen());
        return Unit.INSTANCE;
    }

    private static final Unit M() {
        long l10;
        long l11 = l10 = a ^ 0x6511C1AD4354L;
        long l12 = l11 ^ 0x58F744CAED8FL;
        long l13 = l11 ^ 0x211C9F44F4ECL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        RPC.x.L(l12, false);
        Mc.H((short)n10, (short)n11, n12).setScreen((Screen)new TitleScreen());
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GuiDiscordPanel.a = KeyCombiner.a(5566123214592382052L, 3519584097706418993L, MethodHandles.lookup().lookupClass()).a(155439161388420L);
                        GuiDiscordPanel.d = new HashMap<K, V>(13);
                        var11 = GuiDiscordPanel.a ^ 64575537876946L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[16];
                        var18_4 = 0;
                        var17_5 = "\u00ca\u00ba\u008e\u00e7\u0019\u00cd\u0083\u00f0\u00f7e\u00c7\u00f0\u00aa{J#(\u00ca\n\u00d6\u0003%\u00b5\u00fb:\u000f\u00ab\u00deFF\u00f7W\u009eH\u009bl\r\u00dd\u0012\u00e0\u0088f\u0096\u00e6M#\u00ab\u0010\u0090i\u001c\u00b0\u0088\u00eb\u001e\u00c3\u00ec(\u0088\u0018\u0093\u00b2\u00fe\u001d\u008e\u00b8%\u008dc\u00f9~\u00f7~WatermarkWidget\u00e4\u0001\u00c4\u00c9\u00f8B<Mx\u00c6\u00f0\u0016(\u0092\u008eQ\u009f$\u009aB6\u00fa\u00d2\u00ca0\u0013c>L\u00c6\u00afZ\u0088\u000e\u00e6-\u00bc\u00f6l\u00b2\u00f7\u00fd\u00b7\u00de\u0084\u009e\u0018p\u00bf\u00cfQ)\u00bc&\u0087\u00c03\u00a9A\u00c4WC\u009aN\u0011\u00c5W\u00dd\u0004\u007f\u0099v\u0011\u0010J\u00a3e\u00ccd<z|\u009c\u0004R\u00d4>\u00f4\u00b9\u001c\u0010\u00a6k\u00c7\u00d3\u00e4\u00d8\u009d.i:q>}\u00b1\u00c4f \u00ee\u00b9\u00f9Ui\u00b3\u008e\u00dd\u00c6R\u00ce \"(^\u00afq\u00c4,\u0004-\b4\u00a6\u00e2\u00a8\u00f4(hh(v\u0010oV\u00ebW1\u0001\u00a7\u00fd\u00ba\u007f\u0084\u0080zw\u00fa\u00c3@\u0017w\u0007bzb\u00b6\u00f6\u00af\u0080b!\u00b9\u007fK/\u00f1\u008c\u000bC\u00a8h\t\u00fe\u00fe\u00afM\u00f6\u00b2\u00b8HY\u00c9\u0017D,o\u00b3q@\u00c9X\u00e8\u00bf\u00b9=\u008c\u00915l\u00ae`a\u00c2\u00a6\u00fb\u00f4ZO\u00b5Ol-\u00d1 L4\u00b0#)\u0005Y\u00d4|\u00d3n\u00f5\u00e0\u0099\u008a\u009b\"\u00beRZ/F\u00c0dF\u00ab\u0085p,x\u00be\u00b7\u0010*\u001f\u00a0\u00e5\u001f\u00ff\u0091H\u00b2^A\u00e3\u00139\u0082\u0011\u0010^m[\f\u009c/8\u00d3N\u00f6u\u00070\u00ce\u00f57\u0018\u00d8\u0015\u00ddZ.\u0000\u00a5\u0011\u0002wemf@\u00f5\u0096o\u00a9.\u008dS\u00a1\u00abT\u0010\u0080\u00fc\u00eb\u00cc+1R\u00f98dncG+\u00a7\u00ac";
                        var19_6 = "\u00ca\u00ba\u008e\u00e7\u0019\u00cd\u0083\u00f0\u00f7e\u00c7\u00f0\u00aa{J#(\u00ca\n\u00d6\u0003%\u00b5\u00fb:\u000f\u00ab\u00deFF\u00f7W\u009eH\u009bl\r\u00dd\u0012\u00e0\u0088f\u0096\u00e6M#\u00ab\u0010\u0090i\u001c\u00b0\u0088\u00eb\u001e\u00c3\u00ec(\u0088\u0018\u0093\u00b2\u00fe\u001d\u008e\u00b8%\u008dc\u00f9~\u00f7~WatermarkWidget\u00e4\u0001\u00c4\u00c9\u00f8B<Mx\u00c6\u00f0\u0016(\u0092\u008eQ\u009f$\u009aB6\u00fa\u00d2\u00ca0\u0013c>L\u00c6\u00afZ\u0088\u000e\u00e6-\u00bc\u00f6l\u00b2\u00f7\u00fd\u00b7\u00de\u0084\u009e\u0018p\u00bf\u00cfQ)\u00bc&\u0087\u00c03\u00a9A\u00c4WC\u009aN\u0011\u00c5W\u00dd\u0004\u007f\u0099v\u0011\u0010J\u00a3e\u00ccd<z|\u009c\u0004R\u00d4>\u00f4\u00b9\u001c\u0010\u00a6k\u00c7\u00d3\u00e4\u00d8\u009d.i:q>}\u00b1\u00c4f \u00ee\u00b9\u00f9Ui\u00b3\u008e\u00dd\u00c6R\u00ce \"(^\u00afq\u00c4,\u0004-\b4\u00a6\u00e2\u00a8\u00f4(hh(v\u0010oV\u00ebW1\u0001\u00a7\u00fd\u00ba\u007f\u0084\u0080zw\u00fa\u00c3@\u0017w\u0007bzb\u00b6\u00f6\u00af\u0080b!\u00b9\u007fK/\u00f1\u008c\u000bC\u00a8h\t\u00fe\u00fe\u00afM\u00f6\u00b2\u00b8HY\u00c9\u0017D,o\u00b3q@\u00c9X\u00e8\u00bf\u00b9=\u008c\u00915l\u00ae`a\u00c2\u00a6\u00fb\u00f4ZO\u00b5Ol-\u00d1 L4\u00b0#)\u0005Y\u00d4|\u00d3n\u00f5\u00e0\u0099\u008a\u009b\"\u00beRZ/F\u00c0dF\u00ab\u0085p,x\u00be\u00b7\u0010*\u001f\u00a0\u00e5\u001f\u00ff\u0091H\u00b2^A\u00e3\u00139\u0082\u0011\u0010^m[\f\u009c/8\u00d3N\u00f6u\u00070\u00ce\u00f57\u0018\u00d8\u0015\u00ddZ.\u0000\u00a5\u0011\u0002wemf@\u00f5\u0096o\u00a9.\u008dS\u00a1\u00abT\u0010\u0080\u00fc\u00eb\u00cc+1R\u00f98dncG+\u00a7\u00ac".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiDiscordPanel.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00f3\u00fe\u00cf$\u00e2XT)JGk\u0011GzG\u0012\u00105\u001d\u00a5H\u00cb\u00af\u00a5\u0085\u00a8DC\u00ea\u0093\u0019-5";
                            var19_6 = "\u00f3\u00fe\u00cf$\u00e2XT)JGk\u0011GzG\u0012\u00105\u001d\u00a5H\u00cb\u00af\u00a5\u0085\u00a8DC\u00ea\u0093\u0019-5".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = GuiDiscordPanel.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                GuiDiscordPanel.b = var20_3;
                GuiDiscordPanel.c = new String[16];
                GuiDiscordPanel.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u0083j%!\u000b~\u00f3w\u00eb\rq\u000f}\u00ebr\u0006\u0086\u0098W\u00f0\u0083\u00ce\u00f1h";
                var5_15 = "\u0083j%!\u000b~\u00f3w\u00eb\rq\u000f}\u00ebr\u0006\u0086\u0098W\u00f0\u0083\u00ce\u00f1h".length();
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
                    var4_14 = "}^\u0084\u00bb\u009f1\u0010\u0091\u0019\u0003\r\u0098W\u00b9\u00e1+";
                    var5_15 = "}^\u0084\u00bb\u009f1\u0010\u0091\u0019\u0003\r\u0098W\u00b9\u00e1+".length();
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
        GuiDiscordPanel.e = var6_12;
        GuiDiscordPanel.f = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x91F;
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
                throw new RuntimeException("su/catlean/GuiDiscordPanel", exception);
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
            GuiDiscordPanel.c[n11] = GuiDiscordPanel.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiDiscordPanel.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiDiscordPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7D16;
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
                throw new RuntimeException("su/catlean/GuiDiscordPanel", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiDiscordPanel.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiDiscordPanel.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiDiscordPanel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiDiscordPanel.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiDiscordPanel.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

