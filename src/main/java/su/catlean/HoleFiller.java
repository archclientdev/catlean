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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EnumHolder39;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder74;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.AutoActionBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn41;

public final class HoleFiller
extends AutoActionBase {
    @NotNull
    public static final HoleFiller C;
    static final KProperty[] A;
    @NotNull
    private static final LambdaFn41 q;
    @NotNull
    private static final LambdaFn41 c;
    private static final long e;
    private static final String[] k;
    private static final String[] m;
    private static final Map s;
    private static final long[] y;
    private static final Integer[] z;
    private static final Map B;

    private HoleFiller(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x78E43250C224L;
        long cfr_ignored_0 = 0xDAF32C743E52316L ^ l10;
        long cfr_ignoredFixall = 0x1542FBAC1B77F167L ^ l10;
        super("hole-filler", l11, CategoryRegistry.Q(), 0, false, 12, null);
    }

    private final EnumHolder74 i(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x6824217DAF1BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder74)((Object)q.k((short)n10, this, A[0], (short)n11, n12));
    }

    private final EnumHolder39 T(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x55F34F24407FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder39)((Object)c.k((short)n10, this, A[1], (short)n11, n12));
    }

    @Flow
    private final void s(PlayerUpdateEvent playerUpdateEvent) {
        long l10;
        long l11 = l10 = e ^ 0x4D941F610BB2L;
        long l12 = l11 ^ 0x5A18B3BF13A1L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 56);
        int n12 = (int)(l12 << 40 >>> 40);
        long l13 = l11 ^ 0x6FAA71C7FAA7L;
        long cfr_ignored_0 = 0x587D7A734A12F72CL ^ l10;
        AutoActionBase.X(this, this.t(l13), false, n10, (byte)n11, n12, false, null, false, 30, null);
    }

    /*
     * Exception decompiling
     */
    private final List t(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [37[UNCONDITIONALDOLOOP]], but top level block is WatermarkWidget[TRYBLOCK]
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
     * Exception decompiling
     */
    private final List m(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [22[DOLOOP], 21[DOLOOP]], but top level block is 4[TRYBLOCK]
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
    @NotNull
    protected List W(long l10) {
        List list;
        HoleFiller kx2;
        CallSite callSite;
        long l11;
        block8: {
            block9: {
                long l12 = l10;
                l11 = l12 ^ 0L;
                long l13 = l12 ^ 0x66296CFD0C4BL;
                long l14 = l12 ^ 0x4D10D4221728L;
                callSite = ReflectionInterop.a("A", (long)-6198678981148367627L, (long)l10);
                try {
                    kx2 = this;
                    if (callSite != null) break block8;
                    if (kx2.T(l13) != EnumHolder39.WEB) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Block[] blockArray = new Block[1];
                try {
                    Intrinsics.checkNotNullExpressionValue(Blocks.COBWEB, (String)((Object)HoleFiller.c("w", (int)28084, (long)(0x1C05B1E749CFCCB3L ^ l10))));
                    if (ItemUtil.I.A(l14, blockArray).y()) {
                        return CollectionsKt.listOf(Blocks.COBWEB);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            kx2 = this;
        }
        try {
            list = super.W(l11);
            if (l10 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-6199553200864925107L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return list;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        HoleFiller.e = KeyCombiner.a(1635325386790691597L, 113918219484576283L, MethodHandles.lookup().lookupClass()).a(249928230273367L);
                        EnumHolder135 = var20 = HoleFiller.e ^ 36267568253087L;
                        var22Fixall = EnumHolder135 ^ 94659078000218L;
                        var24_2 = EnumHolder135 ^ 22281529244159L;
                        HoleFiller.s = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[9];
                        var16_6 = 0;
                        var15_7 = "R\u00d7<\f\u00d7\u00e2\u00d9a\u00f1p*\b\u00cb\u00c6)%w\u00aei\u008f\u0087>\u00e5\u00c2\u0096\u00d5\u00dbYF\u00bbk\u00e00AEy\u00bdB\u0001\u00d03J\u00a4\u00f9\u00d2.\u008fD=#\u0013\u00c0\u00fa\u00e3\u00fcB\u00d4/\u001cshk\u00e0\t\u00de\u0010C\u00a3\u00043\u00b5\u00bf\u0017\u00e1h5\u00db\u001d\u0081;\u00db\u0010\u00f4\u0010\u00a6\u0001-4@r\u00ea\u0013\u00b9\u00aa\u00df5t\u0082@\u0096r\u0095\u00b30&\u00e3AnP\u00d6;@\u00fb\u00c5a3\u0093\u00f5\u00a5\u00c9\u0086?\u00fbwN\u00d6\u0003\u0010\u0086W7\u000b\u0090\u001b\u0099<7\u0011\u0018\u0011\u00a0<\\\u00c2\u00c9A\u009f\u00b5\u00c0\u00fd\u001c$Y.s\u00a1q$-.W6\u0083 \u0089\u00b4\u0014\u00e4L\u0005\u00ac\u00ff\u0014W\u00cf\u00d9\u0082Tt\u00fb\u00aew\u0006\u00c8\u00a8i\u00e14k0\u00be\u009d\u00ac%\u0004Q\u0010\n;\u00f7\u00b8\u00d7\u009b\u0017t\u0018s\u00a4\u00cb5\u00a0z\u0015 \u001b\u00d7\u00e2\u00e3\u0004\u007f\u0002\u0082\u00ca8\u0005\\\u00b9V\u00e2\u0099\u00b2]\u00eb|\u00e88\u001d}\u00abL\u00a8+\u00b2Q\u00d6\u00ba";
                        var17_8 = "R\u00d7<\f\u00d7\u00e2\u00d9a\u00f1p*\b\u00cb\u00c6)%w\u00aei\u008f\u0087>\u00e5\u00c2\u0096\u00d5\u00dbYF\u00bbk\u00e00AEy\u00bdB\u0001\u00d03J\u00a4\u00f9\u00d2.\u008fD=#\u0013\u00c0\u00fa\u00e3\u00fcB\u00d4/\u001cshk\u00e0\t\u00de\u0010C\u00a3\u00043\u00b5\u00bf\u0017\u00e1h5\u00db\u001d\u0081;\u00db\u0010\u00f4\u0010\u00a6\u0001-4@r\u00ea\u0013\u00b9\u00aa\u00df5t\u0082@\u0096r\u0095\u00b30&\u00e3AnP\u00d6;@\u00fb\u00c5a3\u0093\u00f5\u00a5\u00c9\u0086?\u00fbwN\u00d6\u0003\u0010\u0086W7\u000b\u0090\u001b\u0099<7\u0011\u0018\u0011\u00a0<\\\u00c2\u00c9A\u009f\u00b5\u00c0\u00fd\u001c$Y.s\u00a1q$-.W6\u0083 \u0089\u00b4\u0014\u00e4L\u0005\u00ac\u00ff\u0014W\u00cf\u00d9\u0082Tt\u00fb\u00aew\u0006\u00c8\u00a8i\u00e14k0\u00be\u009d\u00ac%\u0004Q\u0010\n;\u00f7\u00b8\u00d7\u009b\u0017t\u0018s\u00a4\u00cb5\u00a0z\u0015 \u001b\u00d7\u00e2\u00e3\u0004\u007f\u0002\u0082\u00ca8\u0005\\\u00b9V\u00e2\u0099\u00b2]\u00eb|\u00e88\u001d}\u00abL\u00a8+\u00b2Q\u00d6\u00ba".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = HoleFiller.c(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u000b\u00e627\u0005\\%\u00b4G\u00a0\u00c5S\u00c3@*c\u0010\u00e8\u0089\u00cb\u000b!\u0093\u00ad\u007fZ\u00968\u008d'\u0091\f\u00a2";
                            var17_8 = "\u000b\u00e627\u0005\\%\u00b4G\u00a0\u00c5S\u00c3@*c\u0010\u00e8\u0089\u00cb\u000b!\u0093\u00ad\u007fZ\u00968\u008d'\u0091\f\u00a2".length();
                            var14_9 = 16;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = HoleFiller.c(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                HoleFiller.k = var18_5;
                HoleFiller.m = new String[9];
                HoleFiller.B = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[3];
                var3_15 = 0;
                var4_16 = "\u0017\u00cb\u00e0\u00c5*qUv\u0016\u001dX\u0005\u00daV4\u008b-\u00ac\u00c8\u009b\u00a5\u00f9\u00ff\u00a2";
                var5_17 = "\u0017\u00cb\u00e0\u00c5*qUv\u0016\u001dX\u0005\u00daV4\u008b-\u00ac\u00c8\u009b\u00a5\u00f9\u00ff\u00a2".length();
                var2_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var2_18 < var5_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
            v11 = var3_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        HoleFiller.y = var6_14;
        HoleFiller.z = new Integer[3];
        var26_22 = new KProperty[WatermarkWidget];
        1210704308049478036L ^ var20;
        4992285987659989815L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(HoleFiller.class, "mode", "getMode()Lsu/catlean/EnumHolder74;", 0));
        2888125225193749830L ^ var20;
        3478394074286598597L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(HoleFiller.class, "preferBlocks", "getPreferBlocks()Lsu/catlean/EnumHolder39;", 0));
        HoleFiller.A = var26_22;
        HoleFiller.C = new HoleFiller(var22Fixall);
        6739167199858845687L ^ var20;
        5951713460358054049L ^ var20;
        HoleFiller.q = SettingFactory.M((ModuleApi)HoleFiller.C, "mode", EnumHolder74.AROUND_PLAYERS, null, null, 12, null, var24_2);
        193945718451534139L ^ var20;
        5951713460358054049L ^ var20;
        HoleFiller.c = SettingFactory.M((ModuleApi)HoleFiller.C, "prefer", EnumHolder39.OBBY, null, null, 12, null, var24_2);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x9D8;
        if (m[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])s.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HoleFiller", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = k[n11].getBytes("ISO-8859-1");
            HoleFiller.m[n11] = HoleFiller.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HoleFiller.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/HoleFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2DCD;
        if (z[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = y[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])B.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    B.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HoleFiller", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HoleFiller.z[n11] = n12;
        }
        return z[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = HoleFiller.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/HoleFiller" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HoleFiller.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HoleFiller.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

