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
import java.util.Iterator;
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
import su.catlean.ServiceConfig;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil87;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil161;

public final class LambdaFn06
extends ReflectionUtil37 {
    @NotNull
    private final ReflectionUtil161 O;
    @NotNull
    private final File M;
    public List v;
    public ServiceConfig g;
    private static String[] R;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map h;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map o;

    public LambdaFn06(long a10, @NotNull Json json, @NotNull ReflectionUtil161 sharedSource) {
        long l10 = (a10 = b ^ a10) ^ 0x5B6690A8B60FL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(json, (String)((Object)LambdaFn06.b("p", (int)11628, (long)(0x332E1D825AAC9F30L ^ a10))));
        Intrinsics.checkNotNullParameter(sharedSource, (String)((Object)LambdaFn06.b("p", (int)31602, (long)(0x7D89C1F8A6294929L ^ a10))));
        super(n10, (char)n11, json, (char)n12);
        this.O = sharedSource;
        this.M = new File(ReflectionUtil87.e(), (String)((Object)LambdaFn06.b("p", (int)11718, (long)(0x5ECF24C4D54C1F9BL ^ a10))));
    }

    @Override
    @NotNull
    public File K() {
        return this.M;
    }

    @NotNull
    public final List T(long l10) {
        l10 = b ^ l10;
        try {
            List list = this.v;
            if (list != null) {
                return list;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)LambdaFn06.b("p", (int)24534, (long)(0xA44DA49F475F70L ^ l10))));
        return null;
    }

    public final void b(long a10, @NotNull List list) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)LambdaFn06.b("p", (int)7553, (long)(0x3AC715875278E99BL ^ a10))));
        this.v = list;
    }

    @NotNull
    public final ServiceConfig S(long l10) {
        l10 = b ^ l10;
        try {
            ServiceConfig hs2 = this.g;
            if (hs2 != null) {
                return hs2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)LambdaFn06.b("p", (int)10166, (long)(0x23D803A738C6BF8L ^ l10))));
        return null;
    }

    public final void n(int a10, char a11, char a12, @NotNull ServiceConfig hs2) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        Intrinsics.checkNotNullParameter(hs2, (String)((Object)LambdaFn06.b("p", (int)13737, (long)(0x11ECE0D1D9FF07E6L ^ l10))));
        this.g = hs2;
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
                    var3_2 = EnumHolder135 ^ 51438393645149L;
                    var5_3 = EnumHolder135 ^ 50428096119625L;
                    Proxy = EnumHolder135 ^ 36518129068727L;
                    var7_4 = (int)(Proxy >>> 32);
                    var8_5 = (int)(Proxy << 32 >>> 48);
                    var9_6 = (int)(Proxy << 48 >>> 48);
                    var10_7 = EnumHolder135 ^ 123579816062176L;
                    var12_8 = EnumHolder135 ^ 48884297334676L;
                    ShaderManager = ReflectionInterop.a("A", (long)47364984068776127L, (long)var1Fixall);
                    this.K().mkdirs();
                    var15_9 = ShaderManager;
                    var33_10 = this;
                    try {
                        block39: {
                            block40: {
                                block37: {
                                    block38: {
                                        block36: {
                                            block47: {
                                                var16_11 = this;
                                                var34_12 = var33_10;
                                                var17_13 = false;
                                                Internal36 = var16_11.K().exists();
                                                if (var15_9 == false) break block36;
                                                if (!Internal36) ** GOTO lbl51
                                                break block47;
                                                catch (Exception ReflectionUtil156) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block48: {
                                                    EnumHolder136 = var16_11.K();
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
lbl51:
                                            // WatermarkWidget sources

                                            RenderUtil08 = (List<T>)new ArrayList<E>();
                                            break block39;
                                        }
                                        catch (Exception ItemUtil10) {
                                            throw new Exception();
                                        }
                                    }
                                    EnumHolder136 = var16_11.K();
                                }
                                var18_16 = EnumHolder136.listFiles();
                                try {
                                    v10 = var18_16;
                                    if (var15_9 == false) break block40;
                                    if (v10 == null) ** break block41
                                }
                                catch (Exception v11) {
                                    throw new Exception();
                                }
                                v10 = var18_16;
                            }
                            var19_19 = v10;
                            var20_21 = false;
                            var21_24 = var19_19;
                            var22_27 = new ArrayList<E>();
                            var23_29 = false;
                            var24_31 = 0;
                            var25_32 = var21_24.length;
                            while (var24_31 < var25_32) {
                                block42: {
                                    block49: {
                                        block43: {
                                            block50: {
                                                var27_35 = var26_34 /* !! */  = var21_24[var24_31];
                                                var28_36 = false;
                                                Intrinsics.checkNotNull(var27_35);
                                                v12 = var15_9;
                                                if (var1Fixall <= 0L) ** GOTO lbl90
                                                if (v12 == false) ** break block41
                                                v12 = var15_9;
lbl90:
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
                                                    if (!Intrinsics.areEqual(FilesKt.getExtension(var27_35), LambdaFn06.b("p", (int)24458, (long)(8034962773841005985L ^ var1Fixall)))) break block43;
                                                    break block51;
                                                    catch (Exception v14) {
                                                        throw new Exception();
                                                    }
                                                }
                                                var22_27.add((File)var26_34 /* !! */ );
                                            }
                                            catch (Exception v15) {
                                                throw new Exception();
                                            }
                                        }
                                        ++var24_31;
                                    }
                                    v12 = var15_9;
                                }
                                if (v12 != false) continue;
                                break;
                            }
                            var20_22 = (List)var22_27;
                            var21_25 = false;
                            var22_27 = var20_22;
                            var23_30 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var20_22, (int)LambdaFn06.d("c", (int)21739, (long)(5270383009566737603L ^ var1Fixall))));
                            var24_31 = 0;
                            if (var1Fixall >= 0L) {
                                var25_33 = var22_27.iterator();
                                block27: while (var25_33.hasNext()) {
                                    var27_35 = var26_34 /* !! */  = var25_33.next();
                                    var29_37 = var23_30;
                                    var28_36 = false;
                                    var30_38 = ReflectionUtil37.D((ReflectionUtil37)var16_11);
                                    Intrinsics.checkNotNull(var27_35);
                                    var31_39 = FilesKt.readText$default(var27_35, null, 1, null);
                                    var32_40 = false;
                                    try {
                                        var30_38.getSerializersModule();
                                        var29_37.add(var30_38.decodeFromString(ServiceConfig.C.m(), var31_39));
                                        do {
                                            v16 = var15_9;
                                            if (var1Fixall > 0L) {
                                                if (v16 == false) ** break block41
                                                v16 = var15_9;
                                            }
                                            if (v16 != false) continue block27;
                                        } while (var1Fixall < 0L);
                                        break;
                                    }
                                    catch (Exception v17) {
                                        throw new Exception();
                                    }
                                }
                                var20_22 = CollectionsKt.toMutableList((List)var23_30);
                                try {
                                    RenderUtil08 = var20_22;
                                    if (var15_9 == false) break block39;
                                    if (RenderUtil08 == null) ** break block41
                                }
                                catch (Exception v18) {
                                    throw new Exception();
                                }
                                RenderUtil08 = var20_22;
                            } else {
                                RenderUtil08 = new ArrayList<E>();
                            }
                        }
                        v19 = var34_12;
                        var16_11 = RenderUtil08;
                    }
                    catch (Exception var17_14) {
                        v19 = var33_10;
                        Mc.T().warn((String)LambdaFn06.b("p", (int)27790, (long)(6667725762485288612L ^ var1Fixall)));
                        var16_11 = new ArrayList<E>();
                    }
                    v19.b(var10_7, (List)var16_11);
                    var17_15 = this.T(var3_2);
                    var33_10 = this;
                    var18_17 = false;
                    var19_19 = var17_15.iterator();
                    block29: while (var19_19.hasNext()) {
                        v20 = var19_19.next();
                        block30: while (true) {
                            v21 = var20_23 = v20;
                            do {
                                var21_26 = v21;
                                var22_28 = false;
                                if (!Intrinsics.areEqual(var21_26.b(), this.O.A(var5_3).E())) continue block29;
                                v20 = var20_23;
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
                        v22 = var33_10;
                        v23 = v20;
                        if (var15_9 == false) break block45;
                        v24 = v23;
                        if (v23 != null) break block46;
                    }
                    catch (Exception v25) {
                        throw new Exception();
                    }
                    v23 = new ServiceConfig(this.O.A(var5_3).E(), null, WatermarkWidget, null, var12_8);
                }
                catch (Exception v26) {
                    throw new Exception();
                }
            }
            var18_18 = var17_15 = v23;
            var33_10 = v22;
            var19_20 = false;
            this.T(var3_2).add(var18_18);
            v22 = var33_10;
            v24 = var17_15;
        }
        var14_41 = v24;
        v22.n(var7_4, (char)var8_5, (char)var9_6, var14_41);
    }

    @Override
    public void i(long l10) {
        long l11 = l10 ^ 0x354E2BDEA7E8L;
        Iterable iterable = this.T(l11);
        boolean bl2 = false;
        Iterator iterator2 = iterable.iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)-25804542452460048L, (long)l10);
        block2: while (iterator2.hasNext()) {
            Object object;
            Object t10 = iterator2.next();
            ServiceConfig hs2 = (ServiceConfig)t10;
            boolean bl3 = false;
            Object object2 = object = new File(this.K(), hs2.b() + (String)((Object)LambdaFn06.b("p", (int)30369, (long)(0x6C1384C77D379B3DL ^ l10))));
            boolean bl4 = false;
            ((File)object2).createNewFile();
            File file = object;
            object = this.M();
            object2 = hs2;
            bl4 = false;
            try {
                ((Json)object).getSerializersModule();
                FilesKt.writeText$default(file, ((Json)object).encodeToString(ServiceConfig.C.m(), object2), null, WatermarkWidget, null);
                do {
                    CallSite callSite2 = callSite;
                    if (l10 >= 0L) {
                        if (callSite2 != false) break block2;
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block2;
                } while (l10 < 0L);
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
    public final void e(short a, int a, @NotNull List modules, @NotNull String RotationUtil, char a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [9[UNCONDITIONALDOLOOP]], but top level block is 10[WHILELOOP]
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

    private static final boolean v(String string, ServiceConfig hs2) {
        long l10 = b ^ 0x51DFF9817E7AL;
        long cfr_ignored_0 = 0x1F6111E6E8766128L ^ l10;
        Intrinsics.checkNotNullParameter(hs2, "it");
        return Intrinsics.areEqual(hs2.b(), string);
    }

    private static final boolean S(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    public static void J(String[] stringArray) {
        R = stringArray;
    }

    public static String[] p() {
        return R;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        LambdaFn06.b = KeyCombiner.a(-8836817583152360496L, 5037997818521577985L, MethodHandles.lookup().lookupClass()).a(222047170532657L);
                        var20 = LambdaFn06.b ^ 130445073142755L;
                        LambdaFn06.h = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (Object)new String[4], (long)-7468223127960808251L, (long)var20);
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
                        var15_5 = "\u0080w\u00c5k\n:9\u00ff\u008eG\u00f3\u00ddV\u00b6x[X\u0080\u00e6\u0013,T\u00feu\u00f1G\u00c7\u0089\u00df\u008c\u00d8C\u0000\u00c2k-M\u00b7B<8\u00a5\u008e\u00b5uO{T\u00a4\u00cc\u00fe\u00d6t\u00b5z\u00ee\u0086\u00bf\r\u00a7\u00e3\u00c8\u008f+/\u00c2q(\u00der\u00f0tU]_\u0017\u00e3\u008d\u0091Mr)\u0098\u00f0i\b\u00c60\u00c9\u00be9\u00c2\u00c8\u00d3:\u00f9\u00d6\u00afR\u008a'\b]\u00b8\u00be\u0010T\u00fa\u0099\u00c1\u009a\u00d6\u0016B\u0098\u00b3G7\u008a\u00a6@!\u00103\u00bex^-\u00e4\u001d\u00e0\u00c2:\u0095L\u00b2\u00be\u00ff\u00a5\u0010\u00b2\u00c1=2AbL.\u00a1Awt6\u001b\u00f2b\u0010P\u00d3\u00d1\u00c6c\u00f2\u0001`r\u00dbgmg\u00d6B\u009d\u0010e\u0095\u00cf\u007f=^\"\u0005!d+\u00f8\u00a5 g\u00ad\u0010B\u00d6\u0017\u00b6C\u00ac\u0005Y\u0096p\u00d3\u0006\u008f\u00d1\u00b4\u000b\u0010/4\u009d\u00d7\u00de\u0099;\u0012&\u00e7\u00f5\u00b9\u00140B\u00e2\u0010\u0017\u00f8\u0097\u001c\u00b3\u000fu\u00a0)76%\u00f3\u00b663\u0010\u00b4\u00e6\u00e2\u0085\u00dd\u0087\u00f4p\u0005\u00f1c\u00b19\u0084\u00cf7";
                        var17_6 = "\u0080w\u00c5k\n:9\u00ff\u008eG\u00f3\u00ddV\u00b6x[X\u0080\u00e6\u0013,T\u00feu\u00f1G\u00c7\u0089\u00df\u008c\u00d8C\u0000\u00c2k-M\u00b7B<8\u00a5\u008e\u00b5uO{T\u00a4\u00cc\u00fe\u00d6t\u00b5z\u00ee\u0086\u00bf\r\u00a7\u00e3\u00c8\u008f+/\u00c2q(\u00der\u00f0tU]_\u0017\u00e3\u008d\u0091Mr)\u0098\u00f0i\b\u00c60\u00c9\u00be9\u00c2\u00c8\u00d3:\u00f9\u00d6\u00afR\u008a'\b]\u00b8\u00be\u0010T\u00fa\u0099\u00c1\u009a\u00d6\u0016B\u0098\u00b3G7\u008a\u00a6@!\u00103\u00bex^-\u00e4\u001d\u00e0\u00c2:\u0095L\u00b2\u00be\u00ff\u00a5\u0010\u00b2\u00c1=2AbL.\u00a1Awt6\u001b\u00f2b\u0010P\u00d3\u00d1\u00c6c\u00f2\u0001`r\u00dbgmg\u00d6B\u009d\u0010e\u0095\u00cf\u007f=^\"\u0005!d+\u00f8\u00a5 g\u00ad\u0010B\u00d6\u0017\u00b6C\u00ac\u0005Y\u0096p\u00d3\u0006\u008f\u00d1\u00b4\u000b\u0010/4\u009d\u00d7\u00de\u0099;\u0012&\u00e7\u00f5\u00b9\u00140B\u00e2\u0010\u0017\u00f8\u0097\u001c\u00b3\u000fu\u00a0)76%\u00f3\u00b663\u0010\u00b4\u00e6\u00e2\u0085\u00dd\u0087\u00f4p\u0005\u00f1c\u00b19\u0084\u00cf7".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = LambdaFn06.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "YV\\Wo\u0000UW4_<\u0097wY\t\u00a5\u0018G\u008fJ \"z\u008f$wvL\u00f3/;\u00af7\u001aHqV\u00d5\u001eT!";
                            var17_6 = "YV\\Wo\u0000UW4_<\u0097wY\t\u00a5\u0018G\u008fJ \"z\u008f$wvL\u00f3/;\u00af7\u001aHqV\u00d5\u001eT!".length();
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
                            var18_3[var16_4++] = LambdaFn06.b(var19_9).intern();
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
                LambdaFn06.d = var18_3;
                LambdaFn06.e = new String[13];
                LambdaFn06.o = new HashMap<K, V>(13);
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
                var4_14 = "\u00a18\u00c0\u00a4\u00ec\u008d\u0095\u001a\u00ae7\n\u00f08E\u00ef\r";
                var5_15 = "\u00a18\u00c0\u00a4\u00ec\u008d\u0095\u001a\u00ae7\n\u00f08E\u00ef\r".length();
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
        LambdaFn06.j = var6_12;
        LambdaFn06.k = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1314;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn06", exception);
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
            LambdaFn06.e[n11] = LambdaFn06.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn06.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1117;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn06", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn06.k[n11] = n12;
        }
        return k[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn06.d(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn06" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn06.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn06.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

