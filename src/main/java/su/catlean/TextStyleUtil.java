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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class TextStyleUtil {
    @NotNull
    public static final TextStyleUtil N;
    private static final char m;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private TextStyleUtil() {
    }

    @NotNull
    public final String i(@NotNull Text t10, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(t10, "t");
        StringBuilder stringBuilder = new StringBuilder();
        int[] nArray = new int[]{(int)TextStyleUtil.b("l", (int)14953, (long)(0x3362867C410A76F6L ^ a10))};
        int[] nArray2 = nArray;
        t10.visit((arg_0, argFixall) -> TextStyleUtil.P(nArray2, stringBuilder, arg_0, argFixall), Style.EMPTY);
        stringBuilder.append((char)TextStyleUtil.b("l", (int)14320, (long)(0x72E9AE73BA8C7B61L ^ a10))).append((char)TextStyleUtil.b("l", (int)21531, (long)(0x607094B2EA191882L ^ a10)));
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)TextStyleUtil.a("d", (int)17469, (long)(0x205750164C3CE86DL ^ a10))));
        return string;
    }

    private final String D(long l10, int n10) {
        long l11;
        block3: {
            Character c10;
            block2: {
                long l12 = l10 = a ^ l10;
                l11 = l12 ^ 0x7AF284C02C67L;
                long l13 = l12 ^ 0x212331E628L;
                Character c11 = this.n(l13, n10);
                CallSite callSite = ReflectionInterop.a("A", (long)-6099564497669240639L, (long)l10);
                try {
                    c10 = c11;
                    if (callSite != null) break block2;
                    if (c10 == null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                c10 = c11;
            }
            return "\u00a7" + c10;
        }
        return this.p(n10, l11);
    }

    /*
     * Exception decompiling
     */
    private final String p(int var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[DOLOOP]], but top level block is 4[SIMPLE_IF_TAKEN]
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

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Character n(long a, int rgb) {
        a = TextStyleUtil.a ^ a;
        var4_3 = ReflectionInterop.a("A", (long)6896626847194922029L, (long)a);
        try {
            EnumHolder135 /* !! */  = rgb & TextStyleUtil.b("l", (int)30879, (long)(5970043646429647571L ^ a));
            if (var4_3 == null) {
            }
            ** GOTO lbl15
        }
        catch (NumberFormatException Proxy) {
            throw new NumberFormatException();
        }
        {
            ** switch (EnumHolder135 /* !! */ )
        }
lbl-1000:
        // 1 sources

        {
            case '\u0000': {
                EnumHolder135 /* !! */  = (char)TextStyleUtil.b("l", (int)16445, (long)(1678477842574731880L ^ a));
lbl15:
                // WatermarkWidget sources

                ShaderManager = Character.valueOf(EnumHolder135 /* !! */ );
                break;
            }
lbl17:
            // 1 sources

            case '\u00aa': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)4413, (long)(6009649485444103029L ^ a)));
                break;
            }
lbl20:
            // 1 sources

            case '\uaa00': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)27804, (long)(8679332206401799872L ^ a)));
                break;
            }
lbl23:
            // 1 sources

            case '\uaaaa': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)8732, (long)(8513293153901676625L ^ a)));
                break;
            }
lbl26:
            // 1 sources

            case '\uaa0000': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)3859, (long)(115571577353348429L ^ a)));
                break;
            }
lbl29:
            // 1 sources

            case '\uaa00aa': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)26420, (long)(5510292648944192878L ^ a)));
                break;
            }
lbl32:
            // 1 sources

            case '\uffaa00': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)5425, (long)(3115278428827205481L ^ a)));
                break;
            }
lbl35:
            // 1 sources

            case '\uaaaaaa': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)13183, (long)(8083661055285106982L ^ a)));
                break;
            }
lbl38:
            // 1 sources

            case '\u555555': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)7787, (long)(7298634285067711551L ^ a)));
                break;
            }
lbl41:
            // 1 sources

            case '\u5555ff': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)12229, (long)(1225249190495257994L ^ a)));
                break;
            }
lbl44:
            // 1 sources

            case '\u55ff55': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)29698, (long)(8137100628790533715L ^ a)));
                break;
            }
lbl47:
            // 1 sources

            case '\u55ffff': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)12080, (long)(6976837302762341743L ^ a)));
                break;
            }
lbl50:
            // 1 sources

            case '\uff5555': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)8699, (long)(1113364083314822061L ^ a)));
                break;
            }
lbl53:
            // 1 sources

            case '\uff55ff': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)16916, (long)(6169485569611294810L ^ a)));
                break;
            }
lbl56:
            // 1 sources

            case '\uffff55': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)2423, (long)(5263950370462049056L ^ a)));
                break;
            }
lbl59:
            // 1 sources

            case '\uffffff': {
                ShaderManager = Character.valueOf((char)TextStyleUtil.b("l", (int)6768, (long)(8975235138379493435L ^ a)));
                break;
            }
lbl62:
            // 1 sources

            default: {
                ShaderManager = null;
            }
        }
        return ShaderManager;
    }

    private static final Optional P(int[] nArray, StringBuilder stringBuilder, Style style, String string) {
        block17: {
            block18: {
                int n10;
                block20: {
                    StringBuilder stringBuilder2;
                    long l10;
                    block19: {
                        int n11;
                        CallSite callSite;
                        long l11;
                        block16: {
                            block15: {
                                int n12;
                                block13: {
                                    block14: {
                                        l11 = a ^ 0x56F67B4871EL;
                                        l10 = l11 ^ 0x1F0FE4FF2CBDL;
                                        long cfr_ignored_0 = 0x38AED8CB8A469AFL ^ l11;
                                        Intrinsics.checkNotNullParameter(style, "style");
                                        CallSite callSite2 = ReflectionInterop.a("A", (long)-7700976429756352840L, (long)l11);
                                        long cfr_ignoredFixall = 0x15F3CFCC67ACF128L ^ l11;
                                        Intrinsics.checkNotNullParameter(string, "asString");
                                        callSite = callSite2;
                                        try {
                                            n12 = ((CharSequence)string).length();
                                            if (callSite != null) break block13;
                                            if (n12 != 0) break block14;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n12 = 1;
                                        break block13;
                                    }
                                    n12 = 0;
                                }
                                try {
                                    if (n12 != 0) {
                                        return Optional.empty();
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                try {
                                    TextColor textColor = style.getColor();
                                    if (textColor == null) break block15;
                                    long cfr_ignored_2 = 0x52D9C43E10CA9846L ^ l11;
                                    n11 = textColor.getRgb() & 0xFFFFFF;
                                    break block16;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n11 = -1;
                        }
                        n10 = n11;
                        try {
                            try {
                                try {
                                    if (callSite != null) break block17;
                                    if (n10 == nArray[0]) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n10 != -1) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            long cfr_ignored_3 = 0x91E901500A597D8L ^ l11;
                            long cfr_ignored_4 = 0x1E23790D0369CB35L ^ l11;
                            stringBuilder2 = stringBuilder.append('\u00a7').append('r');
                            break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    stringBuilder2 = stringBuilder.append(N.D(l10, n10));
                }
                nArray[0] = n10;
            }
            stringBuilder.append(string);
        }
        return Optional.empty();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        TextStyleUtil.a = KeyCombiner.a(7067350985353729107L, 2292006460368129023L, MethodHandles.lookup().lookupClass()).a(124360374435969L);
                        TextStyleUtil.d = new HashMap<K, V>(13);
                        var11 = TextStyleUtil.a ^ 7250033906222L;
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
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "\u00d7\u00d1\u00cf\u00fe\u0006\u00de-G\u00d1\u00bfc*5\u00fei\u001c6\u008a\u008d\u00aa\u00f0\u00e4\u0000\u00f2\u0010V\u009f\u001b\u0006\u00e1\u0082?\u00b8\u00d6`\u00bc&\u0084\r\u008e\u00f3\u0018\u000e\u00d2:\u00ad{#\u0096H\u00d2\u00d4\u00c6\u0099\u00a1\u00de\u00abf\u0015\u00b1\u00a4\u00f6\u0080\u00ca\u00d4] \u0080$\u0095\u008c\u00b0;\u00e7\u00f2(@\u0090\u00a5\u000e?\u00e3\u00d2\u0080y\u00ff\u00b4\u0004\\\u0000b\u00ca\u00b9\n4\u00de\u00ba\f\u0083";
                        var19_6 = "\u00d7\u00d1\u00cf\u00fe\u0006\u00de-G\u00d1\u00bfc*5\u00fei\u001c6\u008a\u008d\u00aa\u00f0\u00e4\u0000\u00f2\u0010V\u009f\u001b\u0006\u00e1\u0082?\u00b8\u00d6`\u00bc&\u0084\r\u008e\u00f3\u0018\u000e\u00d2:\u00ad{#\u0096H\u00d2\u00d4\u00c6\u0099\u00a1\u00de\u00abf\u0015\u00b1\u00a4\u00f6\u0080\u00ca\u00d4] \u0080$\u0095\u008c\u00b0;\u00e7\u00f2(@\u0090\u00a5\u000e?\u00e3\u00d2\u0080y\u00ff\u00b4\u0004\\\u0000b\u00ca\u00b9\n4\u00de\u00ba\f\u0083".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = TextStyleUtil.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00c0yB\u00c7\u00d3\u0087\u00fb\u00f38\u0017~\u00e7A\u00e8\u00df\u0002N\u0003\u0003r\u00e6\u00e7G\u00f1\u00104j\u0003@M\u0005\u00ad\u00d1\u0013\u0018\u00a7\u00fe\u0098\u00e9\u0093\u0090";
                            var19_6 = "\u00c0yB\u00c7\u00d3\u0087\u00fb\u00f38\u0017~\u00e7A\u00e8\u00df\u0002N\u0003\u0003r\u00e6\u00e7G\u00f1\u00104j\u0003@M\u0005\u00ad\u00d1\u0013\u0018\u00a7\u00fe\u0098\u00e9\u0093\u0090".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = TextStyleUtil.a(var21_9).intern();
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
                TextStyleUtil.b = var20_3;
                TextStyleUtil.c = new String[6];
                TextStyleUtil.g = new HashMap<K, V>(13);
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
                var6_12 = new long[26];
                var3_13 = 0;
                var4_14 = "d\u009e])R;\u00b4\u00e4\u00b1\u0097}\u00e08\u00f9\u00c0\u0090y\u000e\u00d4I\u008a\u00fb6n)\u0014.\u00c3q\u0091\u00b8\u00c4\u00beZg\u00cb\u00ef\u00a0\u00d9\u00a2-\u009d\u0095>\u00e2~\u00cb\u00a0A\u00a0\u0094\u00e7D*\u00fa\u00fc+\"I\u0014M$^*\u00d1b}+\u001e\u0017\u0090\u0095\u00d52\u0001\u0001\u00e5\u00b9\u00can\u0007\u00c6\u00fd\u00a5\u0094;#\u008e\u0081 \u00d3\u00a9\u00e0)\\\u009d}\u00dewg3\u001b<\u00bfA ~\u001c\u00a8c\u00a4\u0085g\fOQ\u009d\u0089\u007f\u0013\u00d8\u00b4\u0096\u0089\u00abgY#\u000b\u009b\u00f8\u0005d\u00e3\u0088^,\u001aTPL\u00dc\u00a0\u00a2V+\u00fb\u00e8AJ\u0000\u00cd\u0083(l\u00ee\u001d=\u00c7\u0093\u0004\u008d~{\u00dd(\u00ab\u00b7v\u00c9z\u001c\u0005^\u00e2\u00e3\u00a4/F\u00cc\u00d6#o(\u00a8\u00ef+\u0091\u00f6'\u0082\u0013";
                var5_15 = "d\u009e])R;\u00b4\u00e4\u00b1\u0097}\u00e08\u00f9\u00c0\u0090y\u000e\u00d4I\u008a\u00fb6n)\u0014.\u00c3q\u0091\u00b8\u00c4\u00beZg\u00cb\u00ef\u00a0\u00d9\u00a2-\u009d\u0095>\u00e2~\u00cb\u00a0A\u00a0\u0094\u00e7D*\u00fa\u00fc+\"I\u0014M$^*\u00d1b}+\u001e\u0017\u0090\u0095\u00d52\u0001\u0001\u00e5\u00b9\u00can\u0007\u00c6\u00fd\u00a5\u0094;#\u008e\u0081 \u00d3\u00a9\u00e0)\\\u009d}\u00dewg3\u001b<\u00bfA ~\u001c\u00a8c\u00a4\u0085g\fOQ\u009d\u0089\u007f\u0013\u00d8\u00b4\u0096\u0089\u00abgY#\u000b\u009b\u00f8\u0005d\u00e3\u0088^,\u001aTPL\u00dc\u00a0\u00a2V+\u00fb\u00e8AJ\u0000\u00cd\u0083(l\u00ee\u001d=\u00c7\u0093\u0004\u008d~{\u00dd(\u00ab\u00b7v\u00c9z\u001c\u0005^\u00e2\u00e3\u00a4/F\u00cc\u00d6#o(\u00a8\u00ef+\u0091\u00f6'\u0082\u0013".length();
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
                    var4_14 = "\u008c=\u00ediD:r6\u0080i\u0099l\u0099\u00d1\u0080?";
                    var5_15 = "\u008c=\u00ediD:r6\u0080i\u0099l\u0099\u00d1\u0080?".length();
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
        TextStyleUtil.e = var6_12;
        TextStyleUtil.f = new Integer[26];
        var11 ^ 6800848162521018828L;
        TextStyleUtil.m = (char)167;
        TextStyleUtil.N = new TextStyleUtil();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x15DD;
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
                throw new RuntimeException("su/catlean/TextStyleUtil", exception);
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
            TextStyleUtil.c[n11] = TextStyleUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TextStyleUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TextStyleUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7514;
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
                throw new RuntimeException("su/catlean/TextStyleUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TextStyleUtil.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TextStyleUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TextStyleUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextStyleUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextStyleUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

