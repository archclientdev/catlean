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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.ItemCommandEvent;
import su.catlean.api.event.events.render.RenderFloatingItemEvent;
import su.catlean.api.event.events.render.ShowFloatingItemEvent;
import su.catlean.EnumHolder54;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;

public final class TotemAnimation
extends ModuleBase {
    @NotNull
    public static final TotemAnimation y;
    static final KProperty[] Q;
    @NotNull
    private static final LambdaFn41 n;
    @NotNull
    private static final LambdaFn29 c;
    @Nullable
    private static ItemStack T;
    private static int x;
    @Nullable
    private static VertexConsumerProvider P;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private TotemAnimation(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xEB51F5D576CL;
        long cfr_ignored_0 = 0x6F1739EC8CC1763L ^ l10;
        super(l11, "totem-animation", CategoryRegistry.g(), null, 4, null);
    }

    private final EnumHolder54 p(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x33B6F2E3E316L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder54)((Object)n.k((short)n11, this, Q[0], (short)n12, n13));
    }

    private final int P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1460BFD5FEE7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, Q[1], (short)n11, n12)).intValue();
    }

    @Flow
    private final void I(ShowFloatingItemEvent showFloatingItemEvent) {
        long l10 = b ^ 0x425DF31B222FL;
        long l11 = l10 ^ 0x3048FE98E757L;
        T = showFloatingItemEvent.getItem();
        x = this.c(l11);
        showFloatingItemEvent.cancel();
    }

    @Flow
    private final void z(PlayerUpdateEvent playerUpdateEvent) {
        block9: {
            int n10;
            block8: {
                long l10 = b ^ 0x5785D1A3983CL;
                CallSite callSite = ReflectionInterop.a("A", (long)8402098676278656291L, (long)l10);
                try {
                    try {
                        n10 = x;
                        if (callSite != null) break block8;
                        if (n10 > 0) {
                        }
                        break block9;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n10 = x += -1;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (n10 == 0) {
                    T = null;
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void X(RenderFloatingItemEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[CASE]], but top level block is 4[TRYBLOCK]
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

    @Flow
    private final void q(ItemCommandEvent itemCommandEvent) {
        block5: {
            block4: {
                long l10 = b ^ 0x50762CA0B72CL;
                CallSite callSite = ReflectionInterop.a("A", (long)6596163533562270259L, (long)l10);
                try {
                    try {
                        if (callSite != null) break block4;
                        if (P == null) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    itemCommandEvent.setProvider(P);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            itemCommandEvent.cancel();
        }
    }

    private final int c(long l10) {
        EnumHolder54 gd2;
        EnumHolder54 gd3;
        int n10;
        block7: {
            int n11;
            int n12;
            int n13;
            block8: {
                long l11 = l10 = b ^ l10;
                long l12 = l11 ^ 0xC8F3F8C246BL;
                long l13 = l11 ^ 0x2B5972BA399AL;
                n13 = (int)(l13 >>> 48);
                n12 = (int)(l13 << 16 >>> 48);
                n11 = (int)(l13 << 32 >>> 32);
                long cfr_ignored_0 = 0x179208E3B687F0EDL ^ l10;
                n10 = 101 - this.P(l12);
                CallSite callSite = ReflectionInterop.a("A", (long)-4253863562745557682L, (long)l10);
                try {
                    try {
                        gd3 = this.p((char)n13, (char)n12, n11);
                        gd2 = EnumHolder54.FadeOut;
                        if (callSite != null) break block7;
                        if (gd3 != gd2) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return n10 / 4;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            gd3 = this.p((char)n13, (char)n12, n11);
            gd2 = EnumHolder54.Insert;
        }
        try {
            if (gd3 == gd2) {
                return n10 / WatermarkWidget;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return n10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        TotemAnimation.b = KeyCombiner.a(-6691863681441462513L, 5361332397931989174L, MethodHandles.lookup().lookupClass()).a(213530094774031L);
                        EnumHolder135 = var20 = TotemAnimation.b ^ 9151925540402L;
                        var22Fixall = EnumHolder135 ^ 62397856191869L;
                        var24_2 = EnumHolder135 ^ 50071782153288L;
                        var26_3 = EnumHolder135 ^ 88203295398434L;
                        TotemAnimation.f = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[12];
                        var16_7 = 0;
                        var15_8 = "\u009a\u0087j\u00cb\u00f9\u00fb\u0016\u001a\u0002[\u00df\u00f3\u00d27c\u008b\u00187<\u00e5 \u007f\u008a\u00cc\u00f1.Ki\u001d\u00e4\u001e\u0086\u0095\u00dd\u00b90A\f{\u00a4\u00aa \u0015G\u00f2\u0015\u0091\u00ab`\u00d2s\u0092Q\u00bf\u00de\u0089If\u00a8\u00ce\u0081(Q\u00cb\u00d3\u00aa\u0094\u00a3\u00eaY\u0019\u00e78\u0000\u0010<\u0089\u0005\u00ef\u00b6\u00bf\u0002)\u00b7\u0003\u00d2\u00d5\u00f2sI\u00d3 \u007f\u0019\u00b05\u00a9K\u0085\u00e4`4\u00cc}K\u001du\u00ebF\u008c\u00be\u00dfFt)*\u009d\u00e4\u00d9\u00f1\b\u007f\u00c0\u00cd\u0010\u0098+\u00ce\u00aa\u00bbPbIN%\u0083\u00cfv\u0094\u00dd\u00dc0\u00a4\u00b9\u00a7\u00e24\u00be\u00c0:[4\u0088 \u00e2lY4\u009d\r\u000e\u00f1\\\u00f2\u00be\u001b\u00cd;\u00a4\u0082\u0013\u00bd-\u00f8\u00ff\u0000`C\u00cf\u001d\u0004\u00e0\u00f1\u0085R\u0002\u00d3\u00e4#H0\u00da\u0014k\u00e2\u008ei\u00bc\u008d\u009d\u00ac<D\u0002nJ\u00c4Q'gkT\u00ccj\u009dl\u0004\u0083\u00fe\u0087\u008f\u00d7\u00e0\u0014\u00bf\u00a2\u00e5E\u00d1\u00c0\u0001\u00c2t\u00debDM\u00a5\u00000\u0018l\u00cc\u00b8=1\u00a3\u00de$%\u00a4\u00c3\u001f\u000f\u008b&jI\u0081X\u00dfx\u00dc\u00a1\u009e5\u00f7{\u00f4Q\u00d4I\u00a7\u00b2\u0017L\u00ca\u00ef\u00ec6\u00a3\u00dc\u00bb\r\u00cbKDS\u0010\"\u00dfX\u00f6L0unI\u00c6\u00b6\u00c9\u00e9(\u009d\u00b7";
                        var17_9 = "\u009a\u0087j\u00cb\u00f9\u00fb\u0016\u001a\u0002[\u00df\u00f3\u00d27c\u008b\u00187<\u00e5 \u007f\u008a\u00cc\u00f1.Ki\u001d\u00e4\u001e\u0086\u0095\u00dd\u00b90A\f{\u00a4\u00aa \u0015G\u00f2\u0015\u0091\u00ab`\u00d2s\u0092Q\u00bf\u00de\u0089If\u00a8\u00ce\u0081(Q\u00cb\u00d3\u00aa\u0094\u00a3\u00eaY\u0019\u00e78\u0000\u0010<\u0089\u0005\u00ef\u00b6\u00bf\u0002)\u00b7\u0003\u00d2\u00d5\u00f2sI\u00d3 \u007f\u0019\u00b05\u00a9K\u0085\u00e4`4\u00cc}K\u001du\u00ebF\u008c\u00be\u00dfFt)*\u009d\u00e4\u00d9\u00f1\b\u007f\u00c0\u00cd\u0010\u0098+\u00ce\u00aa\u00bbPbIN%\u0083\u00cfv\u0094\u00dd\u00dc0\u00a4\u00b9\u00a7\u00e24\u00be\u00c0:[4\u0088 \u00e2lY4\u009d\r\u000e\u00f1\\\u00f2\u00be\u001b\u00cd;\u00a4\u0082\u0013\u00bd-\u00f8\u00ff\u0000`C\u00cf\u001d\u0004\u00e0\u00f1\u0085R\u0002\u00d3\u00e4#H0\u00da\u0014k\u00e2\u008ei\u00bc\u008d\u009d\u00ac<D\u0002nJ\u00c4Q'gkT\u00ccj\u009dl\u0004\u0083\u00fe\u0087\u008f\u00d7\u00e0\u0014\u00bf\u00a2\u00e5E\u00d1\u00c0\u0001\u00c2t\u00debDM\u00a5\u00000\u0018l\u00cc\u00b8=1\u00a3\u00de$%\u00a4\u00c3\u001f\u000f\u008b&jI\u0081X\u00dfx\u00dc\u00a1\u009e5\u00f7{\u00f4Q\u00d4I\u00a7\u00b2\u0017L\u00ca\u00ef\u00ec6\u00a3\u00dc\u00bb\r\u00cbKDS\u0010\"\u00dfX\u00f6L0unI\u00c6\u00b6\u00c9\u00e9(\u009d\u00b7".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = TotemAnimation.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u0096\u00d6\u00b6\u00e0\u00d9`\u0087\u00a6\b\u00d1\u00f7\u00eew\nuk \u0016\u0011\u00ccA\u00b5\u00e3\u0097\u0010h/*\u00aa\u00c8[\u0084\u0091\u00feR\u00e5\u00ef\u001b$O\u0010\u00ec<J\u009a\u0087a\u00b3\u00fc";
                            var17_9 = "\u0096\u00d6\u00b6\u00e0\u00d9`\u0087\u00a6\b\u00d1\u00f7\u00eew\nuk \u0016\u0011\u00ccA\u00b5\u00e3\u0097\u0010h/*\u00aa\u00c8[\u0084\u0091\u00feR\u00e5\u00ef\u001b$O\u0010\u00ec<J\u009a\u0087a\u00b3\u00fc".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = TotemAnimation.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                TotemAnimation.d = var18_6;
                TotemAnimation.e = new String[12];
                TotemAnimation.k = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[18];
                var3_16 = 0;
                var4_17 = "\u00f5\u0081\u00ebfE^\u00ba\u0088@$\u0007\u00a2\u00c1\u00a9\u00d0F@b\u00ac\u00c23\u00d1\u00a3`\u0000\u0017\u00e8/4ml\"\u00e5\u00da\u0091@\u00f8^{\u008f\u00032\u00c1q\u00b2t\u00ca\u0098\u001b\"GuiMove\u0013\u00fe\u0010\u00a7\u00c2r\u00a8$\u0093\u0005\u00e0\OBFSTR\u001d\u009cc\u00b3\u00bd\u00a1\b*\n\u008dL\u00bd\u008c\u00de3\u00df\u0097\\?\u00b3C\"|XV\t\u00ca\u00cb\u00fe\u001e\b\u0081,\u00ff\u00ef\u00a6\u00e4\u00ce\u0081\u00cbW~\u00ee\u000f0\u00a4,\u00e5\u00f98\u00bd&\u00c5\u0095s5CY\u00c8\u0091\u00f4m\u00f2";
                var5_18 = "\u00f5\u0081\u00ebfE^\u00ba\u0088@$\u0007\u00a2\u00c1\u00a9\u00d0F@b\u00ac\u00c23\u00d1\u00a3`\u0000\u0017\u00e8/4ml\"\u00e5\u00da\u0091@\u00f8^{\u008f\u00032\u00c1q\u00b2t\u00ca\u0098\u001b\"GuiMove\u0013\u00fe\u0010\u00a7\u00c2r\u00a8$\u0093\u0005\u00e0\OBFSTR\u001d\u009cc\u00b3\u00bd\u00a1\b*\n\u008dL\u00bd\u008c\u00de3\u00df\u0097\\?\u00b3C\"|XV\t\u00ca\u00cb\u00fe\u001e\b\u0081,\u00ff\u00ef\u00a6\u00e4\u00ce\u0081\u00cbW~\u00ee\u000f0\u00a4,\u00e5\u00f98\u00bd&\u00c5\u0095s5CY\u00c8\u0091\u00f4m\u00f2".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "=\u00d2\u00e8\\\u0088\u00c1\u00aczA\u00aa\u00baR\u000fZ\u009c\u00a6";
                    var5_18 = "=\u00d2\u00e8\\\u0088\u00c1\u00aczA\u00aa\u00baR\u000fZ\u009c\u00a6".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        TotemAnimation.g = var6_15;
        TotemAnimation.i = new Integer[18];
        var28_23 = new KProperty[WatermarkWidget];
        4834427869859045241L ^ var20;
        7034304138753617708L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(TotemAnimation.class, "mode", "getMode()Lsu/catlean/EnumHolder54;", 0));
        7155506571532207950L ^ var20;
        8980831489388679168L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(TotemAnimation.class, "speed", "getSpeed()I", 0));
        TotemAnimation.Q = var28_23;
        TotemAnimation.y = new TotemAnimation(var26_3);
        7116317239615287103L ^ var20;
        7814128246791324570L ^ var20;
        TotemAnimation.n = SettingFactory.M((ModuleApi)TotemAnimation.y, "mode", EnumHolder54.FadeOut, null, null, 12, null, var24_2);
        2418151008599783239L ^ var20;
        4512592325025631349L ^ var20;
        2591046130462379005L ^ var20;
        3329780604650915075L ^ var20;
        TotemAnimation.c = SettingFactory.o(TotemAnimation.y, "speed", 40, new IntRange(1, 100), var22_1, null, null, 24, null);
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xE97;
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
                throw new RuntimeException("su/catlean/TotemAnimation", exception);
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
            TotemAnimation.e[n11] = TotemAnimation.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TotemAnimation.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TotemAnimation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6DA5;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/TotemAnimation", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TotemAnimation.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TotemAnimation.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/TotemAnimation" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TotemAnimation.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TotemAnimation.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

