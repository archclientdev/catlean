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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder89;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class VoidEsp
extends ModuleBase {
    @NotNull
    public static final VoidEsp l;
    static final KProperty[] z;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final LambdaFn43 X;
    @NotNull
    private static final LambdaFn29 i;
    private static int u;
    @NotNull
    private static List N;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map k;

    private VoidEsp(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xD655705EB1BL;
        long cfr_ignored_0 = 0x5FC62B4656D763A9L ^ l10;
        super(l11, "void-esp", CategoryRegistry.W(), null, 4, null);
    }

    private final EnumHolder89 C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x38A30A2EB350L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder89)((Object)W.k((short)n10, this, z[0], (short)n11, n12));
    }

    private final Color L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1C08B1CA45FCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)X.k((short)n10, this, z[1], (short)n11, n12);
    }

    private final int h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x68261B3C7EADL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n10, this, z[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final void u(int n10, int n11, char c10, int n12) {
        long l10 = ((long)n11 << 32 | (long)c10 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7E9E2856F943L;
        int n13 = (int)(l11 >>> 32);
        int n14 = (int)(l11 << 32 >>> 48);
        int n15 = (int)(l11 << 48 >>> 48);
        i.P(this, n13, z[WatermarkWidget], (short)n14, n10, (short)n15);
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void A(Render3DEvent var1Fixall) {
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

    @Flow
    private final void f(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = b ^ 0x586DEE892D5FL;
        long l11 = l10 ^ 0x6D8A4A721799L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 32);
        N = this.y(n10, n11);
    }

    /*
     * Exception decompiling
     */
    private final List y(int var1Fixall, int var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        VoidEsp.b = KeyCombiner.a(-5360022600725897004L, 1693616824223940812L, MethodHandles.lookup().lookupClass()).a(48657270515398L);
                        EnumHolder135 = var20 = VoidEsp.b ^ 16554461236203L;
                        var22Fixall = EnumHolder135 ^ 138139688976710L;
                        var24_2 = EnumHolder135 ^ 115350940354675L;
                        var26_3 = EnumHolder135 ^ 93134717647756L;
                        var28_4 = EnumHolder135 ^ 119393969451682L;
                        VoidEsp.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[14];
                        var16_8 = 0;
                        var15_9 = "+\u00dd\u00c0\u00f7?\u00fa\rL\u00ad\u0019\u00a1\u008eBA\u00eeK\u00ae\\\u00bbRy\u00d7\u00ec\u00a7\u00bcM\u00ff\u00ef{\u00b2\u0099\u00e3\u0003*\u00fb)\u00a34u9\u0017\u00f1%\u009c\u0084\u0018~\u00db\u0010Z\u00027\u0016u\u00db[>x\u0092<\u00f5\u0014ik\u00e5\u0010\u00f1\u0010|9+p\u00f3\u00c8\u0005j\u00b8\u0094\u008f\u00b9\u00ea\u009b\u0010\u00b8y\u00fe_:Q\u00b8\u0099\u00ef\u00cba\u00a5\u00a7\u00a0\u008d\b T\u00b5<Q\u00de\u00b8s\u00ea-\u0086\u0015\u0004N\u0097\u00e91\u0098\u008c^8{*/]P\u001c\u00d8(\u008fe\u00b4\u00c9\u0010\u00ec\u0010+\u00fa]\u00e0\u00ca\u00efc\u0003o\u00af\u0089\u00f5@\u00b2 \u00fb.T\u00ceH\u00d9\u00ef\u00bd\u00a7\u00dcF\u00ea}>\u00d0i\u00bc\u00ea;\u00f3\u00f2\u0011N\u00be\u00ec\u00a4,\u001f\r1\rF\u0010d{u\u0099\u00a0L\u001d(k\u0090\u00d8\u00a2\u00d4\u00f17\u00b30\u00c9\u00b7\u0084)Vm\u0086\u00d8O\u000e\u00e5\u0092\u0095\u00d2M~l\u00fd\u008f\u0019\u00ee\u00c9\u001c\u0082\u00e1Y\u00af\u0018V\u00fc\"\u00e7vS\u00ec\u00f9K\u00a1\u001f8\u0000\u009cSy\u0093\u00b5N\u00f9\u0018\u007f\u001d\u00dan\u0086\u00d5\u00bd{\u00f6\u0092\u009b+^\u00a8\u0091\u00d1s=N\u0007K\u00ae\u009c\u00e6 \n\u009b\u00f9t\u0003F\u00c1Y~X)\u00a8v\u0007\u00e4F\u00eb\u00da\u009e\u00b2|9\u0085\u0087\u00be\u008a\u00aa\u00f9l\u0007\u00c3F\u0010\u00f5r\u0089l\u00c2\u00e3\u00f3\u0014\u00b7\u00e3\u00f9-4\u0084\u007f/";
                        var17_10 = "+\u00dd\u00c0\u00f7?\u00fa\rL\u00ad\u0019\u00a1\u008eBA\u00eeK\u00ae\\\u00bbRy\u00d7\u00ec\u00a7\u00bcM\u00ff\u00ef{\u00b2\u0099\u00e3\u0003*\u00fb)\u00a34u9\u0017\u00f1%\u009c\u0084\u0018~\u00db\u0010Z\u00027\u0016u\u00db[>x\u0092<\u00f5\u0014ik\u00e5\u0010\u00f1\u0010|9+p\u00f3\u00c8\u0005j\u00b8\u0094\u008f\u00b9\u00ea\u009b\u0010\u00b8y\u00fe_:Q\u00b8\u0099\u00ef\u00cba\u00a5\u00a7\u00a0\u008d\b T\u00b5<Q\u00de\u00b8s\u00ea-\u0086\u0015\u0004N\u0097\u00e91\u0098\u008c^8{*/]P\u001c\u00d8(\u008fe\u00b4\u00c9\u0010\u00ec\u0010+\u00fa]\u00e0\u00ca\u00efc\u0003o\u00af\u0089\u00f5@\u00b2 \u00fb.T\u00ceH\u00d9\u00ef\u00bd\u00a7\u00dcF\u00ea}>\u00d0i\u00bc\u00ea;\u00f3\u00f2\u0011N\u00be\u00ec\u00a4,\u001f\r1\rF\u0010d{u\u0099\u00a0L\u001d(k\u0090\u00d8\u00a2\u00d4\u00f17\u00b30\u00c9\u00b7\u0084)Vm\u0086\u00d8O\u000e\u00e5\u0092\u0095\u00d2M~l\u00fd\u008f\u0019\u00ee\u00c9\u001c\u0082\u00e1Y\u00af\u0018V\u00fc\"\u00e7vS\u00ec\u00f9K\u00a1\u001f8\u0000\u009cSy\u0093\u00b5N\u00f9\u0018\u007f\u001d\u00dan\u0086\u00d5\u00bd{\u00f6\u0092\u009b+^\u00a8\u0091\u00d1s=N\u0007K\u00ae\u009c\u00e6 \n\u009b\u00f9t\u0003F\u00c1Y~X)\u00a8v\u0007\u00e4F\u00eb\u00da\u009e\u00b2|9\u0085\u0087\u00be\u008a\u00aa\u00f9l\u0007\u00c3F\u0010\u00f5r\u0089l\u00c2\u00e3\u00f3\u0014\u00b7\u00e3\u00f9-4\u0084\u007f/".length();
                        var14_11 = 48;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = VoidEsp.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00fd\u0018)-7\u000eZ_c\u00fd6\u0081\u0084;\u00df\u00ae\u0018\u00cfNmY\u00f3\u00b0\u00e8\u00d6\u001b&\u00e9*t\u0012\u00c1\u008c\u00cdV\u00f4\u00eaM\u00b2\u00f1\u00b2";
                            var17_10 = "\u00fd\u0018)-7\u000eZ_c\u00fd6\u0081\u0084;\u00df\u00ae\u0018\u00cfNmY\u00f3\u00b0\u00e8\u00d6\u001b&\u00e9*t\u0012\u00c1\u008c\u00cdV\u00f4\u00eaM\u00b2\u00f1\u00b2".length();
                            var14_11 = 16;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = VoidEsp.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                VoidEsp.c = var18_7;
                VoidEsp.d = new String[14];
                VoidEsp.k = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[7];
                var3_17 = 0;
                var4_18 = "\u0080\u007f\u00c4\u00b4W\u00e2TjX\u00a6[\u00cdX\u00d3\u001f\u008d\rXF\u00f9*\u0084#\u0013*\u00ado\u00af\u009b\u00dae\u00c6\u00b2:\u00aa('\u0080\u0094\u00b5";
                var5_19 = "\u0080\u007f\u00c4\u00b4W\u00e2TjX\u00a6[\u00cdX\u00d3\u001f\u008d\rXF\u00f9*\u0084#\u0013*\u00ado\u00af\u009b\u00dae\u00c6\u00b2:\u00aa('\u0080\u0094\u00b5".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\n\u00d0\u0098\u0092D\u0013w-\u009a\u00b27\u00f3\u0015ow\u008d";
                    var5_19 = "\n\u00d0\u0098\u0092D\u0013w-\u009a\u00b27\u00f3\u0015ow\u008d".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        VoidEsp.f = var6_16;
        VoidEsp.g = new Integer[7];
        var30_24 = new KProperty[3];
        2215106404763965153L ^ var20;
        2062408861430183753L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(VoidEsp.class, "mode", "getMode()Lsu/catlean/EnumHolder89;", 0));
        180041536428990069L ^ var20;
        644922176582546684L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(VoidEsp.class, "color", "getColor()Ljava/awt/Color;", 0));
        3332432166674122184L ^ var20;
        7585074967381311696L ^ var20;
        var30_24[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(VoidEsp.class, "range", "getRange()I", 0));
        VoidEsp.z = var30_24;
        VoidEsp.l = new VoidEsp(var26_3);
        6868458919225584453L ^ var20;
        2558337601636744663L ^ var20;
        VoidEsp.W = SettingFactory.M((ModuleApi)VoidEsp.l, "mode", EnumHolder89.CROSS, null, null, 12, null, var24_2);
        v16 = VoidEsp.l;
        1447976218939155465L ^ var20;
        v17 = Color.WHITE;
        5898337265678266601L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "WHITE");
        6743214537964027332L ^ var20;
        VoidEsp.X = SettingFactory.F(v16, "color", v17, null, null, 12, var28_4, null);
        1237205173821149222L ^ var20;
        7158304388898993192L ^ var20;
        9099735863951601257L ^ var20;
        3669972089764178295L ^ var20;
        VoidEsp.i = SettingFactory.o(VoidEsp.l, "range", 10, new IntRange(1, 64), var22Fixall, null, null, 24, null);
        VoidEsp.N = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1499;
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
                throw new RuntimeException("su/catlean/VoidEsp", exception);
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
            VoidEsp.d[n11] = VoidEsp.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = VoidEsp.a(n10, l10);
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
            throw new RuntimeException("su/catlean/VoidEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7AE8;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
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
                throw new RuntimeException("su/catlean/VoidEsp", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            VoidEsp.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = VoidEsp.b(n10, l10);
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
            throw new RuntimeException("su/catlean/VoidEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidEsp.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(VoidEsp.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

