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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

public final class ReflectionUtil15 {
    private float Z;
    private float L;
    private float c;
    private float S;
    private float X;
    private float i;
    private float G;
    private float T;
    private float W;
    private float P;
    private float N;
    private float B;
    private float F;
    private int j;
    private int w;
    private boolean V;
    private boolean r;
    private int z;
    @NotNull
    private final Color E;
    private float d;
    private static final long a;
    private static final long[] b;
    private static final Integer[] e;
    private static final Map f;

    /*
     * Exception decompiling
     */
    public ReflectionUtil15(float posX, float posY, float posZ, long a, float motionX, float motionY, float motionZ, float rot, float rotSpeed, float size) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 9[SWITCH]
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

    public final float u() {
        return this.Z;
    }

    public final void E(float f10) {
        this.Z = f10;
    }

    public final float g() {
        return this.L;
    }

    public final void k(float f10) {
        this.L = f10;
    }

    public final float P() {
        return this.c;
    }

    public final void B(float f10) {
        this.c = f10;
    }

    public final float D() {
        return this.S;
    }

    public final void D(float f10) {
        this.S = f10;
    }

    public final float i() {
        return this.X;
    }

    public final void U(float f10) {
        this.X = f10;
    }

    public final float X() {
        return this.i;
    }

    public final void S(float f10) {
        this.i = f10;
    }

    public final float O() {
        return this.G;
    }

    public final void d(float f10) {
        this.G = f10;
    }

    public final float h() {
        return this.T;
    }

    public final void V(float f10) {
        this.T = f10;
    }

    public final float L() {
        return this.W;
    }

    public final void f(float f10) {
        this.W = f10;
    }

    public final float d() {
        return this.P;
    }

    public final void o(float f10) {
        this.P = f10;
    }

    public final float o() {
        return this.N;
    }

    public final void O(float f10) {
        this.N = f10;
    }

    public final float I() {
        return this.B;
    }

    public final void T(float f10) {
        this.B = f10;
    }

    public final float R() {
        return this.F;
    }

    public final void M(float f10) {
        this.F = f10;
    }

    public final int N() {
        return this.j;
    }

    public final void U(int n10) {
        this.j = n10;
    }

    public final int E() {
        return this.w;
    }

    public final void J(int n10) {
        this.w = n10;
    }

    public final boolean K() {
        return this.V;
    }

    public final void z(boolean bl2) {
        this.V = bl2;
    }

    public final boolean Q() {
        return this.r;
    }

    public final void o(boolean bl2) {
        this.r = bl2;
    }

    public final int e() {
        return this.z;
    }

    public final void o(int n10) {
        this.z = n10;
    }

    @NotNull
    public final Color c() {
        return this.E;
    }

    public final float v() {
        return this.d;
    }

    public final void r(float f10) {
        this.d = f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block9: {
            block8: {
                ReflectionUtil15.a = KeyCombiner.a(7706958190864087105L, 3532720658887997551L, MethodHandles.lookup().lookupClass()).a(18136509736607L);
                ReflectionUtil15.f = new HashMap<K, V>(13);
                var0 = ReflectionUtil15.a ^ 57649594946718L;
                var2Fixall = Cipher.getInstance("DES/CBC/NoPadding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[5];
                var5_4 = 0;
                var6_5 = "\u00d4\u009d\u00bf\u000bB\u000f\u00a0\u00c7\u00f2\u0095\u00f77\u00a1=\u00d1\u009d\r\b\u00d7\u008a\u0014l\u00d9\u0086";
                var7_6 = "\u00d4\u009d\u00bf\u000bB\u000f\u00a0\u00c7\u00f2\u0095\u00f77\u00a1=\u00d1\u009d\r\b\u00d7\u008a\u0014l\u00d9\u0086".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    Internal36 = var8_3;
                    ReflectionUtil156 = var5_4++;
                    EnumHolder136 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[WatermarkWidget] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    EnumHolder137 = -1;
                    break block8;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00ff\u00dd*\u0014\u00f5\u0098\u009a\u0087\u001f\r-\u00cf\n#\u00fb\u00bb";
                    var7_6 = "\u00ff\u00dd*\u0014\u00f5\u0098\u009a\u0087\u001f\r-\u00cf\n#\u00fb\u00bb".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        Internal36 = var8_3;
                        ReflectionUtil156 = var5_4++;
                        EnumHolder136 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[WatermarkWidget] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        EnumHolder137 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = EnumHolder136;
            var12_10 = var2Fixall.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            ReflectionUtil157 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[WatermarkWidget] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (EnumHolder137) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl52:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil15.b = var8_3;
        ReflectionUtil15.e = new Integer[5];
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
    }

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2F68;
        if (e[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil15", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil15.e[n11] = n12;
        }
        return e[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil15.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil15.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

