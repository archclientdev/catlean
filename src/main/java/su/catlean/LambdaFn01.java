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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil106;
import su.catlean.ReflectionInterop;

public final class LambdaFn01 {
    @NotNull
    public static final LambdaFn01 V;
    @NotNull
    private static final ArrayDeque X;
    @NotNull
    private static final ArrayDeque D;
    private static boolean q;
    private static int u;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private LambdaFn01() {
    }

    @Flow(priority=10)
    private final void v(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = a ^ 0x4F3CC93D41BAL;
        long l11 = l10 ^ 0x64AD1ADCA280L;
        this.u(l11, LambdaFn01::s);
    }

    @Flow(priority=-10)
    private final void C(PlayerUpdateEvent playerUpdateEvent) {
        long l10 = a ^ 0x70E8BF24BA27L;
        long l11 = l10 ^ 0x5B796CC5591DL;
        this.u(l11, LambdaFn01::O);
    }

    @Flow
    private final void I(PostTasksProcessEvent postTasksProcessEvent) {
        long l10 = a ^ 0x5A988C371E6EL;
        long l11 = l10 ^ 0x71095FD6FD54L;
        this.u(l11, LambdaFn01::w);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void v(int delay, byte priority, long a, boolean tick, @NotNull Runnable runnable) {
        block12: {
            block11: {
                var7_6 = (a = LambdaFn01.a ^ a) ^ 60024407446746L;
                EnumHolder135 = ReflectionInterop.a("A", (long)953218433342737095L, (long)a);
                Intrinsics.checkNotNullParameter(runnable, (String)LambdaFn01.a("x", (int)4237, (long)(12255042087660104L ^ a)));
                var10_7 = new ReflectionUtil106(runnable, delay, priority, tick, 0L, (int)LambdaFn01.b("z", (int)15601, (long)(8535396203812752545L ^ a)), var7_6, null);
                var9_8 = EnumHolder135;
                try {
                    try {
                        if (var9_8 == false) break block11;
                        if (LambdaFn01.q) {
                        }
                        ** GOTO lbl26
                    }
                    catch (NumberFormatException Proxy) {
                        throw new NumberFormatException();
                    }
                    LambdaFn01.D.addLast(var10_7);
                }
                catch (NumberFormatException ShaderManager) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (a <= 0L || var9_8 != false) break block12;
lbl26:
                // WatermarkWidget sources

                LambdaFn01.X.addLast(var10_7);
            }
            catch (NumberFormatException Internal36) {
                throw new NumberFormatException();
            }
        }
        try {
            if (a >= 0L && ReflectionInterop.a("A", (long)945438906388318324L, (long)a) == null) {
                ReflectionInterop.a("A", (int)(++var9_8), (long)944923072349917730L, (long)a);
            }
        }
        catch (NumberFormatException ReflectionUtil156) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static void K(LambdaFn01 var0, int var1Fixall, byte var2_2, boolean var3_3, Runnable var4_4, int var5_5, long var6_6, Object var8_7) {
        block12: {
            block11: {
                block9: {
                    block10: {
                        block7: {
                            block8: {
                                var9_8 = (var6_6 = LambdaFn01.a ^ var6_6) ^ 138785267975704L;
                                var11_9 = ReflectionInterop.a("A", (long)-5561793308087274195L, (long)var6_6);
                                try {
                                    EnumHolder135 = var5_5 & 1;
                                    if (var11_9 == false) break block7;
                                    if (EnumHolder135 == 0) break block8;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var1Fixall = 0;
                            }
                            EnumHolder135 = var5_5 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var11_9;
                            if (var6_6 >= 0L) {
                                if (ShaderManager == false) break block9;
                                if (EnumHolder135 == 0) break block10;
                            }
                            ** GOTO lbl34
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var2_2 /* !! */  = (byte)LambdaFn01.b("z", (int)30061, (long)(6869324938266311381L ^ var6_6));
                    }
                    EnumHolder135 = var5_5 & 4;
                }
                try {
                    ShaderManager = var11_9;
lbl34:
                    // WatermarkWidget sources

                    if (ShaderManager == false) break block11;
                    if (EnumHolder135 == 0) break block12;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = 1;
            }
            var3_3 = EnumHolder135;
        }
        var0.v(var1Fixall, var2_2 /* !! */ , var9_8, var3_3, var4_4);
    }

    /*
     * Exception decompiling
     */
    private final void u(long var1Fixall, Function1 var3_2) {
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

    private static final boolean s(ReflectionUtil106 pu2) {
        byte by2;
        block10: {
            block9: {
                int n10;
                long l10;
                block8: {
                    l10 = a ^ 0x2C41A1867E25L;
                    long cfr_ignored_0 = 0x182A6F1979C65CCFL ^ l10;
                    Intrinsics.checkNotNullParameter(pu2, "it");
                    n10 = 0;
                    try {
                        try {
                            by2 = pu2.S();
                            if (n10 != 0) break block8;
                            if (by2 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        by2 = pu2.v();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (n10 != 0) break block10;
                        long cfr_ignoredFixall = 0x273B2D84631773E4L ^ l10;
                        if (by2 != 10) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    by2 = 1;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            by2 = 0;
        }
        return by2 != 0;
    }

    private static final boolean O(ReflectionUtil106 pu2) {
        byte by2;
        block10: {
            block9: {
                int n10;
                long l10;
                block8: {
                    l10 = a ^ 0x54C04C1A547FL;
                    long cfr_ignored_0 = 0x390874D765425C58L ^ l10;
                    Intrinsics.checkNotNullParameter(pu2, "it");
                    n10 = 53;
                    try {
                        try {
                            by2 = pu2.S();
                            if (n10 == 0) break block8;
                            if (by2 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        by2 = pu2.v();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (n10 == 0) break block10;
                        long cfr_ignoredFixall = 0x5F54B3FB8AB4247BL ^ l10;
                        if (by2 == 10) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    by2 = 1;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            by2 = 0;
        }
        return by2 != 0;
    }

    private static final boolean w(ReflectionUtil106 pu2) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = a ^ 0x7A96CF3B1FDAL;
                long cfr_ignored_0 = 0x39085A81E66317FDL ^ l10;
                Intrinsics.checkNotNullParameter(pu2, "it");
                int n10 = 0;
                try {
                    bl2 = pu2.S();
                    if (n10 != 0) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        LambdaFn01.a = KeyCombiner.a(4316132546581619708L, 4010597608490760620L, MethodHandles.lookup().lookupClass()).a(152581993984774L);
                        var20 = LambdaFn01.a ^ 105406686956127L;
                        LambdaFn01.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)-5608041147902388994L, (long)var20);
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
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "\u00d8\u00ce:KP\u001d>z\u00cav\u00b6\u0080\u0001Up\u00c3\u00c8\u00b1jI\u0019\u0012\u001eP\u00e0K\u0085W\u00fe\u00da\u00bf_\u0010\u0017\u00bc\u008fY0*=\"\u00bd\u00d9U\u00f0/\u0010}t";
                        var17_6 = "\u00d8\u00ce:KP\u001d>z\u00cav\u00b6\u0080\u0001Up\u00c3\u00c8\u00b1jI\u0019\u0012\u001eP\u00e0K\u0085W\u00fe\u00da\u00bf_\u0010\u0017\u00bc\u008fY0*=\"\u00bd\u00d9U\u00f0/\u0010}t".length();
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
                            var18_3[var16_4++] = LambdaFn01.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = ".\u0089\u00e2\u008e~H\u00d7%u\u0092uR\u00bd\u009b\u0096\u008c\u0018D\u0080\rf@\u00ca:WatermarkWidget\u0019\u00b1\u00d1Vn\u0017H\u00ec\u0083\u00ee\u00b5\u0093;iy:";
                            var17_6 = ".\u0089\u00e2\u008e~H\u00d7%u\u0092uR\u00bd\u009b\u0096\u008c\u0018D\u0080\rf@\u00ca:WatermarkWidget\u0019\u00b1\u00d1Vn\u0017H\u00ec\u0083\u00ee\u00b5\u0093;iy:".length();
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
                            var18_3[var16_4++] = LambdaFn01.a(var19_9).intern();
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
                LambdaFn01.b = var18_3;
                LambdaFn01.c = new String[4];
                LambdaFn01.g = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "W\u00c9\u0017\u00bc\\\u0092\u00e3\u00f7p\u00b4\u00aa\u007f\u00eeC\u00d4W\u00ce\u0093\u00f0\u00ae\u00ee\u00a6f\u00e2";
                var5_15 = "W\u00c9\u0017\u00bc\\\u0092\u00e3\u00f7p\u00b4\u00aa\u007f\u00eeC\u00d4W\u00ce\u0093\u00f0\u00ae\u00ee\u00a6f\u00e2".length();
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
        LambdaFn01.e = var6_12;
        LambdaFn01.f = new Integer[3];
        LambdaFn01.V = new LambdaFn01();
        LambdaFn01.X = new ArrayDeque<E>();
        LambdaFn01.D = new ArrayDeque<E>();
    }

    public static void Z(int n10) {
        u = n10;
    }

    public static int s() {
        return u;
    }

    public static int N() {
        int n10 = LambdaFn01.s();
        try {
            if (n10 == 0) {
                return 57;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw LambdaFn01.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x360C;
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
                throw new RuntimeException("su/catlean/LambdaFn01", exception);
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
            LambdaFn01.c[n11] = LambdaFn01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3C9B;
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
                throw new RuntimeException("su/catlean/LambdaFn01", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn01.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn01.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn01.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

