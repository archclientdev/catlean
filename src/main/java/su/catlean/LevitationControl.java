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
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.EnumHolder43;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.LambdaFn41;

public final class LevitationControl
extends ModuleBase {
    @NotNull
    public static final LevitationControl e;
    static final KProperty[] m;
    @NotNull
    private static final LambdaFn41 U;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;

    private LevitationControl(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x8C5B55752FL;
        long cfr_ignored_0 = 0x5D50C2F0266637DCL ^ l11;
        super(l12, "levitation-control", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder43 c(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7A99669968BL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder43)((Object)U.k((short)n12, this, m[0], (short)n13, n14));
    }

    /*
     * Exception decompiling
     */
    @Flow
    public final void c(@NotNull MoveEvent e) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 22[SWITCH]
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
     */
    static {
        block14: {
            block13: {
                block12: {
                    LevitationControl.b = KeyCombiner.a(-7364616323068957206L, 2006696028634857976L, MethodHandles.lookup().lookupClass()).a(162256085956321L);
                    EnumHolder135 = var16 = LevitationControl.b ^ 122482180881085L;
                    var18Fixall = EnumHolder135 ^ 93815007572559L;
                    Proxy = EnumHolder135 ^ 62905864918254L;
                    var20_2 = (int)(Proxy >>> 56);
                    var21_3 = Proxy << 8 >>> 8;
                    LevitationControl.f = new HashMap<K, V>(13);
                    var7_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    ShaderManager = SecretKeyFactory.getInstance("DES");
                    Internal36 = new byte[8];
                    ReflectionUtil156 = Internal36;
                    Internal36[0] = (byte)(var16 >>> 56);
                    for (var8_5 = 1; var8_5 < 8; ++var8_5) {
                        ReflectionUtil156 = ReflectionUtil156;
                        ReflectionUtil156[var8_5] = (byte)(var16 << var8_5 * 8 >>> 56);
                    }
                    var7_4.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                    var14_6 = new String[4];
                    var12_7 = 0;
                    var11_8 = "\u00e7\u00a6\u00fa\u001avj\u0003\u00f0\u008c\nh$\u0090R \u008eE\u00f9\u0005\u00e8\u0004\u00a8\u0005\b\u00efx\u00bb\u00c6\u00e2g\u00ba\u00b90\u00e5L*\u00be\u008aO\u00ac\u0004\u00e0\u00cd\f\u0080]=\u0098F'\u009aJ\"7\u0095e\u00fa\u00c5\u00ff16\u00c8\u00d1\u00df\u00c6g\u00db\u00edM\u0087 #\u0005F\u0097K\u00c3\u00d5b\u0085\u0010";
                    var13_9 = "\u00e7\u00a6\u00fa\u001avj\u0003\u00f0\u008c\nh$\u0090R \u008eE\u00f9\u0005\u00e8\u0004\u00a8\u0005\b\u00efx\u00bb\u00c6\u00e2g\u00ba\u00b90\u00e5L*\u00be\u008aO\u00ac\u0004\u00e0\u00cd\f\u0080]=\u0098F'\u009aJ\"7\u0095e\u00fa\u00c5\u00ff16\u00c8\u00d1\u00df\u00c6g\u00db\u00edM\u0087 #\u0005F\u0097K\u00c3\u00d5b\u0085\u0010".length();
                    var10_10 = 32;
                    var9_11 = -1;
lbl26:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder136 = ++var9_11;
                        EnumHolder137 = var11_8.substring(EnumHolder136, EnumHolder136 + var10_10);
                        ReflectionUtil157 = -1;
                        break block12;
                        break;
                    }
lbl31:
                    // 1 sources

                    while (true) {
                        var14_6[var12_7++] = LevitationControl.b(var15_12).intern();
                        if ((var9_11 += var10_10) < var13_9) {
                            var10_10 = var11_8.charAt(var9_11);
                            ** continue;
                        }
                        var11_8 = "d\u00d5\b9n\u00ee\u00f7f\u00ab\u008a\b\u000es\u00a4O\t\u0010|\u00f7^\u0096N\u0090\u0004,\u0003\u0012\u007f~\u00c1t-\u00af";
                        var13_9 = "d\u00d5\b9n\u00ee\u00f7f\u00ab\u008a\b\u000es\u00a4O\t\u0010|\u00f7^\u0096N\u0090\u0004,\u0003\u0012\u007f~\u00c1t-\u00af".length();
                        var10_10 = 16;
                        var9_11 = -1;
lbl40:
                        // WatermarkWidget sources

                        while (true) {
                            RenderUtil08 = ++var9_11;
                            EnumHolder137 = var11_8.substring(RenderUtil08, RenderUtil08 + var10_10);
                            ReflectionUtil157 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl45:
                    // 1 sources

                    while (true) {
                        var14_6[var12_7++] = LevitationControl.b(var15_12).intern();
                        if ((var9_11 += var10_10) < var13_9) {
                            var10_10 = var11_8.charAt(var9_11);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_12 = var7_4.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                switch (ReflectionUtil157) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl57:
                    // 1 sources

                    ** continue;
                }
            }
            LevitationControl.c = var14_6;
            LevitationControl.d = new String[4];
            var2_13 = Cipher.getInstance("DES/CBC/NoPadding");
            ItemUtil10 = SecretKeyFactory.getInstance("DES");
            v10 = new byte[8];
            v11 = v10;
            v10[0] = (byte)(var16 >>> 56);
            for (var3_14 = 1; var3_14 < 8; ++var3_14) {
                v11 = v11;
                v11[var3_14] = (byte)(var16 << var3_14 * 8 >>> 56);
            }
            break block14;
lbl71:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_13.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
        var4_16 = 8012977453916702387L;
        var6_17 = var2_13.doFinal(new byte[]{(byte)(var4_16 >>> 56), (byte)(var4_16 >>> 48), (byte)(var4_16 >>> 40), (byte)(var4_16 >>> 32), (byte)(var4_16 >>> 24), (byte)(var4_16 >>> 16), (byte)(var4_16 >>> 8), (byte)var4_16});
        ** while (true)
        var0_15 = ((long)var6_17[0] & 255L) << 56 | ((long)var6_17[1] & 255L) << 48 | ((long)var6_17[WatermarkWidget] & 255L) << 40 | ((long)var6_17[3] & 255L) << 32 | ((long)var6_17[4] & 255L) << 24 | ((long)var6_17[5] & 255L) << 16 | ((long)var6_17[6] & 255L) << 8 | (long)var6_17[7] & 255L;
        var23_18 = new KProperty[1];
        5832808201816620736L ^ var16;
        5007233623306390939L ^ var16;
        var23_18[0] = Reflection.property1(new PropertyReference1Impl(LevitationControl.class, "mode", "getMode()Lsu/catlean/EnumHolder43;", 0));
        LevitationControl.m = var23_18;
        LevitationControl.e = new LevitationControl((byte)var20_2, var21_3);
        7230393675835572451L ^ var16;
        LevitationControl.U = SettingFactory.M((ModuleApi)LevitationControl.e, "mode", EnumHolder43.NCP, null, null, (int)var0_15, null, var18Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3B44;
        if (d[n11] == null) {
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
                throw new RuntimeException("su/catlean/LevitationControl", exception);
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
            LevitationControl.d[n11] = LevitationControl.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LevitationControl.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LevitationControl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LevitationControl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

