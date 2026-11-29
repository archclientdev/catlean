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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import su.catlean.ClickGuiState;
import su.catlean.ReflectionUtil76;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class PotionsWidget
extends WidgetBase {
    @NotNull
    public static final PotionsWidget m;
    @NotNull
    private static final List V;
    @NotNull
    private static final ClickGuiState u;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] n;
    private static final Map p;

    private PotionsWidget(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x298ECBC73A1BL;
        long cfr_ignored_0 = 0x5B1341FE337DE69DL ^ l10;
        super("potions-widget", l11);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [64[UNCONDITIONALDOLOOP]], but top level block is 65[WHILELOOP]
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

    private static final boolean p(ReflectionUtil76 ho2) {
        int n10;
        block10: {
            block9: {
                CallSite callSite;
                block8: {
                    float f10;
                    ClickGuiState aa2;
                    long l10 = c ^ 0x7FDEB854AB01L;
                    long l11 = l10 ^ 0x696CFF8763E3L;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-1947776914868579008L, (long)l10);
                    long cfr_ignoredFixall = 0x10262C9DBBB0AEA9L ^ l10;
                    Intrinsics.checkNotNullParameter(ho2, "it");
                    callSite = callSite2;
                    try {
                        aa2 = ho2.d();
                        f10 = ho2.j() ? 0.0f : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            aa2.j(f10, l11);
                            n10 = ho2.j();
                            if (callSite != null) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        float f11 = ho2.d().a() - 0.0f;
                        n10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite != null) break block10;
                    if (n10 > 0) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block10;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean Y(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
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
                            PotionsWidget.c = KeyCombiner.a(-9016365297081436433L, 7609790973278120209L, MethodHandles.lookup().lookupClass()).a(272593593638574L);
                            EnumHolder135 = var27 = PotionsWidget.c ^ 73974203760498L;
                            Proxy = EnumHolder135 ^ 115681341536581L;
                            var29Fixall = (int)(Proxy >>> 48);
                            var30_2 = (int)(Proxy << 16 >>> 48);
                            var31_3 = (int)(Proxy << 32 >>> 32);
                            ShaderManager = EnumHolder135 ^ 117824232905923L;
                            var32_4 = (int)(ShaderManager >>> 48);
                            var33_5 = (int)(ShaderManager << 16 >>> 48);
                            var34_6 = (int)(ShaderManager << 32 >>> 32);
                            PotionsWidget.i = new HashMap<K, V>(13);
                            var18_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            Internal36 = SecretKeyFactory.getInstance("DES");
                            ReflectionUtil156 = new byte[8];
                            EnumHolder136 = ReflectionUtil156;
                            ReflectionUtil156[0] = (byte)(var27 >>> 56);
                            for (var19_8 = 1; var19_8 < 8; ++var19_8) {
                                EnumHolder136 = EnumHolder136;
                                EnumHolder136[var19_8] = (byte)(var27 << var19_8 * 8 >>> 56);
                            }
                            var18_7.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                            var25_9 = new String[11];
                            var23_10 = 0;
                            var22_11 = "\u008b\u00a3\u00a4b\u00f3\u00a9\u00cc\u0006\u008f\u00d3\u00e4a\u0088\"\u00d9\f\u00137\u00c5g\u0096\u0003\u0015\r 8H\u0085.\u00e6\u001c\u00ec~\u009f\u00b4\u0013/\u00aeJp\u0098\u00a0\u00a2D\u00d1\AutoLeave\u00c8\u00fdl\u00ee\u00ecG?O\u00057 \u009d\u0000Y\u00eb\u00ee\u00d8\u00e7u\u00e3g\u00edj\u008f\u0085\u00a6\u0016%w\u00a3\u00c7\u0082b\u00d8\u00fc\u009aa\u00d5?\u00f5\u00dc\u0099\t(\u00d7\u007fTH\u00aa\u00be\u0093\u000f\u009d A\"\u0019\u00cc\u008f\u007f\u00b57\u0003\u00ce'Q\u0007\u00fd\u00a9\u000e<\u00c3\u0084\u00d7\u00eeB1~\u00feN\u00da\u00d3F\u00be \u00b0\u00c2B\u00f7L\u00f2`y\u0094\u0011\u00c7a\u009fc\u0085\u00cb\u0080D\u00e0j_E\u0011+\\\u00e8\u00e1c\u00c7\u0082j\u00fa(\u00c6z. \u00b4\u00ba\u000fX\u009e\u0099\u00d1\u0015]\u00bd\u001b\u00f2\u0007\u00b4}\u0084\u00bfZ\u00fc\u0016\u00d8L\u00b0\u0095\u001c\u00cb\u00a6a\u00f5N\u00d4\u009b&\u00bd2 (F\u0093:=\u00b2\u00ba\u009d\u00bc\r\u00ed\u008c\u00f7\u00e7\u00c2\u00d0\u00a3\u00dfi\u00ee\u0085\u00af\u0085\u00d5\u0081\u00af\u00b5\u00fa\u00f1\u00a1\u00d5*3e\u008d=\u00f7u\u008e\u0007g\u0010\u00e5wr\u00f4\\u\u0095\u00c1[\u00ad<\u00d1\u00f6\bb_\u0010\u0085HZ}\u000e\u00ac\u0098\u00fa/6$T\u00ef\u00b2a\u00f8";
                            var24_12 = "\u008b\u00a3\u00a4b\u00f3\u00a9\u00cc\u0006\u008f\u00d3\u00e4a\u0088\"\u00d9\f\u00137\u00c5g\u0096\u0003\u0015\r 8H\u0085.\u00e6\u001c\u00ec~\u009f\u00b4\u0013/\u00aeJp\u0098\u00a0\u00a2D\u00d1\AutoLeave\u00c8\u00fdl\u00ee\u00ecG?O\u00057 \u009d\u0000Y\u00eb\u00ee\u00d8\u00e7u\u00e3g\u00edj\u008f\u0085\u00a6\u0016%w\u00a3\u00c7\u0082b\u00d8\u00fc\u009aa\u00d5?\u00f5\u00dc\u0099\t(\u00d7\u007fTH\u00aa\u00be\u0093\u000f\u009d A\"\u0019\u00cc\u008f\u007f\u00b57\u0003\u00ce'Q\u0007\u00fd\u00a9\u000e<\u00c3\u0084\u00d7\u00eeB1~\u00feN\u00da\u00d3F\u00be \u00b0\u00c2B\u00f7L\u00f2`y\u0094\u0011\u00c7a\u009fc\u0085\u00cb\u0080D\u00e0j_E\u0011+\\\u00e8\u00e1c\u00c7\u0082j\u00fa(\u00c6z. \u00b4\u00ba\u000fX\u009e\u0099\u00d1\u0015]\u00bd\u001b\u00f2\u0007\u00b4}\u0084\u00bfZ\u00fc\u0016\u00d8L\u00b0\u0095\u001c\u00cb\u00a6a\u00f5N\u00d4\u009b&\u00bd2 (F\u0093:=\u00b2\u00ba\u009d\u00bc\r\u00ed\u008c\u00f7\u00e7\u00c2\u00d0\u00a3\u00dfi\u00ee\u0085\u00af\u0085\u00d5\u0081\u00af\u00b5\u00fa\u00f1\u00a1\u00d5*3e\u008d=\u00f7u\u008e\u0007g\u0010\u00e5wr\u00f4\\u\u0095\u00c1[\u00ad<\u00d1\u00f6\bb_\u0010\u0085HZ}\u000e\u00ac\u0098\u00fa/6$T\u00ef\u00b2a\u00f8".length();
                            var21_13 = 24;
                            var20_14 = -1;
lbl31:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var20_14;
                                ReflectionUtil157 = var22_11.substring(EnumHolder137, EnumHolder137 + var21_13);
                                RenderUtil08 = -1;
                                break block20;
                                break;
                            }
lbl36:
                            // 1 sources

                            while (true) {
                                var25_9[var23_10++] = PotionsWidget.b(var26_15).intern();
                                if ((var20_14 += var21_13) < var24_12) {
                                    var21_13 = var22_11.charAt(var20_14);
                                    ** continue;
                                }
                                var22_11 = "a\u0089\u00f2\u00b8\u00cd\u00bf\u00be\u00bc\u009d937\u00f0\u0016\u00efs\u0010\u0013\u00f3\u00c8\u00fb\u00e8|0\u00e3L\u00cb\u0099\u00c8XO\u00c6\u00a4";
                                var24_12 = "a\u0089\u00f2\u00b8\u00cd\u00bf\u00be\u00bc\u009d937\u00f0\u0016\u00efs\u0010\u0013\u00f3\u00c8\u00fb\u00e8|0\u00e3L\u00cb\u0099\u00c8XO\u00c6\u00a4".length();
                                var21_13 = 16;
                                var20_14 = -1;
lbl45:
                                // WatermarkWidget sources

                                while (true) {
                                    ItemUtil10 = ++var20_14;
                                    ReflectionUtil157 = var22_11.substring(ItemUtil10, ItemUtil10 + var21_13);
                                    RenderUtil08 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl50:
                            // 1 sources

                            while (true) {
                                var25_9[var23_10++] = PotionsWidget.b(var26_15).intern();
                                if ((var20_14 += var21_13) < var24_12) {
                                    var21_13 = var22_11.charAt(var20_14);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_15 = var18_7.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                        switch (RenderUtil08) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl62:
                            // 1 sources

                            ** continue;
                        }
                    }
                    PotionsWidget.d = var25_9;
                    PotionsWidget.e = new String[11];
                    PotionsWidget.p = new HashMap<K, V>(13);
                    var7_16 = Cipher.getInstance("DES/CBC/NoPadding");
                    v10 = SecretKeyFactory.getInstance("DES");
                    v11 = new byte[8];
                    v12 = v11;
                    v11[0] = (byte)(var27 >>> 56);
                    for (var8_17 = 1; var8_17 < 8; ++var8_17) {
                        v12 = v12;
                        v12[var8_17] = (byte)(var27 << var8_17 * 8 >>> 56);
                    }
                    var7_16.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                    var13_18 = new long[8];
                    var10_19 = 0;
                    var11_20 = "\u00ef\u00d8\u00d4\u0083\u00d7eC\u0093\u00d7\u008f\u0002\u00ab.ItemScroller\u00b8_\u00c0b(a\u00d6\u000b\u0013eh\u00ef\u00df\u00f2\u00ba\u00aa\u00e3\u0098\u008d\u00b8a\u00ac\\\u00a5KK9N<!\u00a0\u00ff\u00cd";
                    var12_21 = "\u00ef\u00d8\u00d4\u0083\u00d7eC\u0093\u00d7\u008f\u0002\u00ab.ItemScroller\u00b8_\u00c0b(a\u00d6\u000b\u0013eh\u00ef\u00df\u00f2\u00ba\u00aa\u00e3\u0098\u008d\u00b8a\u00ac\\\u00a5KK9N<!\u00a0\u00ff\u00cd".length();
                    var9_22 = 0;
                    while (true) {
                        var14_23 = var11_20.substring(var9_22, var9_22 += 8).getBytes("ISO-8859-1");
                        v13 = var13_18;
                        v14 = var10_19++;
                        v15 = ((long)var14_23[0] & 255L) << 56 | ((long)var14_23[1] & 255L) << 48 | ((long)var14_23[WatermarkWidget] & 255L) << 40 | ((long)var14_23[3] & 255L) << 32 | ((long)var14_23[4] & 255L) << 24 | ((long)var14_23[5] & 255L) << 16 | ((long)var14_23[6] & 255L) << 8 | (long)var14_23[7] & 255L;
                        v16 = -1;
                        break block22;
                        break;
                    }
lbl89:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_22 < var12_21) ** continue;
                        var11_20 = "\u00de\u009f\u00a5\u009av\u00c0^C\u009a\u00f6pj|\u00eb\u00b0T";
                        var12_21 = "\u00de\u009f\u00a5\u009av\u00c0^C\u009a\u00f6pj|\u00eb\u00b0T".length();
                        var9_22 = 0;
                        while (true) {
                            var14_23 = var11_20.substring(var9_22, var9_22 += 8).getBytes("ISO-8859-1");
                            v13 = var13_18;
                            v14 = var10_19++;
                            v15 = ((long)var14_23[0] & 255L) << 56 | ((long)var14_23[1] & 255L) << 48 | ((long)var14_23[WatermarkWidget] & 255L) << 40 | ((long)var14_23[3] & 255L) << 32 | ((long)var14_23[4] & 255L) << 24 | ((long)var14_23[5] & 255L) << 16 | ((long)var14_23[6] & 255L) << 8 | (long)var14_23[7] & 255L;
                            v16 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl102:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_22 < var12_21) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_24 = v15;
                var17_25 = var7_16.doFinal(new byte[]{(byte)(var15_24 >>> 56), (byte)(var15_24 >>> 48), (byte)(var15_24 >>> 40), (byte)(var15_24 >>> 32), (byte)(var15_24 >>> 24), (byte)(var15_24 >>> 16), (byte)(var15_24 >>> 8), (byte)var15_24});
                v17 = ((long)var17_25[0] & 255L) << 56 | ((long)var17_25[1] & 255L) << 48 | ((long)var17_25[WatermarkWidget] & 255L) << 40 | ((long)var17_25[3] & 255L) << 32 | ((long)var17_25[4] & 255L) << 24 | ((long)var17_25[5] & 255L) << 16 | ((long)var17_25[6] & 255L) << 8 | (long)var17_25[7] & 255L;
                switch (v16) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl115:
                    // 1 sources

                    ** continue;
                }
            }
            PotionsWidget.j = var13_18;
            PotionsWidget.n = new Integer[8];
            var2_26 = Cipher.getInstance("DES/CBC/NoPadding");
            v18 = SecretKeyFactory.getInstance("DES");
            v19 = new byte[8];
            v20 = v19;
            v19[0] = (byte)(var27 >>> 56);
            for (var3_27 = 1; var3_27 < 8; ++var3_27) {
                v20 = v20;
                v20[var3_27] = (byte)(var27 << var3_27 * 8 >>> 56);
            }
            break block24;
lbl129:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_26.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
        var4_29 = -569712969276170029L;
        var6_30 = var2_26.doFinal(new byte[]{(byte)(var4_29 >>> 56), (byte)(var4_29 >>> 48), (byte)(var4_29 >>> 40), (byte)(var4_29 >>> 32), (byte)(var4_29 >>> 24), (byte)(var4_29 >>> 16), (byte)(var4_29 >>> 8), (byte)var4_29});
        ** while (true)
        var0_28 = ((long)var6_30[0] & 255L) << 56 | ((long)var6_30[1] & 255L) << 48 | ((long)var6_30[WatermarkWidget] & 255L) << 40 | ((long)var6_30[3] & 255L) << 32 | ((long)var6_30[4] & 255L) << 24 | ((long)var6_30[5] & 255L) << 16 | ((long)var6_30[6] & 255L) << 8 | (long)var6_30[7] & 255L;
        PotionsWidget.m = new PotionsWidget((short)var29Fixall, (short)var30_2, var31_3);
        PotionsWidget.V = new ArrayList<E>();
        PotionsWidget.u = new ClickGuiState(Easing.OUT_BACK, var0_28, (short)var32_4, (short)var33_5, var34_6);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x79EF;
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
                throw new RuntimeException("su/catlean/PotionsWidget", exception);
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
            PotionsWidget.e[n11] = PotionsWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PotionsWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PotionsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2941;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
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
                throw new RuntimeException("su/catlean/PotionsWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PotionsWidget.n[n11] = n12;
        }
        return n[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PotionsWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/PotionsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PotionsWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PotionsWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

