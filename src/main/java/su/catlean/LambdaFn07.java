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

import java.io.File;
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
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil37;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ReflectionInterop;
import su.catlean.WidgetConfig;
import su.catlean.Mc;
import su.catlean.ReflectionUtil161;

public final class LambdaFn07
extends ReflectionUtil37 {
    @NotNull
    private final ReflectionUtil161 P;
    @NotNull
    private final File k;
    public WidgetConfig h;
    public List d;
    private static int[] F;
    private static final long b;
    private static final String[] e;
    private static final String[] g;
    private static final Map j;
    private static final long[] o;
    private static final Integer[] p;
    private static final Map q;

    public LambdaFn07(@NotNull Json json, long a10, @NotNull ReflectionUtil161 sharedSource) {
        long l10 = (a10 = b ^ a10) ^ 0x5EA854E36167L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(json, (String)((Object)LambdaFn07.b("w", (int)20779, (long)(0x16365DCE48B4353DL ^ a10))));
        Intrinsics.checkNotNullParameter(sharedSource, (String)((Object)LambdaFn07.b("w", (int)13212, (long)(0x6ECFBDEDE0FE578CL ^ a10))));
        super(n10, (char)n11, json, (char)n12);
        this.P = sharedSource;
        this.k = new File(ReflectionUtil87.e(), (String)((Object)LambdaFn07.b("w", (int)24664, (long)(0x4525462A0B96044BL ^ a10))));
    }

    @Override
    @NotNull
    public File K() {
        return this.k;
    }

    @NotNull
    public final WidgetConfig a(long l10) {
        l10 = b ^ l10;
        try {
            WidgetConfig ru2 = this.h;
            if (ru2 != null) {
                return ru2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)LambdaFn07.b("w", (int)23101, (long)(0x2A5A6E78B8F0184BL ^ l10))));
        return null;
    }

    public final void p(byte a10, @NotNull WidgetConfig ru2, long a11) {
        long l10 = ((long)a10 << 56 | a11 << 8 >>> 8) ^ b;
        Intrinsics.checkNotNullParameter(ru2, (String)((Object)LambdaFn07.b("w", (int)27638, (long)(0x3E45618956519E3BL ^ l10))));
        this.h = ru2;
    }

    @NotNull
    public final List h(long l10) {
        l10 = b ^ l10;
        try {
            List list = this.d;
            if (list != null) {
                return list;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)LambdaFn07.b("w", (int)18309, (long)(0x3F1A84E78D00DF73L ^ l10))));
        return null;
    }

    public final void G(@NotNull List list, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)LambdaFn07.b("w", (int)10415, (long)(0x340EC974F927F605L ^ a10))));
        this.d = list;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void N(long var1Fixall) {
        block46: {
            block45: {
                block44: {
                    EnumHolder135 = var1Fixall;
                    var3_2 = EnumHolder135 ^ 50428096119625L;
                    var5_3 = EnumHolder135 ^ 140571563087440L;
                    var7_4 = EnumHolder135 ^ 1631170957315L;
                    var9_5 = EnumHolder135 ^ 67186627537112L;
                    Proxy = EnumHolder135 ^ 30843752725359L;
                    var11_6 = (int)(Proxy >>> 56);
                    var12_7 = Proxy << 8 >>> 8;
                    ShaderManager = ReflectionInterop.a("A", (long)47364984068776127L, (long)var1Fixall);
                    this.K().mkdirs();
                    var33_8 = this;
                    var15_9 = ShaderManager;
                    try {
                        block39: {
                            block40: {
                                block37: {
                                    block38: {
                                        block36: {
                                            block47: {
                                                var16_10 = this;
                                                var34_11 = var33_8;
                                                var17_12 = false;
                                                Internal36 = var16_10.K().exists();
                                                if (var15_9 == false) break block36;
                                                if (!Internal36) ** GOTO lbl50
                                                break block47;
                                                catch (Exception ReflectionUtil156) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block48: {
                                                    EnumHolder136 = var16_10.K();
                                                    if (var15_9 == false) break block37;
                                                    break block48;
                                                    catch (Exception EnumHolder137) {
                                                        throw new Exception();
                                                    }
                                                }
                                                Internal36 = EnumHolder136.isDirectory();
                                            }
                                            catch (Exception ReflectionUtil157) {
                                                throw new Exception();
                                            }
                                        }
                                        try {
                                            if (Internal36) break block38;
lbl50:
                                            // WatermarkWidget sources

                                            RenderUtil08 = (List<T>)new ArrayList<E>();
                                            break block39;
                                        }
                                        catch (Exception ItemUtil10) {
                                            throw new Exception();
                                        }
                                    }
                                    EnumHolder136 = var16_10.K();
                                }
                                var18_15 = EnumHolder136.listFiles();
                                try {
                                    v10 = var18_15;
                                    if (var15_9 == false) break block40;
                                    if (v10 == null) ** break block41
                                }
                                catch (Exception v11) {
                                    throw new Exception();
                                }
                                v10 = var18_15;
                            }
                            var19_18 = v10;
                            var20_20 = false;
                            var21_23 = var19_18;
                            var22_26 = new ArrayList<E>();
                            var23_28 = false;
                            var24_30 = 0;
                            var25_31 = var21_23.length;
                            while (var24_30 < var25_31) {
                                block42: {
                                    block49: {
                                        block43: {
                                            block50: {
                                                var27_34 = var26_33 /* !! */  = var21_23[var24_30];
                                                var28_35 = false;
                                                Intrinsics.checkNotNull(var27_34);
                                                v12 = var15_9;
                                                if (var1Fixall < 0L) ** GOTO lbl89
                                                if (v12 == false) ** break block41
                                                v12 = var15_9;
lbl89:
                                                // WatermarkWidget sources

                                                if (var1Fixall <= 0L) break block42;
                                                if (v12 == false) break block49;
                                                break block50;
                                                catch (Exception v13) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block51: {
                                                    if (!Intrinsics.areEqual(FilesKt.getExtension(var27_34), LambdaFn07.b("w", (int)6226, (long)(2430459556804103004L ^ var1Fixall)))) break block43;
                                                    break block51;
                                                    catch (Exception v14) {
                                                        throw new Exception();
                                                    }
                                                }
                                                var22_26.add((File)var26_33 /* !! */ );
                                            }
                                            catch (Exception v15) {
                                                throw new Exception();
                                            }
                                        }
                                        ++var24_30;
                                    }
                                    v12 = var15_9;
                                }
                                if (v12 != false) continue;
                                break;
                            }
                            var20_21 = (List)var22_26;
                            var21_24 = false;
                            var22_26 = var20_21;
                            var23_29 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var20_21, (int)LambdaFn07.d("u", (int)8590, (long)(7270233129416063518L ^ var1Fixall))));
                            var24_30 = 0;
                            if (var1Fixall > 0L) {
                                var25_32 = var22_26.iterator();
                                block27: while (var25_32.hasNext()) {
                                    var27_34 = var26_33 /* !! */  = var25_32.next();
                                    var29_36 = var23_29;
                                    var28_35 = false;
                                    var30_37 = ReflectionUtil37.D((ReflectionUtil37)var16_10);
                                    Intrinsics.checkNotNull(var27_34);
                                    var31_38 = FilesKt.readText$default(var27_34, null, 1, null);
                                    var32_39 = false;
                                    try {
                                        var30_37.getSerializersModule();
                                        var29_36.add(var30_37.decodeFromString(WidgetConfig.Z.Q(), var31_38));
                                        do {
                                            v16 = var15_9;
                                            if (var1Fixall > 0L) {
                                                if (v16 == false) ** break block41
                                                v16 = var15_9;
                                            }
                                            if (v16 != false) continue block27;
                                        } while (var1Fixall <= 0L);
                                        break;
                                    }
                                    catch (Exception v17) {
                                        throw new Exception();
                                    }
                                }
                                var20_21 = CollectionsKt.toMutableList((List)var23_29);
                                try {
                                    RenderUtil08 = var20_21;
                                    if (var15_9 == false) break block39;
                                    if (RenderUtil08 == null) ** break block41
                                }
                                catch (Exception v18) {
                                    throw new Exception();
                                }
                                RenderUtil08 = var20_21;
                            } else {
                                RenderUtil08 = new ArrayList<E>();
                            }
                        }
                        v19 = var34_11;
                        var16_10 = RenderUtil08;
                    }
                    catch (Exception var17_13) {
                        v19 = var33_8;
                        Mc.T().warn((String)LambdaFn07.b("w", (int)4172, (long)(7175147317792113473L ^ var1Fixall)));
                        var16_10 = new ArrayList<E>();
                    }
                    v19.G((List)var16_10, var7_4);
                    var17_14 = this.h(var5_3);
                    var33_8 = this;
                    var18_16 = false;
                    var19_18 = var17_14.iterator();
                    block29: while (var19_18.hasNext()) {
                        v20 = var19_18.next();
                        block30: while (true) {
                            v21 = var20_22 = v20;
                            do {
                                var21_25 = v21;
                                var22_27 = false;
                                if (!Intrinsics.areEqual(var21_25.X(), this.P.A(var3_2).A())) continue block29;
                                v20 = var20_22;
                                if (var1Fixall < 0L) continue block30;
                            } while (var15_9 == false);
                            break;
                        }
                        break block44;
                    }
                    v20 = null;
                }
                try {
                    try {
                        v22 = var33_8;
                        v23 = v20;
                        if (var15_9 == false) break block45;
                        v24 = v23;
                        if (v23 != null) break block46;
                    }
                    catch (Exception v25) {
                        throw new Exception();
                    }
                    v23 = new WidgetConfig(this.P.A(var3_2).A(), null, WatermarkWidget, var9_5, null);
                }
                catch (Exception v26) {
                    throw new Exception();
                }
            }
            var18_17 = var17_14 = v23;
            var33_8 = v22;
            var19_19 = false;
            this.h(var5_3).add(var18_17);
            v22 = var33_8;
            v24 = var17_14;
        }
        var14_40 = v24;
        v22.p((byte)var11_6, var14_40, var12_7);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x645F1AE5A9E5L;
        Iterable iterable = this.h(l11);
        boolean bl2 = false;
        CallSite callSite = ReflectionInterop.a("A", (long)-63791783468409078L, (long)l10);
        block2: for (Object t10 : iterable) {
            Object object;
            WidgetConfig ru2 = (WidgetConfig)t10;
            boolean bl3 = false;
            Object object2 = object = new File(this.K(), ru2.X() + (String)((Object)LambdaFn07.b("w", (int)21631, (long)(0x25BE16AAFCA7B8CBL ^ l10))));
            boolean bl4 = false;
            ((File)object2).createNewFile();
            File file = object;
            object = this.M();
            object2 = ru2;
            bl4 = false;
            try {
                ((Json)object).getSerializersModule();
                FilesKt.writeText$default(file, ((Json)object).encodeToString(WidgetConfig.Z.Q(), object2), null, WatermarkWidget, null);
                do {
                    CallSite callSite2 = callSite;
                    if (l10 > 0L) {
                        if (callSite2 == false) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 != false) continue block2;
                } while (l10 <= 0L);
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    /*
     * Exception decompiling
     */
    public final void t(@NotNull List widgets, @NotNull String RotationUtil, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [5[UNCONDITIONALDOLOOP]], but top level block is 6[WHILELOOP]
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

    private static final boolean Y(String string, WidgetConfig ru2) {
        long l10 = b ^ 0x997B2862C1BL;
        long cfr_ignored_0 = 0x4F85777E260148F6L ^ l10;
        Intrinsics.checkNotNullParameter(ru2, "it");
        return Intrinsics.areEqual(ru2.X(), string);
    }

    private static final boolean l(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    public static void U(int[] nArray) {
        F = nArray;
    }

    public static int[] U() {
        return F;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        LambdaFn07.b = KeyCombiner.a(7973320206331187229L, 8869485646769119807L, MethodHandles.lookup().lookupClass()).a(217844280394803L);
                        var20 = LambdaFn07.b ^ 107331680425253L;
                        LambdaFn07.j = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-8545232796569855650L, (long)var20);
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
                        var18_3 = new String[13];
                        var16_4 = 0;
                        var15_5 = "\u009e\u008e\u00f3\u0010\u0001\u00ea\u00d0\u0081\u00d8\u00b8\u001f\u00e6\u0003\u0000U\u00ebp*j\u00c61\u0080\u00ecX\u00a9)_\u00b1\u00c7\u00e2\u00c2J\u0010gF\u00ae\u0085y\u00866\u001f\u0097o\u00ccM\u00b7\u00a2\u00bdY\u0010\u00dc\u0003\u00d3@\u00b8O\u000fl9\u00d9\u0001\u00b0\u000ba5\u00ae\u0010r\u00e6\u00ff\u00bb\u00f3\u00a6\u00b7\u0092\u00d8\u001f\u00b6m\u00a7\u008e\u001a\u00ce\u0010\u00b4\u0081\u00a2Fg\u00f9\r\u00e6\u0094Z\u0001\u001d\u00a7s\u00dd\u00fd\u0010w\u00b9\bH\u001f\u008d\u00c7\u00da\u0094`\u00db\u0002\u0002\u00a5\u00b9\u00e3\u0010\u0091\u00c0X\u00c8y\u0014\u00ed\u00fe\u00e6\u00b8\u00c9\u00d9)\u00c0\u00e9j\u0010\u00e9\"P\u0003ko\u00c7\u00f7\u0081\u0010\u00fe\u0000\u00e1)\u0016\u0091\u0010\u00c2S\u009c\rF\u00c4\u00f7\u00ed\u00ee\u00146\u001e\u00f2*\u00fe\u00fe`\u00a0\u00a3\u00cb\u00e2\u00f54=p\u00e2\u0011a\u0013\u0093qa\t\u00ab.3bL\u00a6\u00b8\OBFSTR\\\u00bd6\u00e1\u00ef\u0098C5\u001d>\u00f5jjQ\u0090\u0019\u00a4\u00e7\u00e5\u00183\u00a0x8\u00f3\u000e\u00ef\u00aeu\u00d8@O\u008e\u00cd\u00dc)Lj(\u00b0\u0015\u0000\u00b5\u00e85\u0017\u0083[\u0087\u0018\u00db\u00a7\u0005}\u00d4\u00e9+f3\u00e1\u00c1\u00e5\u00a3\u00bdN\u008c\u00de\u008e\u0088\u00e7\u0005\u0010\n\u0013G\u00fc\u00d4@$5\u008d\u0096\u00a5+D\u0081\u00ad\u001b";
                        var17_6 = "\u009e\u008e\u00f3\u0010\u0001\u00ea\u00d0\u0081\u00d8\u00b8\u001f\u00e6\u0003\u0000U\u00ebp*j\u00c61\u0080\u00ecX\u00a9)_\u00b1\u00c7\u00e2\u00c2J\u0010gF\u00ae\u0085y\u00866\u001f\u0097o\u00ccM\u00b7\u00a2\u00bdY\u0010\u00dc\u0003\u00d3@\u00b8O\u000fl9\u00d9\u0001\u00b0\u000ba5\u00ae\u0010r\u00e6\u00ff\u00bb\u00f3\u00a6\u00b7\u0092\u00d8\u001f\u00b6m\u00a7\u008e\u001a\u00ce\u0010\u00b4\u0081\u00a2Fg\u00f9\r\u00e6\u0094Z\u0001\u001d\u00a7s\u00dd\u00fd\u0010w\u00b9\bH\u001f\u008d\u00c7\u00da\u0094`\u00db\u0002\u0002\u00a5\u00b9\u00e3\u0010\u0091\u00c0X\u00c8y\u0014\u00ed\u00fe\u00e6\u00b8\u00c9\u00d9)\u00c0\u00e9j\u0010\u00e9\"P\u0003ko\u00c7\u00f7\u0081\u0010\u00fe\u0000\u00e1)\u0016\u0091\u0010\u00c2S\u009c\rF\u00c4\u00f7\u00ed\u00ee\u00146\u001e\u00f2*\u00fe\u00fe`\u00a0\u00a3\u00cb\u00e2\u00f54=p\u00e2\u0011a\u0013\u0093qa\t\u00ab.3bL\u00a6\u00b8\OBFSTR\\\u00bd6\u00e1\u00ef\u0098C5\u001d>\u00f5jjQ\u0090\u0019\u00a4\u00e7\u00e5\u00183\u00a0x8\u00f3\u000e\u00ef\u00aeu\u00d8@O\u008e\u00cd\u00dc)Lj(\u00b0\u0015\u0000\u00b5\u00e85\u0017\u0083[\u0087\u0018\u00db\u00a7\u0005}\u00d4\u00e9+f3\u00e1\u00c1\u00e5\u00a3\u00bdN\u008c\u00de\u008e\u0088\u00e7\u0005\u0010\n\u0013G\u00fc\u00d4@$5\u008d\u0096\u00a5+D\u0081\u00ad\u001b".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = LambdaFn07.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u009cq\u0012:\u007ff\u00b5[\u00f7\u00d0]\u00e4\"J\u00cb\u00da\u0010\u001a\u00db\u00cf${\u0093)\u001b\u00ab\r\u00d2\u00eft\u0099dq";
                            var17_6 = "\u009cq\u0012:\u007ff\u00b5[\u00f7\u00d0]\u00e4\"J\u00cb\u00da\u0010\u001a\u00db\u00cf${\u0093)\u001b\u00ab\r\u00d2\u00eft\u0099dq".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = LambdaFn07.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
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
                LambdaFn07.e = var18_3;
                LambdaFn07.g = new String[13];
                LambdaFn07.q = new HashMap<K, V>(13);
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
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00bb\u0001[\u00c5\u00bf\u001d\u00fb\u00f1\u001ch\u00c0\u00e2\u00a6\u009e\u00f0\u00a7";
                var5_15 = "\u00bb\u0001[\u00c5\u00bf\u001d\u00fb\u00f1\u001ch\u00c0\u00e2\u00a6\u009e\u00f0\u00a7".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        LambdaFn07.o = var6_12;
        LambdaFn07.p = new Integer[WatermarkWidget];
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x123B;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn07", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            LambdaFn07.g[n11] = LambdaFn07.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn07.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5AAF;
        if (p[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = o[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn07", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn07.p[n11] = n12;
        }
        return p[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn07.d(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn07" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn07.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn07.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

