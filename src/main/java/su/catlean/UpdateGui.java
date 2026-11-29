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
import java.net.URI;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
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
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import su.catlean.NMdtvc;
import su.catlean.LambdaFn10;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil99;
import su.catlean.Mc;

public final class UpdateGui
extends Screen {
    @NotNull
    private final Icon x;
    @NotNull
    private final NMdtvc y;
    @NotNull
    private final NMdtvc s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public UpdateGui(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x3D560CD13753L;
        long l13 = l11 ^ 0xF6BA7146F46L;
        long l14 = l11 ^ 0x7216DDDD657FL;
        super(Text.Flight((String)((Object)UpdateGui.a("u", (int)4411, (long)(0x2252E750565C033AL ^ l10)))));
        this.x = new Icon((String)((Object)UpdateGui.a("u", (int)27253, (long)(0x10A93857564B787DL ^ l10))), l12, (int)UpdateGui.b("s", (int)26435, (long)(0x39D3A70C54F0BC2CL ^ l10)), (int)UpdateGui.b("s", (int)23490, (long)(0x1C4F120B9EA780AFL ^ l10)));
        this.y = new NMdtvc(0.0f, 0.0f, 100.0f, l14, 25.0f, ReflectionUtil99.s.G((String)((Object)UpdateGui.a("u", (int)16358, (long)(0x56BE97B16667ADE2L ^ l10))), l13, new Object[0]), UpdateGui::n, 0, null, null, 0.0f, 0.0f, (int)UpdateGui.b("s", (int)32162, (long)(0x56B412559922A6CCL ^ l10)), null);
        this.s = new NMdtvc(0.0f, 0.0f, 100.0f, l14, 25.0f, ReflectionUtil99.s.G((String)((Object)UpdateGui.a("u", (int)785, (long)(0x4F7886822273911FL ^ l10))), l13, new Object[0]), UpdateGui::E, 0, null, null, 0.0f, 0.0f, (int)UpdateGui.b("s", (int)16163, (long)(0x4D7F29BA032A6449L ^ l10)), null);
    }

    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        int n10;
        int n11;
        Object object;
        float f10;
        float f11;
        long l10;
        int n12;
        long l11;
        long l12;
        long l13;
        block7: {
            block6: {
                int n13;
                int n14;
                block5: {
                    long l14 = l13 = a ^ 0x233C3B0B12BFL;
                    l12 = l14 ^ 0x4BF12986C7E5L;
                    l11 = l14 ^ 0x7F84BA2D8B5FL;
                    long l15 = l14 ^ 0x50EDD0E97586L;
                    long l16 = l14 ^ 0x70BF511FD08BL;
                    long l17 = l14 ^ 0x4853D9BB0BC2L;
                    long l18 = l14 ^ 0x15D9A6B4AE85L;
                    int n15 = (int)(l18 >>> 48);
                    int n16 = (int)(l18 << 16 >>> 32);
                    int n17 = (int)(l18 << 48 >>> 48);
                    long l19 = l14 ^ 0x353ABF39387BL;
                    n12 = (int)(l19 >>> 32);
                    l10 = l19 << 32 >>> 32;
                    long l20 = l14 ^ 0x1C691E852750L;
                    long cfr_ignored_0 = 0x74C7BE3B7E20989L ^ l13;
                    Intrinsics.checkNotNullParameter(context, "context");
                    f11 = (float)this.width / WatermarkWidget.0f;
                    f10 = (float)this.height / WatermarkWidget.0f;
                    Matrix3x2fStack matrix3x2fStack = context.getMatrices();
                    long cfr_ignoredFixall = 0x28E1545001384372L ^ l13;
                    Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
                    Object object2 = new Color[1];
                    long cfr_ignored_2 = 0x5243CE21CA7E1BD1L ^ l13;
                    object2[0] = new Color(-1072689136);
                    RenderUtil.E.r(matrix3x2fStack, (short)n15, 0.0f, 0.0f, n16, this.width, n17, this.height, (Color[])object2);
                    long cfr_ignored_3 = 0x117C738823BC3D9AL ^ l13;
                    String[] stringArray = new String[1];
                    long cfr_ignored_4 = 0x67F73F30AEE5D0A3L ^ l13;
                    stringArray[0] = ", ";
                    long cfr_ignored_5 = 0x3264C6F02E74C2A0L ^ l13;
                    object2 = StringsKt.split$default((CharSequence)ReflectionUtil99.s.G("gui.version.confirm", l17, new Object[0]), stringArray, false, 0, 6, null);
                    float f12 = 0.0f;
                    String string = "[Lsu.catlean.ModuleBase;@3ddeaa5f";
                    Iterator iterator2 = object2.iterator();
                    while (iterator2.hasNext()) {
                        object = (String)iterator2.next();
                        LambdaFn10 fc2 = ReflectionUtil61.Y(l20);
                        Color color = Color.WHITE;
                        long cfr_ignored_6 = 0x27DD9367A35F3ABEL ^ l13;
                        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
                        fc2.R(context, (String)object, f11, f10 - 10.0f + f12, l16, RenderUtil.E.e(l15, color, 0.5f));
                        f12 += 23.0f;
                        if (string != null) continue;
                    }
                    long cfr_ignored_7 = 0x25F9360DC7B0199AL ^ l13;
                    n11 = (int)((double)System.currentTimeMillis() / 3.0 % (double)360);
                    try {
                        try {
                            n14 = n11;
                            long cfr_ignored_8 = 0x1729E8E61E5DB427L ^ l13;
                            n13 = 180;
                            if (string == null) break block5;
                            if (n14 < n13) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        long cfr_ignored_9 = 0x5D6EF00173BE72CDL ^ l13;
                        n14 = 360;
                        n13 = n11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = n14 - n13;
                break block7;
            }
            n10 = n11;
        }
        n11 = n10;
        Color color = Color.RED;
        long cfr_ignored_10 = 0x640D71F73AB2FDACL ^ l13;
        Intrinsics.checkNotNullExpressionValue(color, "RED");
        Color color2 = Color.YELLOW;
        long cfr_ignored_11 = 0x3FE4E4F73D25C9B0L ^ l13;
        Intrinsics.checkNotNullExpressionValue(color2, "YELLOW");
        float f13 = (float)n11 / 360.0f;
        Color color3 = color2;
        Color color4 = color;
        object = RenderUtil.E.c(l11, color4, color3, f13);
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        long cfr_ignored_12 = 0x16F024F9A1064EABL ^ l13;
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, "pose(...)");
        long cfr_ignored_13 = 0x78F90326BE9524E7L ^ l13;
        Icon.J(this.x, (Matrix3x2f)matrix3x2fStack, (double)f11 - 16.0, (double)f10 - 60.0, 0.0f, 0.0f, (Color)object, null, 0.0f, l12, 216, null);
        this.s.l(f11 - 110.0f, n12, f10 + 40.0f, mouseX, l10, mouseY, context);
        this.y.l(f11 + 10.0f, n12, f10 + 40.0f, mouseX, l10, mouseY, context);
    }

    public boolean mouseClicked(@NotNull Click click, boolean doubled) {
        long l10 = a ^ 0x45327EEF8DA9L;
        long l11 = l10 ^ 0xE7A12A56344L;
        long cfr_ignored_0 = 0x67E65E3CBD66FE8CL ^ l10;
        Intrinsics.checkNotNullParameter(click, "click");
        double d10 = click.x();
        double d11 = click.y();
        this.y.k((float)d10, (float)d11, l11);
        this.s.k((float)d10, (float)d11, l11);
        return super.mouseClicked(click, doubled);
    }

    public void close() {
    }

    private static final Unit n() {
        long l10 = a ^ 0x57812356D0DFL;
        long cfr_ignored_0 = 0x4F82E0FF68D1BDFL ^ l10;
        String string = "https://catlean.su/";
        Util.getOperatingSystem().open(URI.create(string));
        return Unit.INSTANCE;
    }

    private static final Unit E() {
        long l10 = a ^ 0x2448B34C3D06L;
        long l11 = l10 ^ 0x9B32E2ABB73L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).close();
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
                        UpdateGui.a = KeyCombiner.a(189507109474113337L, 536615340427485054L, MethodHandles.lookup().lookupClass()).a(119680293666089L);
                        UpdateGui.d = new HashMap<K, V>(13);
                        var11 = UpdateGui.a ^ 126874773988023L;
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
                        var20_3 = new String[14];
                        var18_4 = 0;
                        var17_5 = "\u00b8P\\\u00e3~\u00e4J\u00ac\u00c1\u00b2\u00a7U\u00c0a\u0014V\u00ff\u00dd+c\u00f1\u00d0\u00f1\u00bf\u008c\u00eb\u001fS\u00e7\u00a8\u00fe\u0083\u0010\u00c9\u0000\u00cbD\u00a3\u009d5\u00f8\u00efHar\u0015\u00a94M8AyA\u0007\u00efAE2tTm\u00bf\u00a7\u008c$\u0094\u00ef#80\u00a2gh|\u0081K-\u00dc1\u0019\u0004f\u00cc\u00a3r\u00f7KF~\u00b0\u0087\u00baqJ\u00c8\u00d2/l\u00aa\u008c|\u008b\u009aD\u0010*\u0010\u00fb\u00a2I2%k\u00c35Te,\u001b\u00b5\u0088\u00923 \u0014\u00f0I\u00ad\u0089\u0096|\u00ca\bC\u00a3\u008cT5\u0013\u0082\n@\u0015Z\u0018N\u0010\u0001J=\u00fa\u008a\u00dc\"\u009d\u00d0\u0010\u00f3\u00b9\u0000\u0085\u008f0\u0013\u007f\u001c%\u0084\u0089\u00dcR\u0096\u00b2\u0010/;\u0000\u00ceH^\u00d2\u00b9u\u00c6\u00ea\u00b9\u00d7\u00c8L\u0089 \u00ae$\u0092R\u001c\u00e8G\u00ae\u00ce\t\u0012k\u0007vv\u00fa\t\"\u0001\u00db\u0090[\u00f7\u00d1\u0081\u008aT\u00ef\u0018\u008bw\u0099\u0010\u00cd?c\u00a7\u00abv'\u00b5S\u0017\u00ecO\u0086\u0091\u00d0\u00c8(5\u00c9\u0013D@S\u00f2\u0091C\u00fa\u00a1^\u0017E\u00fag\u00f3\u00c3Q\u00e7\u00c6\u00b6cd(R\u0088\u0081\u00a3\u00d5\u00bfK\u008au\u00dd\u0006\u00da!\u0000\u00fb\u0010\u00ab\u0004\u00d8gH\u00ff\u0017\u0085=h\u0014\u00f79\u00c8U}\u0010\u0018a\u0097LT\u009dV\u00ce\b\u001b\u00acy\u008e0\u0006F";
                        var19_6 = "\u00b8P\\\u00e3~\u00e4J\u00ac\u00c1\u00b2\u00a7U\u00c0a\u0014V\u00ff\u00dd+c\u00f1\u00d0\u00f1\u00bf\u008c\u00eb\u001fS\u00e7\u00a8\u00fe\u0083\u0010\u00c9\u0000\u00cbD\u00a3\u009d5\u00f8\u00efHar\u0015\u00a94M8AyA\u0007\u00efAE2tTm\u00bf\u00a7\u008c$\u0094\u00ef#80\u00a2gh|\u0081K-\u00dc1\u0019\u0004f\u00cc\u00a3r\u00f7KF~\u00b0\u0087\u00baqJ\u00c8\u00d2/l\u00aa\u008c|\u008b\u009aD\u0010*\u0010\u00fb\u00a2I2%k\u00c35Te,\u001b\u00b5\u0088\u00923 \u0014\u00f0I\u00ad\u0089\u0096|\u00ca\bC\u00a3\u008cT5\u0013\u0082\n@\u0015Z\u0018N\u0010\u0001J=\u00fa\u008a\u00dc\"\u009d\u00d0\u0010\u00f3\u00b9\u0000\u0085\u008f0\u0013\u007f\u001c%\u0084\u0089\u00dcR\u0096\u00b2\u0010/;\u0000\u00ceH^\u00d2\u00b9u\u00c6\u00ea\u00b9\u00d7\u00c8L\u0089 \u00ae$\u0092R\u001c\u00e8G\u00ae\u00ce\t\u0012k\u0007vv\u00fa\t\"\u0001\u00db\u0090[\u00f7\u00d1\u0081\u008aT\u00ef\u0018\u008bw\u0099\u0010\u00cd?c\u00a7\u00abv'\u00b5S\u0017\u00ecO\u0086\u0091\u00d0\u00c8(5\u00c9\u0013D@S\u00f2\u0091C\u00fa\u00a1^\u0017E\u00fag\u00f3\u00c3Q\u00e7\u00c6\u00b6cd(R\u0088\u0081\u00a3\u00d5\u00bfK\u008au\u00dd\u0006\u00da!\u0000\u00fb\u0010\u00ab\u0004\u00d8gH\u00ff\u0017\u0085=h\u0014\u00f79\u00c8U}\u0010\u0018a\u0097LT\u009dV\u00ce\b\u001b\u00acy\u008e0\u0006F".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = UpdateGui.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e7\u009a\u00cb\u00c9\u008e\u001cP\\\u00ff\u00fa\u001e\u000f\u00b8\u00e5\u00f3&\u00f6\u00cdo\u00c2p\u00b4m\u00aa\u0016\u00fe\u00e3\u00a2\u00cc\u00f7;\u00e5$\u00fb\u00f44\u00b0y88 \u0010M}\u00b3X@c6vJ\u0082\u00c5,\u008b\u0094}M\u00f98m\u00bb\u0012\u00b5%x\u00e3O9H\u00b6u\u009f";
                            var19_6 = "\u00e7\u009a\u00cb\u00c9\u008e\u001cP\\\u00ff\u00fa\u001e\u000f\u00b8\u00e5\u00f3&\u00f6\u00cdo\u00c2p\u00b4m\u00aa\u0016\u00fe\u00e3\u00a2\u00cc\u00f7;\u00e5$\u00fb\u00f44\u00b0y88 \u0010M}\u00b3X@c6vJ\u0082\u00c5,\u008b\u0094}M\u00f98m\u00bb\u0012\u00b5%x\u00e3O9H\u00b6u\u009f".length();
                            var16_7 = 40;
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
                            var20_3[var18_4++] = UpdateGui.a(var21_9).intern();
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
                UpdateGui.b = var20_3;
                UpdateGui.c = new String[14];
                UpdateGui.g = new HashMap<K, V>(13);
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
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u00f5;R\u0013\u00feF\u00874\u00deXl\u00e3\u00b1\u00fd\u00f4b*\u0000\u00b9\u00e9{\u00af\u008fv\u00a15h\u00d2\"\u00e4\u00eag\r\u0090\u008f\u008bU\u00d6n>/N1\u00de\u008b\u00ba\u00e4\u00a1\u00da\u00d96\u00f6\u00dd3\u008b\u00f2o?`E\b,\u001f\n";
                var5_15 = "\u00f5;R\u0013\u00feF\u00874\u00deXl\u00e3\u00b1\u00fd\u00f4b*\u0000\u00b9\u00e9{\u00af\u008fv\u00a15h\u00d2\"\u00e4\u00eag\r\u0090\u008f\u008bU\u00d6n>/N1\u00de\u008b\u00ba\u00e4\u00a1\u00da\u00d96\u00f6\u00dd3\u008b\u00f2o?`E\b,\u001f\n".length();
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
                    var4_14 = "\t\u00c4X5\u00ef(\u00bb\u00fe\u00cd\u00b91d\u0007\u00ad\u00f2S";
                    var5_15 = "\t\u00c4X5\u00ef(\u00bb\u00fe\u00cd\u00b91d\u0007\u00ad\u00f2S".length();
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
        UpdateGui.e = var6_12;
        UpdateGui.f = new Integer[10];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1094;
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
                throw new RuntimeException("su/catlean/UpdateGui", exception);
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
            UpdateGui.c[n11] = UpdateGui.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = UpdateGui.a(n10, l10);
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
            throw new RuntimeException("su/catlean/UpdateGui" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x59FB;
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
                throw new RuntimeException("su/catlean/UpdateGui", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            UpdateGui.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = UpdateGui.b(n10, l10);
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
            throw new RuntimeException("su/catlean/UpdateGui" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UpdateGui.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(UpdateGui.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

