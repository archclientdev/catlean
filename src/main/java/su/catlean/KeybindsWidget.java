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
import su.catlean.KeyBind;
import su.catlean.ClickGuiState;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;

public final class KeybindsWidget
extends WidgetBase {
    @NotNull
    public static final KeybindsWidget R;
    @NotNull
    private static final List E;
    @NotNull
    private static final ClickGuiState u;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;

    private KeybindsWidget(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ c;
        long l12 = l11 ^ 0x23F41749076FL;
        long cfr_ignored_0 = 0x1109513CD5C9E474L ^ l11;
        super("keybinds-widget", l12);
    }

    @NotNull
    public final List i() {
        return E;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [75[DOLOOP]], but top level block is 88[SIMPLE_IF_TAKEN]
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

    private static final boolean U(KeyBind _32) {
        int n10;
        block10: {
            block9: {
                CallSite callSite;
                block8: {
                    float f10;
                    ClickGuiState aa2;
                    long l10 = c ^ 0x453FC091771AL;
                    long l11 = l10 ^ 0x24948ED951E4L;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-2954547382285277369L, (long)l10);
                    long cfr_ignoredFixall = 0x66D2BFB4BFC3B01AL ^ l10;
                    Intrinsics.checkNotNullParameter(_32, "it");
                    callSite = callSite2;
                    try {
                        aa2 = _32.t();
                        f10 = _32.i() ? 0.0f : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            aa2.j(f10, l11);
                            n10 = _32.i();
                            if (callSite != null) break block8;
                            if (n10 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        float f11 = _32.t().a() - 0.0f;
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

    private static final boolean B(Function1 function1, Object object) {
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
                            KeybindsWidget.c = KeyCombiner.a(4936906443573529373L, 1906026389962917464L, MethodHandles.lookup().lookupClass()).a(59289770709506L);
                            EnumHolder135 = var27 = KeybindsWidget.c ^ 124656615812973L;
                            Proxy = EnumHolder135 ^ 89422874022958L;
                            var29Fixall = Proxy >>> 8;
                            var31_2 = (int)(Proxy << 56 >>> 56);
                            ShaderManager = EnumHolder135 ^ 50751640003264L;
                            var32_3 = (int)(ShaderManager >>> 48);
                            var33_4 = (int)(ShaderManager << 16 >>> 48);
                            var34_5 = (int)(ShaderManager << 32 >>> 32);
                            KeybindsWidget.i = new HashMap<K, V>(13);
                            var18_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            Internal36 = SecretKeyFactory.getInstance("DES");
                            ReflectionUtil156 = new byte[8];
                            EnumHolder136 = ReflectionUtil156;
                            ReflectionUtil156[0] = (byte)(var27 >>> 56);
                            for (var19_7 = 1; var19_7 < 8; ++var19_7) {
                                EnumHolder136 = EnumHolder136;
                                EnumHolder136[var19_7] = (byte)(var27 << var19_7 * 8 >>> 56);
                            }
                            var18_6.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                            var25_8 = new String[6];
                            var23_9 = 0;
                            var22_10 = "bNy\u00cd\u0099\u00b3\u00f2J[\u007f\u0015\u00c6\u00b8\u00ae\u0096\u00a7 \u00a1G\u00bd\u00b1\u0083\u00d2\u00a6\u009e'\u00e6\u00c4\u000e^\u0000\u00cfI\u0013\u009d[\u00b8\u00cc\u00fbx\u00133|DS\u0017p\u00ecD [\u009b\u0015\u009b\u0099Sb\u00e5D\u00e6\u0097>\u00c4\u00a4\u0080\u00b4\u00d0.\u0000\u00c1\u0003\u00f0\u00aa\u00fe\u0093=&WatermarkWidget\u00d6\u00e0n\u00da\u0010\u0003<z(\u009a\u00c1\u0006\u0082R/\u00b7K*0\f\u00d3";
                            var24_11 = "bNy\u00cd\u0099\u00b3\u00f2J[\u007f\u0015\u00c6\u00b8\u00ae\u0096\u00a7 \u00a1G\u00bd\u00b1\u0083\u00d2\u00a6\u009e'\u00e6\u00c4\u000e^\u0000\u00cfI\u0013\u009d[\u00b8\u00cc\u00fbx\u00133|DS\u0017p\u00ecD [\u009b\u0015\u009b\u0099Sb\u00e5D\u00e6\u0097>\u00c4\u00a4\u0080\u00b4\u00d0.\u0000\u00c1\u0003\u00f0\u00aa\u00fe\u0093=&WatermarkWidget\u00d6\u00e0n\u00da\u0010\u0003<z(\u009a\u00c1\u0006\u0082R/\u00b7K*0\f\u00d3".length();
                            var21_12 = 16;
                            var20_13 = -1;
lbl30:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var20_13;
                                ReflectionUtil157 = var22_10.substring(EnumHolder137, EnumHolder137 + var21_12);
                                RenderUtil08 = -1;
                                break block20;
                                break;
                            }
lbl35:
                            // 1 sources

                            while (true) {
                                var25_8[var23_9++] = KeybindsWidget.b(var26_14).intern();
                                if ((var20_13 += var21_12) < var24_11) {
                                    var21_12 = var22_10.charAt(var20_13);
                                    ** continue;
                                }
                                var22_10 = "z-\u0080\u00a9\u00c6\u00e6\u00b0\u00a8\u00db\u0096bXp{\u00e2\u00e7i\u00be\u0006|\u00a9\u00a4\u0095\u00fe \u001b[\u0090\u00b8\u0092\u0004\u00dc\u00e1R\u0090\u001d\u00c9\u00d2\u00e7\u0007\u00ffL\u00b7f\u009a\u00d5\u00d9\u00f7\u0016!\u008b\u00ac\u00fb1K\u0013\u00bc";
                                var24_11 = "z-\u0080\u00a9\u00c6\u00e6\u00b0\u00a8\u00db\u0096bXp{\u00e2\u00e7i\u00be\u0006|\u00a9\u00a4\u0095\u00fe \u001b[\u0090\u00b8\u0092\u0004\u00dc\u00e1R\u0090\u001d\u00c9\u00d2\u00e7\u0007\u00ffL\u00b7f\u009a\u00d5\u00d9\u00f7\u0016!\u008b\u00ac\u00fb1K\u0013\u00bc".length();
                                var21_12 = 24;
                                var20_13 = -1;
lbl44:
                                // WatermarkWidget sources

                                while (true) {
                                    ItemUtil10 = ++var20_13;
                                    ReflectionUtil157 = var22_10.substring(ItemUtil10, ItemUtil10 + var21_12);
                                    RenderUtil08 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl49:
                            // 1 sources

                            while (true) {
                                var25_8[var23_9++] = KeybindsWidget.b(var26_14).intern();
                                if ((var20_13 += var21_12) < var24_11) {
                                    var21_12 = var22_10.charAt(var20_13);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_14 = var18_6.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                        switch (RenderUtil08) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl61:
                            // 1 sources

                            ** continue;
                        }
                    }
                    KeybindsWidget.d = var25_8;
                    KeybindsWidget.e = new String[6];
                    KeybindsWidget.n = new HashMap<K, V>(13);
                    var7_15 = Cipher.getInstance("DES/CBC/NoPadding");
                    v10 = SecretKeyFactory.getInstance("DES");
                    v11 = new byte[8];
                    v12 = v11;
                    v11[0] = (byte)(var27 >>> 56);
                    for (var8_16 = 1; var8_16 < 8; ++var8_16) {
                        v12 = v12;
                        v12[var8_16] = (byte)(var27 << var8_16 * 8 >>> 56);
                    }
                    var7_15.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                    var13_17 = new long[5];
                    var10_18 = 0;
                    var11_19 = "\u00c6BQM\u00b6\u0082$Q\u00a8d\u00dc\u0099e\u00ef\u00cc_m\u008a\u0097X\u008f\u00ba\u0090\t";
                    var12_20 = "\u00c6BQM\u00b6\u0082$Q\u00a8d\u00dc\u0099e\u00ef\u00cc_m\u008a\u0097X\u008f\u00ba\u0090\t".length();
                    var9_21 = 0;
                    while (true) {
                        var14_22 = var11_19.substring(var9_21, var9_21 += 8).getBytes("ISO-8859-1");
                        v13 = var13_17;
                        v14 = var10_18++;
                        v15 = ((long)var14_22[0] & 255L) << 56 | ((long)var14_22[1] & 255L) << 48 | ((long)var14_22[WatermarkWidget] & 255L) << 40 | ((long)var14_22[3] & 255L) << 32 | ((long)var14_22[4] & 255L) << 24 | ((long)var14_22[5] & 255L) << 16 | ((long)var14_22[6] & 255L) << 8 | (long)var14_22[7] & 255L;
                        v16 = -1;
                        break block22;
                        break;
                    }
lbl88:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_21 < var12_20) ** continue;
                        var11_19 = "\n\u008ej\u00aa\u00ef\u00bd\u00ef\u00e3\u00e01\u00a4\\R\u00d6\u001b\u00b9";
                        var12_20 = "\n\u008ej\u00aa\u00ef\u00bd\u00ef\u00e3\u00e01\u00a4\\R\u00d6\u001b\u00b9".length();
                        var9_21 = 0;
                        while (true) {
                            var14_22 = var11_19.substring(var9_21, var9_21 += 8).getBytes("ISO-8859-1");
                            v13 = var13_17;
                            v14 = var10_18++;
                            v15 = ((long)var14_22[0] & 255L) << 56 | ((long)var14_22[1] & 255L) << 48 | ((long)var14_22[WatermarkWidget] & 255L) << 40 | ((long)var14_22[3] & 255L) << 32 | ((long)var14_22[4] & 255L) << 24 | ((long)var14_22[5] & 255L) << 16 | ((long)var14_22[6] & 255L) << 8 | (long)var14_22[7] & 255L;
                            v16 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl101:
                    // 1 sources

                    while (true) {
                        v13[v14] = v17;
                        if (var9_21 < var12_20) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_23 = v15;
                var17_24 = var7_15.doFinal(new byte[]{(byte)(var15_23 >>> 56), (byte)(var15_23 >>> 48), (byte)(var15_23 >>> 40), (byte)(var15_23 >>> 32), (byte)(var15_23 >>> 24), (byte)(var15_23 >>> 16), (byte)(var15_23 >>> 8), (byte)var15_23});
                v17 = ((long)var17_24[0] & 255L) << 56 | ((long)var17_24[1] & 255L) << 48 | ((long)var17_24[WatermarkWidget] & 255L) << 40 | ((long)var17_24[3] & 255L) << 32 | ((long)var17_24[4] & 255L) << 24 | ((long)var17_24[5] & 255L) << 16 | ((long)var17_24[6] & 255L) << 8 | (long)var17_24[7] & 255L;
                switch (v16) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl114:
                    // 1 sources

                    ** continue;
                }
            }
            KeybindsWidget.j = var13_17;
            KeybindsWidget.m = new Integer[5];
            var2_25 = Cipher.getInstance("DES/CBC/NoPadding");
            v18 = SecretKeyFactory.getInstance("DES");
            v19 = new byte[8];
            v20 = v19;
            v19[0] = (byte)(var27 >>> 56);
            for (var3_26 = 1; var3_26 < 8; ++var3_26) {
                v20 = v20;
                v20[var3_26] = (byte)(var27 << var3_26 * 8 >>> 56);
            }
            break block24;
lbl128:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_25.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
        var4_28 = 746851902798445072L;
        var6_29 = var2_25.doFinal(new byte[]{(byte)(var4_28 >>> 56), (byte)(var4_28 >>> 48), (byte)(var4_28 >>> 40), (byte)(var4_28 >>> 32), (byte)(var4_28 >>> 24), (byte)(var4_28 >>> 16), (byte)(var4_28 >>> 8), (byte)var4_28});
        ** while (true)
        var0_27 = ((long)var6_29[0] & 255L) << 56 | ((long)var6_29[1] & 255L) << 48 | ((long)var6_29[WatermarkWidget] & 255L) << 40 | ((long)var6_29[3] & 255L) << 32 | ((long)var6_29[4] & 255L) << 24 | ((long)var6_29[5] & 255L) << 16 | ((long)var6_29[6] & 255L) << 8 | (long)var6_29[7] & 255L;
        KeybindsWidget.R = new KeybindsWidget(var29Fixall, (byte)var31_2);
        KeybindsWidget.E = new ArrayList<E>();
        KeybindsWidget.u = new ClickGuiState(Easing.OUT_BACK, var0_27, (short)var32_3, (short)var33_4, var34_5);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x756B;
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
                throw new RuntimeException("su/catlean/KeybindsWidget", exception);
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
            KeybindsWidget.e[n11] = KeybindsWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = KeybindsWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/KeybindsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4195;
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
                throw new RuntimeException("su/catlean/KeybindsWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            KeybindsWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = KeybindsWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/KeybindsWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(KeybindsWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(KeybindsWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

