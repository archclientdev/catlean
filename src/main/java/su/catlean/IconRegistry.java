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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil02;
import su.catlean.ClickGuiState;
import su.catlean.FileUtil;
import su.catlean.GuiUtil10;
import su.catlean.LambdaFn04;
import su.catlean.LambdaFn05;
import su.catlean.Icon;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.GuiPanel;
import su.catlean.Easing;
import su.catlean.GuiUtil25;

public final class IconRegistry
extends GuiPanel {
    @NotNull
    public static final IconRegistry H;
    @NotNull
    private static final Icon i;
    @NotNull
    private static final List Y;
    private static boolean v;
    @NotNull
    private static ClickGuiState F;
    @NotNull
    private static ClickGuiState t;
    private static float z;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map g;
    private static final long[] h;
    private static final Integer[] j;
    private static final Map m;

    private IconRegistry(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x4D053B8384BBL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 32);
        int n13 = (int)(l11 << 48 >>> 48);
        super((String)((Object)IconRegistry.b("l", (int)30585, (long)(0x6133DDE34B7B010AL ^ l10))), (short)n11, n12, n13, 0.0f, 0.0f, 0.0f, 0.0f, (int)IconRegistry.d("b", (int)22120, (long)(0x7EFC30458174B451L ^ l10)), null);
    }

    @NotNull
    public final Icon w() {
        return i;
    }

    @Override
    public void y(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0xC8BFF180EE9L;
        long l13 = l11 ^ 0x5F0DAEADB555L;
        Y.clear();
        Iterable iterable = FileUtil.S.L().j(l13);
        boolean bl2 = false;
        for (Object t10 : iterable) {
            String string = (String)t10;
            boolean bl3 = false;
            Y.add(new GuiUtil10(string, l12));
            if (l10 <= 0L) break;
            if (l10 > 0L) continue;
            break;
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void X(@NotNull DrawContext context, int mouseX, long a, int mouseY) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [33[DOLOOP]], but top level block is 35[SIMPLE_IF_TAKEN]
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

    @Override
    public void T(float mX, float mY, int button, long a10) {
        block31: {
            Object object;
            long l10;
            block30: {
                boolean bl2;
                CallSite callSite;
                long l11;
                block26: {
                    block27: {
                        boolean bl3;
                        long l12;
                        block24: {
                            block23: {
                                block25: {
                                    long l13 = a10;
                                    long l14 = l13 ^ 0x26752E088809L;
                                    l11 = l13 ^ 0x71DAE5E76B2DL;
                                    long l15 = l13 ^ 0L;
                                    l12 = l13 ^ 0x385638AFA8FEL;
                                    l10 = l13 ^ 0x3B66B2FB34F3L;
                                    CallSite callSite2 = ReflectionInterop.a("A", (long)-4309920507959835112L, (long)a10);
                                    super.T(mX, mY, button, l15);
                                    callSite = callSite2;
                                    try {
                                        try {
                                            try {
                                                GuiUtil25 xp2;
                                                try {
                                                    if (callSite == false || (xp2 = this.D()) == null) break block23;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl3 = xp2.H(l14, mX, mY, button);
                                                if (callSite == false) break block24;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (!bl3) break block25;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl3 = true;
                                        break block24;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                bl3 = false;
                                break block24;
                            }
                            bl3 = false;
                        }
                        if (bl3) {
                            return;
                        }
                        try {
                            try {
                                bl2 = v;
                                if (callSite == false) break block26;
                                if (!bl2) break block27;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            LambdaFn05.L.K(null);
                            this.K(new LambdaFn04(IconRegistry::J, l12));
                            return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = false;
                }
                boolean bl4 = bl2;
                Iterable iterable = Y;
                boolean bl5 = false;
                for (Object t10 : iterable) {
                    CallSite callSite3;
                    block28: {
                        block29: {
                            GuiUtil10 d62 = (GuiUtil10)t10;
                            boolean bl6 = false;
                            try {
                                try {
                                    callSite3 = callSite;
                                    if (a10 <= 0L) break block28;
                                    if (callSite3 == false) break block29;
                                    object = d62.y(mX, l11, mY, button);
                                    if (a10 <= 0L || callSite == false) break block30;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (object == false) break block29;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl4 = true;
                        }
                        callSite3 = callSite;
                    }
                    if (callSite3 != false) continue;
                }
                try {
                    object = callSite;
                    if (a10 <= 0L || a10 <= 0L) break block30;
                    if (object == false) break block31;
                    object = bl4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (object != false) {
                    this.y(l10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            this.K(null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void D(double mouseX, long a, double mouseY, double amount) {
        block29: {
            block27: {
                block26: {
                    block28: {
                        block25: {
                            block23: {
                                block22: {
                                    block24: {
                                        block21: {
                                            var10_5 = this.h();
                                            var9_6 = ReflectionInterop.a("A", (long)5709690896507366601L, (long)a);
                                            try {
                                                try {
                                                    cfr_temp_0 = mouseX - (double)(this.h() + 76.0f);
                                                    EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                    Proxy = var9_6;
                                                    if (a > 0L) {
                                                        if (Proxy != false) break block21;
                                                        if (EnumHolder135 > 0) break block22;
                                                    }
                                                    ** GOTO lbl28
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_tempFixall = (double)var10_5 - mouseX;
                                                EnumHolder135 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                Proxy = var9_6;
lbl28:
                                                // WatermarkWidget sources

                                                if (Proxy != false) break block23;
                                                if (EnumHolder135 > 0) break block24;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder135 = (double)true;
                                            break block23;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder135 = (double)false;
                                    break block23;
                                }
                                EnumHolder135 = (double)false;
                            }
                            if (EnumHolder135 == false) break block29;
                            var10_5 = this.R();
                            try {
                                try {
                                    cfr_temp_2 = mouseY - (double)(this.R() + this.t() - WatermarkWidget.0f);
                                    EnumHolder137 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                    ReflectionUtil157 = var9_6;
                                    if (a > 0L) {
                                        if (ReflectionUtil157 != false) break block25;
                                        if (EnumHolder137 > 0) break block26;
                                    }
                                    ** GOTO lbl74
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_3 = (double)var10_5 - mouseY;
                                EnumHolder137 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                ReflectionUtil157 = var9_6;
lbl74:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 != false) break block27;
                                if (EnumHolder137 > 0) break block28;
                            }
                            catch (NumberFormatException v10) {
                                throw new NumberFormatException();
                            }
                            EnumHolder137 = (double)true;
                            break block27;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = (double)false;
                    break block27;
                }
                EnumHolder137 = (double)false;
            }
            try {
                if (EnumHolder137 != false) {
                    IconRegistry.z += (float)amount * 7.0f;
                    IconRegistry.z = Math.clamp(IconRegistry.z, (float)IconRegistry.Y.size() * -29.0f, 0.0f);
                }
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
        }
    }

    private static final Unit J(String string) {
        long l10;
        long l11 = l10 = a ^ 0xB161A9ED8D5L;
        long l12 = l11 ^ 0x6A612178A70EL;
        long l13 = l11 ^ 0x4690864166A9L;
        long cfr_ignored_0 = 0x5B476D99EE0C04CL ^ l10;
        Intrinsics.checkNotNullParameter(string, "it");
        EntityUtil02.n.P(l12, string);
        H.y(l13);
        H.K(null);
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                IconRegistry.a = KeyCombiner.a(-1378806356201829931L, 7427062843169036471L, MethodHandles.lookup().lookupClass()).a(45122730375846L);
                                EnumHolder135 = var31 = IconRegistry.a ^ 32085071829116L;
                                var33Fixall = EnumHolder135 ^ 115409506329302L;
                                Proxy = EnumHolder135 ^ 33192025947060L;
                                var35_2 = (int)(Proxy >>> 48);
                                var36_3 = (int)(Proxy << 16 >>> 48);
                                var37_4 = (int)(Proxy << 32 >>> 32);
                                ShaderManager = EnumHolder135 ^ 20221813307928L;
                                var38_5 = (int)(ShaderManager >>> 48);
                                var39_6 = (int)(ShaderManager << 16 >>> 32);
                                var40_7 = (int)(ShaderManager << 48 >>> 48);
                                var41_8 = EnumHolder135 ^ 88686772397568L;
                                IconRegistry.g = new HashMap<K, V>(13);
                                var22_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_10 = 1; var23_10 < 8; ++var23_10) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_10] = (byte)(var31 << var23_10 * 8 >>> 56);
                                }
                                var22_9.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_11 = new String[6];
                                var27_12 = 0;
                                var26_13 = "C\u00b5\u0083\u00ee\u00b5\u0086\u00e0\u009cm\u00e1\u00df\u00db.P\u00e8v n{D\u00945\u00b94\r!\u00bc\u0085\u00e2CY/3_o\u0001W\u00dc}\u00c4p#\u00fb:\u00d5\u001d\u00d7\u008f\u00f2 ?\b\u00c0\u00fcO\u00db$\u00c2_\u00a4\u00c9\u00f1\u00e1t\u00d2\u00e1)V\u0015\u00b4\u00c8\u00dbx\u0090\u00ce)\u00e0\u00c7g\u00a1\u00f3\u001c\u0010\u009e'\u00e7\u00b0-\u00a6\u0095Q\u0099\u00a8\u00ad\u00f7\u00d4{\t\u00fc";
                                var28_14 = "C\u00b5\u0083\u00ee\u00b5\u0086\u00e0\u009cm\u00e1\u00df\u00db.P\u00e8v n{D\u00945\u00b94\r!\u00bc\u0085\u00e2CY/3_o\u0001W\u00dc}\u00c4p#\u00fb:\u00d5\u001d\u00d7\u008f\u00f2 ?\b\u00c0\u00fcO\u00db$\u00c2_\u00a4\u00c9\u00f1\u00e1t\u00d2\u00e1)V\u0015\u00b4\u00c8\u00dbx\u0090\u00ce)\u00e0\u00c7g\u00a1\u00f3\u001c\u0010\u009e'\u00e7\u00b0-\u00a6\u0095Q\u0099\u00a8\u00ad\u00f7\u00d4{\t\u00fc".length();
                                var25_15 = 16;
                                var24_16 = -1;
lbl33:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_16;
                                    ReflectionUtil157 = var26_13.substring(EnumHolder137, EnumHolder137 + var25_15);
                                    RenderUtil08 = -1;
                                    break block21;
                                    break;
                                }
lbl38:
                                // 1 sources

                                while (true) {
                                    var29_11[var27_12++] = IconRegistry.b(var30_17).intern();
                                    if ((var24_16 += var25_15) < var28_14) {
                                        var25_15 = var26_13.charAt(var24_16);
                                        ** continue;
                                    }
                                    var26_13 = "\u0014\u00a8\u00ae\u00c9\u00b1p\u00f2f\u001e9\u0088\u00ae\u009c\u00d2\u00bf\u00b0 B\u0004\u001f\u009fFN\u00b8\u00cb\u00f5\u00d6\u00f3\u00aeZ\u00baH\u00eb\u00c3<\u0000\u00c4\u00fb\u0013\u00faa\u0091\u00efL\u009a\u00b8E\u00ea\u00e2";
                                    var28_14 = "\u0014\u00a8\u00ae\u00c9\u00b1p\u00f2f\u001e9\u0088\u00ae\u009c\u00d2\u00bf\u00b0 B\u0004\u001f\u009fFN\u00b8\u00cb\u00f5\u00d6\u00f3\u00aeZ\u00baH\u00eb\u00c3<\u0000\u00c4\u00fb\u0013\u00faa\u0091\u00efL\u009a\u00b8E\u00ea\u00e2".length();
                                    var25_15 = 16;
                                    var24_16 = -1;
lbl47:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_16;
                                        ReflectionUtil157 = var26_13.substring(ItemUtil10, ItemUtil10 + var25_15);
                                        RenderUtil08 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl52:
                                // 1 sources

                                while (true) {
                                    var29_11[var27_12++] = IconRegistry.b(var30_17).intern();
                                    if ((var24_16 += var25_15) < var28_14) {
                                        var25_15 = var26_13.charAt(var24_16);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_17 = var22_9.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl64:
                                // 1 sources

                                ** continue;
                            }
                        }
                        IconRegistry.b = var29_11;
                        IconRegistry.d = new String[6];
                        IconRegistry.m = new HashMap<K, V>(13);
                        var11_18 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_19 = 1; var12_19 < 8; ++var12_19) {
                            v12 = v12;
                            v12[var12_19] = (byte)(var31 << var12_19 * 8 >>> 56);
                        }
                        var11_18.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_20 = new long[4];
                        var14_21 = 0;
                        var15_22 = "\u00c9\u0096v\u0017\u0096\u001bV\u00a9\u00eb\u00124\u008au0\u009dW";
                        var16_23 = "\u00c9\u0096v\u0017\u0096\u001bV\u00a9\u00eb\u00124\u008au0\u009dW".length();
                        var13_24 = 0;
                        while (true) {
                            var18_25 = var15_22.substring(var13_24, var13_24 += 8).getBytes("ISO-8859-1");
                            v13 = var17_20;
                            v14 = var14_21++;
                            v15 = ((long)var18_25[0] & 255L) << 56 | ((long)var18_25[1] & 255L) << 48 | ((long)var18_25[WatermarkWidget] & 255L) << 40 | ((long)var18_25[3] & 255L) << 32 | ((long)var18_25[4] & 255L) << 24 | ((long)var18_25[5] & 255L) << 16 | ((long)var18_25[6] & 255L) << 8 | (long)var18_25[7] & 255L;
                            v16 = -1;
                            break block23;
                            break;
                        }
lbl91:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_24 < var16_23) ** continue;
                            var15_22 = "E#\u0091\u0004\u007f\u00a3\u0015\"\u0002\u00dc\u00f3\u00ddB9\u007f\u00ed";
                            var16_23 = "E#\u0091\u0004\u007f\u00a3\u0015\"\u0002\u00dc\u00f3\u00ddB9\u007f\u00ed".length();
                            var13_24 = 0;
                            while (true) {
                                var18_25 = var15_22.substring(var13_24, var13_24 += 8).getBytes("ISO-8859-1");
                                v13 = var17_20;
                                v14 = var14_21++;
                                v15 = ((long)var18_25[0] & 255L) << 56 | ((long)var18_25[1] & 255L) << 48 | ((long)var18_25[WatermarkWidget] & 255L) << 40 | ((long)var18_25[3] & 255L) << 32 | ((long)var18_25[4] & 255L) << 24 | ((long)var18_25[5] & 255L) << 16 | ((long)var18_25[6] & 255L) << 8 | (long)var18_25[7] & 255L;
                                v16 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl104:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_24 < var16_23) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_26 = v15;
                    var21_27 = var11_18.doFinal(new byte[]{(byte)(var19_26 >>> 56), (byte)(var19_26 >>> 48), (byte)(var19_26 >>> 40), (byte)(var19_26 >>> 32), (byte)(var19_26 >>> 24), (byte)(var19_26 >>> 16), (byte)(var19_26 >>> 8), (byte)var19_26});
                    v17 = ((long)var21_27[0] & 255L) << 56 | ((long)var21_27[1] & 255L) << 48 | ((long)var21_27[WatermarkWidget] & 255L) << 40 | ((long)var21_27[3] & 255L) << 32 | ((long)var21_27[4] & 255L) << 24 | ((long)var21_27[5] & 255L) << 16 | ((long)var21_27[6] & 255L) << 8 | (long)var21_27[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl117:
                        // 1 sources

                        ** continue;
                    }
                }
                IconRegistry.h = var17_20;
                IconRegistry.j = new Integer[4];
                var1_28 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var2_29 = 1; var2_29 < 8; ++var2_29) {
                    v20 = v20;
                    v20[var2_29] = (byte)(var31 << var2_29 * 8 >>> 56);
                }
                var1_28.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var0_30 = new long[WatermarkWidget];
                var4_31 = 0;
                var5_32 = "\\\u0014\u0014\u0012e\u00a3\nX\u0015cy\u000bB\u00fd\u00f9\u0017";
                var6_33 = "\\\u0014\u0014\u0012e\u00a3\nX\u0015cy\u000bB\u00fd\u00f9\u0017".length();
                var3_34 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl138:
                // 1 sources

                while (true) {
                    var0_30[v21] = ((long)var10_37[0] & 255L) << 56 | ((long)var10_37[1] & 255L) << 48 | ((long)var10_37[WatermarkWidget] & 255L) << 40 | ((long)var10_37[3] & 255L) << 32 | ((long)var10_37[4] & 255L) << 24 | ((long)var10_37[5] & 255L) << 16 | ((long)var10_37[6] & 255L) << 8 | (long)var10_37[7] & 255L;
                    if (var3_34 < var6_33) ** continue;
                    break block26;
                    break;
                }
            }
            var7_35 = var5_32.substring(var3_34, var3_34 += 8).getBytes("ISO-8859-1");
            v21 = var4_31++;
            var8_36 = ((long)var7_35[0] & 255L) << 56 | ((long)var7_35[1] & 255L) << 48 | ((long)var7_35[WatermarkWidget] & 255L) << 40 | ((long)var7_35[3] & 255L) << 32 | ((long)var7_35[4] & 255L) << 24 | ((long)var7_35[5] & 255L) << 16 | ((long)var7_35[6] & 255L) << 8 | (long)var7_35[7] & 255L;
            var10_37 = var1_28.doFinal(new byte[]{(byte)(var8_36 >>> 56), (byte)(var8_36 >>> 48), (byte)(var8_36 >>> 40), (byte)(var8_36 >>> 32), (byte)(var8_36 >>> 24), (byte)(var8_36 >>> 16), (byte)(var8_36 >>> 8), (byte)var8_36});
            ** while (true)
        }
        IconRegistry.H = new IconRegistry((char)var38_5, var39_6, (short)var40_7);
        5457239161388684098L ^ var31;
        2875608490773719866L ^ var31;
        5714965233053675787L ^ var31;
        IconRegistry.i = new Icon("panels/trash", var33Fixall, 19, 19);
        IconRegistry.Y = new ArrayList<E>();
        IconRegistry.F = new ClickGuiState(Easing.OUT_QUINT, var0_30[0], (short)var35_2, (short)var36_3, var37_4);
        IconRegistry.t = new ClickGuiState(Easing.OUT_QUINT, var0_30[1], (short)var35_2, (short)var36_3, var37_4);
        IconRegistry.H.P(240.0f);
        IconRegistry.H.u(290.0f);
        IconRegistry.H.H(110.0f);
        IconRegistry.H.y(var41_8);
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5415;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/IconRegistry", exception);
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
            IconRegistry.d[n11] = IconRegistry.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = IconRegistry.b(n10, l10);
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
            throw new RuntimeException("su/catlean/IconRegistry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x405E;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = h[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/IconRegistry", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            IconRegistry.j[n11] = n12;
        }
        return j[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = IconRegistry.d(n10, l10);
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
            throw new RuntimeException("su/catlean/IconRegistry" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IconRegistry.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IconRegistry.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

